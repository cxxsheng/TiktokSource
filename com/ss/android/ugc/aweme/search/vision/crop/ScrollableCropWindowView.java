package com.ss.android.ugc.aweme.search.vision.crop;

import X.C0XNL;
import X.C1197910hAY;
import X.C1197920hAZ;
import X.C1199280hCl;
import X.C1EUO;
import X.C515220K2j;
import X.ViewOnTouchListenerC1200740hF7;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.vision.widget.scandot.PhotoSearchScanDotContainer;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class ScrollableCropWindowView extends CropCoverWindow implements C1EUO {
    public float M;
    public ViewOnTouchListenerC1200740hF7 N;

    /* renamed from: O, reason: collision with root package name */
    public int f12162O;
    public int P;
    public final float[] Q;
    public boolean R;
    public final C1197920hAZ S;

    @Override // X.C1EUO
    public final void LIZJ() {
    }

    @Override // X.C1EUO
    public final void LIZLLL(float f, float f2, float f3) {
    }

    @Override // com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow
    public final void LJIILJJIL(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
    }

    @Override // X.C1EUO
    public final void onFling(float f, float f2) {
    }

    public final boolean getCanDrag() {
        return this.R;
    }

    public final int getCanvasHeight() {
        return this.f12162O;
    }

    public final int getCanvasWidth() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow
    public RectF getPhotoDisplayRect() {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.N;
        if (viewOnTouchListenerC1200740hF7 != null) {
            viewOnTouchListenerC1200740hF7.LJ();
            return viewOnTouchListenerC1200740hF7.LJI(viewOnTouchListenerC1200740hF7.n);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow
    public final void LJIILIIL() {
        RectF mContainerRect = getMContainerRect();
        mContainerRect.left = getLeft();
        mContainerRect.top = getTop();
        mContainerRect.right = getRight();
        mContainerRect.bottom = this.f12162O;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        MutableLiveData<C1199280hCl> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        super.onAttachedToWindow();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner != null) {
            C1197920hAZ c1197920hAZ = this.S;
            if (c1197920hAZ != null && (mutableLiveData2 = c1197920hAZ.a) != null) {
                mutableLiveData2.observe(lifecycleOwner, new C515220K2j(new ALambdaS910S0100000_26(this, 568)));
            }
            C1197920hAZ c1197920hAZ2 = this.S;
            if (c1197920hAZ2 != null && (mutableLiveData = c1197920hAZ2.b) != null) {
                mutableLiveData.observe(lifecycleOwner, new C515220K2j(new ALambdaS910S0100000_26(this, 569)));
            }
        }
    }

    public final void setCanDrag(boolean z) {
        this.R = z;
    }

    public final void setCanvasHeight(int i) {
        this.f12162O = i;
    }

    public final void setCanvasWidth(int i) {
        this.P = i;
    }

    private final void setCanvasTransY(float f) {
        this.M = f;
        PhotoSearchScanDotContainer dotContainer = getDotContainer();
        if (dotContainer != null) {
            dotContainer.setTranslationY(this.M);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow
    public final float LJIIIIZZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return event.getY() - this.M;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.translate(0.0f, this.M);
        super.onDraw(canvas);
    }

    public final void setAttacher(ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7) {
        Matrix matrix;
        this.N = viewOnTouchListenerC1200740hF7;
        if (viewOnTouchListenerC1200740hF7 != null && (matrix = viewOnTouchListenerC1200740hF7.n) != null) {
            matrix.getValues(this.Q);
            setCanvasTransY(this.Q[5]);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.cro2.scr43", "com_ss_android_ugc_aweme_search_vision_crop_ScrollableCropWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LJIILL(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        String strRelease = "";
        try {
            StringsKt__StringsKt.split$default((CharSequence) "", new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            float f = rectF.left;
            float f2 = rectF.top;
            float f3 = rectF.right;
            float f4 = rectF.bottom;
            int i = this.P;
            int i2 = this.f12162O;
            float f5 = f2 / i2;
            float f6 = f4 / i2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f / i);
            sb.append(',');
            sb.append(f5);
            sb.append(',');
            sb.append(f3 / i);
            sb.append(',');
            sb.append(f6);
            strRelease = StringBuilderCache.release(sb);
            return strRelease;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.cro2.scr43", "gdet6te", "java/lang/Exception", ProfileManager.VERSION);
            return strRelease;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableCropWindowView(Context context, AttributeSet attributeSet) {
        C1197920hAZ c1197920hAZLIZ;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.Q = new float[9];
        if (context instanceof FragmentActivity) {
            c1197920hAZLIZ = C1197910hAY.LIZ((FragmentActivity) context);
        } else {
            c1197920hAZLIZ = null;
        }
        this.S = c1197920hAZLIZ;
    }

    @Override // X.C1EUO
    public final void LIZ(float f, float f2) {
        float f3;
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.N;
        if (viewOnTouchListenerC1200740hF7 != null) {
            Intrinsics.checkNotNull(viewOnTouchListenerC1200740hF7);
            Matrix matrix = viewOnTouchListenerC1200740hF7.n;
            if (matrix == null) {
                f3 = 0.0f;
            } else {
                matrix.getValues(this.Q);
                f3 = this.Q[5];
            }
            if (f3 != this.M) {
                setCanvasTransY(f3);
                invalidate();
            }
        }
    }
}
