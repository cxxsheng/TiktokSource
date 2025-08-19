package com.ss.android.ugc.aweme.emoji.emojichoose;

import X.C1734720v8N;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class EmojiChooseParams extends C1734720v8N implements Serializable {
    public Integer buttonFullBgRes;
    public int callerType;
    public boolean canModifyDarkColor;
    public List<String> commentRecEmoji;
    public BgColorParams customBgColor;
    public Integer customDeleteBGRes;
    public Integer customIndicatorColor;
    public Integer customSendBGRes;
    public Integer customSendDeleteBGRes;
    public Integer customSendDeleteHeight;
    public boolean enableHiEmoji;
    public boolean enableHigherPanel;
    public boolean enableInteractiveEmoji;
    public boolean enableRecentEmoji;
    public boolean enableShopEmoji;
    public boolean enableShowSearchTab;
    public boolean enableSmallEmojiSendBtn;
    public boolean enableVipEmojis;
    public EmojiExtParams extParams;
    public boolean hasChatWallpaperSet;
    public boolean indicatorDivider;
    public boolean initOpt;
    public boolean isBuildAIEmojis;
    public boolean isBuildAudioEmoji;
    public boolean isBuildCloneXEmoji;
    public boolean isBuildGifEmojis;
    public boolean isBuildSelfEmojis;
    public boolean isBuildSmallEmojis;
    public boolean isBuildSystemBigEmojis;
    public boolean isBuildXEmoji;
    public boolean isChatRoomPanel;
    public boolean isCommentChoosePanel;
    public boolean isEnableSendAndDeleteButtonToBigEmoji;
    public boolean isEnterpriseOrConsultChat;
    public boolean isIMHalfScreen;
    public boolean isLandscape;
    public boolean isNotShowShopIcon;
    public boolean isPadMode;
    public boolean lightDarkMode;
    public boolean preloadView;
    public boolean revenueVipEmoji;
    public int screenWidthInject;
    public boolean showDanmuEmojiEntrance;
    public boolean showLastEmoji;
    public boolean isEnableEmojiTabLayout = true;
    public String otherSecUid = "";
    public int panelHeight = UserPublishActiveness.INVALID_VALUE;

    public final int getCallerType() {
        return this.callerType;
    }

    public final boolean isCommentScene() {
        if (1 == this.callerType) {
            return true;
        }
        return false;
    }

    public final boolean isIMScene() {
        if (this.callerType == 0) {
            return true;
        }
        return false;
    }

    public final void setCallerType(int i) {
        this.callerType = i;
    }

    public EmojiChooseParams(int i) {
        this.callerType = i;
    }
}
