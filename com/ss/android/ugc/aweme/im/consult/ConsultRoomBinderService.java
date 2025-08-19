package com.ss.android.ugc.aweme.im.consult;

import X.AbstractC1718970uiy;
import X.InterfaceC1728110uxi;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.ban.BanUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUIKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.ConsultInputLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.ConsultInputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.DrawerConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ListWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ListWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.ConsultStrongDangerTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ConsultChatRoomRootLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ConsultChatRoomRootUI;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.external.IRoomBinderService;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult.ConsultTrayLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult.ConsultTrayUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.list.consult.ConsultChatListUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.half.HalfConsultTitleUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.report.ConsultReportTitleUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class ConsultRoomBinderService implements IRoomBinderService {
    public static volatile ConsultRoomBinderService LIZ;

    public static ConsultRoomBinderService LIZJ() {
        if (LIZ == null) {
            synchronized (ConsultRoomBinderService.class) {
                if (LIZ == null) {
                    LIZ = new ConsultRoomBinderService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IRoomBinderService
    public final boolean LIZIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.getChatType() == 5) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IRoomBinderService
    public final void LIZ(Context context, SessionInfo sessionInfo, RipsChatRoomFragment ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        new AbstractC1718970uiy() { // from class: X.0uiu
            public SessionInfo LIZ;
            public Conversation LIZIZ;
            public boolean LIZJ;

            @Override // X.AbstractC1718970uiy
            public final String LIZJ() {
                return "ConsultChatComposer";
            }

            @Override // X.AbstractC1718970uiy
            public final boolean LIZLLL(InterfaceC1728110uxi ripsContext2) {
                Intrinsics.checkNotNullParameter(ripsContext2, "ripsContext");
                return true;
            }

            @Override // X.AbstractC1718970uiy
            public final void LIZIZ(Context context2, InterfaceC1721500un3 ripsJoin2, InterfaceC1728110uxi ripsContext2) {
                String conversationId;
                boolean zBooleanValue;
                boolean z;
                InterfaceC1721300umj c1721260umf;
                InterfaceC1721300umj c1721260umf2;
                Integer numValueOf;
                InterfaceC1721300umj c1721260umf3;
                Integer numValueOf2;
                InterfaceC1721300umj c1721260umf4;
                C1721270umg c1721270umg;
                InterfaceC1721300umj c1721260umf5;
                InterfaceC1721300umj c1721260umf6;
                Intrinsics.checkNotNullParameter(ripsJoin2, "ripsJoin");
                Intrinsics.checkNotNullParameter(ripsContext2, "ripsContext");
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start create, conversation = ");
                sb.append(this.LIZIZ);
                IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
                this.LIZ = (SessionInfo) ripsContext2.LJI().LIZ(SessionInfo.class, null);
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                SessionInfo sessionInfo2 = this.LIZ;
                if (sessionInfo2 != null) {
                    conversationId = sessionInfo2.getConversationId();
                } else {
                    conversationId = null;
                }
                this.LIZIZ = c20433414qfLIZ.LJII(conversationId);
                Boolean bool = (Boolean) ripsContext2.LJI().LIZ(Boolean.class, "halfMode");
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.LIZJ = zBooleanValue;
                SessionInfo sessionInfo3 = this.LIZ;
                if (sessionInfo3 != null && sessionInfo3.getSelectMsgType() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (PlatformAbility.LIZIZ.getAccount().getCurUser().isOverseaNewUser()) {
                    ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext2, 554);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
                    RipsNode ripsNode = new RipsNode(aLambdaS865S0100000_34, ConsultChatRoomRootUI.class, ConsultChatRoomRootLogic.class, C1708080uRP.class, R.id.v_k_res_0x7f0a920e);
                    InterfaceC1721300umj[] interfaceC1721300umjArr = new InterfaceC1721300umj[4];
                    boolean z2 = this.LIZJ;
                    ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext2, 555);
                    if (z2) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
                        c1721260umf5 = new C1721260umf(new RipsNode(aLambdaS865S0100000_342, HalfConsultTitleUI.class, ConsultTitleLogic.class, C0UU8.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
                    } else {
                        c1721260umf5 = C1721290umi.d;
                    }
                    interfaceC1721300umjArr[0] = c1721260umf5;
                    boolean z3 = !this.LIZJ;
                    ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext2, 556);
                    if (z3) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
                        c1721260umf6 = new C1721260umf(new RipsNode(aLambdaS865S0100000_343, ConsultTitleUI.class, ConsultTitleLogic.class, C0UU8.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
                    } else {
                        c1721260umf6 = C1721290umi.d;
                    }
                    interfaceC1721300umjArr[1] = c1721260umf6;
                    ALambdaS865S0100000_34 aLambdaS865S0100000_344 = new ALambdaS865S0100000_34(ripsContext2, 557);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_344, 0);
                    interfaceC1721300umjArr[2] = new C1721260umf(new RipsNode(aLambdaS865S0100000_344, ConsultChatListUI.class, ChatListLogic.class, C1708080uRP.class, R.id.dfz), (List<? extends InterfaceC1721300umj>) null);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_345 = new ALambdaS865S0100000_34(ripsContext2, 558);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_345, 0);
                    interfaceC1721300umjArr[3] = new C1721260umf(new RipsNode(aLambdaS865S0100000_345, BanUI.class, NothingLogic.class, C1708080uRP.class, R.id.ss__res_0x7f0a7bfe), (List<? extends InterfaceC1721300umj>) null);
                    c1721270umg = new C1721270umg(ripsNode, CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr));
                } else if (z) {
                    ALambdaS865S0100000_34 aLambdaS865S0100000_346 = new ALambdaS865S0100000_34(ripsContext2, 572);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_346, 0);
                    RipsNode ripsNode2 = new RipsNode(aLambdaS865S0100000_346, ConsultChatRoomRootUI.class, ConsultChatRoomRootLogic.class, C1708080uRP.class, R.id.v_k_res_0x7f0a920e);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_347 = new ALambdaS865S0100000_34(ripsContext2, 573);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_347, 0);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_348 = new ALambdaS865S0100000_34(ripsContext2, 574);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_348, 0);
                    c1721270umg = new C1721270umg(ripsNode2, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(new RipsNode(aLambdaS865S0100000_347, ConsultReportTitleUI.class, ConsultTitleLogic.class, C0UU8.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_348, ConsultChatListUI.class, ChatListLogic.class, C1708080uRP.class, R.id.dfz), (List<? extends InterfaceC1721300umj>) null)}));
                } else {
                    ALambdaS865S0100000_34 aLambdaS865S0100000_349 = new ALambdaS865S0100000_34(ripsContext2, 563);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_349, 0);
                    RipsNode ripsNode3 = new RipsNode(aLambdaS865S0100000_349, ConsultChatRoomRootUI.class, ConsultChatRoomRootLogic.class, C1708080uRP.class, R.id.v_k_res_0x7f0a920e);
                    InterfaceC1721300umj[] interfaceC1721300umjArr2 = new InterfaceC1721300umj[8];
                    boolean z4 = this.LIZJ;
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3410 = new ALambdaS865S0100000_34(ripsContext2, 564);
                    if (z4) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3410, 0);
                        c1721260umf = new C1721260umf(new RipsNode(aLambdaS865S0100000_3410, HalfConsultTitleUI.class, ConsultTitleLogic.class, C0UU8.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
                    } else {
                        c1721260umf = C1721290umi.d;
                    }
                    interfaceC1721300umjArr2[0] = c1721260umf;
                    boolean z5 = !this.LIZJ;
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3411 = new ALambdaS865S0100000_34(ripsContext2, 565);
                    if (z5) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3411, 0);
                        c1721260umf2 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3411, ConsultTitleUI.class, ConsultTitleLogic.class, C0UU8.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
                    } else {
                        c1721260umf2 = C1721290umi.d;
                    }
                    interfaceC1721300umjArr2[1] = c1721260umf2;
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3412 = new ALambdaS865S0100000_34(ripsContext2, 566);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3412, 0);
                    interfaceC1721300umjArr2[2] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3412, ConsultChatListUI.class, ChatListLogic.class, C1708080uRP.class, R.id.dfz), (List<? extends InterfaceC1721300umj>) null);
                    SessionInfo sessionInfo4 = this.LIZ;
                    if (sessionInfo4 != null) {
                        numValueOf = Integer.valueOf(sessionInfo4.getChatType());
                    } else {
                        numValueOf = null;
                    }
                    boolean zLIZ = ImInputDrawerExp.LIZ(numValueOf);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3413 = new ALambdaS865S0100000_34(ripsContext2, 567);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3414 = new ALambdaS865S0100000_34(ripsContext2, 568);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3415 = new ALambdaS865S0100000_34(ripsContext2, 569);
                    C1718550uiI c1718550uiI = new C1718550uiI();
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3415, 0);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3416 = new ALambdaS865S0100000_34(ripsContext2, 570);
                    C1718540uiH c1718540uiH = new C1718540uiH(0);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3416, 0);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3417 = new ALambdaS865S0100000_34(ripsContext2, 571);
                    C1718540uiH c1718540uiH2 = new C1718540uiH(1);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3417, 0);
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new DrawerConfig[]{new DrawerConfig(aLambdaS865S0100000_3415, ListWidgetUI.class, ListWidgetLogic.class, C777150UTu.class, c1718550uiI), new DrawerConfig(aLambdaS865S0100000_3416, EmojiWidgetUI.class, EmojiWidgetLogic.class, C777180UTx.class, c1718540uiH), new DrawerConfig(aLambdaS865S0100000_3417, PlusPanelWidgetUI.class, PlusPanelWidgetLogic.class, C777190UTy.class, c1718540uiH2)});
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3414, 0);
                    ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(ripsContext2, 437);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS844S0100000_13, 0);
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1721260umf(new RipsNode(aLambdaS865S0100000_3414, InputDrawerUI.class, InputDrawerLogic.class, C1717490uga.class, R.id._45w_res_0x7f0ac9b1), (List<? extends InterfaceC1721300umj>) listListOf), new C1721260umf(new RipsNode(aLambdaS844S0100000_13, ConsultTrayUI.class, ConsultTrayLogic.class, C572500MQr.class, R.id.lym), (List<? extends InterfaceC1721300umj>) null));
                    ChatBottomRipsUIKt.LIZIZ(listMutableListOf, ripsContext2);
                    if (zLIZ) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3413, 0);
                        c1721260umf3 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3413, ChatBottomRipsUI.class, ChatBottomRipsLogic.class, C1708290uRk.class, R.id.jc__res_0x7f0a404f), (List<? extends InterfaceC1721300umj>) listMutableListOf);
                    } else {
                        c1721260umf3 = C1721290umi.d;
                    }
                    interfaceC1721300umjArr2[3] = c1721260umf3;
                    SessionInfo sessionInfo5 = this.LIZ;
                    if (sessionInfo5 != null) {
                        numValueOf2 = Integer.valueOf(sessionInfo5.getChatType());
                    } else {
                        numValueOf2 = null;
                    }
                    boolean z6 = !ImInputDrawerExp.LIZ(numValueOf2);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3418 = new ALambdaS865S0100000_34(ripsContext2, 559);
                    if (z6) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3418, 0);
                        c1721260umf4 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3418, ConsultInputUI.class, ConsultInputLogic.class, C0UWX.class, R.id.jc__res_0x7f0a404f), (List<? extends InterfaceC1721300umj>) null);
                    } else {
                        c1721260umf4 = C1721290umi.d;
                    }
                    interfaceC1721300umjArr2[4] = c1721260umf4;
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3419 = new ALambdaS865S0100000_34(ripsContext2, 560);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3419, 0);
                    interfaceC1721300umjArr2[5] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3419, InputPanelUI.class, InputPanelLogic.class, C1719050uj6.class, R.id.o2i), (List<? extends InterfaceC1721300umj>) null);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3420 = new ALambdaS865S0100000_34(ripsContext2, 561);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3420, 0);
                    interfaceC1721300umjArr2[6] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3420, InteractiveUI.class, InteractiveLogic.class, C1708080uRP.class, R.id.k_q_res_0x7f0a4c4f), (List<? extends InterfaceC1721300umj>) null);
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3421 = new ALambdaS865S0100000_34(ripsContext2, 562);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3421, 0);
                    interfaceC1721300umjArr2[7] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3421, ConsultStrongDangerTopBarUI.class, StrongDangerTopBarLogic.class, C1720840ulz.class, R.id.xof), (List<? extends InterfaceC1721300umj>) null);
                    c1721270umg = new C1721270umg(ripsNode3, CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr2));
                }
                c1721270umg.LIZJ(ripsContext2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("end create, conversation = ");
                sb2.append(this.LIZIZ);
                IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb2));
            }
        }.LIZ(context, ripsJoin, ripsContext);
    }
}
