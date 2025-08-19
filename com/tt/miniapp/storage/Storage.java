package com.tt.miniapp.storage;

import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.tt.miniapp.storage.kv.ExternalStorage;
import com.tt.miniapp.storage.kv.InnerPermanentStorage;
import com.tt.miniapp.storage.kv.InnerUserStorage;
import com.tt.miniapp.storage.kv.PluginStorage;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class Storage {
    public static final HashMap<String, AbsKVStorage> STORAGE_MAP = new HashMap<>();

    public static void preload() {
    }

    /* renamed from: com.tt.miniapp.storage.Storage$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$bdp$appbase$service$protocol$storage$StorageService$StorageType;

        static {
            int[] iArr = new int[StorageService.StorageType.values().length];
            $SwitchMap$com$bytedance$bdp$appbase$service$protocol$storage$StorageService$StorageType = iArr;
            try {
                iArr[StorageService.StorageType.InnerPermanent.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdp$appbase$service$protocol$storage$StorageService$StorageType[StorageService.StorageType.InnerUser.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdp$appbase$service$protocol$storage$StorageService$StorageType[StorageService.StorageType.Plugin.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdp$appbase$service$protocol$storage$StorageService$StorageType[StorageService.StorageType.Developer.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static AbsKVStorage getStorage(String str) {
        return getStorage(StorageService.StorageType.Developer, str);
    }

    public static AbsKVStorage getStorage(StorageService.StorageType storageType, String str) {
        String strRelease;
        AbsKVStorage innerPermanentStorage;
        HashMap<String, AbsKVStorage> map = STORAGE_MAP;
        synchronized (map) {
            if (storageType.isGlobal()) {
                strRelease = storageType.name();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(storageType.name());
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            innerPermanentStorage = map.get(strRelease);
            if (innerPermanentStorage == null) {
                int i = AnonymousClass1.$SwitchMap$com$bytedance$bdp$appbase$service$protocol$storage$StorageService$StorageType[storageType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            innerPermanentStorage = new ExternalStorage(str);
                        } else {
                            innerPermanentStorage = new PluginStorage(str);
                        }
                    } else {
                        innerPermanentStorage = new InnerUserStorage();
                    }
                } else {
                    innerPermanentStorage = new InnerPermanentStorage();
                }
                map.put(strRelease, innerPermanentStorage);
            }
        }
        return innerPermanentStorage;
    }
}
