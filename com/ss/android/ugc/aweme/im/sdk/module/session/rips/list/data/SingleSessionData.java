package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data;

import X.AbstractC1860600yPP;
import X.C0FF8;
import X.C0FQE;
import X.C0FSQ;
import X.C1750480vXn;
import X.C1754030vdW;
import X.C1754050vdY;
import X.C1754280vdv;
import X.C1754620veT;
import X.C1758880vlL;
import X.C1859540yNh;
import X.C1859820yO9;
import X.C1860610yPQ;
import X.C1860620yPR;
import X.C1862060yRl;
import X.C20553215Nv;
import X.C331301Ae;
import X.C563670Lww;
import X.C960110az0;
import X.InterfaceC1860920yPv;
import X.InterfaceC1860930yPw;
import X.InterfaceC1861290yQW;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMCellBirthdayEmoji;
import com.ss.android.ugc.aweme.im.abtest.ABRecHelloNumStableShow;
import com.ss.android.ugc.aweme.im.abtest.ImChatTabGreetPriorityExp;
import com.ss.android.ugc.aweme.im.abtest.ImSessionGreetConfigSettings;
import com.ss.android.ugc.aweme.im.abtest.ImSingleSessionAvatarSizeOptExp;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShootReplyKConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint.HintGeneratorChain;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.experiment.ABMessageTabUnreadOptExpr2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SingleSessionData extends AbstractC1860600yPP {
    public final C1754030vdW LJIIIZ;
    public final HintGeneratorChain LJIIJ;
    public final int LJIIJJI;
    public final SessionListUserActiveViewModel LJIIL;
    public final User LJIILIIL;
    public int LJIILJJIL;
    public Integer LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public Integer LJIJI;
    public final long LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public String LJJ;
    public FastMediaState LJJI;
    public IMUser LJJIFFI;
    public String LJJII;
    public final UnreadState LJJIII;
    public final boolean LJJIIJ;
    public final Function1<IMUser, Unit> LJJIIJZLJL;

    @Override // X.AbstractC1860600yPP
    public final FastMediaState LJI() {
        return this.LJJI;
    }

    @Override // X.AbstractC1860600yPP
    public final UnreadState LJIIJ() {
        return this.LJJIII;
    }

    @Override // X.AbstractC1860600yPP
    public final String LJIIIZ() {
        String str = this.LJJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC1860600yPP
    public final String LJII() {
        IMUser iMUser = this.LJJIFFI;
        if (iMUser != null) {
            return iMUser.getRoleTag();
        }
        return null;
    }

    @Override // X.AbstractC1860600yPP
    public final C1859540yNh LIZ() {
        FastMediaState fastMediaState;
        C1862060yRl c1862060yRlLIZ = this.LJIIJ.LIZ(new InterfaceC1861290yQW() { // from class: X.0yPT
            public final String LIZ;
            public final IMUser LIZIZ;
            public final Conversation LIZJ;
            public final Context LIZLLL;

            @Override // X.InterfaceC1862950yTC
            public final Context getContext() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1862950yTC
            public final Conversation getConversation() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1862950yTC
            public final String getName() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1861290yQW
            public final IMUser getUser() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1862950yTC
            public final C1758880vlL getExt() {
                return this.LJ.LIZIZ;
            }

            @Override // X.InterfaceC1862950yTC
            public final SessionListUserActiveViewModel LIZ() {
                InterfaceC1860920yPv interfaceC1860920yPv;
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference != null && (interfaceC1860920yPv = weakReference.get()) != null) {
                    return interfaceC1860920yPv.LIZJ();
                }
                return null;
            }

            @Override // X.InterfaceC1862950yTC
            public final void refresh() {
                InterfaceC1860920yPv interfaceC1860920yPv;
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference != null && (interfaceC1860920yPv = weakReference.get()) != null) {
                    interfaceC1860920yPv.LIZ();
                }
            }

            {
                String str = this.LJ.LJJ;
                this.LIZ = str == null ? "" : str;
                this.LIZIZ = this.LJ.LJJIFFI;
                this.LIZJ = this.LJ.LIZ;
                this.LIZLLL = C1740710vI2.LIZJ();
            }

            @Override // X.InterfaceC1862950yTC
            public final void LIZLLL(String id) {
                InterfaceC1860920yPv interfaceC1860920yPv;
                Intrinsics.checkNotNullParameter(id, "id");
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference == null || weakReference.get() == null) {
                    IMLog.LIZJ("SingleSessionDatadataContext get is null");
                }
                WeakReference<InterfaceC1860920yPv> weakReference2 = this.LJ.LJFF;
                if (weakReference2 != null && (interfaceC1860920yPv = weakReference2.get()) != null) {
                    interfaceC1860920yPv.LIZLLL(id);
                }
            }

            @Override // X.InterfaceC1862950yTC
            public final void LIZJ(String id, Function1<? super Boolean, Unit> callback) {
                InterfaceC1860920yPv interfaceC1860920yPv;
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(callback, "callback");
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference == null || weakReference.get() == null) {
                    IMLog.LIZJ("SingleSessionDatadataContext get is null");
                }
                WeakReference<InterfaceC1860920yPv> weakReference2 = this.LJ.LJFF;
                if (weakReference2 != null && (interfaceC1860920yPv = weakReference2.get()) != null) {
                    interfaceC1860920yPv.LIZIZ(id, callback);
                }
            }
        });
        if (c1862060yRlLIZ.LIZLLL) {
            FastMediaState.Type typeLJIILIIL = LJIILIIL();
            if (typeLJIILIIL == null) {
                fastMediaState = null;
            } else {
                fastMediaState = new FastMediaState(typeLJIILIIL, new ALambdaS509S0200000_36(this, typeLJIILIIL, 48), this.LJJII, null, true);
            }
            this.LJJI = fastMediaState;
        }
        return c1862060yRlLIZ.LIZ();
    }

    @Override // X.AbstractC1860600yPP
    public final AppImageUri LIZLLL() {
        UrlModel avatarThumb = null;
        if (((Boolean) ImSingleSessionAvatarSizeOptExp.LIZ.getValue()).booleanValue()) {
            IMUser iMUser = this.LJJIFFI;
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarSmall();
            }
        } else {
            IMUser iMUser2 = this.LJJIFFI;
            if (iMUser2 != null) {
                avatarThumb = iMUser2.getAvatarThumb();
            }
        }
        AppImageUri appImageUriLJ = AppImageUri.LJ(avatarThumb);
        Intrinsics.checkNotNullExpressionValue(appImageUriLJ, "parse(...)");
        return appImageUriLJ;
    }

    public final boolean LJIILJJIL() {
        String strLJ;
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ("birthday_wish", SecUidOfIMUserManager.LIZJ(this.LIZ.getConversationId(), "SingleSessionData-useBirthdaySayHelloAction"));
        if (entryLightInteractionConfLJIIIIZZ != null) {
            strLJ = entryLightInteractionConfLJIIIIZZ.LJ();
        } else {
            strLJ = null;
        }
        Set<Long> set = C1750480vXn.LIZ;
        if (C1750480vXn.LIZ(this.LIZ, entryLightInteractionConfLJIIIIZZ, strLJ)) {
            this.LJJII = strLJ;
            C1754050vdY.LJ().LJLJL(this.LIZ.getConversationId(), System.currentTimeMillis(), FastMediaState.Type.BIRTHDAY_SAY_HELLO_INTERACTION);
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        String strLIZJ = C20553215Nv.LIZIZ.LJIIJJI().LIZJ(this.LIZ, this.LJIIJJI);
        if (strLIZJ == null) {
            return false;
        }
        this.LJJII = strLIZJ;
        C1754050vdY.LJ().LJLJL(this.LIZ.getConversationId(), System.currentTimeMillis(), FastMediaState.Type.ContinueChatLight);
        return true;
    }

    public final boolean LJIILLIIL() {
        String strLJ;
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ("im_recommend_chat", SecUidOfIMUserManager.LIZJ(this.LIZ.getConversationId(), "SingleSessionData-useFollowSayHelloAction"));
        if (entryLightInteractionConfLJIIIIZZ != null) {
            strLJ = entryLightInteractionConfLJIIIIZZ.LJ();
        } else {
            strLJ = null;
        }
        int i = C1754280vdv.LIZ;
        if (C1754280vdv.LIZLLL(this.LIZ, entryLightInteractionConfLJIIIIZZ, strLJ)) {
            this.LJJII = strLJ;
            C1754050vdY.LJ().LJLJL(this.LIZ.getConversationId(), System.currentTimeMillis(), FastMediaState.Type.FOLLOW_SAY_HELLO_INTERACTION);
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1860600yPP
    public final String LJIIIIZZ() {
        String str;
        if (EnterpriseModeManager.LIZJ()) {
            Conversation conversation = this.LIZ;
            Intrinsics.checkNotNullParameter(conversation, "<this>");
            String strLIZ = C563670Lww.LIZ(conversation);
            switch (strLIZ.hashCode()) {
                case -1904674682:
                    str = "6-无效消息";
                    break;
                case 2318615:
                    str = "6-其他";
                    break;
                case 75290214:
                    if (!strLIZ.equals("6-已留资")) {
                        return null;
                    }
                    return "已留资";
                case 90096547:
                    if (!strLIZ.equals("6-高意向")) {
                        return null;
                    }
                    return "待跟进";
                default:
                    return null;
            }
            strLIZ.equals(str);
            return null;
        }
        return null;
    }

    public final boolean LJIIZILJ() {
        String str;
        String strLJ;
        if (ImChatTabGreetPriorityExp.LIZIZ()) {
            str = "online_hello";
        } else {
            str = "im_recommend_chat";
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ(str, SecUidOfIMUserManager.LIZJ(this.LIZ.getConversationId(), "SingleSessionData-useOnlineSayHelloAction"));
        if (entryLightInteractionConfLJIIIIZZ != null) {
            strLJ = entryLightInteractionConfLJIIIIZZ.LJ();
        } else {
            strLJ = null;
        }
        C1860610yPQ c1860610yPQ = C1860610yPQ.LIZ;
        Conversation conversation = this.LIZ;
        SessionListUserActiveViewModel sessionListUserActiveViewModel = this.LJIIL;
        c1860610yPQ.getClass();
        if (C1860610yPQ.LIZ(conversation, entryLightInteractionConfLJIIIIZZ, strLJ, sessionListUserActiveViewModel)) {
            this.LJJII = strLJ;
            C1754050vdY.LJ().LJLJL(this.LIZ.getConversationId(), System.currentTimeMillis(), FastMediaState.Type.OnlineSayHelloLight);
            return true;
        }
        return false;
    }

    public final boolean LJIJI() {
        IMUser iMUser;
        String secUid;
        if ((C331301Ae.LIZ & 1) != 0 || (iMUser = this.LJJIFFI) == null || iMUser.getFollowStatus() != 2) {
            return false;
        }
        IMUser iMUser2 = this.LJJIFFI;
        if (iMUser2 != null && iMUser2.getCommerceUserLevel() > 0) {
            return false;
        }
        User userLIZIZ = C0FQE.LIZIZ();
        if ((userLIZIZ != null && userLIZIZ.getCommerceUserLevel() > 0) || ConversationExtKt.LLD(this.LIZ)) {
            return false;
        }
        Lazy lazy = TopKFriendsManager.LIZ;
        IMUser iMUser3 = this.LJJIFFI;
        if (iMUser3 == null || (secUid = iMUser3.getSecUid()) == null) {
            secUid = this.LJIL;
        }
        ImShootReplyKConfigSettings.LIZ.getClass();
        if (!TopKFriendsManager.LJI(ImShootReplyKConfigSettings.LIZ(), secUid)) {
            return false;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAvTools().LJIIZILJ()) {
            return false;
        }
        return platformAbility.getAvTools().LJIIZILJ();
    }

    public final FastMediaState.Type LJIILIIL() {
        boolean z;
        User user = this.LJIILIIL;
        if (user != null && user.getCommerceUserLevel() > 0) {
            z = true;
        } else {
            z = false;
        }
        IMUser iMUser = this.LJJIFFI;
        if (iMUser != null && !z) {
            if (iMUser.getCommerceUserLevel() > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z || ConversationExtKt.LLJJJIL(this.LJJIFFI)) {
            return null;
        }
        InterfaceC1860930yPw interfaceC1860930yPwLJIIJJI = C20553215Nv.LIZIZ.LJIIJJI();
        String conversationId = this.LIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        interfaceC1860930yPwLJIIJJI.LJFF(conversationId);
        if (ImChatTabGreetPriorityExp.LIZJ()) {
            if (ABIMCellBirthdayEmoji.LIZ() && LJIILJJIL()) {
                return FastMediaState.Type.BIRTHDAY_SAY_HELLO_INTERACTION;
            }
            if (LJIILL()) {
                return FastMediaState.Type.ContinueChatLight;
            }
            if (LJIILLIIL()) {
                return FastMediaState.Type.FOLLOW_SAY_HELLO_INTERACTION;
            }
            if (LJIIZILJ()) {
                return FastMediaState.Type.OnlineSayHelloLight;
            }
            if (!LJIJ()) {
                return null;
            }
            return FastMediaState.Type.SCENE_SAY_HELLO_INTERACTION;
        }
        if (ABIMCellBirthdayEmoji.LIZ() && LJIILJJIL()) {
            return FastMediaState.Type.BIRTHDAY_SAY_HELLO_INTERACTION;
        }
        if (LJIILL()) {
            return FastMediaState.Type.ContinueChatLight;
        }
        if (LJIILLIIL()) {
            return FastMediaState.Type.FOLLOW_SAY_HELLO_INTERACTION;
        }
        if (LJIJ()) {
            return FastMediaState.Type.SCENE_SAY_HELLO_INTERACTION;
        }
        if (LJIIZILJ()) {
            return FastMediaState.Type.OnlineSayHelloLight;
        }
        if ((C331301Ae.LIZ & 1) == 0 && !C0FSQ.LIZ(this.LJJIFFI)) {
            Lazy lazy = ImStoryChangeForCameraIconExperiment.LIZ;
            if (ImStoryChangeForCameraIconExperiment.LIZ(this.LIZ.getConversationId()) && LJIJI()) {
                return FastMediaState.Type.ExchangePicture;
            }
        }
        if (!LJIJI()) {
            return null;
        }
        return FastMediaState.Type.Shoot;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData.LJIIL():void");
    }

    public final boolean LJIJ() {
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        if (!ImSceneSayHelloHelper.LJI(this.LIZ)) {
            ImSceneSayHelloHelper.LJ(this.LIZ.getConversationId());
            return false;
        }
        if (((Boolean) ABRecHelloNumStableShow.LIZ.getValue()).booleanValue()) {
            long lastMessageCreateTime = this.LIZ.getLastMessageCreateTime();
            if (lastMessageCreateTime != 0 && Math.abs(TimeUtils.getServerTimeMillis() - lastMessageCreateTime) < ((C960110az0) ImSessionGreetConfigSettings.LIZIZ.getValue()).LIZIZ() * 60 * 1000) {
                ImSceneSayHelloHelper.LJ(this.LIZ.getConversationId());
                return false;
            }
        }
        String strLJ = ImSceneSayHelloHelper.LIZ(this.LIZ).LJ();
        if (strLJ == null || strLJ.length() == 0) {
            return false;
        }
        if (ImChatTabGreetPriorityExp.LIZJ()) {
            long jLIZ = ((C960110az0) ImSessionGreetConfigSettings.LIZIZ.getValue()).LIZ() * 60 * 1000;
            if (System.currentTimeMillis() - C1754050vdY.LJ().LJJIJLIJ(this.LIZ.getConversationId()) <= jLIZ) {
                IMLog.i("Scene Say Hello in interval");
                ImSceneSayHelloHelper.LJ(this.LIZ.getConversationId());
                return false;
            }
            Set<Long> set = C1860620yPR.LIZ;
            if (System.currentTimeMillis() - C1860620yPR.LIZ(this.LIZ.getConversationId(), FastMediaState.Type.SCENE_SAY_HELLO_INTERACTION) <= jLIZ) {
                ImSceneSayHelloHelper.LJ(this.LIZ.getConversationId());
                IMLog.i("Scene Say Hello in light show interval");
                return false;
            }
        }
        this.LJJII = strLJ;
        C1754050vdY.LJ().LJLJL(this.LIZ.getConversationId(), System.currentTimeMillis(), FastMediaState.Type.SCENE_SAY_HELLO_INTERACTION);
        String conversationId = this.LIZ.getConversationId();
        if (ImChatTabGreetPriorityExp.LIZJ() && conversationId != null && conversationId.length() != 0) {
            ((ConcurrentHashMap) ImSceneSayHelloHelper.LIZJ).put(conversationId, Boolean.TRUE);
        }
        return true;
    }

    @Override // X.AbstractC1860600yPP
    public final AbstractC1860600yPP LJIIJJI(int i) {
        SessionListUserActiveViewModel sessionListUserActiveViewModelLIZJ;
        InterfaceC1860920yPv interfaceC1860920yPv;
        Conversation conversation = this.LIZ;
        C1754030vdW c1754030vdW = this.LJIIIZ;
        HintGeneratorChain hintGeneratorChain = this.LJIIJ;
        WeakReference<InterfaceC1860920yPv> weakReference = this.LJFF;
        if (weakReference != null && (interfaceC1860920yPv = weakReference.get()) != null) {
            sessionListUserActiveViewModelLIZJ = interfaceC1860920yPv.LIZJ();
        } else {
            sessionListUserActiveViewModelLIZJ = null;
        }
        SingleSessionData singleSessionData = new SingleSessionData(conversation, c1754030vdW, hintGeneratorChain, i, sessionListUserActiveViewModelLIZJ);
        singleSessionData.LJFF = this.LJFF;
        singleSessionData.LJIIL();
        singleSessionData.LIZIZ = new C1758880vlL(i, false, 2);
        return singleSessionData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSessionData(Conversation conversation, C1754030vdW greetingManager, HintGeneratorChain hintGeneratorChain, int i, SessionListUserActiveViewModel sessionListUserActiveViewModel) {
        String strValueOf;
        super(conversation);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(greetingManager, "greetingManager");
        Intrinsics.checkNotNullParameter(hintGeneratorChain, "hintGeneratorChain");
        this.LJIIIZ = greetingManager;
        this.LJIIJ = hintGeneratorChain;
        this.LJIIJJI = i;
        this.LJIIL = sessionListUserActiveViewModel;
        this.LJIILIIL = C0FQE.LIZIZ();
        C1859820yO9 c1859820yO9 = new C1859820yO9();
        this.LJIILL = 0;
        long jLJ = C1754620veT.LJ(conversation.getConversationId());
        this.LJIJJ = jLJ;
        if (jLJ > 0) {
            strValueOf = String.valueOf(jLJ);
        } else {
            strValueOf = null;
        }
        this.LJIJJLI = strValueOf;
        String strLJIJ = ConversationExtKt.LJIJ(conversation);
        this.LJIL = strLJIJ;
        ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(this, conversation, 49);
        this.LJJIIJZLJL = aLambdaS509S0200000_36;
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = strLJIJ;
        c0ff8.LIZ.LJ = "ChatSession-getFromUser-SessionListManager";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, aLambdaS509S0200000_36);
        this.LJJIFFI = iMUserLJIILJJIL;
        if (iMUserLJIILJJIL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user null uidString=");
            sb.append(strValueOf);
            sb.append(", secUid=");
            sb.append(strLJIJ);
            NoticeSessionUtilsKt.LIZLLL("ripsSession/singleSessionData", StringBuilderCache.release(sb));
            this.LJJIIJ = true;
        }
        FastMediaState.Type typeLJIILIIL = LJIILIIL();
        this.LJJI = typeLJIILIIL != null ? new FastMediaState(typeLJIILIIL, new ALambdaS509S0200000_36(this, typeLJIILIIL, 48), this.LJJII, null, true) : null;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this);
        sb2.append(' ');
        sb2.append(this.LJJI);
        sb2.append(' ');
        sb2.append(conversation.getConversationShortId());
        IMLog.LIZ(StringBuilderCache.release(sb2));
        conversation.isMute();
        UnreadState unreadStateLIZ = c1859820yO9.LIZ(this.LIZ);
        LIZJ(unreadStateLIZ);
        this.LJJIII = unreadStateLIZ;
        if (ABMessageTabUnreadOptExpr2.LIZ().LIZLLL()) {
            RedPointReporter redPointReporter = RedPointReporter.a;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            redPointReporter.LJIIIZ(conversationId, unreadStateLIZ.LIZLLL(), false, -1000, null);
        }
    }
}
