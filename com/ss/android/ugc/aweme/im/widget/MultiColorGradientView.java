package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import X.C552590Lf4;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MultiColorGradientView extends View {
    public Paint a;
    public int[] b;
    public float[] c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiColorGradientView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        Paint paint = this.a;
        if (paint != null) {
            canvas.drawRoundRect(0.0f, 0.0f, width, height, UExKt.dp(20), UExKt.dp(20), paint);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.MultiColorGradientView", "com_ss_android_ugc_aweme_im_widget_MultiColorGradientView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Pair LIZ(String str) {
        int[] intArray;
        float[] floatArray;
        List<Float> listLIZIZ;
        List<String> listLIZ;
        try {
            C552590Lf4 c552590Lf4 = (C552590Lf4) GsonUtils.LIZ(str, C552590Lf4.class);
            if (c552590Lf4 != null && (listLIZ = c552590Lf4.LIZ()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
                }
                intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            } else {
                intArray = null;
            }
            if (intArray == null) {
                intArray = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFC146"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFECB4")};
            }
            if (c552590Lf4 == null || (listLIZIZ = c552590Lf4.LIZIZ()) == null || (floatArray = CollectionsKt___CollectionsKt.toFloatArray(listLIZIZ)) == null) {
                floatArray = new float[]{0.0f, 1.0f};
            }
            return new Pair(intArray, floatArray);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.MultiColorGradientView", "parsePetElfBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parsePetElfBackgroundColor error: ");
            sb.append(e.getMessage());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorGradientView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int[] iArr;
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0 && (iArr = this.b) != null) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, i2, iArr, this.c, Shader.TileMode.CLAMP);
            Paint paint = this.a;
            if (paint != null) {
                paint.setShader(linearGradient);
            }
        }
    }
}
