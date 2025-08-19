package kotlin.jvm.internal;

import X.AbstractC1860600yPP;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1821510xOM;
import X.C1840240xsZ;
import X.C1842410xw4;
import X.C1846380y2T;
import X.C1861460yQn;
import X.C1861660yR7;
import X.C2348771Gq8;
import X.C898303Wg;
import X.InterfaceC1745960vQV;
import X.InterfaceC2334901GLd;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.xr.fusion.view.GroupMemberDisplayDelegate;
import com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher;
import com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.scheduler.fluency.FluencyTaskType;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS367S0300000_36;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS62S0500000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S0500000_36 aLambdaS62S0500000_36) {
        ((XrtcSdkServiceImpl) aLambdaS62S0500000_36.l4).LIZJ().LJJII((Long) aLambdaS62S0500000_36.l0, (List) aLambdaS62S0500000_36.l3, aLambdaS62S0500000_36.l1, (Function0) aLambdaS62S0500000_36.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S0500000_36 aLambdaS62S0500000_36) {
        Context context = (Context) aLambdaS62S0500000_36.l1;
        final ShareParams shareParams = (ShareParams) aLambdaS62S0500000_36.l2;
        final Function2 function2 = (Function2) aLambdaS62S0500000_36.l4;
        final Function2 function22 = (Function2) aLambdaS62S0500000_36.l3;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS62S0500000_36.l0;
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: com.ss.android.ugc.aweme.im.sdk.group.utils.ShareAction$share$1$1
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                boolean zLIZLLL;
                if (C1840240xsZ.LIZ(shareParams.c)) {
                    ShareParams shareParams2 = shareParams;
                    List<IMContact> list = shareParams2.b;
                    if (list != null) {
                        Function2<Boolean, Aweme, Unit> function23 = function2;
                        for (IMContact iMContact : list) {
                            C1846380y2T.LIZIZ.LIZ().LIZ(shareParams2.c, iMContact, new ALambdaS367S0300000_36(shareParams2, (ShareParams) iMContact, (IMContact) function23, (Function2<? super Boolean, ? super Aweme, Unit>) 2));
                        }
                    }
                    zLIZLLL = true;
                } else {
                    zLIZLLL = ShareAction.LIZLLL(shareParams, function2);
                }
                Function2<Boolean, Aweme, Unit> function24 = function22;
                if (function24 != null) {
                    function24.invoke(Boolean.valueOf(zLIZLLL), objectRef.element);
                }
            }
        }).sendMsg();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS62S0500000_36 aLambdaS62S0500000_36) {
        Context context = ((CreateGroupAndShareSelectFragment) aLambdaS62S0500000_36.l4).getContext();
        final SharePackage sharePackage = (SharePackage) aLambdaS62S0500000_36.l3;
        final IMContact iMContact = (IMContact) aLambdaS62S0500000_36.l1;
        final CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment = (CreateGroupAndShareSelectFragment) aLambdaS62S0500000_36.l4;
        final List list = (List) aLambdaS62S0500000_36.l2;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS62S0500000_36.l0;
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment$doRealShare$1$1
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                boolean zRW;
                String string;
                Bundle extras;
                if (C1840240xsZ.LIZ(sharePackage)) {
                    zRW = C1846380y2T.LIZIZ.LIZ().LIZ(sharePackage, iMContact, new ALambdaS644S0200000_36(createGroupAndShareSelectFragment, (CreateGroupAndShareSelectFragment) list, (List<IMContact>) 5));
                } else {
                    zRW = CreateGroupAndShareSelectFragment.rW(sharePackage, createGroupAndShareSelectFragment.UV().w, list, createGroupAndShareSelectFragment.N);
                }
                SharePackage sharePackage2 = createGroupAndShareSelectFragment.x;
                if (sharePackage2 == null || (extras = sharePackage2.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
                    string = "";
                }
                PlatformAbility.LIZIZ.getFamiliarFeed().LJIIIIZZ(objectRef.element, string);
                if (zRW) {
                    C1842410xw4 c1842410xw4 = createGroupAndShareSelectFragment.L;
                    if (c1842410xw4 != null) {
                        RelationPanelData relationPanelData = new RelationPanelData();
                        relationPanelData.setShareStatus(1);
                        c1842410xw4.run(relationPanelData);
                    }
                    if (!sharePackage.getExtras().getBoolean("hideToast", false)) {
                        C1745020vOz.LJ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113dd8));
                    }
                }
            }
        }).sendMsg();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0500000_36 aLambdaS62S0500000_36) {
        Integer num = (Integer) aLambdaS62S0500000_36.l2;
        if (num != null && num.intValue() > 0) {
            ((XrCallingSceneDispatcher) aLambdaS62S0500000_36.l3).c.add(((Integer) aLambdaS62S0500000_36.l2).intValue(), (C1821510xOM) aLambdaS62S0500000_36.l1);
        } else {
            ((XrCallingSceneDispatcher) aLambdaS62S0500000_36.l3).c.add((C1821510xOM) aLambdaS62S0500000_36.l1);
        }
        ((XrCallingSceneDispatcher) aLambdaS62S0500000_36.l3).LJII();
        GroupMemberDisplayDelegate groupMemberDisplayDelegate = ((XrCallingSceneDispatcher.XrMemberPreviewDelegateHolder) aLambdaS62S0500000_36.l4).LIZIZ;
        if (groupMemberDisplayDelegate != null) {
            groupMemberDisplayDelegate.LIZIZ((Integer) aLambdaS62S0500000_36.l2, (C1821510xOM) aLambdaS62S0500000_36.l1, new ALambdaS867S0100000_36((Function0) aLambdaS62S0500000_36.l0, (Function0<Unit>) MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS62S0500000_36 aLambdaS62S0500000_36) {
        UpdateConversationInfo updateConversationInfo;
        HashSet<IMEnum.ConversationChangeReason> hashSet;
        boolean z = false;
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_insertOrUpdate", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS62S0500000_36.l3).LIZ)), TuplesKt.to("target", ((IMSessionInteract) aLambdaS62S0500000_36.l1).a), TuplesKt.to(" name", ((IMSessionInteract) aLambdaS62S0500000_36.l1).LJIIJ().getTitle()), TuplesKt.to("size", Integer.valueOf(((List) aLambdaS62S0500000_36.l2).size())), TuplesKt.to("point", Boolean.valueOf(((IMSessionInteract) aLambdaS62S0500000_36.l1).LJIIJ().LJIIJJI())), TuplesKt.to(MiPushMessage.KEY_CONTENT, ((IMSessionInteract) aLambdaS62S0500000_36.l1).LJIIJ().getContent().LIZIZ()), TuplesKt.to("stopped", Boolean.valueOf(((LabelTabSessionListLogic) aLambdaS62S0500000_36.l4).stopped)), TuplesKt.to("readState", ((IMSessionInteract) aLambdaS62S0500000_36.l1).LJIIJ().LJIIIIZZ().LJ())));
        if (((LabelTabSessionListLogic) aLambdaS62S0500000_36.l4).stopped || ((updateConversationInfo = (UpdateConversationInfo) aLambdaS62S0500000_36.l0) != null && (hashSet = updateConversationInfo.LJFF) != null && hashSet.contains(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE))) {
            z = true;
        }
        ((LabelTabSessionListLogic) aLambdaS62S0500000_36.l4).onRefreshUI((List) aLambdaS62S0500000_36.l2, z, true, (TraceLog) aLambdaS62S0500000_36.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS62S0500000_36 aLambdaS62S0500000_36) {
        final List<SessionInteract> interacts = ((SessionListLogic) aLambdaS62S0500000_36.l4).assembleListData();
        C898303Wg c898303Wg = C1861460yQn.LIZ;
        Intrinsics.checkNotNullParameter(interacts, "interacts");
        List<SessionInteract> listLIZ = C1861460yQn.LIZIZ.LIZ(CollectionsKt___CollectionsKt.sortedWith(interacts, C1861660yR7.a));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        for (SessionInteract sessionInteract : listLIZ) {
            Intrinsics.checkNotNull(sessionInteract, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract");
            arrayList.add(((IMSessionInteract) sessionInteract).LJIJI());
        }
        C1754270vdu.LIZIZ().LLJILJIL(arrayList);
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            InterfaceC1745960vQV interfaceC1745960vQVLIZLLL = IMFluencyTaskPoolMgr.LIZLLL("session_list");
            final SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS62S0500000_36.l4;
            final UpdateConversationInfo updateConversationInfo = (UpdateConversationInfo) aLambdaS62S0500000_36.l1;
            final TraceLog traceLog = (TraceLog) aLambdaS62S0500000_36.l3;
            final IMSessionInteract iMSessionInteract = (IMSessionInteract) aLambdaS62S0500000_36.l2;
            final AbstractC1860600yPP abstractC1860600yPP = (AbstractC1860600yPP) aLambdaS62S0500000_36.l0;
            interfaceC1745960vQVLIZLLL.LIZJ(new InterfaceC2334901GLd() { // from class: X.0yQo
                @Override // X.InterfaceC2334901GLd
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC2334901GLd
                public final void doPause() {
                }

                @Override // X.InterfaceC2334901GLd
                public final String getKey() {
                    return "SessionListLogic_insertOrUpdate";
                }

                @Override // X.InterfaceC2334901GLd
                public final void doResume() {
                    LIZIZ();
                }

                @Override // X.InterfaceC2334901GLd
                public final FluencyTaskType getScheduleType() {
                    return FluencyTaskType.DEFAULT;
                }

                @Override // X.InterfaceC2334901GLd
                public final void LIZIZ() {
                    Long lValueOf;
                    String conversationId;
                    long jCurrentTimeMillis;
                    boolean z;
                    String conversationId2;
                    UpdateConversationInfo updateConversationInfo2;
                    HashSet<IMEnum.ConversationChangeReason> hashSet;
                    SessionListLogic.recordSaveDraftBegin$default(sessionListLogic, updateConversationInfo, null, 2, null);
                    IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                    Pair[] pairArr = new Pair[9];
                    TraceLog traceLog2 = traceLog;
                    if (traceLog2 != null) {
                        lValueOf = Long.valueOf(traceLog2.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    pairArr[0] = TuplesKt.to("opID", lValueOf);
                    pairArr[1] = TuplesKt.to("target", iMSessionInteract.a);
                    pairArr[2] = TuplesKt.to("name", iMSessionInteract.LJIIJ().getTitle());
                    pairArr[3] = TuplesKt.to("size", Integer.valueOf(interacts.size()));
                    pairArr[4] = TuplesKt.to("point", Boolean.valueOf(iMSessionInteract.LJIIJ().LJIIJJI()));
                    pairArr[5] = TuplesKt.to(MiPushMessage.KEY_CONTENT, iMSessionInteract.LJIIJ().getContent().LIZIZ());
                    pairArr[6] = TuplesKt.to("stopped", Boolean.valueOf(sessionListLogic.stopped));
                    pairArr[7] = TuplesKt.to("readState", iMSessionInteract.LJIIJ().LJIIIIZZ().LJ());
                    pairArr[8] = TuplesKt.to("unreadCount", Long.valueOf(iMSessionInteract.LJIJI().getUnreadCount()));
                    IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_insertOrUpdate1", MapsKt__MapsKt.mapOf(pairArr));
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    Conversation conversation = abstractC1860600yPP.LIZ;
                    if (conversation != null) {
                        conversationId = conversation.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    boolean zLLIL = iChatRoomServiceLIZIZ.LLIL(updateConversationInfo, conversationId);
                    if (zLLIL) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    } else {
                        jCurrentTimeMillis = 0;
                    }
                    if (sessionListLogic.stopped || ((updateConversationInfo2 = updateConversationInfo) != null && (hashSet = updateConversationInfo2.LJFF) != null && hashSet.contains(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    SessionListLogic.onRefreshUI$default(sessionListLogic, interacts, CollectionsKt__CollectionsJVMKt.listOf(iMSessionInteract), z, true, null, traceLog, "insert", 16, null);
                    if (zLLIL && jCurrentTimeMillis > 0) {
                        IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
                        Conversation conversation2 = abstractC1860600yPP.LIZ;
                        if (conversation2 != null) {
                            conversationId2 = conversation2.getConversationId();
                        } else {
                            conversationId2 = null;
                        }
                        iChatRoomServiceLIZIZ2.LJJIIZI(conversationId2, updateConversationInfo, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    SessionListLogic.recordSaveDraftEnd$default(sessionListLogic, updateConversationInfo, null, 2, null);
                }
            });
        } else {
            final SessionListLogic sessionListLogic2 = (SessionListLogic) aLambdaS62S0500000_36.l4;
            final UpdateConversationInfo updateConversationInfo2 = (UpdateConversationInfo) aLambdaS62S0500000_36.l1;
            final TraceLog traceLog2 = (TraceLog) aLambdaS62S0500000_36.l3;
            final IMSessionInteract iMSessionInteract2 = (IMSessionInteract) aLambdaS62S0500000_36.l2;
            final AbstractC1860600yPP abstractC1860600yPP2 = (AbstractC1860600yPP) aLambdaS62S0500000_36.l0;
            NoticeSessionUtilsKt.runOnMain(sessionListLogic2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic$insertOrUpdate$block$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Long lValueOf;
                    String conversationId;
                    long jCurrentTimeMillis;
                    boolean z;
                    String conversationId2;
                    UpdateConversationInfo updateConversationInfo3;
                    HashSet<IMEnum.ConversationChangeReason> hashSet;
                    SessionListLogic.recordSaveDraftBegin$default(sessionListLogic2, updateConversationInfo2, null, 2, null);
                    IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                    Pair[] pairArr = new Pair[9];
                    TraceLog traceLog3 = traceLog2;
                    if (traceLog3 != null) {
                        lValueOf = Long.valueOf(traceLog3.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    pairArr[0] = TuplesKt.to("opID", lValueOf);
                    pairArr[1] = TuplesKt.to("target", iMSessionInteract2.a);
                    pairArr[2] = TuplesKt.to("name", iMSessionInteract2.LJIIJ().getTitle());
                    pairArr[3] = TuplesKt.to("size", Integer.valueOf(interacts.size()));
                    pairArr[4] = TuplesKt.to("point", Boolean.valueOf(iMSessionInteract2.LJIIJ().LJIIJJI()));
                    pairArr[5] = TuplesKt.to(MiPushMessage.KEY_CONTENT, iMSessionInteract2.LJIIJ().getContent().LIZIZ());
                    pairArr[6] = TuplesKt.to("stopped", Boolean.valueOf(sessionListLogic2.stopped));
                    pairArr[7] = TuplesKt.to("readState", iMSessionInteract2.LJIIJ().LJIIIIZZ().LJ());
                    pairArr[8] = TuplesKt.to("unreadCount", Long.valueOf(iMSessionInteract2.LJIJI().getUnreadCount()));
                    IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_insertOrUpdate2", MapsKt__MapsKt.mapOf(pairArr));
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    Conversation conversation = abstractC1860600yPP2.LIZ;
                    if (conversation != null) {
                        conversationId = conversation.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    boolean zLLIL = iChatRoomServiceLIZIZ.LLIL(updateConversationInfo2, conversationId);
                    if (zLLIL) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    } else {
                        jCurrentTimeMillis = 0;
                    }
                    if (sessionListLogic2.stopped || ((updateConversationInfo3 = updateConversationInfo2) != null && (hashSet = updateConversationInfo3.LJFF) != null && hashSet.contains(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    SessionListLogic.onRefreshUI$default(sessionListLogic2, interacts, CollectionsKt__CollectionsJVMKt.listOf(iMSessionInteract2), z, true, null, traceLog2, "insert", 16, null);
                    if (zLLIL && jCurrentTimeMillis > 0) {
                        IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
                        Conversation conversation2 = abstractC1860600yPP2.LIZ;
                        if (conversation2 != null) {
                            conversationId2 = conversation2.getConversationId();
                        } else {
                            conversationId2 = null;
                        }
                        iChatRoomServiceLIZIZ2.LJJIIZI(conversationId2, updateConversationInfo2, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    SessionListLogic.recordSaveDraftEnd$default(sessionListLogic2, updateConversationInfo2, null, 2, null);
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0500000_36(CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment, CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment2, SharePackage sharePackage, IMContact iMContact, List<IMContact> list, Ref.ObjectRef<Aweme> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l4 = createGroupAndShareSelectFragment;
        this.l3 = createGroupAndShareSelectFragment2;
        this.l1 = sharePackage;
        this.l2 = iMContact;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0500000_36(SessionListLogic sessionListLogic, UpdateConversationInfo updateConversationInfo, TraceLog traceLog, IMSessionInteract iMSessionInteract, AbstractC1860600yPP abstractC1860600yPP, int i) {
        super(0);
        this.$t = i;
        this.l4 = sessionListLogic;
        this.l1 = updateConversationInfo;
        this.l3 = traceLog;
        this.l2 = iMSessionInteract;
        this.l0 = abstractC1860600yPP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0500000_36(Context context, Context context2, ShareParams shareParams, Function2<? super Boolean, ? super Aweme, Unit> function2, Function2<? super Boolean, ? super Aweme, Unit> function22, Ref.ObjectRef<Aweme> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = context;
        this.l2 = context2;
        this.l4 = shareParams;
        this.l3 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0500000_36(XrtcSdkServiceImpl xrtcSdkServiceImpl, XrtcSdkServiceImpl xrtcSdkServiceImpl2, Long l, List<Pair<Long, String>> list, Object obj, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l4 = xrtcSdkServiceImpl;
        this.l0 = xrtcSdkServiceImpl2;
        this.l3 = l;
        this.l1 = list;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0500000_36(TraceLog traceLog, TraceLog traceLog2, IMSessionInteract iMSessionInteract, List<? extends SessionInteract> list, LabelTabSessionListLogic labelTabSessionListLogic, UpdateConversationInfo updateConversationInfo) {
        super(0);
        this.$t = updateConversationInfo;
        this.l3 = traceLog;
        this.l1 = traceLog2;
        this.l2 = iMSessionInteract;
        this.l4 = list;
        this.l0 = labelTabSessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0500000_36(Integer num, Integer num2, XrCallingSceneDispatcher xrCallingSceneDispatcher, C1821510xOM c1821510xOM, XrCallingSceneDispatcher.XrMemberPreviewDelegateHolder xrMemberPreviewDelegateHolder, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = num;
        this.l3 = num2;
        this.l1 = xrCallingSceneDispatcher;
        this.l4 = c1821510xOM;
        this.l0 = xrMemberPreviewDelegateHolder;
    }
}
