package kotlin.jvm.internal;

import X.C1001400c3b;
import X.C1022180cb7;
import X.C1D5G;
import X.C20190213sX;
import X.C2190621Ahd;
import X.InterfaceC1005100c9Z;
import android.content.Context;
import android.os.Handler;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.LandInLabelPresenter;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.AdV1CardComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ALambdaS139S0101000_40 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS139S0101000_40 aLambdaS139S0101000_40, Object obj) {
        int iIntValue;
        Integer num = (Integer) obj;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 2;
        }
        final AdV1CardComponent adV1CardComponent = (AdV1CardComponent) aLambdaS139S0101000_40.l0;
        Handler handler = adV1CardComponent.B;
        final int i = aLambdaS139S0101000_40.i1;
        handler.postDelayed(new Runnable() { // from class: X.13Dp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                adV1CardComponent.LJJLIIIJLJLI(i);
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("status", "preload");
                    eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, "request_success_delay");
                    iAppLogDepend.onEventV3Map("ad_quick_slide_card_preload", eventMapBuilderNewBuilder.builder());
                }
            }
        }, iIntValue * 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS139S0101000_40 aLambdaS139S0101000_40, Object obj) {
        Throwable th = (Throwable) obj;
        C2190621Ahd c2190621Ahd = (C2190621Ahd) aLambdaS139S0101000_40.l0;
        Intrinsics.checkNotNull(th);
        c2190621Ahd.dl1(aLambdaS139S0101000_40.i1 + 1, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS139S0101000_40 aLambdaS139S0101000_40, Object obj) {
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            String string = ((Context) ((LandInLabelPresenter) aLambdaS139S0101000_40.l0).b.getValue()).getString(R.string.__res_0x7f11385a, C1001400c3b.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_hot", string, 5);
            c1022180cb7.LIZIZ = "hangout_back_to_hot_bubble";
            final LandInLabelPresenter landInLabelPresenter = (LandInLabelPresenter) aLambdaS139S0101000_40.l0;
            final int i = aLambdaS139S0101000_40.i1;
            mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.13wC
                @Override // X.InterfaceC1005100c9Z
                public final void onDismiss() {
                    C105Y.LIZ(this, "dismiss bubble");
                }

                @Override // X.InterfaceC1005100c9Z
                public final void LIZ() {
                    String value = TabLandGuideMobEvent.Click.getValue();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", C1BKR.LIZIZ.getEventType());
                    eventMapBuilderNewBuilder.appendParam(MobEventParamsKey.TransTab.getValue(), "homepage_hot");
                    eventMapBuilderNewBuilder.appendParam(MobEventParamsKey.TransType.getValue(), MobEventParamsKey.TransTypeBubble.getValue());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(value, eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobTransTapClick", "()V", "0");
                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                    if (iMPFPageAbility != null) {
                        iMPFPageAbility.jV0(new TabRouteConfig("back_hot_guide_presenter", "click_button", "LandInLabelPresenter_showBubbleIfNeed", 0));
                    }
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onShow() {
                    C105Y.LIZ(this, "show bubble");
                    landInLabelPresenter.getClass();
                    HangoutUtilsKt.LIZ().storeInt("bubble_show_times", i + 1);
                    landInLabelPresenter.getClass();
                    HangoutUtilsKt.LIZ().storeLong("last_bubble_show_time", System.currentTimeMillis());
                    String value = TabLandGuideMobEvent.Show.getValue();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", C1BKR.LIZIZ.getEventType());
                    eventMapBuilderNewBuilder.appendParam(MobEventParamsKey.TransTab.getValue(), "homepage_hot");
                    eventMapBuilderNewBuilder.appendParam(MobEventParamsKey.TransType.getValue(), MobEventParamsKey.TransTypeBubble.getValue());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(value, eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobTransTapShow", "()V", "0");
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onFail(String failMessage) {
                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show bubble error: ");
                    sb.append(failMessage);
                    C105Y.LIZ(this, StringBuilderCache.release(sb));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS139S0101000_40 aLambdaS139S0101000_40, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != -1) {
            if (iIntValue == 0) {
                C20190213sX.LIZ.getClass();
                C20190213sX.LJ("applist_permission_popup_click", TuplesKt.to("video_cnt", String.valueOf(aLambdaS139S0101000_40.i1)), TuplesKt.to("popup_cnt", String.valueOf(C20190213sX.LIZLLL())), TuplesKt.to("target", "authorize"));
            }
        } else {
            C20190213sX.LIZ.getClass();
            C20190213sX.LJ("applist_permission_popup_click", TuplesKt.to("video_cnt", String.valueOf(aLambdaS139S0101000_40.i1)), TuplesKt.to("popup_cnt", String.valueOf(C20190213sX.LIZLLL())), TuplesKt.to("target", "reject"));
        }
        Function1 function1 = (Function1) aLambdaS139S0101000_40.l0;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0101000_40(C2190621Ahd c2190621Ahd, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c2190621Ahd;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0101000_40(LandInLabelPresenter landInLabelPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = landInLabelPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0101000_40(AdV1CardComponent adV1CardComponent, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = adV1CardComponent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS139S0101000_40(int i, int i2, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.i1 = i;
        this.l0 = i2;
    }
}
