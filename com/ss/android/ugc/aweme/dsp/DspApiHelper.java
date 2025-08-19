package com.ss.android.ugc.aweme.dsp;

import X.C1337900koL;
import X.C1338400kp9;
import X.C1765930vwi;
import X.C1900440zRf;
import X.C19883912kE;
import X.C2188471AeA;
import X.C2197561Asp;
import X.C2197621Asv;
import X.C2197711At4;
import X.C2198131Atk;
import X.C2198161Atn;
import X.C776960UTb;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.webkit.MimeTypeMap;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.apibean.DiversionMusicianDetailResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.MusicChartDetailResponse;
import com.ss.android.ugc.aweme.apibean.ShareIdResponse;
import com.ss.android.ugc.aweme.apibean.StarAnchorInfoResponse;
import com.ss.android.ugc.aweme.apibean.UploadImageResponse;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.share.MediaMappingParam;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.api.IMusicDspApi;
import com.ss.android.ugc.aweme.dsp.common.api.LunaApi;
import com.ss.android.ugc.aweme.miniluna.api.CheckApi2;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMCheckMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.share.SharedMediaType;
import com.ss.android.ugc.aweme.miniluna.util.CheckScene;
import com.ss.android.ugc.aweme.miniluna.util.MappingScene;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS9S2101000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspApiHelper implements IDspApiHelper {
    public static volatile DspApiHelper LIZ;

    public static DspApiHelper LJIIJJI() {
        if (LIZ == null) {
            synchronized (DspApiHelper.class) {
                if (LIZ == null) {
                    LIZ = new DspApiHelper();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Class<?> getNotificationActivityClass() {
        return NotificationActivity.class;
    }

    public static IDspApiHelper createIDspApiHelperbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDspApiHelper.class, z);
        if (serviceFromMap != null) {
            return (IDspApiHelper) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<DiversionMusicianDetailResponse> getArtistInfo(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return C19883912kE.LIZ.getArtistInfo(userId);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<StarAnchorInfoResponse> getStarAnchorInfo(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        IMusicDspApi iMusicDspApi = C19883912kE.LIZ;
        return C19883912kE.LIZ.getStarAnchorInfo(musicId);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<ShareIdResponse> LJII(String lunaSongId) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(lunaSongId, "lunaSongId");
        IMusicDspApi iMusicDspApi = C19883912kE.LIZ;
        C1337900koL c1337900koLLIZ = C1338400kp9.LIZ();
        if (c1337900koLLIZ == null || (strLIZLLL = c1337900koLLIZ.LIZLLL()) == null) {
            strLIZLLL = "1763416472698904";
        }
        return iMusicDspApi.getShareId(strLIZLLL, lunaSongId);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable LIZ(String playlistId, long j) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Observable<R> map = C19883912kE.LIZ.getPlaylistDetail(playlistId, j, 20, false, 203).map(new AFunctionS452S0100000_19((Function1) AFLambdaS405S0000000_46.get$arr$(108), 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<UploadImageResponse> LIZIZ(String source, List<? extends File> files) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(files, "files");
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("source", new TypedString(source));
        for (File file : files) {
            multipartTypedOutput.addPart("file", new TypedFile(MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(file.getPath())), file));
        }
        return C19883912kE.LIZ.batchUploadImage(multipartTypedOutput);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<List<C776960UTb>> LIZJ(List<C2197711At4> mediaList, CheckScene scene) {
        String value;
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mediaList, 10));
        for (C2197711At4 c2197711At4 : mediaList) {
            String str = c2197711At4.LIZ;
            C2188471AeA c2188471AeA = NetMediaType.Companion;
            SharedMediaType sharedMediaType = c2197711At4.LIZIZ;
            if (sharedMediaType != null) {
                value = sharedMediaType.getValue();
            } else {
                value = null;
            }
            c2188471AeA.getClass();
            arrayList.add(new NetMedia(str, C2188471AeA.LIZ(value)));
        }
        Observable map = LIZLLL(arrayList, scene).map(new AFunctionS452S0100000_19((Function1) new ALambdaS903S0100000_19(this, 446), 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<NetMCheckMediaResponse> LIZLLL(List<NetMedia> mediaList, CheckScene scene) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<List> listLJIIIZ = C1900440zRf.LJIIIZ(LivePhotoEditExperiments.DEFAULT, mediaList);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
        for (List list : listLJIIIZ) {
            CheckApi2 checkApi2 = C2198131Atk.LIZ;
            arrayList.add(C2198131Atk.LIZ.getMCheckTracksResponse(new CheckApi2.NetMCheckRequestParams(list, scene.getServerKey())));
        }
        Observable<NetMCheckMediaResponse> observableMergeDelayError = Observable.mergeDelayError(arrayList);
        Intrinsics.checkNotNullExpressionValue(observableMergeDelayError, "mergeDelayError(...)");
        return observableMergeDelayError;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<Map<Long, C2197711At4>> LJIIIIZZ(List<C2197711At4> clipIdList, MappingScene scene) {
        String value;
        Intrinsics.checkNotNullParameter(clipIdList, "clipIdList");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ArrayList arrayList = new ArrayList();
        for (C2197711At4 c2197711At4 : clipIdList) {
            String str = c2197711At4.LIZ;
            C2188471AeA c2188471AeA = NetMediaType.Companion;
            SharedMediaType sharedMediaType = c2197711At4.LIZIZ;
            if (sharedMediaType != null) {
                value = sharedMediaType.getValue();
            } else {
                value = null;
            }
            c2188471AeA.getClass();
            arrayList.add(new NetMedia(str, C2188471AeA.LIZ(value)));
        }
        LunaApi.LIZ.getClass();
        Observable map = C2198161Atn.LIZIZ.mediaMapping(new MediaMappingParam(arrayList, scene.getServerVal())).map(new AFunctionS452S0100000_19((Function1) new ALambdaS930S0100000_46(this, 188), 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable LJ(int i, int i2, String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        return C19883912kE.LIZ.musicCollect(musicId, "", i, i2);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<MusicChartDetailResponse> LJI(C2197621Asv requstData, Boolean bool, int i) {
        Intrinsics.checkNotNullParameter(requstData, "requstData");
        return C19883912kE.LIZ.getMusicChartDetail(requstData.LIZ, requstData.LIZIZ, requstData.LJFF, requstData.LIZJ, bool, bool, requstData.LJ, Boolean.FALSE, requstData.LJI, Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable LJIIJ(int i, int i2, String str, String str2) {
        return C19883912kE.LIZ.musicCollectV1(str, i, str2, i2);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable LJFF(int i, String chartId, String str, boolean z) {
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        return C19883912kE.LIZ.getMusicChartList(chartId, "0", i, 0, Boolean.FALSE, str, Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspApiHelper
    public final Observable<GuideUseLunaDialogInfoResponse> LJIIIZ(String lunaSongId, String mediaType, String scene, int i, int i2, Function1<? super GuideUseLunaDialogInfoResponse, Unit> onRequest) {
        GuideUseLunaDialogInfoResponse guideUseLunaDialogInfoResponse;
        Integer includes;
        Intrinsics.checkNotNullParameter(lunaSongId, "lunaSongId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onRequest, "onRequest");
        SoftReference<GuideUseLunaDialogInfoResponse> softReference = C2197561Asp.LIZ;
        if (softReference != null && (guideUseLunaDialogInfoResponse = softReference.get()) != null && Intrinsics.areEqual(guideUseLunaDialogInfoResponse.getLunaSongId(), lunaSongId) && (includes = guideUseLunaDialogInfoResponse.getIncludes()) != null && includes.intValue() == i && Intrinsics.areEqual(guideUseLunaDialogInfoResponse.getMediaType(), mediaType)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("style", i2);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
            eventMapBuilderNewBuilder.appendParam("request_includes", i);
            eventMapBuilderNewBuilder.appendParam("luna_song_id", lunaSongId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_use_luna_dialog_info_cache_usage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.luna.GuideUseDialogUtils", "com.ss.android.ugc.aweme.dsp.luna.GuideUseDialogUtils", "logGuideUseLunaDialogInfoCacheUsage", "(Ljava/lang/String;IILjava/lang/String;)V", "0");
            Observable<GuideUseLunaDialogInfoResponse> observableJust = Observable.just(guideUseLunaDialogInfoResponse);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable map = C19883912kE.LIZ.getGuideUseDialogInfo(lunaSongId, mediaType, scene, i).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS919S0100000_35(onRequest, (Function1<? super C1765930vwi, Unit>) 138), 123)).map(new AFunctionS452S0100000_19((Function1) new ALambdaS9S2101000_46((Function1) onRequest, (Function1<? super GuideUseLunaDialogInfoResponse, Unit>) lunaSongId, mediaType, (String) i, 0), 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
