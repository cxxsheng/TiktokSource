package com.bytedance.locallife.dito.common.plugin;

import X.C1276160jCl;
import X.C1906380zbF;
import X.C1915600zq7;
import X.C1915670zqE;
import Y.AObserverS267S0100000_37;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.lynx.fresco.FrescoImagePrefetchHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoImagePrefetchPlugin extends AbsDitoLifeCyclePlugin {
    public Future<?> e;
    public volatile boolean f;
    public final C1915670zqE d = new C1915670zqE();
    public final List<DataSource<?>> g = new CopyOnWriteArrayList();

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 22));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.f = true;
        Future<?> future = this.e;
        if (future != null) {
            future.cancel(false);
        }
        this.e = null;
        Iterator<DataSource<?>> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        ((CopyOnWriteArrayList) this.g).clear();
    }

    public final void LJIJI(C1915600zq7 c1915600zq7) {
        List<String> listLIZIZ;
        Object objCreateFailure;
        if (!this.f && (listLIZIZ = c1915600zq7.LIZIZ()) != null) {
            for (String imageUrl : listLIZIZ) {
                if (this.f) {
                    return;
                }
                Object obj = null;
                try {
                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                    Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                    objCreateFailure = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(imageUrl, Bitmap.Config.ARGB_8888, null);
                    Intrinsics.checkNotNullExpressionValue(objCreateFailure, "prefetchImageToBitmapCac…ARGB_8888, null\n        )");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.plu.dit25", "dopretmem3", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                final DataSource dataSource = (DataSource) obj;
                if (dataSource == null) {
                    return;
                }
                ((CopyOnWriteArrayList) this.g).add(dataSource);
                dataSource.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0zqA
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<Void> dataSource2) {
                        ((CopyOnWriteArrayList) this.LIZ.g).remove(dataSource);
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onNewResultImpl(DataSource<Void> dataSource2) {
                        ((CopyOnWriteArrayList) this.LIZ.g).remove(dataSource);
                    }
                }, UiThreadImmediateExecutorService.getInstance());
            }
        }
    }
}
