package com.ss.android.ugc.aweme.dislike.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("dislike_popup_schema")
/* loaded from: classes.dex */
public final class DislikePopupSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DislikePopupSettings$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.dislike.ab.DislikePopupSettings$schema$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                return SettingsManager.getInstance().getStringValue("dislike_popup_schema", "aweme://hunter_popup/?channel=fe_lynx_dislike&bundle=pages%2Fdislike_popup%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fcontent_ecology%2Fdouyin%2Ffe_lynx_dislike%2Fpages%2Fdislike_popup%2Ftemplate.js&dynamic=1&use_gecko_first=1&popup_enter_type=bottom&close_by_gesture=1&close_by_mask=1&radius=12&height=342&dynamic=1");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dis1.ab.DislikePopupSettings$schema$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    Lazy lazy = DislikePopupSettings.LIZ;
                    callResult.value = "aweme://hunter_popup/?channel=fe_lynx_dislike&bundle=pages%2Fdislike_popup%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fcontent_ecology%2Fdouyin%2Ffe_lynx_dislike%2Fpages%2Fdislike_popup%2Ftemplate.js&dynamic=1&use_gecko_first=1&popup_enter_type=bottom&close_by_gesture=1&close_by_mask=1&radius=12&height=342&dynamic=1";
                }
                return (String) callScope.getCallResult().value;
            }
        }
    });
}
