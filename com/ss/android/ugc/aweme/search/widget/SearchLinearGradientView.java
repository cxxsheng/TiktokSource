package com.ss.android.ugc.aweme.search.widget;

import X.C0XNL;
import X.C619920ODb;
import X.C619930ODc;
import X.C619940ODd;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class SearchLinearGradientView extends View {
    public final Paint a;
    public LinearGradient b;
    public GradientDirection c;
    public final List<C619920ODb> d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GradientDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GradientDirection[] $VALUES;
        public static final GradientDirection BOTTOM_TO_TOP;
        public static final C619940ODd Companion;
        public static final GradientDirection TL_BR;
        public static final GradientDirection TOP_TO_BOTTOM;
        public static final GradientDirection TR_BL;

        public static EnumEntries<GradientDirection> getEntries() {
            return $ENTRIES;
        }

        public static GradientDirection[] values() {
            return (GradientDirection[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [X.0ODd] */
        static {
            GradientDirection gradientDirection = new GradientDirection("TOP_TO_BOTTOM", 0);
            TOP_TO_BOTTOM = gradientDirection;
            GradientDirection gradientDirection2 = new GradientDirection("BOTTOM_TO_TOP", 1);
            BOTTOM_TO_TOP = gradientDirection2;
            GradientDirection gradientDirection3 = new GradientDirection("TL_BR", 2);
            TL_BR = gradientDirection3;
            GradientDirection gradientDirection4 = new GradientDirection("TR_BL", 3);
            TR_BL = gradientDirection4;
            GradientDirection[] gradientDirectionArr = {gradientDirection, gradientDirection2, gradientDirection3, gradientDirection4};
            $VALUES = gradientDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gradientDirectionArr);
            Companion = new Object() { // from class: X.0ODd
            };
        }

        public static GradientDirection valueOf(String str) {
            return (GradientDirection) Enum.valueOf(GradientDirection.class, str);
        }

        public GradientDirection(String str, int i) {
        }
    }

    public final void LIZ() {
        Pair pair;
        float fCoerceIn;
        if (getWidth() != 0 && getHeight() != 0 && ((ArrayList) this.d).size() >= 2) {
            ArrayList arrayList = (ArrayList) this.d;
            int[] iArr = new int[arrayList.size()];
            float[] fArr = new float[arrayList.size()];
            int height = getHeight();
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C619920ODb c619920ODb = (C619920ODb) next;
                iArr[i] = c619920ODb.LIZ;
                if (c619920ODb.LIZJ) {
                    fCoerceIn = RangesKt___RangesKt.coerceIn(c619920ODb.LIZIZ, 0.0f, 1.0f);
                } else if (c619920ODb.LIZLLL) {
                    fCoerceIn = 1 - (c619920ODb.LIZIZ / height);
                } else {
                    fCoerceIn = c619920ODb.LIZIZ / height;
                }
                fArr[i] = fCoerceIn;
                i = i2;
            }
            fArr[0] = RangesKt___RangesKt.coerceAtLeast(0.0f, fArr[0]);
            fArr[ArraysKt___ArraysKt.getLastIndex(fArr)] = RangesKt___RangesKt.coerceAtMost(1.0f, fArr[ArraysKt___ArraysKt.getLastIndex(fArr)]);
            Pair pair2 = new Pair(iArr, fArr);
            int[] iArr2 = (int[]) pair2.getFirst();
            float[] fArr2 = (float[]) pair2.getSecond();
            int i3 = C619930ODc.LIZ[this.c.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            pair = TuplesKt.to(new PointF(0.0f, getHeight()), new PointF(0.0f, 0.0f));
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        pair = TuplesKt.to(new PointF(0.0f, 0.0f), new PointF(0.0f, getHeight()));
                    }
                } else {
                    pair = TuplesKt.to(new PointF(getWidth(), 0.0f), new PointF(0.0f, getHeight()));
                }
            } else {
                pair = TuplesKt.to(new PointF(0.0f, 0.0f), new PointF(getWidth(), getHeight()));
            }
            Pair pair3 = TuplesKt.to(new PointF(((PointF) pair.getFirst()).x, ((PointF) pair.getFirst()).y), new PointF(((PointF) pair.getSecond()).x, ((PointF) pair.getSecond()).y));
            PointF pointF = (PointF) pair3.getFirst();
            PointF pointF2 = (PointF) pair3.getSecond();
            LinearGradient linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
            linearGradient.setLocalMatrix(new Matrix());
            this.b = linearGradient;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLinearGradientView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint(1);
        this.c = GradientDirection.TOP_TO_BOTTOM;
        this.d = new ArrayList();
    }

    public final void setDirection(GradientDirection direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        if (this.c != direction) {
            this.c = direction;
            LIZ();
            invalidate();
        }
    }

    public final void setGradientStops(List<C619920ODb> stops) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(stops);
        LIZ();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LinearGradient linearGradient = this.b;
        if (linearGradient != null) {
            this.a.setShader(linearGradient);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.SearchLinearGradientView", "com_ss_android_ugc_aweme_search_widget_SearchLinearGradientView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            LIZ();
        }
    }
}
