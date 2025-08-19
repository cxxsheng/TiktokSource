package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C0FEA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_exchange_answer_settings")
/* loaded from: classes13.dex */
public final class ImExchangeAnswerSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, String> LIZ;
    public static final Lazy LIZIZ;

    @JvmStatic
    public static final String LIZ() {
        Lazy lazy = LIZIZ;
        CharSequence charSequence = (CharSequence) ((Map) lazy.getValue()).get("lock_text");
        if (charSequence != null && charSequence.length() != 0) {
            return (String) ((Map) lazy.getValue()).get("lock_text");
        }
        return C0FEA.LIZ(R.string.__res_0x7f113ef6);
    }

    static {
        String strLIZ;
        String strLIZ2 = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            strLIZ = C0FEA.LIZ(R.string.__res_0x7f113ef6);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.red.ext2.ExtentionsKt", "getStringCatching", "java/lang/Throwable", ProfileManager.VERSION);
            strLIZ = "";
        }
        TuplesKt.to("lock_text", strLIZ);
        try {
            strLIZ2 = C0FEA.LIZ(R.string.__res_0x7f113ef8);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.red.ext2.ExtentionsKt", "getStringCatching", "java/lang/Throwable", ProfileManager.VERSION);
        }
        TuplesKt.to("unlock_text", strLIZ2);
        TuplesKt.to("max_count", "300");
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(696));
    }
}
