package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.AbstractC1071370dsS;
import X.C1068870doQ;
import X.C1070920drj;
import X.C1071640dst;
import X.C1072030dtW;
import X.InterfaceC1068150dnG;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.CmtBtnPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.CollectPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.DiggPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.SharePresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class BtmFloatBarPresenter extends AbstractC1071370dsS {
    public static final C1072030dtW k = new C1072030dtW();
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1070920drj.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 95), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 96), null);
    public final QGroupPresenter j;

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.j.unbind();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((C1071640dst) this.i.getValue()).a.LIZLLL(getOwner(), new C1068870doQ(new ALambdaS908S0100000_24(this, 44)));
    }

    public BtmFloatBarPresenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new CmtEditPresenter());
        qGroupPresenter.add(new DiggPresenter());
        qGroupPresenter.add(new CmtBtnPresenter());
        qGroupPresenter.add(new CollectPresenter());
        qGroupPresenter.add(new SharePresenter());
        if (PhotosService.LIZIZ.LJJJI()) {
            qGroupPresenter.add(new LargeScreenBtmBarPresenter());
        }
        this.j = qGroupPresenter;
    }
}
