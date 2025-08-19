package com.ss.android.ugc.aweme.collect.mob;

import X.C1917830zti;
import X.InterfaceC1917860ztl;
import X.ViewTreeObserverOnDrawListenerC1917840ztj;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collect.mob.VisibilityMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VisibilityMonitor {
    public final ViewTreeObserver LIZ;
    public long LIZIZ;
    public final HashSet<View> LIZJ;
    public final Map<String, InterfaceC1917860ztl> LIZLLL;
    public final Map<String, VisibilityStatus> LJ;
    public final TransmitHandler LJFF;
    public final ViewTreeObserverOnDrawListenerC1917840ztj LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VisibilityStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VisibilityStatus[] $VALUES;
        public static final VisibilityStatus INIT;
        public static final VisibilityStatus INVISIBLE;
        public static final VisibilityStatus VISIBLE_FULLY;
        public static final VisibilityStatus VISIBLE_PARTLY;

        public static EnumEntries<VisibilityStatus> getEntries() {
            return $ENTRIES;
        }

        public static VisibilityStatus[] values() {
            return (VisibilityStatus[]) $VALUES.clone();
        }

        static {
            VisibilityStatus visibilityStatus = new VisibilityStatus("INIT", 0);
            INIT = visibilityStatus;
            VisibilityStatus visibilityStatus2 = new VisibilityStatus("VISIBLE_PARTLY", 1);
            VISIBLE_PARTLY = visibilityStatus2;
            VisibilityStatus visibilityStatus3 = new VisibilityStatus("VISIBLE_FULLY", 2);
            VISIBLE_FULLY = visibilityStatus3;
            VisibilityStatus visibilityStatus4 = new VisibilityStatus("INVISIBLE", 3);
            INVISIBLE = visibilityStatus4;
            VisibilityStatus[] visibilityStatusArr = {visibilityStatus, visibilityStatus2, visibilityStatus3, visibilityStatus4};
            $VALUES = visibilityStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(visibilityStatusArr);
        }

        public static VisibilityStatus valueOf(String str) {
            return (VisibilityStatus) Enum.valueOf(VisibilityStatus.class, str);
        }

        public VisibilityStatus(String str, int i) {
        }
    }

    public final void LIZ() {
        String str;
        VisibilityStatus visibilityStatus;
        InterfaceC1917860ztl interfaceC1917860ztl;
        if (this.LIZJ.size() == 0) {
            return;
        }
        System.currentTimeMillis();
        Iterator<View> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            View next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            View view = next;
            Object tag = view.getTag(R.id.t_6_res_0x7f0a8561);
            if ((tag instanceof String) && (str = (String) tag) != null) {
                if (!view.isAttachedToWindow()) {
                    visibilityStatus = VisibilityStatus.INVISIBLE;
                } else {
                    Rect rect = new Rect();
                    if (view.getLocalVisibleRect(rect)) {
                        if (rect.left == 0 && rect.right == view.getWidth() && rect.top == 0 && rect.bottom == view.getHeight()) {
                            Rect rect2 = new Rect();
                            view.getGlobalVisibleRect(rect2);
                            Object parent = view.getParent();
                            if (parent instanceof ViewGroup) {
                                View view2 = (View) parent;
                                while (view2 != null) {
                                    Rect rect3 = new Rect();
                                    view2.getGlobalVisibleRect(rect3);
                                    if (rect3.contains(rect2)) {
                                        Object parent2 = view2.getParent();
                                        if (!(parent2 instanceof ViewGroup)) {
                                            break;
                                        } else {
                                            view2 = (View) parent2;
                                        }
                                    } else {
                                        visibilityStatus = VisibilityStatus.VISIBLE_PARTLY;
                                        break;
                                    }
                                }
                            }
                            visibilityStatus = VisibilityStatus.VISIBLE_FULLY;
                        } else {
                            visibilityStatus = VisibilityStatus.VISIBLE_PARTLY;
                            break;
                        }
                    } else {
                        visibilityStatus = VisibilityStatus.INVISIBLE;
                    }
                }
                Object obj = ((LinkedHashMap) this.LJ).get(str);
                if (obj == null) {
                    obj = VisibilityStatus.INIT;
                }
                if (C1917830zti.LIZ[visibilityStatus.ordinal()] == 1 && obj != VisibilityStatus.VISIBLE_FULLY && (interfaceC1917860ztl = (InterfaceC1917860ztl) ((LinkedHashMap) this.LIZLLL).get(str)) != null) {
                    interfaceC1917860ztl.LIZ(view, str);
                }
                this.LJ.put(str, visibilityStatus);
            }
        }
        System.currentTimeMillis();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ztj] */
    public VisibilityMonitor(ViewTreeObserver viewTreeObserver) {
        Intrinsics.checkNotNullParameter(viewTreeObserver, "viewTreeObserver");
        this.LIZ = viewTreeObserver;
        this.LIZJ = new HashSet<>();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VisibilityMonitor_<init>_mainHandler");
        this.LJFF = transmitHandler;
        this.LJI = new ViewTreeObserver.OnDrawListener() { // from class: X.0ztj
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                VisibilityMonitor visibilityMonitor = this.a;
                QmiHandler.removeMessages2(visibilityMonitor.LJFF, 0);
                visibilityMonitor.LJFF.postDelayed(new RunnableC1917850ztk(visibilityMonitor), 100L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - visibilityMonitor.LIZIZ >= 500) {
                    visibilityMonitor.LIZIZ = jCurrentTimeMillis;
                    visibilityMonitor.LIZ();
                }
            }
        };
    }
}
