package com.ss.android.ugc.aweme.im.picker;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS612S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class ChainAction {
    public final Long LIZ;
    public int LIZIZ;
    public final Function2<Map<String, String>, Boolean, Unit> LIZJ;

    public void LIZ(int i, Map<String, String> formalChainParams) {
        Intrinsics.checkNotNullParameter(formalChainParams, "formalChainParams");
        this.LIZIZ = i;
    }

    public ChainAction(ActionChain chain, Long l) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = l;
        this.LIZJ = new ALambdaS612S0200000_36(chain, this, 6);
    }
}
