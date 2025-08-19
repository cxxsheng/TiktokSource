package com.bytedance.android.shopping.api.video;

import com.bytedance.android.ec.model.video.BitRate;
import com.bytedance.android.ec.model.video.ECBaseVideo;
import com.bytedance.android.ec.model.video.UrlModel;
import com.bytedance.android.shopping.api.playback.IECSubTitleListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VideoModelConvertor {
    public static final VideoModelConvertor INSTANCE = new VideoModelConvertor();

    public static ECPlayItem LIZ(UrlModel urlModel, long j, boolean z) {
        CodecType codecType;
        if (urlModel == null) {
            return null;
        }
        String uri = urlModel.getUri();
        String str = "";
        if (uri == null) {
            uri = "";
        }
        String urlKey = urlModel.getUrlKey();
        if (urlKey != null) {
            str = urlKey;
        }
        if (z) {
            codecType = CodecType.CODEC_TYPE_265;
        } else {
            codecType = CodecType.CODEC_TYPE_264;
        }
        List<String> urlList = urlModel.getUrlList();
        if (urlList == null) {
            urlList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new ECPlayItem(uri, str, 0, codecType, urlList, urlModel.getSize(), (int) j, "", 0);
    }

    public static ECVideoModel LIZIZ(ECBaseVideo videoInfo, ECPlayerOptions eCPlayerOptions, List list, IECSubTitleListener iECSubTitleListener) {
        float width;
        UrlModel playAddr;
        CodecType codecType;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        long duration = videoInfo.getDuration();
        ArrayList arrayList = new ArrayList();
        ECPlayItem eCPlayItemLIZ = LIZ(videoInfo.getH265PlayAddr(), duration, true);
        if (eCPlayItemLIZ != null) {
            arrayList.add(eCPlayItemLIZ);
        }
        ECPlayItem eCPlayItemLIZ2 = LIZ(videoInfo.getPlayAddr(), duration, false);
        if (eCPlayItemLIZ2 != null) {
            arrayList.add(eCPlayItemLIZ2);
        }
        ArrayList arrayList2 = new ArrayList();
        List<BitRate> bitRate = videoInfo.getBitRate();
        String str = "";
        if (bitRate != null) {
            for (BitRate bitRate2 : bitRate) {
                INSTANCE.getClass();
                if (bitRate2 != null && (playAddr = bitRate2.getPlayAddr()) != null) {
                    String uri = playAddr.getUri();
                    if (uri == null) {
                        uri = "";
                    }
                    String urlKey = playAddr.getUrlKey();
                    if (urlKey == null) {
                        urlKey = "";
                    }
                    int bitRate3 = bitRate2.getBitRate();
                    if (bitRate2.isH265() == 1) {
                        codecType = CodecType.CODEC_TYPE_265;
                    } else {
                        codecType = CodecType.CODEC_TYPE_264;
                    }
                    List<String> urlList = playAddr.getUrlList();
                    if (urlList == null) {
                        urlList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    long size = playAddr.getSize();
                    int i = (int) duration;
                    String gearName = bitRate2.getGearName();
                    if (gearName == null) {
                        gearName = "";
                    }
                    arrayList2.add(new ECPlayItem(uri, urlKey, bitRate3, codecType, urlList, size, i, gearName, bitRate2.getQualityType()));
                }
            }
        }
        String videoId = videoInfo.getVideoId();
        if (videoId != null) {
            str = videoId;
        }
        long duration2 = videoInfo.getDuration();
        String ratio = videoInfo.getRatio();
        long cdnUrlExpired = videoInfo.getCdnUrlExpired();
        try {
            width = videoInfo.getWidth() / videoInfo.getHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.api.vi.vid243", "con1vid7vimod", "java/lang/Exception", ProfileManager.VERSION);
            width = 0.0f;
        }
        return new ECVideoModel(str, duration2, ratio, arrayList, arrayList2, eCPlayerOptions, cdnUrlExpired, width, videoInfo.getVideoThumbs(), videoInfo.getHeight(), videoInfo.getWidth(), list, iECSubTitleListener);
    }
}
