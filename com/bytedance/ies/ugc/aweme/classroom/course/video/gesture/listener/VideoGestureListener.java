package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener;

import X.AbstractC842700Wuv;
import X.AbstractC842720Wux;
import X.C842640Wup;
import X.C842670Wus;
import X.C842690Wuu;
import X.C842710Wuw;
import X.InterfaceC842820Wv7;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.TrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class VideoGestureListener extends AbstractC842720Wux {
    public final C842640Wup a;
    public int b;
    public Side c;
    public int d;
    public ScrollMode e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScrollMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollMode[] $VALUES;
        public static final ScrollMode BRIGHTNESS;
        public static final ScrollMode NONE;
        public static final ScrollMode SEEK;
        public static final ScrollMode VOLUME;

        public static EnumEntries<ScrollMode> getEntries() {
            return $ENTRIES;
        }

        public static ScrollMode[] values() {
            return (ScrollMode[]) $VALUES.clone();
        }

        static {
            ScrollMode scrollMode = new ScrollMode("NONE", 0);
            NONE = scrollMode;
            ScrollMode scrollMode2 = new ScrollMode("SEEK", 1);
            SEEK = scrollMode2;
            ScrollMode scrollMode3 = new ScrollMode("VOLUME", 2);
            VOLUME = scrollMode3;
            ScrollMode scrollMode4 = new ScrollMode("BRIGHTNESS", 3);
            BRIGHTNESS = scrollMode4;
            ScrollMode[] scrollModeArr = {scrollMode, scrollMode2, scrollMode3, scrollMode4};
            $VALUES = scrollModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollModeArr);
        }

        public static ScrollMode valueOf(String str) {
            return (ScrollMode) Enum.valueOf(ScrollMode.class, str);
        }

        public ScrollMode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Side {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Side[] $VALUES;
        public static final Side LEFT;
        public static final Side RIGHT;

        public static EnumEntries<Side> getEntries() {
            return $ENTRIES;
        }

        public static Side[] values() {
            return (Side[]) $VALUES.clone();
        }

        public final ScrollMode toScrollMode() {
            if (this == LEFT) {
                return ScrollMode.BRIGHTNESS;
            }
            return ScrollMode.VOLUME;
        }

        public final TrackType toTrackType() {
            if (this == LEFT) {
                return TrackType.BRIGHTNESS;
            }
            return TrackType.VOLUME;
        }

        static {
            Side side = new Side("LEFT", 0);
            LEFT = side;
            Side side2 = new Side("RIGHT", 1);
            RIGHT = side2;
            Side[] sideArr = {side, side2};
            $VALUES = sideArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sideArr);
        }

        public static Side valueOf(String str) {
            return (Side) Enum.valueOf(Side.class, str);
        }

        public Side(String str, int i) {
        }
    }

    @Override // X.AbstractC842720Wux
    public final void LIZ() {
        ScrollMode scrollMode = this.e;
        ScrollMode scrollMode2 = ScrollMode.NONE;
        if (scrollMode != scrollMode2) {
            Function1<? super AbstractC842700Wuv, Unit> function1 = this.a.LJIIIIZZ;
            if (function1 != null) {
                function1.invoke(C842710Wuw.LIZ);
            }
            this.e = scrollMode2;
        }
        Function0<Unit> function0 = this.a.LJIIJJI;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public VideoGestureListener(C842640Wup builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = builder;
        this.d = -1;
        this.e = ScrollMode.NONE;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Function0<Boolean> function0 = this.a.LJFF;
        if (function0 == null) {
            return false;
        }
        return function0.invoke().booleanValue();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Function0<Boolean> function0;
        Intrinsics.checkNotNullParameter(e, "e");
        Function0<Boolean> function02 = this.a.LIZLLL;
        if ((function02 != null && function02.invoke().booleanValue()) || (function0 = this.a.LJI) == null) {
            return false;
        }
        return function0.invoke().booleanValue();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(e, "e");
        Function0<Boolean> function02 = this.a.LIZLLL;
        if ((function02 == null || !function02.invoke().booleanValue()) && (function0 = this.a.LJII) != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDown(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6 = 0
            r7.c = r6
            X.0Wup r0 = r7.a
            X.0Wv7 r0 = r0.LIZIZ
            r5 = 1
            r1 = 0
            if (r0 == 0) goto L52
            boolean r0 = r0.isFullScreen()
            if (r0 != r5) goto L52
            int r0 = r7.d
            if (r0 > 0) goto L3c
            X.0Wup r0 = r7.a     // Catch: java.lang.Exception -> L2f
            kotlin.jvm.functions.Function0<? extends android.view.View> r0 = r0.LIZJ     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Exception -> L2f
            android.view.View r0 = (android.view.View) r0     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L2c
            int r1 = r0.getWidth()     // Catch: java.lang.Exception -> L2f
        L2c:
            r7.d = r1     // Catch: java.lang.Exception -> L2f
            goto L3c
        L2f:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cla.cou6.vi.ges.lis2.vid128"
            java.lang.String r2 = "geloc1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L50
        L3c:
            int r0 = r7.d
            if (r0 <= 0) goto L50
            float r1 = r8.getX()
            int r0 = r7.d
            float r0 = (float) r0
            r3 = 1077936128(0x40400000, float:3.0)
            float r0 = r0 / r3
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L63
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener$Side r6 = com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener.Side.LEFT
        L50:
            r7.c = r6
        L52:
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener$ScrollMode r0 = com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener.ScrollMode.NONE
            r7.e = r0
            android.view.MotionEvent.obtain(r8)
            X.0Wup r0 = r7.a
            kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r0 = r0.LJ
            if (r0 == 0) goto L62
            r0.invoke(r8)
        L62:
            return r5
        L63:
            float r2 = r8.getX()
            int r0 = r7.d
            float r1 = (float) r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r0
            float r1 = r1 / r3
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L50
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener$Side r6 = com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener.Side.RIGHT
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener.onDown(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        float height;
        Object objCreateFailure;
        int iIntValue;
        Side side;
        View viewInvoke;
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent == null) {
            return super.onScroll(motionEvent, e2, f, f2);
        }
        Function0<Boolean> function0 = this.a.LIZLLL;
        boolean z = false;
        if (function0 != null && function0.invoke().booleanValue()) {
            return false;
        }
        e2.getRawX();
        motionEvent.getRawX();
        float rawY = e2.getRawY() - motionEvent.getRawY();
        float fAbs = Math.abs(motionEvent.getRawX() - e2.getRawX());
        float fAbs2 = Math.abs(motionEvent.getRawY() - e2.getRawY());
        Function0<? extends View> function02 = this.a.LIZJ;
        if (function02 != null && (viewInvoke = function02.invoke()) != null) {
            height = viewInvoke.getHeight();
        } else {
            height = 0.0f;
        }
        ScrollMode scrollMode = this.e;
        if (scrollMode != null) {
            int i = C842670Wus.LIZ[scrollMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            InterfaceC842820Wv7 interfaceC842820Wv7 = this.a.LIZIZ;
                            if (interfaceC842820Wv7 != null && interfaceC842820Wv7.isFullScreen() && fAbs2 >= fAbs) {
                                z = true;
                                Function2<? super Float, ? super Float, Unit> function2 = this.a.LJIIIZ;
                                if (function2 != null) {
                                    function2.invoke(Float.valueOf(rawY), Float.valueOf(height));
                                }
                            }
                            return z;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC842820Wv7 interfaceC842820Wv72 = this.a.LIZIZ;
                    if (interfaceC842820Wv72 != null && interfaceC842820Wv72.isFullScreen() && fAbs2 >= fAbs) {
                        z = true;
                        Function2<? super Float, ? super Float, Unit> function22 = this.a.LJIIJ;
                        if (function22 != null) {
                            function22.invoke(Float.valueOf(rawY), Float.valueOf(height));
                        }
                    }
                    return z;
                }
                this.a.getClass();
                return false;
            }
            InterfaceC842820Wv7 interfaceC842820Wv73 = this.a.LIZIZ;
            if (interfaceC842820Wv73 != null && interfaceC842820Wv73.isFullScreen()) {
                if (this.b <= 0) {
                    try {
                        Integer numValueOf = Integer.valueOf(ViewConfiguration.get(this.a.LIZ).getScaledTouchSlop());
                        if (numValueOf.intValue() > 0) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        objCreateFailure = Integer.valueOf(iIntValue);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.cou6.vi.ges.lis2.vid128", "gtoslo1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = 0;
                    }
                    this.b = ((Number) objCreateFailure).intValue();
                }
                if (fAbs2 >= this.b && fAbs2 >= fAbs && motionEvent.getPointerCount() == 1 && e2.getPointerCount() == 1 && (side = this.c) != null) {
                    ScrollMode scrollMode2 = side.toScrollMode();
                    ScrollMode scrollMode3 = ScrollMode.NONE;
                    this.e = scrollMode2;
                    Function1<? super AbstractC842700Wuv, Unit> function1 = this.a.LJIIIIZZ;
                    if (function1 != null) {
                        function1.invoke(new C842690Wuu(side.toTrackType()));
                    }
                    return true;
                }
            }
            if (fAbs - fAbs2 <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                return false;
            }
            this.e = ScrollMode.SEEK;
            Function1<? super AbstractC842700Wuv, Unit> function12 = this.a.LJIIIIZZ;
            if (function12 != null) {
                function12.invoke(new C842690Wuu(TrackType.SEEK));
            }
            return true;
        }
        return super.onScroll(motionEvent, e2, f, f2);
    }
}
