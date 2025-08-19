package com.ss.android.ugc.aweme.im.sdk.module.session.session;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import X.AbstractC1859050yMu;
import X.C0FF8;
import X.C0FQE;
import X.C0LKR;
import X.C1708180uRZ;
import X.C1723450uqC;
import X.C1752820vbZ;
import X.C1754070vda;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1754720ved;
import X.C1754740vef;
import X.C1754850veq;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C1866560yZ1;
import X.C1866710yZG;
import X.CallableC1754180vdl;
import X.InterfaceC1754890veu;
import Y.ACallableS127S0200000_34;
import Y.AObjectS102S1100000_36;
import Y.AObjectS31S0210000_34;
import Y.AObjectS324S0100000_34;
import Y.AObjectS339S0200000_34;
import Y.AObjectS5S1110000_34;
import Y.AObjectS5S3100000_34;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImStrangerBlockOptimize;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ChatSession extends IMBaseSession {

    @SerializedName("short_id")
    public long A;

    @SerializedName("relation_label")
    public String B;

    @SerializedName("author_support_chat")
    public boolean x;

    @SerializedName("from_sec_uid")
    public String y;

    @SerializedName("from_uid")
    public long z;

    @SerializedName("session_verify")
    public VerifyType w = VerifyType.NONE;
    public final transient int C = -1;

    /* loaded from: classes31.dex */
    public enum VerifyType {
        NONE,
        MUSICIAN,
        ENTERPRISE,
        OTHER
    }

    @Override // X.AbstractC1859050yMu
    public int LJJ() {
        return 0;
    }

    public final String LJJLJ() {
        return this.y;
    }

    public final String LJJZZI() {
        return this.B;
    }

    public final boolean LJL() {
        return this.x;
    }

    @Override // X.AbstractC1859050yMu
    public IAction LIZ() {
        return new IAction() { // from class: X.0veo
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map map) {
                boolean z;
                int followStatus;
                int iLJJII;
                String str;
                InterfaceC1754870ves interfaceC1754870vesLJL;
                String str2;
                InterfaceC1754870ves interfaceC1754870vesLJL2;
                ChatSession chatSession = this.LIZ;
                chatSession.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pos:");
                sb.append(i2);
                sb.append(",doAction:");
                sb.append(abstractC1859050yMu);
                sb.append("actionType:");
                sb.append(i);
                C1858930yMi.LIZIZ(StringBuilderCache.release(sb));
                Long lValueOf = Long.valueOf(C1754620veT.LJ(abstractC1859050yMu.LJIIZILJ()));
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(abstractC1859050yMu.LJIIZILJ());
                boolean z2 = false;
                if (conversationModelImplLIZ.LIZIZ() != null && conversationModelImplLIZ.LIZIZ().isStickTop()) {
                    z = true;
                } else {
                    z = false;
                }
                if (conversationModelImplLIZ.LIZIZ() != null && conversationModelImplLIZ.LIZIZ().isMute()) {
                    z2 = true;
                }
                if (chatSession.LJJLJLI("ChatSession") != null) {
                    followStatus = chatSession.LJJLJLI("ChatSession").getFollowStatus();
                } else {
                    followStatus = -1;
                }
                if (z2 && abstractC1859050yMu.LJJII() > 0) {
                    iLJJII = 1;
                } else {
                    iLJJII = abstractC1859050yMu.LJJII();
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        ChatSession.LJJLIIJ(context, abstractC1859050yMu.LJIIZILJ(), "slide_left");
                                    }
                                } else {
                                    ChatSession.LJLL(context, conversationModelImplLIZ, z, "slide_left");
                                }
                            } else {
                                ChatSession.LJLILLLLZI(conversationModelImplLIZ, Boolean.valueOf(z2), context, "slide_left");
                            }
                        } else {
                            chatSession.LJLIIL();
                            if (C1754270vdu.LJI().LIZ() && (interfaceC1754870vesLJL2 = C1754270vdu.LIZIZ().LJL(context)) != null) {
                                interfaceC1754870vesLJL2.bL(chatSession.v);
                            }
                            if (map != null) {
                                str2 = (String) map.get("enter_from");
                            } else {
                                str2 = null;
                            }
                            ChatSession.LJLJI(abstractC1859050yMu, lValueOf.longValue(), str2, "click_head", followStatus, iLJJII, context);
                            ChatSession.LJLIL(conversationModelImplLIZ.LIZIZ());
                        }
                    } else {
                        if (abstractC1859050yMu.LJIIIIZZ() != null && !TextUtils.isEmpty(abstractC1859050yMu.LJIIIIZZ().get("enter_method"))) {
                            str = abstractC1859050yMu.LJIIIIZZ().get("enter_method");
                        } else {
                            str = "click_message";
                        }
                        chatSession.LJLIIL();
                        if (C1754270vdu.LJI().LIZ() && (interfaceC1754870vesLJL = C1754270vdu.LIZIZ().LJL(context)) != null) {
                            interfaceC1754870vesLJL.bL(chatSession.v);
                        }
                        ChatSession.LJLJI(abstractC1859050yMu, lValueOf.longValue(), "message", str, followStatus, iLJJII, context);
                        ChatSession.LJLIL(conversationModelImplLIZ.LIZIZ());
                    }
                } else {
                    chatSession.LJLIIIL();
                    ChatSession.LJLJJLL(context, abstractC1859050yMu.LJIIZILJ(), conversationModelImplLIZ, z, z2, null);
                }
                C1754280vdv.LIZ(abstractC1859050yMu.LJIIZILJ());
            }
        };
    }

    public ChatSession() {
    }

    public final long LJJZZIII() {
        if (this.z <= 0) {
            this.z = AbstractC1754990vf4.LIZLLL(this.v);
        }
        return this.z;
    }

    public final void LJLIIL() {
        List<Integer> list = LJJIJL().LJIIL;
        if (list != null && list.contains(33)) {
            ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
            SessionPageEventUtils.LJIIIIZZ(this.v, true);
        }
    }

    public void LJLIIIL() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJIIZILJ());
        if (conversationLJII == null) {
            return;
        }
        C1859610yNo.LIZJ(new C1859620yNp("chat_cell_quick_access_toolbar", "long_press", "private", conversationLJII.getConversationId(), "", "", "", conversationLJII.isStranger(), true, false, null));
    }

    public final void LJLJJI(boolean z) {
        this.x = z;
    }

    public final void LJLJL(String str) {
        this.B = str;
    }

    public final void LJLJLJ(long j) {
        this.A = j;
    }

    public final void LJLJLLL(VerifyType verifyType) {
        this.w = verifyType;
    }

    public ChatSession(String str) {
        this.y = str;
    }

    public final IMUser LJJLJLI(String str) {
        String strValueOf;
        long jLJJZZIII = LJJZZIII();
        if (jLJJZZIII > 0) {
            strValueOf = String.valueOf(jLJJZZIII);
        } else {
            strValueOf = null;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = this.y;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatSession-getFromUser-");
        sb.append(str);
        c0ff8.LIZJ(StringBuilderCache.release(sb));
        return IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
    }

    public final void LJJZ(InterfaceC1754890veu interfaceC1754890veu) {
        String strValueOf;
        long jLJJZZIII = LJJZZIII();
        C0FF8 c0ff8 = new C0FF8();
        if (jLJJZZIII > 0) {
            strValueOf = String.valueOf(jLJJZZIII);
        } else {
            strValueOf = null;
        }
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = this.y;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ChatSession-getFromUser-callback";
        IMUserRepository.LJIILJJIL(userRequestParam2, new AObjectS324S0100000_34(interfaceC1754890veu, 4));
    }

    public static void LJLIL(Conversation conversation) {
        Message lastMessage;
        if (conversation == null) {
            IMLog.LIZJ("conversation null");
            return;
        }
        boolean z = true;
        if (conversation.isLastHintMessageUpdated()) {
            lastMessage = conversation.getLastHintMessage();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use lastHintMessage, is null: ");
            if (lastMessage != null) {
                z = false;
            }
            sb.append(z);
            IMLog.i(StringBuilderCache.release(sb));
        } else {
            lastMessage = conversation.getLastMessage();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use lastMessage, is null: ");
            if (lastMessage != null) {
                z = false;
            }
            sb2.append(z);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        if (lastMessage == null) {
            IMLog.LIZJ("lastMessage null");
        } else {
            ImTask.callInBackground("ChatSession_mobChatCellHintClick", new ACallableS127S0200000_34(conversation, lastMessage, 31));
        }
    }

    public static void LJJLIL(final String str, String str2) {
        LJLI(str2, str);
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            C1754270vdu.LJ().clearFormatConversationHistory(str, C1754620veT.LJ(str));
        }
        C1723450uqC.LIZ().LIZLLL(str, new IRequestListener<String>() { // from class: X.0uus
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String strRelease = "ChatSession delete conversation failed: ";
                if (iMError != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ChatSession delete conversation failed: ");
                    sb.append(iMError.getCode());
                    sb.append(", ");
                    sb.append(iMError.getStatusMsg());
                    strRelease = StringBuilderCache.release(sb);
                }
                CrashlyticsWrapper.log(strRelease);
                C1745020vOz.LJFF(C1740710vI2.LIZJ(), R.string.__res_0x7f113eeb);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str3) {
                String strValueOf = String.valueOf(C1754620veT.LJ(str));
                if (!TextUtils.isEmpty(strValueOf)) {
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    c1754050vdYLJ.getClass();
                    if (!TextUtils.isEmpty(strValueOf)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key_friend_rec_");
                        sb.append(strValueOf);
                        c1754050vdYLJ.LIZ.storeBoolean(StringBuilderCache.release(sb), true);
                    }
                }
                if (str != null) {
                    C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                    String str4 = str;
                    c1754050vdYLJ2.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key_is_first_in_single_chat_room");
                    sb2.append(str4);
                    c1754050vdYLJ2.LIZ.storeBoolean(StringBuilderCache.release(sb2), false);
                }
                if (ConvCellSmartPredictExp.LIZ() && str != null) {
                    C1754270vdu.LIZIZ().LJJIIJ(str);
                }
                if (IMRecoverMsgDeleteExp.LIZ() && GroupConfigsManager.LJIILIIL(conversationLJII)) {
                    C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
                    String conversationId = conversationLJII.getConversationId();
                    Keva keva = c1754050vdYLJ3.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("key_airborne_hint_show_prefix_");
                    sb3.append(conversationId);
                    keva.storeLong(StringBuilderCache.release(sb3), 0L);
                    HashMap map = new HashMap();
                    map.put("a:s_history_unread_group_owner_msg_status", "0");
                    ConversationExtKt.LLLI(conversationLJII, map);
                }
            }
        });
        new C1854550yFe();
        C1854550yFe.LJIIIIZZ(str);
    }

    public static void LJLI(String str, String str2) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (conversationLJII == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("to_user_id", ConversationExtKt.LJIJI(str2));
        C1708180uRZ.LIZJ(map, conversationLJII);
        C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", str, "private", conversationLJII.getConversationId(), "", "message", "", conversationLJII.isStranger(), true, false, map));
    }

    public static void LJJLIIJ(Context context, String str, String str2) {
        String str3 = C1848800y6N.LIZ;
        C1848800y6N.LJIIL(str);
        C1754740vef c1754740vef = C1754740vef.LIZ;
        AObjectS5S3100000_34 aObjectS5S3100000_34 = new AObjectS5S3100000_34(context, str, str2, 1);
        c1754740vef.getClass();
        C1754740vef.LIZLLL(context, "message", str2, 0, aObjectS5S3100000_34);
        HashMap map = new HashMap();
        map.put("delete_status", LiveAudienceAvatarConfig.DEFAULT);
        map.put("show_rank", ProfileManager.VERSION);
        C1754740vef.LJI(str, map);
    }

    public final void LJJLL(UserRequestParam.Scene scene, Boolean bool, C1754070vda c1754070vda) {
        String strValueOf;
        long jLJJZZIII = LJJZZIII();
        C0FF8 c0ff8 = new C0FF8();
        if (jLJJZZIII > 0) {
            strValueOf = String.valueOf(jLJJZZIII);
        } else {
            strValueOf = null;
        }
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = this.y;
        c0ff8.LIZIZ(scene);
        c0ff8.LIZ.LJII = bool.booleanValue();
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ChatSession-getFromUser-callback";
        IMUserRepository.LJIILJJIL(userRequestParam2, new AObjectS324S0100000_34(c1754070vda, 1));
    }

    public static void LJLILLLLZI(AbstractC1754990vf4 abstractC1754990vf4, Boolean bool, final Context context, String str) {
        String str2;
        if (bool.booleanValue()) {
            String strLIZJ = abstractC1754990vf4.LIZJ();
            SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
            if (strLIZJ != null) {
                ImTask.callInBackground("SessionExpiredHelper_releaseExpired", new CallableC1754180vdl(strLIZJ, true));
            }
            str2 = "off";
        } else {
            str2 = "on";
        }
        if (ImAbNewReportV2Experiment.LIZ()) {
            C1754720ved c1754720ved = new C1754720ved(abstractC1754990vf4.LIZJ());
            c1754720ved.LJIIIZ();
            c1754720ved.LIZJ("to_status", str2);
            c1754720ved.report();
        } else {
            LJLJJL(abstractC1754990vf4.LIZJ(), str2, "chat_mute_click", str);
        }
        abstractC1754990vf4.LJ(!bool.booleanValue(), new IRequestListener<Conversation>() { // from class: X.0Lu2
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                C398470Fd4.LIZJ(context, iMError, true);
            }
        });
    }

    public static void LJLJJL(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("enter_from", "message");
        if (!TextUtils.isEmpty(str4)) {
            map.put("enter_method", str4);
        }
        map.put("conversation_id", str);
        map.put("chat_type", "private");
        map.put("to_status", str2);
        map.put("enter_from", "message");
        map.put("account_type", "");
        C1708180uRZ.LIZJ(map, C1723450uqC.LIZ().LJII(str));
        C1866710yZG.LJFF(str3, map);
    }

    public static void LJLL(final Context context, AbstractC1754990vf4 abstractC1754990vf4, final boolean z, String str) {
        String str2;
        if (z) {
            str2 = "off";
        } else {
            str2 = "on";
        }
        if (ImAbNewReportV2Experiment.LIZ()) {
            C1752820vbZ c1752820vbZ = new C1752820vbZ(abstractC1754990vf4.LIZJ());
            c1752820vbZ.LJIIIIZZ();
            c1752820vbZ.LIZJ("to_status", str2);
            c1752820vbZ.report();
        } else {
            LJLJJL(abstractC1754990vf4.LIZJ(), str2, "chat_top_click", str);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final HashMap map = new HashMap();
        if (!z) {
            map.put("to_status", "on");
        } else {
            map.put("to_status", "off");
        }
        final String strLIZJ = abstractC1754990vf4.LIZJ();
        abstractC1754990vf4.LJIIJJI(!z, new AbstractC1834280xix<Conversation>(strLIZJ) { // from class: X.0xiv
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                return new C1834290xiy("v1/conversation/set_setting_info", jCurrentTimeMillis, "stick_top", "ChatSession", map);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                super.onSuccess(obj);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                int i;
                super.onFailure(iMError);
                if (z) {
                    i = R.string.__res_0x7f113bf8;
                } else {
                    i = R.string.__res_0x7f114b3c;
                }
                C1745020vOz.LIZ(i, context);
            }
        });
    }

    public static void LJLJJLL(final Context context, final String str, ConversationModelImpl conversationModelImpl, boolean z, boolean z2, IMUser iMUser) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
        if (z2) {
            i = R.drawable.__res_0x7f082859;
            i2 = R.string.__res_0x7f113bf5;
        } else {
            i = R.drawable.__res_0x7f082853;
            i2 = R.string.__res_0x7f114509;
        }
        String string = context.getString(i2);
        AObjectS31S0210000_34 aObjectS31S0210000_34 = new AObjectS31S0210000_34(context, conversationModelImpl, z2, 0);
        c1866560yZ1.getClass();
        C1866560yZ1.LIZ(i, string, false, aObjectS31S0210000_34);
        if (z) {
            i3 = R.drawable.__res_0x7f08285a;
            i4 = R.string.__res_0x7f113bf7;
        } else {
            i3 = R.drawable.__res_0x7f082858;
            i4 = R.string.__res_0x7f114b3b;
        }
        C1866560yZ1.LIZ(i3, context.getString(i4), false, new AObjectS31S0210000_34(context, conversationModelImpl, z, 1));
        Conversation conversationLIZIZ = conversationModelImpl.LIZIZ();
        if (conversationLIZIZ == null || !conversationLIZIZ.isInStrangerBox()) {
            C1866560yZ1.LIZ(R.drawable.__res_0x7f082856, context.getString(R.string.__res_0x7f11465f), false, new AObjectS102S1100000_36(context, str, 0));
        }
        ABImStrangerBlockOptimize.LIZ.getClass();
        if (ABImStrangerBlockOptimize.LIZ() && iMUser != null && conversationLIZIZ != null && conversationLIZIZ.isSingleChat() && iMUser.getUid() != C0FQE.LIZIZ().getUid() && !IMUserExtKt.LJFF(iMUser, true)) {
            boolean zIsBlock = iMUser.isBlock();
            if (zIsBlock) {
                i5 = R.string.__res_0x7f114c55;
            } else {
                i5 = R.string.__res_0x7f113bbf;
            }
            C1866560yZ1.LIZ(R.drawable.__res_0x7f082851, context.getString(i5), false, new AObjectS5S1110000_34(iMUser, str, zIsBlock, 0));
        }
        C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context.getString(R.string.__res_0x7f113e4e), true, new Function0() { // from class: X.0vet
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ChatSession.LJJLIIJ(context, str, "long_press");
                return null;
            }
        });
        C1866560yZ1.LJI(ActivityStack.getTopActivity());
    }

    public static void LJLJI(AbstractC1859050yMu abstractC1859050yMu, long j, String str, String str2, int i, int i2, Context context) {
        C0LKR c0lkr;
        String str3;
        String str4;
        String str5;
        String strLIZ = C0FQE.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChatRoomActivity(), curUid: ");
        sb.append(strLIZ);
        IMLog.i("ChatSession", StringBuilderCache.release(sb));
        if (j == -1 && !abstractC1859050yMu.LJIIZILJ().contains(Constants.COLON_SEPARATOR)) {
            c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr.LIZLLL = abstractC1859050yMu.LJIIZILJ();
        } else {
            c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZLLL = abstractC1859050yMu.LJIIZILJ();
            c0lkr.LIZIZ = String.valueOf(j);
        }
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
        c0lkr.LJIIIIZZ = businessExtra;
        businessExtra.setEnterFromEnum(3);
        if (str != null) {
            c0lkr.LJI = str;
        }
        if (str2 != null) {
            c0lkr.LJII = str2;
        }
        if (!String.valueOf(j).equals(strLIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enterChatRoomActivity(), uid != curUid. curUid: ");
            sb2.append(strLIZ);
            IMLog.i("ChatSession", StringBuilderCache.release(sb2));
            if (abstractC1859050yMu.LJIIIIZZ() != null && (str5 = abstractC1859050yMu.LJIIIIZZ().get("enter_chat_enter_from")) != null) {
                businessExtra.setEnterFromEnum(0);
                c0lkr.LJI = str5;
            } else {
                c0lkr.LJI = "message";
            }
        }
        new C1854550yFe();
        C1854550yFe.LJJJJIZL(abstractC1859050yMu.LJJII(), "chat_notice_click");
        businessExtra.setRelationTag(Integer.valueOf(i));
        businessExtra.setShowCount(i2);
        businessExtra.setEnterChatReadStateParams(IMBaseSession.LJJJLL(abstractC1859050yMu));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(abstractC1859050yMu.LJIIZILJ());
        if (ImAbNewReportV3Experiment.LIZ()) {
            str3 = C1754850veq.LIZ;
        } else {
            str3 = "";
        }
        businessExtra.setPreviousPage(str3);
        IMChatExt iMChatExt = new IMChatExt();
        iMChatExt.commerceScene = "msg_list";
        businessExtra.setChatExt(iMChatExt);
        HashMap map = new HashMap();
        if (ConversationExtKt.LLJJIJI(conversationLJII)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        map.put("from_stranger_box", str4);
        if (abstractC1859050yMu.LJIIIIZZ() != null) {
            for (Map.Entry<String, String> entry : abstractC1859050yMu.LJIIIIZZ().entrySet()) {
                if (!"enter_from".equals(entry.getKey()) && !"enter_chat_enter_from".equals(entry.getKey())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            map.putAll(abstractC1859050yMu.LJIIIIZZ());
        }
        new AObjectS339S0200000_34(context, map, 2);
        c0lkr.LIZIZ(map);
        abstractC1859050yMu.LJJJJLL(0);
        abstractC1859050yMu.LJJIJL().LIZ(8, 8, 8, 0);
        C1754270vdu.LIZIZ().LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }
}
