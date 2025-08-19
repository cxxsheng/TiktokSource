package com.ss.android.ugc.aweme.social.camera.text.component;

import X.C0S0N;
import X.C0T0F;
import X.C2252381Cz3;
import X.C680160QfL;
import X.C680170QfM;
import X.C735150Slq;
import X.C737920SqJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC533860Kpx;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC738050SqW;
import X.InterfaceC740880Sv5;
import android.os.SystemClock;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes10.dex */
public final class InfiniSocialTextEditPageHandlerComponent extends LogicComponent<C0T0F> implements C0T0F, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final Lazy d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextEditPageHandlerComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0T0F
    public final void LJJZ() {
        C2252381Cz3.LIZIZ.LIZ().LJJZ();
    }

    public final InterfaceC730710Seg s0() {
        return (InterfaceC730710Seg) this.b.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialTextEditPageHandlerComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSocialTextEditPageHandlerComponent.class, "titleBarApi", "getTitleBarApi()Lcom/ss/android/ugc/aweme/tools/infini/titlebar/InfiniTitleBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C0T0F
    public final boolean e6() {
        InterfaceC738050SqW interfaceC738050SqW;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        if (C2252381Cz3.LIZIZ.LIZIZ().LJII() && t0() != null) {
            Cloneable cloneableT0 = t0();
            if (cloneableT0 instanceof InterfaceC738050SqW) {
                interfaceC738050SqW = (InterfaceC738050SqW) cloneableT0;
            } else {
                interfaceC738050SqW = null;
            }
            InterfaceC730710Seg interfaceC730710SegS0 = s0();
            if (interfaceC730710SegS0 != null) {
                interfaceC730710SegS0.hc1();
            }
            InterfaceC730710Seg interfaceC730710SegS02 = s0();
            if (interfaceC730710SegS02 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegS02.hf0()) != null && (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) != null) {
                textStickerEditApi.cw0(interfaceC738050SqW, new C737920SqJ(SystemClock.elapsedRealtime(), C735150Slq.LIZIZ), null);
                return true;
            }
            return true;
        }
        return false;
    }

    public final BaseSticker t0() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJLLI;
        InterfaceC730710Seg interfaceC730710SegS0 = s0();
        Object obj = null;
        if (interfaceC730710SegS0 == null || (interfaceC737140Sp3Hf0 = interfaceC730710SegS0.hf0()) == null || (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) == null || (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) == null || (listLJLLI = interfaceC733950SjuXw0.LJLLI()) == null) {
            return null;
        }
        for (Object obj2 : listLJLLI) {
            BaseSticker baseSticker = (BaseSticker) obj2;
            if (baseSticker.LJJLI() == 2 || baseSticker.LJJLI() == 23) {
                obj = obj2;
                break;
            }
        }
        return (BaseSticker) obj;
    }

    public InfiniSocialTextEditPageHandlerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC533860Kpx.class);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(328));
    }

    @Override // X.C0T0F
    public final boolean Re0(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!Intrinsics.areEqual(from, "cancel")) {
            return false;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.d.getValue(), null, null, new InfiniSocialTextEditPageHandlerComponent$tryInterceptClickCancelInput$1(this, null), 3, null);
        return true;
    }

    @Override // X.C0T0F
    public final boolean N9(ObjectContainer childDiContainer) {
        CreationData creationData;
        Intrinsics.checkNotNullParameter(childDiContainer, "childDiContainer");
        Object objLJII = childDiContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC740880Sv5 interfaceC740880Sv5 = (InterfaceC740880Sv5) ((InterfaceC419010GOi) objLJII).B41(InterfaceC740880Sv5.class);
        if (interfaceC740880Sv5 == null || (creationData = (CreationData) childDiContainer.LJIILIIL(null, CreationData.class)) == null) {
            return false;
        }
        List<String> list = C0S0N.LIZ;
        int iLIZ = C0S0N.LIZ("KEYBOARD", CreationReviewerExtKt.q0(creationData));
        Integer value = interfaceC740880Sv5.Xu().getValue();
        if (value != null && value.intValue() == iLIZ) {
            return false;
        }
        interfaceC740880Sv5.LJLJL(iLIZ);
        return true;
    }
}
