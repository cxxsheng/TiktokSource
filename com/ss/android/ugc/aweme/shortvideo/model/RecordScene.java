package com.ss.android.ugc.aweme.shortvideo.model;

import X.C0RJO;
import X.C2268221DjV;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes9.dex */
public class RecordScene {
    public UrlModel audioTrack;
    public ChallengeCenter challengeCenter;
    public String challengeStr;
    public ClientCherEffectParam cherEffectParam;
    public CommentVideoModel commentVideoModel;
    public String creationId;
    public String duetAudioPath;
    public String duetVideoPath;
    public ExtractFramesModel extractFramesModel;
    public int faceBeauty;
    public String filterIds;
    public String filterLabels;
    public int hardEncode;
    public boolean isSimpleShootMode;
    public KtvRecordParam ktvParams;
    public long maxDuration;
    public boolean micMuted;
    public String mp4Path;
    public int multiSegmentPropClipsCount;
    public AVMusic musicModel;
    public String musicPath;
    public int musicStart;
    public POIModel poiModel;
    public QuestionInfoModel questionInfoModel;
    public ReactionParams reactionParams;
    public int recordBGMDelay;
    public int recordMode;
    public int shootMode;
    public Map<String, Object> videoRecordMetadata;
    public ArrayList<TimeSpeedModelExtension> videoSegments;

    public final boolean LJIIZILJ() {
        return CollectionUtils.isEmpty(this.videoSegments);
    }

    public final AVChallenge LJ() {
        SimpleAVChallenge simpleAVChallengeLIZ;
        if (TextUtils.isEmpty(this.challengeStr) || (simpleAVChallengeLIZ = SimpleAVChallenge.LIZ(this.challengeStr)) == null) {
            return null;
        }
        AVChallenge aVChallenge = new AVChallenge();
        aVChallenge.cid = simpleAVChallengeLIZ.cid;
        aVChallenge.challengeName = simpleAVChallengeLIZ.challengeName;
        aVChallenge.type = simpleAVChallengeLIZ.type;
        aVChallenge.stickerId = simpleAVChallengeLIZ.stickerId;
        aVChallenge.viewCount = simpleAVChallengeLIZ.viewCount;
        aVChallenge.userCount = simpleAVChallengeLIZ.userCount;
        return aVChallenge;
    }

    public static String LIZ(AVChallenge aVChallenge) {
        if (aVChallenge == null) {
            return "";
        }
        SimpleAVChallenge simpleAVChallenge = new SimpleAVChallenge();
        simpleAVChallenge.cid = aVChallenge.cid;
        simpleAVChallenge.challengeName = aVChallenge.challengeName;
        simpleAVChallenge.type = aVChallenge.type;
        simpleAVChallenge.stickerId = aVChallenge.stickerId;
        simpleAVChallenge.viewCount = aVChallenge.viewCount;
        simpleAVChallenge.userCount = aVChallenge.userCount;
        return SimpleAVChallenge.LIZIZ(simpleAVChallenge);
    }

