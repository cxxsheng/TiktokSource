package kotlin.jvm.internal;

import X.AbstractC770040U2l;
import X.C0GKB;
import X.C0SGT;
import X.C0TAY;
import X.C0U4F;
import X.C0U6I;
import X.C0U6P;
import X.C0U6Q;
import X.C0U6W;
import X.C0U6X;
import X.C0U7G;
import X.C0U82;
import X.C1098190eZi;
import X.C1877020ypt;
import X.C421910GZm;
import X.C425660Gfp;
import X.C426490GhA;
import X.C429090GlM;
import X.C694510R5y;
import X.C747690TEm;
import X.C757550Tgs;
import X.C759160TjT;
import X.C760580Tll;
import X.C760650Tls;
import X.C771070U6k;
import X.C771410U7s;
import X.C772280UBb;
import X.InterfaceC383470Ety;
import X.InterfaceC741680SwN;
import X.InterfaceC756060TeT;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS0S1500100_18;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelResult;
import com.ss.android.ugc.aweme.property.AICreationLoraAfterProcessOptimizeFirstFrame;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ImageTemplateEffectRestoreHandler;
import com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.GenericEffectCoreComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.SwitchFrom;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.settings.InfiniEditSettingsPanel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.toolbar.EditPermissionModule;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS30S0500000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) throws NumberFormatException {
        Function0 function0;
        C747690TEm c747690TEm = (C747690TEm) obj;
        InfiniEditSettingsPanel infiniEditSettingsPanel = (InfiniEditSettingsPanel) aLambdaS30S0500000_18.l4;
        IAVPublishService iAVPublishService = (IAVPublishService) aLambdaS30S0500000_18.l1;
        FragmentActivity fragmentActivity = infiniEditSettingsPanel.LIZ;
        Intrinsics.checkNotNull(c747690TEm);
        infiniEditSettingsPanel.LIZJ(iAVPublishService, fragmentActivity, c747690TEm, (C0TAY) aLambdaS30S0500000_18.l0, (Function1) aLambdaS30S0500000_18.l3);
        String str = c747690TEm.LIZLLL;
        if (str != null && str.equals("click_confirm") && (function0 = (Function0) aLambdaS30S0500000_18.l2) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) throws AIImageExpandUIComponent.ImageExpandException {
        final Bitmap previewBmp = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(previewBmp, "previewBmp");
        if (((AIImageExpandUIComponent) aLambdaS30S0500000_18.l4).n.isDisposed()) {
            Observable observableJust = Observable.just("");
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        if (!previewBmp.isRecycled()) {
            final AIImageExpandUIComponent aIImageExpandUIComponent = (AIImageExpandUIComponent) aLambdaS30S0500000_18.l4;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS30S0500000_18.l3;
            final Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS30S0500000_18.l2;
            final C760650Tls c760650Tls = (C760650Tls) aLambdaS30S0500000_18.l0;
            final File file = (File) aLambdaS30S0500000_18.l1;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent$onImageExpand$4$disposable$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<String> result) throws IOException {
                    Intrinsics.checkNotNullParameter(result, "result");
                    AIImageExpandUIComponent aIImageExpandUIComponent2 = aIImageExpandUIComponent;
                    CompositeDisposable compositeDisposable = aIImageExpandUIComponent2.n;
                    ClipTransformDecoration clipTransformDecoration = objectRef.element;
                    ClipCropDecoration clipCropDecoration = objectRef2.element;
                    C760650Tls c760650Tls2 = c760650Tls;
                    String absolutePath = ((File) aIImageExpandUIComponent2.k.getValue()).getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    Bitmap bitmap = previewBmp;
                    Intrinsics.checkNotNull(bitmap);
                    File file2 = new File(absolutePath, "frame_canvas.png");
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 85, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    ToolsLogBusiness.AIEditing aIEditing = ToolsLogBusiness.AIEditing.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("zp savePreviewBitmapToFile: save to ");
                    sb.append(file2.getAbsolutePath());
                    ToolsLogUtil.d(aIEditing, StringBuilderCache.release(sb));
                    String absolutePath2 = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    C760650Tls c760650Tls3 = new C760650Tls(absolutePath2, bitmap.getWidth(), bitmap.getHeight());
                    String absolutePath3 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                    Observable<T> observableTimeout = Observable.create(new AOSubscribeS0S1500100_18(clipTransformDecoration, clipCropDecoration, absolutePath3, aIImageExpandUIComponent2, c760650Tls3, c760650Tls2, aIImageExpandUIComponent.o, 0)).timeout(30000L, TimeUnit.MILLISECONDS, new ObservableSource() { // from class: X.0Tlr
                        @Override // io.reactivex.ObservableSource
                        public final void subscribe(Observer<? super String> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            it.onError(new AIImageExpandUIComponent.ImageExpandException(-100002, "request time out"));
                        }
                    });
                    Intrinsics.checkNotNull(observableTimeout);
                    compositeDisposable.add(observableTimeout.subscribe(new AConsumerS99S0100000_12((Function1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent$onImageExpand$4$disposable$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            result.onNext(str);
                            result.onComplete();
                            return Unit.INSTANCE;
                        }
                    }, 108), new AConsumerS99S0100000_12((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent$onImageExpand$4$disposable$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            result.onError(th);
                            return Unit.INSTANCE;
                        }
                    }, 108)));
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        throw new AIImageExpandUIComponent.ImageExpandException(-100001, "bitmap is invalid");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) throws NumberFormatException {
        Function0 function0;
        PermissionPanelResult permissionPanelResult = (PermissionPanelResult) obj;
        Intrinsics.checkNotNullParameter(permissionPanelResult, "permissionPanelResult");
        ((InfiniEditSettingsPanel) aLambdaS30S0500000_18.l4).getClass();
        C747690TEm c747690TEm = new C747690TEm(permissionPanelResult.LIZ, permissionPanelResult.LIZJ, permissionPanelResult.LJFF.getValue(), permissionPanelResult.LIZIZ, permissionPanelResult.LJI.getValue(), permissionPanelResult.LJ, true, permissionPanelResult.LJII, permissionPanelResult.LIZLLL, permissionPanelResult.LJIIIIZZ, 512);
        InfiniEditSettingsPanel infiniEditSettingsPanel = (InfiniEditSettingsPanel) aLambdaS30S0500000_18.l4;
        infiniEditSettingsPanel.LIZJ((IAVPublishService) aLambdaS30S0500000_18.l1, infiniEditSettingsPanel.LIZ, c747690TEm, (C0TAY) aLambdaS30S0500000_18.l0, (Function1) aLambdaS30S0500000_18.l3);
        if (c747690TEm.LIZLLL.equals("click_confirm") && (function0 = (Function0) aLambdaS30S0500000_18.l2) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) throws NumberFormatException {
        C747690TEm c747690TEm = (C747690TEm) obj;
        EditPermissionModule editPermissionModule = (EditPermissionModule) aLambdaS30S0500000_18.l4;
        IAVPublishService iAVPublishService = (IAVPublishService) aLambdaS30S0500000_18.l1;
        FragmentActivity fragmentActivity = editPermissionModule.LIZ;
        Intrinsics.checkNotNull(c747690TEm);
        editPermissionModule.LIZJ(iAVPublishService, fragmentActivity, c747690TEm, (C0TAY) aLambdaS30S0500000_18.l0, (Function1) aLambdaS30S0500000_18.l3);
        Function0 function0 = (Function0) aLambdaS30S0500000_18.l2;
        if (function0 != null) {
            function0.invoke();
        }
        String str = c747690TEm.LIZLLL;
        if (str != null && str.equals("click_confirm")) {
            ((EditPermissionModule) aLambdaS30S0500000_18.l4).LIZIZ.getQuickStoryModel().setNeedUseStoryPermission(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) throws NumberFormatException {
        PermissionPanelResult permissionPanelResult = (PermissionPanelResult) obj;
        Intrinsics.checkNotNullParameter(permissionPanelResult, "permissionPanelResult");
        ((EditPermissionModule) aLambdaS30S0500000_18.l4).getClass();
        C747690TEm c747690TEm = new C747690TEm(permissionPanelResult.LIZ, permissionPanelResult.LIZJ, permissionPanelResult.LJFF.getValue(), permissionPanelResult.LIZIZ, permissionPanelResult.LJI.getValue(), permissionPanelResult.LJ, true, permissionPanelResult.LJII, permissionPanelResult.LIZLLL, permissionPanelResult.LJIIIIZZ, 512);
        EditPermissionModule editPermissionModule = (EditPermissionModule) aLambdaS30S0500000_18.l4;
        editPermissionModule.LIZJ((IAVPublishService) aLambdaS30S0500000_18.l1, editPermissionModule.LIZ, c747690TEm, (C0TAY) aLambdaS30S0500000_18.l0, (Function1) aLambdaS30S0500000_18.l3);
        Function0 function0 = (Function0) aLambdaS30S0500000_18.l2;
        if (function0 != null) {
            function0.invoke();
        }
        String str = c747690TEm.LIZLLL;
        if (str != null && str.equals("click_confirm")) {
            ((EditPermissionModule) aLambdaS30S0500000_18.l4).LIZIZ.getQuickStoryModel().setNeedUseStoryPermission(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", ((HashTagMobHelper) aLambdaS30S0500000_18.l4).i);
        creativeMobEvent.appendParam("tag_id", ((C0U4F) aLambdaS30S0500000_18.l1).LIZ.getCid());
        creativeMobEvent.appendParam("tag_source", ((C0U4F) aLambdaS30S0500000_18.l1).LJII);
        creativeMobEvent.appendParam("tag_content", ((C0U4F) aLambdaS30S0500000_18.l1).LIZ.challengeName);
        creativeMobEvent.appendParam("rank", ((Integer) aLambdaS30S0500000_18.l2).toString());
        creativeMobEvent.appendParam("creation_id", ((HashTagMobHelper) aLambdaS30S0500000_18.l4).a);
        AbstractC770040U2l abstractC770040U2l = ((HashTagMobHelper) aLambdaS30S0500000_18.l4).e;
        if (abstractC770040U2l != null) {
            str = abstractC770040U2l.c;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str);
        String str2 = ((HashTagMobHelper) aLambdaS30S0500000_18.l4).g;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("content_understanding_key", str2);
        HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) aLambdaS30S0500000_18.l4;
        EditReportModel editReportModel = (EditReportModel) aLambdaS30S0500000_18.l0;
        Integer num = (Integer) aLambdaS30S0500000_18.l3;
        hashTagMobHelper.getClass();
        HashTagMobHelper.Yk1(creativeMobEvent, editReportModel, num);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) {
        SlideImageTemplateModel slideImageTemplateModel;
        String previewPath;
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        NLETrack nLETrack = null;
        if (resourceInfo != null) {
            SlideImageTemplateModel slideImageTemplateModel2 = (SlideImageTemplateModel) aLambdaS30S0500000_18.l2;
            C426490GhA c426490GhA = (C426490GhA) aLambdaS30S0500000_18.l1;
            slideImageTemplateModel2.setModelStr(resourceInfo.getTemplateModel());
            slideImageTemplateModel2.setTempDir(resourceInfo.getResourcePath());
            slideImageTemplateModel2.setResourceMap(resourceInfo.getResouceMap());
            C772280UBb c772280UBb = C772280UBb.LIZLLL;
            c772280UBb.LIZ = resourceInfo.getResourcePath();
            c772280UBb.LIZIZ = resourceInfo.getResouceMap();
            if (c426490GhA.LIZ.LLJILLL()) {
                if (c426490GhA.LIZ.LJJLIIIIJ() instanceof InfiniProjectData) {
                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = c426490GhA.LIZ.LJJLIIIIJ();
                    Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                    InfiniEditEffectData editPageEffectData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData())).getEditPageEffectData();
                    if (editPageEffectData != null && (slideImageTemplateModel = editPageEffectData.getSlideImageTemplateModel()) != null && (previewPath = slideImageTemplateModel.getPreviewPath()) != null && previewPath.length() != 0) {
                        C757550Tgs.LIZIZ = C421910GZm.LIZ(400, new File(previewPath));
                        InfiniComposer.Companion.setFirstFrameUltraBitmap("image_template_effect_restore_handler", C757550Tgs.LIZIZ(previewPath));
                    }
                }
            } else {
                String previewPath2 = c426490GhA.LIZ.LJZI().getPreviewPath();
                if (previewPath2 != null && previewPath2.length() != 0) {
                    C757550Tgs.LIZIZ = C421910GZm.LIZ(400, new File(previewPath2));
                }
            }
        } else {
            ImageTemplateEffectRestoreHandler imageTemplateEffectRestoreHandler = (ImageTemplateEffectRestoreHandler) aLambdaS30S0500000_18.l4;
            C426490GhA c426490GhA2 = (C426490GhA) aLambdaS30S0500000_18.l1;
            imageTemplateEffectRestoreHandler.getClass();
            NLEEditor nLEEditor = new NLEEditor();
            nLEEditor.LJIILIIL(ImageTemplateEffectRestoreHandler.LJFF(c426490GhA2));
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEEditor.LJIIIZ().LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                    nLETrack = next;
                    break;
                }
            }
            NLETrack nLETrack2 = nLETrack;
            if (nLETrack2 != null && nLETrack2.getEnable()) {
                nLETrack2.setEnable(false);
                nLEEditor.LIZJ();
                nLEEditor.LJFF();
                String strLJIIZILJ = nLEEditor.LJIIZILJ();
                if (c426490GhA2.LIZ.LLJILLL()) {
                    if (c426490GhA2.LIZ.LJJLIIIIJ() instanceof InfiniProjectData) {
                        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ2 = c426490GhA2.LIZ.LJJLIIIIJ();
                        Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                        ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ2).getPackData())).setNleString(strLJIIZILJ);
                    }
                } else {
                    c426490GhA2.LIZ.LLLLLL(strLJIIZILJ);
                }
            }
            final Context context = c426490GhA2.LIZJ.get();
            if (context != null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ImageTemplateEffectRestoreHandler$downloadResource$1$2$1_invoke");
                transmitHandler.post(new Runnable() { // from class: X.08TF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CreativeStyleToastFactory.LIZJ(context, "资源下载失败");
                    }
                });
            }
        }
        if (((AtomicInteger) aLambdaS30S0500000_18.l3).decrementAndGet() == 0) {
            ((SingleEmitter) aLambdaS30S0500000_18.l0).onSuccess(C429090GlM.LJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S0500000_18 aLambdaS30S0500000_18, Object obj) {
        String effectId;
        String effectId2;
        GenericTemplate genericTemplate;
        final GenericTemplate genericTemplate2;
        Boolean boolValueOf;
        String title;
        CKGenericTemplateModel genericTemplateModel;
        C694510R5y c694510R5yZZ;
        C694510R5y c694510R5yZZ2;
        C694510R5y c694510R5yJm;
        C694510R5y c694510R5yJm2;
        GenericTemplate genericTemplate3;
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final GenericEffectCoreComponent genericEffectCoreComponent = (GenericEffectCoreComponent) aLambdaS30S0500000_18.l4;
        C0U6X c0u6x = (C0U6X) aLambdaS30S0500000_18.l0;
        genericEffectCoreComponent.K = c0u6x;
        Effect effect = (Effect) aLambdaS30S0500000_18.l3;
        Effect effect2 = (Effect) aLambdaS30S0500000_18.l1;
        SwitchFrom switchFrom = (SwitchFrom) aLambdaS30S0500000_18.l2;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[switchGenericTemplateNew] start apply template id: ");
        CKGenericTemplateModel genericTemplateModel2 = null;
        if (effect2 != null) {
            effectId = effect2.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        sb.append(" target: ");
        if (effect != null) {
            effectId2 = effect.getEffectId();
        } else {
            effectId2 = null;
        }
        sb.append(effectId2);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        if (effect == null && AICreationLoraAfterProcessOptimizeFirstFrame.LIZ()) {
            C0GKB c0gkb = (C0GKB) genericEffectCoreComponent.findReadyComponent(genericEffectCoreComponent, C0GKB.class);
            if (c0gkb != null) {
                c0gkb.rv();
            }
            InterfaceC756060TeT interfaceC756060TeT = (InterfaceC756060TeT) genericEffectCoreComponent.findReadyComponent(genericEffectCoreComponent, InterfaceC756060TeT.class);
            if (interfaceC756060TeT != null) {
                interfaceC756060TeT.Yi();
            }
        }
        if (effect2 != null) {
            genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2);
        } else {
            genericTemplate = null;
        }
        if (effect != null) {
            genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        } else {
            genericTemplate2 = null;
        }
        boolean zT0 = GenericEffectCoreComponent.T0(genericEffectCoreComponent, genericTemplate, genericTemplate2, true);
        boolean zT02 = GenericEffectCoreComponent.T0(genericEffectCoreComponent, genericTemplate, genericTemplate2, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[switchGenericTemplateNew] needRemove: ");
        sb2.append(zT0);
        sb2.append(" needApply: ");
        sb2.append(zT02);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb2));
        if (zT0) {
            ToolsLogUtil.i(c1098190eZi, "[switchGenericTemplateNew] start remove");
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0U7G c0u7g = (C0U7G) genericEffectCoreComponent.f13311J.getValue(genericEffectCoreComponent, GenericEffectCoreComponent.Q[17]);
            if (c0u7g != null) {
                if (zT02) {
                    genericTemplate3 = genericTemplate2;
                } else {
                    genericTemplate3 = null;
                }
                Intrinsics.checkNotNull(genericTemplate);
                c0u7g.G8(new C771070U6k(genericTemplate3, genericTemplate, new C0U6I(new NPApplyTarget(genericEffectCoreComponent.z0().r5().getEditor().LIZ.LJIIIZ()), genericEffectCoreComponent.z0().r5(), C0U6W.LIZIZ, switchFrom, 8), null, 24));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[switchGenericTemplateNew] end remove spend: ");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb3));
        }
        if (zT02) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[switchGenericTemplateNew] ai process switch: ");
            sb4.append(AICreationLoraAfterProcessOptimizeFirstFrame.LIZ());
            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb4));
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (AICreationLoraAfterProcessOptimizeFirstFrame.LIZ()) {
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                if (!UnifyAIGCEffectConfig.LJFF(genericEffectCoreComponent.getCreationData()) || UnifyAIGCEffectConfig.LIZIZ(genericEffectCoreComponent.getCreationData())) {
                    C0GKB c0gkb2 = (C0GKB) genericEffectCoreComponent.findReadyComponent(genericEffectCoreComponent, C0GKB.class);
                    if (c0gkb2 != null) {
                        c0gkb2.ZP();
                    }
                    InterfaceC756060TeT interfaceC756060TeT2 = (InterfaceC756060TeT) genericEffectCoreComponent.findReadyComponent(genericEffectCoreComponent, InterfaceC756060TeT.class);
                    if (interfaceC756060TeT2 != null) {
                        interfaceC756060TeT2.w6();
                    }
                }
            }
            SlideGenericTemplateModel slideGenericTemplateModelE0 = genericEffectCoreComponent.E0();
            if (slideGenericTemplateModelE0 != null) {
                slideGenericTemplateModelE0.setApplied(true);
            }
            if (c0u6x != null) {
                c0u6x.LIZ(genericTemplate2);
            }
            genericEffectCoreComponent.u0().LJJIIJ(genericTemplate2, System.currentTimeMillis());
            InterfaceC741680SwN interfaceC741680SwN = genericEffectCoreComponent.C;
            if (interfaceC741680SwN != null) {
                boolValueOf = Boolean.valueOf(C760580Tll.LJI(interfaceC741680SwN));
            } else {
                boolValueOf = null;
            }
            genericEffectCoreComponent.t9(C759160TjT.LIZLLL(boolValueOf));
            if (!genericEffectCoreComponent.M) {
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA0 = genericEffectCoreComponent.A0();
                if (infiniMusicPanelComponentApiA0 != null && (c694510R5yJm2 = infiniMusicPanelComponentApiA0.jm()) != null) {
                    c694510R5yJm2.LIZ(genericEffectCoreComponent.f13312O);
                }
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA02 = genericEffectCoreComponent.A0();
                if (infiniMusicPanelComponentApiA02 != null && (c694510R5yJm = infiniMusicPanelComponentApiA02.jm()) != null) {
                    c694510R5yJm.observe(genericEffectCoreComponent, genericEffectCoreComponent.f13312O);
                }
                C0SGT c0sgtX0 = genericEffectCoreComponent.x0();
                if (c0sgtX0 != null && (c694510R5yZZ2 = c0sgtX0.zZ()) != null) {
                    c694510R5yZZ2.LIZ(genericEffectCoreComponent.P);
                }
                C0SGT c0sgtX02 = genericEffectCoreComponent.x0();
                if (c0sgtX02 != null && (c694510R5yZZ = c0sgtX02.zZ()) != null) {
                    c694510R5yZZ.observe(genericEffectCoreComponent, genericEffectCoreComponent.P);
                }
                genericEffectCoreComponent.M = true;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[switchGenericTemplateNew] start apply ");
            if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
                title = genericTemplateModel.getTitle();
            } else {
                title = null;
            }
            sb5.append(title);
            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb5));
            if (genericTemplate2 != null) {
                genericTemplateModel2 = genericTemplate2.getGenericTemplateModel();
            }
            C0U6W c0u6w = C0U6W.LIZIZ;
            TemplateMob.LJIJ(genericTemplateModel2, "SlideBar");
            C0U7G c0u7g2 = (C0U7G) genericEffectCoreComponent.f13311J.getValue(genericEffectCoreComponent, GenericEffectCoreComponent.Q[17]);
            if (c0u7g2 != null) {
                String str = (String) genericEffectCoreComponent.L.getValue();
                Intrinsics.checkNotNull(genericTemplate2);
                c0u7g2.Xe(new C771410U7s(str, genericTemplate2, new C0U6I(new NPApplyTarget(genericEffectCoreComponent.z0().r5().getEditor().LIZ.LJIIIZ()), genericEffectCoreComponent.z0().r5(), c0u6w, null, 24), null, new C0U6P(new C0U6Q() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.GenericEffectCoreComponent$switchGenericTemplateNew$2
                    @Override // X.C0U6Q
                    public final void LIZIZ() {
                        C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[switchGenericTemplateNew] commitStart ");
                        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb6));
                        TemplateMob.LJIJJ();
                        genericEffectCoreComponent.u0().LJJIJ(genericTemplate2, System.currentTimeMillis());
                    }

                    @Override // X.C0U6Q
                    public final void LIZJ() {
                        C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[switchGenericTemplateNew] applyEnd ");
                        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb6));
                        TemplateMob.LIZIZ(0, null);
                        genericEffectCoreComponent.u0().LJJIII(genericTemplate2, System.currentTimeMillis());
                    }

                    @Override // X.C0U6Q
                    public final void LIZ() {
                        C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[switchGenericTemplateNew] commitEnd ");
                        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb6));
                        genericEffectCoreComponent.u0().LJJI(genericTemplate2, System.currentTimeMillis());
                        InfiniSaveDraftApi infiniSaveDraftApiD0 = genericEffectCoreComponent.D0();
                        if (infiniSaveDraftApiD0 != null) {
                            infiniSaveDraftApiD0.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.TEMPLATE, "switch_template", new ALambdaS849S0100000_18(genericEffectCoreComponent, 569), null, C425660Gfp.LIZ(genericEffectCoreComponent.getCreationData()));
                        }
                    }

                    @Override // X.C0U6Q
                    public final void LJ(String str2) {
                        TemplateMob.LIZIZ(1, str2);
                    }

                    @Override // X.C0U6Q
                    public final void LJFF(List<C0U82> list) {
                        genericEffectCoreComponent.u0().LJJ(genericTemplate2, list);
                    }

                    @Override // X.C0U6Q
                    public final void LIZLLL(Map<String, ? extends Object> map) {
                        C1877020ypt c1877020ypt;
                        Intrinsics.checkNotNullParameter(map, "map");
                        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorU0 = genericEffectCoreComponent.u0();
                        GenericTemplate genericTemplate4 = genericTemplate2;
                        editEffectPanelPerfMonitorU0.getClass();
                        if (genericTemplate4 != null && (c1877020ypt = editEffectPanelPerfMonitorU0.LIZJ.get(EditEffectPanelPerfMonitor.LJIIIZ(genericTemplate4))) != null) {
                            c1877020ypt.LJJJI = map;
                        }
                    }
                }), 80));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S0500000_18(InfiniEditSettingsPanel infiniEditSettingsPanel, InfiniEditSettingsPanel infiniEditSettingsPanel2, IAVPublishService iAVPublishService, C0TAY c0tay, Function1<? super C747690TEm, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l4 = infiniEditSettingsPanel;
        this.l1 = infiniEditSettingsPanel2;
        this.l0 = iAVPublishService;
        this.l3 = c0tay;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S0500000_18(ImageTemplateEffectRestoreHandler imageTemplateEffectRestoreHandler, ImageTemplateEffectRestoreHandler imageTemplateEffectRestoreHandler2, AtomicInteger atomicInteger, SingleEmitter<C429090GlM> singleEmitter, SlideImageTemplateModel slideImageTemplateModel, C426490GhA c426490GhA) {
        super(1);
        this.$t = c426490GhA;
        this.l4 = imageTemplateEffectRestoreHandler;
        this.l3 = imageTemplateEffectRestoreHandler2;
        this.l0 = atomicInteger;
        this.l2 = singleEmitter;
        this.l1 = slideImageTemplateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0500000_18(GenericEffectCoreComponent genericEffectCoreComponent, C0U6X c0u6x, Effect effect, Effect effect2, SwitchFrom switchFrom, int i) {
        super(1);
        this.$t = i;
        this.l4 = genericEffectCoreComponent;
        this.l0 = c0u6x;
        this.l3 = effect;
        this.l1 = effect2;
        this.l2 = switchFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S0500000_18(AIImageExpandUIComponent aIImageExpandUIComponent, AIImageExpandUIComponent aIImageExpandUIComponent2, Ref.ObjectRef<ClipTransformDecoration> objectRef, Ref.ObjectRef<ClipCropDecoration> objectRef2, C760650Tls c760650Tls, File file) {
        super(1);
        this.$t = file;
        this.l4 = aIImageExpandUIComponent;
        this.l3 = aIImageExpandUIComponent2;
        this.l2 = objectRef;
        this.l0 = objectRef2;
        this.l1 = c760650Tls;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0500000_18(HashTagMobHelper hashTagMobHelper, C0U4F c0u4f, Integer num, EditReportModel editReportModel, Integer num2, int i) {
        super(1);
        this.$t = i;
        this.l4 = hashTagMobHelper;
        this.l1 = c0u4f;
        this.l2 = num;
        this.l0 = editReportModel;
        this.l3 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S0500000_18(EditPermissionModule editPermissionModule, EditPermissionModule editPermissionModule2, IAVPublishService iAVPublishService, C0TAY c0tay, Function1<? super C747690TEm, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l4 = editPermissionModule;
        this.l1 = editPermissionModule2;
        this.l0 = iAVPublishService;
        this.l3 = c0tay;
        this.l2 = function1;
    }
}
