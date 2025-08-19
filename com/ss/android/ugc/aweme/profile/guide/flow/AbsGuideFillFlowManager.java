package com.ss.android.ugc.aweme.profile.guide.flow;

import X.C1323900kRl;
import X.InterfaceC1327290kXE;
import X.InterfaceC1327330kXI;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class AbsGuideFillFlowManager {
    public final InterfaceC1327330kXI LIZ;
    public final Lazy LIZIZ;

    public abstract List<InterfaceC1327290kXE> LIZ();

    public abstract String LIZJ(List<? extends InterfaceC1327290kXE> list);

    public abstract void LJ(boolean z, boolean z2);

    public abstract void LJFF();

    public abstract boolean LJI();

    public static User LIZIZ() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return curUser;
    }

    public final List<InterfaceC1327290kXE> LIZLLL() {
        return (List) this.LIZIZ.getValue();
    }

    public AbsGuideFillFlowManager(InterfaceC1327330kXI mScene) {
        Intrinsics.checkNotNullParameter(mScene, "mScene");
        this.LIZ = mScene;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 574));
    }

    public final void LJII(FragmentManager fragmentManager, Function1<? super Boolean, Unit> flowCallback) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(flowCallback, "flowCallback");
        if (!LIZLLL().isEmpty()) {
            for (InterfaceC1327290kXE interfaceC1327290kXE : LIZLLL()) {
                interfaceC1327290kXE.LJ(new ALambdaS501S0200000_28((Function1) flowCallback, (Function1<? super Boolean, Unit>) this, (AbsGuideFillFlowManager) 67));
                interfaceC1327290kXE.LIZJ(fragmentManager);
            }
            LIZLLL().get(0).showDialog();
            C1323900kRl.LIZIZ(LIZLLL().get(0).getType(), "show", this.LIZ.getEnterFrom(), this.LIZ.getEnterMethod(), this.LIZ.LIZ());
            flowCallback.invoke(Boolean.TRUE);
            LJFF();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIIIIZZ(java.lang.String[] r5, final com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFlowParam r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = r5.length
            r3.<init>(r0)
            int r2 = r5.length
            r1 = 0
        Ld:
            if (r1 >= r2) goto L7a
            r4 = r5[r1]
            int r0 = r4.hashCode()
            switch(r0) {
                case -1405959847: goto L6c;
                case -1249512767: goto L5e;
                case -907977868: goto L50;
                case 70690926: goto L42;
                case 1069376125: goto L34;
                case 1901043637: goto L26;
                default: goto L18;
            }
        L18:
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere()
            X.0kRh r0 = new X.0kRh
            r0.<init>()
        L20:
            r3.add(r0)
            int r1 = r1 + 1
            goto Ld
        L26:
            java.lang.String r0 = "location"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L18
            X.0kRf r0 = new X.0kRf
            r0.<init>()
            goto L20
        L34:
            java.lang.String r0 = "birthday"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L18
            X.0kXF r0 = new X.0kXF
            r0.<init>()
            goto L20
        L42:
            java.lang.String r0 = "nickname"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L18
            X.0kRj r0 = new X.0kRj
            r0.<init>(r6)
            goto L20
        L50:
            java.lang.String r0 = "school"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L18
            X.0kXH r0 = new X.0kXH
            r0.<init>()
            goto L20
        L5e:
            java.lang.String r0 = "gender"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L18
            X.0kX8 r0 = new X.0kX8
            r0.<init>()
            goto L20
        L6c:
            java.lang.String r0 = "avatar"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L18
            X.0kS4 r0 = new X.0kS4
            r0.<init>()
            goto L20
        L7a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager.LJIIIIZZ(java.lang.String[], com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFlowParam):java.util.List");
    }
}
