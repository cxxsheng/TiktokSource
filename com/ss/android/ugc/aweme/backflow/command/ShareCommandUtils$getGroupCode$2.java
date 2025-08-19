package com.ss.android.ugc.aweme.backflow.command;

import O.O;
import X.C01Z8;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getGroupCode$2", f = "ShareCommandUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ShareCommandUtils$getGroupCode$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $str;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommandUtils$getGroupCode$2(String str, Continuation<? super ShareCommandUtils$getGroupCode$2> continuation) {
        super(2, continuation);
        this.$str = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareCommandUtils$getGroupCode$2(this.$str, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        String strReplace$default;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String imGroupPasswordRegex = C01Z8.LIZIZ.LIZ.getImGroupPasswordRegex();
            try {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(imGroupPasswordRegex);
                String str = this.$str;
                if (str != null) {
                    Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str);
                    if (!matcher.find()) {
                        strReplace$default = "";
                    } else {
                        String strGroup = matcher.group();
                        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strGroup, "\n", "", false, 4, (Object) null);
                    }
                    if (strReplace$default != null) {
                        return strReplace$default;
                    }
                }
                return "";
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.com9.ShareCommandUtils$getGroupCode$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                ShareCommandUtils shareCommandUtils = ShareCommandUtils.LIZ;
                Intrinsics.checkNotNull(imGroupPasswordRegex);
                CrashlyticsWrapper.log(O.C("ShareCommandUtil group code pattern error: ", imGroupPasswordRegex));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("service", "share_group_code_error");
                    jSONObject.put("error", imGroupPasswordRegex);
                    MonitorUtils.monitorCommonLog("im_error_event", jSONObject);
                    return "";
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ShareCommandUtils", "lgrcoder", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                    return "";
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
