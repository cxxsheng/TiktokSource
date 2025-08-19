package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0GJ3;
import X.C0GJW;
import X.C0GK7;
import X.C0GKC;
import X.C0GKE;
import X.C0GKT;
import X.C0GKU;
import X.C0GKV;
import X.C0GKW;
import X.C0GKX;
import X.C0GKY;
import X.C0GKZ;
import X.C0GLT;
import X.C0GM5;
import X.C0GOD;
import X.C0T61;
import X.C0U8H;
import X.C0U93;
import X.C1374920lm3;
import X.C1776250wDM;
import X.C1898770zOy;
import X.C1G59;
import X.C416440GEl;
import X.C416920GGh;
import X.C417390GIc;
import X.C417420GIf;
import X.C417830GJu;
import X.C417920GKd;
import X.C418060GKr;
import X.C418320GLr;
import X.C418330GLs;
import X.C418540GMn;
import X.C424650GeC;
import X.C445820HTl;
import X.C500380Jd3;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417840GJv;
import X.InterfaceC417940GKf;
import X.InterfaceC418070GKs;
import X.InterfaceC418100GKv;
import X.InterfaceC418200GLf;
import X.InterfaceC418310GLq;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import Y.AObjectS282S0100000_9;
import Y.AObserverS241S0100000_9;
import android.net.Uri;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.setting.MobAigcFileDeleteExp;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$2;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.ShootModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes2.dex */
public final class UnifyAIGCEditMainComponent extends LogicComponent<InterfaceC417840GJv> implements InterfaceC417840GJv, InterfaceC1882870yzK, InterfaceC680210QfQ, CoroutineScope, InterfaceC762870TpS {
    public static final /* synthetic */ KProperty<Object>[] G;
    public final Lazy A;
    public boolean B;
    public long C;
    public boolean D;
    public final C418060GKr E;
    public final C679470QeE F;
    public final ObjectContainer a;
    public final C418320GLr b;
    public final Lazy c;
    public final CoroutineContext d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final Lazy i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13289m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13290t;
    public InterfaceC418100GKv u;
    public boolean v;
    public final C680160QfL w;
    public final C680160QfL x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "UnifyEditAIGCMainComponent";
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.F;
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
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final EditPageSlideEffectMobModel A0() {
        return (EditPageSlideEffectMobModel) this.z.getValue();
    }

    public final EditSlideSlipBottomStickerApi B0() {
        return (EditSlideSlipBottomStickerApi) this.w.getValue(this, G[16]);
    }

    public final InfiniAICreationComponent2 E0() {
        return (InfiniAICreationComponent2) this.r.getValue(this, G[12]);
    }

    public final C0GLT F0() {
        return (C0GLT) this.f13290t.getValue(this, G[14]);
    }

    public final C0U8H I0() {
        return (C0U8H) this.x.getValue(this, G[17]);
    }

    public final InterfaceC417940GKf O0() {
        return (InterfaceC417940GKf) this.k.getValue(this, G[5]);
    }

