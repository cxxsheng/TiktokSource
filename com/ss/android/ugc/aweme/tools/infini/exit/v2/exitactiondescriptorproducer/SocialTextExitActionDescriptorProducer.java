package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C0S0Y;
import X.C1385760m3X;
import X.C1G59;
import X.C680160QfL;
import X.C680170QfM;
import X.C756860Tfl;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC756950Tfu;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class SocialTextExitActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.c.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialTextExitActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SocialTextExitActionDescriptorProducer.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SocialTextExitActionDescriptorProducer.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJLLI;
        CreationData creationDataLIZIZ;
        EditReportModel editReportModel;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        CreationData creationDataLIZIZ2 = LIZIZ();
        if (creationDataLIZIZ2 != null && CreationReviewerExtKt.LJIILL(creationDataLIZIZ2)) {
            CreationData creationDataLIZIZ3 = LIZIZ();
            if (creationDataLIZIZ3 == null || !creationDataLIZIZ3.fromDraft() || ((creationDataLIZIZ = LIZIZ()) != null && (editReportModel = creationDataLIZIZ.getEditReportModel()) != null && editReportModel.getDraftSaveFrom() == DraftSaveFrom.SOCIAL_TEXT.getUniqueCode())) {
                InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue(this, g[1]);
                if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (listLJLLI = interfaceC733950SjuXw0.LJLLI()) != null && (!listLJLLI.isEmpty())) {
                    C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextExitActionDescriptorProducer, show pop window");
                    return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "SocialTextExitActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{new C0S0Y("不保存返回", Integer.valueOf(R.drawable.__res_0x7f082595), true, null, new ALambdaS888S0100000_4(new ALambdaS840S0100000_9(this, 465), (Function0<Unit>) 770), 8), new C0S0Y("保留编辑", Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS888S0100000_4(new ALambdaS840S0100000_9(this, 466), (Function0<Unit>) 771), 12)})), 4);
                }
                C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextExitActionDescriptorProducer, directly exit");
                return ExitActionDescriptorExtKt.LJ("SocialTextExitActionDescriptorProducer", "DefaultMethod", new ALambdaS840S0100000_9(this, 467));
            }
            return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public SocialTextExitActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(348));
    }
}
