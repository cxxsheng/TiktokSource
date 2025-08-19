package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4K;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;

/* loaded from: classes12.dex */
public final class MPFFamiliarEnterComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 173));

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFamiliarEnterComponent";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r6, com.ss.android.ugc.aweme.tetris.State r7, android.os.Bundle r8, X.C039G r9, boolean r10) {
        /*
            r5 = this;
            super.run(r6, r7, r8, r9, r10)
            r0 = 101(0x65, float:1.42E-43)
            if (r6 != r0) goto L72
            kotlin.Lazy r0 = r5.a
            java.lang.Object r0 = r0.getValue()
            X.19ej r0 = (X.AbstractC21633419ej) r0
            java.lang.String r3 = r0.j
            if (r8 == 0) goto L9f
            java.lang.String r0 = "bottomTabName"
            java.lang.String r2 = r8.getString(r0)
        L19:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 != 0) goto L72
            java.lang.String r0 = "PUBLISH"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L72
            java.lang.String r0 = "FAMILIAR"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L3f
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r1 = r0.baseService()
            androidx.fragment.app.FragmentActivity r0 = r5.getActivity()
            boolean r0 = r1.LLIIL(r0)
            if (r0 == 0) goto L72
        L3f:
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            X.1D3b r4 = r0.getFamiliarTabStatics()
            if (r2 == 0) goto L4e
            int r0 = r2.hashCode()
            switch(r0) {
                case -1382453013: goto L73;
                case 2223327: goto L7e;
                case 2358804: goto L89;
                case 2614219: goto L94;
                default: goto L4e;
            }
        L4e:
            java.lang.String r1 = ""
        L50:
            java.lang.String r0 = "click_bottom_tab"
            r4.LJIIL(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bottom tab switch: curtab-"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", toTab-"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "exit_homepage_familiar"
            X.C986103ma.LIZ(r0, r1)
        L72:
            return
        L73:
            java.lang.String r0 = "NOTIFICATION"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4e
            java.lang.String r1 = "message"
            goto L50
        L7e:
            java.lang.String r0 = "HOME"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4e
            java.lang.String r1 = "homepage_home"
            goto L50
        L89:
            java.lang.String r0 = "MALL"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4e
            java.lang.String r1 = "homepage_ecom"
            goto L50
        L94:
            java.lang.String r0 = "USER"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4e
            java.lang.String r1 = "personal_homepage"
            goto L50
        L9f:
            r2 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarEnterComponent.run(int, com.ss.android.ugc.aweme.tetris.State, android.os.Bundle, X.039G, boolean):void");
    }
}
