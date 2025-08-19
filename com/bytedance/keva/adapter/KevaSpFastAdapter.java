package com.bytedance.keva.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.keva.adapter.xml.XmlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes16.dex */
public class KevaSpFastAdapter implements SharedPreferences {
    public static final Executor sApplyExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    public static final Executor sWriterExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public File mBackupFile;
    public final Map<SharedPreferences.OnSharedPreferenceChangeListener, Keva.OnChangeListener> mChangeListenerMap = new RenamedArrayMap();
    public File mFile;
    public Keva mKeva;

    public class Editor implements SharedPreferences.Editor {
        public boolean mClear;
        public Map<String, Object> mTempMap = new RenamedArrayMap();

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.mClear = true;
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            doWriteKeva(this.mTempMap, this.mClear);
            if (KevaSpFastAdapter.this.mFile != null) {
                KevaSpFastAdapter.sWriterExecutor.execute(new Runnable() { // from class: com.bytedance.keva.adapter.KevaSpFastAdapter.Editor.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        KevaSpFastAdapter kevaSpFastAdapter = KevaSpFastAdapter.this;
                        kevaSpFastAdapter.doWriteSp(kevaSpFastAdapter.getAll());
                    }
                });
            }
            this.mTempMap = new RenamedArrayMap();
            if (this.mClear) {
                this.mClear = false;
                return true;
            }
            return true;
        }

        public Editor() {
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            Map<String, Object> map = this.mTempMap;
            synchronized (map) {
                map.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            Map<String, Object> map = this.mTempMap;
            synchronized (map) {
                map.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            Map<String, Object> map = this.mTempMap;
            synchronized (map) {
                map.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            Map<String, Object> map = this.mTempMap;
            synchronized (map) {
                map.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            Map<String, Object> map = this.mTempMap;
            synchronized (map) {
                map.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            Map<String, Object> map = this.mTempMap;
            synchronized (map) {
                map.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            Map<String, Object> map = this.mTempMap;
            synchronized (map) {
                map.put(str, set);
            }
            return this;
        }

        private void doWriteKeva(Map<String, Object> map, boolean z) {
            if (z) {
                KevaSpFastAdapter.this.mKeva.clear();
            }
            synchronized (map) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        KevaSpFastAdapter.this.mKeva.erase(key);
                    }
                    if (value instanceof Integer) {
                        KevaSpFastAdapter.this.mKeva.storeInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        KevaSpFastAdapter.this.mKeva.storeBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof String) {
                        KevaSpFastAdapter.this.mKeva.storeString(key, (String) value);
                    } else if (value instanceof Long) {
                        KevaSpFastAdapter.this.mKeva.storeLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        KevaSpFastAdapter.this.mKeva.storeFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Set) {
                        KevaSpFastAdapter.this.mKeva.storeStringSet(key, (Set) value);
                    } else {
                        KevaSpFastAdapter.this.mKeva.erase(key);
                    }
                }
            }
        }
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new Editor();
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.mKeva.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof String[]) {
                    HashSet hashSet = new HashSet(16, 0.75f);
                    for (String str : (String[]) value) {
                        hashSet.add(str);
                    }
                    value = hashSet;
                }
                map.put(key, value);
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.mKeva.contains(str);
    }

    public KevaSpFastAdapter(Keva keva) {
        this.mKeva = keva;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        Keva.OnChangeListener onChangeListener = new Keva.OnChangeListener() { // from class: com.bytedance.keva.adapter.KevaSpFastAdapter.1
            @Override // com.bytedance.keva.Keva.OnChangeListener
            public void onChanged(Keva keva, String str) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(KevaSpFastAdapter.this, str);
            }
        };
        this.mKeva.registerChangeListener(onChangeListener);
        this.mChangeListenerMap.put(onSharedPreferenceChangeListener, onChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.mKeva.unRegisterChangeListener(this.mChangeListenerMap.remove(onSharedPreferenceChangeListener));
    }

    public static FileOutputStream createFileOutputStream(File file) {
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.kev.ada.KevaSpFastAdapter", "createFileOutputStream", "java/io/FileNotFoundException", ProfileManager.VERSION);
            if (!file.getParentFile().mkdir()) {
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.kev.ada.KevaSpFastAdapter", "createFileOutputStream", "java/io/FileNotFoundException", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public void doWriteSp(Map<String, ?> map) throws IOException {
        boolean zExists = this.mBackupFile.exists();
        if (this.mFile.exists()) {
            if (!zExists) {
                this.mFile.renameTo(this.mBackupFile);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.mFile);
            }
        }
        FileOutputStream fileOutputStreamCreateFileOutputStream = createFileOutputStream(this.mFile);
        try {
            try {
                if (fileOutputStreamCreateFileOutputStream == null) {
                    return;
                }
                try {
                    try {
                        XmlUtils.writeMapXml(map, fileOutputStreamCreateFileOutputStream);
                        fileOutputStreamCreateFileOutputStream.getFD().sync();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.mBackupFile);
                        fileOutputStreamCreateFileOutputStream.close();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.kev.ada.KevaSpFastAdapter", "doWriteSp", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.mFile);
                        fileOutputStreamCreateFileOutputStream.close();
                    }
                } catch (XmlPullParserException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.kev.ada.KevaSpFastAdapter", "doWriteSp", "org/xmlpull/v1/XmlPullParserException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.mFile);
                    fileOutputStreamCreateFileOutputStream.close();
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.kev.ada.KevaSpFastAdapter", "doWriteSp", "java/lang/Exception", ProfileManager.VERSION);
                    throw new RuntimeException("fail to write " + this.mFile.getName() + ", dump: " + map.keySet(), e3);
                }
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.kev.ada.KevaSpFastAdapter", "doWriteSp", "java/io/IOException", ProfileManager.VERSION);
            }
        } catch (Throwable th) {
            try {
                fileOutputStreamCreateFileOutputStream.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.kev.ada.KevaSpFastAdapter", "doWriteSp", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.mKeva.getBoolean(str, z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return this.mKeva.getFloat(str, f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return this.mKeva.getInt(str, i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return this.mKeva.getLong(str, j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        String string = this.mKeva.getString(str, str2);
        if (string != null) {
            return string;
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> stringSet = this.mKeva.getStringSet(str, set);
        if (stringSet != null) {
            return stringSet;
        }
        return set;
    }

    public static KevaSpFastAdapter getSharedPreferences(Context context, String str, int i, boolean z) {
        int i2;
        if (i == 4) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        KevaSpFastAdapter kevaSpFastAdapter = new KevaSpFastAdapter(Keva.getRepoFromSp(context, str, i2));
        if (z) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
            if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdirs();
            }
            String parent = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getParent();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shared_prefs/");
            sb.append(str);
            sb.append(".xml");
            kevaSpFastAdapter.mFile = new File(parent, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(kevaSpFastAdapter.mFile.getPath());
            sb2.append(".bak");
            kevaSpFastAdapter.mBackupFile = new File(StringBuilderCache.release(sb2));
        }
        return kevaSpFastAdapter;
    }
}
