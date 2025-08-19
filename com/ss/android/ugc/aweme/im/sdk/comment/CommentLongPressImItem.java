package com.ss.android.ugc.aweme.im.sdk.comment;

import X.AbstractC1066610dkm;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLongPressImItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentLongPressImItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1066610dkm() { // from class: X.0dki
            public InterfaceC1066580dkj c;

            {
                DefaultChannelKey defaultChannelKey = DefaultChannelKey.f67default;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                InterfaceC1066580dkj interfaceC1066580dkj = this.c;
                if (interfaceC1066580dkj != null) {
                    interfaceC1066580dkj.onUnBind();
                }
            }

            @Override // X.AbstractC1066610dkm
            public final void b0() {
                IMContact iMContactLIZJ;
                SharePackage sharePackageLIZIZ;
                SharePackage sharePackageLIZIZ2;
                Bundle extras;
                InterfaceC1066590dkk interfaceC1066590dkk;
                Object obj = ((LinkedHashMap) a0().j).get(this);
                String string = null;
                if ((obj instanceof InterfaceC1066590dkk) && (interfaceC1066590dkk = (InterfaceC1066590dkk) obj) != null) {
                    iMContactLIZJ = interfaceC1066590dkk.LIZJ();
                } else {
                    iMContactLIZJ = null;
                }
                C1064820dht c1064820dht = (C1064820dht) C1065070diI.LIZ(a0(), C1064820dht.class, null);
                if (c1064820dht != null && iMContactLIZJ != null && !c1064820dht.b.contains(iMContactLIZJ)) {
                    c1064820dht.b.add(iMContactLIZJ);
                }
                IExternalContactService contactService = IMProxy.get().getContactService();
                int iLJIIJJI = Z().LJIIJJI();
                IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                AbstractC1069060doj abstractC1069060doj = a0().l;
                if (abstractC1069060doj != null) {
                    sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
                } else {
                    sharePackageLIZIZ = null;
                }
                Aweme awemeExtractAwemeFromSharePackage = iShareUtilServiceLJJJLIIL.extractAwemeFromSharePackage(sharePackageLIZIZ);
                AbstractC1069060doj abstractC1069060doj2 = a0().l;
                if (abstractC1069060doj2 != null && (sharePackageLIZIZ2 = abstractC1069060doj2.LIZIZ()) != null && (extras = sharePackageLIZIZ2.getExtras()) != null) {
                    string = extras.getString("enter_from");
                }
                contactService.LJIJJLI(iLJIIJJI, iMContactLIZJ, awemeExtractAwemeFromSharePackage, false, string, "click_share_comment", null);
            }

            @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                InterfaceC1066580dkj commentSharePanelHorSharePanelViewHolder;
                MutableLiveData<Boolean> mutableLiveData;
                IUserActiveViewModel userViewModel;
                MutableLiveData<Boolean> mutableLiveData2;
                if (!(qModel instanceof C1069070dok)) {
                    return;
                }
                C1069070dok c1069070dok = (C1069070dok) qModel;
                QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
                if (!(qModel2 instanceof CommentLongPressImModel)) {
                    return;
                }
                DialogFragment dialogFragment = null;
                AnonymousClass0248 anonymousClass0248 = (AnonymousClass0248) C1065070diI.LIZ(c1069070dok, AnonymousClass0248.class, null);
                if (anonymousClass0248 != null && (mutableLiveData = anonymousClass0248.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                    AnonymousClass0248 anonymousClass02482 = (AnonymousClass0248) C1065070diI.LIZ(c1069070dok, AnonymousClass0248.class, null);
                    if (anonymousClass02482 != null && (mutableLiveData2 = anonymousClass02482.a) != null) {
                        mutableLiveData2.setValue(Boolean.TRUE);
                    }
                    AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
                    if (abstractC1069060doj != null) {
                        dialogFragment = abstractC1069060doj.LIZLLL;
                    }
                    IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
                    if (userActiveStatusService != null && (userViewModel = userActiveStatusService.getUserViewModel(dialogFragment, UserActiveFetchScene.LONG_PRESS_PULL)) != null) {
                        userViewModel.l80(new ArrayList(C1065040diF.LIZ), UserActiveFetchScene.LONG_PRESS_PULL, 0);
                    }
                    ((ArrayList) C1065040diF.LIZ).clear();
                }
                this.b = c1069070dok;
                c0((AbstractC1069140dor) qModel2);
                CommentLongPressImModel commentLongPressImModel = (CommentLongPressImModel) qModel2;
                if (commentLongPressImModel.i == 0) {
                    commentSharePanelHorSharePanelViewHolder = new C1069500dpR();
                } else {
                    commentSharePanelHorSharePanelViewHolder = new CommentSharePanelHorSharePanelViewHolder();
                }
                this.c = commentSharePanelHorSharePanelViewHolder;
                commentSharePanelHorSharePanelViewHolder.LIZJ(commentLongPressImModel, getView(), c1069070dok);
            }
        };
    }

    public CommentLongPressImItem(int i) {
        super(i);
    }
}
