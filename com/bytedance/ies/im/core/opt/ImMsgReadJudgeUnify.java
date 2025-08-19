package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("p_im_sdk_read_judge_unify")
/* loaded from: classes.dex */
public final class ImMsgReadJudgeUnify {
    public static final ImMsgReadJudgeUnify INSTANCE = new ImMsgReadJudgeUnify();

    @Group(isDefault = true, value = "开启")
    public static final boolean DEFAULT = true;
    public static final boolean enable = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getEnable() {
        return enable;
    }
}
