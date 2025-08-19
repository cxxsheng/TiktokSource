package com.bytedance.forest.chain.fetchers;

import X.C1530820ppV;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;

/* loaded from: classes26.dex */
public final class BuiltinFetcher extends ResourceFetcher {
    public static final String BUILTIN_DIR = "offline";
    public static final C1530820ppV Companion = new Object() { // from class: X.0ppV
    };
    public static final String TAG = "BuiltinFetcher";

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
    }

    public BuiltinFetcher(Forest forest) {
        super(forest);
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        fetchAsync(request, response, AFLambdaS389S0000000_31.get$arr$(20));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0134  */
    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void fetchAsync(com.bytedance.forest.model.Request r20, com.bytedance.forest.model.Response r21, kotlin.jvm.functions.Function1<? super com.bytedance.forest.model.Response, kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.chain.fetchers.BuiltinFetcher.fetchAsync(com.bytedance.forest.model.Request, com.bytedance.forest.model.Response, kotlin.jvm.functions.Function1):void");
    }
}
