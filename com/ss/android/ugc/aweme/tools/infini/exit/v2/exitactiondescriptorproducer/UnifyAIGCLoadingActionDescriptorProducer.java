package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C0GK0;
import X.C0S0Y;
import X.C0SG4;
import X.C0TMK;
import X.C0TQ4;
import X.C1385760m3X;
import X.C19781212Kx;
import X.C2268221DjV;
import X.C416920GGh;
import X.C417830GJu;
import X.C418330GLs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC417940GKf;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC741680SwN;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingProgressingDraft;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes50.dex */
public final class UnifyAIGCLoadingActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final InterfaceC756950Tfu g;
    public final C0SG4 h;
    public final InterfaceC730710Seg i;
    public final C680160QfL j;
    public final C680160QfL k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC418310GLq LIZLLL() {
        return (InterfaceC418310GLq) this.j.getValue(this, l[4]);
    }

    public final CreationData LJ() {
        return (CreationData) this.f.getValue(this, l[3]);
    }

    public final InterfaceC417940GKf LJFF() {
        return (InterfaceC417940GKf) this.d.getValue(this, l[1]);
    }

    public final void LIZJ() {
        LJII(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_EXIT, (String) null, (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, AigcClickType.EXIT, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 1981));
    }

    public final void LIZIZ() {
        String taskId;
        InterfaceC417940GKf interfaceC417940GKfLJFF = LJFF();
        if (interfaceC417940GKfLJFF == null || (taskId = interfaceC417940GKfLJFF.getTaskId()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UnifyAIGCLoadingActionDescriptorProducer$deleteAITask$1$1(taskId, this, null), 3, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyAIGCLoadingActionDescriptorProducer.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyAIGCLoadingActionDescriptorProducer.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyAIGCLoadingActionDescriptorProducer.class, "unifyTaskLogicApi", "getUnifyTaskLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditTaskLogicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyAIGCLoadingActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyAIGCLoadingActionDescriptorProducer.class, "aiCreationNewApi", "getAiCreationNewApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyAIGCLoadingActionDescriptorProducer.class, "aiRootApi", "getAiRootApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/root/InfiniAigcEditRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void LJI(AigcClickType aigcClickType) {
        String taskId;
        C0GK0 c0gk0;
        InterfaceC417940GKf interfaceC417940GKfLJFF = LJFF();
        if (interfaceC417940GKfLJFF != null && (taskId = interfaceC417940GKfLJFF.getTaskId()) != null && taskId.length() != 0 && taskId != null && (c0gk0 = (C0GK0) this.e.getValue(this, l[2])) != null) {
            c0gk0.Y60(taskId, new ALambdaS884S0100000_53(this, 136));
        }
    }

    public final void LJII(C418330GLs c418330GLs) {
        C418330GLs c418330GLsLIZLLL;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        C694510R5y<C418330GLs> c694510R5yLLLLJI2;
        InterfaceC417940GKf interfaceC417940GKfLJFF = LJFF();
        if (interfaceC417940GKfLJFF == null || (c694510R5yLLLLJI2 = interfaceC417940GKfLJFF.LLLLJI()) == null || (c418330GLsLIZLLL = c694510R5yLLLLJI2.LIZLLL()) == null) {
            c418330GLsLIZLLL = c418330GLs;
        }
        InterfaceC417940GKf interfaceC417940GKfLJFF2 = LJFF();
        if (interfaceC417940GKfLJFF2 != null && (c694510R5yLLLLJI = interfaceC417940GKfLJFF2.LLLLJI()) != null) {
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = c418330GLs.LIZ;
            if (unifyAIGCLoadingSceneDisplay == null) {
                unifyAIGCLoadingSceneDisplay = c418330GLsLIZLLL.LIZ;
            }
            AIGCLoadingEnum aIGCLoadingEnum = c418330GLs.LIZIZ;
            if (aIGCLoadingEnum == null) {
                aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
            }
            String str = c418330GLs.LIZJ;
            if (str == null) {
                str = c418330GLsLIZLLL.LIZJ;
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
            C417830GJu.LIZ(c694510R5yLLLLJI, C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, null, 1560));
        }
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayJd1;
        AICreationQueueInfo aiCreationQueueInfo;
        boolean z;
        InterfaceC756060TeT interfaceC756060TeT;
        InterfaceC417940GKf interfaceC417940GKfLJFF;
        boolean z2;
        boolean z3;
        InterfaceC417940GKf interfaceC417940GKfLJFF2;
        InterfaceC417940GKf interfaceC417940GKfLJFF3;
        InterfaceC418310GLq interfaceC418310GLqLIZLLL;
        Integer numOo;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        InterfaceC417940GKf interfaceC417940GKfLJFF4 = LJFF();
        if (interfaceC417940GKfLJFF4 != null) {
            unifyAIGCLoadingSceneDisplayJd1 = interfaceC417940GKfLJFF4.jd1();
        } else {
            unifyAIGCLoadingSceneDisplayJd1 = null;
        }
        if (unifyAIGCLoadingSceneDisplayJd1 != UnifyAIGCLoadingSceneDisplay.PROP) {
            return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
        }
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) this.g.LJJIJLIJ());
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo();
        } else {
            aiCreationQueueInfo = null;
        }
        if (aiCreationQueueInfo != null && aiCreationQueueInfo.isInProgress()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC417940GKf interfaceC417940GKfLJFF5 = LJFF();
        if (interfaceC417940GKfLJFF5 != null && interfaceC417940GKfLJFF5.gg()) {
            if (LJ().realFromDraft() && !z) {
                if (AIGCRetryConfig.LIZ() && aiCreationQueueInfo != null && aiCreationQueueInfo.isFailed()) {
                    return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 137));
                }
                return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
            }
            InterfaceC417940GKf interfaceC417940GKfLJFF6 = LJFF();
            if (interfaceC417940GKfLJFF6 == null || interfaceC417940GKfLJFF6.getTaskId() == null || (AIGCRetryConfig.LIZ() && aiCreationQueueInfo != null && aiCreationQueueInfo.isFailed())) {
                InterfaceC418310GLq interfaceC418310GLqLIZLLL2 = LIZLLL();
                if ((interfaceC418310GLqLIZLLL2 != null && interfaceC418310GLqLIZLLL2.Y0()) || ((interfaceC756060TeT = (InterfaceC756060TeT) this.k.getValue(this, l[5])) != null && interfaceC756060TeT.Y0())) {
                    return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 138));
                }
                return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 139));
            }
            InterfaceC418310GLq interfaceC418310GLqLIZLLL3 = LIZLLL();
            if (interfaceC418310GLqLIZLLL3 != null && interfaceC418310GLqLIZLLL3.Y0() && (interfaceC418310GLqLIZLLL = LIZLLL()) != null && (numOo = interfaceC418310GLqLIZLLL.Oo()) != null && numOo.intValue() == 3002467 && !LJ().realFromDraft()) {
                return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 140));
            }
            InterfaceC417940GKf interfaceC417940GKfLJFF7 = LJFF();
            if ((interfaceC417940GKfLJFF7 != null && interfaceC417940GKfLJFF7.Iz()) || ((interfaceC417940GKfLJFF = LJFF()) != null && interfaceC417940GKfLJFF.ZO())) {
                return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 141));
            }
            if (C0TMK.LIZIZ(LJ()) == null) {
                return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 142));
            }
            if (!AICreationCancelInProgressTask.LIZIZ() || !SupportUnifyAIGCEditLoadingProgressingDraft.INSTANCE.getConfig().getEnable() || (interfaceC417940GKfLJFF2 = LJFF()) == null || !interfaceC417940GKfLJFF2.Ml() || (AIGCRetryConfig.LIZ() && aiCreationQueueInfo != null && aiCreationQueueInfo.isInProgress() && (interfaceC417940GKfLJFF3 = LJFF()) != null && interfaceC417940GKfLJFF3.Tv())) {
                if (AICreationCancelInProgressTask.LIZ() == 1) {
                    return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 144));
                }
                InterfaceC417940GKf interfaceC417940GKfLJFF8 = LJFF();
                if (interfaceC417940GKfLJFF8 != null && interfaceC417940GKfLJFF8.Ml()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && CreationReviewerExtKt.LLLIIIIL(LJ())) {
                    C2268221DjV.LIZ().LJJLL();
                    C0TQ4 c0tq4 = C0TQ4.LIZ;
                    C2268221DjV.LIZ().LJJLL();
                    if (!Intrinsics.areEqual(c0tq4.LIZJ(C19781212Kx.LIZ, null), "album_panel")) {
                        if (!InfiniExitPageExtKt.LIZ(this.g, this.i, this.h, false, null, 24) && !InfiniExitPageExtKt.LIZIZ(LJ())) {
                            return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "FromDraftDirectExit", new ALambdaS884S0100000_53(this, 135));
                        }
                        return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "UnifyAIGCLoadingActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{new C0S0Y("放弃修改", Integer.valueOf(R.drawable.__res_0x7f082593), true, null, new ALambdaS937S0100000_53(this, 149), 8), new C0S0Y("保存修改", Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS937S0100000_53(this, 150), 12)})), 4);
                    }
                }
                InterfaceC417940GKf interfaceC417940GKfLJFF9 = LJFF();
                if (interfaceC417940GKfLJFF9 != null && interfaceC417940GKfLJFF9.Ml() && CreationReviewerExtKt.LLLIIII(LJ()) && !SupportUnifyAIGCEditLoadingProgressingDraft.INSTANCE.getConfig().getEnable()) {
                    return QuickShootExitActionDescriptorProducerKt.LIZ(this.b, "UnifyAIGCLoadingActionDescriptorProducer", anchorView);
                }
                if (AICreationCancelInProgressTask.LIZ() == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    String string = anchorView.getContext().getString(R.string.__res_0x7f110bdc);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C0S0Y c0s0y = new C0S0Y(string, Integer.valueOf(R.drawable.__res_0x7f082590), false, null, new ALambdaS937S0100000_53(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 12);
                    String string2 = anchorView.getContext().getString(R.string.__res_0x7f1103ae);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "UnifyAIGCLoadingActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, new C0S0Y(string2, Integer.valueOf(R.drawable.__res_0x7f082593), true, null, new ALambdaS937S0100000_53(this, 145), 8)})), 4);
                }
                String string3 = anchorView.getContext().getString(R.string.__res_0x7f114e3a);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                C0S0Y c0s0y2 = new C0S0Y(string3, Integer.valueOf(R.drawable.__res_0x7f08258f), true, null, new ALambdaS937S0100000_53(this, 146), 8);
                String string4 = anchorView.getContext().getString(R.string.__res_0x7f114e38);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "UnifyAIGCLoadingActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y2, new C0S0Y(string4, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS937S0100000_53(this, 148), 12)})), 4);
            }
            return ExitActionDescriptorExtKt.LJ("UnifyAIGCLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 143));
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public UnifyAIGCLoadingActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZ(diContainer, Activity.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0GK0.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.h = (C0SG4) diContainer.LJII(null, C0SG4.class);
        this.i = (InterfaceC730710Seg) diContainer.LJIILIIL(null, InterfaceC730710Seg.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC756060TeT.class);
    }
}
