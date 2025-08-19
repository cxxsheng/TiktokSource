package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit;

import X.AbstractC2274651Dts;
import X.AbstractC735300Sm5;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C731290Sfc;
import X.C735330Sm8;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class StickerSetTimeComponent extends UiComponent<StickerTimeEditViewModel> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13949m;
    public final Function0<C735330Sm8> n;
    public String o;
    public int p;
    public final Set<String> q;
    public final String r;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.r;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, StickerTimeEditViewModel> x0() {
        return new ALambdaS901S0100000_17(this, 950);
    }

    public final EditStickerAdaptApi D0() {
        return (EditStickerAdaptApi) this.l.getValue(this, s[1]);
    }

    public final AbstractC735300Sm5 F0() {
        return (AbstractC735300Sm5) this.j.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerSetTimeComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerSetTimeComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String E0() {
        C731290Sfc c731290Sfc;
        String str;
        if (this.o.length() == 0) {
            Pair pair = (Pair) D0().Ak().getValue();
            if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
                return "";
            }
            return str;
        }
        return this.o;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        F0().onHide();
        if (this.h.isAdded(F0()) && this.h.isShowing(F0())) {
            this.h.hide(F0());
        }
        D0().jy().LJIIJJI().tc(true, true, true);
        ((EditStickerGestureInterceptorApi) this.f13949m.getValue()).ty(false, EditStickerGestureInterceptorApi.GestureEventType.START, "StickerTimeEditScene");
        ((EditStickerGestureInterceptorApi) this.f13949m.getValue()).ty(true, EditStickerGestureInterceptorApi.GestureEventType.END, "StickerTimeEditScene");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    @Override // com.bytedance.ui_component.UiComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B0() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.StickerSetTimeComponent.B0():void");
    }

    public StickerSetTimeComponent(ObjectContainer diContainer, EditStickerSceneV2 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id._0i6_res_0x7f0aacd6;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1298));
        this.k = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.l = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f13949m = GamoraAlsExtKt.LIZ(this, EditStickerGestureInterceptorApi.class);
        this.n = new ALambdaS848S0100000_17(this, 1299);
        this.o = "";
        this.q = new LinkedHashSet();
        this.r = "StickerSetTimeComponent";
    }
}
