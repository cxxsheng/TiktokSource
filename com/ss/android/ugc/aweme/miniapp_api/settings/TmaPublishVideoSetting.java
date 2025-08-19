package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("tma_publish_video_config")
/* loaded from: classes30.dex */
public final class TmaPublishVideoSetting {
    public static final TmaPublishVideoSetting INSTANCE = new TmaPublishVideoSetting();

    @Group
    public static final PublishVideoConfig VALUE = new PublishVideoConfig(1, new StickersConfig(1, 1, 1, 1), new TitleConfig(1, 60, 1, 1), new AnchorTypeConfig(1, 1));

    public final PublishVideoConfig getVALUE() {
        return VALUE;
    }

    @JvmStatic
    public static final boolean publishVideoConfigOpen() {
        if (publishVideoConfig().getOpen() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final PublishVideoConfig publishVideoConfig() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PublishVideoConfig publishVideoConfig = VALUE;
        PublishVideoConfig publishVideoConfig2 = (PublishVideoConfig) settingsManager.getValueSafely("tma_publish_video_config", PublishVideoConfig.class, publishVideoConfig);
        if (publishVideoConfig2 != null) {
            return publishVideoConfig2;
        }
        return publishVideoConfig;
    }

    @JvmStatic
    public static final boolean titleOpen() {
        TitleConfig titleConfig;
        if (!publishVideoConfigOpen() || (titleConfig = publishVideoConfig().getTitleConfig()) == null || titleConfig.getOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean anchorAppOpen() {
        AnchorTypeConfig anchorsConfig = publishVideoConfig().getAnchorsConfig();
        if (anchorsConfig == null || anchorsConfig.getAppOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean anchorPoiOpen() {
        AnchorTypeConfig anchorsConfig = publishVideoConfig().getAnchorsConfig();
        if (anchorsConfig == null || anchorsConfig.getPoiOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean customStickerOpen() {
        StickersConfig stickersConfig;
        if (!publishVideoConfigOpen() || (stickersConfig = publishVideoConfig().getStickersConfig()) == null || stickersConfig.getCustomStickerOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean hashTagStickerOpen() {
        StickersConfig stickersConfig;
        if (!publishVideoConfigOpen() || (stickersConfig = publishVideoConfig().getStickersConfig()) == null || stickersConfig.getHashTagStickerOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean hashtagMarkersOpen() {
        TitleConfig titleConfig;
        if (!titleOpen() || (titleConfig = publishVideoConfig().getTitleConfig()) == null || titleConfig.getHashTagMarkersOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean mentionMarkersOpen() {
        TitleConfig titleConfig;
        if (!titleOpen() || (titleConfig = publishVideoConfig().getTitleConfig()) == null || titleConfig.getMentionMarkersOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean mentionStickerOpen() {
        StickersConfig stickersConfig;
        if (!publishVideoConfigOpen() || (stickersConfig = publishVideoConfig().getStickersConfig()) == null || stickersConfig.getMentionStickerOpen() != 1) {
            return false;
        }
        return true;
    }

    public final boolean textStickerOpen() {
        StickersConfig stickersConfig;
        if (!publishVideoConfigOpen() || (stickersConfig = publishVideoConfig().getStickersConfig()) == null || stickersConfig.getTextStickerOpen() != 1) {
            return false;
        }
        return true;
    }

    public final int titleLength() {
        TitleConfig titleConfig;
        if (!titleOpen() || (titleConfig = publishVideoConfig().getTitleConfig()) == null) {
            return 60;
        }
        return titleConfig.getTitleLength();
    }
}
