package com.ss.android.ugc.aweme.generalpost;

import O.O;
import X.AbstractC677400Qat;
import X.C0KK7;
import X.C0LCH;
import X.C0LCI;
import X.C0LCK;
import X.C1898770zOy;
import X.C1FNK;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C432240GqR;
import X.C432250GqS;
import X.C505250Jku;
import X.C677380Qar;
import X.C677390Qas;
import X.C692300Qyv;
import X.C756170Tee;
import X.C756220Tej;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.property.GeneralPostDownloadConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.ThemeConfig;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.download.DownloadCustomConfig;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.services.external.generalpost.GeneralPostLoadingFail;
import com.ss.android.ugc.aweme.services.external.generalpost.GeneralPostUIState;
import com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService;
import com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryShowEntrance;
import com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.GeneralPostThemeData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.InfiniComposerConfigParser;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class GeneralPostServiceImpl implements IGeneralPostService {
    public InterfaceC679930Qey LIZIZ;
    public boolean LIZJ;
    public final DownloadCustomConfig LJ;
    public Function1<? super Boolean, Unit> LJFF;
    public final C432250GqS LJI;
    public final C432240GqR LJII;
    public final ConcurrentHashMap<String, Unit> LJIIIIZZ;
    public final C505250Jku LIZ = C505250Jku.LIZ;
    public final DistinctMutableLiveState LIZLLL = new DistinctMutableLiveState(GeneralPostUIState.LOADING.INSTANCE);

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void cancelToEdit() {
        this.LIZJ = true;
    }

    public static abstract class ParseSchemaException extends IllegalArgumentException {
        public final String msg;
        public final String themeId;

        public final String getMsg() {
            return this.msg;
        }

        public final String getThemeId() {
            return this.themeId;
        }

        public static final class ComposerData extends ParseSchemaException {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ComposerData(String themeId) {
                super(GeneralPostLoadingFail.ComposerDataError.getReason(), themeId, null);
                Intrinsics.checkNotNullParameter(themeId, "themeId");
            }
        }

        public static final class Network extends ParseSchemaException {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Network(String themeId) {
                super(GeneralPostLoadingFail.NetworkError.getReason(), themeId, null);
                Intrinsics.checkNotNullParameter(themeId, "themeId");
            }
        }

        public static final class SchemaFormat extends ParseSchemaException {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SchemaFormat(String themeId) {
                super(GeneralPostLoadingFail.SchemaFormatError.getReason(), themeId, null);
                Intrinsics.checkNotNullParameter(themeId, "themeId");
            }
        }

        public ParseSchemaException(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            super(str);
            this.msg = str;
            this.themeId = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final DownloadCustomConfig getDownloadConfig() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final C692300Qyv<GeneralPostUIState> getLoadUIState() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void dismissProgressLoading() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS843S0100000_12(this, 93));
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void deleteCacheExplicitly() {
        Object objCreateFailure;
        try {
            FileUtils.LJIIZILJ(C1898770zOy.LIZ(C1FNK.LJ.LIZ, false));
            C0LCI.LIZIZ("deleteCacheManually success");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.generalpost.GeneralPostServiceImpl", "deleteCacheExplicitly", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C0LCI.LIZ(O.C("deleteCacheManually failed, error=", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    public GeneralPostServiceImpl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FNK.LJ.LIZ);
        sb.append(File.separator);
        this.LJ = new DownloadCustomConfig(StringBuilderCache.release(sb), ((C0LCH) GeneralPostDownloadConfig.LIZIZ.getValue()).LIZ() * 24 * 60 * 60);
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        this.LJI = new C432250GqS(key);
        this.LJII = new C432240GqR(key, this);
        this.LJIIIIZZ = new ConcurrentHashMap<>();
    }

    public final C0KK7 LIZLLL(String str) {
        this.LIZ.getClass();
        return C505250Jku.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void preloadComposedVideo(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(schema, this, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$reportCardShow$1", f = "GeneralPostServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$reportCardShow$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ PastMemoryShowEntrance $entranceType;
        public final /* synthetic */ PastMemoryType $pastMemoryType;
        public final /* synthetic */ String $themeId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2431241(PastMemoryType pastMemoryType, PastMemoryShowEntrance pastMemoryShowEntrance, String str, Continuation<? super C2431241> continuation) {
            super(2, continuation);
            this.$pastMemoryType = pastMemoryType;
            this.$entranceType = pastMemoryShowEntrance;
            this.$themeId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2431241(this.$pastMemoryType, this.$entranceType, this.$themeId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objCreateFailure;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PastMemoryType pastMemoryType = this.$pastMemoryType;
                PastMemoryShowEntrance pastMemoryShowEntrance = this.$entranceType;
                String str = this.$themeId;
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportCardShow success, pastMemoryType=");
                    sb.append(pastMemoryType);
                    sb.append(", entranceType=");
                    sb.append(pastMemoryShowEntrance);
                    sb.append(", themeId=");
                    sb.append(str);
                    C0LCI.LIZIZ(StringBuilderCache.release(sb));
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().pastMemoryShowRecord(pastMemoryType.getType(), pastMemoryShowEntrance.getType(), 0L, str);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.generalpost.GeneralPostServiceImpl$reportCardShow$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    C0LCI.LIZIZ("reportCardShow failed");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final Map<String, String> getLoadingMobParams(String themeId) {
        String creationId;
        String shootWay;
        BizData bizData;
        String storyCategory;
        BizData bizData2;
        BizDataSchemaCompat bizDataSchemaCompat;
        ThemeConfig themeConfig;
        GeneralPostMobData mobData;
        BizDataSchemaCompat bizDataSchemaCompat2;
        ThemeConfig themeConfig2;
        GeneralPostMobData mobData2;
        BizData bizData3;
        BizData bizData4;
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        this.LIZ.getClass();
        C0KK7 c0kk7LIZ = C505250Jku.LIZ(themeId);
        String themeTitle = null;
        if (c0kk7LIZ == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Creation creation = c0kk7LIZ.LIZJ;
        if (creation != null && (bizData4 = creation.getBizData()) != null) {
            creationId = bizData4.getCreationId();
        } else {
            creationId = null;
        }
        linkedHashMap.put("creation_id", creationId);
        Creation creation2 = c0kk7LIZ.LIZJ;
        if (creation2 != null && (bizData3 = creation2.getBizData()) != null) {
            shootWay = bizData3.getShootWay();
        } else {
            shootWay = null;
        }
        linkedHashMap.put("shoot_way", shootWay);
        Creation creation3 = c0kk7LIZ.LIZJ;
        if (creation3 != null) {
            bizData = creation3.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat2 = (BizDataSchemaCompat) bizData) != null && (themeConfig2 = bizDataSchemaCompat2.getThemeConfig()) != null && (mobData2 = themeConfig2.getMobData()) != null) {
            storyCategory = mobData2.getStoryCategory();
        } else {
            storyCategory = null;
        }
        linkedHashMap.put("story_category", storyCategory);
        Creation creation4 = c0kk7LIZ.LIZJ;
        if (creation4 != null) {
            bizData2 = creation4.getBizData();
        } else {
            bizData2 = null;
        }
        if ((bizData2 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData2) != null && (themeConfig = bizDataSchemaCompat.getThemeConfig()) != null && (mobData = themeConfig.getMobData()) != null) {
            themeTitle = mobData.getThemeTitle();
        }
        linkedHashMap.put(MiPushMessage.KEY_TITLE, themeTitle);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final Map<String, String> getMobParams(String schema) {
        Object obj;
        Object obj2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(schema, "schema");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj3 = null;
        if (StringsKt__StringsJVMKt.startsWith$default(schema, "aweme://aweme_theme_story", false, 2, null)) {
            try {
                Uri uri = Uri.parse(schema);
                String queryParameter = uri.getQueryParameter("theme_title");
                String queryParameter2 = uri.getQueryParameter("story_category");
                if (queryParameter != null && queryParameter2 != null) {
                    linkedHashMap.put("story_category", queryParameter2);
                    linkedHashMap.put(MiPushMessage.KEY_TITLE, queryParameter);
                }
                Result.m1866constructorimpl(linkedHashMap);
                obj = linkedHashMap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.generalpost.GeneralPostServiceImpl", "gmp", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj3 = obj;
            }
            return (Map) obj3;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(Uri.parse(schema).getQueryParameter("config")).optJSONObject("biz_data");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            BizDataCompat bizDataCompat = (BizDataCompat) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, BizDataCompat.class);
            if (bizDataCompat == null) {
                bizDataCompat = new BizDataCompat();
            }
            String str = bizDataCompat.getCoreTrackParams().get(MiPushMessage.KEY_TITLE);
            String str2 = bizDataCompat.getCoreTrackParams().get("story_category");
            if (str != null && str2 != null) {
                linkedHashMap.put("story_category", str2);
                linkedHashMap.put(MiPushMessage.KEY_TITLE, str);
            }
            Result.m1866constructorimpl(linkedHashMap);
            obj2 = linkedHashMap;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.generalpost.GeneralPostServiceImpl", "gmp", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            obj2 = objCreateFailure2;
        }
        if (!Result.m1872isFailureimpl(obj2)) {
            obj3 = obj2;
        }
        return (Map) obj3;
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final Long getReadyResourceSize(String themeId) {
        Object objCreateFailure;
        EditorComposer infiniEditor;
        List<EditorInstance> instances;
        String localPath;
        String cacheKey;
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        this.LIZ.getClass();
        C0KK7 c0kk7LIZ = C505250Jku.LIZ(themeId);
        Object obj = null;
        if (c0kk7LIZ == null) {
            return null;
        }
        try {
            Creation creation = c0kk7LIZ.LIZJ;
            long length = 0;
            if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (instances = infiniEditor.getInstances()) != null) {
                Iterator<T> it = instances.iterator();
                while (it.hasNext()) {
                    EditorResource resource = ((EditorInstance) it.next()).getResource();
                    if (resource != null && (cacheKey = resource.getCacheKey()) != null) {
                        localPath = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).downloadVideoService().getLocalPath(cacheKey);
                    } else {
                        localPath = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(localPath)) {
                        Intrinsics.checkNotNull(localPath);
                        length += C1898770zOy.LIZ(localPath, false).length();
                    }
                }
            }
            objCreateFailure = Long.valueOf(length / 1024);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.generalpost.GeneralPostCache$ParseCache", "getReadyResourceSize", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Long) obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$preloadComposedVideo$1", f = "GeneralPostServiceImpl.kt", i = {0}, l = {596}, m = "invokeSuspend", n = {"uniqueKey"}, s = {"L$1"})
    /* renamed from: com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$preloadComposedVideo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $schema;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ GeneralPostServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, GeneralPostServiceImpl generalPostServiceImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$schema = str;
            this.this$0 = generalPostServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$schema, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:71:0x014e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void LIZ(String str, String str2) {
        this.LIZLLL.LJFF(new GeneralPostUIState.FAIL_AND_RETRY(str));
        InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
        if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
            CreativeStyleToastFactory.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), "加载失败，请重试");
        }
        dismissProgressLoading();
        this.LIZ.getClass();
        C505250Jku.LIZJ(str2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void cancelPreLoad(String themeId, String schema) {
        Boolean boolValueOf;
        String queryParameter;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String cacheKey;
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelLoad ");
        this.LIZ.getClass();
        C0KK7 c0kk7LIZ = C505250Jku.LIZ(themeId);
        if (c0kk7LIZ != null) {
            boolValueOf = Boolean.valueOf(c0kk7LIZ.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" themeId=");
        sb.append(themeId);
        C0LCI.LIZIZ(StringBuilderCache.release(sb));
        this.LIZ.getClass();
        C0KK7 c0kk7LIZ2 = C505250Jku.LIZ(themeId);
        if (c0kk7LIZ2 == null || !c0kk7LIZ2.LIZ || (queryParameter = Uri.parse(schema).getQueryParameter("composer_config")) == null || TextUtils.isEmpty(queryParameter)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(queryParameter).optJSONObject("infini_editor");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        EditorComposer editorComposer = (EditorComposer) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EditorComposer.class);
        IDownloadVideoService iDownloadVideoServiceDownloadVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).downloadVideoService();
        Iterator<T> it = editorComposer.getInstances().iterator();
        while (it.hasNext()) {
            EditorResource resource = ((EditorInstance) it.next()).getResource();
            if (resource != null && (cacheKey = resource.getCacheKey()) != null) {
                iDownloadVideoServiceDownloadVideoService.cancelDownload(cacheKey);
            }
        }
        this.LIZ.getClass();
        C505250Jku.LIZLLL(themeId).LIZ = false;
    }

    public static final void LIZJ(GeneralPostServiceImpl generalPostServiceImpl, Creation creation, String str) {
        BizDataSchemaCompat bizDataSchemaCompat;
        ThemeConfig themeConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumpToEdit, error=");
        sb.append(str);
        C0LCI.LIZ(StringBuilderCache.release(sb));
        BizData bizData = creation.getBizData();
        String themeId = null;
        if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (themeConfig = bizDataSchemaCompat.getThemeConfig()) != null) {
            themeId = themeConfig.getThemeId();
        }
        generalPostServiceImpl.LIZ(str, themeId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void reportCardShow(PastMemoryType pastMemoryType, PastMemoryShowEntrance entranceType, String themeId) {
        Intrinsics.checkNotNullParameter(pastMemoryType, "pastMemoryType");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2431241(pastMemoryType, entranceType, themeId, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void preloadResources(Activity activity, String themeId, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ.getClass();
        C0KK7 c0kk7LIZ = C505250Jku.LIZ(themeId);
        if (c0kk7LIZ != null) {
            if (c0kk7LIZ.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadResources already preloaded themeId=");
                sb.append(themeId);
                C0LCI.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            if (c0kk7LIZ.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadResources is preloading themeId=");
                sb2.append(themeId);
                C0LCI.LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("preloadResources start themeId=");
        sb3.append(themeId);
        C0LCI.LIZIZ(StringBuilderCache.release(sb3));
        this.LIZ.getClass();
        C0KK7 c0kk7LIZLLL = C505250Jku.LIZLLL(themeId);
        c0kk7LIZLLL.LIZ = true;
        c0kk7LIZLLL.LJI = System.currentTimeMillis();
        this.LIZ.getClass();
        Callback callback = C505250Jku.LIZLLL(themeId).LIZLLL;
        if (callback == null) {
            callback = CreationDslKt.callback(new ALambdaS137S1100000_12(this, themeId, 33));
            this.LIZ.getClass();
            C505250Jku.LIZLLL(themeId).LIZLLL = callback;
        }
        LJFF(activity, themeId, schema, callback, this.LJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.app.Activity r15, java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl.LJ(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    public final void LIZIZ(Activity activity, Intent intent, Creation creation) {
        InfiniComposer infiniComposer;
        Object objCreateFailure;
        String queryParameter;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        int i;
        String string;
        List<String> recommendIds;
        List<ClipComposer> clips;
        int duration;
        AbstractC677400Qat abstractC677400Qat;
        if (this.LIZJ) {
            C0LCI.LIZIZ("jumpToEdit, progress canceled");
            return;
        }
        C0LCI.LIZIZ("jumpToEdit, enter");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Serializable serializableExtra = intent.getSerializableExtra("infini_composer");
        if ((serializableExtra instanceof InfiniComposer) && (infiniComposer = (InfiniComposer) serializableExtra) != null) {
            this.LIZ.getClass();
            String str = C505250Jku.LIZJ;
            if (str != null) {
                try {
                    queryParameter = Uri.parse(str).getQueryParameter("composer_data");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.generalpost.GeneralPostServiceImpl", "getShootEnterFrom", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (queryParameter != null) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(queryParameter).optJSONObject("biz_data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    BizDataCompat bizDataCompat = (BizDataCompat) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, BizDataCompat.class);
                    if (bizDataCompat != null) {
                        objCreateFailure = bizDataCompat.getShootEnterFrom();
                        Result.m1866constructorimpl(objCreateFailure);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        String str2 = (String) objCreateFailure;
                        if (str2 != null) {
                            BizData bizData = creation.getBizData();
                            if (bizData != null) {
                                bizData.setShootEnterFrom(str2);
                            }
                            intent.putExtra("shoot_enter_from", str2);
                        }
                    }
                }
            }
            new InfiniComposerConfigParser(activity, creation);
            CreationData creationDataLIZJ = InfiniComposerConfigParser.LIZJ(intent, infiniComposer);
            if (creationDataLIZJ.getPixelPlasticModel() == null) {
                LIZJ(this, creation, GeneralPostLoadingFail.PixelPlasticModelNull.getReason());
                return;
            }
            PixelPlasticModel pixelPlasticModel = creationDataLIZJ.getPixelPlasticModel();
            Intrinsics.checkNotNull(pixelPlasticModel);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) infiniComposer.getPacks());
            if (packComposer != null) {
                List<ClipComposer> clips2 = packComposer.getClips();
                int i2 = 0;
                if (clips2 != null && !clips2.isEmpty()) {
                    PackComposer packComposer2 = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) infiniComposer.getPacks());
                    if (packComposer2 != null && (clips = packComposer2.getClips()) != null) {
                        i = 0;
                        for (ClipComposer clipComposer : clips) {
                            String fileAbsolutePath = clipComposer.getFileAbsolutePath();
                            String fileUrl = clipComposer.getFileUrl();
                            int originWidth = clipComposer.getOriginWidth();
                            int originHeight = clipComposer.getOriginHeight();
                            InfiniResourceMode type = clipComposer.getType();
                            InfiniResourceMode infiniResourceMode = InfiniResourceMode.VIDEO;
                            if (type == infiniResourceMode) {
                                duration = clipComposer.getDuration();
                            } else {
                                duration = 5000;
                            }
                            if (clipComposer.getType() == infiniResourceMode) {
                                i2++;
                                arrayList2.add(Integer.valueOf(clipComposer.getDuration()));
                                abstractC677400Qat = C677390Qas.LIZ;
                            } else {
                                i++;
                                abstractC677400Qat = C677380Qar.LIZ;
                            }
                            arrayList.add(new C756170Tee(fileAbsolutePath, fileUrl, false, originWidth, originHeight, duration, clipComposer.getOriginRotation(), abstractC677400Qat, null, null, 6408));
                        }
                    } else {
                        i = 0;
                    }
                    if (infiniComposer.getAudio() == null) {
                        infiniComposer.audio(AFLambdaS365S0000000_12.get$arr$(287));
                    } else {
                        Audio audio = infiniComposer.getAudio();
                        if (audio != null) {
                            audio.setVoiceVolumeDisable(true);
                        }
                    }
                    AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob = pixelPlasticModel.getContextModel().getAlbumAutoFilmPerformanceMob();
                    if (albumAutoFilmPerformanceMob != null) {
                        albumAutoFilmPerformanceMob.setVideoCnt(i2);
                        albumAutoFilmPerformanceMob.setPicCnt(i);
                        albumAutoFilmPerformanceMob.setVideoDuration(arrayList2);
                        albumAutoFilmPerformanceMob.setTimestampGoEdit(jCurrentTimeMillis);
                    }
                    C756220Tej.LIZ(7, pixelPlasticModel.getMvId());
                    C756220Tej.LIZ(10, pixelPlasticModel.getMvId());
                    CKGenericTemplateModel cKGenericTemplateModelLJIILLIIL = ExtensionKt.LJIILLIIL(pixelPlasticModel);
                    if (cKGenericTemplateModelLJIILLIIL != null) {
                        string = Long.valueOf(cKGenericTemplateModelLJIILLIIL.getType()).toString();
                    } else {
                        string = null;
                    }
                    C756220Tej.LIZ(36, string);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jumpToEdit, success, creationId=");
                    sb.append(creationDataLIZJ.getEditContextModel().getCreationId());
                    C0LCI.LIZIZ(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("schema launchEditPage recommendIds=");
                    GeneralPostThemeData generalPostThemeData = creationDataLIZJ.getGeneralPostThemeData();
                    if (generalPostThemeData != null) {
                        recommendIds = generalPostThemeData.getRecommendIds();
                    } else {
                        recommendIds = null;
                    }
                    sb2.append(recommendIds);
                    sb2.append(" materials=");
                    sb2.append(arrayList);
                    sb2.append(" pixelplasticModel=");
                    sb2.append(pixelPlasticModel);
                    C1G59.LIZJ(C0LCK.LIZIZ, StringBuilderCache.release(sb2));
                    String themeId = null;
                    C2268221DjV.LIZ().LJJIIJ().LJIILL(activity, infiniComposer, creationDataLIZJ, null);
                    this.LIZLLL.LJFF(GeneralPostUIState.SUCCESS.INSTANCE);
                    C505250Jku c505250Jku = this.LIZ;
                    GeneralPostThemeData generalPostThemeData2 = creationDataLIZJ.getGeneralPostThemeData();
                    if (generalPostThemeData2 != null) {
                        themeId = generalPostThemeData2.getThemeId();
                    }
                    c505250Jku.getClass();
                    C505250Jku.LIZJ(themeId);
                    return;
                }
            }
            LIZJ(this, creation, GeneralPostLoadingFail.ClipsNull.getReason());
            return;
        }
        LIZJ(this, creation, GeneralPostLoadingFail.InfiniComposerNull.getReason());
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public final void runSchema(Activity activity, final String themeId, String schema, boolean z) {
        final long jLongValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runSchema, themeId=");
        sb.append(themeId);
        sb.append(" isRetry=");
        sb.append(z);
        C0LCI.LIZIZ(StringBuilderCache.release(sb));
        this.LIZ.getClass();
        C505250Jku.LIZJ = schema;
        this.LIZJ = false;
        this.LIZ.getClass();
        C0KK7 c0kk7LIZ = C505250Jku.LIZ(themeId);
        if (c0kk7LIZ != null) {
            if (c0kk7LIZ.LIZ() && c0kk7LIZ.LIZIZ != null && c0kk7LIZ.LIZJ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("runSchema, themeId=");
                sb2.append(themeId);
                sb2.append(" jumpToEdit");
                C0LCI.LIZIZ(StringBuilderCache.release(sb2));
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS537S0200000_12(this, activity, 33));
                Intent intent = c0kk7LIZ.LIZIZ;
                Intrinsics.checkNotNull(intent);
                Creation creation = c0kk7LIZ.LIZJ;
                Intrinsics.checkNotNull(creation);
                LIZIZ(activity, intent, creation);
                final String str = "complete";
                this.LIZ.getClass();
                final C0KK7 c0kk7LIZ2 = C505250Jku.LIZ(themeId);
                Long readyResourceSize = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().getReadyResourceSize(themeId);
                if (readyResourceSize != null) {
                    jLongValue = readyResourceSize.longValue();
                } else {
                    jLongValue = 0;
                }
                CreativeMonitorExperiment.LJII("low_barrier_loading_status", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$mobLoadingStatus$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        String creationId;
                        String shootWay;
                        BizData bizData;
                        String storyCategory;
                        BizData bizData2;
                        BizDataSchemaCompat bizDataSchemaCompat;
                        ThemeConfig themeConfig;
                        GeneralPostMobData mobData;
                        Creation creation2;
                        BizDataSchemaCompat bizDataSchemaCompat2;
                        ThemeConfig themeConfig2;
                        GeneralPostMobData mobData2;
                        Creation creation3;
                        Creation creation4;
                        BizData bizData3;
                        Creation creation5;
                        BizData bizData4;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        C0KK7 c0kk7 = c0kk7LIZ2;
                        String themeTitle = null;
                        if (c0kk7 != null && (creation5 = c0kk7.LIZJ) != null && (bizData4 = creation5.getBizData()) != null) {
                            creationId = bizData4.getCreationId();
                        } else {
                            creationId = null;
                        }
                        creativeMobEvent.appendParam("creation_id", creationId);
                        C0KK7 c0kk72 = c0kk7LIZ2;
                        if (c0kk72 != null && (creation4 = c0kk72.LIZJ) != null && (bizData3 = creation4.getBizData()) != null) {
                            shootWay = bizData3.getShootWay();
                        } else {
                            shootWay = null;
                        }
                        creativeMobEvent.appendParam("shoot_way", shootWay);
                        C0KK7 c0kk73 = c0kk7LIZ2;
                        if (c0kk73 != null && (creation3 = c0kk73.LIZJ) != null) {
                            bizData = creation3.getBizData();
                        } else {
                            bizData = null;
                        }
                        if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat2 = (BizDataSchemaCompat) bizData) != null && (themeConfig2 = bizDataSchemaCompat2.getThemeConfig()) != null && (mobData2 = themeConfig2.getMobData()) != null) {
                            storyCategory = mobData2.getStoryCategory();
                        } else {
                            storyCategory = null;
                        }
                        creativeMobEvent.appendParam("story_category", storyCategory);
                        C0KK7 c0kk74 = c0kk7LIZ2;
                        if (c0kk74 != null && (creation2 = c0kk74.LIZJ) != null) {
                            bizData2 = creation2.getBizData();
                        } else {
                            bizData2 = null;
                        }
                        if ((bizData2 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData2) != null && (themeConfig = bizDataSchemaCompat.getThemeConfig()) != null && (mobData = themeConfig.getMobData()) != null) {
                            themeTitle = mobData.getThemeTitle();
                        }
                        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, themeTitle);
                        creativeMobEvent.appendParam("theme_id", themeId);
                        creativeMobEvent.appendParam("loading_status", str);
                        creativeMobEvent.appendParam("duration", 0);
                        creativeMobEvent.appendParam("file_size", jLongValue);
                        creativeMobEvent.appendParam("loading_file_size", 0);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            if (c0kk7LIZ.LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("runSchema, themeId=");
                sb3.append(themeId);
                sb3.append(" wait for preload");
                C0LCI.LIZIZ(StringBuilderCache.release(sb3));
                this.LJFF = new ALambdaS94S1200000_12(c0kk7LIZ, themeId, this, 12);
                LJ(activity, schema, themeId);
                return;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("runSchema, themeId=");
        sb4.append(themeId);
        sb4.append(" trigger load");
        C0LCI.LIZIZ(StringBuilderCache.release(sb4));
        LJ(activity, schema, themeId);
        this.LIZ.getClass();
        Callback callback = C505250Jku.LIZLLL(themeId).LJ;
        if (callback == null) {
            callback = CreationDslKt.callback(new ALambdaS137S1100000_12(this, themeId, 29));
            this.LIZ.getClass();
            C505250Jku.LIZLLL(themeId).LJ = callback;
        }
        LJFF(activity, themeId, schema, callback, this.LJII);
    }

    public final void LJFF(Activity activity, String str, String str2, Callback callback, CoroutineExceptionHandler coroutineExceptionHandler) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(coroutineExceptionHandler)), null, null, new GeneralPostServiceImpl$parseSchema$1(activity, str, str2, this, callback, null), 3, null).invokeOnCompletion(AFLambdaS365S0000000_12.get$arr$(289));
    }
}
