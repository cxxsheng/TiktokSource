package com.ss.android.ugc.aweme.im.format.rips.input;

import X.C0FQE;
import X.C1708210uRc;
import X.C1711350uWg;
import X.C1713370uZw;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1724620us5;
import X.C1724700usD;
import X.C503580JiD;
import X.InterfaceC1162704Zy;
import X.InterfaceC1709990uUU;
import X.InterfaceC580460Miv;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class FormatInputV2Logic extends InputLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatInterruptChatServiceLogic$delegate;
    public final ReadOnlyProperty formatLoggerServiceLogic$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;

    private final FormatInterruptChatServiceLogic getFormatInterruptChatServiceLogic() {
        return (FormatInterruptChatServiceLogic) this.formatInterruptChatServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatLoggerServiceLogic getFormatLoggerServiceLogic() {
        return (FormatLoggerServiceLogic) this.formatLoggerServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public String getAiExt() {
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value;
        String jSONString;
        C1711350uWg c1711350uWg = getFormatPlayServiceLogic().e;
        if (c1711350uWg == null || (interfaceC1162704ZyDl1 = c1711350uWg.dl1()) == null || (value = interfaceC1162704ZyDl1.getValue()) == null || (jSONString = FormatExtensionKtKt.toJSONString(value)) == null) {
            return super.getAiExt();
        }
        return jSONString;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatInputV2Logic.class, "formatInterruptChatServiceLogic", "getFormatInterruptChatServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatInterruptChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatInputV2Logic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatInputV2Logic.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public Map<String, String> getLocalExt(Map<String, String> map) {
        if (map == null) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("user_input_text", ProfileManager.VERSION));
        }
        map.put("user_input_text", ProfileManager.VERSION);
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatInputV2Logic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.formatInterruptChatServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatInterruptChatServiceLogic.class, null);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.formatLoggerServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void sendComponentInfoMessage(Context context, C1717200ug7 c1717200ug7) {
        ComponentInfo componentInfoLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c1717200ug7 != null && (componentInfoLIZ = c1717200ug7.LIZ()) != null) {
            C1713370uZw.LJFF(context, getMSessionInfo().getConversationId(), componentInfoLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void onSendMsgResponse(Conversation conversation, Message msg) throws JSONException {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getMSessionInfo() instanceof SingleSessionInfo) {
            SessionInfo mSessionInfo = getMSessionInfo();
            Intrinsics.checkNotNull(mSessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
            C1724700usD.LIZLLL(((SingleSessionInfo) mSessionInfo).getImAdLog());
            if (getMSessionInfo().getScene() == 24) {
                ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
                chatRoomEvent.LIZ = "event_message";
                EventBusWrapper.post(chatRoomEvent);
            }
        }
        getFormatInterruptChatServiceLogic().LJIIZILJ();
        EventBusWrapper.post(new C503580JiD(msg));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void addSmartAssistantMessageExt(Map<String, String> ext, C1717210ug8 c1717210ug8, C1717220ug9 c1717220ug9) {
        SuggestMsg suggestMsgLIZJ;
        Long lLIZIZ;
        Intrinsics.checkNotNullParameter(ext, "ext");
        RecommendQuickReply recommendQuickReplyLIZ = null;
        if (c1717210ug8 != null) {
            suggestMsgLIZJ = c1717210ug8.LIZJ();
            lLIZIZ = c1717210ug8.LIZIZ();
        } else {
            suggestMsgLIZJ = null;
            lLIZIZ = null;
        }
        if (c1717220ug9 != null) {
            recommendQuickReplyLIZ = c1717220ug9.LIZ();
        }
        C1713370uZw.LIZ(ext, suggestMsgLIZJ, lLIZIZ, recommendQuickReplyLIZ, "quote", C0FQE.LIZ(), getMSessionInfo().getSingleChatFromUserId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void sendTextMsg(InterfaceC580460Miv taskBuilder, BaseContent baseContent, C1724620us5 params, Map<String, String> map, Map<String, String> map2, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(taskBuilder, "taskBuilder");
        Intrinsics.checkNotNullParameter(params, "params");
        if (baseContent == null) {
            return;
        }
        C1708210uRc.LIZIZ(new C1708210uRc((Context) getInjectionAware().get(Context.class, null), getMSessionInfo().getConversationId(), getFormatLoggerServiceLogic(), getFormatPlayServiceLogic().e), taskBuilder, baseContent, getLocalExt(map2), new InterfaceC1709990uUU() { // from class: X.0uUO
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
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map3) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.onSendMsgResponse(conversation, msg);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }, map, params);
    }
}
