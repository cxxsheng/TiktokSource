package com.bytedance.bdp.service.plug.animation.lottie;

import X.C0XNL;
import X.C1905070zZ8;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class BdpAnimationViewImpl extends BdpAnimationView {
    public Object a;
    public final LottieDrawable b;
    public LottieTask<LottieComposition> c;
    public final Function1<LottieComposition, Unit> d;
    public final Function1<Throwable, Unit> e;
    public LottieComposition f;
    public int g;
    public int h;
    public BdpAnimationConfig i;

    public final LottieComposition getComposition() {
        return this.f;
    }

    public final LottieTask<LottieComposition> getCompositionTask() {
        return this.c;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView
    public BdpAnimationConfig getConfig() {
        return this.i;
    }

    public final Object getFallbackRes() {
        return this.a;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView
    public int getRepeatCount() {
        return this.h;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView
    public int getRepeatMode() {
        return this.g;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.b.isRunning();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimatable
    public final void pause() {
        this.b.pauseAnimation();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimatable
    public final void resume() {
        this.b.resumeAnimation();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.b.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.b.stop();
    }

    public final void LJ() {
        Object obj = this.a;
        if (obj != null) {
            if (obj instanceof Integer) {
                setImageResource(((Number) obj).intValue());
                return;
            }
            if (!(obj instanceof String) || TextUtils.isEmpty((CharSequence) obj)) {
                return;
            }
            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Context context = getContext();
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions((String) obj);
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0zZ5
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                }
            });
            bdpLoadImageOptions.into(this);
            bdpImageService.loadImage(context, bdpLoadImageOptions);
        }
    }

    public final void setFallbackRes(Object obj) {
        this.a = obj;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView
    public void setRepeatCount(int i) {
        this.h = i;
        this.b.setRepeatCount(i);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView
    public void setRepeatMode(int i) {
        this.g = i;
        this.b.setRepeatMode(i);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.ani1.lot.bdp12", "com_bytedance_bdp_service_plug_animation_lottie_BdpAnimationViewImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCompositionTask(LottieTask<LottieComposition> lottieTask) {
        LottieTask<LottieComposition> lottieTask2 = null;
        setComposition(null);
        LottieTask<LottieComposition> lottieTask3 = this.c;
        if (lottieTask3 != null) {
            final Function1<LottieComposition, Unit> function1 = this.d;
            lottieTask3.removeListener(new LottieListener(function1) { // from class: X.0zZ4
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.LIZ = function1;
                }

                @Override // com.airbnb.lottie.LottieListener
                public final /* synthetic */ void onResult(Object obj) {
                    this.LIZ.invoke(obj);
                }
            });
            final Function1<Throwable, Unit> function12 = this.e;
            lottieTask3.removeFailureListener(new LottieListener(function12) { // from class: X.0zZ4
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.LIZ = function12;
                }

                @Override // com.airbnb.lottie.LottieListener
                public final /* synthetic */ void onResult(Object obj) {
                    this.LIZ.invoke(obj);
                }
            });
        }
        if (lottieTask != null) {
            final Function1<LottieComposition, Unit> function13 = this.d;
            lottieTask.addListener(new LottieListener(function13) { // from class: X.0zZ4
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function13, "function");
                    this.LIZ = function13;
                }

                @Override // com.airbnb.lottie.LottieListener
                public final /* synthetic */ void onResult(Object obj) {
                    this.LIZ.invoke(obj);
                }
            });
            final Function1<Throwable, Unit> function14 = this.e;
            lottieTask.addFailureListener(new LottieListener(function14) { // from class: X.0zZ4
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function14, "function");
                    this.LIZ = function14;
                }

                @Override // com.airbnb.lottie.LottieListener
                public final /* synthetic */ void onResult(Object obj) {
                    this.LIZ.invoke(obj);
                }
            });
            lottieTask2 = lottieTask;
        }
        this.c = lottieTask2;
    }

    public final void setComposition(LottieComposition lottieComposition) {
        this.f = lottieComposition;
        if (lottieComposition != null) {
            this.b.setCallback(this);
            this.b.setComposition(lottieComposition);
            Rect targetBounds = getConfig().getTargetBounds();
            if (targetBounds != null) {
                float fWidth = lottieComposition.getBounds().width();
                float fMin = 1.0f;
                if (fWidth > 0.0f && targetBounds.width() > 0) {
                    fMin = Math.min(1.0f, targetBounds.width() / fWidth);
                }
                float fHeight = lottieComposition.getBounds().height();
                if (fHeight > 0.0f && targetBounds.height() > 0) {
                    fMin = Math.min(fMin, targetBounds.height() / fHeight);
                }
                this.b.setScale(fMin);
            }
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        this.b.clearComposition();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView
    public void setConfig(BdpAnimationConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value.getFallbackRes();
        LottieDrawable lottieDrawable = this.b;
        lottieDrawable.removeAllAnimatorListeners();
        lottieDrawable.addAnimatorListener(value.getLifecycleListener());
        if (value.getResMode() == this.i.getResMode()) {
            switch (C1905070zZ8.LIZ[value.getResMode().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    Object res = value.getRes();
                    Intrinsics.checkNotNull(res, "null cannot be cast to non-null type kotlin.String");
                    Object res2 = this.i.getRes();
                    Intrinsics.checkNotNull(res2, "null cannot be cast to non-null type kotlin.String");
                    if (!Intrinsics.areEqual(res, res2)) {
                        LIZJ(value);
                        break;
                    }
                    break;
                case 4:
                    Object res3 = value.getRes();
                    Intrinsics.checkNotNull(res3, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) res3).intValue();
                    Object res4 = this.i.getRes();
                    Intrinsics.checkNotNull(res4, "null cannot be cast to non-null type kotlin.Int");
                    if (iIntValue != ((Integer) res4).intValue()) {
                        LIZJ(value);
                        break;
                    }
                    break;
                case 5:
                case 6:
                    if (!Intrinsics.areEqual(value.getRes(), this.i.getRes())) {
                        LIZJ(value);
                        break;
                    }
                    break;
                case 7:
                    LJ();
                    break;
            }
        } else {
            LIZJ(value);
        }
        this.i = value;
    }

    public final void LIZJ(BdpAnimationConfig bdpAnimationConfig) {
        switch (C1905070zZ8.LIZ[bdpAnimationConfig.getResMode().ordinal()]) {
            case 1:
                if (bdpAnimationConfig.isSync()) {
                    try {
                        Context context = getContext();
                        Object res = bdpAnimationConfig.getRes();
                        Intrinsics.checkNotNull(res, "null cannot be cast to non-null type kotlin.String");
                        setComposition(LottieCompositionFactory.fromUrlSync(context, (String) res).getValue());
                        break;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.ani1.lot.bdp12", "locom19", "java/lang/Exception", ProfileManager.VERSION);
                        this.e.invoke(e);
                        return;
                    }
                } else {
                    Context context2 = getContext();
                    Object res2 = bdpAnimationConfig.getRes();
                    Intrinsics.checkNotNull(res2, "null cannot be cast to non-null type kotlin.String");
                    setCompositionTask(LottieCompositionFactory.fromUrl(context2, (String) res2));
                    break;
                }
            case 2:
                if (bdpAnimationConfig.isSync()) {
                    try {
                        Context context3 = getContext();
                        Object res3 = bdpAnimationConfig.getRes();
                        Intrinsics.checkNotNull(res3, "null cannot be cast to non-null type kotlin.String");
                        setComposition(LottieCompositionFactory.fromAssetSync(context3, (String) res3).getValue());
                        break;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.bd.se.plu1.ani1.lot.bdp12", "locom19", "java/lang/Exception", ProfileManager.VERSION);
                        this.e.invoke(e2);
                        return;
                    }
                } else {
                    Context context4 = getContext();
                    Object res4 = bdpAnimationConfig.getRes();
                    Intrinsics.checkNotNull(res4, "null cannot be cast to non-null type kotlin.String");
                    setCompositionTask(LottieCompositionFactory.fromAsset(context4, (String) res4));
                    break;
                }
            case 3:
                if (bdpAnimationConfig.isSync()) {
                    try {
                        Object res5 = bdpAnimationConfig.getRes();
                        Intrinsics.checkNotNull(res5, "null cannot be cast to non-null type kotlin.String");
                        setComposition(LottieCompositionFactory.fromJsonStringSync((String) res5, bdpAnimationConfig.getRes().toString()).getValue());
                        break;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.bd.se.plu1.ani1.lot.bdp12", "locom19", "java/lang/Exception", ProfileManager.VERSION);
                        this.e.invoke(e3);
                        return;
                    }
                } else {
                    Object res6 = bdpAnimationConfig.getRes();
                    Intrinsics.checkNotNull(res6, "null cannot be cast to non-null type kotlin.String");
                    setCompositionTask(LottieCompositionFactory.fromJsonString((String) res6, bdpAnimationConfig.getRes().toString()));
                    break;
                }
            case 4:
                if (bdpAnimationConfig.isSync()) {
                    try {
                        Context context5 = getContext();
                        Object res7 = bdpAnimationConfig.getRes();
                        Intrinsics.checkNotNull(res7, "null cannot be cast to non-null type kotlin.Int");
                        setComposition(LottieCompositionFactory.fromRawResSync(context5, ((Integer) res7).intValue()).getValue());
                        break;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.bd.se.plu1.ani1.lot.bdp12", "locom19", "java/lang/Exception", ProfileManager.VERSION);
                        this.e.invoke(e4);
                        return;
                    }
                } else {
                    Context context6 = getContext();
                    Object res8 = bdpAnimationConfig.getRes();
                    Intrinsics.checkNotNull(res8, "null cannot be cast to non-null type kotlin.Int");
                    setCompositionTask(LottieCompositionFactory.fromRawRes(context6, ((Integer) res8).intValue()));
                    break;
                }
            case 5:
                if (bdpAnimationConfig.isSync()) {
                    try {
                        Object res9 = bdpAnimationConfig.getRes();
                        Intrinsics.checkNotNull(res9, "null cannot be cast to non-null type java.io.InputStream");
                        setComposition(LottieCompositionFactory.fromJsonInputStreamSync((InputStream) res9, bdpAnimationConfig.getRes().toString()).getValue());
                        break;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.bd.se.plu1.ani1.lot.bdp12", "locom19", "java/lang/Exception", ProfileManager.VERSION);
                        this.e.invoke(e5);
                        return;
                    }
                } else {
                    Object res10 = bdpAnimationConfig.getRes();
                    Intrinsics.checkNotNull(res10, "null cannot be cast to non-null type java.io.InputStream");
                    setCompositionTask(LottieCompositionFactory.fromJsonInputStream((InputStream) res10, bdpAnimationConfig.getRes().toString()));
                    break;
                }
            case 6:
                if (bdpAnimationConfig.isSync()) {
                    try {
                        Object res11 = bdpAnimationConfig.getRes();
                        Intrinsics.checkNotNull(res11, "null cannot be cast to non-null type java.util.zip.ZipInputStream");
                        setComposition(LottieCompositionFactory.fromZipStreamSync((ZipInputStream) res11, bdpAnimationConfig.getRes().toString()).getValue());
                        break;
                    } catch (Exception e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.bd.se.plu1.ani1.lot.bdp12", "locom19", "java/lang/Exception", ProfileManager.VERSION);
                        this.e.invoke(e6);
                        return;
                    }
                } else {
                    Object res12 = bdpAnimationConfig.getRes();
                    Intrinsics.checkNotNull(res12, "null cannot be cast to non-null type java.util.zip.ZipInputStream");
                    setCompositionTask(LottieCompositionFactory.fromZipStream((ZipInputStream) res12, bdpAnimationConfig.getRes().toString()));
                    break;
                }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView
    public final void updateBitmap(String id, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.b.updateBitmap(id, bitmap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpAnimationViewImpl(Context context, BdpAnimationConfig config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        LottieDrawable lottieDrawable = new LottieDrawable();
        setImageDrawable(lottieDrawable);
        this.b = lottieDrawable;
        this.d = new ALambdaS921S0100000_37(this, 88);
        this.e = new ALambdaS921S0100000_37(this, 87);
        this.g = 1;
        this.i = BdpAnimationConfig.Companion.getEMPTY();
        setConfig(config);
    }
}
