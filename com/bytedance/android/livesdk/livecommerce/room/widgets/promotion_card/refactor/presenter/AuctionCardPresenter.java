package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C0OPM;
import X.C0OR7;
import X.C0ORJ;
import X.C0ORK;
import X.C0ORT;
import X.C0OV6;
import X.C2345511Gks;
import X.InterfaceC623680ORn;
import Y.AObjectS152S0100000_14;
import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECAuctionStatusLayout;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.CurrentUserInfo;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes7.dex */
public final class AuctionCardPresenter extends AbstractC623640ORj {
    public C0ORK c;
    public C0ORJ d;
    public ECAuctionStatusLayout e;
    public boolean f;
    public String g;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ECAuctionStatusLayout eCAuctionStatusLayout = this.e;
        if (eCAuctionStatusLayout != null) {
            C0OR7.LIZ.LIZJ(eCAuctionStatusLayout);
        }
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        QLiveData<C0ORT<Unit>> qLiveData;
        QLiveData<ECUIPromotion> qLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && (qLiveData2 = explainCardViewModel.j) != null) {
            qLiveData2.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 7));
        }
        ExplainCardViewModel explainCardViewModel2 = this.b;
        if (explainCardViewModel2 != null && (qLiveData = explainCardViewModel2.x) != null) {
            qLiveData.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 8));
        }
    }

    public final void W(ECPromotionAuctionInfo eCPromotionAuctionInfo) {
        ECAuctionStatusLayout eCAuctionStatusLayout = (ECAuctionStatusLayout) getQuery().find(R.id.ohu).view();
        eCAuctionStatusLayout.bind(true, eCPromotionAuctionInfo, new ALambdaS288S0300000_14(eCAuctionStatusLayout, eCPromotionAuctionInfo, this, 14));
        this.e = eCAuctionStatusLayout;
        if (eCAuctionStatusLayout.LIZLLL(null)) {
            C0OR7.LIZ.LIZIZ(eCAuctionStatusLayout);
            return;
        }
        C0OR7.LIZ.LIZJ(eCAuctionStatusLayout);
        if (!eCAuctionStatusLayout.updateAuctionStateIfNeed(eCPromotionAuctionInfo)) {
            return;
        }
        W(eCPromotionAuctionInfo);
        U(eCPromotionAuctionInfo);
    }

    public final void V(ECPromotionAuctionInfo eCPromotionAuctionInfo) {
        String strRoomId;
        String strLJJIIZI;
        C0OV6 c0ov6;
        ILiveRoomInfo iLiveRoomInfo;
        Integer intOrNull;
        ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) getQuery().find(R.id.oc4).view();
        if (!this.f) {
            eCHotAtmosphereView.setVisibility(4);
            return;
        }
        eCHotAtmosphereView.LJ(true, true, null);
        ECHotAtmosphere hotAtmosphere = eCPromotionAuctionInfo.getHotAtmosphere();
        if (hotAtmosphere == null) {
            return;
        }
        String str = hotAtmosphere.num;
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() <= 0) {
            ExplainCardViewModel explainCardViewModel = this.b;
            if (explainCardViewModel != null && (iLiveRoomInfo = explainCardViewModel.d) != null) {
                strRoomId = iLiveRoomInfo.roomId();
            } else {
                strRoomId = null;
            }
            ExplainCardViewModel explainCardViewModel2 = this.b;
            if (explainCardViewModel2 != null && (c0ov6 = explainCardViewModel2.g) != null) {
                strLJJIIZI = c0ov6.LJJIIZI();
            } else {
                strLJJIIZI = null;
            }
            C2345511Gks.LIZ(strRoomId, strLJJIIZI, Action.GOODS_CARD_HOT_ATMOSPHERE_DATA_ERR, null);
        }
        if (eCHotAtmosphereView.getVisibility() != 0) {
            eCHotAtmosphereView.setVisibility(0);
            eCHotAtmosphereView.setAlpha(0.0f);
            eCHotAtmosphereView.setVisibility(0);
            eCHotAtmosphereView.animate().cancel();
            ViewPropertyAnimator viewPropertyAnimatorAlpha = eCHotAtmosphereView.animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setDuration(160L);
            viewPropertyAnimatorAlpha.start();
        }
        eCHotAtmosphereView.setVisibleToUser(true, false);
        eCHotAtmosphereView.setHotAtmosphere(hotAtmosphere, true, false);
    }

    public final void U(ECPromotionAuctionInfo eCPromotionAuctionInfo) {
        int iIntValue;
        C0OPM c0opm;
        Pair<Drawable, List<Integer>> pairLIZ;
        Drawable first;
        List<String> urlList;
        String str;
        C0OPM c0opm2;
        Pair<Drawable, List<Integer>> pairLIZ2;
        Drawable first2;
        Query queryFind = getQuery().find(R.id.ynt);
        Query queryFind2 = getQuery().find(R.id.mn9);
        queryFind2.gone();
        Query queryFind3 = getQuery().find(R.id.koh);
        Integer status = eCPromotionAuctionInfo.getStatus();
        if (status != null) {
            iIntValue = status.intValue();
        } else {
            iIntValue = 1;
        }
        if (iIntValue <= 2) {
            queryFind.textSize(0, UtilityKotlinExtentionsKt.LIZIZ(12));
            queryFind.textColorId(R.color.__res_0x7f060acb);
            queryFind3.view().setBackgroundResource(R.drawable.__res_0x7f0818c0);
            ExplainCardViewModel explainCardViewModel = this.b;
            if (explainCardViewModel != null && (c0opm2 = explainCardViewModel.B) != null && (pairLIZ2 = c0opm2.LIZ(true)) != null && (first2 = pairLIZ2.getFirst()) != null) {
                queryFind3.view().setBackground(first2);
            }
        } else {
            queryFind.textSize(0, UtilityKotlinExtentionsKt.LIZIZ(10));
            queryFind.textColorId(R.color.__res_0x7f060a5a);
            queryFind3.view().setBackgroundResource(R.drawable.__res_0x7f0818bf);
            ExplainCardViewModel explainCardViewModel2 = this.b;
            if (explainCardViewModel2 != null && (c0opm = explainCardViewModel2.B) != null && (pairLIZ = c0opm.LIZ(false)) != null && (first = pairLIZ.getFirst()) != null) {
                queryFind3.view().setBackground(first);
            }
        }
        Integer status2 = eCPromotionAuctionInfo.getStatus();
        String str2 = "";
        if (status2 != null) {
            if (status2.intValue() == 3) {
                CurrentUserInfo currentUserInfo = eCPromotionAuctionInfo.getCurrentUserInfo();
                if (currentUserInfo != null) {
                    ECUrlModel userPic = currentUserInfo.getUserPic();
                    if (userPic != null && (urlList = userPic.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                        queryFind2.visible();
                        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) queryFind2.view();
                        simpleDraweeView.getHierarchy().setRoundingParams(RoundingParams.asCircle());
                        simpleDraweeView.setImageURI(str);
                    }
                    queryFind.text(PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f11273d, currentUserInfo.getUserName()));
                    return;
                }
                String buttonLabel = eCPromotionAuctionInfo.getButtonLabel();
                if (buttonLabel != null) {
                    str2 = buttonLabel;
                }
                queryFind.text(str2);
                return;
            }
            if (status2.intValue() == 4) {
                queryFind.text(R.string.__res_0x7f112738);
                return;
            } else if (status2.intValue() == 6) {
                queryFind.text(R.string.__res_0x7f11273c);
                return;
            }
        }
        String buttonLabel2 = eCPromotionAuctionInfo.getButtonLabel();
        if (buttonLabel2 != null) {
            str2 = buttonLabel2;
        }
        queryFind.text(str2);
    }
}
