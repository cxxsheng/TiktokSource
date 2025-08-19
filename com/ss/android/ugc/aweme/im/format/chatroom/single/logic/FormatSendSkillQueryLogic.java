package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1707730uQq;
import X.C1708210uRc;
import X.C1711360uWh;
import X.InterfaceC1708010uRI;
import X.InterfaceC1709990uUU;
import X.InterfaceC1728110uxi;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatSendSkillQueryLogic extends RipsServiceLogic implements InterfaceC1708010uRI {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;

    @Override // X.InterfaceC1708010uRI
    public final void LIZ() {
    }

    @Override // X.InterfaceC1708010uRI
    public final void LJII(FormatRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatSendSkillQueryLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatSendSkillQueryLogic.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatSendSkillQueryLogic.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1707730uQq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILLIIL(event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL, "skill");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSendSkillQueryLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
        this.f = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
    }

    public final void LJIILLIIL(String str, String str2, String str3, final String enterFrom, final String str4) {
        final String str5 = str3;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (str == null) {
            return;
        }
        if (!Intrinsics.areEqual(str2, this.c.getConversationId())) {
            IMLog.LIZJ("conversationId not match");
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (enterFrom.length() > 0) {
            C1711360uWh.LIZ.getClass();
            String strLIZIZ = C1711360uWh.LIZIZ(enterFrom);
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                booleanRef.element = true;
            } else {
                return;
            }
        }
        Context context = (Context) getInjectionAware().get(Context.class, null);
        String conversationId = this.c.getConversationId();
        ReadOnlyProperty readOnlyProperty = this.f;
        KProperty<?>[] kPropertyArr = g;
        C1708210uRc c1708210uRc = new C1708210uRc(context, conversationId, (FormatLoggerServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[2]), ((FormatPlayServiceLogic) this.d.getValue(this, kPropertyArr[0])).e);
        TextContent textContentObtain = TextContent.obtain(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1709990uUU interfaceC1709990uUU = new InterfaceC1709990uUU() { // from class: X.0uQp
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
                Map<String, String> ext;
                if (Intrinsics.areEqual(str4, "skill")) {
                    if (message != null) {
                        Map<String, String> localExt = message.getLocalExt();
                        if (localExt != null) {
                            localExt.put("format_skill_send_msg", ProfileManager.VERSION);
                        }
                        Map<String, String> localExt2 = message.getLocalExt();
                        if (localExt2 != null) {
                            String str6 = str5;
                            if (str6 == null) {
                                str6 = "";
                            }
                            localExt2.put("format_skill_send_msg_method", str6);
                        }
                    }
                    if (booleanRef.element && message != null && (ext = message.getExt()) != null) {
                        ext.put("a:format_query_from", enterFrom);
                    }
                }
                EventBusWrapper.post(new C1707680uQl(InterruptSource.Skill));
                EventBusWrapper.post(new C503580JiD(message));
            }
        };
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap2.put("message_method", str5);
        C1708210uRc.LIZ(c1708210uRc, textContentObtain, linkedHashMap, interfaceC1709990uUU, null, null, null, null, linkedHashMap2, 120);
    }
}
