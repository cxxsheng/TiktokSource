package com.ss.android.ugc.aweme.teen.base.utils;

import X.C1303940jvZ;
import X.C1305340jxp;
import X.InterfaceC1036180cxh;
import X.RunnableC1305460jy1;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenPopoverHelper implements DuxPopover.OnBubbleDismissListener, InterfaceC1036180cxh, DuxPopover.OnBubbleClickListener {
    public static TeenPopoverHelper LJ;
    public final TeenPopoverConfigure LIZ;
    public final int LIZIZ;
    public DuxPopover LIZJ;
    public final RunnableC1305460jy1 LIZLLL;

    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
    public final void clickBubble() {
        this.LIZ.getClass();
    }

    @Override // X.InterfaceC1036180cxh
    public final void bubbleShow() {
        Function0<Unit> function0 = this.LIZ.LJIIIZ;
        if (function0 != null) {
            function0.invoke();
        }
        LJ = this;
    }

    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
    public final void bubbleDismiss() {
        Integer numValueOf;
        Function0<Unit> function0 = this.LIZ.LJIIJ;
        if (function0 != null) {
            function0.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubbleDismiss popoverTag:");
        sb.append(this.LIZIZ);
        sb.append(" currentPopover?.popoverTag:");
        TeenPopoverHelper teenPopoverHelper = LJ;
        if (teenPopoverHelper != null) {
            numValueOf = Integer.valueOf(teenPopoverHelper.LIZIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log(4, "TeenPopoverHelper", StringBuilderCache.release(sb));
        LJ = null;
    }

    public final void LIZIZ() {
        Activity activity;
        View viewLIZ;
        TeenPopoverConfigure teenPopoverConfigure = this.LIZ;
        WeakReference<Activity> weakReference = teenPopoverConfigure.LIZ;
        if (weakReference != null && (activity = weakReference.get()) != null && (viewLIZ = teenPopoverConfigure.LIZ()) != null && teenPopoverConfigure.LJFF.length() != 0 && teenPopoverConfigure.LJIIJJI > 0) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setBubbleText(teenPopoverConfigure.LJFF);
            builder.setOutSideTouchable(false);
            builder.setAutoDismissDelayMillis(teenPopoverConfigure.LJIIJJI);
            builder.setTextSize(teenPopoverConfigure.LJI);
            builder.getClass();
            builder.LIZ(teenPopoverConfigure.LIZJ);
            builder.setBgColor(teenPopoverConfigure.LJIIIIZZ);
            builder.setXOffset(teenPopoverConfigure.LIZLLL);
            builder.setYOffset(teenPopoverConfigure.LJ);
            builder.LJIJ = teenPopoverConfigure.LJII;
            builder.setOnDismissListener(this);
            builder.getClass();
            builder.LJIJJLI = this;
            builder.setOnClickListener(this);
            DuxPopover duxPopoverBuild = builder.build();
            this.LIZJ = duxPopoverBuild;
            if (duxPopoverBuild != null) {
                duxPopoverBuild.show(viewLIZ, teenPopoverConfigure.LIZJ, teenPopoverConfigure.LJIIL, teenPopoverConfigure.LJIILIIL, teenPopoverConfigure.LIZLLL, teenPopoverConfigure.LJ);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TeenPopoverHelper(TeenPopoverConfigure teenPopoverConfigure) {
        int iIntValue;
        Integer num = teenPopoverConfigure.LJIILJJIL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this(teenPopoverConfigure, iIntValue);
    }

    @Subscribe
    public final void cancel(C1303940jvZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DuxPopover duxPopover = this.LIZJ;
        if (duxPopover != null && duxPopover.isShowing()) {
            dismiss$default(this, false, 1, null);
            return;
        }
        View viewLIZ = this.LIZ.LIZ();
        if (viewLIZ != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewLIZ, this.LIZLLL);
        }
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this)) {
            return;
        }
        eventBus.unregister(this);
    }

    public final void LIZ(long j) {
        boolean z;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasPopoverShow：");
        int i = 0;
        if (LJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" popoverTag:");
        sb.append(this.LIZIZ);
        sb.append(" currentPopover?.popoverTag:");
        TeenPopoverHelper teenPopoverHelper = LJ;
        if (teenPopoverHelper != null) {
            numValueOf = Integer.valueOf(teenPopoverHelper.LIZIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log(4, "TeenPopoverHelper", StringBuilderCache.release(sb));
        TeenPopoverHelper teenPopoverHelper2 = LJ;
        if (teenPopoverHelper2 != null) {
            int i2 = this.LIZIZ;
            if (teenPopoverHelper2 != null) {
                i = teenPopoverHelper2.LIZIZ;
            }
            if (i2 < i) {
                return;
            }
            if (teenPopoverHelper2 != null) {
                View viewLIZ = teenPopoverHelper2.LIZ.LIZ();
                if (viewLIZ != null) {
                    TimonTransmit.android_view_View_removeCallbacks(viewLIZ, teenPopoverHelper2.LIZLLL);
                }
                EventBus eventBus = EventBus.getDefault();
                if (eventBus.isRegistered(teenPopoverHelper2)) {
                    eventBus.unregister(teenPopoverHelper2);
                }
            }
            TeenPopoverHelper teenPopoverHelper3 = LJ;
            if (teenPopoverHelper3 != null) {
                DuxPopover duxPopover = teenPopoverHelper3.LIZJ;
                if (duxPopover != null) {
                    duxPopover.LJFF();
                }
                C1305340jxp.LIZ();
            }
        }
        View viewLIZ2 = this.LIZ.LIZ();
        if (viewLIZ2 != null) {
            TimonTransmit.android_view_View_postDelayed(viewLIZ2, this.LIZLLL, j);
        }
        LJ = this;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0jy1] */
    public TeenPopoverHelper(TeenPopoverConfigure configure, int i) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZ = configure;
        this.LIZIZ = i;
        this.LIZLLL = new Runnable() { // from class: X.0jy1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this)) {
            eventBus.register(this);
        }
    }

    public static void dismiss$default(TeenPopoverHelper teenPopoverHelper, boolean z, int i, Object obj) {
        if ((i & 1) == 0 && z) {
            DuxPopover duxPopover = teenPopoverHelper.LIZJ;
            if (duxPopover != null) {
                duxPopover.LJFF();
            }
        } else {
            DuxPopover duxPopover2 = teenPopoverHelper.LIZJ;
            if (duxPopover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
            }
        }
        C1305340jxp.LIZ();
    }
}
