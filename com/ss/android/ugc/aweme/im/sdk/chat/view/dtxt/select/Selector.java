package com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select;

import X.AbstractC2297081Eox;
import X.C2297071Eow;
import X.InterfaceC2294701El7;
import X.ViewOnTouchListenerC2294711El8;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ranges.IntRange;

/* loaded from: classes46.dex */
public final class Selector {
    public OnSelectListener LIZIZ;
    public List<C2297071Eow> LIZJ;
    public final DouIMTextView LIZLLL;
    public final Paint LJ;
    public List<AbstractC2297081Eox> LJFF;
    public boolean LJI;
    public ViewOnTouchListenerC2294711El8 LJIIJJI;
    public ViewOnTouchListenerC2294711El8 LJIIL;
    public CharSequence LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIIZILJ;
    public final Context LJIJ;
    public InterfaceC2294701El7 LJIJI;
    public float LJII = 60.0f;
    public int LJIIIIZZ = ViewCompat.MEASURED_STATE_MASK;
    public int LJIIIZ = 30;
    public float LJIIJ = 1.0f;
    public int LJIILL = UserPublishActiveness.INVALID_VALUE;
    public int LJIILLIIL = Integer.MIN_VALUE;
    public final Path LIZ = new Path();

    public interface OnSelectListener {
        void LIZ(CharSequence charSequence);

        void LIZIZ(int i, int i2, CharSequence charSequence, int i3, int i4);

        void LIZJ(int i, int i2, CharSequence charSequence);

        void LIZLLL();

        void onSelectCancel();
    }

    public final void LJFF() {
        if (!this.LJI) {
            return;
        }
        this.LJI = false;
        this.LJIIZILJ = true;
        this.LJIILJJIL = false;
        OnSelectListener onSelectListener = this.LIZIZ;
        if (onSelectListener != null) {
            onSelectListener.onSelectCancel();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.LJIIJJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.LJIIL);
        this.LIZ.reset();
        this.LIZLLL.invalidate();
    }

