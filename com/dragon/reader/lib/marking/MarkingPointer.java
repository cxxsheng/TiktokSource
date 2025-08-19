package com.dragon.reader.lib.marking;

import X.C2215661Bgv;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.util.ReaderUtils;

/* loaded from: classes43.dex */
public class MarkingPointer {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public AbsMarkingLine LIZLLL;
    public int LJ;
    public C2215661Bgv LJFF;
    public AbsMarkingLine LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkingPointer{x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", paraIndex=");
        sb.append(this.LJI.getParentParagraph().getIndex());
        sb.append(", offsetInPara=");
        sb.append(this.LJ);
        sb.append(", coordinate=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MarkingPointer(ReaderClient readerClient, AbsMarkingLine absMarkingLine, int i, boolean z) {
        int startOffsetInParagraph;
        RectF charRectByCharIndex;
        this(readerClient.getContext(), absMarkingLine, i, 0.0f, 0.0f, 0.0f);
        if (z) {
            startOffsetInParagraph = i - absMarkingLine.getStartOffsetInParagraph();
            charRectByCharIndex = absMarkingLine.getCharRectByCharIndex(startOffsetInParagraph);
            this.LIZ = charRectByCharIndex.left;
        } else {
            startOffsetInParagraph = (i - absMarkingLine.getStartOffsetInParagraph()) - 1;
            charRectByCharIndex = absMarkingLine.getCharRectByCharIndex(startOffsetInParagraph);
            this.LIZ = charRectByCharIndex.right;
        }
        if (absMarkingLine.isFloatElement(startOffsetInParagraph)) {
            this.LIZIZ = charRectByCharIndex.top;
            this.LIZJ = charRectByCharIndex.height();
        } else {
            this.LIZIZ = absMarkingLine.getRenderRectF().top;
            this.LIZJ = absMarkingLine.getMarkingHeight(readerClient);
        }
    }

    public final void LIZ(IDragonPage iDragonPage, Canvas canvas, Paint paint, boolean z) {
        float f;
        if (iDragonPage != null && iDragonPage.getLineList().contains(this.LIZLLL)) {
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FA6725"));
            float f2 = this.LIZIZ;
            if (z) {
                f = f2 - this.LJIIIIZZ;
            } else {
                f = f2 + this.LIZJ + this.LJIIIIZZ;
            }
            canvas.drawCircle(this.LIZ, f, this.LJIIIIZZ, paint);
            paint.setStrokeWidth(this.LJII);
            paint.setStyle(Paint.Style.FILL);
            float f3 = this.LIZ;
            float f4 = this.LIZIZ;
            canvas.drawLine(f3, f4, f3, f4 + this.LIZJ, paint);
        }
    }

    public final void LIZIZ(IDragonPage iDragonPage, Canvas canvas, Paint paint, boolean z, int i) {
        float f;
        if (iDragonPage != null && iDragonPage.getLineList().contains(this.LIZLLL)) {
            float f2 = this.LIZIZ + i;
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FA6725"));
            if (z) {
                f = f2 - this.LJIIIIZZ;
            } else {
                f = this.LIZJ + f2 + this.LJIIIIZZ;
            }
            canvas.drawCircle(this.LIZ, f, this.LJIIIIZZ, paint);
            paint.setStrokeWidth(this.LJII);
            paint.setStyle(Paint.Style.FILL);
            float f3 = this.LIZ;
            canvas.drawLine(f3, f2, f3, f2 + this.LIZJ, paint);
        }
    }

    public MarkingPointer(Context context, AbsMarkingLine absMarkingLine, int i, float f, float f2, float f3) {
        this.LJI = absMarkingLine;
        this.LIZLLL = absMarkingLine;
        this.LJ = i;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LJFF = null;
        this.LJII = ReaderUtils.dp2px(context, 1);
        this.LJIIIIZZ = 11;
    }
}
