package com.bytedance.android.livesdkapi.message;

import X.C1480100oVh;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public class ExternalMessageInject {
    public static final SettingKey<Boolean> LIZJ;
    public static ExternalMessageInject LIZLLL;
    public final HashMap<String, Class<? extends IBaseLiveMessage>> LIZ = new HashMap<>();
    public final HashMap<Class, IProtoDecoder> LIZIZ = new HashMap<>();

    static {
        Boolean bool = Boolean.TRUE;
        LIZJ = new SettingKey<>("live_enable_external_inject_method_check", "", bool, bool);
    }

    public static ExternalMessageInject LIZIZ() {
        if (LIZLLL == null) {
            synchronized (ExternalMessageInject.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ExternalMessageInject();
                }
            }
        }
        return LIZLLL;
    }

    public void injectMessageDecoder(Map<Class, IProtoDecoder> map) {
        this.LIZIZ.putAll(map);
    }

    public static String LIZ(String str) {
        if (str.startsWith("WebcastOpen") && LIZJ.getValue().booleanValue()) {
            return str.replace("WebcastOpen", "Webcast");
        }
        return str;
    }

    public void injectAllMessageClz(Map<String, Class<? extends IBaseLiveMessage>> map) {
        for (String str : map.keySet()) {
            this.LIZ.put(LIZ(str), map.get(str));
        }
    }

    public final void LIZJ(List<C1480100oVh> list) {
        if (list == null) {
            return;
        }
        for (C1480100oVh c1480100oVh : list) {
            HashMap<String, Class<? extends IBaseLiveMessage>> map = this.LIZ;
            String msgMethod = c1480100oVh.LIZ;
            Intrinsics.checkNotNullParameter(msgMethod, "msgMethod");
            if (StringsKt__StringsJVMKt.startsWith$default(msgMethod, "WebcastOpen", false, 2, null)) {
                msgMethod = StringsKt__StringsJVMKt.replace$default(msgMethod, "WebcastOpen", "Webcast", false, 4, (Object) null);
            }
            map.put(msgMethod, c1480100oVh.LIZIZ);
            IProtoDecoder iProtoDecoder = c1480100oVh.LIZJ;
            if (iProtoDecoder != null) {
                this.LIZIZ.put(c1480100oVh.LIZIZ, iProtoDecoder);
            }
        }
    }
}
