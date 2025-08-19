package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C0GK0;
import X.C0S0Y;
import X.C0SG4;
import X.C0TQ4;
import X.C1385760m3X;
import X.C19781212Kx;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC417940GKf;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingProgressingDraft;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes50.dex */
public final class AILivePhotoActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13333m;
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
    public final C680160QfL l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.f.getValue(this, f13333m[3]);
    }

    public final InterfaceC417940GKf LIZJ() {
        return (InterfaceC417940GKf) this.d.getValue(this, f13333m[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AILivePhotoActionDescriptorProducer.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AILivePhotoActionDescriptorProducer.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AILivePhotoActionDescriptorProducer.class, "unifyTaskLogicApi", "getUnifyTaskLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditTaskLogicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AILivePhotoActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AILivePhotoActionDescriptorProducer.class, "aiCreationNewApi", "getAiCreationNewApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AILivePhotoActionDescriptorProducer.class, "aiRootApi", "getAiRootApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/root/InfiniAigcEditRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AILivePhotoActionDescriptorProducer.class, "aiLivePhotoApi", "getAiLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniAILivePhotoComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        f13333m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void LIZLLL(AigcClickType aigcClickType) {
        InterfaceC417940GKf interfaceC417940GKfLIZJ;
        MutableLiveData<Unit> mutableLiveData;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LIZIZ());
        String taskId = null;
        if (aigcLivePhotoInfoLJJIIJ != null) {
            taskId = aigcLivePhotoInfoLJJIIJ.getTaskId();
        }
        if ((taskId == null || taskId.length() == 0) && ((interfaceC417940GKfLIZJ = LIZJ()) == null || (taskId = interfaceC417940GKfLIZJ.getTaskId()) == null || taskId.length() == 0 || taskId == null)) {
            return;
        }
        C680160QfL c680160QfL = this.l;
        KProperty<?>[] kPropertyArr = f13333m;
        InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) c680160QfL.getValue(this, kPropertyArr[6]);
        if (infiniAILivePhotoComponent != null && (mutableLiveData = infiniAILivePhotoComponent.g) != null) {
            mutableLiveData.setValue(Unit.INSTANCE);
        }
        CreationReviewerExtKt.e0(LIZIZ(), AFLambdaS362S0000000_9.get$arr$(539));
        C0GK0 c0gk0 = (C0GK0) this.e.getValue(this, kPropertyArr[2]);
        if (c0gk0 != null) {
            c0gk0.Y60(taskId, AFLambdaS351S0000000_53.get$arr$(369));
        }
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        boolean z;
        boolean z2;
        boolean z3;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(LIZIZ());
        if (aigcLivePhotoInfoLJJIIJ2 != null && aigcLivePhotoInfoLJJIIJ2.taskIsRunning()) {
            if (LIZIZ().realFromDraft() && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LIZIZ())) != null && aigcLivePhotoInfoLJJIIJ.isSyncToAsync()) {
                return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
            }
            if (AICreationCancelInProgressTask.LIZ() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return ExitActionDescriptorExtKt.LJ("AILivePhotoActionDescriptorProducer", "aiLivePhotoGeneratingReturn", new ALambdaS884S0100000_53(this, 87));
            }
            InterfaceC417940GKf interfaceC417940GKfLIZJ = LIZJ();
            if (interfaceC417940GKfLIZJ != null && interfaceC417940GKfLIZJ.Ml()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && CreationReviewerExtKt.LLLIIIIL(LIZIZ())) {
                C2268221DjV.LIZ().LJJLL();
                C0TQ4 c0tq4 = C0TQ4.LIZ;
                C2268221DjV.LIZ().LJJLL();
                if (!Intrinsics.areEqual(c0tq4.LIZJ(C19781212Kx.LIZ, null), "album_panel")) {
                    if (!InfiniExitPageExtKt.LIZ(this.g, this.i, this.h, false, null, 24) && !InfiniExitPageExtKt.LIZIZ(LIZIZ())) {
                        return ExitActionDescriptorExtKt.LJ("AILivePhotoActionDescriptorProducer", "FromDraftDirectExit", new ALambdaS884S0100000_53(this, 86));
                    }
                    return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "AILivePhotoActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{new C0S0Y("放弃修改", Integer.valueOf(R.drawable.__res_0x7f082593), true, null, new ALambdaS937S0100000_53(this, 131), 8), new C0S0Y("保存修改", Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS937S0100000_53(this, 132), 12)})), 4);
                }
            }
            InterfaceC417940GKf interfaceC417940GKfLIZJ2 = LIZJ();
            if (interfaceC417940GKfLIZJ2 != null && interfaceC417940GKfLIZJ2.Ml() && CreationReviewerExtKt.LLLIIII(LIZIZ()) && !SupportUnifyAIGCEditLoadingProgressingDraft.INSTANCE.getConfig().getEnable()) {
                return QuickShootExitActionDescriptorProducerKt.LIZ(this.b, "AILivePhotoActionDescriptorProducer", anchorView);
            }
            if (AICreationCancelInProgressTask.LIZ() == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                String string = anchorView.getContext().getString(R.string.__res_0x7f110bdc);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C0S0Y c0s0y = new C0S0Y(string, Integer.valueOf(R.drawable.__res_0x7f082590), false, null, new ALambdaS937S0100000_53(this, 129), 12);
                String string2 = anchorView.getContext().getString(R.string.__res_0x7f1103ae);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "AILivePhotoActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, new C0S0Y(string2, Integer.valueOf(R.drawable.__res_0x7f082593), true, null, new ALambdaS937S0100000_53(this, NitaOptAB.OPEN_ALL), 8)})), 4);
            }
            String string3 = anchorView.getContext().getString(R.string.__res_0x7f114e3a);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            C0S0Y c0s0y2 = new C0S0Y(string3, Integer.valueOf(R.drawable.__res_0x7f08258f), true, null, new ALambdaS937S0100000_53(this, 128), 8);
            String string4 = anchorView.getContext().getString(R.string.__res_0x7f114e38);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "AILivePhotoActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y2, new C0S0Y(string4, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS937S0100000_53(this, 130), 12)})), 4);
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public AILivePhotoActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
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
        this.l = C680170QfM.LIZIZ(diContainer, InfiniAILivePhotoComponent.class);
    }
}
