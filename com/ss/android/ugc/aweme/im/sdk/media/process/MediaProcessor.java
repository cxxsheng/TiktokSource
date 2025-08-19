package com.ss.android.ugc.aweme.im.sdk.media.process;

import X.AbstractC2354141Gyn;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C1GMQ;
import X.C2344011GiS;
import X.C2344021GiT;
import X.C2353921GyR;
import X.C2353931GyS;
import X.C2353941GyT;
import X.C2353951GyU;
import X.C2353961GyV;
import X.C2353991GyY;
import X.C2354061Gyf;
import X.C2354091Gyi;
import X.C2354121Gyl;
import X.C2354131Gym;
import X.C2354161Gyp;
import X.C559630LqQ;
import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.media.process.livePhoto.LivePhotoPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.sdk.media.process.pic.PicPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.sdk.media.process.video.VideoPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S0400000_51;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS47S1400000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public final class MediaProcessor {
    public static final MediaProcessor LIZ = new MediaProcessor();

    public static void LIZ(Message message, UrlModel urlModel) {
        if (message == null && urlModel == null) {
            C559630LqQ.LJFF("checkImageParams currentMessage and saveUrlModel can not be null", false, false, false, 14);
            IMLog2.LIZJ(IMModuleTag.IM_MEDIA, "checkImageParams saveLivePhotoToAlbum checkParams error");
        }
    }

    public static void LIZIZ(C2354161Gyp c2354161Gyp, C2353951GyU c2353951GyU) {
        Map<String, String> logParams = C2354061Gyf.LIZ(c2354161Gyp, c2353951GyU);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadMob logParams ");
        sb.append(logParams);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String str = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        C1866710yZG.LJFF("im_media_file_download", logParams);
    }

    public static void LJ(Message message, Function1 pictureProcessResult) {
        Intrinsics.checkNotNullParameter(pictureProcessResult, "pictureProcessResult");
        C1GMQ c1gmq = new C1GMQ();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c1gmq.LIZIZ.LIZLLL = true;
        ALambdaS523S0200000_51 aLambdaS523S0200000_51 = new ALambdaS523S0200000_51(objectRef, (Ref.ObjectRef<AlertDialog>) c1gmq, (C1GMQ) 27);
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(objectRef, 259);
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "saveLivePhotoToAlbum start", null);
        LivePhotoPermissionCheckProcess livePhotoPermissionCheckProcess = new LivePhotoPermissionCheckProcess();
        AbstractC2354141Gyn abstractC2354141Gyn = new AbstractC2354141Gyn<C2353941GyT, C2354121Gyl>() { // from class: X.1Gyb
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353941GyT c2353941GyT, Function1<? super C2354121Gyl, Unit> outputcallback) {
                C2353941GyT inputContext = c2353941GyT;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = inputContext.LJII;
                String str2 = inputContext.LJIIIIZZ;
                boolean zLIZ = C1900090zR6.LIZ(str);
                boolean zLIZ2 = C1900090zR6.LIZ(str2);
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SaveLivePhotoToAlbumProcess process imagePath = ");
                sb.append(str);
                sb.append(", checkImagePathExists = ");
                sb.append(zLIZ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SaveLivePhotoToAlbumProcess process videoPath = ");
                sb2.append(str2);
                sb2.append(", checkVideoPathExists = ");
                sb2.append(zLIZ2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                if (zLIZ && zLIZ2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C0KV4.LIZ);
                    sb3.append("decode_live_photo_");
                    sb3.append(System.currentTimeMillis());
                    String strRelease = StringBuilderCache.release(sb3);
                    C515730K4i c515730K4iLIZ = C515740K4j.LIZ(str, str2, strRelease);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("SaveLivePhotoToAlbumProcess encodeLivePhoto result ");
                    sb4.append(c515730K4iLIZ);
                    sb4.append(" checkFileExists ");
                    sb4.append(C1900090zR6.LIZ(strRelease));
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                    String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) c515730K4iLIZ.LIZ);
                    inputContext.LJIIJJI = c515730K4iLIZ.LIZIZ;
                    inputContext.LIZIZ.LJ = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (c515730K4iLIZ.LIZJ == 0) {
                        inputContext.LJIIIZ = str3;
                        AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn2 = this.LIZIZ;
                        if (abstractC2354141Gyn2 != 0) {
                            abstractC2354141Gyn2.LIZ(inputContext, outputcallback);
                            return;
                        }
                        C2354121Gyl c2354121Gyl = new C2354121Gyl();
                        c2354121Gyl.LIZ = true;
                        c2354121Gyl.LJFF = str3;
                        outputcallback.invoke(c2354121Gyl);
                        return;
                    }
                    C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
                    c2354121Gyl2.LIZ = false;
                    c2354121Gyl2.LIZJ = -7;
                    c2354121Gyl2.LIZLLL = "encodeLivePhoto live photo fail";
                    c2354121Gyl2.LIZIZ = this.LIZ;
                    outputcallback.invoke(c2354121Gyl2);
                    return;
                }
                C2354121Gyl c2354121Gyl3 = new C2354121Gyl();
                c2354121Gyl3.LIZ = true;
                c2354121Gyl3.LIZJ = -7;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("file not exists ");
                sb5.append(str);
                c2354121Gyl3.LIZLLL = StringBuilderCache.release(sb5);
                outputcallback.invoke(c2354121Gyl3);
            }
        };
        C2353961GyV c2353961GyV = new C2353961GyV();
        c2353961GyV.LIZIZ = abstractC2354141Gyn;
        Pair pair = TuplesKt.to(c2353961GyV, abstractC2354141Gyn);
        AbstractC2354141Gyn<Input, Output> next = (AbstractC2354141Gyn) pair.getFirst();
        Intrinsics.checkNotNullParameter(next, "next");
        livePhotoPermissionCheckProcess.LIZIZ = next;
        AbstractC2354141Gyn abstractC2354141Gyn2 = (AbstractC2354141Gyn) pair.getSecond();
        AbstractC2354141Gyn abstractC2354141Gyn3 = new AbstractC2354141Gyn<C2353941GyT, C2354121Gyl>() { // from class: X.1Gye
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353941GyT c2353941GyT, Function1<? super C2354121Gyl, Unit> outputcallback) {
                C2353941GyT inputContext = c2353941GyT;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                if (inputContext.LJIIJJI) {
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn4 = this.LIZIZ;
                    if (abstractC2354141Gyn4 != 0) {
                        abstractC2354141Gyn4.LIZ(inputContext, outputcallback);
                        return;
                    }
                    C2354121Gyl c2354121Gyl = new C2354121Gyl();
                    c2354121Gyl.LIZ = true;
                    c2354121Gyl.LJ = inputContext.LJIIIZ;
                    c2354121Gyl.LIZIZ = this.LIZ;
                    outputcallback.invoke(c2354121Gyl);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DOUYIN_LP_");
                sb.append(System.currentTimeMillis());
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
                Context contextLIZJ = C1740710vI2.LIZJ();
                String str = inputContext.LJIIIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DOUYIN_LP_");
                sb2.append(System.currentTimeMillis());
                Uri uriLIZLLL = avTools.LIZLLL(contextLIZJ, str, StringBuilderCache.release(sb2), null, null);
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SaveLivePhotoToAlbumProcess saveToAlbum uri ");
                sb3.append(uriLIZLLL);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn5 = this.LIZIZ;
                if (abstractC2354141Gyn5 != 0) {
                    abstractC2354141Gyn5.LIZ(inputContext, outputcallback);
                    return;
                }
                C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
                c2354121Gyl2.LIZ = true;
                c2354121Gyl2.LJ = strRelease;
                c2354121Gyl2.LIZIZ = this.LIZ;
                outputcallback.invoke(c2354121Gyl2);
            }
        };
        abstractC2354141Gyn2.getClass();
        abstractC2354141Gyn2.LIZIZ = abstractC2354141Gyn3;
        C2353941GyT c2353941GyT = new C2353941GyT();
        c2353941GyT.LIZLLL = message;
        c2353941GyT.LJ = "save_live_photo_to_album";
        c2353941GyT.LJFF = "live_photo";
        c2353941GyT.LJIIJ = c1gmq;
        aLambdaS523S0200000_51.invoke(c2353941GyT);
        IMGrowthAsyncExtKt.LIZLLL(new ALambdaS167S0400000_51(livePhotoPermissionCheckProcess, (LivePhotoPermissionCheckProcess) c2353941GyT, (C2353941GyT) aLambdaS882S0100000_51, (Function0<Unit>) pictureProcessResult, (Function1<? super C2354121Gyl, Unit>) 13));
    }

    public static void LJFF(Message message, UrlModel urlModel, Function1 pictureProcessResult) {
        Intrinsics.checkNotNullParameter(pictureProcessResult, "pictureProcessResult");
        LIZ(message, urlModel);
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "saveStoryPicToAlbum start", null);
        C2344021GiT c2344021GiT = new C2344021GiT();
        c2344021GiT.LJ = "";
        LJI(c2344021GiT, message, urlModel, new ALambdaS90S0400000_12(c2344021GiT, (C2344021GiT) message, (Message) urlModel, (UrlModel) pictureProcessResult, (Function1<? super Pair<C2354121Gyl, ? extends Map<String, String>>, Unit>) 4));
    }

    public static void LJII(Message message, StoryVideoContent storyVideoContent, Function1 videoProcessResult) {
        String secretKey;
        String tosKey;
        Intrinsics.checkNotNullParameter(videoProcessResult, "videoProcessResult");
        C2344011GiS c2344011GiS = new C2344011GiS();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c2344011GiS.LIZIZ.LIZLLL = true;
        ALambdaS523S0200000_51 aLambdaS523S0200000_51 = new ALambdaS523S0200000_51(objectRef, (Ref.ObjectRef<AlertDialog>) c2344011GiS, (C2344011GiS) 29);
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(objectRef, 260);
        if (message == null && storyVideoContent == null) {
            C559630LqQ.LJFF("checkVideoParams currentMessage and storyVideoContent can not be null", false, false, false, 14);
            IMLog2.LIZJ(IMModuleTag.IM_MEDIA, "checkVideoParams currentMessage and storyVideoContent can not be null");
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        String secretKey2 = null;
        IMLog2.LJIIJ(iMModuleTag, "saveStoryVideoToAlbum start", null);
        if (storyVideoContent == null) {
            if (message != null) {
                Object contentObj = message.getContentObj();
                if ((contentObj != null || (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) && !(contentObj instanceof StoryVideoContent)) {
                    contentObj = null;
                }
                storyVideoContent = (StoryVideoContent) contentObj;
            } else {
                storyVideoContent = null;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveStoryVideoToAlbum start curStoryVideoContent ");
        sb.append(storyVideoContent);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (storyVideoContent == null) {
            IMLog2.LJIIJ(iMModuleTag, "saveStoryVideoToAlbum storyVideoContent is null", null);
            return;
        }
        EncryptedVideoContent video = storyVideoContent.getVideo();
        C2353921GyR c2353921GyR = new C2353921GyR();
        EncryptedVideoContent video2 = storyVideoContent.getVideo();
        if (video2 != null) {
            secretKey = video2.getSecretKey();
        } else {
            secretKey = null;
        }
        c2353921GyR.LIZ = secretKey;
        if (video != null) {
            tosKey = video.getTosKey();
        } else {
            tosKey = null;
        }
        c2353921GyR.LJIIIIZZ = tosKey;
        if (video != null) {
            secretKey2 = video.getSecretKey();
        }
        c2353921GyR.LJII = secretKey2;
        c2353921GyR.LIZLLL = message;
        c2353921GyR.LJ = "save_to_album";
        c2353921GyR.LJFF = UGCMonitor.TYPE_VIDEO;
        c2353921GyR.LJIILIIL = c2344011GiS;
        aLambdaS523S0200000_51.invoke(c2353921GyR);
        Pair pairLIZIZ = C2354091Gyi.LIZIZ();
        VideoPermissionCheckProcess videoPermissionCheckProcess = new VideoPermissionCheckProcess();
        AbstractC2354141Gyn<Input, Output> next = (AbstractC2354141Gyn) pairLIZIZ.getFirst();
        Intrinsics.checkNotNullParameter(next, "next");
        videoPermissionCheckProcess.LIZIZ = next;
        AbstractC2354141Gyn abstractC2354141Gyn = (AbstractC2354141Gyn) pairLIZIZ.getSecond();
        AbstractC2354141Gyn abstractC2354141Gyn2 = new AbstractC2354141Gyn<C2353921GyR, C2354131Gym>() { // from class: X.1Gyk
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353921GyR c2353921GyR2, Function1<? super C2354131Gym, Unit> outputcallback) {
                C2353921GyR inputContext = c2353921GyR2;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                if (inputContext.LJI) {
                    C2354131Gym c2354131Gym = new C2354131Gym(0);
                    c2354131Gym.LIZ = false;
                    c2354131Gym.LIZLLL = "SaveVideoToAlbumProcess canceled";
                    c2354131Gym.LIZJ = -10;
                    c2354131Gym.LIZIZ = this.LIZ;
                    outputcallback.invoke(c2354131Gym);
                    return;
                }
                String str = inputContext.LJIIL;
                if (str == null) {
                    str = "";
                }
                C537410Kvg.LIZ(str, null, TimonMediaType.VIDEO, "bpea-im_video_detail_save_to_local", new ALambdaS273S0300000_51((Function1) outputcallback, (Function1<? super C2354131Gym, Unit>) this, (C2354111Gyk) inputContext, (C2353921GyR) 16));
            }
        };
        abstractC2354141Gyn.getClass();
        abstractC2354141Gyn.LIZIZ = abstractC2354141Gyn2;
        IMGrowthAsyncExtKt.LIZLLL(new ALambdaS167S0400000_51(videoPermissionCheckProcess, (VideoPermissionCheckProcess) c2353921GyR, (C2353921GyR) aLambdaS882S0100000_51, (Function0<Unit>) videoProcessResult, (Function1<? super Pair<C2354131Gym, ? extends Map<String, String>>, Unit>) 14));
    }

    public static void LIZJ(Message currentMessage, StoryPictureContent storyPictureContent, C2344021GiT c2344021GiT, Function1 pictureProcessResult) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(pictureProcessResult, "pictureProcessResult");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ALambdaS523S0200000_51 aLambdaS523S0200000_51 = new ALambdaS523S0200000_51(objectRef, (Ref.ObjectRef<AlertDialog>) c2344021GiT, (C2344021GiT) 25);
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(objectRef, 257);
        String skey = null;
        LIZ(currentMessage, null);
        C2353931GyS c2353931GyS = new C2353931GyS();
        EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
        if (originUrl != null) {
            skey = originUrl.getSkey();
        }
        c2353931GyS.LIZ = skey;
        Intrinsics.checkNotNullParameter(c2344021GiT, "<set-?>");
        c2353931GyS.LJIIJ = c2344021GiT;
        c2353931GyS.LIZLLL = currentMessage;
        c2353931GyS.LJ = "social_effect_duet";
        c2353931GyS.LJFF = "pic";
        aLambdaS523S0200000_51.invoke(c2353931GyS);
        IMGrowthAsyncExtKt.LIZLLL(new ALambdaS47S1400000_51((AbstractC2354141Gyn) C2354091Gyi.LIZ().getFirst(), (AbstractC2354141Gyn<C2353931GyS, C2354121Gyl>) c2353931GyS, (C2353931GyS) aLambdaS882S0100000_51, (Function0<Unit>) "social_effect_duet", (String) pictureProcessResult, (Function1<? super C2354121Gyl, Unit>) 1));
    }

    public static void LIZLLL(Message currentMessage, StoryVideoContent storyVideoContent, C2344011GiS c2344011GiS, Function1 videoProcessResult) {
        String secretKey;
        String tosKey;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(videoProcessResult, "videoProcessResult");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ALambdaS523S0200000_51 aLambdaS523S0200000_51 = new ALambdaS523S0200000_51(objectRef, (Ref.ObjectRef<AlertDialog>) c2344011GiS, (C2344011GiS) 26);
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(objectRef, 258);
        String secretKey2 = null;
        LIZ(currentMessage, null);
        EncryptedVideoContent video = storyVideoContent.getVideo();
        C2353921GyR c2353921GyR = new C2353921GyR();
        EncryptedVideoContent video2 = storyVideoContent.getVideo();
        if (video2 != null) {
            secretKey = video2.getSecretKey();
        } else {
            secretKey = null;
        }
        c2353921GyR.LIZ = secretKey;
        if (video != null) {
            tosKey = video.getTosKey();
        } else {
            tosKey = null;
        }
        c2353921GyR.LJIIIIZZ = tosKey;
        if (video != null) {
            secretKey2 = video.getSecretKey();
        }
        c2353921GyR.LJII = secretKey2;
        c2353921GyR.LIZLLL = currentMessage;
        Intrinsics.checkNotNullParameter(c2344011GiS, "<set-?>");
        c2353921GyR.LJIILIIL = c2344011GiS;
        c2353921GyR.LJ = "social_effect_duet";
        c2353921GyR.LJFF = UGCMonitor.TYPE_VIDEO;
        aLambdaS523S0200000_51.invoke(c2353921GyR);
        IMGrowthAsyncExtKt.LIZLLL(new ALambdaS47S1400000_51((AbstractC2354141Gyn) C2354091Gyi.LIZIZ().getFirst(), (AbstractC2354141Gyn<C2353921GyR, C2354131Gym>) c2353921GyR, (C2353921GyR) "social_effect_duet", (String) aLambdaS882S0100000_51, (Function0<Unit>) videoProcessResult, (Function1<? super C2354131Gym, Unit>) 2));
    }

    public static void LJI(C2344021GiT c2344021GiT, Message message, UrlModel urlModel, Function1 function1) {
        String uuid;
        C2353931GyS c2353931GyS = new C2353931GyS();
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        c2353931GyS.LIZ = uuid;
        c2353931GyS.LIZLLL = message;
        c2353931GyS.LIZJ = urlModel;
        if (c2344021GiT == null) {
            c2344021GiT = new C2344021GiT();
        }
        c2353931GyS.LJIIJ = c2344021GiT;
        c2353931GyS.LJ = "save_to_album";
        c2353931GyS.LJFF = "pic";
        Pair pairLIZ = C2354091Gyi.LIZ();
        PicPermissionCheckProcess picPermissionCheckProcess = new PicPermissionCheckProcess();
        AbstractC2354141Gyn<Input, Output> next = (AbstractC2354141Gyn) pairLIZ.getFirst();
        Intrinsics.checkNotNullParameter(next, "next");
        picPermissionCheckProcess.LIZIZ = next;
        AbstractC2354141Gyn abstractC2354141Gyn = (AbstractC2354141Gyn) pairLIZ.getSecond();
        C2353991GyY c2353991GyY = new C2353991GyY();
        abstractC2354141Gyn.getClass();
        abstractC2354141Gyn.LIZIZ = c2353991GyY;
        c2353991GyY.LIZIZ = new AbstractC2354141Gyn<C2353931GyS, C2354121Gyl>() { // from class: X.1Gyj
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353931GyS c2353931GyS2, Function1<? super C2354121Gyl, Unit> outputcallback) {
                C2353931GyS inputContext = c2353931GyS2;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                if (inputContext.LJI) {
                    C2354121Gyl c2354121Gyl = new C2354121Gyl();
                    c2354121Gyl.LIZ = false;
                    c2354121Gyl.LIZLLL = "SavePictureToAlbumProcess canceled";
                    c2354121Gyl.LIZJ = -10;
                    c2354121Gyl.LIZIZ = this.LIZ;
                    outputcallback.invoke(c2354121Gyl);
                    return;
                }
                String str = inputContext.LJIIIZ;
                if (str == null) {
                    str = "";
                }
                C537410Kvg.LIZ(str, null, TimonMediaType.IMAGE, "bpea-im_image_detail_save_to_local", new ALambdaS273S0300000_51((Function1) outputcallback, (Function1<? super C2354121Gyl, Unit>) this, (C2354101Gyj) inputContext, (C2353931GyS) 15));
            }
        };
        IMGrowthAsyncExtKt.LIZLLL(new ALambdaS324S0300000_51(picPermissionCheckProcess, (PicPermissionCheckProcess) c2353931GyS, (C2353931GyS) function1, (Function1<? super Pair<C2354121Gyl, ? extends Map<String, String>>, Unit>) 28));
    }
}
