package com.ss.android.ugc.aweme.social.camera.text.component;

import X.C0T0F;
import X.C0T0H;
import X.C0T0I;
import X.C0T0J;
import X.C0T0K;
import X.C0U2N;
import X.C1176704cE;
import X.C2252381Cz3;
import X.C680160QfL;
import X.C680170QfM;
import X.C705340Rer;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC738750Sre;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSocialTextAdapterRootComponent extends LogicComponent<C0U2N> implements C0U2N, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextAdapterRootComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0U2N
    public final void LJJZ() {
        C0T0F c0t0fS0 = s0();
        if (c0t0fS0 != null) {
            c0t0fS0.LJJZ();
        }
    }

    @Override // X.C0U2N
    public final boolean e6() {
        C0T0F c0t0fS0 = s0();
        if (c0t0fS0 == null || !c0t0fS0.e6()) {
            return false;
        }
        return true;
    }

    public final C0T0F s0() {
        return (C0T0F) this.c.getValue(this, j[1]);
    }

    @Override // X.C0U2N
    public final C705340Rer<Boolean> F2() {
        InterfaceC738750Sre interfaceC738750Sre = (InterfaceC738750Sre) this.g.getValue(this, j[5]);
        if (interfaceC738750Sre != null) {
            return interfaceC738750Sre.F2();
        }
        return null;
    }

    public final void LJLLJ() {
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = j;
        C0T0K c0t0k = (C0T0K) c680160QfL.getValue(this, kPropertyArr[3]);
        if (c0t0k != null) {
            c0t0k.LJLLJ();
        }
        C0T0J c0t0j = (C0T0J) this.d.getValue(this, kPropertyArr[2]);
        if (c0t0j != null) {
            c0t0j.LJLLJ();
        }
        InterfaceC738750Sre interfaceC738750Sre = (InterfaceC738750Sre) this.g.getValue(this, kPropertyArr[5]);
        if (interfaceC738750Sre != null) {
            interfaceC738750Sre.LJLLJ();
        }
        C0T0H c0t0h = (C0T0H) this.h.getValue(this, kPropertyArr[6]);
        if (c0t0h != null) {
            c0t0h.LJLLJ();
        }
    }

    @Override // X.C0U2N
    public final void Mm() {
        Boolean boolValueOf;
        MutableLiveData<Boolean> mutableLiveDataN51;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("whenStickerReady call creationData?.isFromDraftAndCrash() = ");
        C680160QfL c680160QfL = this.i;
        KProperty<?>[] kPropertyArr = j;
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) c680160QfL.getValue(this, kPropertyArr[7]);
        if (baseShortVideoContext != null) {
            boolValueOf = Boolean.valueOf(baseShortVideoContext.fromDraft());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        log.d("InfiniSocialTextAdapterRootComponent", StringBuilderCache.release(sb));
        C2252381Cz3.LIZIZ.LIZ().LJLI();
        BaseShortVideoContext baseShortVideoContext2 = (BaseShortVideoContext) this.i.getValue(this, kPropertyArr[7]);
        if (baseShortVideoContext2 != null && baseShortVideoContext2.fromDraft()) {
            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.b.getValue(this, kPropertyArr[0]);
            if (interfaceC730710Seg != null && (mutableLiveDataN51 = interfaceC730710Seg.n51()) != null) {
                mutableLiveDataN51.observe(this, new C1176704cE(new ALambdaS901S0100000_17(this, 220)));
                return;
            }
            return;
        }
        LJLLJ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "clickActionApiComponent", "getClickActionApiComponent()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextEditPageHandlerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "inputIndicatorApi", "getInputIndicatorApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialStickerInputIndicatorApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "autoEnterEditPanelApi", "getAutoEnterEditPanelApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextAutoEnterEditPanelApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "stickerMobApi", "getStickerMobApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextMobApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "stickerContentApi", "getStickerContentApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextStickerContentApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "editTextViewAdapterApi", "getEditTextViewAdapterApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextEditTextViewAdapterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSocialTextAdapterRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl8);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // X.C0U2N
    public final boolean N9(ObjectContainer childDiContainer) {
        Intrinsics.checkNotNullParameter(childDiContainer, "childDiContainer");
        C0T0F c0t0fS0 = s0();
        if (c0t0fS0 == null || !c0t0fS0.N9(childDiContainer)) {
            return false;
        }
        return true;
    }

    @Override // X.C0U2N
    public final boolean S70(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C0T0F c0t0fS0 = s0();
        if (c0t0fS0 == null || !c0t0fS0.Re0(from)) {
            return false;
        }
        return true;
    }

    @Override // X.C0U2N
    public final void LLF(ObjectContainer childDiContainer) {
        Intrinsics.checkNotNullParameter(childDiContainer, "childDiContainer");
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = j;
        C0T0H c0t0h = (C0T0H) c680160QfL.getValue(this, kPropertyArr[6]);
        if (c0t0h != null) {
            c0t0h.LLF(childDiContainer);
        }
        C0T0I c0t0i = (C0T0I) this.f.getValue(this, kPropertyArr[4]);
        if (c0t0i != null) {
            c0t0i.LLF(childDiContainer);
        }
    }

    public InfiniSocialTextAdapterRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0T0F.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0T0J.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0T0K.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0T0I.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC738750Sre.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0T0H.class);
        this.i = C680170QfM.LIZIZ(diContainer, CreationData.class);
    }
}
