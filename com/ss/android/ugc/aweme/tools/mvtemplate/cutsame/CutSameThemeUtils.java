package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.AbstractBinderC757100Tg9;
import X.BinderC756990Tfy;
import X.C01B7;
import X.C0L8U;
import X.C0RK2;
import X.C0TMS;
import X.C1097490eYa;
import X.C1112560ewt;
import X.C1112570ewu;
import X.C1G59;
import X.C2268221DjV;
import X.C2325508x8;
import X.C432830GrO;
import X.C432850GrQ;
import X.C432880GrT;
import X.C433190Gry;
import X.C701690RXo;
import X.C702680RaZ;
import X.C708550Rk2;
import X.C708720RkJ;
import X.C739590St0;
import X.C756220Tej;
import X.C756980Tfx;
import X.C757030Tg2;
import X.InterfaceC418260GLl;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.property.TemplateFollowupInheritMusic;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.action.CutSameEnterAlbumAction;
import com.ss.android.ugc.aweme.tools.mvtemplate.action.CutSameEnterAlbumActionForNLE;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.CutSourceType;
import com.ss.android.ugc.cut_ui.IBinderWrapper;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.cut_ui.player.CutPlayerInterface;
import com.ss.android.ugc.tools.utils.InterceptEnterOldEditPage;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS23S0000100_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CutSameThemeUtils {
    public static final CutSameThemeUtils LIZ = new CutSameThemeUtils();
    public static NewMvItem LIZIZ;
    public static ShortVideoContext LIZJ;
    public static ArrayList<AVChallenge> LIZLLL;
    public static InteractStickerStruct LJ;
    public static FlashMobExtraData LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [com.ss.ugc.aweme.creative.VideoQualityParams] */
    /* JADX WARN: Type inference failed for: r40v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v51, types: [X.0TZo] */
    /* JADX WARN: Type inference failed for: r54v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r55v0, types: [com.ss.android.ugc.aweme.smartvideo.MvMobData] */
    /* JADX WARN: Type inference failed for: r56v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r58v1, types: [com.ss.android.ugc.aweme.smartvideo.MobCutsameData] */
    /* JADX WARN: Type inference failed for: r59v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r61v0, types: [com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData] */
    /* JADX WARN: Type inference failed for: r62v0, types: [com.ss.android.ugc.aweme.draft.model.CutSameEditData] */
    public static void LIZIZ(Activity activity, int i, int i2, Intent intent) {
        int i3;
        Long lValueOf;
        Integer numValueOf;
        String stringExtra;
        String stringExtra2;
        int i4;
        Integer numValueOf2;
        Integer numValueOf3;
        String stringExtra3;
        String stringExtra4;
        C1112560ewt c1112560ewtLIZ;
        C1112560ewt c1112560ewtLIZ2;
        List mutableList;
        List mutableList2;
        int i5;
        long j;
        int i6;
        ChallengeCenter challengeCenter;
        CommerceModel commerceModelLIZLLL;
        String str;
        long j2;
        Music music;
        AbstractBinderC757100Tg9 abstractBinderC757100Tg9;
        Intent intent2;
        if (!((activity == null || (intent2 = activity.getIntent()) == null || !intent2.hasExtra("new_mv_item")) ? false : true)) {
            if (i == 10110) {
                if (intent != null) {
                    lValueOf = Long.valueOf(intent.getLongExtra("cut_compress_time", -1L));
                    i3 = -1;
                } else {
                    i3 = -1;
                    lValueOf = null;
                }
                if (i2 == i3) {
                    if (activity != null) {
                        activity.setResult(i3, intent);
                        activity.finish();
                    }
                    C432850GrQ.LIZ(0, lValueOf != null ? (int) lValueOf.longValue() : -1, "cutsame_handle_media", "", true);
                    return;
                }
                if (intent != null) {
                    numValueOf = Integer.valueOf(intent.getIntExtra("cut_compress_code", i3));
                    stringExtra = intent.getStringExtra("cut_compress_error");
                    stringExtra2 = intent.getStringExtra("cut_compress_source");
                } else {
                    numValueOf = null;
                    stringExtra = null;
                    stringExtra2 = null;
                }
                if (numValueOf == null || numValueOf.intValue() != -10002) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1121a3, activity);
                }
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cutsame compress error:");
                sb.append(numValueOf);
                sb.append(", cast time:");
                sb.append(lValueOf);
                sb.append(", source:");
                sb.append(stringExtra2);
                C1G59.LJI(c433190Gry, StringBuilderCache.release(sb));
                C432850GrQ.LIZ(numValueOf != null ? numValueOf.intValue() : -1, lValueOf != null ? (int) lValueOf.longValue() : -1, "cutsame_handle_media", stringExtra, false);
                return;
            }
            return;
        }
        if (i != 10110 || activity == null) {
            return;
        }
        Long lValueOf2 = intent != null ? Long.valueOf(intent.getLongExtra("cut_compress_time", -1L)) : null;
        String stringExtra5 = intent != null ? intent.getStringExtra("cut_template_aspect_ratio") : null;
        if (intent != null) {
            i4 = 0;
            numValueOf2 = Integer.valueOf(intent.getIntExtra("cut_template_width", 0));
        } else {
            i4 = 0;
            numValueOf2 = null;
        }
        Integer numValueOf4 = intent != null ? Integer.valueOf(intent.getIntExtra("cut_template_height", i4)) : null;
        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleCompressFinishNew templateWidth:");
        sb2.append(numValueOf2);
        sb2.append(", templateHeight:");
        sb2.append(numValueOf4);
        C1G59.LIZLLL(c433190Gry2, "CutSameThemeUtils_", StringBuilderCache.release(sb2));
        if (intent == null || i2 != -1 || (c1112560ewtLIZ2 = C1112570ewu.LIZ(intent)) == null) {
            if (intent != null) {
                numValueOf3 = Integer.valueOf(intent.getIntExtra("cut_compress_code", -1));
                stringExtra3 = intent.getStringExtra("cut_compress_error");
                stringExtra4 = intent.getStringExtra("cut_compress_source");
            } else {
                numValueOf3 = null;
                stringExtra3 = null;
                stringExtra4 = null;
            }
            if (numValueOf3 == null || numValueOf3.intValue() != -10002) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1121a4, activity);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cutsame compress error:");
            sb3.append(numValueOf3);
            sb3.append(", msg: ");
            sb3.append(stringExtra3);
            sb3.append(", cast time:");
            sb3.append(lValueOf2);
            sb3.append(", source:");
            sb3.append(stringExtra4);
            C1G59.LJI(c433190Gry2, StringBuilderCache.release(sb3));
            C432850GrQ.LIZ(numValueOf3 != null ? numValueOf3.intValue() : -1, lValueOf2 != null ? (int) lValueOf2.longValue() : -1, "cutsame_handle_media", stringExtra3, false);
            TemplateMonitor templateMonitor = TemplateMonitor.LIZ;
            templateMonitor.LJFF(false, "cutsame_concat_time", System.currentTimeMillis() - C708720RkJ.LIZ, C432830GrO.LIZ(), C432830GrO.LJFF, numValueOf3, stringExtra3);
            templateMonitor.LJFF(false, "cutsame_import_material_time", System.currentTimeMillis() - C708720RkJ.LIZ, C432830GrO.LIZ(), C432830GrO.LJFF, numValueOf3, stringExtra3);
            ArrayList<MediaItem> arrayList = (intent == null || (c1112560ewtLIZ = C1112570ewu.LIZ(intent)) == null) ? null : c1112560ewtLIZ.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis() - C708720RkJ.LIZ;
            NewMvItem newMvItemLIZ = C432830GrO.LIZ();
            TemplateMonitor.LJI(false, jCurrentTimeMillis, arrayList, String.valueOf(newMvItemLIZ != null ? Long.valueOf(newMvItemLIZ.getId()) : null), activity.getIntent().getStringExtra("mv_tab"), C432830GrO.LJFF, numValueOf3, stringExtra3);
            return;
        }
        TemplateMonitor.LIZ.LJFF(true, "cutsame_import_material_time", System.currentTimeMillis() - C708720RkJ.LIZ, C432830GrO.LIZ(), C432830GrO.LJFF, 0, "");
        ArrayList<MediaItem> arrayList2 = c1112560ewtLIZ2.LIZ;
        ArrayList<TextItem> arrayList3 = c1112560ewtLIZ2.LIZJ;
        CutResultData cutResultData = new CutResultData("", "0");
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator<TextItem> it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(it.next().getText());
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
        } else {
            mutableList = null;
        }
        CutResultData cutResultDataLIZ = CutResultData.LIZ(cutResultData, mutableList, null, null, 27);
        if (arrayList3 != null) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator<TextItem> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList5.add(it2.next().getText());
            }
            mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList5);
        } else {
            mutableList2 = null;
        }
        CutResultData cutResultDataLIZ2 = CutResultData.LIZ(CutResultData.LIZ(cutResultDataLIZ, null, mutableList2, null, 23), null, null, new ArrayList(arrayList2 != null ? arrayList2 : new ArrayList<>()), 15);
        Intent intent3 = new Intent();
        intent3.putExtra("compile_data", cutResultDataLIZ2);
        intent3.putExtra("cut_template_aspect_ratio", stringExtra5);
        intent3.putExtra("cut_template_width", numValueOf2);
        intent3.putExtra("cut_template_height", numValueOf4);
        Intent intent4 = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent4, "getIntent(...)");
        IBinderWrapper iBinderWrapper = (IBinderWrapper) intent4.getParcelableExtra("result_receiver");
        IBinder iBinder = iBinderWrapper == null ? null : iBinderWrapper.a;
        Intent intentLIZ = (!(iBinder instanceof AbstractBinderC757100Tg9) || (abstractBinderC757100Tg9 = (AbstractBinderC757100Tg9) iBinder) == null) ? null : abstractBinderC757100Tg9.LIZ(activity, intent3);
        C432850GrQ.LIZ(0, lValueOf2 != null ? (int) lValueOf2.longValue() : -1, "cutsame_handle_media", "", true);
        Parcelable parcelableExtra = activity.getIntent().getParcelableExtra("new_mv_item");
        NewMvItem newMvItem = parcelableExtra instanceof NewMvItem ? (NewMvItem) parcelableExtra : null;
        String stringExtra6 = activity.getIntent().getStringExtra("template_type");
        if (stringExtra6 == null) {
            stringExtra6 = "LV";
        }
        CutSameThemeUtils cutSameThemeUtils = LIZ;
        Intrinsics.checkNotNull(numValueOf2);
        int iIntValue = numValueOf2.intValue();
        Intrinsics.checkNotNull(numValueOf4);
        int iIntValue2 = numValueOf4.intValue();
        String str2 = stringExtra5 != null ? stringExtra5 : "";
        cutSameThemeUtils.getClass();
        if (newMvItem != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            InfiniComposer infiniComposer = new InfiniComposer();
            Pair pairLJ = C756980Tfx.LJ(iIntValue, iIntValue2, str2);
            ShortVideoContext shortVideoContext = (ShortVideoContext) activity.getIntent().getParcelableExtra("key_short_video_context");
            String str3 = cutResultDataLIZ2.a;
            String str4 = cutResultDataLIZ2.b;
            List<String> list = cutResultDataLIZ2.c;
            List<String> list2 = cutResultDataLIZ2.d;
            String strValueOf = String.valueOf(Long.valueOf(newMvItem.getId()));
            CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
            String strValueOf2 = String.valueOf((cutsameDataItem == null || (music = cutsameDataItem.getMusic()) == null) ? null : Long.valueOf(music.getId()));
            boolean z = false;
            String str5 = null;
            String str6 = null;
            int i7 = 0;
            long j3 = 0;
            CutSameEditData cutSameEditData = new CutSameEditData(str3, str4, list, list2, strValueOf, strValueOf2, null, false, null, null, false, null, 0L, 0, 0, 0L, false, newMvItem.getLokiId());
            C756220Tej.LIZ(9, String.valueOf(newMvItem.getId()));
            C756220Tej.LIZ(7, String.valueOf(newMvItem.getId()));
            ArrayList<MediaItem> arrayList6 = cutResultDataLIZ2.e;
            if (arrayList6 == null || arrayList6.isEmpty()) {
                i5 = 0;
                j = 0;
                i6 = 0;
            } else {
                ArrayList arrayList7 = new ArrayList();
                Iterator<MediaItem> it3 = arrayList6.iterator();
                i6 = 0;
                int i8 = 0;
                i5 = 0;
                j = 0;
                while (it3.hasNext()) {
                    MediaItem next = it3.next();
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MediaItem mediaItem = next;
                    if (mediaItem.c && mediaItem.q.length() > 0) {
                        EditVideoSegment editVideoSegment = new EditVideoSegment((mediaItem.g != 0 || mediaItem.h.length() > 0) ? mediaItem.q : mediaItem.l, null, new VideoFileInfo(mediaItem.i, mediaItem.j, mediaItem.k, 0, 0, -1, -1, -1, 0, false, 0, 0));
                        long j4 = mediaItem.f13791m;
                        editVideoSegment.setVideoCutInfo(new VideoCutInfo(j4, j4 + mediaItem.k, 1.0f, 0));
                        arrayList7.add(editVideoSegment);
                        if (TextUtils.equals(mediaItem.p, UGCMonitor.TYPE_PHOTO)) {
                            i5++;
                            j2 = mediaItem.k;
                        } else if (TextUtils.equals(mediaItem.p, UGCMonitor.TYPE_VIDEO)) {
                            i6++;
                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(mediaItem.q);
                            j2 = videoFileInfo != null ? videoFileInfo.duration : 0;
                        }
                        j += j2;
                    }
                    i8 = i9;
                }
                z = false;
                str5 = null;
                str6 = null;
                i7 = 0;
                j3 = 0;
                cutSameEditData = cutSameEditData.copy(cutSameEditData.conactFilePath, cutSameEditData.conactWorksapceId, cutSameEditData.originTextList, cutSameEditData.lastTextList, cutSameEditData.cutSameMvId, cutSameEditData.musicId, arrayList7, cutSameEditData.isH5From, cutSameEditData.openSdkShareId, cutSameEditData.openClientKey, cutSameEditData.isMusicBeatTemplate, cutSameEditData.musicBeatTemplateSyncType, cutSameEditData.musicBeatTemplateSyncDuration, cutSameEditData.musicBeatTemplateMaterialCnt, cutSameEditData.musicBeatTemplateMaterialUse, cutSameEditData.musicBeatTemplateDurationUse, cutSameEditData.isDynamicSlot, cutSameEditData.cutSameLokiId);
            }
            cutSameEditData.setDynamicSlot(activity.getIntent().getBooleanExtra("enable_cutsame_dynamic_slot", z));
            Intent intent5 = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent5, "getIntent(...)");
            C756980Tfx.LJFF(intent5, cutSameEditData, j);
            MvThemeCreationData mvThemeCreationData = new MvThemeCreationData(str5, str5, str5, i7, str5, str5, str5, str5, str5, str5, 1080, 1920);
            mvThemeCreationData.setMvTemplateWidth(((Number) pairLJ.getFirst()).intValue());
            mvThemeCreationData.setMvTemplateHeight(((Number) pairLJ.getSecond()).intValue());
            MvMobData mvMobData = new MvMobData(str5, str5, str5, str5, str5, str5);
            mvMobData.setMvSource(activity.getIntent().getStringExtra("mv_source"));
            mvMobData.setMvTab(activity.getIntent().getStringExtra("mv_tab"));
            mvMobData.setMvLocation(Integer.valueOf(activity.getIntent().getIntExtra("mv_location", i7)));
            mvMobData.setMvRequestId(activity.getIntent().getStringExtra("mv_request_id"));
            mvThemeCreationData.setMvMobData(mvMobData);
            if (shortVideoContext != null && (str = shortVideoContext.e6) != null) {
                mvThemeCreationData.setMvEntrance(str);
            }
            mvThemeCreationData.setMvSaveOriginalMusic(C701690RXo.LJ().LIZ != null);
            if (intent.hasExtra("extra_import_video_info_list")) {
                mvThemeCreationData.setImportInfoList(intent.getParcelableArrayListExtra("extra_import_video_info_list"));
            }
            SmartVideoModel smartVideoModel = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), str6, str6, new ArrayList(), str6, -1, i7);
            smartVideoModel.setSvSelectedTemplate(C2325508x8.LIZJ(C432880GrT.LIZ(newMvItem)));
            smartVideoModel.setSvSelectedTemplateMediaItemList(C1097490eYa.LIZIZ(arrayList2));
            smartVideoModel.setSvSelectedTemplateTextItemList(C2325508x8.LIZJ(arrayList3));
            smartVideoModel.setSmartVideoType(i7);
            smartVideoModel.getSvExtra().put("template_type", stringExtra6);
            smartVideoModel.getSvExtra().put("is_imuse_template", String.valueOf(newMvItem.isImuseData()));
            smartVideoModel.getSvExtra().put("imuse_template_type", String.valueOf(newMvItem.getImuseTemplateType()));
            smartVideoModel.getSvExtra().put("mv_id", String.valueOf(newMvItem.getId()));
            smartVideoModel.getSvExtra().put("lv_template_source", "0");
            mvThemeCreationData.setSmartVideoModel(C2325508x8.LIZJ(smartVideoModel));
            mvThemeCreationData.setMvCutSameData(cutSameEditData);
            infiniComposer.pack(new ALambdaS241S0300000_18((ArrayList) arrayList2, (ArrayList<MediaItem>) pairLJ, (Pair<Integer, Integer>) mvThemeCreationData, (MvThemeCreationData) 128));
            infiniComposer.setEnterFrom("mv_theme");
            if (TemplateFollowupInheritMusic.LIZ()) {
                Long lValueOf3 = Long.valueOf(activity.getIntent().getLongExtra("original_clip_id", j3));
                if (lValueOf3.longValue() != j3) {
                    infiniComposer.audio(new ALambdaS23S0000100_18(lValueOf3.longValue(), 11));
                }
            }
            CreationData creationData = new CreationData();
            creationData.setRestoreType(i7);
            if (intentLIZ != null && (commerceModelLIZLLL = C702680RaZ.LIZLLL(intentLIZ)) != null && shortVideoContext != null) {
                shortVideoContext.L0 = commerceModelLIZLLL;
            }
            for (InterfaceC418260GLl interfaceC418260GLl : C2268221DjV.LIZ().LJJIIJ().LJJIIJ(creationData)) {
                Intrinsics.checkNotNull(shortVideoContext);
                interfaceC418260GLl.LIZ(activity.getIntent(), infiniComposer, shortVideoContext);
            }
            creationData.getEditorData().getTimeStamp().recordLaunchTime(infiniComposer.getFirstFrameStartTime(), jCurrentTimeMillis2, System.currentTimeMillis());
            creationData.setCutSameEditData(cutSameEditData);
            EditImportModel editImportModel = new EditImportModel();
            editImportModel.setVideoCount(i6);
            editImportModel.setPhotoCount(i5);
            creationData.setEditImportModel(editImportModel);
            creationData.setMvThemeCreationData(mvThemeCreationData);
            if (C01B7.LIZ().LIZLLL() != 1) {
                creationData.setCutSameResolutionFlag(i7);
            } else if (C757030Tg2.LIZ()) {
                creationData.setCutSameResolutionFlag(2);
            } else {
                creationData.setCutSameResolutionFlag(1);
            }
            if (shortVideoContext != null && shortVideoContext.LJJIIZ()) {
                EditShareModel editShareModel = new EditShareModel();
                CutsameDataItem cutsameDataItem2 = newMvItem.getCutsameDataItem();
                editShareModel.setOpenPlatformShareId(cutsameDataItem2 != null ? cutsameDataItem2.getOpenShareId() : null);
                CutsameDataItem cutsameDataItem3 = newMvItem.getCutsameDataItem();
                editShareModel.setOpenPlatformKey(cutsameDataItem3 != null ? cutsameDataItem3.getOpenClientKey() : null);
                creationData.setShareModel(editShareModel);
            }
            creationData.getPassThroughData().setRequestCode(10112);
            InfiniPassThroughData passThroughData = creationData.getPassThroughData();
            AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
            if (!cutSameEditData.isMusicBeatTemplate()) {
                aVUploadMiscInfoStruct.mvThemeId = String.valueOf(Long.valueOf(newMvItem.getId()));
                aVUploadMiscInfoStruct.mvName = newMvItem.getTemplateName();
                int type = newMvItem.getType();
                if (newMvItem.isImuseData()) {
                    type = 12;
                }
                aVUploadMiscInfoStruct.mvType = type;
            }
            passThroughData.setUploadMiscInfoStruct(aVUploadMiscInfoStruct);
            EditReportModel editReportModel = creationData.getEditReportModel();
            editReportModel.setContentSource("upload");
            editReportModel.setContentType("mv");
            if (C0L8U.LIZ()) {
                InteractStickerStruct interactStickerStruct = LJ;
                if (interactStickerStruct != null) {
                    LIZ.getClass();
                    NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStruct);
                    ArrayList arrayList8 = new ArrayList();
                    if (normalTrackTimeStampLJ != null) {
                        normalTrackTimeStampLJ.setX(0.0f);
                        normalTrackTimeStampLJ.setY(0.0f);
                    }
                    Intrinsics.checkNotNull(normalTrackTimeStampLJ);
                    arrayList8.add(normalTrackTimeStampLJ);
                    C739590St0.LIZLLL(interactStickerStruct, arrayList8);
                    creationData.getEditReportModel().setFlashMobStruct(LJ);
                }
                if (LJFF != null) {
                    creationData.getEditReportModel().setFlashMobExtraData(LJFF);
                }
            }
            creationData.getEditContextModel().setOrigin(i7);
            Intrinsics.checkNotNull(shortVideoContext);
            creationData.setPublishModel(C756980Tfx.LIZIZ(shortVideoContext));
            EditChallengeModel editChallengeModelLIZ = C756980Tfx.LIZ(shortVideoContext, LIZLLL);
            for (AVChallenge aVChallenge : editChallengeModelLIZ.getChallengeList()) {
                if (editChallengeModelLIZ.getChallengeCenter() == null) {
                    editChallengeModelLIZ.setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
                }
                ChallengeCenter challengeCenter2 = editChallengeModelLIZ.getChallengeCenter();
                if (challengeCenter2 != null && !challengeCenter2.hasChallenge(aVChallenge) && (challengeCenter = editChallengeModelLIZ.getChallengeCenter()) != null) {
                    challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge);
                }
            }
            creationData.setEditChallengeModel(editChallengeModelLIZ);
            RecordInspireModel recordInspireModel = shortVideoContext.M6;
            if (recordInspireModel == null) {
                Parcelable parcelableExtra2 = intent.getParcelableExtra("extra_record_inspire_model");
                if (!(parcelableExtra2 instanceof RecordInspireModel) || (recordInspireModel = (RecordInspireModel) parcelableExtra2) == null) {
                    Intent intent6 = activity.getIntent();
                    recordInspireModel = intent6 != null ? (RecordInspireModel) intent6.getParcelableExtra("extra_record_inspire_model") : null;
                    if (!(recordInspireModel instanceof RecordInspireModel)) {
                        recordInspireModel = null;
                    }
                }
            }
            creationData.setRecordInspireModel(recordInspireModel);
            C2268221DjV.LIZ().LJJIIJ().LJIILL(activity, infiniComposer, creationData, str6);
        }
    }

    public static void LIZLLL() {
        AFLambdaS410S0000000_50 interceptor = AFLambdaS410S0000000_50.get$arr$(91);
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        EffectManagerSingleton.LJ = interceptor;
    }

    public static void LJ(final Activity activity) {
        String strLIZJ;
        if (activity != null && !activity.isFinishing() && activity.getIntent() != null) {
            MvThemeData mvThemeData = (MvThemeData) activity.getIntent().getParcelableExtra("key_select_mv_data");
            boolean zLJ = C708550Rk2.LJ(mvThemeData);
            C433190Gry c433190Gry = C433190Gry.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("need server execute:");
            sb.append(zLJ);
            sb.append(',');
            if (mvThemeData != null) {
                strLIZJ = mvThemeData.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb.append(strLIZJ);
            C1G59.LJIILIIL(c433190Gry, StringBuilderCache.release(sb));
            if (!zLJ) {
                return;
            }
            C708550Rk2.LJFF(activity, mvThemeData, null, new DialogInterface.OnCancelListener() { // from class: X.0TgA
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    activity.finish();
                }
            });
        }
    }

    public static void LIZJ(Activity activity, int i, Intent intent, NewMvItem newMvItem, ShortVideoContext shortVideoContext) {
        if (i != 10112 || intent == null) {
            return;
        }
        CutSameEditData cutSameEditData = (CutSameEditData) intent.getParcelableExtra("restore_cutsame_data");
        if (activity != null) {
            BinderC756990Tfy binderC756990Tfy = new BinderC756990Tfy(newMvItem, shortVideoContext);
            if (!activity.isFinishing() && cutSameEditData != null && !TextUtils.isEmpty(cutSameEditData.getConactWorksapceId())) {
                String workspaceId = cutSameEditData.getConactWorksapceId();
                Intrinsics.checkNotNull(workspaceId);
                Intrinsics.checkNotNullParameter(workspaceId, "workspaceId");
                Intent intent2 = new Intent("com.ss.android.ugc.cut_ui.PLAY");
                intent2.setPackage(activity.getPackageName());
                intent2.putExtra("arg_cut_source", new CutSource(workspaceId, CutSourceType.WORKSPACE));
                if (CutPlayerInterface.LIZ(activity, intent2)) {
                    new CutSameReporter().LIZ(intent2);
                    binderC756990Tfy.LIZIZ(intent2);
                    intent2.setPackage(activity.getPackageName());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent2, 10111);
                }
            }
        }
    }

    public static void LJFF(CutSameThemeUtils cutSameThemeUtils, Activity activity, NewMvItem newMvItem, ShortVideoContext shortVideoContext, Bundle bundle, BinderC756990Tfy binderC756990Tfy) {
        AFLambdaS375S0000000_18 callback = AFLambdaS375S0000000_18.get$arr$(324);
        cutSameThemeUtils.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0RK2 c0rk2 = C0RK2.LIZ;
        CutSameEnterAlbumAction cutSameEnterAlbumAction = new CutSameEnterAlbumAction(activity, newMvItem, shortVideoContext, bundle, binderC756990Tfy, callback);
        c0rk2.getClass();
        cutSameEnterAlbumAction.LIZ();
    }

    public static void LJI(CutSameThemeUtils cutSameThemeUtils, Activity activity, NewMvItem newMvItem, ShortVideoContext shortVideoContext, Bundle bundle, BinderC756990Tfy binderC756990Tfy) {
        AFLambdaS375S0000000_18 callback = AFLambdaS375S0000000_18.get$arr$(325);
        cutSameThemeUtils.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0RK2 c0rk2 = C0RK2.LIZ;
        CutSameEnterAlbumActionForNLE cutSameEnterAlbumActionForNLE = new CutSameEnterAlbumActionForNLE(activity, newMvItem, shortVideoContext, bundle, binderC756990Tfy, callback);
        c0rk2.getClass();
        cutSameEnterAlbumActionForNLE.LIZ();
    }

    public static void LIZ(Activity activity, int i, int i2, Intent intent, NewMvItem newMvItem, ShortVideoContext shortVideoContext) {
        InteractStickerStruct interactStickerStruct;
        if (i == 10111 && intent != null && activity != null && !activity.isFinishing() && i2 == -1 && !intent.getBooleanExtra("done", false)) {
            intent.putExtra("done", true);
            if (shortVideoContext != null) {
                interactStickerStruct = shortVideoContext.v;
            } else {
                interactStickerStruct = null;
            }
            intent.putExtra("live_notice_struct", (Serializable) interactStickerStruct);
            Parcelable parcelableExtra = intent.getParcelableExtra("compile_data");
            Intrinsics.checkNotNull(parcelableExtra);
            Intent intentLIZJ = C756980Tfx.LIZJ(activity, (CutResultData) parcelableExtra, newMvItem, shortVideoContext);
            if (intentLIZJ != null && InterceptEnterOldEditPage.LIZ("CutSameThemeUtils#handleCompileFinish")) {
                C2268221DjV.LIZ().LJIIZILJ().LJJJJLL(activity, intentLIZJ, "CutSameThemeUtils#handleCompileFinish");
            }
        }
    }
}
