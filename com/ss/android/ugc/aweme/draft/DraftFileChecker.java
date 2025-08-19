package com.ss.android.ugc.aweme.draft;

import X.C0TSD;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.ALambdaS69S0201000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DraftFileChecker {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C0TSD LIZJ(int i, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        C0TSD c0tsdLIZIZ = LIZIZ(draft, AFLambdaS365S0000000_12.get$arr$(238));
        CreativeMonitorExperiment.LJII("draft_file_valid_check", new ALambdaS69S0201000_18(i, c0tsdLIZIZ, draft, 0));
        return c0tsdLIZIZ;
    }

    public static C0TSD LIZIZ(AwemeDraft awemeDraft, Function1 function1) {
        C0TSD c0tsd;
        C0TSD c0tsd2;
        String videoPath;
        String str;
        int i;
        EditVideoSegment editVideoSegment;
        if (awemeDraft.LJJLIIIJJI()) {
            return new C0TSD(null, 0, null, null);
        }
        if (awemeDraft.LLJILJILJ()) {
            int i2 = 0;
            for (Object obj : awemeDraft.LJJL().getImageAlbumItems()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String filePath = ((ImageEditBean) obj).getOriginalImageInfo().getFilePath();
                if (!((Boolean) function1.invoke(filePath)).booleanValue()) {
                    return new C0TSD(-300, "images", null, filePath, MapsKt__MapsKt.mapOf(TuplesKt.to("extras_index", String.valueOf(i2)), TuplesKt.to("extras_count", String.valueOf(awemeDraft.LJJL().getImageAlbumItems().size()))));
                }
                i2 = i3;
            }
        }
        if (awemeDraft.LLJJJJJIL().booleanValue()) {
            if (TextUtils.isEmpty(awemeDraft.LJLILLLLZI()) && !((Boolean) function1.invoke(awemeDraft.LJLIIIL())).booleanValue()) {
                return new C0TSD("smart_movie", -1, "nle_data", awemeDraft.LJLILLLLZI());
            }
            List<MediaModel> listLJZL = awemeDraft.LJZL();
            Intrinsics.checkNotNullExpressionValue(listLJZL, "getSmartMovieMediaList(...)");
            int i4 = 0;
            for (Object obj2 : listLJZL) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String fileLocalUriPath = ((MediaModel) obj2).getFileLocalUriPath();
                if (!((Boolean) function1.invoke(fileLocalUriPath)).booleanValue()) {
                    return new C0TSD(-300, "smart_movie", "medias", fileLocalUriPath, MapsKt__MapsKt.mapOf(TuplesKt.to("extras_index", String.valueOf(i4)), TuplesKt.to("extras_count", String.valueOf(awemeDraft.LJZL().size()))));
                }
                i4 = i5;
            }
        }
        if (!awemeDraft.LLJJJJJIL().booleanValue() && !awemeDraft.LLJJJ() && !awemeDraft.LLJJL() && !awemeDraft.LLJILJILJ() && awemeDraft.LJIJJ() == null && awemeDraft.LJLIIL() != 2) {
            EditPreviewInfo editPreviewInfoLJIIIZ = AwemeDraftExtension.LJIIIZ(awemeDraft);
            if (editPreviewInfoLJIIIZ != null) {
                int size = editPreviewInfoLJIIIZ.getVideoList().size();
                for (int i6 = 0; i6 < size; i6++) {
                    EditVideoSegment editVideoSegment2 = editPreviewInfoLJIIIZ.getVideoList().get(i6);
                    if (!FileUtils.LIZJ(editVideoSegment2.getVideoPath())) {
                        List<EditVideoSegment> listLJIIJJI = AwemeDraftExtension.LJIIJJI(awemeDraft);
                        if (listLJIIJJI != null && listLJIIJJI.size() > i6 && (editVideoSegment = listLJIIJJI.get(i6)) != null && (videoPath = editVideoSegment.getVideoPath()) != null) {
                            str = "copy";
                        } else {
                            videoPath = editVideoSegment2.getVideoPath();
                            str = "default";
                        }
                    } else {
                        videoPath = editVideoSegment2.getVideoPath();
                        str = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    if (((Boolean) function1.invoke(videoPath)).booleanValue()) {
                        if (FileAdapterUtils.LJFF(videoPath) <= 0) {
                            i = -9;
                        }
                    } else {
                        i = -1;
                    }
                    c0tsd2 = new C0TSD(i, "take_video", str, videoPath, MapsKt__MapsKt.mapOf(TuplesKt.to("extras_index", String.valueOf(i6)), TuplesKt.to("extras_count", String.valueOf(size))));
                    break;
                }
                c0tsd2 = new C0TSD(null, 0, null, null);
            } else {
                c0tsd2 = new C0TSD(null, 0, null, null);
            }
            if (c0tsd2.LIZ != 0) {
                return c0tsd2;
            }
        }
        if (awemeDraft.LLJJIJIIJIL() && AwemeDraftExtension.LJIILLIIL(awemeDraft)) {
            MultiEditVideoRecordData multiEditVideoRecordData = awemeDraft.LJJLJLI().curMultiEditVideoRecordData;
            if (multiEditVideoRecordData == null) {
                c0tsd = new C0TSD("multi_edit", -1, "data", null);
            } else {
                List<MultiEditVideoSegmentRecordData> list = multiEditVideoRecordData.segmentDataList;
                if (list == null) {
                    c0tsd = new C0TSD("multi_edit", -1, "segments", null);
                } else {
                    Iterator<T> it = list.iterator();
                    int i7 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) next;
                            if (!((Boolean) function1.invoke(multiEditVideoSegmentRecordData.videoPath)).booleanValue()) {
                                c0tsd = new C0TSD(-1, "multi_edit", "segment", multiEditVideoSegmentRecordData.videoPath, MapsKt__MapsKt.mapOf(TuplesKt.to("extras_index", String.valueOf(i7)), TuplesKt.to("extras_count", String.valueOf(multiEditVideoRecordData.segmentDataList.size()))));
                                break;
                            }
                            i7 = i8;
                        } else {
                            c0tsd = new C0TSD(null, 0, null, null);
                            break;
                        }
                    }
                }
            }
            if (c0tsd.LIZ != 0) {
                return c0tsd;
            }
        }
        return new C0TSD(null, 0, null, null);
    }

    public static C0TSD LIZ(AwemeDraft draft, DraftSaveFrom saveFrom, String str) {
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Intrinsics.checkNotNullParameter(draft, "draft");
        C0TSD c0tsdLIZIZ = LIZIZ(draft, AFLambdaS356S0000000_4.get$arr$(243));
        CreativeMonitorExperiment.LJII("draft_file_in_draft_dir_check", new ALambdaS50S1300000_18(saveFrom, c0tsdLIZIZ, draft, str, 0));
        return c0tsdLIZIZ;
    }
}
