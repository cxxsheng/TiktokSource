package com.dragon.reader.lib.parserlevel.model.line;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsKeywordAdLine extends AbsParagraphBindLine {
    public final RectF q = new RectF();

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsBusinessLine, com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public final RectF computerRenderRectF() {
        return getRectF();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeywordAdLine(");
        sb.append(getRectF());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsBusinessLine, com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final float getMarkingHeight(ReaderClient readerClient) {
        return getRenderRectF().height();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public final void onRender(IDragonRenderArgs iDragonRenderArgs) {
        View view = getView();
        if (view != null) {
            if (view.getParent() != iDragonRenderArgs.getParent() || (!Intrinsics.areEqual(getRectF(), this.q))) {
                this.q.set(getRectF());
                ViewParent parent = view.getParent();
                if (!(parent instanceof ViewGroup)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) getRectF().width(), (int) getRectF().height());
                layoutParams.gravity = 49;
                layoutParams.setMargins(0, (int) getRectF().top, 0, (int) getRectF().bottom);
                iDragonRenderArgs.getParent().addView(view, layoutParams);
            }
        }
    }
}
