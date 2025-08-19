package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

@SettingsKey("search_web_transcode_dialog")
/* loaded from: classes43.dex */
public final class SearchTranscodeDialogSettings {

    @Group(isDefault = true, value = "默认空")
    public static final TranscodeDialogConfig LIZ;
    public static final Lazy LIZIZ;

    public static final class TranscodeDialogConfig implements Serializable {

        @SerializedName("max_delay_transcode_hide_dialog_opt")
        public int maxDelayTranscodeHideLoadingOpt;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title = "开启阅读模式，无广告清爽阅读";

        @SerializedName("sub_title")
        public String subTitle = "抖音智能广告屏蔽，内容清爽、排版清晰，直接阅读";

        @SerializedName("positive_text")
        public String positiveText = "立即开启";

        @SerializedName("negative_text")
        public String negativeText = "暂不开启";

        @SerializedName("max_count_transcode_popover")
        public int maxCountTranscodePopover = 3;

        @SerializedName("max_count_transcode_dialog")
        public int maxCountTranscodeDialog = 3;

        @SerializedName("max_delay_transcode_dialog")
        public int maxDelayTranscodeDialog = 5000;

        @SerializedName("max_delay_transcode_hide_dialog")
        public int maxDelayTranscodeHideLoading = 300;

        public final int getMaxCountTranscodeDialog() {
            return this.maxCountTranscodeDialog;
        }

        public final int getMaxCountTranscodePopover() {
            return this.maxCountTranscodePopover;
        }

        public final int getMaxDelayTranscodeDialog() {
            return this.maxDelayTranscodeDialog;
        }

        public final int getMaxDelayTranscodeHideLoading() {
            return this.maxDelayTranscodeHideLoading;
        }

        public final int getMaxDelayTranscodeHideLoadingOpt() {
            return this.maxDelayTranscodeHideLoadingOpt;
        }

        public final String getNegativeText() {
            return this.negativeText;
        }

        public final String getPositiveText() {
            return this.positiveText;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setMaxCountTranscodeDialog(int i) {
            this.maxCountTranscodeDialog = i;
        }

        public final void setMaxCountTranscodePopover(int i) {
            this.maxCountTranscodePopover = i;
        }

        public final void setMaxDelayTranscodeDialog(int i) {
            this.maxDelayTranscodeDialog = i;
        }

        public final void setMaxDelayTranscodeHideLoading(int i) {
            this.maxDelayTranscodeHideLoading = i;
        }

        public final void setMaxDelayTranscodeHideLoadingOpt(int i) {
            this.maxDelayTranscodeHideLoadingOpt = i;
        }

        public final void setNegativeText(String str) {
            this.negativeText = str;
        }

        public final void setPositiveText(String str) {
            this.positiveText = str;
        }

        public final void setSubTitle(String str) {
            this.subTitle = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }
    }

    public static TranscodeDialogConfig LIZ() {
        return (TranscodeDialogConfig) LIZIZ.getValue();
    }

    static {
        TranscodeDialogConfig transcodeDialogConfig = new TranscodeDialogConfig();
        transcodeDialogConfig.setTitle("开启阅读模式，无广告清爽阅读");
        transcodeDialogConfig.setSubTitle("抖音智能广告屏蔽，内容清爽、排版清晰，直接阅读");
        transcodeDialogConfig.setPositiveText("立即开启");
        transcodeDialogConfig.setNegativeText("暂不开启");
        LIZ = transcodeDialogConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(95));
    }
}
