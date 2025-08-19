package com.ss.android.ugc.aweme.social;

import X.C0LCE;
import X.C0LKW;
import X.C2268221DjV;
import X.C424410Gdo;
import X.C424420Gdp;
import X.C432130GqG;
import X.C701980RYr;
import X.C761880Tnr;
import X.InterfaceC753170TZo;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter;
import com.ss.android.ugc.aweme.social.log.ComposerLogUtils;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.DownloadInfo;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.EditType;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.importmodel.Import;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS77S0210000_9;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startEditorWithCreation$3", f = "ComposerServiceImpl.kt", i = {0, 0}, l = {1718}, m = "invokeSuspend", n = {"$this$launch", "configParser"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$startEditorWithCreation$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ long $curTime;
    public final /* synthetic */ boolean $onlyForIntent;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$startEditorWithCreation$3(boolean z, Creation creation, ComposerServiceImpl composerServiceImpl, Activity activity, long j, Continuation<? super ComposerServiceImpl$startEditorWithCreation$3> continuation) {
        super(2, continuation);
        this.$onlyForIntent = z;
        this.$creation = creation;
        this.this$0 = composerServiceImpl;
        this.$activity = activity;
        this.$curTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerServiceImpl$startEditorWithCreation$3 composerServiceImpl$startEditorWithCreation$3 = new ComposerServiceImpl$startEditorWithCreation$3(this.$onlyForIntent, this.$creation, this.this$0, this.$activity, this.$curTime, continuation);
        composerServiceImpl$startEditorWithCreation$3.L$0 = obj;
        return composerServiceImpl$startEditorWithCreation$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        InfiniComposerConfigParser infiniComposerConfigParser;
        EditorComposer infiniEditor;
        List<EditorInstance> instances;
        String callbackBusinessId;
        EditCallback editCallback;
        String callbackBusinessId2;
        Creation composerCreationData;
        Callback callback;
        EditCallback editCallback2;
        BizDataCompat bizDataCompat;
        String shootWay;
        String reactId;
        EditComposerBasicInfo basicInfo;
        EditType editType;
        boolean z;
        String reactId2;
        String reactId3;
        InfiniComposer infiniComposer;
        String reactId4;
        InfiniComposer infiniComposer2;
        String creationId;
        EditorComposerCompat editorComposerCompat;
        String creationId2;
        EditorComposerCompat editorComposerCompat2;
        String enterFrom;
        Callback callback2;
        String callbackBusinessId3;
        BizDataCompat bizDataCompat2;
        EditCallback editCallback3;
        Callback callback3;
        EditCallback editCallback4;
        EditCallback editCallback5;
        BizDataCompat bizDataCompat3;
        DownloadInfo downloadVideoInfo;
        EditComposerCompat editor;
        Import r5;
        String reactId5;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                infiniComposerConfigParser = (InfiniComposerConfigParser) this.L$1;
                obj2 = this.L$0;
                ResultKt.throwOnFailure(objLIZ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            obj2 = this.L$0;
            if (!this.$onlyForIntent && (infiniEditor = this.$creation.getInfiniEditor()) != null && (instances = infiniEditor.getInstances()) != null && (!(instances instanceof Collection) || !instances.isEmpty())) {
                Iterator<T> it = instances.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    EditorResource resource = ((EditorInstance) it.next()).getResource();
                    if (resource != null && Intrinsics.areEqual(resource.isLocal(), Boxing.boxBoolean(false))) {
                        ComposerServiceImpl composerServiceImpl = this.this$0;
                        composerServiceImpl.LIZLLL = true;
                        composerServiceImpl.LJ = false;
                        MapModeKtxKt.runOnUiThread(obj2, 500L, new ALambdaS843S0100000_12(composerServiceImpl, 314));
                        break;
                    }
                }
            }
            infiniComposerConfigParser = new InfiniComposerConfigParser(this.$activity, this.$creation);
            this.L$0 = obj2;
            this.L$1 = infiniComposerConfigParser;
            this.label = 1;
            objLIZ = infiniComposerConfigParser.LIZ(true, false, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Intent intent = (Intent) objLIZ;
        String shootWay2 = null;
        if (intent == null) {
            boolean z2 = this.$onlyForIntent;
            Creation creation = this.$creation;
            long j = this.$curTime;
            ComposerServiceImpl composerServiceImpl2 = this.this$0;
            Activity activity = this.$activity;
            ToolsLogUtil.e(ToolsLogBusiness.ComposerScheme.LIZIZ, "start editor intent is null");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ComposerServiceImpl$startEditorWithCreation$3$intent$1$1(creation, null), 3, null);
            MapModeKtxKt.runOnUiThread(obj2, 0L, new ALambdaS77S0210000_9(composerServiceImpl2, z2, activity, 0));
            if (!z2) {
                ComposerMobUtilKt.LIZ("editor", creation, 0, "parse editor intent null", System.currentTimeMillis() - j);
                BizData bizData = creation.getBizData();
                if (bizData != null && (reactId5 = bizData.getReactId()) != null) {
                    composerServiceImpl2.getClass();
                    ComposerServiceImpl.LJIILL(reactId5, false);
                }
            }
            return Unit.INSTANCE;
        }
        infiniComposerConfigParser.getClass();
        EditComposerCompat editor2 = infiniComposerConfigParser.LIZIZ.getEditor();
        if (editor2 != null && (downloadVideoInfo = editor2.getDownloadVideoInfo()) != null && !TextUtils.isEmpty(downloadVideoInfo.getUrl()) && (editor = infiniComposerConfigParser.LIZIZ.getEditor()) != null && editor.getImport() != null) {
            EditComposerCompat editor3 = infiniComposerConfigParser.LIZIZ.getEditor();
            if (editor3 != null) {
                r5 = editor3.getImport();
            } else {
                r5 = null;
            }
            Intrinsics.checkNotNull(r5);
            String path = r5.getContents().get(0).getPath();
            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path);
            Intrinsics.checkNotNull(videoFileInfo);
            VideoFileInfo videoFileInfoLJIIJ = EditPageModelExtension.LJIIJ(videoFileInfo);
            Intrinsics.checkNotNull(videoFileInfoLJIIJ);
            EditVideoSegment editVideoSegment = new EditVideoSegment(path, null, videoFileInfoLJIIJ);
            editVideoSegment.setVideoCutInfo(new VideoCutInfo(0L, editVideoSegment.getVideoFileInfo().getDuration(), 1.0f, 0));
            ArrayList arrayList = new ArrayList();
            arrayList.add(editVideoSegment);
            EditPreviewInfo editPreviewInfoLIZ = new C701980RYr(C2268221DjV.LIZ().LJIJJ().getVideoWidth(), C2268221DjV.LIZ().LJIJJ().getVideoHeight(), 12).LIZ(arrayList);
            Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
        }
        IExternalService.Companion companion = IExternalService.Companion;
        ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().callbackService();
        BizData bizData2 = this.$creation.getBizData();
        if ((bizData2 instanceof BizDataCompat) && (bizDataCompat3 = (BizDataCompat) bizData2) != null) {
            callbackBusinessId = bizDataCompat3.getCallbackBusinessId();
        } else {
            callbackBusinessId = null;
        }
        Callback callback4 = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
        if (callback4 != null && (editCallback5 = callback4.getEditCallback()) != null) {
            editCallback5.onIntentAction(intent);
        }
        Callback callback5 = this.$creation.getCallback();
        if (callback5 != null && (editCallback4 = callback5.getEditCallback()) != null) {
            editCallback4.onIntentAction(intent);
        }
        if (this.$onlyForIntent) {
            return Unit.INSTANCE;
        }
        if (this.this$0.LJ) {
            ToolsLogUtil.d(ToolsLogBusiness.ComposerScheme.LIZIZ, "start editor user canceled");
            this.this$0.LJ = false;
            return Unit.INSTANCE;
        }
        Activity activity2 = this.$activity;
        Creation creation2 = this.$creation;
        long j2 = this.$curTime;
        Creation composerCreationData2 = IntentExtKt.getComposerCreationData(intent);
        if (composerCreationData2 != null && (callback3 = composerCreationData2.getCallback()) != null) {
            editCallback = callback3.getEditCallback();
        } else {
            editCallback = null;
        }
        Callback callback6 = creation2.getCallback();
        if (callback6 == null || (editCallback3 = callback6.getEditCallback()) == null || !editCallback3.isRemainInIntent()) {
            ICallbackService iCallbackServiceCallbackService2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().callbackService();
            BizData bizData3 = creation2.getBizData();
            if ((bizData3 instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData3) != null) {
                callbackBusinessId2 = bizDataCompat.getCallbackBusinessId();
            } else {
                callbackBusinessId2 = null;
            }
            Callback callback7 = iCallbackServiceCallbackService2.getCallback(callbackBusinessId2);
            if ((callback7 == null || (editCallback2 = callback7.getEditCallback()) == null || !editCallback2.isRemainInIntent()) && (composerCreationData = IntentExtKt.getComposerCreationData(intent)) != null && (callback = composerCreationData.getCallback()) != null) {
                callback.setEditCallback(null);
            }
        }
        if (editCallback == null && ((callback2 = creation2.getCallback()) == null || (editCallback = callback2.getEditCallback()) == null)) {
            ICallbackService iCallbackServiceCallbackService3 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().callbackService();
            BizData bizData4 = creation2.getBizData();
            if ((bizData4 instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData4) != null) {
                callbackBusinessId3 = bizDataCompat2.getCallbackBusinessId();
            } else {
                callbackBusinessId3 = null;
            }
            Callback callback8 = iCallbackServiceCallbackService3.getCallback(callbackBusinessId3);
            if (callback8 != null) {
                editCallback = callback8.getEditCallback();
            } else {
                editCallback = null;
            }
        }
        String stringExtra = intent.getStringExtra("creation_id");
        BizData bizData5 = creation2.getBizData();
        String str = "composer";
        if (bizData5 == null || (shootWay = bizData5.getShootWay()) == null) {
            shootWay = "composer";
        }
        BizData bizData6 = creation2.getBizData();
        if (bizData6 != null && (enterFrom = bizData6.getEnterFrom()) != null) {
            str = enterFrom;
        }
        C424420Gdp.LIZ = new C424410Gdo(shootWay, stringExtra, str);
        DataConfig dataConfig = creation2.getDataConfig();
        if (dataConfig != null && dataConfig.getMvData() != null && creation2.getTmpResource().getTemplateModel() != null) {
            new InfiniMvDataRouter(activity2, intent, creation2).LIZLLL();
            z = true;
        } else if (intent.hasExtra("infini_composer")) {
            Serializable serializableExtra = intent.getSerializableExtra("infini_composer");
            if ((serializableExtra instanceof InfiniComposer) && (infiniComposer2 = (InfiniComposer) serializableExtra) != null) {
                if (CreationModelExperiment.LIZ() && stringExtra != null && stringExtra.length() != 0) {
                    C761880Tnr.LIZ().LIZJ(stringExtra, new ComposerServiceImpl$navToEdit$1$1(infiniComposerConfigParser, infiniComposer2, intent, null));
                    int intExtra = intent.getIntExtra("extra_request_code", -1);
                    EditorComposer infiniEditor2 = creation2.getInfiniEditor();
                    if ((infiniEditor2 instanceof EditorComposerCompat) && (editorComposerCompat2 = (EditorComposerCompat) infiniEditor2) != null && Intrinsics.areEqual(editorComposerCompat2.getAllowRecreate(), Boolean.TRUE)) {
                        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                        infiniComposer2.getEnterEditType();
                        interfaceC753170TZoLJJIIJ.LJJIL(activity2, stringExtra, infiniComposer2.getFirstFrameStartTime(), Integer.valueOf(intExtra));
                    } else {
                        InterfaceC753170TZo interfaceC753170TZoLJJIIJ2 = C2268221DjV.LIZ().LJJIIJ();
                        infiniComposer2.getEnterEditType();
                        interfaceC753170TZoLJJIIJ2.LJJJIL(activity2, stringExtra, infiniComposer2.getFirstFrameStartTime(), Integer.valueOf(intExtra));
                    }
                    ComposerLogUtils.LogText logTextLIZ = ComposerLogUtils.LIZ(new ComposerLogUtils(), true, null, 6);
                    ComposerLogUtils.ComposerStage composerStage = ComposerLogUtils.ComposerStage.EDITOR;
                    BizData bizData7 = creation2.getBizData();
                    if (bizData7 != null) {
                        creationId2 = bizData7.getCreationId();
                    } else {
                        creationId2 = null;
                    }
                    BizData bizData8 = creation2.getBizData();
                    if (bizData8 != null) {
                        shootWay2 = bizData8.getShootWay();
                    }
                    C0LCE.LIZ(logTextLIZ, composerStage, creationId2, shootWay2);
                } else {
                    CreationData creationDataLIZJ = InfiniComposerConfigParser.LIZJ(intent, infiniComposer2);
                    EditorComposer infiniEditor3 = creation2.getInfiniEditor();
                    if ((infiniEditor3 instanceof EditorComposerCompat) && (editorComposerCompat = (EditorComposerCompat) infiniEditor3) != null && Intrinsics.areEqual(editorComposerCompat.getAllowRecreate(), Boolean.TRUE)) {
                        C2268221DjV.LIZ().LJJIIJ().LJIIJJI(activity2, infiniComposer2, creationDataLIZJ, null);
                    } else {
                        C2268221DjV.LIZ().LJJIIJ().LJIILL(activity2, infiniComposer2, creationDataLIZJ, null);
                    }
                    ComposerLogUtils.LogText logTextLIZ2 = ComposerLogUtils.LIZ(new ComposerLogUtils(), true, null, 6);
                    ComposerLogUtils.ComposerStage composerStage2 = ComposerLogUtils.ComposerStage.EDITOR;
                    BizData bizData9 = creation2.getBizData();
                    if (bizData9 != null) {
                        creationId = bizData9.getCreationId();
                    } else {
                        creationId = null;
                    }
                    BizData bizData10 = creation2.getBizData();
                    if (bizData10 != null) {
                        shootWay2 = bizData10.getShootWay();
                    }
                    C0LCE.LIZ(logTextLIZ2, composerStage2, creationId, shootWay2);
                }
            } else {
                C2268221DjV.LIZ().LJJLI().LJIJJ(activity2, intent);
            }
            z = true;
            ComposerMobUtilKt.LIZ("editor", creation2, 1, "", System.currentTimeMillis() - j2);
            BizData bizData11 = creation2.getBizData();
            if (bizData11 != null && (reactId4 = bizData11.getReactId()) != null) {
                ComposerServiceImpl.LJIILL(reactId4, true);
            }
        } else {
            EditComposerCompat editor4 = creation2.getEditor();
            if (editor4 != null && (basicInfo = editor4.getBasicInfo()) != null && (editType = basicInfo.getEditType()) != null) {
                int i2 = C432130GqG.LIZ[editType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            ComposerServiceImpl.LJI(activity2, "editor", creation2, new ALambdaS537S0200000_12(activity2, intent, 80));
                            z = true;
                        }
                    } else {
                        Serializable serializableExtra2 = intent.getSerializableExtra("infini_composer");
                        if ((serializableExtra2 instanceof InfiniComposer) && (infiniComposer = (InfiniComposer) serializableExtra2) != null) {
                            if (CreationModelExperiment.LIZ() && stringExtra != null && stringExtra.length() != 0) {
                                C761880Tnr.LIZ().LIZJ(stringExtra, new ComposerServiceImpl$navToEdit$5$1(infiniComposer, intent, null));
                                int intExtra2 = intent.getIntExtra("extra_request_code", -1);
                                InterfaceC753170TZo interfaceC753170TZoLJJIIJ3 = C2268221DjV.LIZ().LJJIIJ();
                                infiniComposer.getEnterEditType();
                                interfaceC753170TZoLJJIIJ3.LJJJIL(activity2, stringExtra, infiniComposer.getFirstFrameStartTime(), Integer.valueOf(intExtra2));
                            } else {
                                CreationData creationDataLIZ = C0LKW.LIZ(intent, infiniComposer);
                                CreationReviewerExtKt.b0(creationDataLIZ);
                                C2268221DjV.LIZ().LJJIIJ().LJIILL(activity2, infiniComposer, creationDataLIZ, null);
                            }
                        } else {
                            C2268221DjV.LIZ().LJJLI().LJIJJ(activity2, intent);
                        }
                        z = true;
                        ComposerMobUtilKt.LIZ("editor", creation2, 1, "", System.currentTimeMillis() - j2);
                        BizData bizData12 = creation2.getBizData();
                        if (bizData12 != null && (reactId3 = bizData12.getReactId()) != null) {
                            ComposerServiceImpl.LJIILL(reactId3, true);
                        }
                    }
                } else {
                    z = true;
                    IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(1, "stream-edit", "start edit activity");
                    Lazy lazy = EnterOldEditPageMarker.LIZ;
                    EnterOldEditPageMarker.LIZJ("ComposerServiceImpl#navToEdit", new IllegalAccessException("ComposerServiceImpl.navToEdit"));
                    VEVideoPublishEditActivity.g5(activity2, intent);
                    activity2.overridePendingTransition(R.anim.__res_0x7f01001f, R.anim.__res_0x7f01001f);
                    ComposerMobUtilKt.LIZ("editor", creation2, 1, "", System.currentTimeMillis() - j2);
                    BizData bizData13 = creation2.getBizData();
                    if (bizData13 != null && (reactId2 = bizData13.getReactId()) != null) {
                        ComposerServiceImpl.LJIILL(reactId2, true);
                    }
                }
            }
            if (editCallback != null) {
                editCallback.onNavEditAction(false);
            }
            ComposerMobUtilKt.LIZ("editor", creation2, 0, "illegal editor editType", System.currentTimeMillis() - j2);
            BizData bizData14 = creation2.getBizData();
            if (bizData14 != null && (reactId = bizData14.getReactId()) != null) {
                ComposerServiceImpl.LJIILL(reactId, false);
            }
            this.this$0.LJIIIZ();
            return Unit.INSTANCE;
        }
        if (editCallback != null) {
            editCallback.onNavEditAction(z);
        }
        this.this$0.LJIIIZ();
        return Unit.INSTANCE;
    }
}
