package com.ss.android.ugc.aweme.search.op.standard;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchServiceToken {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search", "friends", "searchDemo"});
    public final String LIZ;

    public static final class DefaultProvider implements IProvider {
        @Override // com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken.IProvider
        public final SearchServiceToken LIZ() {
            return null;
        }
    }

    public interface IProvider {
        SearchServiceToken LIZ();
    }

    public SearchServiceToken(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }
}
