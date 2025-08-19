package com.ss.android.ugc.aweme.profile.guide.flow;

import X.C1323900kRl;
import X.InterfaceC1327290kXE;
import X.InterfaceC1327330kXI;
import X.InterfaceC1327410kXQ;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class AbsProfileGuideFillFlowDelegate implements InterfaceC1327290kXE {
    public InterfaceC1327290kXE LIZ;
    public InterfaceC1327290kXE LIZIZ;
    public Function1<? super Boolean, Unit> LIZJ;
    public InterfaceC1327410kXQ LIZLLL;
    public boolean LJ;
    public String LJFF;
    public FragmentManager LJI;
    public InterfaceC1327330kXI LJII;

    public abstract InterfaceC1327410kXQ LJI();

    @Override // X.InterfaceC1327290kXE
    public final boolean LIZIZ() {
        return this.LJ;
    }

    public static User LJFF() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return curUser;
    }

    public final FragmentManager LJII() {
        FragmentManager fragmentManager = this.LJI;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFragmentManager");
        return null;
    }

    @Override // X.InterfaceC1327290kXE
    public final void showDialog() {
        boolean z;
        InterfaceC1327410kXQ interfaceC1327410kXQ = this.LIZLLL;
        if (interfaceC1327410kXQ == null) {
            InterfaceC1327410kXQ interfaceC1327410kXQLJI = LJI();
            interfaceC1327410kXQLJI.setOnDismissListener(new AbsProfileGuideFillFlowDelegate$showDialog$1$1(this));
            interfaceC1327410kXQLJI.setOnProfileUpdateListener(new ALambdaS859S0100000_28(this, 575));
            boolean z2 = true;
            if (this.LIZIZ == null) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1327410kXQLJI.setFirstFlag(z);
            if (this.LIZ != null) {
                z2 = false;
            }
            interfaceC1327410kXQLJI.setLastFlag(z2);
            interfaceC1327410kXQLJI.setTitle(this.LJFF);
            interfaceC1327410kXQLJI.setScene(this.LJII);
            this.LIZLLL = interfaceC1327410kXQLJI;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialogType=");
        sb.append(interfaceC1327410kXQ.getDialogType());
        sb.append(", showNow");
        C1323900kRl.LIZ(StringBuilderCache.release(sb));
        interfaceC1327410kXQ.showNow(LJII(), interfaceC1327410kXQ.getDialogTag());
    }

    @Override // X.InterfaceC1327290kXE
    public final void LJ(Function1<? super Boolean, Unit> function1) {
        this.LIZJ = function1;
    }

    @Override // X.InterfaceC1327290kXE
    public final void setDialogTitle(String str) {
        this.LJFF = str;
    }

    @Override // X.InterfaceC1327290kXE
    public final void LIZ(InterfaceC1327290kXE next) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.LIZ = next;
    }

    @Override // X.InterfaceC1327290kXE
    public final void LIZJ(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.LJI = fragmentManager;
    }

    @Override // X.InterfaceC1327290kXE
    public final void LIZLLL(InterfaceC1327290kXE previous) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        this.LIZIZ = previous;
    }

    @Override // X.InterfaceC1327290kXE
    public final void setScene(InterfaceC1327330kXI scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJII = scene;
    }

    public final void LJIIIIZZ(String str) {
        String enterFrom;
        String enterMethod;
        String type = getType();
        InterfaceC1327330kXI interfaceC1327330kXI = this.LJII;
        String strLIZ = null;
        if (interfaceC1327330kXI != null) {
            enterFrom = interfaceC1327330kXI.getEnterFrom();
        } else {
            enterFrom = null;
        }
        InterfaceC1327330kXI interfaceC1327330kXI2 = this.LJII;
        if (interfaceC1327330kXI2 != null) {
            enterMethod = interfaceC1327330kXI2.getEnterMethod();
        } else {
            enterMethod = null;
        }
        InterfaceC1327330kXI interfaceC1327330kXI3 = this.LJII;
        if (interfaceC1327330kXI3 != null) {
            strLIZ = interfaceC1327330kXI3.LIZ();
        }
        C1323900kRl.LIZIZ(type, str, enterFrom, enterMethod, strLIZ);
    }
}
