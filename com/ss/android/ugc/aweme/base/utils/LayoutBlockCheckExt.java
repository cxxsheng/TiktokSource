package com.ss.android.ugc.aweme.base.utils;

import X.C0WV8;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.ViewStubCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.LayoutBlockCheckExt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LayoutBlockCheckExt {
    public final View LIZ;
    public long LIZIZ;
    public final Lazy LIZJ;
    public final List<View> LIZLLL;

    public LayoutBlockCheckExt(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = root;
        this.LIZIZ = System.currentTimeMillis() + PageSessionHandleDelay.DEFAULT;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((LayoutBlockCheckExt$mainThread$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.base.utils.LayoutBlockCheckExt$mainThread$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LayoutBlockCheckExt$mainThread$2_invoke");
                return transmitHandler;
            }
        });
        this.LIZLLL = new ArrayList();
    }

    public static void LIZIZ(View view) throws Resources.NotFoundException {
        Activity activityLIZ = C0WV8.LIZ(view.getContext());
        if (activityLIZ != null && view.getId() > 0) {
            try {
                Resources resources = activityLIZ.getResources();
                if (resources != null) {
                    resources.getResourceName(view.getId());
                }
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.lay16", "m", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    public final void onMotionEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= this.LIZIZ) {
            return;
        }
        ((Handler) this.LIZJ.getValue()).postDelayed(new Runnable() { // from class: X.08CT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                final LayoutBlockCheckExt layoutBlockCheckExt = this.a;
                if (layoutBlockCheckExt.LIZ.isAttachedToWindow()) {
                    ((ArrayList) layoutBlockCheckExt.LIZLLL).clear();
                    long jNanoTime = System.nanoTime();
                    layoutBlockCheckExt.LIZ(layoutBlockCheckExt.LIZ);
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("full check cost nanoseconds: ");
                    sb.append(jNanoTime2);
                    StringBuilderCache.release(sb);
                    final List list = CollectionsKt___CollectionsKt.toList(layoutBlockCheckExt.LIZLLL);
                    boolean z = !list.isEmpty();
                    ((ArrayList) layoutBlockCheckExt.LIZLLL).clear();
                    if (z) {
                        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                            ((Handler) layoutBlockCheckExt.LIZJ.getValue()).post(new Runnable() { // from class: X.08CS
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws Resources.NotFoundException {
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        ((View) it.next()).requestLayout();
                                    }
                                    View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                                    if (view == null) {
                                        return;
                                    }
                                    layoutBlockCheckExt.getClass();
                                    LayoutBlockCheckExt.LIZIZ(view);
                                }
                            });
                            return;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((View) it.next()).requestLayout();
                        }
                        View view = (View) CollectionsKt___CollectionsKt.firstOrNull(list);
                        if (view == null) {
                            return;
                        }
                        LayoutBlockCheckExt.LIZIZ(view);
                    }
                }
            }
        }, 100L);
        this.LIZIZ = jCurrentTimeMillis + PageSessionHandleDelay.DEFAULT;
    }

    public final void LIZ(View view) {
        if (!(view instanceof ViewStub) && !(view instanceof ViewStubCompat) && view.getVisibility() != 8 && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewStub) && !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewStubCompat) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                        if (!z && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.isLayoutRequested() && !viewGroup.isLayoutRequested()) {
                            ((ArrayList) this.LIZLLL).add(view);
                            z = true;
                        }
                        LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                } else {
                    return;
                }
            }
        }
    }
}
