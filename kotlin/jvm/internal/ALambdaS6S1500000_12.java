package kotlin.jvm.internal;

import X.C0KLH;
import X.C0KMW;
import X.C0KMX;
import X.C0KMY;
import X.C0KNN;
import X.C0KPX;
import X.C0LAA;
import X.C0R93;
import X.C15MR;
import X.C453100Hiz;
import X.C500180Jcj;
import X.C520400KMh;
import X.C520610KNc;
import X.C530890KlA;
import X.InterfaceC520340KMb;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiUploadFileMethod;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.services.external.ability.PoiAvMusicHolder;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ComposerContainer;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS6S1500000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1500000_12 aLambdaS6S1500000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final AIEmojiComposeActivity aIEmojiComposeActivity = (AIEmojiComposeActivity) aLambdaS6S1500000_12.l2;
        final String str = aLambdaS6S1500000_12.s0;
        final List list = (List) aLambdaS6S1500000_12.l4;
        final AIEmojiRouteParam aIEmojiRouteParam = (AIEmojiRouteParam) aLambdaS6S1500000_12.l1;
        final PublishNoLandingStack publishNoLandingStack = (PublishNoLandingStack) aLambdaS6S1500000_12.l5;
        final Function1 function1 = (Function1) aLambdaS6S1500000_12.l3;
        execute.asyncService(aIEmojiComposeActivity, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel$toPublish$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0Jg8
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "test_editor";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str2, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                    }
                });
                Creation creation = CreationDslKt.creation(new ALambdaS44S1300000_12((List) list, (List<String>) str, (String) aIEmojiRouteParam, (AIEmojiRouteParam) publishNoLandingStack, (PublishNoLandingStack) 3));
                AIEmojiComposeActivity aIEmojiComposeActivity2 = aIEmojiComposeActivity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                PublishComposer publish = creation.getPublish();
                BizData bizData = creation.getBizData();
                DataConfig dataConfig = creation.getDataConfig();
                FeatureConfig featureConfig = creation.getFeatureConfig();
                FlowConfig flowConfig = creation.getFlowConfig();
                Callback callback = new Callback();
                final Function1<Boolean, Unit> function12 = function1;
                callback.setEditCallback(new EditCallback() { // from class: com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel$toPublish$1$1$onLoad$2$1
                    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                    public boolean isRemainInIntent() {
                        return EditCallback.DefaultImpls.isRemainInIntent(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                    public void onIntentAction(Intent intent) {
                        EditCallback.DefaultImpls.onIntentAction(this, intent);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                    public void onNavEditAction(boolean z) {
                        function12.invoke(Boolean.valueOf(z));
                    }
                });
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, aIEmojiComposeActivity2, infiniEditor, publish, bizData, dataConfig, featureConfig, flowConfig, callback, null, 256, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S1500000_12 aLambdaS6S1500000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS6S1500000_12.l2;
        final XPoiUploadFileMethod xPoiUploadFileMethod = (XPoiUploadFileMethod) aLambdaS6S1500000_12.l5;
        final String str = aLambdaS6S1500000_12.s0;
        final InterfaceC520340KMb interfaceC520340KMb = (InterfaceC520340KMb) aLambdaS6S1500000_12.l4;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS6S1500000_12.l1;
        final Creation creation = (Creation) aLambdaS6S1500000_12.l3;
        execute.asyncService(activity, "XPoiUploadFileMethod", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiUploadFileMethod$openApiHandle$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final XPoiUploadFileMethod xPoiUploadFileMethod2 = xPoiUploadFileMethod;
                final String str2 = str;
                final InterfaceC520340KMb interfaceC520340KMb2 = interfaceC520340KMb;
                final CompletionBlock<C0KMY> completionBlock2 = completionBlock;
                final Activity activity2 = activity;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiUploadFileMethod$openApiHandle$1$1$onLoad$1
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "XPoiUploadFileMethod.CallbackTag";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str3, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        List<String> second;
                        List<String> first;
                        List<String> second2;
                        List<String> first2;
                        String strJoinToString$default;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        AVPublishInfo aVPublishInfoLIZLLL = xPoiUploadFileMethod2.LIZLLL();
                        if (aVPublishInfoLIZLLL != null) {
                            InterfaceC520340KMb interfaceC520340KMb3 = interfaceC520340KMb2;
                            if (aVPublishInfoLIZLLL.getMusic() == null && interfaceC520340KMb3.getNeedMusic()) {
                                aVPublishInfoLIZLLL.setMusic(PoiAvMusicHolder.INSTANCE.getAvMusic());
                            }
                            PoiAvMusicHolder.INSTANCE.setAvMusic(null);
                        }
                        if (Intrinsics.areEqual(actionTag, "RecordBackFlowControl")) {
                            C0KMY c0kmy = (C0KMY) XBridgeKTXKt.createXModel(C0KMY.class);
                            c0kmy.setMaterials(CollectionsKt__CollectionsKt.emptyList());
                            c0kmy.setNeedSave(Boolean.FALSE);
                            C520400KMh.LJIILLIIL(str2, interfaceC520340KMb2, c0kmy, null, 24);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, c0kmy, null, 2, null);
                        }
                        String str4 = "";
                        if (z && flowPage == FlowPage.ALBUM && Intrinsics.areEqual(actionTag, "poiAlbumFlowControlNextService") && (iFlowResult instanceof IMAlbumFlowResult)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("imgPath List = ");
                            final IMAlbumFlowResult iMAlbumFlowResult = (IMAlbumFlowResult) iFlowResult;
                            List<AlbumFlowItem> result = iMAlbumFlowResult.getResult();
                            if (result != null) {
                                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(result, null, null, null, 0, null, AFLambdaS365S0000000_12.get$arr$(589), 31, null);
                            } else {
                                strJoinToString$default = null;
                            }
                            sb.append(strJoinToString$default);
                            StringBuilderCache.release(sb);
                            if (!C520610KNc.LIZ()) {
                                final XPoiUploadFileMethod xPoiUploadFileMethod3 = xPoiUploadFileMethod2;
                                final InterfaceC520340KMb params = interfaceC520340KMb2;
                                final CompletionBlock<C0KMY> callback = completionBlock2;
                                long j2 = xPoiUploadFileMethod3.e;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(callback, "callback");
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if (currentActivity != null) {
                                    String strLIZ = C0KPX.LIZ(xPoiUploadFileMethod3.getContextProviderFactory());
                                    if (strLIZ != null) {
                                        str4 = strLIZ;
                                    }
                                    List<AlbumFlowItem> result2 = iMAlbumFlowResult.getResult();
                                    final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(result2, 10));
                                    for (AlbumFlowItem albumFlowItem : result2) {
                                        String strLIZ2 = C453100Hiz.LIZ(currentActivity, Uri.parse(albumFlowItem.getUri()));
                                        if (albumFlowItem.isVideo()) {
                                            Intrinsics.checkNotNull(strLIZ2);
                                            CommentUploadUtils.LJIIJ(j2, strLIZ2, "album");
                                        }
                                        if (!albumFlowItem.isVideo()) {
                                            Intrinsics.checkNotNull(strLIZ2);
                                            CommentUploadUtils.LJIIIZ(j2, strLIZ2, "album");
                                        }
                                        arrayList.add(strLIZ2);
                                    }
                                    final ArrayList arrayList2 = new ArrayList();
                                    Lazy lazy = PoiCommentDraftHelper.LIZ;
                                    PoiCommentDraftHelper.LIZ(arrayList, PoiImageDownloadHelper.LJI(str4), new C0KLH() { // from class: X.0KLD
                                        @Override // X.C0KLH
                                        public final void onComplete() {
                                            xPoiUploadFileMethod3.LJFF(params, callback, arrayList2, "upload");
                                        }

                                        @Override // X.C0KLH
                                        public final void LIZ(C430020Gmr result3) {
                                            Intrinsics.checkNotNullParameter(result3, "result");
                                            if (result3.LIZJ >= 0 && arrayList.size() > result3.LIZJ) {
                                                arrayList2.add(new AlbumFlowItem(result3.LIZLLL, iMAlbumFlowResult.getResult().get(result3.LIZJ).isVideo()));
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            List<AlbumFlowItem> result3 = iMAlbumFlowResult.getResult();
                            if (result3 != null) {
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj2 : result3) {
                                    if (!((AlbumFlowItem) obj2).isVideo()) {
                                        arrayList5.add(obj2);
                                    }
                                }
                                Activity activity3 = activity2;
                                XPoiUploadFileMethod xPoiUploadFileMethod4 = xPoiUploadFileMethod2;
                                Iterator it = arrayList5.iterator();
                                while (it.hasNext()) {
                                    String strLIZ3 = C453100Hiz.LIZ(activity3, Uri.parse(((AlbumFlowItem) it.next()).getUri()));
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KMX.class);
                                    C0KMX c0kmx = (C0KMX) xBaseModelCreateXModel;
                                    c0kmx.setId(strLIZ3);
                                    c0kmx.setMediaType(1);
                                    c0kmx.setContentSource("upload");
                                    c0kmx.setPath(strLIZ3);
                                    arrayList4.add(xBaseModelCreateXModel);
                                    long j3 = xPoiUploadFileMethod4.e;
                                    Intrinsics.checkNotNull(strLIZ3);
                                    CommentUploadUtils.LJIIIZ(j3, strLIZ3, "album");
                                }
                            }
                            arrayList3.addAll(arrayList4);
                            CommentUploadUtils.LJIJ(C0KMW.LIZ(arrayList4), str2, false, null, 12);
                            ArrayList arrayList6 = new ArrayList();
                            List<AlbumFlowItem> result4 = iMAlbumFlowResult.getResult();
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj3 : result4) {
                                if (((AlbumFlowItem) obj3).isVideo()) {
                                    arrayList7.add(obj3);
                                }
                            }
                            Activity activity4 = activity2;
                            XPoiUploadFileMethod xPoiUploadFileMethod5 = xPoiUploadFileMethod2;
                            Iterator it2 = arrayList7.iterator();
                            while (it2.hasNext()) {
                                String strLIZ4 = C453100Hiz.LIZ(activity4, Uri.parse(((AlbumFlowItem) it2.next()).getUri()));
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KMX.class);
                                C0KMX c0kmx2 = (C0KMX) xBaseModelCreateXModel2;
                                c0kmx2.setId(strLIZ4);
                                c0kmx2.setMediaType(2);
                                c0kmx2.setContentSource("upload");
                                c0kmx2.setPath(strLIZ4);
                                arrayList6.add(xBaseModelCreateXModel2);
                                long j4 = xPoiUploadFileMethod5.e;
                                Intrinsics.checkNotNull(strLIZ4);
                                CommentUploadUtils.LJIIJ(j4, strLIZ4, "album");
                            }
                            arrayList3.addAll(arrayList6);
                            xPoiUploadFileMethod2.LIZJ(str2, arrayList6);
                            XPoiUploadFileMethod.LJ(xPoiUploadFileMethod2, arrayList4, null);
                            C0KMY c0kmy2 = (C0KMY) XBridgeKTXKt.createXModel(C0KMY.class);
                            c0kmy2.setMaterials(arrayList3);
                            c0kmy2.setNeedSave(Boolean.TRUE);
                            C520400KMh.LJIILLIIL(str2, interfaceC520340KMb2, c0kmy2, null, 24);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, c0kmy2, null, 2, null);
                            return;
                        }
                        if (z) {
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "POICommentEditorCompileAndClosePageFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                if (!C520610KNc.LIZ()) {
                                    final XPoiUploadFileMethod xPoiUploadFileMethod6 = xPoiUploadFileMethod2;
                                    final InterfaceC520340KMb params2 = interfaceC520340KMb2;
                                    final CompletionBlock<C0KMY> callback2 = completionBlock2;
                                    final EditorCompileFlowResult selectedMaterials = (EditorCompileFlowResult) iFlowResult;
                                    long j5 = xPoiUploadFileMethod6.e;
                                    Intrinsics.checkNotNullParameter(params2, "params");
                                    Intrinsics.checkNotNullParameter(callback2, "callback");
                                    Intrinsics.checkNotNullParameter(selectedMaterials, "selectedMaterials");
                                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                                    if (currentActivity2 != null) {
                                        String strLIZ5 = C0KPX.LIZ(xPoiUploadFileMethod6.getContextProviderFactory());
                                        if (strLIZ5 != null) {
                                            str4 = strLIZ5;
                                        }
                                        final ArrayList arrayList8 = new ArrayList();
                                        Pair<List<String>, List<String>> result5 = selectedMaterials.getResult();
                                        if (result5 != null && (first2 = result5.getFirst()) != null) {
                                            Iterator<T> it3 = first2.iterator();
                                            while (it3.hasNext()) {
                                                String strLIZ6 = C453100Hiz.LIZ(currentActivity2, Uri.parse((String) it3.next()));
                                                Intrinsics.checkNotNull(strLIZ6);
                                                CommentUploadUtils.LJIIIZ(j5, strLIZ6, "camera");
                                                arrayList8.add(strLIZ6);
                                            }
                                        }
                                        Pair<List<String>, List<String>> result6 = selectedMaterials.getResult();
                                        if (result6 != null && (second2 = result6.getSecond()) != null) {
                                            Iterator<T> it4 = second2.iterator();
                                            while (it4.hasNext()) {
                                                String strLIZ7 = C453100Hiz.LIZ(currentActivity2, Uri.parse((String) it4.next()));
                                                Intrinsics.checkNotNull(strLIZ7);
                                                CommentUploadUtils.LJIIJ(j5, strLIZ7, "camera");
                                                arrayList8.add(strLIZ7);
                                            }
                                        }
                                        final ArrayList arrayList9 = new ArrayList();
                                        Lazy lazy2 = PoiCommentDraftHelper.LIZ;
                                        PoiCommentDraftHelper.LIZ(arrayList8, PoiImageDownloadHelper.LJI(str4), new C0KLH() { // from class: X.0KLC
                                            @Override // X.C0KLH
                                            public final void onComplete() {
                                                xPoiUploadFileMethod6.LJFF(params2, callback2, arrayList9, "shoot");
                                            }

                                            @Override // X.C0KLH
                                            public final void LIZ(C430020Gmr result7) {
                                                boolean zContains;
                                                List<String> second3;
                                                Intrinsics.checkNotNullParameter(result7, "result");
                                                if (result7.LIZJ >= 0 && arrayList8.size() > result7.LIZJ) {
                                                    Pair<List<String>, List<String>> result8 = selectedMaterials.getResult();
                                                    if (result8 != null && (second3 = result8.getSecond()) != null) {
                                                        zContains = second3.contains(arrayList8.get(result7.LIZJ));
                                                    } else {
                                                        zContains = false;
                                                    }
                                                    arrayList9.add(new AlbumFlowItem(result7.LIZLLL, zContains));
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                ArrayList arrayList10 = new ArrayList();
                                ArrayList arrayList11 = new ArrayList();
                                EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                                Pair<List<String>, List<String>> result7 = editorCompileFlowResult.getResult();
                                if (result7 != null && (first = result7.getFirst()) != null) {
                                    Activity activity5 = activity2;
                                    XPoiUploadFileMethod xPoiUploadFileMethod7 = xPoiUploadFileMethod2;
                                    Iterator<T> it5 = first.iterator();
                                    while (it5.hasNext()) {
                                        String strLIZ8 = C453100Hiz.LIZ(activity5, Uri.parse((String) it5.next()));
                                        XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KMX.class);
                                        C0KMX c0kmx3 = (C0KMX) xBaseModelCreateXModel3;
                                        c0kmx3.setId(strLIZ8);
                                        c0kmx3.setMediaType(1);
                                        c0kmx3.setContentSource("shoot");
                                        c0kmx3.setPath(strLIZ8);
                                        arrayList11.add(xBaseModelCreateXModel3);
                                        long j6 = xPoiUploadFileMethod7.e;
                                        Intrinsics.checkNotNull(strLIZ8);
                                        CommentUploadUtils.LJIIIZ(j6, strLIZ8, "camera");
                                    }
                                }
                                arrayList10.addAll(arrayList11);
                                CommentUploadUtils.LJIJ(C0KMW.LIZ(arrayList11), str2, false, null, 12);
                                ArrayList arrayList12 = new ArrayList();
                                Pair<List<String>, List<String>> result8 = editorCompileFlowResult.getResult();
                                if (result8 != null && (second = result8.getSecond()) != null) {
                                    Activity activity6 = activity2;
                                    XPoiUploadFileMethod xPoiUploadFileMethod8 = xPoiUploadFileMethod2;
                                    Iterator<T> it6 = second.iterator();
                                    while (it6.hasNext()) {
                                        String strLIZ9 = C453100Hiz.LIZ(activity6, Uri.parse((String) it6.next()));
                                        XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KMX.class);
                                        C0KMX c0kmx4 = (C0KMX) xBaseModelCreateXModel4;
                                        c0kmx4.setId(strLIZ9);
                                        c0kmx4.setMediaType(2);
                                        c0kmx4.setContentSource("shoot");
                                        c0kmx4.setPath(strLIZ9);
                                        arrayList12.add(xBaseModelCreateXModel4);
                                        long j7 = xPoiUploadFileMethod8.e;
                                        Intrinsics.checkNotNull(strLIZ9);
                                        CommentUploadUtils.LJIIJ(j7, strLIZ9, "camera");
                                    }
                                }
                                arrayList10.addAll(arrayList12);
                                xPoiUploadFileMethod2.LIZJ(str2, arrayList12);
                                XPoiUploadFileMethod.LJ(xPoiUploadFileMethod2, arrayList11, null);
                                C0KMY c0kmy3 = (C0KMY) XBridgeKTXKt.createXModel(C0KMY.class);
                                c0kmy3.setMaterials(arrayList10);
                                c0kmy3.setNeedSave(Boolean.TRUE);
                                C520400KMh.LJIILLIIL(str2, interfaceC520340KMb2, c0kmy3, null, 24);
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, c0kmy3, null, 2, null);
                                return;
                            }
                            if (flowPage == FlowPage.CAMERA && Intrinsics.areEqual(actionTag, "RecordPhotoFlowConfig") && (iFlowResult instanceof RecordPhotoResult)) {
                                final XPoiUploadFileMethod xPoiUploadFileMethod9 = xPoiUploadFileMethod2;
                                final InterfaceC520340KMb params3 = interfaceC520340KMb2;
                                final CompletionBlock<C0KMY> callback3 = completionBlock2;
                                RecordPhotoResult selectedMaterials2 = (RecordPhotoResult) iFlowResult;
                                long j8 = xPoiUploadFileMethod9.e;
                                Intrinsics.checkNotNullParameter(params3, "params");
                                Intrinsics.checkNotNullParameter(callback3, "callback");
                                Intrinsics.checkNotNullParameter(selectedMaterials2, "selectedMaterials");
                                String strLIZ10 = C0KPX.LIZ(xPoiUploadFileMethod9.getContextProviderFactory());
                                if (strLIZ10 != null) {
                                    str4 = strLIZ10;
                                }
                                CommentUploadUtils.LJIIIZ(j8, selectedMaterials2.getLocalPath(), "camera");
                                final ArrayList arrayList13 = new ArrayList();
                                Lazy lazy3 = PoiCommentDraftHelper.LIZ;
                                PoiCommentDraftHelper.LIZ(CollectionsKt__CollectionsJVMKt.listOf(selectedMaterials2.getLocalPath()), PoiImageDownloadHelper.LJI(str4), new C0KLH() { // from class: X.0KLE
                                    @Override // X.C0KLH
                                    public final void onComplete() {
                                        xPoiUploadFileMethod9.LJFF(params3, callback3, arrayList13, "shoot");
                                    }

                                    @Override // X.C0KLH
                                    public final void LIZ(C430020Gmr result9) {
                                        Intrinsics.checkNotNullParameter(result9, "result");
                                        int i2 = result9.LIZJ;
                                        if (i2 >= 0 && 1 > i2) {
                                            arrayList13.add(new AlbumFlowItem(result9.LIZLLL, false));
                                        }
                                    }
                                });
                                return;
                            }
                        }
                        C0KMY c0kmy4 = (C0KMY) XBridgeKTXKt.createXModel(C0KMY.class);
                        c0kmy4.setMaterials(CollectionsKt__CollectionsKt.emptyList());
                        c0kmy4.setNeedSave(Boolean.TRUE);
                        C520400KMh.LJIILLIIL(str2, interfaceC520340KMb2, c0kmy4, null, 24);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, c0kmy4, null, 2, null);
                    }
                });
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    Creation creation2 = creation;
                    CameraComposer camera = creation2.getCamera();
                    if (camera == null) {
                        camera = new CameraComposer(null, null, null, null, null, null, null, null);
                    }
                    IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, currentActivity, camera, CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(590)), creation2.getPublish(), creation2.getBizData(), null, creation2.getFeatureConfig(), creation2.getFlowConfig(), creation2.getAlbum(), null, 512, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1500000_12 aLambdaS6S1500000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS94S1200000_12(aLambdaS6S1500000_12.s0, (String) aLambdaS6S1500000_12.l2, (HashMap<String, Map<String, String>>) aLambdaS6S1500000_12.l1, (Ref.ObjectRef<Map<PassDataType, ComposerPassData>>) 5)));
        creation.setCamera(CreationDslKt.camera(AFLambdaS362S0000000_9.get$arr$(89)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS485S0200000_12((C530890KlA) aLambdaS6S1500000_12.l3, (EnableMode) aLambdaS6S1500000_12.l4, 59)));
        creation.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS485S0200000_12((C500180Jcj) aLambdaS6S1500000_12.l5, (C530890KlA) aLambdaS6S1500000_12.l3, 62)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S1500000_12 aLambdaS6S1500000_12, Object obj) {
        Double dFirstOrNull;
        double[] dArr = (double[]) obj;
        ((Disposable) aLambdaS6S1500000_12.l1).dispose();
        Double dLastOrNull = null;
        if (dArr != null) {
            dFirstOrNull = ArraysKt___ArraysKt.firstOrNull(dArr);
            dLastOrNull = ArraysKt___ArraysKt.lastOrNull(dArr);
        } else {
            dFirstOrNull = null;
        }
        boolean zLIZ = C15MR.LIZ(dFirstOrNull, dLastOrNull);
        if (((Ref.BooleanRef) aLambdaS6S1500000_12.l2).element) {
            if (zLIZ) {
                PoiImageUploadHelper.LIZIZ = dFirstOrNull;
                PoiImageUploadHelper.LIZJ = dLastOrNull;
            }
        } else if (zLIZ) {
            C0KNN c0knn = (C0KNN) aLambdaS6S1500000_12.l5;
            c0knn.LIZLLL = dFirstOrNull;
            c0knn.LJ = dLastOrNull;
            PoiImageUploadHelper.LIZ(c0knn, aLambdaS6S1500000_12.s0, (AVPublishInfo) aLambdaS6S1500000_12.l4, true, (Function0) aLambdaS6S1500000_12.l3);
        } else {
            PoiImageUploadHelper.LIZ((C0KNN) aLambdaS6S1500000_12.l5, aLambdaS6S1500000_12.s0, (AVPublishInfo) aLambdaS6S1500000_12.l4, true, (Function0) aLambdaS6S1500000_12.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS6S1500000_12 aLambdaS6S1500000_12, Object obj) {
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setLandingBack(false);
        it.setDisableSaveLocal(true);
        Mob mob = it.getMob();
        if (mob != null) {
            String enterFrom = ((ShareDataInput) aLambdaS6S1500000_12.l3).getBizData().getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            mob.setEnterFrom(enterFrom);
        }
        ((ShareDataOutput) aLambdaS6S1500000_12.l4).setStoryModel((ShareVideoToStoryModel) aLambdaS6S1500000_12.l5);
        ShareDataOutput shareDataOutput = (ShareDataOutput) aLambdaS6S1500000_12.l4;
        ComposerContainer composerContainer = new ComposerContainer();
        composerContainer.setComposer(it);
        shareDataOutput.setComposer(composerContainer);
        C0LAA.LIZIZ(((Aweme) aLambdaS6S1500000_12.l1).getAid(), aLambdaS6S1500000_12.s0, "DataProcessTask", "[done]", false);
        ((C0R93) aLambdaS6S1500000_12.l2).LIZIZ(null, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1500000_12(Disposable disposable, Disposable disposable2, Ref.BooleanRef booleanRef, C0KNN c0knn, String str, AVPublishInfo aVPublishInfo, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = disposable;
        this.l2 = disposable2;
        this.l5 = booleanRef;
        this.s0 = c0knn;
        this.l4 = str;
        this.l3 = aVPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1500000_12(Activity activity, Activity activity2, XPoiUploadFileMethod xPoiUploadFileMethod, String str, InterfaceC520340KMb interfaceC520340KMb, CompletionBlock<C0KMY> completionBlock, Creation creation) {
        super(1);
        this.$t = creation;
        this.l2 = activity;
        this.l5 = activity2;
        this.s0 = xPoiUploadFileMethod;
        this.l4 = str;
        this.l1 = interfaceC520340KMb;
        this.l3 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1500000_12(AIEmojiComposeActivity aIEmojiComposeActivity, AIEmojiComposeActivity aIEmojiComposeActivity2, String str, List<String> list, AIEmojiRouteParam aIEmojiRouteParam, PublishNoLandingStack publishNoLandingStack, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = aIEmojiComposeActivity;
        this.s0 = aIEmojiComposeActivity2;
        this.l4 = str;
        this.l1 = list;
        this.l5 = aIEmojiRouteParam;
        this.l3 = publishNoLandingStack;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1500000_12(String str, String str2, HashMap<String, Map<String, String>> map, Ref.ObjectRef<Map<PassDataType, ComposerPassData>> objectRef, C530890KlA c530890KlA, EnableMode enableMode, C500180Jcj c500180Jcj) {
        super(1);
        this.$t = c500180Jcj;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = map;
        this.l3 = objectRef;
        this.l4 = c530890KlA;
        this.l5 = enableMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1500000_12(ShareDataInput shareDataInput, ShareDataOutput shareDataOutput, ShareVideoToStoryModel shareVideoToStoryModel, Aweme aweme, String str, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.l3 = shareDataInput;
        this.l4 = shareDataOutput;
        this.l5 = shareVideoToStoryModel;
        this.l1 = aweme;
        this.s0 = str;
        this.l2 = c0r93;
    }
}
