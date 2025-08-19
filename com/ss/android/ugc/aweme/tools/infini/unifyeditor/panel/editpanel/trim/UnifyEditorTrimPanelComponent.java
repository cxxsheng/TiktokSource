package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.AbstractC768070Txq;
import X.C1395270mIs;
import X.C1EKF;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C724850SOq;
import X.C764350Trq;
import X.C765440Ttb;
import X.C767990Txi;
import X.C768940TzF;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC675030QTa;
import Y.AObjectS288S0100000_18;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyEditorPanelRootScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorTrimPanelComponent extends AbstractC768070Txq<InterfaceC675030QTa, C1EKF, C768940TzF> implements InterfaceC675030QTa {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final MutableLiveData<Integer> f;
    public final C694510R5y<C767990Txi> g;
    public final Function0<C1EKF> h;
    public final Function0<C768940TzF> i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13590m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // X.InterfaceC675030QTa
    public final C694510R5y Ej1() {
        return this.g;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1EKF> getDefaultStates() {
        return this.h;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C768940TzF> getSceneActions() {
        return this.i;
    }

    @Override // X.AbstractC768070Txq
    public final UnifyEditorApi.Function s0() {
        return UnifyEditorApi.Function.TRIM;
    }

    @Override // X.InterfaceC675030QTa
    public final MutableLiveData vc() {
        return this.f;
    }

    public final UnifyEditorApi A0() {
        return (UnifyEditorApi) this.f13590m.getValue(this, q[3]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.k.getValue(this, q[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        z0().LJIILLIIL();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        z0().LJI();
    }

    @Override // X.AbstractC768070Txq
    public final Scene t0() {
        return (Scene) this.o.getValue();
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.j.getValue(this, q[0]);
    }

    public final IUnifyEditorTrimLogicStrategy z0() {
        return (IUnifyEditorTrimLogicStrategy) this.n.getValue();
    }

    public final void D0() {
        if (getState().LJIILJJIL && !Intrinsics.areEqual(getState().LIZ, "edit_clip")) {
            setState(AFLambdaS375S0000000_18.get$arr$(307));
            C1395270mIs.LIZJ(0L, new ALambdaS849S0100000_18(this, 857));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        z0().LIZJ();
        ((InterfaceC429780GmT) this.l.getValue(this, q[2])).h80().LIZJ((InterfaceC429660GmH) this.p.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorTrimPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorTrimPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorTrimPanelComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyEditorTrimPanelComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.AbstractC768070Txq, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        z0().LIZ(new ALambdaS900S0100000_16(this, 1147));
        z0().LJIILJJIL();
        A0().Y6().observe(this, new AObjectS288S0100000_18(this, 196));
        ((InterfaceC429780GmT) this.l.getValue(this, q[2])).h80().LIZIZ((InterfaceC429660GmH) this.p.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyEditorTrimPanelComponent(ObjectContainer diContainer, UnifyEditorPanelRootScene parentScene) {
        super(diContainer, parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f = new MutableLiveData<>();
        this.g = new C694510R5y<>();
        this.h = new ALambdaS849S0100000_18(this, 853);
        this.i = new ALambdaS849S0100000_18(this, 856);
        this.j = C680170QfM.LIZ(this.c, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZ(this.c, CreationData.class);
        this.l = C680170QfM.LIZ(this.c, InterfaceC429780GmT.class);
        this.f13590m = C680170QfM.LIZ(this.c, UnifyEditorApi.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(this, diContainer, 90));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(diContainer, this, 89));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 855));
    }

    @Override // X.AbstractC768070Txq
    public final void u0(C764350Trq functionSwitch, boolean z) {
        Intrinsics.checkNotNullParameter(functionSwitch, "functionSwitch");
        z0().LJIIJ(functionSwitch);
        if (!Intrinsics.areEqual(functionSwitch.LIZIZ, "show")) {
            if (functionSwitch.LIZ != UnifyEditorApi.Function.TRIM) {
                if (!z) {
                    if (Intrinsics.areEqual(getState().LIZ, "edit_clip")) {
                        setState(new ALambdaS902S0100000_18(this, 875));
                        C1395270mIs.LIZJ(0L, new ALambdaS849S0100000_18(this, 858));
                    } else {
                        setState(AFLambdaS375S0000000_18.get$arr$(310));
                    }
                }
            } else {
                D0();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFunctionChange ");
        sb.append(functionSwitch.LIZ.name());
        C765440Ttb.LIZ(StringBuilderCache.release(sb));
    }

    public final void B0(int i, String str, boolean z) {
        NLETrackSlot nLETrackSlot;
        setState(new ALambdaS33S0001000_18(i, 12));
        this.f.setValue(Integer.valueOf(i));
        if (Intrinsics.areEqual(getState().LIZ, "edit_clip") && z) {
            z0().LJIILIIL();
        }
        if (x0().isPlaying()) {
            A0().SN0(null, UnifyEditorApi.PausePreviewReason.SELECT_MEDIA);
        }
        z0().LJFF(i, str);
        if (!z || (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(getState().LJIIL, i)) == null) {
            return;
        }
        NLEResType nLEResTypeLJIIIIZZ = nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(nLEResTypeLJIIIIZZ, "getResourceType(...)");
        UnifyEditorMobHelper.LJIILIIL(getCreationData(), C724850SOq.LIZ(nLETrackSlot.getDuration()), UnifyEditorMobHelper.LIZ(nLEResTypeLJIIIIZZ));
    }
}
