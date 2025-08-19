package com.ss.android.ugc.aweme.payment.autolock;

import X.C03FE;
import X.C1690660tzJ;
import X.C1691240u0F;
import X.C1693640u47;
import X.C1693940u4b;
import X.C1694280u59;
import X.C1694300u5B;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.SourceType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.settings.IAPAutoUnlockSetting;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class IAPAutoUnlockComponent extends AbsFeedComponent implements JsEventSubscriber {
    public boolean j;
    public final TransmitHandler k;
    public IAPAutoUnlockViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public C1691240u0F f11521m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "IAPAutoUnlockComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventCenter.unregisterJsEventSubscriber("prepaid_card_pay_result", this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        QmiHandler.removeCallbacksAndMessages2(this.k, null);
        IAPAutoUnlockViewModel iAPAutoUnlockViewModel = this.l;
        if (iAPAutoUnlockViewModel != null) {
            iAPAutoUnlockViewModel.c.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.autolock.IAPAutoUnlockComponent.LJIIIZ():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        QmiHandler.removeCallbacksAndMessages2(this.k, null);
        IAPAutoUnlockViewModel iAPAutoUnlockViewModel = this.l;
        if (iAPAutoUnlockViewModel != null) {
            iAPAutoUnlockViewModel.c.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPAutoUnlockComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IAPAutoUnlockComponent_<init>_mHandler");
        this.k = transmitHandler;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedContext, 754));
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Object objCreateFailure;
        XReadableMap params;
        String string;
        int iHashCode;
        Integer numValueOf;
        String string2;
        PayStatus payStatus;
        Object objOpt;
        List<Integer> listEmptyList;
        String strOptString;
        NextLiveData<C1693640u47> nextLiveData;
        Integer num;
        XDynamic xDynamic;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "prepaid_card_pay_result")) {
            try {
                params = jsEvent.getParams();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.aut26.iap", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (params != null && (string = params.getString("client_extra")) != null && StringExtKt.isNotNullOrEmpty(string)) {
                final JSONObject jSONObject = new JSONObject(string);
                String strOptString2 = jSONObject.optString("container_id");
                FragmentActivity nullableActivity = getNullableActivity();
                if (nullableActivity != null) {
                    iHashCode = nullableActivity.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (!Intrinsics.areEqual(strOptString2, String.valueOf(iHashCode))) {
                    ALog.i("IAPAutoUnlockComponent", "onReceiveJsEvent, containerId is not match, skip");
                    return;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (xDynamic = params2.get("pay_code")) != null) {
                    numValueOf = Integer.valueOf(xDynamic.asInt());
                } else {
                    numValueOf = null;
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 == null || (string2 = params3.getString("pay_result")) == null) {
                    string2 = "";
                }
                JSONObject jSONObject2 = new JSONObject(string2);
                final C1693940u4b c1693940u4b = new C1693940u4b();
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    payStatus = PayStatus.SUCCESS;
                } else {
                    payStatus = PayStatus.FAILURE;
                }
                c1693940u4b.LIZ = payStatus.getType();
                c1693940u4b.LJIIZILJ = jSONObject.optString("series_id");
                c1693940u4b.LIZIZ = jSONObject.optString("aid");
                c1693940u4b.LIZJ = VideoType.SERIES.getType();
                c1693940u4b.LIZLLL = OrderType.SINGLE_CONTENT.getType();
                c1693940u4b.LJ = jSONObject.optString("container_id");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unlock_episodes");
                if (jSONArrayOptJSONArray != null) {
                    objOpt = jSONArrayOptJSONArray.opt(0);
                } else {
                    objOpt = null;
                }
                if (!(objOpt instanceof Integer) || (num = (Integer) objOpt) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(num);
                }
                Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
                c1693940u4b.LJFF = listEmptyList;
                c1693940u4b.LJIIJ = Boolean.TRUE;
                SourceType sourceType = SourceType.CLIENT_AUTO_UNLOCK;
                c1693940u4b.LJIIJJI = sourceType.getType();
                c1693940u4b.LJIIL = jSONObject.optString("product_id");
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("log_pb");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("impr_id");
                } else {
                    strOptString = null;
                }
                c1693940u4b.LJIILIIL = strOptString;
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(jSONObject.optString("aid"));
                Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
                c1693940u4b.LJIILL = listListOf;
                c1693940u4b.LJIILLIIL = jSONObject.optString("order_id");
                if (numValueOf == null || numValueOf.intValue() != 2) {
                    int iOptInt = jSONObject2.optInt("status_code", -2);
                    String strOptString3 = jSONObject2.optString("status_msg");
                    AhaUtil.Companion.getClass();
                    Json json = Json.INSTANCE;
                    HashMap map = new HashMap();
                    map.put("error_code", Integer.valueOf(iOptInt));
                    map.put("error_msg", strOptString3);
                    c1693940u4b.LJIILJJIL = json.toJson(map);
                }
                Disposable disposable = PaymentMonitor.LIZ;
                PaymentMonitor.LJIILIIL(c1693940u4b, sourceType.getType());
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    String strOptString4 = jSONObject.optString("aid");
                    String strOptString5 = jSONObject.optString("sku_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    LJJZ(strOptString4, strOptString5);
                    long jLIZLLL = ((C1694280u59) IAPAutoUnlockSetting.LIZIZ.getValue()).LIZLLL();
                    if (jLIZLLL > 0) {
                        objCreateFailure = Boolean.valueOf(QExecutor.INSTANCE.LIZIZ().postDelayed(new Runnable() { // from class: X.0u58
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                NextLiveData<C1693640u47> nextLiveData2;
                                C1691240u0F c1691240u0F = this.a.f11521m;
                                if (c1691240u0F != null && (nextLiveData2 = c1691240u0F.b) != null) {
                                    C1693940u4b c1693940u4b2 = c1693940u4b;
                                    JSONObject jSONObject3 = jSONObject;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onReceiveJsEvent, silence payment success，");
                                    sb.append(jSONObject3);
                                    ALog.i("IAPAutoUnlockComponent", StringBuilderCache.release(sb));
                                    nextLiveData2.postValue(c1693940u4b2);
                                }
                            }
                        }, jLIZLLL));
                    } else {
                        C1691240u0F c1691240u0F = this.f11521m;
                        if (c1691240u0F != null && (nextLiveData = c1691240u0F.b) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onReceiveJsEvent, silence payment success，");
                            sb.append(jSONObject);
                            ALog.i("IAPAutoUnlockComponent", StringBuilderCache.release(sb));
                            nextLiveData.postValue(c1693940u4b);
                            objCreateFailure = Unit.INSTANCE;
                        } else {
                            objCreateFailure = null;
                        }
                    }
                } else {
                    int iOptInt2 = jSONObject2.optInt("status_code", -2);
                    String strOptString6 = jSONObject2.optString("status_msg");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onReceiveJsEvent, silence payment failed, code=");
                    sb2.append(numValueOf);
                    sb2.append(", error_code=");
                    sb2.append(iOptInt2);
                    sb2.append(", error_msg=");
                    sb2.append(strOptString6);
                    ALog.e("IAPAutoUnlockComponent", StringBuilderCache.release(sb2));
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onReceiveJsEvent, parse param error: ");
                    sb3.append(thM1869exceptionOrNullimpl);
                    ALog.e("IAPAutoUnlockComponent", StringBuilderCache.release(sb3));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd A[PHI: r1
      0x00dd: PHI (r1v8 int) = (r1v7 int), (r1v18 int) binds: [B:50:0x00da, B:30:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(java.lang.String r11, java.lang.String r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.autolock.IAPAutoUnlockComponent.LJJZ(java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        com.bytedance.dux.common.live_data.NextLiveData<String> nextLiveData;
        com.bytedance.dux.common.live_data.NextLiveData<String> nextLiveData2;
        com.bytedance.dux.common.live_data.NextLiveData<C1694300u5B> nextLiveData3;
        if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(this.a.getActivityP(), getEventType())) {
            return;
        }
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            this.l = (IAPAutoUnlockViewModel) ViewModelProviders.of(nullableActivity).get(IAPAutoUnlockViewModel.class);
            this.f11521m = (C1691240u0F) ViewModelProviders.of(nullableActivity).get(C1691240u0F.class);
        }
        FragmentActivity nullableActivity2 = getNullableActivity();
        if (nullableActivity2 != null) {
            IAPAutoUnlockViewModel iAPAutoUnlockViewModel = this.l;
            if (iAPAutoUnlockViewModel != null && (nextLiveData3 = iAPAutoUnlockViewModel.f) != null) {
                nextLiveData3.observe(nullableActivity2, new C03FE(new ALambdaS506S0200000_33(nullableActivity2, this, 73)));
            }
            IAPAutoUnlockViewModel iAPAutoUnlockViewModel2 = this.l;
            if (iAPAutoUnlockViewModel2 != null && (nextLiveData2 = iAPAutoUnlockViewModel2.g) != null) {
                nextLiveData2.observe(nullableActivity2, new C03FE(new ALambdaS506S0200000_33(nullableActivity2, this, 74)));
            }
            IAPAutoUnlockViewModel iAPAutoUnlockViewModel3 = this.l;
            if (iAPAutoUnlockViewModel3 != null && (nextLiveData = iAPAutoUnlockViewModel3.h) != null) {
                nextLiveData.observe(nullableActivity2, new C03FE(new ALambdaS506S0200000_33(nullableActivity2, this, 75)));
            }
            EventCenter.registerJsEventSubscriber("prepaid_card_pay_result", this);
        }
    }
}
