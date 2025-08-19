package com.ss.android.ugc.aweme.services.external.ui;

import X.InterfaceC434190Gta;
import X.InterfaceC545460LKr;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.cutsame.CutSameParams;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* loaded from: classes22.dex */
public interface IRecordService {
    public static final Companion Companion = Companion.$$INSTANCE;

    boolean aigcEffectRouteToMainRecord(Effect effect);

    Intent basicIntent(RecordConfig recordConfig);

    Creation buildCreationForAIGC(String str, String str2, String str3, String str4, String str5, Integer num, String str6, String str7, String str8, String str9, String str10, InteractStickerStruct interactStickerStruct, AICreationStickerInfo aICreationStickerInfo);

    void cancelCutSame();

    void clearFontResources();

    InterfaceC545460LKr createLocalChooseMediaController();

    void getCutSameIntent(Activity activity, String str, int i, int i2, String str2, String str3, Function1<? super Intent, Unit> function1, Function1<? super Integer, Unit> function12);

    Intent getRecordBasicIntent(RecordConfig recordConfig);

    boolean hasFontResources();

    void isLocalVideoCanImport(Context context, String str, MediaModel mediaModel, long j, long j2, Function2<? super String, ? super Long, Unit> function2, Function4<? super String, ? super Long, ? super Integer, ? super String, Unit> function4);

    Single<List<MediaModel>> loadMedia(int i, int i2, int i3);

    Single<List<MediaModel>> loadRangeMedias(int i, long j, long j2);

    void mobShootEvent(RecordConfig recordConfig);

    int photoSelectMaxCount();

    void recordActivityResult(Activity activity, int i, int i2, Intent intent);

    void setAllowCameraReopen(boolean z);

