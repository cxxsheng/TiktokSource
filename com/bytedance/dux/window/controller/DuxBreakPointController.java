package com.bytedance.dux.window.controller;

import X.C08HR;
import X.C0X0A;
import X.C0X0B;
import X.C10M7;
import X.C1EI9;
import X.C1I10;
import X.C1I11;
import X.C1I12;
import X.C2333508yQ;
import X.C648270POc;
import X.C815570VsG;
import X.C833520Wg7;
import android.app.Activity;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.controller.DuxBreakPointController;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.dux.window.mob.DuxWindowConfigMobHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS325S0300000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes49.dex */
public final class DuxBreakPointController implements Observer<BreakPointUpdate> {
    public static final BreakPointClass l = new BreakPointClass(UserPublishActiveness.INVALID_VALUE);
    public Float a;
    public WeakReference<Activity> b;
    public long d;
    public long e;
    public int f;
    public long g;
    public int h;
    public final CopyOnWriteArraySet<OnBreakPointChangeListener> c = new CopyOnWriteArraySet<>();
    public final StringBuilder i = new StringBuilder();
    public boolean j = true;
    public final HashMap<Integer, Long> k = new HashMap<>();

    public static String LIZIZ(OnBreakPointChangeListener onBreakPointChangeListener) {
        try {
            Class<?> enclosingClass = onBreakPointChangeListener.getClass().getEnclosingClass();
            if (enclosingClass != null) {
                return enclosingClass.getName();
            }
            String simpleName = onBreakPointChangeListener.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.wi.con2.dux20", "getListenerClassName", "java/lang/Exception", ProfileManager.VERSION);
            C1EI9.LIZ("DuxBreakPointController", "getListenerClassName fail msg: " + e);
            return "";
        }
    }

