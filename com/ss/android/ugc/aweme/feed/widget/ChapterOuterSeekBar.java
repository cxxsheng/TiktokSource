package com.ss.android.ugc.aweme.feed.widget;

import X.C0XNL;
import X.C834670Why;
import X.InterfaceC2335508yk;
import X.RunnableC928103dE;
import Y.AComparatorS72S0000000_19;
import Y.AUListenerS205S0100000_20;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.experiment.MarqueeDrawWasteOptV1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS8S0000001_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ChapterOuterSeekBar extends FrameLayout {
    public static final int v = ViewConfiguration.getDoubleTapTimeout();
    public float a;
    public final Lazy b;
    public final List<C834670Why> c;
    public final List<ChapterBean> d;
    public final List<Pair<Float, String>> e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public int j;
    public float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f10136m;
    public final Paint n;
    public final Paint o;
    public boolean p;
    public float q;
    public final int r;
    public InterfaceC2335508yk s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super Context, ? extends View> f10137t;
    public Function1<? super Context, Integer> u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChapterOuterSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final InterfaceC2335508yk getClickListener() {
        return this.s;
    }

    private final int getHeightWithoutPadding() {
        return (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop();
    }

    private final int getWidthWithoutPadding() {
        return (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
    }

    public final void clearChapterList() {
        ((ArrayList) this.d).clear();
        LIZIZ();
    }

    public final LinearLayout getLlChapterContainer() {
        return (LinearLayout) this.b.getValue();
    }

    private final int getPureChapterSpaceWidth() {
        return getWidthWithoutPadding() - ((((ArrayList) this.c).size() - 1) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final void LIZ() {
        Float fValueOf;
        if (((ArrayList) this.d).isEmpty()) {
            return;
        }
        ChapterBean chapterBean = (ChapterBean) CollectionsKt___CollectionsKt.firstOrNull((List) this.d);
        Float fValueOf2 = null;
        if (chapterBean != null) {
            fValueOf = Float.valueOf(chapterBean.LIZ);
        } else {
            fValueOf = null;
        }
        int i = 0;
        if (fValueOf != null && !Intrinsics.areEqual(fValueOf, 0.0f)) {
            float fFloatValue = fValueOf.floatValue() * getPureChapterSpaceWidth();
            View view = (View) CollectionsKt___CollectionsKt.first((List) this.c);
            view.getLayoutParams().width = (int) fFloatValue;
            view.requestLayout();
            for (ChapterBean chapterBean2 : this.d) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ChapterBean chapterBean3 = chapterBean2;
                if (i > 0) {
                    ((View) ((ArrayList) this.c).get(i)).getLayoutParams().width = (int) ((chapterBean3.LIZ - ((ChapterBean) ((ArrayList) this.d).get(i - 1)).LIZ) * getPureChapterSpaceWidth());
                    ((View) ((ArrayList) this.c).get(i)).requestLayout();
                }
                i = i2;
            }
        } else {
            ChapterBean chapterBean4 = (ChapterBean) CollectionsKt___CollectionsKt.firstOrNull((List) this.d);
            if (chapterBean4 != null) {
                fValueOf2 = Float.valueOf(chapterBean4.LIZ);
            }
            if (Intrinsics.areEqual(fValueOf2, 0.0f)) {
                for (ChapterBean chapterBean5 : this.d) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ChapterBean chapterBean6 = chapterBean5;
                    if (i > 0) {
                        int i4 = i - 1;
                        ((View) ((ArrayList) this.c).get(i4)).getLayoutParams().width = (int) ((chapterBean6.LIZ - ((ChapterBean) ((ArrayList) this.d).get(i4)).LIZ) * getPureChapterSpaceWidth());
                        ((View) ((ArrayList) this.c).get(i4)).requestLayout();
                    }
                    i = i3;
                }
            }
        }
        ((View) CollectionsKt___CollectionsKt.last((List) this.c)).getLayoutParams().width = (int) ((1 - ((ChapterBean) CollectionsKt___CollectionsKt.last((List) this.d)).LIZ) * getPureChapterSpaceWidth());
        ((View) CollectionsKt___CollectionsKt.last((List) this.c)).requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar.LIZIZ():void");
    }

    public final void setClickListener(InterfaceC2335508yk interfaceC2335508yk) {
        this.s = interfaceC2335508yk;
    }

    public final void setFromPortrait(boolean z) {
        this.i = z;
    }

    private final void setCurProgress(float f) {
        this.a = f;
        invalidate();
    }

    public final void setGapViewFetcher(Function1<? super Context, ? extends View> gapViewFetcher) {
        Intrinsics.checkNotNullParameter(gapViewFetcher, "gapViewFetcher");
        this.f10137t = gapViewFetcher;
    }

    public final void setMarqueeViewTextColorFetcher(Function1<? super Context, Integer> color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.u = color;
    }

    public final void removeChapterPoint(float f) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.d, (Function1) new ALambdaS8S0000001_19(f, 1));
        LIZIZ();
    }

    public final void setProgressColor(int i) {
        this.n.setColor(i);
        invalidate();
    }

    public final void setThumbVisible(boolean z) {
        this.h = z;
        TimonTransmit.android_view_View_post(this, new RunnableC928103dE(z, this));
    }

    public final void LIZLLL(String str) {
        if (str != null) {
            try {
                this.n.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.cha79", "ucha5col", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.n.setColor(this.l);
    }

    public final void updateChapterList(List<ChapterBean> _chapterList) {
        Intrinsics.checkNotNullParameter(_chapterList, "_chapterList");
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(_chapterList);
        LIZIZ();
    }

    public final void LJ(Aweme aweme) {
        List<ChapterInfo> moreChapterList;
        Video video;
        Integer numValueOf;
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null && (video = aweme.getVideo()) != null && (numValueOf = Integer.valueOf(video.getDuration())) != null && numValueOf.intValue() > 0) {
            this.j = numValueOf.intValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(moreChapterList, 10));
            Iterator<T> it = moreChapterList.iterator();
            while (it.hasNext()) {
                float fIntValue = r3.timestamp / numValueOf.intValue();
                String str = ((ChapterInfo) it.next()).desc;
                if (str == null) {
                    str = "";
                }
                arrayList.add(new ChapterBean(fIntValue, str));
            }
            updateChapterList(arrayList);
        }
    }

    public final void LJFF(Aweme aweme) {
        List<ChapterBarColorInfo> list;
        Video video;
        Integer numValueOf;
        ((ArrayList) this.e).clear();
        if (aweme != null && (list = aweme.chapterBarColor) != null && (video = aweme.getVideo()) != null && (numValueOf = Integer.valueOf(video.getDuration())) != null && numValueOf.intValue() > 0) {
            this.f = Integer.MIN_VALUE;
            List<Pair<Float, String>> list2 = this.e;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ChapterBarColorInfo chapterBarColorInfo : list) {
                Float fValueOf = Float.valueOf(chapterBarColorInfo.timestamp / numValueOf.intValue());
                String str = chapterBarColorInfo.color;
                if (str == null) {
                    str = "";
                }
                arrayList.add(new Pair(fValueOf, str));
            }
            ((ArrayList) list2).addAll(arrayList);
        }
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDrawForeground(canvas);
        if (this.h) {
            float widthWithoutPadding = ((this.a / 10000.0f) * getWidthWithoutPadding()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 18;
            canvas.drawRoundRect(widthWithoutPadding, 0.0f, widthWithoutPadding + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), getHeightWithoutPadding() + 0.0f, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), this.o);
        }
    }

    public final void LIZJ(int i) {
        int i2;
        if (this.g != i && i >= 0 && i < ((ArrayList) this.c).size()) {
            Iterator it = ((ArrayList) this.c).iterator();
            while (it.hasNext()) {
                ((C834670Why) it.next()).LIZ();
            }
            C834670Why c834670Why = (C834670Why) ((ArrayList) this.c).get(i);
            if (c834670Why.getMeasuredWidth() != 0) {
                if (c834670Why.l > (c834670Why.getMeasuredWidth() - c834670Why.getPaddingLeft()) - c834670Why.getPaddingRight() && (i2 = c834670Why.g) != 0) {
                    if (i2 == 2) {
                        c834670Why.e = 0.0f;
                        c834670Why.h = 0L;
                    }
                    c834670Why.g = 0;
                    if (MarqueeDrawWasteOptV1.LIZIZ()) {
                        c834670Why.invalidate();
                    } else {
                        c834670Why.f2378m.removeAllUpdateListeners();
                        c834670Why.f2378m.addUpdateListener(new AUListenerS205S0100000_20(c834670Why, 66));
                        if (c834670Why.getContext() instanceof FragmentActivity) {
                            Context context = c834670Why.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            ((ComponentActivity) context).getLifecycle().addObserver(c834670Why.o);
                        }
                        c834670Why.f2378m.setDuration(1000L);
                        c834670Why.f2378m.setRepeatMode(1);
                        c834670Why.f2378m.setRepeatCount(-1);
                        c834670Why.f2378m.start();
                    }
                }
            }
            this.g = i;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.h) {
            float measuredHeight = (getMeasuredHeight() - r4) / 2.0f;
            canvas.drawRect(0.0f, measuredHeight, getMeasuredWidth(), measuredHeight + (getMeasuredHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), this.f10136m);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.f10136m);
        }
        if (this.h) {
            int measuredHeight2 = getMeasuredHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float measuredHeight3 = (getMeasuredHeight() - measuredHeight2) / 2.0f;
            float widthWithoutPadding = (this.a / 10000.0f) * getWidthWithoutPadding();
            canvas.drawRect(0.0f, measuredHeight3, widthWithoutPadding, measuredHeight3 + measuredHeight2, this.n);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drawProgress: ");
            sb.append(widthWithoutPadding);
            StringBuilderCache.release(sb);
            return;
        }
        float widthWithoutPadding2 = (this.a / 10000.0f) * getWidthWithoutPadding();
        canvas.drawRect(0.0f, 0.0f, widthWithoutPadding2, getMeasuredHeight(), this.n);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("drawProgress: ");
        sb2.append(widthWithoutPadding2);
        StringBuilderCache.release(sb2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (this.s == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            if (numValueOf.intValue() == 0) {
                this.q = motionEvent.getX();
            } else {
                boolean z = false;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 2) {
                        if (this.p) {
                            this.p = false;
                        } else if (Math.abs(motionEvent.getX() - this.q) > this.r && this.q != -1.0f) {
                            this.p = true;
                        }
                    } else if (numValueOf.intValue() == 1) {
                        this.q = -1.0f;
                        if (this.p) {
                            this.p = false;
                        } else if (!NoDoubleClickUtils.LIZ(this, v)) {
                            if (!Float.isNaN(motionEvent.getX()) && !Float.isNaN(motionEvent.getY())) {
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(motionEvent.getX());
                                MathKt__MathJVMKt.roundToInt(motionEvent.getY());
                                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                                if (width > 0) {
                                    float f = (iRoundToInt / width) * 100;
                                    if (f < this.a) {
                                        z = true;
                                    }
                                    setProgress(f);
                                    InterfaceC2335508yk interfaceC2335508yk = this.s;
                                    if (interfaceC2335508yk != null) {
                                        interfaceC2335508yk.LIZ(f, z);
                                    }
                                }
                            }
                        }
                    } else if (numValueOf.intValue() == 3) {
                        this.q = -1.0f;
                        this.p = false;
                    }
                }
                zOnTouchEvent = false;
            }
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.cha79", "com_ss_android_ugc_aweme_feed_widget_ChapterOuterSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        if (r7.f != (((java.util.ArrayList) r7.e).size() - 1)) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProgress(float r8) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar.setProgress(float):void");
    }

    /* loaded from: classes13.dex */
    public static final class ChapterBean {
        public final float LIZ;
        public final String LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ChapterBean) {
                return CheckNpe.checkEqual(((ChapterBean) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ChapterOuterSeekBar$ChapterBean:%s,%s", LIZ());
        }

        public ChapterBean(float f, String chapterText) {
            Intrinsics.checkNotNullParameter(chapterText, "chapterText");
            this.LIZ = f;
            this.LIZIZ = chapterText;
        }
    }

    public final void updateChapterItem(int i, ChapterBean chapterBean) {
        Intrinsics.checkNotNullParameter(chapterBean, "chapterBean");
        if (i >= 0 && i < ((ArrayList) this.d).size()) {
            ((ArrayList) this.d).set(i, chapterBean);
            LIZIZ();
        }
    }

    public final void addChapterPoint(float f, String chapterText) {
        Intrinsics.checkNotNullParameter(chapterText, "chapterText");
        if (f >= 0.0f && f < 1.0f) {
            Iterator it = ((ArrayList) this.d).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ChapterBean) it.next()).LIZ == f) {
                    if (i != -1) {
                        return;
                    }
                } else {
                    i++;
                }
            }
            ((ArrayList) this.d).add(new ChapterBean(f, chapterText));
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS72S0000000_19(35));
            }
            LIZIZ();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChapterOuterSeekBar(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 403));
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = Integer.MIN_VALUE;
        this.g = -2;
        this.l = ViewExtentionKt.getResToColor(R.color.__res_0x7f06068e);
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.f10136m = paint;
        Paint paint2 = new Paint();
        paint2.setColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f060078));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        this.n = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
        this.o = paint3;
        this.q = -1.0f;
        setWillNotDraw(false);
        LinearLayout llChapterContainer = getLlChapterContainer();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 16;
        addView(llChapterContainer, -1, layoutParams);
        this.r = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f10137t = AFLambdaS353S0000000_1.get$arr$(282);
        this.u = AFLambdaS353S0000000_1.get$arr$(283);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZIZ();
        TimonTransmit.android_view_View_post(this, new RunnableC928103dE(this.h, this));
    }
}
