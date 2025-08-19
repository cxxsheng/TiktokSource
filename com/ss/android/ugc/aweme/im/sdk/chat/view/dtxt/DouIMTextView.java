package com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt;

import X.AbstractC2297081Eox;
import X.C0E4I;
import X.C0E4J;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C188I;
import X.C188J;
import X.C2297071Eow;
import X.C2297121Ep1;
import X.InterfaceC2294701El7;
import X.InterfaceC2294721El9;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import X.ViewOnTouchListenerC2294711El8;
import Y.ACListenerS40S0100000_2;
import Y.ARunnableS385S0100000_49;
import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.im.compatible.RipsChatRoomFullScreenFragmentCompanion;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestUseDefaultTextView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes46.dex */
public class DouIMTextView extends View {
    public TransmitHandler A;
    public ARunnableS385S0100000_49 B;
    public float C;
    public float D;
    public float E;
    public C2297071Eow F;
    public C2297121Ep1 G;
    public Paint H;
    public boolean a;
    public final TextPaint b;
    public final Paint c;
    public float d;
    public int e;
    public Typeface f;
    public float g;
    public Paint.FontMetrics h;
    public Paint.FontMetricsInt i;
    public int j;
    public CharSequence k;
    public List<AbstractC2297081Eox> l;

    /* renamed from: m, reason: collision with root package name */
    public List<C2297071Eow> f10665m;
    public float n;
    public final Selector o;
    public float p;
    public final float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10666t;
    public boolean u;
    public boolean v;
    public View.OnClickListener w;
    public View.OnLongClickListener x;
    public boolean y;
    public long z;

    public float getEmptySpaceLimit() {
        return this.s;
    }

    public float getLineHeight() {
        return this.n;
    }

    public int getMaxWidth() {
        return this.j;
    }

    public CharSequence getText() {
        return this.k;
    }

    public boolean isSelectDragging() {
        return this.o.LJIILJJIL;
    }

    public void selectCancel() {
        this.o.LJFF();
    }

    public final void LIZ() {
        this.b.setTextSize(this.d);
        this.b.setColor(this.e);
        this.b.setTypeface(this.f);
        this.c.setStrokeWidth(2.0f);
        this.s = this.b.measureText("W");
        this.h = this.b.getFontMetrics();
        this.i = this.b.getFontMetricsInt();
        Paint.FontMetrics fontMetrics = this.h;
        this.n = fontMetrics.bottom - fontMetrics.top;
    }

