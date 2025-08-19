package com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar;

import X.AbstractC2274651Dts;
import X.C0TWZ;
import X.C1373150ljC;
import X.C1373500ljl;
import X.C1373510ljm;
import X.C1395270mIs;
import X.C512820Jx7;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1377290lps;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import Y.AObjectS289S0100000_29;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class OneClickFilmProgressBarComponent extends UISlotComponent<InterfaceC1377290lps, C1373510ljm, C1373500ljl, C1373150ljC> implements InterfaceC1377290lps, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public boolean d;
    public final Lazy e;
    public final Function0<C1373500ljl> f;
    public final Function0<C1373150ljC> g;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "OneClickFilmProgressBarComponent";
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373500ljl> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373150ljC> getSceneActions() {
        return this.g;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, h[1]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, h[0]);
    }

    @Override // X.InterfaceC1377290lps
    public final void resetState() {
        setState(new ALambdaS913S0100000_29(this, 911));
    }

    public final void t0() {
        setState(new ALambdaS43S0001000_29((int) (ik().Op0() / 1000), 32));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OneClickFilmProgressBarComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(OneClickFilmProgressBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (ExtensionKt.LJIIJ()) {
            ik().r5().getEditor().LJIJJ.invoke().LJIIJ().L0((INLEListenerCommon) this.e.getValue());
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ik().Yh().observe(this, new C512820Jx7(new ALambdaS913S0100000_29(this, 909)));
        ik().L40().observe(this, new AObjectS289S0100000_29(this, 54));
        final NLEEditor nLEEditor = ik().r5().getEditor().LIZ;
        nLEEditor.addConsumer(new NLEEditorListener() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarComponent$initObserver$3$1
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                C1395270mIs.LIZJ(0L, new ALambdaS554S0200000_29(nLEEditor, this, 105));
            }
        });
        ik().R9().observe(this, new C512820Jx7(new ALambdaS913S0100000_29(this, 910)));
        if (ExtensionKt.LJIIJ()) {
            ik().r5().getEditor().LJIJJ.invoke().LJIIJ().P0((INLEListenerCommon) this.e.getValue());
        }
        this.d = s0();
        show();
    }

    public final boolean s0() {
        SlideGenericTemplateModel slideGenericTemplateModel;
        LivePhotoDraftModel livePhotoModel;
        LivePhotoDraftModel livePhotoModel2;
        if (!getCreationData().getEditorData().isSingleVideo() && (!C0TWZ.LIZJ(getCreationData().getLivePhotoModel()) || (((livePhotoModel = getCreationData().getLivePhotoModel()) == null || livePhotoModel.getMode() != 2) && ((livePhotoModel2 = getCreationData().getLivePhotoModel()) == null || livePhotoModel2.getMode() != 1)))) {
            List<InfiniPackData> packData = getCreationData().getEditorData().getPackData();
            if ((packData instanceof Collection) && packData.isEmpty()) {
                return false;
            }
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate()) {
                    Long type = slideGenericTemplateModel.getType();
                    long index = GenericTemplateType.Vimo.getIndex();
                    if (type == null || type.longValue() != index) {
                        Long type2 = slideGenericTemplateModel.getType();
                        long index2 = GenericTemplateType.PixelPlastic.getIndex();
                        if (type2 == null || type2.longValue() != index2) {
                        }
                    }
                    if (!getCreationData().getEditorData().isSingleImage()) {
                        return false;
                    }
                }
            }
            return false;
        }
        if (ExtensionKt.LJIIJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1377290lps
    public final void BP0(boolean z) {
        setState(new ALambdaS37S0010000_29(z, 21));
    }

    @Override // X.InterfaceC1377290lps
    public final void Gi0(int i) {
        setState(new ALambdaS43S0001000_29(i, 30));
    }

    @Override // X.InterfaceC1377290lps
    public final void MO(boolean z) {
        setState(new ALambdaS98S0110000_29(z, this, 7));
    }

    @Override // X.InterfaceC1377290lps
    public final void cj1(int i) {
        setState(new ALambdaS43S0001000_29(i, 33));
    }

    @Override // X.InterfaceC1377290lps
    public final void dJ0(int i) {
        setState(new ALambdaS43S0001000_29(i, 31));
    }

    @Override // X.InterfaceC1377290lps
    public final void xw0(boolean z) {
        setState(new ALambdaS37S0010000_29(z, 20));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneClickFilmProgressBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 998));
        this.f = new ALambdaS860S0100000_29(this, 995);
        this.g = new ALambdaS860S0100000_29(this, 999);
    }
}
