package com.ss.android.ugc.aweme.social.camera.record;

import X.AbstractC2274651Dts;
import X.C0QRB;
import X.C2252381Cz3;
import X.C680160QfL;
import X.C680170QfM;
import X.C684930Qn2;
import X.C687530QrE;
import X.C701330RWe;
import X.InterfaceC383470Ety;
import X.InterfaceC421930GZo;
import X.InterfaceC685080QnH;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.RunnableC421920GZn;
import android.content.res.Resources;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SocialTextShootModeComponent extends BaseShootModeComponent<InterfaceC685080QnH> implements InterfaceC685080QnH {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer c;
    public final AbstractC2274651Dts d;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> e;
    public final Lazy f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public boolean j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.e;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.h.getValue(this, k[1]);
    }

    public final SocialTextScene u0() {
        return (SocialTextScene) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialTextShootModeComponent.class, "socialTextPopoverApi", "getSocialTextPopoverApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/ISocialTextPopoverHintComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SocialTextShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SocialTextShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        String strLJJJLIIL;
        ?? EmptyList;
        ?? EmptyList2;
        super.onCreate();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext == null || (strLJJJLIIL = C701330RWe.LJJJLIIL(shortVideoContext)) == null) {
            strLJJJLIIL = "";
        }
        C684930Qn2 c684930Qn2LJ = C2252381Cz3.LIZIZ.LIZIZ().LJ();
        String simpleName = C0QRB.class.getSimpleName();
        List<String> listLIZJ = c684930Qn2LJ.LIZJ();
        if (listLIZJ != null) {
            EmptyList = new ArrayList();
            for (Object obj : listLIZJ) {
                if (obj != null) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZ = c684930Qn2LJ.LIZ();
        if (listLIZ != null) {
            EmptyList2 = new ArrayList();
            for (Object obj2 : listLIZ) {
                if (obj2 != null) {
                    EmptyList2.add(obj2);
                }
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (c684930Qn2LJ.LIZIZ()) {
            if (EmptyList.isEmpty() || EmptyList.contains(strLJJJLIIL)) {
                if ((EmptyList2.isEmpty() || !EmptyList2.contains(simpleName)) && this.c.LIZLLL(InterfaceC687550QrG.class)) {
                    whenReadyOrThrowInternal(this.c, InterfaceC687550QrG.class, new ALambdaS900S0100000_16(this, 776));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        String strLJJJLIIL;
        ?? EmptyList;
        ?? EmptyList2;
        super.onResume();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext == null || (strLJJJLIIL = C701330RWe.LJJJLIIL(shortVideoContext)) == null) {
            strLJJJLIIL = "";
        }
        C684930Qn2 c684930Qn2LJ = C2252381Cz3.LIZIZ.LIZIZ().LJ();
        String simpleName = C0QRB.class.getSimpleName();
        List<String> listLIZJ = c684930Qn2LJ.LIZJ();
        if (listLIZJ != null) {
            EmptyList = new ArrayList();
            for (Object obj : listLIZJ) {
                if (obj != null) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZ = c684930Qn2LJ.LIZ();
        if (listLIZ != null) {
            EmptyList2 = new ArrayList();
            for (Object obj2 : listLIZ) {
                if (obj2 != null) {
                    EmptyList2.add(obj2);
                }
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (c684930Qn2LJ.LIZIZ() && ((EmptyList.isEmpty() || EmptyList.contains(strLJJJLIIL)) && (EmptyList2.isEmpty() || !EmptyList2.contains(simpleName)))) {
            if (this.j) {
                SceneExtensionsKt.LIZJ(this.d, new RunnableC421920GZn(this));
                return;
            }
            return;
        }
        SceneExtensionsKt.LIZJ(this.d, new RunnableC421920GZn(this));
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().onEnterSocialTextMode(this.c);
        LIZ(true);
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().onExitSocialTextMode(this.c);
        LIZ(false);
    }

    public final void LIZ(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.d.isAdded(u0())) {
                this.d.add(R.id.von, u0(), "SocialTextScene");
                u0().show();
                return;
            } else {
                this.d.show(u0());
                u0().show();
                return;
            }
        }
        if (!this.d.isAdded(u0())) {
            return;
        }
        this.d.hide(u0());
        u0().getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialTextShootModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = parentScene;
        this.e = registerShootMode;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 245));
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC421930GZo.class);
        this.h = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
    }
}
