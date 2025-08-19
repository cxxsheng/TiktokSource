package com.ss.android.ugc.aweme.payment.feedrefresh.preload;

import X.C1690800tzX;
import X.C1692680u2Z;
import X.C1693080u3D;
import X.C1693640u47;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.payment.experiment.OtherPaymentEntBillCardExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletPaymentEntBillCardExperiment;
import com.ss.android.ugc.aweme.payment.qmodule.root.FeedPaymentAnnieXCardRootModule;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ttm.player.MediaPlayer;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IAPEntBillPreloadComponent extends AbsFeedComponent implements JsEventSubscriber {
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11528m;
    public boolean n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "IAPEntBillPreloadComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        ALog.i("IAPEntBillPreloadComponent", "onCurrentPageDataChange");
    }

    public final EntBillPreloadViewModel LJLIL() {
        return (EntBillPreloadViewModel) this.k.getValue();
    }

    public final boolean LJLJI() {
        return ArraysKt___ArraysKt.contains(FeedPaymentAnnieXCardRootModule.c, this.a.getFeedParamP().getEventType());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        this.n = true;
        this.j = false;
        EventCenter.unregisterJsEventSubscriber("onEntbillPreloadDataClear", this);
        LJLIL().bl1(false);
    }

    public final void LJJZ() throws Throwable {
        try {
            ALog.i("IAPEntBillPreloadComponent", "start checkGeckoVersion");
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            Scene scene = Scene.LYNX_TEMPLATE;
            ForestLoader.loadAsync$default(forestLoader, null, "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/entertainment/lynx/business_trading_bill_douyin/pages/block_bill/template.js", "ttnet", scene, UUID.randomUUID().toString(), null, false, AFLambdaS389S0000000_31.get$arr$(103), new ALambdaS917S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 97, null);
            ForestLoader.loadAsync$default(forestLoader, null, "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/entertainment/lynx/business_trading_bill_douyin/pages/ent_bill/template.js", "ttnet", scene, UUID.randomUUID().toString(), null, false, AFLambdaS389S0000000_31.get$arr$(104), new ALambdaS917S0100000_33(this, 515), 97, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.feedrefresh.pre1.IAPEntBillPreloadComponent", "checkGeckoVersion", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("IAPEntBillPreloadComponent", "checkGeckoVersion error", e);
        }
    }

    public final boolean LJL() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && currentAweme.isSeriesAweme()) {
            if ((PlayletPaymentEntBillCardExperiment.LIZIZ() && LJLJI()) || (PlayletPaymentEntBillCardExperiment.LIZJ() && !LJLJI())) {
                return true;
            }
            return false;
        }
        if ((OtherPaymentEntBillCardExperiment.LIZIZ() != 0 && LJLJI()) || (OtherPaymentEntBillCardExperiment.LIZ() && !LJLJI())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPEntBillPreloadComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 769));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 770));
        this.f11528m = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(662));
        this.n = true;
    }

    public final void LJLJL(C1693640u47 c1693640u47) {
        String str;
        Boolean bool;
        if (c1693640u47 == null || (str = c1693640u47.LJIIL) == null) {
            str = "";
        }
        LJLIL().bl1(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive onPaySuccess,productId = ");
        sb.append(str);
        sb.append(", isFromAd = ");
        if (c1693640u47 != null) {
            bool = c1693640u47.LJI;
        } else {
            bool = null;
        }
        sb.append(bool);
        ALog.i("IAPEntBillPreloadComponent", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "onEntbillPreloadDataClear")) {
            LJLIL().bl1(true);
            ALog.i("IAPEntBillPreloadComponent", "onReceiveJsEvent clear preload cache data");
        }
    }

    public final void LJLL(Aweme aweme) {
        boolean z;
        String str;
        VideoItemParams videoItemParams;
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        int i = 0;
        if (paymentStatusUtils.LJ(aweme) && !paymentStatusUtils.hasAwemePaid(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "buy_panel";
        } else if (C1690800tzX.LIZIZ(aweme)) {
            str = "vip_buy_panel";
        } else if (aweme != null && C1693080u3D.LJIILIIL(aweme)) {
            str = "lv_vip_buy_panel";
        } else {
            return;
        }
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        VideoItemParams videoItemParams2 = null;
        if (currentViewHolderP != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        if (C1692680u2Z.LIZ(videoItemParams) || LJL()) {
            i = 101;
        }
        if (Intrinsics.areEqual(str, "vip_buy_panel") && !LJLJI()) {
            return;
        }
        EntBillPreloadViewModel entBillPreloadViewModelLJLIL = LJLIL();
        Context context = getContext();
        String eventType = this.a.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
        if (currentViewHolderP2 != null) {
            videoItemParams2 = currentViewHolderP2.getVideoItemParams();
        }
        entBillPreloadViewModelLJLIL.dl1(i, context, aweme, videoItemParams2, eventType, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        boolean zLJIIL = this.a.feedViewPagerContext().LJIIL();
        boolean zLJIIJJI = this.a.feedViewPagerContext().LJIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrollStateChanged, currentIndex = ");
        sb.append(LJJLIL());
        sb.append(", state:");
        sb.append(i);
        sb.append(", eventType=");
        sb.append(this.a.getFeedParamP().getEventType());
        sb.append(", isDraggingDown=");
        sb.append(zLJIIJJI);
        sb.append(" isDraggingUp=");
        sb.append(zLJIIL);
        ALog.d("IAPEntBillPreloadComponent", StringBuilderCache.release(sb));
        if (i == 2) {
            LJLJJLL(LJJLIL(), getCurrentAweme());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r8) throws java.lang.Throwable {
        /*
            r7 = this;
            super.onPageSelected(r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onPageSelected, position:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", eventType="
            r1.append(r0)
            X.0tB6 r0 = r7.a
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
            java.lang.String r0 = r0.getEventType()
            r1.append(r0)
            java.lang.String r0 = ", isFirstSelect = "
            r1.append(r0)
            boolean r0 = r7.n
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IAPEntBillPreloadComponent"
            com.ss.android.agilelogger.ALog.d(r0, r1)
            boolean r0 = r7.n
            r4 = 0
            r2 = 0
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getCurrentAweme()
            if (r0 == 0) goto L100
            java.lang.String r1 = r0.getAid()
        L44:
            X.0tB6 r0 = r7.a
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5a
            boolean r0 = r7.LJLJI()
            if (r0 == 0) goto L63
        L5a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getCurrentAweme()
            r7.LJLJJLL(r8, r0)
            r7.n = r2
        L63:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getCurrentAweme()
            r3 = 1
            if (r0 == 0) goto Lec
            boolean r0 = r0.isSeriesAweme()
            if (r0 != r3) goto Lec
        L70:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.entertainment.ab.PlayletStartOptExp.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le8
            X.0tB6 r0 = r7.a
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getParamP()
            if (r0 == 0) goto Le6
            java.lang.String r1 = r0.getPreviousPage()
        L8c:
            java.lang.String r0 = "toufanglahuo"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le8
            java.util.concurrent.CopyOnWriteArrayList<X.0uCT> r0 = com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule.LIZ
            X.0u5e r1 = new X.0u5e
            r1.<init>()
            X.0tWe r0 = new X.0tWe
            r0.<init>(r1)
            com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule.LIZ(r0)
        La3:
            boolean r0 = r7.j
            if (r0 != 0) goto Le5
            kotlin.Lazy r0 = r7.l
            java.lang.Object r6 = r0.getValue()
            X.0tk6 r6 = (X.C1681230tk6) r6
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0u47> r5 = r6.b
            androidx.fragment.app.FragmentActivity r2 = r7.LJJLIIJ()
            kotlin.jvm.internal.ALambdaS897S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS897S0100000_13
            r0 = 601(0x259, float:8.42E-43)
            r1.<init>(r7, r0)
            X.03FF r0 = new X.03FF
            r0.<init>(r1)
            r5.observe(r2, r0)
            androidx.fragment.app.FragmentActivity r0 = r7.getNullableActivity()
            if (r0 == 0) goto Lde
            androidx.lifecycle.LifecycleCoroutineScope r2 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            if (r2 == 0) goto Lde
            kotlinx.coroutines.flow.MutableSharedFlow<X.0u47> r1 = r6.a
            com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillPreloadComponent$registerEvent$2$1 r0 = new com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillPreloadComponent$registerEvent$2$1
            r0.<init>(r7, r4)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onEach(r1, r0)
            kotlinx.coroutines.flow.FlowKt.launchIn(r0, r2)
        Lde:
            java.lang.String r0 = "onEntbillPreloadDataClear"
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r0, r7)
            r7.j = r3
        Le5:
            return
        Le6:
            r1 = r4
            goto L8c
        Le8:
            r7.LJJZ()
            goto La3
        Lec:
            int r0 = com.ss.android.ugc.aweme.payment.experiment.OtherPaymentEntBillCardExperiment.LIZIZ()
            if (r0 == 0) goto Le5
            com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils r1 = com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils.INSTANCE
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getCurrentAweme()
            boolean r0 = r1.isAwemeChargeContent(r0)
            if (r0 == 0) goto Le5
            goto L70
        L100:
            r1 = r4
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillPreloadComponent.onPageSelected(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL(int r5, com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L6a
            X.0tB6 r0 = r4.a
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolderP()
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.getVideoItemParams()
        Le:
            boolean r0 = X.C1692680u2Z.LIZ(r0)
            r2 = 1
            if (r0 != 0) goto L4b
            boolean r0 = r4.LJL()
            if (r0 != 0) goto L4b
            X.0tB6 r0 = r4.a
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "playlet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L37
            X.0tB6 r0 = r4.a
            android.app.Activity r0 = r0.getActivityP()
            boolean r0 = r0 instanceof X.InterfaceC1129310fNu
            if (r0 == 0) goto L6b
        L37:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.experiment.PlayletInnerPaymentEntBillPageExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6b
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.PlayletPaymentEntBillCardExperiment.LIZ()
            if (r0 != 0) goto L6b
        L4b:
            kotlin.Lazy r0 = r4.f11528m
            java.lang.Object r0 = r0.getValue()
            X.0u7Z r0 = (X.C1695780u7Z) r0
            if (r0 == 0) goto L6a
            int r0 = r0.LIZJ()
            if (r0 <= 0) goto L6a
            boolean r0 = r4.LJLJI()
            if (r0 == 0) goto Lc2
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.PlayletPaymentEntBillCardExperiment.LIZIZ()
            if (r0 != 0) goto Lc2
            r4.LJLL(r6)
        L6a:
            return
        L6b:
            X.0tB6 r0 = r4.a
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "others_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La4
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.payment.experiment.EntBillSmartPreloadExperiments.LIZ
            java.lang.Object r0 = r3.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == r2) goto L98
            java.lang.Object r0 = r3.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto La4
        L98:
            java.lang.Object r0 = r3.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L4b
        La4:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.experiment.EntBillContainerOpt.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4b
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.experiment.PlayletInnerEntBillUsePopupInject.LIZ
            java.lang.String r0 = r4.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.PlayletInnerEntBillUsePopupInject.LIZ(r0)
            if (r0 == 0) goto L6a
            goto L4b
        Lbf:
            r0 = 0
            goto Le
        Lc2:
            X.0tB6 r0 = r4.a
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r1 = r0.feedDataContext()
            int r0 = r5 + (-1)
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r1.getItem(r0)
            X.0tB6 r0 = r4.a
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r1 = r0.feedDataContext()
            int r0 = r5 + 1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getItem(r0)
            if (r3 == 0) goto Lde
            if (r0 != 0) goto Le0
        Lde:
            r4.n = r2
        Le0:
            r4.LJLL(r6)
            r4.LJLL(r3)
            r4.LJLL(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillPreloadComponent.LJLJJLL(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
