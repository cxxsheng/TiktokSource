package com.ss.android.ugc.aweme.profile.panda.network;

import X.C395270FVa;
import X.C411430Fxy;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class PandaNetworkKt {
    public static final IPandaNetResult LIZJ(Object obj, String str) {
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Res Data Type is ");
            sb.append(str);
            sb.append(", which is unexpected");
            return new PandaNetResTypeNotMatchException(StringBuilderCache.release(sb));
        }
        return new UserDefineNotSuccessException("Please Check Res Data");
    }

    public static final <Req extends C411430Fxy, Res> void LIZ(Req reqParam, PandaNetApi api, Function1<? super PandaNetWithReqParam<Req, Res>, Unit> workBlock) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(workBlock, "workBlock");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C395270FVa(CoroutineExceptionHandler.Key, api))), null, null, new PandaNetworkKt$callProfileApiV2$3(workBlock, reqParam, api, null), 3, null);
    }

    public static final void LIZLLL(C411430Fxy reqParam, PandaNetApi api, Throwable throwable) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ArrayList<String> arrayList = ProfileNetworkBanReportConfigSettings.LIZ;
        String source = api.name();
        Intrinsics.checkNotNullParameter(source, "source");
        if (((List) ProfileNetworkBanReportConfigSettings.LIZIZ.getValue()).contains(source)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("api", api.name());
        eventMapBuilderNewBuilder.appendParam("source", reqParam.LIZ);
        eventMapBuilderNewBuilder.appendParam("err_name", throwable.getClass().getSimpleName());
        eventMapBuilderNewBuilder.appendParam("message", throwable.getMessage());
        String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(throwable);
        String strSubstring = strStackTraceToString.substring(0, Math.min(1024, strStackTraceToString.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        eventMapBuilderNewBuilder.appendParam("stack_trace", strSubstring);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_network_request_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt", "com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt", "reportRequestFail", "(Lcom/ss/android/ugc/aweme/profile/panda/network/BasePandaNetReqParam;Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetApi;Ljava/lang/Throwable;)V", ProfileManager.VERSION);
    }

    public static final void LJ(C411430Fxy reqParam, PandaNetApi api, long j) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(api, "api");
        ArrayList<String> arrayList = ProfileNetworkBanReportConfigSettings.LIZ;
        String source = api.name();
        Intrinsics.checkNotNullParameter(source, "source");
        if (((List) ProfileNetworkBanReportConfigSettings.LIZIZ.getValue()).contains(source)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("api", api.name());
        eventMapBuilderNewBuilder.appendParam("source", reqParam.LIZ);
        eventMapBuilderNewBuilder.appendParam("cost_time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_network_request_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt", "com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt", "reportRequestSuccess", "(Lcom/ss/android/ugc/aweme/profile/panda/network/BasePandaNetReqParam;Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetApi;J)V", ProfileManager.VERSION);
    }
}
