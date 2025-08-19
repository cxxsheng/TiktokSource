package com.bytedance.bdp.app.miniapp.reader.ui.flip_container.impl;

import X.AbstractC2222311Bre;
import X.AbstractC2222411Bro;
import X.AbstractC2222631BsA;
import X.C0XNL;
import X.C188G;
import X.C20521915Bu;
import X.C2220501Boj;
import X.C2222321Brf;
import X.InterfaceC2222301Brd;
import X.InterfaceC2222531Bs0;
import X.InterfaceC2222581Bs5;
import X.InterfaceC2222611Bs8;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.ui.flip_container.FlipContainerType;
import com.bytedance.bdp.app.miniapp.reader.ui.flip_container.impl.AbsHorizontalFlipContainer;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.LoadingReaderPage;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content.ChapterContentReaderPage;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public abstract class AbsHorizontalFlipContainer extends FrameLayout implements InterfaceC2222301Brd {
    public final InterfaceC2222531Bs0 a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public final float h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7419m;
    public boolean n;
    public boolean o;
    public boolean p;
    public AbstractC2222311Bre q;
    public AbstractC2222311Bre r;
    public AbstractC2222311Bre s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7420t;
    public boolean u;
    public long v;
    public final ConcurrentLinkedDeque<AbstractC2222311Bre> w;
    public final ConcurrentLinkedDeque<AbstractC2222311Bre> x;

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ();

    public abstract void LJIIJ();

    public abstract void LJIIJJI();

    public abstract /* synthetic */ C2220501Boj getConfig();

    public abstract /* synthetic */ InterfaceC2222581Bs5 getPageFactory();

    public abstract /* synthetic */ boolean getShouldAutoInit();

    public abstract /* synthetic */ FlipContainerType getType();

    public final ConcurrentLinkedDeque<AbstractC2222311Bre> getBackCacheStack() {
        return this.w;
    }

    public final AbstractC2222311Bre getCurPage() {
        return this.q;
    }

    public final int getCurrentAnimDirection() {
        return this.l;
    }

    public final boolean getCurrentHasNext() {
        return this.f7419m;
    }

    public final boolean getCurrentHasPrevious() {
        return this.n;
    }

    @Override // X.InterfaceC2222301Brd
    public AbstractC2222311Bre getCurrentPage() {
        return this.q;
    }

    public final boolean getCurrentScrollNextAllowed() {
        return this.o;
    }

    public final boolean getCurrentScrollPreviousAllowed() {
        return this.p;
    }

    public final ConcurrentLinkedDeque<AbstractC2222311Bre> getForwardCacheStack() {
        return this.x;
    }

    public final long getLastScrollTimestamp() {
        return this.v;
    }

    public final float getLastTouchPointX() {
        return this.f;
    }

    public final float getLastTouchPointY() {
        return this.g;
    }

    public InterfaceC2222531Bs0 getListener() {
        return this.a;
    }

    public final float getMoveSlop() {
        return this.h;
    }

    public final boolean getMoveSlopReached() {
        return this.i;
    }

    public final AbstractC2222311Bre getNextPage() {
        return this.r;
    }

    public final AbstractC2222311Bre getPreviousPage() {
        return this.s;
    }

    public final float getStartPointX() {
        return this.b;
    }

    public final float getStartPointY() {
        return this.c;
    }

    public final float getTouchPointX() {
        return this.d;
    }

    public final float getTouchPointY() {
        return this.e;
    }

    private final Scroller getScroller() {
        return (Scroller) this.f7420t.getValue();
    }

    public final boolean LJFF() {
        if (this.u && System.currentTimeMillis() - this.v > 500) {
            LJIJI();
        }
        return this.u;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (getScroller().computeScrollOffset()) {
            float currX = getScroller().getCurrX();
            float currY = getScroller().getCurrY();
            this.f = this.d;
            this.g = this.e;
            this.d = currX;
            this.e = currY;
            LJIIJJI();
            invalidate();
            return;
        }
        if (!this.u) {
            return;
        }
        LJIIIIZZ();
        LJIJI();
    }

    public final void LJIJI() {
        AbstractC2222411Bro abstractC2222411Bro;
        AbstractC2222311Bre abstractC2222311Bre;
        boolean z = false;
        this.u = false;
        BdpLogger.i("AbsHorizontalFlipContainer", "stopScroll");
        AbstractC2222311Bre abstractC2222311Bre2 = this.q;
        if (abstractC2222311Bre2 instanceof AbstractC2222411Bro) {
            if ((abstractC2222311Bre2 instanceof AbstractC2222411Bro) && (abstractC2222411Bro = (AbstractC2222411Bro) abstractC2222311Bre2) != null && abstractC2222411Bro.LJIILL() && (abstractC2222311Bre = this.q) != null && abstractC2222311Bre.LJI()) {
                z = true;
            }
            InterfaceC2222531Bs0 listener = getListener();
            AbstractC2222311Bre abstractC2222311Bre3 = this.q;
            Intrinsics.checkNotNull(abstractC2222311Bre3, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
            listener.LIZLLL((AbstractC2222411Bro) abstractC2222311Bre3, z);
        }
        postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC2222311Bre LJIIL() {
        if (!this.w.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("poolBackPage, backCacheStackSize=");
            sb.append(this.w.size());
            BdpLogger.d("AbsHorizontalFlipContainer", StringBuilderCache.release(sb));
            return (AbstractC2222311Bre) C188G.LIZ(this.w);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("poolBackPage, backCacheStackSize=");
        sb2.append(this.w.size());
        sb2.append(", no cache, create new");
        BdpLogger.d("AbsHorizontalFlipContainer", StringBuilderCache.release(sb2));
        if (this.q instanceof AbstractC2222411Bro) {
            InterfaceC2222581Bs5 pageFactory = getPageFactory();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            AbstractC2222311Bre abstractC2222311Bre = this.q;
            Intrinsics.checkNotNull(abstractC2222311Bre);
            String contentId = abstractC2222311Bre.getContentId();
            AbstractC2222311Bre abstractC2222311Bre2 = this.q;
            Intrinsics.checkNotNull(abstractC2222311Bre2);
            Iterator it = CollectionsKt___CollectionsKt.reversed(pageFactory.LIZJ(context, contentId, abstractC2222311Bre2.getIndexOfContent().LIZ(), false, getListener(), false)).iterator();
            while (it.hasNext()) {
                this.w.addFirst(it.next());
            }
            if (!this.w.isEmpty()) {
                return (AbstractC2222311Bre) C188G.LIZ(this.w);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC2222311Bre LJIILIIL() {
        if (!this.x.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("poolForwardPage, forwardCacheStackSize=");
            sb.append(this.x.size());
            BdpLogger.d("AbsHorizontalFlipContainer", StringBuilderCache.release(sb));
            return (AbstractC2222311Bre) C188G.LIZ(this.x);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("poolForwardPage, forwardCacheStackSize=");
        sb2.append(this.x.size());
        sb2.append(", no cache, create new");
        BdpLogger.d("AbsHorizontalFlipContainer", StringBuilderCache.release(sb2));
        if (this.q instanceof AbstractC2222411Bro) {
            InterfaceC2222581Bs5 pageFactory = getPageFactory();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            AbstractC2222311Bre abstractC2222311Bre = this.q;
            Intrinsics.checkNotNull(abstractC2222311Bre);
            String contentId = abstractC2222311Bre.getContentId();
            AbstractC2222311Bre abstractC2222311Bre2 = this.q;
            Intrinsics.checkNotNull(abstractC2222311Bre2);
            Iterator<T> it = pageFactory.LIZLLL(context, contentId, abstractC2222311Bre2.getIndexOfContent().LIZ(), false, getListener(), false).iterator();
            while (it.hasNext()) {
                this.x.addFirst(it.next());
            }
            if (!this.x.isEmpty()) {
                return (AbstractC2222311Bre) C188G.LIZ(this.x);
            }
            return null;
        }
        return null;
    }

    public final void setCancel(boolean z) {
        this.k = z;
    }

    public final void setCurPage(AbstractC2222311Bre abstractC2222311Bre) {
        this.q = abstractC2222311Bre;
    }

    public final void setCurrentAnimDirection(int i) {
        this.l = i;
    }

    public final void setCurrentHasNext(boolean z) {
        this.f7419m = z;
    }

    public final void setCurrentHasPrevious(boolean z) {
        this.n = z;
    }

    public final void setCurrentScrollNextAllowed(boolean z) {
        this.o = z;
    }

    public final void setCurrentScrollPreviousAllowed(boolean z) {
        this.p = z;
    }

    public final void setLastScrollTimestamp(long j) {
        this.v = j;
    }

    public final void setLastTouchPointX(float f) {
        this.f = f;
    }

    public final void setLastTouchPointY(float f) {
        this.g = f;
    }

    public final void setMoveSlopReached(boolean z) {
        this.i = z;
    }

    public final void setMoved(boolean z) {
        this.j = z;
    }

    public final void setNextPage(AbstractC2222311Bre abstractC2222311Bre) {
        this.r = abstractC2222311Bre;
    }

    public final void setPreviousPage(AbstractC2222311Bre abstractC2222311Bre) {
        this.s = abstractC2222311Bre;
    }

    public final void setScrolling(boolean z) {
        this.u = z;
    }

    public final void setStartPointX(float f) {
        this.b = f;
    }

    public final void setStartPointY(float f) {
        this.c = f;
    }

    public final void setTouchPointX(float f) {
        this.d = f;
    }

    public final void setTouchPointY(float f) {
        this.e = f;
    }

    @Override // X.InterfaceC2222301Brd
    public final boolean LJ(String contentId) {
        AbstractC2222311Bre abstractC2222311BreLJIIL;
        String contentId2;
        AbstractC2222311Bre abstractC2222311BreLJIILIIL;
        String contentId3;
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        AbstractC2222311Bre abstractC2222311Bre = this.q;
        String contentId4 = null;
        if (abstractC2222311Bre instanceof LoadingReaderPage) {
            if (abstractC2222311Bre != null) {
                contentId3 = abstractC2222311Bre.getContentId();
            } else {
                contentId3 = null;
            }
            if (Intrinsics.areEqual(contentId3, contentId)) {
                AbstractC2222311Bre abstractC2222311Bre2 = this.q;
                Intrinsics.checkNotNull(abstractC2222311Bre2);
                String contentId5 = abstractC2222311Bre2.getContentId();
                AbstractC2222311Bre abstractC2222311Bre3 = this.q;
                Intrinsics.checkNotNull(abstractC2222311Bre3);
                LJIILJJIL(contentId5, abstractC2222311Bre3.getIndexOfContent(), false);
                return true;
            }
        }
        AbstractC2222311Bre abstractC2222311Bre4 = this.r;
        if (abstractC2222311Bre4 instanceof LoadingReaderPage) {
            if (abstractC2222311Bre4 != null) {
                contentId2 = abstractC2222311Bre4.getContentId();
            } else {
                contentId2 = null;
            }
            if (Intrinsics.areEqual(contentId2, contentId) && (abstractC2222311BreLJIILIIL = LJIILIIL()) != null) {
                LJIILLIIL(abstractC2222311BreLJIILIIL, false);
                return true;
            }
        }
        AbstractC2222311Bre abstractC2222311Bre5 = this.s;
        if (abstractC2222311Bre5 instanceof LoadingReaderPage) {
            if (abstractC2222311Bre5 != null) {
                contentId4 = abstractC2222311Bre5.getContentId();
            }
            if (Intrinsics.areEqual(contentId4, contentId) && (abstractC2222311BreLJIIL = LJIIL()) != null) {
                LJIIZILJ(abstractC2222311BreLJIIL, false);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                onTouchEvent(motionEvent);
            } else {
                float x = motionEvent.getX() - this.b;
                float y = motionEvent.getY() - this.c;
                if ((x * x) + (y * y) > this.h) {
                    zOnInterceptTouchEvent = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInterceptTouchEvent: moveSlopReached, deltaX=");
                    sb.append(x);
                    sb.append(", deltaY=");
                    sb.append(y);
                    BdpLogger.i("AbsHorizontalFlipContainer", StringBuilderCache.release(sb));
                }
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.AbsHorizontalFlipContainer", "com_bytedance_bdp_app_miniapp_reader_ui_flip_container_impl_AbsHorizontalFlipContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(AbstractC2222311Bre page) {
        String contentId;
        AbstractC2222631BsA indexOfContent;
        C2222321Brf c2222321Brf;
        AbstractC2222631BsA indexOfContent2;
        C2222321Brf c2222321Brf2;
        Intrinsics.checkNotNullParameter(page, "page");
        if (this.w.size() > 10) {
            AbstractC2222311Bre abstractC2222311BreRemoveFirst = this.w.removeFirst();
            if (abstractC2222311BreRemoveFirst != null) {
                C20521915Bu.LIZ(abstractC2222311BreRemoveFirst);
            }
            Iterator<AbstractC2222311Bre> it = this.w.iterator();
            while (it.hasNext()) {
                AbstractC2222311Bre next = it.next();
                if (abstractC2222311BreRemoveFirst != null && (contentId = abstractC2222311BreRemoveFirst.getContentId()) != null && contentId.equals(next.getContentId())) {
                    Integer numValueOf = null;
                    if (abstractC2222311BreRemoveFirst != null) {
                        indexOfContent = abstractC2222311BreRemoveFirst.getIndexOfContent();
                    } else {
                        indexOfContent = null;
                    }
                    if ((indexOfContent instanceof C2222321Brf) && (c2222321Brf = (C2222321Brf) indexOfContent) != null) {
                        Integer numValueOf2 = Integer.valueOf(c2222321Brf.LIZIZ);
                        if (next != null) {
                            indexOfContent2 = next.getIndexOfContent();
                        } else {
                            indexOfContent2 = null;
                        }
                        if ((indexOfContent2 instanceof C2222321Brf) && (c2222321Brf2 = (C2222321Brf) indexOfContent2) != null) {
                            numValueOf = Integer.valueOf(c2222321Brf2.LIZIZ);
                        }
                        if (numValueOf2.equals(numValueOf)) {
                            C20521915Bu.LIZ(next);
                            this.w.remove(next);
                        }
                    }
                }
            }
        }
        C20521915Bu.LIZ(page);
        this.w.addLast(page);
    }

    public final void LJII(AbstractC2222311Bre page) {
        String contentId;
        AbstractC2222631BsA indexOfContent;
        C2222321Brf c2222321Brf;
        AbstractC2222631BsA indexOfContent2;
        C2222321Brf c2222321Brf2;
        Intrinsics.checkNotNullParameter(page, "page");
        if (this.x.size() > 10) {
            AbstractC2222311Bre abstractC2222311BreRemoveFirst = this.x.removeFirst();
            if (abstractC2222311BreRemoveFirst != null) {
                C20521915Bu.LIZ(abstractC2222311BreRemoveFirst);
            }
            Iterator<AbstractC2222311Bre> it = this.x.iterator();
            while (it.hasNext()) {
                AbstractC2222311Bre next = it.next();
                if (abstractC2222311BreRemoveFirst != null && (contentId = abstractC2222311BreRemoveFirst.getContentId()) != null && contentId.equals(next.getContentId())) {
                    Integer numValueOf = null;
                    if (abstractC2222311BreRemoveFirst != null) {
                        indexOfContent = abstractC2222311BreRemoveFirst.getIndexOfContent();
                    } else {
                        indexOfContent = null;
                    }
                    if ((indexOfContent instanceof C2222321Brf) && (c2222321Brf = (C2222321Brf) indexOfContent) != null) {
                        Integer numValueOf2 = Integer.valueOf(c2222321Brf.LIZIZ);
                        if (next != null) {
                            indexOfContent2 = next.getIndexOfContent();
                        } else {
                            indexOfContent2 = null;
                        }
                        if ((indexOfContent2 instanceof C2222321Brf) && (c2222321Brf2 = (C2222321Brf) indexOfContent2) != null) {
                            numValueOf = Integer.valueOf(c2222321Brf2.LIZIZ);
                        }
                        if (numValueOf2.equals(numValueOf)) {
                            C20521915Bu.LIZ(next);
                            this.x.remove(next);
                        }
                    }
                }
            }
        }
        C20521915Bu.LIZ(page);
        this.x.addLast(page);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.ui.flip_container.impl.AbsHorizontalFlipContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        getChildCount();
    }

    @Override // X.InterfaceC2222301Brd
    public final void LIZ(String contentId, C2222321Brf indexOfContent) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(indexOfContent, "indexOfContent");
        LJIILJJIL(contentId, indexOfContent, true);
    }

    public final void LJIILLIIL(AbstractC2222311Bre newPage, boolean z) {
        Intrinsics.checkNotNullParameter(newPage, "newPage");
        if (!z) {
            AbstractC2222311Bre abstractC2222311Bre = this.r;
            if (abstractC2222311Bre != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, abstractC2222311Bre);
            }
            C20521915Bu.LIZ(newPage);
        }
        this.r = newPage;
        addView(newPage);
    }

    public final void LJIIZILJ(AbstractC2222311Bre newPage, boolean z) {
        Intrinsics.checkNotNullParameter(newPage, "newPage");
        if (!z) {
            AbstractC2222311Bre abstractC2222311Bre = this.s;
            if (abstractC2222311Bre != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, abstractC2222311Bre);
            }
            C20521915Bu.LIZ(this.s);
        }
        this.s = newPage;
        addView(newPage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsHorizontalFlipContainer(Context context, InterfaceC2222531Bs0 listener) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.o = true;
        this.p = true;
        this.f7420t = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(context, 40));
        this.w = new ConcurrentLinkedDeque<>();
        this.x = new ConcurrentLinkedDeque<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.h = scaledTouchSlop * scaledTouchSlop;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1BrY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AbsHorizontalFlipContainer, width=");
                sb.append(this.a.getWidth());
                sb.append(", height=");
                sb.append(this.a.getHeight());
                BdpLogger.i("ReaderSize", StringBuilderCache.release(sb));
                if (this.a.getShouldAutoInit()) {
                    this.a.LJIILJJIL(null, null, false);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILJJIL(String str, AbstractC2222631BsA abstractC2222631BsA, final boolean z) {
        List<AbstractC2222311Bre> listLIZ;
        AbstractC2222311Bre abstractC2222311Bre;
        boolean z2 = false;
        if (str != null && abstractC2222631BsA != null) {
            InterfaceC2222581Bs5 pageFactory = getPageFactory();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            listLIZ = pageFactory.LJFF(context, str, abstractC2222631BsA, false, getListener(), true, z);
        } else {
            InterfaceC2222581Bs5 pageFactory2 = getPageFactory();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            listLIZ = pageFactory2.LIZ(context2, false, getListener());
        }
        if (listLIZ.isEmpty()) {
            BdpLogger.e("AbsHorizontalFlipContainer", "pages is empty, return");
        } else {
            this.x.clear();
            this.w.clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                this.x.addFirst(it.next());
            }
            AbstractC2222311Bre abstractC2222311Bre2 = (AbstractC2222311Bre) C188G.LIZ(this.x);
            if (abstractC2222311Bre2 != null) {
                AbstractC2222311Bre abstractC2222311Bre3 = this.q;
                if (abstractC2222311Bre3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, abstractC2222311Bre3);
                }
                C20521915Bu.LIZ(abstractC2222311Bre2);
                this.q = abstractC2222311Bre2;
                addView(abstractC2222311Bre2);
                if (this.q instanceof ChapterContentReaderPage) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Brq
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() throws JSONException {
                            int childCount;
                            View childAt;
                            AbstractC2222311Bre curPage = this.a.getCurPage();
                            if (curPage != null) {
                                childCount = curPage.getChildCount();
                            } else {
                                childCount = 0;
                            }
                            IntRange intRangeUntil = RangesKt___RangesKt.until(0, childCount);
                            AbsHorizontalFlipContainer absHorizontalFlipContainer = this.a;
                            long j = jCurrentTimeMillis;
                            boolean z3 = z;
                            Iterator<Integer> it2 = intRangeUntil.iterator();
                            while (it2.hasNext()) {
                                int iNextInt = ((IntIterator) it2).nextInt();
                                AbstractC2222311Bre curPage2 = absHorizontalFlipContainer.getCurPage();
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                if (curPage2 != null) {
                                    childAt = curPage2.getChildAt(iNextInt);
                                } else {
                                    childAt = null;
                                }
                                if (childAt instanceof C1095904Ag) {
                                    Rect rect = new Rect();
                                    childAt.getGlobalVisibleRect(rect);
                                    int iWidth = rect.width();
                                    int iHeight = rect.height();
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("sensitive_word_detect", z3);
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.AbsHorizontalFlipContainer$detectLCPElement$globalLayoutListener$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    if (iWidth > 0 && iHeight > 0) {
                                        absHorizontalFlipContainer.getListener().LIZ(ReaderEventListener.ViewType.Text, j, iWidth, iHeight, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    }
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                        }
                    });
                }
            }
            AbstractC2222311Bre abstractC2222311BreLJIILIIL = LJIILIIL();
            if (abstractC2222311BreLJIILIIL != null) {
                LJIILLIIL(abstractC2222311BreLJIILIIL, false);
            }
            AbstractC2222311Bre abstractC2222311BreLJIIL = LJIIL();
            if (abstractC2222311BreLJIIL != null) {
                LJIIZILJ(abstractC2222311BreLJIIL, false);
            }
        }
        AbstractC2222311Bre abstractC2222311Bre4 = this.q;
        if (abstractC2222311Bre4 instanceof AbstractC2222411Bro) {
            AbstractC2222411Bro abstractC2222411Bro = (AbstractC2222411Bro) abstractC2222311Bre4;
            if (abstractC2222411Bro != null && abstractC2222411Bro.LJIILL() && (abstractC2222311Bre = this.q) != null && abstractC2222311Bre.LJI()) {
                z2 = true;
            }
            InterfaceC2222531Bs0 listener = getListener();
            AbstractC2222311Bre abstractC2222311Bre5 = this.q;
            Intrinsics.checkNotNull(abstractC2222311Bre5, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
            listener.LIZLLL((AbstractC2222411Bro) abstractC2222311Bre5, z2);
        }
    }

    @Override // X.InterfaceC2222301Brd
    public final boolean LIZJ(UUID uuid, String event, JSONObject jSONObject) {
        UUID uuid2;
        UUID uuid3;
        InterfaceC2222611Bs8 interfaceC2222611Bs8;
        InterfaceC2222611Bs8 interfaceC2222611Bs82;
        InterfaceC2222611Bs8 interfaceC2222611Bs83;
        InterfaceC2222611Bs8 interfaceC2222611Bs84;
        InterfaceC2222611Bs8 interfaceC2222611Bs85;
        InterfaceC2222611Bs8 interfaceC2222611Bs86;
        boolean z;
        InterfaceC2222611Bs8 interfaceC2222611Bs87;
        InterfaceC2222611Bs8 interfaceC2222611Bs88;
        InterfaceC2222611Bs8 interfaceC2222611Bs89;
        Intrinsics.checkNotNullParameter(event, "event");
        UUID uuid4 = null;
        if (uuid == null) {
            ViewParent viewParent = this.q;
            if ((viewParent instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs89 = (InterfaceC2222611Bs8) viewParent) != null && interfaceC2222611Bs89.LIZ(event, jSONObject)) {
                z = true;
            } else {
                z = false;
            }
            ViewParent viewParent2 = this.s;
            if ((viewParent2 instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs88 = (InterfaceC2222611Bs8) viewParent2) != null && interfaceC2222611Bs88.LIZ(event, jSONObject)) {
                z = true;
            }
            ViewParent viewParent3 = this.r;
            if ((viewParent3 instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs87 = (InterfaceC2222611Bs8) viewParent3) != null && interfaceC2222611Bs87.LIZ(event, jSONObject)) {
                z = true;
            }
            ConcurrentLinkedDeque<AbstractC2222311Bre> concurrentLinkedDeque = this.x;
            ArrayList arrayList = new ArrayList();
            Iterator<AbstractC2222311Bre> it = concurrentLinkedDeque.iterator();
            while (it.hasNext()) {
                AbstractC2222311Bre next = it.next();
                if (next instanceof InterfaceC2222611Bs8) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((InterfaceC2222611Bs8) it2.next()).LIZ(event, jSONObject)) {
                    z = true;
                }
            }
            ConcurrentLinkedDeque<AbstractC2222311Bre> concurrentLinkedDeque2 = this.w;
            ArrayList arrayList2 = new ArrayList();
            Iterator<AbstractC2222311Bre> it3 = concurrentLinkedDeque2.iterator();
            while (it3.hasNext()) {
                AbstractC2222311Bre next2 = it3.next();
                if (next2 instanceof InterfaceC2222611Bs8) {
                    arrayList2.add(next2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                if (((InterfaceC2222611Bs8) it4.next()).LIZ(event, jSONObject)) {
                    z = true;
                }
            }
            BdpLogger.i("AbsHorizontalFlipContainer", "sendPageElementEvent event=" + event + ", uuid=" + uuid + ", res=" + z);
            return z;
        }
        ViewParent viewParent4 = this.q;
        if ((viewParent4 instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs86 = (InterfaceC2222611Bs8) viewParent4) != null) {
            uuid2 = interfaceC2222611Bs86.getUuid();
        } else {
            uuid2 = null;
        }
        if (Intrinsics.areEqual(uuid2, uuid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPageElementEvent to curPage event=");
            sb.append(event);
            sb.append(", uuid=");
            sb.append(uuid);
            BdpLogger.i("AbsHorizontalFlipContainer", StringBuilderCache.release(sb));
            ViewParent viewParent5 = this.q;
            if (!(viewParent5 instanceof InterfaceC2222611Bs8) || (interfaceC2222611Bs85 = (InterfaceC2222611Bs8) viewParent5) == null) {
                return false;
            }
            return interfaceC2222611Bs85.LIZ(event, jSONObject);
        }
        ViewParent viewParent6 = this.s;
        if ((viewParent6 instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs84 = (InterfaceC2222611Bs8) viewParent6) != null) {
            uuid3 = interfaceC2222611Bs84.getUuid();
        } else {
            uuid3 = null;
        }
        if (Intrinsics.areEqual(uuid3, uuid)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendPageElementEvent to previousPage event=");
            sb2.append(event);
            sb2.append(", uuid=");
            sb2.append(uuid);
            BdpLogger.i("AbsHorizontalFlipContainer", StringBuilderCache.release(sb2));
            ViewParent viewParent7 = this.s;
            if (!(viewParent7 instanceof InterfaceC2222611Bs8) || (interfaceC2222611Bs83 = (InterfaceC2222611Bs8) viewParent7) == null) {
                return false;
            }
            return interfaceC2222611Bs83.LIZ(event, jSONObject);
        }
        ViewParent viewParent8 = this.r;
        if ((viewParent8 instanceof InterfaceC2222611Bs8) && (interfaceC2222611Bs82 = (InterfaceC2222611Bs8) viewParent8) != null) {
            uuid4 = interfaceC2222611Bs82.getUuid();
        }
        if (Intrinsics.areEqual(uuid4, uuid)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sendPageElementEvent to nextPage event=");
            sb3.append(event);
            sb3.append(", uuid=");
            sb3.append(uuid);
            BdpLogger.i("AbsHorizontalFlipContainer", StringBuilderCache.release(sb3));
            ViewParent viewParent9 = this.r;
            if (!(viewParent9 instanceof InterfaceC2222611Bs8) || (interfaceC2222611Bs8 = (InterfaceC2222611Bs8) viewParent9) == null) {
                return false;
            }
            return interfaceC2222611Bs8.LIZ(event, jSONObject);
        }
        ConcurrentLinkedDeque<AbstractC2222311Bre> concurrentLinkedDeque3 = this.x;
        ArrayList arrayList3 = new ArrayList();
        Iterator<AbstractC2222311Bre> it5 = concurrentLinkedDeque3.iterator();
        while (it5.hasNext()) {
            AbstractC2222311Bre next3 = it5.next();
            if (next3 instanceof InterfaceC2222611Bs8) {
                arrayList3.add(next3);
            }
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            InterfaceC2222611Bs8 interfaceC2222611Bs810 = (InterfaceC2222611Bs8) it6.next();
            if (Intrinsics.areEqual(interfaceC2222611Bs810.getUuid(), uuid)) {
                boolean zLIZ = interfaceC2222611Bs810.LIZ(event, jSONObject);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("sendPageElementEvent event=");
                sb4.append(event);
                sb4.append(", uuid=");
                sb4.append(uuid);
                sb4.append(" res=");
                sb4.append(zLIZ);
                BdpLogger.i("AbsHorizontalFlipContainer", StringBuilderCache.release(sb4));
                return zLIZ;
            }
        }
        ConcurrentLinkedDeque<AbstractC2222311Bre> concurrentLinkedDeque4 = this.w;
        ArrayList arrayList4 = new ArrayList();
        Iterator<AbstractC2222311Bre> it7 = concurrentLinkedDeque4.iterator();
        while (it7.hasNext()) {
            AbstractC2222311Bre next4 = it7.next();
            if (next4 instanceof InterfaceC2222611Bs8) {
                arrayList4.add(next4);
            }
        }
        Iterator it8 = arrayList4.iterator();
        while (it8.hasNext()) {
            InterfaceC2222611Bs8 interfaceC2222611Bs811 = (InterfaceC2222611Bs8) it8.next();
            if (Intrinsics.areEqual(interfaceC2222611Bs811.getUuid(), uuid)) {
                boolean zLIZ2 = interfaceC2222611Bs811.LIZ(event, jSONObject);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("sendPageElementEvent event=");
                sb5.append(event);
                sb5.append(", uuid=");
                sb5.append(uuid);
                sb5.append(" res=");
                sb5.append(zLIZ2);
                BdpLogger.i("AbsHorizontalFlipContainer", StringBuilderCache.release(sb5));
                return zLIZ2;
            }
        }
        BdpLogger.e("ScrollVerticalFlipContainer", "sendPageElementEvent event=" + event + ", uuid=" + uuid + " failed");
        return false;
    }

    public final void LJIJ(int i, int i2, int i3, int i4) {
        int iAbs;
        if (i3 != 0) {
            iAbs = (CameraPositionSearchWaitTime.DEFAULT * Math.abs(i3)) / getWidth();
        } else {
            iAbs = (CameraPositionSearchWaitTime.DEFAULT * Math.abs(i4)) / getHeight();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startScroll, startX=");
        sb.append(i);
        sb.append(", startY=");
        sb.append(i2);
        sb.append(", dx=");
        sb.append(i3);
        sb.append(", dy=");
        sb.append(i4);
        sb.append(", duration=");
        sb.append(iAbs);
        BdpLogger.i("AbsHorizontalFlipContainer", StringBuilderCache.release(sb));
        getScroller().startScroll(i, i2, i3, i4, iAbs);
        this.u = true;
        this.v = System.currentTimeMillis();
        invalidate();
    }
}
