package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("inner_push_issue_fix_setting")
/* loaded from: classes44.dex */
public final class InnerPushIssueFixSettings {
    public static final InnerPushIssueFixSettings INSTANCE = new InnerPushIssueFixSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final Config DEFAULT = new Config(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(355));

    public static final class Config {

        @SerializedName("local_exit_init_queue_fix")
        public final Boolean fixExitInit;

        @SerializedName("im_push_concurrent_error_fix")
        public final Boolean imPushConcurrentErrorFix;

        @SerializedName("im_push_msg_read_fix")
        public final Boolean imPushMsgReadFix;

        @SerializedName("im_push_msg_sender_show_self")
        public final Boolean imPushSenderSelfFix;

        @SerializedName("normative_banner_ui_fix")
        public final Boolean normativeBannerUIFix;

        @SerializedName("normative_banner_ui_tag_fix")
        public final Boolean normativeBannerUITagFix;

        @SerializedName("pop_view_dismiss_callback_fix")
        public final Boolean popViewDismissCallbackFix;

        @SerializedName("fold_device_push_width_fix")
        public final Boolean pushWidthFix;

        @SerializedName("access_pop_view_recheck")
        public final Boolean shouldRecheck;

        @SerializedName("im_push_ug_new_push_setting_fix")
        public final Boolean ugNewPushSettingFix;

        @SerializedName("im_push_visible_detect")
        public final Boolean visibleDetectFix;

        public final Boolean getFixExitInit() {
            return this.fixExitInit;
        }

        public final Boolean getImPushConcurrentErrorFix() {
            return this.imPushConcurrentErrorFix;
        }

        public final Boolean getImPushMsgReadFix() {
            return this.imPushMsgReadFix;
        }

        public final Boolean getImPushSenderSelfFix() {
            return this.imPushSenderSelfFix;
        }

        public final Boolean getNormativeBannerUIFix() {
            return this.normativeBannerUIFix;
        }

        public final Boolean getNormativeBannerUITagFix() {
            return this.normativeBannerUITagFix;
        }

        public final Boolean getPopViewDismissCallbackFix() {
            return this.popViewDismissCallbackFix;
        }

        public final Boolean getPushWidthFix() {
            return this.pushWidthFix;
        }

        public final Boolean getShouldRecheck() {
            return this.shouldRecheck;
        }

        public final Boolean getUgNewPushSettingFix() {
            return this.ugNewPushSettingFix;
        }

        public final Boolean getVisibleDetectFix() {
            return this.visibleDetectFix;
        }

        public Config() {
            this(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
        }

        public Config(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11) {
            this.imPushMsgReadFix = bool;
            this.imPushSenderSelfFix = bool2;
            this.ugNewPushSettingFix = bool3;
            this.visibleDetectFix = bool4;
            this.shouldRecheck = bool5;
            this.pushWidthFix = bool6;
            this.fixExitInit = bool7;
            this.popViewDismissCallbackFix = bool8;
            this.normativeBannerUIFix = bool9;
            this.normativeBannerUITagFix = bool10;
            this.imPushConcurrentErrorFix = bool11;
        }
    }

    public final Config getDEFAULT() {
        return DEFAULT;
    }

    private final Config getConfig() {
        return (Config) config$delegate.getValue();
    }

    @JvmStatic
    public static final boolean fixExitInit() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getFixExitInit(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean fixImPushMsgRead() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getImPushMsgReadFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean fixImPushSenderSelf() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getImPushSenderSelfFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean fixUgNewPushSetting() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getUgNewPushSettingFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean fixVisibleDetect() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getVisibleDetectFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean imPushConcurrentErrorFix() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getImPushConcurrentErrorFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean normativeBannerUIFix() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getNormativeBannerUIFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean normativeBannerUITagFix() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getNormativeBannerUITagFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean popViewDismissCallbackFix() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getPopViewDismissCallbackFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean pushWidthFix() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getPushWidthFix(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean shouldRecheck() {
        return Intrinsics.areEqual(INSTANCE.getConfig().getShouldRecheck(), Boolean.TRUE);
    }
}
