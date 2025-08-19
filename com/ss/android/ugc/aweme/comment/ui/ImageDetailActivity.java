package com.ss.android.ugc.aweme.comment.ui;

import X.C1044620dBJ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1883590z0U;
import X.C490510J5i;
import X.C564520LyJ;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.ui.ImageDetailActivity;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ImageDetailActivity extends AmeSSActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public CommentImageStruct b;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public final FixedRatioFrameLayout X3() {
        return (FixedRatioFrameLayout) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.c) {
            overridePendingTransition(0, R.anim.__res_0x7f010067);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        StatusBarUtils.setColor(this, ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ui.ImageDetailActivity", "com_ss_android_ugc_aweme_comment_ui_ImageDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com4.ui.ImageDetailActivity", "com_ss_android_ugc_aweme_comment_ui_ImageDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public ImageDetailActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 358));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 359));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 357));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 356));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        CommentImageStruct commentImageStruct;
        CommentImageStruct commentImageStruct2;
        UrlModel originUrl;
        String name = ImageDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.d = getIntent().getBooleanExtra("isLandscape", false);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS855S0100000_24(this, 360));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, !this.d ? 1 : 0);
        this.c = getIntent().getBooleanExtra("withZoomAnimation", false);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0400);
        Serializable serializableExtra = getIntent().getSerializableExtra("key_image");
        if (serializableExtra instanceof CommentImageStruct) {
            commentImageStruct = (CommentImageStruct) serializableExtra;
        } else {
            commentImageStruct = null;
        }
        this.b = commentImageStruct;
        ((DmtStatusView) this.f.getValue()).setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.e.getValue(), new ACListenerS40S0100000_2(this, 1632));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener((View) this.e.getValue(), new View.OnLongClickListener() { // from class: X.050h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13248050h.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13248050h viewOnLongClickListenerC13248050h, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13248050h.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.ImageDetailActivity$initView$2", "com_ss_android_ugc_aweme_comment_ui_ImageDetailActivity$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13248050h.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        CommentImageStruct commentImageStruct3 = this.b;
        if (commentImageStruct3 != null && commentImageStruct3.getOriginUrl() != null && (commentImageStruct2 = this.b) != null && (originUrl = commentImageStruct2.getOriginUrl()) != null) {
            if (this.d) {
                C1044620dBJ.LJJJLZIJ(-2, -1, X3());
                X3().setMode(0);
            } else {
                C1044620dBJ.LJJJLZIJ(-1, -2, X3());
                X3().setMode(1);
            }
            FixedRatioFrameLayout fixedRatioFrameLayoutX3 = X3();
            Integer width = originUrl.getWidth();
            Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
            int iIntValue = width.intValue();
            Integer height = originUrl.getHeight();
            Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
            fixedRatioFrameLayoutX3.LIZ(iIntValue, height.intValue());
            C564520LyJ.LIZ((View) this.g.getValue());
            LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) this.g.getValue());
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZIZ = originUrl;
            loadParams.LJI = true;
            builder.LIZIZ.LJFF = new BaseRequestListener() { // from class: X.0dlt
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                    final ImageDetailActivity imageDetailActivity = this.LIZ;
                    TimonTransmit.android_app_Activity_runOnUiThread(imageDetailActivity, new Runnable() { // from class: X.0dlv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DmtStatusView dmtStatusView = (DmtStatusView) imageDetailActivity.f.getValue();
                            if (dmtStatusView != null) {
                                dmtStatusView.reset(true);
                            }
                        }
                    });
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                    final ImageDetailActivity imageDetailActivity = this.LIZ;
                    TimonTransmit.android_app_Activity_runOnUiThread(imageDetailActivity, new Runnable() { // from class: X.0dlu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DmtStatusView dmtStatusView = (DmtStatusView) imageDetailActivity.f.getValue();
                            if (dmtStatusView != null) {
                                dmtStatusView.showError(true);
                            }
                        }
                    });
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                    final ImageDetailActivity imageDetailActivity = this.LIZ;
                    TimonTransmit.android_app_Activity_runOnUiThread(imageDetailActivity, new Runnable() { // from class: X.0dls
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DmtStatusView dmtStatusView = (DmtStatusView) imageDetailActivity.f.getValue();
                            if (dmtStatusView != null) {
                                dmtStatusView.showLoading();
                            }
                        }
                    });
                }
            };
            builder.LIZIZ.LJIIL = new BaseControllerListener<ImageInfo>() { // from class: X.0dlq
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (imageInfo != null) {
                        Integer numValueOf = Integer.valueOf(imageInfo.getWidth());
                        Integer numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                        if (numValueOf != null && numValueOf2 != null) {
                            this.LIZ.X3().LIZ(numValueOf.intValue(), numValueOf2.intValue());
                        }
                    }
                }
            };
            C1883590z0U.LIZIZ(builder.LIZ());
        }
        if (this.c) {
            C490510J5i.LIZIZ(this, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImageDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
