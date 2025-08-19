package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMStickTopLoader extends Loader<Conversation, IMContact> {
    public final String LJIIIIZZ;
    public Function0<? extends List<String>> LJIIIZ;

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<Conversation, IMContact> LJ() {
        return new IMStickTopLoader$converter$1(this);
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Conversation> LJII() {
        throw new UnsupportedOperationException("StickTopLoader not support load more");
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Conversation> LJI() {
        List<Conversation> mutableList;
        List listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(AFLambdaS392S0000000_34.get$arr$(256));
        if (listLIZIZ != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ)) != null) {
            return mutableList;
        }
        return new ArrayList();
    }

    public IMStickTopLoader(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJIIIIZZ = source;
    }
}
