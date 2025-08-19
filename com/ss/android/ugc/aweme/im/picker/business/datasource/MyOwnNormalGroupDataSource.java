package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C0G0H;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1841960xvL;
import X.C1842020xvR;
import X.C1849480y7T;
import X.C568800MCl;
import android.text.TextUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImCommentAddGroupTypeSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS129S1000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class MyOwnNormalGroupDataSource extends NoSupportPageDataSource<Conversation> {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(567));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(263));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(420));
    public final int LJIIIIZZ = 100;

    public final Set<String> LJIILIIL() {
        return (Set) this.LJI.getValue();
    }

    public MyOwnNormalGroupDataSource() {
        List listSplit$default;
        List list;
        C1849480y7T c1849480y7TLJ = C1754270vdu.LJIIIIZZ().LJ();
        LJIILIIL().clear();
        Set<String> setLJIILIIL = LJIILIIL();
        String strLIZJ = C1754270vdu.LJIIIIZZ().LIZJ();
        setLJIILIIL.addAll((strLIZJ == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (list = CollectionsKt___CollectionsKt.toList(listSplit$default)) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
        List<C1842020xvR> listEmptyList = (c1849480y7TLJ == null || (listEmptyList = c1849480y7TLJ.LIZJ()) == null) ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        if (C1748690vUu.LIZIZ(listEmptyList) && listEmptyList != null) {
            for (C1842020xvR c1842020xvR : listEmptyList) {
                if (!TextUtils.isEmpty(c1842020xvR.LIZ())) {
                    List list2 = (List) this.LJFF.getValue();
                    String strLIZ = c1842020xvR.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    list2.add(strLIZ);
                }
            }
        }
    }

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        Conversation item = (Conversation) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return C1841960xvL.LIZLLL(item);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends Conversation>> continuation) {
        ArrayList arrayList = new ArrayList();
        if (LJIILIIL().isEmpty()) {
            List listLJIILLIIL = C1723450uqC.LIZ().LJIILLIIL(0L, C568800MCl.LIZLLL(), 1, 300);
            if (listLJIILLIIL != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listLJIILLIIL) {
                    Conversation conversation = (Conversation) obj;
                    if (C1748690vUu.LIZ(conversation.getConversationId()) && conversation.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation) && ConversationExtKt.LLILL(conversation)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Conversation conversation2 = (Conversation) it.next();
                    Set<String> setLJIILIIL = LJIILIIL();
                    String conversationId = conversation2.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    arrayList3.add(Boolean.valueOf(setLJIILIIL.add(conversationId)));
                }
            } else {
                CollectionsKt__CollectionsKt.emptyList();
            }
        }
        LJIILIIL().addAll((List) this.LJFF.getValue());
        Iterator<T> it2 = LJIILIIL().iterator();
        while (it2.hasNext()) {
            Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL((String) it2.next(), false);
            if (conversationLJIILL != null && C1748690vUu.LIZ(conversationLJIILL.getConversationId()) && conversationLJIILL.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJIILL) && ArraysKt___ArraysKt.contains((int[]) ImCommentAddGroupTypeSetting.LIZIZ.getValue(), C0G0H.LIZ(ConversationExtKt.LJJJJ(conversationLJIILL))) && ConversationExtKt.LLILL(conversationLJIILL)) {
                ((HashMap) this.LJII.getValue()).put(conversationLJIILL.getConversationId(), conversationLJIILL);
            }
        }
        for (Map.Entry entry : ((HashMap) this.LJII.getValue()).entrySet()) {
            if (StringUtilKt.isNotNullOrEmpty((String) entry.getKey())) {
                arrayList.add(entry.getValue());
            }
        }
        C1754270vdu.LJIIIIZZ().LJFF("", arrayList, false);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (next instanceof Conversation) {
                Conversation conversation3 = (Conversation) next;
                if (conversation3.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation3) && ConversationExtKt.LLILL(conversation3)) {
                    arrayList4.add(next);
                }
            }
        }
        int size = arrayList4.size();
        int i = this.LJIIIIZZ;
        Collection collectionSubList = arrayList4;
        if (size > i) {
            collectionSubList = arrayList4.subList(0, i);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : collectionSubList) {
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.im.core.model.Conversation");
            arrayList5.add(obj2);
        }
        List<Conversation> listLJII = C1754270vdu.LJIIIIZZ().LJII(arrayList5);
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
        for (Conversation conversation4 : listLJII) {
            String conversationId2 = null;
            if ((conversation4 instanceof Conversation) && conversation4 != null) {
                conversationId2 = conversation4.getConversationId();
            }
            arrayList6.add(conversationId2);
        }
        ThreadExtensionKt.LIZ(new ALambdaS129S1000000_36(CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), 5));
        return CollectionsKt___CollectionsKt.toMutableList((Collection) listLJII);
    }
}
