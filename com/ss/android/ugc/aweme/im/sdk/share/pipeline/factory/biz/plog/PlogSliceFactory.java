package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.plog;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.PlogMsgUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogSliceFactory extends AbstractC1845090y0O<AIPlogMsgContent> {
    public static volatile PlogSliceFactory LIZIZ;

    public static PlogSliceFactory LJFF() {
        if (LIZIZ == null) {
            synchronized (PlogSliceFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlogSliceFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return content.LIZ instanceof AIPlogMsgContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<AIPlogMsgContent> input, C1847130y3g shareContext) {
        Message message;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Serializable serializable = shareContext.LIZJ.getExtras().getSerializable("share_cur_message");
        if (serializable != null && (serializable instanceof Message) && (message = (Message) serializable) != null) {
            Lazy lazy = PlogMsgUtils.LIZ;
            Map<String, String> sendMsgLocalExt = input.LIZJ;
            Intrinsics.checkNotNullParameter(sendMsgLocalExt, "sendMsgLocalExt");
            for (Object obj : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"stream_disturbed_plog_index", "stream_disturbed_text_index", "is_stream_finish", "is_stream_disturbed"})) {
                String str = message.getLocalExt().get(obj);
                if (str != null) {
                    sendMsgLocalExt.put(obj, str);
                }
            }
        }
    }
}