    void startAICreationPage(Activity activity, Creation creation, AICreationModel aICreationModel, String str, RecordInspireModel recordInspireModel, boolean z, boolean z2, Aweme aweme, Map<String, String> map, List<String> list, String str2, Map<String, ? extends Object> map2);

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "startAICreationPage & buildCreationForAIGC", imports = {}))
    void startAiCreationPage(Activity activity, AICreationModel aICreationModel, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, RecordInspireModel recordInspireModel, String str9, String str10, String str11, boolean z, InteractStickerStruct interactStickerStruct, boolean z2, AICreationStickerInfo aICreationStickerInfo, Aweme aweme, Map<String, String> map, Creation creation, List<String> list, String str12, Map<String, ? extends Object> map2);

    void startChangeBanMusic(Aweme aweme, Context context, ChangeBanMusicConfig changeBanMusicConfig, UICallback uICallback);

    void startChooseMedia(Context context, RecordConfig recordConfig);

    void startChooseMediaByXiguaLongVideo(Context context, RecordConfig recordConfig);

    void startCutSame(Activity activity, CutSameParams cutSameParams, InterfaceC434190Gta interfaceC434190Gta);

    void startDuet(Context context, RecordConfig recordConfig, DuetConfig duetConfig, UICallback uICallback, String str, String str2);

    void startNoteImageTemplate(Activity activity, Effect effect, String str, Creation creation);

    void startNoteImageTemplate(Activity activity, Effect effect, String str, RecordConfig recordConfig);

    void startNotePixelTemplate(Activity activity, String str, PixelPlasticContextModel pixelPlasticContextModel, HashMap<String, Object> map);

    void startRecord(Activity activity, Creation creation, MusicModel musicModel, boolean z);

    void startRecord(Activity activity, RecordConfig recordConfig, MusicModel musicModel, boolean z);

    void startRecord(Context context, Intent intent);

    void startRecord(Context context, Creation creation);

    void startRecord(Context context, RecordConfig recordConfig);

    void startRecord(Context context, RecordConfig recordConfig, Uri uri);

    void startRecord(Context context, RecordConfig recordConfig, Challenge challenge);

    void startRecordAndChooseMediaFromGallery(Activity activity, int i, int i2, int i3, int i4, int i5, String str, boolean z);

    void startRecordAndChooseMediaFromGalleryUseFragment(Fragment fragment, int i, int i2, int i3, int i4, int i5, String str, boolean z, String str2, Boolean bool, Boolean bool2);

    void startRecordMV(Context context, RecordConfig recordConfig, StickerDownloadConfig stickerDownloadConfig);

    void startSpecialPlusEntrance(Activity activity, RecordConfig recordConfig);

    void startSuperEntrace(Activity activity, RecordConfig recordConfig);

    void startTeenRecord(Context context, Bundle bundle);

    void startTemplateChooseMedia(Activity activity, String str, RecordConfig recordConfig);

    void startTemplateDetailActivity(Activity activity, String str, RecordConfig recordConfig);

    void startXEmojiFaceRecord(Context context, Bundle bundle);

    void startXiguaVideoManager(Context context, RecordConfig recordConfig);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int FADE_OUT_OPTIMIZED = R.anim.__res_0x7f01014c;
        public static final int FADE_IN_OPTIMIZED = R.anim.__res_0x7f01014a;
        public static final int SLIDE_BOTTOM_IN_OPTIMIZED = R.anim.__res_0x7f010074;
        public static final int SLIDE_BOTTOM_OUT_OPTIMIZED = R.anim.__res_0x7f010076;

        public final int getFADE_IN_OPTIMIZED() {
            return FADE_IN_OPTIMIZED;
        }

        public final int getFADE_OUT_OPTIMIZED() {
            return FADE_OUT_OPTIMIZED;
        }

        public final int getSLIDE_BOTTOM_IN_OPTIMIZED() {
            return SLIDE_BOTTOM_IN_OPTIMIZED;
        }

        public final int getSLIDE_BOTTOM_OUT_OPTIMIZED() {
            return SLIDE_BOTTOM_OUT_OPTIMIZED;
        }
    }

    /* loaded from: classes2.dex */
    public interface UICallback {
        boolean checkCanceled();

        void postFail(List<String> list);

        void postSuccess();

        void preFail(int i);

        void preSuccess();

        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void postFail$default(UICallback uICallback, List list, int i, Object obj) {
                if (obj == null) {
                    if ((i & 1) != 0) {
                        list = new ArrayList();
                    }
                    uICallback.postFail(list);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postFail");
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void startAICreationPage$default(IRecordService iRecordService, Activity activity, Creation creation, AICreationModel aICreationModel, String str, RecordInspireModel recordInspireModel, boolean z, boolean z2, Aweme aweme, Map map, List list, String str2, Map map2, int i, Object obj) {
            String str3 = str2;
            Map map3 = map;
            Aweme aweme2 = aweme;
            boolean z3 = z2;
            boolean z4 = z;
            List listEmptyList = list;
            RecordInspireModel recordInspireModel2 = recordInspireModel;
            if (obj == null) {
                Map map4 = null;
                if ((i & 16) != 0) {
                    recordInspireModel2 = null;
                }
                if ((i & 32) != 0) {
                    z4 = false;
                }
                if ((i & 64) != 0) {
                    z3 = false;
                }
                if ((i & 128) != 0) {
                    aweme2 = null;
                }
                if ((i & 256) != 0) {
                    map3 = null;
                }
                if ((i & 512) != 0) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if ((i & 1024) != 0) {
                    str3 = null;
                }
                if ((i & 2048) == 0) {
                    map4 = map2;
                }
                iRecordService.startAICreationPage(activity, creation, aICreationModel, str, recordInspireModel2, z4, z3, aweme2, map3, listEmptyList, str3, map4);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAICreationPage");
        }

        public static /* synthetic */ Creation buildCreationForAIGC$default(IRecordService iRecordService, String str, String str2, String str3, String str4, String str5, Integer num, String str6, String str7, String str8, String str9, String str10, InteractStickerStruct interactStickerStruct, AICreationStickerInfo aICreationStickerInfo, int i, Object obj) {
            InteractStickerStruct interactStickerStruct2 = interactStickerStruct;
            String str11 = str10;
            String str12 = str9;
            String str13 = str8;
            String str14 = str7;
            String str15 = str6;
            Integer num2 = num;
            String str16 = str5;
            String str17 = str4;
            if (obj == null) {
                AICreationStickerInfo aICreationStickerInfo2 = null;
                if ((i & 8) != 0) {
                    str17 = null;
                }
                if ((i & 16) != 0) {
                    str16 = null;
                }
                if ((i & 32) != 0) {
                    num2 = null;
                }
                if ((i & 64) != 0) {
                    str15 = null;
                }
                if ((i & 128) != 0) {
                    str14 = null;
                }
                if ((i & 256) != 0) {
                    str13 = null;
                }
                if ((i & 512) != 0) {
                    str12 = null;
                }
                if ((i & 1024) != 0) {
                    str11 = null;
                }
                if ((i & 2048) != 0) {
                    interactStickerStruct2 = null;
                }
                if ((i & 4096) == 0) {
                    aICreationStickerInfo2 = aICreationStickerInfo;
                }
                return iRecordService.buildCreationForAIGC(str, str2, str3, str17, str16, num2, str15, str14, str13, str12, str11, interactStickerStruct2, aICreationStickerInfo2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildCreationForAIGC");
        }

        public static /* synthetic */ void startAiCreationPage$default(IRecordService iRecordService, Activity activity, AICreationModel aICreationModel, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, RecordInspireModel recordInspireModel, String str9, String str10, String str11, boolean z, InteractStickerStruct interactStickerStruct, boolean z2, AICreationStickerInfo aICreationStickerInfo, Aweme aweme, Map map, Creation creation, List list, String str12, Map map2, int i, Object obj) {
            String str13 = str12;
            List listEmptyList = list;
            Creation creation2 = creation;
            Map map3 = map;
            Aweme aweme2 = aweme;
            AICreationStickerInfo aICreationStickerInfo2 = aICreationStickerInfo;
            boolean z3 = z2;
            InteractStickerStruct interactStickerStruct2 = interactStickerStruct;
            boolean z4 = z;
            String str14 = str11;
            String str15 = str10;
            String str16 = str9;
            RecordInspireModel recordInspireModel2 = recordInspireModel;
            String str17 = str8;
            String str18 = str7;
            Integer num2 = num;
            String str19 = str6;
            String str20 = str5;
            if (obj == null) {
                Map map4 = null;
                if ((i & 64) != 0) {
                    str20 = null;
                }
                if ((i & 128) != 0) {
                    str19 = null;
                }
                if ((i & 256) != 0) {
                    num2 = null;
                }
                if ((i & 512) != 0) {
                    str18 = null;
                }
                if ((i & 1024) != 0) {
                    str17 = null;
                }
                if ((i & 2048) != 0) {
                    recordInspireModel2 = null;
                }
                if ((i & 4096) != 0) {
                    str16 = null;
                }
                if ((i & 8192) != 0) {
                    str15 = null;
                }
                if ((i & 16384) != 0) {
                    str14 = null;
                }
                if ((32768 & i) != 0) {
                    z4 = false;
                }
                if ((65536 & i) != 0) {
                    interactStickerStruct2 = null;
                }
                if ((131072 & i) != 0) {
                    z3 = false;
                }
                if ((262144 & i) != 0) {
                    aICreationStickerInfo2 = null;
                }
                if ((524288 & i) != 0) {
                    aweme2 = null;
                }
                if ((1048576 & i) != 0) {
                    map3 = null;
                }
                if ((2097152 & i) != 0) {
                    creation2 = null;
                }
                if ((4194304 & i) != 0) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if ((8388608 & i) != 0) {
                    str13 = null;
                }
                if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
                    map4 = map2;
                }
                iRecordService.startAiCreationPage(activity, aICreationModel, str, str2, str3, str4, str20, str19, num2, str18, str17, recordInspireModel2, str16, str15, str14, z4, interactStickerStruct2, z3, aICreationStickerInfo2, aweme2, map3, creation2, listEmptyList, str13, map4);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAiCreationPage");
        }
    }
}
