package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor;

import X.C03EN;
import X.C0H3Y;
import X.C0Z4H;
import X.C0ZHL;
import X.C441820HEb;
import X.C441860HEf;
import X.C840820Wrt;
import X.C880370YYu;
import Y.AObjectS159S0100000_21;
import Y.AObjectS492S0100000_10;
import android.app.Activity;
import android.content.ContentResolver;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ScreenshotMonitorModule extends BaseModule {
    public C441860HEf d;
    public boolean e;
    public boolean f;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        C441860HEf c441860HEf;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && c0zhlB0.LIZ != null && (c441860HEf = this.d) != null) {
            if (Build.VERSION.SDK_INT >= 34) {
                C880370YYu c880370YYu = c441860HEf.LIZJ;
                if (c880370YYu != null) {
                    try {
                        c880370YYu.LIZ.unregisterScreenCaptureCallback(c880370YYu.LIZJ);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.ah.uti.scr.watcher.ScreenshotWatcher34", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                return;
            }
            if (c441860HEf.LIZ()) {
                C441820HEb c441820HEb = (C441820HEb) c441860HEf.LIZLLL.getValue();
                c441820HEb.getClass();
                try {
                    ContentResolver contentResolver = C840820Wrt.LIZJ().getContentResolver();
                    C441820HEb.LIZIZ(contentResolver, (C0H3Y) c441820HEb.LIZJ.getValue());
                    C441820HEb.LIZIZ(contentResolver, (C0H3Y) c441820HEb.LIZLLL.getValue());
                    c441820HEb.LJ = -1L;
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.u.ah.uti.scr.watcher.ScreenshotWatcher", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        C441860HEf c441860HEf;
        boolean z;
        Object objCreateFailure;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && c0zhlB0.LIZ != null && (c441860HEf = this.d) != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                if (c441860HEf.LIZJ == null) {
                    c441860HEf.LIZJ = new C880370YYu(c441860HEf.LIZ, new AObjectS492S0100000_10(c441860HEf, 5));
                }
                C880370YYu c880370YYu = c441860HEf.LIZJ;
                if (c880370YYu != null) {
                    try {
                        Activity activity = c880370YYu.LIZ;
                        activity.registerScreenCaptureCallback(activity.getMainExecutor(), c880370YYu.LIZJ);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.ah.uti.scr.watcher.ScreenshotWatcher34", "reg", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "ScreenshotWatcher34Error");
                        return;
                    }
                    return;
                }
                return;
            }
            if (c441860HEf.LIZ()) {
                C441820HEb c441820HEb = (C441820HEb) c441860HEf.LIZLLL.getValue();
                c441820HEb.getClass();
                if (i > 28) {
                    z = true;
                } else {
                    z = false;
                }
                try {
                    C441820HEb.LIZ(C840820Wrt.LIZJ().getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, (C0H3Y) c441820HEb.LIZJ.getValue());
                    C441820HEb.LIZ(C840820Wrt.LIZJ().getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, (C0H3Y) c441820HEb.LIZLLL.getValue());
                    c441820HEb.LJ = System.currentTimeMillis();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.u.ah.uti.scr.watcher.ScreenshotWatcher", "reg", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 282));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.d = new C441860HEf(moduleContext.LIZJ, new ALambdaS852S0100000_21(this, 682));
        SearchStateViewModel.Yk1(moduleContext.LIZJ).searchState.observe(moduleContext.LIZIZ, new C03EN(new ALambdaS905S0100000_21(this, 99)));
    }
}
