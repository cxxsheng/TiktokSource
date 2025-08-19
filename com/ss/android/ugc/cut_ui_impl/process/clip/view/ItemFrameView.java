package com.ss.android.ugc.cut_ui_impl.process.clip.view;

import X.C0WQY;
import X.C0XNL;
import X.C1113830eyw;
import X.C974170bLg;
import X.C974220bLl;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ItemFrameView extends View {
    public String a;
    public String b;
    public int c;
    public Point d;
    public int e;
    public C974170bLg f;
    public final int g;
    public final int h;
    public int i;
    public float j;
    public final int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13794m;
    public final Rect n;
    public final RectF o;

    public final C974170bLg getFrameCache() {
        C974170bLg c974170bLg = this.f;
        if (c974170bLg != null) {
            return c974170bLg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("frameCache");
        return null;
    }

    public final void LIZIZ() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public final Pair<Integer, Float> LIZ() {
        int i = this.e;
        int i2 = this.i;
        int i3 = (int) (i / i2);
        float f = (i / i2) - i3;
        if (f > 0.0f) {
            i3++;
        }
        return new Pair<>(Integer.valueOf(i3), Float.valueOf(f));
    }

    public final void LIZJ() {
        if (this.f13794m > this.c * this.j) {
            C974170bLg frameCache = getFrameCache();
            String path = this.a;
            frameCache.getClass();
            Intrinsics.checkNotNullParameter(path, "path");
            if (!((ArrayList) frameCache.LIZIZ).contains(path)) {
                FileUtils fileUtils = FileUtils.LIZ;
                Context context = getContext();
                String str = this.a;
                fileUtils.getClass();
                if (!FileUtils.LJFF(context, str)) {
                    C1113830eyw.LIZIZ("ItemFrameView", "loadFrame: load file not exist");
                    return;
                }
                C1113830eyw.LIZLLL("ItemFrameView", Intrinsics.stringPlus("this item need load frame ", this.a));
                C974170bLg frameCache2 = getFrameCache();
                String path2 = this.a;
                frameCache2.getClass();
                Intrinsics.checkNotNullParameter(path2, "path");
                ((ArrayList) frameCache2.LIZIZ).add(path2);
                int i = this.c / this.i;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                new C974220bLl(context2, this.a, LIZ().getFirst().intValue(), this.i, i, new Point(this.g, this.h), this.d, getFrameCache(), new ALambdaS919S0100000_35(this, 220));
            }
        }
    }

    public final void setFrameCache(C974170bLg c974170bLg) {
        Intrinsics.checkNotNullParameter(c974170bLg, "<set-?>");
        this.f = c974170bLg;
    }

    public final void LIZLLL(int i) {
        int i2 = this.k * 2;
        this.l = i - i2;
        this.f13794m = i2 + i;
        LIZJ();
        C1113830eyw.LIZ("ItemFrameView", Intrinsics.stringPlus(" scroll x is ", Integer.valueOf(i)));
        requestLayout();
        LIZIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cut_ui_impl.pro3.cli22.v.ItemFrameView", "com_ss_android_ugc_cut_ui_impl_process_clip_view_ItemFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0102 A[LOOP:0: B:5:0x0049->B:24:0x0102, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011d A[EDGE_INSN: B:30:0x011d->B:27:0x011d BREAK  A[LOOP:0: B:5:0x0049->B:24:0x0102], SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r15) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.cut_ui_impl.process.clip.view.ItemFrameView.onDraw(android.graphics.Canvas):void");
    }

    public ItemFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = "";
        this.b = UGCMonitor.TYPE_VIDEO;
        this.d = new Point(0, 0);
        this.g = C0WQY.LIZ(30.0f);
        this.h = C0WQY.LIZ(56.0f);
        this.i = 1000;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        int iLIZIZ = C0WQY.LIZIZ(context2);
        this.k = iLIZIZ;
        this.l = (-iLIZIZ) * 2;
        this.f13794m = iLIZIZ * 2;
        this.n = new Rect();
        this.o = new RectF();
        new LinkedHashMap();
    }
}
