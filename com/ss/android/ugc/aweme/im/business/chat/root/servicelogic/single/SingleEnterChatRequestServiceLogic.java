package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single;

import X.C1717540ugf;
import X.C1750140vXF;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class SingleEnterChatRequestServiceLogic extends AbsEnterChatRequestServiceLogic {
    public final SingleSessionInfo c;
    public final MutableLiveData<EnterChatResponse> d;
    public final Map<Integer, EnterChatResponse> e;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic
    public final Map<Integer, EnterChatResponse> LJIILLIIL() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic
    public final Map<String, String> LJIJ() {
        String str;
        String str2;
        Pair[] pairArr = new Pair[2];
        IMChatExt chatExt = this.c.getChatExt();
        String str3 = "";
        if (chatExt == null || (str = chatExt.actionScene) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("action_scene", str);
        IMChatExt chatExt2 = this.c.getChatExt();
        if (chatExt2 != null && (str2 = chatExt2.ext) != null) {
            str3 = str2;
        }
        pairArr[1] = TuplesKt.to("ext", str3);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleEnterChatRequestServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.c = (SingleSessionInfo) obj;
        this.d = new MutableLiveData<>(null);
        this.e = new LinkedHashMap();
    }

    public final Map<String, Long> LJIJJLI(IMUser iMUser) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
        JSONObject jSONObjectLIZ = C1750140vXF.LIZ(iMUser);
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObjectLIZ.optString(next);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            linkedHashMap.put(next, Long.valueOf(Long.parseLong(strOptString)));
        }
        linkedHashMap.put("show_hiqh_quality_reception", Long.valueOf(C1717540ugf.LIZ()));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic
    public final void LJIIZILJ(LifecycleOwner lifecycleOwner, Observer<EnterChatResponse> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.observe(lifecycleOwner, observer);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic
    public final void LJIJI(Conversation conversation, int i, Map<String, String> map, IMUser iMUser, Message message, Long l, Boolean bool) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SingleEnterChatRequestServiceLogic$sendEnterChatRequest$1(conversation, i, this, iMUser, message, l, bool, map, System.currentTimeMillis(), null), 3, null);
    }
}
