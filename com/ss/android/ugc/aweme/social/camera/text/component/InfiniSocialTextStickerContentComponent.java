package com.ss.android.ugc.aweme.social.camera.text.component;

import X.C0QRY;
import X.C1G59;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C705340Rer;
import X.C725330SQm;
import X.C756860Tfl;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC738750Sre;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSocialTextStickerContentComponent extends LogicComponent<InterfaceC738750Sre> implements InterfaceC738750Sre, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final Lazy e;
    public final C694510R5y<Boolean> f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextStickerContentComponent";
    }

    @Override // X.InterfaceC738750Sre
    public final C705340Rer<Boolean> F2() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniMusicPreloadApi t0() {
        return (InfiniMusicPreloadApi) this.c.getValue(this, g[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialTextStickerContentComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSocialTextStickerContentComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSocialTextStickerContentComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC738750Sre
    public final void Bh0() {
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerContentChange hasAnySticker = ");
        sb.append(s0());
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        this.f.LJI(Boolean.valueOf(s0()));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        super.onDestroy();
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.b.getValue(this, g[0]);
        if (interfaceC730710Seg != null && (liveDataCe = interfaceC730710Seg.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJIIJJI((C725330SQm) this.e.getValue());
        }
    }

    public final boolean s0() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJLLI;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.b.getValue(this, g[0]);
        if (interfaceC730710Seg == null || (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) == null || (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) == null || (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) == null || (listLJLLI = interfaceC733950SjuXw0.LJLLI()) == null || !(!listLJLLI.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC738750Sre
    public final void LJLLJ() {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.b.getValue(this, g[0]);
        if (interfaceC730710Seg != null && (liveDataCe = interfaceC730710Seg.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJI((C725330SQm) this.e.getValue());
        }
        C0QRY.LIZIZ.LIZ(this.a, this, new ALambdaS848S0100000_17(this, 244));
        Bh0();
    }

    public InfiniSocialTextStickerContentComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.c = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 245));
        this.f = new C694510R5y<>();
    }
}
