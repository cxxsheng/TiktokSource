package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import X.AbstractC677400Qat;
import X.C0QLM;
import X.C0U81;
import X.C0U83;
import X.C1876970ypo;
import X.C1876980ypp;
import X.C1879620yu5;
import X.C1879630yu6;
import X.C1883160yzn;
import X.C421990GZu;
import X.C545170LJo;
import X.C567970M9g;
import X.C677380Qar;
import X.C677390Qas;
import X.C703450Rbo;
import X.C756170Tee;
import X.C756220Tej;
import X.InterfaceC1876150yoU;
import X.InterfaceC679930Qey;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPMaterial;
import com.bytedance.creationkit.jni.NPPreprocessInfo;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.MediaItemUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.OpenTemplateFollowEffectOptimize;
import com.ss.android.ugc.aweme.property.TemplateFollowSupportCropHighLightTime;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.MiniMumMediaCountRateForFlexibleSlotTemplate;
import com.ss.android.ugc.aweme.shortvideo.PresetPrepareMaxWaitTimeConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateSupportLivePhoto;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.template.TemplateExtensionKt;
import com.ss.ugc.aweme.pixelplastic.AiPortraitTemplateEditInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes32.dex */
public final class PixelPlasticAlbumChosenImpl implements C0QLM {
    public final Activity a;
    public final ShortVideoContext b;
    public final Lazy c;
    public final Lazy d;
    public InterfaceC679930Qey e;
    public boolean f;
    public int g;
    public Tarot h;
    public TarotV2 i;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DownloadResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DownloadResult[] $VALUES;
        public static final DownloadResult AIGC_ERROR;
        public static final DownloadResult AIGC_SUCCESS;
        public static final DownloadResult COPY_FAIL;
        public static final DownloadResult COPY_SUCCESS;
        public static final DownloadResult DOWNLOADING;
        public static final DownloadResult DOWNLOAD_FAIL;
        public static final DownloadResult DOWNLOAD_SUCCESS;
        public static final DownloadResult HIT_CACHE;
        public static final DownloadResult NO_AIGC;

        public static EnumEntries<DownloadResult> getEntries() {
            return $ENTRIES;
        }

        public static DownloadResult[] values() {
            return (DownloadResult[]) $VALUES.clone();
        }

        static {
            DownloadResult downloadResult = new DownloadResult("HIT_CACHE", 0);
            HIT_CACHE = downloadResult;
            DownloadResult downloadResult2 = new DownloadResult("DOWNLOADING", 1);
            DOWNLOADING = downloadResult2;
            DownloadResult downloadResult3 = new DownloadResult("DOWNLOAD_SUCCESS", 2);
            DOWNLOAD_SUCCESS = downloadResult3;
            DownloadResult downloadResult4 = new DownloadResult("DOWNLOAD_FAIL", 3);
            DOWNLOAD_FAIL = downloadResult4;
            DownloadResult downloadResult5 = new DownloadResult("NO_AIGC", 4);
            NO_AIGC = downloadResult5;
            DownloadResult downloadResult6 = new DownloadResult("COPY_SUCCESS", 5);
            COPY_SUCCESS = downloadResult6;
            DownloadResult downloadResult7 = new DownloadResult("COPY_FAIL", 6);
            COPY_FAIL = downloadResult7;
            DownloadResult downloadResult8 = new DownloadResult("AIGC_ERROR", 7);
            AIGC_ERROR = downloadResult8;
            DownloadResult downloadResult9 = new DownloadResult("AIGC_SUCCESS", 8);
            AIGC_SUCCESS = downloadResult9;
            DownloadResult[] downloadResultArr = {downloadResult, downloadResult2, downloadResult3, downloadResult4, downloadResult5, downloadResult6, downloadResult7, downloadResult8, downloadResult9};
            $VALUES = downloadResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(downloadResultArr);
        }

        public static DownloadResult valueOf(String str) {
            return (DownloadResult) Enum.valueOf(DownloadResult.class, str);
        }

