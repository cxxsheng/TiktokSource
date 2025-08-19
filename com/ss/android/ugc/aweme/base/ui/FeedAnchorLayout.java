package com.ss.android.ugc.aweme.base.ui;

import X.AbstractC1680290tia;
import X.AbstractC21596919Xg;
import X.C0UR3;
import X.C0XNL;
import X.C1025120cfr;
import X.C1031890cqm;
import X.C1080250e6m;
import X.C1317804yz;
import X.C1317904z0;
import X.C1318760kJT;
import X.C1672400tVr;
import X.C1680320tid;
import X.C16B6;
import X.C16CL;
import X.C16L2;
import X.C19512111Fk;
import X.C19KP;
import X.C19L5;
import X.C19WJ;
import X.C19WK;
import X.C19Y0;
import X.C19Y1;
import X.C19Y2;
import X.C19Y3;
import X.C19Y4;
import X.C19Y5;
import X.C19Y6;
import X.C19Y7;
import X.C19Y9;
import X.C19YB;
import X.C19YC;
import X.C19YD;
import X.C19YF;
import X.C19YG;
import X.C19YH;
import X.C19YI;
import X.C19YJ;
import X.C19YK;
import X.C19YL;
import X.C19YM;
import X.C19YN;
import X.C19YO;
import X.C19YP;
import X.C19YR;
import X.C19YS;
import X.C19YT;
import X.C19YU;
import X.C19YV;
import X.C19YW;
import X.C19YX;
import X.C2131108Gk;
import X.C21596719Xe;
import X.C21598519Xw;
import X.C21629419e5;
import X.C550590Lbq;
import X.C773920UHj;
import X.InterfaceC21598119Xs;
import X.InterfaceC2238708j8;
import Y.AOSubscribeS200S0300000_42;
import Y.AObjectS135S0000000_44;
import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService;
import com.bytedance.android.gamecp.base.core.service.OnGameDetailPageHeightChangeListener;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.ab.AnchorInflateOpt;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.base.ui.FollowNewFeedAnchorStyleAdaptation;
import com.ss.android.ugc.aweme.base.ui.anchor.ArticleFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.BrandWikiAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.FeedPaidLiveAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.GameFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.MixedVideoFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedsAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.SoloKtvFeedAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.UGFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.VenusFeedsAnchorInfo;
import com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare.PublicWelfareFeedsAnchor;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.ShoppingAnchorServiceDowngradeImpl;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.anchor.FilmFeedAnchor;
import com.ss.android.ugc.aweme.feed.anchor.ImageTemplateFeedAnchor;
import com.ss.android.ugc.aweme.feed.anchor.MusicPlaylistFeedsAnchorInfo;
import com.ss.android.ugc.aweme.feed.anchor.VideoDiaryAnchor;
import com.ss.android.ugc.aweme.feed.anchor.XiguaFeedAnchor;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.feed.utils.FeedAnchorState;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.template.ToolsTemplateServiceImpl;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class FeedAnchorLayout extends C16L2 implements View.OnClickListener {
    public static final /* synthetic */ int B = 0;
    public final C19L5 A;
    public AbstractC21596919Xg k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f8668m;
    public DmtTextView n;
    public DmtTextView o;
    public ImageView p;
    public ImageView q;
    public InterfaceC21598119Xs r;
    public InterfaceC2238708j8<C21629419e5> s;

    /* renamed from: t, reason: collision with root package name */
    public C1318760kJT f8669t;
    public VideoItemParams u;
    public String v;
    public OnShowHeightChangeListener w;
    public View.OnClickListener x;
    public QUIModuleBusinessScene y;
    public QUIModuleBusinessScene z;

    public C16B6 getAnchorMobParams() {
        return new C16B6(this.y, this.v);
    }

    private OnShowHeightChangeListener getOnShowHeightChangeListener() {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        VideoItemParams videoItemParams = this.u;
        if (videoItemParams != null && (contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate) != null) {
            return contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(new AObjectS135S0000000_44(5));
        }
        return this.w;
    }

    public OnShowHeightChangeListener getGameCPOnShowHeightChangeListener() {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        VideoItemParams videoItemParams = this.u;
        if (videoItemParams != null && (contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate) != null) {
            return contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(new AObjectS135S0000000_44(4));
        }
        return this.w;
    }

    public final void LJIILL() {
        MiniappFeedsAnchorInfo miniappFeedsAnchorInfo;
        Aweme aweme;
        AnchorInfo anchorInfo;
        InterfaceC21598119Xs interfaceC21598119Xs = this.r;
        if ((interfaceC21598119Xs instanceof BaseFeedsAnchor) && ((BaseFeedsAnchor) interfaceC21598119Xs).a.getGlobalVisibleRect(new Rect())) {
            InterfaceC21598119Xs interfaceC21598119Xs2 = this.r;
            if (interfaceC21598119Xs2 instanceof OtherAnchor) {
                ((OtherAnchor) interfaceC21598119Xs2).LJJJLIIL("mp_show");
            }
            InterfaceC21598119Xs interfaceC21598119Xs3 = this.r;
            if ((interfaceC21598119Xs3 instanceof MiniappFeedsAnchorInfo) && (aweme = (miniappFeedsAnchorInfo = (MiniappFeedsAnchorInfo) interfaceC21598119Xs3).l) != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                Integer type = anchorInfo.getType();
                int type2 = AnchorBusinessType.MICRO_APP.getTYPE();
                if (type != null && type.intValue() == type2) {
                    miniappFeedsAnchorInfo.LJJIIJZLJL();
                }
            }
            InterfaceC21598119Xs interfaceC21598119Xs4 = this.r;
            if (interfaceC21598119Xs4 instanceof ArticleFeedsAnchorInfo) {
                ((C19KP) ((ArticleFeedsAnchorInfo) interfaceC21598119Xs4).z.getValue()).LIZJ();
            }
        }
    }

    public final void LJI() {
        AbstractC21596919Xg abstractC21596919Xg = this.k;
        if (abstractC21596919Xg != null) {
            QUIModuleBusinessScene mUiModuleBusinessScene = this.y;
            Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
            if (mUiModuleBusinessScene == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                if (Intrinsics.areEqual(abstractC21596919Xg, C19WK.c)) {
                    Activity activity = this.f;
                    if (activity != null && (activity instanceof FragmentActivity)) {
                        FeedPlayerCtrlModeAdaption.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity, FeedPlayerCtrlModeAdaption.LIZ((FragmentActivity) activity));
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(abstractC21596919Xg, C19YP.c)) {
                    return;
                }
                if (Intrinsics.areEqual(abstractC21596919Xg, C19Y7.c)) {
                    Activity activity2 = this.f;
                    if (activity2 == null || !(activity2 instanceof FragmentActivity)) {
                        return;
                    }
                    FeedPlayerCtrlModeAdaption.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity2, FeedPlayerCtrlModeAdaption.LIZ((FragmentActivity) activity2));
                    return;
                }
                if (Intrinsics.areEqual(abstractC21596919Xg, C19Y5.c)) {
                    FeedPlayerCtrlModeAdaption.LIZIZ(this);
                    return;
                }
                if (!Intrinsics.areEqual(abstractC21596919Xg, C19YN.c) && !Intrinsics.areEqual(abstractC21596919Xg, C19YO.c)) {
                    if (Intrinsics.areEqual(abstractC21596919Xg, C19YK.c)) {
                        return;
                    }
                    FeedPlayerCtrlModeAdaption.LIZIZ(this);
                } else {
                    Activity activity3 = this.f;
                    if (activity3 == null || !(activity3 instanceof FragmentActivity)) {
                        return;
                    }
                    FeedPlayerCtrlModeAdaption.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity3, FeedPlayerCtrlModeAdaption.LIZ((FragmentActivity) activity3));
                }
            }
        }
    }

    public final void LJIIJ() {
        Integer numValueOf;
        LinearLayout linearLayout = this.f8668m;
        if (linearLayout != null && linearLayout.getParent() != null && this.f8668m.getParent().getParent() != null) {
            View view = (View) this.f8668m.getParent().getParent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr);
            this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb);
            this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0);
            this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j4j);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_b_res_0x7f0a2ce6);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_m_res_0x7f0a8525);
            LinearLayout linearLayout2 = this.f8668m;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(R.drawable.__res_0x7f081e6e);
            }
            if (imageView != null) {
                imageView.setImageResource(R.color.__res_0x7f0600f2);
            }
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.TextPrimary));
            }
            DmtTextView dmtTextView = this.n;
            if (dmtTextView != null) {
                dmtTextView.setGravity(19);
                this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.TextPrimary));
            }
            DmtTextView dmtTextView2 = this.o;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.TextPrimary));
            }
            DmtTextView dmtTextView3 = this.o;
            if (dmtTextView3 != null && this.p != null && this.q != null) {
                if (this.r instanceof C16CL) {
                    dmtTextView3.setVisibility(8);
                    this.p.setVisibility(8);
                    this.q.setVisibility(8);
                }
                PhotosService photosService = PhotosService.LIZIZ;
                AbstractC21596919Xg abstractC21596919Xg = this.k;
                if (abstractC21596919Xg == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(abstractC21596919Xg.a);
                }
                photosService.LJJLIIIJLLLLLLLZ(this, numValueOf);
            }
        }
    }

    public final void LJIILIIL() {
        Aweme aweme;
        Aweme aweme2;
        InterfaceC21598119Xs interfaceC21598119Xs = this.r;
        if (interfaceC21598119Xs == null) {
            TimonTransmit.android_view_View_post(this, new ARunnableS380S0100000_44(this, 35));
        } else {
            interfaceC21598119Xs.LIZLLL();
        }
        if (this.z == QUIModuleBusinessScene.UNINITIALIZE && this.y == QUIModuleBusinessScene.FEED && (aweme2 = this.d) != null) {
            VideoItemParams videoItemParams = this.u;
            AnchorInfo anchorInfo = aweme2.getAnchorInfo();
            QUIModuleBusinessScene scene = this.z;
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (videoItemParams != null) {
                if (anchorInfo != null) {
                    CommonAnchorBasicInfoStruct.Builder builder = new CommonAnchorBasicInfoStruct.Builder();
                    builder.type(anchorInfo.getType());
                    builder.id(anchorInfo.getId());
                    AnchorTextInfo.Builder builder2 = new AnchorTextInfo.Builder();
                    builder2.content(anchorInfo.getTitleTag());
                    builder.title(builder2.build());
                    AnchorTextInfo.Builder builder3 = new AnchorTextInfo.Builder();
                    builder3.content(anchorInfo.getTitle());
                    builder.desc(builder3.build());
                    Intrinsics.checkNotNullExpressionValue(builder.build(), "build(...)");
                }
                C1080250e6m.LJ(videoItemParams, "wrong_scene", true, scene);
            }
        }
        if (this.z == QUIModuleBusinessScene.FEED && (aweme = this.d) != null) {
            C1080250e6m.LJI(this.u, aweme, Integer.valueOf(aweme.getStandardAnchorType()));
        }
        LJIILJJIL(1);
    }

    public final void LJIIIZ() {
        boolean zLJJII;
        LinearLayout linearLayout = this.f8668m;
        if (linearLayout != null && linearLayout.getParent() != null) {
            View view = (View) this.f8668m.getParent().getParent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
        this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j4j);
        this.q = imageView;
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null && this.o != null && this.p != null && imageView != null && this.f8668m != null) {
            dmtTextView.setGravity(19);
            this.q.setVisibility(8);
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(this.f8668m);
            c1317904z0LIZ.LIZ(R.color.BGInputReverse);
            c1317904z0LIZ.LIZJ();
            this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.TextReverse3));
            this.n.setTypeface(Typeface.defaultFromStyle(0));
            this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.TextReverse3));
            this.o.setTypeface(Typeface.defaultFromStyle(0));
            this.p.setImageResource(R.color.TextReverse3);
            if (this.r instanceof C16CL) {
                this.o.setVisibility(8);
                this.p.setVisibility(8);
            }
            if (this.c instanceof FragmentActivity) {
                CommentService.LIZ.getClass();
                zLJJII = CommentServiceImpl.LLLL().LJJII((FragmentActivity) this.c);
            } else {
                zLJJII = false;
            }
            if (zLJJII) {
                this.f8668m.setBackgroundResource(R.drawable.__res_0x7f080e0e);
                this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.TextPrimary));
                this.p.setImageResource(R.color.TextPrimary);
                this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.TextPrimary));
                return;
            }
            if (!(this.c instanceof FragmentActivity)) {
                return;
            }
            CommentService.LIZ.getClass();
            if (!CommentServiceImpl.LLLL().LJJIJIL((FragmentActivity) this.c)) {
                return;
            }
            this.f8668m.setBackgroundResource(R.drawable.__res_0x7f080e0e);
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(this.f8668m);
            c1317904z0LIZ2.LIZ(R.color.__res_0x7f06009d);
            c1317904z0LIZ2.LIZJ();
            this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.__res_0x7f060095));
            this.p.setImageResource(R.color.__res_0x7f060095);
            this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.__res_0x7f060095));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("评论面板下锚点出问题了!! anchor = ");
        sb.append(this.k);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    public final void LJFF() {
        Activity activity;
        Activity activity2;
        Activity activity3;
        Activity activity4;
        Activity activity5;
        AbstractC21596919Xg abstractC21596919Xg = this.k;
        if (abstractC21596919Xg != null) {
            QUIModuleBusinessScene mUiModuleBusinessScene = this.y;
            List<Integer> list = AnchorStyleBusinessSenseAdaptation.LIZ;
            Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
            if (Intrinsics.areEqual(abstractC21596919Xg, C19WK.c)) {
                if (mUiModuleBusinessScene == QUIModuleBusinessScene.COMMENT && (activity5 = this.f) != null && (activity5 instanceof FragmentActivity)) {
                    FragmentActivity fragmentActivity = (FragmentActivity) activity5;
                    AnchorStyleBusinessSenseAdaptation.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity));
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_m_res_0x7f0a8525), activity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr), activity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                    AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_b_res_0x7f0a2ce6), fragmentActivity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity));
                    AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0), fragmentActivity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity));
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb), activity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(abstractC21596919Xg, C19YP.c)) {
                return;
            }
            if (Intrinsics.areEqual(abstractC21596919Xg, C19Y7.c)) {
                if (mUiModuleBusinessScene != QUIModuleBusinessScene.COMMENT || (activity4 = this.f) == null || !(activity4 instanceof FragmentActivity)) {
                    return;
                }
                FragmentActivity fragmentActivity2 = (FragmentActivity) activity4;
                AnchorStyleBusinessSenseAdaptation.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2));
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr), activity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0), fragmentActivity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2));
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb), activity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p__res_0x7f0ac0ed), activity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsr), activity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dmj), activity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider), fragmentActivity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2));
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l_3_res_0x7f0a52a5), activity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity2), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                return;
            }
            if (Intrinsics.areEqual(abstractC21596919Xg, C19Y5.c)) {
                return;
            }
            if (!Intrinsics.areEqual(abstractC21596919Xg, C19YN.c) && !Intrinsics.areEqual(abstractC21596919Xg, C19YO.c)) {
                if (Intrinsics.areEqual(abstractC21596919Xg, C19YK.c)) {
                    if (mUiModuleBusinessScene != QUIModuleBusinessScene.COMMENT || (activity3 = this.f) == null || !(activity3 instanceof FragmentActivity)) {
                        return;
                    }
                    FragmentActivity fragmentActivity3 = (FragmentActivity) activity3;
                    AnchorStyleBusinessSenseAdaptation.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3));
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr), activity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                    AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0), fragmentActivity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3));
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb), activity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                    AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f___res_0x7f0a2ce3), fragmentActivity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3));
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhm), activity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                    AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_a_res_0x7f0a2ce5), fragmentActivity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3));
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhp), activity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhq), activity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                    AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f___res_0x7f0a2ce4), fragmentActivity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3));
                    AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhr), activity3, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity3), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                    return;
                }
                if (mUiModuleBusinessScene != QUIModuleBusinessScene.COMMENT || (activity2 = this.f) == null || !(activity2 instanceof FragmentActivity)) {
                    return;
                }
                FragmentActivity fragmentActivity4 = (FragmentActivity) activity2;
                AnchorStyleBusinessSenseAdaptation.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4));
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr), activity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0), fragmentActivity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4));
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb), activity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsr), activity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dmj), activity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider), fragmentActivity4, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4));
                AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l_3_res_0x7f0a52a5), activity2, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity4), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                return;
            }
            if (mUiModuleBusinessScene != QUIModuleBusinessScene.COMMENT || (activity = this.f) == null || !(activity instanceof FragmentActivity)) {
                return;
            }
            FragmentActivity fragmentActivity5 = (FragmentActivity) activity;
            AnchorStyleBusinessSenseAdaptation.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427), activity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5));
            AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr), activity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
            AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0), fragmentActivity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5));
            AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb), activity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5), R.color.TextPrimary, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
            AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f___res_0x7f0a2ce3), fragmentActivity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5));
            AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhm), activity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
            AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_a_res_0x7f0a2ce5), fragmentActivity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5));
            AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhp), activity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
            AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhq), activity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
            AnchorStyleBusinessSenseAdaptation.LJI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f___res_0x7f0a2ce4), fragmentActivity5, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5));
            AnchorStyleBusinessSenseAdaptation.LJII((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhr), activity, AnchorStyleBusinessSenseAdaptation.LIZ(fragmentActivity5), R.color.__res_0x7f060198, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
        }
    }

    public final void LJII() {
        final TextView textView;
        UrlModel icon;
        final TextView textView2;
        AbstractC21596919Xg abstractC21596919Xg = this.k;
        if (abstractC21596919Xg != null) {
            QUIModuleBusinessScene mUiModuleBusinessScene = this.y;
            Aweme aweme = this.d;
            Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (mUiModuleBusinessScene == QUIModuleBusinessScene.FOLLOW_NEW_FEED) {
                Activity activity = this.f;
                if (activity != null && (activity instanceof FragmentActivity)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5__res_0x7f0a8427);
                    int i = C773920UHj.LIZ[FollowNewFeedAnchorStyleAdaptation.ColorStyle.DARK.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
                            }
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823");
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setCornerRadius(FollowNewFeedAnchorStyleAdaptation.LIZ(4.0f));
                                gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                        }
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setCornerRadius(FollowNewFeedAnchorStyleAdaptation.LIZ(4.0f));
                            gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable2);
                        }
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t59);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding((int) FollowNewFeedAnchorStyleAdaptation.LIZ(2.0f), (int) FollowNewFeedAnchorStyleAdaptation.LIZ(6.0f), (int) FollowNewFeedAnchorStyleAdaptation.LIZ(3.0f), (int) FollowNewFeedAnchorStyleAdaptation.LIZ(6.0f));
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.04GZ
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                LinearLayout.LayoutParams layoutParams;
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.removeOnLayoutChangeListener(this);
                                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                                if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                                    layoutParams.height = -2;
                                    layoutParams.setMarginStart(0);
                                    layoutParams.setMarginEnd(0);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
                                }
                            }
                        });
                    }
                    FollowNewFeedAnchorStyleAdaptation.LIZIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_9_res_0x7f0a2ce0), "#57FFFFFF", "#57161823");
                    FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr), activity, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                    FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb), activity, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                }
                String urlKey = null;
                if (Intrinsics.areEqual(abstractC21596919Xg, C19WK.c)) {
                    Activity activity2 = this.f;
                    if (activity2 != null && (activity2 instanceof FragmentActivity)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p9_res_0x7f0ac0eb);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                            textView2.addTextChangedListener(new TextWatcher() { // from class: X.0Vce
                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                                }

                                @Override // android.text.TextWatcher
                                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                                }

                                @Override // android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    TextView textView3 = textView2;
                                    Activity mActivity = this.f;
                                    Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                                    FollowNewFeedAnchorStyleAdaptation.LIZJ(textView3, mActivity, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                                }
                            });
                        }
                        FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_m_res_0x7f0a8525), activity2, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_m_res_0x7f0a8525);
                        if (textView3 != null) {
                            textView3.setTypeface(Typeface.defaultFromStyle(0));
                        }
                        FollowNewFeedAnchorStyleAdaptation.LIZIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_b_res_0x7f0a2ce6), "#33FFFFFF", "#33161823");
                    }
                } else if (Intrinsics.areEqual(abstractC21596919Xg, C19Y7.c)) {
                    Activity activity3 = this.f;
                    if (activity3 != null && (activity3 instanceof FragmentActivity)) {
                        AnchorInfo anchorInfo = aweme.getAnchorInfo();
                        if (anchorInfo != null && (icon = anchorInfo.getIcon()) != null) {
                            urlKey = icon.getUrlKey();
                        }
                        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m9u);
                        if (remoteImageView != null) {
                            FrescoHelper.bindImage(remoteImageView, urlKey);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p__res_0x7f0ac0ed);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
                            textView.addTextChangedListener(new TextWatcher() { // from class: X.0Vcf
                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                                }

                                @Override // android.text.TextWatcher
                                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                                }

                                @Override // android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    TextView textView4 = textView;
                                    Activity mActivity = this.f;
                                    Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                                    FollowNewFeedAnchorStyleAdaptation.LIZJ(textView4, mActivity, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                                }
                            });
                        }
                        FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsr), activity3, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                        FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dmj), activity3, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                        FollowNewFeedAnchorStyleAdaptation.LIZIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider), "#33FFFFFF", "#33161823");
                        FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l_3_res_0x7f0a52a5), activity3, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                    }
                } else {
                    Activity activity4 = this.f;
                    if (activity4 != null && (activity4 instanceof FragmentActivity)) {
                        FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsr), activity4, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsr);
                        if (textView4 != null) {
                            textView4.setTypeface(Typeface.defaultFromStyle(0));
                        }
                        FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dmj), activity4, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dmj);
                        if (textView5 != null) {
                            textView5.setTypeface(Typeface.defaultFromStyle(0));
                        }
                        FollowNewFeedAnchorStyleAdaptation.LIZIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider), "#33FFFFFF", "#33161823");
                        FollowNewFeedAnchorStyleAdaptation.LIZJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l_3_res_0x7f0a52a5), activity4, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0);
                        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l_3_res_0x7f0a52a5);
                        if (textView6 != null) {
                            textView6.setTypeface(Typeface.defaultFromStyle(0));
                        }
                    }
                }
                final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 244.0f);
                final DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr);
                if (dmtTextView != null) {
                    dmtTextView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0VuP
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View v, final int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            final DmtTextView dmtTextView2 = dmtTextView;
                            final int i10 = iDip2Px;
                            final FeedAnchorLayout feedAnchorLayout = this;
                            TimonTransmit.android_view_View_post(dmtTextView2, new Runnable() { // from class: X.0VuO
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    dmtTextView2.setMaxWidth((int) ((i10 - i2) - UIUtils.dip2Px(feedAnchorLayout.getContext(), 6.0f)));
                                }
                            });
                            dmtTextView.removeOnLayoutChangeListener(this);
                        }
                    });
                    dmtTextView.requestLayout();
                }
            }
        }
    }

    public void setDataCenter(C1318760kJT c1318760kJT) {
        this.f8669t = c1318760kJT;
    }

    public void setExtraClickListener(View.OnClickListener onClickListener) {
        this.x = onClickListener;
    }

    public void setOnIntervalEventListener(InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
        this.s = interfaceC2238708j8;
    }

    public void setOnShowHeightChangeListener(OnShowHeightChangeListener onShowHeightChangeListener) {
        this.w = onShowHeightChangeListener;
    }

    public void setPreviousFromPage(String str) {
        this.v = str;
    }

    public void setVideoItemParams(VideoItemParams videoItemParams) {
        this.u = videoItemParams;
    }

    public void setQUIModuleBusinessScene(QUIModuleBusinessScene qUIModuleBusinessScene) {
        this.y = qUIModuleBusinessScene;
        this.z = qUIModuleBusinessScene;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            LIZLLL(this, view);
        }
    }

    @Override // X.C16L2
    public void setFollowPageType(String str) {
        super.setFollowPageType(str);
        InterfaceC21598119Xs interfaceC21598119Xs = this.r;
        if (interfaceC21598119Xs != null && (interfaceC21598119Xs instanceof C16CL)) {
            ((C16CL) interfaceC21598119Xs).LJI(str);
            VideoItemParams videoItemParams = this.u;
            if (videoItemParams != null) {
                videoItemParams.multiAnchorPanelPageType = str;
            }
        }
    }

    public void setPoiMaxWidth(final int i) {
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr);
        this.n = dmtTextView;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.19Lq
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                FeedAnchorLayout feedAnchorLayout = this.b;
                feedAnchorLayout.n.setMaxWidth((int) ((i - i2) - UIUtils.dip2Px(feedAnchorLayout.getContext(), 6.0f)));
                this.b.n.removeOnLayoutChangeListener(this);
            }
        });
        this.n.requestLayout();
    }

    public final void LJIIL(AbstractC21596919Xg abstractC21596919Xg) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        if (this.y == QUIModuleBusinessScene.FEED && (videoItemParams = this.u) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            try {
                ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class)).L6.LIZ(abstractC21596919Xg);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.fee44", "nofeancms", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIILJJIL(int i) {
        AnchorInfo anchorInfo;
        Aweme aweme = this.d;
        if (aweme != null && this.z == QUIModuleBusinessScene.FEED && (anchorInfo = aweme.getAnchorInfo()) != null && this.d.getAid() != null && anchorInfo.getType() != null) {
            C19512111Fk.LIZIZ.recordAnchorAction(this.d.getAid(), anchorInfo.getType().intValue(), i);
        }
    }

    @Override // X.C16L2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.fee44", "com_ss_android_ugc_aweme_base_ui_FeedAnchorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [X.19Kh] */
    /* JADX WARN: Type inference failed for: r0v68, types: [X.19Kc] */
    public final InterfaceC21598119Xs LJ(AbstractC21596919Xg abstractC21596919Xg) {
        int iLJIJ;
        boolean z;
        int iLJIJ2;
        int iLJIJ3;
        if (abstractC21596919Xg == C19YL.c) {
            InterfaceC21598119Xs interfaceC21598119Xs = this.r;
            if (interfaceC21598119Xs instanceof MixedVideoFeedsAnchorInfo) {
                return interfaceC21598119Xs;
            }
            return new MixedVideoFeedsAnchorInfo(this, this.f, this.e);
        }
        if (abstractC21596919Xg == C19WJ.c) {
            if (ToolsDetailServiceImpl.LJJIJIIJI().LJIIJ(this.r)) {
                return this.r;
            }
            return ToolsDetailServiceImpl.LJJIJIIJI().LJJ(this, this.f, this.e);
        }
        if (abstractC21596919Xg == new AbstractC21596919Xg() { // from class: X.19YA
        }) {
            InterfaceC21598119Xs interfaceC21598119Xs2 = this.r;
            if (interfaceC21598119Xs2 instanceof ImageTemplateFeedAnchor) {
                return interfaceC21598119Xs2;
            }
            return new ImageTemplateFeedAnchor(this, this.f, this.e);
        }
        if (abstractC21596919Xg == new AbstractC21596919Xg() { // from class: X.19Y8
        }) {
            if (ToolsExternalBusinessServiceImpl.LJJJJZI().LJIJI(this.r)) {
                return this.r;
            }
            return ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJ(this, this.f, this.e);
        }
        if (abstractC21596919Xg == C19YX.c) {
            InterfaceC21598119Xs interfaceC21598119Xs3 = this.r;
            if (interfaceC21598119Xs3 instanceof UGFeedsAnchorInfo) {
                return interfaceC21598119Xs3;
            }
            return new UGFeedsAnchorInfo(this, this.f, this.e);
        }
        if (abstractC21596919Xg == C19YF.c) {
            InterfaceC21598119Xs interfaceC21598119Xs4 = this.r;
            if (interfaceC21598119Xs4 instanceof GameFeedsAnchorInfo) {
                return interfaceC21598119Xs4;
            }
            return new GameFeedsAnchorInfo(this, this.f, this.e);
        }
        if (abstractC21596919Xg == C19YH.c) {
            InterfaceC21598119Xs interfaceC21598119Xs5 = this.r;
            if (interfaceC21598119Xs5 instanceof MediumFeedsAnchorInfo) {
                return interfaceC21598119Xs5;
            }
            return new MediumFeedsAnchorInfo(this, this.f, this.e, this.v, this.y);
        }
        if (abstractC21596919Xg == C19YI.c) {
            InterfaceC21598119Xs interfaceC21598119Xs6 = this.r;
            if (interfaceC21598119Xs6 instanceof MiniappFeedsAnchorInfo) {
                return interfaceC21598119Xs6;
            }
            return new MiniappFeedsAnchorInfo(this, this.f, this.e, this.u);
        }
        if (abstractC21596919Xg == C19YK.c) {
            InterfaceC21598119Xs interfaceC21598119Xs7 = this.r;
            if (interfaceC21598119Xs7 instanceof MinigameFeedsAnchorInfo) {
                return interfaceC21598119Xs7;
            }
            return new MinigameFeedsAnchorInfo(this, this.f, this.e, this.u);
        }
        if (abstractC21596919Xg == C19YC.c) {
            InterfaceC21598119Xs interfaceC21598119Xs8 = this.r;
            if (interfaceC21598119Xs8 instanceof ArticleFeedsAnchorInfo) {
                return interfaceC21598119Xs8;
            }
            return new ArticleFeedsAnchorInfo(this, this.f, this.e);
        }
        if (abstractC21596919Xg == C19WK.c) {
            InterfaceC21598119Xs interfaceC21598119Xs9 = (InterfaceC21598119Xs) PoiCreateInstanceImpl.LJJJJIZL().LJIIIIZZ(this.r, AnchorType.Poi, this, this.e, this.f, this.u, this.g);
            this.r = interfaceC21598119Xs9;
            return interfaceC21598119Xs9;
        }
        if (abstractC21596919Xg == C19YB.c) {
            QuestionAnchor questionAnchorLJ = C550590Lbq.LIZ.LJ(this, this.f, this.e, getOnShowHeightChangeListener(), this.u);
            this.r = questionAnchorLJ;
            return questionAnchorLJ;
        }
        if (abstractC21596919Xg == C19Y1.c) {
            InterfaceC21598119Xs interfaceC21598119Xs10 = this.r;
            if (interfaceC21598119Xs10 instanceof OpenPlatformFeedsAnchor) {
                return interfaceC21598119Xs10;
            }
            return new OpenPlatformFeedsAnchor(this, this.f, this.e);
        }
        FeedParam feedParamLJJ = null;
        if (abstractC21596919Xg == C19YR.c) {
            if (!ToolsDetailServiceImpl.LJJIJIIJI().LJJI(this.d)) {
                return null;
            }
            if (ToolsDetailServiceImpl.LJJIJIIJI().LJIIL(this.r)) {
                return this.r;
            }
            return ToolsDetailServiceImpl.LJJIJIIJI().LJIIZILJ(this, this.f, this.e);
        }
        if (abstractC21596919Xg == C19YS.c) {
            if (ServiceManagerExt.getOrNull(IToolsTemplateService.class) != null) {
                return (InterfaceC21598119Xs) ToolsTemplateServiceImpl.LIZ().createMusicBeatTemplateAnchor(this.r, this, this.e, this.f);
            }
        } else {
            if (abstractC21596919Xg == C19YG.c) {
                VideoItemParams videoItemParams = this.u;
                if (videoItemParams != null) {
                    feedParamLJJ = videoItemParams.LJJ();
                }
                InterfaceC21598119Xs interfaceC21598119Xs11 = (InterfaceC21598119Xs) CommerceService.createICommerceServicebyMonsterPlugin(false).createECMarkAnchor(this, this.f, this.e, this.v, feedParamLJJ);
                this.r = interfaceC21598119Xs11;
                return interfaceC21598119Xs11;
            }
            if (abstractC21596919Xg != C19YN.c && abstractC21596919Xg != C19YO.c) {
                if (abstractC21596919Xg == C19Y4.c) {
                    VideoItemParams videoItemParams2 = this.u;
                    if (videoItemParams2 != null) {
                        feedParamLJJ = videoItemParams2.LJJ();
                        iLJIJ3 = this.u.LJIJ();
                    } else {
                        iLJIJ3 = 0;
                    }
                    InterfaceC21598119Xs interfaceC21598119Xs12 = (InterfaceC21598119Xs) CommerceService.createICommerceServicebyMonsterPlugin(false).createECInstantAnchor(this, this.f, this.e, feedParamLJJ, this.h, getOnShowHeightChangeListener(), iLJIJ3);
                    this.r = interfaceC21598119Xs12;
                    return interfaceC21598119Xs12;
                }
                if (abstractC21596919Xg == C19Y2.c) {
                    VideoItemParams videoItemParams3 = this.u;
                    if (videoItemParams3 != null) {
                        feedParamLJJ = videoItemParams3.LJJ();
                        iLJIJ2 = this.u.LJIJ();
                    } else {
                        iLJIJ2 = 0;
                    }
                    InterfaceC21598119Xs interfaceC21598119Xs13 = (InterfaceC21598119Xs) CommerceService.createICommerceServicebyMonsterPlugin(false).createECTakeoutAnchor(this, this.f, this.e, feedParamLJJ, this.h, iLJIJ2);
                    this.r = interfaceC21598119Xs13;
                    return interfaceC21598119Xs13;
                }
                if (abstractC21596919Xg == C19YD.c) {
                    InterfaceC21598119Xs interfaceC21598119Xs14 = this.r;
                    if (interfaceC21598119Xs14 instanceof BrandWikiAnchorInfo) {
                        return interfaceC21598119Xs14;
                    }
                    return new BrandWikiAnchorInfo(this, this.e);
                }
                if (abstractC21596919Xg == C19Y5.c) {
                    InterfaceC21598119Xs interfaceC21598119Xs15 = (InterfaceC21598119Xs) PoiCreateInstanceImpl.LJJJJIZL().LJIIIIZZ(this.r, AnchorType.Category, this, this.e, this.f, this.u, this.g);
                    this.r = interfaceC21598119Xs15;
                    return interfaceC21598119Xs15;
                }
                if (abstractC21596919Xg == C19Y0.c) {
                    this.r = (InterfaceC21598119Xs) C1031890cqm.LIZIZ.createBookAnchor(this.r, this, this.e, this.f);
                    return this.r;
                }
                if (abstractC21596919Xg == C19Y9.c) {
                    InterfaceC21598119Xs interfaceC21598119Xs16 = this.r;
                    if (interfaceC21598119Xs16 instanceof PublicWelfareFeedsAnchor) {
                        return interfaceC21598119Xs16;
                    }
                    return new PublicWelfareFeedsAnchor(this, this.f, this.e, this.u);
                }
                if (abstractC21596919Xg == C19YM.c) {
                    InterfaceC21598119Xs interfaceC21598119Xs17 = this.r;
                    if (interfaceC21598119Xs17 instanceof OtherAnchor) {
                        return interfaceC21598119Xs17;
                    }
                    return new OtherAnchor(this, this.f, this.e, new Function6() { // from class: X.19Kc
                        @Override // kotlin.jvm.functions.Function6
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                            String str;
                            IGameCpVideoOuterService gameCpVideoService;
                            FeedAnchorLayout feedAnchorLayout = this.a;
                            Activity activity = (Activity) obj;
                            String str2 = (String) obj2;
                            String str3 = (String) obj3;
                            String str4 = (String) obj4;
                            String str5 = (String) obj5;
                            String str6 = (String) obj6;
                            feedAnchorLayout.getClass();
                            C1340550ksc.LIZ.getClass();
                            if (C1340550ksc.LJI(str3)) {
                                return Boolean.valueOf(AnchorLightWebPageViewServiceImpl.LIZ().show(activity, str2));
                            }
                            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                            if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLJJIJI(str3)) {
                                if (TextUtils.equals(str6, "click_comment")) {
                                    str = "click_comment_content";
                                } else {
                                    str = "";
                                }
                                IGameCPService gameCPService = GameCPManager.getGameCPService();
                                if (gameCPService != null && (gameCpVideoService = gameCPService.getGameCpVideoService()) != null) {
                                    gameCpVideoService.setGameDetailPageHeightChangeListener(feedAnchorLayout.A);
                                    Aweme aweme = feedAnchorLayout.d;
                                    if (aweme != null) {
                                        gameCpVideoService.setVideoItemParams(aweme.getAid(), feedAnchorLayout.u);
                                    }
                                }
                                iLiveOuterServiceLLLLLLIL.LJLJJI(feedAnchorLayout.c, feedAnchorLayout.d, feedAnchorLayout.e, str3, str4, str5, str6, str);
                                return Boolean.TRUE;
                            }
                            return Boolean.FALSE;
                        }
                    });
                }
                if (abstractC21596919Xg == C19YV.c) {
                    InterfaceC21598119Xs interfaceC21598119Xs18 = this.r;
                    if (interfaceC21598119Xs18 instanceof VenusFeedsAnchorInfo) {
                        return interfaceC21598119Xs18;
                    }
                    return new VenusFeedsAnchorInfo(this, this.f, this.e);
                }
                if (abstractC21596919Xg == C19Y7.c) {
                    this.r = (InterfaceC21598119Xs) PoiCreateInstanceImpl.LJJJJIZL().LJIIIIZZ(this.r, AnchorType.Goods, this, this.e, this.f, this.u, this.g);
                    InterfaceC21598119Xs interfaceC21598119Xs19 = this.r;
                    if (interfaceC21598119Xs19 != null) {
                        interfaceC21598119Xs19.LIZ(this.y);
                    }
                    return this.r;
                }
                if (abstractC21596919Xg == C19Y3.c) {
                    InterfaceC21598119Xs interfaceC21598119Xs20 = this.r;
                    if (interfaceC21598119Xs20 instanceof FeedPaidLiveAnchor) {
                        return interfaceC21598119Xs20;
                    }
                    return new FeedPaidLiveAnchor(this.f, this, this.e);
                }
                if (abstractC21596919Xg == C19YT.c) {
                    Object objLJIIIZ = SchoolService.INSTANCE.LJIIIZ(this.r, this, this.e, this.f);
                    if (objLJIIIZ instanceof InterfaceC21598119Xs) {
                        return (InterfaceC21598119Xs) objLJIIIZ;
                    }
                } else {
                    if (abstractC21596919Xg == C19YW.c) {
                        InterfaceC21598119Xs interfaceC21598119Xs21 = this.r;
                        if (interfaceC21598119Xs21 instanceof XiguaFeedAnchor) {
                            return interfaceC21598119Xs21;
                        }
                        return new XiguaFeedAnchor(this, this.f, this.e, new Function3() { // from class: X.19Kh
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                FeedAnchorLayout feedAnchorLayout = this.a;
                                Context context = (Context) obj;
                                String str = (String) obj2;
                                feedAnchorLayout.getClass();
                                C1340550ksc.LIZ.getClass();
                                if (C1340550ksc.LJI((String) obj3)) {
                                    new C1570370qrI().LJJIIZI(context, feedAnchorLayout.d, feedAnchorLayout.u, str);
                                    return Boolean.TRUE;
                                }
                                return Boolean.FALSE;
                            }
                        });
                    }
                    if (abstractC21596919Xg == C21598519Xw.c) {
                        InterfaceC21598119Xs interfaceC21598119Xs22 = this.r;
                        if (interfaceC21598119Xs22 instanceof MusicPlaylistFeedsAnchorInfo) {
                            return interfaceC21598119Xs22;
                        }
                        return new MusicPlaylistFeedsAnchorInfo(this, this.f, this.e);
                    }
                    if (abstractC21596919Xg == C19Y6.c) {
                        InterfaceC21598119Xs interfaceC21598119Xs23 = this.r;
                        if (interfaceC21598119Xs23 instanceof FilmFeedAnchor) {
                            return interfaceC21598119Xs23;
                        }
                        return new FilmFeedAnchor(this, this.f, this.e);
                    }
                    if (abstractC21596919Xg == C19YJ.c) {
                        return new VideoDiaryAnchor(this, this.f);
                    }
                    if (CommerceService.createICommerceServicebyMonsterPlugin(false).isECAnchor(abstractC21596919Xg.a)) {
                        return (InterfaceC21598119Xs) CommerceService.createICommerceServicebyMonsterPlugin(false).checkCreateECCommonAnchor(this.r, this, this.f, this.e, abstractC21596919Xg.a, getOnShowHeightChangeListener());
                    }
                    if (abstractC21596919Xg == C19YP.c) {
                        ShoppingAnchorServiceDowngradeImpl.LJIIL().LJIIIZ(this);
                        return null;
                    }
                    if (abstractC21596919Xg == C19YU.c) {
                        InterfaceC21598119Xs interfaceC21598119Xs24 = this.r;
                        if (interfaceC21598119Xs24 instanceof SoloKtvFeedAnchor) {
                            return interfaceC21598119Xs24;
                        }
                        return new SoloKtvFeedAnchor(this, this.f, this.e);
                    }
                }
            } else {
                VideoItemParams videoItemParams4 = this.u;
                if (videoItemParams4 != null) {
                    feedParamLJJ = videoItemParams4.LJJ();
                    iLJIJ = this.u.LJIJ();
                } else {
                    iLJIJ = 0;
                }
                C1318760kJT c1318760kJT = this.f8669t;
                if (c1318760kJT != null && ((Boolean) c1318760kJT.get("dpp_show", Boolean.FALSE)).booleanValue()) {
                    z = false;
                } else {
                    z = true;
                }
                InterfaceC21598119Xs interfaceC21598119Xs25 = (InterfaceC21598119Xs) CommerceService.createICommerceServicebyMonsterPlugin(false).createShopFeedsAnchor(this, this.f, this.e, feedParamLJJ, this.h, getOnShowHeightChangeListener(), iLJIJ, z);
                this.r = interfaceC21598119Xs25;
                return interfaceC21598119Xs25;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19L5] */
    public FeedAnchorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.y = QUIModuleBusinessScene.FEED;
        this.z = QUIModuleBusinessScene.UNINITIALIZE;
        this.A = new OnGameDetailPageHeightChangeListener() { // from class: X.19L5
            @Override // com.bytedance.android.gamecp.base.core.service.OnGameDetailPageHeightChangeListener
            public final void onShowHeightChange(float f, float f2) {
                if (GeneralVideoScalingSettings.LIZ()) {
                    C21588719Uc c21588719Uc = new C21588719Uc(f, f2, PanelType.GAMECP_GAME_DETAIL);
                    c21588719Uc.LIZLLL = C14HE.LJIJ;
                    if (this.LIZ.u != null) {
                        VideoScaleServiceImpl.LIZ().startScaleVideo(this.LIZ.u, c21588719Uc);
                        return;
                    }
                    return;
                }
                OnShowHeightChangeListener gameCPOnShowHeightChangeListener = this.LIZ.getGameCPOnShowHeightChangeListener();
                if (gameCPOnShowHeightChangeListener == null) {
                    return;
                }
                gameCPOnShowHeightChangeListener.onShowHeightChange(f, f2);
            }
        };
        this.c = context;
        setOrientation(1);
    }

    public static void LIZLLL(FeedAnchorLayout feedAnchorLayout, View view) {
        String simpleName;
        feedAnchorLayout.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && feedAnchorLayout.r != null && !feedAnchorLayout.d.isDelete()) {
            CollectionSuccessSnackBarManager.a.LIZJ();
            C2PreviewViewModel.w = System.currentTimeMillis();
            View.OnClickListener onClickListener = feedAnchorLayout.x;
            if (onClickListener != null) {
                onClickListener.onClick(feedAnchorLayout);
            }
            feedAnchorLayout.r.onClick(view);
            feedAnchorLayout.LJIILJJIL(2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(feedAnchorLayout.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.fee44", "com_ss_android_ugc_aweme_base_ui_FeedAnchorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIJJI(final int i, String str) {
        try {
            Lazy lazy = AnchorInflateOpt.LIZIZ;
            if (((C0UR3) lazy.getValue()).LIZIZ() && ((C0UR3) lazy.getValue()).LIZ() != null) {
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getCurrentActivity() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this);
                    Nita nita = Nita.INSTANCE;
                    Context context = getContext();
                    nita.getClass();
                    if (Nita.LJIIJJI(i, context, "feed_anchor")) {
                        addView(Nita.LJIIIIZZ(i, appMonitor.getCurrentActivity(), "feed_anchor", new Function0() { // from class: X.16L7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                FeedAnchorLayout feedAnchorLayout = this.a;
                                return LayoutInflater.from(feedAnchorLayout.c).inflate(i, feedAnchorLayout);
                            }
                        }));
                        return;
                    } else {
                        addView(((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(this.c, i));
                        return;
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, 0);
            if (str != null) {
                TransmitHandler transmitHandler = C1672400tVr.LIZ;
                getContext();
                if (C1672400tVr.LIZ(str)) {
                    AbstractC1680290tia abstractC1680290tia = (AbstractC1680290tia) Nita.INSTANCE.getNitaView(str);
                    Activity activity = (Activity) getContext();
                    abstractC1680290tia.getClass();
                    addView(C1680320tid.LIZ(abstractC1680290tia, i, activity, true));
                    return;
                }
            }
            addView(((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(this.c, i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.fee44", "lolayas", "java/lang/Exception", ProfileManager.VERSION);
            if (LayoutInflater.from(this.c).inflate(i, this) == null) {
                PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(this.e, 1100, this.d, e.toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LJIIIIZZ(int r28, com.ss.android.ugc.aweme.feed.model.Aweme r29) {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout.LJIIIIZZ(int, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.Boolean");
    }

    public final void LIZJ(final Aweme aweme, Activity activity, String str, JSONObject jSONObject, AbstractC21596919Xg abstractC21596919Xg) {
        final Integer type;
        this.d = aweme;
        this.e = str;
        this.f = activity;
        this.g = jSONObject;
        VideoItemParams videoItemParams = this.u;
        if (videoItemParams != null) {
            videoItemParams.LJLIIIL(str);
            videoItemParams.LJLLL(jSONObject);
        }
        if (aweme.getAnchorInfo() != null) {
            aweme.setStandardAnchorType(aweme.getAnchorInfo().getType().intValue());
        }
        final VideoItemParams videoItemParams2 = this.u;
        final QUIModuleBusinessScene scene = this.z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (videoItemParams2 != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                type = anchorInfo.getType();
            } else {
                type = null;
            }
            Task.call(new Callable() { // from class: X.0aPt
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1007470cDO c1007470cDO = new C1007470cDO();
                    Integer num = type;
                    VideoItemParams videoItemParams3 = videoItemParams2;
                    QUIModuleBusinessScene qUIModuleBusinessScene = scene;
                    Aweme aweme2 = aweme;
                    c1007470cDO.LIZJ(num, "type");
                    c1007470cDO.LIZLLL("page", videoItemParams3.getEventType());
                    c1007470cDO.LIZLLL("scene_android", qUIModuleBusinessScene.name());
                    c1007470cDO.LIZLLL("group_id", aweme2.getAid());
                    c1007470cDO.LIZLLL("author_id", aweme2.getAuthorUid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_anchor_legacy_show", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$reportLegacyAnchorType$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
        }
        RenamedLruCache<String, Long> renamedLruCache = C2131108Gk.LIZ;
        C2131108Gk.LIZ(aweme.getAid(), FeedAnchorState.HASINITVIEW);
        Observable observableCreate = Observable.create(new AOSubscribeS200S0300000_42(this, abstractC21596919Xg, aweme, 2));
        observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C21596719Xe(this, str, aweme, activity));
    }
}
