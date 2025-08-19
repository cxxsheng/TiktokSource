package com.ss.android.ugc.aweme.social.infini;

import X.C0GU1;
import X.C0L8G;
import X.C0L9O;
import X.C0LBY;
import X.C0LCE;
import X.C1FEZ;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C432070GqA;
import X.C530450KkS;
import X.C701690RXo;
import Y.AActionS575S0100000_9;
import Y.AConsumerS97S0100000_9;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.ThemeConfig;
import com.ss.android.ugc.aweme.services.composer.edit.MusicCompat;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.social.DefaultComposerFlavorService;
import com.ss.android.ugc.aweme.social.IComposerFlavorService;
import com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser;
import com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$parseMusic$1;
import com.ss.android.ugc.aweme.social.log.ComposerLogUtils;
import com.ss.android.ugc.aweme.social.util.ComposerGeneralPostPerfKt;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import com.ss.ugc.aweme.sticker.StickersConfig;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class InfiniEditComposerSourceParser implements C0LBY {
    public final Context LIZ;
    public final Creation LIZIZ;
    public final boolean LIZJ;
    public final Workspace LIZLLL;
    public final Pair<Integer, Integer> LJ;
    public final CompositeDisposable LJFF;
    public EditorComposer LJI;

    public final void LJ() {
        AFLambdaS309S0000000_12 aFLambdaS309S0000000_12 = AFLambdaS309S0000000_12.get$arr$(453);
        if (!StoryOptimizeSwitch.LJFF()) {
            aFLambdaS309S0000000_12.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniEditComposerSourceParser$initEngine$1(aFLambdaS309S0000000_12, null), 3, null);
        }
    }

    public static void LIZLLL(EditorComposer editorComposer) {
        MusicCompat musicCompatLIZ;
        if (editorComposer.getMusic() != null && !(editorComposer.getMusic() instanceof MusicCompat)) {
            Music music = editorComposer.getMusic();
            if (music != null) {
                musicCompatLIZ = C0L8G.LIZ(music);
            } else {
                musicCompatLIZ = null;
            }
            editorComposer.setMusic(musicCompatLIZ);
        }
    }

    @Override // X.C0LBY
    public final Object LIZIZ(ContinuationImpl continuationImpl) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS893S0100000_9(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniEditComposerSourceParser$doParse$2$1(this, cancellableContinuationImpl, null), 3, null), 608));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    @Override // X.C0LBY
    public final Object LIZ(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS893S0100000_9(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniEditComposerSourceParser$onlyParseResources$2$1(this, cancellableContinuationImpl, null), 3, null), 613));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r12.LIZIZ
            com.ss.ugc.aweme.creation.DataConfig r0 = r0.getDataConfig()
            r10 = 0
            if (r0 == 0) goto L6c
            com.ss.ugc.aweme.creation.NoteConfig r3 = r0.getNoteConfig()
            if (r3 == 0) goto L6d
            com.ss.ugc.aweme.creation.PicTemplateType r1 = r3.getTemplateType()
        L13:
            com.ss.ugc.aweme.creation.PicTemplateType r0 = com.ss.ugc.aweme.creation.PicTemplateType.PicTemplateTypeTypePicPixel
            if (r1 != r0) goto L6f
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJJLZIJ()
            com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService r0 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService.LIZ
            r0.LJJIJL()
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest r6 = new com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest
            com.google.gson.Gson r5 = X.C2317371Fga.LIZIZ
            com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId r4 = new com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId
            java.lang.String r2 = r3.getTemplateId()
            r0 = 5
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.<init>(r2, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r4)
            java.lang.String r7 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r5, r0)
            java.lang.String r2 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0U4m r0 = r0.LJLJJL()
            java.lang.String r8 = r0.LJIILL()
            com.google.gson.Gson r1 = X.C2317371Fga.LIZIZ
            java.lang.String r0 = com.bytedance.ies.nle.editor_jni.NLETemplateJNI.NLETemplateModel_getSupportFeatureList()
            java.lang.String r9 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)
            r11 = 56
            r6.<init>(r7, r8, r9, r10, r11)
            com.bytedance.ies.ckresource_combined_impl.CKResource r1 = com.bytedance.ies.ckresource_combined_impl.CKResource.LJIIIIZZ
            X.0GeU r0 = new X.0GeU
            r0.<init>()
            r1.fetchGenericTemplateByIds(r6, r10, r0)
            return
        L6c:
            r3 = r10
        L6d:
            r1 = r10
            goto L13
        L6f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result.m1866constructorimpl(r0)
            r13.resumeWith(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser.LJII(kotlin.coroutines.Continuation):void");
    }

    public final void LJFF(Continuation<? super Unit> continuation) {
        List<TextStickerConfig> textSticker;
        C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareFontsSource: start");
        EditorComposer editorComposer = this.LJI;
        if (editorComposer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            editorComposer = null;
        }
        Intrinsics.checkNotNullParameter(editorComposer, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = editorComposer.getInstances().iterator();
        while (it.hasNext()) {
            StickersConfig stickerConfig = ((EditorInstance) it.next()).getStickerConfig();
            if (stickerConfig != null && (textSticker = stickerConfig.getTextSticker()) != null) {
                Iterator<T> it2 = textSticker.iterator();
                while (it2.hasNext()) {
                    String fontName = ((TextStickerConfig) it2.next()).getFontName();
                    if (fontName != null && !arrayList.contains(fontName)) {
                        arrayList.add(fontName);
                    }
                }
            }
        }
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> cal fonts sources");
        if (arrayList.isEmpty()) {
            C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareFontsSource: resume without fontsList");
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation.resumeWith(unit);
            return;
        }
        this.LJFF.add(SourceUtils.LIZIZ(this.LIZ, arrayList).subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(392), 61), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(393), 61), new AActionS575S0100000_9(continuation, 3)));
    }

    public final void LJI(Continuation<? super Unit> continuation) {
        MusicCompat musicCompat;
        IComposerFlavorService iComposerFlavorServiceLIZIZ;
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        C1G59.LIZJ(composerScheme, "EditComposerCompat -> prepareMusicSource: start");
        EditorComposer editorComposer = this.LJI;
        if (editorComposer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            editorComposer = null;
        }
        Music music = editorComposer.getMusic();
        if (music instanceof MusicCompat) {
            musicCompat = (MusicCompat) music;
        } else {
            musicCompat = null;
        }
        if (musicCompat == null) {
            C1G59.LIZJ(composerScheme, "EditComposerCompat -> prepareMusicSource: resume without music");
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation.resumeWith(unit);
            return;
        }
        musicCompat.setStrategy();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IComposerFlavorService.class, false);
        if (serviceFromMap != null) {
            iComposerFlavorServiceLIZIZ = (IComposerFlavorService) serviceFromMap;
        } else {
            iComposerFlavorServiceLIZIZ = DefaultComposerFlavorService.LIZIZ();
        }
        BizData bizData = this.LIZIZ.getBizData();
        if (bizData != null) {
            bizData.getShootWay();
        }
        iComposerFlavorServiceLIZIZ.LIZ();
        C701690RXo.LJ().LJI(null, false);
        Boolean boolIsEnable = musicCompat.isEnable();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(boolIsEnable, bool) && !Intrinsics.areEqual(musicCompat.getNeedLoad(), bool) && !Intrinsics.areEqual(musicCompat.getPostDownload(), Boolean.TRUE)) {
            if (!C432070GqA.LIZ()) {
                Observable observableCreate = Observable.create(new EditComposerMusicParser$parseMusic$1(new EditComposerMusicParser(this.LIZ, musicCompat, this.LJFF)));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                this.LJFF.add(observableCreate.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, (InfiniEditComposerSourceParser) continuation, (Continuation<? super Unit>) NitaOptAB.OPEN_ALL), 61), new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, (InfiniEditComposerSourceParser) continuation, (Continuation<? super Unit>) 128), 61)));
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new InfiniEditComposerSourceParser$prepareMusicSource$1(this, musicCompat, continuation, null), 3, null);
            return;
        }
        C1G59.LIZJ(composerScheme, "EditComposerCompat -> prepareMusicSource: resume without music");
        Unit unit2 = Unit.INSTANCE;
        Result.m1866constructorimpl(unit2);
        continuation.resumeWith(unit2);
    }

    public final void LJIIIZ(final Continuation<? super Unit> continuation) {
        BizDataSchemaCompat bizDataSchemaCompat;
        final ThemeConfig themeConfig;
        String themeId;
        BizData bizData = this.LIZIZ.getBizData();
        if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (themeConfig = bizDataSchemaCompat.getThemeConfig()) != null && (themeId = themeConfig.getThemeId()) != null && themeId.length() != 0) {
            String applyTemplateId = themeConfig.getApplyTemplateId();
            if (applyTemplateId != null && applyTemplateId.length() != 0) {
                C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareTemplateSource: start");
                ArrayList arrayList = new ArrayList();
                List<String> templateIds = themeConfig.getTemplateIds();
                Intrinsics.checkNotNull(templateIds);
                arrayList.addAll(templateIds);
                String applyTemplateId2 = themeConfig.getApplyTemplateId();
                Intrinsics.checkNotNull(applyTemplateId2);
                arrayList.add(applyTemplateId2);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).pixelPlasticService().fetchPixelPlasticModelWithCache(arrayList, false, null, new IEffectPlatformBaseListener<Object>() { // from class: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareTemplateSource$1
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(Object response) {
                        Integer numValueOf;
                        EditorComposerCompat editorComposerCompat;
                        CKGenericTemplateModel cKGenericTemplateModel;
                        String shootWay;
                        String creationId;
                        String cacheKey;
                        Object next;
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (!(response instanceof CKGenericTemplateList)) {
                            Continuation<Unit> continuation2 = continuation;
                            Unit unit = Unit.INSTANCE;
                            Result.m1866constructorimpl(unit);
                            continuation2.resumeWith(unit);
                            return;
                        }
                        String themeId2 = themeConfig.getThemeId();
                        CKGenericTemplateList cKGenericTemplateList = (CKGenericTemplateList) response;
                        List<CKGenericTemplateModel> template_list = cKGenericTemplateList.getTemplate_list();
                        EditorComposer editorComposer = null;
                        if (template_list != null) {
                            numValueOf = Integer.valueOf(template_list.size());
                        } else {
                            numValueOf = null;
                        }
                        ComposerGeneralPostPerfKt.LIZIZ(true, themeId2, numValueOf, System.currentTimeMillis() - jCurrentTimeMillis, null, null);
                        EditorComposer editorComposer2 = this.LIZ.LJI;
                        if (editorComposer2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("composer");
                            editorComposer2 = null;
                        }
                        if (!(editorComposer2 instanceof EditorComposerCompat) || (editorComposerCompat = (EditorComposerCompat) editorComposer2) == null) {
                            Gson gson = C2317371Fga.LIZIZ;
                            EditorComposer editorComposer3 = this.LIZ.LJI;
                            if (editorComposer3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("composer");
                                editorComposer3 = null;
                            }
                            Object objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, editorComposer3), (Class<Object>) EditorComposerCompat.class);
                            InfiniEditComposerSourceParser infiniEditComposerSourceParser = this.LIZ;
                            editorComposerCompat = (EditorComposerCompat) objFromJson;
                            Intrinsics.checkNotNull(editorComposerCompat);
                            infiniEditComposerSourceParser.getClass();
                            InfiniEditComposerSourceParser.LIZLLL(editorComposerCompat);
                        }
                        List<CKGenericTemplateModel> template_list2 = cKGenericTemplateList.getTemplate_list();
                        if (template_list2 != null) {
                            ThemeConfig themeConfig2 = themeConfig;
                            Iterator<T> it = template_list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((CKGenericTemplateModel) next).getTemplate_id(), themeConfig2.getApplyTemplateId())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            cKGenericTemplateModel = (CKGenericTemplateModel) next;
                        } else {
                            cKGenericTemplateModel = null;
                        }
                        String json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, cKGenericTemplateModel);
                        String applyTemplateId3 = themeConfig.getApplyTemplateId();
                        if (applyTemplateId3 == null) {
                            applyTemplateId3 = "";
                        }
                        BizData bizData2 = this.LIZ.LIZIZ.getBizData();
                        if (bizData2 == null || (shootWay = bizData2.getShootWay()) == null) {
                            shootWay = "default_theme_template";
                        }
                        BizData bizData3 = this.LIZ.LIZIZ.getBizData();
                        if (bizData3 != null) {
                            creationId = bizData3.getCreationId();
                        } else {
                            creationId = null;
                        }
                        PixelPlasticEnterFrom.GeneralPost generalPost = PixelPlasticEnterFrom.GeneralPost.INSTANCE;
                        String name = generalPost.getName();
                        String name2 = generalPost.getName();
                        PixelPlasticPerformanceMob pixelPlasticPerformanceMob = new PixelPlasticPerformanceMob(System.currentTimeMillis(), 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L);
                        PixelPlasticExtra pixelPlasticExtra = new PixelPlasticExtra("", null, null);
                        AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob = new AlbumAutoFilmPerformanceMob(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, CollectionsKt__CollectionsKt.emptyList(), 0, -1, -1000, -1, 0, null, 0, 0, 0, 0, 0, -1L);
                        albumAutoFilmPerformanceMob.setTimestampDownloadFirstStart(System.currentTimeMillis());
                        editorComposerCompat.setPixelPlasticModel(new PixelPlasticModel(json, new PixelPlasticContextModel(shootWay, creationId, name, generalPost, name2, null, pixelPlasticPerformanceMob, pixelPlasticExtra, null, albumAutoFilmPerformanceMob, null, null, null, 0, null), applyTemplateId3, null, null, null, null));
                        this.LIZ.LIZIZ.setInfiniEditor(editorComposerCompat);
                        InfiniEditComposerSourceParser infiniEditComposerSourceParser2 = this.LIZ;
                        Intrinsics.checkNotNull(editorComposerCompat);
                        infiniEditComposerSourceParser2.LJI = editorComposerCompat;
                        themeConfig.setTemplateModeList(GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, response));
                        ThemeConfig themeConfig3 = themeConfig;
                        EditorComposer editorComposer4 = this.LIZ.LJI;
                        if (editorComposer4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("composer");
                        } else {
                            editorComposer = editorComposer4;
                        }
                        List<EditorInstance> instances = editorComposer.getInstances();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(instances, 10));
                        Iterator<T> it2 = instances.iterator();
                        while (it2.hasNext()) {
                            EditorResource resource = ((EditorInstance) it2.next()).getResource();
                            if (resource == null || (cacheKey = resource.getCacheKey()) == null) {
                                cacheKey = "";
                            }
                            arrayList2.add(cacheKey);
                        }
                        themeConfig3.setMaterialIds(arrayList2);
                        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
                        C1G59.LIZJ(composerScheme, "EditComposerCompat -> prepareTemplateSource: fetchGenericTemplateByIds onSuccess");
                        if (cKGenericTemplateModel != null) {
                            final long j = jCurrentTimeMillis;
                            final ThemeConfig themeConfig4 = themeConfig;
                            final Continuation<Unit> continuation3 = continuation;
                            C1G59.LIZJ(composerScheme, "EditComposerCompat -> prepareTemplateSource: preDownloadGenericTemplate start");
                            final long jCurrentTimeMillis2 = System.currentTimeMillis();
                            final EditorComposerCompat editorComposerCompat2 = editorComposerCompat;
                            C2268221DjV.LIZ().LJJJJLI().LJJJI(new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareTemplateSource$1$onSuccess$3$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                                    Integer num2 = num;
                                    String str2 = str;
                                    ToolsLogBusiness.ComposerScheme composerScheme2 = ToolsLogBusiness.ComposerScheme.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("EditComposerCompat -> prepareTemplateSource: preDownloadGenericTemplate onFail:");
                                    sb.append(num2);
                                    sb.append(", cost:");
                                    sb.append(System.currentTimeMillis() - j);
                                    C1G59.LJI(composerScheme2, StringBuilderCache.release(sb));
                                    String themeId3 = themeConfig4.getThemeId();
                                    String applyTemplateId4 = themeConfig4.getApplyTemplateId();
                                    if (applyTemplateId4 == null) {
                                        applyTemplateId4 = "";
                                    }
                                    ComposerGeneralPostPerfKt.LIZ(themeId3, applyTemplateId4, System.currentTimeMillis() - jCurrentTimeMillis2, false, num2, str2);
                                    Continuation<Unit> continuation4 = continuation3;
                                    Unit unit2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(unit2);
                                    continuation4.resumeWith(unit2);
                                    return Unit.INSTANCE;
                                }
                            }, cKGenericTemplateModel, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareTemplateSource$1$onSuccess$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    PixelPlasticModel pixelPlasticModel;
                                    PixelPlasticContextModel contextModel;
                                    AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob2;
                                    EditorComposerCompat editorComposerCompat3 = editorComposerCompat2;
                                    if (editorComposerCompat3 != null && (pixelPlasticModel = editorComposerCompat3.getPixelPlasticModel()) != null && (contextModel = pixelPlasticModel.getContextModel()) != null && (albumAutoFilmPerformanceMob2 = contextModel.getAlbumAutoFilmPerformanceMob()) != null) {
                                        albumAutoFilmPerformanceMob2.setTimestampDownloadFirstEnd(System.currentTimeMillis());
                                    }
                                    ToolsLogBusiness.ComposerScheme composerScheme2 = ToolsLogBusiness.ComposerScheme.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("EditComposerCompat -> prepareTemplateSource: preDownloadGenericTemplate onSuccess, cost:");
                                    sb.append(System.currentTimeMillis() - j);
                                    C1G59.LIZJ(composerScheme2, StringBuilderCache.release(sb));
                                    String themeId3 = themeConfig4.getThemeId();
                                    String applyTemplateId4 = themeConfig4.getApplyTemplateId();
                                    if (applyTemplateId4 == null) {
                                        applyTemplateId4 = "";
                                    }
                                    ComposerGeneralPostPerfKt.LIZ(themeId3, applyTemplateId4, System.currentTimeMillis() - jCurrentTimeMillis2, true, null, null);
                                    Continuation<Unit> continuation4 = continuation3;
                                    Unit unit2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(unit2);
                                    continuation4.resumeWith(unit2);
                                    return Unit.INSTANCE;
                                }
                            });
                            return;
                        }
                        Continuation<Unit> continuation4 = continuation;
                        Unit unit2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit2);
                        continuation4.resumeWith(unit2);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(Object obj, ExceptionResult exception) {
                        String rawSchema;
                        String creationId;
                        BizDataSchemaCompat bizDataSchemaCompat2;
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EditComposerCompat -> prepareTemplateSource: fetchGenericTemplateByIds failed:");
                        sb.append(exception.LIZ);
                        C1G59.LJI(composerScheme, StringBuilderCache.release(sb));
                        String str = exception.LIZIZ;
                        BizData bizData2 = this.LIZ.LIZIZ.getBizData();
                        String shootWay = null;
                        if ((bizData2 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat2 = (BizDataSchemaCompat) bizData2) != null) {
                            rawSchema = bizDataSchemaCompat2.getRawSchema();
                        } else {
                            rawSchema = null;
                        }
                        ComposerLogUtils.LogText logText = new ComposerLogUtils.LogText(false, str, rawSchema);
                        ComposerLogUtils.ComposerStage composerStage = ComposerLogUtils.ComposerStage.EDITOR_RESOURCE_THEME_TEMPLATE;
                        BizData bizData3 = this.LIZ.LIZIZ.getBizData();
                        if (bizData3 != null) {
                            creationId = bizData3.getCreationId();
                        } else {
                            creationId = null;
                        }
                        BizData bizData4 = this.LIZ.LIZIZ.getBizData();
                        if (bizData4 != null) {
                            shootWay = bizData4.getShootWay();
                        }
                        C0LCE.LIZ(logText, composerStage, creationId, shootWay);
                        ComposerGeneralPostPerfKt.LIZIZ(false, themeConfig.getThemeId(), null, System.currentTimeMillis() - jCurrentTimeMillis, Integer.valueOf(exception.LIZ), exception.LIZIZ);
                        Continuation<Unit> continuation2 = continuation;
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        continuation2.resumeWith(unit);
                    }
                });
                return;
            }
            C1G59.LJI(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareTemplateSource: resume with applyTemplateId null");
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation.resumeWith(unit);
            return;
        }
        C1G59.LJI(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareTemplateSource: resume with themeId null");
        Unit unit2 = Unit.INSTANCE;
        Result.m1866constructorimpl(unit2);
        continuation.resumeWith(unit2);
    }

    public final Deferred LIZJ(Function1 function1, CoroutineScope coroutineScope) {
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniEditComposerSourceParser$genAsync$1(function1, null), 3, null);
    }

    public final void LJIIIIZZ(StickersConfig stickersConfig, CancellableContinuation<? super Unit> cancellableContinuation) {
        C0GU1 c0gu1LIZIZ;
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        C1G59.LIZJ(composerScheme, "EditComposerCompat -> prepareStickerSource: start");
        if (stickersConfig == null) {
            C1G59.LIZJ(composerScheme, "EditComposerCompat -> prepareStickerSource: without sticker");
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuation.resumeWith(unit);
            return;
        }
        if (StoryOptimizeSwitch.LJII()) {
            c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
        } else {
            c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(this.LIZ, true, null);
        }
        cancellableContinuation.invokeOnCancellation(new ALambdaS893S0100000_9(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new InfiniEditComposerSourceParser$prepareStickersSource$1(stickersConfig, cancellableContinuation, c0gu1LIZIZ, null), 3, null), 614));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerSourceParser(Context context, Creation creation, boolean z) {
        LifecycleOwner lifecycleOwnerCompatV1;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.LIZ = context;
        this.LIZIZ = creation;
        this.LIZJ = z;
        this.LIZLLL = C1FEZ.LIZ();
        this.LJ = C0L9O.LIZ(context);
        this.LJFF = new CompositeDisposable();
        if ((context instanceof LifecycleOwner) && (lifecycleOwnerCompatV1 = C2268221DjV.LIZ().LJJLJLI().getLifecycleOwnerCompatV1((LifecycleOwner) context)) != null && (lifecycle = lifecycleOwnerCompatV1.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Gq9
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LJFF.dispose();
                }
            });
        }
    }
}
