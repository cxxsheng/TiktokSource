package com.tencent.wcdb.core;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Expression;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class Database extends HandleORMOperation {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final String dbPath;
    public static String OperationInfoKeyHandleCount = "HandleCount";
    public static String OperationInfoKeyOpenTime = "OpenTime";
    public static String OperationInfoKeyOpenCPUTime = "OpenCPUTime";
    public static String OperationInfoKeySchemaUsage = "SchemaUsage";
    public static String OperationInfoKeyTableCount = "TableCount";
    public static String OperationInfoKeyIndexCount = "IndexCount";
    public static String OperationInfoKeyTriggerCount = "TriggerCount";

    public interface BackupFilter {
        boolean tableShouldBeBackup(String str);
    }

    public interface BusyTracer {
        void onTrace(long j, String str, long j2, String str2);
    }

    public enum CipherVersion {
        defaultVersion,
        version1,
        version2,
        version3,
        version4
    }

    public interface CloseCallBack {
        void onClose();
    }

    public interface CompressionFilter {
        void filterCompress(CompressionInfo compressionInfo);
    }

    public interface CompressionNotification {
        void onCompressed(Database database, String str);
    }

    public interface Config {
        void onInvocation(Handle handle);
    }

    public enum ConfigPriority {
        low,
        default_,
        high,
        highest
    }

    public interface CorruptionNotification {
        void onCorrupted(Database database);
    }

    public interface ExceptionTracer {
        void onTrace(WCDBException wCDBException);
    }

    public interface MigrationFilter {
        void filterMigrate(MigrationInfo migrationInfo);
    }

    public static class MigrationInfo {
        public Expression filterCondition;
        public String sourceTable;
        public String table;
    }

    public interface MigrationNotification {
        void onMigrated(Database database, MigrationInfo migrationInfo);
    }

    public enum Operation {
        Create,
        SetTag,
        OpenHandle
    }

    public interface OperationTracer {
        void onTrace(Database database, Operation operation, HashMap<String, Value> map);
    }

    public static class PerformanceInfo {
        public long costInNanoseconds;
        public int indexPageReadCount;
        public int indexPageWriteCount;
        public int overflowPageReadCount;
        public int overflowPageWriteCount;
        public int tablePageReadCount;
        public int tablePageWriteCount;
    }

    public interface PerformanceTracer {
        void onTrace(long j, String str, long j2, String str2, PerformanceInfo performanceInfo);
    }

    public interface ProgressMonitor {
        boolean onProgressUpdate(double d, double d2);
    }

    public interface SQLTracer {
        void onTrace(long j, String str, long j2, String str2, String str3);
    }

    public static native void addAuxiliaryFunction(long j, String str);

    public static native void addMigrationSource(long j, String str, byte[] bArr, MigrationFilter migrationFilter);

    public static native void addTokenizer(long j, String str);

    public static native void addZSTDDictCompress(long j, long j2, byte b);

    public static native void addZSTDMultiDictCompress(long j, long j2, long j3, long[] jArr, byte[] bArr);

    public static native void addZSTDNormalCompress(long j, long j2);

    public static native boolean backup(long j);

    public static native void blockade(long j);

    public static native boolean canOpen(long j);

    public static native boolean checkIfCorrupted(long j);

    public static native boolean checkIfIsAlreadyCorrupted(long j);

    public static native void close(long j, CloseCallBack closeCallBack);

    public static native void configPinyinDict(String[] strArr, String[][] strArr2);

    public static native void configTraditionalChineseDict(String[] strArr, String[] strArr2);

    public static native boolean containDepositedFiles(long j);

    public static native long createDatabase(String str);

    public static native boolean deposit(long j);

    public static native void disableCompressNewData(long j, boolean z);

    public static native void enableAutoBackup(long j, boolean z);

    public static native void enableAutoCompression(long j, boolean z);

    public static native void enableAutoMigration(long j, boolean z);

    public static native void enableAutoVacuum(long j, boolean z);

    public static native void enableLiteMode(long j, boolean z);

    public static native void enableReplaceCompression(long j);

    public static native void enumerateInfo(HashMap<String, Value> map, long j);

    public static native void filterBackup(long j, BackupFilter backupFilter);

    public static native long getError(long j);

    public static native long getFileSize(long j);

    public static native long getHandle(long j, boolean z);

    public static native int getNumberOfAliveHandle(long j);

    public static native String getPath(long j);

    public static native List<String> getPaths(long j);

    public static native long getTag(long j);

    public static native long getThreadedError();

    public static native void globalTraceBusy(BusyTracer busyTracer, double d);

    public static native void globalTraceDatabaseOperation(OperationTracer operationTracer);

    public static native void globalTraceException(ExceptionTracer exceptionTracer);

    public static native void globalTracePerformance(PerformanceTracer performanceTracer);

    public static native void globalTraceSQL(SQLTracer sQLTracer);

    public static native boolean incrementalVacuum(long j, int i);

    public static native boolean isBlockaded(long j);

    public static native boolean isCompressed(long j);

    public static native boolean isMigrated(long j);

    public static native boolean isOpened(long j);

    public static native boolean moveFile(long j, String str);

    public static native boolean nativeRegisterDict(byte[] bArr, byte b);

    public static native boolean passiveCheckpoint(long j);

    public static native void purge(long j);

    public static native void purgeAll();

    public static native void releaseSQLiteMemory(int i);

    public static native boolean removeDepositedFiles(long j);

    public static native boolean removeFiles(long j);

    public static native double retrieve(long j, ProgressMonitor progressMonitor);

    public static native boolean rollbackCompression(long j, ProgressMonitor progressMonitor);

    public static native void setAutoCheckpointEnable(long j, boolean z);

    public static native void setAutoCheckpointMinFrames(int i);

    public static native void setCipherKey(long j, byte[] bArr, int i, int i2);

    public static native void setCompression(long j, CompressionFilter compressionFilter);

    public static native void setConfig(long j, String str, Config config, Config config2, int i);

    public static native void setDefaultCipherVersion(int i);

    public static native void setFullSQLTraceEnable(long j, boolean z);

    public static native void setMigrationInfo(long j, long j2, String str, long j3);

    public static native void setNotificationWhenCompressed(long j, CompressionNotification compressionNotification);

    public static native void setNotificationWhenCorrupted(long j, CorruptionNotification corruptionNotification);

    public static native void setNotificationWhenMigrated(long j, MigrationNotification migrationNotification);

    public static native void setSoftHeapLimit(long j);

    public static native void setTag(long j, long j2);

    public static native boolean stepCompression(long j);

    public static native boolean stepMigration(long j, int i);

    public static native void traceException(long j, ExceptionTracer exceptionTracer);

    public static native void tracePerformance(long j, PerformanceTracer performanceTracer);

    public static native void traceSQL(long j, SQLTracer sQLTracer);

    public static native byte[] trainDict(String[] strArr, byte b);

    public static native byte[] trainDict(byte[][] bArr, byte b);

    public static native boolean truncateCheckpoint(long j);

    public static native void unblockade(long j);

    public static native boolean vacuum(long j, ProgressMonitor progressMonitor);

    @Override // com.tencent.wcdb.core.HandleOperation
    public boolean autoInvalidateHandle() {
        return true;
    }

    @Override // com.tencent.wcdb.core.HandleORMOperation
    public Database getDatabase() {
        return this;
    }

    public String getPath() {
        return this.dbPath;
    }

    public static class CompressionInfo {
        public long cppInfo;
        public String table;

        public <T> void enableReplaceCompression() {
            Database.enableReplaceCompression(this.cppInfo);
        }

        public <T> void addZSTDNormalCompress(Field<T> field) {
            Database.addZSTDNormalCompress(this.cppInfo, CppObject.get((CppObject) field));
        }

        public CompressionInfo(long j, String str) {
            this.cppInfo = j;
            this.table = str;
        }

        public <T> void addZSTDDictCompress(Field<T> field, byte b) {
            Database.addZSTDDictCompress(this.cppInfo, CppObject.get((CppObject) field), b);
        }

        public <T> void addZSTDMultiDictCompress(Field<T> field, Field<T> field2, Map<Long, Byte> map) {
            long[] jArr = new long[map.size()];
            byte[] bArr = new byte[map.size()];
            int i = 0;
            for (Map.Entry<Long, Byte> entry : map.entrySet()) {
                jArr[i] = entry.getKey().longValue();
                bArr[i] = entry.getValue().byteValue();
                i++;
            }
            Database.addZSTDMultiDictCompress(this.cppInfo, CppObject.get((CppObject) field), CppObject.get((CppObject) field2), jArr, bArr);
        }
    }

    public Database() {
        this.dbPath = "";
    }

    public void blockade() {
        blockade(this.cppObj);
    }

    public boolean canOpen() {
        return canOpen(this.cppObj);
    }

    public boolean checkIfCorrupted() {
        return checkIfCorrupted(this.cppObj);
    }

    public boolean checkIfIsAlreadyCorrupted() {
        return checkIfIsAlreadyCorrupted(this.cppObj);
    }

    public boolean containDepositedFiles() {
        return containDepositedFiles(this.cppObj);
    }

    public int getNumberOfAliveHandle() {
        return getNumberOfAliveHandle(this.cppObj);
    }

    public List<String> getPaths() {
        return getPaths(this.cppObj);
    }

    public long getTag() {
        return getTag(this.cppObj);
    }

    public boolean isBlockaded() {
        return isBlockaded(this.cppObj);
    }

    public boolean isCompressed() {
        return isCompressed(this.cppObj);
    }

    public boolean isMigrated() {
        return isMigrated(this.cppObj);
    }

    public boolean isOpened() {
        return isOpened(this.cppObj);
    }

    public void purge() {
        purge(this.cppObj);
    }

    public void unblockade() {
        unblockade(this.cppObj);
    }

    public static WCDBException createThreadedException() {
        return WCDBException.createException(getThreadedError());
    }

    public void backup() {
        if (backup(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public WCDBException createException() {
        return WCDBException.createException(getError(this.cppObj));
    }

    public void deposit() {
        if (deposit(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public Handle getHandle() {
        return new Handle(this, false);
    }

    public void passiveCheckpoint() {
        if (passiveCheckpoint(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public void removeDepositedFiles() {
        if (removeDepositedFiles(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public void removeFiles() {
        if (removeFiles(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public void stepCompression() {
        if (stepCompression(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public void truncateCheckpoint() {
        if (truncateCheckpoint(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public void close() {
        long j = this.cppObj;
        this.cppObj = 0L;
        if (j != 0) {
            close(j, null);
        }
    }

    public long getFileSize() {
        long fileSize = getFileSize(this.cppObj);
        if (fileSize >= 0) {
            return fileSize;
        }
        throw createException();
    }

    /* renamed from: com.tencent.wcdb.core.Database$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority;

        static {
            int[] iArr = new int[ConfigPriority.values().length];
            $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority = iArr;
            try {
                iArr[ConfigPriority.low.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority[ConfigPriority.high.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority[ConfigPriority.highest.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void onClose(CloseCallBack closeCallBack) {
        closeCallBack.onClose();
    }

    public static void setDefaultCipherVersion(CipherVersion cipherVersion) {
        setDefaultCipherVersion(cipherVersion.ordinal());
    }

    public void addAuxiliaryFunction(String str) {
        addAuxiliaryFunction(this.cppObj, str);
    }

    public void addTokenizer(String str) {
        addTokenizer(this.cppObj, str);
    }

    public void disableCompressNewData(boolean z) {
        disableCompressNewData(this.cppObj, z);
    }

    public void enableAutoBackup(boolean z) {
        enableAutoBackup(this.cppObj, z);
    }

    public void enableAutoCompression(boolean z) {
        enableAutoCompression(this.cppObj, z);
    }

    public void enableAutoMigration(boolean z) {
        enableAutoMigration(this.cppObj, z);
    }

    public void enableAutoVacuum(boolean z) {
        enableAutoVacuum(this.cppObj, z);
    }

    public void enableLiteMode(boolean z) {
        enableLiteMode(this.cppObj, z);
    }

    public void filterBackup(BackupFilter backupFilter) {
        filterBackup(this.cppObj, backupFilter);
    }

    @Override // com.tencent.wcdb.core.HandleOperation
    public Handle getHandle(boolean z) {
        return new Handle(this, z);
    }

    public void setAutoCheckpointEnable(boolean z) {
        setAutoCheckpointEnable(this.cppObj, z);
    }

    public void setCipherKey(byte[] bArr) {
        setCipherKey(bArr, 4096);
    }

    public void setCompression(CompressionFilter compressionFilter) {
        setCompression(this.cppObj, compressionFilter);
    }

    public void setFullSQLTraceEnable(boolean z) {
        setFullSQLTraceEnable(this.cppObj, z);
    }

    public void setNotificationWhenCompressed(CompressionNotification compressionNotification) {
        setNotificationWhenCompressed(this.cppObj, compressionNotification);
    }

    public void setNotificationWhenCorrupted(CorruptionNotification corruptionNotification) {
        setNotificationWhenCorrupted(this.cppObj, corruptionNotification);
    }

    public void setNotificationWhenMigrated(MigrationNotification migrationNotification) {
        setNotificationWhenMigrated(this.cppObj, migrationNotification);
    }

    public void setTag(long j) {
        setTag(this.cppObj, j);
    }

    public void traceException(ExceptionTracer exceptionTracer) {
        traceException(this.cppObj, exceptionTracer);
    }

    public void tracePerformance(PerformanceTracer performanceTracer) {
        tracePerformance(this.cppObj, performanceTracer);
    }

    public void traceSQL(SQLTracer sQLTracer) {
        traceSQL(this.cppObj, sQLTracer);
    }

    public Database(String str) {
        this.dbPath = str;
        this.cppObj = createDatabase(str);
    }

    public void close(CloseCallBack closeCallBack) {
        long j = this.cppObj;
        this.cppObj = 0L;
        if (j != 0) {
            close(j, closeCallBack);
        }
    }

    public void incrementalVacuum(int i) {
        if (incrementalVacuum(this.cppObj, i)) {
        } else {
            throw createException();
        }
    }

    public void moveFile(String str) {
        if (moveFile(this.cppObj, str)) {
        } else {
            throw createException();
        }
    }

    public void rollbackCompression(ProgressMonitor progressMonitor) {
        if (rollbackCompression(this.cppObj, progressMonitor)) {
        } else {
            throw createException();
        }
    }

    public void stepMigration(int i) {
        if (stepMigration(this.cppObj, i)) {
        } else {
            throw createException();
        }
    }

    public void vacuum(ProgressMonitor progressMonitor) {
        if (vacuum(this.cppObj, progressMonitor)) {
        } else {
            throw createException();
        }
    }

    public double retrieve(ProgressMonitor progressMonitor) {
        double dRetrieve = retrieve(this.cppObj, progressMonitor);
        if (dRetrieve >= 0.0d) {
            return dRetrieve;
        }
        throw createException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void configPinyinDict(Map<String, List<String>> map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        if (strArr.length == 0) {
            return;
        }
        String[][] strArr2 = new String[strArr.length][];
        for (int i = 0; i < strArr.length; i++) {
            List<String> list = map.get(strArr[i]);
            if (list != null) {
                strArr2[i] = list.toArray(new String[0]);
            }
        }
        configPinyinDict(strArr, strArr2);
    }

    public static void configTraditionalChineseDict(Map<String, String> map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        if (strArr.length == 0) {
            return;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            strArr2[i] = map.get(strArr[i]);
        }
        configTraditionalChineseDict(strArr, strArr2);
    }

    public static boolean checkTableShouldBeBackup(BackupFilter backupFilter, String str) {
        return backupFilter.tableShouldBeBackup(str);
    }

    public static void onTraceException(ExceptionTracer exceptionTracer, long j) {
        exceptionTracer.onTrace(WCDBException.createException(j));
    }

    public static boolean onConfig(long j, Config config) {
        try {
            config.onInvocation(new Handle(j, (Database) null));
            return true;
        } catch (WCDBException unused) {
            return false;
        }
    }

    public static void onCorrupted(CorruptionNotification corruptionNotification, long j) {
        Database database = new Database();
        database.cppObj = j;
        corruptionNotification.onCorrupted(database);
    }

    public static void registerDict(byte[] bArr, byte b) {
        if (nativeRegisterDict(bArr, b)) {
        } else {
            throw createThreadedException();
        }
    }

    public void addMigrationSource(String str, MigrationFilter migrationFilter) {
        addMigrationSource(str, null, migrationFilter);
    }

    public void setConfig(String str, Config config) {
        setConfig(str, config, ConfigPriority.default_);
    }

    public static byte[] trainDictWithData(List<byte[]> list, byte b) {
        byte[] bArrTrainDict = trainDict((byte[][]) list.toArray(new byte[0][]), b);
        if (bArrTrainDict != null && bArrTrainDict.length != 0) {
            return bArrTrainDict;
        }
        throw createThreadedException();
    }

    public static byte[] trainDictWithString(List<String> list, byte b) {
        byte[] bArrTrainDict = trainDict((String[]) list.toArray(new String[0]), b);
        if (bArrTrainDict != null && bArrTrainDict.length != 0) {
            return bArrTrainDict;
        }
        throw createThreadedException();
    }

    public void setCipherKey(byte[] bArr, int i) {
        setCipherKey(bArr, i, CipherVersion.defaultVersion);
    }

    public static boolean onProgressUpdate(ProgressMonitor progressMonitor, double d, double d2) {
        return progressMonitor.onProgressUpdate(d, d2);
    }

    public void addMigrationSource(String str, byte[] bArr, MigrationFilter migrationFilter) {
        addMigrationSource(this.cppObj, str, bArr, migrationFilter);
    }

    public void setConfig(String str, Config config, ConfigPriority configPriority) {
        setConfig(str, config, null, configPriority);
    }

    public static void filterCompress(CompressionFilter compressionFilter, long j, String str) {
        compressionFilter.filterCompress(new CompressionInfo(j, str));
    }

    public static void onTableCompressed(CompressionNotification compressionNotification, long j, String str) {
        Database database = new Database();
        database.cppObj = j;
        compressionNotification.onCompressed(database, str);
    }

    public void setCipherKey(byte[] bArr, int i, CipherVersion cipherVersion) {
        setCipherKey(this.cppObj, bArr, i, cipherVersion.ordinal());
    }

    public static void filterMigrate(MigrationFilter migrationFilter, long j, long j2, String str) {
        MigrationInfo migrationInfo = new MigrationInfo();
        migrationInfo.table = str;
        migrationFilter.filterMigrate(migrationInfo);
        setMigrationInfo(j, j2, migrationInfo.sourceTable, CppObject.get((CppObject) migrationInfo.filterCondition));
    }

    public static void onTableMigrated(MigrationNotification migrationNotification, long j, String str, String str2) {
        MigrationInfo migrationInfo;
        Database database = new Database();
        database.cppObj = j;
        if (str != null && str.length() > 0) {
            migrationInfo = new MigrationInfo();
            migrationInfo.table = str;
            migrationInfo.sourceTable = str2;
        } else {
            migrationInfo = null;
        }
        migrationNotification.onMigrated(database, migrationInfo);
    }

    public static void onTraceOperation(OperationTracer operationTracer, long j, int i, long j2) {
        Database database = new Database();
        database.cppObj = j;
        Operation operation = Operation.Create;
        if (i != 1) {
            if (i == 2) {
                operation = Operation.OpenHandle;
            }
        } else {
            operation = Operation.SetTag;
        }
        HashMap<String, Value> map = new HashMap<>();
        enumerateInfo(map, j2);
        operationTracer.onTrace(database, operation, map);
    }

    public void setConfig(String str, Config config, Config config2, ConfigPriority configPriority) {
        int i;
        int i2 = AnonymousClass1.$SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority[configPriority.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    i = 0;
                } else {
                    i = Integer.MIN_VALUE;
                }
            } else {
                i = -100;
            }
        } else {
            i = 100;
        }
        setConfig(this.cppObj, str, config, config2, i);
    }

    public static void onBusyTrace(BusyTracer busyTracer, long j, String str, long j2, String str2) {
        busyTracer.onTrace(j, str, j2, str2);
    }

    public static void onTraceSQL(SQLTracer sQLTracer, long j, String str, long j2, String str2, String str3) {
        sQLTracer.onTrace(j, str, j2, str2, str3);
    }

    public static void onEnumerateInfo(HashMap<String, Value> map, String str, int i, long j, double d, String str2) {
        if (i == 3) {
            map.put(str, new Value(j));
        } else if (i == 5) {
            map.put(str, new Value(d));
        } else {
            if (i != 6) {
                return;
            }
            map.put(str, new Value(str2));
        }
    }

    public static void onTracePerformance(PerformanceTracer performanceTracer, long j, String str, long j2, String str2, long j3, int[] iArr) {
        PerformanceInfo performanceInfo;
        if (iArr != null && iArr.length == 6) {
            performanceInfo = new PerformanceInfo();
            performanceInfo.tablePageReadCount = iArr[0];
            performanceInfo.tablePageWriteCount = iArr[1];
            performanceInfo.indexPageReadCount = iArr[2];
            performanceInfo.indexPageWriteCount = iArr[3];
            performanceInfo.overflowPageReadCount = iArr[4];
            performanceInfo.overflowPageWriteCount = iArr[5];
            performanceInfo.costInNanoseconds = j3;
        } else {
            performanceInfo = null;
        }
        performanceTracer.onTrace(j, str, j2, str2, performanceInfo);
    }
}
