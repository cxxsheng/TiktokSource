package com.ss.android.ugc.aweme.im.sdk.model;

import O.O;
import X.C0WXH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes24.dex */
public final class AIDoubleTopicUpdateResponse extends BaseResponse {

    @SerializedName("hello_msg")
    public String a;
    public AIDoubleHelloMsgPreviewInfo b;

    public final AIDoubleHelloMsgPreviewInfo LJJLIIIJLJLI() {
        AIDoubleHelloMsgPreviewInfo aIDoubleHelloMsgPreviewInfo;
        AIDoubleHelloMsgPreviewInfo aIDoubleHelloMsgPreviewInfo2 = this.b;
        if (aIDoubleHelloMsgPreviewInfo2 != null) {
            return aIDoubleHelloMsgPreviewInfo2;
        }
        try {
            aIDoubleHelloMsgPreviewInfo = (AIDoubleHelloMsgPreviewInfo) C0WXH.LIZ(this.a, AIDoubleHelloMsgPreviewInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mo.aid2", "pahel1ms", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("AIDoubleTopicUpdateResponse", O.C("parseHelloMsg error,", e.getMessage()));
            aIDoubleHelloMsgPreviewInfo = null;
        }
        this.b = aIDoubleHelloMsgPreviewInfo;
        return aIDoubleHelloMsgPreviewInfo;
    }
}