    public final ShapeDrawable LIZIZ(float[] fArr) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        int i = (int) this.LJII;
        shapeDrawable.setBounds(new Rect(0, 0, i, i));
        shapeDrawable.getPaint().setColor(this.LJIIIIZZ);
        shapeDrawable.setIntrinsicWidth((int) this.LJII);
        shapeDrawable.setIntrinsicHeight((int) this.LJII);
        return shapeDrawable;
    }

    public Selector(Context context, DouIMTextView douIMTextView) {
        this.LIZLLL = douIMTextView;
        this.LJIJ = context;
        Paint paint = new Paint(1);
        this.LJ = paint;
        paint.setColor(-7829368);
        paint.setAlpha((int) (this.LJIIJ * 225.0f));
    }

    public final AbstractC2297081Eox LIZ(float f, float f2) {
        LinkedList<AbstractC2297081Eox> linkedList;
        float f3 = f + 0.0f;
        float f4 = f2 + 0.0f;
        List<C2297071Eow> list = this.LIZJ;
        AbstractC2297081Eox abstractC2297081Eox = null;
        if (list != null && !list.isEmpty()) {
            C2297071Eow c2297071Eow = this.LIZJ.get(0);
            C2297071Eow c2297071Eow2 = this.LIZJ.get(r1.size() - 1);
            if (f4 < c2297071Eow.LIZLLL.top) {
                f4 = this.LIZJ.get(0).LJI;
            } else if (f4 > c2297071Eow2.LIZLLL.bottom) {
                f4 = this.LIZJ.get(r1.size() - 1).LJI;
            }
            C2297071Eow c2297071Eow3 = null;
            for (C2297071Eow c2297071Eow4 : this.LIZJ) {
                RectF rectF = c2297071Eow4.LIZLLL;
                if (rectF.top < f4 && rectF.bottom > f4) {
                    c2297071Eow3 = c2297071Eow4;
                }
            }
            if (c2297071Eow3 != null && (linkedList = c2297071Eow3.LIZ) != null && !linkedList.isEmpty()) {
                AbstractC2297081Eox abstractC2297081Eox2 = linkedList.get(0);
                AbstractC2297081Eox abstractC2297081Eox3 = linkedList.get(linkedList.size() - 1);
                if (f3 < abstractC2297081Eox2.LJI.left) {
                    return abstractC2297081Eox2;
                }
                if (f3 > abstractC2297081Eox3.LJI.right) {
                    return abstractC2297081Eox3;
                }
                Iterator<AbstractC2297081Eox> it = linkedList.iterator();
                while (it.hasNext()) {
                    AbstractC2297081Eox next = it.next();
                    if (next.LJI.contains(f3, f4)) {
                        abstractC2297081Eox = next;
                    }
                }
            }
        }
        return abstractC2297081Eox;
    }

    public final void LIZJ(int i, int i2) {
        int i3 = i2 - 1;
        if (!TextUtils.isEmpty(this.LJIILIIL) && i <= i3 && i >= 0 && i3 < this.LJIILIIL.length()) {
            Path.Direction direction = Path.Direction.CW;
            this.LIZ.reset();
            C2297071Eow c2297071Eow = null;
            int i4 = -1;
            int i5 = -1;
            C2297071Eow c2297071Eow2 = null;
            AbstractC2297081Eox abstractC2297081Eox = null;
            AbstractC2297081Eox abstractC2297081Eox2 = null;
            for (int i6 = 0; i6 < this.LIZJ.size(); i6++) {
                C2297071Eow c2297071Eow3 = this.LIZJ.get(i6);
                IntRange intRange = c2297071Eow3.LJFF;
                if (intRange != null) {
                    if (intRange.contains(i)) {
                        abstractC2297081Eox2 = this.LJFF.get(i);
                        i4 = i6;
                        c2297071Eow = c2297071Eow3;
                    }
                    if (intRange.contains(i3)) {
                        abstractC2297081Eox = this.LJFF.get(i3);
                        i5 = i6;
                        c2297071Eow2 = c2297071Eow3;
                    }
                }
            }
            if (c2297071Eow != null && c2297071Eow2 != null && abstractC2297081Eox2 != null && abstractC2297081Eox != null) {
                RectF rectF = c2297071Eow.LJ;
                RectF rectF2 = c2297071Eow2.LJ;
                RectF rectF3 = abstractC2297081Eox2.LJII;
                RectF rectF4 = abstractC2297081Eox.LJII;
                if (i4 == i5) {
                    this.LIZ.addRect(rectF3.left, rectF.top, rectF4.right, rectF.bottom, direction);
                } else {
                    this.LIZ.addRect(rectF3.left, rectF.top, rectF.right, rectF.bottom, direction);
                    if (i5 - i4 > 1) {
                        this.LIZ.addRect(rectF.left, rectF.bottom, rectF.right, rectF2.top, direction);
                    }
                    this.LIZ.addRect(rectF2.left, rectF2.top, rectF4.right, rectF2.bottom, direction);
                }
                this.LIZLLL.invalidate();
            }
        }
    }

    public final void LJ(int i, int i2) {
        int i3 = i2 - 1;
        if (i <= i3 && i >= 0 && i3 < this.LJIILIIL.length()) {
            LIZJ(i, i2);
            AbstractC2297081Eox abstractC2297081Eox = this.LJFF.get(i);
            AbstractC2297081Eox abstractC2297081Eox2 = this.LJFF.get(i3);
            RectF rectF = abstractC2297081Eox.LJI;
            RectF rectF2 = abstractC2297081Eox2.LJI;
            this.LJIIJJI.a = abstractC2297081Eox.LIZJ;
            float width = rectF.left - r1.getWidth();
            float f = (rectF.bottom + rectF.top) / 2.0f;
            this.LJIILL = (int) f;
            if (this.LJIIJJI.isShowing()) {
                ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El8 = this.LJIIJJI;
                viewOnTouchListenerC2294711El8.d = width;
                viewOnTouchListenerC2294711El8.e = f;
                viewOnTouchListenerC2294711El8.LIZ();
            } else {
                this.LJIIJJI.LIZLLL(width, f);
            }
            ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El82 = this.LJIIL;
            viewOnTouchListenerC2294711El82.a = abstractC2297081Eox2.LIZLLL;
            float f2 = rectF2.right;
            float f3 = (rectF2.bottom + rectF2.top) / 2.0f;
            this.LJIILLIIL = (int) f3;
            if (viewOnTouchListenerC2294711El82.isShowing()) {
                ViewOnTouchListenerC2294711El8 viewOnTouchListenerC2294711El83 = this.LJIIL;
                viewOnTouchListenerC2294711El83.d = f2;
                viewOnTouchListenerC2294711El83.e = f3;
                viewOnTouchListenerC2294711El83.LIZ();
            } else {
                this.LJIIL.LIZLLL(f2, f3);
            }
            OnSelectListener onSelectListener = this.LIZIZ;
            if (onSelectListener != null) {
                onSelectListener.LIZJ(i, i2, this.LJIILIIL);
                if (i == 0 && i2 == this.LJIILIIL.length()) {
                    this.LIZIZ.LIZ(this.LJIILIIL);
                }
            }
        }
    }

    public static boolean LIZLLL(int i, int i2, View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int width = view.getWidth() + i3;
        int height = view.getHeight() + i4;
        if (i < i3 || i > width || i2 < i4 || i2 > height) {
            return false;
        }
        return true;
    }
}
