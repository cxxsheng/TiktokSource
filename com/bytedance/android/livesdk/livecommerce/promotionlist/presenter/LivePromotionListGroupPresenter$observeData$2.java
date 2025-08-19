package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC623910OSk;
import X.C0OSP;
import X.C1219070hig;
import X.C2344681GjX;
import X.C291470BNu;
import X.C623880OSh;
import X.C623920OSl;
import X.C623930OSm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.model.response.action.ECDialogData;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.view.ECHostLiveNoPromotionLayoutImpl;
import com.bytedance.android.livesdk.livecommerce.view.ECLoadingStateView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$2 extends FunctionReferenceImpl implements Function1<C2344681GjX<PageListLoadStatus>, Unit> {
    public LivePromotionListGroupPresenter$observeData$2(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "updateLoadInitialStatus", "updateLoadInitialStatus(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/model/LoadStatusWrapper;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2344681GjX<PageListLoadStatus> c2344681GjX) {
        invoke2(c2344681GjX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2344681GjX<PageListLoadStatus> c2344681GjX) {
        boolean z;
        LiveRoomParams liveRoomParams;
        String creativeId;
        String strIsOtherChannel;
        C623930OSm c623930OSm;
        String str;
        LivePromotionListGroupPresenter livePromotionListGroupPresenter = (LivePromotionListGroupPresenter) this.receiver;
        livePromotionListGroupPresenter.getClass();
        if (c2344681GjX != null) {
            int i = c2344681GjX.LIZ;
            if (i != 0 && i != 4 && i != 9) {
                z = false;
            } else {
                z = true;
            }
            int i2 = C1219070hig.LIZ[c2344681GjX.LIZIZ.ordinal()];
            ECLoadingStateView eCLoadingStateView = null;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            ECHostLiveNoPromotionLayoutImpl eCHostLiveNoPromotionLayoutImpl = livePromotionListGroupPresenter.f;
                            if (eCHostLiveNoPromotionLayoutImpl == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("noPromotionLayout");
                                eCHostLiveNoPromotionLayoutImpl = null;
                            }
                            eCHostLiveNoPromotionLayoutImpl.setVisibility(8);
                            ECLoadingStateView eCLoadingStateView2 = livePromotionListGroupPresenter.e;
                            if (eCLoadingStateView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
                                eCLoadingStateView2 = null;
                            }
                            C291470BNu.LJ(eCLoadingStateView2, (int) livePromotionListGroupPresenter.q);
                            ECLoadingStateView eCLoadingStateView3 = livePromotionListGroupPresenter.e;
                            if (eCLoadingStateView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
                                eCLoadingStateView3 = null;
                            }
                            eCLoadingStateView3.setVisibility(0);
                            ECLoadingStateView eCLoadingStateView4 = livePromotionListGroupPresenter.e;
                            if (eCLoadingStateView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
                                eCLoadingStateView4 = null;
                            }
                            eCLoadingStateView4.LIZ();
                            AbstractC623910OSk abstractC623910OSk = livePromotionListGroupPresenter.LLJJL().n;
                            if ((abstractC623910OSk instanceof C623930OSm) && (c623930OSm = (C623930OSm) abstractC623910OSk) != null && (str = c623930OSm.LIZIZ) != null) {
                                livePromotionListGroupPresenter.LLJLLL(str, false);
                                livePromotionListGroupPresenter.LLJJL().n = null;
                            }
                            livePromotionListGroupPresenter.LLJZ(false, z);
                            return;
                        }
                        return;
                    }
                    ECHostLiveNoPromotionLayoutImpl eCHostLiveNoPromotionLayoutImpl2 = livePromotionListGroupPresenter.f;
                    if (eCHostLiveNoPromotionLayoutImpl2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noPromotionLayout");
                        eCHostLiveNoPromotionLayoutImpl2 = null;
                    }
                    eCHostLiveNoPromotionLayoutImpl2.setVisibility(0);
                    ECLoadingStateView eCLoadingStateView5 = livePromotionListGroupPresenter.e;
                    if (eCLoadingStateView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
                    } else {
                        eCLoadingStateView = eCLoadingStateView5;
                    }
                    eCLoadingStateView.setVisibility(8);
                    livePromotionListGroupPresenter.LLJZ(false, false);
                    if (!EComABUtils.getAdaptProductBlockSwitch()) {
                        return;
                    }
                    livePromotionListGroupPresenter.p = true;
                    livePromotionListGroupPresenter.LLJJL().p.LJIIIZ = true;
                    return;
                }
                ECHostLiveNoPromotionLayoutImpl eCHostLiveNoPromotionLayoutImpl3 = livePromotionListGroupPresenter.f;
                if (eCHostLiveNoPromotionLayoutImpl3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noPromotionLayout");
                    eCHostLiveNoPromotionLayoutImpl3 = null;
                }
                eCHostLiveNoPromotionLayoutImpl3.setVisibility(8);
                ECLoadingStateView eCLoadingStateView6 = livePromotionListGroupPresenter.e;
                if (eCLoadingStateView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
                    eCLoadingStateView6 = null;
                }
                eCLoadingStateView6.setVisibility(8);
                if (EComABUtils.enableM3TrafficDistinguishMark() && (liveRoomParams = (LiveRoomParams) livePromotionListGroupPresenter.LLJJL().hl1().getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class))) != null && (creativeId = liveRoomParams.getCreativeId()) != null && creativeId.length() > 0 && (strIsOtherChannel = liveRoomParams.isOtherChannel()) != null && strIsOtherChannel.length() > 0) {
                    livePromotionListGroupPresenter.getQuery().find(R.id.qbp).view().setVisibility(0);
                } else {
                    livePromotionListGroupPresenter.getQuery().find(R.id.qbp).view().setVisibility(8);
                }
                livePromotionListGroupPresenter.LLJZ(true, z);
                AbstractC623910OSk abstractC623910OSk2 = livePromotionListGroupPresenter.LLJJL().n;
                if (!(abstractC623910OSk2 instanceof C623920OSl)) {
                    return;
                }
                ECDialogData eCDialogData = ((C623920OSl) abstractC623910OSk2).LIZ;
                Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
                C623880OSh.LIZ().LIZ().LIZ(livePromotionListGroupPresenter.getQContext().context(), new C0OSP("LiveList", "show_dialog", eCDialogData), null, null, null);
                livePromotionListGroupPresenter.LLJJL().n = null;
                return;
            }
            ECHostLiveNoPromotionLayoutImpl eCHostLiveNoPromotionLayoutImpl4 = livePromotionListGroupPresenter.f;
            if (eCHostLiveNoPromotionLayoutImpl4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noPromotionLayout");
                eCHostLiveNoPromotionLayoutImpl4 = null;
            }
            eCHostLiveNoPromotionLayoutImpl4.setVisibility(8);
            ECLoadingStateView eCLoadingStateView7 = livePromotionListGroupPresenter.e;
            if (eCLoadingStateView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
                eCLoadingStateView7 = null;
            }
            C291470BNu.LJ(eCLoadingStateView7, (int) livePromotionListGroupPresenter.q);
            ECLoadingStateView eCLoadingStateView8 = livePromotionListGroupPresenter.e;
            if (eCLoadingStateView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
                eCLoadingStateView8 = null;
            }
            eCLoadingStateView8.setVisibility(0);
            ECLoadingStateView eCLoadingStateView9 = livePromotionListGroupPresenter.e;
            if (eCLoadingStateView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStateView");
            } else {
                eCLoadingStateView = eCLoadingStateView9;
            }
            eCLoadingStateView.LIZIZ();
            livePromotionListGroupPresenter.LLJZ(false, z);
        }
    }
}
