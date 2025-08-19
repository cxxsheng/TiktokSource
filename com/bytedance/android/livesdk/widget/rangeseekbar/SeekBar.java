package com.bytedance.android.livesdk.widget.rangeseekbar;

import X.C0X2A;
import X.C2370341Hjp;
import Y.AUListenerS234S0100000_52;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar;
import com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.text.DecimalFormat;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class SeekBar {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public float LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public float LJJII;
    public float LJJIII;
    public boolean LJJIIJ;
    public final boolean LJJIIJZLJL;
    public Bitmap LJJIIZ;
    public Bitmap LJJIIZI;
    public Bitmap LJJIJ;
    public ValueAnimator LJJIJIIJI;
    public String LJJIJIIJIL;
    public boolean LJJIJIL;
    public final RangeSeekBar LJJIJLIJ;
    public String LJJIL;
    public DecimalFormat LJJJJ;
    public int LJJJJI;
    public int LJJJJIZL;
    public boolean LJJIJL = true;
    public final Path LJJIZ = new Path();
    public final Rect LJJJ = new Rect();
    public final Rect LJJJI = new Rect();
    public final Paint LJJJIL = new Paint(1);

    public final Context LIZJ() {
        return this.LJJIJLIJ.getContext();
    }

    public final float LJFF() {
        return this.LJIJI * this.LJIJJLI;
    }

    public final float LJI() {
        return this.LJIJ * this.LJIJJLI;
    }

    public final Resources LJ() {
        if (LIZJ() != null) {
            return LIZJ().getResources();
        }
        return null;
    }

    public final void LJII() {
        int i = this.LJI;
        if (i != 0) {
            this.LJI = i;
            this.LJJIJ = BitmapFactory.decodeResource(LJ(), i);
        }
        LJIIL(this.LJIILLIIL, this.LJIJ, this.LJIJI);
        int i2 = this.LJIIZILJ;
        int i3 = this.LJIJ;
        int i4 = this.LJIJI;
        if (i2 != 0 && LJ() != null) {
            this.LJIIZILJ = i2;
            this.LJJIIZI = C0X2A.LIZJ(i3, i4, LJ().getDrawable(i2, null));
        }
    }

    public final void LJIIIIZZ() {
        this.LJJJJI = this.LJIJ;
        this.LJJJJIZL = this.LJIJI;
        if (this.LIZLLL == -1) {
            this.LIZLLL = C0X2A.LJ(this.LJIIIIZZ, "8").height() + this.LJIILJJIL + this.LJIILL;
        }
        if (this.LJII <= 0) {
            this.LJII = this.LJIJ / 4;
        }
    }

    public final void LJIIIZ() {
        ValueAnimator valueAnimator = this.LJJIJIIJI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.LJJIII, 0.0f);
        this.LJJIJIIJI = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS234S0100000_52(this, 1));
        TimonTransmit.android_animation_Animator_addListener(this.LJJIJIIJI, new AnimatorListenerAdapter() { // from class: X.1Hjr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SeekBar seekBar = this.a;
                seekBar.LJJIII = 0.0f;
                RangeSeekBar rangeSeekBar = seekBar.LJJIJLIJ;
                if (rangeSeekBar != null) {
                    rangeSeekBar.invalidate();
                }
            }
        });
        this.LJJIJIIJI.start();
    }

    public final int LIZLLL() {
        int i;
        int iHeight = this.LIZLLL;
        if (iHeight > 0) {
            if (this.LJJIJ != null) {
                i = this.LJFF;
            } else {
                iHeight += this.LJII;
                i = this.LJFF;
            }
        } else if (this.LJJIJ != null) {
            iHeight = C0X2A.LJ(this.LJIIIIZZ, "8").height() + this.LJIILJJIL + this.LJIILL;
            i = this.LJFF;
        } else {
            iHeight = C0X2A.LJ(this.LJIIIIZZ, "8").height() + this.LJIILJJIL + this.LJIILL + this.LJFF;
            i = this.LJII;
        }
        return iHeight + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x0003, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(float r3) {
        /*
            r2 = this;
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc
        Lb:
            r3 = r1
        Lc:
            r2.LJJII = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar.LJIILIIL(float):void");
    }

    public final void LJIIJJI(boolean z) {
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                this.LJJIIJ = true;
                return;
            }
            this.LJJIIJ = false;
            return;
        }
        this.LJJIIJ = z;
    }

    public final void LIZIZ(Canvas canvas) {
        int iWidth;
        int iHeight;
        int i;
        if (!this.LJJIJL) {
            return;
        }
        canvas.save();
        canvas.translate(((int) (this.LJJIJLIJ.getProgressWidth() * this.LJJII)) + this.LJIL, 0.0f);
        Paint paint = this.LJJJIL;
        String str = this.LJJIJIIJIL;
        C2370341Hjp[] rangeSeekBarState = this.LJJIJLIJ.getRangeSeekBarState();
        if (TextUtils.isEmpty(str)) {
            if (this.LJJIIJZLJL) {
                DecimalFormat decimalFormat = this.LJJJJ;
                if (decimalFormat != null) {
                    str = decimalFormat.format(rangeSeekBarState[0].LIZIZ);
                } else {
                    str = rangeSeekBarState[0].LIZ;
                }
            } else {
                DecimalFormat decimalFormat2 = this.LJJJJ;
                if (decimalFormat2 != null) {
                    str = decimalFormat2.format(rangeSeekBarState[1].LIZIZ);
                } else {
                    str = rangeSeekBarState[1].LIZ;
                }
            }
        }
        String str2 = this.LJJIL;
        if (str2 != null) {
            str = String.format(str2, str);
        }
        if (this.LJJIIJ && !TextUtils.isEmpty(str)) {
            paint.setTextSize(this.LJIIIIZZ);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.LJIIJJI);
            paint.getTextBounds(str, 0, str.length(), this.LJJJ);
            int iWidth2 = this.LJJJ.width() + this.LJIIL + this.LJIILIIL;
            int i2 = this.LJ;
            if (i2 <= iWidth2) {
                i2 = iWidth2;
            }
            int iHeight2 = this.LJJJ.height() + this.LJIILJJIL + this.LJIILL;
            int i3 = this.LIZLLL;
            if (i3 <= iHeight2) {
                i3 = iHeight2;
            }
            Rect rect = this.LJJJI;
            int i4 = this.LJJJJI;
            int i5 = (int) ((i4 / 2.0f) - (i2 / 2.0f));
            rect.left = i5;
            rect.right = i5 + i2;
            int i6 = this.LIZIZ;
            if (i6 == 0) {
                rect.top = ((this.LJJIFFI - this.LJJJJIZL) - i3) - this.LJFF;
            } else {
                rect.top = this.LJJIFFI + ((this.LJJJJIZL - this.LJIJI) / 2) + this.LJFF;
            }
            int i7 = rect.top;
            int i8 = i7 + i3;
            rect.bottom = i8;
            if (this.LJJIJ == null && this.LIZJ) {
                int i9 = i4 / 2;
                int i10 = this.LJII;
                int i11 = i9 - i10;
                int i12 = i9 + i10;
                if (i6 == 0) {
                    i = i8 - i10;
                    rect.top = i7 - i10;
                    rect.bottom = i;
                    i7 = i8;
                } else {
                    i = i7 + i10;
                    rect.top = i;
                    rect.bottom = i8 + i10;
                }
                this.LJJIZ.reset();
                this.LJJIZ.moveTo(i9, i7);
                float f = i;
                this.LJJIZ.lineTo(i11, f);
                this.LJJIZ.lineTo(i12, f);
                this.LJJIZ.close();
                canvas.drawPath(this.LJJIZ, paint);
            }
            int iLIZIZ = C0X2A.LIZIZ(LIZJ(), 1.0f);
            int iWidth3 = (((this.LJJJI.width() / 2) - ((int) (this.LJJIJLIJ.getProgressWidth() * this.LJJII))) - this.LJJIJLIJ.getProgressLeft()) + iLIZIZ;
            int iWidth4 = (((this.LJJJI.width() / 2) - ((int) (this.LJJIJLIJ.getProgressWidth() * (1.0f - this.LJJII)))) - this.LJJIJLIJ.getProgressPaddingRight()) + iLIZIZ;
            if (iWidth3 > 0) {
                Rect rect2 = this.LJJJI;
                rect2.left += iWidth3;
                rect2.right += iWidth3;
            } else if (iWidth4 > 0) {
                Rect rect3 = this.LJJJI;
                rect3.left -= iWidth4;
                rect3.right -= iWidth4;
            }
            Bitmap bitmap = this.LJJIJ;
            if (bitmap != null) {
                Rect rect4 = this.LJJJI;
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.ran.Utils", "drabit", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk())) {
                    NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk());
                    new NinePatch(bitmap, bitmap.getNinePatchChunk(), null).draw(canvas, rect4);
                } else {
                    canvas.drawBitmap(bitmap, rect4.left, rect4.top, paint);
                }
            } else if (this.LIZJ) {
                if (this.LJIIJ > 0.0f) {
                    RectF rectF = new RectF(this.LJJJI);
                    float f2 = this.LJIIJ;
                    canvas.drawRoundRect(rectF, f2, f2, paint);
                } else {
                    canvas.drawRect(this.LJJJI, paint);
                }
            }
            int i13 = this.LJIIL;
            if (i13 > 0) {
                iWidth = this.LJJJI.left + i13;
            } else {
                int i14 = this.LJIILIIL;
                if (i14 > 0) {
                    iWidth = (this.LJJJI.right - i14) - this.LJJJ.width();
                } else {
                    iWidth = ((i2 - this.LJJJ.width()) / 2) + this.LJJJI.left;
                }
            }
            if (this.LJIILJJIL > 0) {
                iHeight = this.LJJJI.top + this.LJJJ.height() + this.LJIILJJIL;
            } else if (this.LJIILL > 0) {
                iHeight = (this.LJJJI.bottom - this.LJJJ.height()) - this.LJIILL;
            } else {
                iHeight = (this.LJJJI.bottom - ((i3 - this.LJJJ.height()) / 2)) + 1;
            }
            paint.setColor(this.LJIIIZ);
            canvas.drawText(str, iWidth, iHeight, paint);
        }
        if (this.LJJIJIL) {
            Bitmap bitmap2 = this.LJJIIZI;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, 0.0f, this.LJJIJLIJ.getProgressTop() + ((this.LJJIJLIJ.getProgressHeight() - this.LJJJJIZL) / 2.0f), (Paint) null);
            } else {
                int i15 = this.LJIJJ;
                if (i15 != 0) {
                    this.LJJJIL.setColor(i15);
                    float progressTop = this.LJJIJLIJ.getProgressTop() + ((this.LJJIJLIJ.getProgressHeight() - this.LJIJI) / 2.0f);
                    RectF rectF2 = new RectF(0.0f, progressTop, this.LJJJJI + 0.0f, this.LJJJJIZL + progressTop);
                    canvas.drawOval(rectF2, this.LJJJIL);
                    this.LJJJIL.setColor(-1);
                    rectF2.left += 1.0f;
                    rectF2.top += 1.0f;
                    rectF2.bottom -= 1.0f;
                    rectF2.right -= 1.0f;
                    canvas.drawOval(rectF2, this.LJJJIL);
                } else {
                    this.LJJJIL.setColor(-1);
                    float progressTop2 = this.LJJIJLIJ.getProgressTop() + ((this.LJJIJLIJ.getProgressHeight() - this.LJIJI) / 2.0f);
                    canvas.drawOval(new RectF(0.0f, progressTop2, this.LJJJJI + 0.0f, this.LJJJJIZL + progressTop2), this.LJJJIL);
                }
            }
        } else {
            Bitmap bitmap3 = this.LJJIIZ;
            if (bitmap3 != null) {
                canvas.drawBitmap(bitmap3, 0.0f, this.LJJIJLIJ.getProgressTop() + ((this.LJJIJLIJ.getProgressHeight() - this.LJIJI) / 2.0f), (Paint) null);
            } else {
                int i16 = this.LJIJJ;
                if (i16 != 0) {
                    this.LJJJIL.setColor(i16);
                    float progressTop3 = this.LJJIJLIJ.getProgressTop() + ((this.LJJIJLIJ.getProgressHeight() - this.LJIJI) / 2.0f);
                    RectF rectF3 = new RectF(0.0f, progressTop3, this.LJIJ + 0.0f, this.LJIJI + progressTop3);
                    canvas.drawOval(rectF3, this.LJJJIL);
                    this.LJJJIL.setColor(-1);
                    rectF3.left += 1.0f;
                    rectF3.top += 1.0f;
                    rectF3.bottom -= 1.0f;
                    rectF3.right -= 1.0f;
                    canvas.drawOval(rectF3, this.LJJJIL);
                } else {
                    this.LJJJIL.setColor(-1);
                    float progressTop4 = this.LJJIJLIJ.getProgressTop() + ((this.LJJIJLIJ.getProgressHeight() - this.LJIJI) / 2.0f);
                    canvas.drawOval(new RectF(0.0f, progressTop4, this.LJIJ + 0.0f, this.LJIJI + progressTop4), this.LJJJIL);
                }
            }
        }
        canvas.restore();
    }

    public final boolean LIZ(float f, float f2) {
        int progressWidth = (int) (this.LJJIJLIJ.getProgressWidth() * this.LJJII);
        if (f > this.LJIL + progressWidth && f < this.LJJ + progressWidth && f2 > this.LJJI && f2 < this.LJJIFFI) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(int i, int i2) {
        LJIIIIZZ();
        LJII();
        float f = i;
        this.LJIL = (int) (f - (LJI() / 2.0f));
        this.LJJ = (int) (f + (LJI() / 2.0f));
        int i3 = this.LJIJI / 2;
        this.LJJI = i2 - i3;
        this.LJJIFFI = i2 + i3;
    }

    public final void LJIIL(int i, int i2, int i3) {
        if (i != 0 && LJ() != null && i2 > 0 && i3 > 0) {
            this.LJIILLIIL = i;
            this.LJJIIZ = C0X2A.LIZJ(i2, i3, LJ().getDrawable(i, null));
        }
    }

    public SeekBar(RangeSeekBar rangeSeekBar, AttributeSet attributeSet, boolean z) {
        this.LJJIJLIJ = rangeSeekBar;
        this.LJJIIJZLJL = z;
        TypedArray typedArrayObtainStyledAttributes = LIZJ().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b49, R.attr.__res_0x7f040b4c, R.attr.__res_0x7f040b4e, R.attr.__res_0x7f040b50, R.attr.__res_0x7f040b51, R.attr.__res_0x7f040b52, R.attr.__res_0x7f040b55, R.attr.__res_0x7f040b56, R.attr.__res_0x7f040b57, R.attr.__res_0x7f040b58, R.attr.__res_0x7f040b59, R.attr.__res_0x7f040b5c, R.attr.__res_0x7f040b5e, R.attr.__res_0x7f040b5f, R.attr.__res_0x7f040b61, R.attr.__res_0x7f040b64, R.attr.__res_0x7f040b65, R.attr.__res_0x7f040b66, R.attr.__res_0x7f040b67, R.attr.__res_0x7f040b68, R.attr.__res_0x7f040b6b, R.attr.__res_0x7f040b6c, R.attr.__res_0x7f040b6e, R.attr.__res_0x7f040b6f, R.attr.__res_0x7f040b70, R.attr.__res_0x7f040b71, R.attr.__res_0x7f040b72, R.attr.__res_0x7f040b73, R.attr.__res_0x7f040b74, R.attr.__res_0x7f040b75, R.attr.__res_0x7f040b76, R.attr.__res_0x7f040b77, R.attr.__res_0x7f040b79, R.attr.__res_0x7f040b7a, R.attr.__res_0x7f040b7b, R.attr.__res_0x7f040b7c, R.attr.__res_0x7f040b7d, R.attr.__res_0x7f040b7e, R.attr.__res_0x7f040b7f, R.attr.__res_0x7f040b80, R.attr.__res_0x7f040b81, R.attr.__res_0x7f040b82, R.attr.__res_0x7f040b83, R.attr.__res_0x7f040b84, R.attr.__res_0x7f040b85, R.attr.__res_0x7f040b86, R.attr.__res_0x7f040b87, R.attr.__res_0x7f040b88, R.attr.__res_0x7f040b89, R.attr.__res_0x7f040b8a});
        if (typedArrayObtainStyledAttributes != null) {
            this.LJFF = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.LJI = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            this.LIZ = typedArrayObtainStyledAttributes.getInt(12, 1);
            this.LIZIZ = typedArrayObtainStyledAttributes.getInt(14, 0);
            this.LIZJ = typedArrayObtainStyledAttributes.getBoolean(4, true);
            this.LIZLLL = typedArrayObtainStyledAttributes.getLayoutDimension(5, -1);
            this.LJ = typedArrayObtainStyledAttributes.getLayoutDimension(16, -1);
            this.LJIIIIZZ = (int) typedArrayObtainStyledAttributes.getDimension(15, C0X2A.LIZIZ(LIZJ(), 14.0f));
            this.LJIIIZ = typedArrayObtainStyledAttributes.getColor(13, -1);
            this.LJIIJJI = typedArrayObtainStyledAttributes.getColor(2, -65536);
            this.LJIIL = (int) typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
            this.LJIILIIL = (int) typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
            this.LJIILJJIL = (int) typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
            this.LJIILL = (int) typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
            this.LJII = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.LJIILLIIL = typedArrayObtainStyledAttributes.getResourceId(36, 0);
            this.LJIIZILJ = typedArrayObtainStyledAttributes.getResourceId(38, 0);
            this.LJIJ = (int) typedArrayObtainStyledAttributes.getDimension(40, C0X2A.LIZIZ(LIZJ(), 26.0f));
            this.LJIJI = (int) typedArrayObtainStyledAttributes.getDimension(37, C0X2A.LIZIZ(LIZJ(), 26.0f));
            this.LJIJJLI = typedArrayObtainStyledAttributes.getFloat(39, 1.0f);
            this.LJIIJ = typedArrayObtainStyledAttributes.getDimension(11, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        LJII();
        LJIIIIZZ();
    }
}
