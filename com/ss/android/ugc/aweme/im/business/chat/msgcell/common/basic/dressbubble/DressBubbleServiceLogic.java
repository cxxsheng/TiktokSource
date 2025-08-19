package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble;

import X.C1731290v2q;
import X.C1748140vU1;
import X.C1748700vUv;
import X.C1750190vXK;
import X.C1751100vYn;
import X.C20456814uR;
import X.C575250MaW;
import X.C581710Mkw;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.util.LruCache;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMBubbleSelfFrecFix;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleAddExposure;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleDressUpBtnAlwaysOnExp;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleDressUpSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSelfDressBtnCountFix;
import com.ss.android.ugc.aweme.im.abtest.IMSelfDressBtnDismissBtnSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressBubbleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class DressBubbleServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] n;
    public static final long o;
    public static final int p;
    public static final long q;
    public static final int r;
    public final InterfaceC1728110uxi c;
    public final ReadOnlyProperty d;
    public final SessionInfo e;
    public final Lazy f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Boolean> h;
    public final Set<Long> i;
    public final Lazy j;
    public final Set<Long> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C575250MaW f10489m;

    public final ListLogicApi LJIJI() {
        return (ListLogicApi) this.d.getValue(this, n[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        LJIJI().registerMessageListener(this.f10489m, false);
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        LJIJI().unregisterMessageListener(this.f10489m);
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DressBubbleServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
        o = IMMsgBubbleDressUpSetting.LIZ().LJ() * 1000;
        p = IMMsgBubbleDressUpSetting.LIZ().LIZIZ();
        q = IMMsgBubbleDressUpSetting.LIZ().LIZLLL() * 1000;
        r = IMMsgBubbleDressUpSetting.LIZ().LIZJ();
    }

    public final void LJJ(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Message message = (Message) it.next();
            if (!message.isSelf() && !message.isRecalled() && !message.isDeleted() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && LJIILLIIL(message)) {
                this.g.setValue(Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0MaW] */
    public DressBubbleServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = ripsContext;
        this.d = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.e = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 324));
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new LinkedHashSet();
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(587));
        this.k = new LinkedHashSet();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(586));
        this.f10489m = new InterfaceC1714660uc1() { // from class: X.0MaW
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onUpdateMessage(List<Message> list) {
                DressBubbleServiceLogic dressBubbleServiceLogic = this.a;
                dressBubbleServiceLogic.LJJ(CollectionsKt___CollectionsKt.toMutableList((Collection) dressBubbleServiceLogic.LJIJI().getMessageList()));
                DressBubbleServiceLogic dressBubbleServiceLogic2 = this.a;
                dressBubbleServiceLogic2.LJIL(CollectionsKt___CollectionsKt.toMutableList((Collection) dressBubbleServiceLogic2.LJIJI().getMessageList()));
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                DressBubbleServiceLogic dressBubbleServiceLogic = this.a;
                dressBubbleServiceLogic.LJJ(CollectionsKt___CollectionsKt.toMutableList((Collection) dressBubbleServiceLogic.LJIJI().getMessageList()));
                DressBubbleServiceLogic dressBubbleServiceLogic2 = this.a;
                dressBubbleServiceLogic2.LJIL(CollectionsKt___CollectionsKt.toMutableList((Collection) dressBubbleServiceLogic2.LJIJI().getMessageList()));
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                DressBubbleServiceLogic dressBubbleServiceLogic = this.a;
                dressBubbleServiceLogic.LJJ(CollectionsKt___CollectionsKt.toMutableList((Collection) dressBubbleServiceLogic.LJIJI().getMessageList()));
                DressBubbleServiceLogic dressBubbleServiceLogic2 = this.a;
                dressBubbleServiceLogic2.LJIL(CollectionsKt___CollectionsKt.toMutableList((Collection) dressBubbleServiceLogic2.LJIJI().getMessageList()));
            }
        };
    }

    public static void LJIJJ(boolean z) {
        if (z) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setSelfDressUpBtnShowCount(C1750190vXK.LIZ().getSelfDressUpBtnShowCount() + 1);
            C1750190vXK.LIZ().setSelfDressUpBtnLastShowTime(C581710Mkw.LIZ());
            return;
        }
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setDressUpBtnShowCount(C1750190vXK.LIZ().getDressUpBtnShowCount() + 1);
        C1750190vXK.LIZ().setDressUpBtnLastShowTime(C581710Mkw.LIZ());
    }

    public final void LJIL(List list) {
        if (!IMMsgBubbleAddExposure.LIZ() || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Message message = (Message) it.next();
            if (message.isSelf() && !message.isRecalled() && !message.isDeleted() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && LJIIZILJ(message)) {
                this.h.setValue(Boolean.TRUE);
                return;
            }
        }
    }

    public final boolean LJIILLIIL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Number) IMMsgBubbleDressUpBtnAlwaysOnExp.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        if (msg.isSelf() || msg.isRecalled() || msg.isDeleted() || CommonExtKt.LJJJLL(msg) || C1731290v2q.LJIIL(msg) || !ChatBubbleHelper.LJ(msg)) {
            return false;
        }
        if (this.i.contains(Long.valueOf(msg.getMsgId()))) {
            return true;
        }
        IMKevaConfig.Companion.getClass();
        long jLIZ = C581710Mkw.LIZ() - C1750190vXK.LIZ().getDressUpBtnLastShowTime();
        if (jLIZ <= o) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canShowDressBtn false :msgId:");
            sb.append(msg.getMsgId());
            sb.append(", timeInterval:");
            sb.append(jLIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (C1750190vXK.LIZ().getDressUpBtnShowCount() >= p) {
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canShowDressBtn false :msgId:");
            sb2.append(msg.getMsgId());
            sb2.append(", timeInterval:");
            sb2.append(jLIZ);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        if (IMSelfDressBtnCountFix.LIZ()) {
            C1751100vYn c1751100vYn = (C1751100vYn) this.f.getValue();
            if (c1751100vYn != null && c1751100vYn.LIZJ(msg)) {
                IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_BUBBLE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("canShowDressBtn false :msgId:");
                sb3.append(msg.getMsgId());
                sb3.append(", show voice 2 text");
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                return false;
            }
            LJIJJ(false);
        }
        this.i.add(Long.valueOf(msg.getMsgId()));
        return true;
    }

    public final void LJIJJLI(final Message message) {
        if (message == null) {
            return;
        }
        if (message.isSelf()) {
            Object obj = ((ConcurrentHashMap) this.l.getValue()).get(String.valueOf(message.getMsgId()));
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj, bool)) {
                return;
            }
            ((ConcurrentHashMap) this.l.getValue()).put(String.valueOf(message.getMsgId()), bool);
            if (!IMSelfDressBtnCountFix.LIZ()) {
                LJIJJ(true);
            }
        } else {
            Object obj2 = ((ConcurrentHashMap) this.j.getValue()).get(String.valueOf(message.getMsgId()));
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(obj2, bool2)) {
                return;
            }
            ((ConcurrentHashMap) this.j.getValue()).put(String.valueOf(message.getMsgId()), bool2);
            if (!IMSelfDressBtnCountFix.LIZ()) {
                LJIJJ(false);
            }
        }
        final String conversationId = message.getConversationId();
        if (conversationId != null) {
            new IMMobEvent(conversationId, message) { // from class: X.0uXo
                public final Message LJI;

                @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
                public final void report() {
                    String str;
                    LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                    LIZJ("bubble_id", ChatBubbleHelper.LJII(this.LJI));
                    String str2 = "";
                    LIZJ("enter_method", "");
                    String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
                    if (uid != null) {
                        str2 = uid;
                    }
                    LIZJ("user_id", str2);
                    if (this.LJI.isSelf()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    LIZJ("is_self", str);
                    super.report();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("bubble_decorate_show", null, null, 6);
                    Intrinsics.checkNotNullParameter(conversationId, "cid");
                    Intrinsics.checkNotNullParameter(message, "msg");
                    this.LJI = message;
                    C1711890uXY c1711890uXYLJFF = C1754270vdu.LIZIZ().LJFF(conversationId);
                    c1711890uXYLJFF.LIZLLL = true;
                    LJ(c1711890uXYLJFF);
                }
            }.report();
        }
    }

    public final boolean LJIIZILJ(Message msg) {
        boolean z;
        List<Long> roleIds;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Number) IMMsgBubbleDressUpBtnAlwaysOnExp.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        if (!msg.isSelf() || msg.isRecalled() || msg.isDeleted() || CommonExtKt.LJJJLL(msg) || C1731290v2q.LJIIL(msg)) {
            return false;
        }
        Lazy lazy = IMSelfDressBtnDismissBtnSetting.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.e.isSingleChat()) {
            IMUser singleChatFromUser = this.e.getSingleChatFromUser();
            if (singleChatFromUser != null) {
                roleIds = singleChatFromUser.getRoleIds();
            } else {
                roleIds = null;
            }
            if (C1748700vUv.LJIILL(roleIds)) {
                return false;
            }
        }
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            long imBubbleId = PlatformAbility.LIZIZ.getAccount().getCurUser().getImBubbleId();
            if (imBubbleId != 0 && imBubbleId != -1) {
                return false;
            }
        }
        if (!ChatBubbleHelper.LIZJ(msg, false)) {
            return false;
        }
        if (this.k.contains(Long.valueOf(msg.getMsgId()))) {
            return true;
        }
        Lazy lazy2 = IMBubbleSelfFrecFix.LIZ;
        if (!((Boolean) lazy2.getValue()).booleanValue()) {
            this.k.add(Long.valueOf(msg.getMsgId()));
        }
        IMKevaConfig.Companion.getClass();
        long jLIZ = C581710Mkw.LIZ() - C1750190vXK.LIZ().getSelfDressUpBtnLastShowTime();
        if (jLIZ <= q) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canShowDressBtn false :msgId:");
            sb.append(msg.getMsgId());
            sb.append(", timeInterval:");
            sb.append(jLIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (C1750190vXK.LIZ().getSelfDressUpBtnShowCount() >= r) {
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canShowDressBtn false :msgId:");
            sb2.append(msg.getMsgId());
            sb2.append(", timeInterval:");
            sb2.append(jLIZ);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        if (((Boolean) lazy2.getValue()).booleanValue()) {
            this.k.add(Long.valueOf(msg.getMsgId()));
        }
        if (IMSelfDressBtnCountFix.LIZ()) {
            LJIJJ(true);
        }
        return true;
    }

    public final void LJIJ(final Message msg, Context context) {
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble_setting");
        if (msg.isSelf()) {
            str = "_self";
        } else {
            str = "_peer";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = new HashMap();
        String strLJII = ChatBubbleHelper.LJII(msg);
        if (strLJII == null) {
            strLJII = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("peer_bubble_id", strLJII);
        String strLJIIIIZZ = ChatBubbleHelper.LJIIIIZZ(msg);
        String str2 = "0";
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "0";
        }
        map.put("peer_bubble_source", strLJIIIIZZ);
        String conversationId = msg.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        map.put("conversation_id", conversationId);
        map.put("peer_sec_uid", msg.getSecSender());
        if (C20456814uR.LIZIZ(msg)) {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_group_con", str2);
        map.put("enter_from", strRelease);
        if (!C20456814uR.LIZIZ(msg)) {
            IMUser singleChatFromUser = this.e.getSingleChatFromUser();
            if (singleChatFromUser != null) {
                numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
            } else {
                numValueOf = null;
            }
            map.put("follow_status", String.valueOf(numValueOf));
        }
        ChatBubbleHelper.LJIIJJI(context, String.valueOf(msg.getConversationShortId()), map);
        final String conversationId2 = msg.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        new IMMobEvent(conversationId2, msg) { // from class: X.0uXn
            public final Message LJI;

            @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
            public final void report() {
                String str3;
                LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                LIZJ("bubble_id", ChatBubbleHelper.LJII(this.LJI));
                String str4 = "";
                LIZJ("enter_method", "");
                String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
                if (uid != null) {
                    str4 = uid;
                }
                LIZJ("user_id", str4);
                if (this.LJI.isSelf()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                LIZJ("is_self", str3);
                super.report();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("bubble_decorate_click", null, null, 6);
                Intrinsics.checkNotNullParameter(conversationId2, "cid");
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LJI = msg;
                C1711890uXY c1711890uXYLJFF = C1754270vdu.LIZIZ().LJFF(conversationId2);
                c1711890uXYLJFF.LIZLLL = true;
                LJ(c1711890uXYLJFF);
            }
        }.report();
    }
}
