package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.custom_view;

import X.C0G9K;
import X.C0XNL;
import X.C1009230cGE;
import X.C109X;
import X.C10C3;
import X.C10C5;
import X.C10CJ;
import X.C1214150hak;
import X.C1227850hwq;
import X.C1920810zyW;
import X.C19244610An;
import X.C19244910Aq;
import X.C831450Wcm;
import X.C941840aVX;
import X.C941850aVY;
import X.InterfaceC1297170jke;
import X.InterfaceC2221808gP;
import Y.ACListenerS50S0100000_13;
import Y.ACallableS8S1000000_20;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.controller.PadGameSkyLightController;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightOpenMethod;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.viewmodel.PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes33.dex */
public final class PadGameSkyViewNew extends BaseSkyView {
    public static final C10C5 Companion = new Object() { // from class: X.10C5
    };
    public static String entranceName = "游戏发现";
    public CopyOnWriteArrayList<C941850aVY> bannerData;
    public long bannerLoopTime;
    public GridNormalSection gameSection;
    public ConstraintLayout gameSectionMore;
    public boolean isInit;
    public GridNormalSection liveSection;
    public ConstraintLayout padBannerContainer;
    public DuxCarouselIndicator padBannerIndicator;
    public DuxBanner padGameBannerView;
    public C0G9K padGameSLViewModel;
    public LinearLayout padGameSectionContainer;
    public LinearLayout padGameSkyLightContainer;
    public LinearLayout padLiveSectionContainer;
    public String rightSchema;
    public Function1<? super RecyclerView, Unit> rvSlideOperation;
    public LinearLayout sectionContainer;

