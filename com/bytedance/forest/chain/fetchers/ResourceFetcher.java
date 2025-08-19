package com.bytedance.forest.chain.fetchers;

import X.C1530850ppY;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class ResourceFetcher {
    public C1530850ppY context;
    public final Forest forest;

    public abstract void cancel();

    public abstract void fetchAsync(Request request, Response response, Function1<? super Response, Unit> function1);

    public abstract void fetchSync(Request request, Response response);

    public final Forest getForest() {
        return this.forest;
    }

    public final C1530850ppY getContext$forest_release() {
        C1530850ppY c1530850ppY = this.context;
        if (c1530850ppY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return c1530850ppY;
    }

    public final void setContext$forest_release(C1530850ppY c1530850ppY) {
        this.context = c1530850ppY;
    }

    public ResourceFetcher(Forest forest) {
        this.forest = forest;
    }
}
