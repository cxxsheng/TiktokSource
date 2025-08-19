package com.ss.android.ugc.aweme.shortvideo.edit.chapter.view;

import X.C04BA;
import X.C0LYO;
import X.C0LYP;
import X.C0LYQ;
import X.C0SW1;
import X.C0SYK;
import X.C0XNL;
import X.C10942049p;
import X.C1115310f1K;
import X.C1878750ysg;
import X.C1878760ysh;
import X.C1993207kd;
import X.C548350LVu;
import X.C721520SBv;
import X.C759160TjT;
import X.InterfaceC1881140ywX;
import X.InterfaceC1881150ywY;
import X.RunnableC1881130ywW;
import X.ViewOnTouchListenerC1897510zMw;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterAsyncV2Experiment;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1022S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class FrameHorizontalScrollView extends HorizontalScrollView implements C0LYP {
    public ViewOnTouchListenerC1897510zMw a;
    public final C0LYO b;
    public final RunnableC1881130ywW c;
    public C1878750ysg d;
    public VideoFrameCache e;
    public int f;
    public InterfaceC1881150ywY g;
    public final Function3<? super String, ? super Integer, ? super Long, Bitmap> h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final InterfaceC1881140ywX l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f12424m;

    public final InterfaceC1881150ywY getFrameScrollListener() {
        return this.g;
    }

    @Override // X.C0LYP
    public final void LIZ() {
        C1878750ysg c1878750ysg = this.d;
        if (c1878750ysg != null) {
            c1878750ysg.postInvalidate();
        }
    }

    @Override // X.C0LYP
    public int getCurScrollX() {
        return getScrollX();
    }

    @Override // X.C0LYP
    public C1993207kd getFrameData() {
        float pxPerMs;
        int frameWidth;
        C1878750ysg c1878750ysg = this.d;
        if (c1878750ysg != null) {
            pxPerMs = c1878750ysg.getPxPerMs();
        } else {
            pxPerMs = 1.0f;
        }
        C1878750ysg c1878750ysg2 = this.d;
        if (c1878750ysg2 != null) {
            frameWidth = c1878750ysg2.getFrameWidth();
        } else {
            frameWidth = 0;
        }
        return new C1993207kd(pxPerMs, frameWidth);
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopScroll touchScrollToIdle=");
        sb.append(this.j);
        C1115310f1K.LIZ("FrameHorizontalScrollView", StringBuilderCache.release(sb));
        if (this.j) {
            fling(0);
            this.j = false;
            TimonTransmit.android_view_View_removeCallbacks(this, this.c);
            this.c.run();
        }
    }

    public final long getCurTimePosition() {
        long jFloor;
        ViewOnTouchListenerC1897510zMw viewOnTouchListenerC1897510zMw;
        if (this.d != null) {
            jFloor = (long) Math.floor(getScrollX() / r0.getPxPerMs());
        } else {
            jFloor = 0;
        }
        if ((this.l instanceof C10942049p) && (viewOnTouchListenerC1897510zMw = this.a) != null) {
            viewOnTouchListenerC1897510zMw.c = jFloor;
        }
        return jFloor;
    }

    public final void setFrameScrollListener(InterfaceC1881150ywY interfaceC1881150ywY) {
        this.g = interfaceC1881150ywY;
    }

    public final void LIZJ(long j) {
        float pxPerMs;
        if (this.k) {
            return;
        }
        float f = j;
        C1878750ysg c1878750ysg = this.d;
        if (c1878750ysg != null) {
            pxPerMs = c1878750ysg.getPxPerMs();
        } else {
            pxPerMs = 0.0f;
        }
        int i = (int) (f * pxPerMs);
        if (getScrollX() != i) {
            this.i = false;
            scrollTo(i, 0);
        }
    }

    public final void LJ(List<Long> chapters) {
        Intrinsics.checkNotNullParameter(chapters, "chapters");
        if (((ArrayList) chapters).isEmpty()) {
            Object obj = this.l;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            C759160TjT.LIZIZ((View) obj);
        } else {
            Object obj2 = this.l;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.view.View");
            C759160TjT.LJ((View) obj2);
        }
        this.l.LIZ(chapters);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.k = false;
                TimonTransmit.android_view_View_removeCallbacks(this, this.c);
                TimonTransmit.android_view_View_postDelayed(this, this.c, 30L);
            }
        } else {
            this.j = true;
            this.i = true;
            this.k = true;
            TimonTransmit.android_view_View_removeCallbacks(this, this.c);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.v.FrameHorizontalScrollView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_view_FrameHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FrameHorizontalScrollView(Context context, AttributeSet attributeSet) {
        InterfaceC1881140ywX c10942049p;
        ViewGroup frameLayout;
        super(context, attributeSet);
        this.b = new C0LYO(this);
        this.c = new RunnableC1881130ywW(this);
        int iLIZJ = C0SW1.LIZJ(C0SYK.LIZ()) / 2;
        this.h = new ALambdaS1022S0100000_37(this, 2);
        this.i = true;
        if (SmartChapterAsyncV2Experiment.LIZ()) {
            c10942049p = new C10942049p(getContext());
        } else {
            final Context context2 = getContext();
            final AttributeSet attributeSet2 = null;
            c10942049p = new C04BA(context2, attributeSet2) { // from class: X.04BB
                public int k;
                public final Paint l;

                @Override // X.C04BA, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.v.VideoChapterIndicationView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_view_VideoChapterIndicationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // X.C04BA, android.view.View
                public final void onMeasure(int i, int i2) {
                    super.onMeasure(i, i2);
                    this.k = getMeasuredHeight() / 2;
                    this.l.setStrokeWidth(getMeasuredHeight());
                }

                {
                    Paint paint = new Paint(1);
                    this.l = paint;
                    setBgLineColor$tools_creative_camera_edit_release(654311423);
                    setBgLineHeight$tools_creative_camera_edit_release(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    paint.setColor(-1);
                    paint.setStyle(Paint.Style.FILL);
                }

                @Override // X.C04BA
                public final void LIZIZ(Canvas canvas, List<Integer> chapters) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(chapters, "chapters");
                    Iterator<Integer> it = chapters.iterator();
                    while (it.hasNext()) {
                        canvas.drawCircle(it.next().intValue(), getBgLineHeight$tools_creative_camera_edit_release(), this.k, this.l);
                    }
                }
            };
        }
        this.l = c10942049p;
        if (SmartChapterAsyncV2Experiment.LIZ()) {
            frameLayout = new FrameLayout(getContext());
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(1);
            frameLayout = linearLayout;
        }
        this.f12424m = frameLayout;
        setHorizontalScrollBarEnabled(false);
        addView(frameLayout, 0, new FrameLayout.LayoutParams(-2, -1));
        frameLayout.setPadding(iLIZJ, 0, iLIZJ, 0);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
    }

    public final void LIZIZ(List<? extends NLETrackSlot> slots, int i, VideoFrameCache frameCache) {
        long totalDuration;
        long jLIZLLL;
        NLEResType nLEResTypeLJIIIIZZ;
        boolean z;
        Intrinsics.checkNotNullParameter(slots, "slots");
        Intrinsics.checkNotNullParameter(frameCache, "frameCache");
        C0LYO c0lyo = this.b;
        c0lyo.getClass();
        c0lyo.c = slots;
        if (this.d == null) {
            C1878750ysg c1878750ysg = new C1878750ysg(getContext());
            c1878750ysg.setFrameFetcher(this.h);
            if (SmartChapterAsyncV2Experiment.LIZ()) {
                float f = 74;
                this.f12424m.addView(c1878750ysg, 0, new FrameLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 16));
                Object obj = this.l;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 16);
                this.f12424m.addView((View) obj, layoutParams);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ViewOnTouchListenerC1897510zMw viewOnTouchListenerC1897510zMw = new ViewOnTouchListenerC1897510zMw(context);
                this.a = viewOnTouchListenerC1897510zMw;
                this.f12424m.addView(viewOnTouchListenerC1897510zMw, layoutParams);
            } else {
                this.f12424m.addView(c1878750ysg, 0, new FrameLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                ViewGroup viewGroup = this.f12424m;
                Object obj2 = this.l;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.view.View");
                viewGroup.addView((View) obj2, 1, layoutParams2);
            }
            this.d = c1878750ysg;
        }
        C1878750ysg c1878750ysg2 = this.d;
        long totalDuration2 = 0;
        if (c1878750ysg2 != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(slots, 10));
            Iterator<T> it = slots.iterator();
            while (true) {
                if (it.hasNext()) {
                    NLETrackSlot nLETrackSlot = (NLETrackSlot) it.next();
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                    if (nLESegmentVideoDynamicCast == null) {
                        break;
                    }
                    long timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart();
                    long duration = nLESegmentVideoDynamicCast.getDuration();
                    float fLIZ = C721520SBv.LIZ(nLESegmentVideoDynamicCast);
                    NLESegmentTransition nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL();
                    if (nLESegmentTransitionLJJJLL != null && nLESegmentTransitionLJJJLL.LIZJ()) {
                        jLIZLLL = nLESegmentTransitionLJJJLL.LIZLLL();
                    } else {
                        jLIZLLL = 0;
                    }
                    String strLIZJ = C548350LVu.LIZJ(nLETrackSlot);
                    long jLIZ = C0LYQ.LIZ(strLIZJ);
                    long jLJIIJJI = nLETrackSlot.LJIIJJI();
                    long jLIZIZ = nLETrackSlot.LIZIZ();
                    NLEResourceNode resource = nLESegmentVideoDynamicCast.getResource();
                    if (resource != null) {
                        nLEResTypeLJIIIIZZ = resource.LJIIIIZZ();
                    } else {
                        nLEResTypeLJIIIIZZ = null;
                    }
                    if (nLEResTypeLJIIIIZZ == NLEResType.IMAGE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new C1878760ysh(nLESegmentVideoDynamicCast, timeClipStart, duration, strLIZJ, fLIZ, jLIZ, jLIZLLL, jLJIIJJI, jLIZIZ, z));
                } else {
                    c1878750ysg2.a = arrayList;
                    Iterator it2 = arrayList.iterator();
                    long j = 0;
                    while (it2.hasNext()) {
                        C1878760ysh c1878760ysh = (C1878760ysh) it2.next();
                        j += c1878760ysh.LIZJ - c1878760ysh.LJI;
                    }
                    c1878750ysg2.e = j / 1000;
                    c1878750ysg2.k = (int) Math.rint(r7 / c1878750ysg2.b);
                    float screenWidth = UIUtils.getScreenWidth(c1878750ysg2.getContext()) / c1878750ysg2.e;
                    c1878750ysg2.d = screenWidth;
                    c1878750ysg2.b = i * screenWidth;
                    c1878750ysg2.c = i;
                    c1878750ysg2.requestLayout();
                    c1878750ysg2.invalidate();
                    C1115310f1K.LIZ("VideoFrameView", "setData totalDuration=" + c1878750ysg2.e + ",frameCount=" + c1878750ysg2.k);
                }
            }
        }
        InterfaceC1881140ywX interfaceC1881140ywX = this.l;
        C1878750ysg c1878750ysg3 = this.d;
        if (c1878750ysg3 != null) {
            totalDuration = c1878750ysg3.getTotalDuration();
        } else {
            totalDuration = 0;
        }
        interfaceC1881140ywX.LJJJLIIL(totalDuration);
        ViewOnTouchListenerC1897510zMw viewOnTouchListenerC1897510zMw2 = this.a;
        if (viewOnTouchListenerC1897510zMw2 != null) {
            C1878750ysg c1878750ysg4 = this.d;
            if (c1878750ysg4 != null) {
                totalDuration2 = c1878750ysg4.getTotalDuration();
            }
            viewOnTouchListenerC1897510zMw2.q = totalDuration2;
        }
        ViewOnTouchListenerC1897510zMw viewOnTouchListenerC1897510zMw3 = this.a;
        if (viewOnTouchListenerC1897510zMw3 != null) {
            viewOnTouchListenerC1897510zMw3.setSeekCallback(new ALambdaS921S0100000_37(this, 460));
        }
        this.e = frameCache;
        frameCache.LIZIZ(this.b);
        frameCache.LJI(false, RefreshFrom.UNKNOWN);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        InterfaceC1881150ywY interfaceC1881150ywY;
        int frameWidth;
        super.onScrollChanged(i, i2, i3, i4);
        if (this.d != null) {
            int iAbs = Math.abs(getScrollX() - this.f);
            C1878750ysg c1878750ysg = this.d;
            if (c1878750ysg != null) {
                frameWidth = c1878750ysg.getFrameWidth();
            } else {
                frameWidth = 0;
            }
            if (iAbs >= frameWidth * 5) {
                VideoFrameCache videoFrameCache = this.e;
                if (videoFrameCache != null) {
                    videoFrameCache.LJI(false, RefreshFrom.UNKNOWN);
                }
                this.f = getScrollX();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollChanged l =");
        sb.append(i);
        sb.append(",oldl=");
        sb.append(i3);
        sb.append("，triggerListener=");
        sb.append(this.i);
        sb.append(',');
        C1115310f1K.LIZ("FrameHorizontalScrollView", StringBuilderCache.release(sb));
        C1878750ysg c1878750ysg2 = this.d;
        if (c1878750ysg2 != null) {
            c1878750ysg2.postInvalidate();
        }
        if (this.i && (interfaceC1881150ywY = this.g) != null) {
            getScrollX();
            interfaceC1881150ywY.LIZ();
        }
        if (!this.k) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.c);
            TimonTransmit.android_view_View_postDelayed(this, this.c, 30L);
        }
    }
}
