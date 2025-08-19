package kotlin.jvm.internal;

import X.C0JX5;
import X.C0RK7;
import X.C1337820koD;
import X.C1337920koN;
import X.C1338050koa;
import X.C500380Jd3;
import X.InterfaceC1337830koE;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.services.template.IImuseTemplateService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import com.ss.android.ugc.aweme.trends.tool.TrendsDetailBottomController;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS22S1100100_28 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1100100_28 aLambdaS22S1100100_28, Object obj) {
        ToolsLogUtil.e(C0RK7.LIZIZ, "HalfMovieDetailFragment showError, getVideoFeatures onError");
        ((C0JX5) aLambdaS22S1100100_28.l1).monitorFetchVideoFeatures(aLambdaS22S1100100_28.s0, "template_detail_page", false, System.currentTimeMillis() - aLambdaS22S1100100_28.j2, -1, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S1100100_28 aLambdaS22S1100100_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IPixelPlasticService iPixelPlasticServicePixelPlasticService = execute.pixelPlasticService();
        AppCompatActivity appCompatActivity = ((RecordPresetResourceLoader) aLambdaS22S1100100_28.l1).a;
        String str = aLambdaS22S1100100_28.s0;
        String shootWay = ((RecordPresetResourceLoader) aLambdaS22S1100100_28.l1).g.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        String strLIZ = C500380Jd3.LIZ();
        PixelPlasticEnterFrom.PageAnchor pageAnchor = PixelPlasticEnterFrom.PageAnchor.INSTANCE;
        IPixelPlasticService.DefaultImpls.launchToAlbum$default(iPixelPlasticServicePixelPlasticService, appCompatActivity, str, true, new PixelPlasticContextModel(shootWay, strLIZ, pageAnchor.getName(), pageAnchor, "mv_page", "mv_detail_type", new PixelPlasticPerformanceMob(aLambdaS22S1100100_28.j2, 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L), new PixelPlasticExtra("", null, null), null, null, null, null, null, 0, null), null, false, 0, null, null, 496, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1100100_28 aLambdaS22S1100100_28, Object obj) {
        List<InteractStickerStruct> interactStickerStructs;
        Object obj2;
        Effect effect;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final MusicDetailBottomController musicDetailBottomController = (MusicDetailBottomController) aLambdaS22S1100100_28.l1;
        musicDetailBottomController.LJ = aLambdaS22S1100100_28.j2;
        FragmentActivity fragmentActivity = musicDetailBottomController.LIZ;
        MDMusic mDMusic = musicDetailBottomController.LJI;
        String str = aLambdaS22S1100100_28.s0;
        if (mDMusic != null) {
            MusicModel musicModelConvertToMusicModel = mDMusic.convertToMusicModel();
            Intrinsics.checkNotNull(musicModelConvertToMusicModel);
            if (MusicDetailShootUtils.LIZ(musicModelConvertToMusicModel, musicDetailBottomController.LIZIZ, fragmentActivity)) {
                Aweme aweme = musicDetailBottomController.LIZIZ.getAweme();
                List<InteractStickerStruct> listListOf = null;
                if (aweme != null) {
                    interactStickerStructs = aweme.getInteractStickerStructs();
                } else {
                    interactStickerStructs = null;
                }
                boolean zIsAICreationAnchor = false;
                if ((interactStickerStructs == null || interactStickerStructs.isEmpty()) && aweme != null && C1337920koN.LIZ()) {
                    InteractStickerStruct interactStickerStructLIZ = C1338050koa.LIZ(aweme);
                    if (interactStickerStructLIZ != null) {
                        listListOf = CollectionsKt__CollectionsJVMKt.listOf(interactStickerStructLIZ);
                    }
                } else {
                    listListOf = interactStickerStructs;
                }
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                Pair<Integer, String> currentApplyTemplateInfo = ((IImuseTemplateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IImuseTemplateService.class))).getCurrentApplyTemplateInfo(aweme);
                if (currentApplyTemplateInfo != null && currentApplyTemplateInfo.getFirst().intValue() == 14) {
                    musicDetailBottomController.LIZIZ.setImageTemplateId(currentApplyTemplateInfo.getSecond());
                }
                IAICreationService iAICreationServiceAiCreationService = execute.aiCreationService();
                Effect effect2 = musicDetailBottomController.LIZJ.LIZLLL;
                if (effect2 != null) {
                    zIsAICreationAnchor = iAICreationServiceAiCreationService.isAICreationProp(effect2);
                } else if (aweme != null) {
                    zIsAICreationAnchor = iAICreationServiceAiCreationService.isAICreationAnchor(aweme);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str2 = ProfileManager.VERSION;
                if (!zIsAICreationAnchor) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_sticker_aigc", obj2);
                if (zIsAICreationAnchor && (effect = musicDetailBottomController.LIZJ.LIZLLL) != null) {
                    String aigcType = iAICreationServiceAiCreationService.getAigcType(effect);
                    if (aigcType == null) {
                        aigcType = "sticker_aigc";
                    }
                    linkedHashMap.put("aigc_type", aigcType);
                    if (!iAICreationServiceAiCreationService.supportMultiMaterials(effect)) {
                        str2 = "0";
                    }
                    linkedHashMap.put("aigc_mix_type", str2);
                }
                linkedHashMap.putAll(musicDetailBottomController.LJIIL);
                MusicDetailShootUtils.LJI(str, musicDetailBottomController.LIZIZ, mDMusic, listListOf, "click_music_publish", linkedHashMap);
                MusicDetailShootUtils.LJFF(musicDetailBottomController.LIZIZ, str);
                execute.monitorService().providePerfStepMonitor().pathStart("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(116));
                execute.monitorService().providePerfStepMonitor().pathStart("creative_tools_pref_path_beauty_first_frame", AFLambdaS371S0000000_16.get$arr$(117));
                CapabilityScheduler.requestOptimizedScene(CustomScene.DY_TAB_PUBLISH_LOAD, 3000);
                C1337820koD c1337820koD = musicDetailBottomController.LIZJ;
                c1337820koD.LIZJ = new InterfaceC1337830koE() { // from class: X.0koH
                    /* JADX WARN: Code restructure failed: missing block: B:116:?, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bd, code lost:
                    
                        X.C1337870koI.LIZIZ().publishService().addMusic(r13);
                        r2 = new android.content.Intent();
                        r2.putExtra(com.tt.miniapphost.AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, r12);
                        r2.putExtra("music_model", r13);
                        r2.putExtra("music_origin", 0);
                        com.ss.android.ugc.aweme.music.new_model.MusicBuzModel.Companion.getClass();
                        r0 = X.C2259771DQe.LIZIZ(r13);
                        r0.setLocalPath(r12);
                        r1 = new com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult();
                        r1.setSelectMusic(r0);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f6, code lost:
                    
                        if (r8.LIZIZ.getChooseMusicRequest() == null) goto L51;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f8, code lost:
                    
                        r1.setMusicOrigin("banner");
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fd, code lost:
                    
                        r2.putExtra(com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult.class.getName(), r1);
                        r8.LIZ.setResult(-1, r2);
                        r8.LIZ.finish();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
                    
                        if (kotlin.jvm.internal.Intrinsics.areEqual(r8.LIZIZ.getFrom(), "choose_music_with_scene") == false) goto L116;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:53:0x011e, code lost:
                    
                        r8.LIZ.overridePendingTransition(0, com.ss.android.ugc.aweme.R.anim.bottom_out);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:54:0x0126, code lost:
                    
                        return;
                     */
                    @Override // X.InterfaceC1337830koE
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(java.lang.String r12, com.ss.android.ugc.aweme.shortvideo.model.MusicModel r13, X.C1281390jLC r14) {
                        /*
                            Method dump skipped, instructions count: 484
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1337860koH.LIZ(java.lang.String, com.ss.android.ugc.aweme.shortvideo.model.MusicModel, X.0jLC):void");
                    }
                };
                c1337820koD.LIZ(musicModelConvertToMusicModel);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f8  */
    /* JADX WARN: Type inference failed for: r0v220 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS22S1100100_28 r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 1517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS22S1100100_28.invoke$3(kotlin.jvm.internal.ALambdaS22S1100100_28, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1100100_28(C0JX5 c0jx5, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0jx5;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1100100_28(MusicDetailBottomController musicDetailBottomController, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicDetailBottomController;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1100100_28(RecordPresetResourceLoader recordPresetResourceLoader, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordPresetResourceLoader;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1100100_28(TrendsDetailBottomController trendsDetailBottomController, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetailBottomController;
        this.j2 = j;
        this.s0 = str;
    }
}
