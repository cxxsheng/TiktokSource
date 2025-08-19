package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view;

import X.C0XNL;
import X.C1098190eZi;
import X.C719500S4b;
import X.C974180bLh;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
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
    public String f;
    public C974180bLh g;
    public final int h;
    public final int i;
    public int j;
    public float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13379m;
    public int n;
    public final Rect o;
    public final RectF p;

    public final C974180bLh getFrameCache() {
        C974180bLh c974180bLh = this.g;
        if (c974180bLh != null) {
            return c974180bLh;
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
        int i2 = this.j;
        int i3 = (int) (i / i2);
        float f = (i / i2) - i3;
        if (f > 0.0f) {
            i3++;
        }
        return new Pair<>(Integer.valueOf(i3), Float.valueOf(f));
    }

    public final void LIZJ() {
        if (this.g == null) {
            ToolsLogUtil.e(C1098190eZi.LIZIZ, "ItemFrameView", "loadFrame,frameCache uninitialized");
            return;
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCached:");
        C974180bLh frameCache = getFrameCache();
        String path = this.f;
        frameCache.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        sb.append(((ArrayList) frameCache.LIZIZ).contains(path));
        sb.append(", materialId:");
        sb.append(this.f);
        ToolsLogUtil.i(c1098190eZi, "ItemFrameView", StringBuilderCache.release(sb));
        if (this.n > this.c * this.k) {
            C974180bLh frameCache2 = getFrameCache();
            String path2 = this.f;
            frameCache2.getClass();
            Intrinsics.checkNotNullParameter(path2, "path");
            if (!((ArrayList) frameCache2.LIZIZ).contains(path2)) {
                if (!FileUtils.LIZJ(this.a)) {
                    ToolsLogUtil.e(c1098190eZi, "ItemFrameView", "loadFrame: load file not exist");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("this item need load frame ");
                sb2.append(this.a);
                ToolsLogUtil.i(c1098190eZi, "ItemFrameView", StringBuilderCache.release(sb2));
                C974180bLh frameCache3 = getFrameCache();
                String path3 = this.f;
                frameCache3.getClass();
                Intrinsics.checkNotNullParameter(path3, "path");
                ((ArrayList) frameCache3.LIZIZ).add(path3);
                int i = this.c / this.j;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                new VideoFrameHelper(context, this.a, LIZ().getFirst().intValue(), this.j, i, new Point(this.h, this.i), this.d, getFrameCache(), new ALambdaS919S0100000_35(this, BalanceExecutionNormalLow.ID));
            }
        }
    }

    public final void setFrameCache(C974180bLh c974180bLh) {
        Intrinsics.checkNotNullParameter(c974180bLh, "<set-?>");
        this.g = c974180bLh;
    }

    public final void LIZLLL(int i) {
        int i2 = this.l * 2;
        this.f13379m = i - i2;
        this.n = i2 + i;
        LIZJ();
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateScrollX: ");
        sb.append(i);
        ToolsLogUtil.d(c1098190eZi, "ItemFrameView", StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.generictemplatecut.pa.v.ItemFrameView", "com_ss_android_ugc_aweme_tools_infini_generictemplatecut_panel_view_ItemFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8 A[LOOP:0: B:5:0x005b->B:24:0x00a8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015c A[EDGE_INSN: B:37:0x015c->B:34:0x015c BREAK  A[LOOP:0: B:5:0x005b->B:24:0x00a8], SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r15) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.ItemFrameView.onDraw(android.graphics.Canvas):void");
    }

    public ItemFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = "";
        this.b = UGCMonitor.TYPE_VIDEO;
        this.d = new Point(0, 0);
        this.f = "";
        this.h = C719500S4b.LIZ(30);
        this.i = C719500S4b.LIZ(56);
        this.j = 1000;
        int screenWidth = UIUtils.getScreenWidth(getContext());
        this.l = screenWidth;
        this.f13379m = (-screenWidth) * 2;
        this.n = screenWidth * 2;
        this.o = new Rect();
        this.p = new RectF();
    }
}
