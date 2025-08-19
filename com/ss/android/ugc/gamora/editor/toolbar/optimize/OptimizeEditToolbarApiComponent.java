package com.ss.android.ugc.gamora.editor.toolbar.optimize;

import X.AbstractC2274651Dts;
import X.C0RE3;
import X.C0UCM;
import X.C1394860mID;
import X.C513550JyI;
import X.InterfaceC1394960mIN;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import Y.AObjectS154S0100000_16;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3;
import com.ss.android.ugc.aweme.toolbar.ToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarState;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class OptimizeEditToolbarApiComponent extends UiComponent<ToolbarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final C0RE3 j;
    public final Function1<Lifecycle, ToolbarViewModel> k;
    public final ToolbarSceneV3 l;

    /* renamed from: m, reason: collision with root package name */
    public final EditToolbarViewModel f13905m;
    public final FragmentActivity n;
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
    public final Function1<Lifecycle, ToolbarViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isShowing(this.l)) {
            this.h.hide(this.l);
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        if (!this.h.isShowing(this.l)) {
            this.h.show(this.l);
        }
    }

    public final void D0() {
        ((LiveData) this.f13905m.F.getValue()).observe(this.n, new AObjectS154S0100000_16(this, 42));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.f13905m, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarApiComponent$initObservers$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getHideMoreEvent();
            }
        }, null, AFLambdaS429S0000000_16.get$arr$(33), 2, null);
        ((InterfaceC716520Rwt) this.o.getValue()).S().observe(this, new AObjectS154S0100000_16(this, 43));
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AVPerformance.a.step("av_video_edit_first_frame", "OptimizeEditToolbarApiComponent#onCreateStart");
        if (this.j.LJIIZILJ) {
            ((InterfaceC716520Rwt) this.o.getValue()).ve0().observe(this, new C513550JyI(new ALambdaS900S0100000_16(this, 1208)));
        } else {
            this.h.add(this.i, this.l, "ToolbarSceneV3");
            D0();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        List<AbsToolbarItemConfiguration> allConfigs;
        ToolbarViewModel toolbarViewModel;
        super.onResume();
        InterfaceC1394960mIN interfaceC1394960mIN = this.j.LJFF.LIZ;
        if (interfaceC1394960mIN != null && (allConfigs = interfaceC1394960mIN.getAllConfigs()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allConfigs) {
                if (C1394860mID.LIZ(this.j.LJIIIZ, (AbsToolbarItemConfiguration) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbsToolbarItemConfiguration absToolbarItemConfiguration = (AbsToolbarItemConfiguration) it.next();
                JediViewModel jediViewModelZ0 = z0();
                if ((jediViewModelZ0 instanceof ToolbarViewModel) && (toolbarViewModel = (ToolbarViewModel) jediViewModelZ0) != null) {
                    toolbarViewModel.WF0(true, absToolbarItemConfiguration.LJJIJIL(), null);
                }
            }
        }
    }

    public OptimizeEditToolbarApiComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, C0RE3 componentConf) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(componentConf, "componentConf");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh6;
        this.j = componentConf;
        this.k = new ALambdaS900S0100000_16(this, 1209);
        this.l = new ToolbarSceneV3(diContainer, (C0UCM) z0(), componentConf);
        Object objLJII = diContainer.LJII(null, EditToolbarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.f13905m = (EditToolbarViewModel) objLJII;
        Object objLJII2 = diContainer.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        this.n = (FragmentActivity) objLJII2;
        this.o = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        UnitUtils.dp2px(24.0d);
    }
}
