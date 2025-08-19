package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.bean.AnimateBackground;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmojiAnimParam;
import com.ss.android.ugc.aweme.emoji.bean.FontSetting;
import com.ss.android.ugc.aweme.emoji.bean.ImageStruct;
import com.ss.android.ugc.aweme.emoji.bean.StretchImage;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.io.Serializable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes29.dex */
public final class DanmuEmojiSettingData implements Serializable {

    @SerializedName("anim_param")
    public final Map<String, DanmuEmojiAnimParam> animParamMap;

    @SerializedName("backup_data")
    public final DanmuEmoji backupData;

    @SerializedName("retry_count_upload_emoji")
    public final int retryCountUploadEmoji;

    @SerializedName("retry_upload_delay")
    public final int retryUploadDelay;

    @SerializedName("enable_config_request")
    public final int enableConfigRequest = 1;

    @SerializedName("enable_preload_data")
    public final int enablePreloadData = 1;

    @SerializedName("enable_tab_entry")
    public final int enableTabEntry = 1;

    @SerializedName("enable_bubble_entry")
    public final int enableBubblEntry = 1;

    @SerializedName("enable_play_anim")
    public final int enablePlayAnim = 1;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("switch")
    public final int f30switch = 1;

    @SerializedName("close_btn_style")
    public final int closeBtnStyle = 1;

    @SerializedName("title_color")
    public final String titleColor = "FF161823";

    @SerializedName("select_bg_color")
    public final String selectBGColor = "";

    @SerializedName("select_border_color")
    public final String selectBorderColor = "FFFE2C55";

    @SerializedName("input_bg_color")
    public final String inputBGColor = "0D161823";

    @SerializedName("toast_delay_time")
    public final int toastDelayTime = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("max_length")
    public final int maxLength = 8;

    @SerializedName("hint_name")
    public final String hintName = "弹幕祝福";

    @SerializedName("bubble_button_name")
    public final String bubbleButtonName = "定制弹幕";

    public final Map<String, DanmuEmojiAnimParam> getAnimParamMap() {
        return this.animParamMap;
    }

    public final DanmuEmoji getBackupData() {
        return this.backupData;
    }

    public final String getBubbleButtonName() {
        return this.bubbleButtonName;
    }

    public final int getCloseBtnStyle() {
        return this.closeBtnStyle;
    }

    public final int getEnableBubblEntry() {
        return this.enableBubblEntry;
    }

    public final int getEnableConfigRequest() {
        return this.enableConfigRequest;
    }

    public final int getEnablePlayAnim() {
        return this.enablePlayAnim;
    }

    public final int getEnablePreloadData() {
        return this.enablePreloadData;
    }

    public final int getEnableTabEntry() {
        return this.enableTabEntry;
    }

    public final String getHintName() {
        return this.hintName;
    }

