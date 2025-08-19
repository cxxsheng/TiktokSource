package com.ss.android.ugc.aweme.tools.infini.selectframe.download;

import X.AbstractC2274651Dts;
import X.C05VU;
import X.C1239504mM;
import X.C680150QfK;
import X.C680170QfM;
import X.C758370TiC;
import X.C758450TiK;
import X.C758640Tid;
import X.C758660Tif;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC764540Ts9;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.selectframe.download.SelectFrameVideoDownloadComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SelectFrameVideoDownloadComponent extends UISlotComponent<InterfaceC764540Ts9, SelectFrameVideoDownloadScene, C05VU, C1239504mM> implements InterfaceC764540Ts9, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final List<Function1<CreationData, Unit>> b;
    public final List<Function1<Integer, Unit>> c;
    public final String d;
    public final Lazy e;
    public final C680150QfK f;
    public final C758660Tif g;
    public Disposable h;
    public final C758370TiC i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC764540Ts9
    public final List<Function1<CreationData, Unit>> xD() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C05VU> getDefaultStates() {
        return new ALambdaS849S0100000_18(this, 753);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1239504mM> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 757);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<SelectFrameVideoDownloadScene> getSceneInstance() {
        return new ALambdaS849S0100000_18(this, 758);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, j[0]);
    }

    public final C758450TiK s0() {
        return (C758450TiK) this.e.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SelectFrameVideoDownloadComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC764540Ts9
    public final void q7() {
        if (!t0()) {
            C758660Tif c758660Tif = this.g;
            if (!c758660Tif.LJ) {
                if (!c758660Tif.LJFF) {
                    c758660Tif.LJFF = true;
                    AbsDownloadTask absDownloadTask = c758660Tif.LIZ;
                    if (absDownloadTask != null) {
                        absDownloadTask.download();
                    }
                }
                c758660Tif.LJI = false;
                show();
            }
        }
    }

    public final boolean t0() {
        if (!s0().LJI) {
            return false;
        }
        if (FileUtils.LIZJ(s0().LJ)) {
            this.h = Single.create(new SingleOnSubscribe() { // from class: X.0TiL
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<CreationData> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.LIZ.i.LIZ("prepareMediaData start");
                    String str = this.LIZ.s0().LJ;
                    IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
                    Activity activityLJ = C2274291DtI.LJ(this.LIZ);
                    SelectFrameVideoDownloadComponent selectFrameVideoDownloadComponent = this.LIZ;
                    ObjectContainer objectContainer = selectFrameVideoDownloadComponent.a;
                    String creationId = selectFrameVideoDownloadComponent.getCreationData().getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = "";
                    }
                    BaseShortVideoContext baseShortVideoContextImportMediaToCreationData = iAVPublishServicePublishService.importMediaToCreationData(activityLJ, objectContainer, creationId, CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(str, 2)), false);
                    if (!(baseShortVideoContextImportMediaToCreationData instanceof CreationData)) {
                        it.onError(new ClassCastException());
                    } else {
                        this.LIZ.getCreationData().getEditContextModel().setCreationId(this.LIZ.getCreationData().getEditContextModel().getCreationId());
                        it.onSuccess(baseShortVideoContextImportMediaToCreationData);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 750), 71), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 751), 71));
            return true;
        }
        C758370TiC c758370TiC = this.i;
        c758370TiC.getClass();
        C758640Tid.LIZ.LJFF(c758370TiC.LIZ, "prepareMediaData downloadFile not exists");
        return false;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C758370TiC c758370TiC = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfo: ");
        sb.append(s0());
        c758370TiC.LIZ(StringBuilderCache.release(sb));
        if (!t0() && s0().LJI) {
            C758660Tif c758660Tif = this.g;
            String url = s0().LIZ;
            String savePath = s0().LIZIZ;
            String name = s0().LIZJ;
            c758660Tif.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(savePath, "savePath");
            Intrinsics.checkNotNullParameter(name, "name");
            AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(url);
            absDownloadTaskWith.name(name);
            absDownloadTaskWith.needCommonParams(true);
            absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("tools_publish_for_select_frame", UGCMonitor.TYPE_VIDEO));
            absDownloadTaskWith.savePath(savePath);
            absDownloadTaskWith.retryCount(3);
            absDownloadTaskWith.mainThreadListener(c758660Tif.LJII);
            absDownloadTaskWith.autoRemoveListener(true);
            absDownloadTaskWith.autoDeleteAfterFailed(true);
            absDownloadTaskWith.monitorScene("tools_publish_for_select_frame");
            c758660Tif.LIZ = absDownloadTaskWith;
            c758660Tif.LIZIZ = new ALambdaS849S0100000_18(this, 755);
            c758660Tif.LIZLLL = new ALambdaS902S0100000_18(this, 748);
            c758660Tif.LIZJ = new ALambdaS849S0100000_18(this, 756);
        }
        ((ArrayList) this.c).add(new ALambdaS902S0100000_18(this, 749));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectFrameVideoDownloadComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ArrayList();
        this.c = new ArrayList();
        new ArrayList();
        this.d = "SelectFrameVideoDownloadComponent";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 754));
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = new C758660Tif();
        this.i = new C758370TiC("SelectFrameVideoDownloadComponent");
    }
}
