package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel;

import X.C0SKR;
import X.C0SSS;
import X.C0SUP;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MergeSubTrackAdapter implements C0SUP {
    public final MergeSubTrackContainer LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final List<C0SKR> LIZLLL;
    public final Map<NLETrackSlot, C0SSS> LJ;

    @Override // X.C0SUP
    public final int LIZ() {
        return ((Number) this.LIZIZ.getValue()).intValue();
    }

    @Override // X.C0SUP
    public final int LIZJ() {
        return ((Number) this.LIZJ.getValue()).intValue();
    }

    @Override // X.C0SUP
    public final int LIZIZ() {
        return ((ArrayList) this.LIZLLL).size() * (LIZ() + LIZJ());
    }

    public MergeSubTrackAdapter(MergeSubTrackContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(257));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(258));
        this.LIZLLL = new ArrayList();
        this.LJ = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d8, code lost:
    
        r11.put(r8, r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.List<X.C0SKR> r18) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel.MergeSubTrackAdapter.LIZLLL(java.util.List):void");
    }
}
