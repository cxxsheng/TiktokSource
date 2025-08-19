package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_native_text_pre_load_opt")
/* loaded from: classes.dex */
public final class EnableNativeTextPreLoadOpt {

    @Group("不开启")
    public static final boolean DEFAULT = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final EnableNativeTextPreLoadOpt INSTANCE = new EnableNativeTextPreLoadOpt();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((EnableNativeTextPreLoadOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.EnableNativeTextPreLoadOpt$enable$2
        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
            /*
                r4 = this;
                boolean r0 = com.ss.android.ugc.aweme.setting.EnableInfiniNativeText.getEnable()
                if (r0 == 0) goto L1a
                com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
                java.lang.String r2 = "enable_native_text_pre_load_opt"
                r0 = 31744(0x7c00, float:4.4483E-41)
                r1 = 1
                boolean r0 = r3.getBooleanValue(r1, r2, r0, r1)
                if (r0 == 0) goto L1a
            L15:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                return r0
            L1a:
                r1 = 0
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.EnableNativeTextPreLoadOpt$enable$2.invoke():java.lang.Object");
        }
    });

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
