package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$1 extends FunctionReferenceImpl implements Function0<List<Object>> {
    public CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$1(Object obj) {
        super(0, obj, Loader.class, "loadMoreDirectly", "loadMoreDirectly()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<Object> invoke() {
        Loader loader = (Loader) this.receiver;
        return loader.LJIIIIZZ(loader.LJII());
    }
}
