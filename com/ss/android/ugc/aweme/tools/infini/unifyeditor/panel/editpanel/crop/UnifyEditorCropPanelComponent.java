package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop;

import X.AbstractC768070Txq;
import X.C513160Jxf;
import X.C680150QfK;
import X.C680170QfM;
import X.C764350Trq;
import X.C768010Txk;
import X.C768020Txl;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC768000Txj;
import Y.AObjectS156S0100000_18;
import Y.AObjectS288S0100000_18;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyEditorPanelRootScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorCropPanelComponent extends AbstractC768070Txq<InterfaceC768000Txj, C768020Txl, C768010Txk> implements InterfaceC768000Txj {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final Lazy f;
    public final Function0<C768020Txl> g;
    public final Function0<C768010Txk> h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS156S0100000_18 f13581m;
    public final AObjectS156S0100000_18 n;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C768020Txl> getDefaultStates() {
        return this.g;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C768010Txk> getSceneActions() {
        return this.h;
    }

    @Override // X.AbstractC768070Txq
    public final UnifyEditorApi.Function s0() {
        return UnifyEditorApi.Function.CROP;
    }

    public final UnifyEditorCropPreviewApi A0() {
        return (UnifyEditorCropPreviewApi) this.k.getValue(this, o[2]);
    }

    public final UnifyEditorApi B0() {
        return (UnifyEditorApi) this.i.getValue(this, o[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.l.getValue(this, o[3]);
    }

    @Override // X.AbstractC768070Txq
    public final Scene t0() {
        return (Scene) this.f.getValue();
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.j.getValue(this, o[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorCropPanelComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorCropPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorCropPanelComponent.class, "unifyCropPreviewApi", "getUnifyCropPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/previewgesture/crop/UnifyEditorCropPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyEditorCropPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.AbstractC768070Txq, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        B0().aV().observe(this, new C513160Jxf(new ALambdaS902S0100000_18(this, 838)));
        A0().nj1().observe(this, new AObjectS288S0100000_18(this, 185));
        A0().Z21().observe(this, new AObjectS288S0100000_18(this, 186));
        A0().Ab1().observe(this, new C513160Jxf(new ALambdaS902S0100000_18(this, 841)));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData> x0() {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.UnifyEditorCropPanelComponent.x0():java.util.List");
    }

    public final boolean D0(String str) {
        Object next;
        Pair<String, Integer> resourceInfo;
        List<InterfaceC741680SwN> listLJJIJLIJ = z0().Ae().LJJIJLIJ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLJJIJLIJ.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InterfaceC741680SwN) it.next()).getEditor().LJIIJ().LLJ());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((InterfaceC732090Sgu) next).LJJIJIIJI(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
        if (interfaceC732090Sgu != null && (resourceInfo = interfaceC732090Sgu.getResourceInfo()) != null && resourceInfo.getSecond().intValue() == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyEditorCropPanelComponent(ObjectContainer diContainer, UnifyEditorPanelRootScene parentScene) {
        super(diContainer, parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 835));
        this.g = new ALambdaS849S0100000_18(this, 834);
        this.h = new ALambdaS849S0100000_18(this, 838);
        this.i = C680170QfM.LIZ(this.c, UnifyEditorApi.class);
        this.j = C680170QfM.LIZ(this.c, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZ(this.c, UnifyEditorCropPreviewApi.class);
        this.l = C680170QfM.LIZ(this.c, CreationData.class);
        this.f13581m = new AObjectS156S0100000_18(this, 52);
        this.n = new AObjectS156S0100000_18(this, 53);
    }

    @Override // X.AbstractC768070Txq
    public final void u0(C764350Trq functionSwitch, boolean z) {
        Intrinsics.checkNotNullParameter(functionSwitch, "functionSwitch");
        if (functionSwitch.LIZ == UnifyEditorApi.Function.CROP) {
            B0().SN0(Boolean.TRUE, UnifyEditorApi.PausePreviewReason.FUNCTION_CHANGE);
            B0().aV().observe(this, this.f13581m);
            z0().uX().observe(this, this.n);
        } else {
            B0().SN0(Boolean.FALSE, UnifyEditorApi.PausePreviewReason.FUNCTION_CHANGE);
            B0().aV().removeObserver(this.f13581m);
            z0().uX().removeObserver(this.n);
        }
    }
}
