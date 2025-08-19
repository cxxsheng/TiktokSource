package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1707750uQs;
import X.C1708210uRc;
import X.C1711350uWg;
import X.C1711360uWh;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1708010uRI;
import X.InterfaceC1709990uUU;
import X.InterfaceC1728110uxi;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatStreamOpenChatLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSendQueryLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatSendQueryLogic extends RipsServiceLogic implements InterfaceC1708010uRI {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public boolean h;

    @Override // X.InterfaceC1708010uRI
    public final void LIZ() {
    }

    public final FormatPlayServiceLogic LJIILLIIL() {
        return (FormatPlayServiceLogic) this.d.getValue(this, i[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((FormatEngineServiceLogic) this.e.getValue(this, i[1])).LJIILLIIL(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        FormatEngineServiceLogic formatEngineServiceLogic = (FormatEngineServiceLogic) this.e.getValue(this, i[1]);
        formatEngineServiceLogic.getClass();
        formatEngineServiceLogic.d.remove(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatSendQueryLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatSendQueryLogic.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatSendQueryLogic.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatSendQueryLogic.class, "formatStreamOpenServiceLogic", "getFormatStreamOpenServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatStreamOpenChatLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSendQueryLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
        this.f = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.g = getInjectionAware().LJIIIZ(this, FormatStreamOpenChatLogic.class, null);
    }

    @Override // X.InterfaceC1708010uRI
    public final void LJII(FormatRoom room) {
        String str;
        boolean z;
        String str2;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        String value;
        InterfaceC1162704Zy<C1707750uQs> interfaceC1162704ZyNl1;
        C1707750uQs value2;
        InterfaceC1162704Zy<C1707750uQs> interfaceC1162704ZyNl12;
        C1707750uQs value3;
        InterfaceC1162704Zy<C1707750uQs> interfaceC1162704ZyNl13;
        C1707750uQs value4;
        Intrinsics.checkNotNullParameter(room, "room");
        C1711350uWg c1711350uWg = LJIILLIIL().e;
        if (c1711350uWg != null && (interfaceC1162704ZyNl13 = c1711350uWg.nl1()) != null && (value4 = interfaceC1162704ZyNl13.getValue()) != null) {
            str = value4.LIZ;
        } else {
            str = null;
        }
        C1711350uWg c1711350uWg2 = LJIILLIIL().e;
        if (c1711350uWg2 != null && (interfaceC1162704ZyNl12 = c1711350uWg2.nl1()) != null && (value3 = interfaceC1162704ZyNl12.getValue()) != null) {
            z = value3.LJ;
        } else {
            z = false;
        }
        C1711350uWg c1711350uWg3 = LJIILLIIL().e;
        String str3 = "";
        if (c1711350uWg3 == null || (interfaceC1162704ZyNl1 = c1711350uWg3.nl1()) == null || (value2 = interfaceC1162704ZyNl1.getValue()) == null || (str2 = value2.LJFF) == null) {
            str2 = "";
        }
        if (str != null && str.length() > 0) {
            C1711350uWg c1711350uWg4 = LJIILLIIL().e;
            if (c1711350uWg4 != null && (interfaceC1702306eoFl1 = c1711350uWg4.fl1()) != null && (value = interfaceC1702306eoFl1.getValue()) != null) {
                str3 = value;
            }
            C1711360uWh.LIZ.getClass();
            if (C1711360uWh.LIZJ(str, str3)) {
                C1708210uRc c1708210uRc = new C1708210uRc((Context) getInjectionAware().get(Context.class, null), this.c.getConversationId(), (FormatLoggerServiceLogic) this.f.getValue(this, i[2]), LJIILLIIL().e);
                TextContent textContentObtain = TextContent.obtain(String.valueOf(str));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (z) {
                    linkedHashMap.put("format_skill_send_msg", ProfileManager.VERSION);
                    linkedHashMap.put("format_skill_send_msg_method", str2);
                }
                InterfaceC1709990uUU interfaceC1709990uUU = new InterfaceC1709990uUU() { // from class: X.0uQr
                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation, Message message) {
                        EventBusWrapper.post(new C503580JiD(message));
                        FormatSendQueryLogic formatSendQueryLogic = this.LIZ;
                        formatSendQueryLogic.h = true;
                        ((FormatStreamOpenChatLogic) formatSendQueryLogic.g.getValue(formatSendQueryLogic, FormatSendQueryLogic.i[3])).LJIJ();
                    }
                };
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:skip_ai_reply", ProfileManager.VERSION), TuplesKt.to("a:format_query_from", str3));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (z) {
                    linkedHashMap2.put("message_method", str2);
                }
                C1708210uRc.LIZ(c1708210uRc, textContentObtain, linkedHashMap, interfaceC1709990uUU, null, null, mapMutableMapOf, null, linkedHashMap2, 88);
            }
        }
    }
}
