package com.ss.android.ugc.aweme.live;

import X.ActivityC1302960jtz;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1769510w2U;
import X.C1784170wQ8;
import X.C1EWD;
import X.C858630XfW;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS67S0100000_30;
import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.opengl.Matrix;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Size;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.avrecord.AVRecordGLSurfaceView;
import com.ss.android.ugc.aweme.live.ui.CircleProgressBar;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LiveMediaRecordActivity extends ActivityC1302960jtz {
    public C1784170wQ8 d;
    public View e;
    public CircleProgressBar f;
    public AVRecordGLSurfaceView g;
    public Disposable h;
    public View i;
    public View j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f11011m;
    public ProgressDialog n;
    public JSONObject o;
    public Disposable p;
    public long q;
    public String r = "";
    public String s = "认证过程中确保脸部和身份证始终在虚线框内，录制过程请明确说出：";

    /* renamed from: t, reason: collision with root package name */
    public String f11012t = "\"本人已同意上述签约内容\"";
    public boolean u;
    public int v;
    public String w;
    public C1769510w2U x;
    public boolean y;

    public final void Y3() {
        try {
            C1769510w2U c1769510w2U = this.x;
            if (c1769510w2U != null) {
                c1769510w2U.LIZIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveMediaRecordActivity", "stopCameraPreview", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZLLL("LiveMediaRecordActivity", "startCameraPreview", e);
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        C1769510w2U c1769510w2U = this.x;
        if (c1769510w2U != null) {
            c1769510w2U.LIZIZ();
        }
        C1784170wQ8 c1784170wQ8 = this.d;
        if (c1784170wQ8 != null && this.u) {
            c1784170wQ8.LIZJ();
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.LiveMediaRecordActivity", "com_ss_android_ugc_aweme_live_LiveMediaRecordActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.LiveMediaRecordActivity", "com_ss_android_ugc_aweme_live_LiveMediaRecordActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        try {
            C1769510w2U c1769510w2U = this.x;
            if (c1769510w2U != null) {
                c1769510w2U.LIZJ(String.valueOf(this.v));
            }
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            if (this.v == 0) {
                Matrix.rotateM(fArr, 0, 270.0f, 0.0f, 0.0f, 1.0f);
            } else {
                Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 0.0f, 1.0f);
                Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
            }
            AVRecordGLSurfaceView aVRecordGLSurfaceView = this.g;
            if (aVRecordGLSurfaceView != null) {
                aVRecordGLSurfaceView.setModelMatrix(fArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveMediaRecordActivity", "startCameraPreview", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZLLL("LiveMediaRecordActivity", "startCameraPreview", e);
        }
    }

    public final void Z3() {
        ImageView imageView;
        this.u = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C1784170wQ8 c1784170wQ8 = this.d;
            if (c1784170wQ8 != null) {
                c1784170wQ8.LIZJ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveMediaRecordActivity", "storec", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZLLL("LiveMediaRecordActivity", "stopRecord error", e);
        }
        Disposable disposable = this.h;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        if (jCurrentTimeMillis - this.q >= 5000) {
            this.y = true;
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
            }
            CircleProgressBar circleProgressBar = this.f;
            if (circleProgressBar != null) {
                circleProgressBar.setVisibility(8);
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.l;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View view2 = this.i;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            ImageView imageView2 = this.f11011m;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            String str = this.w;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("savePath");
                str = null;
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            if (frameAtTime != null && (imageView = this.f11011m) != null) {
                imageView.setImageBitmap(frameAtTime);
            }
            findViewById(R.id.o8s).setVisibility(0);
            return;
        }
        C858630XfW.LIZIZ("视频短于5秒需要重新拍摄");
        View view3 = this.e;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        CircleProgressBar circleProgressBar2 = this.f;
        if (circleProgressBar2 != null) {
            circleProgressBar2.setVisibility(8);
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        View view4 = this.i;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = this.j;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        CircleProgressBar circleProgressBar3 = this.f;
        if (circleProgressBar3 == null) {
            return;
        }
        circleProgressBar3.setProgress(0);
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SurfaceHolder holder;
        String name = LiveMediaRecordActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21e6);
        this.g = (AVRecordGLSurfaceView) findViewById(R.id.o8h);
        this.e = findViewById(R.id.o8g);
        this.f = (CircleProgressBar) findViewById(R.id.o8m);
        this.i = findViewById(R.id.o8e);
        this.j = findViewById(R.id.o8f);
        this.k = (TextView) findViewById(R.id.o8j);
        this.l = (TextView) findViewById(R.id.o8k);
        this.f11011m = (ImageView) findViewById(R.id.o8c);
        this.o = new JSONObject();
        try {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                this.o = new JSONObject(extras.getString("params", ""));
                String string = extras.getString("url", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.r = string;
                String string2 = extras.getString("commonRecordTips", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                this.s = string2;
                String string3 = extras.getString("customRecordTips", "");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                this.f11012t = string3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveMediaRecordActivity", "paint2", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZLLL("LiveMediaRecordActivity", "parseIntent", e);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("varecord");
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append("temp.mp4");
        this.w = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("path:");
        String str2 = this.w;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("savePath");
            str2 = null;
        }
        sb3.append(str2);
        C1EWD.LIZJ(4, "LiveMediaRecordActivity", StringBuilderCache.release(sb3));
        View viewFindViewById = findViewById(R.id.o8b);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: X.0wQB
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws IllegalStateException, IOException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1784200wQB.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:56:0x01ac  */
                /* JADX WARN: Removed duplicated region for block: B:59:0x01ce  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(X.ViewOnClickListenerC1784200wQB r18, android.view.View r19) throws java.lang.IllegalStateException, java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 554
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1784200wQB.LIZ(X.0wQB, android.view.View):void");
                }
            });
        }
        CircleProgressBar circleProgressBar = this.f;
        if (circleProgressBar != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleProgressBar, new ACListenerS40S0100000_2(this, 3037));
        }
        View view = this.i;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 130));
        }
        View view2 = this.j;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3045));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.o8s), new ACListenerS67S0100000_30(this, 58));
        AVRecordGLSurfaceView aVRecordGLSurfaceView = this.g;
        if (aVRecordGLSurfaceView != null && (holder = aVRecordGLSurfaceView.getHolder()) != null) {
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0wQA
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder holder2) {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    C1EWD.LIZJ(4, "LiveMediaRecordActivity", "surfaceDestroyed");
                    C1769510w2U c1769510w2U = this.a.x;
                    if (c1769510w2U != null) {
                        c1769510w2U.LIZIZ();
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder holder2) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        this.a.X3();
                        C1EWD.LIZJ(4, "LiveMediaRecordActivity", "surfaceCreated");
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    C1EWD.LIZJ(4, "LiveMediaRecordActivity", "changed");
                    this.a.Y3();
                    this.a.X3();
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            holder.addCallback(callback);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.s);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), 0, this.s.length(), 0);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) this.f11012t);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15")), length, this.f11012t.length() + length, 0);
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
        AVRecordGLSurfaceView aVRecordGLSurfaceView2 = this.g;
        if (aVRecordGLSurfaceView2 != null) {
            this.x = new C1769510w2U(this, aVRecordGLSurfaceView2, new Size(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveMediaRecordActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
