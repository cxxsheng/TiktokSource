package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1723450uqC;
import X.C1839710xri;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StickTopDataSource extends NoSupportPageDataSource<Conversation> {
    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        Conversation item = (Conversation) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isSingleChat()) {
            return ConversationExtKt.LJIILIIL(item, "StickTopDataSource");
        }
        C1839710xri.LIZ.getClass();
        return C1839710xri.LIZIZ(item, true, false);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends Conversation>> continuation) {
        List listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(AFLambdaS394S0000000_36.get$arr$(76));
        if (listLIZIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                Conversation conversation = (Conversation) obj;
                if (ConversationExtKt.LLIL(conversation) || conversation.isSingleChat()) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
