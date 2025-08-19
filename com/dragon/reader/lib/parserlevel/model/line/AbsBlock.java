package com.dragon.reader.lib.parserlevel.model.line;

import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.interfaces.IThemeChange;
import com.dragon.reader.lib.interfaces.IViewVisibility;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AbsBlock implements IDragonLine.IDragonBlock {
    public IDragonLine LIZ;
    public final RectF LIZIZ = new RectF();
    public View LIZJ;
    public float height;
    public float width;

    public View LIZ(IDragonRenderArgs iDragonRenderArgs) {
        return null;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public final void onAttachToPageView(View view) {
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public final void onDetachToPageView(View view) {
    }

    public void onRender(IDragonRenderArgs iDragonRenderArgs) {
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public float getMeasuredHeight() {
        return this.height;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public float getMeasuredWidth() {
        return this.width;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public RectF getRectF() {
        return this.LIZIZ;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public final View getView() {
        return this.LIZJ;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public IDragonLine getParentLine() {
        IDragonLine iDragonLine = this.LIZ;
        if (iDragonLine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLine");
        }
        return iDragonLine;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public final void onInvisible() {
        KeyEvent.Callback view = getView();
        if (!(view instanceof IViewVisibility)) {
            view = null;
        }
        IViewVisibility iViewVisibility = (IViewVisibility) view;
        if (iViewVisibility != null) {
            iViewVisibility.onInvisible();
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public final void onVisible() {
        KeyEvent.Callback view = getView();
        if (!(view instanceof IViewVisibility)) {
            view = null;
        }
        IViewVisibility iViewVisibility = (IViewVisibility) view;
        if (iViewVisibility != null) {
            iViewVisibility.onVisible();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass());
        sb.append("(rectF=");
        sb.append(getRectF());
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setMeasuredHeight(float f) {
        this.height = f;
    }

    public final void setMeasuredWidth(float f) {
        this.width = f;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public final void dispatchRender(IDragonRenderArgs iDragonRenderArgs) {
        if (this.LIZJ == null) {
            this.LIZJ = LIZ(iDragonRenderArgs);
        }
        onRender(iDragonRenderArgs);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine.IDragonBlock
    public final void onThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i) {
        KeyEvent.Callback callback = this.LIZJ;
        if (!(callback instanceof IThemeChange)) {
            callback = null;
        }
        IThemeChange iThemeChange = (IThemeChange) callback;
        if (iThemeChange != null) {
            iThemeChange.onThemeChange(i);
        }
    }
}
