package com.ss.android.ugc.aweme.feed.widget;

import X.C06OY;
import X.C0LNJ;
import X.C0ZVG;
import X.C1214150hak;
import X.C14HE;
import X.C920003bv;
import X.C920120ZwV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC922660a0b;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveLynxDelegate;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PreviewEnterLiveEvent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveDetailAdCardWidget extends VHWidget {
    public InterfaceC922660a0b o;
    public Aweme p;
    public boolean q;
    public boolean r;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 683));

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveDetailAdCardWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.x9;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        InterfaceC922660a0b interfaceC922660a0b = this.o;
        if (interfaceC922660a0b != null) {
            interfaceC922660a0b.unbind();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        InterfaceC922660a0b interfaceC922660a0b = this.o;
        if (interfaceC922660a0b != null) {
            interfaceC922660a0b.unbind();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        EventBusWrapper.unregister(this);
        InterfaceC922660a0b interfaceC922660a0b = this.o;
        if (interfaceC922660a0b != null) {
            interfaceC922660a0b.LIZLLL();
        }
        this.q = false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        super.gi();
        C06OY c06oy = (C06OY) Nh(C06OY.class);
        if (c06oy != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
            InterfaceC922660a0b interfaceC922660a0b = this.o;
            if (interfaceC922660a0b != null) {
                interfaceC922660a0b.LIZ();
            }
            EventBusWrapper.register(this);
        }
        this.q = true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iRoundToInt;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        SearchAdLiveLynxDelegate searchAdLiveLynxDelegateLJIJ = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (ScreenUtils.getNavigationBarHeight(this.context) > 44) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = this.context;
            c14he.getClass();
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iRoundToInt);
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        if (iCommercialFlowFeedServiceLIZ != null) {
            searchAdLiveLynxDelegateLJIJ = iCommercialFlowFeedServiceLIZ.LJIJ(this.containerView);
        }
        this.o = searchAdLiveLynxDelegateLJIJ;
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null && (interfaceC1616790s4ACl1 = c0zvg.cl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 377), 148))) != null) {
            autoDispose(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 378), 148));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
    }

    @Subscribe
    public final void onClickEnterRoom(PreviewEnterLiveEvent previewEnterLiveEvent) {
        InterfaceC922660a0b interfaceC922660a0b;
        if (previewEnterLiveEvent != null) {
            if (previewEnterLiveEvent.LIZ() == -1) {
                InterfaceC922660a0b interfaceC922660a0b2 = this.o;
                if (interfaceC922660a0b2 != null) {
                    interfaceC922660a0b2.LJFF(UGCMonitor.TYPE_VIDEO);
                    return;
                }
                return;
            }
            if (previewEnterLiveEvent.LIZ() != 0 || (interfaceC922660a0b = this.o) == null) {
                return;
            }
            interfaceC922660a0b.LJFF("auto");
        }
    }

    @Subscribe
    public final void onLiveEnd(C0LNJ c0lnj) {
        if (c0lnj != null && Intrinsics.areEqual("draw", c0lnj.LIZJ) && Intrinsics.areEqual(c0lnj.LIZ, this.p)) {
            this.r = true;
            InterfaceC922660a0b interfaceC922660a0b = this.o;
            if (interfaceC922660a0b != null) {
                interfaceC922660a0b.LJ();
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        Pair<String, String> pairLJII;
        String title;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        String eventType = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.p = aweme;
        InterfaceC922660a0b interfaceC922660a0b = this.o;
        if (interfaceC922660a0b != null) {
            if (room != null) {
                title = room.getTitle();
            } else {
                title = null;
            }
            FeedParam feedParam = (FeedParam) this.s.getValue();
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            }
            interfaceC922660a0b.LIZIZ(aweme, title, eventType, new LiveDetailAdCardWidget$onBind$1(this));
        }
        InterfaceC922660a0b interfaceC922660a0b2 = this.o;
        if (interfaceC922660a0b2 != null && (pairLJII = interfaceC922660a0b2.LJII(this.p)) != null) {
            pairLJII.getFirst();
        }
    }
}
