package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1854950yGI;
import X.AbstractC1860600yPP;
import X.C0FSQ;
import X.C0LKR;
import X.C1382170lxk;
import X.C1709920uUN;
import X.C1724620us5;
import X.C1726060uuP;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1737670vD8;
import X.C1740710vI2;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1744080vNT;
import X.C1750480vXn;
import X.C1754270vdu;
import X.C1754280vdv;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1854790yG2;
import X.C1857620yKb;
import X.C1859550yNi;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C1860180yOj;
import X.C1860220yOn;
import X.C1860610yPQ;
import X.C1860670yPW;
import X.C1860800yPj;
import X.C1866710yZG;
import X.C20553215Nv;
import X.C568800MCl;
import X.InterfaceC1709990uUU;
import X.InterfaceC1854850yG8;
import Y.ACallableS127S0200000_34;
import Y.ACallableS30S0201000_12;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMCellBirthdayEmoji;
import com.ss.android.ugc.aweme.im.abtest.ImChatTabGreetPriorityExp;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class SingleSessionInteract extends IMSessionInteract {
    public String u;
    public C1860800yPj v;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final C1860180yOj LJJIIJ() {
        C1860180yOj c1860180yOjLJJIIJ = super.LJJIIJ();
        c1860180yOjLJJIIJ.LJ = "single";
        return c1860180yOjLJJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    /* renamed from: LJJIIZI, reason: merged with bridge method [inline-methods] */
    public final SingleSessionData LJIJJ() {
        AbstractC1860600yPP abstractC1860600yPP = this.h;
        Intrinsics.checkNotNull(abstractC1860600yPP, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData");
        return (SingleSessionData) abstractC1860600yPP;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final Pair<Integer, Float> LJIL() {
        return TuplesKt.to(Integer.valueOf(R.drawable.im_ic_msg_hasread), Float.valueOf(0.0f));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final String LJJ() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11471a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String LJJIJ() {
        FastMediaState.Type typeLIZ;
        FastMediaState fastMediaState = LJIJJ().LJJI;
        if (fastMediaState != null && (typeLIZ = fastMediaState.LIZ()) != null) {
            int i = C1860670yPW.LIZ[typeLIZ.ordinal()];
            if (i != 6) {
                if (i == 7) {
                    return "exchange_shoot";
                }
                return "";
            }
            return "shoot";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final boolean LJJI() {
        if (!C568800MCl.LJ() || LJJIIJZLJL()) {
            return false;
        }
        long j = LJIJJ().LJIJJ;
        SessionListUserActiveViewModel sessionListUserActiveViewModel = this.n;
        String conversationId = LJIJI().getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        Long lCl1 = sessionListUserActiveViewModel.cl1(j, conversationId);
        if (lCl1 == null) {
            lCl1 = 0L;
        }
        Pair<Boolean, String> pairLJJIFFI = UserActiveStatusManager.LJJIFFI(lCl1.longValue());
        boolean zBooleanValue = pairLJJIFFI.getFirst().booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_online:");
        sb.append(LJIJJ().LJIL);
        sb.append(" ,");
        sb.append(lCl1);
        sb.append(", ");
        sb.append(pairLJJIFFI.getFirst().booleanValue());
        IMLog.i(StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final boolean LJJIIJZLJL() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Integer numValueOf = null;
        C1860180yOj c1860180yOjLJJIIJ = platformAbility.getLive().LJJIIJ((FragmentActivity) this.j.get(FragmentActivity.class, null), this);
        if ((c1860180yOjLJJIIJ instanceof C1860180yOj) && c1860180yOjLJJIIJ != null) {
            numValueOf = Integer.valueOf(c1860180yOjLJJIIJ.LIZ);
        }
        int iLJI = platformAbility.getLive().LJI();
        if (numValueOf == null || numValueOf.intValue() != iLJI) {
            int iLJIIL = platformAbility.getLive().LJIIL();
            if (numValueOf == null || numValueOf.intValue() != iLJIIL) {
                int iLJIJJLI = platformAbility.getLive().LJIJJLI();
                if (numValueOf != null && numValueOf.intValue() == iLJIJJLI) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    /* renamed from: LJJIIZ, reason: merged with bridge method [inline-methods] */
    public final C1857620yKb LJII() {
        boolean zLJJI = LJJI();
        this.u = C20553215Nv.LIZIZ.LIZJ(LJIJI().getConversationId());
        this.v = LJIJJ().LJIIIIZZ;
        C1857620yKb c1857620yKb = new C1857620yKb(C1709920uUN.LIZ(LJIJJ().LJJIFFI), LJIJJ().LJIIZILJ, LJIJJ().LJIJ, LJIJJ().LJIJI, LJIJJ().LJIILLIIL, null, zLJJI, null, LJIJJ().LJIILJJIL, LJIJJ().LJIILL, this.v, super.LJII());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new single item state ");
        sb.append(c1857620yKb);
        IMLog.LIZ(StringBuilderCache.release(sb));
        return c1857620yKb;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final boolean LJJIII(IMBaseSession.Status status) {
        if (status == IMBaseSession.Status.SUCCESS) {
            return true;
        }
        return false;
    }

    public static void LJJIJIIJIL(Conversation conversation) {
        Message lastMessage;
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
            IMLog.LIZJ("lastMessage == null");
        } else {
            ImTask.callInBackground("SingleSessionInteract_mobChatCellHintClick", new ACallableS127S0200000_34(conversation, lastMessage, 30));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x041f  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C1860220yOn r36) {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract.LJIILLIIL(X.0yOn):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract, com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILJJIL(int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILJJIL(i, mobContext);
        NoticeSessionUtilsKt.LIZJ("SingleSessionInteract_onBind", new ALambdaS867S0100000_36(this, 607), true);
        if (LJIJJ().LJJIIJ) {
            LJIIZILJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILIIL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILIIL(vh, i, mobContext);
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILL(vh, i, mobContext);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSessionInteract(InjectionAware injectionAware, String id, SingleSessionData initData, SessionListLogicApi listLogicApi) {
        super(id, 0, initData, listLogicApi, injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(listLogicApi, "listLogicApi");
        new LinkedHashSet();
    }

    public final void LJJIJIL(View view, View view2, String str, String str2) {
        Map mapMapOf;
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        Map mapMapOf2 = null;
        c1735060v8v.LJFF(lightInteractionService.LJIIIIZZ(str2, null));
        c1735060v8v.LJIILIIL(ConversationExtKt.LJIL(LJIJI()));
        if (this.i.getTag() == 12) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_homepage_familiar", ProfileManager.VERSION));
        } else {
            mapMapOf = null;
        }
        if (this.i.getTag() == 12) {
            mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_homepage_familiar", ProfileManager.VERSION));
        }
        c1735060v8v.LJI(new C1734970v8m(str, "message", mapMapOf, mapMapOf2, "message", false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048480));
        c1735060v8v.LIZIZ(new C1737590vD0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m_0_res_0x7f0a5900), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bed)));
        c1735060v8v.LJII(new C1382170lxk(true, 2));
        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
        C1744080vNT.LJI(view, c1735050v8uLIZ, LinkScene.FAST_MEDIA);
        lightInteractionService.LIZJ(c1735050v8uLIZ);
    }

    public static void LJJIJIIJI(SingleSessionInteract singleSessionInteract, int i, Conversation conversation, Map map) {
        int followStatus;
        String str;
        int iLIZLLL;
        int i2;
        int unreadCount;
        String str2;
        String roleTag;
        String str3;
        String strLIZ;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        singleSessionInteract.getClass();
        String strValueOf = String.valueOf(C1754620veT.LJ(conversation.getConversationId()));
        IMUser iMUser = singleSessionInteract.LJIJJ().LJJIFFI;
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -1;
        }
        if (ConversationExtKt.LLJJIJIL(singleSessionInteract.LJIJJ().LIZ)) {
            str = "ai_role";
        } else {
            str = "private";
        }
        UnreadState unreadStateLIZIZ = singleSessionInteract.LJIIJ().LIZIZ();
        int followerStatus = 0;
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        if (iLIZLLL > 0) {
            UnreadState unreadStateLIZIZ2 = singleSessionInteract.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ2 != null) {
                unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
            } else {
                unreadStyleLIZJ = null;
            }
            if (unreadStyleLIZJ == UnreadState.UnreadStyle.Dot) {
                i2 = 1;
            } else {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        if ((conversation.isMute() || i2 == 1) && conversation.getUnreadCount() > 0) {
            unreadCount = 1;
        } else {
            unreadCount = (int) conversation.getUnreadCount();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = map.get("message_page_from");
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("message_page_from", obj);
        C1860800yPj c1860800yPj = singleSessionInteract.v;
        if (c1860800yPj != null) {
            if (c1860800yPj.LIZIZ()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            linkedHashMap.put("is_red_packet_show", str3);
            if (c1860800yPj.LIZIZ()) {
                InterfaceC1854850yG8 interfaceC1854850yG8LIZ = C1854790yG2.LIZ(singleSessionInteract.LJIJJ().LIZ.getConversationId(), false);
                if (interfaceC1854850yG8LIZ instanceof AbstractC1854950yGI) {
                    strLIZ = interfaceC1854850yG8LIZ.LIZ();
                } else {
                    strLIZ = "actived";
                }
                linkedHashMap.put("red_packet_status", strLIZ);
            }
        }
        String conversationId = conversation.getConversationId();
        IMUser iMUser2 = singleSessionInteract.LJIJJ().LJJIFFI;
        if (iMUser2 != null && (roleTag = iMUser2.getRoleTag()) != null && roleTag.length() > 0) {
            str2 = "office";
        } else {
            str2 = "chat";
        }
        boolean zLLFF = ConversationExtKt.LLFF(conversation);
        IMUser iMUser3 = singleSessionInteract.LJIJJ().LJJIFFI;
        if (iMUser3 != null) {
            followerStatus = iMUser3.getFollowerStatus();
        }
        C1859610yNo.LIZ(new C1859600yNn(strValueOf, followStatus, i, str, conversationId, unreadCount, str2, zLLFF, String.valueOf(followerStatus), (String) null, i2, singleSessionInteract.i.getTag(), (String) null, singleSessionInteract.LJJIJ(), linkedHashMap, "", 9216));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final void LJJII(View itemView, View view, int i, int i2, Map<String, String> map) throws JSONException {
        FastMediaState.Type typeLIZ;
        int i3;
        String conversationId;
        String uid;
        String secUid;
        String conversationId2;
        FastMediaState.Type typeLIZ2;
        Map<String, String> extraParam = map;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        super.LJJII(itemView, view, i, i2, extraParam);
        if (i2 != 0) {
            String str = "0";
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 11) {
                        if (i2 == 18) {
                            String conversationId3 = LJIJI().getConversationId();
                            FastMediaState fastMediaState = LJIJJ().LJJI;
                            if (fastMediaState != null) {
                                typeLIZ = fastMediaState.LIZ();
                            } else {
                                typeLIZ = null;
                            }
                            String enterMethod = String.valueOf(typeLIZ);
                            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                            if (conversationId3 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(conversationId3);
                                sb.append("_click_");
                                sb.append(enterMethod);
                                String strRelease = StringBuilderCache.release(sb);
                                HashMap<String, Boolean> map2 = C0FSQ.LIZ;
                                Boolean bool = map2.get(strRelease);
                                Boolean bool2 = Boolean.TRUE;
                                if (!Intrinsics.areEqual(bool, bool2)) {
                                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                    c1849320y7D.LJJIFFI("conversation_id", conversationId3);
                                    c1849320y7D.LJJIFFI("chat_type", "private");
                                    c1849320y7D.LJJIFFI("enter_method", enterMethod);
                                    C1866710yZG.LJFF("chatcell_fast_media_click", c1849320y7D.builder());
                                    map2.put(strRelease, bool2);
                                }
                            }
                            FastMediaState fastMediaState2 = LJIJJ().LJJI;
                            if (fastMediaState2 != null && (typeLIZ2 = fastMediaState2.LIZ()) != null) {
                                i3 = C1860670yPW.LIZ[typeLIZ2.ordinal()];
                            } else {
                                i3 = -1;
                            }
                            String str2 = "im_recommend_chat";
                            switch (i3) {
                                case 1:
                                    C1754280vdv.LIZ(LJIJI().getConversationId());
                                    LJJIJIL(itemView, view, "chat_cell_hello_emoji", "im_recommend_chat");
                                    break;
                                case 2:
                                    C1750480vXn.LIZIZ(LJIJI().getConversationId());
                                    LJJIJIL(itemView, view, "chat_cell_birthday_wishes_shortcut", "birthday_wish");
                                    break;
                                case 3:
                                    C1860610yPQ c1860610yPQ = C1860610yPQ.LIZ;
                                    String conversationId4 = LJIJI().getConversationId();
                                    c1860610yPQ.getClass();
                                    C1860610yPQ.LIZLLL(conversationId4);
                                    if (ImChatTabGreetPriorityExp.LIZIZ()) {
                                        str2 = "online_hello";
                                    }
                                    LJJIJIL(itemView, view, "chat_cell_online_hello", str2);
                                    break;
                                case 4:
                                    C20553215Nv.LIZIZ.LJIIJJI().LJI(LJIJI(), itemView, view);
                                    LJIIZILJ();
                                    break;
                                case 5:
                                    FastMediaState.Type type = FastMediaState.Type.FOLLOW_SAY_HELLO_INTERACTION;
                                    String strLJIL = ConversationExtKt.LJIL(LJIJI());
                                    Conversation conversationLJIJI = LJIJI();
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_0_res_0x7f0a5900);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                    C1744080vNT.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1744080vNT.LJFF(itemView));
                                    C1737670vD8.LIZ(conversationLJIJI, strLJIL, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed), extraParam);
                                    LJJIJIIJI(this, i, LJIJI(), extraParam);
                                    break;
                                case 6:
                                    Context context = (Context) this.j.get(Context.class, null);
                                    Conversation conversationLJIJI2 = LJIJI();
                                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                                    if (conversationLJIJI2 != null) {
                                        conversationId = conversationLJIJI2.getConversationId();
                                    } else {
                                        conversationId = null;
                                    }
                                    c0lkr.LIZLLL = conversationId;
                                    IMUser iMUser = LJIJJ().LJJIFFI;
                                    if (iMUser != null) {
                                        uid = iMUser.getUid();
                                    } else {
                                        uid = null;
                                    }
                                    c0lkr.LIZIZ = uid;
                                    IMUser iMUser2 = LJIJJ().LJJIFFI;
                                    if (iMUser2 != null) {
                                        secUid = iMUser2.getSecUid();
                                    } else {
                                        secUid = null;
                                    }
                                    c0lkr.LIZJ = secUid;
                                    c0lkr.LJI = "message";
                                    c0lkr.LJII = "click_message";
                                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                                    businessExtra.setEnterFromEnum(3);
                                    c0lkr.LJIIIIZZ = businessExtra;
                                    EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
                                    SessionInfo.Companion companion = SessionInfo.Companion;
                                    IMUser iMUser3 = LJIJJ().LJJIFFI;
                                    companion.getClass();
                                    SessionInfo sessionInfoLIZJ = SessionInfo.Companion.LIZJ(context, enterChatParamsV2LIZ, iMUser3, conversationLJIJI2);
                                    if (conversationLJIJI2 != null) {
                                        String conversationId5 = conversationLJIJI2.getConversationId();
                                        Intrinsics.checkNotNullExpressionValue(conversationId5, "getConversationId(...)");
                                        sessionInfoLIZJ.setConversationId(conversationId5);
                                        C1754270vdu.LIZIZ().LJJLI(context, sessionInfoLIZJ);
                                        break;
                                    } else {
                                        IMLog.i("发生异常");
                                        break;
                                    }
                                case 7:
                                    Conversation conversationLJIJI3 = LJIJI();
                                    if (conversationLJIJI3 != null && (conversationId2 = conversationLJIJI3.getConversationId()) != null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("aweme://im/pic4pic?conversation_id=");
                                        sb2.append(conversationId2);
                                        sb2.append("&enter_from=");
                                        sb2.append("message");
                                        sb2.append("&entrance=cell_shortcut&goto_chat_room=1&from_class=single_session_interact");
                                        C1726060uuP.LIZJ(StringBuilderCache.release(sb2), "top_window", "smart_router");
                                        break;
                                    }
                                    break;
                            }
                            return;
                        }
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("a:say_hello", ProfileManager.VERSION);
                    final String conversationId6 = LJIJI().getConversationId();
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId6;
                    TextContent textContentObtain = TextContent.obtain(((Context) this.j.get(Context.class, null)).getResources().getString(R.string.__res_0x7f1112d1));
                    C1744080vNT.LJI(itemView, textContentObtain, LinkScene.FAST_MEDIA);
                    c1743650vMmLIZIZ.LJIIJ(textContentObtain);
                    C1724620us5 c1724620us5 = new C1724620us5();
                    c1724620us5.LJJIFFI = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("send_from_share", ProfileManager.VERSION));
                    if (this.i.getTag() == 12) {
                        Map<String, String> map3 = c1724620us5.LJJIFFI;
                        if (map3 != null) {
                            map3.put("from_homepage_familiar", ProfileManager.VERSION);
                        }
                        c1724620us5.LJJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_homepage_familiar", ProfileManager.VERSION));
                    }
                    c1743650vMmLIZIZ.LJI(c1724620us5);
                    c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap;
                    c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0yPV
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
                        public final /* synthetic */ void LJ(Conversation conversation, List list, Map map4) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message msg) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            String str3 = conversationId6;
                            Intrinsics.checkNotNull(str3);
                            final MessageModelImpl messageModelImplLIZ = C532290KnQ.LIZ(str3, true, false);
                            messageModelImplLIZ.LJIJI(new InterfaceC534120KqN() { // from class: X.0Kjw
                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                                    C529980Kjh.LIZ(this, interfaceC534120KqN);
                                }

                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void initMsgCallbackOnPush(String str4, String str5, boolean z) {
                                    C529980Kjh.LIZIZ(this, str4, str5, z);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                                public final /* synthetic */ void onAddMessage(int i4, Message message) {
                                    C529980Kjh.LIZJ(this, i4, message);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onClearMessage(String str4, boolean z) {
                                    C529980Kjh.LIZLLL(this, str4, z);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onDelMessage(Message message) {
                                    C529980Kjh.LJ(this, message);
                                }

                                @Override // com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i4, ReceiveMsgExtra receiveMsgExtra) {
                                    IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i4, receiveMsgExtra);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                                public final /* synthetic */ void onGetMessage(List list, int i4, ReceiveMsgExtra receiveMsgExtra) {
                                    C529980Kjh.LJFF(this, list, i4, receiveMsgExtra);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map4, Map map5) {
                                    C529980Kjh.LJI(this, message, map4, map5);
                                }

                                @Override // com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onLoadFrom(String str4) {
                                    IMessageObserver.CC.$default$onLoadFrom(this, str4);
                                }

                                @Override // com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                                    IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                                    C529980Kjh.LJII(this, list, z);
                                }

                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void onLoadOlder(List list) {
                                    C529980Kjh.LJIIIIZZ(this, list);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                                    C529980Kjh.LJIIIZ(this, list, z);
                                }

                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void onLoading() {
                                    C529980Kjh.LJIIJ(this);
                                }

                                @Override // com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onMinIndexUpdated() {
                                    IMessageObserver.CC.$default$onMinIndexUpdated(this);
                                }

                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void onPreSendMessage(String str4, List list, boolean z, C1724660us9 c1724660us9) {
                                    C529980Kjh.LJIIJJI(this, str4, list, z, c1724660us9);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onRecallMessage(Message message) {
                                    C529980Kjh.LJIILIIL(this, message);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onRegisterStickObserver(List list) {
                                    C529980Kjh.LJIILJJIL(this, list);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                                public final /* synthetic */ void onSendMessage(int i4, Message message, SendMsgMetrics sendMsgMetrics) {
                                    C529980Kjh.LJIILL(this, i4, message, sendMsgMetrics);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                                    C529980Kjh.LJIILLIIL(this, message, z);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onSendModifyPropertyMsg(int i4, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                                    C529980Kjh.LJIIZILJ(this, i4, modifyMsgPropertyMsg);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final /* synthetic */ void onUpdateMessage(List list, int i4) {
                                    C529980Kjh.LJIJ(this, list, i4);
                                }

                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void registerCallbackOnPush(String str4, boolean z) {
                                    C529980Kjh.LJIJI(this, str4, z);
                                }

                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                                    C529980Kjh.LJIJJ(this, interfaceC534120KqN);
                                }

                                @Override // X.InterfaceC534120KqN
                                public final /* synthetic */ void unRegisterOnPush(String str4, boolean z) {
                                    C529980Kjh.LJIJJLI(this, str4, z);
                                }

                                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                                public final void onQueryMessage(List<Message> list, int i4, String from) {
                                    Intrinsics.checkNotNullParameter(list, "list");
                                    Intrinsics.checkNotNullParameter(from, "from");
                                    Iterator<Message> it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Message next = it.next();
                                        if (next.getMsgType() == 15) {
                                            CommonExtKt.LJFF(next, false, 6);
                                            break;
                                        }
                                    }
                                    messageModelImplLIZ.LJJIIJZLJL();
                                }
                            });
                            messageModelImplLIZ.LJJIJ();
                            C1745020vOz.LJII((Context) this.j.get(Context.class, null), R.string.__res_0x7f1112e1, 0, 8);
                            C1754030vdW c1754030vdW = this.LJIJJ().LJIIIZ;
                            String cid = conversationId6;
                            Intrinsics.checkNotNull(cid);
                            c1754030vdW.getClass();
                            Intrinsics.checkNotNullParameter(cid, "cid");
                            this.LJIIZILJ();
                        }
                    });
                    return;
                }
                if (PlatformAbility.LIZIZ.getLive().LJIJJ((FragmentActivity) this.j.get(FragmentActivity.class, null), this, new ALambdaS867S0100000_36(this, 606))) {
                    return;
                }
                if (LJIJJ().LJ().LIZJ().contains(33)) {
                    ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
                    SessionPageEventUtils.LJIIIIZZ(LJIJI().getConversationId(), true);
                }
                if (ImAbNewReportV3Experiment.LIZ()) {
                    extraParam = MapsKt__MapsKt.toMutableMap(extraParam);
                    if (LJJI()) {
                        str = ProfileManager.VERSION;
                    }
                    extraParam.put("online_dot", str);
                }
                C1859550yNi.LIZIZ(LJIJI(), extraParam, (FragmentActivity) this.j.get(FragmentActivity.class, null), 2, LJIJJ().LJJIFFI, i, view);
                LJJIJIIJIL(LJIJI());
                return;
            }
            if (LJIJJ().LJ().LIZJ().contains(33)) {
                ConcurrentHashMap<String, Boolean> concurrentHashMap2 = SessionPageEventUtils.LIZ;
                SessionPageEventUtils.LJIIIIZZ(LJIJI().getConversationId(), true);
            }
            ImTask.callInBackground("SingleSessionInteract_handleClick", new ACallableS30S0201000_12(this, i, extraParam, 1));
            if (ImAbNewReportV3Experiment.LIZ()) {
                extraParam = MapsKt__MapsKt.toMutableMap(extraParam);
                if (LJJI()) {
                    str = ProfileManager.VERSION;
                }
                extraParam.put("online_dot", str);
            }
            C1859550yNi.LIZIZ(LJIJI(), extraParam, (FragmentActivity) this.j.get(FragmentActivity.class, null), 1, LJIJJ().LJJIFFI, i, view);
            Map<String, Boolean> map4 = ImSceneSayHelloHelper.LIZ;
            ImSceneSayHelloHelper.LJIIL(LJIJI());
            LJJIJIIJIL(LJIJI());
            C1754280vdv.LIZ(LJIJI().getConversationId());
            C20553215Nv.LIZIZ.LJJIIZ().LJ(LJIJI());
            C1860610yPQ c1860610yPQ2 = C1860610yPQ.LIZ;
            String conversationId7 = LJIJI().getConversationId();
            c1860610yPQ2.getClass();
            C1860610yPQ.LIZLLL(conversationId7);
            if (!ABIMCellBirthdayEmoji.LIZ()) {
                return;
            }
            C1750480vXn.LIZIZ(LJIJI().getConversationId());
            return;
        }
        C1859610yNo.LIZJ(new C1859620yNp("chat_cell_quick_access_toolbar", "long_press", "private", LJIJI().getConversationId(), "", "", "", LJIJI().isStranger(), true, 1536));
        String conversationId8 = LJIJI().getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId8, "getConversationId(...)");
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId8);
        Conversation conversation = LJIJI();
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        conversationModelImplLIZ.LIZLLL = conversation;
        Context context2 = view.getContext();
        String conversationId9 = LJIJI().getConversationId();
        this.i.getTag();
        ChatSession.LJLJJLL(context2, conversationId9, conversationModelImplLIZ, LJIJI().isStickTop(), LJIJJ().LJI, LJIJJ().LJJIFFI);
    }
}
