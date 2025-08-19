package com.ss.android.ugc.aweme.tools.infini.compile;

import X.C0TXW;
import X.C2380971I2i;
import X.InterfaceC756350Tew;
import X.InterfaceC756950Tfu;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class InfiniComposerCompileHelper {
    public final InfiniComposer LIZ;
    public final List<String> LIZIZ;
    public final Lazy LIZJ;
    public InfiniMultiNLEHelper LIZLLL;
    public C0TXW LJ;
    public long LJFF;
    public final AtomicBoolean LJI;
    public final ArrayList<InterfaceC756350Tew> LJII;

    public final void LIZIZ() {
        if (this.LJI.get()) {
            return;
        }
        this.LJI.set(true);
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.LIZLLL;
        if (infiniMultiNLEHelper != null) {
            infiniMultiNLEHelper.LJI.destroy();
        }
        ((InterfaceC756950Tfu) this.LIZJ.getValue()).LJIJ();
        C0TXW c0txw = this.LJ;
        if (c0txw != null) {
            c0txw.destroy();
        }
        this.LJ = null;
        this.LJII.clear();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InfiniComposerCompileHelper$destroy$1(this, null), 2, null);
    }

    public final void LIZ(C2380971I2i modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.LJII.add(modifier);
    }

    public InfiniComposerCompileHelper(InfiniComposer infiniComposer, List<String> usedAssetIDs) {
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(usedAssetIDs, "usedAssetIDs");
        this.LIZ = infiniComposer;
        this.LIZIZ = usedAssetIDs;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 438));
        this.LJFF = -1L;
        this.LJI = new AtomicBoolean(false);
        this.LJII = new ArrayList<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r20, java.lang.String r21, kotlin.jvm.functions.Function1 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.compile.InfiniComposerCompileHelper.LIZJ(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
