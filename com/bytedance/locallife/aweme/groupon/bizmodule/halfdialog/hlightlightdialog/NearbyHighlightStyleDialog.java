package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog;

import X.C0NGV;
import X.C0WTV;
import X.C1009890cHI;
import X.C1009900cHJ;
import X.C1009910cHK;
import X.C1261570ipE;
import X.C2146908Mm;
import X.C2226908hE;
import X.C547560LSt;
import X.C818860VxZ;
import X.C840900Ws1;
import X.C997920bxz;
import Y.ATListenerS629S0100000_23;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.WindowCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.BaseNearbyBottomDialogKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog.NearbyHighlightStyleDialog;
import com.bytedance.locallife.aweme.groupon.struct.ArrowStyleConfigStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.locallife.aweme.groupon.struct.RichArrowSettingsStruct;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyHighlightStyleDialog extends Dialog implements View.OnLayoutChangeListener {
    public static final C1009910cHK Companion = new Object() { // from class: X.0cHK
    };
    public FrameLayout arrowContainer;
    public C1009890cHI config;
    public View fullScreenOverlay;
    public View maskArea;
    public Integer peekDialogHeight;
    public final NearbyOpenSubPageStruct subPageStruct;
    public FrameLayout tabViewContainer;

    public void com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void showMaskFadeInAnim() {
        showMaskAnim(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#808080"));
    }

    public final void showMaskFadeOutAnim() {
        showMaskAnim(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#808080"), 0);
    }

    private final void initArrow() {
        Integer numValueOf;
        View view;
        FrameLayout frameLayout;
        C1009890cHI c1009890cHI = this.config;
        if (c1009890cHI != null) {
            FrameLayout frameLayout2 = this.arrowContainer;
            if (frameLayout2 != null) {
                numValueOf = Integer.valueOf(frameLayout2.getChildCount());
            } else {
                numValueOf = null;
            }
            if (C547560LSt.LIZIZ(0, numValueOf) <= 0 && (view = c1009890cHI.LIZIZ) != null && (frameLayout = this.arrowContainer) != null) {
                frameLayout.addView(view);
            }
        }
    }

    private final void initBackGround() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.fullScreenOverlay;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = C840900Ws1.LIZJ();
            Integer numLIZ = C0NGV.LIZ();
            Intrinsics.checkNotNull(numLIZ);
            layoutParams.height = numLIZ.intValue();
        }
        View view2 = this.fullScreenOverlay;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.maskArea;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.fullScreenOverlay;
        if (view4 != null) {
            view4.setBackgroundColor(0);
        }
        View view5 = this.fullScreenOverlay;
        if (view5 != null) {
            view5.setClickable(false);
        }
    }

    private final void initDialog() {
        this.fullScreenOverlay = findViewById(R.id.jns);
        this.maskArea = findViewById(R.id.qjj);
        this.tabViewContainer = (FrameLayout) findViewById(R.id.knj);
        this.arrowContainer = (FrameLayout) findViewById(R.id.ssu);
    }

    private final void initTabView() {
        Integer numValueOf;
        View view;
        FrameLayout frameLayout;
        C1009890cHI c1009890cHI = this.config;
        if (c1009890cHI != null) {
            FrameLayout frameLayout2 = this.tabViewContainer;
            if (frameLayout2 != null) {
                numValueOf = Integer.valueOf(frameLayout2.getChildCount());
            } else {
                numValueOf = null;
            }
            if (C547560LSt.LIZIZ(0, numValueOf) <= 0 && (view = c1009890cHI.LIZ) != null && (frameLayout = this.tabViewContainer) != null) {
                frameLayout.addView(view);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View tabView;
        ViewGroup viewGroupLIZ;
        super.dismiss();
        View view = this.fullScreenOverlay;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.fullScreenOverlay;
        if (view2 != null) {
            view2.setBackgroundColor(0);
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null && (viewGroupLIZ = C2146908Mm.LIZ(tabView)) != null) {
            viewGroupLIZ.removeOnLayoutChangeListener(this);
        }
    }

    private final void initDialogConfig() {
        int iLIZ;
        View tabView;
        ViewGroup viewGroupLIZ;
        if (Build.VERSION.SDK_INT <= 29) {
            iLIZ = 0;
        } else {
            iLIZ = C0WTV.LIZ(getContext());
        }
        int iLIZIZ = C840900Ws1.LIZIZ() - iLIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.config = generateConfig(context, this.subPageStruct, iLIZIZ, (int) (iLIZIZ * 0.7d));
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null && (viewGroupLIZ = C2146908Mm.LIZ(tabView)) != null) {
            viewGroupLIZ.addOnLayoutChangeListener(this);
        }
    }

    private final void showHighlightAlphaAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.tabViewContainer, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(250L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.arrowContainer, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public static void INVOKESPECIAL_com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(NearbyHighlightStyleDialog nearbyHighlightStyleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(nearbyHighlightStyleDialog, false);
        }
        nearbyHighlightStyleDialog.com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog__hide$___twin___();
    }

    public static void com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(NearbyHighlightStyleDialog nearbyHighlightStyleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(nearbyHighlightStyleDialog, true);
        }
        nearbyHighlightStyleDialog.com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog__onStart$___twin___();
    }

    public static void com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(NearbyHighlightStyleDialog nearbyHighlightStyleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(nearbyHighlightStyleDialog, false);
        }
        nearbyHighlightStyleDialog.com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_hlightlightdialog_NearbyHighlightStyleDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(view);
        initDialog();
        if (this.subPageStruct.getUiStyle() != 1) {
            initTabView();
            initArrow();
        }
    }

    public final void addHighLightArea(Integer num) {
        if (num != null && num.intValue() > 0) {
            this.peekDialogHeight = num;
            initDialogConfig();
            if (this.subPageStruct.getUiStyle() == 1) {
                initTabView();
                initArrow();
                showHighlightAlphaAnim();
                View view = this.fullScreenOverlay;
                if (view != null) {
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060183));
                }
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        if (this.subPageStruct.getUiStyle() == 0) {
            initDialogConfig();
        }
        final Window window = getWindow();
        if (window != null) {
            if (this.subPageStruct.getUiStyle() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0cHF
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new Rect());
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new ATListenerS629S0100000_23(this, 1));
                    }
                });
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(window.getContext()), R.layout.__res_0x7f0d26a9, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            window.setGravity(8388659);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 262144, 262144);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 16, 16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 256, 256);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 512, 512);
            WindowCompat.setDecorFitsSystemWindows(window, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            setCancelable(false);
            window.setDimAmount(0.0f);
            if (this.subPageStruct.getUiStyle() == 1) {
                initBackGround();
            }
            window.setWindowAnimations(R.style.__res_0x7f1209a5);
        }
    }

    private final void showMaskAnim(final int i, final int i2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0cHH
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                int iBlendARGB = ColorUtils.blendARGB(i, i2, animator.getAnimatedFraction());
                View view = this.maskArea;
                if (view != null) {
                    view.setBackgroundColor(iBlendARGB);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyHighlightStyleDialog(Context context, NearbyOpenSubPageStruct subPageStruct, Integer num) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        this.subPageStruct = subPageStruct;
        this.peekDialogHeight = num;
    }

    private final C1009890cHI generateConfig(final Context context, final NearbyOpenSubPageStruct nearbyOpenSubPageStruct, final int i, final int i2) {
        View tabView;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (tabView = topTabAbility.getTabView("homepage_groupon")) == null || nearbyOpenSubPageStruct == null) {
            return null;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
        final int[] iArr2 = {iArr[0] + (tabView.getWidth() / 2), iArr[1] + (tabView.getHeight() / 2)};
        Function1<C1009900cHJ, Unit> function1 = new Function1<C1009900cHJ, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog.NearbyHighlightStyleDialog.generateConfig.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1009900cHJ c1009900cHJ) {
                Integer arrowStyle;
                C1009900cHJ build = c1009900cHJ;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                int uiStyle = nearbyOpenSubPageStruct.getUiStyle();
                ArrowStyleConfigStruct arrowStyleConfig = nearbyOpenSubPageStruct.getArrowStyleConfig();
                if (arrowStyleConfig != null) {
                    arrowStyle = arrowStyleConfig.getArrowStyle();
                } else {
                    arrowStyle = null;
                }
                int style = nearbyOpenSubPageStruct.getStyle();
                if (uiStyle == 0) {
                    this.addRichArrow(build, context, nearbyOpenSubPageStruct, iArr2, i, i2);
                    this.addTabViewNew(build, context, nearbyOpenSubPageStruct, iArr2);
                } else if (uiStyle == 1 && arrowStyle != null && arrowStyle.intValue() == 0 && style == 1) {
                    this.addNormalArrow(build, context, nearbyOpenSubPageStruct, iArr2);
                    this.addTabViewNew(build, context, nearbyOpenSubPageStruct, iArr2);
                }
                return Unit.INSTANCE;
            }
        };
        C1009900cHJ c1009900cHJ = new C1009900cHJ();
        function1.invoke(c1009900cHJ);
        return new C1009890cHI(c1009900cHJ.LIZ, c1009900cHJ.LIZIZ);
    }

    public final void addNormalArrow(C1009900cHJ c1009900cHJ, Context context, NearbyOpenSubPageStruct nearbyOpenSubPageStruct, int[] iArr) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ImageView imageView = new ImageView(context);
        String arrowColor = nearbyOpenSubPageStruct.getArrowColor();
        if (arrowColor == null) {
            arrowColor = "#FFFFFF";
        }
        BaseNearbyBottomDialogKt.LJ(context, arrowColor, imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.MarginLayoutParams(DuxUnitExtensionKt.dp2px(34), DuxUnitExtensionKt.dp2px(8)));
        int iMax = Math.max(iArr[0] - DuxUnitExtensionKt.dp2px(17), 0);
        int iLIZIZ = C547560LSt.LIZIZ(0, this.peekDialogHeight);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null && ((z = layoutParams instanceof ViewGroup.MarginLayoutParams))) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(iMax);
            }
            if (z && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = iLIZIZ - DuxUnitExtensionKt.dp2px(8);
            }
        }
        c1009900cHJ.LIZIZ = imageView;
    }

    public final void addTabViewNew(C1009900cHJ c1009900cHJ, Context context, NearbyOpenSubPageStruct nearbyOpenSubPageStruct, int[] iArr) {
        ArrowStyleConfigStruct arrowStyleConfig;
        UrlModel targetImgUrl;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getTabView("homepage_groupon") != null && (arrowStyleConfig = nearbyOpenSubPageStruct.getArrowStyleConfig()) != null && (targetImgUrl = arrowStyleConfig.getTargetImgUrl()) != null) {
            NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
            C2226908hE c2226908hELJIIIIZZ = NearbyFeedPreloadManager.LJIIIIZZ(targetImgUrl);
            int iLIZIZ = C547560LSt.LIZIZ(0, targetImgUrl.getHeight());
            int iLIZIZ2 = C547560LSt.LIZIZ(0, targetImgUrl.getWidth());
            if (iLIZIZ <= 0) {
                iLIZIZ = 44;
            }
            if (iLIZIZ2 <= 0) {
                iLIZIZ2 = 68;
            }
            SmartImageView smartImageView = new SmartImageView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.MarginLayoutParams(DuxUnitExtensionKt.dp2px(iLIZIZ2), DuxUnitExtensionKt.dp2px(iLIZIZ)));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELJIIIIZZ);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.display();
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            if (layoutParams != null && ((z = layoutParams instanceof ViewGroup.MarginLayoutParams))) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginStart(iArr[0] - (DuxUnitExtensionKt.dp2px(iLIZIZ2) / 2));
                }
                if (z && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = iArr[1] - (DuxUnitExtensionKt.dp2px(iLIZIZ) / 2);
                }
            }
            c1009900cHJ.LIZ = smartImageView;
        }
    }

    public final void addRichArrow(C1009900cHJ c1009900cHJ, Context context, NearbyOpenSubPageStruct nearbyOpenSubPageStruct, int[] iArr, int i, int i2) {
        int iIntValue;
        RichArrowSettingsStruct richArrowSettingsStruct;
        Integer bottomMargin;
        RichArrowSettingsStruct richArrowSettingsStruct2;
        Integer width;
        UrlStruct arrowHeadImgUrl;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RichArrowSettingsStruct richArrowSettingsStruct3;
        Integer topMargin;
        ArrowStyleConfigStruct arrowStyleConfig = nearbyOpenSubPageStruct.getArrowStyleConfig();
        if (arrowStyleConfig != null && (richArrowSettingsStruct3 = arrowStyleConfig.getRichArrowSettingsStruct()) != null && (topMargin = richArrowSettingsStruct3.getTopMargin()) != null) {
            iIntValue = topMargin.intValue();
        } else {
            iIntValue = 10;
        }
        ArrowStyleConfigStruct arrowStyleConfig2 = nearbyOpenSubPageStruct.getArrowStyleConfig();
        if (arrowStyleConfig2 != null && (richArrowSettingsStruct = arrowStyleConfig2.getRichArrowSettingsStruct()) != null && (bottomMargin = richArrowSettingsStruct.getBottomMargin()) != null) {
            int iIntValue2 = bottomMargin.intValue();
            ArrowStyleConfigStruct arrowStyleConfig3 = nearbyOpenSubPageStruct.getArrowStyleConfig();
            if (arrowStyleConfig3 != null && (richArrowSettingsStruct2 = arrowStyleConfig3.getRichArrowSettingsStruct()) != null && (width = richArrowSettingsStruct2.getWidth()) != null) {
                int iIntValue3 = width.intValue();
                ArrowStyleConfigStruct arrowStyleConfig4 = nearbyOpenSubPageStruct.getArrowStyleConfig();
                UrlStruct arrowNockImgUrl = null;
                if (arrowStyleConfig4 != null) {
                    arrowHeadImgUrl = arrowStyleConfig4.getArrowHeadImgUrl();
                } else {
                    arrowHeadImgUrl = null;
                }
                C2226908hE c2226908hELIZ = C997920bxz.LIZ(arrowHeadImgUrl);
                if (c2226908hELIZ == null) {
                    return;
                }
                ArrowStyleConfigStruct arrowStyleConfig5 = nearbyOpenSubPageStruct.getArrowStyleConfig();
                if (arrowStyleConfig5 != null) {
                    arrowNockImgUrl = arrowStyleConfig5.getArrowNockImgUrl();
                }
                C2226908hE c2226908hELIZ2 = C997920bxz.LIZ(arrowNockImgUrl);
                int iDp2px = (((i - iArr[1]) - (DuxUnitExtensionKt.dp2px(44) / 2)) - DuxUnitExtensionKt.dp2px(iIntValue2 + iIntValue)) - i2;
                FrameLayout frameLayout = new FrameLayout(context);
                SmartImageView smartImageView = new SmartImageView(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.MarginLayoutParams(DuxUnitExtensionKt.dp2px(iIntValue3), DuxUnitExtensionKt.dp2px(iIntValue3)));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZ);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                smartImageView.setScaleType(ImageView.ScaleType.FIT_START);
                SmartImageView smartImageView2 = new SmartImageView(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DuxUnitExtensionKt.dp2px(2), iDp2px - (DuxUnitExtensionKt.dp2px(iIntValue3) / 2));
                layoutParams.gravity = 1;
                layoutParams.topMargin = DuxUnitExtensionKt.dp2px(iIntValue3 / 2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hELIZ2);
                lightenImageRequestBuilderLoad2.into(smartImageView2);
                lightenImageRequestBuilderLoad2.display();
                frameLayout.addView(smartImageView);
                frameLayout.addView(smartImageView2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.MarginLayoutParams(-2, -2));
                int iDp2px2 = iArr[1] + (DuxUnitExtensionKt.dp2px(44) / 2) + DuxUnitExtensionKt.dp2px(iIntValue);
                int iDp2px3 = iArr[0] - (DuxUnitExtensionKt.dp2px(10) / 2);
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                if (layoutParams2 != null && ((z = layoutParams2 instanceof ViewGroup.MarginLayoutParams))) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginStart(iDp2px3);
                    }
                    if (z && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.topMargin = iDp2px2;
                    }
                }
                c1009900cHJ.LIZIZ = frameLayout;
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ThreadUtils.LIZ(new Runnable() { // from class: X.0cHG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View tabView;
                View view2;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                View view3;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
                    int[] iArr2 = {iArr[0] + (tabView.getWidth() / 2), iArr[1] + (tabView.getHeight() / 2)};
                    C1009890cHI c1009890cHI = this.a.config;
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
                    if (c1009890cHI != null && (view3 = c1009890cHI.LIZ) != null) {
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams2.setMarginStart(iArr2[0] - (marginLayoutParams2.width / 2));
                            marginLayoutParams2.topMargin = iArr2[1] - (marginLayoutParams2.height / 2);
                        } else {
                            marginLayoutParams2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams2);
                    }
                    NearbyHighlightStyleDialog nearbyHighlightStyleDialog = this.a;
                    C1009890cHI c1009890cHI2 = nearbyHighlightStyleDialog.config;
                    if (c1009890cHI2 != null && (view2 = c1009890cHI2.LIZIZ) != null) {
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            marginLayoutParams.setMarginStart(Math.max(iArr2[0] - DuxUnitExtensionKt.dp2px(17), 0));
                            marginLayoutParams.topMargin = C547560LSt.LIZIZ(0, nearbyHighlightStyleDialog.peekDialogHeight) - DuxUnitExtensionKt.dp2px(8);
                            marginLayoutParams3 = marginLayoutParams;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams3);
                    }
                }
            }
        });
    }
}
