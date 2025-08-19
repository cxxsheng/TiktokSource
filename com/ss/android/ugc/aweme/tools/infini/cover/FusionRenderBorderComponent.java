package com.ss.android.ugc.aweme.tools.infini.cover;

import X.AbstractC2274651Dts;
import X.C0K3R;
import X.C0U0F;
import X.C680150QfK;
import X.C680170QfM;
import X.C762060To9;
import X.C762120ToF;
import X.C762130ToG;
import X.C762140ToH;
import X.C762160ToJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC732680Shr;
import X.InterfaceC762110ToE;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS9S0202000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class FusionRenderBorderComponent extends UISlotComponent<InterfaceC732680Shr, C0U0F, C762140ToH, C762130ToG> implements InterfaceC732680Shr, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final MutableLiveData<C762060To9> d;
    public Function0<Unit> e;
    public final C680150QfK f;
    public final Function0<C762140ToH> g;
    public final Function0<C762130ToG> h;
    public final String i;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C762140ToH> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C762130ToG> getSceneActions() {
        return this.h;
    }

    @Override // X.InterfaceC732680Shr
    public final MutableLiveData iB0() {
        return this.d;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, j[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FusionRenderBorderComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FusionRenderBorderComponent.class, "coverEditOperateApi", "getCoverEditOperateApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverEditOperateApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FusionRenderBorderComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC762110ToE) this.c.getValue(this, j[1])).Yc().observe(this, new C0K3R(new ALambdaS902S0100000_18(this, 506)));
    }

    @Override // X.InterfaceC732680Shr
    public final void ml0(boolean z) {
        setState(new ALambdaS28S0010000_18(z, 7));
    }

    @Override // X.InterfaceC732680Shr
    public final void sv0(Bitmap content) {
        C762120ToF c762120ToF;
        Rect rect;
        Pair pair;
        Intrinsics.checkNotNullParameter(content, "content");
        this.e = null;
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = j;
        int iWidth = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).k20().width();
        int iHeight = ((InfiniWindowsPreviewApi) this.b.getValue(this, kPropertyArr[0])).k20().height();
        int width = content.getWidth();
        int height = content.getHeight();
        if (iWidth > 0 && iHeight > 0 && width > 0 && height > 0) {
            C762120ToF c762120ToFLIZ = CoverSelectorUtils.LIZ(iWidth, iHeight, width, height);
            C762060To9 value = this.d.getValue();
            if (value != null && (rect = value.LIZ) != null) {
                int iWidth2 = rect.width();
                int iHeight2 = rect.height();
                float f = iWidth2;
                float f2 = iHeight2;
                float f3 = c762120ToFLIZ.LIZ / c762120ToFLIZ.LIZIZ;
                if (f3 < f / f2) {
                    pair = TuplesKt.to(Integer.valueOf(iWidth2), Integer.valueOf((int) (f / f3)));
                } else {
                    pair = TuplesKt.to(Integer.valueOf((int) (f2 * f3)), Integer.valueOf(iHeight2));
                }
                c762120ToF = new C762120ToF(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), c762120ToFLIZ.LIZJ, c762120ToFLIZ.LIZLLL);
            } else {
                c762120ToF = c762120ToFLIZ;
            }
            int i = c762120ToF.LIZ;
            int i2 = c762120ToF.LIZIZ;
            if (i > 0 && i2 > 0) {
                setState(new ALambdaS9S0202000_18(content, i, i2, c762120ToFLIZ, 0));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionRenderBorderComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC762110ToE.class);
        this.d = new MutableLiveData<>(new C762060To9(new Rect(), false));
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = new ALambdaS849S0100000_18(this, 480);
        this.h = new ALambdaS849S0100000_18(this, 481);
        this.i = "FusionRenderBorderComponent";
    }

    @Override // X.InterfaceC732680Shr
    public final void BO0(final float f, final float f2, final float f3, Function0<Unit> onAnimStart) {
        Intrinsics.checkNotNullParameter(onAnimStart, "onAnimStart");
        this.e = onAnimStart;
        setState(new Function1<C762140ToH, C762140ToH>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.FusionRenderBorderComponent$performAnimation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C762140ToH invoke(C762140ToH c762140ToH) {
                C762140ToH setState = c762140ToH;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C762140ToH.LIZ(setState, false, false, false, null, new C762160ToJ(f, f2, f3), 15);
            }
        });
    }
}
