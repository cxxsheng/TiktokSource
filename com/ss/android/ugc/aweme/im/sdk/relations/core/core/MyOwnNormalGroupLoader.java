package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C0G0H;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1750770vYG;
import X.C1754050vdY;
import X.C1838840xqJ;
import X.C1842020xvR;
import X.C1842300xvt;
import X.C1849480y7T;
import X.C568800MCl;
import android.text.TextUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImCommentAddGroupTypeSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS129S1000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class MyOwnNormalGroupLoader extends Loader<Object, IMContact> {
    public final String LJIIIIZZ = "";
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(610));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(282));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(427));
    public final int LJIIL = 100;

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<Object, IMContact> LJ() {
        return new MyOwnNormalGroupLoader$converter$1(this);
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJII() {
        throw new UnsupportedOperationException("MyOwnNormalGroupLoader not support load more");
    }

    public final Set<String> LJIIIZ() {
        return (Set) this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJI() {
        ArrayList arrayList = new ArrayList();
        if (LJIIIZ().isEmpty()) {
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
                    Set<String> setLJIIIZ = LJIIIZ();
                    String conversationId = conversation2.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    arrayList3.add(Boolean.valueOf(setLJIIIZ.add(conversationId)));
                }
            } else {
                CollectionsKt__CollectionsKt.emptyList();
            }
        }
        LJIIIZ().addAll((List) this.LJIIIZ.getValue());
        Iterator<T> it2 = LJIIIZ().iterator();
        while (it2.hasNext()) {
            Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL((String) it2.next(), false);
            if (conversationLJIILL != null && C1748690vUu.LIZ(conversationLJIILL.getConversationId()) && conversationLJIILL.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJIILL) && ArraysKt___ArraysKt.contains((int[]) ImCommentAddGroupTypeSetting.LIZIZ.getValue(), C0G0H.LIZ(ConversationExtKt.LJJJJ(conversationLJIILL))) && ConversationExtKt.LLILL(conversationLJIILL)) {
                ((HashMap) this.LJIIJJI.getValue()).put(conversationLJIILL.getConversationId(), conversationLJIILL);
            }
        }
        for (Map.Entry entry : ((HashMap) this.LJIIJJI.getValue()).entrySet()) {
            if (StringUtilKt.isNotNullOrEmpty((String) entry.getKey())) {
                arrayList.add(entry.getValue());
            }
        }
        C1750770vYG.LIZLLL(this.LJIIIIZZ, arrayList, false);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.im.core.model.Conversation");
            Conversation conversation3 = (Conversation) next;
            if (conversation3.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation3) && ConversationExtKt.LLILL(conversation3)) {
                arrayList4.add(next);
            }
        }
        int size = arrayList4.size();
        int i = this.LJIIL;
        Collection collectionSubList = arrayList4;
        if (size > i) {
            collectionSubList = arrayList4.subList(0, i);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : collectionSubList) {
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.im.core.model.Conversation");
            arrayList5.add(obj2);
        }
        List<Conversation> listLIZ = C1842300xvt.LIZ(new RelationFilterParams(0, false, 3)).LIZ(arrayList5);
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        for (Conversation conversation4 : listLIZ) {
            String conversationId2 = null;
            if ((conversation4 instanceof Conversation) && conversation4 != null) {
                conversationId2 = conversation4.getConversationId();
            }
            arrayList6.add(conversationId2);
        }
        ThreadExtensionKt.postOnUiThread(new ALambdaS129S1000000_36(CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), 6));
        return CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
    }

    public MyOwnNormalGroupLoader(int i) {
        List listSplit$default;
        List list;
        RelationFetchManager.a.getClass();
        C1849480y7T c1849480y7TLJII = RelationFetchManager.LJII();
        LJIIIZ().clear();
        Set<String> setLJIIIZ = LJIIIZ();
        String string = C1754050vdY.LJ().LIZ.getString("KEY_COMMENT_SHARE_GROUP_CHAT_IDS", "");
        setLJIIIZ.addAll((string.length() <= 0 || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (list = CollectionsKt___CollectionsKt.toList(listSplit$default)) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
        List<C1842020xvR> listEmptyList = (c1849480y7TLJII == null || (listEmptyList = c1849480y7TLJII.LIZJ()) == null) ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        if (i > 0 && listEmptyList.size() > i) {
            listEmptyList = CollectionsKt___CollectionsKt.take(listEmptyList, i);
        }
        if (C1748690vUu.LIZIZ(listEmptyList) && listEmptyList != null) {
            for (C1842020xvR c1842020xvR : listEmptyList) {
                if (!TextUtils.isEmpty(c1842020xvR.LIZ())) {
                    List list2 = (List) this.LJIIIZ.getValue();
                    String strLIZ = c1842020xvR.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    list2.add(strLIZ);
                }
            }
        }
    }
}
