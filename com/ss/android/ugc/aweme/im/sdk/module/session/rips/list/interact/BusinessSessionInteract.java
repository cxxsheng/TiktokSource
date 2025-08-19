package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.C1754050vdY;
import X.C1754740vef;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1860220yOn;
import X.C1866710yZG;
import X.InterfaceC1862070yRm;
import Y.ACallableS32S0201000_36;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImCancelTopSortOptExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BusinessSessionStickTopManager;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BusinessSessionInteract extends SessionInteract {
    public final BaseCellModel h;
    public final long i;
    public int j;
    public final SessionListLogicApi k;

    /* JADX WARN: Removed duplicated region for block: B:128:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e2  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1857730yKm LJII() {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract.LJII():X.0yKm");
    }

    public final void LJIJJLI(String str) {
        String str2;
        HashMap map = new HashMap();
        map.put("tab_name", "service_tab");
        map.put("enter_method", "long_press");
        String conversationId = this.h.getConversationId();
        String str3 = "";
        if (conversationId == null) {
            conversationId = "";
        }
        map.put("conversation_id", conversationId);
        Integer cardType = this.h.getCardType();
        if (cardType == null || 10001 != cardType.intValue()) {
            str2 = "";
        } else {
            str2 = "e-commerce";
        }
        map.put("chat_type", str2);
        String str4 = "off";
        if (Intrinsics.areEqual(str, "chat_top_click")) {
            boolean z = BusinessSessionStickTopManager.LIZ;
            String conversationId2 = this.h.getConversationId();
            if (conversationId2 != null) {
                str3 = conversationId2;
            }
            if (!BusinessSessionStickTopManager.LIZIZ(str3, this.h)) {
                str4 = "on";
            }
            map.put("to_status", str4);
        } else if (Intrinsics.areEqual(str, "chat_mute_click")) {
            if (!Intrinsics.areEqual(this.h.getMute(), Boolean.TRUE)) {
                str4 = "on";
            }
            map.put("to_status", str4);
        }
        C1866710yZG.LJFF(str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        long jLongValue;
        String str;
        int i;
        int iLIZLLL;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        String str2 = "yellow_dot";
        if (this.k.getTag() == 13) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chat_cell_show_");
            sb.append(this.h.getConversationId());
            if (!mobContext.LIZJ.LIZLLL(StringBuilderCache.release(sb))) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "homepage_navigation");
                c1849320y7D.LJJIFFI("cell_type", "inner_message");
                c1849320y7D.LJIL(this.g, "cell_order");
                UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
                int iLIZLLL2 = 0;
                if (unreadStateLIZIZ != null) {
                    iLIZLLL = unreadStateLIZIZ.LIZLLL();
                } else {
                    iLIZLLL = 0;
                }
                if (iLIZLLL > 0) {
                    UnreadState unreadStateLIZIZ2 = LJIIJ().LIZIZ();
                    if (unreadStateLIZIZ2 != null) {
                        unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
                    } else {
                        unreadStyleLIZJ = null;
                    }
                    if (unreadStyleLIZJ == UnreadState.UnreadStyle.Dot) {
                        c1849320y7D.LJJIFFI("notice_type", "yellow_dot");
                        c1849320y7D.LJIL(0, "show_cnt");
                    } else {
                        c1849320y7D.LJJIFFI("notice_type", "number_dot");
                        UnreadState unreadStateLIZIZ3 = LJIIJ().LIZIZ();
                        if (unreadStateLIZIZ3 != null) {
                            iLIZLLL2 = unreadStateLIZIZ3.LIZLLL();
                        }
                        c1849320y7D.LJIL(iLIZLLL2, "show_cnt");
                    }
                } else {
                    c1849320y7D.LJJIFFI("notice_type", "default");
                    c1849320y7D.LJIL(0, "show_cnt");
                }
                c1849320y7D.LJJIFFI("conversation_id", this.h.getConversationId());
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "电商客服_59");
                c1849320y7D.LJJIFFI(MiPushMessage.KEY_TITLE, this.h.getTitle());
                C1866710yZG.LJFF("chat_cell_show", c1849320y7D.builder());
                return;
            }
            return;
        }
        Long unreadCnt = this.h.getUnreadCnt();
        if (unreadCnt != null) {
            jLongValue = unreadCnt.longValue();
        } else {
            jLongValue = 0;
        }
        int i2 = (int) jLongValue;
        new C1854550yFe();
        C1854550yFe.LJJJJIZL(i2, "chat_notice_show");
        String strValueOf = String.valueOf(this.h.getUid());
        int i3 = this.g;
        String str3 = mobContext.LJ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(Intrinsics.areEqual(this.h.isShowRedDot(), Boolean.TRUE));
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        InterfaceC1862070yRm interfaceC1862070yRm = mobContext.LIZJ;
        Integer cardType = this.h.getCardType();
        String str4 = "ai";
        if (cardType != null && 20001 == cardType.intValue()) {
            str = "ai";
        } else {
            str = "private";
        }
        String conversationId = this.h.getConversationId();
        Integer cardType2 = this.h.getCardType();
        if (cardType2 != null && 10001 == cardType2.intValue()) {
            str4 = "e-commerce";
        } else {
            Integer cardType3 = this.h.getCardType();
            if (cardType3 == null || 20001 != cardType3.intValue()) {
                str4 = "";
            }
        }
        if (!zBooleanValue) {
            str2 = "number_dot";
            i = 2;
        } else {
            i = 1;
        }
        interfaceC1862070yRm.LIZIZ(new C1859600yNn(strValueOf, 0, i3, str, conversationId, i2, str4, false, "0", (String) null, i, mobContext.LIZLLL, str3, str2, (Map) null, (String) null, 99328));
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILJJIL(int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        this.g = i;
        ImTask.callInBackground("BusinessSessionInteract_onBind", new ACallableS32S0201000_36(i, this, mobContext, 1));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public BusinessSessionInteract(BaseCellModel baseCellModel, SessionListLogicApi listLogicApi) {
        Long timestamp;
        long jLongValue;
        int i;
        Long timestamp2 = baseCellModel.getTimestamp();
        if ((timestamp2 != null && timestamp2.longValue() == 1) || (timestamp = baseCellModel.getTimestamp()) == null) {
            jLongValue = 0;
        } else {
            jLongValue = timestamp.longValue();
        }
        boolean z = BusinessSessionStickTopManager.LIZ;
        String conversationId = baseCellModel.getConversationId();
        if (BusinessSessionStickTopManager.LIZIZ(conversationId == null ? "" : conversationId, baseCellModel)) {
            i = 50;
        } else {
            i = 0;
        }
        Intrinsics.checkNotNullParameter(listLogicApi, "listLogicApi");
        String conversationId2 = baseCellModel.getConversationId();
        conversationId2 = conversationId2 == null ? "" : conversationId2;
        String conversationId3 = baseCellModel.getConversationId();
        if (BusinessSessionStickTopManager.LIZIZ(conversationId3 != null ? conversationId3 : "", baseCellModel)) {
            C1754740vef.LIZ.getClass();
            jLongValue = C1754740vef.LIZIZ(i, jLongValue);
        } else {
            Long timestamp3 = baseCellModel.getTimestamp();
            if (timestamp3 == null || timestamp3.longValue() != 1) {
                if (ImCancelTopSortOptExp.LIZ()) {
                    if (baseCellModel.getTimestamp() != null) {
                        Long timestamp4 = baseCellModel.getTimestamp();
                        jLongValue = Math.max(timestamp4 != null ? timestamp4.longValue() : 0L, C1754050vdY.LJ().LJIIJJI(baseCellModel.getConversationId()));
                    }
                } else {
                    Long timestamp5 = baseCellModel.getTimestamp();
                    if (timestamp5 != null) {
                        jLongValue = timestamp5.longValue();
                    }
                }
            }
        }
        super(conversationId2, 49, jLongValue);
        this.h = baseCellModel;
        this.i = jLongValue;
        this.j = i;
        this.k = listLogicApi;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.Boolean] */
    public final void LJIJ(int i, Map<String, String> map) {
        String str;
        long jLongValue;
        int i2;
        int iLIZLLL;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        String str2 = "yellow_dot";
        if (this.k.getTag() == 13) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "homepage_navigation");
            c1849320y7D.LJJIFFI("cell_type", "inner_message");
            c1849320y7D.LJIL(i, "cell_order");
            UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
            int iLIZLLL2 = 0;
            if (unreadStateLIZIZ != null) {
                iLIZLLL = unreadStateLIZIZ.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            if (iLIZLLL > 0) {
                UnreadState unreadStateLIZIZ2 = LJIIJ().LIZIZ();
                if (unreadStateLIZIZ2 != null) {
                    unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
                } else {
                    unreadStyleLIZJ = null;
                }
                if (unreadStyleLIZJ == UnreadState.UnreadStyle.Dot) {
                    c1849320y7D.LJJIFFI("notice_type", "yellow_dot");
                    c1849320y7D.LJIL(0, "show_cnt");
                } else {
                    c1849320y7D.LJJIFFI("notice_type", "number_dot");
                    UnreadState unreadStateLIZIZ3 = LJIIJ().LIZIZ();
                    if (unreadStateLIZIZ3 != null) {
                        iLIZLLL2 = unreadStateLIZIZ3.LIZLLL();
                    }
                    c1849320y7D.LJIL(iLIZLLL2, "show_cnt");
                }
            } else {
                c1849320y7D.LJJIFFI("notice_type", "default");
                c1849320y7D.LJIL(0, "show_cnt");
            }
            c1849320y7D.LJJIFFI("conversation_id", this.h.getConversationId());
            c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "电商客服_59");
            c1849320y7D.LJJIFFI(MiPushMessage.KEY_TITLE, this.h.getTitle());
            C1866710yZG.LJFF("chat_cell_click", c1849320y7D.builder());
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(Intrinsics.areEqual(this.h.isShowRedDot(), Boolean.TRUE));
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        String uid = this.h.getUid();
        String str3 = "";
        if (uid == null) {
            uid = "";
        }
        Integer cardType = this.h.getCardType();
        String str4 = "ai";
        if (cardType != null && 20001 == cardType.intValue()) {
            str = "ai";
        } else {
            str = "private";
        }
        String conversationId = this.h.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        Long unreadCnt = this.h.getUnreadCnt();
        if (unreadCnt != null) {
            jLongValue = unreadCnt.longValue();
        } else {
            jLongValue = 0;
        }
        int i3 = (int) jLongValue;
        Integer cardType2 = this.h.getCardType();
        if (cardType2 != null && 10001 == cardType2.intValue()) {
            str4 = "e-commerce";
        } else {
            Integer cardType3 = this.h.getCardType();
            if (cardType3 == null || 20001 != cardType3.intValue()) {
                str4 = "";
            }
        }
        if (zBooleanValue) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        int tag = this.k.getTag();
        if (!zBooleanValue) {
            str2 = "number_dot";
        }
        String str5 = map.get("message_page_from");
        if (str5 != null) {
            str3 = str5;
        }
        C1859610yNo.LIZ(new C1859600yNn(uid, 0, i, str, conversationId, i3, str4, false, "0", (String) null, i2, tag, str3, str2, (Map) null, "", 33792));
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILIIL(final RecyclerView.ViewHolder vh, final int i, final C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILIIL(vh, i, mobContext);
        ImTask.callInBackground("BusinessSessionInteract_onAttachToWindow", new Callable() { // from class: X.0yRi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BaseCellModel.ILifecycle lifecycle;
                BaseCellModel.ABSItemObserver observer = this.a.h.getObserver();
                String str = null;
                if (observer == null || (lifecycle = observer.getLifecycle()) == null) {
                    return null;
                }
                LifecycleOwner lifecycleOwner = mobContext.LIZIZ;
                Integer numValueOf = Integer.valueOf(i);
                if (this.a.k.getTag() == 13) {
                    str = "a1128.b70867.c0.d0";
                }
                lifecycle.onStatusChanged(new BaseCellModel.LifecycleModel(null, lifecycleOwner, numValueOf, str, vh.itemView), 0);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILL(vh, i, mobContext);
        ImTask.callInBackground("BusinessSessionInteract_onDetachToWindow", new ACallableS32S0201000_36(i, this, mobContext, 2));
    }

    public final void LJIJI(View view, View view2, int i, int i2, Boolean bool) {
        BaseCellModel.IClickAction action;
        String strRelease;
        BaseCellModel.ABSItemObserver observer = this.h.getObserver();
        if (observer != null && (action = observer.getAction()) != null) {
            Context context = view.getContext();
            if (this.k.getTag() == 13) {
                strRelease = "a1128.b70867.c0.d0";
            } else if (PlatformAbility.LIZIZ.getBizSessionLegou().LJIILL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c024282.d512534_");
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            action.onClickAction(new BaseCellModel.ClickActionModel(context, Integer.valueOf(i), strRelease, view2, view, bool), i2);
        }
    }
}
