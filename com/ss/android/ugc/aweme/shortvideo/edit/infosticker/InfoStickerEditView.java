package com.ss.android.ugc.aweme.shortvideo.edit.infosticker;

import X.C0S1H;
import X.C0SVY;
import X.C0SWH;
import X.C0SWT;
import X.C0XNL;
import X.C410370FwG;
import X.C706770RhA;
import X.C715310Ruw;
import X.C718760S1f;
import X.C726610SVk;
import X.C726670SVq;
import X.C726690SVs;
import X.C726730SVw;
import X.C742340SxR;
import X.HandlerC285110Azi;
import X.InterfaceC718740S1d;
import X.InterfaceC726580SVh;
import X.InterfaceC726760SVz;
import X.InterfaceC726820SWf;
import X.RunnableC726680SVr;
import Y.AObjectS189S0200000_17;
import Y.AObjectS308S0100000_17;
import Y.ARunnableS353S0100000_17;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VESize;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class InfoStickerEditView extends View {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f12432J = 0;
    public boolean A;
    public boolean B;
    public C726670SVq C;
    public boolean D;
    public final PointF E;
    public C0SWT F;
    public PinHelper G;
    public C726610SVk H;
    public final RunnableC726680SVr I;
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public Point f;
    public C0S1H g;
    public HandlerC285110Azi h;
    public C718760S1f i;
    public InterfaceC726820SWf j;
    public EditInfoStickerConfigure k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC726760SVz f12433m;
    public int n;
    public final C726730SVw o;
    public int p;
    public boolean q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f12434t;
    public float u;
    public float v;
    public float w;
    public InterfaceC726580SVh x;
    public boolean y;
    public boolean z;

    public void setHavePinEdit(boolean z) {
    }

    public C726670SVq getGestureListener() {
        return this.C;
    }

    public final void LJ() {
        this.h.postDelayed(new ARunnableS353S0100000_17(this, 5), 300L);
    }

    public final void LIZ() {
        this.B = false;
        Iterator it = ((ArrayList) this.i.LIZ).iterator();
        while (it.hasNext()) {
            ((C0SVY) it.next()).e = false;
        }
        invalidate();
    }

    public final boolean LIZLLL() {
        MutableLiveData<Boolean> mutableLiveData;
        C0SWT c0swt = this.F;
        if (c0swt != null && (mutableLiveData = c0swt.c) != null) {
            return mutableLiveData.getValue().booleanValue();
        }
        return false;
    }

    public int getStickNumber() {
        Iterator it = ((ArrayList) this.i.LIZ).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!((C0SVY) it.next()).q) {
                i++;
            }
        }
        return i;
    }

    public final void LJI() {
        C718760S1f c718760S1f = this.i;
        Iterator it = ((ArrayList) c718760S1f.LIZ).iterator();
        while (it.hasNext()) {
            C715310Ruw.LIZLLL("infosep#resetAlpha", c718760S1f.LJ, new AObjectS308S0100000_17((C0SVY) it.next(), 3));
        }
        invalidate();
    }

    public final void LJII() {
        C726730SVw c726730SVw;
        C0SVY c0svy;
        if (this.p != 1 && (c726730SVw = this.o) != null && (c0svy = c726730SVw.LIZ) != null) {
            if (c726730SVw.LIZIZ) {
                this.i.LJIIIIZZ(c0svy);
                invalidate();
            } else {
                this.i.LJII(c0svy);
            }
        }
    }

    public final void LIZJ() {
        C0S1H c0s1h;
        if ((this.c <= 0 || this.d <= 0 || !this.e) && (c0s1h = this.g) != null) {
            VESize vESizeLJJ = c0s1h.LJJ();
            int i = vESizeLJJ.width;
            this.c = i;
            this.d = vESizeLJJ.height;
            int iLIZJ = 0;
            if (i == 0) {
                this.e = false;
                this.c = C706770RhA.LJIIIZ(getContext());
            } else {
                this.e = true;
            }
            if (this.d == 0) {
                this.e = false;
                this.d = C706770RhA.LJI(getContext());
            } else {
                this.e = true;
            }
            int iLJIIIZ = C706770RhA.LJIIIZ(getContext());
            int i2 = this.c;
            this.a = (iLJIIIZ - i2) >> 1;
            if (!C706770RhA.LJIILL(i2, this.d)) {
                iLIZJ = (((C706770RhA.LIZJ(getContext()) - this.j.getBottomMargin()) - this.j.LIZLLL()) - this.d) / 2;
            }
            this.b = iLIZJ;
        }
    }

    public void setHaveTimeEdit(boolean z) {
        this.y = z;
    }

    public void setITimeEditListener(InterfaceC726760SVz interfaceC726760SVz) {
        this.f12433m = interfaceC726760SVz;
    }

    public void setPinHelper(PinHelper pinHelper) {
        this.G = pinHelper;
    }

    public void setStickerOnMoveListener(InterfaceC726580SVh interfaceC726580SVh) {
        this.x = interfaceC726580SVh;
    }

    public void setStickerDataChangeListener(InterfaceC718740S1d interfaceC718740S1d) {
        this.i.LJFF = interfaceC718740S1d;
    }

    public final void LJIIIIZZ(C0SVY c0svy) {
        try {
            C715310Ruw.LIZLLL("", this.g, new AObjectS189S0200000_17(this, c0svy, 8));
        } catch (VEException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf80", "res7pinstiposimp", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
            CukaieManifest.LJFF().LIZ(new RuntimeException("restorePinStickerPositionImpl", e));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf80", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_InfoStickerEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setShowHelpBox(boolean z) {
        HandlerC285110Azi handlerC285110Azi;
        C0SVY c0svy;
        boolean z2;
        this.B = z;
        C726730SVw c726730SVw = this.o;
        if (c726730SVw != null && (c0svy = c726730SVw.LIZ) != null && !c0svy.q) {
            if (c0svy.LJIILIIL() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0svy.e = z2;
        }
        RunnableC726680SVr runnableC726680SVr = this.I;
        if (runnableC726680SVr != null && (handlerC285110Azi = this.h) != null) {
            QmiHandler.removeCallbacks2(handlerC285110Azi, runnableC726680SVr);
        }
        if (z) {
            HandlerC285110Azi handlerC285110Azi2 = this.h;
            if (handlerC285110Azi2 != null) {
                handlerC285110Azi2.postDelayed(this.I, 3000);
            }
            InterfaceC726760SVz interfaceC726760SVz = this.f12433m;
            if (interfaceC726760SVz != null && !((C0SWH) interfaceC726760SVz).LJ()) {
                ((C0SWH) this.f12433m).w.getClass();
                new C742340SxR();
                MobClickBus.LIZ(new C726690SVs(this.k, this.o.LIZ.r));
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        C718760S1f c718760S1f = this.i;
        if (c718760S1f == null) {
            return;
        }
        Iterator it = ((ArrayList) c718760S1f.LIZ).iterator();
        while (it.hasNext()) {
            C0SVY c0svy = (C0SVY) it.next();
            c0svy.getClass();
            if (c0svy.f2194m != null) {
                int iLJIILIIL = C706770RhA.LJIILIIL(CukaieManifest.LIZ());
                int i = C0SVY.s.getInt("key_adapt_plan", 0);
                if (i != 1 && i != 6 && i != 3 && i != 4) {
                    iLJIILIIL = 0;
                }
                RectF rectF = c0svy.f2194m;
                float f = iLJIILIIL;
                rectF.top += f;
                rectF.bottom += f;
                if (c0svy.e || ABManager.getInstance().getBooleanValue(true, "show_sticker_region", 31744, false)) {
                    canvas.save();
                    canvas.rotate(c0svy.c.rotateAngle, c0svy.f2194m.centerX(), c0svy.f2194m.centerY());
                    canvas.drawRect(c0svy.f2194m, c0svy.f);
                    if (c0svy.j && !TextUtils.isEmpty(c0svy.i)) {
                        String string = CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f1138da);
                        c0svy.g.setTextSize(UIUtils.sp2px(10.0f));
                        TextPaint textPaint = c0svy.g;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append(c0svy.i);
                        textPaint.getTextBounds(StringBuilderCache.release(sb), 0, string.length() + c0svy.i.length(), c0svy.h);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(string);
                        sb2.append(c0svy.i);
                        canvas.drawText(StringBuilderCache.release(sb2), c0svy.f2194m.right - c0svy.h.width(), c0svy.f2194m.bottom + c0svy.h.height() + UIUtils.dip2Px(2.0f), c0svy.g);
                    }
                    canvas.restore();
                    System.currentTimeMillis();
                }
                float fWidth = c0svy.l.width() / 2.0f;
                float fHeight = c0svy.l.height() / 2.0f;
                float fCenterX = c0svy.l.centerX();
                float fCenterY = c0svy.l.centerY();
                float f2 = fCenterX - fWidth;
                float f3 = fCenterY - fHeight;
                c0svy.o[0].set(f2, f3);
                float f4 = fCenterX + fWidth;
                c0svy.o[1].set(f4, f3);
                float f5 = fCenterY + fHeight;
                c0svy.o[2].set(f4, f5);
                c0svy.o[3].set(f2, f5);
                RectF rectF2 = c0svy.f2194m;
                rectF2.top -= f;
                rectF2.bottom -= f;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0SVr] */
    public InfoStickerEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = true;
        this.o = new C726730SVw();
        this.y = true;
        this.D = false;
        this.E = new PointF();
        this.I = new Runnable() { // from class: X.0SVr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C726730SVw c726730SVw;
                C0SVY c0svy;
                InfoStickerEditView infoStickerEditView = this.a;
                C718760S1f c718760S1f = infoStickerEditView.i;
                if (c718760S1f != null && (c726730SVw = infoStickerEditView.o) != null && (c0svy = c726730SVw.LIZ) != null && c0svy.e) {
                    infoStickerEditView.B = false;
                    c0svy.e = false;
                    c718760S1f.LIZ();
                    this.a.invalidate();
                }
            }
        };
    }

    public final void LJFF(float f, float f2) {
        C0SVY c0svy;
        if (C410370FwG.LIZ(this.i.LIZ)) {
            return;
        }
        int curPosition = this.g.getCurPosition();
        Iterator it = ((ArrayList) this.i.LIZ).iterator();
        while (it.hasNext()) {
            C0SVY c0svy2 = (C0SVY) it.next();
            StickerItemModel stickerItemModel = c0svy2.c;
            if (stickerItemModel.isEnableInteraction && !stickerItemModel.isSubtitleRule()) {
                int i = this.n;
                if (i == 2) {
                    if (c0svy2.q) {
                        if (!this.i.LIZJ(c0svy2, curPosition) && !this.i.LIZIZ(c0svy2) && LIZIZ(c0svy2, f, f2)) {
                            C0SVY c0svy3 = this.o.LIZ;
                            if (c0svy3 != null) {
                                this.i.getClass();
                                if (c0svy2.c.layerWeight - c0svy3.c.layerWeight > 0) {
                                }
                            }
                            C726730SVw c726730SVw = this.o;
                            c726730SVw.LIZ = c0svy2;
                            c726730SVw.LIZIZ = c0svy2.e;
                        }
                    }
                } else if (i != 1 || !c0svy2.q) {
                    if (!this.i.LIZJ(c0svy2, curPosition)) {
                    }
                }
            }
        }
        this.i.LJI(this.o.LIZ);
        C726730SVw c726730SVw2 = this.o;
        if (c726730SVw2 != null && (c0svy = c726730SVw2.LIZ) != null) {
            StickerItemModel stickerItemModel2 = c0svy.c;
            this.H = new C726610SVk(stickerItemModel2.rotateAngle, stickerItemModel2.scale, stickerItemModel2.currentOffsetX, stickerItemModel2.currentOffsetY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ(C0SVY c0svy, float f, float f2) {
        int i = 0;
        if (c0svy.f2194m == null) {
            return false;
        }
        if (this.f == null) {
            this.f = new Point(0, 0);
        }
        this.f.set((int) f, (int) f2);
        if (c0svy.c.isLyric() && !this.D) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C715310Ruw.LIZLLL("InfoStickerEditView#detectInItemContent", this.g, new AObjectS189S0200000_17(objectRef, c0svy, 5));
            T t2 = objectRef.element;
            if (t2 == 0) {
                return false;
            }
            float[] fArr = (float[]) t2;
            VESize vESizeLJJ = this.g.LJJ();
            RectF rectF = new RectF();
            float f3 = fArr[0];
            float f4 = vESizeLJJ.width;
            float f5 = fArr[3];
            float f6 = vESizeLJJ.height;
            rectF.set(f3 * f4, f5 * f6, fArr[2] * f4, fArr[1] * f6);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            C715310Ruw.LIZLLL("", this.g, new AObjectS189S0200000_17(objectRef2, c0svy, 6));
            int i2 = this.c;
            int i3 = this.d;
            int i4 = this.a;
            int i5 = this.b;
            float f7 = (fArr[0] + fArr[2]) / 2.0f;
            float f8 = (fArr[1] + fArr[3]) / 2.0f;
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            c0svy.p = 1.0f;
            float f9 = ((i2 * f7) - (fWidth / 2.0f)) + i4;
            float f10 = ((i3 * f8) - (fHeight / 2.0f)) + i5;
            c0svy.l = new RectF(f9, f10, fWidth + f9, fHeight + f10);
            c0svy.n = new Matrix();
            c0svy.LJIJJLI(i2);
            c0svy.f2194m = new RectF(c0svy.l);
            c0svy.LJIILL();
            do {
                PointF[] pointFArr = c0svy.o;
                if (pointFArr[i] == null) {
                    pointFArr[i] = new PointF();
                }
                i++;
            } while (i < 4);
            RectF rectF2 = c0svy.f2194m;
            rectF2.centerX();
            rectF2.centerY();
            this.i.LJIIJ = (float[]) objectRef2.element;
        }
        Point p = this.f;
        float fCenterX = c0svy.f2194m.centerX();
        float fCenterY = c0svy.f2194m.centerY();
        float f11 = -c0svy.c.rotateAngle;
        Intrinsics.checkNotNullParameter(p, "p");
        double d = f11;
        float fSin = (float) Math.sin(Math.toRadians(d));
        float fCos = (float) Math.cos(Math.toRadians(d));
        float f12 = p.x - fCenterX;
        float f13 = p.y - fCenterY;
        p.set((int) (((f12 * fCos) + fCenterX) - (f13 * fSin)), (int) (fCenterY + (f13 * fCos) + (f12 * fSin)));
        RectF rectF3 = c0svy.f2194m;
        Point point = this.f;
        return rectF3.contains(point.x, point.y);
    }
}
