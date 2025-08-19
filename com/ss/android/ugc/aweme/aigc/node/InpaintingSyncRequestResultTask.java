package com.ss.android.ugc.aweme.aigc.node;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C420080GSl;
import X.C420100GSn;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class InpaintingSyncRequestResultTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C420100GSn b;
    public final C420080GSl c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            return;
        }
        AigcProcessRequest aigcProcessRequestInvoke = this.b.LIZ.invoke();
        if (aigcProcessRequestInvoke == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.d);
            sb.append(" Failed, reqParam Invalid: null");
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10007, new Throwable(StringBuilderCache.release(sb)));
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new InpaintingSyncRequestResultTask$run$1(aigcProcessRequestInvoke, this, nodeCallback, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InpaintingSyncRequestResultTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C420100GSn input, C420080GSl output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "InpaintingSyncRequestResultTask";
    }
}
