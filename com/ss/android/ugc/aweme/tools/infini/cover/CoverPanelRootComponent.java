package com.ss.android.ugc.aweme.tools.infini.cover;

import X.AbstractC2274651Dts;
import X.C0K3Q;
import X.C0SM1;
import X.C0SM9;
import X.C0U9U;
import X.C0U9W;
import X.C1373670lk2;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C738060SqX;
import X.C739820StN;
import X.C739830StO;
import X.C739860StR;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC739850StQ;
import X.InterfaceC766270Tuw;
import android.view.View;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CoverPanelRootComponent extends UISlotComponent<InterfaceC766270Tuw, C0U9U, C0U9W, C739830StO> implements InterfaceC680210QfQ, InterfaceC766270Tuw {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13243m;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public String h;
    public final C680160QfL i;
    public CoverTemplateExpandState j;
    public final Lazy k;
    public final C680150QfK l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0U9W> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 530);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C739830StO> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 541);
    }

    @Override // X.InterfaceC766270Tuw
    public final void Og1() {
        setState(AFLambdaS373S0000000_17.get$arr$(166));
    }

    @Override // X.InterfaceC766270Tuw
    public final void Oj() {
        setState(AFLambdaS373S0000000_17.get$arr$(167));
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, f13243m[0]);
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.e.getValue(this, f13243m[2]);
    }

    public final InterfaceC730710Seg t0() {
        return (InterfaceC730710Seg) this.d.getValue(this, f13243m[1]);
    }

    @Override // X.InterfaceC766270Tuw
    public final void tu0() {
        setState(AFLambdaS373S0000000_17.get$arr$(165));
    }

    public final C738060SqX u0() {
        return (C738060SqX) this.l.getValue(this, f13243m[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverPanelRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverPanelRootComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverPanelRootComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CoverPanelRootComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CoverPanelRootComponent.class, "coverSelectorOperateApi", "getCoverSelectorOperateApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/selector/CoverSelectorOperateApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CoverPanelRootComponent.class, "undoRedoApi", "getUndoRedoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CoverPanelRootComponent.class, "textStickerKeva", "getTextStickerKeva()Lcom/ss/android/ugc/aweme/editSticker/TextStickerKeva;", 0);
        Reflection.property1(propertyReference1Impl7);
        f13243m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0().Ak().observe(this, new C0K3Q(new ALambdaS901S0100000_17(this, 445)));
        t0().n51().observe(this, new C0K3Q(new ALambdaS901S0100000_17(this, 446)));
        UndoRedoApi undoRedoApi = (UndoRedoApi) this.i.getValue(this, f13243m[5]);
        if (undoRedoApi != null) {
            undoRedoApi.zb0(new C0SM9() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootComponent$initEvent$3
                @Override // X.C0SM9
                public final void LIZIZ(String action, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.C0SM9
                public final String getName() {
                    return "CoverPanelRootComponent.initEvent";
                }

                @Override // X.C0SM9
                public final String LJLL() {
                    return C0SM1.LIZ(this);
                }

                @Override // X.C0SM9
                public final void LIZ(UndoRedoApi.OperationType type, String str) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    if (type == UndoRedoApi.OperationType.UNDO) {
                        this.LIZ.setState(AFLambdaS373S0000000_17.get$arr$(163));
                    } else {
                        if (type != UndoRedoApi.OperationType.REDO) {
                            return;
                        }
                        this.LIZ.setState(AFLambdaS373S0000000_17.get$arr$(164));
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC766270Tuw
    public final void Nj0(CoverTemplateExpandState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        x0(state);
    }

    @Override // X.InterfaceC766270Tuw
    public final void ih1(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 9));
    }

    @Override // X.InterfaceC766270Tuw
    public final void lX(int i) {
        setState(new ALambdaS32S0001000_17(i, 6));
    }

    public final void x0(CoverTemplateExpandState coverTemplateExpandState) {
        Integer numValueOf;
        if (coverTemplateExpandState == this.j) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverPanelRootComponent >>> panelTouchMove >> state = ");
        sb.append(coverTemplateExpandState);
        C739860StR.LIZ(StringBuilderCache.release(sb));
        int i = C739820StN.LIZ[coverTemplateExpandState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.j = CoverTemplateExpandState.COLLAPSE;
                    lX(CoverExtKt.LJFF(C2274291DtI.LJ(this), u0()));
                    View viewFindViewById = this.a.findViewById(R.id.ezd);
                    if (viewFindViewById != null) {
                        C1373670lk2.LJI(viewFindViewById);
                        return;
                    }
                    return;
                }
                return;
            }
            this.j = CoverTemplateExpandState.COLLAPSE;
            lX(CoverExtKt.LJFF(C2274291DtI.LJ(this), u0()));
            View viewFindViewById2 = this.a.findViewById(R.id.ezd);
            if (viewFindViewById2 == null) {
                return;
            }
            C1373670lk2.LJI(viewFindViewById2);
            return;
        }
        this.j = CoverTemplateExpandState.EXPAND;
        int iLJFF = CoverExtKt.LJFF(C2274291DtI.LJ(this), u0());
        InterfaceC739850StQ interfaceC739850StQ = (InterfaceC739850StQ) this.g.getValue(this, f13243m[4]);
        if (interfaceC739850StQ != null) {
            numValueOf = Integer.valueOf(interfaceC739850StQ.YX());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        lX(iLJFF + numValueOf.intValue());
        IMExtKt.LJI(this.a.findViewById(R.id.ezd));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverPanelRootComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC739850StQ.class);
        this.h = "";
        this.i = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.j = CoverTemplateExpandState.DEFAULT;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 539));
        this.l = C680170QfM.LIZ(diContainer, C738060SqX.class);
    }
}
