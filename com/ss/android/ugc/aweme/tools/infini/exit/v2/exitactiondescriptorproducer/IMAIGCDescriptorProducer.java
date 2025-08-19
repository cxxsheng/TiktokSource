package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C0S0Y;
import X.C0TMK;
import X.C1385760m3X;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC417850GJw;
import X.InterfaceC417940GKf;
import X.InterfaceC680210QfQ;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes50.dex */
public final class IMAIGCDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC417850GJw LIZIZ() {
        return (InterfaceC417850GJw) this.c.getValue(this, f[0]);
    }

    public final InterfaceC417940GKf LIZJ() {
        return (InterfaceC417940GKf) this.d.getValue(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IMAIGCDescriptorProducer.class, "imAIGCApi", "getImAIGCApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/IMAIGCTransferToAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IMAIGCDescriptorProducer.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(IMAIGCDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        String conversationId;
        boolean z;
        boolean z2;
        IMStartEditPageParam startEditPageParam;
        ImShootBaseData baseData;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = f;
        if (CreationReviewerExtKt.LLILZ((CreationData) c680150QfK.getValue(this, kPropertyArr[2]))) {
            InfiniIMShareModel infiniIMShareModelLIZ = C0TMK.LIZ((CreationData) this.e.getValue(this, kPropertyArr[2]));
            if (infiniIMShareModelLIZ != null && (startEditPageParam = infiniIMShareModelLIZ.getStartEditPageParam()) != null && (baseData = startEditPageParam.getBaseData()) != null) {
                conversationId = baseData.getConversationId();
            } else {
                conversationId = null;
            }
            if (conversationId != null && conversationId.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                InterfaceC417850GJw interfaceC417850GJwLIZIZ = LIZIZ();
                if (interfaceC417850GJwLIZIZ != null) {
                    interfaceC417850GJwLIZIZ.r70("leave_edit_page", null);
                }
                return ExitActionDescriptorExtKt.LJ("IMAIGCDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 94));
            }
            InterfaceC417940GKf interfaceC417940GKfLIZJ = LIZJ();
            if (interfaceC417940GKfLIZJ != null && interfaceC417940GKfLIZJ.gg()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                IMLog.i("mango/edit", "produceDescriptor, loading not show");
                InterfaceC417850GJw interfaceC417850GJwLIZIZ2 = LIZIZ();
                if (interfaceC417850GJwLIZIZ2 != null) {
                    interfaceC417850GJwLIZIZ2.r70("leave_edit_page", null);
                }
                return ExitActionDescriptorExtKt.LJ("IMAIGCDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 95));
            }
            InterfaceC417940GKf interfaceC417940GKfLIZJ2 = LIZJ();
            if (interfaceC417940GKfLIZJ2 != null && interfaceC417940GKfLIZJ2.getTaskId() != null) {
                InterfaceC417940GKf interfaceC417940GKfLIZJ3 = LIZJ();
                if (interfaceC417940GKfLIZJ3 != null && interfaceC417940GKfLIZJ3.Iz()) {
                    IMLog.i("mango/edit", "produceDescriptor, show error");
                    InterfaceC417850GJw interfaceC417850GJwLIZIZ3 = LIZIZ();
                    if (interfaceC417850GJwLIZIZ3 != null) {
                        interfaceC417850GJwLIZIZ3.r70("leave_edit_page", null);
                    }
                    return ExitActionDescriptorExtKt.LJ("IMAIGCDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 97));
                }
                String string = anchorView.getContext().getString(R.string.__res_0x7f114e3a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C0S0Y c0s0y = new C0S0Y(string, Integer.valueOf(R.drawable.__res_0x7f08258f), true, null, new ALambdaS937S0100000_53(this, 134), 8);
                String string2 = anchorView.getContext().getString(R.string.__res_0x7f114e39);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "IMAIGCDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, new C0S0Y(string2, Integer.valueOf(R.drawable.__res_0x7f082b29), false, null, new ALambdaS937S0100000_53(this, 135), 12)})), 4);
            }
            IMLog.i("mango/edit", "produceDescriptor, task id null");
            InterfaceC417850GJw interfaceC417850GJwLIZIZ4 = LIZIZ();
            if (interfaceC417850GJwLIZIZ4 != null) {
                interfaceC417850GJwLIZIZ4.r70("leave_edit_page", null);
            }
            return ExitActionDescriptorExtKt.LJ("IMAIGCDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 96));
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public IMAIGCDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC417850GJw.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
