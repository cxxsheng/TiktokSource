package com.ss.android.ugc.aweme.im.business.awemereplypage.manager;

import X.C000J;
import X.C0FF8;
import X.C0FQE;
import X.C1056660dUj;
import X.C1709040uSx;
import X.C1717130ug0;
import X.C1717510ugc;
import X.C1717520ugd;
import X.C1723450uqC;
import X.C1724620us5;
import X.C1728650uya;
import X.C1729600v07;
import X.C1729700v0H;
import X.C1731290v2q;
import X.C1731970v3w;
import X.C1731980v3x;
import X.C1732140v4D;
import X.C1732790v5G;
import X.C1733320v67;
import X.C1733490v6O;
import X.C1737140vCH;
import X.C1740710vI2;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1744080vNT;
import X.C1745020vOz;
import X.C1745320vPT;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20433414qf;
import X.C20456814uR;
import X.C556930Lm4;
import X.C559510LqE;
import X.C559550LqI;
import X.C559640LqR;
import X.C581660Mkr;
import X.C817760Vvn;
import X.C892203Tx;
import X.CallableC1710540uVN;
import X.InterfaceC1056670dUk;
import X.InterfaceC1709990uUU;
import X.InterfaceC1728630uyY;
import X.InterfaceC1732010v40;
import X.InterfaceC1732040v43;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.abtest.ABIMUnifyBottomInputSetting;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfoKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class ReplyInputManager implements InterfaceC1056670dUk {
    public static final /* synthetic */ int u = 0;
    public final Context a;
    public DmtEditText b;
    public AvatarImageView c;
    public View d;
    public final InterfaceC1732010v40 e;
    public IMUser f;
    public String g;
    public String h;
    public int i;
    public final ArrayList<InterfaceC1728630uyY> j;
    public final List<EditText> k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public SessionInfo f10442m;
    public IIMAwemeIdProvider n;
    public C1732140v4D o;
    public Conversation p;
    public String q;
    public IMUser r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C1731970v3w f10443t;

    public final boolean LJFF() {
        if (ABIMUnifyBottomInputSetting.LIZ() && LJIILL()) {
            return true;
        }
        return false;
    }

    public final C1731980v3x LJIILIIL() {
        return (C1731980v3x) this.s.getValue();
    }

    public final String LJI() {
        InterfaceC1732010v40 interfaceC1732010v40 = this.e;
        if (interfaceC1732010v40 != null && interfaceC1732010v40.LJ() != null) {
            Aweme awemeLJ = this.e.LJ();
            Intrinsics.checkNotNull(awemeLJ);
            return awemeLJ.getAid();
        }
        return "";
    }

    public final Aweme LJIIIIZZ() {
        Aweme awemeLIZJ;
        InterfaceC1732010v40 interfaceC1732010v40 = this.e;
        if (interfaceC1732010v40 == null || (awemeLIZJ = interfaceC1732010v40.LIZJ()) == null) {
            InterfaceC1732010v40 interfaceC1732010v402 = this.e;
            if (interfaceC1732010v402 != null) {
                return interfaceC1732010v402.LJ();
            }
            return null;
        }
        return awemeLIZJ;
    }

    public final void LIZIZ() {
        boolean z;
        ThreadSessionInfo threadSessionInfo;
        String conversationId;
        SessionInfo sessionInfo = this.f10442m;
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            z = true;
        } else {
            z = false;
        }
        String conversationId2 = null;
        if (z) {
            Message messageLJIIL = LJIIL();
            DmtEditText dmtEditText = this.b;
            if (dmtEditText != null) {
                if (messageLJIIL != null && (conversationId = messageLJIIL.getConversationId()) != null) {
                    conversationId2 = conversationId;
                } else {
                    SessionInfo sessionInfo2 = this.f10442m;
                    if (sessionInfo2 != null) {
                        conversationId2 = sessionInfo2.getConversationId();
                    }
                }
                C1744080vNT.LIZJ(dmtEditText, conversationId2);
                return;
            }
            return;
        }
        SessionInfo sessionInfo3 = this.f10442m;
        if (sessionInfo3 != null && sessionInfo3.isThreadChat()) {
            DmtEditText dmtEditText2 = this.b;
            if (dmtEditText2 == null) {
                return;
            }
            SessionInfo sessionInfo4 = this.f10442m;
            if ((sessionInfo4 instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo4) != null) {
                conversationId2 = threadSessionInfo.getAttachedConversationId();
            }
            C1744080vNT.LIZJ(dmtEditText2, conversationId2);
            return;
        }
        DmtEditText dmtEditText3 = this.b;
        if (dmtEditText3 == null) {
            return;
        }
        Conversation conversation = this.p;
        if (conversation != null) {
            conversationId2 = conversation.getConversationId();
        }
        C1744080vNT.LIZJ(dmtEditText3, conversationId2);
    }

    public final boolean LJ() {
        SessionInfo sessionInfo;
        IMUser singleChatFromUser;
        SessionInfo sessionInfo2;
        IMUser singleChatFromUser2;
        if (C0FQE.LIZIZ().isUserEnterprise()) {
            return false;
        }
        SessionInfo sessionInfo3 = this.f10442m;
        if (sessionInfo3 == null || !sessionInfo3.isSingleChat() || (sessionInfo = this.f10442m) == null || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() != 2 || ((sessionInfo2 = this.f10442m) != null && (singleChatFromUser2 = sessionInfo2.getSingleChatFromUser()) != null && singleChatFromUser2.isEnterprise())) {
            Object obj = C581660Mkr.LIZ;
            if (!C581660Mkr.LIZIZ(this.f10442m)) {
                return false;
            }
        }
        return true;
    }

    public final Map<String, String> LJIIIZ() {
        boolean z;
        String conversationId;
        String str;
        String singleChatFromUserId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_method", "im_feed_bottom_reply_bar");
        linkedHashMap.put("enter_from", "message");
        Aweme awemeLJIIIIZZ = LJIIIIZZ();
        if (awemeLJIIIIZZ != null && awemeLJIIIIZZ.getAwemeType() == 6000) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (!z) {
            String strLJI = LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            linkedHashMap.put("group_id", strLJI);
        }
        SessionInfo sessionInfo = this.f10442m;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        linkedHashMap.put("conversation_id", conversationId);
        SessionInfo sessionInfo2 = this.f10442m;
        if (sessionInfo2 != null && (singleChatFromUserId = sessionInfo2.getSingleChatFromUserId()) != null) {
            str2 = singleChatFromUserId;
        }
        linkedHashMap.put("to_user_id", str2);
        SessionInfo sessionInfo3 = this.f10442m;
        if (sessionInfo3 != null && sessionInfo3.isGroupChat()) {
            str = "group";
        } else {
            SessionInfo sessionInfo4 = this.f10442m;
            if (sessionInfo4 != null && sessionInfo4.isThreadChat()) {
                str = "thread";
            } else {
                str = "private";
            }
        }
        linkedHashMap.put("chat_type", str);
        return linkedHashMap;
    }

    public final int LJIIJ() {
        boolean z;
        Conversation conversation;
        if (C559640LqR.LIZIZ(LJIIIIZZ())) {
            return R.string.__res_0x7f114a8c;
        }
        Conversation conversation2 = this.p;
        if (conversation2 != null && conversation2.isGroupChat()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && ((conversation = this.p) == null || !conversation.isThreadChat())) {
            return R.string.__res_0x7f113d52;
        }
        Message messageLJIIL = LJIIL();
        if (messageLJIIL != null && messageLJIIL.isSelf()) {
            if (C1729600v07.LJJJJ(messageLJIIL) || C1729600v07.LJJJIL(messageLJIIL)) {
                return R.string.__res_0x7f113d52;
            }
            return R.string.__res_0x7f114899;
        }
        return R.string.__res_0x7f114899;
    }

    public final Pair<String, String> LJIIJJI() {
        String uid;
        SessionInfo sessionInfo;
        SessionInfo sessionInfo2;
        Message messageLJIIL = LJIIL();
        if (messageLJIIL == null) {
            return null;
        }
        IMUser iMUser = this.f;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(uid, C0FQE.LIZ()) && (((sessionInfo = this.f10442m) != null && sessionInfo.isGroupChat()) || ((sessionInfo2 = this.f10442m) != null && sessionInfo2.isThreadChat()))) {
            return new Pair<>(LJII(messageLJIIL), String.valueOf(messageLJIIL.getSender()));
        }
        SessionInfo sessionInfo3 = this.f10442m;
        if (sessionInfo3 == null || !sessionInfo3.isSingleChat() || !PetAIMsgAtUtil.LJI(messageLJIIL, false)) {
            return null;
        }
        ImTask.callInBackground("mobAtPetAIAsync", new CallableC1710540uVN(messageLJIIL.getConversationId()));
        return new Pair<>(LJII(messageLJIIL), String.valueOf(messageLJIIL.getSender()));
    }

    public final boolean LJIILL() {
        BaseContent baseContent;
        Message messageLJIIL = LJIIL();
        if (messageLJIIL != null) {
            Object contentObj = messageLJIIL.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJIIL, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
            baseContent = (BaseContent) contentObj;
        } else {
            baseContent = null;
        }
        EffectInfo socialEffectInfo = EffectInfoKt.getSocialEffectInfo(baseContent);
        if ((socialEffectInfo == null || !socialEffectInfo.isDuetType()) && C1748690vUu.LIZ(C1731290v2q.LIZ(this.a, messageLJIIL, null))) {
            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
            Aweme awemeLIZ = C559510LqE.LIZ(LJIIIIZZ());
            c1732790v5G.getClass();
            if (C1732790v5G.LIZ(awemeLIZ) == 0) {
                return false;
            }
        }
        if (LJIILIIL().LIZIZ()) {
            return true;
        }
        if (messageLJIIL != null) {
            if (C1729600v07.LJJJIL(messageLJIIL) || C1729600v07.LJJJJ(messageLJIIL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILLIIL() {
        InterfaceC1732010v40 interfaceC1732010v40;
        Aweme awemeLJ;
        String str = this.g;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getDetailFeed().LJIIIZ();
        if (Intrinsics.areEqual(str, "unread_video") && (interfaceC1732010v40 = this.e) != null && (awemeLJ = interfaceC1732010v40.LJ()) != null) {
            HashMap map = new HashMap();
            String str2 = this.g;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            map.put("enter_from", str2);
            String str4 = this.h;
            if (str4 == null) {
                str4 = "";
            }
            map.put("previous_page", str4);
            String authorUid = awemeLJ.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            map.put("author_id", authorUid);
            String aid = awemeLJ.getAid();
            if (aid != null) {
                str3 = aid;
            }
            map.put("group_id", str3);
            map.put("section_type", "message");
            platformAbility.getFamiliar().LJIILL();
            C1866710yZG.LJFF("friend_interaction_section_click", map);
        }
    }

    public final void LJJIIJ() {
        Long lValueOf;
        SessionInfo sessionInfo;
        SessionInfo sessionInfo2 = this.f10442m;
        if (sessionInfo2 != null && !sessionInfo2.isGroupChat() && (sessionInfo = this.f10442m) != null && !sessionInfo.isThreadChat()) {
            LJJII();
            return;
        }
        Message messageLJIIL = LJIIL();
        C0FF8 c0ff8 = new C0FF8();
        String secSender = null;
        if (messageLJIIL != null) {
            lValueOf = Long.valueOf(messageLJIIL.getSender());
        } else {
            lValueOf = null;
        }
        c0ff8.LIZ.LIZ = String.valueOf(lValueOf);
        if (messageLJIIL != null) {
            secSender = messageLJIIL.getSecSender();
        }
        c0ff8.LIZ.LIZIZ = secSender;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "ReplyInputManager";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 35));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.Message LJIIL() {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r10 = r11.LJIIIIZZ()
            boolean r0 = X.C1737140vCH.LIZJ(r10)
            r9 = 0
            if (r0 == 0) goto L49
            if (r10 == 0) goto L50
            java.lang.String r0 = r10.getRepostGroupId()
        L11:
            if (r0 == 0) goto L50
            java.lang.Long r8 = kotlin.text.StringsKt.toLongOrNull(r0)
        L17:
            com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider r0 = r11.n
            if (r0 == 0) goto L63
            java.util.List r0 = r0.LJI()
            if (r0 == 0) goto L63
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r0.iterator()
        L2a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r5 = r6.next()
            r0 = r5
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            long r3 = r0.getIndex()
            if (r8 == 0) goto L2a
            long r1 = r8.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L2a
            r7.add(r5)
            goto L2a
        L49:
            if (r10 == 0) goto L50
            java.lang.String r0 = r10.getAid()
            goto L11
        L50:
            r8 = r9
            goto L17
        L52:
            java.util.Iterator r1 = r7.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r1.next()
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            return r0
        L63:
            X.0v4D r0 = r11.o
            if (r0 == 0) goto Laa
            X.0uc9 r0 = r0.b
            if (r0 == 0) goto Laa
            java.util.List r0 = r0.LIZLLL()
            if (r0 == 0) goto Laa
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r0.iterator()
        L7a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r5 = r6.next()
            r0 = r5
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            long r3 = r0.getIndex()
            if (r8 == 0) goto L7a
            long r1 = r8.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L7a
            r7.add(r5)
            goto L7a
        L99:
            java.util.Iterator r1 = r7.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r1.next()
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            return r0
        Laa:
            X.0v4D r0 = r11.o
            if (r0 == 0) goto Lb3
            com.bytedance.im.core.model.Message r0 = r0.c
            if (r0 == 0) goto Lb3
            return r0
        Lb3:
            java.lang.String r1 = "ReplyInputManager"
            java.lang.String r0 = "msg is null!"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r1, r0)
            java.util.List<java.lang.Integer> r0 = X.C575280MaZ.LIZ
            com.bytedance.im.core.model.Message r1 = X.C575280MaZ.LIZLLL(r10)
            if (r1 == 0) goto Ld9
            boolean r0 = X.C20456814uR.LIZIZ(r1)
            if (r0 != 0) goto Ld2
            java.lang.Boolean r0 = r1.isThreadChat()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld9
        Ld2:
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIJ(r1)
            if (r0 == 0) goto Ld9
            return r1
        Ld9:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager.LJIIL():com.bytedance.im.core.model.Message");
    }

    public final void LJJIFFI() {
        boolean z;
        ConversationCoreInfo coreInfo;
        String string;
        ConversationCoreInfo coreInfo2;
        String name;
        ConversationCoreInfo coreInfo3;
        Message messageLJIIL = LJIIL();
        SessionInfo sessionInfo = this.f10442m;
        if (sessionInfo != null && sessionInfo.isThreadChat()) {
            z = true;
        } else {
            z = false;
        }
        String conversationId = null;
        if (z) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo2 = this.f10442m;
            if ((sessionInfo2 instanceof ThreadSessionInfo) && sessionInfo2 != null) {
                conversationId = sessionInfo2.getConversationId();
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            if (conversationLJII != null && (coreInfo3 = conversationLJII.getCoreInfo()) != null) {
                coreInfo3.getName();
            }
        } else {
            Conversation conversation = this.p;
            if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                coreInfo.getName();
            }
        }
        if (messageLJIIL != null && ((CommonExtKt.LJIJI(messageLJIIL) || CommonExtKt.LJIJJ(messageLJIIL)) && !CommonExtKt.LJIILIIL(messageLJIIL) && messageLJIIL.isSelf())) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d52);
            Intrinsics.checkNotNull(string);
        } else if (LJIILIIL().LIZIZ()) {
            LJIILIIL().getClass();
            string = C817760Vvn.LJFF(R.string.__res_0x7f113d56);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            Context contextLIZJ = C1740710vI2.LIZJ();
            int iLJIIJ = LJIIJ();
            Object[] objArr = new Object[1];
            String str = "";
            if (messageLJIIL == null) {
                Conversation conversation2 = this.p;
                if (conversation2 != null && (coreInfo2 = conversation2.getCoreInfo()) != null && (name = coreInfo2.getName()) != null) {
                    str = name;
                }
            } else {
                String strLIZJ = C1729700v0H.LIZJ(messageLJIIL.getConversationId(), String.valueOf(messageLJIIL.getSender()), messageLJIIL.getSecSender());
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                str = strLIZJ;
            }
            objArr[0] = str;
            string = contextLIZJ.getString(iLJIIJ, objArr);
            Intrinsics.checkNotNull(string);
        }
        this.q = string;
        DmtEditText dmtEditText = this.b;
        if (dmtEditText != null) {
            TimonTransmit.android_view_View_post(dmtEditText, new Runnable() { // from class: X.0v3y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ReplyInputManager replyInputManager = this.a;
                    DmtEditText dmtEditText2 = replyInputManager.b;
                    if (dmtEditText2 != null) {
                        dmtEditText2.setHint(replyInputManager.q);
                    }
                }
            });
        }
        LIZIZ();
    }

    public final void LJJII() {
        String conversationId;
        String string;
        Message messageLJIIL = LJIIL();
        if (messageLJIIL != null && ((CommonExtKt.LJIJI(messageLJIIL) || CommonExtKt.LJIJJ(messageLJIIL)) && !CommonExtKt.LJIILIIL(messageLJIIL) && messageLJIIL.isSelf())) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d52);
            Intrinsics.checkNotNull(string);
        } else {
            IMUser iMUser = this.r;
            Conversation conversation = this.p;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            String strLJFF = C1729700v0H.LJFF(iMUser, conversationId);
            if (C559550LqI.LIZ() && messageLJIIL != null && !C20456814uR.LIZIZ(messageLJIIL) && C1709040uSx.LJI(messageLJIIL)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJFF);
                sb.append(C000J.LIZ);
                strLJFF = StringBuilderCache.release(sb);
            }
            string = C1740710vI2.LIZJ().getString(LJIIJ(), strLJFF);
            Intrinsics.checkNotNull(string);
        }
        this.q = string;
        DmtEditText dmtEditText = this.b;
        if (dmtEditText != null) {
            TimonTransmit.android_view_View_post(dmtEditText, new Runnable() { // from class: X.0v3z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ReplyInputManager replyInputManager = this.a;
                    DmtEditText dmtEditText2 = replyInputManager.b;
                    if (dmtEditText2 != null) {
                        dmtEditText2.setHint(replyInputManager.q);
                    }
                }
            });
        }
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[PHI: r4 r5
      0x0057: PHI (r4v3 java.lang.String) = 
      (r4v1 java.lang.String)
      (r4v1 java.lang.String)
      (r4v1 java.lang.String)
      (r4v6 java.lang.String)
      (r4v6 java.lang.String)
      (r4v6 java.lang.String)
      (r4v9 java.lang.String)
      (r4v9 java.lang.String)
     binds: [B:108:0x0222, B:110:0x0228, B:112:0x022e, B:96:0x0200, B:98:0x0206, B:100:0x020c, B:22:0x004f, B:24:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r5v1 java.lang.String) = 
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v6 java.lang.String)
      (r5v6 java.lang.String)
      (r5v6 java.lang.String)
      (r5v7 java.lang.String)
      (r5v7 java.lang.String)
     binds: [B:108:0x0222, B:110:0x0228, B:112:0x022e, B:96:0x0200, B:98:0x0206, B:100:0x020c, B:22:0x004f, B:24:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0142 A[PHI: r8 r83
      0x0142: PHI (r8v8 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo) = 
      (r8v3 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
      (r8v9 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
     binds: [B:75:0x01c5, B:47:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r83v7 java.lang.String) = (r83v1 java.lang.String), (r83v8 java.lang.String) binds: [B:75:0x01c5, B:47:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0148 A[PHI: r8 r83
      0x0148: PHI (r8v7 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo) = 
      (r8v3 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
      (r8v8 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
     binds: [B:75:0x01c5, B:49:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x0148: PHI (r83v6 java.lang.String) = (r83v1 java.lang.String), (r83v7 java.lang.String) binds: [B:75:0x01c5, B:49:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014c A[PHI: r8 r83 r84
      0x014c: PHI (r8v4 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo) = 
      (r8v7 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
      (r8v8 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
     binds: [B:51:0x014a, B:49:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r83v2 java.lang.String) = (r83v6 java.lang.String), (r83v7 java.lang.String) binds: [B:51:0x014a, B:49:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r84v1 java.lang.String) = (r84v5 java.lang.String), (r84v6 java.lang.String) binds: [B:51:0x014a, B:49:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bb A[PHI: r8 r83 r84
      0x01bb: PHI (r8v6 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo) = 
      (r8v4 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
      (r8v7 com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo)
     binds: [B:53:0x0150, B:51:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r83v5 java.lang.String) = (r83v2 java.lang.String), (r83v6 java.lang.String) binds: [B:53:0x0150, B:51:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r84v4 java.lang.String) = (r84v1 java.lang.String), (r84v5 java.lang.String) binds: [B:53:0x0150, B:51:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo LIZJ() {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager.LIZJ():com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo");
    }

    public final String LJII(Message message) {
        String conversationId;
        SessionInfo sessionInfo = this.f10442m;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        return C1729700v0H.LJII(conversationId, message.getSender(), message.getSecSender(), message);
    }

    public final void LIZ(DmtEditText dmtEditText) {
        if (dmtEditText != null && ((CopyOnWriteArrayList) this.k).contains(dmtEditText)) {
            if (this.b != null) {
                Editable text = dmtEditText.getText();
                DmtEditText dmtEditText2 = this.b;
                Intrinsics.checkNotNull(dmtEditText2);
                if (!Intrinsics.areEqual(text, dmtEditText2.getText())) {
                    DmtEditText dmtEditText3 = this.b;
                    Intrinsics.checkNotNull(dmtEditText3);
                    dmtEditText.setText(dmtEditText3.getText());
                }
            }
            ((CopyOnWriteArrayList) this.k).add(dmtEditText);
        }
    }

    public static boolean LIZLLL(Aweme aweme) {
        AwemeStatus status;
        User author;
        AwemeControl awemeControl;
        Aweme forwardItem;
        if (aweme != null && (forwardItem = aweme.getForwardItem()) != null) {
            aweme = forwardItem;
        }
        if (aweme != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getAccount().isLogin() && (status = aweme.getStatus()) != null && status.isAllowShare() && !platformAbility.getCommonFeed().LJIILL(aweme) && !C1737140vCH.LIZIZ(aweme) && (((author = aweme.getAuthor()) == null || !author.isSecret()) && (awemeControl = aweme.getAwemeControl()) != null && awemeControl.canShare() && platformAbility.getPrivacy().LJFF(aweme))) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJIILJJIL(String str) {
        int i;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            UIUtils.displayToast(this.a, R.string.__res_0x7f1144df);
            return true;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        if (TextUtils.isEmpty(str.subSequence(i2, length + 1).toString())) {
            UIUtils.displayToast(this.a, R.string.__res_0x7f1144e0);
            return true;
        }
        if (str.length() <= Constants.LIZIZ) {
            return false;
        }
        UIUtils.displayToast(this.a, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11442a));
        return true;
    }

    public final void LJIJI(String str) {
        InterfaceC1732010v40 interfaceC1732010v40;
        Aweme awemeLJ;
        IMUser iMUserLIZJ;
        String nickname;
        User author;
        if (!LJIILJJIL(str)) {
            String str2 = this.g;
            PlatformAbility.LIZIZ.getDetailFeed().LJIIIZ();
            if (Intrinsics.areEqual(str2, "unread_video") && (interfaceC1732010v40 = this.e) != null && (awemeLJ = interfaceC1732010v40.LJ()) != null && (iMUserLIZJ = C1733320v67.LIZJ(awemeLJ)) != null && C1733320v67.LIZIZ(iMUserLIZJ, awemeLJ, str, null)) {
                Context context = this.a;
                Context contextLIZJ = C1740710vI2.LIZJ();
                Object[] objArr = new Object[1];
                Aweme awemeLJIIIIZZ = LJIIIIZZ();
                if (awemeLJIIIIZZ == null || (author = awemeLJIIIIZZ.getAuthor()) == null || (nickname = author.getNickname()) == null) {
                    nickname = "";
                }
                objArr[0] = nickname;
                UIUtils.displayToast(context, contextLIZJ.getString(R.string.__res_0x7f11489b, objArr));
                Iterator<InterfaceC1728630uyY> it = this.j.iterator();
                while (it.hasNext()) {
                    it.next().resetEditText();
                }
            }
        }
    }

    public final void LJJIII(boolean z) {
        Aweme awemeLJIIIIZZ;
        SessionInfo sessionInfo;
        UrlModel avatarThumb;
        String str;
        SessionInfo sessionInfo2;
        boolean z2;
        Editable text;
        Aweme awemeLJ;
        int to;
        Aweme forwardItem;
        Aweme awemeLJIIIIZZ2 = LJIIIIZZ();
        int from = 0;
        if ((awemeLJIIIIZZ2 != null && !awemeLJIIIIZZ2.isCanPlay()) || ((awemeLJIIIIZZ = LJIIIIZZ()) != null && (forwardItem = awemeLJIIIIZZ.getForwardItem()) != null && !forwardItem.isCanPlay())) {
            UIUtils.displayToast(this.a, R.string.__res_0x7f11b77c);
            return;
        }
        SessionInfo sessionInfo3 = this.f10442m;
        if ((sessionInfo3 != null && sessionInfo3.isGroupChat()) || ((sessionInfo = this.f10442m) != null && sessionInfo.isThreadChat())) {
            avatarThumb = C1754270vdu.LIZLLL().LJJII(this.p);
        } else {
            IMUser iMUser = this.r;
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
        }
        if (LJIILL()) {
            str = "im_item_play_page";
        } else {
            str = "chat_video_detail";
        }
        C1733490v6O c1733490v6O = ReplyKeyboardDialogFragment.Companion;
        String str2 = this.q;
        SessionInfo sessionInfo4 = this.f10442m;
        if ((sessionInfo4 != null && sessionInfo4.isGroupChat()) || ((sessionInfo2 = this.f10442m) != null && sessionInfo2.isThreadChat())) {
            z2 = true;
        } else {
            z2 = false;
        }
        DmtEditText dmtEditText = this.b;
        if (dmtEditText != null) {
            text = dmtEditText.getText();
        } else {
            text = null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        C1717130ug0[] c1717130ug0Arr = (C1717130ug0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1717130ug0.class);
        if (c1717130ug0Arr != null) {
            int length = c1717130ug0Arr.length;
            int i = 0;
            while (i < length) {
                C1717130ug0 c1717130ug0 = c1717130ug0Arr[i];
                Context context = this.a;
                c1717130ug0.getClass();
                Object objLJFF = C1717130ug0.LJFF(context);
                Range rangeLIZJ = c1717130ug0.LIZJ();
                if (rangeLIZJ != null) {
                    from = rangeLIZJ.getFrom();
                }
                Range rangeLIZJ2 = c1717130ug0.LIZJ();
                if (rangeLIZJ2 != null) {
                    to = rangeLIZJ2.getTo();
                } else {
                    to = 0;
                }
                spannableStringBuilder.setSpan(objLJFF, from, to, 33);
                i++;
                from = 0;
            }
        }
        Boolean bool = Boolean.FALSE;
        c1733490v6O.getClass();
        ReplyKeyboardDialogFragment replyKeyboardDialogFragmentLIZ = C1733490v6O.LIZ(str2, 100, true, z, avatarThumb, z2, spannableStringBuilder, str, bool);
        InterfaceC1732010v40 interfaceC1732010v40 = this.e;
        if (interfaceC1732010v40 != null) {
            awemeLJ = interfaceC1732010v40.LJ();
        } else {
            awemeLJ = null;
        }
        replyKeyboardDialogFragmentLIZ.setAweme(awemeLJ);
        replyKeyboardDialogFragmentLIZ.setReplyInputManager(this);
        try {
            Context context2 = this.a;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            replyKeyboardDialogFragmentLIZ.show(((FragmentActivity) context2).getSupportFragmentManager(), "reply");
            IMLog.i("ReplyInputManager", "show keyboardFragment");
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.man.rep22", "comskey", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIIZILJ(String actionType, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        SessionInfo sessionInfo = this.f10442m;
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            str2 = "private_chat";
        } else {
            str2 = "group_chat";
        }
        String str3 = C1848800y6N.LIZ;
        C1848800y6N.LLFII(str2, actionType, str);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0v3w] */
    public ReplyInputManager(Context mContext, InterfaceC1732010v40 service) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(service, "service");
        this.a = mContext;
        this.j = new ArrayList<>();
        this.k = new CopyOnWriteArrayList();
        this.l = new HashSet();
        this.q = "";
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34(service, this, 5));
        this.f10443t = new InterfaceC1732040v43() { // from class: X.0v3w
            @Override // X.InterfaceC1732040v43
            public final void LIZ() {
                Iterator<InterfaceC1728630uyY> it = this.LIZ.j.iterator();
                while (it.hasNext()) {
                    it.next().resetEditText();
                }
            }
        };
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ComponentActivity componentActivity = (ComponentActivity) mContext;
        if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LqG
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    ReplyInputManager replyInputManager = this.a;
                    replyInputManager.getClass();
                    C1056660dUj.LIZJ(BusinessType.FEED_VIDEO, replyInputManager);
                }
            });
        }
        C1056660dUj.LIZIZ(BusinessType.FEED_VIDEO, this);
        this.e = service;
    }

    @Override // X.InterfaceC1056670dUk
    public final void LLJJJJJIL(BusinessType businessType, String s) {
        List<C892203Tx> list;
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(s, "s");
        if (LJI() != null && !TextUtils.isEmpty(s)) {
            try {
                list = (List) new Gson().fromJson(s, new TypeToken<List<? extends C892203Tx>>() { // from class: X.0v41
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.man.rep22", "chrec15aw", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                list = null;
            }
            if (!CollectionUtils.isEmpty(list)) {
                Intrinsics.checkNotNull(list);
                for (C892203Tx c892203Tx : list) {
                    if (c892203Tx != null && !TextUtils.isEmpty(c892203Tx.LIZ())) {
                        ((HashSet) this.l).add(c892203Tx.LIZ());
                    }
                }
            }
            if (!TextUtils.isEmpty(LJI())) {
                if (((HashSet) this.l).contains(LJI())) {
                    LJI();
                    InterfaceC1732010v40 interfaceC1732010v40 = this.e;
                    if (interfaceC1732010v40 != null) {
                        interfaceC1732010v40.LIZLLL();
                    }
                }
            }
        }
    }

    public final void LJIJJ(String emojiText, boolean z, List list) {
        Integer numValueOf;
        String uid;
        FeedParam feedParamLIZIZ;
        InterfaceC1732010v40 interfaceC1732010v40;
        Aweme awemeLJ;
        C556930Lm4 c556930Lm4;
        ArrayList<RichTextInfo> arrayListLIZ;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reply mentionSpans ");
        String conversationId = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i("ReplyInputManager", StringBuilderCache.release(sb));
        if (LJIILIIL().LIZIZ()) {
            IMLog.i("ReplyInputManager", "sendSharedAlbumMessage ");
            final C1731980v3x c1731980v3xLJIILIIL = LJIILIIL();
            c1731980v3xLJIILIIL.getClass();
            InterfaceC1732010v40 interfaceC1732010v402 = c1731980v3xLJIILIIL.LIZ;
            if (((interfaceC1732010v402 != null && (awemeLJ = interfaceC1732010v402.LIZJ()) != null) || ((interfaceC1732010v40 = c1731980v3xLJIILIIL.LIZ) != null && (awemeLJ = interfaceC1732010v40.LJ()) != null)) && (c556930Lm4 = (C556930Lm4) awemeLJ.getOtherParam("KEY_SHARED_ALBUM_MEDIA")) != null) {
                if (c556930Lm4.LJIIJ()) {
                    C1745020vOz.LJII(ApplicationUtil.INSTANCE.getApplication(), R.string.__res_0x7f1112e0, 0, 12);
                    return;
                }
                String strValueOf = String.valueOf(c556930Lm4.LIZIZ());
                if (list != null) {
                    arrayListLIZ = C1717520ugd.LIZ(strValueOf, list);
                } else {
                    arrayListLIZ = null;
                }
                RefContent refContent = new RefContent();
                if (c556930Lm4.LJIIJJI()) {
                    i = 8308;
                } else {
                    i = 8309;
                }
                refContent.setType(i);
                refContent.setText(emojiText);
                refContent.setRichTextInfos(arrayListLIZ);
                if (c556930Lm4.LJIIJJI()) {
                    i2 = 20;
                } else {
                    i2 = 21;
                }
                refContent.setSceneType(i2);
                refContent.setUser(String.valueOf(c556930Lm4.LIZLLL()));
                refContent.setRefUid(String.valueOf(c556930Lm4.LIZLLL()));
                refContent.setMediaId(c556930Lm4.LJ());
                refContent.setBelongingAlbumId(c556930Lm4.LIZ());
                C1724620us5 c1724620us5 = new C1724620us5();
                Map<String, String> linkedHashMap = c1724620us5.LJJII;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                linkedHashMap.put("enter_method", "photo_album_reply");
                c1724620us5.LJJII = linkedHashMap;
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = strValueOf;
                c1743650vMmLIZIZ.LJIIJ(refContent);
                c1743650vMmLIZIZ.LJI(c1724620us5);
                c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0v3v
                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation, List list2) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation, List list2, Map map) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation, Message msg) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C1745020vOz.LJIIIIZZ(ApplicationUtil.INSTANCE.getApplication(), C817760Vvn.LJFF(R.string.__res_0x7f1112e1), 0, 12);
                        c1731980v3xLJIILIIL.LIZIZ.LIZ();
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Intrinsics.checkNotNullParameter(error, "error");
                        IMModuleTag iMModuleTag = IMModuleTag.SHARED_ALBUM;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Message Send Fail ");
                        sb2.append(error);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                    }
                });
                return;
            }
            return;
        }
        InterfaceC1732010v40 interfaceC1732010v403 = this.e;
        if (interfaceC1732010v403 != null && (feedParamLIZIZ = interfaceC1732010v403.LIZIZ()) != null) {
            feedParamLIZIZ.getFrom();
        }
        Message messageLJIIL = LJIIL();
        if (messageLJIIL == null) {
            LJIJI(emojiText);
            return;
        }
        if (list == null) {
            String string = new SpannableString("").toString();
            IMUser iMUser = this.f;
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            List<C1717130ug0> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1717130ug0(string, uid, 0));
            SessionInfo sessionInfo = this.f10442m;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            }
            LJIL(emojiText, listListOf, messageLJIIL, false, false, z, emojiText, null, conversationId);
            return;
        }
        SessionInfo sessionInfo2 = this.f10442m;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        }
        LJIL(emojiText, list, messageLJIIL, false, false, z, emojiText, null, conversationId);
    }

    public final void LJIJ(boolean z, String str, C1728650uya c1728650uya, List<C1717130ug0> list) {
        String str2;
        String str3;
        String conversationId;
        String str4;
        ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
        if (z) {
            str2 = "quick_reply";
        } else {
            str2 = "input_field";
        }
        LinkedHashMap<String, Integer> linkedHashMapLJ = EmojiServiceProxy.get().LJ(str);
        boolean zLIZIZ = C1717510ugc.LIZIZ(this.a, str, list);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Message messageLJIIL = LJIIL();
        if (messageLJIIL != null && messageLJIIL.isSelf()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("is_sender", str3);
        if (c1728650uya != null) {
            linkedHashMap.put("rank", String.valueOf(c1728650uya.LIZIZ));
        }
        String str5 = C1848800y6N.LIZ;
        SessionInfo sessionInfo = this.f10442m;
        String str6 = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        String emojiResourceMd5 = smartAdapter.getEmojiResourceMd5();
        SessionInfo sessionInfo2 = this.f10442m;
        if (sessionInfo2 != null) {
            if (sessionInfo2.isGroupChat()) {
                str4 = "group";
            } else if (sessionInfo2.isSingleChat()) {
                str4 = "private";
            } else {
                str4 = "";
            }
        } else {
            str4 = null;
        }
        if (c1728650uya != null) {
            str6 = c1728650uya.LIZ;
        }
        C1848800y6N.LLIIZ(conversationId, emojiResourceMd5, linkedHashMapLJ, zLIZIZ, "chat_video_detail", str2, str4, str6, linkedHashMap);
    }

    public final void LJIJJLI(String emojiText, boolean z, boolean z2, boolean z3, C1728650uya c1728650uya) {
        String uid;
        SessionInfo sessionInfo;
        String uid2;
        String uid3;
        SessionInfo sessionInfo2;
        FeedParam feedParamLIZIZ;
        Aweme awemeLJ;
        final Conversation conversation;
        List mutableList;
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        String conversationId = null;
        if (C559640LqR.LIZIZ(LJIIIIZZ())) {
            if (!LIZLLL(LJIIIIZZ())) {
                UIUtils.displayToast(this.a, R.string.__res_0x7f114ccb);
                return;
            }
            InterfaceC1732010v40 interfaceC1732010v40 = this.e;
            if (interfaceC1732010v40 == null || (awemeLJ = interfaceC1732010v40.LJ()) == null) {
                return;
            }
            if (awemeLJ.isForwardAweme()) {
                awemeLJ = awemeLJ.getForwardItem();
            }
            if (awemeLJ == null || (conversation = this.p) == null) {
                return;
            }
            SharePackage aweme = PlatformAbility.LIZIZ.getShare().parseAweme(C1740710vI2.LIZJ(), awemeLJ, 0, "chat", "im_feed_bottom_share_bar");
            IMUser iMUser = this.r;
            if (conversation.isSingleChat() && iMUser != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(iMUser));
            } else {
                IMConversation iMConversation = new IMConversation();
                iMConversation.setConversationId(conversation.getConversationId());
                iMConversation.setConversationType(conversation.getConversationType());
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(iMConversation));
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1754270vdu.LJFF().LJJII(aweme, string, mutableList);
            aweme.getExtras().putBoolean("hideBottomTips", true);
            new C1854550yFe();
            C1854550yFe.LLILZ(aweme, (IMContact) mutableList.get(0), false, false, "");
            LJIJ(z, emojiText, c1728650uya, null);
            C1754270vdu.LJFF().LJJJJJL(mutableList, emojiText, aweme, null, string, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager$shareToCurrentSession$1$1
                /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onShareComplete(com.ss.android.ugc.aweme.sharer.ui.SharePackage r6, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r7) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "contractList"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        com.bytedance.im.core.model.Conversation r0 = r1
                        boolean r0 = r0.isGroupChat()
                        if (r0 == 0) goto L35
                        com.bytedance.im.core.model.Conversation r0 = r1
                        com.bytedance.im.core.model.ConversationCoreInfo r0 = r0.getCoreInfo()
                        if (r0 == 0) goto L1b
                        java.lang.String r4 = r0.getName()
                        if (r4 != 0) goto L1d
                    L1b:
                        java.lang.String r4 = ""
                    L1d:
                        com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager r0 = r2
                        java.util.ArrayList<X.0uyY> r0 = r0.j
                        java.util.Iterator r1 = r0.iterator()
                    L25:
                        boolean r0 = r1.hasNext()
                        if (r0 == 0) goto L71
                        java.lang.Object r0 = r1.next()
                        X.0uyY r0 = (X.InterfaceC1728630uyY) r0
                        r0.resetEditText()
                        goto L25
                    L35:
                        com.bytedance.im.core.model.Conversation r0 = r1
                        boolean r0 = r0.isThreadChat()
                        if (r0 == 0) goto L5e
                        X.14qf r2 = X.C1723450uqC.LIZ()
                        com.bytedance.im.core.model.Conversation r0 = r1
                        long r0 = r0.getRootConversationShortId()
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        com.bytedance.im.core.model.Conversation r0 = r2.LJI(r0)
                        if (r0 == 0) goto L1b
                        com.bytedance.im.core.model.ConversationCoreInfo r0 = r0.getCoreInfo()
                        if (r0 == 0) goto L1b
                        java.lang.String r4 = r0.getName()
                        if (r4 != 0) goto L1d
                        goto L1b
                    L5e:
                        com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager r0 = r2
                        com.ss.android.ugc.aweme.im.service.model.IMUser r1 = r0.r
                        com.bytedance.im.core.model.Conversation r0 = r0.p
                        if (r0 == 0) goto L6f
                        java.lang.String r0 = r0.getConversationId()
                    L6a:
                        java.lang.String r4 = X.C1729700v0H.LJFF(r1, r0)
                        goto L1d
                    L6f:
                        r0 = 0
                        goto L6a
                    L71:
                        com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager r0 = r2
                        android.content.Context r3 = r0.a
                        android.content.Context r2 = X.C1740710vI2.LIZJ()
                        r0 = 1
                        java.lang.Object[] r1 = new java.lang.Object[r0]
                        r0 = 0
                        r1[r0] = r4
                        r0 = 2131839627(0x7f114a8b, float:1.931251E38)
                        java.lang.String r0 = r2.getString(r0, r1)
                        com.bytedance.common.utility.UIUtils.displayToast(r3, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager$shareToCurrentSession$1$1.onShareComplete(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.util.List):void");
                }
            }, null);
            return;
        }
        InterfaceC1732010v40 interfaceC1732010v402 = this.e;
        if (interfaceC1732010v402 != null && (feedParamLIZIZ = interfaceC1732010v402.LIZIZ()) != null) {
            feedParamLIZIZ.getFrom();
        }
        Message messageLJIIL = LJIIL();
        if (messageLJIIL == null) {
            LJIJI(emojiText);
            return;
        }
        String strLJII = LJII(messageLJIIL);
        IMUser iMUser2 = this.f;
        if (iMUser2 != null) {
            uid = iMUser2.getUid();
        } else {
            uid = null;
        }
        String strLIZ = C0FQE.LIZ();
        if (strLIZ == null) {
            strLIZ = null;
        }
        if ((!Intrinsics.areEqual(uid, strLIZ) && (sessionInfo2 = this.f10442m) != null && sessionInfo2.isGroupChat()) || (((sessionInfo = this.f10442m) != null && sessionInfo.isThreadChat()) || PetAIMsgAtUtil.LJI(messageLJIIL, z2))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@");
            sb.append(strLJII);
            sb.append(' ');
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("@");
            sb2.append(strLJII);
            sb2.append(' ');
            IMLog.i("ReplyInputManager", StringBuilderCache.release(sb2));
            String string2 = spannableString.toString();
            IMUser iMUser3 = this.f;
            if (iMUser3 != null) {
                uid3 = iMUser3.getUid();
            } else {
                uid3 = null;
            }
            C1717130ug0 c1717130ug0 = new C1717130ug0(string2, uid3, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1717130ug0, 0, spannableString.length(), 33);
            c1717130ug0.LJII(new Range(spannableString.getSpanStart(c1717130ug0), spannableString.getSpanEnd(c1717130ug0)));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((Object) spannableString);
            sb3.append(emojiText);
            String strRelease = StringBuilderCache.release(sb3);
            List<C1717130ug0> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1717130ug0);
            SessionInfo sessionInfo3 = this.f10442m;
            if (sessionInfo3 != null) {
                conversationId = sessionInfo3.getConversationId();
            }
            LJIL(strRelease, listListOf, messageLJIIL, z, z2, z3, emojiText, c1728650uya, conversationId);
            return;
        }
        String string3 = new SpannableString("").toString();
        IMUser iMUser4 = this.f;
        if (iMUser4 != null) {
            uid2 = iMUser4.getUid();
        } else {
            uid2 = null;
        }
        List<C1717130ug0> listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new C1717130ug0(string3, uid2, 0));
        SessionInfo sessionInfo4 = this.f10442m;
        if (sessionInfo4 != null) {
            conversationId = sessionInfo4.getConversationId();
        }
        LJIL(emojiText, listListOf2, messageLJIIL, z, z2, z3, emojiText, c1728650uya, conversationId);
    }

    public final void LJIL(final String text, final List<C1717130ug0> editText, final Message message, final boolean z, final boolean z2, final boolean z3, final String originText, final C1728650uya c1728650uya, final String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(originText, "originText");
        if (MsgExtKt.LIZIZ(message) || LJIILJJIL(text)) {
            return;
        }
        if (Intrinsics.areEqual(message.getLocalExt().get("check_quote_pfp_message"), ProfileManager.VERSION)) {
            IMLog.i("ReplyInputManager", "KEY_CHECK_QUOTE_PFP_MESSAGE == 1 ");
            C1745320vPT.LIZ().LJFF(message.getMsgId(), C1723450uqC.LIZ().LJII(message.getConversationId()), new IRequestListener<Message>() { // from class: X.0uyZ
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    this.a.LJJI(text, editText, message, z, z2, z3, originText, c1728650uya, str);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    Message message3 = message2;
                    ReplyInputManager replyInputManager = this.a;
                    String str2 = text;
                    List<C1717130ug0> list = editText;
                    if (message3 == null) {
                        message3 = message;
                    }
                    replyInputManager.LJJI(str2, list, message3, z, z2, z3, originText, c1728650uya, str);
                }
            });
            return;
        }
        LJJI(text, editText, message, z, z2, z3, originText, c1728650uya, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(java.lang.String r18, java.util.List<X.C1717130ug0> r19, com.bytedance.im.core.model.Message r20, boolean r21, boolean r22, boolean r23, java.lang.String r24, X.C1728650uya r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager.LJJI(java.lang.String, java.util.List, com.bytedance.im.core.model.Message, boolean, boolean, boolean, java.lang.String, X.0uya, java.lang.String):void");
    }
}
