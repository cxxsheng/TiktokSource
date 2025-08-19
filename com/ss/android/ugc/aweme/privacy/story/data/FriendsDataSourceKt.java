package com.ss.android.ugc.aweme.privacy.story.data;

import Y.AComparatorS793S0100000_8;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.text.Collator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FriendsDataSourceKt {
    public static final List<IMUser> LIZ(Iterable<? extends IMUser> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Collator collator = Collator.getInstance(Locale.CHINA);
        collator.setStrength(0);
        return CollectionsKt___CollectionsKt.sortedWith(iterable, new AComparatorS793S0100000_8((Function2) new ALambdaS945S0100000_8(collator, 72), 18));
    }
}
