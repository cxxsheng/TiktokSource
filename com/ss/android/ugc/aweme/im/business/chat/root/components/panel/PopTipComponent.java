package com.ss.android.ugc.aweme.im.business.chat.root.components.panel;

import X.InterfaceC1719600ujz;
import Y.AComparatorS813S0100000_34;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PopTipComponent extends BaseImComponent {
    public final SessionInfo g;
    public InterfaceC1719600ujz h;
    public final int i;
    public final PriorityQueue<InterfaceC1719600ujz> j;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        this.h = null;
        this.j.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0 A[PHI: r1
      0x00c0: PHI (r1v2 com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible) = 
      (r1v1 com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible)
      (r1v6 com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible)
     binds: [B:25:0x00aa, B:32:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ() {
        /*
            r9 = this;
            X.0ujz r0 = r9.h
            if (r0 == 0) goto L5
            return
        L5:
            java.util.PriorityQueue<X.0ujz> r0 = r9.j
            boolean r0 = r0.isEmpty()
            r7 = 0
            r8 = 0
            if (r0 != 0) goto L68
            java.util.PriorityQueue<X.0ujz> r0 = r9.j
            java.lang.Object r6 = r0.poll()
            X.0ujz r6 = (X.InterfaceC1719600ujz) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            X.0ugK r0 = r6.canShow()
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L5
            r9.h = r6
            java.lang.String r5 = r6.LJII()
            r6.LIZIZ()
            com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType r0 = r6.LIZLLL()
            if (r0 != 0) goto L69
            r7 = 1
        L32:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#launchTarget:"
            r1.append(r0)
            java.lang.Class r0 = r6.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = ", isIntercepted?:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", priority:"
            r1.append(r0)
            int r0 = r6.getPriority()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BaseImComponent(PopTip)"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
            if (r7 != 0) goto L68
            r6.LJIIJJI()
        L68:
            return
        L69:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r9.g
            int r0 = r0.getChatType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp.LIZ(r0)
            r4 = 5000(0x1388, float:7.006E-42)
            if (r0 == 0) goto L96
            androidx.fragment.app.FragmentActivity r2 = r9.getActivity()
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi> r1 = com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi) r1
            if (r1 == 0) goto L32
            com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType r0 = r6.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.showPopTip(r0, r5, r4)
            goto L32
        L96:
            androidx.fragment.app.FragmentActivity r3 = r9.getActivity()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L32
            if (r3 == 0) goto L32
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi.class
            com.ss.android.ugc.aweme.RipsScene r2 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r3, r0, r2)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible) r1
            if (r1 != 0) goto Lc0
            if (r3 == 0) goto Lcc
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r3, r0, r2)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi) r1
        Lb6:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible
            if (r0 == 0) goto Lbb
            r8 = r1
        Lbb:
            r1 = r8
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible) r1
            if (r1 == 0) goto L32
        Lc0:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType r0 = r6.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.showPopTip(r0, r5, r4)
            goto L32
        Lcc:
            r1 = r8
            goto Lb6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent.LJIJ():void");
    }

    public final void LJIJJ(InterfaceC1719600ujz component) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.j.contains(component)) {
            this.j.remove(component);
        }
    }

    public PopTipComponent(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.g = sessionInfo;
        this.i = 20;
        this.j = new PriorityQueue<>(20, new AComparatorS813S0100000_34((Function2) AFLambdaS447S0000000_34.get$arr$(5), 2));
    }

    public final void LJIJI(InterfaceC1719600ujz component) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.j.size() == this.i) {
            IMLog.LIZJ("PopTipQueueError:cannot register. reachTheMaxSize");
            return;
        }
        try {
            this.j.add(component);
            IMLog.i("BaseImComponent(PopTip)", "#registerPop(" + component.getClass().getSimpleName() + ", priority: " + component.getPriority() + "):size" + this.j.size());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.com7.pa.pop20", "regpop1com2", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("PopTipQueueError:" + e.getMessage());
        }
    }
}
