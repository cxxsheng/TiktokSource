package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C1385760m3X;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class UIConfigActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UIConfigActionDescriptorProducer.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        if (Intrinsics.areEqual(((CreationData) this.a.LJII(null, CreationData.class)).getUiConfigData().isShowRetainPopup(), Boolean.FALSE)) {
            return ExitActionDescriptorExtKt.LJ("UIConfigActionDescriptorProducer", "isShowRetainPopup", new ALambdaS860S0100000_29((FragmentActivity) this.a.LJII(null, FragmentActivity.class), 952));
        }
        if (!((InterfaceC729650Scy) this.c.getValue(this, d[0])).CJ()) {
            return ExitActionDescriptorExtKt.LJ("UIConfigActionDescriptorProducer", "openConfigApiDraft", new ALambdaS860S0100000_29(this, 953));
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, "UIConfigActionDescriptorProducer", null, null, 12);
    }

    public UIConfigActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
    }
}
