package com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.custom_view;

import O.O;
import X.C0XNL;
import X.C0XYJ;
import X.C10CJ;
import X.C10D0;
import X.C1227850hwq;
import X.C19244610An;
import X.C19244910Aq;
import X.C19250310Cs;
import X.C19250410Ct;
import X.C19250910Cy;
import X.C1BN0;
import X.InterfaceC1297170jke;
import X.InterfaceC19251010Cz;
import Y.ACListenerS2S0500000_13;
import Y.ACListenerS3S0210000_13;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS50S0100000_13;
import Y.ADListenerS708S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.OnWheelChangedListener;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCoreSceneSplitScreenFixExperiment;
import com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class PadChildrenSkyView extends BaseSkyView {
    public static final C19250910Cy Companion = new Object() { // from class: X.10Cy
    };
    public boolean mIsShow;
    public DuxImageView mPadChildrenAvatar;
    public ConstraintLayout mPadChildrenManager;
    public DuxTextView mPadChildrenManagerAge;
    public DuxTextView mPadChildrenManagerDesc;
    public LinearLayout mPadChildrenManagerTextArea;
    public LinearLayout mPadChildrenSkyContainer;
    public ConstraintLayout mPadChildrenSkyContent;
    public LinearLayout mPadChildrenSkyContentRight;
    public PadChildrenV2ViewModel mPadChildrenV2ViewModel;
    public GridNormalSection mSection;
    public String rightSchema;

    public boolean com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenSkyView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public String getMEntranceName() {
        return "热门动画";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public String getMEventType() {
        return "homepage_pad_kids";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public int getResId() {
        return R.layout.__res_0x7f0d2060;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenSkyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void hideSkyLightView() {
        super.hideSkyLightView();
        LinearLayout linearLayout = this.mPadChildrenSkyContainer;
        if (linearLayout != null) {
            ViewExtensionsKt.makeGone(linearLayout);
        }
        this.mIsShow = false;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void setViewModel() {
        super.setViewModel();
        m946catch("PadChildrenSkyView", new ALambdaS869S0100000_38(this, 459));
    }

    private final void setClickListener() {
        ConstraintLayout constraintLayout = this.mPadChildrenManager;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS41S0100000_3(this, 387));
        }
        LinearLayout linearLayout = this.mPadChildrenSkyContentRight;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS50S0100000_13(this, 227));
        }
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10Cr
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "PadChildrenSkyView";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                PadChildrenV2ViewModel padChildrenV2ViewModel;
                if (AccountProxyService.userService().isLogin() && (padChildrenV2ViewModel = this.a.mPadChildrenV2ViewModel) != null) {
                    padChildrenV2ViewModel.Zk1();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void openSkyLightView() {
        super.openSkyLightView();
        C10D0.LIZIZ(true);
        if (this.mIsShow) {
            return;
        }
        ConstraintLayout constraintLayout = this.mPadChildrenSkyContent;
        if (constraintLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(constraintLayout);
        }
        LinearLayout linearLayout = this.mPadChildrenSkyContentRight;
        if (linearLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(linearLayout);
        }
        LinearLayout linearLayout2 = this.mPadChildrenSkyContainer;
        if (linearLayout2 != null) {
            ViewExtensionsKt.LJIIIIZZ(linearLayout2);
        }
        this.mIsShow = true;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void refreshData() {
        Integer numValueOf;
        C19250310Cs.LIZ.LIZJ(true);
        PadChildrenV2ViewModel padChildrenV2ViewModel = this.mPadChildrenV2ViewModel;
        if (padChildrenV2ViewModel != null) {
            onStartNetRequest();
            int i = C19250310Cs.LJIIIZ;
            Integer numValueOf2 = null;
            if (i == -1) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(i);
            }
            int i2 = C19250310Cs.LIZJ;
            if (i2 != 0) {
                numValueOf2 = Integer.valueOf(i2);
            }
            padChildrenV2ViewModel.al1(numValueOf, numValueOf2);
            padChildrenV2ViewModel.Zk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView
    public void initView() {
        super.initView();
        this.mPadChildrenManager = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.diz);
        this.mPadChildrenSkyContent = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sv__res_0x7f0a7c74);
        this.mPadChildrenSkyContentRight = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sv__res_0x7f0a7c75);
        this.mPadChildrenManagerAge = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.di0);
        this.mPadChildrenManagerDesc = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.di1);
        this.mPadChildrenAvatar = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.diy);
        this.mPadChildrenManagerTextArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.di2);
        this.mPadChildrenSkyContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.swa);
        setClickListener();
    }

    public final void setChildManager() {
        C19250310Cs.LIZ.LIZJ(true);
        DuxImageView duxImageView = this.mPadChildrenAvatar;
        if (duxImageView != null) {
            if (C19250310Cs.LIZJ == 2) {
                duxImageView.setImageResource(R.drawable.__res_0x7f084b3e);
            } else {
                duxImageView.setImageResource(R.drawable.__res_0x7f084b3f);
            }
        }
        String str = C19250310Cs.LJIIIIZZ;
        if (str.length() > 0) {
            DuxTextView duxTextView = this.mPadChildrenManagerAge;
            if (duxTextView != null) {
                duxTextView.setText(str);
            }
            DuxTextView duxTextView2 = this.mPadChildrenManagerDesc;
            if (duxTextView2 != null) {
                ViewExtensionsKt.makeGone(duxTextView2);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.mPadChildrenManagerAge;
        if (duxTextView3 != null) {
            duxTextView3.setText(getContext().getString(R.string.__res_0x7f1165ec));
        }
        DuxTextView duxTextView4 = this.mPadChildrenManagerDesc;
        if (duxTextView4 == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(duxTextView4);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Integer numValueOf;
        View sectionView;
        ConstraintLayout constraintLayout;
        super.onAttachedToWindow();
        ConstraintLayout constraintLayout2 = this.mPadChildrenManager;
        if (constraintLayout2 != null) {
            ViewExtensionsKt.LJIIIIZZ(constraintLayout2);
        }
        setChildManager();
        LinearLayout linearLayout = this.mPadChildrenManagerTextArea;
        if (linearLayout != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, 0.0f, 0.0f});
            gradientDrawable.setColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF")));
            linearLayout.setBackground(gradientDrawable);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numValueOf2 = null;
        C19244610An c19244610An = new C19244610An(context, null);
        C19244610An.LIZIZ(c19244610An);
        c19244610An.LIZ(Boolean.FALSE);
        c19244610An.LIZIZ.setSkyLight(true);
        c19244610An.LIZJ(16, 12, 110);
        GridNormalSection gridNormalSection = c19244610An.LIZIZ;
        this.mSection = gridNormalSection;
        if (gridNormalSection != null && (sectionView = gridNormalSection.getSectionView()) != null && (constraintLayout = this.mPadChildrenSkyContent) != null) {
            constraintLayout.addView(sectionView);
        }
        C19250310Cs.LIZ.LIZJ(true);
        PadChildrenV2ViewModel padChildrenV2ViewModel = this.mPadChildrenV2ViewModel;
        if (padChildrenV2ViewModel != null) {
            setMSkyViewEnterShowShow(false);
            onStartNetRequest();
            int i = C19250310Cs.LJIIIZ;
            if (i == -1) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(i);
            }
            int i2 = C19250310Cs.LIZJ;
            if (i2 != 0) {
                numValueOf2 = Integer.valueOf(i2);
            }
            padChildrenV2ViewModel.al1(numValueOf, numValueOf2);
            padChildrenV2ViewModel.Zk1();
        }
        setRefreshFromInit(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PadChildrenSkyView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setUpSection(C19244910Aq section) {
        String str = "aweme://pad_second_page?page_key=child_main&enter_from=homepage_pad_kids&page_title=少儿";
        Intrinsics.checkNotNullParameter(section, "section");
        GridNormalSection gridNormalSection = this.mSection;
        if (gridNormalSection != null) {
            C10CJ c10cj = C10CJ.LIZIZ;
            gridNormalSection.LJIIL(section, C10CJ.LJIIJ, "");
        }
        String str2 = this.rightSchema;
        if (str2 == null || str2.length() == 0) {
            try {
                String str3 = (String) ((HashMap) GsonUtil.fromJson(section.LJ(), (Class) new HashMap().getClass())).get("schema");
                if (str3 != null) {
                    str = str3;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sky.cus5.pad50", "seupsec3", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PadChildrenSkyView", O.C("get right schema fail, ", e.getMessage(), ", ", section.LJ()));
            }
            this.rightSchema = str;
        }
        openSkyLightViewSafely();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, com.ss.android.ugc.aweme.compat.nullable.Observer] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, android.view.View, com.bytedance.dux.picker.DuxPicker] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.10Cx] */
    public final void showAgeSelectDialog(boolean z) {
        DuxImageView duxImageView;
        boolean z2;
        int i = C0XYJ.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(this, 69);
        Dialog dialog = new Dialog(context);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(C0XYJ.LJFF);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS708S0100000_20(objectRef, 7));
        dialog.setContentView(R.layout.__res_0x7f0d205a);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
        Window window3 = dialog.getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewFindViewById = dialog.findViewById(R.id.c_x_res_0x7f0a19ab);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(dialog, 3301));
        }
        DuxImageView duxImageView2 = (DuxImageView) dialog.findViewById(R.id.b_f_res_0x7f0a1326);
        DuxImageView duxImageView3 = (DuxImageView) dialog.findViewById(R.id.j2g);
        DuxTextView duxTextView = (DuxTextView) dialog.findViewById(R.id.b_g_res_0x7f0a1327);
        DuxTextView duxTextView2 = (DuxTextView) dialog.findViewById(R.id.j2h);
        DuxButton duxButton = (DuxButton) dialog.findViewById(R.id.eu0);
        final DuxTextView duxTextView3 = (DuxTextView) dialog.findViewById(R.id._9c_res_0x7f0a05db);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable.setColor(ColorStateList.valueOf(C0XYJ.LIZJ));
        duxTextView3.setBackground(gradientDrawable);
        ViewGroup viewGroup = (ViewGroup) dialog.findViewById(R.id.fo9);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        C19250310Cs c19250310Cs = C19250310Cs.LIZ;
        c19250310Cs.LIZJ(true);
        if (C19250310Cs.LIZLLL != 0 && C19250310Cs.LJ != 0) {
            int i2 = C19250310Cs.LIZLLL;
            int i3 = C19250310Cs.LJ;
            C19250410Ct.LIZ = Integer.valueOf(i2);
            C19250410Ct.LIZIZ = Integer.valueOf(i3);
            int i4 = C19250310Cs.LIZLLL;
            int i5 = C19250310Cs.LJ;
            Intrinsics.checkNotNull(duxTextView3);
            C0XYJ.LIZ(c19250310Cs, i4, i5, duxTextView3);
        }
        final ?? r6 = new InterfaceC19251010Cz() { // from class: X.10Cx
            @Override // X.InterfaceC19251010Cz
            public final void onChanged(int i6, int i7) {
                int i8 = C0XYJ.LIZ;
                C19250310Cs c19250310Cs2 = C19250310Cs.LIZ;
                DuxTextView duxTextView4 = duxTextView3;
                Intrinsics.checkNotNull(duxTextView4);
                C0XYJ.LIZ(c19250310Cs2, i6, i7, duxTextView4);
            }
        };
        final int i6 = 6;
        Triple tripleLIZIZ = C19250410Ct.LIZIZ();
        final int iIntValue = ((Number) tripleLIZIZ.getFirst()).intValue();
        final int iIntValue2 = ((Number) tripleLIZIZ.getSecond()).intValue();
        final ?? duxPicker = new DuxPicker(context, null, false, 30);
        final int i7 = iIntValue - 30;
        final List<WheelView> entries = duxPicker.setEntries(C19250410Ct.LIZ(i7, iIntValue, "年"), C19250410Ct.LIZ(1, 12, "月"));
        OnWheelChangedListener onWheelChangedListener = new OnWheelChangedListener() { // from class: X.10Cv
            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onChanged(int i8, int i9) {
            }

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onStopped(int i8) throws NumberFormatException {
                int i9;
                String currentItem = entries.get(0).getCurrentItem();
                if (currentItem != null) {
                    String strSubstring = currentItem.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    i9 = Integer.parseInt(strSubstring);
                } else {
                    i9 = 0;
                }
                int currentIndex = entries.get(1).getCurrentIndex() + 1;
                Triple tripleLIZIZ2 = C19250410Ct.LIZIZ();
                int iIntValue3 = ((Number) tripleLIZIZ2.getFirst()).intValue();
                int iIntValue4 = ((Number) tripleLIZIZ2.getSecond()).intValue();
                if (i9 > iIntValue3 || (i9 == iIntValue3 && currentIndex > iIntValue4)) {
                    C19250410Ct.LIZJ(i7, null, null, entries);
                }
                InterfaceC19251010Cz interfaceC19251010Cz = r6;
                if (interfaceC19251010Cz != null) {
                    interfaceC19251010Cz.onChanged(entries.get(0).getCurrentIndex() + i7, entries.get(1).getCurrentIndex() + 1);
                }
            }
        };
        entries.get(0).setOnWheelChangedListener(onWheelChangedListener);
        entries.get(1).setOnWheelChangedListener(onWheelChangedListener);
        ViewTreeObserver.OnWindowAttachListener onWindowAttachListener = new ViewTreeObserver.OnWindowAttachListener() { // from class: X.10Cw
            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public final void onWindowDetached() {
            }

            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public final void onWindowAttached() {
                if (C19250410Ct.LIZ != null && C19250410Ct.LIZIZ != null) {
                    C19250410Ct.LIZJ(i7, C19250410Ct.LIZ, C19250410Ct.LIZIZ, entries);
                    C19250410Ct.LIZ = null;
                    C19250410Ct.LIZIZ = null;
                } else {
                    C19250410Ct.LIZJ(i7, Integer.valueOf(iIntValue - i6), Integer.valueOf(iIntValue2), entries);
                }
                ViewTreeObserver viewTreeObserver = duxPicker.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnWindowAttachListener(this);
                }
            }
        };
        ViewTreeObserver viewTreeObserver = duxPicker.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnWindowAttachListener(onWindowAttachListener);
        }
        if (PadCoreSceneSplitScreenFixExperiment.LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (DuxWindowAdaptManager.LJI(null).getHeight() <= BreakPointClass.LJFF.LIZ) {
                for (WheelView wheelView : duxPicker.getWheelViews()) {
                    if (wheelView.getVisibility() == 0) {
                        wheelView.setItemCount(2);
                    }
                }
            }
        }
        viewGroup.addView(duxPicker);
        objectRef2.element = duxPicker;
        if (duxImageView2 != null) {
            duxImageView = duxImageView3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS2S0500000_13(duxImageView2, duxImageView3, duxTextView, duxTextView2, duxButton, 3));
        } else {
            duxImageView = duxImageView3;
        }
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS2S0500000_13(duxImageView2, duxImageView, duxTextView, duxTextView2, duxButton, 4));
        }
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS3S0210000_13(aLambdaS941S0100000_4, z, dialog, 1));
        }
        Intrinsics.checkNotNull(duxButton);
        C0XYJ.LIZIZ(duxButton, C19250310Cs.LJFF);
        C0XYJ.LIZJ(C19250310Cs.LIZJ, duxImageView2, duxImageView, duxTextView, duxTextView2);
        C19250310Cs.LJIIZILJ = C19250310Cs.LIZJ;
        if (C19250310Cs.LJIIJ && z) {
            z2 = false;
            C19250310Cs.LJIIJ = false;
            C10D0.LIZ(true);
            C19250310Cs.LIZLLL();
        } else {
            z2 = false;
        }
        dialog.setCanceledOnTouchOutside(z2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        C0XYJ.LJ = dialog;
        if (PadCoreSceneSplitScreenFixExperiment.LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq((View) null);
            c1227850hwq.LIZIZ = 2;
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.10Cu
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    List<WheelView> wheelViews;
                    List<WheelView> wheelViews2;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    float height = windowSizeUpdate.LIZIZ.getHeight();
                    BreakPointClass breakPointClass = BreakPointClass.LIZJ;
                    if (height <= BreakPointClass.LJFF.LIZ) {
                        DuxPicker duxPicker2 = objectRef2.element;
                        if (duxPicker2 != null && (wheelViews2 = duxPicker2.getWheelViews()) != null) {
                            for (WheelView wheelView2 : wheelViews2) {
                                if (wheelView2.getItemCount() != 2 && wheelView2.getVisibility() == 0) {
                                    wheelView2.setItemCount(2);
                                    wheelView2.requestLayout();
                                }
                            }
                            return;
                        }
                        return;
                    }
                    DuxPicker duxPicker3 = objectRef2.element;
                    if (duxPicker3 != null && (wheelViews = duxPicker3.getWheelViews()) != null) {
                        for (WheelView wheelView3 : wheelViews) {
                            if (wheelView3.getItemCount() != 5 && wheelView3.getVisibility() == 0) {
                                wheelView3.setItemCount(5);
                                wheelView3.requestLayout();
                            }
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            objectRef.element = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChildrenSkyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenSkyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PadChildrenSkyView padChildrenSkyView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(padChildrenSkyView.com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenSkyView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, padChildrenSkyView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sky.cus5.pad50", "com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenSkyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
