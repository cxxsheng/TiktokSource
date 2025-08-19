package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1025120cfr;
import X.C10W7;
import X.C1318760kJT;
import X.C1404830mYI;
import X.C14BS;
import X.C1672040tVH;
import X.C2026907q4;
import X.C2036107rY;
import X.C2146908Mm;
import X.C21620319cc;
import X.C21629519e6;
import X.C536001wB;
import X.C536101wC;
import X.C556160Lkp;
import X.C814870Vr8;
import X.C816660Vu1;
import X.C923530a20;
import X.C978530bSi;
import X.InterfaceC1668290tPE;
import X.InterfaceC1672090tVM;
import X.InterfaceC1969107gk;
import X.InterfaceC818090VwK;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckExp;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedTitleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class FeedSyncTitlePresenter extends QPresenter implements InterfaceC1672090tVM {
    public Aweme a;
    public String b;
    public int c;
    public FeedItemFragmentVM d;
    public C1318760kJT e;
    public int f;
    public VideoItemParams g;
    public final Function1<FollowStatus, Unit> h = new ALambdaS917S0100000_33(this, 300);
    public final Function1<C10W7, Unit> i = new ALambdaS917S0100000_33(this, 301);
    public final C536001wB j = new C536001wB(this.h);
    public final C536101wC k = new C536101wC(this.i);

    @Override // X.InterfaceC1672090tVM
    public final String LLJJJJ() {
        return "nickname";
    }

    @Override // X.InterfaceC1672090tVM
    public final Aweme G() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0tYg
        };
    }

    public float U() {
        return FeedUiOptAB.LIZ(17.0f);
    }

    public int W() {
        return UnitUtils.dp2px(16.0d);
    }

    @Override // X.InterfaceC1672090tVM
    public final Object LLLLZLL() {
        return getQuery().find(R.id.title).getText();
    }

    @Override // X.InterfaceC1672090tVM
    public final boolean isAvailable() {
        return getQuery().find(R.id.title).isVisible();
    }

    @Override // X.InterfaceC1672090tVM
    public final void LJLIL() {
        getQuery().find(R.id.title).text("");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData qLiveData;
        getQuery().find(R.id.title).clickListener(null);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LIZIZ(this.j);
        iUserService.LJIILJJIL(this.k);
        if (FeedConsistencyCheckExp.LIZ("nickname") && (feedItemFragmentVM = this.d) != null && (qLiveData = (QLiveData) feedItemFragmentVM.Y6.getValue()) != null) {
            qLiveData.postValue(TuplesKt.to(Boolean.FALSE, this));
        }
    }

    public final int T() {
        float f;
        C2036107rY c2036107rYLIZ;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        Integer numLJIIJJI = c21620319cc.LIZJ().LJIIJJI();
        if (numLJIIJJI != null) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJIIJJI.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (FeedTitleLargeFontAdaption.LIZ() && (c2036107rYLIZ = c21620319cc.dataService().LIZ()) != null) {
            f = c2036107rYLIZ.LIZJ / 16.0f;
        } else {
            f = 1.0f;
        }
        return W() * ((int) f);
    }

    public void X() {
        int iLJJIFFI;
        String uid;
        String secUid;
        String aid;
        User author;
        User author2;
        CrashlyticsWrapper.log(4, "FeedAvatarView", "VideoViewHolder rev liveData!");
        Integer numValueOf = null;
        C1318760kJT c1318760kJT = null;
        if (this.e != null) {
            C1318760kJT c1318760kJT2 = this.e;
            if (c1318760kJT2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
                c1318760kJT2 = null;
            }
            c1318760kJT2.bl1(Boolean.TRUE, "dismiss_dou_pop");
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
        }
        InterfaceC1668290tPE interfaceC1668290tPELJII = C14BS.LIZIZ.LJII();
        VideoItemParams videoItemParams = this.g;
        boolean z = false;
        if (videoItemParams != null) {
            iLJJIFFI = videoItemParams.LJJIFFI();
        } else {
            iLJJIFFI = 0;
        }
        if (!interfaceC1668290tPELJII.LLLF(iLJJIFFI) && !(getQContext().context() instanceof InterfaceC1969107gk)) {
            if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() && ((C21629519e6.LJIJI(this.a) || C21629519e6.LJJJZ(this.a)) && Intrinsics.areEqual(this.b, "close_friends_moment"))) {
                C1318760kJT c1318760kJT3 = this.e;
                if (c1318760kJT3 != null) {
                    c1318760kJT = c1318760kJT3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
                }
                c1318760kJT.bl1("click_title", "to_profile");
                return;
            }
            C1672040tVH c1672040tVH = new C1672040tVH(getQContext().context().hashCode(), 0);
            if (!TextUtils.isEmpty("click_title")) {
                c1672040tVH.LIZJ = "click_title";
            }
            String str = this.b;
            if (this.f == 1) {
                z = true;
            }
            C923530a20.LIZ(new C1404830mYI(str, z), c1672040tVH);
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getQContext().context(), "aweme://user/profile/");
        Aweme aweme = this.a;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        smartRouteBuildRoute.withParam("uid", uid);
        Aweme aweme2 = this.a;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            secUid = author.getSecUid();
        } else {
            secUid = null;
        }
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        Aweme aweme3 = this.a;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        smartRouteBuildRoute.withParam("video_id", aid);
        smartRouteBuildRoute.withParam("enter_from", this.b);
        Aweme aweme4 = this.a;
        if (aweme4 != null) {
            numValueOf = Integer.valueOf(aweme4.getAwemeType());
        }
        smartRouteBuildRoute.withParam("extra_aweme_type", numValueOf);
        smartRouteBuildRoute.withParam("last_previous_page", this.b);
        smartRouteBuildRoute.open();
    }

    @Override // X.InterfaceC1672090tVM
    public final Object LLIIJLIL(Aweme aweme) {
        return V(aweme);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        ViewGroup viewGroupLIZ;
        ViewGroup rootView;
        View view;
        ViewGroup viewGroupLIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE && FeedLargeScreenAdaption.LIZIZ()) {
            InterfaceC818090VwK componentContext = getComponentContext();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (componentContext != null && (view = componentContext.getView()) != null && (viewGroupLIZ2 = C2146908Mm.LIZ(view)) != null) {
                viewGroupLIZ = C2146908Mm.LIZ(viewGroupLIZ2);
            } else {
                viewGroupLIZ = null;
            }
            InterfaceC818090VwK componentContext2 = getComponentContext();
            if (componentContext2 != null && (rootView = componentContext2.getRootView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jm);
            }
            if (viewGroupLIZ != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C814870Vr8.LIZ(new BreakPointConfig(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), new ALambdaS492S0200000_19(viewGroupLIZ, this, 82));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(final QModel qModel) {
        String eventType;
        QLiveData qLiveData;
        C1025120cfr c1025120cfr;
        Object parent;
        VideoItemParams videoItemParams;
        if (qModel == null) {
            return;
        }
        boolean z = qModel instanceof VideoItemParams;
        if (z) {
            VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
            if (!AggregatedPlayerRefactorExperiment.LJ(videoItemParams2) && videoItemParams2.LJJJLIIL()) {
                getQuery().find(R.id.title).gone();
                return;
            }
            ((VideoItemParams) qModel).LJJJJIZL();
        }
        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
        User author = null;
        if (z && (videoItemParams = (VideoItemParams) qModel) != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (playletHelper.LJIJJLI(eventType)) {
            View viewViewNullable = getQuery().find(R.id.title).viewNullable();
            if (viewViewNullable != null && (parent = viewViewNullable.getParent()) != null && (parent instanceof ViewGroup)) {
                ((View) parent).setVisibility(8);
                return;
            }
            return;
        }
        VideoItemParams videoItemParams3 = (VideoItemParams) qModel;
        this.g = videoItemParams3;
        this.a = videoItemParams3.getAweme();
        C1318760kJT mDataCenter = videoItemParams3.mDataCenter;
        Intrinsics.checkNotNullExpressionValue(mDataCenter, "mDataCenter");
        this.e = mDataCenter;
        this.c = videoItemParams3.getPageType();
        this.b = videoItemParams3.getEventType();
        Intrinsics.checkNotNullExpressionValue(videoItemParams3.LJIJI(), "getEnterMethodValue(...)");
        this.f = videoItemParams3.LJI();
        if (videoItemParams3.getAweme() != null) {
            getQuery().find(R.id.title).clickListener(new View.OnClickListener() { // from class: X.0tfm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1678550tfm.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x0174  */
                /* JADX WARN: Removed duplicated region for block: B:76:0x0176  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(X.ViewOnClickListenerC1678550tfm r23, android.view.View r24) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1786
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1678550tfm.LIZ(X.0tfm, android.view.View):void");
                }
            });
        }
        Aweme aweme = videoItemParams3.getAweme();
        if (aweme != null) {
            author = aweme.getAuthor();
        }
        if (author != null) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (StringUtils.equal(author.getUid(), curUser.getUid())) {
                author.roomId = curUser.roomId;
            }
            getQuery().find(R.id.title).text(V(this.a));
            C978530bSi c978530bSi = C978530bSi.LIZ;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter.onBind.3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    TextView textView;
                    TextPaint paint;
                    int fontMetricsInt;
                    TextView textView2;
                    ViewGroup.LayoutParams layoutParams;
                    TextView textView3;
                    float fU = FeedSyncTitlePresenter.this.U();
                    Query queryFind = FeedSyncTitlePresenter.this.getQuery().find(R.id.title);
                    FeedSyncTitlePresenter feedSyncTitlePresenter = FeedSyncTitlePresenter.this;
                    C816660Vu1 c816660Vu1LIZ = C21620319cc.LIZIZ.LIZJ().LIZ();
                    if (c816660Vu1LIZ != null) {
                        queryFind.textSize(1, c816660Vu1LIZ.LIZ);
                        Integer num = c816660Vu1LIZ.LIZIZ;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (Build.VERSION.SDK_INT >= 28) {
                                View view = feedSyncTitlePresenter.getView();
                                if ((view instanceof TextView) && (textView3 = (TextView) view) != null) {
                                    textView3.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                }
                                View view2 = feedSyncTitlePresenter.getView();
                                if ((view2 instanceof TextView) && view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }
                            } else {
                                View view3 = feedSyncTitlePresenter.getView();
                                if ((view3 instanceof TextView) && (textView = (TextView) view3) != null && (paint = textView.getPaint()) != null && (fontMetricsInt = paint.getFontMetricsInt(null)) != 0 && iIntValue != fontMetricsInt) {
                                    View view4 = feedSyncTitlePresenter.getView();
                                    if ((view4 instanceof TextView) && (textView2 = (TextView) view4) != null) {
                                        textView2.setLineSpacing(iIntValue - fontMetricsInt, 1.0f);
                                    }
                                }
                            }
                        }
                    } else {
                        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                        if (iLargeFontModeServiceLIZ != null) {
                            fU = iLargeFontModeServiceLIZ.getSpecialDipSize(fU);
                        }
                        queryFind.textSize(1, fU);
                    }
                    return Unit.INSTANCE;
                }
            };
            c978530bSi.getClass();
            C978530bSi.LIZJ(function0);
            TextPaint paint = ((TextView) getQuery().find(R.id.title).view()).getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            paint.setFakeBoldText(true);
        } else {
            getQuery().find(R.id.title).text(V(this.a));
        }
        if (videoItemParams3.getAweme() != null && ((!videoItemParams3.getAweme().isCanPlay() || (videoItemParams3.getAweme().isDelete() && !videoItemParams3.getAweme().isSoftDelete())) && !C2026907q4.LIZIZ(videoItemParams3.getAweme()))) {
            getQuery().find(R.id.title).visibility(4);
        } else {
            getQuery().find(R.id.title).visibility(0);
        }
        videoItemParams3.LJJJJIZL();
        if (!AggregatedPlayerRefactorExperiment.LJ(videoItemParams3) && videoItemParams3.LJJJLIIL()) {
            getQuery().find(R.id.title).visibility(8);
        }
        ViewCompat.setAccessibilityDelegate(getQuery().find(R.id.title).view(), new AccessibilityDelegateCompat() { // from class: X.0htp
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (Build.VERSION.SDK_INT >= 28) {
                    info.setTooltipText(this.a.getQContext().context().getResources().getString(R.string.__res_0x7f1176e2));
                } else {
                    info.setContentDescription(this.a.getQContext().context().getResources().getString(R.string.__res_0x7f1176e2));
                }
            }
        });
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIII(this.j);
        iUserService.LJIIIZ(this.k);
        if (FeedConsistencyCheckExp.LIZ("nickname")) {
            if (this.d == null) {
                VideoItemParams videoItemParams4 = this.g;
                if (videoItemParams4 != null && (c1025120cfr = videoItemParams4.feedItemFragment) != null) {
                    this.d = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
                } else {
                    return;
                }
            }
            FeedItemFragmentVM feedItemFragmentVM = this.d;
            if (feedItemFragmentVM != null && (qLiveData = (QLiveData) feedItemFragmentVM.Y6.getValue()) != null) {
                qLiveData.postValue(TuplesKt.to(Boolean.TRUE, this));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0076, code lost:
    
        if (r6 != null) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence V(com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter.V(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.CharSequence");
    }

    @Override // X.InterfaceC1672090tVM
    public final void LLLZL(Aweme safeData, VideoItemParams safeModel) {
        Intrinsics.checkNotNullParameter(safeModel, "safeModel");
        Intrinsics.checkNotNullParameter(safeData, "safeData");
        onBind(safeModel);
    }
}
