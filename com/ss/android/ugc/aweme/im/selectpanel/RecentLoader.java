package com.ss.android.ugc.aweme.im.selectpanel;

import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RecentLoader extends Loader<Conversation, IMContact> {
    public static final /* synthetic */ int LJIIL = 0;
    public final String LJIIIIZZ;
    public Function0<? extends List<String>> LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<Conversation, IMContact> LJ() {
        return new RecentLoader$converter$1(this);
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Conversation> LJII() {
        throw new UnsupportedOperationException("Recent not support load more");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.02Cq] */
    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Conversation> LJI() {
        List<Conversation> mutableList;
        String name;
        List listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(AFLambdaS365S0000000_12.get$arr$(445));
        if (listLIZIZ == null) {
            listLIZIZ = new ArrayList();
        }
        if (this.LJIIJ > 0) {
            int size = listLIZIZ.size();
            int i = this.LJIIJ;
            if (size > i) {
                listLIZIZ = CollectionsKt___CollectionsKt.take(listLIZIZ, i);
            }
        }
        if (this.LJIIJJI) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ);
            final ?? r1 = new Comparator() { // from class: X.02Cq
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Conversation) t3).getSortOrder()), Long.valueOf(((Conversation) t2).getSortOrder()));
                }
            };
            CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new Comparator() { // from class: X.02HN
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    int iCompare = r1.compare(t2, t3);
                    if (iCompare == 0) {
                        return ComparisonsKt__ComparisonsKt.compareValues((Conversation) t3, (Conversation) t2);
                    }
                    return iCompare;
                }
            });
        } else {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ);
        }
        IMLog.i("RecentLoader", "loader:\n");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        for (Conversation conversation : mutableList) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cell: ");
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            if (coreInfo != null) {
                name = coreInfo.getName();
            } else {
                name = null;
            }
            sb.append(name);
            sb.append('\n');
            IMLog.i("RecentLoader", StringBuilderCache.release(sb));
            arrayList.add(Unit.INSTANCE);
        }
        return mutableList;
    }

    public RecentLoader(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJIIIIZZ = source;
        this.LJIIJ = -1;
    }
}
