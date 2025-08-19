package com.ss.android.ugc.aweme.teen.edit.sticker.infosticker;

import X.C0S1H;
import X.C0SE6;
import X.C0SE8;
import X.C0SEB;
import X.C0SVZ;
import X.C0SW3;
import X.C0SW4;
import X.C0SW7;
import X.C0SW8;
import X.C0SWA;
import X.C0SWB;
import X.C0SX4;
import X.C0SYM;
import X.C0SYS;
import X.C0SYW;
import X.C0XNL;
import X.C410370FwG;
import X.C421590GYg;
import X.C706770RhA;
import X.C726600SVj;
import X.C726780SWb;
import X.C726800SWd;
import X.C728550SbC;
import X.C735770Smq;
import X.C735780Smr;
import X.HandlerC285110Azi;
import X.InterfaceC726630SVm;
import X.InterfaceC726810SWe;
import X.InterfaceC726820SWf;
import X.InterfaceC726970SWu;
import Y.ACListenerS54S0100000_17;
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
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VESize;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class InfoStickerEditView extends View {
    public static final /* synthetic */ int M = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public C0SW3 D;
    public boolean E;
    public final C0SWA F;
    public final PointF G;
    public InterfaceC726810SWe H;
    public C0SW8 I;

    /* renamed from: J, reason: collision with root package name */
    public PinHelper f12964J;
    public C726600SVj K;
    public final C0SW7 L;
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public Point f;
    public C0S1H g;
    public HandlerC285110Azi h;
    public C0SE6 i;
    public InterfaceC726820SWf j;
    public boolean k;
    public Function1<C0SVZ, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<C0SVZ, Unit> f12965m;
    public C0SX4 n;
    public int o;
    public final C726780SWb p;
    public int q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12966t;
    public float u;
    public float v;
    public float w;
    public float x;
    public InterfaceC726630SVm y;
    public boolean z;

    public void setStickerOnPlayListener(InterfaceC726970SWu interfaceC726970SWu) {
    }

    public C0SW3 getGestureListener() {
        return this.D;
    }

    public PinHelper getPinHelper() {
        return this.f12964J;
    }

    public int getVideoLength() {
        return this.i.LIZJ;
    }

    public final void LJFF() {
        this.h.postDelayed(new ARunnableS353S0100000_17(this, 13), 300L);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0SWA c0swa = this.F;
        c0swa.getClass();
        ((ArrayList) C0SW4.LJIIIIZZ).add(c0swa);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0SWA c0swa = this.F;
        c0swa.getClass();
        ((ArrayList) C0SW4.LJIIIIZZ).remove(c0swa);
    }

    public final void LIZ() {
        this.C = false;
        Iterator it = ((ArrayList) this.i.LIZ).iterator();
        while (it.hasNext()) {
            ((C0SVZ) it.next()).e = false;
        }
        invalidate();
    }

    public final boolean LIZLLL() {
        MutableLiveData<Boolean> mutableLiveData;
        C0SW8 c0sw8 = this.I;
        if (c0sw8 != null && (mutableLiveData = c0sw8.d) != null) {
            return mutableLiveData.getValue().booleanValue();
        }
        return false;
    }

    public final boolean LJ() {
        MutableLiveData<Boolean> mutableLiveData;
        C0SW8 c0sw8 = this.I;
        if ((c0sw8 == null || (mutableLiveData = c0sw8.c) == null || !mutableLiveData.getValue().booleanValue()) && !LIZLLL()) {
            return false;
        }
        return true;
    }

    public int getStickNumber() {
        Iterator it = ((ArrayList) this.i.LIZ).iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next().getClass();
            i++;
        }
        return i;
    }

    public final void LJII() {
        C726780SWb c726780SWb;
        C0SVZ c0svz;
        if (this.q != 1 && (c726780SWb = this.p) != null && (c0svz = c726780SWb.LIZ) != null) {
            if (c726780SWb.LIZIZ) {
                C0SE6 c0se6 = this.i;
                c0se6.getClass();
                c0svz.e = true;
                c0se6.LIZIZ = c0svz;
                invalidate();
                return;
            }
            C0SE6 c0se62 = this.i;
            if (!((ArrayList) c0se62.LIZ).contains(c0svz)) {
                return;
            }
            C0SEB.LIZ("infosep#restoreTimeOnTouchEnd", c0se62.LJ, new AObjectS308S0100000_17(c0svz, 44));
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

    public void setHavePinEdit(boolean z) {
        this.A = z;
    }

    public void setHaveTimeEdit(boolean z) {
        this.z = z;
    }

    public void setITimeEditListener(C0SX4 c0sx4) {
        this.n = c0sx4;
    }

    public void setOnInfoStickerPinEditClick(Function1<C0SVZ, Unit> function1) {
        this.f12965m = function1;
    }

    public void setOnInfoStickerTimeEdit(Function1<C0SVZ, Unit> function1) {
        this.l = function1;
    }

    public void setPinHelper(PinHelper pinHelper) {
        this.f12964J = pinHelper;
    }

    public void setStickerOnMoveListener(InterfaceC726630SVm interfaceC726630SVm) {
        this.y = interfaceC726630SVm;
    }

    public void setStickerDataChangeListener(C0SE8 c0se8) {
        this.i.LJFF = c0se8;
    }

    public final void LJIIIIZZ(C0SVZ c0svz) {
        try {
            C0SEB.LIZ("", this.g, new AObjectS189S0200000_17(this, c0svz, 21));
        } catch (VEException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.inf3.inf80", "res7pinstiposimp", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
            C728550SbC.LIZ().LIZ(new RuntimeException("restorePinStickerPositionImpl", e));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.inf3.inf80", "com_ss_android_ugc_aweme_teen_edit_sticker_infosticker_InfoStickerEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setupStickerColor2White(StickerItemModel stickerItemModel) throws JSONException {
        ArrayList arrayList = new ArrayList();
        Float fValueOf = Float.valueOf(1.0f);
        Collections.addAll(arrayList, fValueOf, fValueOf, fValueOf, fValueOf);
        try {
            JSONObject jSONObject = new JSONObject(stickerItemModel.extra);
            jSONObject.put("textColor", new JSONArray((Collection) arrayList));
            C0SEB.LIZ("", this.g, new AObjectS189S0200000_17(stickerItemModel, jSONObject, 18));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.inf3.inf80", "set3sticol8whi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        C0SE6 c0se6 = this.i;
        if (c0se6 == null) {
            return;
        }
        Iterator it = ((ArrayList) c0se6.LIZ).iterator();
        while (it.hasNext()) {
            C0SVZ c0svz = (C0SVZ) it.next();
            c0svz.getClass();
            if (c0svz.f2195m != null) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                int iLJIILIIL = C706770RhA.LJIILIIL(appContextManager.getApplicationContext());
                int i = C0SVZ.q.getInt("key_adapt_plan", 0);
                if (i != 1 && i != 6 && i != 3 && i != 4) {
                    iLJIILIIL = 0;
                }
                RectF rectF = c0svz.f2195m;
                float f = iLJIILIIL;
                rectF.top += f;
                rectF.bottom += f;
                if (c0svz.e) {
                    canvas.save();
                    canvas.rotate(c0svz.c.rotateAngle, c0svz.f2195m.centerX(), c0svz.f2195m.centerY());
                    canvas.drawRect(c0svz.f2195m, c0svz.f);
                    if (c0svz.j && !TextUtils.isEmpty(c0svz.i)) {
                        String string = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f11881b);
                        c0svz.g.setTextSize(UIUtils.sp2px(10.0f));
                        TextPaint textPaint = c0svz.g;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append(c0svz.i);
                        textPaint.getTextBounds(StringBuilderCache.release(sb), 0, string.length() + c0svz.i.length(), c0svz.h);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(string);
                        sb2.append(c0svz.i);
                        canvas.drawText(StringBuilderCache.release(sb2), c0svz.f2195m.right - c0svz.h.width(), c0svz.f2195m.bottom + c0svz.h.height() + UIUtils.dip2Px(2.0f), c0svz.g);
                    }
                    canvas.restore();
                    System.currentTimeMillis();
                }
                float fWidth = c0svz.l.width() / 2.0f;
                float fHeight = c0svz.l.height() / 2.0f;
                float fCenterX = c0svz.l.centerX();
                float fCenterY = c0svz.l.centerY();
                float f2 = fCenterX - fWidth;
                float f3 = fCenterY - fHeight;
                c0svz.o[0].set(f2, f3);
                float f4 = fCenterX + fWidth;
                c0svz.o[1].set(f4, f3);
                float f5 = fCenterY + fHeight;
                c0svz.o[2].set(f4, f5);
                c0svz.o[3].set(f2, f5);
                RectF rectF2 = c0svz.f2195m;
                rectF2.top -= f;
                rectF2.bottom -= f;
            }
        }
    }

    public void setShowHelpBox(boolean z) {
        HandlerC285110Azi handlerC285110Azi;
        HandlerC285110Azi handlerC285110Azi2;
        C0SVZ c0svz;
        this.C = z;
        C726780SWb c726780SWb = this.p;
        if (c726780SWb != null && (c0svz = c726780SWb.LIZ) != null) {
            c0svz.getClass();
            c0svz.e = z;
        }
        C0SW7 c0sw7 = this.L;
        if (c0sw7 != null && (handlerC285110Azi2 = this.h) != null) {
            QmiHandler.removeCallbacks2(handlerC285110Azi2, c0sw7);
        }
        if (z && (handlerC285110Azi = this.h) != null) {
            handlerC285110Azi.postDelayed(this.L, PageSessionHandleDelay.DEFAULT);
        }
        if (z) {
            C0SX4 c0sx4 = this.n;
            if (c0sx4 != null && !((C0SWB) c0sx4).LJ() && !((C0SWB) this.n).LIZLLL()) {
                new Object() { // from class: X.0SWp
                };
                C0SVZ c0svz2 = this.p.LIZ;
                StickerItemModel stickerItemModel = c0svz2.c;
                final C0SWA c0swa = this.F;
                final RectF helpBoxRect = c0svz2.f2195m;
                PointF pointF = this.G;
                final int i = (int) pointF.x;
                final int i2 = (int) pointF.y;
                final float f = stickerItemModel.rotateAngle;
                c0swa.getClass();
                Intrinsics.checkNotNullParameter(helpBoxRect, "helpBoxRect");
                EditInfoStickerConfigure editInfoStickerConfigure = c0swa.LJIIIZ;
                if (editInfoStickerConfigure == null || editInfoStickerConfigure.LJIIIZ) {
                    Iterator it = ((ArrayList) C0SW4.LJIIIIZZ).iterator();
                    while (it.hasNext()) {
                        ((C0SW4) it.next()).LIZIZ(true);
                    }
                    if (c0swa.LJ == null) {
                        C735770Smq c735770Smq = new C735770Smq(C421590GYg.LIZ(c0swa.LJFF));
                        c0swa.LJ = c735770Smq;
                        Intrinsics.checkNotNull(c735770Smq);
                        C0SYS c0sys = c735770Smq.e;
                        c0sys.LJI = true;
                        c0sys.LIZLLL = 200L;
                        c0sys.LJFF = -1L;
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0swa.LJFF.getResources(), R.color.__res_0x7f061b19);
                        C735780Smr c735780Smr = c735770Smq.c;
                        c735780Smr.d = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                        FixBubbleLayout fixBubbleLayoutLIZJ = c735780Smr.a.LIZIZ().LIZJ();
                        if (fixBubbleLayoutLIZJ != null) {
                            fixBubbleLayoutLIZJ.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                        }
                        C735780Smr c735780Smr2 = c735770Smq.c;
                        c735780Smr2.b = false;
                        FixBubbleLayout fixBubbleLayoutLIZJ2 = c735780Smr2.a.LIZIZ().LIZJ();
                        if (fixBubbleLayoutLIZJ2 != null) {
                            fixBubbleLayoutLIZJ2.setNeedPath(false);
                        }
                        c735770Smq.c.c = false;
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        LinearLayout linearLayout = new LinearLayout(c0swa.LJFF);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                        linearLayout.setOrientation(1);
                        linearLayout.setMinimumWidth((int) UIUtils.dip2Px(c0swa.LJFF, 104.0f));
                        linearLayout.setGravity(16);
                        if (c0swa.LIZJ) {
                            LinearLayout linearLayoutLIZ = c0swa.LIZ(R.drawable.__res_0x7f085d36, R.string.__res_0x7f118810);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ, new ACListenerS54S0100000_17(c0swa, 81));
                            LinearLayout linearLayoutLIZ2 = c0swa.LIZ(R.drawable.__res_0x7f085d43, R.string.__res_0x7f118811);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ2, new ACListenerS54S0100000_17(c0swa, 82));
                            linearLayout.addView(linearLayoutLIZ);
                            linearLayout.addView(linearLayoutLIZ2);
                        } else if (c0swa.LIZLLL) {
                            LinearLayout linearLayoutLIZ3 = c0swa.LIZ(R.drawable.__res_0x7f085d36, R.string.__res_0x7f118813);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ3, new ACListenerS54S0100000_17(c0swa, 83));
                            linearLayout.addView(linearLayoutLIZ3);
                        } else {
                            EditInfoStickerConfigure editInfoStickerConfigure2 = c0swa.LJIIIZ;
                            Intrinsics.checkNotNull(editInfoStickerConfigure2);
                            if (!editInfoStickerConfigure2.LIZIZ.invoke().booleanValue()) {
                                String[] strArr = C0SWA.LJIIJ;
                                EditInfoStickerConfigure editInfoStickerConfigure3 = c0swa.LJIIIZ;
                                Intrinsics.checkNotNull(editInfoStickerConfigure3);
                                editInfoStickerConfigure3.getClass();
                                if (!ArraysKt___ArraysKt.contains(strArr, "")) {
                                    LinearLayout linearLayoutLIZ4 = c0swa.LIZ(R.drawable.__res_0x7f085d37, R.string.__res_0x7f118815);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ4, new ACListenerS54S0100000_17(c0swa, 84));
                                    linearLayout.addView(linearLayoutLIZ4);
                                }
                            }
                            EditInfoStickerConfigure editInfoStickerConfigure4 = c0swa.LJIIIZ;
                            if (editInfoStickerConfigure4 == null || editInfoStickerConfigure4.LJIIIZ) {
                                LinearLayout linearLayoutLIZ5 = c0swa.LIZ(R.drawable.__res_0x7f085d38, R.string.__res_0x7f118814);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ5, new ACListenerS54S0100000_17(c0swa, 85));
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(c0swa.LJFF, 0.5f));
                                View view = new View(c0swa.LJFF);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0swa.LJFF.getResources(), R.color.__res_0x7f061b21));
                                view.setAlpha(0.2f);
                                linearLayout.addView(view);
                                linearLayout.addView(linearLayoutLIZ5);
                            }
                        }
                        c735770Smq.d.LIZ(linearLayout);
                        c735770Smq.e.LIZIZ = new C0SYM(c0swa.LJFF, c735770Smq);
                        FixBubbleLayout.z = (int) UIUtils.dip2Px(c0swa.LJFF, 15.0f);
                    }
                    C735770Smq c735770Smq2 = c0swa.LJ;
                    Intrinsics.checkNotNull(c735770Smq2);
                    new Object() { // from class: X.0SX3
                    };
                    C0SYW c0syw = c735770Smq2.d;
                    c0syw.getClass();
                    c0syw.getClass();
                    c735770Smq2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0SWx
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                        }
                    });
                    c0swa.LJII.postDelayed(new Runnable() { // from class: X.0Smn
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:19:0x00c5  */
                        /* JADX WARN: Removed duplicated region for block: B:36:0x013d  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 1095
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC735740Smn.run():void");
                        }
                    }, 200L);
                }
            }
        } else {
            this.F.LIZIZ(true);
        }
        invalidate();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0SW7] */
    public InfoStickerEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = true;
        this.p = new C726780SWb();
        this.z = true;
        this.A = true;
        this.E = false;
        this.F = new C0SWA(this, new C726800SWd(this));
        this.G = new PointF();
        this.L = new Runnable() { // from class: X.0SW7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0SVZ c0svz;
                C0SVZ c0svz2;
                InfoStickerEditView infoStickerEditView = this.a;
                C0SE6 c0se6 = infoStickerEditView.i;
                if (c0se6 == null) {
                    return;
                }
                C726780SWb c726780SWb = infoStickerEditView.p;
                if (c726780SWb != null && (c0svz2 = c726780SWb.LIZ) != null && c0svz2.e) {
                    infoStickerEditView.C = false;
                    c0svz2.e = false;
                    c0se6.LIZ();
                    this.a.F.LIZIZ(false);
                    this.a.invalidate();
                }
                C726780SWb c726780SWb2 = this.a.p;
                if (c726780SWb2 != null && (c0svz = c726780SWb2.LIZ) != null) {
                    c0svz.getClass();
                }
            }
        };
    }

    public final void LJI(float f, float f2) {
        C0SVZ c0svz;
        if (C410370FwG.LIZ(this.i.LIZ)) {
            return;
        }
        int curPosition = this.g.getCurPosition();
        Iterator it = ((ArrayList) this.i.LIZ).iterator();
        while (it.hasNext()) {
            C0SVZ c0svz2 = (C0SVZ) it.next();
            StickerItemModel stickerItemModel = c0svz2.c;
            if (stickerItemModel.isEnableInteraction && !stickerItemModel.isSubtitleRule() && this.o != 2 && (12 != c0svz2.c.type || !LIZLLL())) {
                C0SE6 c0se6 = this.i;
                c0se6.getClass();
                StickerItemModel stickerItemModel2 = c0svz2.c;
                if ((curPosition >= stickerItemModel2.startTime && curPosition <= stickerItemModel2.endTime) || c0svz2.equals(c0se6.LIZIZ)) {
                    if (!this.i.LIZIZ(c0svz2) && LIZIZ(c0svz2, f, f2)) {
                        C0SVZ c0svz3 = this.p.LIZ;
                        if (c0svz3 != null) {
                            this.i.getClass();
                            if (c0svz2.c.layerWeight - c0svz3.c.layerWeight > 0) {
                            }
                        }
                        C726780SWb c726780SWb = this.p;
                        c726780SWb.LIZ = c0svz2;
                        c726780SWb.LIZIZ = c0svz2.e;
                    }
                }
            }
        }
        this.i.LJFF(this.p.LIZ);
        C726780SWb c726780SWb2 = this.p;
        if (c726780SWb2 != null && (c0svz = c726780SWb2.LIZ) != null) {
            StickerItemModel stickerItemModel3 = c0svz.c;
            this.K = new C726600SVj(stickerItemModel3.rotateAngle, stickerItemModel3.scale, stickerItemModel3.currentOffsetX, stickerItemModel3.currentOffsetY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ(C0SVZ c0svz, float f, float f2) {
        int i = 0;
        if (c0svz.f2195m == null) {
            return false;
        }
        if (this.f == null) {
            this.f = new Point(0, 0);
        }
        this.f.set((int) f, (int) f2);
        if (c0svz.c.isLyric() && !this.E) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C0SEB.LIZ("InfoStickerEditView#detectInItemContent", this.g, new AObjectS189S0200000_17(objectRef, c0svz, 19));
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
            C0SEB.LIZ("", this.g, new AObjectS189S0200000_17(objectRef2, c0svz, 20));
            int i2 = this.c;
            int i3 = this.d;
            int i4 = this.a;
            int i5 = this.b;
            float f7 = (fArr[0] + fArr[2]) / 2.0f;
            float f8 = (fArr[1] + fArr[3]) / 2.0f;
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            c0svz.p = 1.0f;
            float f9 = ((i2 * f7) - (fWidth / 2.0f)) + i4;
            float f10 = ((i3 * f8) - (fHeight / 2.0f)) + i5;
            c0svz.l = new RectF(f9, f10, fWidth + f9, fHeight + f10);
            c0svz.n = new Matrix();
            c0svz.LJIIZILJ(i2);
            c0svz.f2195m = new RectF(c0svz.l);
            c0svz.LJIIJJI();
            do {
                PointF[] pointFArr = c0svz.o;
                if (pointFArr[i] == null) {
                    pointFArr[i] = new PointF();
                }
                i++;
            } while (i < 4);
            RectF rectF2 = c0svz.f2195m;
            rectF2.centerX();
            rectF2.centerY();
            this.i.LJIIJ = (float[]) objectRef2.element;
        }
        Point p = this.f;
        float fCenterX = c0svz.f2195m.centerX();
        float fCenterY = c0svz.f2195m.centerY();
        float f11 = -c0svz.c.rotateAngle;
        Intrinsics.checkNotNullParameter(p, "p");
        double d = f11;
        float fSin = (float) Math.sin(Math.toRadians(d));
        float fCos = (float) Math.cos(Math.toRadians(d));
        float f12 = p.x - fCenterX;
        float f13 = p.y - fCenterY;
        p.set((int) (((f12 * fCos) + fCenterX) - (f13 * fSin)), (int) (fCenterY + (f13 * fCos) + (f12 * fSin)));
        RectF rectF3 = c0svz.f2195m;
        Point point = this.f;
        return rectF3.contains(point.x, point.y);
    }
}
