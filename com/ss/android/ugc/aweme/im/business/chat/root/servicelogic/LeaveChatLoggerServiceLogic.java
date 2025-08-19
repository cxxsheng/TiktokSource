package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1718140uhd;
import X.C1723450uqC;
import X.C1749990vX0;
import X.C1866710yZG;
import X.InterfaceC1720030ukg;
import X.InterfaceC1720040ukh;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import android.os.SystemClock;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.LeaveChatBlackMsgTypeSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class LeaveChatLoggerServiceLogic extends RipsServiceLogic implements InterfaceC1720040ukh {
    public static final /* synthetic */ KProperty<Object>[] i;
    public static WeakReference<InterfaceC1720040ukh> j;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public long e;
    public boolean f;
    public Disposable g;
    public final Set<String> h;

    @Override // X.InterfaceC1720040ukh
    public final void LIZIZ() {
        LJIJ();
        this.f = true;
    }

    @Override // X.InterfaceC1720040ukh
    public final String LIZJ() {
        return this.c.getConversationId();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        LJIIZILJ("onResume");
        super.onResume();
        LJIJI(true);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LeaveChatLoggerServiceLogic.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        LJIIZILJ("onDestroy");
        super.onDestroy();
        LJIJ();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        WeakReference<InterfaceC1720040ukh> weakReference = j;
        if (weakReference != null) {
            weakReference.clear();
        }
        j = null;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        InterfaceC1720040ukh interfaceC1720040ukh;
        LJIIZILJ("onCreate");
        super.onCreate();
        this.g = PlatformAbility.LIZIZ.getApplication().LIZIZ(false).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 670), 65));
        WeakReference<InterfaceC1720040ukh> weakReference = j;
        if (weakReference != null && (interfaceC1720040ukh = weakReference.get()) != null && !Intrinsics.areEqual(interfaceC1720040ukh.LIZJ(), LIZJ())) {
            interfaceC1720040ukh.LIZIZ();
        }
        j = new WeakReference<>(this);
    }

    public final int LJIILLIIL() {
        int msgType;
        String uuid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getShowMsgCount origin count : ");
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = i;
        sb.append(((ListApi) readOnlyProperty.getValue(this, kPropertyArr[0])).getCellShowMap().size());
        LJIIZILJ(StringBuilderCache.release(sb));
        Map<String, InterfaceC1720030ukg> cellShowMap = ((ListApi) this.d.getValue(this, kPropertyArr[0])).getCellShowMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, InterfaceC1720030ukg> entry : cellShowMap.entrySet()) {
            Message message = entry.getValue().getMessage();
            String key = entry.getKey();
            String uuid2 = null;
            Integer numValueOf = null;
            String uuid3 = null;
            if (this.h.contains(key)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("filter hasShown : ");
                if (message != null) {
                    uuid2 = message.getUuid();
                }
                sb2.append(uuid2);
                LJIIZILJ(StringBuilderCache.release(sb2));
            } else {
                List list = (List) LeaveChatBlackMsgTypeSettings.LIZJ.getValue();
                if (list != null) {
                    Message message2 = entry.getValue().getMessage();
                    if (message2 != null) {
                        msgType = message2.getMsgType();
                    } else {
                        msgType = -1;
                    }
                    if (list.contains(Integer.valueOf(msgType))) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("filter inBlackList : ");
                        if (message != null) {
                            uuid = message.getUuid();
                        } else {
                            uuid = null;
                        }
                        sb3.append(uuid);
                        sb3.append(" type: ");
                        if (message != null) {
                            numValueOf = Integer.valueOf(message.getMsgType());
                        }
                        sb3.append(numValueOf);
                        LJIIZILJ(StringBuilderCache.release(sb3));
                    }
                }
                long jLIZ = entry.getValue().LIZ();
                if (jLIZ < ((Number) LeaveChatBlackMsgTypeSettings.LIZLLL.getValue()).intValue()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("filter durationTooShort : ");
                    if (message != null) {
                        uuid3 = message.getUuid();
                    }
                    sb4.append(uuid3);
                    sb4.append("  duration: ");
                    sb4.append(jLIZ);
                    LJIIZILJ(StringBuilderCache.release(sb4));
                } else {
                    this.h.add(key);
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        int size = linkedHashMap.keySet().size();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("getShowMsgCount real count ");
        sb5.append(size);
        LJIIZILJ(StringBuilderCache.release(sb5));
        return size;
    }

    public final void LJIJ() {
        String str;
        if (this.e > 0) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
            if (ImAbNewReportV2Experiment.LIZ()) {
                final SessionInfo sessionInfo = this.c;
                C1718140uhd c1718140uhd = new C1718140uhd(sessionInfo, jElapsedRealtime) { // from class: X.0ukf
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sessionInfo, "leave_chat", null);
                        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                        LIZJ("duration", String.valueOf(jElapsedRealtime));
                    }
                };
                c1718140uhd.LIZJ("enter_chat_time", String.valueOf(this.e));
                c1718140uhd.LIZJ("show_msg_cnt", String.valueOf(LJIILLIIL()));
                c1718140uhd.LIZJ("con_session_id", String.valueOf(this.c.getSessionPageId()));
                c1718140uhd.LIZJ("last_message_send_time", String.valueOf(this.c.getMessageRelatedRecorder().getLastMessageSendTime()));
                c1718140uhd.LIZJ("message_receive_cnt", String.valueOf(this.c.getMessageRelatedRecorder().getMessageReceiveCount()));
                c1718140uhd.LIZJ("first_send_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstMessageSendTime()));
                c1718140uhd.LIZJ("first_keyboard_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstKeyBoardShowTime()));
                c1718140uhd.LIZJ("first_audio_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstAudioClickTime()));
                c1718140uhd.LIZJ("first_emoji_panel_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstEmojiPanelShowTime()));
                c1718140uhd.LIZJ("first_plus_panel_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstPlusPanelShowTime()));
                c1718140uhd.LIZJ("first_actionbar_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstActionBarClickTime()));
                c1718140uhd.LIZJ("first_camera_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstCameraClickTime()));
                c1718140uhd.LIZJ("enter_message_send_user", C1749990vX0.LJ(this.c.getMessageRelatedRecorder().getLastMessageSenderWhenEnter()));
                c1718140uhd.LIZJ("slide_cnt", String.valueOf(this.c.getScrollTime()));
                c1718140uhd.report();
            } else {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
                if (jElapsedRealtime > 0 && conversationLJII != null) {
                    Pair[] pairArr = new Pair[18];
                    pairArr[0] = TuplesKt.to("conversation_id", conversationLJII.getConversationId());
                    if (this.c.isGroupChat()) {
                        str = "group";
                    } else {
                        str = "private";
                    }
                    pairArr[1] = TuplesKt.to("chat_type", str);
                    pairArr[2] = TuplesKt.to("duration", String.valueOf(jElapsedRealtime));
                    pairArr[3] = TuplesKt.to("enter_chat_time", String.valueOf(this.e));
                    pairArr[4] = TuplesKt.to("group_create_type", ConversationExtKt.LJJJJI(conversationLJII));
                    pairArr[5] = TuplesKt.to("con_session_id", String.valueOf(this.c.getSessionPageId()));
                    pairArr[6] = TuplesKt.to("show_msg_cnt", String.valueOf(LJIILLIIL()));
                    pairArr[7] = TuplesKt.to("last_message_send_time", String.valueOf(this.c.getMessageRelatedRecorder().getLastMessageSendTime()));
                    pairArr[8] = TuplesKt.to("message_send_cnt", String.valueOf(this.c.getMessageRelatedRecorder().getMessageSendCount()));
                    pairArr[9] = TuplesKt.to("message_receive_cnt", String.valueOf(this.c.getMessageRelatedRecorder().getMessageReceiveCount()));
                    pairArr[10] = TuplesKt.to("first_send_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstMessageSendTime()));
                    pairArr[11] = TuplesKt.to("first_keyboard_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstKeyBoardShowTime()));
                    pairArr[12] = TuplesKt.to("first_audio_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstAudioClickTime()));
                    pairArr[13] = TuplesKt.to("first_emoji_panel_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstEmojiPanelShowTime()));
                    pairArr[14] = TuplesKt.to("first_plus_panel_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstPlusPanelShowTime()));
                    pairArr[15] = TuplesKt.to("first_actionbar_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstActionBarClickTime()));
                    pairArr[16] = TuplesKt.to("first_camera_time", String.valueOf(this.c.getMessageRelatedRecorder().getFirstCameraClickTime()));
                    pairArr[17] = TuplesKt.to("enter_message_send_user", C1749990vX0.LJ(this.c.getMessageRelatedRecorder().getLastMessageSenderWhenEnter()));
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
                    if (strLJJJI != null) {
                        mapMutableMapOf.put("group_category", strLJJJI);
                    }
                    String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
                    if (strLJJLIIIJLLLLLLLZ != null) {
                        mapMutableMapOf.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
                    }
                    mapMutableMapOf.put("slide_cnt", String.valueOf(this.c.getScrollTime()));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportLeaveChat ");
                    sb.append(mapMutableMapOf);
                    LJIIZILJ(StringBuilderCache.release(sb));
                    C1866710yZG.LJFF("leave_chat", mapMutableMapOf);
                }
            }
        }
        this.e = -1L;
    }

    public final void LJIIZILJ(String str) {
        IMModuleTag iMModuleTag = IMModuleTag.LEAVE_CHAT_EVENT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" ==> ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LJIJI(boolean z) {
        if (z) {
            this.f = false;
        }
        if (this.e == -1 && !this.f) {
            this.e = SystemClock.elapsedRealtime();
            LJIIZILJ("startCalTime");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaveChatLoggerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.e = -1L;
        this.h = new LinkedHashSet();
    }
}
