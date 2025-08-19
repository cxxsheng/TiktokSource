package com.ss.android.ugc.aweme.tools.infini.imagetemplate;

import X.C0SMM;
import X.C2268221DjV;
import X.C512850JxA;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C733480Sj9;
import X.C733600SjL;
import X.C759160TjT;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732050Sgq;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class TemplateEffectProcessComponent extends LogicComponent<InterfaceC732050Sgq> implements InterfaceC732050Sgq, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final Lazy f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "TemplateEffectProcessComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.c.getValue(this, g[1]);
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, g[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().Yh().observe(this, new C512850JxA(new ALambdaS901S0100000_17(this, 478)));
        t0().r5().getEditor().LJIJJ.invoke().LJIIJ().P0((INLEListenerCommon) this.f.getValue());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        t0().r5().getEditor().LJIJJ.invoke().LJIIJ().L0((INLEListenerCommon) this.f.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TemplateEffectProcessComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TemplateEffectProcessComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TemplateEffectProcessComponent.class, "undoApi", "getUndoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TemplateEffectProcessComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TemplateEffectProcessComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0() {
        boolean z;
        EditStickerAdaptApi editStickerAdaptApiS0;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
        InterfaceC732660Shp editStickerServiceApi2;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        List<BaseSticker> listLJLLI;
        int iLJJJLZIJ;
        int i;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf03;
        InterfaceC732660Shp editStickerServiceApi3;
        InterfaceC733950Sju interfaceC733950SjuXw03;
        List<BaseSticker> listLJLLI2;
        int iLJJJLZIJ2;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf04;
        InterfaceC732660Shp editStickerServiceApi4;
        InterfaceC733950Sju interfaceC733950SjuXw04;
        if (!ExtensionKt.LJIIJ()) {
            return;
        }
        EditStickerAdaptApi editStickerAdaptApiS02 = s0();
        if (editStickerAdaptApiS02 != null && (interfaceC737140Sp3Hf04 = editStickerAdaptApiS02.hf0()) != null && (editStickerServiceApi4 = interfaceC737140Sp3Hf04.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw04 = editStickerServiceApi4.Xw0()) != null && interfaceC733950SjuXw04.LJJIIJ()) {
            z = true;
        } else {
            z = false;
        }
        float fDip2Px = UIUtils.dip2Px(50.0f);
        float f = 0.0f;
        RectF rectF = new RectF(0.0f, fDip2Px, ScreenUtils.getScreenWidth(C2268221DjV.LIZIZ().getApplicationContext()), ScreenUtils.getScreenHeight(C2268221DjV.LIZIZ().getApplicationContext()) - fDip2Px);
        PreviewRenderInfo previewInfo = t0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo();
        int canvasWidthOnSurface = previewInfo.getCanvasWidthOnSurface();
        int canvasHeightOnSurface = previewInfo.getCanvasHeightOnSurface();
        Rect rectK20 = t0().k20();
        Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(rectK20.width()), Integer.valueOf(rectK20.height()));
        EditStickerAdaptApi editStickerAdaptApiS03 = s0();
        C733600SjL c733600SjL = null;
        int i2 = UserPublishActiveness.INVALID_VALUE;
        if (editStickerAdaptApiS03 != null && (interfaceC737140Sp3Hf03 = editStickerAdaptApiS03.hf0()) != null && (editStickerServiceApi3 = interfaceC737140Sp3Hf03.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw03 = editStickerServiceApi3.Xw0()) != null && (listLJLLI2 = interfaceC733950SjuXw03.LJLLI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI2) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C733480Sj9 c733480Sj9 = (C733480Sj9) it.next();
                c733480Sj9.f2231O.LJJIJ();
                if (C759160TjT.LIZLLL(Boolean.valueOf(c733480Sj9.L.LIZIZ.getInPixelTemplate()))) {
                    float f2 = c733480Sj9.f2231O.getRegion().right - c733480Sj9.f2231O.getRegion().left;
                    float f3 = c733480Sj9.f2231O.getRegion().bottom - c733480Sj9.f2231O.getRegion().top;
                    if (z && ((iLJJJLZIJ2 = c733480Sj9.LJJJLZIJ()) < i2 || f2 * f3 > f || iLJJJLZIJ2 == i2)) {
                        if (rectF.contains(c733480Sj9.f2231O.getRegion())) {
                            i2 = c733480Sj9.L.LIZ.LJIILIIL;
                            c733600SjL = c733480Sj9;
                            f = f2 * f3;
                        }
                    }
                }
            }
        }
        EditStickerAdaptApi editStickerAdaptApiS04 = s0();
        if (editStickerAdaptApiS04 != null && (interfaceC737140Sp3Hf02 = editStickerAdaptApiS04.hf0()) != null && (editStickerServiceApi2 = interfaceC737140Sp3Hf02.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw02 = editStickerServiceApi2.Xw0()) != null && (listLJLLI = interfaceC733950SjuXw02.LJLLI()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listLJLLI) {
                if (obj2 instanceof C733600SjL) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C733600SjL c733600SjL2 = (C733600SjL) it2.next();
                c733600SjL2.L0.LJJIIJ(canvasWidthOnSurface, canvasHeightOnSurface, pair, TextTemplateStickerTransformOpt.LIZ(), false);
                if (C759160TjT.LIZLLL(Boolean.valueOf(c733600SjL2.L.LIZIZ.getInPixelTemplate()))) {
                    float f4 = c733600SjL2.L0.getRegion().right - c733600SjL2.L0.getRegion().left;
                    float f5 = c733600SjL2.L0.getRegion().bottom - c733600SjL2.L0.getRegion().top;
                    if (z && ((iLJJJLZIJ = c733600SjL2.LJJJLZIJ()) < i2 || f4 * f5 > f || iLJJJLZIJ == i2)) {
                        if (rectF.contains(c733600SjL2.L0.getRegion()) && (i = c733600SjL2.L.LIZ.LJIILIIL) < i2) {
                            c733600SjL = c733600SjL2;
                            f = f4 * f5;
                            i2 = i;
                        }
                    }
                }
            }
        }
        if (z && c733600SjL != null && (editStickerAdaptApiS0 = s0()) != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiS0.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null) {
            interfaceC733950SjuXw0.LJJJ(c733600SjL);
        }
        EditStickerAdaptApi editStickerAdaptApiS05 = s0();
        if (editStickerAdaptApiS05 != null) {
            editStickerAdaptApiS05.QW0(true);
        }
    }

    public TemplateEffectProcessComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0SMM.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 600));
    }
}
