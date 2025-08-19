package com.ss.android.ugc.aweme.tools.infini.sticker.runtime;

import X.C0SFP;
import X.C2268221DjV;
import X.C733290Siq;
import X.C741170SvY;
import X.C741280Svj;
import X.InterfaceC733950Sju;
import X.InterfaceC741200Svb;
import X.InterfaceC741680SwN;
import android.app.Application;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerTouchLayer extends FrameLayout {
    public InterfaceC741680SwN a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13490m;
    public C741170SvY n;
    public final int o;
    public VelocityTracker p;
    public final int q;
    public final int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13491t;
    public InfiniGesturesApi.GesturesMode u;
    public InterfaceC741200Svb v;
    public StickerDragPerfHelper w;
    public C741280Svj x;

    public final InterfaceC741200Svb getActionListener() {
        return this.v;
    }

    public final C741280Svj getCanvasGestureHelper() {
        return this.x;
    }

    public final StickerDragPerfHelper getDragPerfHelper() {
        return this.w;
    }

    public final InfiniGesturesApi.GesturesMode getMode() {
        return this.u;
    }

    public final InterfaceC741680SwN getPack() {
        return this.a;
    }

    public final void setActionListener(InterfaceC741200Svb interfaceC741200Svb) {
        this.v = interfaceC741200Svb;
    }

    public final void setCanvasGestureHelper(C741280Svj c741280Svj) {
        this.x = c741280Svj;
    }

    public final void setDragPerfHelper(StickerDragPerfHelper stickerDragPerfHelper) {
        this.w = stickerDragPerfHelper;
    }

    public final void setMode(InfiniGesturesApi.GesturesMode gesturesMode) {
        Intrinsics.checkNotNullParameter(gesturesMode, "<set-?>");
        this.u = gesturesMode;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public final void setPack(InterfaceC741680SwN interfaceC741680SwN) {
        this.a = interfaceC741680SwN;
        if (this.n != null) {
            this.n = null;
        }
    }

    public static float LIZJ(MotionEvent motionEvent) {
        return (float) Math.toDegrees(Math.atan2(motionEvent.getY(0) - motionEvent.getY(1), motionEvent.getX(0) - motionEvent.getX(1)));
    }

    public static float LIZIZ(MotionEvent motionEvent) {
        float fAbs = Math.abs(motionEvent.getX(0) - motionEvent.getX(1));
        float fAbs2 = Math.abs(motionEvent.getY(0) - motionEvent.getY(1));
        double dSqrt = Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
        if (dSqrt < 200.0d) {
            return 200.0f;
        }
        return (float) dSqrt;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0549 A[PHI: r12
      0x0549: PHI (r12v5 com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer) = 
      (r12v4 com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer)
      (r12v6 com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer)
     binds: [B:205:0x0530, B:207:0x0547] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 1638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerTouchLayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1.0f;
        this.e = -1.0f;
        this.i = -1.0f;
        this.j = Float.MAX_VALUE;
        this.f13490m = true;
        this.o = 40;
        this.r = -1;
        this.s = -1;
        this.u = InfiniGesturesApi.GesturesMode.NORMAL;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.o = viewConfiguration.getScaledTouchSlop();
        this.q = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(false);
    }

    public static final void LIZLLL(InfoStickerTouchLayer infoStickerTouchLayer, float f, float f2, Function0<Unit> function0) {
        if (infoStickerTouchLayer.l) {
            float fAbs = infoStickerTouchLayer.k + Math.abs(f) + Math.abs(f2);
            infoStickerTouchLayer.k = fAbs;
            if (fAbs > infoStickerTouchLayer.o) {
                infoStickerTouchLayer.l = false;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final C741170SvY LIZ(int i, float f, int i2, float f2, int i3, boolean z) {
        Boolean boolValueOf;
        Boolean bool;
        InterfaceC733950Sju interfaceC733950SjuM6;
        BaseSticker baseStickerLIZIZ;
        InterfaceC741680SwN interfaceC741680SwN = this.a;
        if (interfaceC741680SwN != null) {
            InterfaceC741200Svb interfaceC741200Svb = this.v;
            if (interfaceC741200Svb != null && (baseStickerLIZIZ = interfaceC741200Svb.LIZIZ(interfaceC741680SwN, i, i2, f, f2)) != null) {
                return new C741170SvY(Type.Sticker, baseStickerLIZIZ);
            }
            InterfaceC741200Svb interfaceC741200Svb2 = this.v;
            if (interfaceC741200Svb2 != null) {
                boolValueOf = Boolean.valueOf(interfaceC741200Svb2.LJFF(interfaceC741680SwN, i, i2, f, f2, i3));
            } else {
                boolValueOf = null;
            }
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(boolValueOf, bool2)) {
                return new C741170SvY(Type.SHARE_TO_STORY, null);
            }
            InterfaceC741200Svb interfaceC741200Svb3 = this.v;
            if (interfaceC741200Svb3 != null) {
                interfaceC741200Svb3.LJIIIZ(interfaceC741680SwN);
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (Intrinsics.areEqual(bool, bool2)) {
                return new C741170SvY(Type.AI_TEXT_TO_IMAGE_REEDIT, null);
            }
            InterfaceC741200Svb interfaceC741200Svb4 = this.v;
            if (interfaceC741200Svb4 != null && interfaceC741200Svb4.LIZLLL(interfaceC741680SwN)) {
                return new C741170SvY(Type.ADV_PREVIEW, null);
            }
            InterfaceC741200Svb interfaceC741200Svb5 = this.v;
            if (interfaceC741200Svb5 != null && interfaceC741200Svb5.LJIIJJI(interfaceC741680SwN, i, i2, f, f2)) {
                return new C741170SvY(Type.NATIVE_TEXT_WITH_TEMPLATE_TEXT_AREA, null);
            }
            C741280Svj c741280Svj = this.x;
            if (c741280Svj != null && this.u == InfiniGesturesApi.GesturesMode.NORMAL && CoverFusionExperiment.INSTANCE.coverEditEnable()) {
                if (z) {
                    return new C741170SvY(Type.Canvas, null);
                }
                EditStickerAdaptApi editStickerAdaptApi = c741280Svj.LIZ;
                if (editStickerAdaptApi != null && (interfaceC733950SjuM6 = editStickerAdaptApi.M6(interfaceC741680SwN.getData().getUuid())) != null) {
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    return new C741170SvY(Type.Sticker, new TextStickerV2(applicationLIZIZ, 10000, new C0SFP(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, true, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -67108865, 2023), new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, 1, -1, false, 2, new ArrayList(), 28.0f, null, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1)), null, interfaceC733950SjuM6.LJJIIZI(), 56));
                }
            }
        }
        return null;
    }
}
