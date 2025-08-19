package com.bytedance.forest.postprocessor;

import X.C1529600pnX;
import X.C1530850ppY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class ForestPostProcessor<T> {
    public static final C1529600pnX Companion = new Object() { // from class: X.0pnX
    };
    public final boolean allowOnMainThread;
    public C1530850ppY context;

    public abstract ProcessedData<T> onProcess(ProcessableData processableData);

    public ForestPostProcessor() {
        this(true);
    }

    public final C1530850ppY getContext() {
        C1530850ppY c1530850ppY = this.context;
        if (c1530850ppY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return c1530850ppY;
    }

    public final void setContext(C1530850ppY c1530850ppY) {
        this.context = c1530850ppY;
    }

    public final void setContext$forest_release(C1530850ppY c1530850ppY) {
        this.context = c1530850ppY;
    }

    public ForestPostProcessor(boolean z) {
        this.allowOnMainThread = z;
    }

    public void onPostProcess$forest_release(ProcessableData processableData) {
        Object objCreateFailure;
        if (processableData.LJI) {
            try {
                ((InputStream) processableData.LJII.getValue()).close();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.postprocessor.ForestPostProcessor", "onPostProcess$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1530850ppY c1530850ppY = this.context;
                if (c1530850ppY == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                c1530850ppY.LJI.LIZIZ(6, "PostProcessor", true, null, "", new ALambdaS305S0300000_31(thM1869exceptionOrNullimpl, this, processableData, 3));
            }
        }
    }

    public final void process$forest_release(Response response, final Function1<? super ProcessedData<T>, Unit> function1) {
        final ProcessableData processableData = new ProcessableData(response);
        Runnable runnable = new Runnable() { // from class: X.0pnW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ProcessedData processedDataOnProcess = this.a.onProcess(processableData);
                    processedDataOnProcess.setContext$forest_release(this.a.getContext());
                    this.a.onPostProcess$forest_release(processableData);
                    function1.invoke(processedDataOnProcess);
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.for2.postprocessor.ForestPostProcessor$process$task$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        throw th;
                    } catch (Throwable th2) {
                        this.a.onPostProcess$forest_release(processableData);
                        throw th2;
                    }
                }
            }
        };
        if (!this.allowOnMainThread) {
            ThreadUtils.LIZJ(runnable);
        } else {
            runnable.run();
        }
    }
}
