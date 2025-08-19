package com.ss.android.ugc.aweme.draft.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.edit.LivePublishModel;
import com.ss.ugc.aweme.common.VideoCutInfo;
import com.ss.ugc.aweme.creative.NetFileBean;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class DataTransferHelperKt {
    public static final boolean LIZ(String str) {
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "{}")) {
            return false;
        }
        return true;
    }

    public static final MagicReportData LIZJ(com.ss.ugc.aweme.creative.MagicReportData magicReportData) {
        Intrinsics.checkNotNullParameter(magicReportData, "<this>");
        MagicReportData magicReportData2 = new MagicReportData(null, null, null);
        magicReportData2.setMagicCompid(magicReportData.getMagicCompid());
        magicReportData2.setMagicSource(magicReportData.getMagicSource());
        magicReportData2.setMagicActivityId(magicReportData.getMagicActivityid());
        return magicReportData2;
    }

    public static final com.ss.ugc.aweme.creative.MagicReportData LIZLLL(MagicReportData magicReportData) {
        Intrinsics.checkNotNullParameter(magicReportData, "<this>");
        com.ss.ugc.aweme.creative.MagicReportData magicReportData2 = new com.ss.ugc.aweme.creative.MagicReportData(null, null, null);
        magicReportData2.setMagicCompid(magicReportData.getMagicCompid());
        magicReportData2.setMagicSource(magicReportData.getMagicSource());
        magicReportData2.setMagicActivityid(magicReportData.getMagicActivityId());
        return magicReportData2;
    }

    public static final VideoCutInfo LJ(com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo videoCutInfo) {
        Intrinsics.checkNotNullParameter(videoCutInfo, "<this>");
        VideoCutInfo videoCutInfo2 = new VideoCutInfo(0L, 0L, 0.0f, 0);
        videoCutInfo2.setStart(videoCutInfo.getStart());
        videoCutInfo2.setEnd(videoCutInfo.getEnd());
        videoCutInfo2.setSpeed(videoCutInfo.getSpeed());
        videoCutInfo2.setRotate(videoCutInfo.getRotate());
        return videoCutInfo2;
    }

    public static final long LJFF(String str) {
        if (str != null && str.length() != 0 && !StringsKt__StringsKt.isBlank(str)) {
            try {
                return Long.parseLong(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dr.mo.dat27", "tlonsaf1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0L;
    }

    public static final NetFileBean LJI(MvNetFileBean mvNetFileBean) {
        Intrinsics.checkNotNullParameter(mvNetFileBean, "<this>");
        NetFileBean netFileBean = new NetFileBean(null, null, null, null);
        netFileBean.setSourceMaterialPath(mvNetFileBean.getPhotonPath());
        netFileBean.setAlgorithm(mvNetFileBean.getAlgorithm());
        netFileBean.setServerMaterialPath(mvNetFileBean.getFilePath());
        netFileBean.setJsonParams(mvNetFileBean.getJsonParams());
        return netFileBean;
    }

    public static final int toIntSafely(String str) {
        if (str != null && str.length() != 0 && !StringsKt__StringsKt.isBlank(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dr.mo.dat27", "tint3saf1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return 0;
    }

    public static final LiveModel LIZIZ(LivePublishModel livePublishModel) {
        boolean zBooleanValue;
        List<Float> arrayList;
        String uid;
        String nickname;
        if (livePublishModel == null) {
            return null;
        }
        LiveModel liveModel = new LiveModel("live_record", null, "", false, new ArrayList(), null, null, "", "", "", "", null, "", new LinkedHashMap(), "", null, 0, null, null, null, 0, 0, null, null);
        String type = livePublishModel.getType();
        if (type == null) {
            type = "live_record";
        }
        liveModel.setLiveType(type);
        liveModel.setLiveId(livePublishModel.getRoomId());
        String time = livePublishModel.getTime();
        String str = "";
        if (time == null) {
            time = "";
        }
        liveModel.setLiveTime(time);
        Boolean selfVideo = livePublishModel.getSelfVideo();
        int iIntValue = 0;
        if (selfVideo != null) {
            zBooleanValue = selfVideo.booleanValue();
        } else {
            zBooleanValue = false;
        }
        liveModel.setSelfVideo(zBooleanValue);
        Float[] watermarkLocation = livePublishModel.getWatermarkLocation();
        if (watermarkLocation == null || (arrayList = ArraysKt___ArraysKt.toMutableList(watermarkLocation)) == null) {
            arrayList = new ArrayList<>();
        }
        liveModel.setWatermarkLocation(arrayList);
        liveModel.setHighlightId(livePublishModel.getFragmentId());
        liveModel.setPromotionId(livePublishModel.getPromotionId());
        String startTime = livePublishModel.getStartTime();
        if (startTime == null) {
            startTime = "";
        }
        liveModel.setRecordStartTime(startTime);
        String endTime = livePublishModel.getEndTime();
        if (endTime == null) {
            endTime = "";
        }
        liveModel.setRecordEndTime(endTime);
        String anchorId = livePublishModel.getAnchorId();
        if (anchorId == null) {
            anchorId = "";
        }
        liveModel.setAnchorId(anchorId);
        User author = livePublishModel.getAuthor();
        if (author != null && (nickname = author.getNickname()) != null) {
            str = nickname;
        }
        liveModel.setNickname(str);
        User author2 = livePublishModel.getAuthor();
        if (author2 != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        liveModel.setUid(uid);
        liveModel.setDisplayId(livePublishModel.getUsernumber());
        liveModel.setTrackExtras(MapsKt__MapsKt.toMutableMap(livePublishModel.getTrackExtras()));
        liveModel.setFilePath(livePublishModel.getFilePath());
        Integer rotate = livePublishModel.getRotate();
        if (rotate != null) {
            iIntValue = rotate.intValue();
        }
        liveModel.setVideoRotate(iIntValue);
        liveModel.setTitle(livePublishModel.getTitle());
        liveModel.setPublicMissionParam(livePublishModel.getPublicMissionParam());
        liveModel.setShoppingExtras(livePublishModel.getShoppingExtras());
        return liveModel;
    }
}
