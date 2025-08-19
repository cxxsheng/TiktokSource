package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C0XNL;
import X.C836480Wkt;
import X.C836490Wku;
import X.C836500Wkv;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TopicSkewedRoundedTextView extends DuxTextView {
    public int i;
    public float j;
    public final Lazy k;
    public Path l;

    /* renamed from: m, reason: collision with root package name */
    public int f10592m;
    public int n;

    private final Paint getPaint() {
        return (Paint) this.k.getValue();
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ch.sin.aitopic.TopicSkewedRoundedTextView", "com_ss_android_ugc_aweme_im_format_chatroom_single_aitopic_TopicSkewedRoundedTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getWidth() != this.f10592m || getHeight() != this.n) {
            this.f10592m = getWidth();
            this.n = getHeight();
            double radians = Math.toRadians(this.i);
            Path path = this.l;
            if (path != null) {
                path.reset();
            }
            float fTan = (float) (this.n / Math.tan(radians));
            C836480Wkt c836480Wkt = new C836480Wkt();
            float f = this.n;
            float f2 = this.j;
            C836490Wku c836490Wku = new C836490Wku(0.0f, f, f2, f2);
            c836490Wku.LJ = true;
            ((ArrayList) c836480Wkt.LIZ).add(0, c836490Wku);
            float f3 = this.j;
            c836480Wkt.LIZIZ(fTan, 0.0f, f3, f3);
            float f4 = this.f10592m;
            float f5 = this.j;
            c836480Wkt.LIZIZ(f4, 0.0f, f5, f5);
            float f6 = this.n;
            float f7 = this.j;
            c836480Wkt.LIZIZ(this.f10592m - fTan, f6, f7, f7);
            if (((ArrayList) c836480Wkt.LIZ).size() >= 1) {
                ArrayList arrayList = (ArrayList) c836480Wkt.LIZ;
                arrayList.add(arrayList.get(0));
            }
            Path path2 = new Path();
            int size = ((ArrayList) c836480Wkt.LIZ).size();
            for (int i = 0; i < size; i++) {
                C836490Wku c836490Wku2 = (C836490Wku) ((ArrayList) c836480Wkt.LIZ).get(i);
                float f8 = c836490Wku2.LIZ;
                float f9 = c836490Wku2.LIZIZ;
                if (i == 0) {
                    if (c836490Wku2.LJ) {
                        if (C836480Wkt.LIZ(c836490Wku2)) {
                            C836490Wku c836490Wku3 = (C836490Wku) ((ArrayList) c836480Wkt.LIZ).get(1);
                            float[] fArrLIZIZ = C836500Wkv.LIZIZ(c836490Wku2.LIZJ, c836490Wku3.LIZ, c836490Wku3.LIZIZ, c836490Wku2.LIZ, c836490Wku2.LIZIZ);
                            path2.moveTo(fArrLIZIZ[0], fArrLIZIZ[1]);
                        } else {
                            path2.moveTo(f8, f9);
                        }
                    } else {
                        path2.lineTo(f8, f9);
                    }
                } else if (i == ((ArrayList) c836480Wkt.LIZ).size() - 1) {
                    C836490Wku c836490Wku4 = (C836490Wku) ((ArrayList) c836480Wkt.LIZ).get(0);
                    if (c836490Wku2.LIZ == c836490Wku4.LIZ && c836490Wku2.LIZIZ == c836490Wku4.LIZIZ && C836480Wkt.LIZ(c836490Wku4)) {
                        C836490Wku c836490Wku5 = (C836490Wku) ((ArrayList) c836480Wkt.LIZ).get(i - 1);
                        C836490Wku c836490Wku6 = (C836490Wku) ((ArrayList) c836480Wkt.LIZ).get(1);
                        C836500Wkv.LIZJ(path2, c836490Wku4.LIZJ, c836490Wku4.LIZLLL, c836490Wku5.LIZ, c836490Wku5.LIZIZ, c836490Wku4.LIZ, c836490Wku4.LIZIZ, c836490Wku6.LIZ, c836490Wku6.LIZIZ);
                    } else {
                        path2.lineTo(c836490Wku2.LIZ, c836490Wku2.LIZIZ);
                    }
                } else if (C836480Wkt.LIZ(c836490Wku2)) {
                    C836490Wku c836490Wku7 = (C836490Wku) ((ArrayList) c836480Wkt.LIZ).get(i - 1);
                    C836490Wku c836490Wku8 = (C836490Wku) ((ArrayList) c836480Wkt.LIZ).get(i + 1);
                    C836500Wkv.LIZJ(path2, c836490Wku2.LIZJ, c836490Wku2.LIZLLL, c836490Wku7.LIZ, c836490Wku7.LIZIZ, c836490Wku2.LIZ, c836490Wku2.LIZIZ, c836490Wku8.LIZ, c836490Wku8.LIZIZ);
                } else {
                    path2.lineTo(f8, f9);
                }
            }
            this.l = path2;
        }
        Path path3 = this.l;
        if (path3 != null) {
            canvas.drawPath(path3, getPaint());
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicSkewedRoundedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = 85;
        this.j = 20.0f;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(598));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f040af6, R.attr.__res_0x7f040af7});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.i = typedArrayObtainStyledAttributes.getInteger(1, 85);
        typedArrayObtainStyledAttributes.getString(2);
        this.j = typedArrayObtainStyledAttributes.getDimension(0, 20.0f);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
    }
}
