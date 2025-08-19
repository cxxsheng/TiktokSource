package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar;

import X.C1704980uMP;
import X.C1721670unK;
import X.C1737240vCR;
import X.C1866710yZG;
import X.C571820MOb;
import X.InterfaceC1851520yAl;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SayHelloCellLogical extends AbsCellLogic<SayHelloState, SayHelloCellUI> {
    public boolean exposed;
    public final C1704980uMP<C571820MOb> param;

    public final C1704980uMP<C571820MOb> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C571820MOb getSplitData() {
        return (C571820MOb) this.param.LIZIZ;
    }

    public final boolean getVisible() {
        return ((SayHelloState) getStateReference().LIZ).getVisible();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        ?? EmptyList;
        List<Emoji> helloStickers;
        super.asyncUpdateState();
        SystemContent systemContent = (SystemContent) getSplitData().LIZIZ;
        if (systemContent != null && (helloStickers = systemContent.getHelloStickers()) != null) {
            EmptyList = new ArrayList();
            for (Emoji emoji : helloStickers) {
                if (emoji.getStickerType() == 12) {
                    EmojiServiceProxy.get().LJJIL();
                    Emoji emojiLJI = C1737240vCR.LIZ.LJI(emoji.getDisplayName(), false);
                    if (emojiLJI != null) {
                        EmptyList.add(emojiLJI);
                    }
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        setState(new ALambdaS918S0100000_34((List) EmptyList, (List<C1721670unK>) 574));
    }

    public final void reportEmojiExpose() {
        if (!this.exposed) {
            this.exposed = true;
            for (Emoji emoji : ((SayHelloState) getStateReference().LIZ).getEmoji()) {
                Map<String, String> emojiCommonParams = getEmojiCommonParams();
                String displayName = emoji.getDisplayName();
                if (displayName == null) {
                    displayName = "";
                }
                emojiCommonParams.put("emoji_name", displayName);
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                emojiCommonParams.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                C1866710yZG.LJFF("general_emoji_show", emojiCommonParams);
            }
            reportNoticeAction("show");
        }
    }

    private final Map<String, String> getEmojiCommonParams() {
        String str;
        String str2;
        String str3;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_method", "mate_greeting");
        pairArr[1] = TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, "lite_emoji");
        if (ABIMSendMessageResponseMobRefactor.LIZ()) {
            str = "greet";
        } else {
            str = "click_greet_emoji";
        }
        pairArr[2] = TuplesKt.to("emoji_from", str);
        String singleChatFromUserId = getSessionInfo().getSingleChatFromUserId();
        String str4 = "";
        if (singleChatFromUserId == null) {
            singleChatFromUserId = "";
        }
        pairArr[3] = TuplesKt.to("to_user_id", singleChatFromUserId);
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        String singleChatFromUserId2 = getSessionInfo().getSingleChatFromUserId();
        if (singleChatFromUserId2 != null) {
            str4 = singleChatFromUserId2;
        }
        if (friends.LJJIJIIJIL(str4)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[4] = TuplesKt.to("is_friend", str2);
        if (getSessionInfo().isSingleChat()) {
            str3 = "private";
        } else {
            str3 = "group";
        }
        pairArr[5] = TuplesKt.to("chat_type", str3);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SayHelloCellLogical(C1704980uMP<? extends C571820MOb> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    public final void reportEmojiClick(Emoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Map<String, String> emojiCommonParams = getEmojiCommonParams();
        String displayName = emoji.getDisplayName();
        if (displayName == null) {
            displayName = "";
        }
        emojiCommonParams.put("emoji_name", displayName);
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        emojiCommonParams.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
        C1866710yZG.LJFF("general_emoji_click", emojiCommonParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void reportNoticeAction(String action) {
        Object obj;
        Object objCreateFailure;
        String schema;
        Intrinsics.checkNotNullParameter(action, "action");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("action_type", action);
        String singleChatFromUserId = getSessionInfo().getSingleChatFromUserId();
        if (singleChatFromUserId == null) {
            singleChatFromUserId = "";
        }
        pairArr[1] = TuplesKt.to("to_user_id", singleChatFromUserId);
        pairArr[2] = TuplesKt.to("type", "card");
        Object obj2 = "0";
        if (((SayHelloState) getStateReference().LIZ).getEmoji().isEmpty()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_greet_emoji", obj);
        try {
            SystemContent systemContent = (SystemContent) getSplitData().LIZIZ;
            if (systemContent != null) {
                schema = systemContent.getSchema();
            } else {
                schema = null;
            }
            objCreateFailure = Uri.parse(schema).getQueryParameter("change_theme");
            if (objCreateFailure == null) {
                objCreateFailure = "0";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.achievefriendavatar.SayHelloCellLogical", "reportNoticeAction", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        pairArr[4] = TuplesKt.to("is_change", obj2);
        C1866710yZG.LJFF("friend_im_notice", MapsKt__MapsKt.mapOf(pairArr));
    }
}
