package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import X.C1915610zq8;
import X.C1915660zqD;
import X.C506400Jml;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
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
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoImagePrefetchPlugin extends AbsDitoLifeCyclePlugin {
    public Future<?> e;
    public volatile boolean f;
    public final C1915660zqD d = new C1915660zqD();
    public final List<DataSource<?>> g = new CopyOnWriteArrayList();

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().g.LJJIJIIJI().observeForever(new C506400Jml(new ALambdaS921S0100000_37(this, 187)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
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

    public final void LJIILL(C1915610zq8 c1915610zq8) {
        List<String> listLIZIZ;
        Object objCreateFailure;
        if (!this.f && (listLIZIZ = c1915610zq8.LIZIZ()) != null) {
            for (String str : listLIZIZ) {
                if (this.f) {
                    return;
                }
                Object obj = null;
                try {
                    objCreateFailure = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(str, Bitmap.Config.ARGB_8888, null);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.plu.dit25", "dopretmem3", "java/lang/Throwable", ProfileManager.VERSION);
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
                dataSource.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0zq9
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
