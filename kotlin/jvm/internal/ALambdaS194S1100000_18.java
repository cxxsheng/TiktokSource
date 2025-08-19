package kotlin.jvm.internal;

import X.C0T41;
import X.C0T4R;
import X.C0T87;
import X.C0TQG;
import X.C0UAO;
import X.C1032070cr4;
import X.C1ICO;
import X.C2325508x8;
import X.C500380Jd3;
import X.C745690T6u;
import X.C749650TMa;
import X.C752580TXh;
import X.C752750TXy;
import X.C753110TZi;
import X.C753260TZx;
import X.C756610TfM;
import X.C761100Tmb;
import X.C766860Tvt;
import Y.AComparatorS71S0000000_18;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cache.AbsLocalCache;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.ui.UserAutonomyStatementDialog;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUpdateType;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.EraseSourceResourceManager;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.utils.InfiniProductPackCoverTask;
import com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent;
import com.ss.android.ugc.aweme.tools.infini.xbiz.CreationXBizEditComponent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RecommendCameraPositionCache;
import com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class ALambdaS194S1100000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(VideoPublishEditModel videoPublishEditModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(CreationData creationData, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(CoverSelectorOperateUIComponent coverSelectorOperateUIComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = coverSelectorOperateUIComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(EraseSourceResourceManager eraseSourceResourceManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eraseSourceResourceManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(String str, C0T41 c0t41, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0t41;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(String str, C0T4R c0t4r, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0t4r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(String str, C761100Tmb c761100Tmb, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c761100Tmb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(String str, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS194S1100000_18(List list, List<C1032070cr4> list2, String str) {
        super(0);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String strLIZ = ((C0UAO) aLambdaS194S1100000_18.l1).LIZ();
        if (strLIZ == null) {
            return aLambdaS194S1100000_18.s0;
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String strLIZ = ((C0UAO) aLambdaS194S1100000_18.l1).LIZ();
        if (strLIZ == null) {
            return aLambdaS194S1100000_18.s0;
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS194S1100000_18.l1;
        if (videoPublishEditModel == null) {
            EditPagePrePublishController.LJI("cancelEditPagePrePublish null editModel");
        } else {
            C749650TMa c749650TMa = C749650TMa.LIZ;
            String str = aLambdaS194S1100000_18.s0;
            boolean zLJ = PublishExtKt.LJ(videoPublishEditModel);
            c749650TMa.getClass();
            C749650TMa.LIZ("cancelEditPagePrePublish", str, zLJ, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) aLambdaS194S1100000_18.l1;
        CoverSelectorUpdateType coverSelectorUpdateType = CoverSelectorUpdateType.ALBUM;
        String str = aLambdaS194S1100000_18.s0;
        KProperty<Object>[] kPropertyArr = CoverSelectorOperateUIComponent.z;
        coverSelectorOperateUIComponent.E0(-1.0f, coverSelectorUpdateType, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String resourceId;
        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
        if (iFoundationAVServiceLIZ != null) {
            String str = aLambdaS194S1100000_18.s0;
            Effect effect = (Effect) aLambdaS194S1100000_18.l1;
            if (effect != null) {
                resourceId = effect.getResourceId();
            } else {
                resourceId = null;
            }
            iFoundationAVServiceLIZ.setLastStickerId(str, resourceId, 19);
            iFoundationAVServiceLIZ.setLastSticker(effect);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        NLETrackEditorRuntimeImpl nLETrackEditorRuntimeImpl = (NLETrackEditorRuntimeImpl) aLambdaS194S1100000_18.l1;
        Bitmap bitmap = nLETrackEditorRuntimeImpl.LJIIIIZZ.LIZ;
        if (bitmap != null) {
            String str = aLambdaS194S1100000_18.s0;
            if (!bitmap.isRecycled()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniPreviewBitmap : set nle bitmap invalid , from ");
                sb.append(str);
                nLETrackEditorRuntimeImpl.LLJJ(StringBuilderCache.release(sb));
                bitmap.recycle();
            }
            C766860Tvt c766860Tvt = nLETrackEditorRuntimeImpl.LJIIIIZZ;
            Pair<Integer, Integer> pair = c766860Tvt.LIZIZ;
            long j = c766860Tvt.LIZJ;
            c766860Tvt.getClass();
            nLETrackEditorRuntimeImpl.LJIIIIZZ = new C766860Tvt(null, pair, j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String creationId = ((EraseSourceResourceManager) aLambdaS194S1100000_18.l1).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((EraseSourceResourceManager) aLambdaS194S1100000_18.l1).LIZ), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS194S1100000_18.s0, "ai_earse", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String creationId = ((InfiniProductPackCoverTask) aLambdaS194S1100000_18.l1).LJ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniProductPackCoverTask) aLambdaS194S1100000_18.l1).LJ), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS194S1100000_18.s0, "note_template_cover", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String creationId = ((InfiniNativeTextEditComponent) aLambdaS194S1100000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniNativeTextEditComponent) aLambdaS194S1100000_18.l1).getCreationData()), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS194S1100000_18.s0, "native_text", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String videoPath;
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        String str = aLambdaS194S1100000_18.s0;
        EditPreviewInfo previewInfo = ((C0T41) aLambdaS194S1100000_18.l1).LIZ.getPreviewInfo();
        if (previewInfo == null || (videoList = previewInfo.getVideoList()) == null || (editVideoSegment = videoList.get(0)) == null || (videoPath = editVideoSegment.getVideoPath()) == null) {
            videoPath = "";
        }
        return new C753260TZx(str, new C753110TZi(videoPath));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        Keva keva = CreationGlobalConfig.LIZJ;
        String str = aLambdaS194S1100000_18.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config_");
        if (str == null) {
            str = "unknown";
        }
        sb.append(str);
        keva.storeString(StringBuilderCache.release(sb), C2325508x8.LIZJ((C0T4R) aLambdaS194S1100000_18.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        CreationData creationData = (CreationData) aLambdaS194S1100000_18.l1;
        String str = aLambdaS194S1100000_18.s0;
        try {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData());
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            VideoQualityWatchDog.LJIJI(creationData, infiniPackData, str, null);
            InfiniImageQualityMobUtil.LJI(creationData, "scene_edit", null, null, infiniPackData, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.InfiniEditSceneSaveLocalTask$infiniCompile$2$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        CreationData creationData = (CreationData) aLambdaS194S1100000_18.l1;
        String str = aLambdaS194S1100000_18.s0;
        try {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData());
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            VideoQualityWatchDog.LJIJJ(creationData, infiniPackData, str, null);
            InfiniImageQualityMobUtil.LJII(creationData, infiniPackData, "scene_edit", null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.InfiniEditSceneSaveLocalTask$infiniCompile$2$1$3$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        UserAutonomyStatementDialog.Companion companion = UserAutonomyStatementDialog.Companion;
        FragmentManager supportFragmentManager = ((PublishAdvancedSettingsPanelManager) aLambdaS194S1100000_18.l1).LIZ.getSupportFragmentManager();
        PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager = (PublishAdvancedSettingsPanelManager) aLambdaS194S1100000_18.l1;
        BaseShortVideoContext baseShortVideoContext = publishAdvancedSettingsPanelManager.LIZIZ;
        PublishDeclareModel publishDeclareModel = publishAdvancedSettingsPanelManager.LJI;
        Intrinsics.checkNotNull(publishDeclareModel);
        String str = aLambdaS194S1100000_18.s0;
        ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18((PublishAdvancedSettingsPanelManager) aLambdaS194S1100000_18.l1, 7);
        companion.getClass();
        UserAutonomyStatementDialog.Companion.LIZ(supportFragmentManager, baseShortVideoContext, publishDeclareModel, str, aLambdaS955S0100000_18);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String creationId = ((CreationData) aLambdaS194S1100000_18.l1).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C745690T6u(creationId, C0TQG.LJIILJJIL((CreationData) aLambdaS194S1100000_18.l1), C0TQG.LJIIJ((CreationData) aLambdaS194S1100000_18.l1), C0TQG.LJFF((CreationData) aLambdaS194S1100000_18.l1, false, false), aLambdaS194S1100000_18.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String creationId = ((AIImageExpandUIComponent) aLambdaS194S1100000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((AIImageExpandUIComponent) aLambdaS194S1100000_18.l1).getCreationData()), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS194S1100000_18.s0, "ai_expand", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        Object objCreateFailure;
        AbsLocalCache absLocalCache = (AbsLocalCache) aLambdaS194S1100000_18.l1;
        String str = aLambdaS194S1100000_18.s0;
        try {
            absLocalCache.getClass();
            AbsLocalCache.LJII("writeToRepoOnWorker: " + str);
            ((Keva) absLocalCache.LIZLLL.getValue()).storeString("extra_data", str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.AbsLocalCache$writeToRepoOnWorker$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        AbsLocalCache absLocalCache2 = (AbsLocalCache) aLambdaS194S1100000_18.l1;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = "writeToRepoOnWorker failed, error: " + thM1869exceptionOrNullimpl;
            absLocalCache2.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            ToolsLogUtil.e(C756610TfM.LIZIZ, "LocalImageCache", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        String creationId = ((CreationXBizEditComponent) aLambdaS194S1100000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        return new C0T87(creationId, C0TQG.LJIIL(((CreationXBizEditComponent) aLambdaS194S1100000_18.l1).getCreationData()), C0TQG.LJIIJ(((CreationXBizEditComponent) aLambdaS194S1100000_18.l1).getCreationData()), C0TQG.LJFF(((CreationXBizEditComponent) aLambdaS194S1100000_18.l1).getCreationData(), false, false), aLambdaS194S1100000_18.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS194S1100000_18 aLambdaS194S1100000_18) {
        Object objCreateFailure;
        String str;
        List list = (List) aLambdaS194S1100000_18.l1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Integer numLJI = ((C1032070cr4) obj).LJI();
            int type = AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR.getTYPE();
            if (numLJI != null && numLJI.intValue() == type) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C752750TXy(((C1032070cr4) it.next()).LIZLLL()));
        }
        RecommendCameraPositionCache.LIZIZ().storeString(aLambdaS194S1100000_18.s0, GsonUtil.toJson(new C752580TXh(arrayList2, Long.valueOf(System.currentTimeMillis()))));
        if (RecommendCameraPositionCache.LIZIZ().count() > 5) {
            Map<String, ?> all = RecommendCameraPositionCache.LIZIZ().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            ArrayList arrayList3 = new ArrayList(all.size());
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                try {
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    objCreateFailure = (C752580TXh) GsonUtil.fromJson(str, C752580TXh.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.RecommendCameraPositionCache$save$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                    objCreateFailure = new C752580TXh(null, Long.MIN_VALUE);
                }
                arrayList3.add(new Pair(key, objCreateFailure));
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS71S0000000_18(10));
            Iterator it2 = CollectionsKt___CollectionsKt.take(listSortedWith, listSortedWith.size() - 5).iterator();
            while (it2.hasNext()) {
                RecommendCameraPositionCache.LIZIZ().erase((String) ((Pair) it2.next()).getFirst());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS194S1100000_18 r9) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS194S1100000_18.invoke$8(kotlin.jvm.internal.ALambdaS194S1100000_18):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(CreationXBizEditComponent creationXBizEditComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationXBizEditComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(NLETrackEditorRuntimeImpl nLETrackEditorRuntimeImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = nLETrackEditorRuntimeImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishAdvancedSettingsPanelManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(AbsLocalCache absLocalCache, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = absLocalCache;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(AIImageExpandUIComponent aIImageExpandUIComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = aIImageExpandUIComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(InfiniNativeTextEditComponent infiniNativeTextEditComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniNativeTextEditComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(InfiniProductPackCoverTask infiniProductPackCoverTask, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniProductPackCoverTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S1100000_18(C0UAO c0uao, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0uao;
        this.s0 = str;
    }
}
