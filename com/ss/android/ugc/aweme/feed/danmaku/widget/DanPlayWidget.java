package com.ss.android.ugc.aweme.feed.danmaku.widget;

import X.C893703Um;
import X.C893903Uo;
import X.InterfaceC893403Uj;
import X.InterfaceC893503Uk;
import X.InterfaceC893803Un;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuLateInitAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* loaded from: classes12.dex */
public final class DanPlayWidget implements ByteXGenericLifecycleObserver {
    public final InterfaceC893503Uk a;
    public int b;
    public C893903Uo c;
    public final List<InterfaceC893403Uj> d;
    public final C893703Um e;
    public final DanPlayWidget$playerProgressListener$1 f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJFF();
    }

    public final void LJFF() {
        LJI(AFLambdaS353S0000000_1.get$arr$(236));
        LJI(AFLambdaS353S0000000_1.get$arr$(237));
        this.c = null;
        this.a.unBind();
    }

    public final void LIZIZ() {
        if ((this.b & 16) == 0) {
            DanGlobalPlayerListener danGlobalPlayerListener = DanGlobalPlayerListener.a;
            DanPlayWidget$playerProgressListener$1 listener = this.f;
            danGlobalPlayerListener.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            DanGlobalPlayerListener.b.remove(listener);
            LJI(AFLambdaS353S0000000_1.get$arr$(228));
        }
    }

    public final void LIZJ(boolean z) {
        if (z) {
            LJI(AFLambdaS353S0000000_1.get$arr$(229));
        } else {
            LJI(AFLambdaS353S0000000_1.get$arr$(230));
        }
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            LJI(AFLambdaS353S0000000_1.get$arr$(231));
        } else {
            LJI(AFLambdaS353S0000000_1.get$arr$(232));
        }
    }

    public final void LJ(boolean z) {
        if (z) {
            LJI(AFLambdaS353S0000000_1.get$arr$(233));
        } else {
            LJI(AFLambdaS353S0000000_1.get$arr$(234));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C893903Uo r6) {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.03Uo r0 = r5.c
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.LIZ
        Lb:
            java.lang.String r0 = r6.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L63
            X.03Uk r0 = r5.a
            r0.bind()
            r0 = 224(0xe0, float:3.14E-43)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = kotlin.jvm.internal.AFLambdaS353S0000000_1.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = (kotlin.jvm.internal.AFLambdaS353S0000000_1) r0
            r5.LJI(r0)
            r5.c = r6
            r0 = 225(0xe1, float:3.15E-43)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = kotlin.jvm.internal.AFLambdaS353S0000000_1.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = (kotlin.jvm.internal.AFLambdaS353S0000000_1) r0
            r5.LJI(r0)
            int r0 = com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuLateInitAb.LIZ()
            if (r0 <= 0) goto L49
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZIZ
            if (r0 == 0) goto L64
            com.ss.ugc.aweme.DanmakuControlStruct r0 = r0.danmakuControl
            if (r0 == 0) goto L64
            long r3 = r0.firstDanmakuOffset
        L40:
            int r0 = com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuLateInitAb.LIZ()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L54
        L49:
            r0 = 226(0xe2, float:3.17E-43)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = kotlin.jvm.internal.AFLambdaS353S0000000_1.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = (kotlin.jvm.internal.AFLambdaS353S0000000_1) r0
            r5.LJI(r0)
        L54:
            boolean r0 = X.C225400nB.LIZ
            if (r0 != 0) goto L63
            r0 = 227(0xe3, float:3.18E-43)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = kotlin.jvm.internal.AFLambdaS353S0000000_1.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS353S0000000_1 r0 = (kotlin.jvm.internal.AFLambdaS353S0000000_1) r0
            r5.LJI(r0)
        L63:
            return
        L64:
            r3 = 0
            goto L40
        L67:
            r1 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.widget.DanPlayWidget.LIZ(X.03Uo):void");
    }

    public final void LJI(Function1 function1) {
        boolean z;
        boolean z2;
        String desc;
        Aweme aweme;
        boolean z3;
        boolean z4;
        int i = this.b;
        int iIntValue = ((Number) function1.invoke(Integer.valueOf(i))).intValue();
        this.b = iIntValue;
        if (iIntValue != i) {
            if (DanmakuLateInitAb.LIZ() > 0) {
                int i2 = this.b;
                if ((i2 & 16) == 0) {
                    if ((i2 & 13) == 13) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i & 13) == 13) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z3 != z4) {
                        if (z3) {
                            DanGlobalPlayerListener danGlobalPlayerListener = DanGlobalPlayerListener.a;
                            DanPlayWidget$playerProgressListener$1 danPlayWidget$playerProgressListener$1 = this.f;
                            danGlobalPlayerListener.getClass();
                            DanGlobalPlayerListener.LIZ(danPlayWidget$playerProgressListener$1, false);
                        } else {
                            DanGlobalPlayerListener danGlobalPlayerListener2 = DanGlobalPlayerListener.a;
                            DanPlayWidget$playerProgressListener$1 listener = this.f;
                            danGlobalPlayerListener2.getClass();
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            DanGlobalPlayerListener.b.remove(listener);
                        }
                    }
                }
            }
            if ((this.b & 31) == 31) {
                z = true;
            } else {
                z = false;
            }
            if ((i & 31) == 31) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActiveChanged: ");
                C893903Uo c893903Uo = this.c;
                if (c893903Uo != null && (aweme = c893903Uo.LIZIZ) != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(",mState=");
                int i3 = this.b;
                CharsKt.checkRadix(2);
                String string = Integer.toString(i3, 2);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                StringBuilderCache.release(sb);
                if (z) {
                    Iterator it = ((ArrayList) this.d).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC893403Uj) it.next()).LIZ(true);
                    }
                    DanGlobalPlayerListener danGlobalPlayerListener3 = DanGlobalPlayerListener.a;
                    C893703Um c893703Um = this.e;
                    danGlobalPlayerListener3.getClass();
                    DanGlobalPlayerListener.LIZ(c893703Um, true);
                    return;
                }
                DanGlobalPlayerListener danGlobalPlayerListener4 = DanGlobalPlayerListener.a;
                C893703Um listener2 = this.e;
                danGlobalPlayerListener4.getClass();
                Intrinsics.checkNotNullParameter(listener2, "listener");
                DanGlobalPlayerListener.b.remove(listener2);
                Iterator it2 = ((ArrayList) this.d).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC893403Uj) it2.next()).LIZ(false);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.03Um] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.danmaku.widget.DanPlayWidget$playerProgressListener$1] */
    public DanPlayWidget(Fragment fragment, InterfaceC893503Uk eventComponent) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventComponent, "eventComponent");
        this.a = eventComponent;
        this.d = new ArrayList();
        this.e = new InterfaceC893803Un() { // from class: X.03Um
            @Override // X.InterfaceC893803Un
            public final void onBuffering() {
            }

            @Override // X.InterfaceC893803Un
            public final String P0() {
                C893903Uo c893903Uo = this.LIZ.c;
                if (c893903Uo != null) {
                    return c893903Uo.LIZ;
                }
                return null;
            }

            @Override // X.InterfaceC893803Un
            public final boolean isActive() {
                if ((this.LIZ.b & 31) == 31) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC893803Un
            public final void LIZJ() {
                String desc;
                Aweme aweme;
                if (this.LIZ.a.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResumePlay: ");
                    C893903Uo c893903Uo = this.LIZ.c;
                    if (c893903Uo != null && (aweme = c893903Uo.LIZIZ) != null) {
                        desc = aweme.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    sb.append(',');
                    sb.append(this.LIZ);
                    StringBuilderCache.release(sb);
                    Iterator<InterfaceC893403Uj> it = this.LIZ.d.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ();
                    }
                }
            }

            @Override // X.InterfaceC893803Un
            public final void onPlayPause() {
                String desc;
                Aweme aweme;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayPause: ");
                C893903Uo c893903Uo = this.LIZ.c;
                if (c893903Uo != null && (aweme = c893903Uo.LIZIZ) != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(",foreground=");
                sb.append(this.LIZ.a.LIZ());
                StringBuilderCache.release(sb);
                Iterator<InterfaceC893403Uj> it = this.LIZ.d.iterator();
                while (it.hasNext()) {
                    it.next().onPlayPause();
                }
            }

            @Override // X.InterfaceC893803Un
            public final void onPlayStop() {
                String desc;
                Aweme aweme;
                if (this.LIZ.a.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayStop: ");
                    C893903Uo c893903Uo = this.LIZ.c;
                    if (c893903Uo != null && (aweme = c893903Uo.LIZIZ) != null) {
                        desc = aweme.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    StringBuilderCache.release(sb);
                    Iterator<InterfaceC893403Uj> it = this.LIZ.d.iterator();
                    while (it.hasNext()) {
                        it.next().onPlayStop();
                    }
                }
            }

            @Override // X.InterfaceC893803Un
            public final void onRenderFirstFrame() {
                String desc;
                Aweme aweme;
                if (this.LIZ.a.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRenderFirstFrame: ");
                    C893903Uo c893903Uo = this.LIZ.c;
                    if (c893903Uo != null && (aweme = c893903Uo.LIZIZ) != null) {
                        desc = aweme.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    sb.append(',');
                    sb.append(this.LIZ);
                    StringBuilderCache.release(sb);
                    Iterator<InterfaceC893403Uj> it = this.LIZ.d.iterator();
                    while (it.hasNext()) {
                        it.next().onRenderFirstFrame();
                    }
                }
            }

            @Override // X.InterfaceC893803Un
            public final void LJJZZIII(boolean z) {
                Iterator it = ((ArrayList) this.LIZ.d).iterator();
                while (it.hasNext()) {
                    ((InterfaceC893803Un) it.next()).LJJZZIII(z);
                }
            }

            @Override // X.InterfaceC893803Un
            public final void LJLLJ(float f) {
                Iterator it = ((ArrayList) this.LIZ.d).iterator();
                while (it.hasNext()) {
                    ((InterfaceC893803Un) it.next()).LJLLJ(f);
                }
            }

            @Override // X.InterfaceC893803Un
            public final void O0(BarrageMaskData barrageMaskData) {
                Iterator<InterfaceC893403Uj> it = this.LIZ.d.iterator();
                while (it.hasNext()) {
                    it.next().O0(barrageMaskData);
                }
            }

            @Override // X.InterfaceC893803Un
            public final void onPlayCompleted(int i) {
                if (this.LIZ.a.LIZ()) {
                    Iterator it = ((ArrayList) this.LIZ.d).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC893803Un) it.next()).onPlayCompleted(i);
                    }
                }
            }

            @Override // X.InterfaceC893803Un
            public final void LJLLLLLL(float f, int i) {
                Iterator it = ((ArrayList) this.LIZ.d).iterator();
                while (it.hasNext()) {
                    ((InterfaceC893803Un) it.next()).LJLLLLLL(f, i);
                }
            }

            @Override // X.InterfaceC893803Un
            public final void Q0(long j, long j2) {
                Iterator it = ((ArrayList) this.LIZ.d).iterator();
                while (it.hasNext()) {
                    ((InterfaceC893803Un) it.next()).Q0(j, j2);
                }
                this.LIZ.getClass();
            }
        };
        this.f = new InterfaceC893803Un() { // from class: com.ss.android.ugc.aweme.feed.danmaku.widget.DanPlayWidget$playerProgressListener$1
            @Override // X.InterfaceC893803Un
            public final void LIZJ() {
            }

            @Override // X.InterfaceC893803Un
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC893803Un
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC893803Un
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC893803Un
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC893803Un
            public final void onBuffering() {
            }

            @Override // X.InterfaceC893803Un
            public final void onPlayCompleted(int i) {
            }

            @Override // X.InterfaceC893803Un
            public final void onPlayPause() {
            }

            @Override // X.InterfaceC893803Un
            public final void onPlayStop() {
            }

            @Override // X.InterfaceC893803Un
            public final void onRenderFirstFrame() {
            }

            @Override // X.InterfaceC893803Un
            public final String P0() {
                C893903Uo c893903Uo = this.LIZ.c;
                if (c893903Uo != null) {
                    return c893903Uo.LIZ;
                }
                return null;
            }

            @Override // X.InterfaceC893803Un
            public final boolean isActive() {
                if ((this.LIZ.b & 13) == 13) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC893803Un
            public final void Q0(long j, long j2) {
                long j3;
                Aweme aweme;
                DanmakuControlStruct danmakuControlStruct;
                DanPlayWidget danPlayWidget = this.LIZ;
                if ((danPlayWidget.b & 16) == 0) {
                    C893903Uo c893903Uo = danPlayWidget.c;
                    if (c893903Uo != null && (aweme = c893903Uo.LIZIZ) != null && (danmakuControlStruct = aweme.danmakuControl) != null) {
                        j3 = danmakuControlStruct.firstDanmakuOffset;
                    } else {
                        j3 = 0;
                    }
                    if (j >= j3 - DanmakuLateInitAb.LIZ()) {
                        this.LIZ.LJI(AFLambdaS353S0000000_1.get$arr$(235));
                        DanPlayWidget danPlayWidget2 = this.LIZ;
                        danPlayWidget2.getClass();
                        DanGlobalPlayerListener danGlobalPlayerListener = DanGlobalPlayerListener.a;
                        DanPlayWidget$playerProgressListener$1 listener = danPlayWidget2.f;
                        danGlobalPlayerListener.getClass();
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        DanGlobalPlayerListener.b.remove(listener);
                    }
                }
            }
        };
        fragment.getLifecycle().addObserver(this);
    }
}