    public final BreakPointClass LIZJ(BreakPointConfig breakPointConfig) {
        boolean z;
        Activity activity;
        Window window;
        float height;
        View view;
        if (breakPointConfig != null && (view = breakPointConfig.LIZ) != null && view.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        BreakPointClass breakPointClass = null;
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (z) {
            List<BreakPointClass> list = BreakPointConfig.LIZLLL;
            if (C10M7.LIZ(breakPointConfig.LIZJ)) {
                height = DuxWindowSizeController.a.LIZIZ(breakPointConfig.LIZ).getWidth();
            } else {
                height = DuxWindowSizeController.a.LIZIZ(breakPointConfig.LIZ).getHeight();
            }
            List<BreakPointClass> list2 = BreakPointConfig.LIZLLL;
            ListIterator<BreakPointClass> listIterator = list2.listIterator(list2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                BreakPointClass breakPointClassPrevious = listIterator.previous();
                if (height >= breakPointClassPrevious.LIZ) {
                    breakPointClass = breakPointClassPrevious;
                    break;
                }
            }
            BreakPointClass breakPointClass2 = breakPointClass;
            if (breakPointClass2 == null) {
                return BreakPointClass.LIZJ;
            }
            return breakPointClass2;
        }
        WeakReference<Activity> weakReference = this.b;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        BreakPointUpdate breakPointUpdateLIZJ = C1I10.LIZJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        List<BreakPointClass> list3 = BreakPointConfig.LIZLLL;
        if (breakPointConfig != null && (breakPointConfig.LIZJ & 2) == 2) {
            return breakPointUpdateLIZJ.LIZJ;
        }
        return breakPointUpdateLIZJ.getHorizontalBreakPoint();
    }

    public final void LJ(Observer<BreakPointUpdate> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!(observer instanceof C833520Wg7)) {
            return;
        }
        C833520Wg7 c833520Wg7 = (C833520Wg7) observer;
        View view = c833520Wg7.a.LIZ;
        if (view == null) {
            return;
        }
        CopyOnWriteArraySet stores = C1I10.LIZIZ(view);
        if (stores != null && stores.remove(observer)) {
            Intrinsics.checkNotNullParameter(stores, "stores");
            C1I10.LJIIIIZZ(view).put(Integer.valueOf(R.id.go__res_0x7f0a2f63), stores);
        }
        CopyOnWriteArraySet copyOnWriteArraySetLIZIZ = C1I10.LIZIZ(view);
        if (copyOnWriteArraySetLIZIZ == null || copyOnWriteArraySetLIZIZ.isEmpty()) {
            View.OnLayoutChangeListener onLayoutChangeListenerLJFF = C1I10.LJFF(view);
            if (onLayoutChangeListenerLJFF != null) {
                view.removeOnLayoutChangeListener(onLayoutChangeListenerLJFF);
                C1I10.LJIILIIL(view, null);
            }
            NextLiveData nextLiveDataLJI = C1I10.LJI(view);
            if (nextLiveDataLJI != null) {
                ToolsExtKt.runInUIThread(new ALambdaS325S0300000_52(nextLiveDataLJI, (NextLiveData<BreakPointUpdate>) this, (DuxBreakPointController) view, (View) 2));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeBreakPointChangeListener: cost time ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        sb.append(",listener=");
        sb.append(c833520Wg7.b);
        C1EI9.LIZ("DuxBreakPointController", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, com.bytedance.dux.window.bean.BreakPointClass] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.bytedance.dux.window.bean.BreakPointClass] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        WeakReference<View> weakReference;
        View view;
        int size;
        long jLongValue;
        BreakPointUpdate breakPointUpdate = (BreakPointUpdate) obj;
        if (breakPointUpdate != null && (weakReference = breakPointUpdate.LJ) != null && (view = weakReference.get()) != null) {
            int i = breakPointUpdate.LIZ;
            ?? horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
            ?? r4 = breakPointUpdate.LIZJ;
            AvailableWindowSize pageSize = breakPointUpdate.getPageSize();
            pageSize.getWidth();
            int i2 = this.h;
            CopyOnWriteArraySet copyOnWriteArraySetLIZIZ = C1I10.LIZIZ(view);
            if (copyOnWriteArraySetLIZIZ != null) {
                size = copyOnWriteArraySetLIZIZ.size();
            } else {
                size = 0;
            }
            this.h = i2 + size;
            CopyOnWriteArraySet copyOnWriteArraySetLIZIZ2 = C1I10.LIZIZ(view);
            if (copyOnWriteArraySetLIZIZ2 != null) {
                Iterator it = copyOnWriteArraySetLIZIZ2.iterator();
                while (it.hasNext()) {
                    C833520Wg7 c833520Wg7 = (C833520Wg7) it.next();
                    if ((c833520Wg7.a.LIZJ & i) != 0) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = horizontalBreakPoint;
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = r4;
                        c833520Wg7.a.getClass();
                        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        List<BreakPointClass> list = BreakPointConfig.LIZLLL;
                        if (C10M7.LIZ(c833520Wg7.a.LIZJ)) {
                            c833520Wg7.b.onChange(new BreakPointUpdate(1, (BreakPointClass) objectRef.element, (BreakPointClass) objectRef2.element, pageSize, new WeakReference(view)));
                        }
                        if ((c833520Wg7.a.LIZJ & 2) == 2) {
                            c833520Wg7.b.onChange(new BreakPointUpdate(2, (BreakPointClass) objectRef.element, (BreakPointClass) objectRef2.element, pageSize, new WeakReference(view)));
                        }
                        String strLIZIZ = LIZIZ(c833520Wg7.b);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZIZ);
                        sb.append('_');
                        sb.append(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos);
                        sb.append(" ;");
                        this.i.append(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateViewBreakPointOnActive: cost time ");
                        sb2.append(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos);
                        sb2.append(",orientation=");
                        sb2.append(i);
                        sb2.append(",listener=");
                        sb2.append(c833520Wg7.b);
                        C1EI9.LIZ("DuxBreakPointController", StringBuilderCache.release(sb2));
                    }
                }
            }
            if (C1I12.LIZ) {
                if (this.k.containsKey(Integer.valueOf(view.hashCode()))) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    Long l2 = this.k.get(Integer.valueOf(view.hashCode()));
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jUptimeMillis - jLongValue < C1I12.LIZIZ) {
                        return;
                    }
                }
                if (C1I12.LIZJ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(view.getClass().getName());
                    sb3.append(':');
                    sb3.append(view.getId());
                    Map<String, String> params = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("total_time", String.valueOf(SystemClock.uptimeMillis() - this.g)), TuplesKt.to("callback_size", String.valueOf(this.h)), TuplesKt.to("callback_detail", this.i.toString()), TuplesKt.to("view", StringBuilderCache.release(sb3)));
                    this.k.put(Integer.valueOf(view.hashCode()), Long.valueOf(SystemClock.uptimeMillis()));
                    Intrinsics.checkNotNullParameter(params, "params");
                    C08HR c08hr = C2333508yQ.LIZ;
                    if (c08hr != null) {
                        c08hr.LIZJ("break_point_update_time", params);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.1HnI, android.view.View$OnLayoutChangeListener] */
    public final Observer<BreakPointUpdate> LIZ(BreakPointConfig config, boolean z, OnBreakPointChangeListener listener) {
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Activity activity = null;
        if (!DuxConfig.LIZ && !DuxConfig.LIZIZ) {
            C1EI9.LIZIZ("DuxBreakPointController", "addWindowConfigChangeListener：only support pad or fold!", null);
            if (DuxConfig.LIZ() && (weakReference = this.b) != null && weakReference.get() != null) {
                WeakReference<Activity> weakReference2 = this.b;
                if (weakReference2 != null) {
                    activity = weakReference2.get();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, "Dux屏幕尺寸监听使用不规范：only support pad or fold!", 0));
            }
            return new Observer() { // from class: X.03Bj
                @Override // androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                }
            };
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        config.getClass();
        View view = config.LIZ;
        if (view == 0) {
            C1EI9.LIZIZ("DuxBreakPointController", "addWindowConfigChangeListener：view is null", null);
            return new Observer() { // from class: X.03Bk
                @Override // androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                }
            };
        }
        CopyOnWriteArraySet copyOnWriteArraySetLIZIZ = C1I10.LIZIZ(view);
        if (copyOnWriteArraySetLIZIZ == null) {
            copyOnWriteArraySetLIZIZ = new CopyOnWriteArraySet();
        }
        C833520Wg7 c833520Wg7 = new C833520Wg7(config, listener);
        copyOnWriteArraySetLIZIZ.add(c833520Wg7);
        C1I10.LJIIIIZZ(view).put(Integer.valueOf(R.id.go__res_0x7f0a2f63), copyOnWriteArraySetLIZIZ);
        if (C1I10.LJFF(view) == null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = view.getWidth();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = view.getHeight();
            ?? r0 = new View.OnLayoutChangeListener() { // from class: X.1HnI
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9;
                    int i10;
                    int i11 = i3 - i;
                    if (i11 > 0 && (i9 = i4 - i2) > 0) {
                        Ref.IntRef intRef3 = intRef;
                        if (intRef3.element == i11 && intRef2.element == i9) {
                            return;
                        }
                        intRef3.element = i11;
                        intRef2.element = i9;
                        if (i11 != i7 - i5) {
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        if (i9 != i8 - i6) {
                            i10 |= 2;
                        }
                        DuxBreakPointController duxBreakPointController = this;
                        Intrinsics.checkNotNull(view2);
                        duxBreakPointController.LIZLLL(view2, i10, new Rect(i, i2, i3, i4), new Rect(i5, i6, i7, i8));
                    }
                }
            };
            view.addOnLayoutChangeListener(r0);
            C1I10.LJIILIIL(view, r0);
        }
        if (C1I10.LJI(view) == null) {
            ToolsExtKt.runInUIThread(new ALambdaS325S0300000_52(view, config, this, 1));
        }
        if (z) {
            ToolsExtKt.runInUIThread(new ALambdaS325S0300000_52(view, this, config, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addBreakPointChangeListener: cost time ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        sb.append(",listener=");
        sb.append(listener);
        C1EI9.LIZ("DuxBreakPointController", StringBuilderCache.release(sb));
        return c833520Wg7;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.View r13, int r14, android.graphics.Rect r15, android.graphics.Rect r16) {
        /*
            r12 = this;
            long r10 = android.os.SystemClock.uptimeMillis()
            int r8 = r15.width()
            int r7 = r15.height()
            java.util.List<com.bytedance.dux.window.bean.BreakPointClass> r0 = com.bytedance.dux.window.bean.BreakPointConfig.LIZLLL
            boolean r0 = X.C10M7.LIZ(r14)
            r9 = 1
            if (r0 == 0) goto Le8
            kotlin.Pair r2 = X.C1I10.LIZ(r9, r13)
            if (r2 == 0) goto L38
            float r1 = (float) r8
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L38
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto Le8
        L38:
            r5 = 1
        L39:
            r1 = 2
            r0 = r14 & 2
            if (r0 != r1) goto L63
            kotlin.Pair r2 = X.C1I10.LIZ(r1, r13)
            if (r2 == 0) goto L61
            float r1 = (float) r7
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L61
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L63
        L61:
            r5 = r5 | 2
        L63:
            java.lang.String r6 = ", updateOrientation="
            java.lang.String r4 = "onViewSizeUpdate: cost time "
            java.lang.String r3 = "DuxBreakPointController"
            if (r5 == 0) goto L8b
            r12.LJFF(r5, r8, r7, r13)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r4)
            long r0 = android.os.SystemClock.uptimeMillis()
            long r0 = r0 - r10
            r2.append(r0)
            r2.append(r6)
            r2.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C1EI9.LIZ(r3, r0)
        L8a:
            return
        L8b:
            int r0 = r16.width()
            if (r0 <= 0) goto L8a
            int r0 = r16.height()
            if (r0 <= 0) goto L8a
            int r1 = r15.width()
            int r0 = r15.height()
            if (r1 <= r0) goto Le6
            r2 = 1
        La2:
            int r1 = r16.width()
            int r0 = r16.height()
            if (r1 > r0) goto Lad
            r9 = 0
        Lad:
            if (r2 == r9) goto L8a
            int r1 = r15.width()
            int r0 = r16.width()
            if (r1 == r0) goto Lba
            r5 = 1
        Lba:
            int r1 = r15.height()
            int r0 = r16.height()
            if (r1 == r0) goto Lc6
            r5 = r5 | 2
        Lc6:
            r12.LJFF(r5, r8, r7, r13)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r4)
            long r0 = android.os.SystemClock.uptimeMillis()
            long r0 = r0 - r10
            r2.append(r0)
            r2.append(r6)
            r2.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C1EI9.LIZ(r3, r0)
            return
        Le6:
            r2 = 0
            goto La2
        Le8:
            r5 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.window.controller.DuxBreakPointController.LIZLLL(android.view.View, int, android.graphics.Rect, android.graphics.Rect):void");
    }

    public final void LJFF(int i, int i2, int i3, View view) {
        BreakPointClass breakPointClassPrevious;
        BreakPointClass breakPointClassPrevious2;
        Object next;
        Object next2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        boolean z;
        boolean z2;
        int iLIZIZ;
        boolean z3;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4 = null;
        if (!DuxConfig.LIZ && !DuxConfig.LIZIZ) {
            C1EI9.LIZIZ("DuxBreakPointController", "updateViewBreakPoint：only support pad or fold!", null);
            return;
        }
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        if (f > 0.0f && i2 > 0 && i3 > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - this.e < 500) {
                int i4 = this.f;
                if (i4 == 0) {
                    this.d = jUptimeMillis;
                }
                this.f = i4 + 1;
            } else {
                this.f = 0;
                this.d = 0L;
            }
            this.e = jUptimeMillis;
            long j = this.d;
            if (j > 0 && jUptimeMillis - j > 30000 && this.j) {
                this.j = false;
                StringBuilder sb = new StringBuilder();
                CopyOnWriteArraySet copyOnWriteArraySetLIZIZ = C1I10.LIZIZ(view);
                if (copyOnWriteArraySetLIZIZ != null) {
                    Iterator it = copyOnWriteArraySetLIZIZ.iterator();
                    while (it.hasNext()) {
                        sb.append(((C833520Wg7) it.next()).b.toString());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                String string = view.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                DuxWindowConfigMobHelper.LIZ(string, string2);
            }
            this.g = SystemClock.uptimeMillis();
            StringsKt.clear(this.i);
            this.h = 0;
            float f2 = i2 / f;
            float f3 = i3 / f;
            AvailableWindowSize availableWindowSize = new AvailableWindowSize(f2, f3);
            List<BreakPointClass> list = BreakPointConfig.LIZLLL;
            ListIterator<BreakPointClass> listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    breakPointClassPrevious = listIterator.previous();
                    if (f2 >= breakPointClassPrevious.LIZ) {
                        break;
                    }
                } else {
                    breakPointClassPrevious = null;
                    break;
                }
            }
            BreakPointClass breakPointClass = breakPointClassPrevious;
            if (breakPointClass == null) {
                breakPointClass = BreakPointClass.LIZJ;
            }
            List<BreakPointClass> list2 = BreakPointConfig.LIZLLL;
            ListIterator<BreakPointClass> listIterator2 = list2.listIterator(list2.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    breakPointClassPrevious2 = listIterator2.previous();
                    if (f3 >= breakPointClassPrevious2.LIZ) {
                        break;
                    }
                } else {
                    breakPointClassPrevious2 = null;
                    break;
                }
            }
            BreakPointClass breakPointClass2 = breakPointClassPrevious2;
            if (breakPointClass2 == null) {
                breakPointClass2 = BreakPointClass.LIZJ;
            }
            BreakPointUpdate breakPointUpdate = new BreakPointUpdate(i, breakPointClass, breakPointClass2, availableWindowSize, new WeakReference(view));
            Iterator<T> it2 = BreakPointConfig.LIZLLL.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((BreakPointClass) next).LIZ > breakPointClass.LIZ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BreakPointClass breakPointClass3 = (BreakPointClass) next;
            if (breakPointClass3 == null) {
                breakPointClass3 = l;
            }
            Iterator<T> it3 = BreakPointConfig.LIZLLL.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    if (((BreakPointClass) next2).LIZ > breakPointClass2.LIZ) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            BreakPointClass breakPointClass4 = (BreakPointClass) next2;
            if (breakPointClass4 == null) {
                breakPointClass4 = l;
            }
            C1I10.LJIIJJI(view, breakPointClass.LIZ * f, breakPointClass3.LIZ * f, 1);
            C1I10.LJIIJJI(view, breakPointClass2.LIZ * f, breakPointClass4.LIZ * f, 2);
            Activity activityLIZ = C648270POc.LIZ(view);
            if (activityLIZ != null) {
                int i5 = breakPointUpdate.LIZ;
                BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
                BreakPointClass breakPointClass5 = breakPointUpdate.LIZJ;
                AvailableWindowSize viewSize = breakPointUpdate.getPageSize();
                C1I10.LIZ.put(Integer.valueOf(System.identityHashCode(view)), breakPointUpdate);
                List<BreakPointClass> list3 = BreakPointConfig.LIZLLL;
                if (C10M7.LIZ(i5)) {
                    C815570VsG c815570VsG = horizontalBreakPoint.LIZIZ;
                    int i6 = c815570VsG.LIZJ;
                    this.a = Float.valueOf(((viewSize.LIZJ - (i6 * 2)) - ((r7 - 1) * c815570VsG.LIZIZ)) / c815570VsG.LIZ);
                }
                DuxWindowSizeController duxWindowSizeController = DuxWindowSizeController.a;
                Intrinsics.checkNotNullParameter(viewSize, "viewSize");
                Set<Integer> set = C0X0A.LIZ;
                C0X0B c0x0bLIZIZ = C0X0A.LIZIZ(activityLIZ, viewSize.LIZJ, viewSize.LIZLLL);
                Window window = activityLIZ.getWindow();
                if (window != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                }
                int i7 = C1I10.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).LIZJ;
                if (i7 != -1 && i7 != c0x0bLIZIZ.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z4 = DuxConfig.LIZIZ;
                int i8 = DuxConfig.LIZJ;
                if (z4) {
                    iLIZIZ = DuxComponentServiceImpl.LIZ().LIZIZ(activityLIZ);
                    Window window2 = activityLIZ.getWindow();
                    if (window2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = null;
                    }
                    int i9 = C1I10.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3).LJIIJ;
                    if (i9 != 0 && i9 != iLIZIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                    iLIZIZ = 0;
                }
                int i10 = c0x0bLIZIZ.LIZ;
                if (i10 == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z5 = c0x0bLIZIZ.LIZJ;
                boolean z6 = c0x0bLIZIZ.LIZIZ;
                Window window3 = activityLIZ.getWindow();
                if (window3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3);
                }
                C1I11 c1i11 = new C1I11(i5, viewSize, i10, z, z3, z5, z6, z4, i8, z2, iLIZIZ, new WeakReference(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4));
                Window window4 = activityLIZ.getWindow();
                if (window4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window4);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                }
                C1I10.LJIIL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, c1i11);
                this.h += this.c.size();
                Iterator<OnBreakPointChangeListener> it4 = this.c.iterator();
                while (it4.hasNext()) {
                    OnBreakPointChangeListener next3 = it4.next();
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    List<BreakPointClass> list4 = BreakPointConfig.LIZLLL;
                    if (C10M7.LIZ(i5)) {
                        next3.onChange(new BreakPointUpdate(1, horizontalBreakPoint, breakPointClass5, viewSize, new WeakReference(view)));
                    }
                    if ((i5 & 2) == 2) {
                        next3.onChange(new BreakPointUpdate(2, horizontalBreakPoint, breakPointClass5, viewSize, new WeakReference(view)));
                    }
                    Intrinsics.checkNotNull(next3);
                    String strLIZIZ = LIZIZ(next3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZIZ);
                    sb2.append('_');
                    sb2.append(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos);
                    sb2.append(" ;");
                    this.i.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateGlobalWindowSizeChanged: cost time ");
                    sb3.append(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos);
                    sb3.append(",orientation=");
                    sb3.append(i5);
                    sb3.append(",listener=");
                    sb3.append(next3);
                    C1EI9.LIZ("DuxBreakPointController", StringBuilderCache.release(sb3));
                }
            }
            NextLiveData nextLiveDataLJI = C1I10.LJI(view);
            if (nextLiveDataLJI != null) {
                nextLiveDataLJI.postValue(breakPointUpdate);
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updateWindowBreakPoint: size error! density=");
        sb4.append(f);
        sb4.append(",width=");
        sb4.append(i2);
        sb4.append(",height=");
        sb4.append(i3);
        C1EI9.LIZIZ("DuxBreakPointController", StringBuilderCache.release(sb4), null);
    }
}
