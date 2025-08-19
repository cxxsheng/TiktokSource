package com.bytedance.android.livesdk.vscore_impl.component.tabs.popup;

import X.AnonymousClass0701;
import X.C07JV;
import X.C07L1;
import X.C07L2;
import X.C1704406f9;
import X.C1888207Kz;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LivePagerTabsStrip;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.TabLogHelper;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiTabBubbleWidget extends LiveRecyclableWidget {
    public final TransmitHandler a;
    public C07L1 b;
    public ImageView c;
    public TextView d;
    public final String e;
    public boolean f;
    public MultiTab.Bubble g;
    public final float h;
    public final CompositeDisposable i;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3fae;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public MultiTabBubbleWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MultiTabBubbleWidget_<init>_mainHandler");
        this.a = transmitHandler;
        this.e = "live.key.KEY_LIVE_VS_MULTITAB_BUBBLE";
        this.h = 8.0f;
        this.i = new CompositeDisposable();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        LinkedList<MultiTab.Bubble> linkedList = MultiTabBubbleManager.LIZ;
        MultiTabBubbleManager.LIZIZ("onUnload");
        C07L1 c07l1 = this.b;
        if (c07l1 != null) {
            QmiHandler.removeCallbacks2(this.a, c07l1);
        }
        this.b = null;
        if (this.f) {
            MultiTabBubbleManager.LIZIZ("hide latest bubble because has been clicked");
        }
        LinkedList<MultiTab.Bubble> linkedList2 = MultiTabBubbleManager.LIZ;
        if (linkedList2 != null) {
            linkedList2.clear();
        }
        MultiTabBubbleManager.LIZ = null;
        ((LinkedHashMap) MultiTabBubbleManager.LJ).clear();
        MultiTabBubbleManager$showBubble$2$1 multiTabBubbleManager$showBubble$2$1 = MultiTabBubbleManager.LIZJ;
        if (multiTabBubbleManager$showBubble$2$1 != null) {
            QmiHandler.removeCallbacks2((Handler) MultiTabBubbleManager.LIZIZ.getValue(), multiTabBubbleManager$showBubble$2$1);
        }
        WeakReference<LivePagerTabsStrip> weakReference = MultiTabBubbleManager.LIZLLL;
        if (weakReference != null) {
            weakReference.clear();
        }
        MultiTabBubbleManager.LIZLLL = null;
        MultiTabBubbleManager.LIZIZ("manager onUnload & clear");
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView);
        this.i.clear();
    }

    /* renamed from: com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleWidget$onLoad$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C07L2, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiTabBubbleWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/vscore_impl/component/tabs/popup/ShowMultiTabPopupEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C07L2 c07l2) {
            invoke2(c07l2);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C07L2 p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((MultiTabBubbleWidget) this.receiver).onEvent(p0);
        }
    }

    public final void Ig(String hideAction) {
        boolean z;
        Intrinsics.checkNotNullParameter(hideAction, "hideAction");
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView);
        this.f = false;
        MultiTabBubbleManager.LIZJ(null, null);
        MultiTab.Bubble bubble = this.g;
        if (bubble != null) {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            if (C1704406f9.LIZIZ(dataCenter) != null) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            C1888207Kz c1888207Kz = MultiTabType.Companion;
            long showTabId = bubble.getShowTabId();
            c1888207Kz.getClass();
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_type", C1888207Kz.LIZ(showTabId).getLogParam()), TuplesKt.to("action_type", hideAction));
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                mapMutableMapOf.put("is_replay", ProfileManager.VERSION);
            }
            TabLogHelper.LIZIZ("livesdk_live_tab_bubble_disappear", mapMutableMapOf);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIIZI;
        LinkedList<MultiTab.Bubble> linkedList = MultiTabBubbleManager.LIZ;
        MultiTabBubbleManager.LIZIZ("MultiTabBubbleWidget onLoad");
        this.c = (ImageView) findViewById(R.id.nqo);
        this.d = (TextView) findViewById(R.id.crs);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C07L2.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new AnonymousClass1(this), 586)), this.i);
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJJIIZI = c07jvLJIJI.LJJIIZI()) != null) {
            interfaceC1162204ZtLJJIIZI.setValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0258  */
    /* JADX WARN: Type inference failed for: r0v64, types: [X.07L1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C07L2 r12) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleWidget.onEvent(X.07L2):void");
    }
}
