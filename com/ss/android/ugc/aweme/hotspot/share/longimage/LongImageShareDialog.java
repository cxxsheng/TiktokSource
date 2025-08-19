package com.ss.android.ugc.aweme.hotspot.share.longimage;

import X.C08LK;
import X.C0L1R;
import X.C1261570ipE;
import X.C1280360jJX;
import X.C20685315qC;
import X.C20685715qG;
import X.C20694715ri;
import X.C20707615tn;
import X.C20707715to;
import X.C20708215tt;
import X.C20708415tv;
import X.C20708515tw;
import X.C818860VxZ;
import X.C963040b3j;
import X.InterfaceC1094210eTI;
import X.InterfaceC20708115ts;
import X.InterfaceC20708915u0;
import X.RunnableC20707815tp;
import Y.ACListenerS13S0300000_12;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.share.longimage.channel.LongImageSaveChannel;
import com.ss.android.ugc.aweme.hotspot.share.longimage.presenter.LongImageMixDataFetcher;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class LongImageShareDialog extends Dialog implements InterfaceC20708115ts {
    public static final C20685315qC Companion = new Object() { // from class: X.15qC
    };
    public static Dialog lastDialog;
    public final Lazy dataFetcher$delegate;
    public boolean isErrorStatus;
    public DoubleColorBallAnimationView loadingView;
    public ImageView longImage;
    public ScrollView longImageContainer;
    public View longImageMask;
    public View longImageTouch;
    public final Lazy monitor$delegate;
    public final InterfaceC20708915u0 params;
    public final C20685715qG preloadData;
    public HunterContainerView previewCard;
    public final Lazy previewPresenter$delegate;
    public HorizontalScrollView sharePanelList;
    public View sharePanelRoot;
    public final Lazy sharePresenter$delegate;
    public Bitmap targetBitmap;
    public final Lazy timeOutPresenter$delegate;

    public void com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final LongImageMixDataFetcher getDataFetcher() {
        return (LongImageMixDataFetcher) this.dataFetcher$delegate.getValue();
    }

    private final C20708515tw getMonitor() {
        return (C20708515tw) this.monitor$delegate.getValue();
    }

    private final C20708415tv getPreviewPresenter() {
        return (C20708415tv) this.previewPresenter$delegate.getValue();
    }

    private final C20694715ri getSharePresenter() {
        return (C20694715ri) this.sharePresenter$delegate.getValue();
    }

    private final C20707715to getTimeOutPresenter() {
        return (C20707715to) this.timeOutPresenter$delegate.getValue();
    }

    private final void hideLoading() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.loadingView;
        if (doubleColorBallAnimationView != null) {
            ViewExtensionsKt.makeGone(doubleColorBallAnimationView);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.loadingView;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.stopAnimate();
        }
    }

    private final void showLoading() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.loadingView;
        if (doubleColorBallAnimationView != null) {
            ViewExtensionsKt.LJIIIIZZ(doubleColorBallAnimationView);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.loadingView;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.startAnimate();
        }
    }

    private final void configWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setStatusBarColor(0);
        }
    }

    private final void fetchData() {
        long jLongValue;
        showLoading();
        C20708515tw monitor = getMonitor();
        monitor.getClass();
        monitor.LIZIZ = System.currentTimeMillis();
        C20707715to timeOutPresenter = getTimeOutPresenter();
        timeOutPresenter.getClass();
        Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
        RunnableC20707815tp runnableC20707815tp = timeOutPresenter.LIZJ;
        Number timeoutThreshold = timeOutPresenter.LIZ.getTimeoutThreshold();
        if (timeoutThreshold != null) {
            jLongValue = timeoutThreshold.longValue();
        } else {
            jLongValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        mainThreadHandler.postDelayed(runnableC20707815tp, jLongValue);
        if (this.preloadData != null) {
            onDataFetchSuccess(this.preloadData);
        } else {
            getDataFetcher().LIZ();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ObjectAnimator objectAnimatorOfFloat;
        hideLoading();
        C20707715to timeOutPresenter = getTimeOutPresenter();
        timeOutPresenter.getClass();
        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), timeOutPresenter.LIZJ);
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[3];
        animatorArr[0] = getHideAnimator(this.longImageMask);
        animatorArr[1] = getHideAnimator(this.longImage);
        C20694715ri sharePresenter = getSharePresenter();
        View view = this.sharePanelRoot;
        sharePresenter.getClass();
        if (view == null) {
            objectAnimatorOfFloat = null;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "TranslationY", 0.0f, view.getHeight());
        }
        animatorArr[2] = objectAnimatorOfFloat;
        animatorSet.playTogether(animatorArr);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.15tq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.doDismiss();
            }
        });
        animatorSet.setDuration(200L).start();
    }

    public final void doDismiss() {
        Object objCreateFailure;
        try {
            LongImageMixDataFetcher dataFetcher = getDataFetcher();
            Disposable disposable = dataFetcher.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            dataFetcher.LIZJ = null;
            C20708415tv previewPresenter = getPreviewPresenter();
            HunterContainerView hunterContainerView = previewPresenter.LIZJ;
            if (hunterContainerView != null) {
                hunterContainerView.unregisterListener("hotspot_long_image_render_result", (C20708215tt) previewPresenter.LJ.getValue());
            }
            HunterContainerView hunterContainerView2 = previewPresenter.LIZJ;
            if (hunterContainerView2 != null) {
                hunterContainerView2.LJIJ();
            }
            previewPresenter.LIZJ = null;
            super.dismiss();
            lastDialog = null;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.sha.lon4.lon46", "dodis", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    private final void initUI() {
        this.loadingView = (DoubleColorBallAnimationView) findViewById(R.id.p2e);
        this.longImageContainer = (ScrollView) findViewById(R.id.p2d);
        View viewFindViewById = findViewById(R.id.p2m);
        HunterContainerView hunterContainerView = null;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2339));
        } else {
            viewFindViewById = null;
        }
        this.longImageTouch = viewFindViewById;
        this.longImageMask = findViewById(R.id.p2f);
        ImageView imageView = (ImageView) findViewById(R.id.p2c);
        if (imageView != null) {
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                UIUtils.updateLayoutMargin(imageView, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 163, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                UtilsKt.LJIIIIZZ(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 414, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            imageView = null;
        }
        this.longImage = imageView;
        View viewFindViewById2 = findViewById(R.id.p2i);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2340));
        }
        this.sharePanelRoot = findViewById(R.id.p2k);
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) findViewById(R.id.p2j);
        if (horizontalScrollView != null) {
            C20694715ri sharePresenter = getSharePresenter();
            Context context = horizontalScrollView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            sharePresenter.getClass();
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new WechatChannel());
            arrayList.add(new WechatMomentChannel());
            arrayList.add(new QQChannel());
            arrayList.add(new QzoneChannel());
            arrayList.add(new LongImageSaveChannel());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((InterfaceC1094210eTI) next).isInstalled(context)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1094210eTI interfaceC1094210eTI = (InterfaceC1094210eTI) it2.next();
                C08LK c08lkLIZ = ShareHelper.LIZ(C1280360jJX.LIZIZ(context), interfaceC1094210eTI, new ACListenerS13S0300000_12(sharePresenter, context, interfaceC1094210eTI, 2));
                Intrinsics.checkNotNullExpressionValue(c08lkLIZ, "buildShareItemView(...)");
                linearLayout.addView(c08lkLIZ);
            }
            horizontalScrollView.addView(linearLayout);
        } else {
            horizontalScrollView = null;
        }
        this.sharePanelList = horizontalScrollView;
        HunterContainerView hunterContainerView2 = (HunterContainerView) findViewById(R.id.p2g);
        if (hunterContainerView2 != null) {
            ViewExKt.LIZJ(ScreenUtils.getScreenHeight(hunterContainerView2.getContext()), hunterContainerView2);
            hunterContainerView = hunterContainerView2;
        }
        this.previewCard = hunterContainerView;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LongImageShareDialog longImageShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(longImageShareDialog, false);
        }
        longImageShareDialog.com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LongImageShareDialog longImageShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(longImageShareDialog, true);
        }
        longImageShareDialog.com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LongImageShareDialog longImageShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(longImageShareDialog, false);
        }
        longImageShareDialog.com_ss_android_ugc_aweme_hotspot_share_longimage_LongImageShareDialog__onStop$___twin___();
    }

    private final ObjectAnimator getHideAnimator(View view) {
        if (view == null) {
            return null;
        }
        return ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d15f6);
        C20708515tw monitor = getMonitor();
        monitor.getClass();
        monitor.LIZ = System.currentTimeMillis();
        configWindow();
        initUI();
        fetchData();
    }

    private final void showLongImagePreview(Bitmap bitmap) {
        hideLoading();
        HunterContainerView hunterContainerView = this.previewCard;
        if (hunterContainerView != null) {
            ViewExtensionsKt.makeGone(hunterContainerView);
        }
        ImageView imageView = this.longImage;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        C20694715ri sharePresenter = getSharePresenter();
        final View view = this.sharePanelRoot;
        sharePresenter.getClass();
        if (view != null && !ViewExtensionsKt.isVisibile(view)) {
            ViewExtensionsKt.LJIIIIZZ(view);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.056t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ObjectAnimator.ofFloat(view, "TranslationY", r3.getHeight(), 0.0f).setDuration(200L).start();
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0024, code lost:
    
        if (r3 == null) goto L19;
     */
    @Override // X.InterfaceC20708115ts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap getShareBitmap(X.C0L1R r5) {
        /*
            r4 = this;
            android.graphics.Bitmap r0 = r4.targetBitmap
            if (r0 == 0) goto L5
            return r0
        L5:
            r2 = 0
            if (r5 == 0) goto L2d
            java.lang.String r0 = r5.LIZ
            if (r0 == 0) goto L2d
            int r0 = r0.length()
            if (r0 == 0) goto L2d
            com.bytedance.ies.hunter.base.HunterContainerView r0 = r4.previewCard
            if (r0 == 0) goto L26
            com.lynx.tasm.LynxView r1 = r0.getLynxView()
            if (r1 == 0) goto L26
            if (r5 == 0) goto L2b
            java.lang.String r0 = r5.LIZ
        L20:
            android.view.View r3 = r1.findViewByName(r0)
            if (r3 != 0) goto L30
        L26:
            com.bytedance.ies.hunter.base.HunterContainerView r3 = r4.previewCard
        L28:
            if (r3 != 0) goto L30
            return r2
        L2b:
            r0 = r2
            goto L20
        L2d:
            com.bytedance.ies.hunter.base.HunterContainerView r3 = r4.previewCard
            goto L28
        L30:
            int r2 = r3.getWidth()
            int r1 = r3.getHeight()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)
            java.lang.String r0 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r1)
            r3.draw(r0)
            r4.targetBitmap = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.share.longimage.LongImageShareDialog.getShareBitmap(X.0L1R):android.graphics.Bitmap");
    }

    public void onDataFetchSuccess(C20685715qG data) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        C20708515tw monitor = getMonitor();
        monitor.getClass();
        monitor.LIZLLL = System.currentTimeMillis() - monitor.LIZIZ;
        monitor.LIZJ = System.currentTimeMillis();
        C20708415tv previewPresenter = getPreviewPresenter();
        HunterContainerView hunterContainerView = this.previewCard;
        previewPresenter.getClass();
        previewPresenter.LIZJ = hunterContainerView;
        if (PadCommonServiceImpl.LIZJ().isPad() && hunterContainerView != null) {
            UtilsKt.LJIIIIZZ(hunterContainerView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 414, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        try {
            previewPresenter.LIZ(data);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.sha.lon4.pre.lon49", "ren", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            previewPresenter.LIZIZ.onError(new C963040b3j(3, thM1869exceptionOrNullimpl));
        }
    }

    @Override // X.InterfaceC20708115ts
    public void onError(C963040b3j error) throws JSONException {
        String message;
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.isErrorStatus) {
            return;
        }
        this.isErrorStatus = true;
        C20708515tw monitor = getMonitor();
        monitor.LIZ = -1L;
        monitor.LIZIZ = -1L;
        monitor.LIZJ = -1L;
        monitor.LIZLLL = -1L;
        monitor.LJ = -1L;
        int i = error.LIZ;
        Throwable th = error.LIZIZ;
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C20707615tn.LIZ(i, message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongImageShareError: error = ");
        sb.append(error.LIZ);
        sb.append(", msg = ");
        Throwable th2 = error.LIZIZ;
        if (th2 != null) {
            message2 = th2.getMessage();
        }
        sb.append(message2);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        dismiss();
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f113a20, 0).show();
    }

    @Override // X.InterfaceC20708115ts
    public void onRenderFinish(C0L1R data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.isErrorStatus) {
            return;
        }
        C20708515tw monitor = getMonitor();
        monitor.getClass();
        monitor.LJ = System.currentTimeMillis() - monitor.LIZJ;
        C20707715to timeOutPresenter = getTimeOutPresenter();
        timeOutPresenter.getClass();
        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), timeOutPresenter.LIZJ);
        Bitmap shareBitmap = getShareBitmap(data);
        if (shareBitmap == null) {
            onError(new C963040b3j(5, null));
            return;
        }
        showLongImagePreview(shareBitmap);
        C20708515tw monitor2 = getMonitor();
        monitor2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - monitor2.LIZ;
        long j = monitor2.LIZLLL;
        long j2 = monitor2.LJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time", jCurrentTimeMillis);
        jSONObject.put("fetch_time", j);
        jSONObject.put("render_time", j2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_long_image_render_time", jSONObject, "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "onLongImageRenderTime", "(JJJ)V", "0");
        monitor2.LIZ = -1L;
        monitor2.LIZIZ = -1L;
        monitor2.LIZJ = -1L;
        monitor2.LIZLLL = -1L;
        monitor2.LJ = -1L;
        C20707615tn.LIZ(0, null);
    }

    @Override // X.InterfaceC20708115ts
    public void onChannelClick(InterfaceC1094210eTI channel, boolean z, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(channel, "channel");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z);
        jSONObject.put("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_long_image_share_result", jSONObject, "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "onLongImageShareResult", "(ZLjava/lang/String;)V", "0");
        if (z) {
            dismiss();
        } else {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f113a21, 0).show();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongImageShareDialog(Context context, InterfaceC20708915u0 params, C20685715qG c20685715qG) {
        super(context, R.style.__res_0x7f120868);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.preloadData = c20685715qG;
        this.dataFetcher$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 287));
        this.previewPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 288));
        this.sharePresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 289));
        this.timeOutPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 290));
        this.monitor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(120));
    }
}
