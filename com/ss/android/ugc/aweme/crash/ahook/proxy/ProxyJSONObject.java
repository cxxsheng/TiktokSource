package com.ss.android.ugc.aweme.crash.ahook.proxy;

import O.O;
import X.C1277250jEW;
import X.C1277280jEZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.proxyinstance.ProxyInstance;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyJSONObject;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.lancet.MemoryOptLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.memory.OptJSONStringer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayDeque;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ProxyJSONObject extends JSONObject {
    public static final ArrayDeque<C1277280jEZ> infos = new ArrayDeque<>(8);
    public static boolean sEnable = true;
    public static final AtomicBoolean needRegisterHook = new AtomicBoolean(true);

    public static String getInfo() {
        StringBuilder sb = new StringBuilder();
        synchronized (infos) {
            while (true) {
                C1277280jEZ c1277280jEZPollLast = infos.pollLast();
                if (c1277280jEZPollLast != null) {
                    sb.append(c1277280jEZPollLast);
                    sb.append("\n\n");
                }
            }
        }
        return sb.toString();
    }

    public static void initHook() {
        if (needRegisterHook.getAndSet(false)) {
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jEY
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    if (str != null && str.contains("java.util.ConcurrentModificationException") && str.contains("org.json.JSONObject")) {
                        AttachUserData attachUserData = new AttachUserData() { // from class: X.0jEX
                            @Override // com.bytedance.crash.AttachUserData
                            public final Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
                                HashMap map = new HashMap();
                                String info = ProxyJSONObject.getInfo();
                                ProxyInstance.getCallback().e("ProxyJSONObject", info);
                                map.put("ProxyJSONObjectConcurrentModificationException", info);
                                return map;
                            }
                        };
                        Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
                        Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
                    }
                }
            };
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
            HashMap map = new HashMap();
            map.put("ProxyJSONObjectConcurrentModificationException", ProfileManager.VERSION);
            Npth.addTags(map);
            ProxyInstance.getCallback().e("ProxyJSONObject", "initHook");
        }
    }

    @Override // org.json.JSONObject
    public String toString() {
        try {
            return INVOKESPECIAL_com_ss_android_ugc_aweme_crash_ahook_proxy_ProxyJSONObject_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this);
        } catch (ConcurrentModificationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cr.aho.pro15.pro81", "tstr", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
            sEnable = false;
            throw new RuntimeException(O.C("JSONObject=0x", Integer.toHexString(hashCode())), e);
        }
    }

    public static void traceInfo(C1277280jEZ c1277280jEZ) {
        ArrayDeque<C1277280jEZ> arrayDeque = infos;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= 8) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(c1277280jEZ);
        }
        initHook();
    }

    @Override // org.json.JSONObject
    public Object remove(String str) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",remove,");
            sb.append(str);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.remove(str);
    }

    public static String INVOKESPECIAL_com_ss_android_ugc_aweme_crash_ahook_proxy_ProxyJSONObject_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObject jSONObject) {
        boolean z;
        StringBuilder sb;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return super.toString();
        }
        if (ObjMemoryOptAB.LIZIZ() && OptJSONStringer.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return super.toString();
        }
        if (jSONObject == null) {
            return super.toString();
        }
        try {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(MemoryOptLancet.stringBuilderInitSize);
            }
            OptJSONStringer optJSONStringer = new OptJSONStringer(sb);
            OptJSONStringer.LIZ(optJSONStringer, jSONObject);
            String string = optJSONStringer.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
                return string;
            }
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cr.aho.pro15.pro81", "INVOKESPECIAL_com_ss_android_ugc_aweme_crash_ahook_proxy_ProxyJSONObject_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // org.json.JSONObject
    public String toString(int i) {
        try {
            return super.toString(i);
        } catch (ConcurrentModificationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cr.aho.pro15.pro81", "tstr", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
            sEnable = false;
            throw new RuntimeException(O.C("JSONObject=0x", Integer.toHexString(hashCode())), e);
        }
    }

    @Override // org.json.JSONObject
    public JSONObject accumulate(String str, Object obj) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",accumulate,");
            sb.append(str);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.accumulate(str, obj);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, double d) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",put,");
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(d);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.put(str, d);
    }

    @Override // org.json.JSONObject
    public JSONObject putOpt(String str, Object obj) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",putOpt,");
            sb.append(str);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.putOpt(str, obj);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, long j) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",put,");
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(j);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.put(str, j);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, int i) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",put,");
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(i);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.put(str, i);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, boolean z) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",put,");
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(z);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.put(str, z);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, Object obj) {
        if (sEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject=0x");
            sb.append(Integer.toHexString(hashCode()));
            sb.append(",put,");
            sb.append(str);
            traceInfo(new C1277280jEZ(StringBuilderCache.release(sb)));
        }
        return super.put(str, obj);
    }
}
