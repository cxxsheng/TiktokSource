package com.ss.android.ugc.aweme.feed.adapter;

import X.AbstractC21601119Yw;
import X.C0UMS;
import X.C1025120cfr;
import X.C1027220cjF;
import X.C10787043q;
import X.C1232390i4A;
import X.C1232430i4E;
import X.C1318760kJT;
import X.C1349370l6q;
import X.C1384260m17;
import X.C1404830mYI;
import X.C14HE;
import X.C1653000t0Z;
import X.C1654600t39;
import X.C1655810t56;
import X.C1666620tMX;
import X.C1669240tQl;
import X.C1672040tVH;
import X.C1672530tW4;
import X.C19345410fZ;
import X.C19363210iR;
import X.C19452010wl;
import X.C19Z1;
import X.C2128408Fj;
import X.C21621719cq;
import X.C21629419e5;
import X.C21629519e6;
import X.C2266291DgO;
import X.C8244033v;
import X.C8339037m;
import X.C920003bv;
import X.C923530a20;
import X.C967200bAR;
import X.InterfaceC1293390jeY;
import X.InterfaceC1312030k8c;
import X.InterfaceC1384240m15;
import X.InterfaceC1384300m1B;
import X.InterfaceC1652680t03;
import X.InterfaceC1653480t1L;
import X.InterfaceC1666590tMU;
import X.InterfaceC1668770tQ0;
import X.InterfaceC1972307hG;
import X.InterfaceC2238708j8;
import X.InterfaceC916550Zqk;
import X.ViewOnTouchListenerC2204408db;
import Y.AObjectS512S0100000_33;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLabelModel;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomVideoGroupModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionGroupModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.FeedAvatarView;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lab.inner.service.IHistoryService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class FeedImageViewHolder extends BaseFeedViewHolder implements InterfaceC1384240m15, InterfaceC1653480t1L, InterfaceC1972307hG {
    public Aweme A;
    public final InterfaceC2238708j8<C21629419e5> B;
    public final String C;
    public boolean D;
    public final int E;
    public final Fragment F;
    public final int G;
    public final String H;
    public final InterfaceC1668770tQ0 I;

    /* renamed from: J, reason: collision with root package name */
    public final BaseFeedPageParams f9772J;
    public final VideoItemParams K;
    public String L;
    public final InterfaceC1384300m1B M;
    public final InterfaceC1652680t03 N;

    /* renamed from: O, reason: collision with root package name */
    public final QUIManager f9773O;
    public final QUIManager P;
    public final QUIManager Q;
    public QUIModule R;
    public FeedItemFragmentVM S;
    public C1655810t56 T;
    public long U;
    public final QUIManager V;
    public QUIModule W;
    public RelativeLayout h;
    public ViewGroup i;
    public RatingBar j;
    public TextView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public RemoteImageView f9774m;
    public TextView n;
    public FrameLayout o;
    public View p;
    public TextView q;
    public TagLayout r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f9775t;
    public LongPressLayout u;
    public LineProgressBar v;
    public ViewGroup w;
    public View x;
    public ViewGroup y;
    public final Context z;

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    public Aweme LJIILIIL() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        return this.z;
    }

    @Override // X.InterfaceC1972307hG
    public final View getCoverView() {
        return this.f9774m;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean isInDislikeMode() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageSelected() {
        this.N.onPageSelected();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final String getOriginRequestId() {
        if (TextUtils.equals(this.C, "homepage_follow")) {
            return this.L;
        }
        return "";
    }

    public final JSONObject LJIILJJIL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_photo", 1);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.fee155", "gmjob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final boolean LJIL() {
        if (ABManager.getInstance().getBooleanValue(true, "barrage_type_config_extend_image", 31744, true) && C8244033v.LIZ() && this.W != null) {
            return true;
        }
        return false;
    }

    public final void LJJIFFI() {
        String str = this.C;
        boolean z = true;
        if (this.E != 1) {
            z = false;
        }
        C923530a20.LIZ(new C1404830mYI(str, z), new C1672040tVH(this.z.hashCode()));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        if (this.N.LIZLLL()) {
            return this.N.getViewHolderType();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getWrappedOriginalAweme() {
        if (this.N.LIZLLL()) {
            return this.N.getWrappedOriginalAweme();
        }
        return getOriginalAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        this.U = System.currentTimeMillis();
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "image_resume");
        }
    }

    public final boolean LJIIZILJ() {
        if (ABManager.getInstance().getBooleanValue(true, "barrage_type_config_extend_image", 31744, true) && C8244033v.LIZ()) {
            return C8339037m.LIZ(this.K);
        }
        return this.M.LIZLLL();
    }

    public final boolean LJIJJLI() {
        if (!FamiliarTabService.INSTANCE.getLastReadDataManager().LIZIZ(this.C, getWrappedOriginalAweme().getAid()) && getViewHolderType() != 10) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        LineProgressBar lineProgressBar = this.v;
        if (lineProgressBar != null) {
            lineProgressBar.onDestroyView();
        }
        if (this.F.getActivity() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.F.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "stopPlayAnimation");
        }
        this.S.f10066m.setValue("stopPlayAnimation");
        C1318760kJT c1318760kJT2 = this.a;
        if (c1318760kJT2 != null) {
            c1318760kJT2.bl1(null, "on_image_page_unselected");
        }
        this.S.T.setValue(Boolean.FALSE);
        this.I.onViewHolderUnSelected();
    }

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
        int i;
        boolean zLJIIJJI = SplashAdServices.getSplashAdService().getPreloadManager().LJIIJJI();
        int i2 = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ && (!CommonAdDataBaseUtils.LJJJ(this.A) || CommonAdDataBaseUtils.LJJJI(this.A) || zLJIIJJI)) {
            i = -C14HE.LJ(this.F.getActivity());
        } else {
            i = 0;
        }
        int iLJII = i + C14HE.LJII(this.F.getActivity());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.bottomMargin = iLJII;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        if (this.U == -1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.U;
        this.U = -1L;
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("play_time");
        mobClickObtain.setLabelName(this.C);
        mobClickObtain.setValue(this.A.getAid());
        mobClickObtain.setExtValueLong(jCurrentTimeMillis);
        mobClickObtain.setJsonObject(LJIILJJIL());
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.C);
        eventMapBuilderNewBuilder.appendParam("group_id", this.A.getAid());
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("play_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder", "com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder", "onPause", "()V", "0");
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "image_pause");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        if (getViewHolderType() != 10) {
            C1318760kJT c1318760kJT = this.a;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Boolean.TRUE, "stopPlayAnimation");
            }
            this.S.f10066m.setValue("stopPlayAnimation");
        }
        this.M.unBind();
        this.f9773O.unbind(FeedBottomVideoGroupModule.class);
        this.Q.unbind(FeedBottomActionGroupModule.class);
        QUIModule qUIModule = this.R;
        if (qUIModule != null) {
            this.P.unbind(qUIModule.getClass());
        }
        if (LJIL()) {
            this.V.unbind(this.W.getClass());
        }
    }

    public void bindView() {
        boolean z;
        Aweme aweme;
        ImageInfo imageInfo;
        VideoItemParams videoItemParams = this.K;
        videoItemParams.LJJLIIIJJI(this.A);
        videoItemParams.LLII(this.A);
        videoItemParams.LJJLIIIJJIZ(this.E);
        videoItemParams.LJLJLLL(this.f9772J.LJIIIIZZ());
        videoItemParams.isFromPostList = this.f9772J.LJII();
        videoItemParams.LJJZZIII(this.d);
        videoItemParams.LJLLL(null);
        this.K.forwardOriginAweme = getOriginalAweme();
        VideoItemParams videoItemParams2 = this.K;
        videoItemParams2.mDataCenter = this.a;
        VideoItemParams videoItemParamsLIZ = C1666620tMX.LIZ(videoItemParams2);
        this.S.H0.setValue(videoItemParamsLIZ);
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(this.K, "video_params");
        }
        this.N.LIZIZ(this.K);
        this.M.LIZIZ(this.K);
        this.f9773O.bind(FeedBottomVideoGroupModule.class, this.K);
        this.Q.bind(FeedBottomActionGroupModule.class, this.K);
        QUIModule qUIModule = this.R;
        if (qUIModule != null) {
            this.P.bind(qUIModule.getClass(), videoItemParamsLIZ);
        }
        if (LJIL()) {
            this.V.bind(this.W.getClass(), this.K);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.bh4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (LJIIZILJ() && C19452010wl.LIZIZ.LIZLLL().LJFF()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
        }
        List<ImageInfo> imageInfos = this.A.getImageInfos();
        if (imageInfos != null && !imageInfos.isEmpty() && (imageInfo = imageInfos.get(0)) != null) {
            this.f9774m.setVisibility(0);
            this.v.startAnimation();
            FrescoHelper.LJIIJJI(imageInfo.getLabelLarge(), this.f9774m);
            FrescoHelper.LJIJ(imageInfo.getLabelLarge(), new InterfaceC916550Zqk() { // from class: X.0tMT
                @Override // X.InterfaceC916550Zqk
                public final void onFailure(Exception exc) {
                    this.LIZ.v.stopAnimation();
                }

                @Override // X.InterfaceC916550Zqk
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    this.LIZ.v.stopAnimation();
                }
            });
        }
        User author = this.A.getAuthor();
        if (author != null) {
            this.n.setText(this.z.getString(R.string.__res_0x7f113036, UserNameUtils.LIZ(author)));
            this.n.getPaint().setFakeBoldText(true);
        } else {
            this.n.setText("");
        }
        Aweme aweme2 = this.A;
        if (aweme2 != null && !aweme2.isCanPlay()) {
            this.n.setVisibility(4);
        } else {
            this.n.setVisibility(0);
        }
        C21621719cq.LJJIIJZLJL(this.A);
        this.r.setEventType(this.C);
        this.r.setVideoItemParams(this.K);
        List<AwemeLabelModel> videoLabels = this.A.getVideoLabels();
        if (!CollectionUtils.isEmpty(videoLabels)) {
            for (int i = 0; i < videoLabels.size(); i++) {
                AwemeLabelModel awemeLabelModel = videoLabels.get(i);
                if (awemeLabelModel != null && awemeLabelModel.getLabelType() == 1 && !C21629519e6.LJJJJLL(this.A) && (aweme = this.A) != null && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                    videoLabels.remove(awemeLabelModel);
                }
            }
        }
        if (RelationLabelHelper.LIZIZ(this.A)) {
            this.r.LJ(this.A, videoLabels);
        } else if (this.A.getRelationLabel() != null && this.A.getRelationLabel().getType() == 0 && this.E == 1) {
            this.r.LJFF(this.A, videoLabels, TagLayout.o);
        } else {
            this.r.LIZJ(this.A, videoLabels, TagLayout.o);
        }
        TextUtils.isEmpty(this.A.getExtra());
        this.q.setVisibility(8);
        if (this.A.getUserDigg() == 1) {
            z = true;
        } else {
            z = false;
        }
        C1318760kJT c1318760kJT2 = this.a;
        if (c1318760kJT2 != null) {
            c1318760kJT2.bl1(Boolean.valueOf(z), "update_diig_view_from_panel");
        }
        if (this.E == 1 || getViewHolderType() == 10) {
            openCleanMode(LJIJJLI());
        }
        AwemeStatus status = this.A.getStatus();
        if (status != null) {
            if (status.isReviewStatusInReviewing()) {
                this.w.setVisibility(0);
                return;
            } else {
                this.w.setVisibility(8);
                return;
            }
        }
        this.w.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Integer.valueOf(i), "holder_on_pause");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Integer.valueOf(i), "holder_on_resume");
        }
    }

    @Override // X.InterfaceC1653480t1L
    public final void LJIIJ(C1653000t0Z c1653000t0Z) {
        LongPressLayout longPressLayout;
        String str = c1653000t0Z.LIZ;
        str.getClass();
        if (str.equals("cancel_long_press_timer") && (longPressLayout = this.u) != null) {
            Worker.cancelMain(longPressLayout.y);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder
    public final void LJIIL(boolean z) {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.valueOf(z), "key_on_refresh");
        }
        this.T.f3556m.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleDoubleClick(Aweme aweme) {
        if (this.z != null && aweme != null) {
            C1318760kJT c1318760kJT = this.a;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(aweme, "handle_double_click");
            }
            this.S.B.setValue(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void openCleanMode(boolean z) {
        this.e = z;
        if (z) {
            this.h.setVisibility(4);
        } else {
            this.h.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void postEvent(Object obj) {
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        if ((obj instanceof Integer) && (interfaceC2238708j8 = this.B) != null && this.A != null) {
            Integer num = (Integer) obj;
            int iIntValue = num.intValue();
            num.intValue();
            interfaceC2238708j8.onInternalEvent(new C21629419e5(iIntValue, LJIILIIL()));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void shareComplete(ShareCompleteEvent shareCompleteEvent) {
        if (TextUtils.equals(shareCompleteEvent.enterFrom, "close_friends_moment")) {
            return;
        }
        if (TextUtils.equals(shareCompleteEvent.enterFrom, "compilation_play") && !TextUtils.equals(shareCompleteEvent.enterFrom, this.C)) {
            return;
        }
        this.S.u1.setValue(shareCompleteEvent);
    }

    public final void LJJ(View view) {
        Aweme aweme;
        int id = view.getId();
        if (id == R.id.title) {
            Aweme aweme2 = this.A;
            if (aweme2 != null && (!aweme2.isCanPlay() || this.A.isDelete())) {
                DmtToast.makeNegativeToast(this.z, R.string.__res_0x7f114dd9).show();
                return;
            }
            Aweme aweme3 = this.A;
            if (aweme3 != null && aweme3.getAuthor() != null) {
                postEvent(18);
                LJJIFFI();
                return;
            }
            return;
        }
        if (id == R.id.bh1 && (aweme = this.A) != null && !TextUtils.isEmpty(aweme.getAid())) {
            String str = String.format("https://aweme.snssdk.com/magic/page/ejs/5e6b2325ab9dd7024dd92834?appType=douyin&hide_nav_bar=1&item_id=%s", this.A.getAid());
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.z, "//webview");
            smartRouteBuildRoute.withParam("url", str);
            smartRouteBuildRoute.withParam("hide_nav_bar", true);
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void enterDislikeMode(boolean z) {
        if (z) {
            LinearLayout linearLayout = this.s;
            C2128408Fj.LIZ(linearLayout.getAlpha(), 0.0f, linearLayout);
            LinearLayout linearLayout2 = this.f9775t;
            C2128408Fj.LIZ(linearLayout2.getAlpha(), 0.0f, linearLayout2);
            FrameLayout frameLayout = this.o;
            C2128408Fj.LIZ(frameLayout.getAlpha(), 0.0f, frameLayout);
            this.D = true;
            this.h.setVisibility(4);
            return;
        }
        LinearLayout linearLayout3 = this.s;
        C2128408Fj.LIZ(linearLayout3.getAlpha(), 1.0f, linearLayout3);
        LinearLayout linearLayout4 = this.f9775t;
        C2128408Fj.LIZ(linearLayout4.getAlpha(), 1.0f, linearLayout4);
        FrameLayout frameLayout2 = this.o;
        C2128408Fj.LIZ(frameLayout2.getAlpha(), 1.0f, frameLayout2);
        if (this.D) {
            this.D = false;
        }
        this.h.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void privateFeedSuccess(C1672530tW4 c1672530tW4) {
        if (!this.A.getAid().equals(c1672530tW4.LIZIZ.getAid())) {
            return;
        }
        UrlModel urlModelLJJLIIIJLJLI = c1672530tW4.LIZ.LJJLIIIJLJLI();
        this.A.setLabelPrivate(urlModelLJJLIIIJLJLI);
        C21621719cq.LIZ(this.A, urlModelLJJLIIIJLJLI, c1672530tW4.LJ);
        this.a.bl1(c1672530tW4, "private_mode_change");
        this.T.e.setValue(c1672530tW4);
        if (!LJIIZILJ()) {
            if (SharePrefCache.inst().getIsPrivateAvailable().getCache().booleanValue() && urlModelLJJLIIIJLJLI != null && !CollectionUtils.isEmpty(urlModelLJJLIIIJLJLI.getUrlList())) {
                TagLayout tagLayout = this.r;
                Aweme aweme = this.A;
                tagLayout.LIZJ(aweme, aweme.getVideoLabels(), TagLayout.o);
                return;
            }
            this.r.LIZIZ();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1384240m15
    public final void LJI(C967200bAR c967200bAR) {
        C1384260m17 c1384260m17;
        Object obj;
        User user;
        String str = c967200bAR.LIZ;
        str.getClass();
        int i = 0;
        switch (str.hashCode()) {
            case -965749083:
                if (str.equals("dislike_user") && (user = (User) c967200bAR.LIZIZ) != null) {
                    if (!NetworkUtils.isNetworkAvailable(this.z)) {
                        DmtToast.makeNegativeToast(this.z, R.string.network_unavailable).show();
                        break;
                    } else {
                        C19363210iR.LIZIZ.LIZJ(new C19345410fZ(user.getUid(), user.getSecUid(), "", "", (Integer) (-1)));
                        EventBusWrapper.post(new C1232390i4A(user));
                        DmtToast.makeNegativeToast(this.z, R.string.__res_0x7f11b464).show();
                        break;
                    }
                }
                break;
            case 1159399990:
                if (str.equals("video_barrage_comment_item") && (obj = c967200bAR.LIZIZ) != null) {
                    InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.B;
                    if (interfaceC2238708j8 != null && this.A != null) {
                        interfaceC2238708j8.onInternalEvent(new C21629419e5(43, obj));
                    }
                    FrameLayout frameLayout = this.l;
                    if (frameLayout != null) {
                        frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.F.getResources(), R.color.ConstBGInverse));
                        break;
                    }
                }
                break;
            case 1457851406:
                if (str.equals("is_clean_mode") && (c1384260m17 = (C1384260m17) c967200bAR.LIZIZ) != null) {
                    View view = c1384260m17.LIZ;
                    if (c1384260m17.LIZIZ) {
                        i = 4;
                    }
                    view.setVisibility(i);
                    break;
                }
                break;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        boolean z;
        if (aweme == null) {
            return;
        }
        this.N.bind(aweme);
        this.M.bind(aweme);
        this.L = aweme.getRequestId();
        this.A = aweme;
        this.U = System.currentTimeMillis();
        this.h.setVisibility(0);
        bindView();
        C10787043q.LIZ(this.o);
        doAdaptation();
        this.I.LJII(this.A);
        if (TextUtils.equals(this.C, "poi_rate_list") || TextUtils.equals(this.C, "homestay_reservation_detail") || (TextUtils.equals(this.C, "poi_page") && TextUtils.equals(this.H, "rate"))) {
            z = true;
        } else {
            z = false;
        }
        if (z && !TextUtils.isEmpty(aweme.getRateScore())) {
            this.i.setVisibility(0);
            this.j.setStar(Float.valueOf(aweme.getRateScore()).floatValue());
            this.k.setText(String.format(this.z.getResources().getString(R.string.__res_0x7f116a85), aweme.getRateScore()));
        } else {
            this.i.setVisibility(8);
        }
        if (LJIIZILJ()) {
            this.i.setVisibility(8);
            this.n.setVisibility(8);
            this.r.setVisibility(8);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r9) {
        /*
            r8 = this;
            X.09BC r9 = (X.C09BC) r9
            if (r9 == 0) goto L16
            java.lang.String r2 = r9.LIZ
            r2.getClass()
            int r0 = r2.hashCode()
            r7 = 5
            r6 = 4
            r5 = 1
            r3 = 2
            r4 = 3
            r1 = 0
            switch(r0) {
                case -1618328215: goto L17;
                case -675955856: goto L4f;
                case -492284990: goto L21;
                case -162745511: goto L2b;
                case 1181771620: goto L58;
                case 1964086245: goto L61;
                default: goto L16;
            }
        L16:
            return
        L17:
            java.lang.String r0 = "video_digg"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L16
            r0 = 0
            goto L34
        L21:
            java.lang.String r0 = "video_comment_list"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L16
            r0 = 2
            goto L34
        L2b:
            java.lang.String r0 = "feed_internal_event"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L16
            r0 = 3
        L34:
            r2 = 0
            if (r0 == 0) goto L99
            if (r0 == r5) goto L76
            if (r0 == r3) goto L99
            if (r0 == r4) goto L42
            if (r0 == r6) goto L6e
            if (r0 == r7) goto L6a
            return
        L42:
            X.08j8<X.19e5> r1 = r8.B
            if (r1 == 0) goto L16
            java.lang.Object r0 = r9.LIZIZ
            if (r0 == 0) goto L4b
            r2 = r0
        L4b:
            r1.onInternalEvent(r2)
            return
        L4f:
            java.lang.String r0 = "key_last_read_view_dismiss"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            return
        L58:
            java.lang.String r0 = "video_share_click"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6e
            return
        L61:
            java.lang.String r0 = "to_profile"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6a
            return
        L6a:
            r8.LJJIFFI()
            return
        L6e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r8.postEvent(r0)
            return
        L76:
            android.widget.RelativeLayout r0 = r8.h
            r0.setVisibility(r1)
            android.widget.RelativeLayout r2 = r8.h
            float[] r1 = new float[r3]
            r1 = {x00a2: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            java.lang.String r0 = "alpha"
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r0, r1)
            r0 = 300(0x12c, double:1.48E-321)
            r2.setDuration(r0)
            r2.start()
            X.0tAx r0 = new X.0tAx
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r2, r0)
            return
        L99:
            java.lang.Object r0 = r9.LIZIZ
            if (r0 == 0) goto L9e
            r2 = r0
        L9e:
            r8.postEvent(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder.onChanged(java.lang.Object):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        AwemeStatistics statistics;
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "on_image_page_selected");
        }
        this.S.T.setValue(Boolean.TRUE);
        InterfaceC1293390jeY labService = BusinessComponentServiceUtils.getLabService();
        String aid = this.A.getAid();
        labService.getClass();
        ((IHistoryService) LocalTest.get().getInnerLabService(IHistoryService.class)).LIZIZ(aid);
        openCleanMode(LJIJJLI());
        C2266291DgO.LIZ(this.G, this.A.getAid(), 2, this.A, null, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder.2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
        C2266291DgO.LIZLLL(this.A, this.C);
        if (this.E == 1) {
            EventBusWrapper.post(new C1232430i4E(this.A));
        }
        this.v.stopAnimation();
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("show");
        mobClickObtain.setLabelName(this.C);
        mobClickObtain.setValue(this.A.getAid());
        mobClickObtain.setJsonObject(LJIILJJIL());
        MobClickHelper.onEvent(mobClickObtain);
        MobClick mobClickObtain2 = MobClick.obtain();
        mobClickObtain2.setEventName("video_play");
        mobClickObtain2.setLabelName(this.C);
        mobClickObtain2.setValue(this.A.getAid());
        mobClickObtain2.setJsonObject(LJIILJJIL());
        MobClickHelper.onEvent(mobClickObtain2);
        this.U = System.currentTimeMillis();
        Aweme aweme = this.A;
        if (aweme != null && (statistics = aweme.getStatistics()) != null && statistics.getCommentCount() == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.f9772J.LIZIZ());
            eventMapBuilderNewBuilder.appendParam("group_id", this.A.getAid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_zero_comment_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder", "com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder", "onViewHolderSelected", "(I)V", "0");
        }
        this.N.onViewHolderSelected(i);
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.0tMP] */
    public FeedImageViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
        final String str;
        QUIManager qUIManager = new QUIManager();
        this.f9773O = qUIManager;
        new QUIManager();
        QUIManager qUIManager2 = new QUIManager();
        this.P = qUIManager2;
        QUIManager qUIManager3 = new QUIManager();
        this.Q = qUIManager3;
        this.U = -1L;
        QUIManager qUIManager4 = new QUIManager();
        this.V = qUIManager4;
        BaseFeedPageParams baseFeedPageParams = videoViewHolderProducerParams.LJI;
        this.f9772J = baseFeedPageParams;
        final int iLIZ = baseFeedPageParams.LIZ();
        View view = videoViewHolderProducerParams.LIZ;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = videoViewHolderProducerParams.LIZJ;
        String strLIZIZ = baseFeedPageParams.LIZIZ();
        View.OnTouchListener onTouchListener = videoViewHolderProducerParams.LJFF;
        Fragment fragment = videoViewHolderProducerParams.LJ;
        int iLIZLLL = baseFeedPageParams.LIZLLL();
        String str2 = videoViewHolderProducerParams.LJIIJ;
        Context context = view.getContext();
        this.z = context;
        new FeedImageViewHolder_ViewBinding(this, view);
        this.p.getLayoutParams().height = (UIUtils.getScreenHeight(context) * 3) / 4;
        this.C = strLIZIZ;
        this.E = iLIZ;
        this.F = fragment;
        this.G = iLIZLLL;
        this.H = str2;
        VideoItemParams videoItemParams = new VideoItemParams();
        videoItemParams.fragment = fragment;
        videoItemParams.LJLL(iLIZLLL);
        videoItemParams.LJLIIIL(strLIZIZ);
        this.K = videoItemParams;
        if (baseFeedPageParams.LJ() != null) {
            videoItemParams.LJLILLLLZI(baseFeedPageParams.LJ());
            baseFeedPageParams.LJ().getFrom();
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        InterfaceC1384300m1B interfaceC1384300m1BLIZJ = c19452010wl.LIZLLL().LIZJ(videoViewHolderProducerParams, this);
        this.M = interfaceC1384300m1BLIZJ;
        C1654600t39.LIZ.getClass();
        InterfaceC1652680t03 interfaceC1652680t03LJIIJJI = C1349370l6q.LIZ().LJIIJJI(videoViewHolderProducerParams, this, true);
        Intrinsics.checkNotNullExpressionValue(interfaceC1652680t03LJIIJJI, "createStoryItemComponent(...)");
        this.N = interfaceC1652680t03LJIIJJI;
        this.B = interfaceC2238708j8;
        if ("upload".equals(strLIZIZ)) {
            this.C = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.n, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        this.u.setListener(new InterfaceC1312030k8c() { // from class: X.0t38
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                FeedImageViewHolder feedImageViewHolder = this.LIZ;
                int i = iLIZ;
                feedImageViewHolder.getClass();
                if (!C10W6.LJIIIZ()) {
                    CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "FeedImageViewHolder post Event");
                    EventBusWrapper.post(new C1351460lAD(true, i, feedImageViewHolder.z.hashCode()));
                }
            }
        });
        this.u.setTapListener(onTouchListener);
        this.u.setTimeInterval(C0UMS.LIZ());
        this.c = new C1025120cfr();
        FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(this.c, "FeedImageViewHolder");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        C1318760kJT c1318760kJTYk1 = C1318760kJT.Yk1(C1669240tQl.LIZ(fragment, this), fragment);
        this.a = c1318760kJTYk1;
        c1318760kJTYk1.al1("update_diig_view", this, false);
        c1318760kJTYk1.al1("video_digg", this, false);
        c1318760kJTYk1.al1("feed_internal_event", this, false);
        c1318760kJTYk1.al1("video_share_click", this, false);
        c1318760kJTYk1.al1("to_profile", this, false);
        c1318760kJTYk1.al1("video_comment_list", this, false);
        c1318760kJTYk1.al1("key_last_read_view_dismiss", this, false);
        WidgetManager widgetManagerOf = WidgetManager.of(fragment, this.l);
        this.b = widgetManagerOf;
        widgetManagerOf.setDataCenter(this.a);
        WidgetManager widgetManager = this.b;
        final String str3 = this.C;
        final AObjectS512S0100000_33 aObjectS512S0100000_33 = new AObjectS512S0100000_33(this, 7);
        str = "";
        final ?? r0 = new InterfaceC1666590tMU() { // from class: X.0tMP
            @Override // X.InterfaceC1666590tMU
            public final long getDuration() {
                return aObjectS512S0100000_33.invoke().longValue();
            }
        };
        widgetManager.bind(R.id.f6p, new AbstractC21601119Yw(str3, str, r0) { // from class: X.19Yz
            public final String i;
            public final InterfaceC1666590tMU k;

            /* renamed from: m, reason: collision with root package name */
            public C21606819aR f4520m;
            public final String n;
            public final String j = "";
            public final String l = "";

            @Override // X.AbstractC21601119Yw, X.AbstractC1330370kcC
            public final void onCreate() {
                super.onCreate();
                C1318760kJT c1318760kJT = this.d;
                c1318760kJT.al1("awesome_update_data", this, false);
                c1318760kJT.al1("awesome_update_backup_data", this, false);
            }

            @Override // X.AbstractC21601119Yw, X.C1330400kcF
            /* renamed from: LJIJI */
            public final void onChanged(C09BC c09bc) {
                this.f4520m.onChanged(c09bc);
            }

            @Override // X.AbstractC21601119Yw, X.C1330400kcF, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((C09BC) obj);
            }

            @Override // X.AbstractC21601119Yw
            public final AbstractC21601019Yv LJIJJLI(View view2) {
                C21606819aR c21606819aR = new C21606819aR(view2, this.i, this.j, this.l, this.n, this.k);
                this.f4520m = c21606819aR;
                return c21606819aR;
            }

            {
                this.i = str3;
                this.k = r0;
                this.n = str;
            }
        });
        widgetManager.bind(R.id.comment_layout, new AbstractC21601119Yw() { // from class: X.19Yx
            @Override // X.AbstractC21601119Yw, X.AbstractC1330370kcC
            public final void onCreate() {
                super.onCreate();
                C1318760kJT c1318760kJT = this.d;
                c1318760kJT.al1("awesome_update_data", this, false);
                c1318760kJT.al1("awesome_update_backup_data", this, false);
            }

            @Override // X.AbstractC21601119Yw, X.C1330400kcF
            /* renamed from: LJIJI */
            public final void onChanged(C09BC c09bc) {
                this.h.onChanged(c09bc);
            }

            @Override // X.AbstractC21601119Yw
            public final AbstractC21601019Yv LJIJJLI(View view2) {
                return new C21600919Yu(view2);
            }

            @Override // X.AbstractC21601119Yw, X.C1330400kcF, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((C09BC) obj);
            }
        });
        widgetManager.bind(R.id.w6m, new AbstractC21601119Yw() { // from class: X.19Z2
            @Override // X.AbstractC21601119Yw, X.C1330400kcF
            /* renamed from: LJIJI */
            public final void onChanged(C09BC c09bc) {
                this.h.onChanged(c09bc);
            }

            @Override // X.AbstractC21601119Yw
            public final AbstractC21601019Yv LJIJJLI(View view2) {
                return new C19Z4(view2);
            }

            @Override // X.AbstractC21601119Yw, X.C1330400kcF, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((C09BC) obj);
            }
        });
        widgetManager.bind(R.id.be5, new AbstractC21601119Yw() { // from class: X.19Yy
            @Override // X.AbstractC21601119Yw, X.AbstractC1330370kcC
            public final void onCreate() {
                super.onCreate();
                this.d.al1("awesome_update_data", this, false);
            }

            @Override // X.AbstractC21601119Yw
            public final AbstractC21601019Yv LJIJJLI(View view2) {
                return new FeedAvatarView(view2);
            }

            @Override // X.AbstractC21601119Yw, X.C1330400kcF, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((C09BC) obj);
            }

            @Override // X.AbstractC21601119Yw, X.C1330400kcF
            /* renamed from: LJIJI */
            public final void onChanged(C09BC c09bc) {
                this.h.onChanged(c09bc);
                if (c09bc == null) {
                    return;
                }
                String str4 = c09bc.LIZ;
                str4.getClass();
                if (!str4.equals("awesome_update_data")) {
                    return;
                }
                Object obj = c09bc.LIZIZ;
            }
        });
        if (interfaceC1384300m1BLIZJ.LIZLLL()) {
            interfaceC1384300m1BLIZJ.init();
            interfaceC1384300m1BLIZJ.LIZ();
        } else {
            WidgetManager widgetManager2 = this.b;
            widgetManager2.bind(R.id._4lb_res_0x7f0ac672, new C19Z1());
            widgetManager2.bind(R.id._4hy_res_0x7f0ac5e9, new AbstractC21601119Yw() { // from class: X.19Z0
                @Override // X.AbstractC21601119Yw, X.C1330400kcF
                /* renamed from: LJIJI */
                public final void onChanged(C09BC c09bc) {
                    this.h.onChanged(c09bc);
                }

                @Override // X.AbstractC21601119Yw
                public final AbstractC21601019Yv LJIJJLI(View view2) {
                    return new AbstractC21601019Yv(view2) { // from class: X.19Tn
                        public DmtTextView r;
                        public FrameLayout.LayoutParams s;

                        @Override // X.AbstractC21601019Yv
                        public final void LJIIIZ(C1318760kJT c1318760kJT) {
                        }

                        @Override // X.AbstractC21601019Yv
                        public final void LJIIJJI() {
                        }

                        @Override // X.AbstractC21601019Yv
                        public final void LIZ(VideoItemParams videoItemParams2) {
                            LJ(videoItemParams2);
                        }

                        @Override // X.AbstractC21601019Yv
                        public final void LJFF(View view3) {
                            this.k = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(this.i, R.layout.__res_0x7f0d090a);
                            if (view3 instanceof FrameLayout) {
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                this.s = layoutParams;
                                layoutParams.leftMargin = UnitUtils.dp2px(4.0d);
                                this.s.setMarginStart(UnitUtils.dp2px(4.0d));
                            }
                            this.r = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id._2zg_res_0x7f0abc0f);
                        }

                        @Override // X.AbstractC21601019Yv
                        public final C09BC LJIILLIIL(C09BC c09bc) {
                            int intValue;
                            C09BC c09bc2 = null;
                            if (c09bc == null) {
                                return null;
                            }
                            super.LJIILLIIL(c09bc);
                            if (c09bc.LIZ.equals("video_params")) {
                                HashMap map = new HashMap();
                                c09bc2 = new C09BC("uistate", map);
                                map.put("aweme_state", this.d);
                                boolean z = false;
                                if (TextUtils.equals(this.e, "homepage_follow") || C1994307ko.Yk1(this.i).isHotSpot() || ((TextUtils.equals(this.e, "homepage_hot") && this.d.isHotSearchAweme()) || ((intValue = ABManager.getInstance().getIntValue(true, "video_post_time_style", 31744, 0)) != 2 ? intValue == 1 : !TextUtils.equals(this.e, "homepage_hot")))) {
                                    z = true;
                                }
                                map.put("bind_follow_post_state", Boolean.valueOf(z));
                            }
                            return c09bc2;
                        }

                        @Override // X.AbstractC21601019Yv
                        public final void LIZLLL(C09BC c09bc) {
                            Aweme aweme;
                            if (!this.c) {
                                this.c = true;
                                View view3 = this.j;
                                if (view3 instanceof FrameLayout) {
                                    ((ViewGroup) view3).addView(this.k, this.s);
                                }
                            }
                            if (c09bc == null) {
                                return;
                            }
                            Object obj = c09bc.LIZIZ;
                            if (obj == null) {
                                obj = null;
                            }
                            HashMap map = (HashMap) obj;
                            Object obj2 = map.get("bind_follow_post_state");
                            if (obj2 != null && ((Boolean) obj2).booleanValue()) {
                                if (map.get("aweme_state") != null) {
                                    aweme = (Aweme) map.get("aweme_state");
                                } else {
                                    aweme = this.d;
                                }
                                if (aweme != null && aweme.getCreateTime() > 0) {
                                    String strLIZLLL = C207520162h.LIZLLL(aweme.getCreateTime() * 1000, this.i);
                                    if (!TextUtils.isEmpty(strLIZLLL)) {
                                        DmtTextView dmtTextView = this.r;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("· ");
                                        sb.append(strLIZLLL);
                                        dmtTextView.setText(StringBuilderCache.release(sb));
                                        ViewUtils.LJIILIIL(this.r, 0);
                                        return;
                                    }
                                    ViewUtils.LJIILIIL(this.r, 8);
                                    return;
                                }
                                ViewUtils.LJIILIIL(this.r, 8);
                                return;
                            }
                            ViewUtils.LJIILIIL(this.r, 8);
                        }
                    };
                }

                @Override // X.AbstractC21601119Yw, X.C1330400kcF, androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                    onChanged((C09BC) obj);
                }
            });
            FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
            if (familiarFeedService.getFamiliar24StoryService().LJI(this.A)) {
                QUIModule qUIModuleLJIIJ = familiarFeedService.getFamiliarStoryService().LJIIJ();
                this.R = qUIModuleLJIIJ;
                qUIManager2.init(qUIModuleLJIIJ, context);
            }
        }
        interfaceC1652680t03LJIIJJI.LJ(this.a);
        interfaceC1652680t03LJIIJJI.LIZ();
        qUIManager.init(new FeedBottomVideoGroupModule(this.C, 0, -1), context);
        this.o.addView(qUIManager.rootView());
        FeedParam feedParamLJ = baseFeedPageParams.LJ();
        String str4 = this.C;
        FeedParam feedParamLJ2 = baseFeedPageParams.LJ();
        qUIManager3.init(new FeedBottomActionGroupModule(feedParamLJ, iLIZ, str4, feedParamLJ2 != null ? feedParamLJ2.getFrom() : "", interfaceC1384300m1BLIZJ.LIZLLL(), -1, false), context);
        this.y.addView(qUIManager3.rootView());
        if (C8244033v.LIZ() && ABManager.getInstance().getBooleanValue(true, "barrage_type_config_extend_image", 31744, true)) {
            if (c19452010wl.LIZLLL().LJIIIZ(Integer.valueOf(iLIZ), Integer.valueOf(iLIZLLL), this.C)) {
                this.W = c19452010wl.LIZLLL().LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.iex));
                if (LJIL()) {
                    qUIManager4.init(this.W, context);
                }
            }
        }
        this.I = C1027220cjF.LIZIZ().getECVideoViewHolder(context, fragment, null, null, null, iLIZLLL, null, this.C, null);
        LongPressLayout longPressLayout = this.u;
        if (longPressLayout != null) {
            longPressLayout.setTimeInterval(C0UMS.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        VideoItemParams videoItemParams = this.K;
        C1025120cfr c1025120cfr = this.c;
        videoItemParams.feedItemFragment = c1025120cfr;
        this.S = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        C1025120cfr c1025120cfr2 = this.c;
        this.T = (C1655810t56) ViewModelProviders.of(c1025120cfr2, c1025120cfr2.getFactory()).get(C1655810t56.class);
        this.M.LIZJ(this.c);
        this.N.LIZJ(this.c);
        bind(aweme);
    }
}
