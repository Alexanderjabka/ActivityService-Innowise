const databaseName = process.env.MONGO_INITDB_DATABASE || "activity_db";
const collectionName = "activity";

db = db.getSiblingDB(databaseName);

if (!db.getCollectionNames().includes(collectionName)) {
  db.createCollection(collectionName);
}

db[collectionName].createIndex({ user_id: 1, image_id: 1, type: 1 });





