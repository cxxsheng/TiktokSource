package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.AbstractC1071370dsS;
import X.C1071660dsv;
import X.C1165804aT;
import X.C817760Vvn;
import Y.ACListenerS18S0200000_4;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class TopBackPresenter extends AbstractC1071370dsS {
    public final boolean h = false;
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 103), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 102), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ImageView imageView = (ImageView) LJJII(R.id.iv_back);
        if (PhotosService.LIZIZ.LJJJI()) {
            imageView.setImageResource(R.drawable.__res_0x7f085beb);
        }
        imageView.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f11841d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS18S0200000_4(imageView, this, 56));
        ((LargeScreenPageVM) this.j.getValue()).e.LIZLLL(getOwner(), new C1165804aT(new ALambdaS908S0100000_24(imageView, 49)));
        if (!this.h) {
            return;
        }
        ((C1071660dsv) this.i.getValue()).l.LJFF(getOwner(), new C1165804aT(new ALambdaS908S0100000_24(imageView, 50)));
    }
}
