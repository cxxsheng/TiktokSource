package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.AbstractC1071370dsS;
import X.C1068800doJ;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1165904aU;
import X.C817760Vvn;
import X.InterfaceC1068150dnG;
import Y.ACListenerS37S0200000_24;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class TopSearchPresenter extends AbstractC1071370dsS {
    public final boolean h = false;
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 109), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 108), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", LJJIJL().getEventType());
        eventMapBuilderNewBuilder.appendParam("search_entrance_style", "icon");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilderNewBuilder.appendParam("enter_from", "graphic_minidetail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.TopSearchPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.TopSearchPresenter", "mobShowSearch", "()V", "0");
        ImageView imageView = (ImageView) LJJII(R.id.ka__res_0x7f0a4648);
        if (PhotosService.LIZIZ.LJJJI()) {
            imageView.setImageResource(R.drawable.__res_0x7f085bf2);
        }
        imageView.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f118448));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS37S0200000_24(this, imageView, 4));
        if (!this.h) {
            return;
        }
        ((C1071660dsv) this.j.getValue()).l.LJFF(getOwner(), new C1165904aU(new ALambdaS908S0100000_24(imageView, 56)));
    }
}
