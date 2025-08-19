package com.ss.android.ugc.aweme.search.mob;

import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes15.dex */
public final class ItemMobParam$liveTokenTypeProvider$1 extends Lambda implements Function1<Aweme, String> {
    public ItemMobParam$liveTokenTypeProvider$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
        if (C21629519e6.LJJJJI(aweme)) {
            return "aweme_image";
        }
        return "aweme_video";
    }
}
