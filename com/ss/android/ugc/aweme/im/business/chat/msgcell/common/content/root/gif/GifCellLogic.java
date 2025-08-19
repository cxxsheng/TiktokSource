package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C0MFH;
import X.C0MXR;
import X.C1704980uMP;
import X.C1707580uQb;
import X.C1724700usD;
import X.C1728220uxt;
import X.C1729600v07;
import X.C1729700v0H;
import X.C1730850v28;
import X.C1731120v2Z;
import X.C1740710vI2;
import X.C1745420vPd;
import X.C1754620veT;
import X.C503590JiE;
import X.C522410KUa;
import X.C580020MiD;
import X.C581270MkE;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.im.core.client.callback.EmojiTipsTitleScence;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class GifCellLogic extends AbsCellLogic<GifState, GifCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final GifCellLogic$clickListener$1 clickListener;
    public final EmojiContent content;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final Function0<Unit> onMob;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GifCellLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C0MXR<? extends BaseContent> splitData = getSplitData();
        Intrinsics.checkNotNull(splitData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifData");
        setState(new ALambdaS507S0200000_34(this, (C1730850v28) splitData, 70));
    }

    public final float getPictureRoundCornerRadius() {
        return C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
    }

    public final boolean isWallpaperFinalSet() {
        if (!getCellInteract().isWallpaperFinalSet() && !getSessionInfo().getChatWallpaperSet()) {
            return false;
        }
        return true;
    }

    public final void onBindInvalidView() {
        AudioEmojiCellLogic audioEmojiCellLogic = (AudioEmojiCellLogic) getCellInteract().LJIJI(AudioEmojiCellLogic.class);
        if (audioEmojiCellLogic != null) {
            audioEmojiCellLogic.hideAudioEmoji();
        }
    }

    public final boolean useCropViewOutlineRoundCorner() {
        String imageType;
        String imageType2;
        EmojiContent emojiContent = this.content;
        String str = "";
        if (emojiContent == null || (imageType = emojiContent.getImageType()) == null) {
            imageType = "";
        }
        if (!C1745420vPd.LJIJ(imageType)) {
            EmojiContent emojiContent2 = this.content;
            if (emojiContent2 != null && (imageType2 = emojiContent2.getImageType()) != null) {
                str = imageType2;
            }
            if (!C1745420vPd.LJIJJ(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final String getEtraMentionTips() {
        EmojiContent emojiContent;
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        stateHelper.getClass();
        if (StateHelper.LJIILL(sessionInfo) && (emojiContent = this.content) != null && emojiContent.topDescSceneType == EmojiTipsTitleScence.SPRING_TIPS.getType()) {
            return null;
        }
        if (isSelfMessage()) {
            EmojiContent emojiContent2 = this.content;
            if (emojiContent2 == null) {
                return null;
            }
            return getSenderTips(emojiContent2, getSessionInfo().getConversationId());
        }
        EmojiContent emojiContent3 = this.content;
        if (emojiContent3 == null) {
            return null;
        }
        return getReciverTips(emojiContent3, getSessionInfo().getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 17));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellLogic$clickListener$1] */
    public GifCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        EmojiContent emojiContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof EmojiContent) {
            emojiContent = (EmojiContent) t2;
        } else {
            emojiContent = null;
        }
        this.content = emojiContent;
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.onMob = new ALambdaS865S0100000_34(this, 480);
        this.clickListener = new C0MFH() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellLogic$clickListener$1
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                String str;
                boolean z;
                String str2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                StateHelper.LIZ.getClass();
                if (StateHelper.LJIILL(sessionInfo) || CommonExtKt.LJJJLL(this.a.getCurrentMessage())) {
                    return;
                }
                if (C1729600v07.LJJI(this.a.getCurrentMessage()) && !this.a.getCurrentMessage().isSuccessOrNormal()) {
                    return;
                }
                if (StateHelper.LJIIIZ(this.a.content, sessionInfo)) {
                    AudioEmojiCellLogic audioEmojiCellLogic = (AudioEmojiCellLogic) this.a.getCellInteract().LJIJI(AudioEmojiCellLogic.class);
                    if (audioEmojiCellLogic != null) {
                        audioEmojiCellLogic.tryPlay(true, "im_message_emoji", 2);
                        return;
                    }
                    return;
                }
                if (DanmuEmojiSetting.LIZ().getSwitch() == 1 && CommonExtKt.LJJI(this.a.getCurrentMessage())) {
                    int i = DanmuEmojiUtil.LIZ;
                    if (DanmuEmojiUtil.LIZ(sessionInfo.getConversationId())) {
                        EventBusWrapper.post(new C503590JiE(this.a.getCurrentMessage()));
                        return;
                    }
                }
                if (C1731120v2Z.LIZIZ(this.a.getCurrentMessage(), this.a.content)) {
                    if (sessionInfo.isGroupChat()) {
                        str = "group";
                    } else {
                        str = "private";
                    }
                    if (this.a.getCurrentMessage().getMsgStatus() != 2 && this.a.getCurrentMessage().getMsgStatus() != 5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34((PanelApi) RipsDslKt.getRipsService(this.a.getContext(), PanelApi.class, RipsScene.ChatRoom), 479);
                    boolean z2 = !sessionInfo.isFormatChat();
                    long jLJ = C1754620veT.LJ(this.a.getCurrentMessage().getConversationId());
                    Context context = this.a.getContext();
                    String conversationId = this.a.getCurrentMessage().getConversationId();
                    EmojiContent emojiContent2 = this.a.content;
                    Intrinsics.checkNotNull(emojiContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent");
                    long msgId = this.a.getCurrentMessage().getMsgId();
                    long conversationShortId = this.a.getCurrentMessage().getConversationShortId();
                    long sender = this.a.getCurrentMessage().getSender();
                    Fragment fragmentLIZ = C1728220uxt.LIZ(21, view);
                    Long lValueOf = Long.valueOf(jLJ);
                    if (!sessionInfo.getFromHalfScreen()) {
                        str2 = "chat";
                    } else {
                        str2 = "chat_half";
                    }
                    C1731120v2Z.LIZLLL(context, conversationId, emojiContent2, str, "single_click", z, msgId, conversationShortId, sender, aLambdaS865S0100000_34, fragmentLIZ, z2, lValueOf, str2, 16384);
                    C1724700usD.LJIILJJIL(this.a.getCurrentMessage());
                    EventBusWrapper.post(new C1707580uQb(this.a.getCurrentMessage(), "chat", null));
                }
            }
        };
    }

    public final float getPictureRoundCornerRadius(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABIMExperienceOptPart1.LIZLLL()) {
            return ABIMExperienceOptPart1.LJ();
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            return ABIMExperienceOptPart1.LJIIL();
        }
        return context.getResources().getDimension(R.dimen.__res_0x7f070641);
    }

    private final String getSenderTips(EmojiContent emojiContent, String str) {
        if (IMExtensionsKt.isNonNullOrEmpty(emojiContent.topDescSenderV3)) {
            return replaceUidDisplay(emojiContent.topDescSenderV3, emojiContent.replaceNickUserId, str, emojiContent, true);
        }
        return emojiContent.topDescSender;
    }

    private final String getReciverTips(EmojiContent emojiContent, String str) {
        String str2 = emojiContent.matchUid;
        if (str2 != null && emojiContent.topDescUidMatch != null && Intrinsics.areEqual(str2, PlatformAbility.LIZIZ.getAccount().getCurUser().getUid())) {
            return emojiContent.topDescUidMatch;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(emojiContent.topDescReceiverV3)) {
            return replaceUidDisplay(emojiContent.topDescReceiverV3, emojiContent.replaceNickUserId, str, emojiContent, false);
        }
        return emojiContent.topDescReceiver;
    }

    private final String replaceUidDisplay(String str, String str2, String str3, EmojiContent emojiContent, boolean z) {
        boolean z2;
        C580020MiD c580020MiD;
        if (str != null && str2 != null) {
            if (StringsKt__StringsKt.indexOf$default((CharSequence) str, "{replace_nick}", 0, false, 6, (Object) null) == -1) {
                return str;
            }
            String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(str, "{replace_nick}", (String) null, 2, (Object) null);
            String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(str, "{replace_nick}", (String) null, 2, (Object) null);
            long jLJ = C522410KUa.LJ(str2);
            if (jLJ != 0 && jLJ != -1) {
                if (Intrinsics.areEqual(str2, PlatformAbility.LIZIZ.getAccount().getCurUser().getUid()) && !z) {
                    return emojiContent.topDescUidMatch;
                }
                String strLJIIZILJ = C1729700v0H.LJIIZILJ("member.name", jLJ, null, str3, null, 52);
                C581270MkE c581270MkEStyleConfigOverlay = getCellInteract().styleConfigOverlay();
                if (c581270MkEStyleConfigOverlay != null && (c580020MiD = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD.LIZLLL.invoke(String.valueOf(jLJ)).booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String strLIZ = IMUserExtKt.LIZ(strLJIIZILJ, z2);
                if (strLIZ.length() == 0) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstringBefore$default);
                sb.append(strLIZ);
                sb.append(strSubstringAfter$default);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }
}
