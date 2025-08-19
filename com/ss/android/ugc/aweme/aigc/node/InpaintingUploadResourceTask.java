package com.ss.android.ugc.aweme.aigc.node;

import X.AbstractC753930Tb2;
import X.C0GFD;
import X.C0GHA;
import X.C0R93;
import X.C0T42;
import X.C1758890vlM;
import X.C1758900vlN;
import X.C1878580ysP;
import X.C2268221DjV;
import com.bytedance.wave.core.WaveNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InpaintingUploadResourceTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C1758890vlM b;
    public final C1758900vlN c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            return;
        }
        List<C1878580ysP> listInvoke = this.b.LIZIZ.invoke();
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (listInvoke.isEmpty()) {
            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
            return;
        }
        C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
        C0GFD c0gfdInvoke = this.b.LIZ.invoke();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listInvoke, 10));
        Iterator<T> it2 = listInvoke.iterator();
        while (it2.hasNext()) {
            arrayList.add(((C1878580ysP) it2.next()).LIZ);
        }
        c0ghaLIZIZ.LJIILLIIL(c0gfdInvoke, arrayList, new ALambdaS260S0300000_37(this, (InpaintingUploadResourceTask) listInvoke, (List<C1878580ysP>) nodeCallback, (C0R93) 17), new ALambdaS510S0200000_37(nodeCallback, this, 54));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InpaintingUploadResourceTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C1758890vlM input, C1758900vlN output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "InpaintingUploadResourceTask";
    }
}
