package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic;

import X.C1379430ltK;
import X.C2274291DtI;
import X.C470550IQo;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1379040lsh;
import X.InterfaceC1379290lt6;
import X.InterfaceC1379550ltW;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class StickerPanelDataComponent extends LogicComponent<InterfaceC1379290lt6> implements InterfaceC1379290lt6, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final StickerPanelDataComponent b;
    public final String c;
    public boolean d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final Map<Integer, C470550IQo> i;
    public final Lazy j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC1379290lt6
    public final InterfaceC1379550ltW getDataProvider() {
        return u0();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, k[2]);
    }

    public final InfoStickerRepositoryImpl t0() {
        return (InfoStickerRepositoryImpl) this.e.getValue();
    }

    public final InterfaceC1379550ltW u0() {
        return (InterfaceC1379550ltW) this.j.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerPanelDataComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerPanelDataComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StickerPanelDataComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC1379290lt6
    public final void G41(C1379430ltK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        t0().LJIL(listener);
    }

    public final void s0(Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (t0().LIZJ == null) {
            t0().LJIILIIL();
        }
        onSuccess.invoke(t0().LIZJ);
    }

    public StickerPanelDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "StickerPanelDataComponent";
        this.d = true;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(711));
        this.f = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.g = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = new LinkedHashMap();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1064));
    }

    @Override // X.InterfaceC1379290lt6
    public final void yg(int i, C470550IQo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.i.put(Integer.valueOf(i), data);
    }

    @Override // X.InterfaceC1379290lt6
    public final void li(String effectId, IFetchEffectListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        t0().li(effectId, listener);
    }

    @Override // X.InterfaceC1379290lt6
    public final void xc(InterfaceC1379040lsh listener, InfoStickerEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        t0().xc(listener, effect);
    }

    @Override // X.InterfaceC1379290lt6
    public final void C11(File path, String name, String url, StickerPanelLogicComponent$innerDownloadSticker$1 listener) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DownloadTask downloadTaskWith = BaseDownloader.with(C2274291DtI.LJFF(this));
        downloadTaskWith.url(url);
        downloadTaskWith.ignoreDataVerify(true);
        downloadTaskWith.savePath(path.getAbsolutePath());
        downloadTaskWith.monitorScene("sticker_resource_1");
        downloadTaskWith.name(name);
        downloadTaskWith.subThreadListener(listener);
        downloadTaskWith.download();
    }
}
