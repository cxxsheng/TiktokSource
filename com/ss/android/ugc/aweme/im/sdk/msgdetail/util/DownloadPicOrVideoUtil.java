package com.ss.android.ugc.aweme.im.sdk.msgdetail.util;

import X.C0MGT;
import X.C1740710vI2;
import X.C1754270vdu;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogImageUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemImageContent;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class DownloadPicOrVideoUtil {
    public final void LIZIZ(Context context, UrlModel urlModel, Message message) {
        Intrinsics.checkNotNullParameter(context, "context");
        MediaProcessor.LJFF(message, urlModel, new ALambdaS896S0100000_12(this, 465));
    }

    public static void LIZ(DownloadPicOrVideoUtil downloadPicOrVideoUtil, Message message, Aweme aweme) {
        String extra;
        Integer intOrNull;
        PlogItemImageContent plogItemImageContent;
        PlogImageUrlModel resourceUrl;
        PlogElement plogElement;
        if (message == null) {
            IMLog.i("msg is null");
            return;
        }
        Context contextLJ = C1740710vI2.LJ();
        if (contextLJ == null) {
            contextLJ = C1740710vI2.LIZJ();
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        PlogItemBaseContent realContent = null;
        if (!(baseContentLJLIL instanceof StoryPictureContent) && !(baseContentLJLIL instanceof OnlyPictureContent)) {
            if (baseContentLJLIL instanceof StoryVideoContent) {
                Intrinsics.checkNotNull(contextLJ);
                IMExtKt.LJIJI(contextLJ);
                ((StoryVideoContent) baseContentLJLIL).getVideo();
                new IMStoryVideoUtil(baseContentLJLIL, message, null).LIZ();
                return;
            }
            if (!(baseContentLJLIL instanceof AIPlogMsgContent) || aweme == null || (extra = aweme.getExtra()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(extra)) == null) {
                return;
            }
            int iIntValue = intOrNull.intValue();
            List<PlogElement> plogElements = ((AIPlogMsgContent) baseContentLJLIL).getPlogElements();
            if (plogElements != null && (plogElement = (PlogElement) CollectionsKt___CollectionsKt.getOrNull(plogElements, iIntValue)) != null) {
                realContent = plogElement.getRealContent();
            }
            if (!(realContent instanceof PlogItemImageContent) || (plogItemImageContent = (PlogItemImageContent) realContent) == null || (resourceUrl = plogItemImageContent.getResourceUrl()) == null) {
                return;
            }
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(resourceUrl.getUri());
            urlModel.setUrlList(resourceUrl.getUrlList());
            Intrinsics.checkNotNull(contextLJ);
            downloadPicOrVideoUtil.LIZIZ(contextLJ, urlModel, message);
            return;
        }
        C0MGT.LIZIZ(message, "", null, new ALambdaS229S0300000_6(downloadPicOrVideoUtil, contextLJ, message, 19));
    }
}