    public final boolean Q0() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, G[0]);
    }

    public final InterfaceC418200GLf t0() {
        return (InterfaceC418200GLf) this.n.getValue(this, G[8]);
    }

    public final C0GK7 u0() {
        return (C0GK7) this.j.getValue(this, G[4]);
    }

    public final InterfaceC741680SwN z0() {
        return (InterfaceC741680SwN) this.i.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC429780GmT) this.g.getValue(this, G[2])).ii1().LIZJ(this.E);
    }

    public final boolean s0() {
        AICreationEditModel aiCreationEditModel;
        AIGCNewPipelineData newPipelineData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = A0();
        if (editPageSlideEffectMobModelA0 != null && (aiCreationEditModel = editPageSlideEffectMobModelA0.getAiCreationEditModel()) != null && (newPipelineData = aiCreationEditModel.getNewPipelineData()) != null) {
            return Intrinsics.areEqual(newPipelineData.getCurrentNewPipeLine(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean D0() {
        AICreationEditModel aiCreationEditModel;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        boolean zLJIIJJI = UnifyAIGCEffectConfig.LJIIJJI(A0(), getCreationData().isFromCrash());
        if (!zLJIIJJI && (aiCreationEditModel = A0().getAiCreationEditModel()) != null) {
            aiCreationEditModel.setSynGeneratedResult(null);
        }
        return zLJIIJJI;
    }

    public final boolean N0() {
        AIGCUGCLORAData ugcLoraData;
        Boolean needGenerateSticker;
        if (Q0()) {
            AICreationEditModel aiCreationEditModel = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (needGenerateSticker = ugcLoraData.getNeedGenerateSticker()) != null) {
                return needGenerateSticker.booleanValue();
            }
            return false;
        }
        return CreationReviewerExtKt.LLJ(getCreationData());
    }

    public final String getStickerId() {
        String effectListString;
        Effect effect;
        String effectId;
        String customizedPropId = A0().getCustomizedPropId();
        if (customizedPropId == null) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = A0();
            if (editPageSlideEffectMobModelA0 == null || (effect = editPageSlideEffectMobModelA0.getEffect()) == null || (effectId = effect.getEffectId()) == null) {
                EditPageSlideEffectMobModel editPageSlideEffectMobModelA02 = A0();
                if (editPageSlideEffectMobModelA02 == null || (effectListString = editPageSlideEffectMobModelA02.getEffectListString()) == null) {
                    return "";
                }
                return effectListString;
            }
            return effectId;
        }
        return customizedPropId;
    }

    public final void P0() {
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        C694510R5y c694510R5ySf0;
        C694510R5y c694510R5yT41;
        C694510R5y<Unit> c694510R5y;
        C694510R5y<String> c694510R5y2;
        C694510R5y<C0GKX> c694510R5y3;
        C694510R5y<C0GKX> c694510R5y4;
        this.B = true;
        InfiniAICreationComponent2 infiniAICreationComponent2E0 = E0();
        if (infiniAICreationComponent2E0 != null && (c694510R5y4 = infiniAICreationComponent2E0.r) != null) {
            c694510R5y4.observe(this, new AObjectS282S0100000_9(this, 17));
        }
        InfiniAICreationComponent2 infiniAICreationComponent2E02 = E0();
        if (infiniAICreationComponent2E02 != null && (c694510R5y3 = infiniAICreationComponent2E02.q) != null) {
            c694510R5y3.observe(this, new AObjectS282S0100000_9(this, 18));
        }
        InfiniAICreationComponent2 infiniAICreationComponent2E03 = E0();
        if (infiniAICreationComponent2E03 != null && (c694510R5y2 = infiniAICreationComponent2E03.f13275t) != null) {
            c694510R5y2.observe(this, new AObjectS282S0100000_9(this, 19));
        }
        InfiniAICreationComponent2 infiniAICreationComponent2E04 = E0();
        if (infiniAICreationComponent2E04 != null && (c694510R5y = infiniAICreationComponent2E04.s) != null) {
            c694510R5y.observe(this, new AObjectS282S0100000_9(this, 20));
        }
        C680160QfL c680160QfL = this.f13289m;
        KProperty<?>[] kPropertyArr = G;
        C0GKU c0gku = (C0GKU) c680160QfL.getValue(this, kPropertyArr[7]);
        if (c0gku != null && (c694510R5yT41 = c0gku.T41()) != null) {
            c694510R5yT41.observe(this, new AObjectS282S0100000_9(this, 21));
        }
        C0GKU c0gku2 = (C0GKU) this.f13289m.getValue(this, kPropertyArr[7]);
        if (c0gku2 != null && (c694510R5ySf0 = c0gku2.sf0()) != null) {
            c694510R5ySf0.observe(this, new AObjectS282S0100000_9(this, 22));
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.p.getValue(this, kPropertyArr[10]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null) {
            C768780Tyz.LIZ(c1374920lm3LJ, this, new AObserverS241S0100000_9(this, 4));
        }
        C0GOD c0god = (C0GOD) this.q.getValue(this, kPropertyArr[11]);
        if (c0god != null) {
            c0god.J30(new ALambdaS893S0100000_9(this, 887));
        }
        if (this.a.LIZLLL(InfiniSaveDraftApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniSaveDraftApi.class, new ALambdaS893S0100000_9(this, 886));
        }
    }

    @Override // X.InterfaceC417840GJv
    public final void w0() {
        Boolean boolValueOf;
        List<String> rawMediaList;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        if (s0() && getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "main_aigc_unify", "beforeNextStep");
            InfiniAICreationComponent2 infiniAICreationComponent2E0 = E0();
            if (infiniAICreationComponent2E0 != null) {
                AICreationEditModel aiCreationEditModel = infiniAICreationComponent2E0.c.getAiCreationEditModel();
                if (aiCreationEditModel != null) {
                    Integer num = infiniAICreationComponent2E0.f13272J.get(Integer.valueOf(infiniAICreationComponent2E0.E));
                    if (num == null) {
                        num = 0;
                    }
                    aiCreationEditModel.setTryAgainCount(num);
                }
                infiniAICreationComponent2E0.t0();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isAICreationForSave: ");
                InfiniEditEffectData editPageEffectData2 = infiniAICreationComponent2E0.A0().getData().getEditPageEffectData();
                String mStickerID = null;
                if (editPageEffectData2 != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
                    boolValueOf = Boolean.valueOf(editPageSlideEffectMobModel.isAICreationForSave());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append("  rawMedias: ");
                AICreationEditModel aiCreationEditModel2 = infiniAICreationComponent2E0.c.getAiCreationEditModel();
                if (aiCreationEditModel2 != null) {
                    rawMediaList = aiCreationEditModel2.getRawMediaList();
                } else {
                    rawMediaList = null;
                }
                sb.append(rawMediaList);
                sb.append(" selectedPath: ");
                sb.append(infiniAICreationComponent2E0.c.getAiCreationSelectedImgPath());
                C417920GKd.LJFF(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("beforeNextStep: sticker id is ");
                InterfaceC741680SwN interfaceC741680SwNA0 = infiniAICreationComponent2E0.A0();
                if (interfaceC741680SwNA0 != null && (data = interfaceC741680SwNA0.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
                    mStickerID = editPageEffectData.getMStickerID();
                }
                sb2.append(mStickerID);
                String msg = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1G59.LJIILJJIL(C416440GEl.LIZIZ, "anchors", msg);
            }
        }
    }

    public final String x0() {
        String savePath;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationQueueInfo aiCreationQueueInfo2;
        List<AigcMedia> asyncGeneratedResult;
        AigcMedia aigcMedia;
        String bottomSlideIconCover;
        AICreationEditModel aiCreationEditModel = A0().getAiCreationEditModel();
        if (aiCreationEditModel != null && (bottomSlideIconCover = aiCreationEditModel.getBottomSlideIconCover()) != null) {
            return bottomSlideIconCover;
        }
        AICreationEditModel aiCreationEditModel2 = A0().getAiCreationEditModel();
        if (aiCreationEditModel2 != null && (aiCreationQueueInfo2 = aiCreationEditModel2.getAiCreationQueueInfo()) != null && (asyncGeneratedResult = aiCreationQueueInfo2.getAsyncGeneratedResult()) != null && (aigcMedia = (AigcMedia) CollectionsKt___CollectionsKt.firstOrNull((List) asyncGeneratedResult)) != null) {
            return aigcMedia.getPath();
        }
        AICreationEditModel aiCreationEditModel3 = A0().getAiCreationEditModel();
        if (aiCreationEditModel3 != null && (aiCreationQueueInfo = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
            savePath = aiCreationQueueInfo.getSavePath();
        } else {
            savePath = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(savePath);
        UnifyAIGCEditEffectComponent.Q.getClass();
        String str = UnifyAIGCEditEffectComponent.T;
        sb.append(str);
        if (!FileUtils.LIZ(StringBuilderCache.release(sb))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(savePath);
            sb2.append(UnifyAIGCEditEffectComponent.S);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(savePath);
        sb3.append(str);
        return StringBuilderCache.release(sb3);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "aigcLoadingApi", "getAigcLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "infiniAigcLoraApi", "getInfiniAigcLoraApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "unifyAIGCEffectApi", "getUnifyAIGCEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditEffectApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "aiCreationQueueApi", "getAiCreationQueueApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/AICreationQueueApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "unifyAIGCBottomApi", "getUnifyAIGCBottomApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/bottom/UnifyAIGCEditBottomSlideApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "infiniAICreationApi2", "getInfiniAICreationApi2()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationComponent2;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "unifyAigcCommonApi", "getUnifyAigcCommonApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationCommonApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "infiniAiCreationOldApi", "getInfiniAiCreationOldApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "unifyBottomApi", "getUnifyBottomApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/bottom/UnifyAIGCEditBottomSlideApiComponent;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(UnifyAIGCEditMainComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18};
    }

    @Override // X.InterfaceC417840GJv
    public final void LLJL() {
        Effect effectLJJIIZI;
        SlipEffect.SlipAIResult selectedData;
        String imgPath;
        SlipEffect.SlipAIResult selectedData2;
        String taskId;
        String effectId;
        Integer numValueOf;
        Integer numValueOf2;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationQueueInfo aiCreationQueueInfo2;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCoverImage: effect = ");
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = A0();
        if (editPageSlideEffectMobModelA0 != null) {
            effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(editPageSlideEffectMobModelA0);
        } else {
            effectLJJIIZI = null;
        }
        sb.append(effectLJJIIZI);
        sb.append(" in main");
        C417920GKd.LIZIZ(StringBuilderCache.release(sb));
        if (!s0()) {
            return;
        }
        InterfaceC418070GKs interfaceC418070GKs = (InterfaceC418070GKs) findReadyComponent(this, InterfaceC418070GKs.class);
        if (interfaceC418070GKs != null) {
            selectedData = interfaceC418070GKs.getSelectedData();
        } else {
            selectedData = null;
        }
        if (selectedData != null) {
            if (AigcRefactorMultiModeEnable.LIZ() && getCreationData().getPublishModel().isCoverImageEdited()) {
                return;
            }
            String draftDirFilePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) z0().getData().getOriginDataList())).getDraftDirFilePath();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setCoverImage: originalImageFilePath = ");
            sb2.append(draftDirFilePath);
            C417920GKd.LIZIZ(StringBuilderCache.release(sb2));
            CreationData creationData = getCreationData();
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && aiCreationEditModel.getBottomSlideIconCover() != null) {
                imgPath = C0GJW.LIZ(getCreationData());
            } else if (interfaceC418070GKs != null && (selectedData2 = interfaceC418070GKs.getSelectedData()) != null) {
                imgPath = selectedData2.getImgPath();
            } else {
                imgPath = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setCoverImage: imgPath = ");
            sb3.append(imgPath);
            C417920GKd.LIZIZ(StringBuilderCache.release(sb3));
            if (Intrinsics.areEqual(imgPath, draftDirFilePath)) {
                imgPath = null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setCoverImage: processed imgPath = ");
            sb4.append(imgPath);
            C417920GKd.LIZIZ(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("setCoverImage: isCoverImageEdited = ");
            sb5.append(getCreationData().getPublishModel().isCoverImageEdited());
            sb5.append(", coverImagePath = ");
            sb5.append(getCreationData().getPublishModel().getCoverImagePath());
            C417920GKd.LIZIZ(StringBuilderCache.release(sb5));
            if (getCreationData().getPublishModel().isCoverImageEdited()) {
                getCreationData().getPublishModel().setCoverImageEdited(false);
                String coverImagePath = getCreationData().getPublishModel().getCoverImagePath();
                if (coverImagePath != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(C1898770zOy.LIZ(coverImagePath, false));
                    if (MobAigcFileDeleteExp.INSTANCE.getEnable()) {
                        String creationId = getCreationData().getEditContextModel().getCreationId();
                        if (creationId == null) {
                            creationId = C500380Jd3.LIZ();
                        }
                        AICreationEditModel aiCreationEditModel2 = A0().getAiCreationEditModel();
                        if (aiCreationEditModel2 != null && (aiCreationQueueInfo2 = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
                            taskId = aiCreationQueueInfo2.getTaskId();
                        } else {
                            taskId = null;
                        }
                        Effect effectLJJIIZI2 = CreationReviewerExtKt.LJJIIZI(A0());
                        if (effectLJJIIZI2 != null) {
                            effectId = effectLJJIIZI2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        AICreationEditModel aiCreationEditModel3 = A0().getAiCreationEditModel();
                        if (aiCreationEditModel3 != null && (aiCreationQueueInfo = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                            numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus());
                        } else {
                            numValueOf = null;
                        }
                        AICreationEditModel aiCreationEditModel4 = A0().getAiCreationEditModel();
                        if (aiCreationEditModel4 != null) {
                            numValueOf2 = Integer.valueOf(aiCreationEditModel4.getAigcType());
                        } else {
                            numValueOf2 = null;
                        }
                        InfiniAIStickerMobExtKt.LJI(numValueOf, coverImagePath, numValueOf2, creationId, taskId, effectId, Log.getStackTraceString(new Throwable()));
                    }
                }
            }
            if (getCreationData().getPublishModel().getCoverImagePath() != null) {
                getCreationData().getPublishModel().setCoverImagePath(null);
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData2 != null) {
                infiniPackData2.setCoverUrl(imgPath);
            }
            getCreationData().getPublishModel().setCoverImagePath(imgPath);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("setCoverImage: imgPath = ");
            sb6.append(imgPath);
            sb6.append(", coverUrl = ");
            sb6.append(z0().getData().getCoverUrl());
            sb6.append(", coverImagePath = ");
            sb6.append(getCreationData().getPublishModel().getCoverImagePath());
            C417920GKd.LIZIZ(StringBuilderCache.release(sb6));
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            if (imgPath != null) {
                imagePipeline.evictFromCache(Uri.parse(imgPath));
            }
            C445820HTl.LIZIZ(imgPath);
            return;
        }
        if (AigcRefactorMultiModeEnable.LIZ()) {
            if (getCreationData().getEditorData().getPackData().size() > 1) {
                C417920GKd.LIZIZ("slides reset cover null");
                getCreationData().getPublishModel().setCoverImagePath(null);
                for (InfiniPackData infiniPackData3 : getCreationData().getEditorData().getPackData()) {
                    if (InfiniPackDataReviewerExtKt.LJJJJJL(infiniPackData3)) {
                        infiniPackData3.setCoverUrl(null);
                    }
                }
            } else {
                String coverImagePath2 = getCreationData().getPublishModel().getCoverImagePath();
                if (coverImagePath2 == null || coverImagePath2.length() == 0) {
                    getCreationData().getPublishModel().setCoverImagePath(C0GJW.LIZ(getCreationData()));
                }
                InfiniPackData infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
                if (infiniPackData4 != null) {
                    String coverUrl = infiniPackData4.getCoverUrl();
                    if (coverUrl == null || coverUrl.length() == 0) {
                        infiniPackData4.setCoverUrl(C0GJW.LIZ(getCreationData()));
                    }
                    if (infiniPackData4.getAigcSetCoverBySelf() == null) {
                        infiniPackData4.setAigcSetCoverBySelf(Boolean.TRUE);
                    }
                }
            }
            C417920GKd.LIZIZ("setCoverImage: coverUrl = " + z0().getData().getCoverUrl() + ", coverImagePath = " + getCreationData().getPublishModel().getCoverImagePath());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0179  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 865
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent.onCreate():void");
    }

    @Override // X.InterfaceC417840GJv
    public final void Fc(C416920GGh c416920GGh) {
        InterfaceC418100GKv interfaceC418100GKv = this.u;
        if (interfaceC418100GKv != null) {
            interfaceC418100GKv.Fc(c416920GGh);
        }
    }

    @Override // X.InterfaceC417840GJv
    public final void vh(C0GJ3 resultGetter) {
        Intrinsics.checkNotNullParameter(resultGetter, "resultGetter");
        InterfaceC418100GKv interfaceC418100GKv = this.u;
        if (interfaceC418100GKv != null) {
            interfaceC418100GKv.vh(resultGetter);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC417840GJv
    public final void ea0(AICreationTaskInfo aICreationTaskInfo) {
        W0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_GENERATE, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), aICreationTaskInfo, (Function0) new ALambdaS840S0100000_9(this, 399), (C416920GGh) (0 == true ? 1 : 0), 1661));
    }

    public final void T0(boolean z) {
        if (z) {
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApiB0 = B0();
            if (editSlideSlipBottomStickerApiB0 != null) {
                editSlideSlipBottomStickerApiB0.LLJLILLLLZIIL();
            }
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApiB02 = B0();
            if (editSlideSlipBottomStickerApiB02 != null) {
                editSlideSlipBottomStickerApiB02.LLJJ(true);
            }
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApiB03 = B0();
            if (editSlideSlipBottomStickerApiB03 != null) {
                editSlideSlipBottomStickerApiB03.v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason.AIGC_GENERATING);
            }
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApiB04 = B0();
            if (editSlideSlipBottomStickerApiB04 != null) {
                editSlideSlipBottomStickerApiB04.R2();
            }
            C0U8H c0u8hI0 = I0();
            if (c0u8hI0 != null) {
                c0u8hI0.LLJLILLLLZIIL();
            }
            C0U8H c0u8hI02 = I0();
            if (c0u8hI02 != null) {
                c0u8hI02.LLJJ(true);
            }
            C0U8H c0u8hI03 = I0();
            if (c0u8hI03 != null) {
                c0u8hI03.v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason.AIGC_GENERATING);
            }
            C0U8H c0u8hI04 = I0();
            if (c0u8hI04 != null) {
                c0u8hI04.R2();
                return;
            }
            return;
        }
        if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS893S0100000_9(this, 889));
        }
        if (!this.a.LIZLLL(C0U8H.class)) {
            return;
        }
        whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS893S0100000_9(this, 890));
    }

    public final void U0(C0GKX c0gkx) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_unify: updateAsyncUIOnQueueState status=");
        sb.append(c0gkx);
        C1G59.LJII(c1776250wDM, "main_aigc_unify", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aigc_unify: updateAsyncUIOnQueueState status=");
        sb2.append(c0gkx);
        C1G59.LJII(c1776250wDM, "main_aigc_unify", StringBuilderCache.release(sb2));
        String draftDirFilePath = getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
        if (c0gkx instanceof C417420GIf) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS185S1100000_9(this, draftDirFilePath, 12));
            return;
        }
        if (c0gkx instanceof C0GKY) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS185S1100000_9(this, draftDirFilePath, 13));
            return;
        }
        if (c0gkx instanceof C417390GIc) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(this, c0gkx, 89));
        } else if (c0gkx instanceof C0GKT) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(this, c0gkx, 90));
        } else {
            if (!(c0gkx instanceof C0GKV)) {
                return;
            }
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(this, c0gkx, 91));
        }
    }

    public final void V0(C0GKX c0gkx) {
        AICreationEditModel aiCreationEditModel;
        AICreationEditModel aiCreationEditModel2;
        AICreationEditModel aiCreationEditModel3;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_unify: updateUIOnRequestState status=");
        sb.append(c0gkx);
        C1G59.LJII(c1776250wDM, "main_aigc_unify", StringBuilderCache.release(sb));
        int aigcType = -1;
        if (c0gkx instanceof C0GKY) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(c0gkx, this, 92));
            String stickerId = getStickerId();
            EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = A0();
            if (editPageSlideEffectMobModelA0 != null && (aiCreationEditModel3 = editPageSlideEffectMobModelA0.getAiCreationEditModel()) != null) {
                aigcType = aiCreationEditModel3.getAigcType();
            }
            C0GKC.LIZIZ(N0(), stickerId, aigcType, this.C);
            return;
        }
        if (c0gkx instanceof C417390GIc) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS840S0100000_9(this, 402));
            String stickerId2 = getStickerId();
            EditPageSlideEffectMobModel editPageSlideEffectMobModelA02 = A0();
            if (editPageSlideEffectMobModelA02 != null && (aiCreationEditModel2 = editPageSlideEffectMobModelA02.getAiCreationEditModel()) != null) {
                aigcType = aiCreationEditModel2.getAigcType();
            }
            C0GKC.LIZ(true, stickerId2, aigcType, this.C, N0(), null);
            return;
        }
        if (c0gkx instanceof C0GKT) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(c0gkx, this, 93));
            String stickerId3 = getStickerId();
            EditPageSlideEffectMobModel editPageSlideEffectMobModelA03 = A0();
            if (editPageSlideEffectMobModelA03 != null && (aiCreationEditModel = editPageSlideEffectMobModelA03.getAiCreationEditModel()) != null) {
                aigcType = aiCreationEditModel.getAigcType();
            }
            C0GKC.LIZ(false, stickerId3, aigcType, this.C, N0(), ((C0GKT) c0gkx).LIZIZ);
            return;
        }
        if (!(c0gkx instanceof C0GKZ)) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS840S0100000_9(this, 403));
    }

    public final void W0(C418330GLs c418330GLs) {
        C418330GLs c418330GLsLIZLLL;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        C694510R5y<C418330GLs> c694510R5yLLLLJI2;
        if (c418330GLs.LIZIZ == AIGCLoadingEnum.AIGC_PROGRESS && Intrinsics.areEqual(getCreationData().getEditReportModel().getEnterFrom(), "aigc_create_page") && CreationReviewerExtKt.y(getCreationData())) {
            final Effect effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(A0());
            final Integer num = null;
            final CreationData creationData = getCreationData();
            final Boolean bool = Boolean.TRUE;
            final String str = "ai_creation";
            final String str2 = "album";
            TrackExtKt$asTrackingContext$2 trackExtKt$asTrackingContext$2LIZJ = null;
            final Integer numValueOf = Integer.valueOf(C0GM5.LIZ(CreationReviewerExtKt.LJJIIZI(A0()), null) * 1000);
            final boolean zLLJJJIL = CreationReviewerExtKt.LLJJJIL(getCreationData());
            final String strLJJIIZ = CreationReviewerExtKt.LJJIIZ(getCreationData());
            if (creationData != null) {
                trackExtKt$asTrackingContext$2LIZJ = C0T61.LIZJ(creationData);
            }
            CreativeMonitorExperiment.LJFF("upload_prop_content_finish", trackExtKt$asTrackingContext$2LIZJ, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobUploadPropContentFinish$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String id;
                    String recId;
                    String creationId;
                    String shootWay;
                    String plusIconType;
                    String enterFrom;
                    String propSelectFrom;
                    Integer numValueOf2;
                    String fromPropEffectId;
                    Integer numValueOf3;
                    String strLJIIJ;
                    String original_effect_id;
                    int iIntValue;
                    EditReportModel editReportModel;
                    Map<String, Map<String, String>> presetTrackParamsForEvents;
                    Map<String, String> map;
                    RecordPropModel recordPropModel;
                    InfiniShootModel shootModel;
                    ShootModel draftShootModel;
                    EditReportModel editReportModel2;
                    InfiniPassThroughData passThroughData;
                    EditReportModel editReportModel3;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    Effect effect = effectLJJIIZI;
                    if (effect != null) {
                        id = effect.getId();
                    } else {
                        id = null;
                    }
                    creativeMobEvent.appendParam("prop_id", id);
                    Effect effect2 = effectLJJIIZI;
                    if (effect2 == null || (recId = effect2.getRecId()) == null) {
                        recId = "0";
                    }
                    creativeMobEvent.appendParam("prop_req_id", recId);
                    creativeMobEvent.appendParam("impr_position", num);
                    CreationData creationData2 = creationData;
                    if (creationData2 != null) {
                        creationId = creationData2.getEditContextModel().getCreationId();
                        if (creationId == null) {
                            creationId = C500380Jd3.LIZ();
                        }
                    } else {
                        creationId = null;
                    }
                    creativeMobEvent.appendParam("creation_id", creationId);
                    CreationData creationData3 = creationData;
                    if (creationData3 != null && (editReportModel3 = creationData3.getEditReportModel()) != null) {
                        shootWay = editReportModel3.getShootWay();
                    } else {
                        shootWay = null;
                    }
                    creativeMobEvent.appendParam("shoot_way", shootWay);
                    CreationData creationData4 = creationData;
                    if (creationData4 != null && (passThroughData = creationData4.getPassThroughData()) != null) {
                        plusIconType = passThroughData.getPlusIconType();
                    } else {
                        plusIconType = null;
                    }
                    creativeMobEvent.appendParam("plus_icon_type", plusIconType);
                    creativeMobEvent.appendParam("is_default_prop", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
                    CreationData creationData5 = creationData;
                    if (creationData5 != null && (editReportModel2 = creationData5.getEditReportModel()) != null) {
                        enterFrom = editReportModel2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    creativeMobEvent.appendParam("enter_from", enterFrom);
                    CreationData creationData6 = creationData;
                    if (creationData6 != null) {
                        propSelectFrom = creationData6.getPropSelectFrom();
                    } else {
                        propSelectFrom = null;
                    }
                    creativeMobEvent.appendParam("prop_selected_from", propSelectFrom);
                    creativeMobEvent.appendParam("tab_type", str);
                    CreationData creationData7 = creationData;
                    if (creationData7 != null && (shootModel = creationData7.getShootModel()) != null && (draftShootModel = shootModel.getDraftShootModel()) != null) {
                        numValueOf2 = Integer.valueOf(draftShootModel.getLastCameraPosition());
                    } else {
                        numValueOf2 = null;
                    }
                    creativeMobEvent.appendParam("camera_direction", C424650GeC.LIZ(numValueOf2));
                    CreationData creationData8 = creationData;
                    if (creationData8 != null && (recordPropModel = creationData8.getRecordPropModel()) != null) {
                        fromPropEffectId = recordPropModel.getFromPropEffectId();
                    } else {
                        fromPropEffectId = null;
                    }
                    creativeMobEvent.appendParam("from_prop_id", fromPropEffectId);
                    creativeMobEvent.appendParam("record_mode", "ai_creation");
                    Effect effect3 = effectLJJIIZI;
                    if (effect3 != null) {
                        numValueOf3 = Integer.valueOf(effect3.getProvider());
                    } else {
                        numValueOf3 = null;
                    }
                    creativeMobEvent.appendParam("effect_provider", numValueOf3);
                    creativeMobEvent.appendParam("upload_method", str2);
                    Effect effect4 = effectLJJIIZI;
                    if (effect4 != null) {
                        strLJIIJ = C418540GMn.LJIIJ(effect4);
                    } else {
                        strLJIIJ = null;
                    }
                    creativeMobEvent.appendParam("aigc_type", strLJIIJ);
                    Effect effect5 = effectLJJIIZI;
                    if (effect5 != null) {
                        original_effect_id = effect5.getOriginal_effect_id();
                    } else {
                        original_effect_id = null;
                    }
                    creativeMobEvent.appendParam("original_prop_id", original_effect_id);
                    Integer num2 = numValueOf;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 999999;
                    }
                    creativeMobEvent.appendParam("aigc_estimated_duration", iIntValue);
                    creativeMobEvent.appendParam("aigc_loading_type", InfiniAIStickerMobExtKt.LIZ(numValueOf, null));
                    creativeMobEvent.appendParam("is_multi_content", zLLJJJIL ? 1 : 0);
                    creativeMobEvent.appendParamIfNotNull("aigc_mix_type", strLJJIIZ);
                    CreationData creationData9 = creationData;
                    if (creationData9 != null && (editReportModel = creationData9.getEditReportModel()) != null && (presetTrackParamsForEvents = editReportModel.getPresetTrackParamsForEvents()) != null && (map = presetTrackParamsForEvents.get("upload_prop_content_finish")) != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        InterfaceC417940GKf interfaceC417940GKfO0 = O0();
        if (interfaceC417940GKfO0 == null || (c694510R5yLLLLJI2 = interfaceC417940GKfO0.LLLLJI()) == null || (c418330GLsLIZLLL = c694510R5yLLLLJI2.LIZLLL()) == null) {
            c418330GLsLIZLLL = c418330GLs;
        }
        InterfaceC417940GKf interfaceC417940GKfO02 = O0();
        if (interfaceC417940GKfO02 != null && (c694510R5yLLLLJI = interfaceC417940GKfO02.LLLLJI()) != null) {
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = c418330GLs.LIZ;
            if (unifyAIGCLoadingSceneDisplay == null) {
                unifyAIGCLoadingSceneDisplay = c418330GLsLIZLLL.LIZ;
            }
            AIGCLoadingEnum aIGCLoadingEnum = c418330GLs.LIZIZ;
            if (aIGCLoadingEnum == null) {
                aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
            }
            String str3 = c418330GLs.LIZJ;
            if (str3 == null) {
                str3 = c418330GLsLIZLLL.LIZJ;
            }
            UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = c418330GLs.LJFF;
            if (unifyAIGCEditLoadingRetryState == null) {
                unifyAIGCEditLoadingRetryState = c418330GLsLIZLLL.LJFF;
            }
            AigcClickType aigcClickType = c418330GLs.LJI;
            if (aigcClickType == null) {
                aigcClickType = c418330GLsLIZLLL.LJI;
            }
            AICreationTaskInfo aICreationTaskInfo = c418330GLs.LJII;
            if (aICreationTaskInfo == null) {
                aICreationTaskInfo = c418330GLsLIZLLL.LJII;
            }
            Function0<Unit> function0 = c418330GLs.LJIIIIZZ;
            if (function0 == null) {
                function0 = c418330GLsLIZLLL.LJIIIIZZ;
            }
            C417830GJu.LIZ(c694510R5yLLLLJI, C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str3, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, null, 1560));
        }
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [X.0GKr] */
    public UnifyAIGCEditMainComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = diContainer;
        this.b = initData;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 396));
        new C694510R5y();
        new C692300Qyv(Boolean.FALSE);
        this.d = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 397));
        this.j = C680170QfM.LIZIZ(diContainer, C0GK7.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.f13289m = C680170QfM.LIZIZ(diContainer, C0GKU.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC418200GLf.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0GKW.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.r = C680170QfM.LIZIZ(diContainer, InfiniAICreationComponent2.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0GKE.class);
        this.f13290t = C680170QfM.LIZIZ(diContainer, C0GLT.class);
        C680170QfM.LIZIZ(diContainer, C0GKW.class);
        this.w = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.x = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(762));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 398));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 400));
        this.C = -1L;
        this.E = new InterfaceC429680GmJ() { // from class: X.0GKr
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x014b  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0150  */
            /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC429680GmJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onActivityResult(int r8, int r9, android.content.Intent r10) {
                /*
                    Method dump skipped, instructions count: 338
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C418060GKr.onActivityResult(int, int, android.content.Intent):boolean");
            }
        };
        this.F = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }
}
