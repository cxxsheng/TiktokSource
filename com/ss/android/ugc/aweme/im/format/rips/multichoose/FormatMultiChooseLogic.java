package com.ss.android.ugc.aweme.im.format.rips.multichoose;

import X.C1709430uTa;
import X.C1723450uqC;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FormatMultiChooseLogic extends MultiChooseFuncLogic {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic
    public void putSendMsgAndMsgResponseParams(SharePackage sharePackage) {
        ?? EmptyList;
        String str;
        Map<String, String> localExt;
        List list;
        if (sharePackage == null) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        Set<Message> value = getListLogicApi().getSelectedData().getValue();
        if (value != null && (list = CollectionsKt___CollectionsKt.toList(value)) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(Long.valueOf(((Message) it.next()).getMsgId()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (Iterable) EmptyList);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("is_format_forward", ProfileManager.VERSION);
        pairArr[1] = TuplesKt.to("forward_message_id_list", strJoin);
        if (conversationLJII == null || (localExt = conversationLJII.getLocalExt()) == null || (str = localExt.get("format_owner_id")) == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("forward_format_owner_id", str);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        IImShareServiceKt.appendSendMsgResponseParams(sharePackage, mapMapOf);
        IImShareServiceKt.appendSendMsgParams(sharePackage, mapMapOf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatMultiChooseLogic(InjectionAware injectionAware, C1709430uTa c1709430uTa) {
        super(injectionAware, c1709430uTa);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
