package com.ss.android.ugc.aweme.dsp.bridge.image.picker;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2142008Kp;
import X.C508950Jqs;
import X.C539050KyK;
import X.C539090KyO;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS68S0400000_12;
import Y.AOSubscribeS83S1100000_12;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBridgeCropActivity;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PreviewBoxView;
import com.ss.android.ugc.aweme.dsp.playlist.edit.SwitchModeFrameLayout;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class JSBridgeCropActivity extends AmeSSActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final int f9581m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public DuxTextTitleBar b;
    public PinchImageView c;
    public PreviewBoxView d;
    public SwitchModeFrameLayout e;
    public Rect f;
    public String j;
    public Bitmap k;
    public volatile boolean l;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 71));
    public float g = 1.0f;
    public int h = 856;
    public int i = 856;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Bitmap bitmap;
        super.onDestroy();
        Bitmap bitmap2 = this.k;
        if (bitmap2 != null && !bitmap2.isRecycled() && (bitmap = this.k) != null) {
            bitmap.recycle();
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.ima.pic.JSBridgeCropActivity", "com_ss_android_ugc_aweme_dsp_bridge_image_picker_JSBridgeCropActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.br.ima.pic.JSBridgeCropActivity", "com_ss_android_ugc_aweme_dsp_bridge_image_picker_JSBridgeCropActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(C539050KyK<String> c539050KyK) {
        Intent intent = new Intent();
        intent.putExtra("result_action", c539050KyK.LIZ.ordinal());
        intent.putExtra("result_path", c539050KyK.LIZJ);
        if (!c539050KyK.LIZJ() && c539050KyK.LIZ == JSBImageResultCode.CANCEL) {
            setResult(0, intent);
        } else {
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SupportFileExtension supportFileExtension;
        String name = JSBridgeCropActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23cb);
        this.j = getIntent().getStringExtra("pic_path");
        this.g = getIntent().getFloatExtra("crop_ratio", this.g);
        this.h = getIntent().getIntExtra("min_crop_width", this.h);
        this.i = getIntent().getIntExtra("min_crop_height", this.i);
        this.b = (DuxTextTitleBar) findViewById(R.id.gks);
        this.e = (SwitchModeFrameLayout) findViewById(R.id.ym7);
        this.c = (PinchImageView) findViewById(R.id.tez);
        this.d = (PreviewBoxView) findViewById(R.id.s9k);
        DuxTextTitleBar duxTextTitleBar = this.b;
        int i = 0;
        if (duxTextTitleBar != null) {
            duxTextTitleBar.setBackgroundColor(0);
        }
        PinchImageView pinchImageView = this.c;
        if (pinchImageView != null) {
            pinchImageView.setNeedScaleToMin(true);
        }
        PreviewBoxView previewBoxView = this.d;
        if (previewBoxView != null) {
            previewBoxView.e = 0;
            previewBoxView.f = this.g;
            previewBoxView.g = 0.0f;
            previewBoxView.d = f9581m;
            TimonTransmit.android_view_View_postDelayed(previewBoxView, new Runnable() { // from class: X.0KyY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PreviewBoxView previewBoxView2 = this.a.d;
                    if (previewBoxView2 != null) {
                        previewBoxView2.LIZIZ();
                    }
                }
            }, 1000L);
        }
        PreviewBoxView previewBoxView2 = this.d;
        if (previewBoxView2 != null) {
            previewBoxView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0KyU
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    Rect visibleRect;
                    JSBridgeCropActivity jSBridgeCropActivity = this.a;
                    Rect rect = jSBridgeCropActivity.f;
                    PreviewBoxView previewBoxView3 = jSBridgeCropActivity.d;
                    Rect visibleRect2 = null;
                    if (previewBoxView3 != null) {
                        visibleRect = previewBoxView3.getVisibleRect();
                    } else {
                        visibleRect = null;
                    }
                    if (!Intrinsics.areEqual(rect, visibleRect)) {
                        JSBridgeCropActivity jSBridgeCropActivity2 = this.a;
                        PreviewBoxView previewBoxView4 = jSBridgeCropActivity2.d;
                        if (previewBoxView4 != null) {
                            visibleRect2 = previewBoxView4.getVisibleRect();
                        }
                        jSBridgeCropActivity2.f = visibleRect2;
                        JSBridgeCropActivity jSBridgeCropActivity3 = this.a;
                        PinchImageView pinchImageView2 = jSBridgeCropActivity3.c;
                        if (pinchImageView2 != null) {
                            pinchImageView2.setDisplayWindowRect(jSBridgeCropActivity3.f);
                        }
                        PinchImageView pinchImageView3 = this.a.c;
                        if (pinchImageView3 != null) {
                            pinchImageView3.LJIILIIL();
                        }
                        PinchImageView pinchImageView4 = this.a.c;
                        if (pinchImageView4 != null) {
                            pinchImageView4.LJIIZILJ();
                        }
                    }
                }
            });
        }
        SwitchModeFrameLayout switchModeFrameLayout = this.e;
        if (switchModeFrameLayout != null) {
            switchModeFrameLayout.setIntercepter(new C2142008Kp() { // from class: X.0KyW
                @Override // X.C2142008Kp, X.InterfaceC2141908Ko
                public void onInterceptTouchEvent(MotionEvent motionEvent) {
                    Rect visibleRect;
                    if (motionEvent != null) {
                        if (motionEvent.getAction() == 0) {
                            PreviewBoxView previewBoxView3 = this.LIZ.d;
                            if (previewBoxView3 != null) {
                                previewBoxView3.LIZ();
                                return;
                            }
                            return;
                        }
                        if (motionEvent.getAction() != 1) {
                            return;
                        }
                        JSBridgeCropActivity jSBridgeCropActivity = this.LIZ;
                        if (jSBridgeCropActivity.f == null) {
                            PreviewBoxView previewBoxView4 = jSBridgeCropActivity.d;
                            if (previewBoxView4 != null) {
                                visibleRect = previewBoxView4.getVisibleRect();
                            } else {
                                visibleRect = null;
                            }
                            jSBridgeCropActivity.f = visibleRect;
                        }
                        PreviewBoxView previewBoxView5 = this.LIZ.d;
                        if (previewBoxView5 == null) {
                            return;
                        }
                        previewBoxView5.LIZIZ();
                    }
                }
            });
        }
        DuxTextTitleBar duxTextTitleBar2 = this.b;
        if (duxTextTitleBar2 != null) {
            duxTextTitleBar2.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0KyT
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view) {
                    PinchImageView pinchImageView2;
                    if (!this.a.l && (pinchImageView2 = this.a.c) != null && pinchImageView2.getPinchMode() == 0) {
                        this.a.l = true;
                        this.a.setResult(0);
                        this.a.finish();
                    }
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view) {
                    PinchImageView pinchImageView2;
                    Rect visibleRect;
                    int iLJFF;
                    int iLJFF2;
                    if (!this.a.l && (pinchImageView2 = this.a.c) != null && pinchImageView2.getPinchMode() == 0) {
                        this.a.l = true;
                        JSBridgeCropActivity jSBridgeCropActivity = this.a;
                        Bitmap bitmap = jSBridgeCropActivity.k;
                        if (bitmap == null) {
                            return;
                        }
                        PinchImageView pinchImageView3 = jSBridgeCropActivity.c;
                        if (pinchImageView3 != null) {
                            RectF rectFLJIIJ = pinchImageView3.LJIIJ(null);
                            PreviewBoxView previewBoxView3 = jSBridgeCropActivity.d;
                            if (previewBoxView3 != null && (visibleRect = previewBoxView3.getVisibleRect()) != null) {
                                RectF rectF = new RectF(visibleRect.left, visibleRect.top, visibleRect.right, visibleRect.bottom);
                                float f = rectFLJIIJ.left;
                                float f2 = rectFLJIIJ.right;
                                if (f < f2) {
                                    float f3 = rectFLJIIJ.top;
                                    float f4 = rectFLJIIJ.bottom;
                                    if (f3 < f4 && f - rectF.left <= 1.0f && f3 - rectF.top <= 1.0f && f2 - rectF.right >= -1.0f && f4 - rectF.bottom >= -1.0f && rectF.intersect(rectFLJIIJ)) {
                                        float f5 = rectF.left;
                                        float f6 = rectFLJIIJ.left;
                                        float f7 = rectF.top;
                                        float f8 = rectFLJIIJ.top;
                                        RectF rectF2 = new RectF(f5 - f6, f7 - f8, rectF.right - f6, rectF.bottom - f8);
                                        float width = bitmap.getWidth() / rectFLJIIJ.width();
                                        float height = bitmap.getHeight() / rectFLJIIJ.height();
                                        RectF rectF3 = new RectF(rectF2.left * width, rectF2.top * height, rectF2.right * width, rectF2.bottom * height);
                                        int i2 = (int) rectF3.left;
                                        int i3 = (int) rectF3.top;
                                        if (rectF3.right > bitmap.getWidth()) {
                                            iLJFF = bitmap.getWidth();
                                        } else {
                                            iLJFF = FeedDescExternalKt.LJFF(rectF3.right);
                                        }
                                        if (rectF3.bottom > bitmap.getHeight()) {
                                            iLJFF2 = bitmap.getHeight();
                                        } else {
                                            iLJFF2 = FeedDescExternalKt.LJFF(rectF3.bottom);
                                        }
                                        Rect rect = new Rect(i2, i3, iLJFF, iLJFF2);
                                        if (jSBridgeCropActivity.g == 1.0f) {
                                            int iWidth = rect.width() - rect.height();
                                            if (iWidth != -1) {
                                                if (iWidth == 1) {
                                                    rect.right--;
                                                }
                                            } else {
                                                rect.bottom--;
                                            }
                                        }
                                        JSBridgeCropActivity jSBridgeCropActivity2 = this.a;
                                        if ((jSBridgeCropActivity2.h > 0 && rect.width() < jSBridgeCropActivity2.h) || (jSBridgeCropActivity2.i > 0 && rect.width() < jSBridgeCropActivity2.i)) {
                                            DuxToast.showText(this.a, JSBImageResultCode.IMAGE_SIZE_TOO_SMALL.getToastMsg());
                                            this.a.l = false;
                                            return;
                                        }
                                        C539090KyO c539090KyO = (C539090KyO) this.a.a.getValue();
                                        JSBridgeCropActivity context = this.a;
                                        c539090KyO.getClass();
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        Observable observableCreate = Observable.create(new AOSubscribeS68S0400000_12(c539090KyO, context, bitmap, rect, 1));
                                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                                        RxExtKt.io2main(observableCreate).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c539090KyO, 227), 25), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c539090KyO, 228), 25));
                                        return;
                                    }
                                }
                            }
                        }
                        JSBridgeCropActivity jSBridgeCropActivity3 = this.a;
                        DuxToast.showText(jSBridgeCropActivity3, JSBImageResultCode.CROP_AREA_ERROR.getToastMsg());
                        jSBridgeCropActivity3.l = false;
                    }
                }
            });
        }
        String stringExtra = getIntent().getStringExtra("image_ext");
        long longExtra = getIntent().getLongExtra("max_file_length", 0L);
        C539090KyO c539090KyO = (C539090KyO) this.a.getValue();
        c539090KyO.getClass();
        SupportFileExtension[] supportFileExtensionArrValues = SupportFileExtension.values();
        int length = supportFileExtensionArrValues.length;
        while (true) {
            if (i < length) {
                supportFileExtension = supportFileExtensionArrValues[i];
                if (Intrinsics.areEqual(supportFileExtension.getExt(), stringExtra)) {
                    break;
                } else {
                    i++;
                }
            } else {
                supportFileExtension = c539090KyO.c;
                break;
            }
        }
        c539090KyO.c = supportFileExtension;
        c539090KyO.d = longExtra;
        ((C539090KyO) this.a.getValue()).a.observe(this, new C508950Jqs(new ALambdaS896S0100000_12(this, 225)));
        ((C539090KyO) this.a.getValue()).b.observe(this, new C508950Jqs(new ALambdaS896S0100000_12(this, 226)));
        C539090KyO c539090KyO2 = (C539090KyO) this.a.getValue();
        String str = this.j;
        c539090KyO2.getClass();
        Observable observableCreate = Observable.create(new AOSubscribeS83S1100000_12(c539090KyO2, str, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        RxExtKt.io2main(observableCreate).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c539090KyO2, 229), 25), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c539090KyO2, 230), 25));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), JSBridgeCropActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
