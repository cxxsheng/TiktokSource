package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.impl;

import X.C749360TKx;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.port.in.IDiagnoseVideoDownloadService;
import com.ss.android.ugc.aweme.services.coverchoose.CoverChooseConfig;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.RemoteMediaData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditVideoDownloadImpl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.PitayaRedPacketStruct;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoCoverChooseImpl implements ICoverChooseService {
    public static volatile VideoCoverChooseImpl LIZIZ;
    public boolean LIZ;

    public static VideoCoverChooseImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (VideoCoverChooseImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new VideoCoverChooseImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static ICoverChooseService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICoverChooseService.class, false);
        if (serviceFromMap != null) {
            return (ICoverChooseService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService
    public final void onDestroy() {
        IDiagnoseVideoDownloadService iDiagnoseVideoDownloadServiceLIZJ;
        if (this.LIZ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDiagnoseVideoDownloadService.class, false);
            if (serviceFromMap != null) {
                iDiagnoseVideoDownloadServiceLIZJ = (IDiagnoseVideoDownloadService) serviceFromMap;
            } else {
                iDiagnoseVideoDownloadServiceLIZJ = ReeditVideoDownloadImpl.LIZJ();
            }
            iDiagnoseVideoDownloadServiceLIZJ.onDestroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    @Override // com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo getCoverDiagnosisEvent(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.getAwemeById(r8)
            if (r6 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            r2 = 0
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto La4
            java.lang.Integer r0 = r0.getHeight()
            if (r0 == 0) goto La4
            int r1 = r0.intValue()
        L23:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L39
            java.lang.Integer r0 = r0.getWidth()
            if (r0 == 0) goto L39
            int r2 = r0.intValue()
        L39:
            if (r2 < r1) goto La1
            java.lang.String r5 = "landscape"
        L3d:
            com.ss.ugc.aweme.CreatorDiagnoseSturct r0 = r6.creatorDiagnose
            r4 = -1
            java.lang.String r3 = ""
            if (r0 == 0) goto L9f
            java.lang.String r0 = r0.getBizData()
            if (r0 == 0) goto L9f
            org.json.JSONObject r1 = com.ss.android.ugc.aweme.utils.StringExt_androidKt.toJSONObjectOrNull(r0)
            if (r1 == 0) goto L9f
            java.lang.String r0 = "evaluateType"
            int r1 = r1.optInt(r0, r4)
            if (r1 == 0) goto L9c
            r0 = 1
            if (r1 != r0) goto L9f
            java.lang.String r2 = "low"
        L5d:
            com.ss.ugc.aweme.CreatorDiagnoseSturct r0 = r6.creatorDiagnose
            java.lang.String r1 = "problemList"
            if (r0 == 0) goto L79
            java.lang.String r0 = r0.getBizData()
            if (r0 == 0) goto L79
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.utils.StringExt_androidKt.toJSONObjectOrNull(r0)
            if (r0 == 0) goto L79
            org.json.JSONArray r0 = r0.optJSONArray(r1)
            if (r0 == 0) goto L79
            int r4 = r0.length()
        L79:
            com.ss.ugc.aweme.CreatorDiagnoseSturct r0 = r6.creatorDiagnose
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.getBizData()
            if (r0 == 0) goto L96
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.utils.StringExt_androidKt.toJSONObjectOrNull(r0)
            if (r0 == 0) goto L96
            org.json.JSONArray r0 = r0.optJSONArray(r1)
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L96
            r3 = r0
        L96:
            com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo r0 = new com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo
            r0.<init>(r5, r2, r4, r3)
            return r0
        L9c:
            java.lang.String r2 = "average"
            goto L5d
        L9f:
            r2 = r3
            goto L5d
        La1:
            java.lang.String r5 = "portrait"
            goto L3d
        La4:
            r1 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.impl.VideoCoverChooseImpl.getCoverDiagnosisEvent(java.lang.String):com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo");
    }

    @Override // com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService
    public final void toOptimizeCover(Context context, Aweme aweme, CoverChooseConfig config) {
        IDiagnoseVideoDownloadService iDiagnoseVideoDownloadServiceLIZJ;
        Activity activityLIZIZ;
        RemoteMediaData.Video video;
        UrlModel cover;
        Integer numValueOf;
        long j;
        String str;
        VideoTagStruct videoTagStruct;
        VideoTagStruct videoTagStruct2;
        FlashMobInfoStruct flashMobInfoStruct;
        PitayaRedPacketStruct pitayaRedPacketStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        PitayaRedPacketStruct pitayaRedPacketStruct2;
        UrlModel downloadAddr;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(config, "config");
        boolean z = true;
        this.LIZ = true;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDiagnoseVideoDownloadService.class, false);
        if (serviceFromMap != null) {
            iDiagnoseVideoDownloadServiceLIZJ = (IDiagnoseVideoDownloadService) serviceFromMap;
        } else {
            iDiagnoseVideoDownloadServiceLIZJ = ReeditVideoDownloadImpl.LIZJ();
        }
        if (iDiagnoseVideoDownloadServiceLIZJ != null && (activityLIZIZ = IMExtensionsKt.LIZIZ(context)) != null) {
            String aid = aweme.getAid();
            Video video2 = aweme.getVideo();
            String str2 = null;
            if (video2 != null && (downloadAddr = video2.getDownloadAddr()) != null) {
                video = new RemoteMediaData.Video(downloadAddr);
            } else {
                video = null;
            }
            Video video3 = aweme.getVideo();
            if (video3 != null) {
                cover = video3.getCover();
            } else {
                cover = null;
            }
            int i = aweme.publishWay;
            PaymentReeditData.Companion.getClass();
            PaymentReeditData paymentReeditDataLIZ = C749360TKx.LIZ(aweme);
            AwemeStatus status = aweme.getStatus();
            if (status != null && status.getExcludeStatus() > 0) {
                z = false;
            }
            InteractStickerStruct flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme);
            if (flashMobSticker != null && (flashMobInfoStruct2 = flashMobSticker.flashMobInfo) != null && (pitayaRedPacketStruct2 = flashMobInfoStruct2.pitayaRedPacketInfo) != null) {
                numValueOf = Integer.valueOf(pitayaRedPacketStruct2.status);
            } else {
                numValueOf = null;
            }
            InteractStickerStruct flashMobSticker2 = InteractStickerStructExtKt.getFlashMobSticker(aweme);
            if (flashMobSticker2 != null && (flashMobInfoStruct = flashMobSticker2.flashMobInfo) != null && (pitayaRedPacketStruct = flashMobInfoStruct.pitayaRedPacketInfo) != null) {
                str2 = pitayaRedPacketStruct.id;
            }
            List<VideoTagStruct> list = aweme.videoTag;
            if (list != null && (videoTagStruct2 = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                j = videoTagStruct2.tagId;
            } else {
                j = 0;
            }
            List<VideoTagStruct> list2 = aweme.videoTag;
            if (list2 == null || (videoTagStruct = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null || (str = videoTagStruct.tagName) == null) {
                str = "";
            }
            ReeditData reeditData = new ReeditData(aid, cover, video, z, paymentReeditDataLIZ, i, numValueOf, str2, null, false, false, Long.valueOf(j), str, true, false, 16384);
            iDiagnoseVideoDownloadServiceLIZJ.setContext(activityLIZIZ);
            iDiagnoseVideoDownloadServiceLIZJ.LIZ(reeditData);
            iDiagnoseVideoDownloadServiceLIZJ.LIZIZ(config.getEnterFrom(), config.getListener());
        }
    }
}
