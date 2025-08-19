package kotlin.jvm.internal;

import X.C0KL2;
import X.C0KL4;
import X.C0KL7;
import X.C0KL8;
import X.C0KLH;
import X.C0KMP;
import X.C0KMR;
import X.C0KMY;
import X.C0KNM;
import X.C0SDQ;
import X.C15MR;
import X.C1859830yOA;
import X.InterfaceC520340KMb;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonMonitorComponent;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiUploadFileMethod;
import com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS22S0600000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public class ALambdaS22S0600000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0600000_12(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l4 = editorComposer;
        this.l5 = publishComposer;
        this.l1 = bizData;
        this.l3 = dataConfig;
        this.l2 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0600000_12(TraceLog traceLog, TraceLog traceLog2, List<? extends SessionInteract> list, SessionListLogic sessionListLogic, List<? extends SessionInteract> list2, SessionListState.LoadMoreStatus loadMoreStatus, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l4 = traceLog;
        this.l0 = traceLog2;
        this.l5 = list;
        this.l1 = sessionListLogic;
        this.l2 = list2;
        this.l3 = loadMoreStatus;
    }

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        Integer numValueOf;
        List list = (List) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS22S0600000_12.l1;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS22S0600000_12.l0;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS22S0600000_12.l4;
        CommonMonitorComponent commonMonitorComponent = (CommonMonitorComponent) aLambdaS22S0600000_12.l5;
        Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS22S0600000_12.l3;
        Ref.LongRef longRef3 = (Ref.LongRef) aLambdaS22S0600000_12.l2;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        CommonMonitorComponent.LJJIIZI(booleanRef, booleanRef2, longRef, commonMonitorComponent, longRef2, longRef3, true, true, true, numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        Boolean bool = (Boolean) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS22S0600000_12.l1;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS22S0600000_12.l0;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS22S0600000_12.l4;
        CommonMonitorComponent commonMonitorComponent = (CommonMonitorComponent) aLambdaS22S0600000_12.l5;
        Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS22S0600000_12.l3;
        Ref.LongRef longRef3 = (Ref.LongRef) aLambdaS22S0600000_12.l2;
        Intrinsics.checkNotNull(bool);
        CommonMonitorComponent.LJJIIZI(booleanRef, booleanRef2, longRef, commonMonitorComponent, longRef2, longRef3, bool.booleanValue(), true, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.composerService().startPublish((Activity) aLambdaS22S0600000_12.l0, (EditorComposer) aLambdaS22S0600000_12.l4, (PublishComposer) aLambdaS22S0600000_12.l5, (BizData) aLambdaS22S0600000_12.l1, (DataConfig) aLambdaS22S0600000_12.l3, (Callback) aLambdaS22S0600000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        Integer numValueOf;
        List list = (List) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS22S0600000_12.l1;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS22S0600000_12.l0;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS22S0600000_12.l4;
        CommonMonitorComponent commonMonitorComponent = (CommonMonitorComponent) aLambdaS22S0600000_12.l5;
        Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS22S0600000_12.l3;
        Ref.LongRef longRef3 = (Ref.LongRef) aLambdaS22S0600000_12.l2;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        CommonMonitorComponent.LJJIIZI(booleanRef, booleanRef2, longRef, commonMonitorComponent, longRef2, longRef3, true, false, true, numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        Boolean bool = (Boolean) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS22S0600000_12.l1;
        Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS22S0600000_12.l0;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS22S0600000_12.l4;
        CommonMonitorComponent commonMonitorComponent = (CommonMonitorComponent) aLambdaS22S0600000_12.l5;
        Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS22S0600000_12.l3;
        Ref.LongRef longRef3 = (Ref.LongRef) aLambdaS22S0600000_12.l2;
        Intrinsics.checkNotNull(bool);
        CommonMonitorComponent.LJJIIZI(booleanRef, booleanRef2, longRef, commonMonitorComponent, longRef2, longRef3, bool.booleanValue(), false, false, null);
        ((Ref.LongRef) aLambdaS22S0600000_12.l2).element = 0L;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Context context = (Context) aLambdaS22S0600000_12.l2;
        final LifeCreationAssetMethod lifeCreationAssetMethod = (LifeCreationAssetMethod) aLambdaS22S0600000_12.l5;
        final IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS22S0600000_12.l0;
        final C0KL2 c0kl2 = (C0KL2) aLambdaS22S0600000_12.l4;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS22S0600000_12.l1;
        final Creation creation = (Creation) aLambdaS22S0600000_12.l3;
        execute.asyncService(context, "poiSelectAsset", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod$openApiHandle$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final LifeCreationAssetMethod lifeCreationAssetMethod2 = lifeCreationAssetMethod;
                final Context context2 = context;
                final IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                final C0KL2 c0kl22 = c0kl2;
                final IExternalService iExternalService = execute;
                final CompletionBlock<C0KL7> completionBlock2 = completionBlock;
                lifeCreationAssetMethod2.getClass();
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod$generateFlowControlCallback$1
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "LifeCreationAssetMethod.CallbackTag";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        String containerID = iBDXBridgeContext2.getContainerID();
                        if (z) {
                            if (flowPage == FlowPage.ALBUM && Intrinsics.areEqual(actionTag, "poiAlbumFlowControlNextService") && (iFlowResult instanceof IMAlbumFlowResult)) {
                                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LifeCreationAssetMethod$generateFlowControlCallback$1$onResult$1(lifeCreationAssetMethod2, iFlowResult, context2, iExternalService, c0kl22, completionBlock2, null), 3, null);
                                return;
                            }
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "POICommentEditorCompileAndClosePageFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LifeCreationAssetMethod$generateFlowControlCallback$1$onResult$2(lifeCreationAssetMethod2, iFlowResult, context2, iExternalService, c0kl22, completionBlock2, null), 3, null);
                                return;
                            }
                            if (flowPage == FlowPage.CAMERA && Intrinsics.areEqual(actionTag, "RecordPhotoFlowConfig") && (iFlowResult instanceof RecordPhotoResult)) {
                                if (Intrinsics.areEqual(c0kl22.getRequestLocationInfo(), Boolean.TRUE)) {
                                    PoiImageUploadHelper.LIZJ(null);
                                }
                                Lazy lazy = PoiCommentDraftHelper.LIZ;
                                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(((RecordPhotoResult) iFlowResult).getLocalPath());
                                lifeCreationAssetMethod2.getClass();
                                PoiCommentDraftHelper.LIZ(listListOf, PoiImageDownloadHelper.LIZLLL(containerID), new C0KLH(iFlowResult, lifeCreationAssetMethod2, context2, c0kl22, completionBlock2) { // from class: X.0KL6
                                    public String LIZ;
                                    public final /* synthetic */ LifeCreationAssetMethod LIZIZ;
                                    public final /* synthetic */ C0KL2 LIZJ;
                                    public final /* synthetic */ CompletionBlock<C0KL7> LIZLLL;

                                    @Override // X.C0KLH
                                    public final void onComplete() {
                                        LifeCreationAssetMethod lifeCreationAssetMethod3 = this.LIZIZ;
                                        String str2 = this.LIZ;
                                        C0KL2 c0kl23 = this.LIZJ;
                                        CompletionBlock<C0KL7> completionBlock3 = this.LIZLLL;
                                        lifeCreationAssetMethod3.getClass();
                                        ArrayList arrayList = new ArrayList();
                                        C0KL4 c0kl4LIZ = LifeCreationAssetMethod.LIZ();
                                        C0KL8 respResource = c0kl4LIZ.getRespResource();
                                        if (respResource != null) {
                                            respResource.setAssetId(str2);
                                            respResource.setFileType(1);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("file://");
                                            sb.append(str2);
                                            respResource.setUrl(StringBuilderCache.release(sb));
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("file://");
                                            sb2.append(str2);
                                            respResource.setCover(StringBuilderCache.release(sb2));
                                        }
                                        arrayList.add(c0kl4LIZ);
                                        if (!Intrinsics.areEqual(c0kl23.getRequestLocationInfo(), Boolean.TRUE)) {
                                            LifeCreationAssetMethod.LJFF(arrayList, "shoot", completionBlock3, "add");
                                            return;
                                        }
                                        try {
                                            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                            PoiImageUploadHelper.LIZIZ(new ALambdaS22S0600000_12(Observable.just("").delay(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS90S0400000_12(booleanRef, (Ref.BooleanRef) lifeCreationAssetMethod3, (LifeCreationAssetMethod) arrayList, (List<C0KL4>) completionBlock3, (CompletionBlock<C0KL7>) 9), 77), new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(515), 77)), (Disposable) booleanRef, (Ref.BooleanRef) lifeCreationAssetMethod3, (LifeCreationAssetMethod) c0kl4LIZ, (C0KL4) arrayList, (List<C0KL4>) completionBlock3, (CompletionBlock<C0KL7>) 5));
                                            Result.m1866constructorimpl(Unit.INSTANCE);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.LifeCreationAssetMethod", "handleShootResult", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }

                                    @Override // X.C0KLH
                                    public final void LIZ(C430020Gmr copyResult) {
                                        Intrinsics.checkNotNullParameter(copyResult, "copyResult");
                                        if (copyResult.LIZJ < 0) {
                                            return;
                                        }
                                        this.LIZ = copyResult.LIZLLL;
                                    }

                                    {
                                        this.LIZIZ = lifeCreationAssetMethod;
                                        this.LIZJ = c0kl2;
                                        this.LIZLLL = completionBlock;
                                        this.LIZ = ((RecordPhotoResult) iFlowResult).getLocalPath();
                                    }
                                });
                                return;
                            }
                        }
                        if (Intrinsics.areEqual(actionTag, "RecordBackFlowControl")) {
                            LifeCreationAssetMethod lifeCreationAssetMethod3 = lifeCreationAssetMethod2;
                            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            String defaultTab = c0kl22.getDefaultTab();
                            CompletionBlock<C0KL7> completionBlock3 = completionBlock2;
                            lifeCreationAssetMethod3.getClass();
                            LifeCreationAssetMethod.LJFF(listEmptyList, defaultTab, completionBlock3, "add");
                            return;
                        }
                        LifeCreationAssetMethod lifeCreationAssetMethod4 = lifeCreationAssetMethod2;
                        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        String defaultTab2 = c0kl22.getDefaultTab();
                        CompletionBlock<C0KL7> completionBlock4 = completionBlock2;
                        lifeCreationAssetMethod4.getClass();
                        LifeCreationAssetMethod.LJFF(listEmptyList2, defaultTab2, completionBlock4, "add");
                    }
                });
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    Creation creation2 = creation;
                    CameraComposer camera = creation2.getCamera();
                    if (camera == null) {
                        camera = new CameraComposer(null, null, null, null, null, null, null, null);
                    }
                    IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, currentActivity, camera, CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(563)), creation2.getPublish(), creation2.getBizData(), null, creation2.getFeatureConfig(), creation2.getFlowConfig(), creation2.getAlbum(), null, 512, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Context context = (Context) aLambdaS22S0600000_12.l2;
        final XPoiSelectAssetMethod xPoiSelectAssetMethod = (XPoiSelectAssetMethod) aLambdaS22S0600000_12.l5;
        final IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS22S0600000_12.l0;
        final C0KMP c0kmp = (C0KMP) aLambdaS22S0600000_12.l4;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS22S0600000_12.l1;
        final Creation creation = (Creation) aLambdaS22S0600000_12.l3;
        execute.asyncService(context, "poiSelectAsset", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod$openApiHandle$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final XPoiSelectAssetMethod xPoiSelectAssetMethod2 = xPoiSelectAssetMethod;
                final Context context2 = context;
                final IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                final C0KMP c0kmp2 = c0kmp;
                final CompletionBlock<C0KMR> completionBlock2 = completionBlock;
                xPoiSelectAssetMethod2.getClass();
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod$generateFlowControlCallback$1
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "XPoiSelectAssetMethod.CallbackTag";
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x014c  */
                    /* JADX WARN: Type inference failed for: r0v53, types: [X.0KLI] */
                    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Iterable, java.util.List] */
                    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.List] */
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onResult(java.lang.String r23, com.ss.android.ugc.aweme.services.composer.FlowPage r24, java.lang.String r25, boolean r26, int r27, com.ss.android.ugc.aweme.services.composer.IFlowResult r28, java.lang.String r29) {
                        /*
                            Method dump skipped, instructions count: 892
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod$generateFlowControlCallback$1.onResult(java.lang.String, com.ss.android.ugc.aweme.services.composer.FlowPage, java.lang.String, boolean, int, com.ss.android.ugc.aweme.services.composer.IFlowResult, java.lang.String):void");
                    }
                });
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    Creation creation2 = creation;
                    CameraComposer camera = creation2.getCamera();
                    if (camera == null) {
                        camera = new CameraComposer(null, null, null, null, null, null, null, null);
                    }
                    IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, currentActivity, camera, CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(588)), creation2.getPublish(), creation2.getBizData(), null, creation2.getFeatureConfig(), creation2.getFlowConfig(), creation2.getAlbum(), null, 512, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        String str;
        List syntheticResultList = (List) obj;
        Intrinsics.checkNotNullParameter(syntheticResultList, "syntheticResultList");
        LocalLifeServiceImpl localLifeServiceImpl = (LocalLifeServiceImpl) aLambdaS22S0600000_12.l5;
        Activity activity = (Activity) aLambdaS22S0600000_12.l0;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS22S0600000_12.l2;
        PoiImageEditConfig poiImageEditConfig = (PoiImageEditConfig) aLambdaS22S0600000_12.l1;
        Intent intent = (Intent) aLambdaS22S0600000_12.l3;
        ArrayList arrayList = (ArrayList) aLambdaS22S0600000_12.l4;
        localLifeServiceImpl.getClass();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0KNM c0knm = (C0KNM) next;
            C0SDQ c0sdq = (C0SDQ) CollectionsKt___CollectionsKt.getOrNull(syntheticResultList, i);
            if (c0sdq != null) {
                str = c0sdq.LIZ;
            } else {
                str = null;
            }
            c0knm.LIZ = str;
            i = i2;
        }
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS25S0500000_12(arrayList, (ArrayList<C0KNM>) activity, (Activity) videoPublishEditModel, (VideoPublishEditModel) poiImageEditConfig, (PoiImageEditConfig) intent, (Intent) 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        Long lValueOf;
        SessionListState setState = (SessionListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[4];
        TraceLog traceLog = (TraceLog) aLambdaS22S0600000_12.l4;
        Integer numValueOf = null;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        List list = (List) aLambdaS22S0600000_12.l0;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        pairArr[1] = TuplesKt.to("interactsSize", numValueOf);
        pairArr[2] = TuplesKt.to("logic.hashCode", Integer.toHexString(((SessionListLogic) aLambdaS22S0600000_12.l5).hashCode()));
        pairArr[3] = TuplesKt.to("interceptReadSortedSessionListSize", Integer.valueOf(((List) aLambdaS22S0600000_12.l1).size()));
        IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_onRefreshUI setState", MapsKt__MapsKt.mapOf(pairArr));
        if (((SessionListState.LoadMoreStatus) aLambdaS22S0600000_12.l2) != null) {
            List list2 = (List) aLambdaS22S0600000_12.l1;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((SessionInteract) it.next()).LJIIJ());
            }
            return SessionListState.LIZ(setState, arrayList, (SessionListState.LoadMoreStatus) aLambdaS22S0600000_12.l2, null, ((Ref.BooleanRef) aLambdaS22S0600000_12.l3).element, C1859830yOA.LJIIIIZZ().LJI(), null, null, (TraceLog) aLambdaS22S0600000_12.l4, 100);
        }
        List list3 = (List) aLambdaS22S0600000_12.l1;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((SessionInteract) it2.next()).LJIIJ());
        }
        return SessionListState.LIZ(setState, arrayList2, null, null, ((Ref.BooleanRef) aLambdaS22S0600000_12.l3).element, C1859830yOA.LJIIIIZZ().LJI(), null, null, (TraceLog) aLambdaS22S0600000_12.l4, 102);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS22S0600000_12 aLambdaS22S0600000_12, Object obj) {
        Double dFirstOrNull;
        Double dLastOrNull;
        String string;
        double[] dArr = (double[]) obj;
        ((Disposable) aLambdaS22S0600000_12.l1).dispose();
        String string2 = null;
        if (dArr != null) {
            dFirstOrNull = ArraysKt___ArraysKt.firstOrNull(dArr);
            dLastOrNull = ArraysKt___ArraysKt.lastOrNull(dArr);
        } else {
            dFirstOrNull = null;
            dLastOrNull = null;
        }
        boolean zLIZ = C15MR.LIZ(dFirstOrNull, dLastOrNull);
        if (((Ref.BooleanRef) aLambdaS22S0600000_12.l4).element) {
            if (zLIZ) {
                ((LifeCreationAssetMethod) aLambdaS22S0600000_12.l5).getClass();
                ((LifeCreationAssetMethod) aLambdaS22S0600000_12.l5).getClass();
            }
        } else if (zLIZ) {
            C0KL8 respResource = ((C0KL4) aLambdaS22S0600000_12.l2).getRespResource();
            if (respResource != null) {
                if (dLastOrNull != null) {
                    string = dLastOrNull.toString();
                } else {
                    string = null;
                }
                respResource.setLongitude(string);
            }
            C0KL8 respResource2 = ((C0KL4) aLambdaS22S0600000_12.l2).getRespResource();
            if (respResource2 != null) {
                if (dFirstOrNull != null) {
                    string2 = dFirstOrNull.toString();
                }
                respResource2.setLatitude(string2);
            }
            LifeCreationAssetMethod lifeCreationAssetMethod = (LifeCreationAssetMethod) aLambdaS22S0600000_12.l5;
            List list = (List) aLambdaS22S0600000_12.l3;
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS22S0600000_12.l0;
            lifeCreationAssetMethod.getClass();
            LifeCreationAssetMethod.LJFF(list, "shoot", completionBlock, "add");
        } else {
            LifeCreationAssetMethod lifeCreationAssetMethod2 = (LifeCreationAssetMethod) aLambdaS22S0600000_12.l5;
            List list2 = (List) aLambdaS22S0600000_12.l3;
            CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS22S0600000_12.l0;
            lifeCreationAssetMethod2.getClass();
            LifeCreationAssetMethod.LJFF(list2, "shoot", completionBlock2, "add");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS22S0600000_12 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS22S0600000_12.invoke$8(kotlin.jvm.internal.ALambdaS22S0600000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0600000_12(Disposable disposable, Disposable disposable2, Ref.BooleanRef booleanRef, LifeCreationAssetMethod lifeCreationAssetMethod, C0KL4 c0kl4, List<C0KL4> list, CompletionBlock<C0KL7> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l1 = disposable;
        this.l4 = disposable2;
        this.l5 = booleanRef;
        this.l2 = lifeCreationAssetMethod;
        this.l3 = c0kl4;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0600000_12(Context context, Context context2, XPoiSelectAssetMethod xPoiSelectAssetMethod, IBDXBridgeContext iBDXBridgeContext, C0KMP c0kmp, CompletionBlock<C0KMR> completionBlock, Creation creation) {
        super(1);
        this.$t = creation;
        this.l2 = context;
        this.l5 = context2;
        this.l0 = xPoiSelectAssetMethod;
        this.l4 = iBDXBridgeContext;
        this.l1 = c0kmp;
        this.l3 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0600000_12(LocalLifeServiceImpl localLifeServiceImpl, LocalLifeServiceImpl localLifeServiceImpl2, Activity activity, VideoPublishEditModel videoPublishEditModel, PoiImageEditConfig poiImageEditConfig, Intent intent, ArrayList<C0KNM> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l5 = localLifeServiceImpl;
        this.l0 = localLifeServiceImpl2;
        this.l2 = activity;
        this.l1 = videoPublishEditModel;
        this.l3 = poiImageEditConfig;
        this.l4 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0600000_12(AVPublishInfo aVPublishInfo, AVPublishInfo aVPublishInfo2, XPoiUploadFileMethod xPoiUploadFileMethod, InterfaceC520340KMb interfaceC520340KMb, com.bytedance.ies.xbridge.model.idl.CompletionBlock<C0KMY> completionBlock, XBridgePlatformType xBridgePlatformType, Context context) {
        super(1);
        this.$t = context;
        this.l3 = aVPublishInfo;
        this.l5 = aVPublishInfo2;
        this.l2 = xPoiUploadFileMethod;
        this.l0 = interfaceC520340KMb;
        this.l4 = completionBlock;
        this.l1 = xBridgePlatformType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0600000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.LongRef longRef, CommonMonitorComponent commonMonitorComponent, Ref.LongRef longRef2, Ref.LongRef longRef3, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l4 = longRef;
        this.l5 = commonMonitorComponent;
        this.l3 = longRef2;
        this.l2 = longRef3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0600000_12(Context context, Context context2, LifeCreationAssetMethod lifeCreationAssetMethod, IBDXBridgeContext iBDXBridgeContext, C0KL2 c0kl2, CompletionBlock<C0KL7> completionBlock, Creation creation) {
        super(1);
        this.$t = creation;
        this.l2 = context;
        this.l5 = context2;
        this.l0 = lifeCreationAssetMethod;
        this.l4 = iBDXBridgeContext;
        this.l1 = c0kl2;
        this.l3 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0600000_12(Ref.LongRef longRef, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.LongRef longRef2, CommonMonitorComponent commonMonitorComponent, Ref.LongRef longRef3, int i) {
        super(1);
        this.$t = i;
        this.l2 = longRef;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l4 = longRef2;
        this.l5 = commonMonitorComponent;
        this.l3 = longRef3;
    }
}
