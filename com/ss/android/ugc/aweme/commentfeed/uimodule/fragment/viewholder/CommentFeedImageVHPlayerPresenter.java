package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C053F;
import X.C0O3W;
import X.C1035480cwZ;
import X.C1035520cwd;
import X.C1035830cx8;
import X.C1036100cxZ;
import X.C1036530cyG;
import X.C1036580cyL;
import X.C1036600cyN;
import X.C1036630cyQ;
import X.C1036640cyR;
import X.C1036660cyT;
import X.C1036690cyW;
import X.C1036730cya;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1044620dBJ;
import X.C1048720dHv;
import X.C1053000dOp;
import X.C10W6;
import X.C16EO;
import X.C3236017f;
import X.InterfaceC1036670cyU;
import X.InterfaceC1660680tCx;
import X.InterfaceC1665970tLU;
import X.InterfaceC20181013r3;
import X.RunnableC1035970cxM;
import X.RunnableC1036010cxQ;
import Y.ACListenerS43S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentFeedImageDoubleClickExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentMultiIImagesOptSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentMultiImagesBugfixSettings;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS168S0101000_24;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentFeedImageVHPlayerPresenter extends AbstractC1035510cwc {
    public final ViewGroup i;
    public final Lazy j;
    public final RunnableC1036010cxQ k;
    public final RunnableC1035970cxM l;

    /* renamed from: m, reason: collision with root package name */
    public final CommentFeedImageVHPlayerPresenter$horizonPlayListener$1 f9036m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final TransmitHandler q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9037t;
    public final C1036600cyN u;
    public final C1036690cyW v;
    public final C1036580cyL w;
    public final CommentFeedImageVHPlayerPresenter$viewPagerOnPageChangeListener$1 x;
    public final Lazy y;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return false;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedImageVHPlayerUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final void a0() {
        AssembleScaleView assembleScaleViewM0 = m0();
        if (assembleScaleViewM0 != null) {
            assembleScaleViewM0.LJIIL(true);
            v0(assembleScaleViewM0);
        }
    }

    public final int n0() {
        ICommonHorizonView iCommonHorizonViewO0 = o0();
        if (iCommonHorizonViewO0 != null) {
            return iCommonHorizonViewO0.getCurrentItem();
        }
        return 0;
    }

    public final ICommonHorizonView o0() {
        return (ICommonHorizonView) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ICommonHorizonView iCommonHorizonViewO0 = o0();
        if (iCommonHorizonViewO0 != null) {
            iCommonHorizonViewO0.removeIPlayListener(this.f9036m);
        }
        ICommonHorizonView iCommonHorizonViewO02 = o0();
        if (iCommonHorizonViewO02 != null) {
            iCommonHorizonViewO02.unbind();
        }
        ICommonHorizonView iCommonHorizonViewO03 = o0();
        if (iCommonHorizonViewO03 != null) {
            iCommonHorizonViewO03.onDragByUser();
        }
    }

    public final AssembleScaleView m0() {
        HandyViewPager handyViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        HorizonPagerAdapter.Holder currentViewHolder;
        if (CommentMultiImagesBugfixSettings.LIZ()) {
            ICommonHorizonView iCommonHorizonViewO0 = o0();
            if (iCommonHorizonViewO0 == null || (currentViewHolder = iCommonHorizonViewO0.getCurrentViewHolder()) == null) {
                return null;
            }
            return (AssembleScaleView) currentViewHolder.j.LIZ.LIZ(R.id.lgv);
        }
        ICommonHorizonView iCommonHorizonViewO02 = o0();
        if (iCommonHorizonViewO02 == null || (handyViewPager = iCommonHorizonViewO02.getHandyViewPager()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, handyViewPager.getCurrentItem())) == null) {
            return null;
        }
        return (AssembleScaleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.lgv);
    }

    public final View q0() {
        HandyViewPager handyViewPager;
        ICommonHorizonView iCommonHorizonViewO0 = o0();
        if (iCommonHorizonViewO0 == null || (handyViewPager = iCommonHorizonViewO0.getHandyViewPager()) == null || handyViewPager.getChildCount() <= 0 || handyViewPager == null || handyViewPager.getChildCount() <= 0) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, 0), R.id.pr2);
    }

    @Override // X.AbstractC1035870cxC
    public final void W() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        super.W();
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData4 = c1036530cyGV.w) != null) {
            mutableLiveData4.observe(this.a, new C053F(new ALambdaS908S0100000_24(this, 326)));
        }
        C1036530cyG c1036530cyGV2 = V();
        if (c1036530cyGV2 != null && (mutableLiveData3 = c1036530cyGV2.x) != null) {
            mutableLiveData3.observe(this.a, new C053F(new ALambdaS908S0100000_24(this, 327)));
        }
        C1036530cyG c1036530cyGV3 = V();
        if (c1036530cyGV3 != null && (mutableLiveData2 = c1036530cyGV3.y) != null) {
            mutableLiveData2.observe(this.a, new C053F(new ALambdaS908S0100000_24(this, 328)));
        }
        C1036530cyG c1036530cyGV4 = V();
        if (c1036530cyGV4 != null && (mutableLiveData = c1036530cyGV4.f2826t) != null) {
            mutableLiveData.observe(this.a, new C053F(new ALambdaS908S0100000_24(this, 329)));
        }
    }

    public final void k0() {
        final HandyViewPager handyViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        final AssembleScaleView assembleScaleView;
        HorizonPagerAdapter.Holder currentViewHolder;
        ICommonHorizonView iCommonHorizonViewO0 = o0();
        if (iCommonHorizonViewO0 != null && (handyViewPager = iCommonHorizonViewO0.getHandyViewPager()) != null) {
            ICommonHorizonView iCommonHorizonViewO02 = o0();
            if ((iCommonHorizonViewO02 != null && (currentViewHolder = iCommonHorizonViewO02.getCurrentViewHolder()) != null && (assembleScaleView = (AssembleScaleView) currentViewHolder.j.LIZ.LIZ(R.id.lgv)) != null) || ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, 0)) != null && (assembleScaleView = (AssembleScaleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.lgv)) != null)) {
                assembleScaleView.setOnScaleChangeListener(this.u);
                assembleScaleView.setAllowParentInterceptTouchEventReachVerticalEdge(true);
                assembleScaleView.setImageScrollSpeed(2.0f);
                Runnable runnable = new Runnable() { // from class: X.0cyO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageUrlStruct imageUrlStruct;
                        int size;
                        String str;
                        String str2;
                        Map<String, Object> mapLIZ;
                        String str3;
                        String str4;
                        List<ImageUrlStruct> list;
                        List<ImageUrlStruct> list2;
                        Aweme aweme = this.a.h;
                        String str5 = null;
                        if (aweme != null && (list2 = aweme.images) != null) {
                            imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list2, handyViewPager.getCurrentItem());
                        } else {
                            imageUrlStruct = null;
                        }
                        CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                        int width = assembleScaleView.getWidth();
                        int height = assembleScaleView.getHeight();
                        commentFeedImageVHPlayerPresenter.getClass();
                        float fR0 = CommentFeedImageVHPlayerPresenter.r0(imageUrlStruct, width, height);
                        if (Float.compare(fR0, 1.0f) != 0) {
                            Aweme aweme2 = this.a.h;
                            if (aweme2 != null && (list = aweme2.images) != null) {
                                size = list.size();
                            } else {
                                size = 0;
                            }
                            if (size > 1) {
                                assembleScaleView.setScrollStateChangeInterceptor(new C1H12() { // from class: X.0cyX
                                    @Override // X.C1H12
                                    public final void intercept() {
                                    }
                                });
                                assembleScaleView.LJIILLIIL(fR0, handyViewPager.getWidth() / 2, 0.0f, true);
                            } else {
                                assembleScaleView.LJIILLIIL(fR0, handyViewPager.getWidth() / 2, 0.0f, false);
                            }
                            CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter2 = this.a;
                            commentFeedImageVHPlayerPresenter2.getClass();
                            if (fR0 < 1.0f) {
                                str = "shrink";
                            } else {
                                str = "enlarge";
                            }
                            Aweme aweme3 = commentFeedImageVHPlayerPresenter2.f;
                            Comment comment = commentFeedImageVHPlayerPresenter2.g;
                            C1035830cx8 c1035830cx8 = commentFeedImageVHPlayerPresenter2.d;
                            if (c1035830cx8 != null) {
                                str2 = c1035830cx8.LJFF;
                            } else {
                                str2 = null;
                            }
                            if (c1035830cx8 != null) {
                                str5 = c1035830cx8.LIZJ;
                                mapLIZ = c1035830cx8.LIZ();
                            } else {
                                mapLIZ = null;
                            }
                            C1048920dIF.LJIIIIZZ(aweme3, comment, str2, str, "long_image_auto_large", str5, mapLIZ);
                            if (fR0 < 1.0f) {
                                str3 = "zoomOut";
                            } else {
                                str3 = "zoomIn";
                            }
                            Aweme aweme4 = commentFeedImageVHPlayerPresenter2.h;
                            if (aweme4 == null || (str4 = (String) aweme4.getOtherParam("lynx_data")) == null) {
                                str4 = "";
                            }
                            C1036100cxZ.LIZJ(commentFeedImageVHPlayerPresenter2.n0(), str3, str4);
                        }
                    }
                };
                if (assembleScaleView.getHeight() > 0) {
                    runnable.run();
                } else {
                    TimonTransmit.android_view_View_post(assembleScaleView, runnable);
                }
            }
        }
    }

    @Override // X.AbstractC1035870cxC
    public final void c0() {
        String str;
        Map<String, Object> mapLIZ;
        String aid;
        String authorUid;
        String cid;
        HandyViewPager handyViewPager;
        C1035830cx8 c1035830cx8 = this.d;
        String strLIZJ = null;
        if (c1035830cx8 != null) {
            str = c1035830cx8.LJFF;
        } else {
            str = null;
        }
        Aweme aweme = this.f;
        Comment comment = this.g;
        if (c1035830cx8 != null) {
            mapLIZ = c1035830cx8.LIZ();
        } else {
            mapLIZ = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(aweme));
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (mapLIZ != null) {
            for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pic_inflow_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentActionStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentActionStatistics", "sendPicInflowSlideEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/util/Map;)V", ProfileManager.VERSION);
        this.n = false;
        QmiHandler.removeCallbacks2(this.q, this.l);
        ICommonHorizonView iCommonHorizonViewO0 = o0();
        if (iCommonHorizonViewO0 != null && (handyViewPager = iCommonHorizonViewO0.getHandyViewPager()) != null) {
            handyViewPager.LJJII(this.x);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFeed#ImageVH: onViewHolderUnSelected, outerCid=");
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            strLIZJ = C1044620dBJ.LIZJ(aweme2);
        }
        sb.append(strLIZJ);
        sb.append(", hash=");
        sb.append(System.identityHashCode(this));
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static void v0(AssembleScaleView assembleScaleView) {
        ViewParent parent;
        while (true) {
            if (assembleScaleView != 0) {
                parent = assembleScaleView.getParent();
            } else {
                parent = null;
            }
            if (!(parent instanceof ViewPager) && assembleScaleView != 0 && assembleScaleView.getParent() != null) {
                ViewParent parent2 = assembleScaleView.getParent();
                if (parent2 instanceof ViewGroup) {
                    assembleScaleView = (ViewGroup) parent2;
                    if (assembleScaleView != 0) {
                        assembleScaleView.setClipChildren(true);
                        assembleScaleView.setClipToPadding(true);
                    }
                } else {
                    assembleScaleView = 0;
                }
            } else {
                return;
            }
        }
    }

    public final void u0(int i) {
        HandyViewPager handyViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        AssembleScaleView assembleScaleView;
        ICommonHorizonView iCommonHorizonViewO0 = o0();
        if (iCommonHorizonViewO0 != null && (handyViewPager = iCommonHorizonViewO0.getHandyViewPager()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, i)) != null && (assembleScaleView = (AssembleScaleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.lgv)) != null) {
            assembleScaleView.LJIIL(false);
            v0(assembleScaleView);
        }
    }

    public final CoverImageView p0(Integer num) {
        HandyViewPager handyViewPager;
        int iN0;
        CoverImageView coverImageView;
        ICommonHorizonView iCommonHorizonViewO0 = o0();
        if (iCommonHorizonViewO0 != null && (handyViewPager = iCommonHorizonViewO0.getHandyViewPager()) != null && handyViewPager.getChildCount() > 0 && handyViewPager != null) {
            if (num != null) {
                iN0 = num.intValue();
            } else {
                iN0 = n0();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, iN0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (coverImageView = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.cover)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentFeed#ImageVH: getLivePhotoCover, cover=");
                sb.append(coverImageView);
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                return coverImageView;
            }
        }
        C1053000dOp.LJI("CommentFeed#ImageVH: getLivePhotoCover, cover=null");
        return null;
    }

    public final void s0(View view) {
        FragmentActivity activity;
        String str;
        VideoCommentPageParam videoCommentPageParam;
        InterfaceC1036670cyU interfaceC1036670cyU;
        C1035830cx8 c1035830cx8 = this.d;
        int pageType = 0;
        if (c1035830cx8 != null && c1035830cx8.LJIJ) {
            if (view != null) {
                view.setHapticFeedbackEnabled(false);
                return;
            }
            return;
        }
        if (C1044620dBJ.LJJIJIIJI(this.g) && (activity = this.a.getActivity()) != null) {
            C1036530cyG c1036530cyGV = V();
            BravoCommengLongPanelConfig bravoCommengLongPanelConfig = null;
            if (c1036530cyGV != null && c1036530cyGV.d != null) {
                C1036530cyG c1036530cyGV2 = V();
                if (c1036530cyGV2 != null && (interfaceC1036670cyU = c1036530cyGV2.d) != null) {
                    interfaceC1036670cyU.LJ(new C1036730cya(this.g, n0(), new ALambdaS908S0100000_24(this, 330)));
                    return;
                }
                return;
            }
            C1035830cx8 c1035830cx82 = this.d;
            if (c1035830cx82 == null || (str = c1035830cx82.LJFF) == null) {
                str = "";
            }
            CommentFeedFragment commentFeedFragment = this.a;
            Comment comment = this.g;
            Aweme aweme = this.f;
            if (c1035830cx82 != null && (videoCommentPageParam = c1035830cx82.LJIIIIZZ) != null) {
                pageType = videoCommentPageParam.getPageType();
            }
            C1035830cx8 c1035830cx83 = this.d;
            if (c1035830cx83 != null) {
                bravoCommengLongPanelConfig = c1035830cx83.LJJIIJZLJL;
            }
            C1048720dHv.LIZIZ(activity, commentFeedFragment, comment, aweme, str, pageType, bravoCommengLongPanelConfig, n0(), 64);
        }
        e0("commentfeed_longpress", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[EDGE_INSN: B:111:0x004b->B:22:0x004b BREAK  A[LOOP:0: B:18:0x003b->B:112:?]] */
    @Override // X.AbstractC1035870cxC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(int r6) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter.d0(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    @Override // X.AbstractC1035510cwc, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public static void i0(CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter, final CoverImageView coverImageView) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        commentFeedImageVHPlayerPresenter.getClass();
        if (coverImageView != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = coverImageView.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = coverImageView.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                final Function0 function0 = null;
                duration.setListener(new AnimatorListenerAdapter() { // from class: X.08Gg
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        coverImageView.setVisibility(8);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
            }
        }
    }

    public final void e0(String actionName, boolean z) {
        CommentRoot<?> commentRoot;
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        String strLIZIZ = C0O3W.LIZIZ(this.a);
        C1035830cx8 c1035830cx8 = this.d;
        if (c1035830cx8 != null) {
            commentRoot = c1035830cx8.LJI;
        } else {
            commentRoot = null;
        }
        C1041840d6p.LIZ(new C1041850d6q(actionName, strLIZIZ, commentRoot, this.g, z, 96), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0cyL] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter$viewPagerOnPageChangeListener$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0cxQ] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cxM] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter$horizonPlayListener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0cyN] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0cyW] */
    public CommentFeedImageVHPlayerPresenter(ViewGroup rootView, final CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = rootView;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, fragment, 4));
        this.k = new Runnable() { // from class: X.0cxQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Comment comment;
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                if (commentFeedImageVHPlayerPresenter.n) {
                    Aweme aweme = commentFeedImageVHPlayerPresenter.h;
                    if (aweme != null) {
                        comment = aweme.commentFeedOuterComment;
                    } else {
                        comment = null;
                    }
                    if (C1044620dBJ.LJJIJIL(comment)) {
                        C1053000dOp.LJI("CommentFeed#ImageVH: LivePhoto click dismiss");
                        fragment.uV(false, false);
                    }
                }
            }
        };
        this.l = new Runnable() { // from class: X.0cxM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Integer> mutableLiveData;
                C1036530cyG c1036530cyGV = this.a.V();
                if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.r) != null) {
                    mutableLiveData.setValue(0);
                }
            }
        };
        this.f9036m = new InterfaceC20181013r3() { // from class: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter$horizonPlayListener$1
            @Override // X.InterfaceC20181013r3
            public final void LLILZIL() {
            }

            @Override // X.InterfaceC20181013r3
            public final void onBufferedPercent(String str, long j, int i) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onBufferedTimeMs(String str, long j) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onBuffering(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onCompleteLoaded(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onDecoderBuffering(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPausePlay(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayCompleted(String str, int i) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayCompletedFirstTime(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayPause(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayPrepare(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayProgressChange(String str, long j, long j2) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayRelease(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayStop(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayStop(String str, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlaying(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPreRenderReady(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPreparePlay(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onResumePlay(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onRetryOnError(String str, MediaError mediaError) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onSeekEnd(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onSeekStart(String str, int i, float f) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onVideoSizeChanged(String str, int i, int i2) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayCompleted(String str) {
                ViewPropertyAnimator viewPropertyAnimatorAlpha;
                ViewPropertyAnimator duration;
                HorizonPagerAdapter.Holder currentViewHolder;
                String strLIZJ;
                C1036640cyR c1036640cyR;
                C1035520cwd c1035520cwd;
                String uri;
                List<ImageUrlStruct> list;
                ImageUrlStruct imageUrlStruct;
                Video video;
                VideoUrlModel playAddr;
                ICommonHorizonView iCommonHorizonViewO0 = this.a.o0();
                if (iCommonHorizonViewO0 != null) {
                    iCommonHorizonViewO0.stopLoop();
                }
                if (!this.a.n) {
                    return;
                }
                final CoverImageView coverImageViewP0 = null;
                if (CommentMultiImagesBugfixSettings.LIZ() && (c1035520cwd = this.a.e) != null && C1035480cwZ.LIZ(c1035520cwd)) {
                    Aweme aweme = this.a.h;
                    if (aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (video = imageUrlStruct.video) != null && (playAddr = video.getPlayAddr()) != null) {
                        uri = playAddr.getUri();
                    } else {
                        uri = null;
                    }
                    if (!Intrinsics.areEqual(str, uri)) {
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentFeed#ImageVH: onPlayCompleted, ");
                sb.append(str);
                sb.append(", ");
                sb.append(System.identityHashCode(this));
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                Aweme aweme2 = this.a.h;
                if (aweme2 != null && (strLIZJ = C1044620dBJ.LIZJ(aweme2)) != null && (c1036640cyR = (C1036640cyR) ((LinkedHashMap) C1036630cyQ.LIZ).get(strLIZJ)) != null) {
                    c1036640cyR.LJI = ProfileManager.VERSION;
                }
                if (CommentMultiIImagesOptSettings.LIZ()) {
                    ICommonHorizonView iCommonHorizonViewO02 = this.a.o0();
                    if (iCommonHorizonViewO02 != null && (currentViewHolder = iCommonHorizonViewO02.getCurrentViewHolder()) != null) {
                        coverImageViewP0 = (CoverImageView) currentViewHolder.j.LIZ.LIZ(R.id.cover);
                    }
                } else {
                    coverImageViewP0 = this.a.p0(null);
                }
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                final ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(commentFeedImageVHPlayerPresenter, this, coverImageViewP0, 16);
                commentFeedImageVHPlayerPresenter.getClass();
                if (coverImageViewP0 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = coverImageViewP0.animate();
                    if (viewPropertyAnimatorAnimate != null) {
                        viewPropertyAnimatorAnimate.cancel();
                    }
                    coverImageViewP0.setVisibility(0);
                    coverImageViewP0.setAlpha(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = coverImageViewP0.animate();
                    if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                        duration.setListener(new AnimatorListenerAdapter() { // from class: X.08Gh
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                coverImageViewP0.setVisibility(0);
                                Function0<Unit> function0 = aLambdaS298S0300000_24;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        });
                    }
                }
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayFailed(String str, MediaError mediaError) {
                Integer numValueOf;
                C1036640cyR c1036640cyR;
                String strLIZJ = C1044620dBJ.LIZJ(this.a.h);
                if (mediaError != null) {
                    numValueOf = Integer.valueOf(mediaError.errorCode);
                } else {
                    numValueOf = null;
                }
                if (strLIZJ != null && (c1036640cyR = (C1036640cyR) ((LinkedHashMap) C1036630cyQ.LIZ).get(strLIZJ)) != null) {
                    c1036640cyR.LIZ = "fail";
                    c1036640cyR.LIZLLL = numValueOf;
                }
            }

            @Override // X.InterfaceC20181013r3
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                HorizonPagerAdapter.Holder currentViewHolder;
                MutableLiveData<Integer> mutableLiveData;
                C1036640cyR c1036640cyR;
                C1035520cwd c1035520cwd;
                String uri;
                List<ImageUrlStruct> list;
                ImageUrlStruct imageUrlStruct;
                Video video;
                VideoUrlModel playAddr;
                if (!this.a.n) {
                    return;
                }
                View viewLIZ = null;
                if (CommentMultiImagesBugfixSettings.LIZ() && (c1035520cwd = this.a.e) != null && C1035480cwZ.LIZ(c1035520cwd)) {
                    Aweme aweme = this.a.h;
                    if (aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (video = imageUrlStruct.video) != null && (playAddr = video.getPlayAddr()) != null) {
                        uri = playAddr.getUri();
                    } else {
                        uri = null;
                    }
                    if (!Intrinsics.areEqual(str, uri)) {
                        return;
                    }
                }
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                commentFeedImageVHPlayerPresenter.s = true;
                String strLIZJ = C1044620dBJ.LIZJ(commentFeedImageVHPlayerPresenter.h);
                if (strLIZJ != null && (c1036640cyR = (C1036640cyR) ((LinkedHashMap) C1036630cyQ.LIZ).get(strLIZJ)) != null) {
                    c1036640cyR.LIZ = "success";
                    if (c1036640cyR.LIZJ == 0) {
                        c1036640cyR.LIZJ = System.currentTimeMillis();
                    }
                }
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter2 = this.a;
                QmiHandler.removeCallbacks2(commentFeedImageVHPlayerPresenter2.q, commentFeedImageVHPlayerPresenter2.l);
                C1036530cyG c1036530cyGV = this.a.V();
                if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.r) != null) {
                    mutableLiveData.setValue(-1);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentFeed#ImageVH: LivePhoto onRenderFirstFrame, inner ");
                sb.append(str);
                sb.append(", ");
                sb.append(System.identityHashCode(this));
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                CoverImageView coverImageViewP0 = this.a.p0(null);
                final CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter3 = this.a;
                if (CommentMultiIImagesOptSettings.LIZ()) {
                    ICommonHorizonView iCommonHorizonViewO0 = this.a.o0();
                    if (iCommonHorizonViewO0 != null && (currentViewHolder = iCommonHorizonViewO0.getCurrentViewHolder()) != null) {
                        viewLIZ = currentViewHolder.j.LIZ.LIZ(R.id.cover);
                    }
                } else {
                    viewLIZ = coverImageViewP0;
                }
                View viewQ0 = commentFeedImageVHPlayerPresenter3.q0();
                if (viewQ0 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewQ0, new ACListenerS43S0100000_6(commentFeedImageVHPlayerPresenter3, 425));
                }
                View viewQ02 = commentFeedImageVHPlayerPresenter3.q0();
                if (viewQ02 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewQ02, new View.OnLongClickListener() { // from class: X.0525
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, AnonymousClass0525.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(AnonymousClass0525 anonymousClass0525, View view) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",3,");
                                    sb2.append(anonymousClass0525.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.uim.fra.vie.CommentFeedImageVHPlayerPresenter$liveGestureEventHandle$2", "com_ss_android_ugc_aweme_commentfeed_uimodule_fragment_viewholder_CommentFeedImageVHPlayerPresenter$liveGestureEventHandle$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            commentFeedImageVHPlayerPresenter3.s0(view);
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                }
                if (viewLIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLIZ, new View.OnLongClickListener() { // from class: X.0526
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, AnonymousClass0526.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(AnonymousClass0526 anonymousClass0526, View view) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",3,");
                                    sb2.append(anonymousClass0526.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.uim.fra.vie.CommentFeedImageVHPlayerPresenter$liveGestureEventHandle$3", "com_ss_android_ugc_aweme_commentfeed_uimodule_fragment_viewholder_CommentFeedImageVHPlayerPresenter$liveGestureEventHandle$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            commentFeedImageVHPlayerPresenter3.s0(view);
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    viewLIZ.performHapticFeedback(1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS43S0100000_6(commentFeedImageVHPlayerPresenter3, 426));
                }
                CommentFeedImageVHPlayerPresenter.i0(this.a, coverImageViewP0);
            }

            @Override // X.InterfaceC20181013r3
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                C1036660cyT.onPlayerInternalEvent(this, str, i, jSONObject);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CommentFeedImageVHPlayerPresenter_<init>_handler");
        this.q = transmitHandler;
        this.u = new InterfaceC1665970tLU() { // from class: X.0cyN
            @Override // X.InterfaceC1665970tLU
            public final void LIZLLL(float f, float f2, float f3) {
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJIIIIZZ(float f, float f2, float f3, float f4, float f5) {
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJIIL(float f, float f2, float f3, float f4) {
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJIILJJIL(MotionEvent motionEvent, float f, float f2) {
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJIILLIIL() {
            }

            @Override // X.InterfaceC1665970tLU
            public final void onTap() {
                fragment.uV(false, false);
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJIIJ() {
                C1036530cyG c1036530cyGV;
                MutableLiveData<Boolean> mutableLiveData;
                MutableLiveData<Boolean> mutableLiveData2;
                C1036530cyG c1036530cyGV2 = this.a.V();
                if (c1036530cyGV2 != null) {
                    c1036530cyGV2.j = "click_pic_cmt";
                }
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                if (!commentFeedImageVHPlayerPresenter.o) {
                    C1036530cyG c1036530cyGV3 = commentFeedImageVHPlayerPresenter.V();
                    if (c1036530cyGV3 != null && (mutableLiveData2 = c1036530cyGV3.n) != null) {
                        mutableLiveData2.setValue(Boolean.FALSE);
                    }
                } else if (commentFeedImageVHPlayerPresenter.p && (c1036530cyGV = commentFeedImageVHPlayerPresenter.V()) != null && (mutableLiveData = c1036530cyGV.n) != null) {
                    mutableLiveData.setValue(Boolean.FALSE);
                }
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter2 = this.a;
                commentFeedImageVHPlayerPresenter2.o = false;
                commentFeedImageVHPlayerPresenter2.p = false;
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJI(C2355051H0q c2355051H0q) {
                boolean zBooleanValue;
                MutableLiveData<String> mutableLiveData;
                MutableLiveData<Boolean> mutableLiveData2;
                MutableLiveData<Boolean> mutableLiveData3;
                Boolean value;
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                C1036530cyG c1036530cyGV = commentFeedImageVHPlayerPresenter.V();
                if (c1036530cyGV != null && (mutableLiveData3 = c1036530cyGV.n) != null && (value = mutableLiveData3.getValue()) != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                commentFeedImageVHPlayerPresenter.p = zBooleanValue;
                C1036530cyG c1036530cyGV2 = this.a.V();
                if (c1036530cyGV2 != null && (mutableLiveData2 = c1036530cyGV2.n) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
                C1036530cyG c1036530cyGV3 = this.a.V();
                if (c1036530cyGV3 != null && (mutableLiveData = c1036530cyGV3.E) != null) {
                    mutableLiveData.setValue("start");
                }
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJFF(C2355051H0q c2355051H0q) {
                HandyViewPager handyViewPager;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                String str;
                String str2;
                Map<String, Object> mapLIZ;
                String str3;
                String str4;
                MutableLiveData<String> mutableLiveData;
                C1036530cyG c1036530cyGV = this.a.V();
                if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.E) != null) {
                    mutableLiveData.setValue("end");
                }
                AssembleScaleView assembleScaleViewM0 = this.a.m0();
                if (assembleScaleViewM0 != null) {
                    CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                    if (assembleScaleViewM0.getScale() < 1.0d) {
                        commentFeedImageVHPlayerPresenter.o = true;
                    }
                    float scale = assembleScaleViewM0.getScale();
                    ICommonHorizonView iCommonHorizonViewO0 = commentFeedImageVHPlayerPresenter.o0();
                    if (iCommonHorizonViewO0 != null && (handyViewPager = iCommonHorizonViewO0.getHandyViewPager()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, handyViewPager.getCurrentItem())) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.lgv) != null) {
                        if (scale < 1.0f) {
                            str = "shrink";
                        } else {
                            str = "enlarge";
                        }
                        C1035830cx8 c1035830cx8 = commentFeedImageVHPlayerPresenter.d;
                        String str5 = null;
                        if (c1035830cx8 != null) {
                            str2 = c1035830cx8.LIZJ;
                        } else {
                            str2 = null;
                        }
                        Aweme aweme = commentFeedImageVHPlayerPresenter.f;
                        Comment comment = commentFeedImageVHPlayerPresenter.g;
                        if (c1035830cx8 != null) {
                            str5 = c1035830cx8.LJFF;
                            mapLIZ = c1035830cx8.LIZ();
                        } else {
                            mapLIZ = null;
                        }
                        C1048920dIF.LJIIIIZZ(aweme, comment, str5, str, "pinch", str2, mapLIZ);
                        if (scale < 1.0f) {
                            str3 = "zoomOut";
                        } else {
                            str3 = "zoomIn";
                        }
                        Aweme aweme2 = commentFeedImageVHPlayerPresenter.h;
                        if (aweme2 == null || (str4 = (String) aweme2.getOtherParam("lynx_data")) == null) {
                            str4 = "";
                        }
                        C1036100cxZ.LIZJ(commentFeedImageVHPlayerPresenter.n0(), str3, str4);
                    }
                }
            }

            @Override // X.InterfaceC1665970tLU
            public final void LJII(float f, MotionEvent motionEvent) {
                ImageUrlStruct imageUrlStruct;
                MutableLiveData<Boolean> mutableLiveData;
                MutableLiveData<Boolean> mutableLiveData2;
                String str;
                Aweme aweme;
                String str2;
                Map<String, Object> mapLIZ;
                String str3;
                String str4;
                float f2;
                MutableLiveData<Boolean> mutableLiveData3;
                List<ImageUrlStruct> list;
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                if (commentFeedImageVHPlayerPresenter.n && motionEvent != null) {
                    AssembleScaleView assembleScaleViewM0 = commentFeedImageVHPlayerPresenter.m0();
                    if (assembleScaleViewM0 != null) {
                        Aweme aweme2 = commentFeedImageVHPlayerPresenter.h;
                        String str5 = null;
                        if (aweme2 != null && (list = aweme2.images) != null) {
                            imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, commentFeedImageVHPlayerPresenter.n0());
                        } else {
                            imageUrlStruct = null;
                        }
                        float fR0 = CommentFeedImageVHPlayerPresenter.r0(imageUrlStruct, assembleScaleViewM0.getWidth(), assembleScaleViewM0.getHeight());
                        float fFloatValue = 3.0f;
                        if (Float.compare(fR0, 1.0f) != 0) {
                            if (Math.abs(assembleScaleViewM0.getScale() - fR0) < 0.1d) {
                                Float fLIZ = ((C03AA) CommentFeedImageDoubleClickExp.LIZIZ.getValue()).LIZ();
                                if (fLIZ != null) {
                                    fFloatValue = fLIZ.floatValue();
                                }
                                f2 = fFloatValue * fR0;
                            } else {
                                f2 = fR0;
                            }
                            assembleScaleViewM0.LJIILLIIL(f2, motionEvent.getX(), motionEvent.getY(), false);
                            C1036530cyG c1036530cyGV = commentFeedImageVHPlayerPresenter.V();
                            if (c1036530cyGV != null && (mutableLiveData3 = c1036530cyGV.n) != null) {
                                mutableLiveData3.setValue(Boolean.TRUE);
                            }
                            if (f2 < 1.0f) {
                                str = "shrink";
                            } else {
                                str = "enlarge";
                            }
                        } else if (assembleScaleViewM0.getScale() == 1.0f) {
                            Float fLIZ2 = ((C03AA) CommentFeedImageDoubleClickExp.LIZIZ.getValue()).LIZ();
                            if (fLIZ2 != null) {
                                fFloatValue = fLIZ2.floatValue();
                            }
                            assembleScaleViewM0.LJIILLIIL(fFloatValue, motionEvent.getX(), motionEvent.getY(), false);
                            C1036530cyG c1036530cyGV2 = commentFeedImageVHPlayerPresenter.V();
                            if (c1036530cyGV2 != null && (mutableLiveData2 = c1036530cyGV2.n) != null) {
                                mutableLiveData2.setValue(Boolean.TRUE);
                            }
                            str = "enlarge";
                        } else {
                            C1036530cyG c1036530cyGV3 = commentFeedImageVHPlayerPresenter.V();
                            if (c1036530cyGV3 != null && (mutableLiveData = c1036530cyGV3.n) != null) {
                                mutableLiveData.setValue(Boolean.FALSE);
                            }
                            str = "shrink";
                        }
                        Aweme aweme3 = commentFeedImageVHPlayerPresenter.h;
                        if (aweme3 != null) {
                            aweme = aweme3.commentFeedOuterAweme;
                        } else {
                            aweme = null;
                        }
                        Comment comment = commentFeedImageVHPlayerPresenter.g;
                        C1035830cx8 c1035830cx8 = commentFeedImageVHPlayerPresenter.d;
                        if (c1035830cx8 != null) {
                            str2 = c1035830cx8.LJFF;
                        } else {
                            str2 = null;
                        }
                        if (c1035830cx8 != null) {
                            str5 = c1035830cx8.LIZJ;
                            mapLIZ = c1035830cx8.LIZ();
                        } else {
                            mapLIZ = null;
                        }
                        C1048920dIF.LJIIIIZZ(aweme, comment, str2, str, "double_click", str5, mapLIZ);
                        if (fR0 < 1.0f) {
                            str3 = "zoomOut";
                        } else {
                            str3 = "zoomIn";
                        }
                        Aweme aweme4 = commentFeedImageVHPlayerPresenter.h;
                        if (aweme4 == null || (str4 = (String) aweme4.getOtherParam("lynx_data")) == null) {
                            str4 = "";
                        }
                        C1036100cxZ.LIZJ(commentFeedImageVHPlayerPresenter.n0(), str3, str4);
                    }
                    commentFeedImageVHPlayerPresenter.e0("commentfeed_doubletap", true);
                }
            }
        };
        this.v = new IHorizonProgressEnable() { // from class: X.0cyW
            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkRepeatEnabled() {
                return false;
            }

            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkTaskEnable() {
                return true;
            }

            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final Boolean checkNextEnabled() {
                return Boolean.FALSE;
            }
        };
        this.w = new InterfaceC1660680tCx() { // from class: X.0cyL
            @Override // X.InterfaceC1660680tCx
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC1660680tCx
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC1660680tCx
            public final void LIZ() {
                C1035520cwd c1035520cwd = this.LIZ.e;
                if (c1035520cwd != null && C1035480cwZ.LIZ(c1035520cwd)) {
                    return;
                }
                C1036530cyG c1036530cyGV = this.LIZ.V();
                if (c1036530cyGV != null) {
                    c1036530cyGV.j = "slide";
                }
                this.LIZ.e0("commentfeed_rightpan", false);
                fragment.uV(false, true);
            }

            @Override // X.InterfaceC1660680tCx
            public final void LIZJ() {
                C1035520cwd c1035520cwd = this.LIZ.e;
                if (c1035520cwd != null && C1035480cwZ.LIZ(c1035520cwd)) {
                    return;
                }
                C1036530cyG c1036530cyGV = this.LIZ.V();
                if (c1036530cyGV != null) {
                    c1036530cyGV.j = "slide";
                }
                this.LIZ.e0("commentfeed_leftpan", false);
                fragment.uV(false, true);
            }
        };
        this.x = new ViewPager.SimpleOnPageChangeListener() { // from class: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter$viewPagerOnPageChangeListener$1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                MutableLiveData<Boolean> mutableLiveData;
                String str;
                Aweme aweme;
                String str2;
                Map<String, Object> mapLIZ;
                String cid;
                User author;
                User user;
                int i2;
                C1035830cx8 c1035830cx8;
                Aweme awemeT;
                MutableLiveData<Integer> mutableLiveData2;
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
                QmiHandler.removeCallbacks2(commentFeedImageVHPlayerPresenter.q, commentFeedImageVHPlayerPresenter.l);
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter2 = this.a;
                boolean z = false;
                commentFeedImageVHPlayerPresenter2.f9037t = false;
                commentFeedImageVHPlayerPresenter2.s = false;
                C1036530cyG c1036530cyGV = commentFeedImageVHPlayerPresenter2.V();
                if (c1036530cyGV != null && (mutableLiveData2 = c1036530cyGV.B) != null) {
                    mutableLiveData2.setValue(Integer.valueOf(i));
                }
                if (CommentMultiIImagesOptSettings.LIZ()) {
                    AssembleScaleView assembleScaleViewM0 = this.a.m0();
                    if (assembleScaleViewM0 != null) {
                        assembleScaleViewM0.LJIIL(true);
                    }
                } else {
                    C1036530cyG c1036530cyGV2 = this.a.V();
                    if (c1036530cyGV2 != null && (mutableLiveData = c1036530cyGV2.n) != null) {
                        mutableLiveData.setValue(Boolean.FALSE);
                    }
                }
                CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter3 = this.a;
                C1035830cx8 c1035830cx82 = commentFeedImageVHPlayerPresenter3.d;
                if (c1035830cx82 != null && i == c1035830cx82.LJIIJ && !commentFeedImageVHPlayerPresenter3.r) {
                    commentFeedImageVHPlayerPresenter3.r = true;
                } else {
                    commentFeedImageVHPlayerPresenter3.r = true;
                    Aweme aweme2 = commentFeedImageVHPlayerPresenter3.h;
                    String uid = null;
                    if (aweme2 == null || (str = (String) aweme2.getOtherParam("lynx_data")) == null) {
                        str = "";
                    }
                    C1036100cxZ.LIZJ(i, "sideslip", str);
                    C1036530cyG c1036530cyGV3 = commentFeedImageVHPlayerPresenter3.V();
                    if (c1036530cyGV3 != null) {
                        C1036530cyG c1036530cyGV4 = commentFeedImageVHPlayerPresenter3.V();
                        if (c1036530cyGV4 != null) {
                            i2 = c1036530cyGV4.k + 1;
                        } else {
                            i2 = 0;
                        }
                        c1036530cyGV3.k = i2;
                    }
                    C1036530cyG c1036530cyGV5 = commentFeedImageVHPlayerPresenter3.V();
                    if (c1036530cyGV5 != null) {
                        c1036530cyGV5.l = true;
                    }
                    Aweme aweme3 = commentFeedImageVHPlayerPresenter3.h;
                    if (aweme3 != null) {
                        aweme = aweme3.commentFeedOuterAweme;
                    } else {
                        aweme = null;
                    }
                    Comment comment = commentFeedImageVHPlayerPresenter3.g;
                    C1035830cx8 c1035830cx83 = commentFeedImageVHPlayerPresenter3.d;
                    if (c1035830cx83 != null) {
                        str2 = c1035830cx83.LJFF;
                        mapLIZ = c1035830cx83.LIZ();
                    } else {
                        str2 = null;
                        mapLIZ = null;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
                    eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
                    if (comment != null) {
                        cid = comment.getCid();
                    } else {
                        cid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("comment_id", cid);
                    if (aweme != null) {
                        author = aweme.getAuthor();
                    } else {
                        author = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJIL(author) ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    eventMapBuilderNewBuilder.appendParam("is_cmt_author", C1044620dBJ.LJJIFFI(comment));
                    if (comment != null && (user = comment.getUser()) != null) {
                        uid = user.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("cmt_author_id", uid);
                    if (mapLIZ != null) {
                        for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("pic_inflow_horizontal_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentFeedMobStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentFeedMobStatistics", "commentFeedHorizontalSlide", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/util/Map;)V", "0");
                }
                MapModeKtxKt.runOnUiThread(this, 200L, new ALambdaS168S0101000_24(this.a, i, 0));
                boolean zLIZIZ = C1036100cxZ.LIZIZ(i, this.a.T());
                if (zLIZIZ || ((awemeT = this.a.T()) != null && C1044620dBJ.LJJIJLIJ(i, awemeT))) {
                    CoverImageView coverImageViewP0 = this.a.p0(Integer.valueOf(i));
                    this.a.getClass();
                    if (coverImageViewP0 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = coverImageViewP0.animate();
                        if (viewPropertyAnimatorAnimate != null) {
                            viewPropertyAnimatorAnimate.cancel();
                        }
                        coverImageViewP0.setVisibility(0);
                        coverImageViewP0.setAlpha(1.0f);
                    }
                    ICommonHorizonView iCommonHorizonViewO0 = this.a.o0();
                    if (iCommonHorizonViewO0 != null) {
                        if (!zLIZIZ || ((c1035830cx8 = this.a.d) != null && c1035830cx8.LJJI)) {
                            z = true;
                        }
                        iCommonHorizonViewO0.setVideoMute(z);
                    }
                    MapModeKtxKt.runOnUiThread(this, 300L, new ALambdaS855S0100000_24(this.a, 411));
                }
            }
        };
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 410));
    }

    public final void f0(AssembleScaleView assembleScaleView, int i) {
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        float fCoerceAtLeast = C3236017f.LIZ;
        Aweme aweme = this.h;
        if (aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && imageUrlStruct.width > 0 && assembleScaleView.getHeight() > 0 && imageUrlStruct.height > imageUrlStruct.width * 3.0f) {
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((assembleScaleView.getWidth() * imageUrlStruct.height) / (imageUrlStruct.width * assembleScaleView.getHeight())) * 3.0f, fCoerceAtLeast);
        }
        assembleScaleView.setMaxScale(fCoerceAtLeast);
        assembleScaleView.setScaleMaxResetGesturePosition(true);
    }

    public static float r0(ImageUrlStruct imageUrlStruct, int i, int i2) {
        int i3;
        if (imageUrlStruct != null && (i3 = imageUrlStruct.width) > 0 && i2 > 0) {
            float f = i3;
            if (imageUrlStruct.height > 3.0f * f) {
                return (i * r3) / (f * i2);
            }
            return 1.0f;
        }
        return 1.0f;
    }
}
