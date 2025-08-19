package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk;

import X.C0JNM;
import X.C484670Iso;
import X.C495610JOy;
import X.C495620JOz;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SCAdFree extends ContextService<C484670Iso> {
    public static final C495610JOy Companion = new Object() { // from class: X.0JOy
    };
    public volatile boolean a;
    public volatile boolean b;
    public final Lazy c;

    public enum AdType {
        BANNER,
        VIDEO,
        INTERSTITIAL
    }

    public final void requestAdFreeOnAppLaunch() {
        BdpLogger.d("SCAdFree", "onAppLaunch");
        if (this.b) {
            BdpLogger.d("SCAdFree", "onAppLaunch return, isRequestSuccess");
        } else if (!((Boolean) this.c.getValue()).booleanValue()) {
            setRequestResult(false);
            BdpLogger.d("SCAdFree", "onAppLaunch return, host not support");
        } else {
            setRequestResult(true);
            requestAdFreeWithRetry(2, new C0JNM() { // from class: X.0JOw
                @Override // X.C0JNM
                public final void LIZ(boolean z, boolean z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAppLaunch return, requestAdFreeWithRetry, requestSuccess-->");
                    sb.append(z);
                    sb.append(", isFree-->");
                    sb.append(z2);
                    BdpLogger.d("SCAdFree", StringBuilderCache.release(sb));
                    if (z) {
                        this.LIZ.setRequestResult(z2);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SCAdFree(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.c = LazyKt__LazyJVMKt.lazy((SCAdFree$isHostSupportAdFree$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.SCAdFree$isHostSupportAdFree$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getCallResult().value = Boolean.TRUE;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                return (Boolean) callScope.getCallResult().value;
            }
        });
    }

    public final void reportAdRequestResult(int i) throws JSONException {
        EventReportService eventReportService = (EventReportService) getAppContext().getService(EventReportService.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        eventReportService.reportEvent("mp_microgame_ad_free_request", jSONObject);
    }

    public final void setRequestResult(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRequestResult -->");
        sb.append(z);
        BdpLogger.i("SCAdFree", StringBuilderCache.release(sb));
        this.a = z;
        this.b = true;
    }

    public final void requestAdFreeWithRetry(final int i, final C0JNM c0jnm) {
        if (i <= 0) {
            BdpLogger.d("SCAdFree", "requestAdFreeWithRetry, no more retry time");
            c0jnm.LIZ(false, false);
        } else {
            BdpPool.execute(new ALambdaS536S0200000_11(this, new C0JNM() { // from class: X.0JOx
                @Override // X.C0JNM
                public final void LIZ(boolean z, boolean z2) {
                    if (z) {
                        c0jnm.LIZ(true, z2);
                    } else {
                        this.requestAdFreeWithRetry(i - 1, c0jnm);
                    }
                }
            }, 102));
        }
    }

    public final boolean getIsAdFreeWithReport(AdType adType, boolean z, String adId) throws JSONException, InterruptedException {
        String launchFrom;
        String launchFrom2;
        String str;
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adId, "adId");
        boolean z2 = false;
        if (this.b) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIsAdFree return, isRequestSuccess, isAdFree-->");
            sb.append(this.a);
            BdpLogger.d("SCAdFree", StringBuilderCache.release(sb));
            z2 = this.a;
        } else if (!((Boolean) this.c.getValue()).booleanValue()) {
            setRequestResult(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getIsAdFree return, host not support, isAdFree-->");
            sb2.append(this.a);
            BdpLogger.d("SCAdFree", StringBuilderCache.release(sb2));
            z2 = this.a;
        } else {
            Object[] objArr = new Object[1];
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getIsAdFree,launchFrom -->");
            SchemaInfo schemeInfo = getAppContext().e.getSchemeInfo();
            if (schemeInfo != null) {
                launchFrom = schemeInfo.getLaunchFrom();
            } else {
                launchFrom = null;
            }
            sb3.append(launchFrom);
            objArr[0] = StringBuilderCache.release(sb3);
            BdpLogger.d("SCAdFree", objArr);
            SchemaInfo schemeInfo2 = getAppContext().e.getSchemeInfo();
            if (schemeInfo2 == null || (launchFrom2 = schemeInfo2.getLaunchFrom()) == null) {
                launchFrom2 = "";
            }
            if (Intrinsics.areEqual(launchFrom2, "live")) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                BdpPool.execute(new ALambdaS536S0200000_11(this, new C0JNM() { // from class: X.0JOv
                    @Override // X.C0JNM
                    public final void LIZ(boolean z3, boolean z4) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getIsAdFree, requestAdFreeWithRetry, requestSuccess-->");
                        sb4.append(z3);
                        sb4.append(", isFree-->");
                        sb4.append(z4);
                        BdpLogger.d("SCAdFree", StringBuilderCache.release(sb4));
                        if (z3) {
                            this.LIZ.setRequestResult(z4);
                        }
                        booleanRef.element = z4;
                        countDownLatch.countDown();
                    }
                }, 102));
                try {
                    BdpLogger.d("SCAdFree", "getIsAdFree latch await");
                    countDownLatch.await(1L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.sca41", "gisadfre3", "java/lang/InterruptedException", ProfileManager.VERSION);
                    BdpLogger.e("SCAdFree", "getIsAdFree, await interrupted");
                }
                z2 = booleanRef.element;
            }
            return z2;
        }
        if (z2 && z) {
            int i = C495620JOz.LIZ[adType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str = "interstitial";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
            } else {
                str = "banner";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad_type", str);
            jSONObject.put("ad_unit_id", adId);
            ((EventReportService) getAppContext().getService(EventReportService.class)).reportEvent("mp_microgame_ad_free_show_request", jSONObject);
        }
        return z2;
    }
}
