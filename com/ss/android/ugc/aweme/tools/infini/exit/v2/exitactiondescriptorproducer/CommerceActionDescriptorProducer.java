package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C0SG4;
import X.C1385760m3X;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC756950Tfu;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.familiar.FamiliarVideoEditUtil;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class CommerceActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.c.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CommerceActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CommerceActionDescriptorProducer.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CommerceActionDescriptorProducer.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CommerceActionDescriptorProducer.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CommerceActionDescriptorProducer.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        List<AVChallenge> challengeList;
        ChallengeCenter challengeCenter;
        EditChallengeModel editChallengeModel;
        EditChallengeModel editChallengeModel2;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        CreationData creationDataLIZIZ = LIZIZ();
        boolean zLLZLLIL = false;
        if (creationDataLIZIZ != null && CreationReviewerExtKt.LLLIIIIL(creationDataLIZIZ)) {
            return new C1385760m3X(ExitActionDescriptorType.NotMe, "CommerceActionDescriptorProducer", null, null, 12);
        }
        FamiliarVideoEditUtil familiarVideoEditUtil = FamiliarVideoEditUtil.LIZJ;
        CreationData creationDataLIZIZ2 = LIZIZ();
        CommerceModel commerceModel = null;
        if (creationDataLIZIZ2 != null && (editChallengeModel2 = creationDataLIZIZ2.getEditChallengeModel()) != null) {
            challengeList = editChallengeModel2.getChallengeList();
        } else {
            challengeList = null;
        }
        CreationData creationDataLIZIZ3 = LIZIZ();
        if (creationDataLIZIZ3 != null && (editChallengeModel = creationDataLIZIZ3.getEditChallengeModel()) != null) {
            challengeCenter = editChallengeModel.getChallengeCenter();
        } else {
            challengeCenter = null;
        }
        CreationData creationDataLIZIZ4 = LIZIZ();
        if (creationDataLIZIZ4 != null) {
            commerceModel = creationDataLIZIZ4.getCommerceModel();
        }
        boolean zLJ = familiarVideoEditUtil.LJ(challengeList, challengeCenter, commerceModel);
        CreationData creationDataLIZIZ5 = LIZIZ();
        if (creationDataLIZIZ5 != null) {
            zLLZLLIL = CreationReviewerExtKt.LLZLLIL(creationDataLIZIZ5);
        }
        if (zLJ && zLLZLLIL) {
            return ExitActionDescriptorExtKt.LJ("CommerceActionDescriptorProducer", "DefaultMethod", new ALambdaS882S0100000_51(this, 349));
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, "CommerceActionDescriptorProducer", null, null, 12);
    }

    public CommerceActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, FragmentActivity.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SG4.class);
    }
}
