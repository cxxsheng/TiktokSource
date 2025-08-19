package com.ss.android.ugc.aweme.flowfeed.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes15.dex */
public final class v implements IHittingArea {
    public final View a;
    public final a0 b;
    public int c;
    public c d;
    public final int[] e;
    public int f;
    public int g;
    public final Rect h;
    public final boolean i;

    public static final class a implements Comparator {
        public final /* synthetic */ Function2 a;

        public a(Function2 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.a = function;
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return ((Number) this.a.invoke(obj, obj2)).intValue();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void LIZLLL() {
        this.d = null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final int getOrientation() {
        return this.c;
    }

    public final boolean LIZ() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LIZJ() {
        return IHittingArea.DefaultImpls.canImmediatelyPlay(this);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void setOrientation(int i) {
        this.c = i;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIILIIL(Rect other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (LIZ()) {
            int i = (other.left + other.right) / 2;
            if (i >= this.a.getLeft() && i <= this.a.getRight()) {
                return true;
            }
            return false;
        }
        int i2 = (other.top + other.bottom) / 2;
        if (i2 >= this.a.getTop() && i2 <= this.a.getBottom()) {
            return true;
        }
        return false;
    }

    public final float LIZIZ(ScrollStateObserver scrollStateObserver) {
        int i;
        int iHeight;
        int i2;
        int i3;
        if (LIZ()) {
            i = this.e[0];
        } else {
            i = this.e[1];
        }
        if (LIZ()) {
            iHeight = this.h.width();
        } else {
            iHeight = this.h.height();
        }
        int i4 = iHeight + i;
        Rect location = scrollStateObserver.getLocation();
        if (LIZ()) {
            i2 = location.left;
        } else {
            i2 = location.top;
        }
        if (LIZ()) {
            i3 = location.right;
        } else {
            i3 = location.bottom;
        }
        return (RangesKt___RangesKt.coerceAtMost(i3, i4) - RangesKt___RangesKt.coerceAtLeast(i2, i)) / (i3 - i2);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIIIIZZ(Rect other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (LIZ()) {
            int i = (other.left + other.right) / 2;
            if (Math.abs(i - this.a.getRight()) <= 10 || Math.abs(i - this.a.getLeft()) <= 10) {
                return true;
            }
            return false;
        }
        int i2 = (other.top + other.bottom) / 2;
        if (Math.abs(i2 - this.a.getBottom()) <= 10 || Math.abs(i2 - this.a.getTop()) <= 10) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        boolean z;
        int i;
        int iHeight;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(observers, "observers");
        ScrollStateObserver scrollStateObserver = null;
        if (!this.i) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, this.e);
        this.a.getGlobalVisibleRect(this.h);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i4 = 0;
        boolean z5 = false;
        for (ScrollStateObserver scrollStateObserver2 : observers) {
            if (scrollStateObserver2.LJIIJJI() >= 0) {
                Rect location = scrollStateObserver2.getLocation();
                if (location != null && location.width() <= 0 && location.height() <= 0 && this.d == null) {
                    this.d = new c(this.b, this, this.a);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.a.getViewTreeObserver(), this.d);
                    return scrollStateObserver;
                }
                if (scrollStateObserver2.LJIIJJI() == 0 && LIZIZ(scrollStateObserver2) > 0.8d) {
                    z = true;
                } else {
                    z = false;
                    if (this.f < 0) {
                        Context context = GlobalContext.getContext();
                        if (LIZ()) {
                            f2 = 2.0f;
                        } else {
                            f2 = 80.0f;
                        }
                        this.f = (int) UIUtils.dip2Px(context, f2);
                    }
                    if (this.g < 0) {
                        Context context2 = GlobalContext.getContext();
                        if (LIZ()) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        this.g = (int) UIUtils.dip2Px(context2, f);
                    }
                    if (this.c == 1) {
                        i = this.e[i4];
                        iHeight = this.h.width() / 2;
                    } else {
                        i = this.e[1];
                        iHeight = this.h.height() / 2;
                    }
                    int i5 = i + iHeight + this.g;
                    int i6 = i5 - this.f;
                    Rect location2 = scrollStateObserver2.getLocation();
                    if (LIZ()) {
                        i2 = location2.left;
                    } else {
                        i2 = location2.top;
                    }
                    if (LIZ()) {
                        i3 = location2.right;
                    } else {
                        i3 = location2.bottom;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start <= targetRegionEndLine: ");
                    if (i2 <= i5) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb.append(z2);
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("end >= targetRegionCentreLine: ");
                    if (i3 >= i5) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sb2.append(z3);
                    StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("hitTargetRegion: ");
                    if (i2 <= i5 && i5 <= i3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sb3.append(z4);
                    StringBuilderCache.release(sb3);
                    if (i2 > i5 || i3 < i6) {
                        if (LIZIZ(scrollStateObserver2) < 0.08f) {
                            if (scrollStateObserver2.a != 32) {
                                scrollStateObserver2.LJJIIJ(32);
                                scrollStateObserver2.LJIJ();
                                z5 = true;
                            }
                        } else {
                            if (scrollStateObserver2.a != 48) {
                                scrollStateObserver2.LJJIIJ(48);
                                arrayList4.add(scrollStateObserver2);
                                z5 = true;
                            }
                            if (scrollStateObserver2.b == 16) {
                                arrayList5.add(scrollStateObserver2);
                            }
                        }
                    }
                    scrollStateObserver2.LJIIJJI();
                    scrollStateObserver = null;
                    i4 = 0;
                }
                if (scrollStateObserver2.a != 16) {
                    scrollStateObserver2.LJJIIJ(16);
                    arrayList2.add(scrollStateObserver2);
                    z5 = true;
                } else if (z) {
                    arrayList2.add(scrollStateObserver2);
                } else {
                    arrayList3.add(scrollStateObserver2);
                }
                arrayList5.add(scrollStateObserver2);
                scrollStateObserver2.LJIIJJI();
                scrollStateObserver = null;
                i4 = 0;
            }
        }
        if (arrayList5.size() == 0) {
            Iterator it = arrayList4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ScrollStateObserver scrollStateObserver3 = (ScrollStateObserver) it.next();
                if (LIZIZ(scrollStateObserver3) > 0.3f) {
                    arrayList.add(scrollStateObserver3);
                    break;
                }
            }
            if (!z5) {
                return null;
            }
        } else {
            if (!z5) {
                return null;
            }
            if (arrayList2.isEmpty()) {
                arrayList = arrayList3;
            } else {
                arrayList = arrayList2;
            }
            if (!(!arrayList2.isEmpty())) {
                arrayList3.isEmpty();
            }
        }
        Collections.sort(arrayList, new a(new ALambdaS958S0100000_21(this, 42)));
        if (arrayList.size() <= 0) {
            return null;
        }
        return (ScrollStateObserver) arrayList.get(i4);
    }

    public v(View view, a0 manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = view;
        this.b = manager;
        this.e = new int[2];
        this.f = -1;
        this.g = -1;
        this.h = new Rect();
        this.i = true;
    }
}
