package com.ss.android.ugc.aweme.im.sdk.components.common;

import X.C1723450uqC;
import X.InterfaceC1716320ueh;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MarkReadComponent extends BaseImComponent implements InterfaceC1716320ueh {
    public final String g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(632));

    @Override // X.InterfaceC1716320ueh
    public final void HT(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
        if (conversationLJII != null) {
            LJIJ(conversationLJII);
        }
        ((List) this.h.getValue()).clear();
        super.onDestroy();
    }

    public MarkReadComponent(String str) {
        this.g = str;
    }

    public final void LJIJ(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (InterfaceC1716320ueh interfaceC1716320ueh : (List) this.h.getValue()) {
            Map<String, String> mapDa0 = interfaceC1716320ueh.da0(conversation);
            if (mapDa0 != null && (!mapDa0.isEmpty())) {
                linkedHashMap.putAll(mapDa0);
            }
            interfaceC1716320ueh.HT(conversation);
        }
        if (!linkedHashMap.isEmpty()) {
            ConversationExtKt.LLLI(conversation, linkedHashMap);
        }
        if (!linkedHashMap2.isEmpty()) {
            ConversationExtKt.LLLI(conversation, linkedHashMap2);
        }
    }

    @Override // X.InterfaceC1716320ueh
    public final Map<String, String> da0(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> localExt = conversation.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        String str = localExt.get("a:s_expired_vip_tip_msg");
        if (str == null) {
            str = "";
        }
        if (str.length() > 0) {
            linkedHashMap.put("a:s_expired_vip_tip_msg", "");
        }
        String str2 = localExt.get("a:s_un_read_vip_msg");
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() > 0) {
            linkedHashMap.put("a:s_un_read_vip_msg", "");
        }
        String str3 = localExt.get("a:s_un_read_red_packet_msg");
        if (str3 == null) {
            str3 = "";
        }
        if (str3.length() > 0) {
            linkedHashMap.put("a:s_un_read_red_packet_msg", "");
        }
        String str4 = localExt.get("a:s_un_read_transfer_msg");
        if (str4 == null) {
            str4 = "";
        }
        if (str4.length() > 0) {
            linkedHashMap.put("a:s_un_read_transfer_msg", "");
        }
        String str5 = localExt.get("a:s_un_read_transfer_group_msg");
        if (str5 == null) {
            str5 = "";
        }
        if (str5.length() > 0) {
            linkedHashMap.put("a:s_un_read_transfer_group_msg", "");
        }
        String str6 = localExt.get("a:s_un_read_group_collection_msg");
        if (str6 == null) {
            str6 = "";
        }
        if (str6.length() > 0) {
            linkedHashMap.put("a:s_un_read_group_collection_msg", "");
        }
        String str7 = localExt.get("a:s_currently_b2c_urged");
        if (str7 == null) {
            str7 = "";
        }
        if (str7.length() > 0) {
            linkedHashMap.put("a:s_currently_b2c_urged", "");
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }
}
