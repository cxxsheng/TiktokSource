package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1859050yMu;
import X.AbstractC1861480yQp;
import X.AnonymousClass1591;
import X.C1740710vI2;
import X.C1747030vSE;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754740vef;
import X.C1854550yFe;
import X.C1854620yFl;
import X.C1857680yKh;
import X.C1859550yNi;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C1859640yNr;
import X.C1859720yNz;
import X.C1859780yO5;
import X.C1859830yOA;
import X.C1866560yZ1;
import X.C1866710yZG;
import X.InterfaceC1857260yK1;
import X.InterfaceC1857730yKm;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeActivity;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS67S0010000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StrangerBoxSessionInteract extends AbstractC1861480yQp implements InterfaceC1857260yK1 {

    /* renamed from: t, reason: collision with root package name */
    public static final C1859780yO5 f10757t = new Object() { // from class: X.0yO5
    };
    public final StrangerBox l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10758m;
    public long n;
    public final Conversation o;
    public final Message p;
    public final Lazy q;
    public int r;
    public final long s;

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        StrangerBox strangerBox = this.l;
        if (strangerBox == null) {
            return C1859640yNr.LLI();
        }
        IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(strangerBox.LIZIZ, "SessionListManager", false, false);
        if (iMBaseSessionLIZJ != null) {
            return C1859640yNr.LLFFF(iMBaseSessionLIZJ, this.l);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        String str = this.a;
        int i = this.b;
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11499e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C1857680yKh(str, i, string, AppImageUri.parse(R.drawable.im_session_stranger), (ContentState) this.q.getValue(), C1859550yNi.LJI(this.s, ((ContentState) this.q.getValue()).LIZIZ()), new UnreadState(this.r, UnreadState.UnreadStyle.Dot, 0, 0), new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.StrangerBoxSessionInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                int iLIZLLL;
                View itemView = view;
                View view3 = view2;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Map<String, ? extends String> extraParam = map;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(extraParam, "extraParam");
                if (iIntValue2 != 0) {
                    if (iIntValue2 != 1 && iIntValue2 != 2) {
                        if (iIntValue2 == 5) {
                            StrangerBoxSessionInteract strangerBoxSessionInteract = this.this$0;
                            Context context = view3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            strangerBoxSessionInteract.getClass();
                            C1754740vef c1754740vef = C1754740vef.LIZ;
                            ALambdaS67S0010000_36 aLambdaS67S0010000_36 = new ALambdaS67S0010000_36(true, 3);
                            c1754740vef.getClass();
                            C1754740vef.LIZLLL(context, null, null, 2, aLambdaS67S0010000_36);
                        }
                    } else {
                        StrangerBoxSessionInteract strangerBoxSessionInteract2 = this.this$0;
                        AnonymousClass1591 anonymousClass1591 = strangerBoxSessionInteract2.j;
                        if (anonymousClass1591 != null) {
                            int i2 = iIntValue - 1;
                            UnreadState unreadStateLIZIZ = strangerBoxSessionInteract2.LJIIJ().LIZIZ();
                            if (unreadStateLIZIZ != null) {
                                iLIZLLL = unreadStateLIZIZ.LIZLLL();
                            } else {
                                iLIZLLL = 0;
                            }
                            anonymousClass1591.LIZJ(new C1859600yNn((String) null, -1, i2, (String) null, (String) null, iLIZLLL, "stranger_box", false, "0", (String) null, this.this$0.LJIIIZ(), this.this$0.LJIJI(), (String) null, (String) null, (Map) extraParam, (String) null, 91264));
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("page_entrance", "MESSAGE_TAG");
                        StrangerBoxSessionInteract strangerBoxSessionInteract3 = this.this$0;
                        Context context2 = view3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        strangerBoxSessionInteract3.getClass();
                        Bundle bundle2 = new Bundle();
                        bundle2.putAll(bundle);
                        Intent intent = new Intent(context2, (Class<?>) StrangerListTabModeActivity.class);
                        intent.putExtras(bundle2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                        StrangerBoxSessionInteract strangerBoxSessionInteract4 = this.this$0;
                        long j = strangerBoxSessionInteract4.s;
                        if (j > strangerBoxSessionInteract4.n) {
                            strangerBoxSessionInteract4.n = j;
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            c1754050vdYLJ.LIZ.storeLong("strange_cell_read_time", strangerBoxSessionInteract4.s);
                        }
                        DmtSameLogicProxy dmtSameLogicProxy = C1754270vdu.LIZ().getDmtSameLogicProxy();
                        if (dmtSameLogicProxy != null) {
                            dmtSameLogicProxy.strangerMarkRead("strangerBox markRead");
                        }
                        new C1854550yFe();
                        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
                        c1854620yFl.LIZ.setEventName("message_click");
                        c1854620yFl.LIZ.setLabelName("stranger");
                        c1854620yFl.LIZ.setValue(null);
                        C1866710yZG.onEvent(c1854620yFl);
                        HashMap map2 = new HashMap();
                        map2.put("is_hint_show", "0");
                        C1866710yZG.LJFF("im_click_stranger_message", map2);
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().getUidKeva().storeLong("strange_box_last_click_msg_time", System.currentTimeMillis());
                        this.this$0.r = 0;
                        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                        traceLog.LIZIZ("StrangerBoxSession_Click", true);
                        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
                        StrangerBoxSessionInteract strangerBoxSessionInteract5 = this.this$0;
                        c1859830yOALJIIIIZZ.getClass();
                        C1859830yOA.LJIIL(strangerBoxSessionInteract5, traceLog);
                    }
                } else {
                    StrangerBoxSessionInteract strangerBoxSessionInteract6 = this.this$0;
                    Context context3 = view3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    strangerBoxSessionInteract6.getClass();
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    String string2 = context3.getString(R.string.__res_0x7f113e57);
                    ALambdaS125S0201000_36 aLambdaS125S0201000_36 = new ALambdaS125S0201000_36(iIntValue, strangerBoxSessionInteract6, context3, 9);
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, string2, true, aLambdaS125S0201000_36);
                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                    C1859610yNo.LIZJ(new C1859620yNp("chat_cell_quick_access_toolbar", "long_press", "inner_message", "", "陌生人消息", "", "", false, true, 1536));
                }
                return Unit.INSTANCE;
            }
        }, false, null, null);
    }

    @JvmStatic
    public static final void LJIJJLI(StrangerBox strangerBox) {
        C1859780yO5 c1859780yO5 = f10757t;
        if (strangerBox == null) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("StrangerBoxSessionInteract_Update", true);
            NoticeSessionUtilsKt.runOnMain(c1859780yO5, new ALambdaS561S0200000_36(strangerBox, traceLog, 120));
        } else {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().getUidKeva().storeLong("stranger_box_last_msg_ts", ConversationExtKt.LJJLIIIIJ(strangerBox.LIZIZ));
            NoticeSessionUtilsKt.LIZJ("StrangerBoxSessionInteract_updateSessionData", new ALambdaS867S0100000_36(strangerBox, 608), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C1860220yOn r21) {
        /*
            r20 = this;
            java.lang.String r0 = "mobContext"
            r2 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1 = r20
            X.0yKm r0 = r1.LJIIJ()
            com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld2
            int r8 = r0.LIZLLL()
        L17:
            X.0yRm r0 = r2.LIZJ
            int r5 = r1.g
            java.lang.String r7 = r1.a
            java.lang.String r15 = r2.LJ
            int r14 = r2.LIZLLL
            X.0yNn r2 = new X.0yNn
            r3 = 0
            r4 = -1
            java.lang.String r9 = "stranger_box"
            r10 = 0
            java.lang.String r11 = "0"
            r13 = 1
            r19 = 66560(0x10400, float:9.327E-41)
            r6 = r3
            r12 = r3
            r16 = r3
            r17 = r3
            r18 = r3
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0.LIZIZ(r2)
            boolean r0 = com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils.LIZIZ()
            if (r0 == 0) goto Lcf
            com.bytedance.im.core.model.Message r0 = r1.p
            boolean r0 = X.C1859760yO3.LIZ(r0)
            if (r0 == 0) goto Lcf
            com.bytedance.im.core.model.Conversation r0 = r1.o
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLL(r0)
            if (r0 == 0) goto Lcf
            com.bytedance.im.core.model.Message r0 = r1.p
            boolean r0 = X.C1859760yO3.LIZIZ(r0)
            if (r0 == 0) goto Lcf
            com.bytedance.im.core.model.Message r4 = r1.p
            java.lang.String r3 = "a:hint_type"
            if (r4 == 0) goto L98
            java.util.Map r0 = r4.getExt()
            java.lang.Object r2 = r0.get(r3)
            java.lang.String r0 = "60"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L90
            java.util.Map r0 = r4.getExt()
            java.lang.Object r2 = r0.get(r3)
            java.lang.String r0 = "62"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L90
            java.util.Map r0 = r4.getExt()
            java.lang.Object r2 = r0.get(r3)
            java.lang.String r0 = "64"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L98
        L90:
            java.lang.String r2 = "comment"
        L92:
            java.lang.String r0 = r1.a
            com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils.LJIIL(r8, r0, r2)
            return
        L98:
            com.bytedance.im.core.model.Message r4 = r1.p
            if (r4 == 0) goto Lcf
            java.util.Map r0 = r4.getExt()
            java.lang.Object r2 = r0.get(r3)
            java.lang.String r0 = "61"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Lcc
            java.util.Map r0 = r4.getExt()
            java.lang.Object r2 = r0.get(r3)
            java.lang.String r0 = "63"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Lcc
            java.util.Map r0 = r4.getExt()
            java.lang.Object r2 = r0.get(r3)
            java.lang.String r0 = "65"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lcf
        Lcc:
            java.lang.String r2 = "zhibo_interact"
            goto L92
        Lcf:
            java.lang.String r2 = ""
            goto L92
        Ld2:
            r8 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.StrangerBoxSessionInteract.LJIILLIIL(X.0yOn):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, kotlin.Unit] */
    public StrangerBoxSessionInteract(StrangerBox strangerBox, String contentStr) {
        Conversation conversation;
        Message lastMessage;
        long createdAt;
        int i;
        Long lValueOf;
        Conversation conversation2;
        Conversation conversation3;
        Conversation conversation4;
        super("stranger_1", 2, 0L, 0, 12);
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        this.l = strangerBox;
        this.f10758m = contentStr;
        this.n = -1L;
        Long lValueOf2 = null;
        if (strangerBox != null) {
            conversation = strangerBox.LIZIZ;
        } else {
            conversation = null;
        }
        this.o = conversation;
        if (conversation != null) {
            lastMessage = conversation.getLastMessage();
        } else {
            lastMessage = null;
        }
        this.p = lastMessage;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 609));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (lastMessage != null) {
            createdAt = lastMessage.getCreatedAt();
        } else {
            createdAt = 0;
        }
        this.s = createdAt;
        createdAt = createdAt < 10000000000L ? createdAt * 1000 : createdAt;
        this.s = createdAt;
        if (conversation != null) {
            long jLJLIL = ConversationExtKt.LJLIL(conversation);
            if (jLJLIL > 0 && createdAt < jLJLIL) {
                this.s = jLJLIL;
            }
        }
        long sortOrder = this.s;
        int unreadCount = 0;
        if (lastMessage != null && MessageExtKt.LJII(lastMessage)) {
            if (strangerBox != null && (conversation4 = strangerBox.LIZJ) != null) {
                sortOrder = conversation4.getSortOrder();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("strangerBox.init lastConversation=");
            if (strangerBox != null && (conversation3 = strangerBox.LIZIZ) != null) {
                lValueOf = Long.valueOf(conversation3.getConversationShortId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(",strangerBox.topOrderConversation=");
            if (strangerBox != null && (conversation2 = strangerBox.LIZJ) != null) {
                lValueOf2 = Long.valueOf(conversation2.getConversationShortId());
            }
            sb.append(lValueOf2);
            sb.append(",sortOrder=");
            sb.append(this.s);
            IMLog.i(StringBuilderCache.release(sb));
        }
        if (strangerBox == null) {
            IMKevaConfig.Companion.getClass();
            sortOrder = C1750190vXK.LIZ().getUidKeva().getLong("stranger_box_last_msg_ts", 0L);
        }
        this.h = sortOrder;
        if (strangerBox != null && strangerBox.LIZ > 0) {
            if (strangerBox != null) {
                i = strangerBox.LIZ;
            } else {
                i = 0;
            }
            this.r = i;
        }
        if (!C1859640yNr.LLII()) {
            if (this.n <= 0) {
                this.n = C1754050vdY.LJ().LIZ.getLong("strange_cell_read_time", 0L);
            }
            if (this.n < this.s && !C1859720yNz.LIZIZ(lastMessage) && conversation != null) {
                unreadCount = (int) conversation.getUnreadCount();
            }
        }
        this.r = unreadCount;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parse get unreadCount = ");
        sb2.append(this.r);
        NoticeSessionUtilsKt.LIZLLL("ripsSession/strangerBox", StringBuilderCache.release(sb2));
    }
}
