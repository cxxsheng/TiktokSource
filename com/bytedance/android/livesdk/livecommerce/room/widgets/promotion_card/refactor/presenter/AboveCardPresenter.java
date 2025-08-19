package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C0OM5;
import X.C0OV6;
import X.C1886380z4z;
import X.C2345511Gks;
import X.C612440NtP;
import X.InterfaceC623680ORn;
import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes7.dex */
public final class AboveCardPresenter extends AbstractC623640ORj {
    public boolean c;
    public String d;
    public String e;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ((ECHotAtmosphereView) getQuery().find(R.id.oc4).view()).resetState();
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null) {
            explainCardViewModel.j.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 6));
            explainCardViewModel.x.observe(model.getLifecycleOwner(), new AObjectS71S0200000_14(explainCardViewModel, this, 1));
            explainCardViewModel.y.observe(model.getLifecycleOwner(), new AObjectS71S0200000_14(explainCardViewModel, this, 2));
            getQuery().view().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0ORV
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    AboveCardPresenter aboveCardPresenter = this.a;
                    aboveCardPresenter.c = false;
                    aboveCardPresenter.e = null;
                }
            });
        }
    }

    public final void V(final ECUIPromotion eCUIPromotion) {
        String promotionId;
        ECHotAtmosphere hotAtmosphere;
        String strRoomId;
        String strLJJIIZI;
        C0OV6 c0ov6;
        ILiveRoomInfo iLiveRoomInfo;
        Integer intOrNull;
        ECUrlModel eCUrlModel;
        if (eCUIPromotion != null && (eCUrlModel = eCUIPromotion.topIcon) != null) {
            Query queryFind = getQuery().find(R.id.oja);
            queryFind.visible();
            GenericDraweeView genericDraweeView = (GenericDraweeView) queryFind.view();
            C1886380z4z.LJII.getClass();
            ImageHelper.LIZIZ(genericDraweeView, eCUrlModel, C612440NtP.LIZIZ("goods_card_top_up_view"), null, null, null, null);
            return;
        }
        getQuery().find(R.id.oja).gone();
        Query queryFind2 = getQuery().find(R.id.oc4);
        ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) queryFind2.view();
        eCHotAtmosphereView.setDegradeModeCallback(AFLambdaS311S0000000_14.get$arr$(BuildConfig.VERSION_CODE));
        eCHotAtmosphereView.setCallback(new IHotAtmosphereViewCallback() { // from class: X.0ORN
            @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
            public final void onAtmosphereStartHide() {
                IHotAtmosphereViewCallback.DefaultImpls.onAtmosphereStartHide(this);
            }

            @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
            public final void onAttachedToWindow() {
                IHotAtmosphereViewCallback.DefaultImpls.onAttachedToWindow(this);
            }

            @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
            public final void onDetachedFromWindow() {
                IHotAtmosphereViewCallback.DefaultImpls.onDetachedFromWindow(this);
            }

            @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
            public final void onFold() {
                IHotAtmosphereViewCallback.DefaultImpls.onFold(this);
            }

            @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
            public final void LIZ(ECHotAtmosphere eCHotAtmosphere) {
                ExplainCardViewModel explainCardViewModel;
                ECUIPromotion eCUIPromotion2 = eCUIPromotion;
                if (eCUIPromotion2 != null && (explainCardViewModel = this.b) != null) {
                    String promotionId2 = eCUIPromotion2.getPromotionId();
                    C0OUP c0oupDl1 = explainCardViewModel.dl1();
                    if (c0oupDl1 != null) {
                        c0oupDl1.LJII(eCHotAtmosphere, promotionId2);
                    }
                }
            }

            @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
            public final void onSwitchType(ECHotAtmosphere eCHotAtmosphere) {
                ILiveRoomInfo iLiveRoomInfo2;
                ECUIPromotion eCUIPromotion2 = eCUIPromotion;
                if (eCUIPromotion2 != null) {
                    AboveCardPresenter aboveCardPresenter = this;
                    ExplainCardViewModel explainCardViewModel = aboveCardPresenter.b;
                    if (explainCardViewModel != null) {
                        iLiveRoomInfo2 = explainCardViewModel.d;
                    } else {
                        iLiveRoomInfo2 = null;
                    }
                    aboveCardPresenter.U(eCUIPromotion2, iLiveRoomInfo2, true);
                }
            }
        });
        if (!this.c) {
            eCHotAtmosphereView.resetState();
            queryFind2.gone();
            return;
        }
        ILiveRoomInfo iLiveRoomInfo2 = null;
        if (eCUIPromotion != null) {
            promotionId = eCUIPromotion.getPromotionId();
        } else {
            promotionId = null;
        }
        this.d = promotionId;
        if (eCUIPromotion != null && (hotAtmosphere = eCUIPromotion.getHotAtmosphere()) != null && eCUIPromotion.canShowHotAtmosphere()) {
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
            ExplainCardViewModel explainCardViewModel3 = this.b;
            if (explainCardViewModel3 != null) {
                iLiveRoomInfo2 = explainCardViewModel3.d;
            }
            U(eCUIPromotion, iLiveRoomInfo2, false);
            if (eCHotAtmosphereView.getVisibility() != 0) {
                eCHotAtmosphereView.LJ(true, false, null);
                eCHotAtmosphereView.setAlpha(0.0f);
                eCHotAtmosphereView.setVisibility(0);
                eCHotAtmosphereView.animate().cancel();
                ViewPropertyAnimator viewPropertyAnimatorAlpha = eCHotAtmosphereView.animate().alpha(1.0f);
                viewPropertyAnimatorAlpha.setDuration(160L);
                viewPropertyAnimatorAlpha.start();
            }
            eCHotAtmosphereView.setVisibleToUser(true, false);
            eCHotAtmosphereView.setHotAtmosphere(hotAtmosphere, true, false);
            return;
        }
        queryFind2.gone();
    }

    public final void U(ECUIPromotion eCUIPromotion, ILiveRoomInfo iLiveRoomInfo, boolean z) {
        Map<String, ? extends Map<String, String>> mapInvoke;
        Function0<? extends Map<String, ? extends Map<String, String>>> function0;
        if (!Intrinsics.areEqual(eCUIPromotion.getPromotionId(), this.e) || z) {
            this.e = eCUIPromotion.getPromotionId();
            ExplainCardViewModel explainCardViewModel = this.b;
            C0OV6 c0ov6 = null;
            if (explainCardViewModel != null && (function0 = explainCardViewModel.i) != null) {
                mapInvoke = function0.invoke();
            } else {
                mapInvoke = null;
            }
            ExplainCardViewModel explainCardViewModel2 = this.b;
            if (explainCardViewModel2 != null) {
                c0ov6 = explainCardViewModel2.g;
            }
            C0OM5.LJFF(iLiveRoomInfo, eCUIPromotion, c0ov6, mapInvoke);
        }
    }
}
