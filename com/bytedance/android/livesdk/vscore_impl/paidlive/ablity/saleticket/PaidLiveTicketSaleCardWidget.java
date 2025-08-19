package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket;

import X.AbstractC1625090sHY;
import X.C06NX;
import X.C07H1;
import X.C07NN;
import X.C07YC;
import X.C1624910sHG;
import X.C1624930sHI;
import X.C1877607Gx;
import X.C929640aBr;
import X.InterfaceC1702406ep;
import X.InterfaceC1877807Gz;
import X.InterfaceC1910407Tn;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.RoomTicketMessage;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidLiveTicketSaleCardWidget extends RoomRecyclableWidget implements InterfaceC1877807Gz {
    public final String a;
    public ViewGroup b;
    public C1877607Gx c;
    public CompositeDisposable d;
    public AbstractC1625090sHY e;
    public boolean f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42b5;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Jg();
        this.f = false;
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public PaidLiveTicketSaleCardWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidLiveTicketSaleCardWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
    }

    public final void Jg() {
        View view;
        ViewGroup viewGroup;
        View view2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        C1877607Gx c1877607Gx = this.c;
        if (c1877607Gx != null && (view2 = c1877607Gx.LIZ) != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
            viewPropertyAnimatorAnimate.setListener(null);
            viewPropertyAnimatorAnimate.cancel();
        }
        C1877607Gx c1877607Gx2 = this.c;
        if (c1877607Gx2 != null && (view = c1877607Gx2.LIZ) != null && (viewGroup = this.b) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        C1877607Gx c1877607Gx3 = this.c;
        if (c1877607Gx3 != null) {
            c1877607Gx3.LIZIZ = null;
            AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = c1877607Gx3.LIZLLL;
            if (autoFallbackHybridComponentContainer != null) {
                autoFallbackHybridComponentContainer.e = null;
                HybridCard hybridCard = autoFallbackHybridComponentContainer.c;
                if (hybridCard != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(autoFallbackHybridComponentContainer, autoFallbackHybridComponentContainer.c);
                    autoFallbackHybridComponentContainer.c.release();
                    autoFallbackHybridComponentContainer.c = null;
                }
            }
        }
        this.c = null;
        if (C07YC.LIZJ()) {
            AbstractC1625090sHY abstractC1625090sHY = this.e;
            if (abstractC1625090sHY != null && abstractC1625090sHY.LJI()) {
                abstractC1625090sHY.dismiss();
                return;
            }
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        dataCenter.lambda$put$1("data_paid_live_ticket_card_show", Boolean.FALSE);
    }

    public final void Ig() {
        View view;
        String strName;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        InterfaceC1910407Tn interfaceC1910407Tn2;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        if (this.f) {
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("visible", "false"));
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            String strName2 = null;
            if (entryLIZIZ != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
                strName = paidSceneViewEntryPv0.name();
            } else {
                strName = null;
            }
            Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ2 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
                strName2 = sceneEnum.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_EXPLAIN_CARD_SHOW_STATUS, mapMutableMapOf, null, strName, strName2, 4, null);
        }
        C1877607Gx c1877607Gx = this.c;
        if (c1877607Gx != null && (view = c1877607Gx.LIZ) != null) {
            view.animate().alpha(0.0f).setDuration(200L).setListener(new Animator.AnimatorListener() { // from class: X.07H0
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.Jg();
                }
            });
        }
        this.f = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (ViewGroup) findViewById(R.id.iwa);
    }

    @Override // X.InterfaceC1877807Gz
    public final void O4(RoomTicketMessage cardInfo) {
        C07H1 c07h1;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epOm1;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        RoomContext roomContext = getRoomContext();
        Object obj = null;
        if (roomContext != null && (interfaceC1702406epOm1 = roomContext.om1()) != null) {
            obj = (ViewModel) interfaceC1702406epOm1.getValue();
        }
        if ((obj instanceof C07H1) && (c07h1 = (C07H1) obj) != null) {
            c07h1.Yf0();
        }
    }

    @Override // X.InterfaceC1877807Gz
    public final void N1(RoomTicketMessage cardInfo) {
        String strName;
        String strName2;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        InterfaceC1910407Tn interfaceC1910407Tn2;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        C929640aBr c929640aBr = C929640aBr.LIZIZ;
        Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
        if (entryLIZIZ != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
            strName = paidSceneViewEntryPv0.name();
        } else {
            strName = null;
        }
        Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
        if (entryLIZIZ2 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
            strName2 = sceneEnum.name();
        } else {
            strName2 = null;
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_EXPLAIN_CARD_CLICK, null, null, strName, strName2, 6, null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1702406ep<ViewModel> interfaceC1702406epOm1;
        C1624910sHG c1624910sHGLIZIZ;
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        ViewGroup viewGroup;
        if (C07YC.LIZJ()) {
            if (C07YC.LIZJ() && (viewGroup = this.containerView) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup);
            }
            IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
            if (iMsgWindowService != null && (c06nxCardBuilder = iMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new ALambdaS916S0100000_32(this, 973))) != null) {
                c1624910sHGLIZIZ = c1624930sHILIZ.LIZIZ();
            } else {
                c1624910sHGLIZIZ = null;
            }
            this.e = c1624910sHGLIZIZ;
        }
        this.f = false;
        this.d = new CompositeDisposable();
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (interfaceC1702406epOm1 = roomContext.om1()) != null) {
            interfaceC1702406epOm1.LIZ(new ALambdaS887S0100000_3(this, 922));
        }
        Disposable disposableSubscribe = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("onExplainCardActivityClosed").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 923), 604));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }
}
