package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKB;
import X.C0GKO;
import X.C0GL5;
import X.C0GLU;
import X.C0GLW;
import X.C0GNE;
import X.C0SH7;
import X.C0U8H;
import X.C1898770zOy;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C384300EvJ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C699860RQn;
import X.C714730Ru0;
import X.C723090SHw;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.AObjectS282S0100000_9;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEAllowListOperationType;
import com.bytedance.ies.nle.editor_jni.NLEMediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationLoraAfterProcessOptimizeFirstFrame;
import com.ss.android.ugc.aweme.property.AICreationLoraFixCoverForNotice;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraFixMusic;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS16S3100000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS64S2100000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class InfiniAILoraPostProcessComponent extends LogicComponent<C0GKB> implements C0GKB, InterfaceC1882870yzK, InterfaceC680210QfQ, CoroutineScope {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer a;
    public final String b;
    public final ALSComponentFirstFrameMonitor$MonitorScene c;
    public final CoroutineContext d;
    public final MutableLiveData<Pair<String, String>> e;
    public final MutableLiveData<Triple<String, String, String>> f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13280m;
    public C0GL5 n;
    public Effect o;
    public String p;
    public C0GKO q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f13281t;
    public boolean u;
    public boolean v;
    public final C680150QfK w;
    public final Lazy x;
    public final AObjectS282S0100000_9 y;
    public final AObjectS282S0100000_9 z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C0GKB
    public final Effect KH0() {
        return this.o;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return this.c;
    }

    @Override // X.C0GKB
    public final MutableLiveData iI() {
        return this.f;
    }

    @Override // X.C0GKB
    public final MutableLiveData vj() {
        return this.e;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, A[0]);
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, A[1]);
    }

    public final class NewEffectStrategy implements C0GL5 {
        public boolean LIZ;
        public final Lazy LIZIZ;

        @Override // X.C0GL5
        public final String LIZJ() {
            return "aigc_context";
        }

        @Override // X.C0GL5
        public final String LIZIZ() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, AIGCEffectContext.EDIT.getValue());
            jSONObject.put("has_server_result", true);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }

        @Override // X.C0GL5
        public final void LIZ() {
            InterfaceC741680SwN interfaceC741680SwNR5;
            PackEditorRuntime editor;
            INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
            NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ;
            LiveData<C714730Ru0> liveDataLIZIZ;
            InterfaceC741680SwN interfaceC741680SwNR52;
            PackEditorRuntime editor2;
            INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI2;
            NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ2;
            LiveData<C714730Ru0> liveDataLIZIZ2;
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = InfiniAILoraPostProcessComponent.this.x0();
            if (infiniWindowsPreviewApiX0 != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApiX0.r5()) != null && (editor2 = interfaceC741680SwNR52.getEditor()) != null && (iNLEEffectEditorRuntimeLJI2 = editor2.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ2 = iNLEEffectEditorRuntimeLJI2.LIZ()) != null && (liveDataLIZIZ2 = nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ2.LIZIZ(41)) != null) {
                liveDataLIZIZ2.observe(InfiniAILoraPostProcessComponent.this, new C384300EvJ(new ALambdaS893S0100000_9(this, 848)));
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApiX02 = InfiniAILoraPostProcessComponent.this.x0();
            if (infiniWindowsPreviewApiX02 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX02.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ = iNLEEffectEditorRuntimeLJI.LIZ()) != null && (liveDataLIZIZ = nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ.LIZIZ(69)) != null) {
                liveDataLIZIZ.observe(InfiniAILoraPostProcessComponent.this, new C384300EvJ(new ALambdaS893S0100000_9(this, 849)));
            }
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_sync", "initNewMessageHandler done");
        }

        public NewEffectStrategy() {
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS534S0200000_9(this, InfiniAILoraPostProcessComponent.this, 80));
        }
    }

    public final class OldEffectStrategy implements C0GL5 {
        public boolean LIZ;

        @Override // X.C0GL5
        public final String LIZJ() {
            return "ai_lora_client_effect";
        }

        @Override // X.C0GL5
        public final String LIZIZ() {
            AICreationEditModel aiCreationEditModel;
            AIGCUGCLORAData ugcLoraData;
            if (InfiniAILoraPostProcessComponent.this.getCreationData().realFromDraft()) {
                EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = InfiniAILoraPostProcessComponent.this.u0();
                if (editPageSlideEffectMobModelU0 != null && (aiCreationEditModel = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
                    return ugcLoraData.getPostProcessEffectRenderCacheString();
                }
                return null;
            }
            return InfiniAILoraPostProcessComponent.this.p;
        }

        @Override // X.C0GL5
        public final void LIZ() {
            InterfaceC741680SwN interfaceC741680SwNR5;
            PackEditorRuntime editor;
            INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
            NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ;
            LiveData<C714730Ru0> liveDataLIZIZ;
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            C0GLU c0glu = (C0GLU) InfiniAILoraPostProcessComponent.this.l.getValue();
            final InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1 infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1 = new InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1(InfiniAILoraPostProcessComponent.this);
            final InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2 infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2 = new InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2(InfiniAILoraPostProcessComponent.this);
            C0GLW c0glw = new C0GLW(infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2, infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1) { // from class: X.0GLp
                public final Function2<String, String, Unit> LIZ;
                public final Function3<String, String, String, Unit> LIZIZ;
                public final String LIZJ;

                {
                    Intrinsics.checkNotNullParameter(infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1, "onResponse");
                    Intrinsics.checkNotNullParameter(infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2, "onResponseWithFirstFramePath");
                    this.LIZ = infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1;
                    this.LIZIZ = infiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2;
                    this.LIZJ = "EditAILoraSyncMsgResolver";
                }

                @Override // X.C0GLW
                public final void LIZ(String interfaceName, JSONObject requestJsonObject) {
                    Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
                    Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
                    if (!Intrinsics.areEqual(interfaceName, "messageExchange") || !Intrinsics.areEqual(requestJsonObject.optString("stickerName"), "AIGCCreation")) {
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = requestJsonObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        C1G59.LIZLLL(C418520GMl.LIZIZ, this.LIZJ, "handleEffectMessage::bodyObject is null");
                        return;
                    }
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject.optString("status"), "AIGCResponse")) {
                        String strOptString = jSONObjectOptJSONObject.optString("post_path");
                        String strOptString2 = jSONObjectOptJSONObject.optString("post_watermark_path");
                        String strOptString3 = jSONObjectOptJSONObject.optString("first_frame_path");
                        if (strOptString3 != null && strOptString3.length() != 0 && AICreationLoraAfterProcessOptimizeFirstFrame.LIZ()) {
                            Function3<String, String, String, Unit> function3 = this.LIZIZ;
                            Intrinsics.checkNotNull(strOptString);
                            Intrinsics.checkNotNull(strOptString2);
                            function3.invoke(strOptString, strOptString2, strOptString3);
                            return;
                        }
                        Function2<String, String, Unit> function2 = this.LIZ;
                        Intrinsics.checkNotNull(strOptString);
                        Intrinsics.checkNotNull(strOptString2);
                        function2.invoke(strOptString, strOptString2);
                    }
                }
            };
            c0glu.getClass();
            ((ArrayList) c0glu.LIZ).add(c0glw);
            InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = InfiniAILoraPostProcessComponent.this.x0();
            if (infiniWindowsPreviewApiX0 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX0.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ = iNLEEffectEditorRuntimeLJI.LIZ()) != null && (liveDataLIZIZ = nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ.LIZIZ(41)) != null) {
                InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent = InfiniAILoraPostProcessComponent.this;
                liveDataLIZIZ.observe(infiniAILoraPostProcessComponent, new C384300EvJ(new ALambdaS482S0200000_9(this, infiniAILoraPostProcessComponent, 213)));
            }
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_unify", "aigc_unify: initOldMessageHandler done");
        }

        public OldEffectStrategy() {
        }
    }

    @Override // X.C0GKB
    public final void Re1() {
        InterfaceC741680SwN interfaceC741680SwNR5;
        C0GNE c0gne;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = x0();
        if (infiniWindowsPreviewApiX0 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX0.r5()) != null && (c0gne = (C0GNE) this.i.getValue(this, A[2])) != null) {
            c0gne.UR(interfaceC741680SwNR5, "ai_lora_post");
        }
    }

    public final EditPageSlideEffectMobModel u0() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getEditPageSlideEffectMobModel();
        }
        return null;
    }

    @Override // X.C0GKB
    public final boolean ym0() {
        boolean z;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        String postProcessEffectUuid;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = u0();
        if (editPageSlideEffectMobModelU0 != null && (aiCreationEditModel = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (postProcessEffectUuid = ugcLoraData.getPostProcessEffectUuid()) != null && postProcessEffectUuid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAILoraPostProcessComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAILoraPostProcessComponent.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAILoraPostProcessComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAILoraPostProcessComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAILoraPostProcessComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAILoraPostProcessComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.C0GKB
    public final void ZP() {
        String str;
        String str2;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateToPostImage isCurrentFirstFrameImage = ");
        sb.append(this.u);
        sb.append(", currentPostImagePath = ");
        sb.append(this.r);
        sb.append(", currentPostWatermarkImagePath = ");
        sb.append(this.s);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        if (this.u && (str = this.r) != null && str.length() != 0 && (str2 = this.s) != null && str2.length() != 0) {
            String str3 = this.r;
            Intrinsics.checkNotNull(str3);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str3);
            String str4 = this.s;
            Intrinsics.checkNotNull(str4);
            CollectionsKt__CollectionsJVMKt.listOf(str4);
            z0(listListOf);
            this.u = false;
        }
    }

    @Override // X.C0GKB
    public final void rv() {
        String str;
        String str2;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU0;
        AICreationEditModel aiCreationEditModel;
        Effect backupEffect;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateToFirstFrameImage isCurrentFirstFrameImage = ");
        sb.append(this.u);
        sb.append(", currentFirstFrameImagePath = ");
        sb.append(this.f13281t);
        sb.append(", currentPostWatermarkImagePath = ");
        sb.append(this.s);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        if (!this.u && (str = this.f13281t) != null && str.length() != 0 && (str2 = this.s) != null && str2.length() != 0) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (editPageSlideEffectMobModelU0 = u0()) != null && (aiCreationEditModel = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (backupEffect = aiCreationEditModel.getBackupEffect()) != null) {
                String effectListString = editPageSlideEffectMobModel.getEffectListString();
                if (effectListString == null || effectListString.length() == 0) {
                    editPageSlideEffectMobModel.setEffectListString(backupEffect.getEffectId());
                }
                if (editPageSlideEffectMobModel.getEffect() == null) {
                    editPageSlideEffectMobModel.setEffect(backupEffect);
                }
            }
            String str3 = this.f13281t;
            Intrinsics.checkNotNull(str3);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str3);
            String str4 = this.s;
            Intrinsics.checkNotNull(str4);
            CollectionsKt__CollectionsJVMKt.listOf(str4);
            z0(listListOf);
            this.u = true;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Effect postProcessEffect;
        String postResultPath;
        String postWatermarkResultPath;
        String postFirstFramePath;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        AICreationEditModel aiCreationEditModel2;
        AIGCUGCLORAData ugcLoraData2;
        AICreationEditModel aiCreationEditModel3;
        AIGCUGCLORAData ugcLoraData3;
        AICreationEditModel aiCreationEditModel4;
        AIGCUGCLORAData ugcLoraData4;
        AICreationEditModel aiCreationEditModel5;
        AIGCUGCLORAData ugcLoraData5;
        super.onCreate();
        if (getCreationData().realFromDraft()) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = u0();
            if (editPageSlideEffectMobModelU0 != null && (aiCreationEditModel5 = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData5 = aiCreationEditModel5.getUgcLoraData()) != null) {
                postProcessEffect = ugcLoraData5.getPostProcessEffect();
            } else {
                postProcessEffect = null;
            }
            this.o = postProcessEffect;
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restoreEffectFromDraft: postProcessEffect = ");
            sb.append(this.o);
            C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
            Effect effect = this.o;
            boolean zAreEqual = false;
            if (effect != null) {
                AICreationEffectDownloader.LIZ.getClass();
                if (!AICreationEffectDownloader.LJFF().LJJIIJZLJL(effect, true, false)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("restoreEffectFromDraft: need download effect resource, id = ");
                    sb2.append(effect.getEffectId());
                    C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb2));
                    BuildersKt__Builders_commonKt.launch$default(this, null, null, new InfiniAILoraPostProcessComponent$restoreEffectFromDraft$1$1(this, effect, null), 3, null);
                }
            }
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU02 = u0();
            if (editPageSlideEffectMobModelU02 != null && (aiCreationEditModel4 = editPageSlideEffectMobModelU02.getAiCreationEditModel()) != null && (ugcLoraData4 = aiCreationEditModel4.getUgcLoraData()) != null) {
                postResultPath = ugcLoraData4.getPostResultPath();
            } else {
                postResultPath = null;
            }
            this.r = postResultPath;
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU03 = u0();
            if (editPageSlideEffectMobModelU03 != null && (aiCreationEditModel3 = editPageSlideEffectMobModelU03.getAiCreationEditModel()) != null && (ugcLoraData3 = aiCreationEditModel3.getUgcLoraData()) != null) {
                postWatermarkResultPath = ugcLoraData3.getPostWatermarkResultPath();
            } else {
                postWatermarkResultPath = null;
            }
            this.s = postWatermarkResultPath;
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU04 = u0();
            if (editPageSlideEffectMobModelU04 != null && (aiCreationEditModel2 = editPageSlideEffectMobModelU04.getAiCreationEditModel()) != null && (ugcLoraData2 = aiCreationEditModel2.getUgcLoraData()) != null) {
                postFirstFramePath = ugcLoraData2.getPostFirstFramePath();
            } else {
                postFirstFramePath = null;
            }
            this.f13281t = postFirstFramePath;
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU05 = u0();
            if (editPageSlideEffectMobModelU05 != null && (aiCreationEditModel = editPageSlideEffectMobModelU05.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
                zAreEqual = Intrinsics.areEqual(ugcLoraData.getHasAppliedPostProcessEffect(), Boolean.TRUE);
            }
            this.u = zAreEqual;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("restoreEffectFromDraft: currentPostImagePath = ");
            sb3.append(this.r);
            sb3.append(", currentPostImagePath = ");
            sb3.append(this.r);
            sb3.append(", currentFirstFrameImagePath = ");
            sb3.append(this.f13281t);
            sb3.append(", isCurrentFirstFrameImage = ");
            sb3.append(this.u);
            C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb3));
            s0(null);
        }
        if (this.a.LIZLLL(InfiniSaveDraftApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniSaveDraftApi.class, new ALambdaS893S0100000_9(this, 850));
        }
        if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS893S0100000_9(this, 851));
        }
        if (this.a.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS893S0100000_9(this, 852));
        }
    }

    @Override // X.C0GKB
    public final void LU0(Effect effect) {
        String sdk_extra;
        if (effect != null) {
            sdk_extra = effect.getSdk_extra();
        } else {
            sdk_extra = null;
        }
        int iLJ = C699860RQn.LJ(0, sdk_extra, "AIGCVideoDuration");
        if (iLJ > 0) {
            getCreationData().getPublishModel().setCoverTsp(iLJ);
        }
    }

    public static final void t0(String str) {
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (file.exists()) {
                ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearEffectCache: deleteFile ");
                sb.append(str);
                C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public final void s0(List<String> list) {
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(getCreationData().getEditContextModel().getCreationId(), DraftResourceType.ROOT);
        ArrayList arrayList = new ArrayList();
        arrayList.add(strLIZIZ);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_ADD);
    }

    @Override // X.C0GKB
    public final void Pe0(Effect effect) {
        String sdk_extra;
        InterfaceC741680SwN interfaceC741680SwNR5;
        if (effect != null) {
            sdk_extra = effect.getSdk_extra();
        } else {
            sdk_extra = null;
        }
        int iLJ = C699860RQn.LJ(0, sdk_extra, "AIGCVideoDuration");
        if (iLJ > 0) {
            long j = iLJ * 1000;
            InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = x0();
            if (infiniWindowsPreviewApiX0 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX0.r5()) != null) {
                interfaceC741680SwNR5.getEditor().LJIIJ().LJJLIIIIJ().LJIIJJI(1.0f, 0L, j, 0L, j, "AILoraPostProcessSetDuration");
            }
            getCreationData().getPublishModel().setCoverTsp(iLJ);
        }
    }

    @Override // X.C0GKB
    public final void c8(Function0<Unit> function0) {
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        String postProcessEffectUuid;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeEffect: currentPostEffect = ");
        sb.append(this.o);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = u0();
        if (editPageSlideEffectMobModelU0 != null && (aiCreationEditModel = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (postProcessEffectUuid = ugcLoraData.getPostProcessEffectUuid()) != null && postProcessEffectUuid.length() != 0 && postProcessEffectUuid != null) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS138S1200000_9(this, (InfiniAILoraPostProcessComponent) postProcessEffectUuid, (String) function0, (Function0<Unit>) 13));
        }
    }

    public InfiniAILoraPostProcessComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfiniAILoraPostProcessComponent";
        this.c = ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
        this.d = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(755));
        this.w = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 375));
        this.y = new AObjectS282S0100000_9(this, 14);
        this.z = new AObjectS282S0100000_9(this, 13);
    }

    @Override // X.C0GKB
    public final void BA0(C0GKO params) throws JSONException {
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU0;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        AICreationEditModel aiCreationEditModel2;
        AIGCUGCLORAData ugcLoraData2;
        Intrinsics.checkNotNullParameter(params, "params");
        this.q = params;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("original_pic_path", params.LIZ);
            jSONObject.put("result_pic_path", params.LIZIZ);
            jSONObject.put("gender", params.LIZLLL);
            jSONObject.put("info", params.LIZJ);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "InfiniAILoraPostProcess", "setRenderCache: renderCacheString = " + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            this.p = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU02 = u0();
            if (editPageSlideEffectMobModelU02 != null && (aiCreationEditModel2 = editPageSlideEffectMobModelU02.getAiCreationEditModel()) != null && (ugcLoraData2 = aiCreationEditModel2.getUgcLoraData()) != null) {
                ugcLoraData2.setPostProcessEffectRenderCacheString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.inf110", "serenca", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "InfiniAILoraPostProcess", e);
        }
        String parent = C1898770zOy.LIZ(params.LIZIZ, false).getParent();
        if (parent != null) {
            s0(CollectionsKt__CollectionsJVMKt.listOf(parent));
            if (((Boolean) AICreationLoraFixCoverForNotice.LIZ.getValue()).booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(parent);
                sb.append("/post.png");
                File fileLIZ = C1898770zOy.LIZ(StringBuilderCache.release(sb), false);
                if (fileLIZ.exists() && (editPageSlideEffectMobModelU0 = u0()) != null && (aiCreationEditModel = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
                    ugcLoraData.setPostResultPath(fileLIZ.getAbsolutePath());
                }
            }
        }
    }

    @Override // X.C0GKB
    public final void Uo0(Effect effect) {
        String postResultPath;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        String postWatermarkResultPath;
        AICreationEditModel aiCreationEditModel2;
        AIGCUGCLORAData ugcLoraData2;
        String postResultPath2;
        String postWatermarkResultPath2;
        AICreationEditModel aiCreationEditModel3;
        AIGCUGCLORAData ugcLoraData3;
        AICreationEditModel aiCreationEditModel4;
        AIGCUGCLORAData ugcLoraData4;
        AICreationEditModel aiCreationEditModel5;
        AIGCUGCLORAData ugcLoraData5;
        AICreationEditModel aiCreationEditModel6;
        AIGCUGCLORAData ugcLoraData6;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyEffect: effect = ");
        sb.append(effect);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        if (effect == null) {
            return;
        }
        this.u = true;
        String postResultPath3 = null;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(this, effect, 82));
        if (!this.v && getCreationData().realFromDraft()) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = u0();
            String postFirstFramePath = null;
            if (editPageSlideEffectMobModelU0 != null && (aiCreationEditModel6 = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData6 = aiCreationEditModel6.getUgcLoraData()) != null) {
                postResultPath3 = ugcLoraData6.getPostResultPath();
            }
            if (FileUtils.LIZ(postResultPath3)) {
                EditPageSlideEffectMobModel editPageSlideEffectMobModelU02 = u0();
                if (editPageSlideEffectMobModelU02 != null && (aiCreationEditModel5 = editPageSlideEffectMobModelU02.getAiCreationEditModel()) != null && (ugcLoraData5 = aiCreationEditModel5.getUgcLoraData()) != null) {
                    postFirstFramePath = ugcLoraData5.getPostFirstFramePath();
                }
                String str = "";
                if (FileUtils.LIZ(postFirstFramePath)) {
                    EditPageSlideEffectMobModel editPageSlideEffectMobModelU03 = u0();
                    if (editPageSlideEffectMobModelU03 == null || (aiCreationEditModel4 = editPageSlideEffectMobModelU03.getAiCreationEditModel()) == null || (ugcLoraData4 = aiCreationEditModel4.getUgcLoraData()) == null || (postResultPath2 = ugcLoraData4.getPostResultPath()) == null) {
                        postResultPath2 = "";
                    }
                    EditPageSlideEffectMobModel editPageSlideEffectMobModelU04 = u0();
                    if (editPageSlideEffectMobModelU04 == null || (aiCreationEditModel3 = editPageSlideEffectMobModelU04.getAiCreationEditModel()) == null || (ugcLoraData3 = aiCreationEditModel3.getUgcLoraData()) == null || (postWatermarkResultPath2 = ugcLoraData3.getPostWatermarkResultPath()) == null) {
                        postWatermarkResultPath2 = "";
                    }
                    if (postFirstFramePath == null) {
                        postFirstFramePath = "";
                    }
                    Vr(postResultPath2, postWatermarkResultPath2, postFirstFramePath);
                } else {
                    EditPageSlideEffectMobModel editPageSlideEffectMobModelU05 = u0();
                    if (editPageSlideEffectMobModelU05 == null || (aiCreationEditModel2 = editPageSlideEffectMobModelU05.getAiCreationEditModel()) == null || (ugcLoraData2 = aiCreationEditModel2.getUgcLoraData()) == null || (postResultPath = ugcLoraData2.getPostResultPath()) == null) {
                        postResultPath = "";
                    }
                    EditPageSlideEffectMobModel editPageSlideEffectMobModelU06 = u0();
                    if (editPageSlideEffectMobModelU06 != null && (aiCreationEditModel = editPageSlideEffectMobModelU06.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (postWatermarkResultPath = ugcLoraData.getPostWatermarkResultPath()) != null) {
                        str = postWatermarkResultPath;
                    }
                    onResponse(postResultPath, str);
                }
                this.v = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(List list) {
        int iIntValue;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ;
        MutableLiveData mutableLiveDataDg0;
        C723090SHw c723090SHw;
        AVMusic aVMusic;
        Integer numValueOf;
        InterfaceC741680SwN interfaceC741680SwNR52;
        PackEditorRuntime editor2;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ2;
        if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        String str = (String) list.get(0);
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(C2274291DtI.LJ(this).getContentResolver(), str);
        ClipComposer clipComposer = new ClipComposer();
        clipComposer.setFileUrl(str);
        clipComposer.setFileUri(str);
        clipComposer.setOriginWidth(imageInfo.getWidth());
        clipComposer.setOriginHeight(imageInfo.getHeight());
        clipComposer.setOriginMimeType(imageInfo.getMimeType());
        clipComposer.setOriginOrientation(imageInfo.getRotation());
        clipComposer.setFastImport(true);
        clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
        clipComposer.setType(InfiniResourceMode.IMAGE);
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = x0();
        if (infiniWindowsPreviewApiX0 != null) {
            PackEditorRuntime editor3 = infiniWindowsPreviewApiX0.r5().getEditor();
            editor3.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
            ThreadUtilsKt.runOnMainThread(new ALambdaS130S0400000_9(infiniWindowsPreviewApiX0, clipComposer, editor3.LJIIJ().LJJLIIIIJ().LJIILIIL(), editor3, 8));
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX02 = x0();
        if (infiniWindowsPreviewApiX02 != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApiX02.r5()) != null && (editor2 = interfaceC741680SwNR52.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ2 = editor2.LJIIJ()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ2.LJJJLL("aigc_sync");
        }
        boolean zYm0 = ym0();
        C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "InfiniAILoraPostProcess", "updatePacks isAppliedPostEffect = " + zYm0);
        if (!zYm0) {
            C0SH7 c0sh7 = (C0SH7) this.k.getValue(this, A[4]);
            if (c0sh7 != null && (mutableLiveDataDg0 = c0sh7.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue()) != null && (aVMusic = c723090SHw.LIZ) != null && (numValueOf = Integer.valueOf(aVMusic.duration)) != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 30000;
            }
            int i = iIntValue / 1000;
            if (!AICreationUgcLoraFixMusic.LIZ()) {
                int iMin = Math.min(i, 30);
                long j = iMin * 1000;
                InfiniWindowsPreviewApi infiniWindowsPreviewApiX03 = x0();
                if (infiniWindowsPreviewApiX03 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX03.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null && (interfaceC732090SguLJJLIIIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIIIJ()) != null) {
                    interfaceC732090SguLJJLIIIIJ.LJIIJJI(1.0f, 0L, j, 0L, j, "AILoraPostProcessMusicDuration");
                }
                getCreationData().getPublishModel().setCoverTsp(iMin);
            }
        }
    }

    @Override // X.C0GKB
    public final Object iY0(String str, Continuation<? super Effect> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect: effectId = ");
        sb.append(str);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
        IFetchEffectListener iFetchEffectListener = new IFetchEffectListener() { // from class: X.0G4R
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect2 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetchEffect: effect = ");
                sb2.append(effect);
                C1G59.LJIILJJIL(aIGCSyncEffect2, "InfiniAILoraPostProcess", StringBuilderCache.release(sb2));
                Continuation<Effect> continuation2 = safeContinuation;
                Result.m1866constructorimpl(effect);
                continuation2.resumeWith(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect2 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetchEffect: failedEffect = ");
                sb2.append(effect);
                sb2.append(", e = ");
                sb2.append(e);
                C1G59.LJII(aIGCSyncEffect2, "InfiniAILoraPostProcess", StringBuilderCache.release(sb2));
                Continuation<Effect> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }
        };
        aICreationEffectDownloader.getClass();
        AICreationEffectDownloader.LIZ(str, iFetchEffectListener);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.C0GKB
    public final void onResponse(String imagePath, String watermarkImagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(watermarkImagePath, "watermarkImagePath");
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResponse: imagePath = ");
        sb.append(imagePath);
        sb.append(", watermarkImagePath = ");
        sb.append(watermarkImagePath);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        this.r = imagePath;
        this.s = watermarkImagePath;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS64S2100000_9(this, imagePath, watermarkImagePath, 1));
    }

    @Override // X.C0GKB
    public final void Vr(String imagePath, String watermarkImagePath, String firstFrameImagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(watermarkImagePath, "watermarkImagePath");
        Intrinsics.checkNotNullParameter(firstFrameImagePath, "firstFrameImagePath");
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResponseWithFirstFrameImage: imagePath = ");
        sb.append(imagePath);
        sb.append(", watermarkImagePath = ");
        sb.append(watermarkImagePath);
        sb.append(", firstFrameImagePath = ");
        sb.append(firstFrameImagePath);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        this.r = imagePath;
        this.s = watermarkImagePath;
        this.f13281t = firstFrameImagePath;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS16S3100000_9(this, imagePath, watermarkImagePath, firstFrameImagePath, 2));
    }
}