        public DownloadResult(String str, int i) {
        }
    }

    public final InterfaceC1876150yoU LJIIIIZZ() {
        return (InterfaceC1876150yoU) this.c.getValue();
    }

    public final void LJII() {
        InterfaceC679930Qey interfaceC679930Qey = this.e;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.d.getValue(), null);
    }

    @Override // X.C0QLM
    public final void LIZJ(TarotV2 tarotV2) {
        this.i = tarotV2;
    }

    @Override // X.C0QLM
    public final void LIZLLL(Tarot tarot) {
        this.h = tarot;
    }

    public static boolean LJIIIZ(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String fileLocalUriPath = ((MediaModel) it.next()).getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            linkedHashSet.add(fileLocalUriPath);
        }
        if (linkedHashSet.size() < list.size()) {
            return true;
        }
        return false;
    }

    public final InterfaceC679930Qey LJI(boolean z) {
        String str;
        Activity activity = this.a;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        if (z) {
            str = "效果生成中";
        } else {
            str = "正在合成中";
        }
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = str;
        c1883160yzn.LIZLLL = true;
        c1883160yzn.LIZIZ = true;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS42S0100000_4(this, 521);
        return CreativeStyleProgressFactory.LIZ(activity, 1808, creativeStyleProgressBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.ArrayList] */
    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        String str;
        String creationId;
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ?? ListOf;
        CKGenericTemplateModel cKGenericTemplateModel;
        String modeIdImpl;
        boolean z2;
        String sdkModel;
        PixelPlasticContextModel contextModel;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        PixelPlasticModel pixelPlasticModel = (PixelPlasticModel) data.getParcelableExtra("key_pixel_plastic_model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PixelPlasticAlbumChosenImpl onChosenResult shortVideoContext creation id = ");
        ShortVideoContext shortVideoContext = this.b;
        Integer numValueOf4 = null;
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" pixelPlasticModel creationId = ");
        if (pixelPlasticModel != null && (contextModel = pixelPlasticModel.getContextModel()) != null) {
            creationId = contextModel.getCreationId();
        } else {
            creationId = null;
        }
        sb.append(creationId);
        C545170LJo.LIZIZ(StringBuilderCache.release(sb));
        if (pixelPlasticModel != null && (sdkModel = pixelPlasticModel.getSdkModel()) != null && sdkModel.length() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            LJIIJ(null, null, true, "", -1);
            LJIIJ(null, null, false, "get pixelPlasticModel is null", -1);
            C545170LJo.LIZ("PixelPlasticAlbumChosenImpl onChosenResult pixelPlasticModel is null");
            return;
        }
        CKGenericTemplateModel cKGenericTemplateModelLJIILLIIL = ExtensionKt.LJIILLIIL(pixelPlasticModel);
        if (cKGenericTemplateModelLJIILLIIL == null) {
            LJIIJ(null, null, true, "", -1);
            LJIIJ(null, null, false, " pixelPlasticModelStr to Model fail", -2);
            C545170LJo.LIZ("PixelPlasticAlbumChosenImpl onChosenResult pixelPlasticModelStr to Model fail");
            return;
        }
        GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModelLJIILLIIL);
        boolean zLIZLLL = C0U81.LIZLLL(genericTemplate);
        boolean zIsPixelImageTemplateTypeOfGeneric = GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate);
        if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(cKGenericTemplateModelLJIILLIIL)) {
            pixelPlasticModel.getContextModel().getPerformanceMob().setNoteTemplate(true);
        }
        TemplateMob.LJI = System.currentTimeMillis();
        PixelPlasticPerformanceMob performanceMob = pixelPlasticModel.getContextModel().getPerformanceMob();
        performanceMob.setStartAlbumToEdit(jCurrentTimeMillis);
        performanceMob.setDownloadModelDuration(0L);
        performanceMob.setDownloadModelHitCache(false);
        performanceMob.setTarotPrepareDuration(0L);
        performanceMob.setTarotPrepareSuccess(false);
        performanceMob.setApplyModelStatus(0);
        performanceMob.setApplyModelDuration(0L);
        LJIIJ(pixelPlasticModel, cKGenericTemplateModelLJIILLIIL, true, "", -3);
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.a);
            LJIIJ(pixelPlasticModel, cKGenericTemplateModelLJIILLIIL, false, "no net", -5);
            return;
        }
        List parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayListLIZ = C567970M9g.LIZ(parcelableArrayListExtra);
        if (arrayListLIZ != null && !arrayListLIZ.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListLIZ.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (StringExtKt.isNotNullOrEmpty(((MediaModel) next).getFileLocalUriPath())) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayListLIZ2 = C567970M9g.LIZ(arrayList);
            List<PixelRequireMaterial> listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(cKGenericTemplateModelLJIILLIIL, true);
            if (listLIZJ != null && (ExtensionKt.LJIIJJI(listLIZJ) || ((arrayListLIZ2 != null && arrayListLIZ2.size() == listLIZJ.size()) || zLIZLLL))) {
                double dCeil = Math.ceil(listLIZJ.size() * MiniMumMediaCountRateForFlexibleSlotTemplate.count());
                if (ExtensionKt.LJIIJJI(listLIZJ) && !zLIZLLL) {
                    Intrinsics.checkNotNull(arrayListLIZ2);
                    if (arrayListLIZ2.size() < dCeil) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("selectMediaModel size is ");
                        sb2.append(Integer.valueOf(arrayListLIZ2.size()));
                        sb2.append(", \" + \"require list is ");
                        sb2.append(Integer.valueOf(listLIZJ.size()));
                        LJIIJ(pixelPlasticModel, cKGenericTemplateModelLJIILLIIL, false, StringBuilderCache.release(sb2), -10);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("PixelPlasticAlbumChosenImpl flexible slot onChosenResult selectMediaModel size is ");
                        sb3.append(Integer.valueOf(arrayListLIZ2.size()));
                        sb3.append(", require list is ");
                        sb3.append(Integer.valueOf(listLIZJ.size()));
                        C545170LJo.LIZ(StringBuilderCache.release(sb3));
                        return;
                    }
                }
                C756220Tej.LIZ(7, String.valueOf(cKGenericTemplateModelLJIILLIIL.getTemplate_id()));
                if (!(pixelPlasticModel.getContextModel().getMvSource() instanceof PixelPlasticEnterFrom.InspireOldTemplate) && !(pixelPlasticModel.getContextModel().getMvSource() instanceof PixelPlasticEnterFrom.InspireRecommend)) {
                    C756220Tej.LIZ(15, String.valueOf(cKGenericTemplateModelLJIILLIIL.getTemplate_id()));
                    C756220Tej.LIZ(16, String.valueOf(cKGenericTemplateModelLJIILLIIL.getType()));
                } else {
                    C756220Tej.LIZ(9, String.valueOf(cKGenericTemplateModelLJIILLIIL.getTemplate_id()));
                    C756220Tej.LIZ(37, String.valueOf(cKGenericTemplateModelLJIILLIIL.getType()));
                }
                PixelPlasticAigcInfo pixelPlasticAigcInfo = new PixelPlasticAigcInfo(null, false, false, null, null);
                boolean zLIZ = C0U83.LIZ(new GenericTemplate(cKGenericTemplateModelLJIILLIIL));
                if (arrayListLIZ2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayListLIZ2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (next2 instanceof MyMediaModel) {
                            arrayList2.add(next2);
                        }
                    }
                    ListOf = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        MyMediaModel myMediaModel = (MyMediaModel) it3.next();
                        AiPortraitModelStruct aiPortraitModelStruct = myMediaModel.A;
                        if (aiPortraitModelStruct != null) {
                            modeIdImpl = aiPortraitModelStruct.getModeIdImpl();
                        } else {
                            modeIdImpl = null;
                        }
                        String str2 = myMediaModel.h;
                        AiPortraitModelStruct aiPortraitModelStruct2 = myMediaModel.A;
                        if (aiPortraitModelStruct2 != null && aiPortraitModelStruct2.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ListOf.add(new AiPortraitTemplateEditInfo(modeIdImpl, str2, Boolean.valueOf(z2)));
                    }
                } else {
                    ListOf = CollectionsKt__CollectionsJVMKt.listOf(new AiPortraitTemplateEditInfo(null, null, null));
                }
                TemplateExtensionKt.LIZIZ(pixelPlasticAigcInfo, listLIZJ, cKGenericTemplateModelLJIILLIIL, zLIZ, ListOf);
                pixelPlasticModel.setPixelPlasticAigcInfo(pixelPlasticAigcInfo);
                if (zLIZLLL) {
                    Intrinsics.checkNotNull(arrayListLIZ2);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it4 = arrayListLIZ2.iterator();
                    while (it4.hasNext()) {
                        Object next3 = it4.next();
                        MyMediaModel myMediaModel2 = (MyMediaModel) ((MediaModel) next3);
                        if (myMediaModel2 == null || !myMediaModel2.v) {
                            arrayList3.add(next3);
                        }
                    }
                    arrayListLIZ2 = C567970M9g.LIZ(arrayList3);
                }
                if (zIsPixelImageTemplateTypeOfGeneric) {
                    Intrinsics.checkNotNull(arrayListLIZ2);
                    try {
                        pixelPlasticModel = pixelPlasticModel;
                        cKGenericTemplateModelLJIILLIIL = cKGenericTemplateModelLJIILLIIL;
                        try {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PixelPlasticAlbumChosenImpl$processImageTemplate$1(listLIZJ, this, arrayListLIZ2, cKGenericTemplateModelLJIILLIIL, pixelPlasticModel, -1, data, null), 3, null);
                            ((Handler) this.d.getValue()).postDelayed(new Runnable() { // from class: X.0ypq
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl = this.a;
                                    pixelPlasticAlbumChosenImpl.e = pixelPlasticAlbumChosenImpl.LJI(true);
                                    InterfaceC679930Qey interfaceC679930Qey = this.a.e;
                                    if (interfaceC679930Qey != null) {
                                        interfaceC679930Qey.show();
                                    }
                                }
                            }, 500L);
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.pix.pix2", "primtem", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("prepare exception: ");
                            sb4.append(e.getMessage());
                            LJIIJ(pixelPlasticModel, cKGenericTemplateModelLJIILLIIL, false, StringBuilderCache.release(sb4), -9);
                            LJII();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("PixelPlasticAlbumChosenImpl prepare exception  ");
                            sb5.append(pixelPlasticModel.getMvId());
                            sb5.append(' ');
                            sb5.append(e.getMessage());
                            C545170LJo.LIZ(StringBuilderCache.release(sb5));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        pixelPlasticModel = pixelPlasticModel;
                        cKGenericTemplateModelLJIILLIIL = cKGenericTemplateModelLJIILLIIL;
                    }
                } else {
                    Intrinsics.checkNotNull(arrayListLIZ2);
                    try {
                        cKGenericTemplateModel = cKGenericTemplateModelLJIILLIIL;
                        try {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PixelPlasticAlbumChosenImpl$processVideoTemplate$1(data, listLIZJ, this, cKGenericTemplateModel, arrayListLIZ2, pixelPlasticModel, -1, null), 3, null);
                            ((Handler) this.d.getValue()).postDelayed(new Runnable() { // from class: X.0ypr
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl = this.a;
                                    pixelPlasticAlbumChosenImpl.e = pixelPlasticAlbumChosenImpl.LJI(false);
                                    InterfaceC679930Qey interfaceC679930Qey = this.a.e;
                                    if (interfaceC679930Qey != null) {
                                        interfaceC679930Qey.show();
                                    }
                                }
                            }, 500L);
                        } catch (Exception e3) {
                            e = e3;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.pix.pix2", "prvitem", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("prepare exception: ");
                            sb6.append(e.getMessage());
                            LJIIJ(pixelPlasticModel, cKGenericTemplateModel, false, StringBuilderCache.release(sb6), -9);
                            LJII();
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("PixelPlasticAlbumChosenImpl prepare exception  ");
                            sb7.append(pixelPlasticModel.getMvId());
                            sb7.append(' ');
                            sb7.append(e.getMessage());
                            C545170LJo.LIZ(StringBuilderCache.release(sb7));
                        }
                    } catch (Exception e4) {
                        e = e4;
                        cKGenericTemplateModel = cKGenericTemplateModelLJIILLIIL;
                    }
                }
            } else {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("selectMediaModel size is ");
                if (arrayListLIZ2 != null) {
                    numValueOf4 = Integer.valueOf(arrayListLIZ2.size());
                }
                sb8.append(numValueOf4);
                sb8.append(", \" + \"require list is ");
                if (listLIZJ != null) {
                    numValueOf = Integer.valueOf(listLIZJ.size());
                } else {
                    numValueOf = null;
                }
                sb8.append(numValueOf);
                LJIIJ(pixelPlasticModel, cKGenericTemplateModelLJIILLIIL, false, StringBuilderCache.release(sb8), -7);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("PixelPlasticAlbumChosenImpl onChosenResult selectMediaModel size is ");
                if (arrayListLIZ2 != null) {
                    numValueOf2 = Integer.valueOf(arrayListLIZ2.size());
                } else {
                    numValueOf2 = null;
                }
                sb9.append(numValueOf2);
                sb9.append(", require list is ");
                if (listLIZJ != null) {
                    numValueOf3 = Integer.valueOf(listLIZJ.size());
                } else {
                    numValueOf3 = null;
                }
                sb9.append(numValueOf3);
                C545170LJo.LIZ(StringBuilderCache.release(sb9));
            }
        } else {
            C545170LJo.LIZ("PixelPlasticAlbumChosenImpl onChosenResult selectMediaModel is null");
            LJIIJ(pixelPlasticModel, cKGenericTemplateModelLJIILLIIL, false, "selectMediaModel is null", -6);
        }
    }

    public PixelPlasticAlbumChosenImpl(Activity activity, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = shortVideoContext;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(646));
        this.d = LazyKt__LazyJVMKt.lazy((PixelPlasticAlbumChosenImpl$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PixelPlasticAlbumChosenImpl$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJFF(java.util.List r4, java.util.List r5) {
        /*
            boolean r2 = r4 instanceof java.util.Collection
            if (r2 == 0) goto L24
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L24
        Ld:
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L42
        L16:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalCommon.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L22:
            long r2 = (long) r0
            return r2
        L24:
            java.util.Iterator r1 = r4.iterator()
        L28:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            boolean r0 = r0.isAigc()
            if (r0 == 0) goto L28
            int r0 = com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalAigc.LIZ()
            goto L22
        L3f:
            if (r2 == 0) goto L42
            goto Ld
        L42:
            java.util.Iterator r1 = r4.iterator()
        L46:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            boolean r0 = r0.getPrepare()
            if (r0 == 0) goto L46
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r5.iterator()
        L61:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            boolean r0 = r0.isVideoType()
            if (r0 == 0) goto L61
            r3.add(r1)
            goto L61
        L78:
            java.util.Iterator r2 = r3.iterator()
            r4 = 0
        L7e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            long r0 = r0.getDuration()
            long r4 = r4 + r0
            goto L7e
        L90:
            int r0 = com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalKoutu.LIZ()
            long r2 = (long) r0
            long r2 = r2 * r4
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl.LJFF(java.util.List, java.util.List):long");
    }

    public static C756170Tee LJ(C1879630yu6 c1879630yu6, PixelRequireMaterial pixelRequireMaterial, CKGenericTemplateModel cKGenericTemplateModel) {
        C1879620yu5 c1879620yu5LJI;
        int duration;
        AbstractC677400Qat abstractC677400Qat;
        String strLIZ;
        VEFeatureInfoWrapper veFeatureInfoWrapper;
        FeatureInfo featureInfo;
        Uri uri;
        C703450Rbo c703450Rbo = c1879630yu6.LJI().LJII;
        if (c703450Rbo != null) {
            if (EnableGenericTemplateSupportLivePhoto.LIZ() && Intrinsics.areEqual(pixelRequireMaterial.isLiveMode(), Boolean.FALSE)) {
                if (c703450Rbo == null || (c1879620yu5LJI = c703450Rbo.LIZ) == null) {
                    c1879620yu5LJI = c1879630yu6.LJI();
                }
            } else if (c703450Rbo == null || (c1879620yu5LJI = c703450Rbo.LIZIZ) == null) {
                c1879620yu5LJI = c1879630yu6.LJI();
            }
        } else {
            c1879620yu5LJI = c1879630yu6.LJI();
        }
        if (TemplateFollowSupportCropHighLightTime.LIZ() && !pixelRequireMaterial.isEnterCutPage() && !pixelRequireMaterial.isEdit()) {
            Pair<Boolean, NPFollowShootParam> pairLIZ = MediaItemUtilsKt.LIZ(pixelRequireMaterial, c1879630yu6, cKGenericTemplateModel, !GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(cKGenericTemplateModel));
            if (!pixelRequireMaterial.isEdit() && pairLIZ == null && c1879630yu6.LIZIZ() == null) {
                pixelRequireMaterial.getMob().setHighLightoot(true);
                pixelRequireMaterial.getMob().setIfMaterialNoface(false);
            }
        }
        if (!c1879620yu5LJI.LJFF) {
            duration = (int) c1879620yu5LJI.LIZJ;
        } else {
            duration = pixelRequireMaterial.getDuration();
        }
        if (!c1879620yu5LJI.LJFF) {
            abstractC677400Qat = C677390Qas.LIZ;
        } else {
            abstractC677400Qat = C677380Qar.LIZ;
        }
        String strLIZ2 = C421990GZu.LIZ(c1879630yu6.LIZ.LIZ);
        String str = c1879620yu5LJI.LIZ;
        String str2 = null;
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "content:", false, 2, null) ? (strLIZ = c1879620yu5LJI.LIZ) == null : !((uri = c1879630yu6.LIZLLL().LIZJ) != null && (strLIZ = C421990GZu.LIZ(uri)) != null)) {
            strLIZ = "";
        }
        String str3 = c1879630yu6.LIZIZ.LJIILLIIL;
        int i = c1879620yu5LJI.LIZLLL;
        int i2 = c1879620yu5LJI.LJ;
        boolean prepare = pixelRequireMaterial.getPrepare();
        int i3 = c1879630yu6.LJI().LIZIZ.LIZLLL;
        MaterialFeatureBean materialFeatureBeanLIZIZ = c1879630yu6.LIZIZ();
        if (materialFeatureBeanLIZIZ != null && (veFeatureInfoWrapper = materialFeatureBeanLIZIZ.getVeFeatureInfoWrapper()) != null && (featureInfo = veFeatureInfoWrapper.getFeatureInfo()) != null) {
            str2 = featureInfo.assetId;
        }
        return new C756170Tee(strLIZ2, strLIZ, prepare, i, i2, duration, i3, abstractC677400Qat, str3, str2, 264);
    }

    public final void LJIIJJI(final CancellableContinuation<? super C1876970ypo> cancellableContinuation, final CKGenericTemplateModel cKGenericTemplateModel, final Function0<Unit> function0) {
        if (OpenTemplateFollowEffectOptimize.LIZ()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
            final boolean zIsGenericTemplateReady = LJIIIIZZ().isGenericTemplateReady(genericTemplate);
            LJIIIIZZ().LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: X.0ypi
                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onProgress(float f) {
                    super.onProgress(f);
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onFailure(NPError nPError) {
                    String msg;
                    int code;
                    super.onFailure(nPError);
                    CancellableContinuation<C1876970ypo> cancellableContinuation2 = cancellableContinuation;
                    PixelPlasticAlbumChosenImpl.DownloadResult downloadResult = PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_FAIL;
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    if (nPError == null || (msg = nPError.getMsg()) == null) {
                        msg = "fail";
                    }
                    if (nPError != null) {
                        code = nPError.getCode();
                    } else {
                        code = -1;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j = jCurrentTimeMillis;
                    C1876970ypo c1876970ypo = new C1876970ypo(true, 0, downloadResult, listEmptyList, 0, msg, code, jCurrentTimeMillis2 - j, null, Long.valueOf(j), Long.valueOf(System.currentTimeMillis()), this.LJIIIIZZ().LJIIL(cKGenericTemplateModel), CameraPositionConfigMaxFrameSize.DEFAULT);
                    Result.m1866constructorimpl(c1876970ypo);
                    cancellableContinuation2.resumeWith(c1876970ypo);
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onSuccess(NPPreset nPPreset) {
                    PixelPlasticAlbumChosenImpl.DownloadResult downloadResult;
                    super.onSuccess(nPPreset);
                    C1876210yoa.LIZ(genericTemplate, nPPreset);
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService.LIZ.LJIIJJI(cKGenericTemplateModel.getTemplate_id(), nPPreset);
                    function0.invoke();
                    CancellableContinuation<C1876970ypo> cancellableContinuation2 = cancellableContinuation;
                    if (zIsGenericTemplateReady) {
                        downloadResult = PixelPlasticAlbumChosenImpl.DownloadResult.HIT_CACHE;
                    } else {
                        downloadResult = PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS;
                    }
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j = jCurrentTimeMillis;
                    C1876970ypo c1876970ypo = new C1876970ypo(true, 0, downloadResult, listEmptyList, 100, "", 0, jCurrentTimeMillis2 - j, null, Long.valueOf(j), Long.valueOf(System.currentTimeMillis()), this.LJIIIIZZ().LJIIL(cKGenericTemplateModel), CameraPositionConfigMaxFrameSize.DEFAULT);
                    Result.m1866constructorimpl(c1876970ypo);
                    cancellableContinuation2.resumeWith(c1876970ypo);
                }
            });
            return;
        }
        if (LJIIIIZZ().isGenericTemplateReady(new GenericTemplate(cKGenericTemplateModel))) {
            function0.invoke();
            C1876970ypo c1876970ypo = new C1876970ypo(true, 0, DownloadResult.HIT_CACHE, CollectionsKt__CollectionsKt.emptyList(), 100, "", 0, 0L, null, null, null, LJIIIIZZ().LJIIL(cKGenericTemplateModel), 3840);
            Result.m1866constructorimpl(c1876970ypo);
            cancellableContinuation.resumeWith(c1876970ypo);
            return;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        final GenericTemplate genericTemplate2 = new GenericTemplate(cKGenericTemplateModel);
        LJIIIIZZ().LJIIIIZZ(genericTemplate2, ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: X.0yph
            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onProgress(float f) {
                super.onProgress(f);
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onFailure(NPError nPError) {
                String msg;
                int code;
                super.onFailure(nPError);
                CancellableContinuation<C1876970ypo> cancellableContinuation2 = cancellableContinuation;
                PixelPlasticAlbumChosenImpl.DownloadResult downloadResult = PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_FAIL;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (nPError == null || (msg = nPError.getMsg()) == null) {
                    msg = "fail";
                }
                if (nPError != null) {
                    code = nPError.getCode();
                } else {
                    code = -1;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                long j = jCurrentTimeMillis2;
                C1876970ypo c1876970ypo2 = new C1876970ypo(true, 0, downloadResult, listEmptyList, 0, msg, code, jCurrentTimeMillis3 - j, null, Long.valueOf(j), Long.valueOf(System.currentTimeMillis()), this.LJIIIIZZ().LJIIL(cKGenericTemplateModel), CameraPositionConfigMaxFrameSize.DEFAULT);
                Result.m1866constructorimpl(c1876970ypo2);
                cancellableContinuation2.resumeWith(c1876970ypo2);
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onSuccess(NPPreset nPPreset) {
                super.onSuccess(nPPreset);
                C1876210yoa.LIZ(genericTemplate2, nPPreset);
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService.LIZ.LJIIJJI(cKGenericTemplateModel.getTemplate_id(), nPPreset);
                function0.invoke();
                CancellableContinuation<C1876970ypo> cancellableContinuation2 = cancellableContinuation;
                PixelPlasticAlbumChosenImpl.DownloadResult downloadResult = PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                long j = jCurrentTimeMillis2;
                C1876970ypo c1876970ypo2 = new C1876970ypo(true, 0, downloadResult, listEmptyList, 100, "", 0, jCurrentTimeMillis3 - j, null, Long.valueOf(j), Long.valueOf(System.currentTimeMillis()), this.LJIIIIZZ().LJIIL(cKGenericTemplateModel), CameraPositionConfigMaxFrameSize.DEFAULT);
                Result.m1866constructorimpl(c1876970ypo2);
                cancellableContinuation2.resumeWith(c1876970ypo2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1876980ypp LJIIL(CKGenericTemplateModel cKGenericTemplateModel, final List<C756170Tee> list, ArrayList<NPFollowShootParam> arrayList) throws InterruptedException {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C756170Tee) it.next()).LIZJ) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "default";
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new NPMaterial("", ((C756170Tee) it2.next()).LIZIZ));
                    }
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    C545170LJo.LIZ("PixelPlasticAlbumChosenImpl preProcessGenericTemplate ing");
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    long jLIZJ = LJIIIIZZ().LIZJ(new GenericTemplate(cKGenericTemplateModel), arrayList2, arrayList, new NPGenericTemplatePreprocessMaterialCallback() { // from class: X.0ytX
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                        public final void onProgress(float f) {
                            super.onProgress(f);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PixelPlasticAlbumChosenImpl onSuccess preProcessGenericTemplate onProgress ");
                            sb.append(f);
                            C545170LJo.LIZ(StringBuilderCache.release(sb));
                        }

                        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                        public final void onFailure(ArrayList<NPMaterial> arrayList3, NPError nPError) {
                            String msg;
                            super.onFailure(arrayList3, nPError);
                            C545170LJo.LIZ("PixelPlasticAlbumChosenImpl preProcessGenericTemplate onFailure");
                            booleanRef.element = false;
                            Ref.ObjectRef<String> objectRef2 = objectRef;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFailure, error is ");
                            if (nPError != null) {
                                msg = nPError.getMsg();
                            } else {
                                msg = null;
                            }
                            sb.append(msg);
                            objectRef2.element = StringBuilderCache.release(sb);
                            booleanRef2.element = true;
                            countDownLatch.countDown();
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                        public final void onSuccess(boolean z, ArrayList<NPMaterial> arrayList3) {
                            String preprocessFailMsg;
                            super.onSuccess(z, arrayList3);
                            C545170LJo.LIZ("PixelPlasticAlbumChosenImpl onSuccess preProcessGenericTemplate");
                            Ref.BooleanRef booleanRef3 = booleanRef;
                            booleanRef3.element = true;
                            if (arrayList3 != null) {
                                List<C756170Tee> list2 = list;
                                Ref.ObjectRef<String> objectRef2 = objectRef;
                                Iterator<NPMaterial> it3 = arrayList3.iterator();
                                int i = 0;
                                while (it3.hasNext()) {
                                    NPMaterial next = it3.next();
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    NPMaterial nPMaterial = next;
                                    C756170Tee c756170Tee = (C756170Tee) CollectionsKt___CollectionsKt.getOrNull(list2, i);
                                    if (c756170Tee != null && c756170Tee.LIZJ) {
                                        if (nPMaterial.getPreprocessInfo() != null) {
                                            if (nPMaterial.getPreprocessInfo().getPreprocessType() != NPPreprocessInfo.NPPreprocessType.Matting) {
                                                if (FileUtils.LIZ(nPMaterial.getPreprocessInfo().getPreprocessMaterialPath())) {
                                                    String preprocessMaterialPath = nPMaterial.getPreprocessInfo().getPreprocessMaterialPath();
                                                    Intrinsics.checkNotNullExpressionValue(preprocessMaterialPath, "getPreprocessMaterialPath(...)");
                                                    c756170Tee.LIZLLL = preprocessMaterialPath;
                                                } else {
                                                    booleanRef3.element = false;
                                                    objectRef2.element = "preprocessInfo exist, but file do not exist";
                                                }
                                            }
                                        } else {
                                            booleanRef3.element = false;
                                            objectRef2.element = "preprocessInfo is null";
                                        }
                                    }
                                    NPPreprocessInfo preprocessInfo = nPMaterial.getPreprocessInfo();
                                    if (preprocessInfo != null && (preprocessFailMsg = preprocessInfo.getPreprocessFailMsg()) != null && StringExtKt.isNotNullOrEmpty(preprocessFailMsg)) {
                                        booleanRef3.element = false;
                                        ?? preprocessFailMsg2 = nPMaterial.getPreprocessInfo().getPreprocessFailMsg();
                                        Intrinsics.checkNotNullExpressionValue(preprocessFailMsg2, "getPreprocessFailMsg(...)");
                                        objectRef2.element = preprocessFailMsg2;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("PixelPlasticAlbumChosenImpl onSuccess ，but has error info, ");
                                        sb.append(objectRef2.element);
                                        C545170LJo.LIZ(StringBuilderCache.release(sb));
                                    }
                                    i = i2;
                                }
                            }
                            booleanRef2.element = true;
                            countDownLatch.countDown();
                        }
                    });
                    countDownLatch.await(PresetPrepareMaxWaitTimeConfig.getValue(), TimeUnit.MILLISECONDS);
                    if (!booleanRef2.element) {
                        C545170LJo.LIZ("PixelPlasticAlbumChosenImpl invoke cancelPreProcessGenericTemplate start");
                        LJIIIIZZ().LJFF(jLIZJ, new GenericTemplate(cKGenericTemplateModel), true);
                        C545170LJo.LIZ("PixelPlasticAlbumChosenImpl invoke cancelPreProcessGenericTemplate end");
                    }
                    return new C1876980ypp(true, booleanRef.element, System.currentTimeMillis() - jCurrentTimeMillis, (String) objectRef.element);
                }
            }
        }
        C545170LJo.LIZ("PixelPlasticAlbumChosenImpl tryPrepareMaterialForPreset needPrePare=false");
        return new C1876980ypp(false, true, 0L, "");
    }

    public static void LJIIJ(final PixelPlasticModel pixelPlasticModel, final CKGenericTemplateModel cKGenericTemplateModel, final boolean z, final String str, final int i) {
        final boolean z2 = false;
        CreativeMonitorExperiment.LJII("tools_template_album_load_next_performance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$mobAlbumEnterEditorPerformance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String creationId;
                String enterFrom;
                String shootWay;
                int i2;
                String template_id;
                long downloadModelDuration;
                long startAlbumToEdit;
                PixelPlasticContextModel contextModel;
                PixelPlasticPerformanceMob performanceMob;
                PixelPlasticContextModel contextModel2;
                PixelPlasticPerformanceMob performanceMob2;
                PixelPlasticContextModel contextModel3;
                PixelPlasticPerformanceMob performanceMob3;
                PixelPlasticContextModel contextModel4;
                PixelPlasticPerformanceMob performanceMob4;
                PixelPlasticContextModel contextModel5;
                PixelPlasticEnterFrom mvSource;
                String name;
                PixelPlasticContextModel contextModel6;
                PixelPlasticContextModel contextModel7;
                PixelPlasticContextModel contextModel8;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                PixelPlasticModel pixelPlasticModel2 = pixelPlasticModel;
                String str2 = "";
                if (pixelPlasticModel2 == null || (contextModel8 = pixelPlasticModel2.getContextModel()) == null || (creationId = contextModel8.getCreationId()) == null) {
                    creationId = "";
                }
                creativeMobEvent.appendParam("creation_id", creationId);
                PixelPlasticModel pixelPlasticModel3 = pixelPlasticModel;
                if (pixelPlasticModel3 == null || (contextModel7 = pixelPlasticModel3.getContextModel()) == null || (enterFrom = contextModel7.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                creativeMobEvent.appendParam("enter_from", enterFrom);
                PixelPlasticModel pixelPlasticModel4 = pixelPlasticModel;
                if (pixelPlasticModel4 == null || (contextModel6 = pixelPlasticModel4.getContextModel()) == null || (shootWay = contextModel6.getShootWay()) == null) {
                    shootWay = "";
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                PixelPlasticModel pixelPlasticModel5 = pixelPlasticModel;
                if (pixelPlasticModel5 != null && (contextModel5 = pixelPlasticModel5.getContextModel()) != null && (mvSource = contextModel5.getMvSource()) != null && (name = mvSource.getName()) != null) {
                    str2 = name;
                }
                creativeMobEvent.appendParam("mv_source", str2);
                PixelPlasticModel pixelPlasticModel6 = pixelPlasticModel;
                if (pixelPlasticModel6 != null && (contextModel4 = pixelPlasticModel6.getContextModel()) != null && (performanceMob4 = contextModel4.getPerformanceMob()) != null && performanceMob4.isNoteTemplate()) {
                    i2 = 5;
                } else {
                    i2 = 14;
                }
                creativeMobEvent.appendParam("mv_type", i2);
                CKGenericTemplateModel cKGenericTemplateModel2 = cKGenericTemplateModel;
                if (cKGenericTemplateModel2 == null || (template_id = cKGenericTemplateModel2.getTemplate_id()) == null) {
                    template_id = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                creativeMobEvent.appendParam("mv_id", template_id);
                creativeMobEvent.appendParam("event_status", !z ? 1 : 0);
                creativeMobEvent.appendParam("success", z2 ? 1 : 0);
                creativeMobEvent.appendParam("is_cache", z2 ? 1 : 0);
                PixelPlasticModel pixelPlasticModel7 = pixelPlasticModel;
                long fetchModelInfo = -1;
                if (pixelPlasticModel7 != null && (contextModel3 = pixelPlasticModel7.getContextModel()) != null && (performanceMob3 = contextModel3.getPerformanceMob()) != null) {
                    downloadModelDuration = performanceMob3.getDownloadModelDuration();
                } else {
                    downloadModelDuration = -1;
                }
                creativeMobEvent.appendParam("download_duration", downloadModelDuration);
                PixelPlasticModel pixelPlasticModel8 = pixelPlasticModel;
                if (pixelPlasticModel8 != null && (contextModel2 = pixelPlasticModel8.getContextModel()) != null && (performanceMob2 = contextModel2.getPerformanceMob()) != null) {
                    fetchModelInfo = performanceMob2.getFetchModelInfo();
                }
                creativeMobEvent.appendParam("fetch_model_duration", fetchModelInfo);
                long jCurrentTimeMillis = System.currentTimeMillis();
                PixelPlasticModel pixelPlasticModel9 = pixelPlasticModel;
                if (pixelPlasticModel9 != null && (contextModel = pixelPlasticModel9.getContextModel()) != null && (performanceMob = contextModel.getPerformanceMob()) != null) {
                    startAlbumToEdit = performanceMob.getStartAlbumToEdit();
                } else {
                    startAlbumToEdit = 0;
                }
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis - startAlbumToEdit);
                creativeMobEvent.appendParam("error_msg", str);
                creativeMobEvent.appendParam("error_code", i);
                return Unit.INSTANCE;
            }
        });
    }
}
