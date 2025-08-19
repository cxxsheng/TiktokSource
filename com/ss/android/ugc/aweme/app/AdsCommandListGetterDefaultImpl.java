package com.ss.android.ugc.aweme.app;

import X.AbstractC1270940j4L;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class AdsCommandListGetterDefaultImpl implements IAdsCommandListGetter {
    public static volatile AdsCommandListGetterDefaultImpl LIZ;

    public static AdsCommandListGetterDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (AdsCommandListGetterDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdsCommandListGetterDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.app.IAdsCommandListGetter
    public final List<AbstractC1270940j4L> getCommandList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
