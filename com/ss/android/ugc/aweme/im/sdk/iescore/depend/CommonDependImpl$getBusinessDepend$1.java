package com.ss.android.ugc.aweme.im.sdk.iescore.depend;

import X.C1866710yZG;
import X.InterfaceC20399514lC;
import Y.AConsumerS128S0100000_41;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class CommonDependImpl$getBusinessDepend$1 implements InterfaceC20399514lC {
    @Override // X.InterfaceC20399514lC
    public final void LIZIZ() {
        Observable.just("").subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS392S0000000_34.get$arr$(247), 29), new AConsumerS128S0100000_41(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.iescore.depend.CommonDependImpl$getBusinessDepend$1$uploadAlog$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CrashlyticsWrapper.catchException(new RuntimeException(th));
                return Unit.INSTANCE;
            }
        }, 29));
    }

    @Override // X.InterfaceC20399514lC
    public final void LIZ(String str, String str2) throws JSONException {
        if (((Set) IMEnsureNotReachBanListSetting.LIZ.getValue()).contains(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureNotReachHere errorType:");
            sb.append(str);
            sb.append(",not report");
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ensureNotReachHere errorType:");
        sb2.append(str);
        sb2.append(",errorMsg:");
        sb2.append(str2);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_desc", str);
        jSONObject.put("error_msg", str2);
        jSONObject.put("error_stack", Log.getStackTraceString(new Throwable()));
        C1866710yZG.LJI("im_ensure_not_reach", jSONObject);
        LIZIZ();
    }
}
