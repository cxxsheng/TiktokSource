package com.dragon.reader.lib.pager;

import X.AbstractC2216371Bi4;
import X.C2216301Bhx;
import X.C2216401Bi7;
import X.C2216571BiO;
import X.C2216581BiP;
import X.C2216861Bir;
import X.C2216871Bis;
import X.C2216881Bit;
import X.C2216901Biv;
import X.C2216911Biw;
import X.C2216921Bix;
import X.C2216931Biy;
import X.C2217001Bj5;
import X.C2217061BjB;
import X.C2219971Bns;
import X.InterfaceC2216211Bho;
import X.InterfaceC2216961Bj1;
import X.InterfaceC2217031Bj8;
import X.InterfaceC2217041Bj9;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS229S0100000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener;
import com.dragon.reader.lib.dispatcher.raw.IRawDataObservable;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.drawlevel.view.PageViewLayout;
import com.dragon.reader.lib.interfaces.IFrameClickListener;
import com.dragon.reader.lib.interfaces.IObjectDestroy;
import com.dragon.reader.lib.marking.MarkingHelper;
import com.dragon.reader.lib.model.PageModeConfig;
import com.dragon.reader.lib.model.TurnPageBlockArgs;
import com.dragon.reader.lib.model.TurnPageByUserArgs;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.pager.ReaderTurnPageDelegate;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.framechange.IFrameChange;
import com.dragon.reader.lib.support.framechange.PageChange;
import com.dragon.reader.lib.support.vertical.VerticalConfig;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.dragon.reader.lib.utils.ListUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Triple;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class FramePager extends ViewGroup implements IObjectDestroy, ReaderTurnPageHost {
    public final PointF a;
    public IFrameClickListener b;
    public final List<InterfaceC2217031Bj8> c;
    public int d;
    public final ACListenerS43S0100000_6 e;
    public int[] f;
    public final int g;
    public int h;
    public final C2216861Bir i;
    public final MarkingHelper j;
    public final C2217001Bj5 k;
    public IDragonPage l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f8157m;
    public AbsFrameController mController;
    public int mTitleMarginStart;
    public int mTitleMarginTop;
    public boolean n;
    public boolean o;
    public final List<OnHorizontalScrollListener> onHorizontalScrollListenerList;
    public final ConcurrentLinkedQueue<OnVerticalScrollListener> onVerticalScrollListenerList;
    public final C2216401Bi7 p;
    public final List<InterfaceC2217041Bj9> q;
    public C2216581BiP r;
    public final ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate;
    public final Rect s;
    public Paint topBarPaint;

    public interface OnHorizontalScrollListener {
        void onScrollProgress(float f);

        void onScrollStateChanged(int i);
    }

    public interface OnVerticalScrollListener {
        void onFling(int i, int i2);

        void onScroll(int i);

        void onScroll(PageViewLayout pageViewLayout, int i);

        void onScrollStateChanged(int i);
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onScrollFinish() {
        this.o = true;
    }

    public AbsFrameController getController() {
        return this.mController;
    }

    public int getPageTurnMode() {
        return this.d;
    }

    public int getOuterScrollState() {
        return this.readerTurnPageDelegate.LJIILJJIL;
    }

    public int getScrollDest() {
        return this.readerTurnPageDelegate.LJIIL;
    }

    private PageView getCurrentPageView() {
        return (PageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mController.getCurrentView(), R.id.xmu);
    }

    public final boolean LJIIJJI() {
        int i = this.readerTurnPageDelegate.LIZIZ;
        if (i != 4 && i != 5) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public View getCurrentView() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            return absFrameController.getCurrentView();
        }
        return null;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public View getNextView() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            return absFrameController.getNextView();
        }
        return null;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public View getPreviousView() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            return absFrameController.getPreviousView();
        }
        return null;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final boolean hasNext() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            return absFrameController.hasNext();
        }
        return false;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final boolean hasPrevious() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            return absFrameController.hasPrevious();
        }
        return false;
    }

    public boolean isAutoPagePause() {
        if (this.i.LIZIZ == 2) {
            return true;
        }
        return false;
    }

    public boolean isAutoPageRunning() {
        if (this.i.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final boolean isCurrentRunning() {
        return getController().isCurrentRunning();
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ReaderUtils.LIZ(this.mController);
    }

    public final void LJIIJ() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null && absFrameController.isClientAvailable()) {
            this.mController.getClient().getReaderConfig().isDebug();
        }
    }

    public int getConcaveHeight() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null && absFrameController.isClientAvailable()) {
            return this.mController.a.getReaderConfig().getConcaveHeight();
        }
        return 0;
    }

    public List<View> getOrderChildren() {
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList(childCount);
        for (int i = 0; i < childCount; i++) {
            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i));
        }
        Collections.sort(arrayList, new Comparator<View>() { // from class: X.1Bj0
            @Override // java.util.Comparator
            public final int compare(View view, View view2) {
                View view3 = view;
                View view4 = view2;
                if ((view3 instanceof PageViewLayout) && (view4 instanceof PageViewLayout)) {
                    PageViewLayout pageViewLayout = (PageViewLayout) view3;
                    PageViewLayout pageViewLayout2 = (PageViewLayout) view4;
                    if (pageViewLayout.getLayoutIndex() < pageViewLayout2.getLayoutIndex()) {
                        return -1;
                    }
                    if (pageViewLayout.getLayoutIndex() > pageViewLayout2.getLayoutIndex()) {
                        return 1;
                    }
                    return 0;
                }
                return 0;
            }
        });
        return arrayList;
    }

    public int getTheme() {
        return getController().getClient().getReaderConfig().getTheme();
    }

    public int getTopBarHeight() {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null && absFrameController.isClientAvailable()) {
            return this.mController.a.getReaderConfig().getMarginTop();
        }
        return 0;
    }

    public boolean moveToNext() {
        return LJIILJJIL(true, new C2216581BiP(new PageChange(), true, false, false, -1));
    }

    public boolean moveToPrevious() {
        return LJIILJJIL(false, new C2216581BiP(new PageChange(), true, false, false, -1));
    }

    public void pauseAutoPage() {
        C2216861Bir c2216861Bir = this.i;
        if (c2216861Bir.LIZIZ == 1) {
            ValueAnimator valueAnimator = c2216861Bir.LJFF;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                c2216861Bir.LJFF.cancel();
            }
            c2216861Bir.LIZIZ = 2;
            c2216861Bir.LJII = 0L;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        int i;
        AbsFrameController absFrameController = this.mController;
        if (absFrameController == null) {
            return new C2216931Biy();
        }
        VerticalConfig verticalConfig = absFrameController.a.getReaderConfig().getVerticalConfig();
        if (verticalConfig != null && verticalConfig.compressLayout && ((i = this.d) == 4 || i == 5)) {
            return new C2216931Biy(0);
        }
        return new C2216931Biy();
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onScrollToNextByTouch() {
        getController().getClient().getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.SMOOTH_NEXT));
        getController().getClient().b.LJ();
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onScrollToPreviousByTouch() {
        getController().getClient().getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.SMOOTH_PRE));
        getController().getClient().b.LIZ();
    }

    public final void LJII() {
        int[] iArr = this.f;
        if (iArr != null && iArr.length != 0) {
            int pageTurnMode = getPageTurnMode();
            if (iArr.length != 0) {
                for (int i : iArr) {
                    if (i == pageTurnMode) {
                        if (getLayerType() == 2) {
                            return;
                        }
                        View currentView = this.mController.getCurrentView();
                        if (currentView instanceof PageViewLayout) {
                            currentView.setLayerType(2, null);
                            ((PageViewLayout) currentView).getSinglePageView().setLayerType(2, null);
                        }
                        View nextView = this.mController.getNextView();
                        if (nextView instanceof PageViewLayout) {
                            nextView.setLayerType(2, null);
                            ((PageViewLayout) nextView).getSinglePageView().setLayerType(2, null);
                        }
                        View previousView = this.mController.getPreviousView();
                        if (previousView instanceof PageViewLayout) {
                            previousView.setLayerType(2, null);
                            ((PageViewLayout) previousView).getSinglePageView().setLayerType(2, null);
                        }
                        setLayerType(2, null);
                        return;
                    }
                }
            }
        }
    }

    public final void LJIILIIL() {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.readerTurnPageDelegate.LJIILL.clean();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTag(R.id.vgx, null);
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.vgy);
            if (tag instanceof Bitmap) {
                ReaderUtils.LJFF((Bitmap) tag);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTag(R.id.vgy, null);
        }
        if (this.i.LIZIZ != 0) {
            ReaderLog.i("%s, onDetachedFromWindow, 停止自动翻页", "FramePager");
            C2216861Bir c2216861Bir = this.i;
            ValueAnimator valueAnimator = c2216861Bir.LJFF;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                c2216861Bir.LJFF.cancel();
            }
            c2216861Bir.LJII = 0L;
            c2216861Bir.LIZIZ = 0;
        }
    }

    public void startAutoPage() {
        ReaderClient readerClient;
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null && (readerClient = absFrameController.a) != null) {
            if (readerClient.getReaderConfig().isAutoPageMode()) {
                ReaderLog.i("开始自动阅读", new Object[0]);
                final C2216861Bir c2216861Bir = this.i;
                c2216861Bir.LIZIZ = 1;
                if (c2216861Bir.LJFF == null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    c2216861Bir.LJFF = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setRepeatCount(-1);
                    c2216861Bir.LJFF.addUpdateListener(new AUListenerS229S0100000_47(c2216861Bir, 4));
                    TimonTransmit.android_animation_Animator_addListener(c2216861Bir.LJFF, new AnimatorListenerAdapter() { // from class: X.19vu
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                            c2216861Bir.getClass();
                            try {
                                Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
                                declaredField.setAccessible(true);
                                float f = declaredField.getFloat(null);
                                ReaderLog.i("自动阅读, sDurationScale:%f", Float.valueOf(declaredField.getFloat(null)));
                                if (f == 0.0f) {
                                    declaredField.setFloat(null, 1.0f);
                                    ReaderLog.i("自动阅读, 重置sDurationScale:%f", Float.valueOf(declaredField.getFloat(null)));
                                }
                            } catch (Exception e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("自动阅读获取sDurationScale失败，error=");
                                sb.append(e.toString());
                                ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
                            }
                        }
                    });
                }
                if (!c2216861Bir.LJFF.isStarted()) {
                    c2216861Bir.LJFF.start();
                    return;
                }
                return;
            }
            ReaderLog.i("当前翻页模式为 %d，忽略自动翻页", Integer.valueOf(this.mController.a.getReaderConfig().getPageTurnMode()));
            return;
        }
        ReaderLog.e("开始自动阅读失败", new Object[0]);
    }

    public List<View> getVisibleChildren() {
        ArrayList arrayList = new ArrayList();
        if (LJIIJJI()) {
            for (View view : getOrderChildren()) {
                if (view.getBottom() > getTop() && view.getBottom() <= getBottom()) {
                    arrayList.add(view);
                } else if (view.getTop() >= getTop() && view.getBottom() <= getBottom()) {
                    arrayList.add(view);
                } else if (view.getTop() >= getTop() && view.getTop() < getBottom()) {
                    arrayList.add(view);
                } else if (view.getTop() <= getTop() && view.getBottom() >= getBottom()) {
                    arrayList.add(view);
                }
            }
        } else {
            arrayList.add(this.mController.getCurrentView());
        }
        return arrayList;
    }

    public List<Pair<View, Float>> getVisibleChildrenWithVisiblePercent() {
        ArrayList arrayList = new ArrayList();
        boolean zLJIIJJI = LJIIJJI();
        Float fValueOf = Float.valueOf(1.0f);
        if (zLJIIJJI) {
            for (View view : getOrderChildren()) {
                if (view.getBottom() > getTop() && view.getBottom() <= getBottom()) {
                    arrayList.add(Pair.create(view, Float.valueOf((view.getBottom() * 1.0f) / getHeight())));
                } else if (view.getTop() >= getTop() && view.getBottom() <= getBottom()) {
                    arrayList.add(Pair.create(view, fValueOf));
                } else if (view.getTop() >= getTop() && view.getTop() < getBottom()) {
                    arrayList.add(Pair.create(view, Float.valueOf(((getBottom() - view.getTop()) * 1.0f) / getHeight())));
                } else if (view.getTop() <= getTop() && view.getBottom() >= getBottom()) {
                    arrayList.add(Pair.create(view, fValueOf));
                }
            }
        } else {
            arrayList.add(Pair.create(this.mController.getCurrentView(), fValueOf));
        }
        return arrayList;
    }

    public final void LJIIL() {
        int top;
        int top2;
        int left;
        int measuredWidth;
        int left2;
        int measuredWidth2;
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            if (absFrameController.getCurrentView() == null && absFrameController.getPreviousView() == null && absFrameController.getNextView() == null) {
                return;
            }
            View currentView = this.mController.getCurrentView();
            View previousView = this.mController.getPreviousView();
            View nextView = this.mController.getNextView();
            if (currentView instanceof PageViewLayout) {
                ((PageViewLayout) currentView).setLayoutIndex(1);
            }
            if (previousView instanceof PageViewLayout) {
                ((PageViewLayout) previousView).setLayoutIndex(0);
            }
            if (nextView instanceof PageViewLayout) {
                ((PageViewLayout) nextView).setLayoutIndex(2);
            }
            ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
            View currentView2 = readerTurnPageDelegate.LIZ.getCurrentView();
            View previousView2 = readerTurnPageDelegate.LIZ.getPreviousView();
            View nextView2 = readerTurnPageDelegate.LIZ.getNextView();
            int i = readerTurnPageDelegate.LIZIZ;
            if (i == 3) {
                int paddingTop = readerTurnPageDelegate.LIZ.getPaddingTop();
                if (currentView2.getLeft() == currentView2.getRight()) {
                    left2 = readerTurnPageDelegate.LIZ.getPaddingLeft();
                    measuredWidth2 = currentView2.getMeasuredWidth();
                } else {
                    left2 = currentView2.getLeft();
                    measuredWidth2 = currentView2.getMeasuredWidth();
                }
                int i2 = measuredWidth2 + left2;
                currentView2.layout(left2, paddingTop, i2, currentView2.getMeasuredHeight() + paddingTop);
                if (previousView2 != null) {
                    previousView2.layout(left2 - previousView2.getMeasuredWidth(), paddingTop, left2, previousView2.getMeasuredHeight() + paddingTop);
                }
                if (nextView2 != null) {
                    nextView2.layout(i2, paddingTop, nextView2.getMeasuredWidth() + i2, nextView2.getMeasuredHeight() + paddingTop);
                    return;
                }
                return;
            }
            if (i != 4 && i != 5) {
                if (i != 2 && i != 1) {
                    return;
                }
                int paddingTop2 = readerTurnPageDelegate.LIZ.getPaddingTop();
                if (currentView2.getLeft() == currentView2.getRight()) {
                    left = readerTurnPageDelegate.LIZ.getPaddingLeft();
                    measuredWidth = currentView2.getMeasuredWidth();
                } else {
                    left = currentView2.getLeft();
                    measuredWidth = currentView2.getMeasuredWidth();
                }
                currentView2.layout(left, paddingTop2, measuredWidth + left, currentView2.getMeasuredHeight() + paddingTop2);
                if (previousView2 != null) {
                    if (readerTurnPageDelegate.LJIILJJIL != 0 && previousView2.getLeft() != 0) {
                        previousView2.layout(previousView2.getLeft(), previousView2.getTop(), previousView2.getRight(), previousView2.getBottom());
                    } else {
                        previousView2.layout(left - previousView2.getMeasuredWidth(), paddingTop2, left, previousView2.getMeasuredHeight() + paddingTop2);
                    }
                }
                if (nextView2 != null) {
                    nextView2.layout(readerTurnPageDelegate.LIZ.getPaddingLeft(), paddingTop2, readerTurnPageDelegate.LIZ.getPaddingLeft() + nextView2.getMeasuredWidth(), nextView2.getMeasuredHeight() + paddingTop2);
                }
                readerTurnPageDelegate.LIZ();
                return;
            }
            int paddingLeft = readerTurnPageDelegate.LIZ.getPaddingLeft();
            if (currentView2.getTop() == currentView2.getBottom()) {
                top = readerTurnPageDelegate.LIZ.getPaddingTop();
                top2 = currentView2.getMeasuredHeight() + top;
            } else {
                top = currentView2.getTop();
                top2 = currentView2.getTop() + currentView2.getMeasuredHeight();
            }
            currentView2.layout(paddingLeft, top, currentView2.getMeasuredWidth() + paddingLeft, top2);
            if (previousView2 != null) {
                previousView2.layout(paddingLeft, top - previousView2.getMeasuredHeight(), previousView2.getMeasuredWidth() + paddingLeft, top);
            }
            if (nextView2 == null) {
                return;
            }
            nextView2.layout(paddingLeft, top2, nextView2.getMeasuredWidth() + paddingLeft, nextView2.getMeasuredHeight() + top2);
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        C2216871Bis c2216871Bis;
        ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
        int i = readerTurnPageDelegate.LIZIZ;
        if (i == 3) {
            if (readerTurnPageDelegate.LJI.computeScrollOffset()) {
                C2216921Bix c2216921Bix = readerTurnPageDelegate.LJI;
                int currX = c2216921Bix.LIZ - c2216921Bix.getCurrX();
                c2216921Bix.LIZ = c2216921Bix.getCurrX();
                int i2 = -currX;
                ReaderTurnPageHost readerTurnPageHost = readerTurnPageDelegate.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("swipe computeScrollOffset, deltaX = ");
                sb.append(i2);
                readerTurnPageHost.log(StringBuilderCache.release(sb), new Object[0]);
                readerTurnPageDelegate.LJIIJJI(i2);
                readerTurnPageDelegate.LIZJ();
                readerTurnPageDelegate.LJ();
                if (readerTurnPageDelegate.LJI.getFinalX() == readerTurnPageDelegate.LJI.getCurrX()) {
                    readerTurnPageDelegate.LJJIJIIJIL();
                    readerTurnPageDelegate.LJFF();
                    return;
                } else {
                    readerTurnPageDelegate.LJIJJ();
                    return;
                }
            }
            return;
        }
        if (i != 4 && i != 5) {
            if (i == 2) {
                if (!readerTurnPageDelegate.LJI.computeScrollOffset()) {
                    return;
                }
                C2216921Bix c2216921Bix2 = readerTurnPageDelegate.LJI;
                int currX2 = c2216921Bix2.LIZ - c2216921Bix2.getCurrX();
                c2216921Bix2.LIZ = c2216921Bix2.getCurrX();
                int i3 = -currX2;
                ReaderTurnPageHost readerTurnPageHost2 = readerTurnPageDelegate.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("slip computeScrollOffset, deltaX = ");
                sb2.append(i3);
                readerTurnPageHost2.log(StringBuilderCache.release(sb2), new Object[0]);
                readerTurnPageDelegate.LJIIIIZZ(i3, true);
                readerTurnPageDelegate.LIZJ();
                readerTurnPageDelegate.LJ();
                if (readerTurnPageDelegate.LJI.getFinalX() == readerTurnPageDelegate.LJI.getCurrX()) {
                    readerTurnPageDelegate.LJJIJIIJIL();
                    readerTurnPageDelegate.LJIIJJI = null;
                    readerTurnPageDelegate.LJFF();
                    return;
                }
                readerTurnPageDelegate.LJIJJ();
                return;
            }
            if (i != 1 || !readerTurnPageDelegate.LJI.computeScrollOffset()) {
                return;
            }
            int currX3 = readerTurnPageDelegate.LJI.getCurrX();
            int currY = readerTurnPageDelegate.LJI.getCurrY();
            readerTurnPageDelegate.LJIIL().LIZLLL(currX3, currY);
            readerTurnPageDelegate.LIZ.log("仿真翻页 computeScrollOffset -> currX = %s, finalX = %s,currY = %s, finalY = %s", Integer.valueOf(currX3), Integer.valueOf(readerTurnPageDelegate.LJI.getFinalX()), Integer.valueOf(currY), Integer.valueOf(readerTurnPageDelegate.LJI.getFinalY()));
            readerTurnPageDelegate.LIZJ();
            readerTurnPageDelegate.LJ();
            if (readerTurnPageDelegate.LJI.getFinalX() == currX3) {
                readerTurnPageDelegate.LJIIJJI = null;
                readerTurnPageDelegate.LJIL = false;
                readerTurnPageDelegate.LJFF();
                readerTurnPageDelegate.LJIJJ();
                readerTurnPageDelegate.LIZ.log("仿真翻页结束 mScrollDest = %s", Integer.valueOf(readerTurnPageDelegate.LJIIL));
                return;
            }
            readerTurnPageDelegate.LJIJJ();
            return;
        }
        if (readerTurnPageDelegate.LJI.computeScrollOffset()) {
            C2216921Bix c2216921Bix3 = readerTurnPageDelegate.LJI;
            int currY2 = c2216921Bix3.LIZIZ - c2216921Bix3.getCurrY();
            c2216921Bix3.LIZIZ = c2216921Bix3.getCurrY();
            int i4 = -currY2;
            C2216871Bis c2216871Bis2 = readerTurnPageDelegate.LJJIII;
            if (c2216871Bis2 != null) {
                c2216871Bis2.LIZLLL.getClass();
            }
            ReaderTurnPageHost readerTurnPageHost3 = readerTurnPageDelegate.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" ----------------- computeScroll up down deltaY = ");
            sb3.append(i4);
            sb3.append(", top = ");
            sb3.append(readerTurnPageDelegate.LIZ.getNextView().getTop());
            readerTurnPageHost3.log(StringBuilderCache.release(sb3), new Object[0]);
            readerTurnPageDelegate.LJII(i4);
            readerTurnPageDelegate.LIZJ();
            readerTurnPageDelegate.LJ();
            readerTurnPageDelegate.LIZ.onFlingChange(i4, Math.abs(readerTurnPageDelegate.LJI.getFinalY() - readerTurnPageDelegate.LJI.getCurrY()), true);
            readerTurnPageDelegate.LJIJJ();
            if (readerTurnPageDelegate.LJJIFFI || (c2216871Bis = readerTurnPageDelegate.LJJIII) == null) {
                return;
            }
            c2216871Bis.LIZLLL.getClass();
            return;
        }
        readerTurnPageDelegate.LIZ.onScrollFinish();
        if (readerTurnPageDelegate.LJJII) {
            readerTurnPageDelegate.LJJII = false;
            readerTurnPageDelegate.LJJIFFI = false;
            readerTurnPageDelegate.LJJIJIIJI(0);
            readerTurnPageDelegate.LIZJ();
            readerTurnPageDelegate.LJ();
            readerTurnPageDelegate.LJJIIZ();
            readerTurnPageDelegate.LJJIIZI();
            return;
        }
        C2216871Bis c2216871Bis3 = readerTurnPageDelegate.LJJIII;
        if (c2216871Bis3 == null) {
            return;
        }
        if (!c2216871Bis3.LIZIZ.computeScrollOffset()) {
            c2216871Bis3.LIZ();
            c2216871Bis3.LJII = 0;
            return;
        }
        C2216871Bis c2216871Bis4 = readerTurnPageDelegate.LJJIII;
        C2216921Bix c2216921Bix4 = c2216871Bis4.LIZIZ;
        int currY3 = c2216921Bix4.LIZIZ - c2216921Bix4.getCurrY();
        c2216921Bix4.LIZIZ = c2216921Bix4.getCurrY();
        c2216871Bis4.LJII += currY3;
        ReaderTurnPageHost readerTurnPageHost4 = readerTurnPageDelegate.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" ----------------- chapter end computeScroll up down deltaY = ");
        sb4.append(currY3);
        readerTurnPageHost4.log(StringBuilderCache.release(sb4), new Object[0]);
        readerTurnPageDelegate.LJII(currY3);
        readerTurnPageDelegate.LIZJ();
        readerTurnPageDelegate.LJ();
        readerTurnPageDelegate.LIZ.onFlingChange(currY3, Math.abs(readerTurnPageDelegate.LJI.getFinalY() - readerTurnPageDelegate.LJI.getCurrY()), true);
        readerTurnPageDelegate.LJIJJ();
    }

    public void setDrawTopBar(boolean z) {
        this.n = z;
    }

    public void setFrameClickListener(IFrameClickListener iFrameClickListener) {
        this.b = iFrameClickListener;
    }

    public void setMaxTitleWidth(int i) {
        this.h = i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void removeOnScrollListener(OnVerticalScrollListener onVerticalScrollListener) {
        this.onVerticalScrollListenerList.remove(onVerticalScrollListener);
    }

    public void setFriction(float f) {
        this.readerTurnPageDelegate.LJI.setFriction(f);
    }

    public void setMarkingConfig(AbstractC2216371Bi4 abstractC2216371Bi4) {
        this.j.getClass();
        throw null;
    }

    public void setSelectionListener(MarkingHelper.OnSelectionListener onSelectionListener) {
        this.j.LJIIZILJ = onSelectionListener;
    }

    public void setSpeedGear(int i) {
        this.i.LIZJ = i;
    }

    public void addOnHorizontalScrollListener(OnHorizontalScrollListener onHorizontalScrollListener) {
        if (!this.onHorizontalScrollListenerList.contains(onHorizontalScrollListener)) {
            this.onHorizontalScrollListenerList.add(onHorizontalScrollListener);
        }
    }

    public void addOnVerticalScrollListener(OnVerticalScrollListener onVerticalScrollListener) {
        if (!this.onVerticalScrollListenerList.contains(onVerticalScrollListener)) {
            this.onVerticalScrollListenerList.add(onVerticalScrollListener);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C2216931Biy) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2216931Biy(getContext(), attributeSet);
    }

    public void removeOnScrollListener(OnHorizontalScrollListener onHorizontalScrollListener) {
        this.onHorizontalScrollListenerList.remove(onHorizontalScrollListener);
    }

    public void addFirstFinalListener(OnFrameFirstFinalListener onFrameFirstFinalListener) {
        final ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
        readerTurnPageDelegate.firstFinalListenersFromOuter.add(new Pair<>(0, onFrameFirstFinalListener));
        Collections.sort(readerTurnPageDelegate.firstFinalListenersFromOuter, new Comparator<Pair<Integer, OnFrameFirstFinalListener>>(readerTurnPageDelegate) { // from class: com.dragon.reader.lib.pager.ReaderTurnPageDelegate.2
            public AnonymousClass2(final ReaderTurnPageDelegate readerTurnPageDelegate2) {
            }

            @Override // java.util.Comparator
            public final int compare(Pair<Integer, OnFrameFirstFinalListener> pair, Pair<Integer, OnFrameFirstFinalListener> pair2) {
                return ((Integer) pair2.first).intValue() - ((Integer) pair.first).intValue();
            }
        });
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final Triple<Object, Direction, Boolean> isOperationBlocked(Direction direction) {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController == null) {
            return new Triple<>(null, Direction.INVALID, Boolean.FALSE);
        }
        return absFrameController.isOperationBlocked(direction);
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onFinishTurning(int i) {
        getController().getClient().getRawDataObservable().dispatch(new Object() { // from class: X.1Bj7
        });
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onOperationBlock(Triple<Object, Direction, Boolean> triple) {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            IRawDataObservable rawDataObservable = absFrameController.getClient().getRawDataObservable();
            triple.getSecond();
            rawDataObservable.dispatch(new TurnPageBlockArgs(triple.getFirst()));
        }
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void turnToNext(boolean z) {
        PageChange c2216571BiO;
        if (z) {
            c2216571BiO = new C2216571BiO();
        } else {
            c2216571BiO = this.r.LIZ;
        }
        c2216571BiO.LIZIZ = false;
        LJIJ(true, c2216571BiO);
        this.p.LIZ(this.d, this.mController);
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void turnToPrevious(boolean z) {
        PageChange c2216571BiO;
        if (z) {
            c2216571BiO = new C2216571BiO();
        } else {
            c2216571BiO = this.r.LIZ;
        }
        c2216571BiO.LIZIZ = false;
        LJIJ(false, c2216571BiO);
        this.p.LIZ(this.d, this.mController);
    }

    public final void LJI(View view) {
        if (view != null && view.getParent() != this) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.e);
            if (view.getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view.getParent(), view);
            }
            addViewInLayout(view, -1, generateDefaultLayoutParams());
        }
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public void onClickEvent(PointF pointF) {
        LJIIJ();
        if (this.b == null) {
            return;
        }
        if (this.readerTurnPageDelegate.LJJI) {
            LJIIJ();
            return;
        }
        MarkingHelper markingHelper = this.j;
        if (markingHelper.LJIIJJI == 3) {
            markingHelper.LJIIZILJ();
            return;
        }
        PagerClickArgs pagerClickArgs = new PagerClickArgs(this);
        pagerClickArgs.setClickPoint(pointF);
        this.b.LIZ(pagerClickArgs);
    }

    public void setEnableMarking(boolean z) {
        MarkingHelper markingHelper = this.j;
        markingHelper.getClass();
        ReaderLog.info("MarkingHelper", "setEnableMarking: %s", Boolean.valueOf(z));
        markingHelper.LJIJI = z;
        if (!z) {
            QmiHandler.removeCallbacksAndMessages2(markingHelper.LJJ, null);
        }
    }

    public final IDragonPage LJIIIIZZ(PointF pointF) {
        if (LJIIJJI()) {
            if (LJIILLIIL(this.mController.getCurrentView(), pointF)) {
                return this.mController.getCurrentPageData();
            }
            if (LJIILLIIL(this.mController.getNextView(), pointF)) {
                return this.mController.getNextPageData();
            }
            if (LJIILLIIL(this.mController.getPreviousView(), pointF)) {
                return this.mController.getPreviousPageData();
            }
            return null;
        }
        return this.mController.getCurrentPageData();
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onOuterScrollStateChange(int i) {
        Iterator<OnVerticalScrollListener> it = this.onVerticalScrollListenerList.iterator();
        while (it.hasNext()) {
            it.next().onScrollStateChanged(i);
        }
        if (!LJIIJJI()) {
            Iterator<OnHorizontalScrollListener> it2 = this.onHorizontalScrollListenerList.iterator();
            while (it2.hasNext()) {
                it2.next().onScrollStateChanged(i);
            }
        }
        if (i == 0) {
            if (isAutoPagePause()) {
                ReaderLog.op("检测到SCROLL_STATE_IDLE，恢复自动翻页", new Object[0]);
                startAutoPage();
                return;
            }
            return;
        }
        if (i != 1 || !isAutoPageRunning()) {
            return;
        }
        ReaderLog.op("检测到SCROLL_STATE_DRAGGING，暂停自动翻页", new Object[0]);
        pauseAutoPage();
    }

    public void setPageTurnMode(int i) {
        boolean z;
        C2216881Bit c2216881Bit;
        ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
        readerTurnPageDelegate.getClass();
        boolean z2 = true;
        if (i != 4 && i != 5) {
            z = false;
        } else {
            z = true;
        }
        int i2 = readerTurnPageDelegate.LIZIZ;
        if (i2 != 4 && i2 != 5) {
            z2 = false;
        }
        if (z != z2 && (c2216881Bit = readerTurnPageDelegate.LJJIIJ) != null) {
            if (readerTurnPageDelegate.LJIJI) {
                readerTurnPageDelegate.LJIJI = false;
                c2216881Bit.unlinkFirstScroll();
            }
            if (readerTurnPageDelegate.LJIJJ) {
                readerTurnPageDelegate.LJIJJ = false;
                readerTurnPageDelegate.LJJIIJ.unlinkFinalScroll();
            }
        }
        readerTurnPageDelegate.LIZIZ = i;
        readerTurnPageDelegate.LJIIJJI = null;
        this.d = i;
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC2217031Bj8) it.next()).LIZ();
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.forceLayout();
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PageViewLayout) {
                ((PageViewLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).b.LIZ();
            }
        }
        LJII();
        forceLayout();
        requestLayout();
    }

    public void drawTopBar(Canvas canvas) {
        ReaderClient readerClient;
        String strRelease;
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null && (readerClient = absFrameController.a) != null) {
            this.topBarPaint.setColor(readerClient.getReaderConfig().getBackgroundColor());
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), getTopBarHeight() + getConcaveHeight(), this.topBarPaint);
            IDragonPage currentPageData = this.mController.getCurrentPageData();
            List<AbsMarkingLine> screenTextLine = this.mController.getScreenTextLine();
            if (!ListUtils.isEmpty(screenTextLine)) {
                currentPageData = screenTextLine.get(0).getParentPage();
            }
            if (currentPageData != null) {
                strRelease = currentPageData.getName();
            } else {
                strRelease = "";
            }
            this.topBarPaint.setColor(this.mController.a.getReaderConfig().getLightTextColor());
            this.topBarPaint.setTextSize(this.g);
            float f = this.mTitleMarginStart;
            float concaveHeight = this.mTitleMarginTop + getConcaveHeight() + ReaderUtils.dp2px(getContext(), 16);
            if (!TextUtils.isEmpty(strRelease)) {
                if (this.h <= 0) {
                    this.h = ReaderUtils.dp2px(getContext(), CameraPositionSearchWaitTime.DEFAULT);
                }
                if (this.topBarPaint.measureText(strRelease) > this.h) {
                    int iBreakText = this.topBarPaint.breakText(strRelease, true, this.h - this.topBarPaint.measureText("..."), null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease.substring(0, iBreakText));
                    sb.append("...");
                    strRelease = StringBuilderCache.release(sb);
                }
                canvas.drawText(strRelease, f, concaveHeight, this.topBarPaint);
                return;
            }
            return;
        }
        ReaderLog.e("mController或client为null，忽略绘制顶栏", new Object[0]);
    }

    public void setController(final AbsFrameController absFrameController) {
        InterfaceC2216961Bj1 c2219971Bns;
        if (this.mController != absFrameController) {
            this.mController = absFrameController;
            absFrameController.setFramePager(this);
            this.readerTurnPageDelegate.LJJIII = new C2216871Bis(getContext(), this);
            absFrameController.addFrameResetListener(new InterfaceC2216211Bho() { // from class: X.1Bhk
                @Override // X.InterfaceC2216211Bho
                public final void LIZ(C2216161Bhj c2216161Bhj) throws JSONException {
                    this.LIZ.LJIIZILJ(c2216161Bhj.LIZIZ);
                }
            });
            absFrameController.getClient().getConfigObservable().register(new SimpleConfigChangeListener() { // from class: X.1Biq
                @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
                public final void onThemeChanged(int i) {
                    ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.b.readerTurnPageDelegate;
                    C2216911Biw c2216911BiwLIZ = C2216911Biw.LIZ(absFrameController.a.getReaderConfig());
                    readerTurnPageDelegate.LJIIIIZZ = c2216911BiwLIZ;
                    C2217061BjB c2217061BjB = new C2217061BjB(c2216911BiwLIZ.LIZ);
                    readerTurnPageDelegate.LJIILLIIL = c2217061BjB;
                    c2217061BjB.LJJIIJZLJL = Integer.valueOf(readerTurnPageDelegate.LJIIIIZZ.LIZIZ);
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{0, readerTurnPageDelegate.LJIIIIZZ.LIZJ});
                    readerTurnPageDelegate.LJIIIZ = gradientDrawable;
                    gradientDrawable.setGradientType(0);
                }
            });
            ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
            C2216911Biw c2216911BiwLIZ = C2216911Biw.LIZ(absFrameController.a.getReaderConfig());
            readerTurnPageDelegate.LJIIIIZZ = c2216911BiwLIZ;
            C2217061BjB c2217061BjB = new C2217061BjB(c2216911BiwLIZ.LIZ);
            readerTurnPageDelegate.LJIILLIIL = c2217061BjB;
            c2217061BjB.LJJIIJZLJL = Integer.valueOf(readerTurnPageDelegate.LJIIIIZZ.LIZIZ);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{0, readerTurnPageDelegate.LJIIIIZZ.LIZJ});
            readerTurnPageDelegate.LJIIIZ = gradientDrawable;
            gradientDrawable.setGradientType(0);
            C2216861Bir c2216861Bir = this.i;
            c2216861Bir.getClass();
            c2216861Bir.LIZJ = absFrameController.a.getReaderConfig().getAutoPageSpeedGear();
            MarkingHelper markingHelper = this.j;
            markingHelper.getClass();
            if (absFrameController.isClientAvailable()) {
                absFrameController.getClient().getRawDataObservable().register(new C2216301Bhx(markingHelper));
            }
        }
        AbsFrameController absFrameController2 = this.mController;
        if (absFrameController2 != null && absFrameController2.isClientAvailable()) {
            C2217001Bj5 c2217001Bj5 = this.k;
            absFrameController.a.getReaderConfig().isEnableMarkCoordinates();
            c2217001Bj5.getClass();
            PageModeConfig pageModeConfig = absFrameController.a.getOptimizeConfig().pageModeConfig();
            ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate2 = this.readerTurnPageDelegate;
            PageModeConfig.SimulationType simulationType = pageModeConfig.LIZ;
            C2216901Biv c2216901Biv = readerTurnPageDelegate2.LJIILL;
            c2216901Biv.getClass();
            if (simulationType == PageModeConfig.SimulationType.VIEW) {
                final ViewGroup viewGroup = c2216901Biv.LIZIZ;
                c2219971Bns = new InterfaceC2216961Bj1(viewGroup) { // from class: X.1Bnt
                    public final Path LIZ = new Path();
                    public final Path LIZIZ = new Path();
                    public final ViewGroup LIZJ;

                    @Override // X.InterfaceC2216961Bj1
                    public final void clean() {
                    }

                    @Override // X.InterfaceC2216961Bj1
                    public final void recycle() {
                    }

                    {
                        this.LIZJ = viewGroup;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:88:0x041a A[PHI: r0
                      0x041a: PHI (r0v161 java.lang.Integer) = (r0v160 java.lang.Integer), (r0v200 java.lang.Integer) binds: [B:80:0x03ff, B:87:0x0418] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.InterfaceC2216961Bj1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(android.graphics.Canvas r17, android.view.View r18, android.view.View r19, X.C2217061BjB r20) {
                        /*
                            Method dump skipped, instructions count: 1230
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2219981Bnt.LIZ(android.graphics.Canvas, android.view.View, android.view.View, X.1BjB):void");
                    }
                };
            } else {
                c2219971Bns = new C2219971Bns(c2216901Biv.LIZIZ);
            }
            c2216901Biv.LIZ = c2219971Bns;
            this.f = pageModeConfig.LIZIZ;
            LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("simulationConfig = ");
            sb.append(pageModeConfig.toString());
            ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public void setFlingDistance(double d) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C2216921Bix c2216921Bix = this.readerTurnPageDelegate.LJI;
        c2216921Bix.getClass();
        try {
            if (d <= 0.0d) {
                c2216921Bix.LIZJ = c2216921Bix.LIZLLL;
                return;
            }
            Class<C2216921Bix> superclass = C2216921Bix.class;
            while (superclass != Scroller.class) {
                superclass = superclass.getSuperclass();
                if (superclass == Object.class) {
                    return;
                }
            }
            Field declaredField = superclass.getDeclaredField("DECELERATION_RATE");
            Field declaredField2 = superclass.getDeclaredField("mFlingFriction");
            Field declaredField3 = superclass.getDeclaredField("mPhysicalCoeff");
            Field declaredField4 = superclass.getDeclaredField("INFLEXION");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            declaredField3.setAccessible(true);
            declaredField4.setAccessible(true);
            float f = declaredField.getFloat(c2216921Bix);
            float f2 = declaredField2.getFloat(c2216921Bix);
            float f3 = declaredField3.getFloat(c2216921Bix);
            double d2 = f;
            c2216921Bix.LIZJ = Math.abs((int) (((Math.exp(((d2 - 1.0d) * Math.log(d / (f2 * f3))) / d2) * f2) * f3) / declaredField4.getFloat(c2216921Bix)));
        } catch (Exception e) {
            c2216921Bix.LIZJ = c2216921Bix.LIZLLL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIIZILJ(IFrameChange iFrameChange) throws JSONException {
        IDragonPage currentPageData;
        ReaderClient readerClient;
        VerticalConfig verticalConfig;
        int i;
        boolean z;
        Direction direction;
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null) {
            View currentView = absFrameController.getCurrentView();
            LJI(absFrameController.getPreviousView());
            LJI(currentView);
            LJI(absFrameController.getNextView());
            int i2 = this.d;
            if (i2 != 4 && i2 != 5) {
                currentView.offsetLeftAndRight(-currentView.getLeft());
            } else {
                if (this.readerTurnPageDelegate.LJIJJLI != Direction.NEXT && iFrameChange.LIZIZ) {
                    currentView.offsetTopAndBottom(-currentView.getTop());
                }
                AbsFrameController controller = getController();
                if (controller != null && controller.getNextPageData() == null && (currentPageData = controller.getCurrentPageData()) != null) {
                    View currentView2 = this.mController.getCurrentView();
                    int measuredHeight = getMeasuredHeight();
                    int desireHeight = currentPageData.getDesireHeight(controller.a, measuredHeight);
                    if (desireHeight >= 0 && currentView2.getTop() + desireHeight < measuredHeight) {
                        currentView2.offsetTopAndBottom(measuredHeight - desireHeight);
                    }
                }
            }
            this.readerTurnPageDelegate.LJ();
            ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
            if (readerTurnPageDelegate.LIZIZ == 4 && readerTurnPageDelegate.LJI.getStartY() != 0 && readerTurnPageDelegate.LJI.getFinalY() != readerTurnPageDelegate.LJI.getStartY()) {
                if (readerTurnPageDelegate.LJI.getFinalY() < readerTurnPageDelegate.LJI.getStartY()) {
                    z = true;
                } else {
                    z = false;
                }
                ReaderTurnPageHost readerTurnPageHost = readerTurnPageDelegate.LIZ;
                if (z) {
                    direction = Direction.NEXT;
                } else {
                    direction = Direction.PREVIOUS;
                }
                if (readerTurnPageHost.isOperationBlocked(direction).getThird().booleanValue()) {
                    readerTurnPageDelegate.LJJIJIIJIL();
                }
            }
            C2216871Bis c2216871Bis = readerTurnPageDelegate.LJJIII;
            if (c2216871Bis != null && !c2216871Bis.LIZIZ.isFinished()) {
                readerTurnPageDelegate.LJJIII.getClass();
            }
            setChildrenDrawingCacheEnabled(false);
            absFrameController.dispatchCurrentSelected(iFrameChange);
            AbsFrameController absFrameController2 = this.mController;
            if (absFrameController2 != null && (readerClient = absFrameController2.a) != null && !ReaderUtils.LIZLLL(readerClient.getReaderConfig().getPageTurnMode()) && (verticalConfig = readerClient.getReaderConfig().getVerticalConfig()) != null && verticalConfig.compressLayout) {
                View currentView3 = this.mController.getCurrentView();
                View previousView = this.mController.getPreviousView();
                View nextView = this.mController.getNextView();
                float measuredHeight2 = currentView3.getMeasuredHeight();
                float measuredHeight3 = previousView.getMeasuredHeight();
                float measuredHeight4 = nextView.getMeasuredHeight();
                if (measuredHeight2 > 0.0f && measuredHeight3 > 0.0f && measuredHeight4 > 0.0f) {
                    if (measuredHeight2 + measuredHeight3 >= getMeasuredHeight() && measuredHeight2 + measuredHeight4 >= getMeasuredHeight() && measuredHeight3 + measuredHeight4 >= getMeasuredHeight()) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    int i3 = i ^ 1;
                    LJIIJ();
                    IReaderMonitor readerMonitor = readerClient.getReaderMonitor();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", i3);
                        readerMonitor.LIZ("reader_empty_screen", jSONObject, null, null);
                    } catch (JSONException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            if (isLayoutRequested()) {
                LJIILIIL();
            }
            LJIIL();
            if (!isLayoutRequested()) {
                requestLayout();
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        this.readerTurnPageDelegate.LJJIJ(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.pager.FramePager.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(final Canvas canvas) {
        int i;
        ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
        Runnable runnable = new Runnable() { // from class: X.1Biz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*android.view.ViewGroup*/.dispatchDraw(canvas);
            }
        };
        if (readerTurnPageDelegate.LIZIZ == 1 && readerTurnPageDelegate.LJIL && readerTurnPageDelegate.LJIIJJI != null && canvas != null && readerTurnPageDelegate.LIZ.getCurrentView() != null) {
            readerTurnPageDelegate.LJIJI();
            View currentView = readerTurnPageDelegate.LIZ.getCurrentView();
            if (readerTurnPageDelegate.LJIIJJI == readerTurnPageDelegate.LIZ.getCurrentView()) {
                currentView = readerTurnPageDelegate.LIZ.getNextView();
            }
            C2217061BjB c2217061BjBLJIIL = readerTurnPageDelegate.LJIIL();
            float f = c2217061BjBLJIIL.LJJIJ;
            float f2 = c2217061BjBLJIIL.LJIIJ;
            float f3 = 2;
            float f4 = (f + f2) / f3;
            float f5 = c2217061BjBLJIIL.LJJIJIIJI;
            float f6 = c2217061BjBLJIIL.LJIIJJI;
            float f7 = (f5 + f6) / f3;
            PointF pointF = c2217061BjBLJIIL.LIZLLL;
            float f8 = f6 - f7;
            float f9 = f2 - f4;
            pointF.x = f4 - ((f8 * f8) / f9);
            pointF.y = f6;
            PointF pointF2 = c2217061BjBLJIIL.LJII;
            pointF2.x = f2;
            if (f8 == 0.0f) {
                pointF2.y = f7 - ((f9 * f9) / 0.1f);
            } else {
                pointF2.y = f7 - ((f9 * f9) / f8);
            }
            PointF pointF3 = c2217061BjBLJIIL.LIZJ;
            float f10 = pointF.x;
            float f11 = f10 - ((f2 - f10) / f3);
            pointF3.x = f11;
            pointF3.y = f6;
            float f12 = 0;
            if (f > f12) {
                float f13 = c2217061BjBLJIIL.LIZ;
                if (f < f13) {
                    if (f11 >= f12) {
                        if (f11 > f13) {
                        }
                    } else {
                        pointF3.x = f13 - f11;
                    }
                    float fAbs = Math.abs(f2 - f);
                    float fAbs2 = Math.abs(c2217061BjBLJIIL.LJIIJ - ((c2217061BjBLJIIL.LIZ * fAbs) / c2217061BjBLJIIL.LIZJ.x));
                    c2217061BjBLJIIL.LJJIJ = fAbs2;
                    float fAbs3 = Math.abs(c2217061BjBLJIIL.LJIIJJI - ((Math.abs(c2217061BjBLJIIL.LJIIJ - fAbs2) * Math.abs(c2217061BjBLJIIL.LJIIJJI - c2217061BjBLJIIL.LJJIJIIJI)) / fAbs));
                    c2217061BjBLJIIL.LJJIJIIJI = fAbs3;
                    float f14 = c2217061BjBLJIIL.LJJIJ;
                    float f15 = c2217061BjBLJIIL.LJIIJ;
                    float f16 = (f14 + f15) / f3;
                    float f17 = c2217061BjBLJIIL.LJIIJJI;
                    float f18 = (fAbs3 + f17) / f3;
                    PointF pointF4 = c2217061BjBLJIIL.LIZLLL;
                    float f19 = f17 - f18;
                    float f20 = f15 - f16;
                    pointF4.x = f16 - ((f19 * f19) / f20);
                    pointF4.y = f17;
                    PointF pointF5 = c2217061BjBLJIIL.LJII;
                    pointF5.x = f15;
                    if (f19 == 0.0f) {
                        pointF5.y = f18 - ((f20 * f20) / 0.1f);
                    } else {
                        pointF5.y = f18 - ((f20 * f20) / f19);
                    }
                    PointF pointF6 = c2217061BjBLJIIL.LIZJ;
                    float f21 = pointF4.x;
                    pointF6.x = f21 - ((f15 - f21) / f3);
                }
            }
            PointF pointF7 = c2217061BjBLJIIL.LJI;
            pointF7.x = c2217061BjBLJIIL.LJIIJ;
            float f22 = c2217061BjBLJIIL.LJII.y;
            pointF7.y = f22 - ((c2217061BjBLJIIL.LJIIJJI - f22) / f3);
            c2217061BjBLJIIL.LJIILIIL = (float) Math.hypot(c2217061BjBLJIIL.LJJIJ - r3, c2217061BjBLJIIL.LJJIJIIJI - r1);
            c2217061BjBLJIIL.LJFF = C2217061BjB.LIZJ(new PointF(c2217061BjBLJIIL.LJJIJ, c2217061BjBLJIIL.LJJIJIIJI), c2217061BjBLJIIL.LIZLLL, c2217061BjBLJIIL.LIZJ, c2217061BjBLJIIL.LJI);
            PointF pointFLIZJ = C2217061BjB.LIZJ(new PointF(c2217061BjBLJIIL.LJJIJ, c2217061BjBLJIIL.LJJIJIIJI), c2217061BjBLJIIL.LJII, c2217061BjBLJIIL.LIZJ, c2217061BjBLJIIL.LJI);
            c2217061BjBLJIIL.LJIIIZ = pointFLIZJ;
            PointF pointF8 = c2217061BjBLJIIL.LJ;
            PointF pointF9 = c2217061BjBLJIIL.LIZJ;
            float f23 = pointF9.x;
            PointF pointF10 = c2217061BjBLJIIL.LIZLLL;
            float f24 = f23 + (pointF10.x * f3);
            PointF pointF11 = c2217061BjBLJIIL.LJFF;
            float f25 = 4;
            pointF8.x = (f24 + pointF11.x) / f25;
            pointF8.y = (((pointF10.y * f3) + pointF9.y) + pointF11.y) / f25;
            PointF pointF12 = c2217061BjBLJIIL.LJIIIIZZ;
            PointF pointF13 = c2217061BjBLJIIL.LJI;
            float f26 = pointF13.x;
            PointF pointF14 = c2217061BjBLJIIL.LJII;
            pointF12.x = ((f26 + (pointF14.x * f3)) + pointFLIZJ.x) / f25;
            pointF12.y = (((f3 * pointF14.y) + pointF13.y) + pointFLIZJ.y) / f25;
            readerTurnPageDelegate.LJIILL.LIZ(canvas, currentView, readerTurnPageDelegate.LJIIJJI, readerTurnPageDelegate.LJIIL());
        } else {
            runnable.run();
        }
        if (readerTurnPageDelegate.LIZIZ == 2 && readerTurnPageDelegate.LJIIJJI != null) {
            if (readerTurnPageDelegate.LJIIIZ == null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{0, readerTurnPageDelegate.LJIIIIZZ.LIZJ});
                readerTurnPageDelegate.LJIIIZ = gradientDrawable;
                gradientDrawable.setGradientType(0);
            }
            int right = readerTurnPageDelegate.LJIIJJI.getRight();
            readerTurnPageDelegate.LJIIIZ.setBounds(right, 0, readerTurnPageDelegate.LJIIJ + right, readerTurnPageDelegate.LIZ.getMeasuredHeight());
            readerTurnPageDelegate.LJIIIZ.draw(canvas);
        }
        AbsFrameController absFrameController = this.mController;
        if (absFrameController != null && ((i = this.d) == 4 || i == 5)) {
            this.j.LJIILJJIL(canvas, absFrameController.getPreviousPageData(), this.f8157m, this.mController.getPreviousView().getTop());
            this.j.LJIILJJIL(canvas, this.mController.getCurrentPageData(), this.f8157m, this.mController.getCurrentView().getTop());
            this.j.LJIILJJIL(canvas, this.mController.getNextPageData(), this.f8157m, this.mController.getNextView().getTop());
        }
        int i2 = this.d;
        if ((i2 == 4 || i2 == 5) && this.n) {
            drawTopBar(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.pager.FramePager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0239  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 1213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.pager.FramePager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void log(String str, Object... objArr) {
        LJIIJ();
    }

    public FramePager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LJIILIIL();
    }

    public final int LJIIIZ(int i, View view) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2) == view) {
                return i2;
            }
        }
        return i;
    }

    public final void LJIJ(boolean z, PageChange pageChange) {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController == null) {
            return;
        }
        if (z) {
            ReaderLog.op("滑动到下一页.", new Object[0]);
            absFrameController.updateToNext(pageChange);
        } else {
            ReaderLog.op("滑动到上一页.", new Object[0]);
            absFrameController.updateToPrevious(pageChange);
        }
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onProgressChange(float f, boolean z) {
        if (z) {
            return;
        }
        Iterator<OnHorizontalScrollListener> it = this.onHorizontalScrollListenerList.iterator();
        while (it.hasNext()) {
            it.next().onScrollProgress(f);
        }
    }

    public final boolean LJIILLIIL(View view, PointF pointF) {
        view.getGlobalVisibleRect(this.s);
        if (this.s.contains((int) pointF.x, (int) pointF.y)) {
            pointF.y -= view.getTop();
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        AbsFrameController absFrameController = this.mController;
        if (absFrameController == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        int i3 = this.d;
        if (i3 != 2 && i3 != 1) {
            return super.getChildDrawingOrder(i, i2);
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return super.getChildDrawingOrder(i, i2);
                }
                return LJIIIZ(i2, absFrameController.getPreviousView());
            }
            return LJIIIZ(i2, absFrameController.getCurrentView());
        }
        return LJIIIZ(i2, absFrameController.getNextView());
    }

    public final boolean LJIILL(PointF pointF, MotionEvent motionEvent) {
        boolean z = true;
        if (this.l != null && motionEvent.getAction() != 0) {
            if (this.j.LJIIJJI == 3) {
                z = false;
            }
            LJIIIIZZ(pointF);
            boolean zDispatchTouchEvent = this.l.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointF.x, pointF.y, motionEvent.getMetaState()), this.mController.a, z);
            if (zDispatchTouchEvent && this.j.LJ(motionEvent)) {
                QmiHandler.removeCallbacksAndMessages2(this.j.LJJ, null);
            }
            return zDispatchTouchEvent;
        }
        if (motionEvent.getAction() != 0 || this.mController == null) {
            return false;
        }
        IDragonPage iDragonPageLJIIIIZZ = LJIIIIZZ(pointF);
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointF.x, pointF.y, motionEvent.getMetaState());
        if (iDragonPageLJIIIIZZ != null && iDragonPageLJIIIIZZ.dispatchTouchEvent(motionEventObtain, this.mController.getClient(), true)) {
            this.l = iDragonPageLJIIIIZZ;
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onOffsetChange(int i, boolean z) {
        int i2;
        IDragonPage nextPageData;
        if (!z) {
            return;
        }
        Iterator<OnVerticalScrollListener> it = this.onVerticalScrollListenerList.iterator();
        while (it.hasNext()) {
            it.next().onScroll(i);
        }
        if (getCurrentView() != null && getCurrentView().getTop() <= 0 && getCurrentView().getBottom() >= 0) {
            i2 = -getCurrentView().getTop();
            nextPageData = getController().getCurrentPageData();
        } else if (getPreviousView() != null && getPreviousView().getTop() <= 0 && getPreviousView().getBottom() >= 0) {
            i2 = -getPreviousView().getTop();
            nextPageData = getController().getPreviousPageData();
        } else if (getNextView() != null && getNextView().getTop() <= 0 && getNextView().getBottom() >= 0) {
            i2 = -getNextView().getTop();
            nextPageData = getController().getNextPageData();
        } else {
            return;
        }
        if (nextPageData != null && nextPageData.getPosition() >= 0 && i2 >= 0) {
            nextPageData.getPosition();
            nextPageData.getParentChapter().LIZ();
            Iterator it2 = ((ArrayList) this.q).iterator();
            while (it2.hasNext()) {
                ((InterfaceC2217041Bj9) it2.next()).LIZ();
            }
        }
    }

    public final boolean LJIILJJIL(boolean z, C2216581BiP c2216581BiP) {
        boolean zHasPrevious;
        Direction direction;
        boolean z2 = c2216581BiP.LIZJ;
        boolean z3 = c2216581BiP.LIZIZ;
        boolean z4 = c2216581BiP.LIZLLL;
        int i = c2216581BiP.LJ;
        AbsFrameController absFrameController = this.mController;
        if (absFrameController == null) {
            return false;
        }
        if (z2) {
            if (z) {
                direction = Direction.NEXT;
            } else {
                direction = Direction.PREVIOUS;
            }
            Triple<Object, Direction, Boolean> tripleIsOperationBlocked = absFrameController.isOperationBlocked(direction);
            if (tripleIsOperationBlocked.getThird().booleanValue()) {
                this.mController.getClient().getRawDataObservable().dispatch(new TurnPageBlockArgs(tripleIsOperationBlocked.getFirst()));
                return false;
            }
        }
        if (z3) {
            this.r = c2216581BiP;
            if (z) {
                ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate = this.readerTurnPageDelegate;
                readerTurnPageDelegate.LJJIIJZLJL = false;
                int i2 = readerTurnPageDelegate.LIZIZ;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    if (z4) {
                                        readerTurnPageDelegate.LJIILLIIL(i, true);
                                    } else {
                                        readerTurnPageDelegate.LJIIZILJ(-readerTurnPageDelegate.LJI.LIZJ, true);
                                    }
                                }
                            } else {
                                C2216871Bis c2216871Bis = readerTurnPageDelegate.LJJIII;
                                if (c2216871Bis != null && c2216871Bis.LIZIZ()) {
                                    c2216871Bis.LIZLLL.getClass();
                                }
                                if (z4) {
                                    readerTurnPageDelegate.LJIILLIIL(i, true);
                                } else {
                                    readerTurnPageDelegate.LJIIZILJ(-readerTurnPageDelegate.LJI.LIZJ, true);
                                }
                            }
                        } else {
                            readerTurnPageDelegate.LIZ.getCurrentView().offsetLeftAndRight(-1);
                            readerTurnPageDelegate.LJIILL((-readerTurnPageDelegate.LJ) / 2);
                            readerTurnPageDelegate.LJ();
                        }
                    } else {
                        readerTurnPageDelegate.LJIIIIZZ(-1, true);
                        readerTurnPageDelegate.LJIILJJIL((-readerTurnPageDelegate.LJ) / 2);
                        readerTurnPageDelegate.LJ();
                    }
                } else {
                    readerTurnPageDelegate.LJIJI();
                    PointF pointF = readerTurnPageDelegate.LJII;
                    if (!readerTurnPageDelegate.LJJ) {
                        pointF.x = readerTurnPageDelegate.LIZ.getMeasuredWidth() * 0.9f;
                        pointF.y = readerTurnPageDelegate.LIZ.getMeasuredHeight() * 0.6f;
                        readerTurnPageDelegate.LIZ.log("next touch point 没有初始化, fixPoint = %s", pointF);
                    } else if (pointF.y < readerTurnPageDelegate.LIZ.getMeasuredHeight() / 3.0f) {
                        pointF.x = readerTurnPageDelegate.LIZ.getMeasuredWidth() * 0.9f;
                        pointF.y = readerTurnPageDelegate.LJFF * 3;
                    } else if (pointF.y > (readerTurnPageDelegate.LIZ.getMeasuredHeight() * 2) / 3.0f) {
                        pointF.x = (readerTurnPageDelegate.LIZ.getMeasuredWidth() * 2) / 3.0f;
                        pointF.y = readerTurnPageDelegate.LIZ.getMeasuredHeight() - (readerTurnPageDelegate.LJFF * 3);
                    }
                    PointF pointF2 = readerTurnPageDelegate.LJII;
                    float f = pointF2.x;
                    float f2 = pointF2.y;
                    C2217061BjB c2217061BjBLJIIL = readerTurnPageDelegate.LJIIL();
                    c2217061BjBLJIIL.LJJIIZ = f;
                    c2217061BjBLJIIL.LJJIIZI = f2;
                    readerTurnPageDelegate.LJIIL().LIZ(f, f2);
                    float f3 = f - 1.0f;
                    float f4 = f2 - 1.0f;
                    float f5 = (-readerTurnPageDelegate.LJ) / 2.0f;
                    if (!readerTurnPageDelegate.LJI.isFinished()) {
                        readerTurnPageDelegate.LJJIJIIJIL();
                        readerTurnPageDelegate.LJIIJJI = null;
                        readerTurnPageDelegate.LJIL = false;
                        readerTurnPageDelegate.LJFF();
                        ViewCompat.postInvalidateOnAnimation(readerTurnPageDelegate.LIZ);
                    }
                    readerTurnPageDelegate.LJJIIJ(f3, f4);
                    readerTurnPageDelegate.LJIJ(f3, f4, f5, 0.0f);
                }
            } else {
                ReaderTurnPageDelegate<FramePager> readerTurnPageDelegate2 = this.readerTurnPageDelegate;
                readerTurnPageDelegate2.LJJIIJZLJL = false;
                int i3 = readerTurnPageDelegate2.LIZIZ;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 == 5) {
                                    if (z4) {
                                        readerTurnPageDelegate2.LJIILLIIL(i, false);
                                    } else {
                                        readerTurnPageDelegate2.LJIIZILJ(readerTurnPageDelegate2.LJI.LIZJ, true);
                                    }
                                }
                            } else {
                                C2216871Bis c2216871Bis2 = readerTurnPageDelegate2.LJJIII;
                                if (c2216871Bis2 != null && c2216871Bis2.LIZIZ()) {
                                    c2216871Bis2.LIZLLL.getClass();
                                }
                                if (z4) {
                                    readerTurnPageDelegate2.LJIILLIIL(i, false);
                                } else {
                                    readerTurnPageDelegate2.LJIIZILJ(readerTurnPageDelegate2.LJI.LIZJ, true);
                                }
                            }
                        } else {
                            readerTurnPageDelegate2.LIZ.getCurrentView().offsetLeftAndRight(1);
                            readerTurnPageDelegate2.LJIILL(readerTurnPageDelegate2.LJ / 2);
                            readerTurnPageDelegate2.LJ();
                        }
                    } else {
                        readerTurnPageDelegate2.LJIIIIZZ(1, true);
                        readerTurnPageDelegate2.LJIILJJIL(readerTurnPageDelegate2.LJ / 2);
                        readerTurnPageDelegate2.LJ();
                    }
                } else {
                    readerTurnPageDelegate2.LJIJI();
                    PointF pointF3 = readerTurnPageDelegate2.LJII;
                    if (!readerTurnPageDelegate2.LJJ) {
                        readerTurnPageDelegate2.LIZ.log("previous touch point 没有初始化", new Object[0]);
                        pointF3.x = readerTurnPageDelegate2.LJFF * 3;
                        pointF3.y = readerTurnPageDelegate2.LIZ.getMeasuredHeight() / 2.0f;
                    }
                    PointF pointF4 = readerTurnPageDelegate2.LJII;
                    float f6 = pointF4.x;
                    float f7 = pointF4.y;
                    C2217061BjB c2217061BjBLJIIL2 = readerTurnPageDelegate2.LJIIL();
                    c2217061BjBLJIIL2.LJJIIZ = f6;
                    c2217061BjBLJIIL2.LJJIIZI = f7;
                    readerTurnPageDelegate2.LJIIL().LIZ(f6, f7);
                    float f8 = f6 + 1.0f;
                    float f9 = f7 + 1.0f;
                    float f10 = readerTurnPageDelegate2.LJ / 2.0f;
                    if (!readerTurnPageDelegate2.LJI.isFinished()) {
                        readerTurnPageDelegate2.LJJIJIIJIL();
                        readerTurnPageDelegate2.LJIIJJI = null;
                        readerTurnPageDelegate2.LJIL = false;
                        readerTurnPageDelegate2.LJFF();
                        ViewCompat.postInvalidateOnAnimation(readerTurnPageDelegate2.LIZ);
                    }
                    readerTurnPageDelegate2.LJJIIJ(f8, f9);
                    readerTurnPageDelegate2.LJIJ(f8, f9, f10, 0.0f);
                }
            }
            if (c2216581BiP.LIZLLL) {
                this.o = false;
            }
            return true;
        }
        AbsFrameController absFrameController2 = this.mController;
        if (z) {
            zHasPrevious = absFrameController2.hasNext();
        } else {
            zHasPrevious = absFrameController2.hasPrevious();
        }
        if (zHasPrevious) {
            PageChange pageChange = c2216581BiP.LIZ;
            pageChange.LIZIZ = true;
            LJIJ(z, pageChange);
            return true;
        }
        this.mController.onFinalPageReached();
        return true;
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onFlingChange(int i, int i2, boolean z) {
        if (!z) {
            return;
        }
        Iterator<OnVerticalScrollListener> it = this.onVerticalScrollListenerList.iterator();
        while (it.hasNext()) {
            it.next().onFling(i, i2);
        }
    }

    @Override // com.dragon.reader.lib.pager.ReaderTurnPageHost
    public final void onOffsetChange(View view, int i, boolean z) {
        if (z && (view instanceof PageViewLayout)) {
            PageViewLayout pageViewLayout = (PageViewLayout) view;
            pageViewLayout.LIZ();
            Iterator<OnVerticalScrollListener> it = this.onVerticalScrollListenerList.iterator();
            while (it.hasNext()) {
                it.next().onScroll(pageViewLayout, i);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.1Bj5] */
    public FramePager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new PointF();
        this.c = new ArrayList();
        this.d = 3;
        this.topBarPaint = new Paint();
        this.h = -1;
        this.f8157m = new Paint(1);
        this.n = true;
        this.o = true;
        this.p = new C2216401Bi7(this);
        this.onVerticalScrollListenerList = new ConcurrentLinkedQueue<>();
        this.onHorizontalScrollListenerList = new ArrayList();
        this.q = new ArrayList();
        this.r = new C2216581BiP();
        this.s = new Rect();
        setChildrenDrawingOrderEnabled(true);
        this.readerTurnPageDelegate = new ReaderTurnPageDelegate<>(this);
        this.e = new ACListenerS43S0100000_6(this, 351);
        this.mTitleMarginStart = ReaderUtils.dp2px(context, 24);
        this.mTitleMarginTop = ReaderUtils.dp2px(context, 15);
        this.g = (int) ReaderUtils.LJI(context, 14.0f);
        this.i = new C2216861Bir(this);
        this.j = new MarkingHelper(getContext(), this);
        this.k = new Object() { // from class: X.1Bj5
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LJIIL();
    }
}
