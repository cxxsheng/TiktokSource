package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1854950yGI;
import X.C1747200vSV;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1854790yG2;
import X.C1857630yKc;
import X.C1857660yKf;
import X.C1859560yNj;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1860170yOi;
import X.C1860180yOj;
import X.C1860220yOn;
import X.C1860800yPj;
import X.C1860970yQ0;
import X.C1866710yZG;
import X.C522410KUa;
import X.C539450Kyy;
import X.C568800MCl;
import X.InterfaceC1844990y0E;
import X.InterfaceC1854850yG8;
import X.InterfaceC1857730yKm;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRecGroupLeaveSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionExposureManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.GroupSessionData;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.RecommendCellInfo;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class GroupSessionInteract extends IMSessionInteract implements InterfaceC1844990y0E {
    public final C1860970yQ0 u;
    public final boolean v;
    public final C1747200vSV w;
    public C1860800yPj x;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract, com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final /* bridge */ /* synthetic */ InterfaceC1857730yKm LJII() {
        return LJII();
    }

    @Override // X.InterfaceC1844990y0E
    public final boolean LJI() {
        if (!ConversationExtKt.LLILZLL(LJIJI()) && !ConversationExtKt.LLIZ(LJIJI())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    /* renamed from: LJIJ */
    public final C1857660yKf LJII() {
        this.x = this.h.LJIIIIZZ;
        return new C1857630yKc(new RecommendCellInfo(null, null, null), this.x, super.LJII());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final C1860180yOj LJJIIJ() {
        C1860180yOj c1860180yOjLJJIIJ = super.LJJIIJ();
        if (ConversationExtKt.LLF(LJIJI())) {
            c1860180yOjLJJIIJ.LJ = "fansgroup";
            return c1860180yOjLJJIIJ;
        }
        c1860180yOjLJJIIJ.LJ = "group";
        return c1860180yOjLJJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final boolean LJJI() {
        if (!C568800MCl.LJ() || LJJIIJZLJL()) {
            return false;
        }
        SessionListUserActiveViewModel sessionListUserActiveViewModel = this.n;
        String conversationId = LJIJI().getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        GroupActiveInfo groupActiveInfoAl1 = sessionListUserActiveViewModel.al1(conversationId);
        if (groupActiveInfoAl1 == null) {
            return false;
        }
        boolean online = groupActiveInfoAl1.getOnline();
        String toastContent = groupActiveInfoAl1.getToastContent();
        if (!online || TextUtils.isEmpty(toastContent)) {
            return false;
        }
        return true;
    }

    public final int LJJIIZ() {
        Message lastMessage = LJIJI().getLastMessage();
        Intrinsics.checkNotNull(lastMessage);
        if (C539450Kyy.LIZLLL(lastMessage) && !C539450Kyy.LIZJ(lastMessage)) {
            return IMOnceViewMsgHelper.LIZLLL(lastMessage);
        }
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = this.l;
        String conversationId = LJIJI().getConversationId();
        if (conversationId == null) {
            ripsSessionListMsgReadStateViewModel.getClass();
            return 0;
        }
        C1859560yNj c1859560yNj = ripsSessionListMsgReadStateViewModel.b.get(conversationId);
        if (c1859560yNj == null) {
            return 0;
        }
        return c1859560yNj.LIZ;
    }

    @Override // X.InterfaceC1844990y0E
    public final void LIZ() {
        int iIntValue;
        Integer intOrNull;
        if (ConversationExtKt.LLIZ(LJIJI())) {
            String str = LJIJI().getLocalKV().get("a:s_sesion_exposure_count");
            if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue + 1;
            ConversationExtKt.LLLII(LJIJI(), "a:s_sesion_exposure_count", String.valueOf(i), true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onExposure count = ");
            sb.append(i);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1844990y0E
    public final void LIZIZ() {
        if (ConversationExtKt.LLILZLL(LJIJI()) || (ConversationExtKt.LLIZ(LJIJI()) && C522410KUa.LIZIZ(-1, LJIJI().getLocalKV().get("a:s_sesion_exposure_count")) >= ((Number) ImRecGroupLeaveSettings.LIZJ.getValue()).intValue())) {
            if (!ConversationExtKt.LLILZLL(LJIJI())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("a:recommend_group_delete_status", "2");
                String conversationId = LJIJI().getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1754620veT.LIZ(conversationId).LJIILJJIL(linkedHashMap, null);
            }
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("GroupSessionInteract_onSessionListInvisible", true);
            BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
            Conversation conversationLJIJI = LJIJI();
            companion.getClass();
            BaseSessionListLogic.Companion.LIZJ(conversationLJIJI, traceLog);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Float> LJIL() {
        /*
            r6 = this;
            int r5 = r6.LJJIIZ()
            com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel r2 = r6.l
            com.bytedance.im.core.model.Conversation r0 = r6.LJIJI()
            java.lang.String r1 = r0.getConversationId()
            r4 = 0
            if (r1 != 0) goto L36
            r2.getClass()
        L14:
            r3 = 0
        L15:
            r0 = 0
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            if (r5 != 0) goto L43
            com.bytedance.im.core.model.Conversation r0 = r6.LJIJI()
            boolean r0 = X.C1859550yNi.LJIIIIZZ(r0)
            if (r0 == 0) goto L2d
            r4 = 2131246023(0x7f083bc7, float:1.8108539E38)
        L2d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            return r0
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yNj> r0 = r2.b
            java.lang.Object r0 = r0.get(r1)
            X.0yNj r0 = (X.C1859560yNj) r0
            if (r0 == 0) goto L14
            int r3 = r0.LIZIZ
            goto L15
        L43:
            if (r3 <= 0) goto L64
            if (r5 >= r3) goto L56
            float r1 = (float) r5
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r0
            float r0 = (float) r3
            float r1 = r1 / r0
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            return r0
        L56:
            if (r5 != r3) goto L64
            r0 = 2131246018(0x7f083bc2, float:1.8108529E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            return r0
        L64:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract.LJIL():kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJ() {
        /*
            r5 = this;
            int r4 = r5.LJJIIZ()
            com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel r2 = r5.l
            com.bytedance.im.core.model.Conversation r0 = r5.LJIJI()
            java.lang.String r1 = r0.getConversationId()
            r3 = 0
            if (r1 != 0) goto L41
            r2.getClass()
        L14:
            r2 = 0
        L15:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hint readCount "
            r1.append(r0)
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r4 != 0) goto L4e
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838749(0x7f11471d, float:1.931073E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L41:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yNj> r0 = r2.b
            java.lang.Object r0 = r0.get(r1)
            X.0yNj r0 = (X.C1859560yNj) r0
            if (r0 == 0) goto L14
            int r2 = r0.LIZIZ
            goto L15
        L4e:
            r0 = 1
            if (r0 > r2) goto L7b
            if (r2 > r4) goto L62
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838744(0x7f114718, float:1.931072E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L62:
            if (r4 >= r2) goto L7b
            android.content.Context r2 = X.C1740710vI2.LIZJ()
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r3] = r0
            r0 = 2131838747(0x7f11471b, float:1.9310726E38)
            java.lang.String r0 = r2.getString(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L7b:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract.LJJ():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final boolean LJJIIJZLJL() {
        C1860180yOj c1860180yOjLJJIIJ = LJJIIJ();
        int i = c1860180yOjLJJIIJ.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (i != platformAbility.getLive().LJI()) {
            return false;
        }
        if (c1860180yOjLJJIIJ instanceof C1860170yOi) {
            C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
            if (c1838840xqJ.LIZJ().LJIIJ(LJIJI()) || c1838840xqJ.LIZJ().LJI(LJIJI()) != 0) {
                return false;
            }
        }
        if (c1860180yOjLJJIIJ.LIZ != platformAbility.getLive().LJI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    public final boolean LJJIII(IMBaseSession.Status status) {
        if ((!ConversationExtKt.LLJI(LJIJI()) || LJIJI().getUnreadCount() <= 1) && status != IMBaseSession.Status.SUCCESS) {
            if (status == IMBaseSession.Status.HAS_READ && LJJIIZ() == 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a3  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C1860220yOn r31) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract.LJIILLIIL(X.0yOn):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract, com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILJJIL(int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILJJIL(i, mobContext);
        NoticeSessionUtilsKt.LIZJ("GroupSessionInteract_onBind", new ALambdaS867S0100000_36(this, 602), true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILL(vh, i, mobContext);
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILIIL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        String str;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILIIL(vh, i, mobContext);
        if (this.v) {
            C1860970yQ0 c1860970yQ0 = this.u;
            Conversation conversation = LJIJI();
            c1860970yQ0.getClass();
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            if (!c1860970yQ0.LIZ.contains(conversation.getConversationId())) {
                String conversationId = conversation.getConversationId();
                if (ConversationExtKt.LJZI(conversation)) {
                    str = "creator_fans";
                } else {
                    str = "fans";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("conversation_id", conversationId);
                c1849320y7D.LJJIFFI("group_type", str);
                C1866710yZG.LJFF("show_group_owner_active_guide", c1849320y7D.builder());
                Set<String> set = c1860970yQ0.LIZ;
                String conversationId2 = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                set.add(conversationId2);
            }
        }
        C1747200vSV c1747200vSV = this.w;
        if (c1747200vSV != null && c1747200vSV.LIZIZ()) {
            NoticeSessionUtilsKt.LIZJ("GroupSessionInteract_onAttachToWindow", new ALambdaS867S0100000_36(this, 601), true);
        }
    }

    public static void LJJIIZI(GroupSessionInteract groupSessionInteract, int i, Conversation conversation, Map map) {
        String str;
        int iLIZLLL;
        int i2;
        int unreadCount;
        String str2;
        String str3;
        String strLIZ;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        groupSessionInteract.getClass();
        if (ConversationExtKt.LLD(conversation)) {
            str = "fans_group";
        } else if (ConversationExtKt.LLJ(conversation)) {
            str = "school_group";
        } else if (ConversationExtKt.LLIIZ(conversation)) {
            str = "nearby_group";
        } else {
            str = "group";
        }
        UnreadState unreadStateLIZIZ = groupSessionInteract.LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        if (iLIZLLL > 0) {
            UnreadState unreadStateLIZIZ2 = groupSessionInteract.LJIIJ().LIZIZ();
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
        String strLJL = ConversationExtKt.LJL(conversation);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message_page_from", map.get("message_page_from")));
        String str4 = groupSessionInteract.h.LIZJ;
        if (str4 != null) {
            mapMutableMapOf.put("high_hint_type", str4);
        }
        C1860800yPj c1860800yPj = groupSessionInteract.x;
        if (c1860800yPj != null) {
            if (c1860800yPj.LIZIZ()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            mapMutableMapOf.put("is_red_packet_show", str3);
            if (c1860800yPj.LIZIZ()) {
                InterfaceC1854850yG8 interfaceC1854850yG8LIZ = C1854790yG2.LIZ(groupSessionInteract.h.LIZ.getConversationId(), true);
                if (interfaceC1854850yG8LIZ instanceof AbstractC1854950yGI) {
                    strLIZ = interfaceC1854850yG8LIZ.LIZ();
                } else {
                    strLIZ = "actived";
                }
                mapMutableMapOf.put("red_packet_status", strLIZ);
            }
        }
        String conversationId = conversation.getConversationId();
        if (strLJL != null && strLJL.length() != 0) {
            str2 = "office";
        } else {
            str2 = "chat";
        }
        C1859610yNo.LIZ(new C1859600yNn((String) null, -1, i, str, conversationId, unreadCount, str2, ConversationExtKt.LLFF(conversation), "0", (String) null, i2, groupSessionInteract.i.getTag(), (String) null, "", mapMutableMapOf, (String) null, 9216));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSessionInteract(InjectionAware injectionAware, String id, GroupSessionData data, C1860970yQ0 logHelper, SessionListLogicApi listLogicApi) {
        super(id, 20, data, listLogicApi, injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logHelper, "logHelper");
        Intrinsics.checkNotNullParameter(listLogicApi, "listLogicApi");
        this.u = logHelper;
        this.v = ConversationExtKt.LLJI(LJIJI());
        this.w = data.LJIIZILJ;
        if (ConversationExtKt.LLILZIL(LJIJI())) {
            SessionExposureManager.a.LIZJ(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x052e  */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r95, android.view.View r96, int r97, int r98, java.util.Map<java.lang.String, java.lang.String> r99) {
        /*
            Method dump skipped, instructions count: 1459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract.LJJII(android.view.View, android.view.View, int, int, java.util.Map):void");
    }
}
