package com.ss.android.ugc.aweme.miniapp.views.collect;

import X.C0XNL;
import android.app.Application;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.bytedance.bdp.app.miniapp.se.favorite.FavorOfflineResUtil;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.views.MultiProcessSPImpl;
import com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.game.health.ui.AbsDialog;
import com.tt.miniapp.thread.ThreadUtil;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class OldCollectedDialog extends AbsDialog {
    public static final Companion Companion = new Companion(0);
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

    @Override // com.tt.miniapp.game.health.ui.AbsDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static String LIZ(String str) throws NoSuchAlgorithmException {
            BdpUserInfo userInfo = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(str);
            if (!TextUtils.isEmpty(userInfo.secUID)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(userInfo.secUID);
                sb.append("_collection");
                return StringBuilderCache.release(sb);
            }
            if (!TextUtils.isEmpty(userInfo.userId)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(userInfo.userId);
                sb2.append("_collection");
                String strMd5Hex = CharacterUtils.md5Hex(StringBuilderCache.release(sb2));
                Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
                return strMd5Hex;
            }
            return "collection";
        }

        public static OldCollectedDialog LIZIZ(String title, String btnLeft, String btnRight, final String str, String source, JSONObject extra) throws ExecutionException, InterruptedException, TimeoutException {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(btnLeft, "btnLeft");
            Intrinsics.checkNotNullParameter(btnRight, "btnRight");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(extra, "extra");
            if (OldCollectedDialog.sDenyShow) {
                BdpLogger.d("OldCollectedDialog", "Current process denied");
                return null;
            }
            if (OldCollectedDialog.sAnimPath == null || OldCollectedDialog.sAnimImagePath == null || OldCollectedDialog.sShadowPath == null) {
                FutureTask futureTask = new FutureTask(new Callable() { // from class: com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog$Companion$check$task$1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Boolean boolValueOf;
                        String absolutePath;
                        String absolutePath2;
                        boolean z;
                        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                        OldCollectedDialog.Companion companion = OldCollectedDialog.Companion;
                        String str2 = str;
                        companion.getClass();
                        MultiProcessSPImpl multiProcessSPImplNewInst = MultiProcessSPImpl.newInst(hostApplication, OldCollectedDialog.Companion.LIZ(str2));
                        String absolutePath3 = null;
                        boolean z2 = false;
                        if (multiProcessSPImplNewInst != null) {
                            boolValueOf = Boolean.valueOf(multiProcessSPImplNewInst.getBoolean("never", false));
                        } else {
                            boolValueOf = null;
                        }
                        if (Intrinsics.areEqual(Boolean.TRUE, boolValueOf)) {
                            OldCollectedDialog.sDenyShow = true;
                            BdpLogger.d("OldCollectedDialog", "Other process denied");
                            return Boolean.FALSE;
                        }
                        if (FavorOfflineResUtil.checkFiles(hostApplication)) {
                            File animFile = FavorOfflineResUtil.getAnimFile();
                            if (animFile != null) {
                                absolutePath = animFile.getAbsolutePath();
                            } else {
                                absolutePath = null;
                            }
                            OldCollectedDialog.sAnimPath = absolutePath;
                            File animImagePath = FavorOfflineResUtil.getAnimImagePath();
                            if (animImagePath != null) {
                                absolutePath2 = animImagePath.getAbsolutePath();
                            } else {
                                absolutePath2 = null;
                            }
                            OldCollectedDialog.sAnimImagePath = absolutePath2;
                            File shadowFile = FavorOfflineResUtil.getShadowFile();
                            if (shadowFile != null) {
                                absolutePath3 = shadowFile.getAbsolutePath();
                            }
                            OldCollectedDialog.sShadowPath = absolutePath3;
                            if (OldCollectedDialog.sAnimPath != null && OldCollectedDialog.sAnimImagePath != null && OldCollectedDialog.sShadowPath != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Have offline resource:");
                            sb.append(z);
                            BdpLogger.e("OldCollectedDialog", StringBuilderCache.release(sb));
                            z2 = z;
                        } else {
                            BdpLogger.e("OldCollectedDialog", "No offline resource");
                        }
                        return Boolean.valueOf(z2);
                    }
                });
                ThreadUtil.runNotOnUIThread(futureTask);
                try {
                    Object obj = futureTask.get(800L, TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNull(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return null;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.col.old14", "ch", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("OldCollectedDialog", "IO Timeout:800");
                    return null;
                }
            }
            OldCollectedDialog oldCollectedDialog = new OldCollectedDialog(str, extra);
            oldCollectedDialog.mOpenSource = source;
            Bundle bundle = new Bundle();
            bundle.putString("0x_title", title);
            bundle.putString("0x_anim", OldCollectedDialog.sAnimPath);
            bundle.putString("0x_anim_image", OldCollectedDialog.sAnimImagePath);
            bundle.putString("0x_shadow", OldCollectedDialog.sShadowPath);
            bundle.putString("0x_btn_left", btnLeft);
            bundle.putString("0x_btn_right", btnRight);
            oldCollectedDialog.setArguments(bundle);
            return oldCollectedDialog;
        }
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
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog.closeDialogWithAnim.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OldCollectedDialog.super.dismissAllowingStateLoss();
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
        FavoriteEvent.onCollectedDialogShow(str, this.appId, this.extra);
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

    public void com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog__onClick$___twin___(View view) {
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
            FavoriteEvent.onCollectedDialogClose(false, str, this.appId, this.extra);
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
        FavoriteEvent.onCollectedDialogClose(true, str, this.appId, this.extra);
        closeDialogWithAnim();
        sDenyShow = true;
        ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog.onClick.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences.Editor editorEdit;
                SharedPreferences.Editor editorPutBoolean;
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                Companion companion = OldCollectedDialog.Companion;
                String str4 = OldCollectedDialog.this.appId;
                companion.getClass();
                MultiProcessSPImpl multiProcessSPImplNewInst = MultiProcessSPImpl.newInst(hostApplication, Companion.LIZ(str4));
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

    @Override // com.tt.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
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

    public static void com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(OldCollectedDialog oldCollectedDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oldCollectedDialog, view);
        } else {
            OperateMonitor.onClick(view, oldCollectedDialog.getClass().getName());
            com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oldCollectedDialog, view);
        }
    }

    public OldCollectedDialog(String str, JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.appId = str;
        this.extra = extra;
        this.mTitleText = "";
        this.mAnimPath = "";
        this.mAnimImagePath = "";
        this.mShadowPath = "";
        this.mBtnLText = "";
        this.mBtnRText = "";
        this.mDialogInAnim$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 173));
        this.mDialogOutAnim$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 174));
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
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog.onViewCreated.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OldCollectedDialog.this.doResume();
                }
            }, getMDialogInAnim().getDuration());
        }
    }

    public static void com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(OldCollectedDialog oldCollectedDialog, View view) {
        String simpleName;
        oldCollectedDialog.com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(oldCollectedDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.col.old7", "com_ss_android_ugc_aweme_miniapp_views_collect_OldCollectedDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
        lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog.onCreateView.1
            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(OldCollectedDialog.this.mAnimImagePath, lottieImageAsset.getFileName()).getAbsolutePath());
            }
        });
        try {
            LottieCompositionFactory.fromJsonInputStream(new FileInputStream(this.mAnimPath), this.mAnimPath).addListener(new LottieListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog.onCreateView.2
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    lottieAnimationView.setComposition((LottieComposition) obj);
                    OldCollectedDialog oldCollectedDialog = this;
                    oldCollectedDialog.mLottieAnimReady = true;
                    if (oldCollectedDialog.mDialogResumed) {
                        lottieAnimationView.playAnimation();
                        BdpLogger.i("OldCollectedDialog", "Playing lottie animation on loaded");
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.col.old7", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("OldCollectedDialog", "Load lottie anim exception");
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mDialogView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
