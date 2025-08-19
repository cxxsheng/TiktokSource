package com.ss.android.ugc.aweme.minigame.merge.views.collect;

import X.C0IZ9;
import X.C0JBM;
import X.C0XNL;
import X.C1C9E;
import X.C473260IaP;
import android.app.Application;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.views.MultiProcessSPImpl;
import com.ss.android.ugc.aweme.minigame.merge.views.collect.OldGameCollectedDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.thread.ThreadUtil;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class OldGameCollectedDialog extends AbsDialog {
    public static final C1C9E Companion = new C1C9E();
    public static String sAnimImagePath;
    public static String sAnimPath;
    public static boolean sDenyShow;
    public static String sShadowPath;
    public final String appId;
    public final JSONObject extra;
    public String mAnimImagePath;
    public String mAnimPath;
    public LottieAnimationView mAnimView;
    public String mBtnLText;
    public String mBtnRText;
    public final Lazy mDialogInAnim$delegate;
    public final Lazy mDialogOutAnim$delegate;
    public boolean mDialogResumed;
    public View mDialogView;
    public boolean mLottieAnimReady;
    public String mOpenSource;
    public String mShadowPath;
    public String mTitleText;

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final Animation getMDialogInAnim() {
        return (Animation) this.mDialogInAnim$delegate.getValue();
    }

    private final Animation getMDialogOutAnim() {
        return (Animation) this.mDialogOutAnim$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && getView() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            window.setLayout(-2, -2);
        }
    }

    private final void closeDialogWithAnim() {
        View view = this.mDialogView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogView");
            view = null;
        }
        view.clearAnimation();
        view.startAnimation(getMDialogOutAnim());
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.1EoI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.minigame.merge.miniapp.game.health.ui.AbsDialog*/.dismissAllowingStateLoss();
            }
        }, getMDialogOutAnim().getDuration() - 220);
    }

    public final void doResume() {
        if (this.mDialogResumed) {
            return;
        }
        this.mDialogResumed = true;
        String str = this.mOpenSource;
        LottieAnimationView lottieAnimationView = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOpenSource");
            str = null;
        }
        String str2 = this.appId;
        JSONObject jSONObject = this.extra;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_collect_guide_popup_show", null, null, null);
        c473260IaPLIZ.LIZ.kv("mp_id", str2);
        c473260IaPLIZ.LIZ.kv("entrance_form", jSONObject.opt("entrance_form"));
        c473260IaPLIZ.LIZ.kv("enter_from_merge", jSONObject.opt("enter_from_merge"));
        c473260IaPLIZ.LIZ.kv("enter_position", jSONObject.opt("enter_position"));
        c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, jSONObject.opt(Scene.SCENE_SERVICE));
        c473260IaPLIZ.LIZ.kv("launch_from", jSONObject.opt("launch_from"));
        c473260IaPLIZ.LIZ.kv("location", jSONObject.opt("location"));
        c473260IaPLIZ.LIZ.kv("source", str);
        c473260IaPLIZ.LIZ();
        if (this.mLottieAnimReady) {
            LottieAnimationView lottieAnimationView2 = this.mAnimView;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAnimView");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            lottieAnimationView.playAnimation();
            BdpLogger.i("OldCollectedDialog", "Playing lottie animation on resumed");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = this.mDialogView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialogView");
            view = null;
        }
        view.getLayoutParams().width = (int) UIUtils.dip2Px(view.getContext(), 290.0f);
        view.requestLayout();
    }

    public void com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog__onClick$___twin___(View view) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        String str = null;
        if (id == R.id.njr) {
            String str2 = this.mOpenSource;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOpenSource");
            } else {
                str = str2;
            }
            C0JBM.LIZ(false, str, this.appId, this.extra);
            closeDialogWithAnim();
            return;
        }
        if (id != R.id.njp) {
            return;
        }
        String str3 = this.mOpenSource;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOpenSource");
        } else {
            str = str3;
        }
        C0JBM.LIZ(true, str, this.appId, this.extra);
        closeDialogWithAnim();
        sDenyShow = true;
        ThreadUtil.runNotOnUIThread(new Runnable() { // from class: X.1EoE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences.Editor editorEdit;
                SharedPreferences.Editor editorPutBoolean;
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                C1C9E c1c9e = OldGameCollectedDialog.Companion;
                String str4 = this.a.appId;
                c1c9e.getClass();
                MultiProcessSPImpl multiProcessSPImplNewInst = MultiProcessSPImpl.newInst(hostApplication, C1C9E.LIZ(str4));
                if (multiProcessSPImplNewInst != null && (editorEdit = multiProcessSPImplNewInst.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("never", true)) != null) {
                    editorPutBoolean.apply();
                }
            }
        });
    }

    public final Animation createFadeAnim(boolean z) {
        float f;
        float f2;
        float f3;
        AnimationSet animationSet = new AnimationSet(false);
        float f4 = 0.0f;
        if (z) {
            f2 = 0.0f;
            f3 = 0.5f;
            f4 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.5f;
            f2 = 1.0f;
            f3 = 1.0f;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f3, f, f3, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(new PathInterpolator(0.3f, 1.3f, 0.3f, 1.0f));
        scaleAnimation.setDuration(400L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f4, f2);
        alphaAnimation.setInterpolator(new PathInterpolator(0.3f, 1.3f, 0.3f, 1.0f));
        alphaAnimation.setDuration(400L);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setFillAfter(true);
        return animationSet;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        String string = arguments.getString("0x_title", this.mTitleText);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.mTitleText = string;
        String string2 = arguments.getString("0x_anim", this.mAnimPath);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.mAnimPath = string2;
        String string3 = arguments.getString("0x_anim_image", this.mAnimImagePath);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.mAnimImagePath = string3;
        String string4 = arguments.getString("0x_shadow", this.mShadowPath);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.mShadowPath = string4;
        String string5 = arguments.getString("0x_btn_left", this.mBtnLText);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        this.mBtnLText = string5;
        String string6 = arguments.getString("0x_btn_right", this.mBtnRText);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.mBtnRText = string6;
    }

    public static void com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(OldGameCollectedDialog oldGameCollectedDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oldGameCollectedDialog, view);
        } else {
            OperateMonitor.onClick(view, oldGameCollectedDialog.getClass().getName());
            com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oldGameCollectedDialog, view);
        }
    }

    public OldGameCollectedDialog(String str, JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.appId = str;
        this.extra = extra;
        this.mTitleText = "";
        this.mAnimPath = "";
        this.mAnimImagePath = "";
        this.mShadowPath = "";
        this.mBtnLText = "";
        this.mBtnRText = "";
        this.mDialogInAnim$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 175));
        this.mDialogOutAnim$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 176));
        this.mStyleResId = R.style.__res_0x7f120799;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (view.getVisibility() != 0 && !this.mDialogResumed) {
            view.setVisibility(0);
            view.clearAnimation();
            view.startAnimation(getMDialogInAnim());
            ThreadUtil.runOnUIThread(new Runnable() { // from class: X.1EoJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doResume();
                }
            }, getMDialogInAnim().getDuration());
        }
    }

    public static void com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(OldGameCollectedDialog oldGameCollectedDialog, View view) {
        String simpleName;
        oldGameCollectedDialog.com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(oldGameCollectedDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.col.old13", "com_ss_android_ugc_aweme_minigame_merge_views_collect_OldGameCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()), R.layout.__res_0x7f0d1f6c, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(4);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nju)).setText(this.mTitleText);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.njp);
        textView.setText(this.mBtnLText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.njr);
        textView2.setText(this.mBtnRText);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveTextColor()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.njt);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(new File(this.mShadowPath));
            bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), bdpLoadImageOptions);
        }
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.njo);
        Intrinsics.checkNotNull(lottieAnimationView);
        this.mAnimView = lottieAnimationView;
        lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.1Cmb
            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(this.a.mAnimImagePath, lottieImageAsset.getFileName()).getAbsolutePath());
            }
        });
        try {
            LottieCompositionFactory.fromJsonInputStream(new FileInputStream(this.mAnimPath), this.mAnimPath).addListener(new LottieListener() { // from class: X.1EoG
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    lottieAnimationView.setComposition((LottieComposition) obj);
                    OldGameCollectedDialog oldGameCollectedDialog = this;
                    oldGameCollectedDialog.mLottieAnimReady = true;
                    if (oldGameCollectedDialog.mDialogResumed) {
                        lottieAnimationView.playAnimation();
                        BdpLogger.i("OldCollectedDialog", "Playing lottie animation on loaded");
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.col.old13", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("OldCollectedDialog", "Load lottie anim exception");
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mDialogView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
