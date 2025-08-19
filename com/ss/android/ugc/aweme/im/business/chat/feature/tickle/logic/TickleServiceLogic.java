package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic;

import X.C0FQE;
import X.C0MPA;
import X.C1709040uSx;
import X.C1723450uqC;
import X.C1725410utM;
import X.C1725420utN;
import X.C1725430utO;
import X.C1725450utQ;
import X.C1725470utS;
import X.C1725560utb;
import X.C1736770vBg;
import X.C1745020vOz;
import X.C1750190vXK;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20437114rG;
import X.C383340Etl;
import X.C559630LqQ;
import X.C561100Lsn;
import X.C561120Lsp;
import X.C817760Vvn;
import X.InterfaceC1728110uxi;
import X.InterfaceC557060LmH;
import X.InterfaceC559030LpS;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExpGroup;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleGuideNoticeContent;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleGuideNoticeControl;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.manager.TickleRecallHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ClickNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS71S0100100_8;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes29.dex */
public final class TickleServiceLogic extends RipsServiceLogic {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10475m;
    public final MutableLiveData<C1725470utS> c;
    public final SessionInfo d;
    public Conversation e;
    public final ReadOnlyProperty f;
    public final String g;
    public final Map<Long, Long> h;
    public final Map<String, Boolean> i;
    public final Map<String, Boolean> j;
    public boolean k;
    public final Lazy l;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TickleServiceLogic.class, "chatListLogic", "getChatListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f10475m = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIJI() {
        /*
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExp.LIZ()
            r1 = 0
            if (r0 != 0) goto L12
            X.0utM r0 = X.C1725410utM.LIZ
            r0.getClass()
            boolean r0 = X.C1725410utM.LIZIZ()
            if (r0 == 0) goto L22
        L12:
            X.0utb r0 = X.C1725560utb.LIZ
            X.0ayf r0 = r0.LIZ(r1)
            java.lang.String r1 = r0.LIZIZ
            if (r1 == 0) goto L22
            int r0 = r1.length()
            if (r0 != 0) goto L26
        L22:
            java.lang.String r1 = com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMPetAITickleSettings.LIZIZ()
        L26:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic.LJIJI():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        C1754620veT.LIZ(this.d.getConversationId());
        this.e = C1723450uqC.LIZ().LJII(this.d.getConversationId());
        ReadOnlyProperty readOnlyProperty = this.f;
        KProperty<?>[] kPropertyArr = f10475m;
        ((ListLogicApi) readOnlyProperty.getValue(this, kPropertyArr[0])).getListUpdateLiveEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C383340Etl(new ALambdaS918S0100000_34(this, 442)));
        ((ListLogicApi) this.f.getValue(this, kPropertyArr[0])).getRefreshLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS264S0100000_34(this, 5));
    }

    public final void LJIL(View avatar) {
        String conversationId;
        ChatBot chatBotLJJZ;
        Long uid;
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        C1725410utM c1725410utM = C1725410utM.LIZ;
        Conversation conversation = this.e;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        c1725410utM.getClass();
        if (C1725410utM.LJIIIIZZ(conversationId, "2") && (chatBotLJJZ = ConversationExtKt.LJJZ(this.e)) != null && (uid = chatBotLJJZ.getUid()) != null) {
            long jLongValue = uid.longValue();
            LJIJ(jLongValue, avatar, 2, LJIJI(), new ALambdaS71S0100100_8(this, jLongValue, 1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new MutableLiveData<>(null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = sessionInfo;
        this.f = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.g = sessionInfo.getConversationId();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(365));
    }

    public static void LJJIII(Message message) {
        if (message != null && TickleMessageInfoKt.isTickleNotice(message)) {
            C1725410utM.LIZ.getClass();
            if (((Number) IMTickleExp.LIZ.getValue()).intValue() == 0) {
                IMKevaConfig.Companion.getClass();
                if (!C1750190vXK.LIZ().getTickleAllUpgraded()) {
                    C1750190vXK.LIZ().setTickleAllUpgraded(true);
                    return;
                }
                return;
            }
            IMKevaConfig.Companion.getClass();
            if (!C1750190vXK.LIZ().getTickleAllUpgraded()) {
                return;
            }
            C1750190vXK.LIZ().setTickleAllUpgraded(false);
        }
    }

    public final void LJJIFFI(Message message) {
        Integer numValueOf;
        if (message == null) {
            return;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        Object obj = null;
        if (!(contentObj instanceof SystemContent)) {
            contentObj = null;
        }
        BaseContent baseContent = (BaseContent) contentObj;
        if (baseContent != null && (numValueOf = Integer.valueOf(baseContent.getType())) != null) {
            if (numValueOf.intValue() == 292) {
                if (LJIIZILJ(message)) {
                    LJJII(message, true);
                }
                LJJII(message, false);
                return;
            }
            if (numValueOf.intValue() != 10004 || message.getMsgType() != 1) {
                return;
            }
            Object contentObj2 = message.getContentObj();
            if (contentObj2 == null) {
                contentObj2 = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (contentObj2 instanceof SystemContent) {
                obj = contentObj2;
            }
            BaseContent baseContent2 = (BaseContent) obj;
            if (baseContent2 == null || baseContent2.getType() != 10004) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message.getUuid());
            sb.append("_cold_start_guide");
            String strRelease = StringBuilderCache.release(sb);
            Object obj2 = ((LinkedHashMap) this.j).get(strRelease);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj2, bool)) {
                return;
            }
            this.j.put(strRelease, bool);
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, message.getConversationId());
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("exp_group", IMTickleExpGroup.LIZ());
            C561100Lsn.LIZ(c1849320y7D, "tanyitan_introducer_notice_show");
        }
    }

    public static boolean LJIIZILJ(Message message) {
        if (message != null) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof SystemContent)) {
                contentObj = null;
            }
            BaseContent baseContent = (BaseContent) contentObj;
            if (baseContent != null && baseContent.getType() == 292) {
                C1725410utM c1725410utM = C1725410utM.LIZ;
                c1725410utM.getClass();
                if (message != null && c1725410utM.LJ(message.getConversationId(), false, true)) {
                    if (!Intrinsics.areEqual(message.getLocalExt().get("a:tickle_show_guide_notice"), ProfileManager.VERSION)) {
                        String str = C1725560utb.LIZ.LIZ(false).LIZIZ;
                        if (str == null || str.length() == 0) {
                            long serverTime = PlatformAbility.LIZIZ.getSpecAct().getServerTime();
                            C1750190vXK c1750190vXK = IMKevaConfig.Companion;
                            c1750190vXK.getClass();
                            int tickleGuideShowCount = C1750190vXK.LIZ().getTickleGuideShowCount();
                            long tickleGuideLastShowTimeStamp = serverTime - C1750190vXK.LIZ().getTickleGuideLastShowTimeStamp();
                            if (tickleGuideShowCount >= ((C1725430utO) IMTickleGuideNoticeControl.LIZIZ.getValue()).LIZIZ()) {
                                if (tickleGuideLastShowTimeStamp > ((C1725430utO) r1.getValue()).LIZ() * 24 * 60 * 60) {
                                    c1750190vXK.getClass();
                                    C1750190vXK.LIZ().setTickleGuideShowCount(1);
                                    C1750190vXK.LIZ().setTickleGuideLastShowTimeStamp(serverTime);
                                    IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(" reset guide control showCount:");
                                    sb.append(tickleGuideShowCount);
                                    sb.append("  interval: ");
                                    sb.append(tickleGuideLastShowTimeStamp);
                                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                                } else {
                                    return false;
                                }
                            } else if (tickleGuideLastShowTimeStamp > ((C1725430utO) r1.getValue()).LIZLLL()) {
                                int i = tickleGuideShowCount + 1;
                                c1750190vXK.getClass();
                                C1750190vXK.LIZ().setTickleGuideShowCount(i);
                                C1750190vXK.LIZ().setTickleGuideLastShowTimeStamp(serverTime);
                                IMModuleTag iMModuleTag2 = IMModuleTag.IM_TICKLE;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("guide control add 1 showCount:");
                                sb2.append(i);
                                sb2.append("  interval: ");
                                sb2.append(tickleGuideLastShowTimeStamp);
                                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            } else {
                                return false;
                            }
                            message.addLocalExt("a:tickle_show_guide_notice", ProfileManager.VERSION);
                            C1736770vBg.LJJII(message);
                        } else {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final Message LJJI(Message message) {
        int i;
        String sender;
        String receiver;
        String str;
        if (message == null || !LJIIZILJ(message)) {
            return null;
        }
        Lazy lazy = IMTickleGuideNoticeContent.LIZIZ;
        String strLIZJ = ((C1725420utN) lazy.getValue()).LIZJ();
        if (strLIZJ == null) {
            strLIZJ = " {0} 让聊天更好玩";
        }
        String strLIZ = ((C1725420utN) lazy.getValue()).LIZ();
        if (strLIZ == null) {
            strLIZ = "设置弹一弹";
        }
        String strLIZIZ = ((C1725420utN) lazy.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "aweme://im/tickle/setting";
        }
        try {
            Uri uri = Uri.parse(strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("conversation_id", this.d.getConversationId());
            TickleMessageInfo tickleMessageInfoTickleInfo = TickleMessageInfoKt.tickleInfo(message);
            String strLIZ2 = C0FQE.LIZ();
            if (tickleMessageInfoTickleInfo != null) {
                sender = tickleMessageInfoTickleInfo.getSender();
                receiver = tickleMessageInfoTickleInfo.getReceiver();
            } else {
                sender = null;
                receiver = null;
            }
            if (Intrinsics.areEqual(sender, strLIZ2)) {
                str = "notice_sender";
            } else if (Intrinsics.areEqual(receiver, strLIZ2)) {
                str = "notice_acceptor";
            } else {
                str = "notice_other";
            }
            pairArr[1] = TuplesKt.to("enter_method", str);
            strLIZIZ = HunterUtilsKt.LIZ(uri, MapsKt__MapsKt.mapOf(pairArr)).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tickle.log1.TickleServiceLogic", "genTickleGuideMessage", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("genTickleGuideMessage fail , scheme: ");
            sb.append(strLIZIZ);
            IMLog2.LIZLLL(iMModuleTag, StringBuilderCache.release(sb), e);
            C559630LqQ.LJI(e, false, false, 14);
        }
        Intrinsics.checkNotNull(strLIZIZ);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{"{0}"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        if (listSplit$default.size() == 2) {
            arrayList.add(new TextNoticePiece(StringsKt__StringsKt.trim((CharSequence) CollectionsKt___CollectionsKt.first(listSplit$default)).toString(), true));
            i = 1;
            arrayList.add(new ClickNoticePiece(strLIZ, 4, strLIZIZ, null, true));
            arrayList.add(new TextNoticePiece(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(1)).toString(), true));
        } else {
            i = 1;
        }
        SystemContent systemContentClientSetTipsSystemContent = IMNoticeLocalInsertUtil.LIZ.clientSetTipsSystemContent(10003, null, arrayList);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(C1723450uqC.LIZ().LJII(this.d.getConversationId()));
        builderLIZ.msgType(i);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContentClientSetTipsSystemContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(2);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        Intrinsics.checkNotNull(messageBuild);
        TickleMessageInfoKt.copyTickleInfo(messageBuild, message);
        Intrinsics.checkNotNull(messageBuild);
        return messageBuild;
    }

    public final void LJJ(Message message, SystemContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (message == null) {
            return;
        }
        Object obj = ((LinkedHashMap) this.i).get(message.getUuid());
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool)) {
            this.l.getValue().getClass();
            if (!TickleRecallHelper.LIZ(message)) {
                TickleMessageInfoKt.tryRemoveRecallBtn(content);
                return;
            }
        }
        this.i.put(message.getUuid(), bool);
        TickleMessageInfoKt.tryAddRecallBtn(content);
    }

    public final boolean LJIJJLI(View avatar, Message message) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(message, "message");
        if (C1709040uSx.LJIILL(message)) {
            C1725410utM c1725410utM = C1725410utM.LIZ;
            String conversationId = message.getConversationId();
            c1725410utM.getClass();
            if (!C1725410utM.LJIIIIZZ(conversationId, ProfileManager.VERSION)) {
                return false;
            }
            LJIJ(message.getSender(), avatar, 0, LJIJI(), new ALambdaS533S0200000_8(this, message, 30));
            return true;
        }
        C1725410utM c1725410utM2 = C1725410utM.LIZ;
        String conversationId2 = message.getConversationId();
        String secSender = message.getSecSender();
        secSender.toString();
        if (!c1725410utM2.LJI(conversationId2, secSender)) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not support tickle action in conversation cid: ");
            sb.append(message.getConversationId());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        LJIJ(message.getSender(), avatar, 0, C1725560utb.LIZ.LIZ(false).LIZIZ, new ALambdaS533S0200000_8(this, message, 29));
        return true;
    }

    public final void LJJII(Message message, boolean z) {
        String strRelease;
        String str;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message.getUuid());
            sb.append("_guide");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(message.getUuid());
            sb2.append("_tickle");
            strRelease = StringBuilderCache.release(sb2);
        }
        Object obj = ((LinkedHashMap) this.j).get(strRelease);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool)) {
            this.j.put(strRelease, bool);
            if (z) {
                str = "set_tanyitan";
            } else {
                str = "tanyitan";
            }
            C1854550yFe.LJJJJJ(str, message.getConversationId(), null, C1725450utQ.LIZ(message));
        }
    }

    public final void LJIILLIIL(String str, boolean z) {
        if (str == null || str.length() == 0) {
            str = C817760Vvn.LJFF(R.string.__res_0x7f114bc7);
        }
        IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(str);
        arrayList.add(new TextNoticePiece(str, true));
        SystemContent systemContentClientSetTipsSystemContent = iMNoticeLocalInsertUtil.clientSetTipsSystemContent(BuildConfig.VERSION_CODE, null, arrayList);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(C1723450uqC.LIZ().LJII(this.d.getConversationId()));
        builderLIZ.msgType(1);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContentClientSetTipsSystemContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(2);
        if (z) {
            Map<String, String> ext = messageBuild.getExt();
            if (ext != null) {
                ext.put("a:msg_not_float", "both");
            }
            Map<String, String> ext2 = messageBuild.getExt();
            if (ext2 != null) {
                ext2.put("a:msg_not_hint", ProfileManager.VERSION);
            }
        }
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        C1736770vBg.LIZ(messageBuild, null, null, null);
    }

    public final Object LJIJJ(long j, long j2, String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TickleServiceLogic$sendPetTickle$2(this, j2, str, j, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public final void LJIJ(long j, View view, int i, String str, Function0 function0) {
        Object next;
        String sender;
        Map<Long, Long> map = this.h;
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(lValueOf);
        if (obj == null) {
            obj = 0L;
            linkedHashMap.put(lValueOf, obj);
        }
        if (System.currentTimeMillis() - ((Number) obj).longValue() > 5000) {
            this.h.put(Long.valueOf(j), Long.valueOf(System.currentTimeMillis()));
            this.c.postValue(new C1725470utS(view, str, i, this.d.getConversationId(), C0FQE.LIZ(), String.valueOf(j)));
            function0.invoke();
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doTickleByManual targetUid: ");
        sb.append(j);
        sb.append(" ignore in 5s");
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        String strValueOf = String.valueOf(j);
        String strLIZ = C0FQE.LIZ();
        Iterator it = CollectionsKt___CollectionsKt.take(((ListLogicApi) this.f.getValue(this, f10475m[0])).getMessageList(), 50).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Message message = (Message) next;
                TickleMessageInfo tickleMessageInfoTickleInfo = TickleMessageInfoKt.tickleInfo(message);
                if (tickleMessageInfoTickleInfo != null) {
                    sender = tickleMessageInfoTickleInfo.getSender();
                } else {
                    sender = null;
                }
                if (Intrinsics.areEqual(sender, strLIZ) && Intrinsics.areEqual(tickleMessageInfoTickleInfo.getReceiver(), strValueOf)) {
                    this.l.getValue().getClass();
                    if (TickleRecallHelper.LIZ(message)) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        Message message2 = (Message) next;
        if (message2 != null) {
            ((TickleRecallHelper) this.l.getValue()).LIZJ((Context) getInjectionAware().get(Context.class, null), message2, true);
        } else {
            C1745020vOz.LJII(PlatformAbility.LIZIZ.getApplication().getApplication(), R.string.__res_0x7f114bcd, 0, 12);
        }
    }
}