    public final String getInputBGColor() {
        return this.inputBGColor;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    public final int getRetryCountUploadEmoji() {
        return this.retryCountUploadEmoji;
    }

    public final int getRetryUploadDelay() {
        return this.retryUploadDelay;
    }

    public final String getSelectBGColor() {
        return this.selectBGColor;
    }

    public final String getSelectBorderColor() {
        return this.selectBorderColor;
    }

    public final int getSwitch() {
        return this.f30switch;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public final int getToastDelayTime() {
        return this.toastDelayTime;
    }

    public DanmuEmojiSettingData() {
        DanmuEmojiAnimParam danmuEmojiAnimParam = new DanmuEmojiAnimParam();
        danmuEmojiAnimParam.setDecorationColumnCountMax(2);
        danmuEmojiAnimParam.setAnimMaxCount(10);
        danmuEmojiAnimParam.setTrackItemMinCount(2);
        danmuEmojiAnimParam.setTrackItemMaxCount(4);
        danmuEmojiAnimParam.setDecorationMaxRowCount(4);
        danmuEmojiAnimParam.setEnableDecorationAnim(1);
        DanmuEmojiAnimParam danmuEmojiAnimParam2 = new DanmuEmojiAnimParam();
        danmuEmojiAnimParam2.setDecorationColumnCountMax(2);
        danmuEmojiAnimParam2.setAnimMaxCount(5);
        danmuEmojiAnimParam2.setTrackItemMinCount(2);
        danmuEmojiAnimParam2.setTrackItemMaxCount(5);
        danmuEmojiAnimParam2.setDecorationMaxRowCount(4);
        danmuEmojiAnimParam2.setEnableDecorationAnim(1);
        this.animParamMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("0", danmuEmojiAnimParam), TuplesKt.to(ProfileManager.VERSION, danmuEmojiAnimParam2));
        this.retryCountUploadEmoji = 2;
        this.retryUploadDelay = 2;
        DanmuEmoji danmuEmoji = new DanmuEmoji();
        StretchImage stretchImage = new StretchImage();
        stretchImage.setUrl("https://p3.douyinpic.com/obj/im-resource/1734168583793-ts-e8838ce699afe58e9fe8b584e6ba90e59bbee7baaf392e706e67?from=1983113181&s=im_104&se=false&sc=image&biz_tag=aweme_im&l=20241214172943BB6ED8F76110F60FFF21");
        danmuEmoji.setBackgroundImage(stretchImage);
        danmuEmoji.setRandomTextList(CollectionsKt__CollectionsKt.mutableListOf("新年快乐", "万事如意", "心想事成", "岁岁平安", "大吉大利", "恭喜发财", "一帆风顺", "阖家幸福", "吉祥如意", "蒸蒸日上", "福寿安康", "笑口常开", "龙马精神", "财源滚滚", "年年有余"));
        danmuEmoji.setActivityScene("2025mango");
        BackgroundImage backgroundImage = new BackgroundImage();
        backgroundImage.setId("20250101_aixin");
        backgroundImage.setDefaultText("心想事成");
        FontSetting fontSetting = new FontSetting();
        fontSetting.setFontColor("c2844a");
        backgroundImage.setFontSetting(fontSetting);
        AnimateBackground animateBackground = new AnimateBackground();
        animateBackground.setType(0);
        StretchImage stretchImage2 = new StretchImage();
        stretchImage2.setUrl("https://p11.douyinpic.com/obj/im-resource/1734506196152-ts-e5bf83e683b3e4ba8be68890e58e9fe8b584e6ba90e59bbee7baaf392e706e67?from=1983113181&s=im_104&se=false&sc=image&biz_tag=aweme_im&l=20241218151636245839895B483451019A");
        animateBackground.setMiddle(stretchImage2);
        animateBackground.setCommerceMiddleUrl("https://p11.douyinpic.com/obj/im-resource/1733711785366-ts-6d6964646c655f636f6e766572742e706e67?from=1983113181&s=im_104&se=false&sc=image&biz_tag=aweme_im&l=202412091036252EC8413CA4EF7888754D");
        animateBackground.setCommerceTailUrl("https://p3.douyinpic.com/obj/im-resource/1733711789294-ts-7461696c2e706e67?from=1983113181&s=im_104&se=false&sc=image&biz_tag=aweme_im&l=20241209103629DBD627E616960A8437FE");
        backgroundImage.setAnimateBackground(animateBackground);
        StretchImage stretchImage3 = new StretchImage();
        stretchImage3.setUrl("https://p11.douyinpic.com/obj/im-resource/1734506219389-ts-e5bf83e683b3e4ba8be68890e58e9fe8b584e6ba90e59bbee7baaf392e706e67?from=1983113181&s=im_104&se=false&sc=image&biz_tag=aweme_im&l=202412181516597907301433EBD110EDAB");
        backgroundImage.setStaticBackground(stretchImage3);
        ImageStruct imageStruct = new ImageStruct();
        imageStruct.setUrl("https://p26.douyinpic.com/obj/im-resource/1734084838363-ts-3132387834382e706e67?from=1983113181&s=im_104&se=false&sc=image&biz_tag=aweme_im&l=20241213181358FE6C63A5730B459BC2A8");
        imageStruct.setWidth(128);
        imageStruct.setHeight(48);
        backgroundImage.setPreviewImage(imageStruct);
        ImageStruct imageStruct2 = new ImageStruct();
        imageStruct2.setUrl("https://p26.douyinpic.com/obj/im-resource/1732099876967-ts-31323231322e676966?from=1983113181&s=im_104&se=false&sc=image&biz_tag=aweme_im&l=202411201851165B389282760FB68CD30A");
        imageStruct2.setWidth(60);
        imageStruct2.setHeight(60);
        backgroundImage.setDecorationList(CollectionsKt__CollectionsKt.mutableListOf(imageStruct2));
        danmuEmoji.setBackgroundImageList(CollectionsKt__CollectionsKt.mutableListOf(backgroundImage));
        this.backupData = danmuEmoji;
    }
}
