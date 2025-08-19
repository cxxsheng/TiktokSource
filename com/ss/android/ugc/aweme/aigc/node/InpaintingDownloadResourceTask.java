package com.ss.android.ugc.aweme.aigc.node;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C406240Fpb;
import X.C416410GEi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class InpaintingDownloadResourceTask extends AbstractC753930Tb2 {
    public final C416410GEi a;
    public final C406240Fpb b;
    public final String c;

    public InpaintingDownloadResourceTask(C416410GEi input, C406240Fpb output) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = input;
        this.b = output;
        this.c = "InpaitingDownloadResourceTask";
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        List<String> listInvoke = this.a.LIZIZ.invoke();
        String strInvoke = this.a.LIZJ.invoke();
        if (listInvoke.isEmpty() || strInvoke.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(" Failed, Invalid Params: downloadUrls: ");
            sb.append(listInvoke.size());
            sb.append(", targetDir: ");
            sb.append(strInvoke);
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10004, new Throwable(StringBuilderCache.release(sb)));
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new InpaintingDownloadResourceTask$run$1(listInvoke, this, strInvoke, nodeCallback, null), 3, null);
    }
}