    public final void LIZLLL() {
        final Selector selector = this.o;
        CharSequence charSequence = this.k;
        List<C2297071Eow> list = this.f10665m;
        List<AbstractC2297081Eox> list2 = this.l;
        selector.getClass();
        if (!TextUtils.isEmpty(charSequence) && list != null && !((ArrayList) list).isEmpty() && list2 != null && !((ArrayList) list2).isEmpty()) {
            if (selector.LJIIJJI == null) {
                ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El8 = new ViewOnTouchListenerC2294711El8(selector.LJIJ, selector.LIZLLL);
                selector.LJIIJJI = viewOnTouchListenerC2294711El8;
                viewOnTouchListenerC2294711El8.k = selector.LJIJI;
                viewOnTouchListenerC2294711El8.setTouchable(true);
                selector.LJIIJJI.setOutsideTouchable(true);
                selector.LJIIJJI.setTouchInterceptor(new ATListenerS653S0100000_49(selector, 23));
                if (ImEnterChatFragmentExp.LIZ()) {
                    RipsChatRoomFullScreenFragmentCompanion.LIZ(selector.LJIIJJI);
                }
            }
            if (selector.LJIIL == null) {
                ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El82 = new ViewOnTouchListenerC2294711El8(selector.LJIJ, selector.LIZLLL);
                selector.LJIIL = viewOnTouchListenerC2294711El82;
                viewOnTouchListenerC2294711El82.k = selector.LJIJI;
                viewOnTouchListenerC2294711El82.setTouchable(true);
                selector.LJIIL.setOutsideTouchable(true);
                selector.LJIIL.setTouchInterceptor(new ATListenerS653S0100000_49(selector, 24));
                if (ImEnterChatFragmentExp.LIZ()) {
                    RipsChatRoomFullScreenFragmentCompanion.LIZ(selector.LJIIL);
                }
            }
            float f = selector.LJII / 2.0f;
            ShapeDrawable shapeDrawableLIZIZ = selector.LIZIZ(new float[]{f, f, 0.0f, 0.0f, f, f, f, f});
            ShapeDrawable shapeDrawableLIZIZ2 = selector.LIZIZ(new float[]{0.0f, 0.0f, f, f, f, f, f, f});
            ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El83 = selector.LJIIJJI;
            viewOnTouchListenerC2294711El83.h = shapeDrawableLIZIZ;
            viewOnTouchListenerC2294711El83.LJ();
            ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El84 = selector.LJIIL;
            viewOnTouchListenerC2294711El84.h = shapeDrawableLIZIZ2;
            viewOnTouchListenerC2294711El84.LJ();
            ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El85 = selector.LJIIJJI;
            int i = selector.LJIIIZ;
            viewOnTouchListenerC2294711El85.i.setPadding(i, 0, 0, i);
            viewOnTouchListenerC2294711El85.LJ();
            ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El86 = selector.LJIIL;
            int i2 = selector.LJIIIZ;
            viewOnTouchListenerC2294711El86.i.setPadding(0, 0, i2, i2);
            viewOnTouchListenerC2294711El86.LJ();
            selector.LJIIJJI.b = new InterfaceC2294721El9() { // from class: X.1Eoy
                @Override // X.InterfaceC2294721El9
                public final void LIZ() {
                    selector.LJIILJJIL = true;
                }

                @Override // X.InterfaceC2294721El9
                public final void LIZIZ() {
                    Selector selector2 = selector;
                    selector2.LJIILJJIL = false;
                    Selector.OnSelectListener onSelectListener = selector2.LIZIZ;
                    if (onSelectListener != null) {
                        onSelectListener.LIZIZ(selector2.LJIIJJI.a, selector2.LJIIL.a, selector2.LJIILIIL, selector2.LJIILL, selector2.LJIILLIIL);
                    }
                }

                @Override // X.InterfaceC2294721El9
                public final void LIZJ(float f2, float f3) {
                    AbstractC2297081Eox abstractC2297081EoxLIZ;
                    Selector selector2 = selector;
                    if (selector2.LJI && (abstractC2297081EoxLIZ = selector2.LIZ(f2 + selector2.LJIIJJI.getWidth(), f3)) != null) {
                        int i3 = abstractC2297081EoxLIZ.LIZJ;
                        Selector selector3 = selector;
                        if (i3 != selector3.LJIIJJI.a) {
                            selector3.LJ(i3, selector3.LJIIL.a);
                        }
                    }
                }
            };
            ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El87 = selector.LJIIL;
            viewOnTouchListenerC2294711El87.b = new InterfaceC2294721El9() { // from class: X.1Ep0
                @Override // X.InterfaceC2294721El9
                public final void LIZ() {
                    selector.LJIILJJIL = true;
                }

                @Override // X.InterfaceC2294721El9
                public final void LIZIZ() {
                    Selector selector2 = selector;
                    selector2.LJIILJJIL = false;
                    Selector.OnSelectListener onSelectListener = selector2.LIZIZ;
                    if (onSelectListener != null) {
                        onSelectListener.LIZIZ(selector2.LJIIJJI.a, selector2.LJIIL.a, selector2.LJIILIIL, selector2.LJIILL, selector2.LJIILLIIL);
                    }
                }

                @Override // X.InterfaceC2294721El9
                public final void LIZJ(float f2, float f3) {
                    AbstractC2297081Eox abstractC2297081EoxLIZ;
                    Selector selector2 = selector;
                    if (selector2.LJI && (abstractC2297081EoxLIZ = selector2.LIZ(f2, f3)) != null) {
                        int i3 = abstractC2297081EoxLIZ.LIZLLL;
                        Selector selector3 = selector;
                        if (i3 != selector3.LJIIL.a) {
                            selector3.LJ(selector3.LJIIJJI.a, i3);
                        }
                    }
                }
            };
            viewOnTouchListenerC2294711El87.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.1Ep3
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    selector.LJFF();
                }
            });
            selector.LJIILIIL = charSequence;
            selector.LIZJ = list;
            selector.LJFF = list2;
            if (!selector.LJI) {
                selector.LJI = true;
                Selector.OnSelectListener onSelectListener = selector.LIZIZ;
                if (onSelectListener != null) {
                    onSelectListener.LIZLLL();
                }
                selector.LJ(0, charSequence.length());
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.w = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.x = onLongClickListener;
    }

    public DouIMTextView(Context context) {
        this(context, null);
    }

    public void setConsiderWord(boolean z) {
        this.f10666t = z;
        requestLayout();
    }

    public void setLastCenter(boolean z) {
        this.v = z;
        requestLayout();
    }

    public void setLineSpacing(float f) {
        this.g = f;
        requestLayout();
    }

    public void setMaxWidth(float f) {
        setMaxWidth((int) f);
    }

    public void setMinWidth(int i) {
        this.p = i;
        requestLayout();
    }

    public void setPositionLimit(InterfaceC2294701El7 interfaceC2294701El7) {
        Selector selector = this.o;
        if (selector != null) {
            selector.LJIJI = interfaceC2294701El7;
        }
    }

    public void setSelectBackGroundColor(int i) {
        this.o.LJ.setColor(i);
    }

    public void setSelectEnable(Boolean bool) {
        this.y = bool.booleanValue();
    }

    public void setSelectListener(Selector.OnSelectListener onSelectListener) {
        this.o.LIZIZ = onSelectListener;
    }

    public void setSelectorHandColor(int i) {
        this.o.LJIIIIZZ = i;
    }

    public void setSelectorHandPadding(int i) {
        this.o.LJIIIZ = i;
    }

    public void setSelectorHandSize(float f) {
        this.o.LJII = f;
    }

    public void setEveryCenter(boolean z) {
        if (this.u != z) {
            this.u = z;
            requestLayout();
        }
    }

    public void setMaxWidth(int i) {
        this.j = i;
        requestLayout();
    }

    public boolean setText(CharSequence charSequence) {
        this.k = charSequence;
        requestLayout();
        this.a = false;
        return true;
    }

    public void setTextColor(int i) {
        this.e = i;
        LIZ();
        requestLayout();
    }

    public void setTextSizePx(float f) {
        this.d = f;
        LIZ();
        requestLayout();
    }

    public void setTypeface(Typeface typeface) {
        if (this.f != typeface) {
            this.f = typeface;
            LIZ();
            requestLayout();
        }
    }

    public void setContentAlpha(float f) {
        Selector selector = this.o;
        if (selector != null) {
            selector.LJIIJ = f;
            Paint paint = selector.LJ;
            if (paint != null) {
                paint.setAlpha((int) (f * 225.0f));
            }
        }
    }

    public void setTextSize(float f) {
        setTextSizePx(TypedValue.applyDimension(2, f, getContext().getResources().getDisplayMetrics()));
    }

    public static boolean LIZIZ(CharSequence charSequence) {
        C188I c188i = C188J.LIZ;
        String str = (String) charSequence;
        str.toString();
        c188i.getClass();
        if (!((Boolean) AbTestUseDefaultTextView.LIZ.getValue()).booleanValue()) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^\\u4e00-\\u9fa5a-zA-Z_0-9\\s\\p{P}\\p{S}]+").matcher(str).find()) {
                        if (!C188I.LIZ(str)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.dtx.ut.dou58", "canusedoute", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (TextUtils.isEmpty(this.k)) {
            return;
        }
        canvas.translate(getPaddingLeft(), getPaddingTop());
        Selector selector = this.o;
        if (selector != null) {
            canvas.drawPath(selector.LIZ, selector.LJ);
        }
        List<C2297071Eow> list = this.f10665m;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C2297071Eow c2297071Eow = (C2297071Eow) it.next();
                TextPaint textPaint = this.b;
                Paint paint = this.c;
                CharSequence charSequence = this.k;
                LinkedList<AbstractC2297081Eox> linkedList = c2297071Eow.LIZ;
                if (linkedList != null && !linkedList.isEmpty()) {
                    for (int i = 0; i < c2297071Eow.LIZ.size(); i++) {
                        c2297071Eow.LIZ.get(i).LIZ(canvas, textPaint, paint, charSequence);
                    }
                }
            }
        }
    }

    public final void LIZJ(float f) {
        List<C2297071Eow> list = this.f10665m;
        if (list != null && list.size() > 80 && !this.a) {
            StringBuilder sb = new StringBuilder();
            for (C2297071Eow c2297071Eow : this.f10665m) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c2297071Eow);
                sb2.append("\n");
                sb.append(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("lines is max! size: ");
            sb3.append(this.f10665m.size());
            sb3.append(" \n mText = ");
            sb3.append((Object) this.k);
            sb3.append(" \n");
            sb3.append(sb.toString());
            IMLog.i(StringBuilderCache.release(sb3));
            this.a = true;
        }
        this.E = Math.max(this.E, f);
        C2297071Eow c2297071Eow2 = this.F;
        c2297071Eow2.LJII = f;
        this.f10665m.add(c2297071Eow2);
        this.F = new C2297071Eow(this);
        this.D = this.D + this.n + this.g;
        this.C = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public DouIMTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new TextPaint(1);
        this.c = new Paint(1);
        this.d = 90.0f;
        this.e = ViewCompat.MEASURED_STATE_MASK;
        this.f = Typeface.DEFAULT;
        this.p = 90.0f;
        this.q = 90.0f;
        this.s = Float.MAX_VALUE;
        this.f10666t = true;
        this.u = false;
        this.v = false;
        this.y = true;
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = 0.0f;
        this.G = null;
        this.o = new Selector(context, this);
        Paint paint = new Paint();
        this.H = paint;
        paint.setStyle(Paint.Style.FILL);
        this.H.setColor(-65536);
        this.H.setStrokeWidth(2.0f);
        View.OnClickListener aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4645);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            aCListenerS40S0100000_2 = new C0E4J(this, aCListenerS40S0100000_2);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            aCListenerS40S0100000_2 = new OnClickListenerDelegate(this, aCListenerS40S0100000_2);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(aCListenerS40S0100000_2);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(C1254720ieB.LIZIZ ? new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx) : viewOnClickListenerC823720WCx);
        View.OnLongClickListener c0e4i = new View.OnLongClickListener() { // from class: X.051a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13267051a.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13267051a viewOnLongClickListenerC13267051a, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13267051a.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.dtx.DouIMTextView$2", "com_ss_android_ugc_aweme_im_sdk_chat_view_dtxt_DouIMTextView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                View.OnLongClickListener onLongClickListener = viewOnLongClickListenerC13267051a.a.x;
                if (onLongClickListener == null || !onLongClickListener.onLongClick(view)) {
                    DouIMTextView douIMTextView = viewOnLongClickListenerC13267051a.a;
                    if (douIMTextView.y) {
                        douIMTextView.LIZLLL();
                    }
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            c0e4i = new C0E4I(this, c0e4i);
        }
        super.setOnLongClickListener(c0e4i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x032d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r20, int r21) {
        /*
            Method dump skipped, instructions count: 1305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView.onMeasure(int, int):void");
    }
}
