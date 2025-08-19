package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption;

import X.AbstractC1071590dso;
import X.C1068800doJ;
import X.C1071660dsv;
import X.C506600Jn5;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption.TextReadFinishPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PhotosPlayerUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.BtmFloatBarPresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class TextReadFinishPresenter extends AbstractC1071590dso {
    public boolean j;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public int f7747m;
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 56), null);
    public int k = -1;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ViewTreeObserver viewTreeObserver;
        ((C1071660dsv) this.i.getValue()).p.LJFF(getOwner(), new C506600Jn5(new ALambdaS908S0100000_24(this, 34)));
        View view = this.l;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0dsu
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int measuredHeight;
                    View view2 = this.a.l;
                    if (view2 != null) {
                        measuredHeight = view2.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                    int iDp2px = measuredHeight - UnitUtils.dp2px(18);
                    TextReadFinishPresenter textReadFinishPresenter = this.a;
                    if (textReadFinishPresenter.f7747m != iDp2px) {
                        textReadFinishPresenter.f7747m = iDp2px;
                    }
                    if (textReadFinishPresenter.f7747m <= textReadFinishPresenter.k) {
                        textReadFinishPresenter.LJJJJ();
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View rootView = LJJIJIIJI().getRootView(PhotosPlayerUIModule.class);
        if (rootView != null) {
            this.l = rootView;
        }
        this.k = ScreenUtils.getFullScreenHeight(getContext()) - BtmFloatBarPresenter.k.LIZ(getContext());
    }

    public final void LJJJJ() {
        int i;
        if (this.j) {
            return;
        }
        this.j = true;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (((C1071660dsv) this.i.getValue()).w > 0) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilder.appendParam("is_slide_down", i);
        eventMapBuilder.appendParam("pic_location", LJJIJL().getPosition() + 1);
        C1068800doJ.LJFF(eventMapBuilder, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_detail_finish", eventMapBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption.TextReadFinishPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption.TextReadFinishPresenter", "mobGraphicDetailFinish", "()V", "0");
    }
}
