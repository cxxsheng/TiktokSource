package com.ss.android.ugc.aweme.privacy.permissions.mate.item;

import X.C1DB4;
import X.C1DBP;
import X.C2255901DBh;
import X.C2255911DBi;
import X.InterfaceC2255891DBg;
import X.InterfaceC2256051DBw;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS50S0010000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class BaseMatePermissionItemRegistry implements InterfaceC2256051DBw, C1DBP {
    public final C2255911DBi LIZ;
    public InterfaceC2255891DBg LIZIZ;
    public C1DB4 LIZJ;
    public final Lazy LIZLLL;
    public final C2255901DBh LJ;

    public void LIZLLL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    public abstract Integer LJFF();

    @Override // X.C1DBP
    public void LIZ(boolean z) {
        LJ(new ALambdaS50S0010000_48(z, 3));
    }

    @Override // X.C1DBP
    public final void LIZIZ(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC2255891DBg interfaceC2255891DBg = this.LIZIZ;
        if (interfaceC2255891DBg != null) {
            interfaceC2255891DBg.setOnClickListener(new ALambdaS520S0200000_48(this, (BaseMatePermissionItemRegistry) block, (Function1<? super View, Unit>) 96));
        }
    }

    @Override // X.C1DBP
    public final void setSubtitleClickListener(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC2255891DBg interfaceC2255891DBg = this.LIZIZ;
        if (interfaceC2255891DBg != null) {
            interfaceC2255891DBg.setSubtitleClickListener(new ALambdaS520S0200000_48(this, (BaseMatePermissionItemRegistry) block, (Function1<? super View, Unit>) 97));
        }
    }

    public BaseMatePermissionItemRegistry(C2255911DBi _config) {
        Intrinsics.checkNotNullParameter(_config, "_config");
        this.LIZ = _config;
        this.LIZJ = new C1DB4();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS879S0100000_48(this, 440));
        this.LJ = new C2255901DBh(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(kotlin.jvm.functions.Function1<? super X.C2255961DBn, kotlin.Unit> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.1DBh r0 = r7.LJ
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry r0 = r0.LIZ
            kotlin.Lazy r0 = r0.LIZLLL
            java.lang.Object r3 = r0.getValue()
            X.1DBn r3 = (X.C2255961DBn) r3
            if (r3 == 0) goto Lbd
            r8.invoke(r3)
            X.0m9k r4 = new X.0m9k
            X.1DB4 r0 = r7.LIZJ
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r0.LJIIJJI
            if (r1 == 0) goto Ldb
            X.1DBi r0 = r7.LIZ
            java.lang.String r0 = r0.LIZ
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Ldb
            int r2 = r0.intValue()
        L30:
            X.1DB4 r1 = r7.LIZJ
            boolean r0 = r1.LJIIIZ
            if (r0 == 0) goto Lcf
            com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType r1 = com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType.STORY
        L38:
            java.lang.String r0 = "mate_panel"
            r4.<init>(r2, r1, r0)
            java.lang.Class<X.1DBf> r2 = X.C2255881DBf.class
            com.ss.android.ugc.aweme.privacy.service.permission.IPermissionUsageSceneDataProvider r1 = com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl.LIZLLL()
            r0 = 0
            X.0m9h r5 = r1.LIZJ(r0, r4, r2)
            X.1DBf r5 = (X.C2255881DBf) r5
            if (r5 == 0) goto Lb6
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            boolean r0 = r0.LJIILJJIL()
            if (r0 == 0) goto Lca
            java.lang.String r1 = r5.LIZLLL()
        L58:
            r6 = 0
            r4 = 1
            if (r1 != 0) goto L95
            java.lang.Integer r0 = r7.LJFF()
            if (r0 == 0) goto Lc3
            java.lang.Integer r0 = r7.LJFF()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r0 <= 0) goto Lc3
            java.lang.String r0 = r5.LJFF()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lc3
            java.lang.String r2 = r5.LJFF()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Integer r0 = r7.LJFF()
            r1[r6] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r1 = java.lang.String.format(r2, r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L95:
            r3.LIZIZ = r1
        L97:
            java.lang.String r0 = r5.LJI()
            r3.LIZ = r0
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto Lbe
            java.lang.String r1 = r5.LIZ()
        La7:
            if (r1 == 0) goto Lb6
            int r0 = r1.length()
            if (r0 <= 0) goto Lb6
            X.1DBp r0 = new X.1DBp
            r0.<init>(r1)
            r3.LJFF = r0
        Lb6:
            X.1DBg r0 = r7.LIZIZ
            if (r0 == 0) goto Lbd
            r0.refresh()
        Lbd:
            return
        Lbe:
            java.lang.String r1 = r5.LIZIZ()
            goto La7
        Lc3:
            java.lang.String r1 = r5.LIZJ()
            if (r1 == 0) goto L97
            goto L95
        Lca:
            java.lang.String r1 = r5.LJ()
            goto L58
        Lcf:
            boolean r0 = r1.LJII
            if (r0 == 0) goto Ld7
            com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType r1 = com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType.MOMENT
            goto L38
        Ld7:
            com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType r1 = com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType.NORMAL
            goto L38
        Ldb:
            r2 = -100
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry.LJ(kotlin.jvm.functions.Function1):void");
    }
}