    public boolean com_ss_android_ugc_aweme_pad_impl_channel_game_skylight_custom_view_PadGameSkyViewNew__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public String getMEventType() {
        return "homepage_pad_game";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public int getResId() {
        return R.layout.__res_0x7f0d2068;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_pad_impl_channel_game_skylight_custom_view_PadGameSkyViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public String getMEntranceName() {
        return entranceName;
    }

    private final void setClickListener() {
        ConstraintLayout constraintLayout = this.gameSectionMore;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS50S0100000_13(this, 228));
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void openSkyLightView() {
        super.openSkyLightView();
        C831450Wcm.LIZJ(PadGameSkyLightOpenMethod.AUTO_SHOW);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void setViewModel() {
        super.setViewModel();
        m946catch("PadGameSkyView", new ALambdaS843S0100000_12(this, 278));
    }

    private final void applyWindowChangeListener() {
        Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(activity);
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.10C4
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    this.LIZ.adjustContentMargin();
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
        }
    }

    public final void adjustContentMargin() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        int i = DuxWindowAdaptManager.LJIIIZ().LIZIZ.LIZJ;
        LinearLayout linearLayout = this.padGameSkyLightContainer;
        if (linearLayout != null) {
            C1214150hak.LJI(linearLayout, i);
            C1214150hak.LJII(linearLayout, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void refreshData() {
        onStartNetRequest();
        C0G9K c0g9k = this.padGameSLViewModel;
        if (c0g9k == null || c0g9k.d) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(c0g9k), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1(c0g9k, null, c0g9k), 2, null);
    }

    private final void applySectionContainerBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable.setColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08FFFFFF")));
        LinearLayout linearLayout = this.padLiveSectionContainer;
        if (linearLayout != null) {
            linearLayout.setBackground(gradientDrawable);
        }
        LinearLayout linearLayout2 = this.padGameSectionContainer;
        if (linearLayout2 != null) {
            linearLayout2.setBackground(gradientDrawable);
        }
    }

    private final void initBanner() {
        DuxCarouselIndicator duxCarouselIndicator;
        int i = 0;
        if (!this.isInit) {
            this.isInit = true;
            final C10C3 c10c3 = new C10C3("homepage_pad_game");
            final DuxBanner duxBanner = this.padGameBannerView;
            if (duxBanner != null) {
                duxBanner.setVisibility(0);
                BannerStyle bannerStyle = BannerStyle.INDENT;
                duxBanner.setBannerStyle(bannerStyle);
                duxBanner.setDelayAfterUserTouch(this.bannerLoopTime);
                duxBanner.initViewPager2();
                duxBanner.registerViewHolder(new C941840aVX(bannerStyle));
                duxBanner.setBannerItemClickListener(new InterfaceC2221808gP() { // from class: X.10C2
                    @Override // X.InterfaceC2221808gP
                    public final void LIZ(int i2, BannerData data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (data instanceof C941850aVY) {
                            C10C3 c10c32 = c10c3;
                            DuxBanner duxBanner2 = duxBanner;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onBannerClick : data=");
                            C941850aVY c941850aVY = (C941850aVY) data;
                            sb.append(c941850aVY.d);
                            C109X.LIZ("PadGameSkyView", StringBuilderCache.release(sb));
                            c10c32.LIZ(c941850aVY);
                            Lazy lazy = PadGameSkyLightController.LIZ;
                            String str = c941850aVY.e;
                            if (str != null) {
                                PadGameSkyLightController.LIZLLL().storeInt(str, 0);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("current banner:");
                                sb2.append(str);
                                sb2.append(" count = ");
                                sb2.append(PadGameSkyLightController.LIZLLL().getInt(str, -1));
                                C109X.LIZ("PadGameSkyLightController", StringBuilderCache.release(sb2));
                            } else {
                                C109X.LIZIZ("PadGameSkyLightController", "clearBannerItemHoldTime no bannerId");
                            }
                            PadGameSkyLightController.LJ(duxBanner2.getContext(), "banner", c941850aVY.d);
                        }
                    }
                });
                duxBanner.setOnPageChangeListener(new ViewPager2.OnPageChangeCallback() { // from class: X.10C1
                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageSelected(int i2) {
                        if ((!this.a.bannerData.isEmpty()) && this.a.bannerData.size() > i2) {
                            C941850aVY c941850aVY = this.a.bannerData.get(i2);
                            C10C3 c10c32 = c10c3;
                            C941850aVY c941850aVY2 = c941850aVY;
                            Lazy lazy = PadGameSkyLightController.LIZ;
                            Task.callInBackground(new ACallableS8S1000000_20(c941850aVY2.e, 1));
                            if (!c941850aVY2.a) {
                                c941850aVY2.a = true;
                                c10c32.LIZIZ(c941850aVY2);
                                return;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("isMobReported = ");
                                sb.append(c941850aVY2.a);
                                C109X.LIZ("PadGameSkyView", StringBuilderCache.release(sb));
                                return;
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("banner data size = ");
                        sb2.append(this.a.bannerData.size());
                        sb2.append(" curPos = ");
                        sb2.append(i2);
                        C109X.LIZIZ("PadGameSkyView", StringBuilderCache.release(sb2));
                    }
                });
            }
        }
        DuxBanner duxBanner2 = this.padGameBannerView;
        if (duxBanner2 != null && (duxCarouselIndicator = this.padBannerIndicator) != null) {
            duxCarouselIndicator.setViewPager2(duxBanner2.getViewPager2(), this.bannerData.size());
            if (this.bannerData.size() <= 1) {
                i = 8;
            }
            duxCarouselIndicator.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void initView() {
        super.initView();
        this.padGameSkyLightContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sxc);
        this.padGameBannerView = (DuxBanner) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sw__res_0x7f0a7c9d);
        this.padBannerIndicator = (DuxCarouselIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sxb);
        this.padLiveSectionContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sxl);
        this.padGameSectionContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sxd);
        this.padBannerContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sxa);
        this.gameSectionMore = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sxe);
        this.sectionContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xlj);
        applySectionContainerBackground();
        applyWindowChangeListener();
        setClickListener();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View sectionView;
        LinearLayout linearLayout;
        View sectionView2;
        LinearLayout linearLayout2;
        super.onAttachedToWindow();
        adjustContentMargin();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C19244610An c19244610An = new C19244610An(context, null);
        C19244610An.LIZIZ(c19244610An);
        Boolean bool = Boolean.FALSE;
        c19244610An.LIZ(bool);
        c19244610An.LIZJ(16, 22, null);
        Function1<? super RecyclerView, Unit> function1 = this.rvSlideOperation;
        GridNormalSection gridNormalSection = c19244610An.LIZIZ;
        gridNormalSection.u1 = function1;
        this.gameSection = gridNormalSection;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C19244610An c19244610An2 = new C19244610An(context2, null);
        C19244610An.LIZIZ(c19244610An2);
        c19244610An2.LIZ(bool);
        c19244610An2.LIZJ(11, 12, null);
        this.liveSection = c19244610An2.LIZIZ;
        GridNormalSection gridNormalSection2 = this.gameSection;
        if (gridNormalSection2 != null && (sectionView2 = gridNormalSection2.getSectionView()) != null && (linearLayout2 = this.padGameSectionContainer) != null) {
            linearLayout2.addView(sectionView2);
        }
        GridNormalSection gridNormalSection3 = this.liveSection;
        if (gridNormalSection3 != null && (sectionView = gridNormalSection3.getSectionView()) != null && (linearLayout = this.padLiveSectionContainer) != null) {
            linearLayout.addView(sectionView);
        }
        C0G9K c0g9k = this.padGameSLViewModel;
        if (c0g9k != null) {
            setMSkyViewEnterShowShow(false);
            onStartNetRequest();
            if (!c0g9k.d) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(c0g9k), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1(c0g9k, null, c0g9k), 2, null);
            }
        }
        setRefreshFromInit(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PadGameSkyViewNew(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setEntranceName(String str) {
        MutableLiveData<String> mutableLiveData;
        if (str != null) {
            entranceName = str;
        }
        C1009230cGE mSkyLightViewModel = getMSkyLightViewModel();
        if (mSkyLightViewModel != null && (mutableLiveData = mSkyLightViewModel.j) != null) {
            mutableLiveData.postValue(entranceName);
        }
    }

    public final void setBanner(List<C1920810zyW> list) {
        boolean z;
        this.bannerData.clear();
        if (list != null) {
            for (C1920810zyW c1920810zyW : list) {
                Lazy lazy = PadGameSkyLightController.LIZ;
                String strValueOf = String.valueOf(c1920810zyW.LIZ());
                int iLIZJ = c1920810zyW.LIZJ();
                int i = PadGameSkyLightController.LIZLLL().getInt(strValueOf, 0);
                if (strValueOf != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pad_game_sl_hold_date_");
                    sb.append(strValueOf);
                    if (!Intrinsics.areEqual(PadGameSkyLightController.LIZLLL().getString(StringBuilderCache.release(sb), ""), PadGameSkyLightController.LIZIZ())) {
                        i++;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("current banner:");
                sb2.append(strValueOf);
                sb2.append(" time = ");
                sb2.append(i);
                sb2.append(" shouldExit = ");
                if (i > iLIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                C109X.LIZ("PadGameSkyLightController", StringBuilderCache.release(sb2));
                if (i <= iLIZJ) {
                    C941850aVY c941850aVY = new C941850aVY(0, String.valueOf(c1920810zyW.LIZ()), c1920810zyW.LIZIZ(), null, c1920810zyW.LJ());
                    if (this.bannerLoopTime != c1920810zyW.LIZLLL() && c1920810zyW.LIZLLL() != 0) {
                        this.bannerLoopTime = c1920810zyW.LIZLLL() * 1000;
                    }
                    this.bannerData.add(c941850aVY);
                }
            }
            if (!this.bannerData.isEmpty()) {
                initBanner();
                DuxBanner duxBanner = this.padGameBannerView;
                if (duxBanner != null) {
                    duxBanner.setData(this.bannerData);
                }
                ConstraintLayout constraintLayout = this.padBannerContainer;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout2 = this.padBannerContainer;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout3 = this.padBannerContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
    }

    public final void setGameSection(C19244910Aq c19244910Aq) {
        String str;
        if (c19244910Aq != null) {
            GridNormalSection gridNormalSection = this.gameSection;
            if (gridNormalSection != null) {
                gridNormalSection.LJIIL(c19244910Aq, new C10CJ("skylight_game_section"), "");
            }
            String str2 = this.rightSchema;
            if (str2 == null || str2.length() == 0) {
                try {
                    str = (String) ((HashMap) GsonUtil.fromJson(c19244910Aq.LJ(), (Class) new HashMap().getClass())).get("schema");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sky.cus5.pad29", "segasec3", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get right schema fail, ");
                    sb.append(e.getMessage());
                    sb.append(", ");
                    sb.append(c19244910Aq.LJ());
                    C109X.LIZIZ("PadGameSkyView", StringBuilderCache.release(sb));
                }
                if (str == null) {
                    str = "aweme://pad_second_page?page_key=game_main&enter_from=homepage_pad_game&page_title=玩游戏&enable_light=1";
                }
                this.rightSchema = str;
            }
            LinearLayout linearLayout = this.padGameSectionContainer;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.padGameSectionContainer;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadGameSkyViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bannerLoopTime = PageSessionHandleDelay.DEFAULT;
        this.bannerData = new CopyOnWriteArrayList<>();
        this.rvSlideOperation = AFLambdaS356S0000000_4.get$arr$(471);
    }

    public static boolean com_ss_android_ugc_aweme_pad_impl_channel_game_skylight_custom_view_PadGameSkyViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PadGameSkyViewNew padGameSkyViewNew, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(padGameSkyViewNew.com_ss_android_ugc_aweme_pad_impl_channel_game_skylight_custom_view_PadGameSkyViewNew__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, padGameSkyViewNew);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sky.cus5.pad29", "com_ss_android_ugc_aweme_pad_impl_channel_game_skylight_custom_view_PadGameSkyViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSectionContainer(C19244910Aq c19244910Aq, C19244910Aq c19244910Aq2) {
        if (c19244910Aq == null && c19244910Aq2 == null) {
            LinearLayout linearLayout = this.sectionContainer;
            if (linearLayout != null) {
                C1214150hak.LJFF(linearLayout, 0);
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.sectionContainer;
        if (linearLayout2 == null) {
            return;
        }
        C1214150hak.LJFF(linearLayout2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout2.setVisibility(0);
    }

    public final void setLiveSection(C19244910Aq c19244910Aq, boolean z) {
        int iRoundToInt;
        if (c19244910Aq != null) {
            GridNormalSection gridNormalSection = this.liveSection;
            if (gridNormalSection != null) {
                gridNormalSection.LJIIL(c19244910Aq, new C10CJ("skylight_live_section"), "");
            }
            LinearLayout linearLayout = this.padLiveSectionContainer;
            if (linearLayout != null) {
                if (z) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = 0;
                }
                C1214150hak.LJII(linearLayout, iRoundToInt);
                linearLayout.setVisibility(0);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.padLiveSectionContainer;
        if (linearLayout2 == null) {
            return;
        }
        C1214150hak.LJII(linearLayout2, 0);
        linearLayout2.setVisibility(8);
    }
}
