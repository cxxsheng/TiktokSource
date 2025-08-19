package com.ss.android.ugc.aweme.top.right.service;

import X.C1138830fdG;
import X.C1145270fne;
import X.C1FJ4;
import X.C20517915Ag;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageOptimize;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageTopStyleService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.top.right.ITopRightEntranceService;
import com.ss.android.ugc.aweme.top.right.LuckyBagEntrance;
import com.ss.android.ugc.aweme.top.right.TopRightEntranceServiceDummy;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class TopRightEntranceServiceImpl implements ITopRightEntranceService {
    public final Lazy mTopRightEntranceHandler$delegate;
    public final BehaviorSubject<String> skyChangeBehaviorSubject;

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public Class<? extends C20517915Ag> getLuckyBagEntrance() {
        return LuckyBagEntrance.class;
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public BehaviorSubject<String> skyChangeSubject() {
        return this.skyChangeBehaviorSubject;
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public View getBtnEntranceInTopRight() {
        return getMTopRightEntranceHandler().LIZIZ;
    }

    private final C1145270fne getMTopRightEntranceHandler() {
        return (C1145270fne) this.mTopRightEntranceHandler$delegate.getValue();
    }

    public TopRightEntranceServiceImpl() {
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("top_right_entrance", 0).getString("top_right_icon_url", "");
        BehaviorSubject<String> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(string != null ? string : "");
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.skyChangeBehaviorSubject = behaviorSubjectCreateDefault;
        behaviorSubjectCreateDefault.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 222), NitaOptAB.OPEN_ALL), new AConsumerS112S0100000_25((Function1) AFLambdaS358S0000000_6.get$arr$(298), NitaOptAB.OPEN_ALL));
        this.mTopRightEntranceHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(528));
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public Drawable getDefaultTopRightEntranceDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f08493c);
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public void setEntranceBtnView(ImageView btnView) {
        Intrinsics.checkNotNullParameter(btnView, "btnView");
        getMTopRightEntranceHandler().LIZIZ = btnView;
    }

    public final void changeSky(String str) {
        C1138830fdG.LIZ(getMTopRightEntranceHandler().LIZIZ, str);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("top_right_entrance", 0);
        if (TextUtils.isEmpty(str)) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase("top_right_icon_url");
        } else {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("top_right_icon_url", str);
        }
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public String getTopRightEntranceUrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(context.getPackageName());
        sb.append('/');
        sb.append(R.drawable.__res_0x7f08493c);
        String strRelease = StringBuilderCache.release(sb);
        String value = skyChangeSubject().getValue();
        if (value != null) {
            return value;
        }
        return strRelease;
    }

    public ViewGroup injectTopRightEntranceView(ViewGroup mainTitleBar, FrameLayout topRightContainer, LinearLayout linearLayout) throws Resources.NotFoundException {
        String value;
        int dimensionPixelOffset;
        Integer numValueOf;
        BehaviorSubject<String> behaviorSubjectSkyChangeSubject;
        Intrinsics.checkNotNullParameter(mainTitleBar, "mainTitleBar");
        Intrinsics.checkNotNullParameter(topRightContainer, "topRightContainer");
        C1145270fne mTopRightEntranceHandler = getMTopRightEntranceHandler();
        mTopRightEntranceHandler.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        View viewInflate = LayoutInflater.from(mainTitleBar.getContext()).inflate(R.layout.__res_0x7f0d263d, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cod);
        ITopRightEntranceService iTopRightEntranceServiceLIZ = TopRightEntranceServiceDummy.LIZ();
        if (iTopRightEntranceServiceLIZ != null && (behaviorSubjectSkyChangeSubject = iTopRightEntranceServiceLIZ.skyChangeSubject()) != null) {
            value = behaviorSubjectSkyChangeSubject.getValue();
        } else {
            value = null;
        }
        C1138830fdG.LIZ(imageView, value);
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.W3()) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.F4(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.L4(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            topRightContainer.addView(viewGroup);
        } else {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 16;
            topRightContainer.addView(viewGroup, layoutParams2);
        }
        if (linearLayout != null) {
            if (c1fj4.W3()) {
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.d4() + c1fj4.F4(0) + c1fj4.L4(0) + c1fj4.I4(0) + c1fj4.C4(0) + c1fj4.L4(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.F4(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
                viewGroup.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.I4(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.C4(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            } else {
                HomePageTopStyleService homePageTopStyleService = HomePageTopStyleService.LIZIZ;
                if (homePageTopStyleService.LIZJ() != null && (numValueOf = Integer.valueOf(UnitUtils.dp2px(r0.intValue()))) != null) {
                    dimensionPixelOffset = numValueOf.intValue();
                } else {
                    dimensionPixelOffset = viewGroup.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07061a);
                }
                int iDp2px = UnitUtils.dp2px(46.0d);
                int iDp2px2 = UnitUtils.dp2px(8.0d);
                if (homePageTopStyleService.LIZIZ() != null) {
                    iDp2px2 = UnitUtils.dp2px(r10.getFirst().intValue());
                    iDp2px = UnitUtils.dp2px(32.0d) + UnitUtils.dp2px(r10.getSecond().intValue()) + iDp2px2;
                }
                ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams.rightMargin = dimensionPixelOffset;
                    marginLayoutParams.width = iDp2px;
                    marginLayoutParams.height = UnitUtils.dp2px(44.0d);
                }
                viewGroup.setPadding(iDp2px2, UnitUtils.dp2px(6.0d), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, mTopRightEntranceHandler.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.08QR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C08QR.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C08QR c08qr, View view) {
                String simpleName;
                c08qr.getClass();
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                Intrinsics.checkNotNull(view);
                iGoldBoosterServiceLIZ.onMoneyEntranceClick(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08qr.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top5.rig3.view_inject.MainPageTopRightEntranceHandler$injectTopRightEntranceView$3", "com_ss_android_ugc_aweme_top_right_view_inject_MainPageTopRightEntranceHandler$injectTopRightEntranceView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        mTopRightEntranceHandler.LIZIZ = imageView;
        TaskPageOptimize taskPageOptimize = TaskPageOptimize.a;
        TaskPageOptimize.LIZIZ(viewGroup);
        return viewGroup;
    }
}
