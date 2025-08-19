package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0FF8;
import X.C0FQE;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1707000uPf;
import X.C1717130ug0;
import X.C1717520ugd;
import X.C1724620us5;
import X.C1729600v07;
import X.C1732790v5G;
import X.C1736770vBg;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C2246131Coy;
import X.C532230KnK;
import X.C552970Lfg;
import X.C568800MCl;
import X.C576740Mcv;
import X.InterfaceC1709990uUU;
import android.content.Context;
import android.text.SpannableString;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.collect.HashBiMap;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ImRefAwemeMsgInFansGroup;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupReplyAndCommentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FansGroupEmojiReplyCellLogic extends AbsCellLogic<FansGroupEmojiReplyState, FansGroupEmojiReplyCellUI> implements Observer<Long> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final String awemeId;
    public final Function1<Integer, Unit> clickListener;
    public final ShareAwemeContent mContent;
    public final Lazy mUser$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final ReadOnlyProperty replyAndCommentServiceLogic$delegate;

    public final int getBgRes(boolean z) {
        return z ? R.drawable.im_bg_reply_and_comment_emoji_wallpaper : R.drawable.im_bg_reply_and_comment_emoji;
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final IMUser getMUser() {
        return (IMUser) this.mUser$delegate.getValue();
    }

    private final GroupReplyAndCommentServiceLogic getReplyAndCommentServiceLogic() {
        return (GroupReplyAndCommentServiceLogic) this.replyAndCommentServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FansGroupEmojiReplyCellLogic.class, "replyAndCommentServiceLogic", "getReplyAndCommentServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupReplyAndCommentServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final boolean checkNotShowLikePanel() {
        if (!C1729600v07.LJJIII(getCurrentMessage())) {
            Set<Long> set = C1707000uPf.LIZ;
            if (C1707000uPf.LIZIZ(getCurrentMessage(), this.mContent, isSelfMessage())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void hide() {
        setState(AFLambdaS392S0000000_34.get$arr$(172));
        Map<String, String> localExt = getCurrentMessage().getLocalExt();
        if (localExt != null) {
            localExt.put("l:aweme_reply_and_comment_emoji_list_is_show", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        GroupReplyAndCommentServiceLogic replyAndCommentServiceLogic = getReplyAndCommentServiceLogic();
        if (replyAndCommentServiceLogic != null) {
            ((LiveData) replyAndCommentServiceLogic.c.getValue()).removeObserver(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        MutableLiveData<Message> mutableLiveDataLJIIZILJ;
        MutableLiveData<Message> mutableLiveDataLJIIZILJ2;
        MutableLiveData<Message> mutableLiveDataLJIIZILJ3;
        super.onCreate();
        GroupReplyAndCommentServiceLogic replyAndCommentServiceLogic = getReplyAndCommentServiceLogic();
        if (replyAndCommentServiceLogic != null) {
            replyAndCommentServiceLogic.LJIILLIIL(getActivity(), this);
        }
        GroupReplyAndCommentServiceLogic replyAndCommentServiceLogic2 = getReplyAndCommentServiceLogic();
        Message value = null;
        if ((replyAndCommentServiceLogic2 != null && (mutableLiveDataLJIIZILJ3 = replyAndCommentServiceLogic2.LJIIZILJ()) != null && mutableLiveDataLJIIZILJ3.getValue() != null) || !Intrinsics.areEqual(ProfileManager.VERSION, getCurrentMessage().getExt().get("a:enable_recommend_emoji"))) {
            Message currentMessage = getCurrentMessage();
            GroupReplyAndCommentServiceLogic replyAndCommentServiceLogic3 = getReplyAndCommentServiceLogic();
            if (replyAndCommentServiceLogic3 != null && (mutableLiveDataLJIIZILJ2 = replyAndCommentServiceLogic3.LJIIZILJ()) != null) {
                value = mutableLiveDataLJIIZILJ2.getValue();
            }
            if (!judgeIsNew(currentMessage, value)) {
                return;
            }
        }
        GroupReplyAndCommentServiceLogic replyAndCommentServiceLogic4 = getReplyAndCommentServiceLogic();
        if (replyAndCommentServiceLogic4 != null && (mutableLiveDataLJIIZILJ = replyAndCommentServiceLogic4.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.setValue(getCurrentMessage());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        String str;
        Message value;
        MutableLiveData<Message> mutableLiveDataLJIIZILJ;
        if (checkNotShowEmoji(getCurrentMessage())) {
            setState(AFLambdaS392S0000000_34.get$arr$(171));
            return;
        }
        if (!Intrinsics.areEqual(ProfileManager.VERSION, getCurrentMessage().getLocalExt().get("l:aweme_reply_and_comment_emoji_list_is_show"))) {
            Message currentMessage = getCurrentMessage();
            GroupReplyAndCommentServiceLogic replyAndCommentServiceLogic = getReplyAndCommentServiceLogic();
            if (replyAndCommentServiceLogic != null && (mutableLiveDataLJIIZILJ = replyAndCommentServiceLogic.LJIIZILJ()) != null) {
                value = mutableLiveDataLJIIZILJ.getValue();
            } else {
                value = null;
            }
            if (!Intrinsics.areEqual(currentMessage, value) || !checkNotShowLikePanel()) {
                IMLog iMLog = IMLog.LIZ;
                return;
            }
        }
        Map<String, String> localExt = getCurrentMessage().getLocalExt();
        if (localExt != null) {
            str = localExt.get("l:aweme_reply_and_comment_emoji_list");
        } else {
            str = null;
        }
        List list = (List) GsonUtil.LJFF(str, new TypeToken<List<? extends EmojiStruct>>() { // from class: X.0v1o
        }.getType());
        HashBiMap<String, String> hashBiMapLJJJIL = EmojiServiceImpl.LJJJJI().LJJJIL();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                String emojiName = ((EmojiStruct) obj).getEmojiName();
                if (emojiName != null && emojiName.length() != 0) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str2 = hashBiMapLJJJIL.get(((EmojiStruct) it.next()).getEmojiName());
                if (str2 == null) {
                    str2 = "";
                }
                arrayList.add(str2);
            }
        }
        List<BaseEmoji> listLIZIZ = EmojiServiceProxy.get().getSmallService().LIZIZ(null, arrayList, 3);
        int bgRes = getBgRes(getCellInteract().isWallpaperFinalSet());
        IMLog iMLog2 = IMLog.LIZ;
        setState(new ALambdaS83S0201000_34(bgRes, (int) listLIZIZ, (List<? extends BaseEmoji>) this, (FansGroupEmojiReplyCellLogic) 5));
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged(((Number) obj).longValue());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS102S0110000_34(this, z, 9));
    }

    private final boolean isSendSuccess(Message message) {
        if (message != null) {
            if (message.getMsgStatus() == 2 || message.getMsgStatus() == 5) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean checkNotShowEmoji(Message message) {
        if (C1732790v5G.LJIIIIZZ(message) && !message.isSelf() && C1729600v07.LJJ(message) && !Intrinsics.areEqual(ProfileManager.VERSION, getCurrentMessage().getLocalExt().get("l:aweme_reply_and_comment_emoji_is_clicked")) && Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:enable_recommend_emoji"))) {
            return false;
        }
        return true;
    }

    private final ReferenceInfo getRefMsgInfoBySetting(Message message) {
        boolean zIsGroupChat;
        if (!((Boolean) ImRefAwemeMsgInFansGroup.LIZ.getValue()).booleanValue()) {
            return getRefMsgInfo(message);
        }
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo != null) {
            zIsGroupChat = sessionInfo.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        return C576740Mcv.LIZ(message, zIsGroupChat);
    }

    public void onChanged(long j) {
        IMLog iMLog = IMLog.LIZ;
        if (getCurrentMessage().getCreatedAt() >= j && !Intrinsics.areEqual(ProfileManager.VERSION, getCurrentMessage().getLocalExt().get("l:aweme_reply_and_comment_emoji_is_clicked")) && checkNotShowLikePanel()) {
            setState(AFLambdaS392S0000000_34.get$arr$(173));
        } else {
            hide();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FansGroupEmojiReplyCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        ShareAwemeContent shareAwemeContent;
        String itemId;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof ShareAwemeContent) {
            shareAwemeContent = (ShareAwemeContent) t2;
        } else {
            shareAwemeContent = null;
        }
        this.mContent = shareAwemeContent;
        if (shareAwemeContent != null) {
            itemId = shareAwemeContent.getItemId();
        } else {
            itemId = null;
        }
        this.awemeId = itemId;
        this.mUser$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 493));
        this.replyAndCommentServiceLogic$delegate = getInjectionAware().LJI(this, GroupReplyAndCommentServiceLogic.class, null);
        this.clickListener = new ALambdaS918S0100000_34(this, 601);
    }

    private final void comment(String str) {
        C2246131Coy c2246131Coy = new C2246131Coy(null);
        c2246131Coy.LIZ = this.awemeId;
        c2246131Coy.LIZIZ = str;
        c2246131Coy.LJI = 1;
        c2246131Coy.LJIIIZ = AFLambdaS332S0000000_34.get$arr$(375);
        C0FF8 c0ff8 = new C0FF8();
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        c0ff8.LIZ.LIZ = strLIZ;
        c0ff8.LIZ.LIZIZ = C568800MCl.LIZJ();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "AwemeReplyAndCommentManager-comment";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 602));
        C1754270vdu.LIZ().getProxy().publishComment(c2246131Coy);
    }

    private final ReferenceInfo getRefMsgInfo(Message message) {
        boolean zIsGroupChat;
        if (message == null || message.isRecalled() || message.isDeleted()) {
            return null;
        }
        ReferenceInfo.Builder builder = new ReferenceInfo.Builder();
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo != null) {
            zIsGroupChat = sessionInfo.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        builder.hint(GsonUtil.LJIIJJI(C576740Mcv.LIZIZ(message, zIsGroupChat)));
        builder.ref_message_type(Long.valueOf(message.getMsgType()));
        builder.referenced_message_id(Long.valueOf(message.getMsgId()));
        builder.referenced_message_status(MessageStatus.AVAILABLE);
        builder.ref_msg_index_in_conv_v1(Long.valueOf(message.getIndex()));
        builder.ref_msg_index_in_conv_v2(Long.valueOf(message.getIndexInConversationV2()));
        return builder.build();
    }

    private final boolean judgeIsNew(Message message, Message message2) {
        if (message == null || message2 == null || message.getCreatedAt() <= message2.getCreatedAt() || !Intrinsics.areEqual(ProfileManager.VERSION, getCurrentMessage().getExt().get("a:enable_recommend_emoji"))) {
            return false;
        }
        return true;
    }

    public final void replyOrComment(String str, Context context) {
        String conversationId;
        Long lValueOf;
        new C1854550yFe();
        Conversation conversation = getConversation();
        String secSender = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        HashMap map = new HashMap();
        map.put("conversation_id", conversationId);
        C1866710yZG.LJFF("chat_video_emoji_click", map);
        C0FF8 c0ff8 = new C0FF8();
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            lValueOf = Long.valueOf(currentMessage.getSender());
        } else {
            lValueOf = null;
        }
        c0ff8.LIZ.LIZ = String.valueOf(lValueOf);
        Message currentMessage2 = getCurrentMessage();
        if (currentMessage2 != null) {
            secSender = currentMessage2.getSecSender();
        }
        c0ff8.LIZ.LIZIZ = secSender;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "AwemeReplyAndCommentManager";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS115S1200000_34(this, str, context, 4));
        comment(str);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        String str;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansGroupEmojiReplyCell onBeforeBind ");
        sb.append(((FansGroupEmojiReplyState) getStateReference().LIZ).getShow());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (((FansGroupEmojiReplyState) getStateReference().LIZ).getShow()) {
            String conversationId = getCurrentMessage().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C552970Lfg.LIZIZ(getCurrentMessage(), conversationId);
            Map<String, String> localExt = getCurrentMessage().getLocalExt();
            if (localExt != null) {
                str = localExt.get("l:aweme_reply_and_comment_emoji_list_is_show");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                Map<String, String> localExt2 = getCurrentMessage().getLocalExt();
                if (localExt2 != null) {
                    localExt2.put("l:aweme_reply_and_comment_emoji_list_is_show", ProfileManager.VERSION);
                }
                C1736770vBg.LJJII(getCurrentMessage());
            }
        }
        InvalidCoverCellLogic invalidCoverCellLogic = (InvalidCoverCellLogic) getCellInteract().LJIJI(InvalidCoverCellLogic.class);
        if (invalidCoverCellLogic != null && !invalidCoverCellLogic.isCardValid()) {
            setState(AFLambdaS392S0000000_34.get$arr$(174));
        }
    }

    public final void reply(String str, Context context, String str2) {
        String conversationId;
        String conversationId2;
        String conversationId3;
        String previousPage;
        String str3 = "";
        boolean zIsStrangerChat = false;
        C1717130ug0 c1717130ug0 = new C1717130ug0(new SpannableString("").toString(), str2, 0);
        ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
        LinkedHashMap<String, Integer> linkedHashMapLJ = EmojiServiceProxy.get().LJ(str);
        boolean zLIZJ = EmojiServiceProxy.get().LIZJ(str, linkedHashMapLJ);
        String str4 = C1848800y6N.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        String conversationId4 = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        String emojiResourceMd5 = smartAdapter.getEmojiResourceMd5();
        SessionInfo sessionInfo2 = getSessionInfo();
        if (sessionInfo2 != null) {
            if (sessionInfo2.isGroupChat()) {
                str3 = "group";
            } else if (sessionInfo2.isSingleChat()) {
                str3 = "private";
            }
        } else {
            str3 = null;
        }
        C1848800y6N.LLIIZ(conversationId, emojiResourceMd5, linkedHashMapLJ, zLIZJ, "chat_video_detail", "", str3, null, null);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1717130ug0);
        SessionInfo sessionInfo3 = getSessionInfo();
        if (sessionInfo3 != null) {
            conversationId2 = sessionInfo3.getConversationId();
        } else {
            conversationId2 = null;
        }
        TextContent textContentObtain = TextContent.obtain(str, 700, C1717520ugd.LIZ(conversationId2, listListOf));
        Intrinsics.checkNotNullExpressionValue(textContentObtain, "obtain(...)");
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            conversationId3 = currentMessage.getConversationId();
        } else {
            conversationId3 = null;
        }
        C532230KnK.LIZIZ(textContentObtain, conversationId3);
        C1724620us5 c1724620us5 = new C1724620us5();
        SessionInfo sessionInfo4 = getSessionInfo();
        if (sessionInfo4 != null) {
            zIsStrangerChat = sessionInfo4.isStrangerChat();
        }
        c1724620us5.LJIILLIIL = zIsStrangerChat;
        SessionInfo sessionInfo5 = getSessionInfo();
        if (sessionInfo5 != null) {
            previousPage = sessionInfo5.getPreviousPage();
        } else {
            previousPage = null;
        }
        c1724620us5.LIZJ = previousPage;
        c1724620us5.LIZIZ = "click_chat_video_emoji";
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        if (isSendSuccess(getCurrentMessage())) {
            ReferenceInfo refMsgInfoBySetting = getRefMsgInfoBySetting(getCurrentMessage());
            if (refMsgInfoBySetting != null) {
                c1743650vMmLIZIZ.LIZ.LJIIJJI = refMsgInfoBySetting;
                textContentObtain.setType(703);
            } else {
                IMLog.i("ReplyInputManager", "getRefMsgInfo is null");
            }
        }
        HashMap map = new HashMap();
        Message currentMessage2 = getCurrentMessage();
        if (currentMessage2 != null) {
            conversationId4 = currentMessage2.getConversationId();
        }
        c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId4;
        c1743650vMmLIZIZ.LJIIJ(textContentObtain);
        c1743650vMmLIZIZ.LIZ.LJFF = map;
        c1743650vMmLIZIZ.LJI(c1724620us5);
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uSb
            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map2) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
                IMLog.i("ReplyInputManager", "Message Send Fail!");
            }
        });
    }
}
