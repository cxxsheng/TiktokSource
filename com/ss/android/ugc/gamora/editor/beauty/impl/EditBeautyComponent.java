package com.ss.android.ugc.gamora.editor.beauty.impl;

import X.AbstractC2274651Dts;
import X.C0GU1;
import X.C0S1H;
import X.C1393440mFv;
import X.C1393700mGL;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1393830mGY;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import Y.AObjectS155S0100000_17;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.beauty.EditBeautyBuriedManager;
import com.ss.android.ugc.gamora.editor.beauty.bean.EditPageBeautyInfo;
import dmt.av.video.editorfactory.VEVideoEditor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class EditBeautyComponent extends UiComponent<EditBeautyViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final InterfaceC1393830mGY j;
    public final Function1<String, Unit> k;
    public EditBeautyScene l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13811m;
    public final EditBeautyViewModel n;
    public final Function1<Lifecycle, EditBeautyViewModel> o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditBeautyViewModel> x0() {
        return this.o;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditBeautyComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        p = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        EditBeautyScene editBeautyScene = this.l;
        EditBeautyScene editBeautyScene2 = null;
        if (editBeautyScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            editBeautyScene = null;
        }
        if (!abstractC2274651Dts.isAdded(editBeautyScene)) {
            AbstractC2274651Dts abstractC2274651Dts2 = this.h;
            int i = this.i;
            EditBeautyScene editBeautyScene3 = this.l;
            if (editBeautyScene3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            } else {
                editBeautyScene2 = editBeautyScene3;
            }
            abstractC2274651Dts2.add(i, editBeautyScene2, "EditBeautyScene");
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0mGH] */
    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EditBeautyScene editBeautyScene = new EditBeautyScene(this.n.c.LIZ(), AFLambdaS387S0000000_29.get$arr$(417));
        this.l = editBeautyScene;
        editBeautyScene.j = this.k;
        ((InterfaceC716520Rwt) this.f13811m.getValue(this, p[0])).Ll().observe(this, new AObjectS155S0100000_17(this, 105));
        this.j.LJI(this.n.c.LIZ());
        this.j.LJIIIIZZ(this.n.b);
        final EditBeautyScene editBeautyScene2 = this.l;
        if (editBeautyScene2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            editBeautyScene2 = null;
        }
        InterfaceC1393830mGY interfaceC1393830mGY = this.j;
        editBeautyScene2.getClass();
        if (interfaceC1393830mGY != null) {
            editBeautyScene2.l = new C1393440mFv(interfaceC1393830mGY) { // from class: X.0mGH
                @Override // X.InterfaceC1393520mG3
                public final void LJIIJ() {
                    this.LIZ.LJIIJ();
                    editBeautyScene2.LLJLIL(3L);
                }

                @Override // X.InterfaceC1393520mG3
                public final void LJIILIIL(ComposerBeauty beauty) {
                    Intrinsics.checkNotNullParameter(beauty, "beauty");
                    this.LIZ.LJIILIIL(beauty);
                    if (C1393170mFU.LJIIJ(beauty)) {
                        editBeautyScene2.LLJLIL(5L);
                    }
                }
            };
        }
    }

    public EditBeautyComponent(ObjectContainer diContainer, EditRootScene parentScene, EditBeautyBuriedManager buriedManager, int i, String beautyDir, String reshapeDir, EditPageBeautyInfo editPageBeautyInfo, C0GU1 effectPlatform, Function1 saveEditPageBeautyInfo) {
        C0S1H c0s1hLJJ;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(buriedManager, "buriedManager");
        Intrinsics.checkNotNullParameter(beautyDir, "beautyDir");
        Intrinsics.checkNotNullParameter(reshapeDir, "reshapeDir");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(saveEditPageBeautyInfo, "saveEditPageBeautyInfo");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = buriedManager;
        this.k = saveEditPageBeautyInfo;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.f13811m = c680150QfKLIZ;
        VEVideoEditor vEVideoEditorSA = ((InterfaceC716520Rwt) c680150QfKLIZ.getValue(this, p[0])).sA();
        if (vEVideoEditorSA != null) {
            c0s1hLJJ = vEVideoEditorSA.LJJ();
        } else {
            c0s1hLJJ = null;
        }
        BeautyFilterConfig beautyFilterConfig = new BeautyFilterConfig(i, "", true);
        beautyFilterConfig.getDataConfig().LIZ = new C1393700mGL(C2274291DtI.LJFF(this), beautyDir, reshapeDir, i, false).LJFF;
        this.n = new EditBeautyViewModel(this, effectPlatform, i, c0s1hLJJ, editPageBeautyInfo, beautyFilterConfig);
        this.o = new ALambdaS901S0100000_17(this, 786);
    }
}
