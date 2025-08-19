package com.bytedance.pitaya.api;

import O.O;
import X.C1257500iif;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.bean.PTYApplogEvent;
import com.bytedance.pitaya.api.bean.PTYApplogEventType;
import com.bytedance.pitaya.api.bean.PTYProxySetting;
import com.bytedance.pitaya.api.feature.IPTYEventVerify;
import com.bytedance.pitaya.api.util.ContextContainer;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PitayaApplogProxy implements ReflectionCall, IPTYEventVerify {
    public volatile C1257500iif<PTYApplogEvent> cache;
    public volatile boolean init;
    public volatile boolean stoped;
    public final String TAG = "PTY-ApplogProxy";
    public final String APPLOG_CFGPATH = "/Pitaya/CFG/APPLOG_CACHE_KEY";
    public volatile Set<String> filterSet = new LinkedHashSet();

    private final native void nativeReleaseStoreEventCallback(long j);

    private final native void nativeStoreEvent(long j, String str, String str2);

    public final String getAPPLOG_CFGPATH() {
        return this.APPLOG_CFGPATH;
    }

    public final boolean getInit() {
        return this.init;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final int cacheSize() {
        int size;
        synchronized (this) {
            C1257500iif<PTYApplogEvent> c1257500iif = this.cache;
            if (c1257500iif != null) {
                size = c1257500iif.LIZIZ.size();
            } else {
                size = 0;
            }
        }
        return size;
    }

    public final void setInit(boolean z) {
        this.init = z;
    }

    private final Set<String> stringToSet(String str) {
        List listSplit$default;
        if (str != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (listSplit$default != null && (!listSplit$default.isEmpty())) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(it.next());
            }
        }
        return linkedHashSet;
    }

    @Override // com.bytedance.pitaya.api.feature.IPTYEventVerify
    public boolean isValidEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (eventName.length() != 0 && this.init && this.filterSet.size() > 0 && this.filterSet.contains(eventName)) {
            return true;
        }
        return false;
    }

    public final boolean init(PTYProxySetting setting) {
        String absolutePath;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (setting.getUseCustomApplogEvents()) {
            this.filterSet = stringToSet(setting.getCustomApplogEvents());
            if (this.filterSet.size() == 0) {
                return false;
            }
        } else {
            new StringBuilder();
            Context context = ContextContainer.INSTANCE.getContext();
            if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context)) != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            File file = new File(O.C(absolutePath, this.APPLOG_CFGPATH));
            if (!file.exists()) {
                this.init = true;
                this.stoped = true;
                return false;
            }
            try {
                this.filterSet = stringToSet(FilesKt__FileReadWriteKt.readText(file, Charsets.UTF_8));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pit.api.PitayaApplogProxy", "in", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        this.cache = new C1257500iif<>(setting.getMaxApplogEventCacheNum());
        this.init = true;
        return true;
    }

    public final void storeCache(PTYApplogImplCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.stoped) {
            return;
        }
        synchronized (this) {
            this.stoped = true;
            if (cacheSize() == 0) {
                return;
            }
            C1257500iif<PTYApplogEvent> c1257500iif = this.cache;
            Intrinsics.checkNotNull(c1257500iif);
            Iterator<PTYApplogEvent> it = c1257500iif.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                callback.onEvent(it.next());
            }
            C1257500iif<PTYApplogEvent> c1257500iif2 = this.cache;
            if (c1257500iif2 != null) {
                c1257500iif2.LIZIZ.clear();
            }
        }
    }

    public final void storeCacheOptimized(long j) {
        if (this.stoped) {
            return;
        }
        synchronized (this) {
            this.stoped = true;
            if (cacheSize() == 0) {
                return;
            }
            C1257500iif<PTYApplogEvent> c1257500iif = this.cache;
            Intrinsics.checkNotNull(c1257500iif);
            Iterator<PTYApplogEvent> it = c1257500iif.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                PTYApplogEvent next = it.next();
                nativeStoreEvent(j, next.getEventName(), next.getArgs());
            }
            nativeReleaseStoreEventCallback(j);
            C1257500iif<PTYApplogEvent> c1257500iif2 = this.cache;
            if (c1257500iif2 != null) {
                c1257500iif2.LIZIZ.clear();
            }
        }
    }

    public final void onEvent(String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.init && this.filterSet.size() > 0 && this.filterSet.contains(eventName)) {
            synchronized (this) {
                if (this.stoped) {
                    return;
                }
                C1257500iif<PTYApplogEvent> c1257500iif = this.cache;
                if (c1257500iif != null) {
                    PTYApplogEvent pTYApplogEvent = new PTYApplogEvent(eventName, str, PTYApplogEventType.COLD_START);
                    if (c1257500iif.LIZIZ.size() >= c1257500iif.LIZ) {
                        c1257500iif.LIZIZ.removeFirst();
                    }
                    c1257500iif.LIZIZ.addLast(pTYApplogEvent);
                }
            }
        }
    }

    public final void onEvent(String eventName, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.init && this.filterSet.size() > 0 && this.filterSet.contains(eventName)) {
            synchronized (this) {
                if (this.stoped) {
                    return;
                }
                if (jSONObject != null) {
                    try {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pit.api.PitayaApplogProxy", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                C1257500iif<PTYApplogEvent> c1257500iif = this.cache;
                if (c1257500iif != null) {
                    PTYApplogEvent pTYApplogEvent = new PTYApplogEvent(eventName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, PTYApplogEventType.COLD_START);
                    if (c1257500iif.LIZIZ.size() >= c1257500iif.LIZ) {
                        c1257500iif.LIZIZ.removeFirst();
                    }
                    c1257500iif.LIZIZ.addLast(pTYApplogEvent);
                }
            }
        }
    }
}
