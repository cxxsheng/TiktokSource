package kotlin.jvm.internal;

import X.C0L7Z;
import X.C0L8P;
import X.C1344930kzg;
import X.C1387520m6N;
import X.C1I9L;
import X.C1IA4;
import X.C697790RIo;
import android.graphics.PointF;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.HotSpotLabelAb;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.publish.MemoriesBizKt;
import com.ss.android.ugc.aweme.memories.publish.MemoriesGeneratorKt$generateMemoriesOfSingleImage$1$realPath$1;
import com.ss.android.ugc.aweme.memories.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mv;
import com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalImagesMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageCanvasSceneImageMaxSizeProcessor;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.richtext.RichText;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes5.dex */
public class ALambdaS13S1110000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        Mv mv = (Mv) obj;
        Intrinsics.checkNotNullParameter(mv, "$this$mv");
        mv.setMvResId(aLambdaS13S1110000_12.s0);
        mv.setImageList((List) aLambdaS13S1110000_12.l1);
        mv.setCanUseHighQuality(aLambdaS13S1110000_12.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        Mv mv = (Mv) obj;
        Intrinsics.checkNotNullParameter(mv, "$this$mv");
        mv.setMvResId(aLambdaS13S1110000_12.s0);
        mv.setImageList((List) aLambdaS13S1110000_12.l1);
        mv.setCanUseHighQuality(aLambdaS13S1110000_12.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        Mv mv = (Mv) obj;
        Intrinsics.checkNotNullParameter(mv, "$this$mv");
        mv.setMvResId(aLambdaS13S1110000_12.s0);
        mv.setImageList((List) aLambdaS13S1110000_12.l1);
        mv.setCanUseHighQuality(aLambdaS13S1110000_12.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.m963import(new ALambdaS896S0100000_12((List) aLambdaS13S1110000_12.l1, (List<String>) 836));
        videoComposer.music(new ALambdaS6S1010000_12(aLambdaS13S1110000_12.s0, aLambdaS13S1110000_12.z2, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.richText(new ALambdaS13S1110000_12((C1344930kzg) aLambdaS13S1110000_12.l1, aLambdaS13S1110000_12.s0, aLambdaS13S1110000_12.z2, 1));
        videoComposer.uiConfig(new ALambdaS52S0010000_53(aLambdaS13S1110000_12.z2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS13S1110000_12.z2 ? 1 : 0);
        if (!aLambdaS13S1110000_12.z2) {
            Integer num = (Integer) aLambdaS13S1110000_12.l1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = Integer.MIN_VALUE;
            }
            creativeMobEvent.appendParam("error_code", iIntValue);
            String str = aLambdaS13S1110000_12.s0;
            if (str == null) {
                str = "unknown error msg";
            }
            creativeMobEvent.appendParam("error_msg", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_ve_support", Boolean.valueOf(aLambdaS13S1110000_12.z2));
        creativeMobEvent.appendParam("is_support", Boolean.valueOf(((Ref.BooleanRef) aLambdaS13S1110000_12.l1).element));
        creativeMobEvent.appendParam("has_aweme_live", Boolean.valueOf(AlbumLivePhotoRepo.LIZJ()));
        creativeMobEvent.appendParam("has_system_live", Boolean.valueOf(AlbumLivePhotoRepo.LIZLLL()));
        creativeMobEvent.appendParam("build_manufacturer", aLambdaS13S1110000_12.s0);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        String lowerCase = BRAND.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        creativeMobEvent.appendParam("build_brand", lowerCase);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String lowerCase2 = MODEL.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        creativeMobEvent.appendParam("build_device_model", lowerCase2);
        creativeMobEvent.appendParam("build_sdk_version", Build.VERSION.SDK_INT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        boolean z;
        String str;
        Boolean boolValueOf;
        IConfigService iConfigServiceConfigService;
        IAVSettingsService iAVSettingsServiceAvsettingsConfig;
        RichText richText = (RichText) obj;
        Intrinsics.checkNotNullParameter(richText, "$this$richText");
        if (((C1344930kzg) aLambdaS13S1110000_12.l1).LJJIIJZLJL && StringExtKt.isNotNullOrEmpty(aLambdaS13S1110000_12.s0) && HashTagStickerNewStyle.getEnable()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = aLambdaS13S1110000_12.s0;
        if (str2 != null && ((!aLambdaS13S1110000_12.z2 || !HotSpotLabelAb.LIZ()) && !z)) {
            richText.setHashtagList(CollectionsKt__CollectionsKt.arrayListOf(str2));
        }
        if (TiktokSkinHelper.isNightMode()) {
            str = "#000000";
        } else {
            str = "#FFFFFF";
        }
        richText.setBackgroundColor(str);
        if (aLambdaS13S1110000_12.z2) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iConfigServiceConfigService = orNull.configService()) != null && (iAVSettingsServiceAvsettingsConfig = iConfigServiceConfigService.avsettingsConfig()) != null) {
                boolValueOf = Boolean.valueOf(iAVSettingsServiceAvsettingsConfig.supportOriginTextShowInProfileFromSearch());
            } else {
                boolValueOf = null;
            }
        } else {
            boolValueOf = Boolean.TRUE;
        }
        richText.setEnableSetShowInPostList(boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        MemoriesSource publishSource;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesDataService iMemoriesDataServiceDataService;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesDataServiceDataService = iMemoriesServiceMemoriesService.dataService()) != null) {
            publishSource = iMemoriesDataServiceDataService.getPublishSource(true);
        } else {
            publishSource = null;
        }
        videoComposer.setCreationId(aLambdaS13S1110000_12.s0);
        videoComposer.setStory(aLambdaS13S1110000_12.z2);
        LaunchConfig launchConfig = MemoriesDataCenter.LJII;
        videoComposer.setFrom(ComposerFrom.MEMORIES);
        videoComposer.images(new ALambdaS1S1410000_12((ArrayList) aLambdaS13S1110000_12.l1, (ArrayList<Memento>) aLambdaS13S1110000_12.z2, (boolean) aLambdaS13S1110000_12.s0, (String) videoComposer, (VideoComposer) launchConfig, (LaunchConfig) publishSource, (MemoriesSource) 1));
        MemoriesBizKt.LIZJ(videoComposer, launchConfig);
        MemoriesBizKt.LIZ(videoComposer, launchConfig);
        videoComposer.mob(new ALambdaS34S2100000_12("multi_photo", "upload", launchConfig, 11));
        videoComposer.music(AFLambdaS365S0000000_12.get$arr$(LivePhotoEditExperiments.DEFAULT));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        MemoriesSource publishSource;
        ArrayList<String> infoStickers;
        String str;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesDataService iMemoriesDataServiceDataService;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesDataServiceDataService = iMemoriesServiceMemoriesService.dataService()) != null) {
            publishSource = iMemoriesDataServiceDataService.getPublishSource(true);
        } else {
            publishSource = null;
        }
        videoComposer.setCreationId(aLambdaS13S1110000_12.s0);
        videoComposer.setFrom(ComposerFrom.MEMORIES);
        LaunchConfig launchConfig = MemoriesDataCenter.LJII;
        videoComposer.setStory(aLambdaS13S1110000_12.z2);
        videoComposer.m963import(new ALambdaS896S0100000_12((ArrayList) aLambdaS13S1110000_12.l1, (ArrayList<Memento>) 545));
        if (((ArrayList) aLambdaS13S1110000_12.l1).size() > 1) {
            videoComposer.music(new ALambdaS896S0100000_12(publishSource, 546));
        }
        ArrayList<Memento> mementos = (ArrayList) aLambdaS13S1110000_12.l1;
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(mementos, "mementos");
        String strLIZ = new C0L8P(launchConfig).LIZ(mementos);
        UIConfig ui = launchConfig.getUi();
        if (ui != null) {
            ui.getPlayerTitle();
        }
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ) && !C1387520m6N.LIZ(launchConfig)) {
            if (!mementos.isEmpty()) {
                Iterator<Memento> it = mementos.iterator();
                while (it.hasNext()) {
                    Aweme playerAweme = it.next().getPlayerAweme();
                    if (playerAweme != null && playerAweme.pastMemorySubType == 7) {
                        break;
                    }
                }
                videoComposer.textSticker(new ALambdaS63S1000000_12(strLIZ, 101));
            } else {
                videoComposer.textSticker(new ALambdaS63S1000000_12(strLIZ, 101));
            }
        }
        PublishConfig publishConfig = launchConfig.getPublishConfig();
        if (publishConfig != null && (infoStickers = publishConfig.getInfoStickers()) != null && (str = (String) CollectionsKt___CollectionsKt.randomOrNull(infoStickers, Random.Default)) != null) {
            videoComposer.infoSticker(new ALambdaS94S1200000_12(publishSource, str, launchConfig, 27));
        }
        MemoriesBizKt.LIZJ(videoComposer, launchConfig);
        MemoriesBizKt.LIZ(videoComposer, launchConfig);
        videoComposer.mob(new ALambdaS34S2100000_12((String) null, "upload", launchConfig, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS13S1110000_12 aLambdaS13S1110000_12, Object obj) {
        int i;
        int i2;
        C0L7Z c0l7z;
        ArrayList<String> infoStickers;
        String str;
        final int i3;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesDataService iMemoriesDataServiceDataService;
        List<String> list;
        String str2;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        String photoPath = "";
        MemoriesSource publishSource = null;
        if (((Memento) aLambdaS13S1110000_12.l1).getPlayerAweme() instanceof LocalImagesMemoryAweme) {
            ImageUrlStruct imageUrlStruct = ((Memento) aLambdaS13S1110000_12.l1).getImageUrlStruct();
            if (imageUrlStruct != null && (list = imageUrlStruct.urlList) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                photoPath = str2;
            }
            photoPath = new File(new URI(photoPath)).getAbsolutePath();
        } else {
            String str3 = (String) BuildersKt__BuildersKt.runBlocking$default(null, new MemoriesGeneratorKt$generateMemoriesOfSingleImage$1$realPath$1((Memento) aLambdaS13S1110000_12.l1, null), 1, null);
            if (str3 != null) {
                photoPath = str3;
            }
        }
        videoComposer.setCreationId(aLambdaS13S1110000_12.s0);
        videoComposer.setFrom(ComposerFrom.MEMORIES);
        videoComposer.setStory(aLambdaS13S1110000_12.z2);
        if (aLambdaS13S1110000_12.z2) {
            String strLIZ = CommonUtilsKt.LIZ(aLambdaS13S1110000_12.s0);
            if (FileUtils.LJFF(photoPath, strLIZ)) {
                videoComposer.setCover(strLIZ);
            }
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesDataServiceDataService = iMemoriesServiceMemoriesService.dataService()) != null) {
            publishSource = iMemoriesDataServiceDataService.getPublishSource(true);
        }
        LaunchConfig launchConfig = MemoriesDataCenter.LJII;
        Intrinsics.checkNotNull(photoPath);
        ImageUrlStruct imageUrlStruct2 = ((Memento) aLambdaS13S1110000_12.l1).getImageUrlStruct();
        if (imageUrlStruct2 != null) {
            i = imageUrlStruct2.width;
        } else {
            i = 1080;
        }
        ImageUrlStruct imageUrlStruct3 = ((Memento) aLambdaS13S1110000_12.l1).getImageUrlStruct();
        if (imageUrlStruct3 != null) {
            i2 = imageUrlStruct3.height;
        } else {
            i2 = 1920;
        }
        Intrinsics.checkNotNullParameter(photoPath, "photoPath");
        try {
            C1I9L c1i9lLIZ = new SourceStageCanvasSceneImageMaxSizeProcessor(new C1IA4(i, i2, photoPath, true, false)).LIZ();
            c0l7z = new C0L7Z(new Pair(Integer.valueOf(c1i9lLIZ.getOutputSize().getWidth()), Integer.valueOf(c1i9lLIZ.getOutputSize().getHeight())), C697790RIo.LIZ(new PointF(i, i2), new PointF(((Number) r5.getFirst()).intValue(), ((Number) r5.getSecond()).intValue())));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.pu.com54", "gphcan2i", "java/lang/Exception", ProfileManager.VERSION);
            c0l7z = null;
        }
        videoComposer.canvas(new ALambdaS137S1100000_12(c0l7z, photoPath, 51));
        videoComposer.music(new ALambdaS485S0200000_12(publishSource, launchConfig, 176));
        Memento memento = (Memento) aLambdaS13S1110000_12.l1;
        final boolean z = aLambdaS13S1110000_12.z2;
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(memento, "memento");
        final int i4 = 0;
        final String strLIZ2 = new C0L8P(launchConfig).LIZ(CollectionsKt__CollectionsKt.arrayListOf(memento));
        UIConfig ui = launchConfig.getUi();
        if (ui != null) {
            ui.getPlayerTitle();
        }
        if (strLIZ2 != null && !StringsKt__StringsKt.isBlank(strLIZ2) && !C1387520m6N.LIZ(launchConfig)) {
            ImageUrlStruct imageUrlStruct4 = memento.getImageUrlStruct();
            if (imageUrlStruct4 != null) {
                i3 = imageUrlStruct4.width;
            } else {
                i3 = 0;
            }
            ImageUrlStruct imageUrlStruct5 = memento.getImageUrlStruct();
            if (imageUrlStruct5 != null) {
                i4 = imageUrlStruct5.height;
            }
            if (i3 != 0 && i4 != 0) {
                videoComposer.textSticker(new Function1<TextSticker, Unit>() { // from class: com.ss.android.ugc.aweme.memories.publish.MemoriesBizKt$appendSingleImageStickers$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker r6) {
                        /*
                            r5 = this;
                            com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker r6 = (com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker) r6
                            java.lang.String r0 = "$this$textSticker"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            java.lang.String r0 = r2
                            r6.setText(r0)
                            r0 = 18
                            r6.setFontSize(r0)
                            r0 = 30000(0x7530, float:4.2039E-41)
                            r6.setEndTime(r0)
                            boolean r1 = r3
                            r0 = 0
                            java.lang.Float r3 = java.lang.Float.valueOf(r0)
                            if (r1 == 0) goto L85
                            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
                            if (r0 == 0) goto L3a
                            com.ss.android.ugc.aweme.services.external.ui.IStoryService r2 = r0.storyService()
                            if (r2 == 0) goto L3a
                            android.app.Application r1 = X.C2317371Fga.LIZ
                            java.lang.String r0 = "application"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            kotlin.Pair r4 = r2.calculateScreenSize(r1)
                            if (r4 != 0) goto L53
                        L3a:
                            kotlin.Pair r4 = new kotlin.Pair
                            android.app.Application r0 = X.C2317371Fga.LIZ
                            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth(r0)
                            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                            android.app.Application r0 = X.C2317371Fga.LIZ
                            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight(r0)
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                            r4.<init>(r1, r0)
                        L53:
                            int r1 = r4
                            java.lang.Object r0 = r4.getFirst()
                            java.lang.Number r0 = (java.lang.Number) r0
                            int r0 = r0.intValue()
                            int r1 = r1 * r0
                            int r0 = r5
                            int r1 = r1 / r0
                            kotlin.Pair r2 = new kotlin.Pair
                            r0 = 1051428126(0x3eab851e, float:0.33499998)
                            float r1 = (float) r1
                            float r1 = r1 * r0
                            java.lang.Object r0 = r4.getSecond()
                            java.lang.Number r0 = (java.lang.Number) r0
                            float r0 = r0.floatValue()
                            float r1 = r1 / r0
                            r0 = 1056964608(0x3f000000, float:0.5)
                            float r1 = r1 + r0
                            java.lang.Float r0 = java.lang.Float.valueOf(r1)
                            r2.<init>(r3, r0)
                        L7f:
                            r6.setOffset(r2)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L85:
                            kotlin.Pair r2 = new kotlin.Pair
                            r0 = 1062584975(0x3f55c28f, float:0.835)
                            java.lang.Float r0 = java.lang.Float.valueOf(r0)
                            r2.<init>(r3, r0)
                            goto L7f
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.publish.MemoriesBizKt$appendSingleImageStickers$1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
            }
        }
        PublishConfig publishConfig = launchConfig.getPublishConfig();
        if (publishConfig != null && (infoStickers = publishConfig.getInfoStickers()) != null && (str = (String) CollectionsKt___CollectionsKt.randomOrNull(infoStickers, Random.Default)) != null) {
            videoComposer.infoSticker(new ALambdaS94S1200000_12(publishSource, str, launchConfig, 26));
        }
        MemoriesBizKt.LIZJ(videoComposer, launchConfig);
        MemoriesBizKt.LIZ(videoComposer, launchConfig);
        videoComposer.mob(new ALambdaS34S2100000_12("slideshow", "upload", launchConfig, 11));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1110000_12(C1344930kzg c1344930kzg, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1344930kzg;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S1110000_12(List list, List<String> list2, String str, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = list;
        this.s0 = list2;
        this.z2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1110000_12(Memento memento, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = memento;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S1110000_12(String str, String str2, List<String> list, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.s0 = str;
        this.l1 = str2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S1110000_12(String str, String str2, boolean z, ArrayList<Memento> arrayList) {
        super(1);
        this.$t = arrayList;
        this.s0 = str;
        this.z2 = str2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1110000_12(boolean z, Ref.BooleanRef booleanRef, String str, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = booleanRef;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1110000_12(boolean z, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = num;
        this.s0 = str;
    }
}
