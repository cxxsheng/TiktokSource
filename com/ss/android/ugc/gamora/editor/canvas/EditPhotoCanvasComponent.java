package com.ss.android.ugc.gamora.editor.canvas;

import X.AbstractC2274651Dts;
import X.C03MI;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import X.InterfaceC726790SWc;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditPhotoCanvasComponent extends UiComponent<EditPhotoCanvasViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final int j;
    public final Function0<InterfaceC726790SWc> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Lifecycle, EditPhotoCanvasViewModel> f13813m;

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditPhotoCanvasViewModel> x0() {
        return this.f13813m;
    }

    public final void D0() {
        View viewInflate;
        View viewFindViewById = this.h.findViewById(this.i);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        ViewStub viewStub = (ViewStub) this.h.findViewById(this.j);
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        this.h.add(this.i, new EditPhotoCanvasScene(this.g, this.k, viewInflate), "EditPhotoCanvasScene");
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (((Boolean) StoryOptimizeSwitch.LJII.getValue()).booleanValue()) {
            ((InterfaceC716520Rwt) this.l.getValue()).ve0().observe(this, new C03MI(new ALambdaS900S0100000_16(this, 1186)));
        } else {
            D0();
        }
    }

    public EditPhotoCanvasComponent(ObjectContainer diContainer, EditRootScene parentScene, Function0 gestureServiceProvider) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(gestureServiceProvider, "gestureServiceProvider");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hfj;
        this.j = R.id.hh8;
        this.k = gestureServiceProvider;
        this.l = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.f13813m = AFLambdaS371S0000000_16.get$arr$(BuildConfig.VERSION_CODE);
    }
}
