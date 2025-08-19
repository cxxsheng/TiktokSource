package com.ss.android.ugc.aweme.im.sdk.msgdetail.util;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS896S0100000_12;

/* loaded from: classes5.dex */
public final class IMStoryVideoUtil {
    public final Object LIZ;
    public final Message LIZIZ;
    public final Pair<String, String> LIZJ;

    public final void LIZ() {
        StoryVideoContent storyVideoContent = null;
        IMLog2.LJIIJ(IMModuleTag.SAVE_VIDEO, "downloadVideo start new way", null);
        Message message = this.LIZIZ;
        Object obj = this.LIZ;
        if (obj instanceof StoryVideoContent) {
            storyVideoContent = (StoryVideoContent) obj;
        }
        MediaProcessor.LJII(message, storyVideoContent, new ALambdaS896S0100000_12(this, 466));
    }

    public IMStoryVideoUtil(BaseContent baseContent, Message message, Pair pair) {
        this.LIZ = baseContent;
        this.LIZIZ = message;
        this.LIZJ = pair;
    }
}
