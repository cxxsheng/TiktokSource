package com.bytedance.lottie;

import X.C0HV5;
import X.C0HV8;
import X.C0W7Z;
import X.C0XNL;
import X.C1900170zRE;
import X.C1900210zRI;
import X.C2311051FRk;
import X.C2311061FRl;
import X.C2366641Hdr;
import X.C2366671Hdu;
import X.C2367701HfZ;
import X.C2368181HgL;
import X.C2368191HgM;
import X.C2368641Hh5;
import X.C2368651Hh6;
import X.C435830GwE;
import X.ChoreographerFrameCallbackC2368171HgK;
import X.InterfaceC1038480d1P;
import X.InterfaceC1672710tWM;
import X.InterfaceC2366421HdV;
import X.InterfaceC2368271HgU;
import Y.ACallableS22S1100000_37;
import Y.ACallableS424S0100000_37;
import Y.ACallableS58S0101000_37;
import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.JsonReader;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public class LottieAnimationView extends AppCompatImageView implements ByteXGenericLifecycleObserver {
    public static boolean r;
    public final C2311061FRl a;
    public final C2311051FRk b;
    public final LottieDrawable c;
    public String d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final Set<InterfaceC1672710tWM> i;
    public RenderMode j;
    public int k;
    public C0HV5<LottieComposition> l;

    /* renamed from: m, reason: collision with root package name */
    public LottieComposition f8071m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    public boolean getUseHardwareAcceleration() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public LottieComposition getComposition() {
        return this.f8071m;
    }

    public int getFrame() {
        return (int) this.c.c.f;
    }

    public String getImageAssetsFolder() {
        return this.c.g;
    }

    public float getScale() {
        return this.c.d;
    }

    public float getSpeed() {
        return this.c.c.c;
    }

    public final boolean isAnimating() {
        return this.c.c.k;
    }

    public long getDuration() {
        LottieComposition lottieComposition = this.f8071m;
        if (lottieComposition != null) {
            return (long) lottieComposition.LIZIZ();
        }
        return 0L;
    }

    public float getMaxFrame() {
        return this.c.c.LIZJ();
    }

    public float getMinFrame() {
        return this.c.c.LJFF();
    }

    public C2366671Hdu getPerformanceTracker() {
        LottieComposition lottieComposition = this.c.b;
        if (lottieComposition != null) {
            return lottieComposition.LIZ;
        }
        return null;
    }

    public int getRepeatCount() {
        return this.c.c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.c.c.getRepeatMode();
    }

    public final void playAnimation() {
        this.q = true;
        this.c.LIZLLL();
        this.n = true;
        enableOrDisableHardwareLayer();
    }

    public final void cancelAnimation() {
        this.q = false;
        LottieDrawable lottieDrawable = this.c;
        lottieDrawable.e.clear();
        lottieDrawable.c.cancel();
        enableOrDisableHardwareLayer();
    }

    public final void cancelLoaderTask() {
        C0HV5<LottieComposition> c0hv5 = this.l;
        if (c0hv5 != null) {
            C2311061FRl c2311061FRl = this.a;
            synchronized (c0hv5) {
                c0hv5.LIZIZ.remove(c2311061FRl);
                c0hv5.LJ();
            }
            this.l.LIZJ(this.b);
        }
    }

    public float getProgress() {
        ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = this.c.c;
        LottieComposition lottieComposition = choreographerFrameCallbackC2368171HgK.j;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = choreographerFrameCallbackC2368171HgK.f;
        float f2 = lottieComposition.LJIIIZ;
        return (f - f2) / (lottieComposition.LJIIJ - f2);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g && this.f) {
            playAnimation();
        }
        ComponentCallbacks2 componentCallbacks2LIZ = C0W7Z.LIZ(this);
        if (componentCallbacks2LIZ instanceof LifecycleOwner) {
            ((LifecycleOwner) componentCallbacks2LIZ).getLifecycle().addObserver(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        if (!this.o) {
            this.o = true;
            boolean zIsAnimating = isAnimating();
            if (this.p) {
                this.n = zIsAnimating;
            }
            if (zIsAnimating) {
                pauseAnimation();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.o) {
            this.o = false;
            if (this.n && this.p) {
                this.c.LJ();
                enableOrDisableHardwareLayer();
            }
        }
    }

    public final void pauseAnimation() {
        LottieDrawable lottieDrawable = this.c;
        lottieDrawable.e.clear();
        lottieDrawable.c.LJIIIIZZ(true);
        enableOrDisableHardwareLayer();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void enableOrDisableHardwareLayer() {
        /*
            r5 = this;
            int[] r1 = X.C2368351Hgc.LIZ
            com.bytedance.lottie.RenderMode r0 = r5.j
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r4 = 2
            r0 = 1
            if (r1 == r0) goto L24
            if (r1 == r4) goto L37
            r0 = 3
            if (r1 != r0) goto L37
            com.bytedance.lottie.LottieComposition r3 = r5.f8071m
            r2 = 0
            if (r3 == 0) goto L35
            boolean r0 = r3.LJIILIIL
            if (r0 == 0) goto L2f
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 >= r0) goto L2f
        L22:
            if (r2 == 0) goto L37
        L24:
            int r0 = r5.getLayerType()
            if (r4 == r0) goto L2e
            r0 = 0
            r5.setLayerType(r4, r0)
        L2e:
            return
        L2f:
            int r1 = r3.LJIILJJIL
            r0 = 4
            if (r1 <= r0) goto L35
            goto L22
        L35:
            r2 = 1
            goto L22
        L37:
            r4 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lottie.LottieAnimationView.enableOrDisableHardwareLayer():void");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        C435830GwE c435830GwE;
        if (isAnimating()) {
            cancelAnimation();
            this.f = true;
        }
        Activity activityLIZ = C0W7Z.LIZ(this);
        if ((this.h || (activityLIZ != null && activityLIZ.isFinishing())) && (c435830GwE = this.c.f) != null) {
            c435830GwE.LIZIZ();
        }
        super.onDetachedFromWindow();
        ComponentCallbacks2 componentCallbacks2LIZ = C0W7Z.LIZ(this);
        if (componentCallbacks2LIZ instanceof LifecycleOwner) {
            ((LifecycleOwner) componentCallbacks2LIZ).getLifecycle().removeObserver(this);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        float f;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.d;
        savedState.b = this.e;
        LottieDrawable lottieDrawable = this.c;
        ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = lottieDrawable.c;
        LottieComposition lottieComposition = choreographerFrameCallbackC2368171HgK.j;
        if (lottieComposition == null) {
            f = 0.0f;
        } else {
            float f2 = choreographerFrameCallbackC2368171HgK.f;
            float f3 = lottieComposition.LJIIIZ;
            f = (f2 - f3) / (lottieComposition.LJIIJ - f3);
        }
        savedState.c = f;
        savedState.d = choreographerFrameCallbackC2368171HgK.k;
        savedState.e = lottieDrawable.g;
        savedState.f = choreographerFrameCallbackC2368171HgK.getRepeatMode();
        savedState.g = this.c.c.getRepeatCount();
        return savedState;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1HjA
            @Override // android.os.Parcelable.Creator
            public final LottieAnimationView.SavedState[] newArray(int i) {
                return new LottieAnimationView.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LottieAnimationView.SavedState createFromParcel(Parcel parcel) {
                return new LottieAnimationView.SavedState(parcel);
            }
        };
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int g;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }
    }

    public static void setOnlyAboveMUseHardware(boolean z) {
        r = z;
    }

    public void setFontAssetDelegate(C2368641Hh5 c2368641Hh5) {
    }

    public void setImageAssetDelegate(InterfaceC1038480d1P interfaceC1038480d1P) {
    }

    public final void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        TimonTransmit.android_animation_Animator_addListener(this.c.c, animatorListener);
    }

    public void setAutoRecycleBitmap(boolean z) {
        this.h = z;
        this.c.f8072m = z;
    }

    public void setFrame(int i) {
        this.c.LJFF(i);
    }

    public void setImageAssetsFolder(String str) {
        this.c.g = str;
    }

    public void setMaxFrame(int i) {
        this.c.LJI(i);
    }

    public void setMinFrame(int i) {
        this.c.LJII(i);
    }

    public void setProgress(float f) {
        this.c.LJIIIIZZ(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.j = renderMode;
        enableOrDisableHardwareLayer();
    }

    public void setRepeatCount(int i) {
        this.c.c.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.c.c.setRepeatMode(i);
    }

    public void setSpeed(float f) {
        this.c.c.c = f;
    }

    public void setTextDelegate(C2368651Hh6 c2368651Hh6) {
        this.c.getClass();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.c;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (getWidth() != 0 && getHeight() != 0) {
            super.onDraw(canvas);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        LottieDrawable lottieDrawable = this.c;
        lottieDrawable.l = z;
        LottieComposition lottieComposition = lottieDrawable.b;
        if (lottieComposition != null) {
            lottieComposition.LIZ.LIZ = z;
        }
    }

    private void setCompositionTask(C0HV5<LottieComposition> c0hv5) {
        this.f8071m = null;
        this.c.LIZJ();
        cancelLoaderTask();
        c0hv5.LIZIZ(this.a);
        c0hv5.LIZ(this.b);
        this.l = c0hv5;
    }

    public void setAnimation(String str) {
        this.d = str;
        this.e = 0;
        setCompositionTask(C1900210zRI.LIZ(str, new ACallableS22S1100000_37(getContext().getApplicationContext(), str, 5)));
    }

    public void setAnimationFromJson(String str) {
        setCompositionTask(C1900210zRI.LIZ(null, new ACallableS22S1100000_37(new JsonReader(new StringReader(str)), 7)));
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(new C0HV5<>(new ACallableS424S0100000_37(new C1900170zRE(getContext(), str), 8)));
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        C435830GwE c435830GwE;
        if (this.h && (c435830GwE = this.c.f) != null) {
            c435830GwE.LIZIZ();
        }
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C435830GwE c435830GwE;
        LottieDrawable lottieDrawable = this.c;
        if (drawable != lottieDrawable && this.h && (c435830GwE = lottieDrawable.f) != null) {
            c435830GwE.LIZIZ();
        }
        cancelLoaderTask();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        C435830GwE c435830GwE;
        if (this.h && (c435830GwE = this.c.f) != null) {
            c435830GwE.LIZIZ();
        }
        cancelLoaderTask();
        super.setImageResource(i);
    }

    public void setMaxProgress(float f) {
        LottieDrawable lottieDrawable = this.c;
        LottieComposition lottieComposition = lottieDrawable.b;
        if (lottieComposition == null) {
            lottieDrawable.e.add(new C2368191HgM(lottieDrawable, f));
        } else {
            float f2 = lottieComposition.LJIIIZ;
            lottieDrawable.LJI((int) (f2 + (f * (lottieComposition.LJIIJ - f2))));
        }
    }

    public void setMinProgress(float f) {
        LottieDrawable lottieDrawable = this.c;
        LottieComposition lottieComposition = lottieDrawable.b;
        if (lottieComposition == null) {
            lottieDrawable.e.add(new C2368181HgL(lottieDrawable, f));
        } else {
            float f2 = lottieComposition.LJIIIZ;
            lottieDrawable.LJII((int) (f2 + (f * (lottieComposition.LJIIJ - f2))));
        }
    }

    public void setScale(float f) {
        LottieDrawable lottieDrawable = this.c;
        lottieDrawable.d = f;
        lottieDrawable.LJIIIZ();
        if (getDrawable() == this.c) {
            cancelLoaderTask();
            super.setImageDrawable(null);
            LottieDrawable lottieDrawable2 = this.c;
            cancelLoaderTask();
            super.setImageDrawable(lottieDrawable2);
        }
    }

    @Override // android.view.View
    public final void buildDrawingCache(boolean z) {
        this.k++;
        super.buildDrawingCache(z);
        if (this.k == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
        this.k--;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lot.LottieAnimationView", "com_bytedance_lottie_LottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAnimation(int i) {
        this.e = i;
        this.d = null;
        Context applicationContext = getContext().getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rawRes_");
        sb.append(i);
        setCompositionTask(C1900210zRI.LIZ(StringBuilderCache.release(sb), new ACallableS58S0101000_37(applicationContext, i, 1)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FRl] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1FRk] */
    public LottieAnimationView(Context context) {
        super(context);
        this.a = new C0HV8<LottieComposition>() { // from class: X.1FRl
            @Override // X.C0HV8
            public final void onResult(LottieComposition lottieComposition) {
                this.LIZ.setComposition(lottieComposition);
            }
        };
        this.b = new C0HV8<Throwable>() { // from class: X.1FRk
            @Override // X.C0HV8
            public final /* bridge */ /* synthetic */ void onResult(Throwable th) {
            }
        };
        this.c = new LottieDrawable();
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = new HashSet();
        this.j = RenderMode.AUTOMATIC;
        this.k = 0;
        init(null);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.a;
        this.d = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.d);
        }
        int i = savedState.b;
        this.e = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.c);
        if (savedState.d) {
            playAnimation();
        }
        this.c.g = savedState.e;
        setRepeatMode(savedState.f);
        setRepeatCount(savedState.g);
    }

    public void setComposition(LottieComposition lottieComposition) {
        this.c.setCallback(this);
        this.f8071m = lottieComposition;
        LottieDrawable lottieDrawable = this.c;
        boolean z = false;
        if (lottieDrawable.b != lottieComposition) {
            lottieDrawable.LIZJ();
            lottieDrawable.b = lottieComposition;
            lottieDrawable.LIZIZ();
            ChoreographerFrameCallbackC2368171HgK choreographerFrameCallbackC2368171HgK = lottieDrawable.c;
            if (choreographerFrameCallbackC2368171HgK.j == null) {
                z = true;
            }
            choreographerFrameCallbackC2368171HgK.j = lottieComposition;
            if (z) {
                choreographerFrameCallbackC2368171HgK.LJIIJJI((int) Math.max(choreographerFrameCallbackC2368171HgK.h, lottieComposition.LJIIIZ), (int) Math.min(choreographerFrameCallbackC2368171HgK.i, lottieComposition.LJIIJ));
            } else {
                choreographerFrameCallbackC2368171HgK.LJIIJJI((int) lottieComposition.LJIIIZ, (int) lottieComposition.LJIIJ);
            }
            choreographerFrameCallbackC2368171HgK.LJIIIZ((int) choreographerFrameCallbackC2368171HgK.f);
            choreographerFrameCallbackC2368171HgK.e = System.nanoTime();
            lottieDrawable.LJIIIIZZ(lottieDrawable.c.getAnimatedFraction());
            lottieDrawable.d = lottieDrawable.d;
            lottieDrawable.LJIIIZ();
            lottieDrawable.LJIIIZ();
            Iterator it = new ArrayList(lottieDrawable.e).iterator();
            while (it.hasNext()) {
                ((InterfaceC2368271HgU) it.next()).run();
                it.remove();
            }
            lottieDrawable.e.clear();
            lottieComposition.LIZ.LIZ = lottieDrawable.l;
            z = true;
        }
        enableOrDisableHardwareLayer();
        if (getDrawable() == this.c && !z) {
            return;
        }
        setImageDrawable(null);
        setImageDrawable(this.c);
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        Iterator it2 = ((HashSet) this.i).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1672710tWM) it2.next()).LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.1Ejn] */
    public final void init(AttributeSet attributeSet) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0401a8, R.attr.__res_0x7f040893, R.attr.__res_0x7f040894, R.attr.__res_0x7f040895, R.attr.__res_0x7f040896, R.attr.__res_0x7f040897, R.attr.__res_0x7f040898, R.attr.__res_0x7f040899, R.attr.__res_0x7f04089a, R.attr.__res_0x7f04089b, R.attr.__res_0x7f04089c, R.attr.__res_0x7f04089d, R.attr.__res_0x7f04089e, R.attr.__res_0x7f04089f, R.attr.__res_0x7f0408a0});
        if (!isInEditMode()) {
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(10);
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(6);
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(14);
            if (zHasValue) {
                if (!zHasValue2) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(10, 0);
                    if (resourceId != 0) {
                        setAnimation(resourceId);
                    }
                } else {
                    throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(6);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(14)) != null) {
                setAnimationFromUrl(string);
            }
        }
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.f = true;
            this.g = true;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.h = z;
        this.c.f8072m = z;
        if (typedArrayObtainStyledAttributes.getBoolean(8, false)) {
            this.c.c.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(12, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(11, -1));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(7));
        setProgress(typedArrayObtainStyledAttributes.getFloat(9, 0.0f));
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        LottieDrawable lottieDrawable = this.c;
        if (lottieDrawable.i != z2) {
            lottieDrawable.i = z2;
            if (lottieDrawable.b != null) {
                lottieDrawable.LIZIZ();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            final int color = typedArrayObtainStyledAttributes.getColor(4, 0);
            ?? r1 = new PorterDuffColorFilter(color) { // from class: X.1Ejn
                {
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                }
            };
            this.c.LIZ(new C2366641Hdr("**"), InterfaceC2366421HdV.LJJ, new C2367701HfZ(r1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            LottieDrawable lottieDrawable2 = this.c;
            lottieDrawable2.d = typedArrayObtainStyledAttributes.getFloat(13, 1.0f);
            lottieDrawable2.LJIIIZ();
        }
        typedArrayObtainStyledAttributes.recycle();
        enableOrDisableHardwareLayer();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FRl] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1FRk] */
    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new C0HV8<LottieComposition>() { // from class: X.1FRl
            @Override // X.C0HV8
            public final void onResult(LottieComposition lottieComposition) {
                this.LIZ.setComposition(lottieComposition);
            }
        };
        this.b = new C0HV8<Throwable>() { // from class: X.1FRk
            @Override // X.C0HV8
            public final /* bridge */ /* synthetic */ void onResult(Throwable th) {
            }
        };
        this.c = new LottieDrawable();
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = new HashSet();
        this.j = RenderMode.AUTOMATIC;
        this.k = 0;
        init(attributeSet);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.c != null) {
            if (i == 0 && isShown()) {
                if (!this.p) {
                    this.p = true;
                    if (!this.o && this.n) {
                        this.c.LJ();
                        enableOrDisableHardwareLayer();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.p) {
                return;
            }
            this.p = false;
            boolean zIsAnimating = isAnimating();
            if (!this.o) {
                this.n = zIsAnimating;
            }
            if (!zIsAnimating) {
                return;
            }
            pauseAnimation();
        }
    }
}
