package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action;

import X.AbstractC1744600vOJ;
import X.C1737400vCh;
import X.C1737410vCi;
import X.C1737420vCj;
import X.C1744490vO8;
import X.C1744610vOK;
import X.C1744620vOL;
import X.C1744830vOg;
import X.C1745040vP1;
import X.C1745320vPT;
import X.C1752400vat;
import X.C20433614qh;
import X.C525130Kbs;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VideoMessageSenderAction extends AbstractC1744600vOJ {
    public final Function1<C1744620vOL, Unit> LIZ;

    @Override // X.AbstractC1744600vOJ
    public final IInlineManager LIZLLL() {
        IInlineManager.LIZ.getClass();
        return IInlineManager.Companion.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoMessageSenderAction(Function1<? super C1744620vOL, Unit> onMessageHandle) {
        Intrinsics.checkNotNullParameter(onMessageHandle, "onMessageHandle");
        this.LIZ = onMessageHandle;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    @Override // X.InterfaceC1745080vP5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1744610vOK r15) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action.VideoMessageSenderAction.LIZ(X.0vOK):void");
    }

    @Override // X.AbstractC1744600vOJ
    public final C1737410vCi LJ(C1744610vOK uploadContext, C1737400vCh messageActionParams) {
        VideoParam videoParam;
        C1745040vP1 c1745040vP1;
        C1744830vOg c1744830vOg;
        UrlModel imageContent;
        EncryptUrlModel encryptUrlModel;
        String uri;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(messageActionParams, "messageActionParams");
        BaseContent baseContent = messageActionParams.LJFF;
        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
        StoryVideoContent storyVideoContent = (StoryVideoContent) baseContent;
        C1744490vO8 c1744490vO8 = messageActionParams.LJII;
        if (c1744490vO8 != null) {
            videoParam = c1744490vO8.LJIIIIZZ;
        } else {
            videoParam = null;
        }
        String str = uploadContext.LIZ.LJIIIZ;
        if (messageActionParams.LIZ && (c1745040vP1 = uploadContext.LIZJ) != null && (c1744830vOg = c1745040vP1.LIZ) != null) {
            if (c1744830vOg.LIZLLL) {
                imageContent = c1744830vOg.LJII;
            } else {
                ImResCacheModel imResCacheModel = c1744830vOg.LJFF;
                if (imResCacheModel != null) {
                    imageContent = imResCacheModel.getImageContent();
                } else {
                    imageContent = null;
                }
            }
            EncryptedVideoContent encryptedVideoContentLIZ = c1744830vOg.LIZ();
            if (encryptedVideoContentLIZ != null && imageContent != null) {
                ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(1, null, str);
                if (imResCacheModelLIZJ != null && imResCacheModelLIZJ.isValid()) {
                    ArrayList arrayList = new ArrayList();
                    if (imResCacheModelLIZJ.getUrlModel() != null) {
                        UrlModel urlModel = imResCacheModelLIZJ.getUrlModel();
                        if (urlModel == null || (uri = urlModel.getUri()) == null) {
                            uri = "";
                        }
                        arrayList.add(uri);
                    }
                    storyVideoContent.setCheckPics(CollectionsKt___CollectionsKt.toList(arrayList));
                    IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoMessageSenderAction getMessageSendFillData checkPics ");
                    sb.append(arrayList);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
                if (imageContent instanceof EncryptUrlModel) {
                    encryptUrlModel = (EncryptUrlModel) imageContent;
                } else {
                    encryptUrlModel = null;
                }
                storyVideoContent.setPoster(encryptUrlModel);
                storyVideoContent.setVideo(encryptedVideoContentLIZ);
                IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "VideoMessageSenderAction getMessageSendFillData set encryptVideoContent", null);
            }
        }
        return new C1737410vCi(new ALambdaS865S0100000_34(storyVideoContent, 697), new ALambdaS559S0200000_34(messageActionParams, videoParam, 61), new ALambdaS559S0200000_34(uploadContext, storyVideoContent, 62), new ALambdaS559S0200000_34(videoParam, storyVideoContent, 63));
    }

    public static void LJII(C1744610vOK uploadContext, boolean z) {
        BaseContent baseContent;
        StoryVideoContent storyVideoContent;
        Message message;
        C1744620vOL c1744620vOL;
        Message message2;
        C1744620vOL c1744620vOL2;
        C1744620vOL c1744620vOL3;
        C1737400vCh c1737400vCh;
        C1744620vOL c1744620vOL4;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        if (!z) {
            IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "setCompileResult !isCompileSuc", null);
            return;
        }
        if (uploadContext.LIZ.LJIILJJIL == null) {
            IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "setCompileResult no need to  update attachment", null);
            return;
        }
        C1745040vP1 c1745040vP1 = uploadContext.LIZJ;
        if (c1745040vP1 != null && (c1744620vOL4 = c1745040vP1.LIZIZ) != null && c1744620vOL4.LJ) {
            IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "setCompileResult has update attachment", null);
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        IMLog2.LJIIJ(iMModuleTag, "setCompileResult start", null);
        C1737420vCj c1737420vCj = uploadContext.LIZIZ;
        if ((c1737420vCj instanceof C1737400vCh) && (c1737400vCh = (C1737400vCh) c1737420vCj) != null) {
            baseContent = c1737400vCh.LJFF;
        } else {
            baseContent = null;
        }
        if ((baseContent instanceof StoryVideoContent) && (storyVideoContent = (StoryVideoContent) baseContent) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCompileResult start localVideo ");
            sb.append(storyVideoContent.getLocalVideo());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            String localVideo = storyVideoContent.getLocalVideo();
            if (localVideo == null || localVideo.length() == 0) {
                storyVideoContent.setLocalVideo(uploadContext.LIZ.LJIIIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setCompileResult message ");
                C1745040vP1 c1745040vP12 = uploadContext.LIZJ;
                if (c1745040vP12 != null && (c1744620vOL3 = c1745040vP12.LIZIZ) != null) {
                    message = c1744620vOL3.LIZ;
                } else {
                    message = null;
                }
                sb2.append(message);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                C1745040vP1 c1745040vP13 = uploadContext.LIZJ;
                if (c1745040vP13 != null && (c1744620vOL = c1745040vP13.LIZIZ) != null && (message2 = c1744620vOL.LIZ) != null) {
                    String localVideo2 = storyVideoContent.getLocalVideo();
                    List<Attachment> attachments = message2.getAttachments();
                    if (attachments == null) {
                        attachments = new ArrayList<>();
                    }
                    if (attachments.size() >= 2) {
                        attachments.get(1).setMsgUuid(message2.getUuid());
                        attachments.get(1).setLocalPath(localVideo2);
                        message2.setAttachments(attachments);
                        if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
                            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                            builder.LJFF = true;
                            messageOperatorImplLIZ.LJIILIIL(message2, null, builder.LIZ());
                        } else {
                            C1745320vPT.LIZ().getClass();
                            C20433614qh.LJIIZILJ().LLIL(message2);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("setCompileResult updateMessageAttachment suc ");
                        sb3.append(attachments);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                    } else {
                        IMLog2.LJIIJ(iMModuleTag, "setCompileResult attachments data error", null);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("setCompileResult ");
                    sb4.append(storyVideoContent.getLocalVideo());
                    sb4.append(" suc");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                    C1745040vP1 c1745040vP14 = uploadContext.LIZJ;
                    if (c1745040vP14 != null && (c1744620vOL2 = c1745040vP14.LIZIZ) != null) {
                        c1744620vOL2.LJ = true;
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1744600vOJ
    public final void LJI(long j, Message message, boolean z) {
        C1744620vOL c1744620vOL = new C1744620vOL();
        c1744620vOL.LIZ = message;
        c1744620vOL.LIZIZ = Boolean.valueOf(z);
        c1744620vOL.LIZJ = j;
        c1744620vOL.LIZLLL = System.currentTimeMillis();
        this.LIZ.invoke(c1744620vOL);
    }

    @Override // X.AbstractC1744600vOJ
    public final void LIZJ(C1744610vOK uploadContext, BaseContent content, String inlineString, boolean z) throws NoSuchAlgorithmException, InvalidKeyException {
        C1744830vOg c1744830vOg;
        StoryVideoContent storyVideoContent;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(inlineString, "inlineString");
        EncryptedVideoContent encryptedVideoContentLIZ = null;
        if (z) {
            if ((content instanceof StoryVideoContent) && (storyVideoContent = (StoryVideoContent) content) != null) {
                storyVideoContent.setInlinePic(inlineString);
                return;
            }
            return;
        }
        C1745040vP1 c1745040vP1 = uploadContext.LIZJ;
        if (c1745040vP1 != null && (c1744830vOg = c1745040vP1.LIZ) != null) {
            encryptedVideoContentLIZ = c1744830vOg.LIZ();
        }
        C1752400vat.LJ(content, encryptedVideoContentLIZ, inlineString);
    }
}
