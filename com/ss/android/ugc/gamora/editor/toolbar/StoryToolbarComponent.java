package com.ss.android.ugc.gamora.editor.toolbar;

import X.AbstractC2274651Dts;
import X.C513540JyH;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StoryToolbarComponent extends UiComponent<EditToolbarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final int j;
    public final Function1<TitleBarComponentConfigure, Unit> k;
    public final Function1<Lifecycle, EditToolbarViewModel> l;

    /* renamed from: m, reason: collision with root package name */
    public final TitleBarComponentConfigure f13904m;
    public final Lazy n;
    public final Lazy o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditToolbarViewModel> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        View view;
        if (!this.f13904m.LIZJ && (view = ((StoryEditBottomBarScene) this.o.getValue()).Z) != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        View view;
        if (!this.f13904m.LIZJ && (view = ((StoryEditBottomBarScene) this.o.getValue()).Z) != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AVPerformance.a.step("av_video_edit_first_frame", "StoryToolbarComponent#onCreateStart");
        if (this.f13904m.LIZIZ) {
            ((InterfaceC716520Rwt) this.n.getValue()).ve0().observe(this, new C513540JyH(new ALambdaS901S0100000_17(this, 890)));
        } else {
            this.h.add(this.i, new StoryEditToolbarScene(this.g, this.f13904m), "StoryEditToolbarScene");
        }
        if (!this.f13904m.LIZJ) {
            this.h.add(this.j, (Scene) this.o.getValue(), "StoryEditBottomBarScene");
        }
    }

    public StoryToolbarComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, Function1 function1) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh7;
        this.j = i;
        this.k = function1;
        this.l = AFLambdaS373S0000000_17.get$arr$(310);
        TitleBarComponentConfigure titleBarComponentConfigure = new TitleBarComponentConfigure();
        this.f13904m = titleBarComponentConfigure;
        this.n = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        if (function1 != null) {
            function1.invoke(titleBarComponentConfigure);
        }
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1050));
    }
}
