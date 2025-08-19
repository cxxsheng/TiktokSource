package com.dragon.reader.lib.parserlevel.model.line;

import X.C2215691Bgy;
import X.InterfaceC2215971BhQ;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.interfaces.IThemeChange;
import com.dragon.reader.lib.interfaces.IViewVisibility;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.line.AbsBlock;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.utils.ListProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsDragonLine implements IDragonLine {
    public View a;
    public boolean d;
    public final ListProxy<IDragonLine.IDragonBlock> e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean isHidden;
    public final Map<String, Object> j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f8159m;
    public int n;
    public float o;
    public IDragonPage parentPage;
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final List<Integer> mediaIdxList = new ArrayList();

    public abstract RectF computerRenderRectF();

    public void drawBackground(IDragonRenderArgs iDragonRenderArgs) {
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public boolean hasImageSpan() {
        return false;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public boolean isBlocked() {
        return false;
    }

    public abstract float measuredHeight();

    public void onAttachToPageView(View view) {
    }

    public View onCreateView(PageView pageView) {
        return null;
    }

    public void onDetachToPageView(View view) {
    }

    public void onHideStatusChange(boolean z) {
    }

    public void onMeasureHeightChange() {
    }

    public void onPageScrollVertically(RectF rectF) {
    }

    public void onRender(IDragonRenderArgs iDragonRenderArgs) {
    }

    public boolean onTouchEvent(MotionEvent motionEvent, ReaderClient readerClient, boolean z) {
        return false;
    }

    public View proxyViewGetter() {
        return null;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public boolean retainInRelayout() {
        return true;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public void updateRectByCompress() {
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final List<IDragonLine.IDragonBlock> getBlockList() {
        return this.e;
    }

    public final float getHiddenHeight() {
        return this.o;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final List<Integer> getMediaIdxList() {
        return this.mediaIdxList;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final RectF getRectF() {
        return this.b;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final RectF getRenderRectF() {
        return this.c;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final int getTheme() {
        return this.n;
    }

    public final boolean isHidden() {
        return this.isHidden;
    }

    public final boolean isVisible() {
        return this.d;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMaxBottom() {
        return this.b.bottom;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMinTop() {
        return this.b.top;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public boolean isBlockedToNext() {
        return isBlocked();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public boolean isBlockedToPrevious() {
        return isBlocked();
    }

    public final boolean isParentPageInit() {
        if (this.parentPage != null) {
            return true;
        }
        return false;
    }

    public RectF getDangerousRect() {
        RectF rectF = this.c;
        if (!(!rectF.isEmpty())) {
            return this.b;
        }
        return rectF;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMarginBottom() {
        if (isHidden()) {
            return 0.0f;
        }
        return this.i;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMarginLeft() {
        if (isHidden()) {
            return 0.0f;
        }
        return this.f;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMarginRight() {
        if (isHidden()) {
            return 0.0f;
        }
        return this.h;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMarginTop() {
        if (isHidden()) {
            return 0.0f;
        }
        return this.g;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final IDragonPage getParentPage() {
        IDragonPage iDragonPage = this.parentPage;
        if (iDragonPage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentPage");
        }
        return iDragonPage;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final View getView() {
        View viewProxyViewGetter = proxyViewGetter();
        if (viewProxyViewGetter == null) {
            return this.a;
        }
        return viewProxyViewGetter;
    }

    public final void hide() {
        if (this.isHidden) {
            return;
        }
        this.isHidden = true;
        onHideStatusChange(isHidden());
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final int getIndex() {
        IDragonPage iDragonPage = this.parentPage;
        if (iDragonPage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentPage");
        }
        return iDragonPage.getLineList().indexOf(this);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final float getMeasuredHeight() {
        if (isHidden()) {
            return this.o;
        }
        float fMeasuredHeight = measuredHeight();
        if (fMeasuredHeight != this.k) {
            onMeasureHeightChange();
            this.k = fMeasuredHeight;
        }
        return fMeasuredHeight;
    }

    public AbsDragonLine() {
        ListProxy<IDragonLine.IDragonBlock> listProxy = new ListProxy<>();
        this.e = listProxy;
        this.j = new LinkedHashMap();
        listProxy.setInsertObserver(new InterfaceC2215971BhQ<IDragonLine.IDragonBlock>() { // from class: X.1BgE
            @Override // X.InterfaceC2215971BhQ
            public final void LIZ(IDragonLine.IDragonBlock iDragonBlock) {
                IDragonLine.IDragonBlock iDragonBlock2 = iDragonBlock;
                if (iDragonBlock2 instanceof AbsBlock) {
                    ((AbsBlock) iDragonBlock2).LIZ = this.LIZ;
                }
            }

            @Override // X.InterfaceC2215971BhQ
            public final void LIZIZ(Collection<? extends IDragonLine.IDragonBlock> collection) {
                for (IDragonLine.IDragonBlock iDragonBlock : collection) {
                    if (iDragonBlock instanceof AbsBlock) {
                        ((AbsBlock) iDragonBlock).LIZ = this.LIZ;
                    }
                }
            }
        });
    }

    public void onInVisible() {
        KeyEvent.Callback view = getView();
        if (!(view instanceof IViewVisibility)) {
            view = null;
        }
        IViewVisibility iViewVisibility = (IViewVisibility) view;
        if (iViewVisibility != null) {
            iViewVisibility.onInvisible();
        }
        Iterator<IDragonLine.IDragonBlock> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onInvisible();
        }
    }

    public void onVisible() {
        KeyEvent.Callback view = getView();
        if (!(view instanceof IViewVisibility)) {
            view = null;
        }
        IViewVisibility iViewVisibility = (IViewVisibility) view;
        if (iViewVisibility != null) {
            iViewVisibility.onVisible();
        }
        Iterator<IDragonLine.IDragonBlock> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onVisible();
        }
    }

    public final void unHide() {
        if (!this.isHidden) {
            return;
        }
        this.isHidden = false;
        IDragonPage iDragonPage = this.parentPage;
        if (iDragonPage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentPage");
        }
        View attachedView = iDragonPage.getAttachedView();
        if (attachedView != null) {
            attachedView.invalidate();
        }
        onHideStatusChange(isHidden());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("(view=");
        sb.append(getView());
        sb.append(", rectF=");
        sb.append(this.b);
        sb.append(", renderRectF=");
        sb.append(this.c);
        sb.append(", blocks=");
        sb.append(this.e);
        sb.append(", ");
        sb.append("marginArray=[");
        sb.append(this.f);
        sb.append(',');
        sb.append(this.g);
        sb.append(',');
        sb.append(this.h);
        sb.append(',');
        sb.append(this.i);
        sb.append("], tagMap=");
        sb.append(this.j);
        sb.append(", isVisible=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setHiddenHeight(float f) {
        this.o = f;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public void setMarginBottom(float f) {
        this.i = f;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public void setMarginLeft(float f) {
        this.f = f;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public void setMarginRight(float f) {
        this.h = f;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public void setMarginTop(float f) {
        this.g = f;
    }

    public final void setParentPage(IDragonPage iDragonPage) {
        this.parentPage = iDragonPage;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void addBlock(IDragonLine.IDragonBlock iDragonBlock) {
        this.e.add(iDragonBlock);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void dispatchPageScrollVertically(RectF rectF) {
        if (this.l) {
            onPageScrollVertically(rectF);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void removeBlock(IDragonLine.IDragonBlock iDragonBlock) {
        this.e.remove(iDragonBlock);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final Object getTag(String str) {
        if (str != null) {
            return ((LinkedHashMap) this.j).get(str);
        }
        return null;
    }

    public void onVisibilityChanged(boolean z) {
        this.d = z;
        if (z) {
            onVisible();
        } else {
            onInVisible();
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void dispatchDetachToPageView(PageView pageView) {
        onDetachToPageView(pageView);
        Iterator<IDragonLine.IDragonBlock> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onDetachToPageView(pageView);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void dispatchVisibilityChanged(boolean z) {
        if (this.l) {
            this.f8159m = null;
            if (this.d != z) {
                onVisibilityChanged(z);
                return;
            }
            return;
        }
        this.f8159m = Boolean.valueOf(z);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void dispatchAttachToPageView(PageView pageView) {
        onAttachToPageView(pageView);
        if (getView() == null && !isHidden()) {
            this.a = onCreateView(pageView);
        }
        Iterator<IDragonLine.IDragonBlock> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onAttachToPageView(pageView);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMargin(Margin margin) {
        int i = C2215691Bgy.LIZIZ[margin.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return getMarginBottom();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return getMarginRight();
            }
            return getMarginTop();
        }
        return getMarginLeft();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void dispatchRender(IDragonRenderArgs iDragonRenderArgs) {
        if (isHidden()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(iDragonRenderArgs.getParent(), getView());
            return;
        }
        drawBackground(iDragonRenderArgs);
        if (getView() == null) {
            this.a = onCreateView(iDragonRenderArgs.getParent());
        }
        onRender(iDragonRenderArgs);
        Iterator<IDragonLine.IDragonBlock> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().dispatchRender(iDragonRenderArgs);
        }
        this.l = true;
        Boolean bool = this.f8159m;
        if (bool != null) {
            dispatchVisibilityChanged(bool.booleanValue());
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void setTag(String str, Object obj) {
        if (str != null && str.length() != 0 && obj != null) {
            this.j.put(str, obj);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public void dispatchThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i) {
        this.n = i;
        onThemeChanged(iDragonRenderArgs, i);
        Iterator<IDragonLine.IDragonBlock> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onThemeChanged(iDragonRenderArgs, i);
        }
    }

    public void onThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i) {
        KeyEvent.Callback view = getView();
        if (!(view instanceof IThemeChange)) {
            view = null;
        }
        IThemeChange iThemeChange = (IThemeChange) view;
        if (iThemeChange != null) {
            iThemeChange.onThemeChange(i);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public boolean containsPointF(float f, float f2) {
        RectF rectF = this.b;
        float f3 = rectF.left;
        float margin = rectF.top - getMargin(Margin.TOP);
        RectF rectF2 = this.b;
        return new RectF(f3, margin, rectF2.right, rectF2.bottom + getMargin(Margin.BOTTOM)).contains(f, f2);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void setMargin(Margin margin, float f) {
        int i = C2215691Bgy.LIZ[margin.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        setMarginBottom(f);
                        return;
                    }
                    return;
                }
                setMarginRight(f);
                return;
            }
            setMarginTop(f);
            return;
        }
        setMarginLeft(f);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final boolean dispatchTouchEvent(MotionEvent motionEvent, ReaderClient readerClient, boolean z) {
        return onTouchEvent(motionEvent, readerClient, z);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void setRectF(float f, float f2, float f3) {
        setRectF(f, f2, f3 + f, getMeasuredHeight() + f2);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public final void setRectF(float f, float f2, float f3, float f4) {
        this.b.set(f, f2, f3, f4);
        this.c.set(computerRenderRectF());
        if (this.k != this.b.height()) {
            onMeasureHeightChange();
            this.k = this.b.height();
        }
    }
}
