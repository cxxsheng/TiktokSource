package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1726210uue;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1865620yXV;
import X.C1866710yZG;
import X.C19912912ou;
import X.C552350Leg;
import X.C562450Luy;
import X.InterfaceC1728110uxi;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLivePipSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatLoggerServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public long e;
    public long f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        this.e = System.currentTimeMillis();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatLoggerServiceLogic.class, "roomApi", "getRoomApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        SessionInfo sessionInfo = this.c;
        String strValueOf = String.valueOf(hashCode());
        C1726210uue c1726210uueLJJIIZI = C1854550yFe.LJJIIZI(sessionInfo.getConversationId());
        c1726210uueLJJIIZI.LIZJ = sessionInfo;
        c1726210uueLJJIIZI.LIZIZ = strValueOf;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        if (ABIMLivePipSetting.LIZ() && PlatformAbility.LIZIZ.getLive().floatWindowIsShowing()) {
            String str = C1848800y6N.LIZ;
            long j = this.f;
            this.f = 1 + j;
            C1848800y6N.LJJLIL(j, "chat");
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        String str;
        Boolean boolValueOf;
        super.onDestroy();
        EventBusWrapper.post(new Object() { // from class: X.0uuf
        });
        C552350Leg.LIZLLL(false, this.c);
        String conversationId = this.c.getConversationId();
        if (TextUtils.equals(C1854550yFe.LJJIIZI(conversationId).LIZIZ, String.valueOf(hashCode()))) {
            ((HashMap) C1854550yFe.LIZ).remove(conversationId);
        }
        ((LinkedHashMap) C562450Luy.LIZ).clear();
        String conversationId2 = this.c.getConversationId();
        if (this.c.isSingleChat()) {
            str = "private";
        } else {
            str = "group_chat";
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(this.c.getChatRoomId()));
        pairArr[1] = TuplesKt.to("pause", String.valueOf(this.e));
        ChatRoomApi chatRoomApi = (ChatRoomApi) this.d.getValue(this, g[0]);
        if (chatRoomApi != null) {
            boolValueOf = Boolean.valueOf(chatRoomApi.getMForbidDoubleChatRoom());
        } else {
            boolValueOf = null;
        }
        pairArr[2] = TuplesKt.to("double_close", String.valueOf(boolValueOf));
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        HashMap map = new HashMap();
        map.put("conversation_id", conversationId2);
        map.put("chat_type", str);
        map.put("action_type", "click");
        map.put("user_press_send_time", String.valueOf(C19912912ou.LIZ()));
        map.put("privacy_security_seq", String.valueOf(C1865620yXV.LIZ()));
        if (mapMapOf != null) {
            map.putAll(mapMapOf);
        }
        C1866710yZG.LJFF("exit_chat", map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatLoggerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJI(this, ChatRoomApi.class, null);
        this.f = 1L;
    }
}
