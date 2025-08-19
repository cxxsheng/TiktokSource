package kotlin.jvm.internal;

import X.C0KNN;
import X.C0LL5;
import X.C1776250wDM;
import X.C1G59;
import X.C438810H2m;
import X.C500180Jcj;
import X.C518030KDe;
import X.C542480L9f;
import X.C701690RXo;
import X.C702560RaN;
import X.C721060SAb;
import X.C750130TNw;
import X.ExecutorC438800H2l;
import X.InterfaceC500140Jcf;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.VideoMedia;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.services.social.VideoEditGenerateInfo;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.DefaultVideoSizeProvider;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$mobStreamDownloadMonitor$1;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS17S1400000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS17S1400000_12 aLambdaS17S1400000_12, Object obj) {
        ((Ref.BooleanRef) aLambdaS17S1400000_12.l1).element = true;
        PoiImageUploadHelper.LIZ((C0KNN) aLambdaS17S1400000_12.l4, aLambdaS17S1400000_12.s0, (AVPublishInfo) aLambdaS17S1400000_12.l3, true, (Function0) aLambdaS17S1400000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1400000_12 aLambdaS17S1400000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Context context = (Context) aLambdaS17S1400000_12.l1;
        String str = aLambdaS17S1400000_12.s0;
        final Creation creation = (Creation) aLambdaS17S1400000_12.l2;
        final C500180Jcj c500180Jcj = (C500180Jcj) aLambdaS17S1400000_12.l4;
        final InterfaceC500140Jcf interfaceC500140Jcf = (InterfaceC500140Jcf) aLambdaS17S1400000_12.l3;
        execute.asyncService(context, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileNewHandler$startNewAlbum$2$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final C500180Jcj c500180Jcj2 = c500180Jcj;
                final InterfaceC500140Jcf interfaceC500140Jcf2 = interfaceC500140Jcf;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0Jg9
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "HostUploadMultiFileNewHandler.callback";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str2, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        List<String> second;
                        List<String> first;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        String str3 = null;
                        if (z) {
                            if (flowPage == FlowPage.ALBUM) {
                                getClass();
                                if (Intrinsics.areEqual(actionTag, "ECCommentFlowControlNextService") && (iFlowResult instanceof IMAlbumFlowResult)) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (AlbumFlowItem albumFlowItem : ((IMAlbumFlowResult) iFlowResult).getResult()) {
                                        if (albumFlowItem.isVideo()) {
                                            arrayList2.add(albumFlowItem.getUri());
                                        } else {
                                            arrayList.add(albumFlowItem.getUri());
                                        }
                                    }
                                    ((C530820Kl3) interfaceC500140Jcf2).LIZ(arrayList, arrayList2, null, mediaSource);
                                }
                            }
                            if (flowPage == FlowPage.EDITOR) {
                                getClass();
                                if (Intrinsics.areEqual(actionTag, "EditorCompileAndClosePageFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = new ArrayList();
                                    EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                                    Pair<List<String>, List<String>> result = editorCompileFlowResult.getResult();
                                    if (result != null && (first = result.getFirst()) != null) {
                                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(first, 10));
                                        Iterator<T> it = first.iterator();
                                        while (it.hasNext()) {
                                            arrayList5.add(Boolean.valueOf(arrayList3.add(it.next())));
                                        }
                                    }
                                    Pair<List<String>, List<String>> result2 = editorCompileFlowResult.getResult();
                                    if (result2 != null && (second = result2.getSecond()) != null) {
                                        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(second, 10));
                                        Iterator<T> it2 = second.iterator();
                                        while (it2.hasNext()) {
                                            arrayList6.add(Boolean.valueOf(arrayList4.add(it2.next())));
                                        }
                                    }
                                    String musicId = editorCompileFlowResult.getMusicId();
                                    if (musicId != null) {
                                        str3 = musicId;
                                    }
                                    ((C530820Kl3) interfaceC500140Jcf2).LIZ(arrayList3, arrayList4, str3, mediaSource);
                                }
                            }
                        }
                    }
                });
                Context context2 = context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                CameraComposer camera = creation.getCamera();
                Intrinsics.checkNotNull(camera);
                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, (Activity) context2, camera, CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(222)), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, CameraPositionConfigMaxFrameSize.DEFAULT, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1400000_12 aLambdaS17S1400000_12, Object obj) {
        IExternalService toolService = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(toolService, "toolService");
        final String str = aLambdaS17S1400000_12.s0;
        final JSONObject jSONObject = (JSONObject) aLambdaS17S1400000_12.l3;
        final Context context = (Context) aLambdaS17S1400000_12.l1;
        final JSONObject jSONObject2 = (JSONObject) aLambdaS17S1400000_12.l4;
        final BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS17S1400000_12.l2;
        toolService.asyncService("enterprise_service_center", new IExternalService.ServiceLoadCallback() { // from class: X.0RkE
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) throws JSONException {
                Intrinsics.checkNotNullParameter(service, "service");
                EditConfig.Builder builder = new EditConfig.Builder();
                VideoMedia videoMedia = new VideoMedia(str);
                JSONObject jSONObject3 = jSONObject;
                Bundle bundle = new Bundle();
                bundle.putString("cc_vid", jSONObject3.optString("vid"));
                bundle.putBoolean("edit_publish_session_end_together", true);
                videoMedia.setExtraBundle(bundle);
                builder.mediaInfo(videoMedia);
                builder.creationId(UUID.randomUUID().toString());
                builder.shootWay("enterprise_service_center");
                String strOptString = jSONObject.optString("nickname");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                builder.nickname(strOptString);
                String strOptString2 = jSONObject.optString("usernnumber");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                builder.usernumber(strOptString2);
                service.uiService().editService().startEdit(context, builder.build());
                jSONObject2.put("code", 1);
                BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                if (iReturn2 != null) {
                    iReturn2.onRawSuccess(jSONObject2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S1400000_12 aLambdaS17S1400000_12, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ExecutorC438800H2l executorC438800H2l = C438810H2m.LIZ;
        final File file = (File) aLambdaS17S1400000_12.l1;
        final PoiCommentImage poiCommentImage = (PoiCommentImage) aLambdaS17S1400000_12.l3;
        final AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS17S1400000_12.l4;
        final String str = aLambdaS17S1400000_12.s0;
        final Function1 function1 = (Function1) aLambdaS17S1400000_12.l2;
        executorC438800H2l.execute(new Runnable() { // from class: X.0Jh2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (file.exists() && zBooleanValue) {
                    PoiContentSetting.LIZ.getClass();
                    if (PoiContentSetting.LIZLLL()) {
                        String id = poiCommentImage.getId();
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        PoiImageDownloadHelper.LJIIL(id, absolutePath, "", aVPublishInfo, null);
                        String absolutePath2 = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                        PoiImageDownloadHelper.LJIIIZ(poiCommentImage.getIndex(), absolutePath2, "", poiCommentImage.getId(), poiCommentImage.getUri(), str, null);
                    } else {
                        final String absolutePath3 = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                        final String id2 = poiCommentImage.getId();
                        final String uri = poiCommentImage.getUri();
                        final int index = poiCommentImage.getIndex();
                        final AVPublishInfo publishInfo = aVPublishInfo;
                        final String containerId = str;
                        Intrinsics.checkNotNullParameter(id2, "id");
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
                        Intrinsics.checkNotNullParameter(containerId, "containerId");
                        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new Function1<IExternalService, Task<Unit>>() { // from class: com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper$startCompressDownloadedImage$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Task<Unit> invoke(IExternalService iExternalService) {
                                IExternalService execute = iExternalService;
                                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                                Task taskWhenAllResult = Task.whenAllResult(ILocalLifeService.DefaultImpls.getCompressAndGetBase64Tasks$default(execute.localLifeService(), CollectionsKt__CollectionsKt.arrayListOf(absolutePath3), 0, 0, 6, null));
                                if (taskWhenAllResult != null) {
                                    final String str2 = id2;
                                    final String str3 = absolutePath3;
                                    final AVPublishInfo aVPublishInfo2 = publishInfo;
                                    final String str4 = uri;
                                    final int i = index;
                                    final String str5 = containerId;
                                    return taskWhenAllResult.continueWith(new Continuation() { // from class: X.0HF1
                                        @Override // bolts.Continuation
                                        public final Object then(Task task) {
                                            Object objCreateFailure;
                                            List<String> list = (List) task.getResult();
                                            if (list != null) {
                                                final String str6 = str2;
                                                final String str7 = str3;
                                                final AVPublishInfo aVPublishInfo3 = aVPublishInfo2;
                                                final String str8 = str4;
                                                final int i2 = i;
                                                final String str9 = str5;
                                                for (final String str10 : list) {
                                                    try {
                                                        C438810H2m.LIZ.execute(new Runnable() { // from class: X.0Jh3
                                                            public CallbackRunnable _d_p;

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                PoiImageDownloadHelper.LJIIL(str6, str7, str10, aVPublishInfo3, null);
                                                                PoiImageDownloadHelper.LJIIIZ(i2, str7, str10, str6, str8, str9, null);
                                                            }
                                                        });
                                                        objCreateFailure = Unit.INSTANCE;
                                                        Result.m1866constructorimpl(objCreateFailure);
                                                    } catch (Throwable th) {
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.PoiImageDownloadHelper$startCompressDownloadedImage$1$1", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                                                        objCreateFailure = ResultKt.createFailure(th);
                                                        Result.m1866constructorimpl(objCreateFailure);
                                                    }
                                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                                    if (thM1869exceptionOrNullimpl != null) {
                                                        CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                            return null;
                                        }
                                    });
                                }
                                return null;
                            }
                        });
                    }
                    function1.invoke(Boolean.TRUE);
                    return;
                }
                PoiImageDownloadHelper.LJIIIIZZ(poiCommentImage.getId(), poiCommentImage.getIndex(), aVPublishInfo, str);
                function1.invoke(Boolean.FALSE);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS17S1400000_12 aLambdaS17S1400000_12, Object obj) {
        String str;
        C518030KDe c518030KDe;
        Integer num = (Integer) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasOnError status:");
        sb.append(num);
        sb.append(" stream download error : ");
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = (VEFileDownloadListenerWrapper) aLambdaS17S1400000_12.l2;
        if (vEFileDownloadListenerWrapper != null && (c518030KDe = vEFileDownloadListenerWrapper.LJII) != null) {
            str = c518030KDe.LIZLLL;
        } else {
            str = null;
        }
        sb.append(str);
        C1G59.LJIILJJIL(c1776250wDM, "doCloudCompilerAndSilentPublish", StringBuilderCache.release(sb));
        if (num != null && num.intValue() == 1) {
            Function2 function2 = (Function2) aLambdaS17S1400000_12.l3;
            if (function2 != null) {
                function2.invoke("-1111", "-1111");
            }
            VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2 = (VEFileDownloadListenerWrapper) aLambdaS17S1400000_12.l2;
            Intrinsics.checkNotNull(vEFileDownloadListenerWrapper2);
            MutableLiveData<Integer> mutableLiveData = vEFileDownloadListenerWrapper2.LJFF;
            ComponentCallbacks2 componentCallbacks2 = (Activity) aLambdaS17S1400000_12.l1;
            Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.removeObservers((LifecycleOwner) componentCallbacks2);
            VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper3 = (VEFileDownloadListenerWrapper) aLambdaS17S1400000_12.l2;
            Intrinsics.checkNotNull(vEFileDownloadListenerWrapper3);
            MutableLiveData<Integer> mutableLiveData2 = vEFileDownloadListenerWrapper3.LJI;
            ComponentCallbacks2 componentCallbacks22 = (Activity) aLambdaS17S1400000_12.l1;
            Intrinsics.checkNotNull(componentCallbacks22, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData2.removeObservers((LifecycleOwner) componentCallbacks22);
            C542480L9f.LIZIZ(aLambdaS17S1400000_12.s0);
            ((VideoComposerServiceImpl) aLambdaS17S1400000_12.l4).getClass();
            CreativeMonitorExperiment.LJII("share_to_story_stream_download_monitor", new VideoComposerServiceImpl$mobStreamDownloadMonitor$1(false, 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS17S1400000_12 aLambdaS17S1400000_12, Object obj) {
        if (((Throwable) obj) == null && ((InfiniPackData) aLambdaS17S1400000_12.l3).getSyntheticData().getShareMsgOutputPath().get(aLambdaS17S1400000_12.s0) != null) {
            ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===> latest compile job result got, key: ");
            sb.append(aLambdaS17S1400000_12.s0);
            C1G59.LIZLLL(sendMsg, "infini_send_msg", StringBuilderCache.release(sb));
            kotlin.coroutines.Continuation continuation = (kotlin.coroutines.Continuation) aLambdaS17S1400000_12.l1;
            String str = ((InfiniPackData) aLambdaS17S1400000_12.l3).getSyntheticData().getShareMsgOutputPath().get(aLambdaS17S1400000_12.s0);
            Intrinsics.checkNotNull(str);
            Result.m1866constructorimpl(str);
            continuation.resumeWith(str);
        } else {
            ToolsLogBusiness.SendMsg sendMsg2 = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("===> latest compile job failed, retry this compile job, key: ");
            sb2.append(aLambdaS17S1400000_12.s0);
            C1G59.LIZLLL(sendMsg2, "infini_send_msg", StringBuilderCache.release(sb2));
            ShareMsgTask.r.put(aLambdaS17S1400000_12.s0, ((ShareMsgTask) aLambdaS17S1400000_12.l4).LJIIL((CreationData) aLambdaS17S1400000_12.l2, (InfiniPackData) aLambdaS17S1400000_12.l3, aLambdaS17S1400000_12.s0, (kotlin.coroutines.Continuation) aLambdaS17S1400000_12.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS17S1400000_12 aLambdaS17S1400000_12, Object obj) {
        List<String> arrayList;
        String imagePath;
        String path;
        VideoEditGenerateInfo it = (VideoEditGenerateInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS17S1400000_12.s0;
        ISocialVideoEditGenerator iSocialVideoEditGenerator = (ISocialVideoEditGenerator) aLambdaS17S1400000_12.l1;
        String originImgUri = ((StoryPublishInfo) aLambdaS17S1400000_12.l2).getOriginImgUri();
        String str2 = "";
        if (originImgUri == null) {
            originImgUri = "";
        }
        String path2 = null;
        Intent intentLJFF = C0LL5.LJFF(str, iSocialVideoEditGenerator, originImgUri, null);
        C0LL5.LJ(intentLJFF, it.getStickerList());
        ChallengeCenter challengeCenter = it.getChallengeCenter();
        Intrinsics.checkNotNullParameter(intentLJFF, "<this>");
        Intrinsics.checkNotNullParameter(challengeCenter, "challengeCenter");
        EditChallengeModel editChallengeModel = new EditChallengeModel();
        editChallengeModel.setChallengeCenter(challengeCenter);
        C702560RaN.LJIJJ(intentLJFF, editChallengeModel);
        C0LL5.LIZJ(intentLJFF, it.getMusic());
        C0LL5.LIZLLL(intentLJFF, it.getMusic(), (StoryPublishInfo) aLambdaS17S1400000_12.l2, (ISocialVideoEditGenerator) aLambdaS17S1400000_12.l1);
        C0LL5.LIZJ(intentLJFF, it.getMusic());
        C0LL5.LIZIZ(intentLJFF, it.getCanvasVideoData(), (Pair) aLambdaS17S1400000_12.l3);
        VideoPublishEditModel videoPublishEditModelLJII = C750130TNw.LJII(intentLJFF);
        StoryServiceImpl storyServiceImpl = (StoryServiceImpl) aLambdaS17S1400000_12.l4;
        videoPublishEditModelLJII.setMainBusinessData(it.getMainBusinessData());
        PublishModel publishModel = videoPublishEditModelLJII.getPublishModel();
        List<String> hashTagTextList = it.getHashTagTextList();
        if (hashTagTextList == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) hashTagTextList)) == null) {
            arrayList = new ArrayList<>();
        }
        publishModel.setHashtagTextList(arrayList);
        Intrinsics.checkNotNull(videoPublishEditModelLJII);
        DefaultVideoSizeProvider defaultVideoSizeProvider = new DefaultVideoSizeProvider(videoPublishEditModelLJII);
        videoPublishEditModelLJII.mVideoCanvasHeight = defaultVideoSizeProvider.getCanvasVideoHeight();
        videoPublishEditModelLJII.mVideoCanvasWidth = defaultVideoSizeProvider.getCanvasVideoWidth();
        if (it.getMusic() != null) {
            Music music = it.getMusic();
            if (music != null) {
                path = music.getPath();
            } else {
                path = null;
            }
            if (!TextUtils.isEmpty(path)) {
                Music music2 = it.getMusic();
                if (music2 != null) {
                    path2 = music2.getPath();
                }
                if (new File(path2).exists()) {
                    AVMusic aVMusic = C701690RXo.LJ().LIZ;
                    storyServiceImpl.getClass();
                    if (aVMusic != null) {
                        videoPublishEditModelLJII.setMusicPath(aVMusic.path);
                        videoPublishEditModelLJII.musicId = aVMusic.getMusicId();
                        videoPublishEditModelLJII.mMusicStart = 0;
                        videoPublishEditModelLJII.mMusicEnd = 10000;
                        videoPublishEditModelLJII.getEditMusicModel().setEnableMusicLoop(true);
                        videoPublishEditModelLJII.getEditMusicModel().setSelectedFrom(videoPublishEditModelLJII.getMusicOrigin());
                        videoPublishEditModelLJII.getEditMusicModel().setOriginalSound(aVMusic.isOriginalSound());
                        videoPublishEditModelLJII.mCurMusicLength = C721060SAb.LIZ(C701690RXo.LJ().LIZ, videoPublishEditModelLJII.getMusicPath());
                        videoPublishEditModelLJII.musicVolume = 1.0f;
                    }
                }
            }
        }
        StaticImageVideoContext staticImageVideoContext = videoPublishEditModelLJII.getStaticImageVideoContext();
        if (staticImageVideoContext != null && (imagePath = staticImageVideoContext.getImagePath()) != null) {
            str2 = imagePath;
        }
        videoPublishEditModelLJII.setVideoCoverPath(str2);
        return videoPublishEditModelLJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1400000_12(VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper, VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2, Function2<? super String, ? super String, Unit> function2, Activity activity, String str, VideoComposerServiceImpl videoComposerServiceImpl) {
        super(1);
        this.$t = videoComposerServiceImpl;
        this.l2 = vEFileDownloadListenerWrapper;
        this.l3 = vEFileDownloadListenerWrapper2;
        this.l1 = function2;
        this.s0 = activity;
        this.l4 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1400000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, C0KNN c0knn, String str, AVPublishInfo aVPublishInfo, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = booleanRef;
        this.l4 = booleanRef2;
        this.s0 = c0knn;
        this.l3 = str;
        this.l2 = aVPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1400000_12(File file, File file2, PoiCommentImage poiCommentImage, AVPublishInfo aVPublishInfo, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = file;
        this.l3 = file2;
        this.l4 = poiCommentImage;
        this.s0 = aVPublishInfo;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1400000_12(String str, JSONObject jSONObject, Context context, JSONObject jSONObject2, BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = jSONObject;
        this.l1 = context;
        this.l4 = jSONObject2;
        this.l2 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1400000_12(InfiniPackData infiniPackData, InfiniPackData infiniPackData2, String str, kotlin.coroutines.Continuation<? super String> continuation, ShareMsgTask shareMsgTask, CreationData creationData) {
        super(1);
        this.$t = creationData;
        this.l3 = infiniPackData;
        this.s0 = infiniPackData2;
        this.l1 = str;
        this.l4 = continuation;
        this.l2 = shareMsgTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1400000_12(Context context, String str, Creation creation, C500180Jcj c500180Jcj, InterfaceC500140Jcf interfaceC500140Jcf, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = creation;
        this.l4 = c500180Jcj;
        this.l3 = interfaceC500140Jcf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1400000_12(String str, String str2, ISocialVideoEditGenerator iSocialVideoEditGenerator, StoryPublishInfo storyPublishInfo, Pair<Integer, Integer> pair, StoryServiceImpl storyServiceImpl) {
        super(1);
        this.$t = storyServiceImpl;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = iSocialVideoEditGenerator;
        this.l3 = storyPublishInfo;
        this.l4 = pair;
    }
}
