package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload;

import X.C07NN;
import X.C07O1;
import X.C07UY;
import X.C07VH;
import X.C07W6;
import X.C1538300q1Z;
import X.InterfaceC1483040oaR;
import X.InterfaceC1484020oc1;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes26.dex */
public final class PaidOpenSchemaWithDataAbility implements C07O1, C07VH {
    public final IPaidScope a;
    public final CoroutineScope b;
    public final CoroutineScope c;
    public Uri d;
    public HybridDialog e;
    public C07W6 f;
    public final Lazy g;
    public final Lazy h;
    public final PaidOpenSchemaWithDataAbility$annieLiveDialogCommonLifeCycle$1 i;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i(LIZIZ(), "onStart");
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidOpenSchemaWithDataAbility[");
        sb.append(this.a.getPaidSceneViewEntry());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C07O1
    public final void Cd(C07W6 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new PaidOpenSchemaWithDataAbility$openWithData$1(this, info, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.PaidOpenSchemaWithDataAbility$annieLiveDialogCommonLifeCycle$1] */
    public PaidOpenSchemaWithDataAbility(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this.c = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.d = uri;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(380));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(379));
        this.i = new CommonLifecycle() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.PaidOpenSchemaWithDataAbility$annieLiveDialogCommonLifeCycle$1
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLynxFirstScreen() {
                Map<String, Object> mapYb;
                String strLIZIZ;
                View hybridView;
                super.onLynxFirstScreen();
                String strLIZIZ2 = this.LIZ.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLynxFirstScreen start for ");
                sb.append(this.LIZ.f);
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb));
                PaidOpenSchemaWithDataAbility paidOpenSchemaWithDataAbility = this.LIZ;
                C07W6 c07w6 = paidOpenSchemaWithDataAbility.f;
                if (c07w6 != null) {
                    C07UY c07uy = (C07UY) C07NN.LIZIZ(paidOpenSchemaWithDataAbility.a).Kg(C07UY.class);
                    if (c07uy != null && (mapYb = c07uy.yb(c07w6.LIZJ, c07w6.LIZIZ, c07w6.LIZLLL)) != null) {
                        String strLIZIZ3 = paidOpenSchemaWithDataAbility.LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onLynxFirstScreen start find preload data for ");
                        sb2.append(paidOpenSchemaWithDataAbility.f);
                        sb2.append('}');
                        ALogger.i(strLIZIZ3, StringBuilderCache.release(sb2));
                        Object obj = mapYb.get("inj_status_msg");
                        if (obj == null) {
                            obj = "no_status_msg";
                        }
                        try {
                            GsonUtil.LIZ.getClass();
                            strLIZIZ = GsonUtil.LIZIZ(mapYb);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.com.pre1.PaidOpenSchemaWithDataAbility$annieLiveDialogCommonLifeCycle$1", "onLynxFirstScreen", "java/lang/Exception", ProfileManager.VERSION);
                            String strLIZIZ4 = paidOpenSchemaWithDataAbility.LIZIZ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onLynxFirstScreen2 update Json error,");
                            sb3.append(e);
                            ALogger.e(strLIZIZ4, StringBuilderCache.release(sb3));
                            strLIZIZ = "";
                        }
                        if (strLIZIZ.length() > 0) {
                            HybridDialog hybridDialog = paidOpenSchemaWithDataAbility.e;
                            if (hybridDialog != null && (hybridView = hybridDialog.getHybridView()) != null && (hybridView instanceof LynxView)) {
                                ((LynxView) hybridView).updateData(strLIZIZ);
                            }
                            ALogger.i(paidOpenSchemaWithDataAbility.LIZIZ(), "onLynxFirstScreen2 update Json data Compleeeeeeeeeeeeete, clientDataStatusMsg = " + obj);
                        }
                        if (mapYb.isEmpty() || !mapYb.containsKey("inj_code") || Intrinsics.areEqual(mapYb.get("inj_code"), "0")) {
                            ALogger.i(paidOpenSchemaWithDataAbility.LIZIZ(), "onLynxFirstScreen2 update Json data, but clientDataStatus 0, clientDataStatusMsg = " + obj);
                        }
                    } else {
                        ALogger.i(paidOpenSchemaWithDataAbility.LIZIZ(), "onLynxFirstScreen2 update Json data false, null entBillParam");
                    }
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS329S0000000_31.get$arr$(76));
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInit(C1538300q1Z annieContext) {
                AnnieXLiveContext annieXLiveContext;
                Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                super.onInit(annieContext);
                String strLIZIZ = this.LIZ.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInit annieContext:");
                sb.append(annieContext);
                sb.append(" globalProps:");
                Map<String, Object> globalProps = null;
                if ((annieContext instanceof AnnieXLiveContext) && (annieXLiveContext = (AnnieXLiveContext) annieContext) != null) {
                    globalProps = annieXLiveContext.getGlobalProps();
                }
                sb.append(globalProps);
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                super.onPrepareInitDataStart(scheme, fallbackUrl, z);
                ALogger.i(this.LIZ.LIZIZ(), "onPrepareInitDataStart");
            }
        };
    }

    public static Object LIZ(String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService != null) {
            iExternalBrowserService.initAnnie();
        }
        IExternalBrowserService iExternalBrowserService2 = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService2 != null) {
            Boxing.boxBoolean(iExternalBrowserService2.initAnnieXCardLiveEnv());
        }
        ((InterfaceC1484020oc1) Annie.LJIIIZ(InterfaceC1484020oc1.class, "webcast")).LJIILL(str, new InterfaceC1483040oaR() { // from class: X.020B
            @Override // X.InterfaceC1483040oaR
            public final void onSuccess(String str2) {
                if (str2 != null && str2.length() != 0) {
                    Continuation<String> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(str2);
                    continuation2.resumeWith(str2);
                } else {
                    Continuation<String> continuation3 = safeContinuation;
                    Object objCreateFailure = ResultKt.createFailure(new RuntimeException("annie convert success with null"));
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation3.resumeWith(objCreateFailure);
                }
            }

            @Override // X.InterfaceC1483040oaR
            public final void onFail(int i, String str2) {
                Continuation<String> continuation2 = safeContinuation;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('_');
                sb.append(str2);
                Object objCreateFailure = ResultKt.createFailure(new RuntimeException(StringBuilderCache.release(sb)));
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r14, java.lang.String r15, kotlin.coroutines.Continuation<? super android.net.Uri> r16) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.PaidOpenSchemaWithDataAbility.LIZJ(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
