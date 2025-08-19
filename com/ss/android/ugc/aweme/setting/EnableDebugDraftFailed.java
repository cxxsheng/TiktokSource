package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_debug_draft_failed")
/* loaded from: classes2.dex */
public final class EnableDebugDraftFailed {

    @Group("模拟草稿拷贝失败")
    public static final int COPY_FILE_FAILED = 9;

    @Group(isDefault = true, value = "正常草稿")
    public static final int DEFAULT = 0;

    @Group("infini草稿损坏")
    public static final int INFINI_DRAFT_INVALID = 4;

    @Group("infini草稿保存失败")
    public static final int INFINI_SAVE_FAILED = 2;
    public static final EnableDebugDraftFailed INSTANCE = new EnableDebugDraftFailed();

    @Group("普通草稿损坏")
    public static final int NORMAL_DRAFT_INVALID = 3;

    @Group("普通草稿保存失败")
    public static final int NORMAL_SAVE_FAILED = 1;

    @Group("预发布存草稿失败")
    public static final int PRE_PUBLISH_SAVE_FAILED = 5;

    @Group("取消发布后草稿校验失败")
    public static final int PUBLISH_CANCEL_DRAFT_INVALID = 8;

    @Group("发布失败后草稿校验失败")
    public static final int PUBLISH_ERROR_DRAFT_INVALID = 7;

    @Group("发布存草稿失败")
    public static final int PUBLISH_SAVE_FAILED = 6;

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "enable_debug_draft_failed", 31744, 0);
    }

    @JvmStatic
    public static final boolean isCopyFailed() {
        if (getValue() == 9) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isInfiniLoadFailed() {
        if (getValue() == 4) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isInfiniSaveFailed() {
        if (getValue() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isNormalLoadFailed() {
        if (getValue() == 3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isNormalSaveFailed() {
        if (getValue() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isPublishCancelFailed() {
        if (getValue() == 8) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isPublishErrorFailed() {
        if (getValue() == 7) {
            return true;
        }
        return false;
    }
}
