package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action;

import X.AbstractC1744600vOJ;
import X.C1737400vCh;
import X.C1737410vCi;
import X.C1737420vCj;
import X.C1738990vFG;
import X.C1744480vO7;
import X.C1744490vO8;
import X.C1744520vOB;
import X.C1744610vOK;
import X.C1744620vOL;
import X.C1744830vOg;
import X.C1745040vP1;
import X.C1752400vat;
import X.C470940ISb;
import X.C559630LqQ;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS308S0300000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PhotoMessageSenderAction extends AbstractC1744600vOJ {
    public final C1744610vOK LIZ;
    public final Function1<C1744620vOL, Unit> LIZIZ;

    @Override // X.AbstractC1744600vOJ
    public final IInlineManager LIZLLL() {
        IInlineManager.LIZ.getClass();
        return IInlineManager.Companion.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1745080vP5
    public final void LIZ(C1744610vOK uploadContext) {
        C1744830vOg c1744830vOg;
        C1744620vOL c1744620vOL;
        Message message;
        BaseContent baseContent;
        StoryPictureContent storyPictureContent;
        UrlModel urlModelLIZIZ;
        EncryptUrlModel encryptUrlModel;
        String str;
        EncryptedVideoContent encryptedVideoContent;
        C1744520vOB c1744520vOB;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        C1737420vCj c1737420vCj = uploadContext.LIZIZ;
        Intrinsics.checkNotNull(c1737420vCj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.MessageActionParams");
        C1737400vCh c1737400vCh = (C1737400vCh) c1737420vCj;
        C1745040vP1 c1745040vP1 = uploadContext.LIZJ;
        String str2 = null;
        if (c1745040vP1 != null) {
            c1744830vOg = c1745040vP1.LIZ;
            c1744620vOL = c1745040vP1.LIZIZ;
        } else {
            c1744830vOg = null;
            c1744620vOL = null;
        }
        if (c1744620vOL == null) {
            C559630LqQ.LJFF("PhotoMessageSenderAction onFinish messageSendResultParams == null", false, false, false, 14);
            IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "PhotoMessageSenderAction onFinish messageSendResultParams == null", null);
            return;
        }
        C1738990vFG c1738990vFG = uploadContext.LIZLLL;
        if (c1738990vFG != null) {
            MultimediaSendLogger.LIZ.getClass();
            MultimediaSendLogger.LIZLLL(c1738990vFG);
        }
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoMessageSenderAction onFinish start isSendDirect ");
        sb.append(c1737400vCh.LIZ);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c1744830vOg != null && !c1744830vOg.LIZ) {
            IMLog2.LJIIJ(iMModuleTag, "PhotoMessageSenderAction onFinish upload fail ", null);
            final Message message2 = c1744620vOL.LIZ;
            if (message2 != null) {
                C470940ISb.LIZIZ(new Runnable() { // from class: X.0Mk9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        message2.setMsgStatus(3);
                        Message message3 = message2;
                        UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                        builder.LIZJ = true;
                        builder.LIZIZ = true;
                        C1736770vBg.LIZ(message3, null, null, builder.LIZ());
                    }
                });
                return;
            }
            return;
        }
        if (c1737400vCh.LIZ || (message = c1744620vOL.LIZ) == null) {
            return;
        }
        C1744480vO7 c1744480vO7 = uploadContext.LIZ;
        if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO7) != null) {
            baseContent = c1744520vOB.LJIILL;
        } else {
            baseContent = null;
        }
        if (baseContent instanceof StoryPictureContent) {
            storyPictureContent = (StoryPictureContent) baseContent;
            if (storyPictureContent != null) {
                if (c1744830vOg != null) {
                    encryptedVideoContent = c1744830vOg.LJIIIIZZ;
                } else {
                    encryptedVideoContent = null;
                }
                storyPictureContent.setLivePhotoVideo(encryptedVideoContent);
            }
        } else {
            storyPictureContent = null;
        }
        Map<String, String> map = c1737400vCh.LJIIIZ;
        if (map != null && (str = map.get("base_content_aiext")) != null && str.length() > 0 && storyPictureContent != null) {
            storyPictureContent.setAiExt(str);
        }
        if (c1744830vOg != null) {
            urlModelLIZIZ = c1744830vOg.LIZIZ();
        } else {
            urlModelLIZIZ = null;
        }
        if ((urlModelLIZIZ instanceof EncryptUrlModel) && (encryptUrlModel = (EncryptUrlModel) urlModelLIZIZ) != null && storyPictureContent != null) {
            storyPictureContent.setUrl(encryptUrlModel);
        }
        C1744480vO7 c1744480vO72 = uploadContext.LIZ;
        if ((c1744480vO72 instanceof C1744520vOB) && c1744480vO72 != null) {
            str2 = c1744480vO72.LJIIIZ;
        }
        C1752400vat.LIZJ(str2, c1737400vCh.LIZLLL, LIZLLL(), "new_message_sender_photo", storyPictureContent, true, new ALambdaS610S0200000_34(this, uploadContext, 23), new ALambdaS308S0300000_34(message, storyPictureContent, uploadContext, 20));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoMessageSenderAction(C1744610vOK inputContext, Function1<? super C1744620vOL, Unit> onMessageHandle) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(onMessageHandle, "onMessageHandle");
        this.LIZ = inputContext;
        this.LIZIZ = onMessageHandle;
    }

    @Override // X.AbstractC1744600vOJ
    public final C1737410vCi LJ(C1744610vOK uploadContext, C1737400vCh messageActionParams) {
        PhotoParam photoParam;
        C1745040vP1 c1745040vP1;
        C1744830vOg c1744830vOg;
        UrlModel urlModelLIZIZ;
        EncryptUrlModel encryptUrlModel;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(messageActionParams, "messageActionParams");
        BaseContent baseContent = messageActionParams.LJFF;
        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent");
        StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
        C1744490vO8 c1744490vO8 = messageActionParams.LJII;
        if (c1744490vO8 != null) {
            photoParam = c1744490vO8.LJII;
        } else {
            photoParam = null;
        }
        if (messageActionParams.LIZ && (c1745040vP1 = uploadContext.LIZJ) != null && (c1744830vOg = c1745040vP1.LIZ) != null && (urlModelLIZIZ = c1744830vOg.LIZIZ()) != null && (urlModelLIZIZ instanceof EncryptUrlModel) && (encryptUrlModel = (EncryptUrlModel) urlModelLIZIZ) != null) {
            IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMessageSendFillData update url ");
            sb.append(encryptUrlModel);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            storyPictureContent.setUrl(encryptUrlModel);
        }
        return new C1737410vCi(new ALambdaS865S0100000_34(storyPictureContent, 696), new ALambdaS559S0200000_34(messageActionParams, photoParam, 58), new ALambdaS559S0200000_34(this, photoParam, 59), new ALambdaS559S0200000_34(this, storyPictureContent, 60));
    }

    @Override // X.AbstractC1744600vOJ
    public final void LJI(long j, Message message, boolean z) {
        String videoPath;
        VideoParam videoParam;
        C1744610vOK c1744610vOK = this.LIZ;
        if (c1744610vOK.LIZ.LJIIJ) {
            C1737420vCj c1737420vCj = c1744610vOK.LIZIZ;
            Intrinsics.checkNotNull(c1737420vCj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.MessageActionParams");
            C1744490vO8 c1744490vO8 = ((C1737400vCh) c1737420vCj).LJII;
            if (c1744490vO8 != null && (videoParam = c1744490vO8.LJIIIIZZ) != null) {
                videoPath = videoParam.getVideoPath();
            } else {
                videoPath = null;
            }
            if (message != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livephoto/upload, onSendOrAddMessageFinish add videoPath ");
                sb.append(videoPath);
                IMLog.i(StringBuilderCache.release(sb));
                Map<String, String> localExt = message.getLocalExt();
                if (videoPath == null) {
                    videoPath = "";
                }
                localExt.put("live_photo_local_video_path", videoPath);
            }
        }
        C1744620vOL c1744620vOL = new C1744620vOL();
        c1744620vOL.LIZ = message;
        c1744620vOL.LIZIZ = Boolean.valueOf(z);
        c1744620vOL.LIZJ = j;
        c1744620vOL.LIZLLL = System.currentTimeMillis();
        this.LIZIZ.invoke(c1744620vOL);
    }

    @Override // X.AbstractC1744600vOJ
    public final void LIZJ(C1744610vOK uploadContext, BaseContent content, String inlineString, boolean z) {
        C1744830vOg c1744830vOg;
        StoryPictureContent storyPictureContent;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(inlineString, "inlineString");
        UrlModel urlModelLIZIZ = null;
        if (z) {
            if ((content instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) content) != null) {
                storyPictureContent.setInlinePic(inlineString);
                return;
            }
            return;
        }
        C1745040vP1 c1745040vP1 = uploadContext.LIZJ;
        if (c1745040vP1 != null && (c1744830vOg = c1745040vP1.LIZ) != null) {
            urlModelLIZIZ = c1744830vOg.LIZIZ();
        }
        C1752400vat.LIZLLL(content, urlModelLIZIZ, inlineString);
    }
}
