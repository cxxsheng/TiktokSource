package com.bytedance.minigame.merge.appbase.base.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ProcessSafeKVStorage implements SharedPreferences {
    public static final ReadWriteLock READ_WRITE_LOCK = new ReentrantReadWriteLock();
    public Context context;
    public SharedPreferences.Editor editor;
    public ByteBuffer finalFileBuffer = ByteBuffer.allocateDirect(8192);
    public String finalFilePath;
    public File finalKvFile;
    public File lockFile;
    public String lockFilePath;
    public String repoName;
    public String tmpFilePath;
    public File tmpKvFile;

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        if (this.editor == null) {
            synchronized (ProcessSafeKVStorage.class) {
                this.editor = new ProcessSafeKVStorageEditor(this.context, this.repoName, this.tmpKvFile, this.finalKvFile, this.lockFile, this.finalFileBuffer, this.tmpFilePath);
            }
        }
        return this.editor;
    }

    public static class ProcessSafeKVStorageEditor implements SharedPreferences.Editor {
        public ByteBuffer buffer;
        public Context context;
        public String filePath;
        public File finalFile;
        public File lockFile;
        public String repoName;
        public File tmpKvFile;

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() throws Throwable {
            RandomAccessFile randomAccessFile;
            FileChannel channel;
            ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().lock();
            try {
                try {
                    randomAccessFile = new RandomAccessFile(this.lockFile, "rw");
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    channel = randomAccessFile.getChannel();
                    try {
                        channel.lock();
                        ProcessSafeKVStorage.writeStringToFile(this.tmpKvFile, "");
                        rename(this.tmpKvFile, this.finalFile);
                        this.tmpKvFile = ProcessSafeKVStorage.createFile(this.tmpKvFile.getPath(), true);
                    } catch (FileNotFoundException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "cle", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, ProcessSafeKVStorage.createSDKMonitorLog(e));
                        try {
                            channel.close();
                            randomAccessFile.close();
                        } catch (IOException | NullPointerException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                            BdpLogger.e("ProcessSafeKVStorage", e);
                            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                            ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                            return this;
                        }
                        ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                        return this;
                    } catch (IOException e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "cle", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                        try {
                            channel.close();
                            randomAccessFile.close();
                        } catch (IOException | NullPointerException e4) {
                            e = e4;
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                            BdpLogger.e("ProcessSafeKVStorage", e);
                            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                            ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                            return this;
                        }
                        ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                        return this;
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                    channel = null;
                } catch (IOException e6) {
                    e = e6;
                    channel = null;
                } catch (Throwable th2) {
                    th = th2;
                    channel = null;
                    try {
                        channel.close();
                        randomAccessFile.close();
                    } catch (IOException | NullPointerException e7) {
                        CatcherTrace.reportThrowable(e7, "c.b.mi.me.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e7);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e7));
                    }
                    ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                    throw th;
                }
                try {
                    channel.close();
                    randomAccessFile.close();
                } catch (IOException | NullPointerException e8) {
                    e = e8;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                    ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                    return this;
                }
            } catch (FileNotFoundException e9) {
                e = e9;
                randomAccessFile = null;
                channel = null;
            } catch (IOException e10) {
                e = e10;
                randomAccessFile = null;
                channel = null;
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = null;
                channel = null;
            }
            ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) throws Throwable {
            RandomAccessFile randomAccessFile;
            AbstractInterruptibleChannel abstractInterruptibleChannel;
            FileChannel channel;
            ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().lock();
            try {
                try {
                    randomAccessFile = new RandomAccessFile(this.lockFile, "rw");
                } catch (Throwable th) {
                    th = th;
                }
            } catch (FileNotFoundException e) {
                e = e;
                randomAccessFile = null;
                channel = null;
            } catch (IOException e2) {
                e = e2;
                randomAccessFile = null;
                channel = null;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                try {
                    channel.close();
                    randomAccessFile.close();
                } catch (IOException | NullPointerException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                    ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                    return this;
                }
                ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                return this;
            } catch (JSONException e4) {
                e = e4;
                randomAccessFile = null;
                channel = null;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                channel.close();
                randomAccessFile.close();
                ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                return this;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
                abstractInterruptibleChannel = null;
            }
            try {
                channel = randomAccessFile.getChannel();
                try {
                    try {
                        channel.lock();
                        String stringFromFile = ProcessSafeKVStorage.readStringFromFile(this.finalFile, this.buffer);
                        JSONObject jSONObject = new JSONObject();
                        if (!TextUtils.isEmpty(stringFromFile)) {
                            try {
                                jSONObject = new JSONObject(stringFromFile);
                            } catch (JSONException e5) {
                                CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.ba.ut.pro8", "rem", "org/json/JSONException", ProfileManager.VERSION);
                                BdpLogger.e("ProcessSafeKVStorage", e5);
                                if (ProcessSafeKVStorage.writeStringToFile(this.tmpKvFile, "")) {
                                    rename(this.tmpKvFile, this.finalFile);
                                    this.tmpKvFile = ProcessSafeKVStorage.createFile(this.tmpKvFile.getPath(), true);
                                }
                                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 7, ProcessSafeKVStorage.createSDKMonitorLog(e5));
                            }
                        }
                        jSONObject.remove(str);
                        if (ProcessSafeKVStorage.writeStringToFile(this.tmpKvFile, jSONObject.toString(2))) {
                            rename(this.tmpKvFile, this.finalFile);
                            this.tmpKvFile = ProcessSafeKVStorage.createFile(this.tmpKvFile.getPath(), true);
                        }
                    } catch (JSONException e6) {
                        e = e6;
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                        channel.close();
                        randomAccessFile.close();
                        ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                        return this;
                    }
                } catch (FileNotFoundException e7) {
                    e = e7;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, ProcessSafeKVStorage.createSDKMonitorLog(e));
                    try {
                        channel.close();
                        randomAccessFile.close();
                    } catch (IOException | NullPointerException e8) {
                        e = e8;
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                        ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                        return this;
                    }
                    ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                    return this;
                } catch (IOException e9) {
                    e = e9;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                    channel.close();
                    randomAccessFile.close();
                    ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                    return this;
                }
                try {
                    channel.close();
                    randomAccessFile.close();
                } catch (IOException | NullPointerException e10) {
                    e = e10;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                    ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                    return this;
                }
            } catch (FileNotFoundException e11) {
                e = e11;
                channel = null;
            } catch (IOException e12) {
                e = e12;
                channel = null;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                channel.close();
                randomAccessFile.close();
                ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                return this;
            } catch (JSONException e13) {
                e = e13;
                channel = null;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e));
                channel.close();
                randomAccessFile.close();
                ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                return this;
            } catch (Throwable th3) {
                th = th3;
                abstractInterruptibleChannel = null;
                try {
                    abstractInterruptibleChannel.close();
                    randomAccessFile.close();
                } catch (IOException | NullPointerException e14) {
                    CatcherTrace.reportThrowable(e14, "c.b.mi.me.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e14);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, ProcessSafeKVStorage.createSDKMonitorLog(e14));
                }
                ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
                throw th;
            }
            ProcessSafeKVStorage.READ_WRITE_LOCK.writeLock().unlock();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) throws Throwable {
            putT(str, str2);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) throws Throwable {
            putT(str, set);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) throws Throwable {
            putT(str, Boolean.valueOf(z));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) throws Throwable {
            putT(str, Long.valueOf(j));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) throws Throwable {
            putT(str, Double.valueOf(f));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) throws Throwable {
            putT(str, Long.valueOf(i));
            return this;
        }

        private void rename(File file, File file2) {
            if (file.renameTo(file2)) {
                BdpLogger.d("ProcessSafeKVStorage", "Rename successfully without deleting.");
            } else if (file2.exists() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2) && file.renameTo(file2)) {
                BdpLogger.d("ProcessSafeKVStorage", "Rename successfully with deleting.");
            } else {
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 6, null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x007f A[Catch: JSONException -> 0x00db, IOException -> 0x00dd, FileNotFoundException -> 0x00df, all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:5:0x0026, B:8:0x0040, B:15:0x0079, B:17:0x007f, B:18:0x008a, B:20:0x0090, B:21:0x0096, B:23:0x009b, B:25:0x00ac, B:26:0x00af, B:28:0x00bc, B:24:0x00a8, B:10:0x0047, B:12:0x005b, B:13:0x006f, B:50:0x00f3, B:60:0x012b), top: B:79:0x0017 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00a8 A[Catch: JSONException -> 0x00db, IOException -> 0x00dd, FileNotFoundException -> 0x00df, all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:5:0x0026, B:8:0x0040, B:15:0x0079, B:17:0x007f, B:18:0x008a, B:20:0x0090, B:21:0x0096, B:23:0x009b, B:25:0x00ac, B:26:0x00af, B:28:0x00bc, B:24:0x00a8, B:10:0x0047, B:12:0x005b, B:13:0x006f, B:50:0x00f3, B:60:0x012b), top: B:79:0x0017 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00bc A[Catch: JSONException -> 0x00db, IOException -> 0x00dd, FileNotFoundException -> 0x00df, all -> 0x0181, TRY_LEAVE, TryCatch #0 {all -> 0x0181, blocks: (B:5:0x0026, B:8:0x0040, B:15:0x0079, B:17:0x007f, B:18:0x008a, B:20:0x0090, B:21:0x0096, B:23:0x009b, B:25:0x00ac, B:26:0x00af, B:28:0x00bc, B:24:0x00a8, B:10:0x0047, B:12:0x005b, B:13:0x006f, B:50:0x00f3, B:60:0x012b), top: B:79:0x0017 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private <T> void putT(java.lang.String r19, T r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 431
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.base.utils.ProcessSafeKVStorage.ProcessSafeKVStorageEditor.putT(java.lang.String, java.lang.Object):void");
        }

        public ProcessSafeKVStorageEditor(Context context, String str, File file, File file2, File file3, ByteBuffer byteBuffer, String str2) {
            this.context = context;
            this.repoName = str;
            this.tmpKvFile = file;
            this.finalFile = file2;
            this.lockFile = file3;
            this.buffer = byteBuffer;
            this.filePath = str2;
        }
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() throws Throwable {
        FileInputStream fileInputStream;
        FileChannel channel;
        READ_WRITE_LOCK.writeLock().lock();
        HashMap map = new HashMap();
        try {
            try {
                fileInputStream = new FileInputStream(this.lockFile);
            } catch (Throwable th) {
                th = th;
                try {
                    abstractInterruptibleChannel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                }
                READ_WRITE_LOCK.writeLock().unlock();
                throw th;
            }
        } catch (FileNotFoundException e2) {
            e = e2;
            fileInputStream = null;
        } catch (IOException e3) {
            e = e3;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            try {
                channel.close();
                fileInputStream.close();
            } catch (IOException | NullPointerException e4) {
                e = e4;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                READ_WRITE_LOCK.writeLock().unlock();
                return map;
            }
            READ_WRITE_LOCK.writeLock().unlock();
            return map;
        } catch (JSONException e5) {
            e = e5;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            channel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            return map;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            channel = fileInputStream.getChannel();
            try {
                channel.lock(0L, Long.MAX_VALUE, true);
                String stringFromFile = readStringFromFile(this.finalKvFile, this.finalFileBuffer);
                if (!TextUtils.isEmpty(stringFromFile)) {
                    JSONObject jSONObject = new JSONObject(stringFromFile);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        if (obj instanceof JSONObject) {
                            map.put(next, convertJsonToStringSet((JSONObject) obj));
                        } else {
                            map.put(next, obj);
                        }
                    }
                }
                try {
                    channel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e6) {
                    e = e6;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                    READ_WRITE_LOCK.writeLock().unlock();
                    return map;
                }
            } catch (FileNotFoundException e7) {
                e = e7;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/FileNotFoundException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, createSDKMonitorLog(e));
                try {
                    channel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e8) {
                    e = e8;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                    READ_WRITE_LOCK.writeLock().unlock();
                    return map;
                }
                READ_WRITE_LOCK.writeLock().unlock();
                return map;
            } catch (IOException e9) {
                e = e9;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                channel.close();
                fileInputStream.close();
                READ_WRITE_LOCK.writeLock().unlock();
                return map;
            } catch (JSONException e10) {
                e = e10;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                channel.close();
                fileInputStream.close();
                READ_WRITE_LOCK.writeLock().unlock();
                return map;
            }
        } catch (FileNotFoundException e11) {
            e = e11;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/FileNotFoundException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, createSDKMonitorLog(e));
            channel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            return map;
        } catch (IOException e12) {
            e = e12;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            channel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            return map;
        } catch (JSONException e13) {
            e = e13;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            channel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            return map;
        } catch (Throwable th3) {
            th = th3;
            AbstractInterruptibleChannel abstractInterruptibleChannel = null;
            abstractInterruptibleChannel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            throw th;
        }
        READ_WRITE_LOCK.writeLock().unlock();
        return map;
    }

    private Set<String> convertJsonToStringSet(JSONObject jSONObject) {
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        return hashSet;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        BdpLogger.logOrThrow("ProcessSafeKVStorage", new UnsupportedOperationException("多进程KV存储不支持registerOnSharedPreferenceChangeListener方法"));
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        BdpLogger.logOrThrow("ProcessSafeKVStorage", new UnsupportedOperationException("多进程KV存储不支持unregisterOnSharedPreferenceChangeListener方法"));
    }

    public static JSONObject createSDKMonitorLog(Exception exc) throws JSONException {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bdp_kv_err_msg", string);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "csdkmol", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    @Override // android.content.SharedPreferences
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean contains(java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.base.utils.ProcessSafeKVStorage.contains(java.lang.String):boolean");
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return (String) getT(str, str2, String.class);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return (Set) getT(str, set, Set.class);
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return ((Boolean) getT(str, Boolean.valueOf(z), Boolean.class)).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return (float) ((Double) getT(str, Double.valueOf(f), Double.class)).doubleValue();
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return (int) ((Long) getT(str, Long.valueOf(i), Long.class)).longValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return ((Long) getT(str, Long.valueOf(j), Long.class)).longValue();
    }

    public static File createFile(String str, boolean z) {
        File file = new File(str);
        try {
            if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                BdpLogger.e("ProcessSafeKVStorage", "Create dir failed.");
            }
            if (!z) {
                if (file.exists()) {
                    return file;
                }
            } else if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            if (!file.createNewFile()) {
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 1, createSDKMonitorLog(new Exception("Unknown reason.")));
                return file;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "cfi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 1, createSDKMonitorLog(e));
        }
        return file;
    }

    public ProcessSafeKVStorage(Context context, String str) {
        this.context = context;
        this.repoName = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MglStorageUtils.getCtxFilesDir(context, null).getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("multi_process_sp");
        sb.append(str2);
        sb.append(str);
        sb.append(".tmp");
        String strRelease = StringBuilderCache.release(sb);
        this.tmpFilePath = strRelease;
        this.tmpKvFile = createFile(strRelease, true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(MglStorageUtils.getCtxFilesDir(context, null).getAbsolutePath());
        sb2.append(str2);
        sb2.append("multi_process_sp");
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".json");
        String strRelease2 = StringBuilderCache.release(sb2);
        this.finalFilePath = strRelease2;
        this.finalKvFile = createFile(strRelease2, false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(MglStorageUtils.getCtxFilesDir(context, null).getAbsolutePath());
        sb3.append(str2);
        sb3.append("multi_process_sp");
        sb3.append(str2);
        sb3.append(str);
        sb3.append(".lock");
        String strRelease3 = StringBuilderCache.release(sb3);
        this.lockFilePath = strRelease3;
        this.lockFile = createFile(strRelease3, true);
    }

    public static String readStringFromFile(File file, ByteBuffer byteBuffer) throws Throwable {
        FileInputStream fileInputStream;
        AbstractInterruptibleChannel abstractInterruptibleChannel;
        FileChannel channel;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
            try {
                channel = fileInputStream.getChannel();
                try {
                    channel.position(0L);
                    byte[] bArr = new byte[(int) channel.size()];
                    int i = 0;
                    while (true) {
                        int i2 = channel.read(byteBuffer);
                        if (i2 != -1) {
                            byteBuffer.rewind();
                            byteBuffer.get(bArr, i, i2);
                            i += i2;
                            byteBuffer.clear();
                        } else {
                            String str = new String(bArr, "utf-8");
                            try {
                                channel.close();
                                fileInputStream.close();
                                return str;
                            } catch (IOException | NullPointerException e) {
                                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "reastrffi", "java/lang/NullPointerException", ProfileManager.VERSION);
                                BdpLogger.e("ProcessSafeKVStorage", e);
                                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                                return str;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "reastrffi", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 2, createSDKMonitorLog(e));
                    try {
                        channel.close();
                        fileInputStream.close();
                        return "";
                    } catch (IOException | NullPointerException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.app.ba.ut.pro5", "reastrffi", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e3);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e3));
                        return "";
                    }
                }
            } catch (Exception e4) {
                e = e4;
                channel = null;
            } catch (Throwable th2) {
                th = th2;
                abstractInterruptibleChannel = null;
                try {
                    abstractInterruptibleChannel.close();
                    fileInputStream.close();
                    throw th;
                } catch (IOException | NullPointerException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.ba.ut.pro5", "reastrffi", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e5);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e5));
                    throw th;
                }
            }
        } catch (Exception e6) {
            e = e6;
            fileInputStream = null;
            channel = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            abstractInterruptibleChannel = null;
        }
    }

    public static boolean writeStringToFile(File file, String str) throws Throwable {
        FileChannel channel;
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (IOException e) {
            e = e;
            channel = null;
            randomAccessFile = null;
        } catch (Throwable th) {
            th = th;
            channel = null;
            randomAccessFile = null;
        }
        try {
            channel = randomAccessFile.getChannel();
            try {
                try {
                    channel.position(0L);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(str.getBytes(Charset.forName("utf-8")));
                    while (byteBufferWrap.remaining() > 0) {
                        channel.write(byteBufferWrap);
                    }
                    try {
                        channel.close();
                        randomAccessFile.close();
                        return true;
                    } catch (IOException | NullPointerException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.ba.ut.pro5", "wrstrtfi", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e2);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e2));
                        return true;
                    }
                } catch (IOException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "wrstrtfi", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 3, createSDKMonitorLog(e));
                    try {
                        channel.close();
                        randomAccessFile.close();
                        return false;
                    } catch (IOException | NullPointerException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.app.ba.ut.pro5", "wrstrtfi", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e4);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e4));
                        return false;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    channel.close();
                    randomAccessFile.close();
                    throw th;
                } catch (IOException | NullPointerException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.ba.ut.pro5", "wrstrtfi", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e5);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e5));
                    throw th;
                }
            }
        } catch (IOException e6) {
            e = e6;
            channel = null;
        } catch (Throwable th3) {
            th = th3;
            channel = null;
            channel.close();
            randomAccessFile.close();
            throw th;
        }
    }

    private <T> T getT(String str, T t2, Class<T> cls) throws Throwable {
        FileInputStream fileInputStream;
        AbstractInterruptibleChannel abstractInterruptibleChannel;
        FileChannel channel;
        READ_WRITE_LOCK.writeLock().lock();
        try {
            try {
                fileInputStream = new FileInputStream(this.lockFile);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e) {
            e = e;
            fileInputStream = null;
            channel = null;
        } catch (IOException e2) {
            e = e2;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            try {
                channel.close();
                fileInputStream.close();
            } catch (IOException | NullPointerException e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                READ_WRITE_LOCK.writeLock().unlock();
                return t2;
            }
            READ_WRITE_LOCK.writeLock().unlock();
            return t2;
        } catch (JSONException e4) {
            e = e4;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            channel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            return t2;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            abstractInterruptibleChannel = null;
        }
        try {
            channel = fileInputStream.getChannel();
            try {
                channel.lock(0L, Long.MAX_VALUE, true);
                String stringFromFile = readStringFromFile(this.finalKvFile, this.finalFileBuffer);
                if (!TextUtils.isEmpty(stringFromFile)) {
                    JSONObject jSONObject = new JSONObject(stringFromFile);
                    if (jSONObject.has(str)) {
                        Object obj = jSONObject.get(str);
                        if (cls == Set.class && (obj instanceof JSONObject)) {
                            t2 = cls.cast(convertJsonToStringSet((JSONObject) obj));
                        } else if (cls != Integer.class && cls != Long.class) {
                            if (cls.isInstance(obj)) {
                                t2 = cls.cast(obj);
                            }
                        } else if ((obj instanceof Integer) || (obj instanceof Long)) {
                            t2 = cls.cast(Long.valueOf(((Number) obj).longValue()));
                        }
                    }
                }
                try {
                    channel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e5);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e5));
                }
                READ_WRITE_LOCK.writeLock().unlock();
                return t2;
            } catch (FileNotFoundException e6) {
                e = e6;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/io/FileNotFoundException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, createSDKMonitorLog(e));
                try {
                    channel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e7) {
                    e = e7;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                    READ_WRITE_LOCK.writeLock().unlock();
                    return t2;
                }
                READ_WRITE_LOCK.writeLock().unlock();
                return t2;
            } catch (IOException e8) {
                e = e8;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                channel.close();
                fileInputStream.close();
                READ_WRITE_LOCK.writeLock().unlock();
                return t2;
            } catch (JSONException e9) {
                e = e9;
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
                channel.close();
                fileInputStream.close();
                READ_WRITE_LOCK.writeLock().unlock();
                return t2;
            }
        } catch (FileNotFoundException e10) {
            e = e10;
            channel = null;
        } catch (IOException e11) {
            e = e11;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            channel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            return t2;
        } catch (JSONException e12) {
            e = e12;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e));
            channel.close();
            fileInputStream.close();
            READ_WRITE_LOCK.writeLock().unlock();
            return t2;
        } catch (Throwable th3) {
            th = th3;
            abstractInterruptibleChannel = null;
            try {
                abstractInterruptibleChannel.close();
                fileInputStream.close();
            } catch (IOException | NullPointerException e13) {
                CatcherTrace.reportThrowable(e13, "c.b.mi.me.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e13);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, createSDKMonitorLog(e13));
            }
            READ_WRITE_LOCK.writeLock().unlock();
            throw th;
        }
    }
}
