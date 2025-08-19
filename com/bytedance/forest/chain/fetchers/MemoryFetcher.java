package com.bytedance.forest.chain.fetchers;

import X.C1530600pp9;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;

/* loaded from: classes26.dex */
public final class MemoryFetcher extends ResourceFetcher {
    public static final C1530600pp9 Companion = new C1530600pp9();
    public final String TAG;

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
    }

    public MemoryFetcher(Forest forest) {
        super(forest);
        this.TAG = "MemoryFetcher";
    }

    private final void recordFinish(Response response) {
        getContext$forest_release().LIZIZ(null, new String[]{"memory_finish"});
    }

    private final void finishWithCallback(Response response, Function1<? super Response, Unit> function1) {
        recordFinish(response);
        function1.invoke(response);
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        fetchAsync(request, response, AFLambdaS389S0000000_31.get$arr$(21));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void fetchAsync(final com.bytedance.forest.model.Request r28, final com.bytedance.forest.model.Response r29, kotlin.jvm.functions.Function1<? super com.bytedance.forest.model.Response, kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.chain.fetchers.MemoryFetcher.fetchAsync(com.bytedance.forest.model.Request, com.bytedance.forest.model.Response, kotlin.jvm.functions.Function1):void");
    }
}
