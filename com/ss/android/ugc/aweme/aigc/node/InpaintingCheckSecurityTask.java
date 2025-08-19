package com.ss.android.ugc.aweme.aigc.node;

import X.AbstractC417120GHb;
import X.AbstractC753930Tb2;
import X.C0GFO;
import X.C0GFP;
import X.C0R93;
import X.C0T42;
import X.C411690FyO;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class InpaintingCheckSecurityTask extends AbstractC753930Tb2 {
    public final C411690FyO a;
    public final C0GFP b;
    public final String c;

    public InpaintingCheckSecurityTask(C411690FyO input, C0GFP output) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = input;
        this.b = output;
        this.c = "InpaintingCheckSecurityTask";
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        List<String> listInvoke = this.a.LIZ.invoke();
        if (listInvoke.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(" Failed, Invalid Param: ");
            sb.append(listInvoke);
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10011, new Throwable(StringBuilderCache.release(sb)));
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listInvoke, 10));
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            arrayList.add(new AigcResource(Integer.valueOf(AigcMediaEnum.AigcMediaImage.getValue()), Integer.valueOf(AigcMediaMaterialEnum.AigcMediaMaterialUrl.getValue()), (String) it.next(), (UrlStruct) null, (UrlStruct) null, (String) null, (String) null, (String) null));
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new InpaintingCheckSecurityTask$run$1(new AigcProcessRequest(C0GFO.LIZIZ(new AbstractC417120GHb() { // from class: X.0GFQ
        }), Boolean.FALSE, null, arrayList, null), this, nodeCallback, null), 3, null);
    }
}
