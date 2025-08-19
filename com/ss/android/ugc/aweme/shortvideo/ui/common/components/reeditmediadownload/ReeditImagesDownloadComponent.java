package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C0TF3;
import X.C428150Gjq;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC370560EXz;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC759730TkO;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.download.DownloadImageManager;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.RemoteMediaData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes2.dex */
public final class ReeditImagesDownloadComponent extends LogicComponent<InterfaceC759730TkO> implements InterfaceC1882870yzK, InterfaceC759730TkO, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final DownloadImageManager c;
    public volatile Job d;
    public final C0TF3 e;
    public volatile boolean f;
    public final String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC759730TkO
    public final boolean L0() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReeditImagesDownloadComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.d;
        if (job != null && job.isActive()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public ReeditImagesDownloadComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = new DownloadImageManager();
        this.e = new C0TF3("ReeditImagesDownloadComponent");
        this.g = "ReeditImagesDownloadComponent";
    }

    @Override // X.InterfaceC759730TkO
    public final void zS0(InterfaceC370560EXz callback) {
        RemoteMediaData remoteMediaData;
        RemoteMediaData.Images images;
        List<ImageUrlStruct> urls;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReeditData reeditData = ((PublishPageParams) this.b.getValue(this, h[0])).a.getReeditData();
        if (reeditData != null) {
            remoteMediaData = reeditData.c;
        } else {
            remoteMediaData = null;
        }
        if ((remoteMediaData instanceof RemoteMediaData.Images) && (images = (RemoteMediaData.Images) remoteMediaData) != null && (urls = images.getUrls()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urls, 10));
            Iterator<T> it = urls.iterator();
            while (it.hasNext()) {
                it.next();
                arrayList.add("");
            }
            callback.LIZJ(CollectionsKt___CollectionsKt.toList(arrayList));
            this.d = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C428150Gjq(CoroutineExceptionHandler.Key, this)), null, new ReeditImagesDownloadComponent$startDownload$3(urls, this, callback, null), 2, null);
        }
    }
}
