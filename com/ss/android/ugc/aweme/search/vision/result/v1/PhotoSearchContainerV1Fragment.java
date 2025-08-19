package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.AbstractC1199580hDF;
import X.C06UG;
import X.C1181560gkB;
import X.C1189180gwT;
import X.C1197710hAE;
import X.C1198640hBj;
import X.C1199050hCO;
import X.C1199180hCb;
import X.C1199200hCd;
import X.C1199240hCh;
import X.C1199380hCv;
import X.C1199590hDG;
import X.C1199750hDW;
import X.C1217850hgi;
import X.C1220130hkO;
import X.C515250K2m;
import X.C526720KeR;
import X.C8398039t;
import X.C877210YMq;
import X.C888640Ymp;
import X.CountDownTimerC1199420hCz;
import X.InterfaceC1199710hDS;
import X.InterfaceC1199770hDY;
import X.InterfaceC1992507kW;
import Y.ACListenerS63S0100000_26;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS2S0102001_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchContainerBehavior;
import com.ss.android.ugc.aweme.search.vision.model.PageState;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchCloseEvent;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchContainerV1Fragment;
import com.ss.android.ugc.aweme.search.vision.widget.blur.CRealtimeBlurView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class PhotoSearchContainerV1Fragment extends AmeBaseFragment implements InterfaceC1199710hDS, C06UG {
    public Animation A;
    public ValueAnimator B;
    public boolean C;
    public List<String> D;
    public final AObjectS164S0100000_26 E;
    public Map<Integer, View> c = new LinkedHashMap();
    public FrameLayout d;
    public FrameLayout e;
    public FrameLayout f;
    public CRealtimeBlurView g;
    public View h;
    public View j;
    public SimpleDraweeView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f12179m;
    public PhotoEnterModel n;
    public PhotoSearchUIConfig o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public C06UG s;

    /* renamed from: t, reason: collision with root package name */
    public C1199590hDG f12180t;
    public final Lazy u;
    public FindSimilarSearchV1Fragment v;
    public final Lazy w;
    public C1199050hCO x;
    public Animator y;
    public CountDownTimerC1199420hCz z;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/v1/PhotoSearchContainerV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhotoSearchContainerV1Fragment";
    }

    public final PhotoSearchModelV1 getPhotoSearchModel() {
        return (PhotoSearchModelV1) this.p.getValue();
    }

    public final C1199200hCd uV() {
        return (C1199200hCd) this.u.getValue();
    }

    public final SearchBottomSheetBehavior<FrameLayout> vV() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchBottomSheetBehavior) value;
    }

    public final C1199380hCv wV() {
        return (C1199380hCv) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ValueAnimator valueAnimator = this.B;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Animation animation = this.A;
        if (animation != null) {
            animation.cancel();
        }
        CountDownTimerC1199420hCz countDownTimerC1199420hCz = this.z;
        if (countDownTimerC1199420hCz != null) {
            countDownTimerC1199420hCz.cancel();
        }
        Animator animator = this.y;
        if (animator != null) {
            animator.cancel();
        }
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    public PhotoSearchContainerV1Fragment() {
        hashCode();
        this.p = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(PhotoSearchModelV1.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 995), 996), null);
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1189180gwT.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 997), 998), null);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1199380hCv.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 999), 1000), null);
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(865));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 994));
        this.E = new AObjectS164S0100000_26(this, 183);
    }

    @Override // X.C06UG
    public final void back(boolean z) {
        FragmentActivity activity;
        if (getActivity() != null && (activity = getActivity()) != null && activity.getResources() != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.__res_0x7f0103b6);
            this.A = animationLoadAnimation;
            if (animationLoadAnimation != null) {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0hD4
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        C06UG c06ug = this.a.s;
                        if (c06ug != null) {
                            c06ug.back(true);
                        }
                    }
                });
            }
            Animation animation = this.A;
            if (animation != null) {
                animation.setDuration(200L);
            }
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.startAnimation(this.A);
            }
            bgAnimator(1.0f, 0.0f, 200L);
        }
    }

    public final void xV(float f) {
        if (!Float.isNaN(f)) {
            CRealtimeBlurView cRealtimeBlurView = this.g;
            if (cRealtimeBlurView == null || cRealtimeBlurView.getVisibility() != 0) {
                CRealtimeBlurView cRealtimeBlurView2 = this.g;
                if (cRealtimeBlurView2 != null) {
                    cRealtimeBlurView2.setVisibility(0);
                }
                View view = this.j;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            float fRoundToInt = 0.0f;
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(Math.abs(f) * 0.3f, 0.0f), 0.3f);
            float f2 = 60;
            float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * Math.abs(f);
            if (fRoundToInt2 > 0.0f) {
                fRoundToInt = fRoundToInt2;
            }
            if (fRoundToInt > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            try {
                CRealtimeBlurView cRealtimeBlurView3 = this.g;
                if (cRealtimeBlurView3 != null) {
                    cRealtimeBlurView3.setBlurRadius(fRoundToInt);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho72", "ubablu", "java/lang/Exception", ProfileManager.VERSION);
            }
            View view2 = this.j;
            if (view2 != null) {
                view2.setAlpha(fCoerceAtMost);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String searchEntrance;
        String enterFrom;
        String enterFromSecond;
        String extraTrackParams;
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData;
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData2;
        super.onCreate(bundle);
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b00907", C1199750hDW.LIZJ(this));
        Object obj = requireArguments().get("param");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel");
        this.n = (PhotoEnterModel) obj;
        getPhotoSearchModel().rl1(this.n);
        PhotoSearchModelV1 photoSearchModel = getPhotoSearchModel();
        if (photoSearchModel != null) {
            photoSearchModel.F = true;
        }
        PhotoSearchModelV1 photoSearchModel2 = getPhotoSearchModel();
        if (photoSearchModel2 != null && (mutableLiveData2 = photoSearchModel2.l) != null) {
            mutableLiveData2.removeObserver(this.E);
        }
        PhotoSearchModelV1 photoSearchModel3 = getPhotoSearchModel();
        if (photoSearchModel3 != null && (mutableLiveData = photoSearchModel3.l) != null) {
            mutableLiveData.observeForever(this.E);
        }
        Object obj2 = requireArguments().get("style_config");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig");
        this.o = (PhotoSearchUIConfig) obj2;
        ((C1189180gwT) this.q.getValue()).a = this.n;
        ((C1189180gwT) this.q.getValue()).b = this.o;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                PhotoEnterModel photoEnterModel = this.n;
                if (photoEnterModel != null) {
                    enterFrom = photoEnterModel.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                PhotoEnterModel photoEnterModel2 = this.n;
                if (photoEnterModel2 != null) {
                    enterFromSecond = photoEnterModel2.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                PhotoEnterModel photoEnterModel3 = this.n;
                if (photoEnterModel3 != null) {
                    extraTrackParams = photoEnterModel3.getExtraTrackParams();
                } else {
                    extraTrackParams = null;
                }
                iSearchBusinessServiceLIZIZ.LJJIIJZLJL(activity, new SearchEnterParam(null, enterFrom, "", enterFromSecond, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, extraTrackParams, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, true, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null));
            }
            C888640Ymp.LIZ(activity).c = "";
            this.x = C1181560gkB.LIZ(activity);
        }
        PhotoEnterModel photoEnterModel4 = this.n;
        if (photoEnterModel4 != null) {
            searchEntrance = photoEnterModel4.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        C1198640hBj.LIZ = searchEntrance;
    }

    /* JADX WARN: Type inference failed for: r0v67, types: [X.0hCz, android.os.CountDownTimer, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        float floatScreen;
        FragmentActivity activity;
        MutableLiveData<C1199180hCb> mutableLiveData;
        String shotFilePath;
        PhotoEnterModel photoEnterModel;
        Context context;
        MutableLiveData mutableLiveData2;
        LinearLayout linearLayout;
        PhotoEnterModel photoEnterModel2;
        PhotoSearchUIConfig photoSearchUIConfig;
        MutableLiveData mutableLiveData3;
        CoordinatorLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.k = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_j_res_0x7f0a65fd);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x_res_0x7f0a0c61);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_g_res_0x7f0a12ae);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_2);
        this.g = (CRealtimeBlurView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tau);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tas);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tat);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ta1);
        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x43);
        this.f12179m = linearLayout2;
        PhotoEnterModel photoEnterModel3 = null;
        if (linearLayout2 != null) {
            layoutParams = linearLayout2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        boolean z = behavior instanceof PhotoSearchContainerBehavior;
        C1220130hkO.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar));
        View view2 = this.h;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS63S0100000_26(this, 63));
        }
        C1199380hCv c1199380hCvWV = wV();
        if (c1199380hCvWV != null && (mutableLiveData3 = c1199380hCvWV.b) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C515250K2m(new ALambdaS910S0100000_26(this, 608)));
        }
        int screenHeight = ScreenUtils.getScreenHeight(getContext());
        C1189180gwT c1189180gwT = (C1189180gwT) this.q.getValue();
        if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
            floatScreen = photoSearchUIConfig.getFloatScreen();
        } else {
            floatScreen = 0.73f;
        }
        int iRoundToInt = ((int) (screenHeight * floatScreen)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int i = screenHeight - iRoundToInt;
        C1199050hCO c1199050hCO = this.x;
        if (c1199050hCO != null) {
            c1199050hCO.b = i;
            c1199050hCO.c = iRoundToInt;
        }
        vV().setPeekHeight(iRoundToInt);
        vV().h = true;
        vV().i = false;
        vV().z = false;
        vV().j = false;
        vV().LJFF(new AbstractC1199580hDF() { // from class: X.0hCq
            @Override // X.AbstractC1199580hDF
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (!this.LIZ.wV().Yk1() || f >= 0.0f) {
                    this.LIZ.xV(f);
                }
                if (this.LIZ.wV().Yk1() && !Float.isNaN(f)) {
                    SimpleDraweeView simpleDraweeView = this.LIZ.k;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setAlpha(1.0f);
                    }
                    this.LIZ.wV().c.setValue(Float.valueOf(f));
                }
            }

            @Override // X.AbstractC1199580hDF
            public final void LIZIZ(View bottomSheet, int i2) {
                String searchEnterFrom;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                PhotoSearchContainerV1Fragment photoSearchContainerV1Fragment = this.LIZ;
                C1199050hCO c1199050hCO2 = photoSearchContainerV1Fragment.x;
                if (c1199050hCO2 != null) {
                    c1199050hCO2.a = i2;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            PicSearchCloseEvent picSearchCloseEvent = new PicSearchCloseEvent();
                            picSearchCloseEvent.LJJI("return_type", "drop_down_half_page");
                            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                            picSearchCloseEvent.LJ("words_source", "photo_search", c8398039t);
                            PhotoEnterModel photoEnterModel4 = this.LIZ.n;
                            if (photoEnterModel4 != null) {
                                searchEnterFrom = photoEnterModel4.getSearchEnterFrom();
                            } else {
                                searchEnterFrom = null;
                            }
                            picSearchCloseEvent.LJ("enter_from", searchEnterFrom, c8398039t);
                            picSearchCloseEvent.post();
                            this.LIZ.back(true);
                            return;
                        }
                        return;
                    }
                    if (photoSearchContainerV1Fragment.vV().h) {
                        SimpleDraweeView simpleDraweeView = this.LIZ.k;
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setAlpha(0.0f);
                        }
                        this.LIZ.wV().Zk1(PageState.DEFAULT);
                        return;
                    }
                    this.LIZ.wV().Zk1(PageState.FRAME);
                    C1199050hCO c1199050hCO3 = this.LIZ.x;
                    if (c1199050hCO3 == null) {
                        return;
                    }
                    c1199050hCO3.a = 5;
                    return;
                }
                if (!photoSearchContainerV1Fragment.wV().Yk1()) {
                    return;
                }
                this.LIZ.vV().setPeekHeight((int) ((ScreenUtils.getScreenHeight(this.LIZ.getContext()) * 0.2d) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                this.LIZ.vV().h = false;
                this.LIZ.wV().Zk1(PageState.FULL);
            }
        });
        if (this.v == null && (photoEnterModel2 = this.n) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("photo_search_param", photoEnterModel2);
            FindSimilarSearchV1Fragment findSimilarSearchV1Fragment = new FindSimilarSearchV1Fragment();
            findSimilarSearchV1Fragment.setArguments(bundle2);
            this.v = findSimilarSearchV1Fragment;
            findSimilarSearchV1Fragment.g = this;
        }
        FindSimilarSearchV1Fragment findSimilarSearchV1Fragment2 = this.v;
        if (findSimilarSearchV1Fragment2 != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.b_g_res_0x7f0a12ae, findSimilarSearchV1Fragment2, "PhotoSearchContainerFragment");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            vV().setState(4);
            vV().z = true;
        }
        PhotoSearchModelV1 photoSearchModel = getPhotoSearchModel();
        if (photoSearchModel != null && (photoEnterModel = photoSearchModel.e) != null && photoEnterModel.getShowScreenShotPanel() && (context = getContext()) != null) {
            C1199590hDG c1199590hDG = new C1199590hDG(context);
            this.f12180t = c1199590hDG;
            PhotoSearchModelV1 photoSearchModel2 = getPhotoSearchModel();
            if (photoSearchModel2 != null) {
                photoEnterModel3 = photoSearchModel2.e;
            }
            c1199590hDG.LIZ(photoEnterModel3, this);
            C1199590hDG c1199590hDG2 = this.f12180t;
            if (c1199590hDG2 != null && (linearLayout = this.f12179m) != null) {
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.gravity = 3;
                layoutParams3.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                linearLayout.addView(c1199590hDG2, 0, layoutParams3);
            }
            ?? r0 = new CountDownTimer() { // from class: X.0hCz
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LinearLayout linearLayout3 = this.LIZ.f12179m;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(8);
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                {
                    super(5000L, 1000L);
                }
            };
            this.z = r0;
            CallbackContextCarrier.captureAndSet(r0);
            r0.start();
            C1199380hCv c1199380hCvWV2 = wV();
            if (c1199380hCvWV2 != null && (mutableLiveData2 = c1199380hCvWV2.d) != null) {
                mutableLiveData2.observe(this, new C515250K2m(new ALambdaS910S0100000_26(this, 609)));
            }
        }
        PhotoEnterModel photoEnterModel4 = this.n;
        if (photoEnterModel4 != null && (shotFilePath = photoEnterModel4.getShotFilePath()) != null) {
            UrlModel urlModelLIZIZ = C526720KeR.LIZIZ(shotFilePath);
            C1199240hCh c1199240hCh = new C1199240hCh(this.k);
            c1199240hCh.LIZIZ = urlModelLIZIZ;
            C1217850hgi.LIZLLL(c1199240hCh);
        }
        C1199050hCO c1199050hCO2 = this.x;
        if (c1199050hCO2 != null && (mutableLiveData = c1199050hCO2.e) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS164S0100000_26(this, 189));
        }
        if (getActivity() != null && (activity = getActivity()) != null && activity.getResources() != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.__res_0x7f0103b5);
            this.A = animationLoadAnimation;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.startAnimation(animationLoadAnimation);
            }
            bgAnimator(0.0f, 1.0f, 200L);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ffe, viewGroup, false);
    }

    @Override // X.InterfaceC1199710hDS
    public final void onShareItemClick(InterfaceC1199770hDY interfaceC1199770hDY, int i, View view) {
        String searchEnterFrom;
        PicSearchCloseEvent picSearchCloseEvent = new PicSearchCloseEvent();
        picSearchCloseEvent.LJJI("return_type", "click_share_item_half_page");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        picSearchCloseEvent.LJ("words_source", "photo_search", c8398039t);
        PhotoEnterModel photoEnterModel = this.n;
        if (photoEnterModel != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        picSearchCloseEvent.LJ("enter_from", searchEnterFrom, c8398039t);
        picSearchCloseEvent.post();
        back(true);
    }

    public final void bgAnimator(float f, float f2, long j) {
        PhotoSearchUIConfig photoSearchUIConfig;
        String bgColor;
        C1189180gwT c1189180gwT = (C1189180gwT) this.q.getValue();
        if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null && (bgColor = photoSearchUIConfig.getBgColor()) != null && bgColor.length() > 0) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
            int iAlpha = Color.alpha(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(j);
            this.B = duration;
            if (duration != null) {
                duration.addUpdateListener(new AUListenerS2S0102001_26(f2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iAlpha, this, 1));
            }
            ValueAnimator valueAnimator = this.B;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }
}