    public static ArrayList<BeautyMetadata> LIZIZ(ArrayList<TimeSpeedModelExtension> arrayList) {
        ArrayList<BeautyMetadata> arrayList2 = new ArrayList<>();
        Iterator<TimeSpeedModelExtension> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getBeautyMetadata());
        }
        arrayList2.removeAll(Collections.singleton(null));
        return arrayList2;
    }

    public static ArrayList LIZLLL(ShortVideoSegments shortVideoSegments) {
        ArrayList arrayList = new ArrayList();
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCameraLensInfo());
        }
        arrayList.removeAll(Collections.singleton(null));
        return arrayList;
    }

    public static int LJI(ShortVideoSegments shortVideoSegments) {
        if (CollectionUtils.isEmpty(shortVideoSegments)) {
            return 0;
        }
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next.getEditPageButtonStyle() != 0) {
                return next.getEditPageButtonStyle();
            }
        }
        return 0;
    }

    public static String LJII(ShortVideoSegments shortVideoSegments) {
        ArrayList arrayList = new ArrayList(shortVideoSegments.size());
        Iterator it = new ArrayList(shortVideoSegments).iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) it.next();
            if (timeSpeedModelExtension != null && timeSpeedModelExtension.getStickerInfo() != null) {
                arrayList.add(timeSpeedModelExtension.getStickerInfo().getEffectUGCDataPath());
            }
        }
        arrayList.removeAll(Collections.singleton(null));
        return LJIJ(arrayList);
    }

    public static String LJIIIIZZ(ArrayList<TimeSpeedModelExtension> arrayList) {
        if (CollectionUtils.isEmpty(arrayList)) {
            return null;
        }
        List<String> stickerMusicIds = arrayList.get(0).getStickerMusicIds();
        if (CollectionUtils.isEmpty(stickerMusicIds)) {
            return null;
        }
        return GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerMusicIds);
    }

    public static String LJIIIZ(ArrayList<TimeSpeedModelExtension> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) it.next();
            if (timeSpeedModelExtension != null && timeSpeedModelExtension.getStickerInfo() != null) {
                arrayList2.add(timeSpeedModelExtension.getStickerInfo().getPropProvider());
            }
        }
        arrayList2.removeAll(Collections.singleton(null));
        return LJIJ(arrayList2);
    }

    public static String LJIIJ(ArrayList<TimeSpeedModelExtension> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) it.next();
            if (timeSpeedModelExtension != null && timeSpeedModelExtension.getStickerInfo() != null) {
                arrayList2.add(timeSpeedModelExtension.getStickerInfo().getPropZipSize());
            }
        }
        arrayList2.removeAll(Collections.singleton(null));
        return LJIJ(arrayList2);
    }

    public static String LJIIL(ShortVideoSegments shortVideoSegments) {
        ArrayList arrayList = new ArrayList(shortVideoSegments.size());
        Iterator it = new ArrayList(shortVideoSegments).iterator();
        while (it.hasNext()) {
            arrayList.add(((TimeSpeedModelExtension) it.next()).getStickerId());
        }
        arrayList.removeAll(Collections.singleton(null));
        return LJIJ(arrayList);
    }

    public static ArrayList LJIILJJIL(ShortVideoSegments shortVideoSegments) {
        ArrayList arrayList = new ArrayList();
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next.getStickerInfo() != null) {
                arrayList.add(next.getStickerInfo().getMentionUserInfo());
            }
        }
        return arrayList;
    }

    public static String LJIILL(ShortVideoSegments shortVideoSegments) {
        ArrayList arrayList = new ArrayList(shortVideoSegments.size());
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next != null && next.getStickerInfo() != null && !TextUtils.isEmpty(next.getStickerInfo().getTabType())) {
                arrayList.add(next.getStickerInfo().getTabType());
            }
        }
        return LJIJ(arrayList);
    }

    public static boolean LJIILLIIL(ShortVideoSegments shortVideoSegments) {
        if (CollectionUtils.isEmpty(shortVideoSegments)) {
            return false;
        }
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (0.6d > next.getSpeed() || next.getSpeed() > 1.5d) {
                return true;
            }
        }
        return false;
    }

    public static String LJIJ(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static String LIZJ(ShortVideoSegments shortVideoSegments) {
        if (CollectionUtils.isEmpty(shortVideoSegments)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(next.getCameraId());
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(StringBuilderCache.release(sb2));
        }
        return sb.toString().substring(0, r2.length() - 1);
    }

    public static ArrayList LJFF(ShortVideoSegments shortVideoSegments) {
        ArrayList arrayList = new ArrayList(shortVideoSegments.size());
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (StringUtils.isEmpty(next.getCustomizedPropId())) {
                if (!StringUtils.isEmpty(next.getTemplatePropId()) && Objects.equals(next.getDiyType(), "template")) {
                    CustomizedPropInfo customizedPropInfo = new CustomizedPropInfo();
                    customizedPropInfo.setTemplatePropId(next.getTemplatePropId());
                    customizedPropInfo.setDiyType(next.getDiyType());
                    arrayList.add(customizedPropInfo);
                }
            } else {
                CustomizedPropInfo customizedPropInfo2 = new CustomizedPropInfo();
                customizedPropInfo2.setTemplatePropId(next.getTemplatePropId());
                customizedPropInfo2.setCustomizedPropId(next.getCustomizedPropId());
                customizedPropInfo2.setCustomizedPropIconPath(next.getCustomizedPropIconPath());
                customizedPropInfo2.setCustomizedPropPath(next.getCustomizedPropPath());
                customizedPropInfo2.setDiyType(next.getDiyType());
                customizedPropInfo2.setBusinessExtra(next.getCustomizedBuzExtra());
                arrayList.add(customizedPropInfo2);
            }
        }
        return arrayList;
    }

    public static String LJIIJJI(ShortVideoSegments shortVideoSegments) {
        if (CollectionUtils.isEmpty(shortVideoSegments)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next.getSpeed() > 0.2d && next.getSpeed() < 0.4d) {
                sb.append("1,");
            } else if (next.getSpeed() > 0.4d && next.getSpeed() < 0.6d) {
                sb.append("2,");
            } else if (0.6d < next.getSpeed() && next.getSpeed() < 1.5d) {
                sb.append("3,");
            } else if (next.getSpeed() == 1.5d) {
                sb.append("6,");
            } else if (1.5d < next.getSpeed() && next.getSpeed() < 2.5d) {
                sb.append("4,");
            } else if (2.5d < next.getSpeed() && next.getSpeed() < 3.5d) {
                sb.append("5,");
            }
        }
        return sb.toString().substring(0, r2.length() - 1);
    }

    public static StickerInfo LJIILIIL(ArrayList<TimeSpeedModelExtension> arrayList) {
        String imprPosition;
        StickerInfo stickerInfo = new StickerInfo();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        ArrayList arrayList5 = new ArrayList(arrayList.size());
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList(arrayList.size());
        ArrayList arrayList9 = new ArrayList(arrayList.size());
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        Iterator<TimeSpeedModelExtension> it = arrayList.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next.getStickerId() != null) {
                arrayList4.add(next.getPropRec());
            }
            List<String> list = C0RJO.LIZ;
            String strLIZ = C0RJO.LIZ(next.getStickerInfo());
            if (!strLIZ.isEmpty()) {
                arrayList2.add(strLIZ);
            }
            if (!next.getGradeKey().isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next.getStickerId());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(next.getGradeKey());
                arrayList3.add(StringBuilderCache.release(sb));
            }
            if (!TextUtils.isEmpty(next.getTabOrder())) {
                arrayList6.add(next.getTabOrder());
            }
            if (next.getStickerId() != null) {
                if (TextUtils.isEmpty(next.getImprPosition())) {
                    imprPosition = ProfileManager.VERSION;
                } else {
                    imprPosition = next.getImprPosition();
                }
                arrayList7.add(imprPosition);
            }
            if (!TextUtils.isEmpty(next.getEffectIntensity())) {
                arrayList8.add(next.getEffectIntensity());
            }
            if (!TextUtils.isEmpty(next.getSearchParams())) {
                arrayList9.add(next.getSearchParams());
            }
            if (!stickerInfo.isMusicBeatSticker() && next.getStickerInfo() != null && next.getStickerInfo().isMusicBeatSticker()) {
                stickerInfo.setMusicBeatSticker(true);
            }
            if (next.getStickerInfo() != null && !TextUtils.isEmpty(next.getStickerInfo().getWelfareActivityId())) {
                arrayList5.add(next.getStickerInfo().getWelfareActivityId());
            }
            if (!stickerInfo.isGameTypeSticker() && next.isGameTypeSticker()) {
                stickerInfo.setGameTypeSticker(true);
            }
            if (!stickerInfo.isAudioGraphOutput() && next.isAudioGraphOutput()) {
                stickerInfo.setAudioGraphOutput(true);
            }
            if (next.getStickerInfo() != null && !TextUtils.isEmpty(next.getStickerInfo().getPropProvider())) {
                arrayList10.add(next.getStickerInfo().getPropProvider());
            }
            if (next.getStickerInfo() != null && !TextUtils.isEmpty(next.getStickerInfo().getEffectUGCDataPath())) {
                arrayList11.add(next.getStickerInfo().getEffectUGCDataPath());
            }
        }
        arrayList2.removeAll(Collections.singleton(null));
        arrayList3.removeAll(Collections.singleton(null));
        stickerInfo.setPropSource(LJIJ(arrayList2));
        stickerInfo.setGradeKey(LJIJ(arrayList3));
        stickerInfo.setRecId(LJIJ(arrayList4));
        stickerInfo.setTabOrder(LJIJ(arrayList6));
        stickerInfo.setImprPosition(LJIJ(arrayList7));
        stickerInfo.setEffectIntensity(LJIJ(arrayList8));
        stickerInfo.setWelfareActivityId(LJIJ(arrayList5));
        if (!arrayList9.isEmpty()) {
            stickerInfo.setPropSearchParams((String) arrayList9.get(0));
        }
        stickerInfo.setPropProvider(LJIJ(arrayList10));
        stickerInfo.setEffectUGCDataPath(LJIJ(arrayList11));
        return stickerInfo;
    }
}
