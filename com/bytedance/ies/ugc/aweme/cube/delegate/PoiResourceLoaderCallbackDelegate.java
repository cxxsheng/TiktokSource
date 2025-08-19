package com.bytedance.ies.ugc.aweme.cube.delegate;

import X.C1527310pjq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PoiResourceLoaderCallbackDelegate extends C1527310pjq {
    public final CopyOnWriteArrayList<IPoiResourceLoaderCallback> delegates = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<ICubeListener> listeners = new CopyOnWriteArrayList<>();
    public C1527310pjq superRenderCallback;

    @Deprecated(message = "use ICubeListener instead")
    public static /* synthetic */ void getDelegates$annotations() {
    }

    public final CopyOnWriteArrayList<IPoiResourceLoaderCallback> getDelegates() {
        return this.delegates;
    }

    public final CopyOnWriteArrayList<ICubeListener> getListeners() {
        return this.listeners;
    }

    public final C1527310pjq getSuperRenderCallback() {
        return this.superRenderCallback;
    }

    public final void release() {
        this.delegates.clear();
        this.listeners.clear();
    }

    @Override // X.C1527310pjq
    public void afterRender() {
        super.afterRender();
        C1527310pjq c1527310pjq = this.superRenderCallback;
        if (c1527310pjq != null) {
            c1527310pjq.afterRender();
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().afterRender();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi13", "afren", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.C1527310pjq
    public void beforeLoadTemplate() {
        super.beforeLoadTemplate();
        C1527310pjq c1527310pjq = this.superRenderCallback;
        if (c1527310pjq != null) {
            c1527310pjq.beforeLoadTemplate();
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().beforeLoadTemplate();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi13", "belotem", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.C1527310pjq
    public void beforeReadTemplate() {
        super.beforeReadTemplate();
        C1527310pjq c1527310pjq = this.superRenderCallback;
        if (c1527310pjq != null) {
            c1527310pjq.beforeReadTemplate();
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().beforeReadTemplate();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi13", "bereatem", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.C1527310pjq
    public void beforeRender() {
        super.beforeRender();
        C1527310pjq c1527310pjq = this.superRenderCallback;
        if (c1527310pjq != null) {
            c1527310pjq.beforeRender();
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().beforeRender();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi13", "beren", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void setSuperRenderCallback(C1527310pjq c1527310pjq) {
        this.superRenderCallback = c1527310pjq;
    }

    @Override // X.C1527310pjq
    public void loadTemplateError(Throwable th) {
        super.loadTemplateError(th);
        C1527310pjq c1527310pjq = this.superRenderCallback;
        if (c1527310pjq != null) {
            c1527310pjq.loadTemplateError(th);
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().loadTemplateError(th);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.cu.del.poi13", "lotemer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    @Override // X.C1527310pjq
    public void loadTemplateReady(ResourceInfo resourceInfo) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        super.loadTemplateReady(resourceInfo);
        C1527310pjq c1527310pjq = this.superRenderCallback;
        if (c1527310pjq != null) {
            c1527310pjq.loadTemplateReady(resourceInfo);
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().loadTemplateReady(resourceInfo);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi13", "lotemrea2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.C1527310pjq
    public void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.afterReadTemplate(url, lynxFile, listener);
        C1527310pjq c1527310pjq = this.superRenderCallback;
        if (c1527310pjq != null) {
            c1527310pjq.afterReadTemplate(url, lynxFile, listener);
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().afterReadTemplate(url, lynxFile, listener);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi13", "afreatem", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
