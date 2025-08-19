package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share;

import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ContactShareHelper {
    public static final ContactShareHelper INSTANCE = new ContactShareHelper();

    public final JSONObject mapAnyToShareResult(List<? extends Object> list) {
        ArrayList arrayList;
        List listFilterNotNull;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (obj instanceof IMContact) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        return LIZ(arrayList);
    }

    public static JSONObject LIZ(List list) throws JSONException {
        String conversationId;
        String conversationId2;
        JSONObject jSONObject = new JSONObject();
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                if (iMContact instanceof IMUser) {
                    conversationId2 = ((IMUser) iMContact).getUid();
                } else if (!(iMContact instanceof IMConversation)) {
                    conversationId2 = "";
                } else {
                    conversationId2 = ((IMConversation) iMContact).getConversationId();
                }
                arrayList.add(conversationId2);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                IMContact iMContact2 = (IMContact) it2.next();
                if (iMContact2 instanceof IMUser) {
                    conversationId = iMContact2.getSecUid();
                } else if (!(iMContact2 instanceof IMConversation)) {
                    conversationId = "";
                } else {
                    conversationId = ((IMConversation) iMContact2).getConversationId();
                }
                arrayList2.add(conversationId);
            }
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null);
            JsonUtils.Companion companion = JsonUtils.Companion;
            companion.safePutStr(jSONObject, "share_type", CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS393S0000000_35.get$arr$(44), 31, null));
            companion.safePutStr(jSONObject, "to_user_id", strJoinToString$default);
            companion.safePutStr(jSONObject, "to_sec_user_id", strJoinToString$default2);
            companion.safePutObj(jSONObject, "share_num", Integer.valueOf(list.size()));
        }
        return jSONObject;
    }
}
