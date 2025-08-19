package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C1072340du1;
import X.C14KU;
import X.C14KW;
import X.C20265814Bh;
import X.C20266714Bq;
import X.C20288914Ke;
import X.C20289014Kf;
import X.C20289114Kg;
import X.C21621719cq;
import X.C818380Vwn;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.presenter.newstyle.FeedSocialStyleTimeAndTagSwiperPresenter;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggOrientation;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentOrientation;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleHideMusicExp;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleIconType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.AFLambdaS441S0000000_28;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class FeedSocialStyleRootModule extends FeedBasicModeModule {
    public final int a;
    public final View b;
    public final boolean c;
    public final int d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialStyleRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new FeedSocialStyleTimeAndTagSwiperPresenter(this.b, ((Boolean) this.e.getValue()).booleanValue()));
        qGroupPresenter2.add(new C818380Vwn() { // from class: X.0W30

            /* renamed from: m, reason: collision with root package name */
            public FrameLayout f2362m;
            public FrameLayout n;

            @Override // X.C818380Vwn
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.f2362m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ikc);
                this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ikg);
            }

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                if (FamiliarFeedService.INSTANCE.shouldHideCommentIcon(this.j)) {
                    FrameLayout frameLayout = this.f2362m;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                } else {
                    FrameLayout frameLayout2 = this.f2362m;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(0);
                    }
                }
                if (C21629519e6.LJJIL(this.j)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ikg);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                    if (NewStoryNewStyleIconType.LIZ() == 2) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b_j);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            C1072340du1.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ikg);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1, -1);
                        }
                    }
                }
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedSocialAvatarModule());
        arrayList.add(new FeedSocialTitleModule(((Boolean) this.e.getValue()).booleanValue()));
        arrayList.add(new FeedSocialTagModule(R.id.ikk));
        arrayList.add(new FeedSocialTagModule(R.id.ikj));
        arrayList.add(new FeedSocialPostTimeModule(R.id.ikh));
        arrayList.add(new FeedSocialPostTimeModule(R.id.iki));
        Lazy lazy = FeedSocialDiggCommentModule.LIZ;
        Context context = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C14KU c14kuLIZ = new C20288914Ke("social_digg_module", R.id.ike).LIZ();
        c14kuLIZ.LJFF = new ALambdaS912S0100000_28(context, 9);
        c14kuLIZ.LJ = new ALambdaS912S0100000_28(context, 10);
        c14kuLIZ.LJIIIIZZ = true;
        IconDiggOrientation orientation = IconDiggOrientation.VERTICAL;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        c14kuLIZ.LJIIJ = orientation;
        c14kuLIZ.LJII = AFLambdaS398S0000000_40.get$arr$(22);
        c14kuLIZ.LJI = new ALambdaS896S0100000_12(context, 95);
        c14kuLIZ.LIZLLL = AFLambdaS454S0000000_40.get$arr$(1);
        c14kuLIZ.LJIIJJI = (FeedSocialDiggCommentModule$buildDiggModule$6) new Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.aggregation.story.module.newstyle.FeedSocialDiggCommentModule$buildDiggModule$6
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, ImageView imageView, DuxTextView duxTextView) {
                ImageView imageView2 = imageView;
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                Intrinsics.checkNotNullParameter(constraintLayout, "<unused var>");
                Intrinsics.checkNotNullParameter(imageView2, "imageView");
                Intrinsics.checkNotNullParameter(duxTextView2, "duxTextView");
                FeedSocialDiggCommentModule.LIZ(imageView2);
                FeedSocialDiggCommentModule.LIZIZ(duxTextView2);
                return Unit.INSTANCE;
            }
        };
        if (FeedSocialDiggCommentModule.LIZJ()) {
            c14kuLIZ.LJIIL = Integer.valueOf(R.layout.__res_0x7f0d1167);
        }
        c14kuLIZ.LIZ(new C20289014Kf());
        c14kuLIZ.LIZ(new C20266714Bq());
        c14kuLIZ.LIZ(new C20265814Bh() { // from class: X.14Bs
            @Subscribe
            public final void onDiggCountUpdateEvent(C114P event) {
                String aid;
                AwemeStatistics statistics;
                Intrinsics.checkNotNullParameter(event, "event");
                DiggViewModel diggViewModelU = U();
                String str = event.LIZIZ;
                Long l = event.LIZ;
                diggViewModelU.getClass();
                if (str != null && str.length() != 0) {
                    Aweme aweme = diggViewModelU.b;
                    C1062680deR c1062680deR = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(str, aid) && l != null) {
                        long jLongValue = l.longValue();
                        C1062680deR c1062680deR2 = diggViewModelU.a;
                        if (c1062680deR2 != null) {
                            if (jLongValue != c1062680deR2.LIZ) {
                                c1062680deR = new C1062680deR(jLongValue, c1062680deR2.LIZJ().LIZIZ);
                            } else {
                                return;
                            }
                        }
                        diggViewModelU.h.postValue(c1062680deR);
                        Aweme aweme2 = diggViewModelU.b;
                        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                            statistics.setDiggCount(l.longValue());
                        }
                    }
                }
            }

            @Override // X.C20265814Bh
            public final void W(QModel model, InterfaceC1666690tMe diggParams) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(diggParams, "diggParams");
                super.W(model, diggParams);
                EventBusWrapper.register(this);
            }

            @Override // X.C20265814Bh
            public final void X(QModel model, InterfaceC1666690tMe diggParams) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(diggParams, "diggParams");
                super.X(model, diggParams);
                EventBusWrapper.unregister(this);
            }
        });
        c14kuLIZ.LIZ(RelationService.INSTANCE.feedService().LIZ());
        arrayList.add(c14kuLIZ.LIZIZ());
        Intrinsics.checkNotNullExpressionValue(this.b.getContext(), "getContext(...)");
        C14KW c14kwLIZ = C20289114Kg.LIZ(R.id.ikc, "social_comment_module");
        IconCommentOrientation orientation2 = IconCommentOrientation.VERTICAL;
        Intrinsics.checkNotNullParameter(orientation2, "orientation");
        c14kwLIZ.LIZJ = orientation2;
        c14kwLIZ.LJFF = AFLambdaS398S0000000_40.get$arr$(21);
        AFLambdaS441S0000000_28 commentDrawable = AFLambdaS441S0000000_28.get$arr$(1);
        Intrinsics.checkNotNullParameter(commentDrawable, "commentDrawable");
        c14kwLIZ.LIZLLL = commentDrawable;
        AFLambdaS441S0000000_28 commentCountText = AFLambdaS441S0000000_28.get$arr$(2);
        Intrinsics.checkNotNullParameter(commentCountText, "commentCountText");
        c14kwLIZ.LJ = commentCountText;
        c14kwLIZ.LJI = (FeedSocialDiggCommentModule$buildCommentModule$4) new Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.aggregation.story.module.newstyle.FeedSocialDiggCommentModule$buildCommentModule$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, DuxImageView duxImageView, DuxTextView duxTextView) {
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                FeedSocialDiggCommentModule.LIZ(duxImageView);
                FeedSocialDiggCommentModule.LIZIZ(duxTextView2);
                if (duxTextView2 != null) {
                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.ConstTextInverse));
                }
                return Unit.INSTANCE;
            }
        };
        c14kwLIZ.LIZ(new BaseCommentPresenter() { // from class: X.14Be
            public final C14AH j = new InterfaceC20290214Kr() { // from class: X.14AH
                @Override // X.InterfaceC20290214Kr
                public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    return false;
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZLLL(QModel qModel, C14C6 commentParam) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
                    String eventType;
                    VideoItemParams videoItemParams;
                    FeedParam feedParamLJJ;
                    VideoItemParams videoItemParams2;
                    FeedParam feedParamLJJ2;
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
                    boolean z = qModel instanceof VideoItemParams;
                    String eventType2 = null;
                    if (z && (videoItemParams2 = (VideoItemParams) qModel) != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
                        eventType = feedParamLJJ2.getEventType();
                    } else {
                        eventType = null;
                    }
                    if (Intrinsics.areEqual(eventType, "close_friends_moment")) {
                        if (z && (videoItemParams = (VideoItemParams) qModel) != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                            eventType2 = feedParamLJJ.getEventType();
                        }
                        commentDialogParam.setEnterFrom(eventType2);
                    }
                }
            };

            @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
            public final InterfaceC20290214Kr LJJIJ() {
                return this.j;
            }
        });
        if (FeedSocialDiggCommentModule.LIZJ()) {
            c14kwLIZ.LJIIJ = Integer.valueOf(R.layout.__res_0x7f0d1166);
        }
        arrayList.add(c14kwLIZ.LIZIZ());
        arrayList.add(new FeedSocialMusicModule());
        arrayList.add(new FeedSocialMoreModule(((Boolean) this.e.getValue()).booleanValue()));
        arrayList.add(new FeedSocialMessageModule());
        if (MuteModeService.LIZIZ.isMuteExperimentOpen() && !NewStoryNewStyleHideMusicExp.LIZ()) {
            arrayList.add(new FeedSocialMuteCoverModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ika);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnTouchListener() { // from class: X.14Kh
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        if (NewStoryNewStyleHideMusicExp.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ikg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            if (NewStoryNewStyleIconType.LIZ() == 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_j);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    C1072340du1.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ikg);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1, -1);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        IPinchViewModel pinchViewModel;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams != null) {
            Aweme aweme = videoItemParams.getAweme();
            FragmentActivity activity = videoItemParams.fragment.getActivity();
            if (activity != null && C21621719cq.LJIILLIIL(aweme) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !videoItemParams.LJJJLIIL() && ((pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(activity, videoItemParams.getEventType())) == null || !pinchViewModel.Zj())) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS844S0100000_13(this, 71));
                return 0;
            }
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS844S0100000_13(this, 70));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.a);
        } else {
            viewGroup2 = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d3569, viewGroup2);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSocialStyleRootModule(View rootView, boolean z) {
        float f;
        DisplayMetrics displayMetrics;
        super(R.id.ohp);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = R.id.ohp;
        this.b = rootView;
        this.c = z;
        if (NewStoryNewStyleHideMusicExp.LIZ()) {
            f = 343;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 376;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 69));
    }
}
