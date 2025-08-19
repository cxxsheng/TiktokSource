package com.ss.android.ugc.aweme.familiar.innerview.leftcorner;

import X.C0XW1;
import X.C1146530fpg;
import X.C19512011Fj;
import X.C20517915Ag;
import X.C20611015eD;
import X.C20611215eF;
import X.C20611815eL;
import X.InterfaceC2209291BSa;
import X.InterfaceC853660XUb;
import X.ViewOnTouchListenerC1362880lSd;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes38.dex */
public final class ExtensionEntrance extends C20517915Ag {
    public final Lazy c;
    public View d;
    public Function1<? super C20611215eF, Unit> e;
    public Function1<? super List<C20611215eF>, Unit> f;
    public List<C20611215eF> g;
    public Function1<? super View, Unit> h;
    public Lambda i;
    public final C20611015eD j;
    public final ViewOnTouchListenerC1362880lSd k;

    @Override // X.C20517915Ag
    public final String LJ() {
        return "更多功能";
    }

    public final FragmentActivity LJIILIIL() {
        Context context = this.a.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) context;
    }

    public final String getEnterFrom() {
        KeyEventDispatcher.Component componentLJIILIIL = LJIILIIL();
        if (componentLJIILIIL instanceof IMainActivity) {
            ActivityResultCaller curFragment = ((IMainActivity) componentLJIILIIL).getCurFragment();
            if (curFragment instanceof InterfaceC2209291BSa) {
                InterfaceC2209291BSa interfaceC2209291BSa = (InterfaceC2209291BSa) curFragment;
                if (C1146530fpg.LIZ(interfaceC2209291BSa.getEnterFrom(), "")) {
                    return "homepage_hot";
                }
                String enterFrom = interfaceC2209291BSa.getEnterFrom();
                Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
                return enterFrom;
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20524115Cq LIZ() {
        /*
            r10 = this;
            X.15Cq r4 = new X.15Cq
            com.bytedance.keva.Keva r0 = X.C20611815eL.LIZ
            X.15eM r0 = X.C20611915eM.LIZ
            r0.getClass()
            X.11Fh r0 = X.C20611915eM.LIZIZ
            if (r0 == 0) goto L71
            java.lang.String r3 = r0.LIZIZ()
            r2 = 2131238327(0x7f081db7, float:1.809293E38)
            if (r3 == 0) goto L71
            int r1 = r3.hashCode()
            r0 = -1390547552(0xffffffffad1deda0, float:-8.97718E-12)
            if (r1 == r0) goto L61
            r0 = -963954261(0xffffffffc68b39ab, float:-17820.834)
            if (r1 == r0) goto L54
            r0 = -699077824(0xffffffffd654eb40, float:-5.8526714E13)
            if (r1 != r0) goto L71
            java.lang.String r0 = "icon_nav_list"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L71
            r0 = 2131238476(0x7f081e4c, float:1.8093232E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L38:
            if (r0 == 0) goto L71
            int r5 = r0.intValue()
        L3e:
            java.lang.Integer r0 = X.C20611815eL.LIZIZ()
            if (r0 == 0) goto L50
            int r6 = r0.intValue()
        L48:
            r7 = 0
            r9 = 28
            r8 = r7
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        L50:
            r6 = 2131238326(0x7f081db6, float:1.8092928E38)
            goto L48
        L54:
            java.lang.String r0 = "icon_camera"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L71
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            goto L38
        L61:
            java.lang.String r0 = "icon_plus"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L71
            r0 = 2131238388(0x7f081df4, float:1.8093053E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L38
        L71:
            r5 = 2131238327(0x7f081db7, float:1.809293E38)
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.innerview.leftcorner.ExtensionEntrance.LIZ():X.15Cq");
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        View viewPB0;
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            viewPB0 = topCornerAbility.PB0(LJI());
        } else {
            viewPB0 = null;
        }
        this.d = viewPB0;
        this.h = new ALambdaS926S0100000_42(this, 203);
        this.e = new ALambdaS926S0100000_42(this, 204);
        this.f = new ALambdaS926S0100000_42(this, 205);
        List listLIZ = C20611815eL.LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            arrayList.add(EntranceExtensionsItemConfigExtensionsKt.LIZ((C19512011Fj) it.next()));
        }
        this.g = arrayList;
        this.i = new ALambdaS873S0100000_42(this, 178);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionEntrance(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS873S0100000_42(this, 179));
        this.i = AFLambdaS340S0000000_42.get$arr$(103);
        this.j = new C20611015eD(0);
        this.k = new ViewOnTouchListenerC1362880lSd();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!((Boolean) this.i.invoke()).booleanValue()) {
            return;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && !iAccountUserServiceUserService.isLogin()) {
            AccountProxyService.showLogin(LJIILIIL(), "homepage_hot", "click_plus_entrance", new Bundle(), null);
            return;
        }
        List<C20611215eF> list = this.g;
        if (list != null && !((ArrayList) list).isEmpty()) {
            if (!((PopupWindow) this.c.getValue()).isShowing()) {
                ((CornerExtensionsOperationsPopupWindow) this.c.getValue()).LIZLLL(this.g);
                CornerExtensionsOperationsPopupWindow cornerExtensionsOperationsPopupWindow = (CornerExtensionsOperationsPopupWindow) this.c.getValue();
                C20611015eD c20611015eD = this.j;
                C20611015eD c20611015eDLIZ = C20611015eD.LIZ(c20611015eD, c20611015eD.LIZ);
                cornerExtensionsOperationsPopupWindow.getClass();
                Intrinsics.checkNotNullParameter(c20611015eDLIZ, "<set-?>");
                cornerExtensionsOperationsPopupWindow.LJIILL = c20611015eDLIZ;
                ((CornerExtensionsOperationsPopupWindow) this.c.getValue()).LIZJ(this.d);
                Function1<? super View, Unit> function1 = this.h;
                if (function1 != null) {
                    function1.invoke(view);
                    return;
                }
                return;
            }
            return;
        }
        Function1<? super View, Unit> function12 = this.h;
        if (function12 == null) {
            return;
        }
        function12.invoke(view);
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.k.onTouch(view, motionEvent);
        return false;
    }
}
