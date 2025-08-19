package com.ss.android.ugc.aweme.cathy;

import X.C14RC;
import X.C14RD;
import X.C14RG;
import X.C14RJ;
import X.C14RK;
import X.C14RN;
import X.C639502Us;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CathyInitTask implements LegoTask, ByteXGenericLifecycleObserver {
    public static final CathyInitTask a = new CathyInitTask();
    public static boolean b;
    public static Pair<? extends Context, ? extends Context> c;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        c = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        if (!b) {
            C14RN c14rn = new C14RN();
            c14rn.LIZIZ = true;
            c14rn.LIZ = false;
            c14rn.LIZJ = false;
            c14rn.LIZLLL = false;
            c14rn.LJFF = new C14RD() { // from class: X.156L
                @Override // X.C14RD
                public final void LIZ() {
                }

                @Override // X.C14RD
                public final void LIZIZ() {
                }
            };
            c14rn.LJ = new C14RG() { // from class: X.156H
                @Override // X.C14RG
                public final void LIZ(String str, Throwable th) {
                    Ensure.ensureNotReachHere(th, str);
                }
            };
            C14RK.LIZIZ(c14rn);
            b = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Context LIZJ(Context context) {
        int i;
        C14RJ c14rj;
        Intrinsics.checkNotNullParameter(context, "context");
        if (b && CathyOptV1.LIZ()) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isDestroyed() || activity.isFinishing()) {
                    return context;
                }
            }
            Pair<? extends Context, ? extends Context> pair = c;
            if (pair != null && Intrinsics.areEqual(pair.getFirst(), context)) {
                Pair<? extends Context, ? extends Context> pair2 = c;
                Intrinsics.checkNotNull(pair2);
                return pair2.getSecond();
            }
            if (context instanceof C14RJ) {
                return context;
            }
            if (context instanceof LifecycleOwner) {
                ((LifecycleOwner) context).getLifecycle().addObserver(this);
            }
            if (context instanceof ContextThemeWrapper) {
                i = C639502Us.LIZIZ(ContextThemeWrapper.class, "mThemeResource").getInt(context);
            } else {
                i = 0;
            }
            synchronized (CathyInitTask.class) {
                C14RK.LIZ().getClass();
                c14rj = new C14RJ(context, i);
                CathyInitTask cathyInitTask = a;
                Intrinsics.checkNotNull(c14rj);
                cathyInitTask.getClass();
                LIZ(c14rj);
            }
            c = new Pair<>(context, c14rj);
            return c14rj;
        }
        return context;
    }

    public static void LIZ(C14RJ x2cContext) {
        Intrinsics.checkNotNullParameter(x2cContext, "x2cContext");
        x2cContext.LIZ(0, C14RC.LIZ("View"));
        x2cContext.LIZ(R.attr.textViewStyle, C14RC.LIZ("View"));
        x2cContext.LIZ(0, C14RC.LIZ("ViewStub"));
        x2cContext.LIZ(0, C14RC.LIZ("ViewGroup"));
        x2cContext.LIZ(0, C14RC.LIZ("FrameLayout"));
        x2cContext.LIZ(0, C14RC.LIZ("RelativeLayout"));
        x2cContext.LIZ(0, C14RC.LIZ("LinearLayout"));
        x2cContext.LIZ(0, C14RC.LIZ("ProgressBar"));
        x2cContext.LIZ(R.attr.textViewStyle, C14RC.LIZ("TextView"));
        x2cContext.LIZ(0, C14RC.LIZ("TextView"));
        x2cContext.LIZ(0, C14RC.LIZ("TextViewAppearance"));
        x2cContext.LIZ(R.attr.textViewStyle, C14RC.LIZ("TextViewAppearance"));
        x2cContext.LIZ(0, C14RC.LIZ("ImageView"));
        x2cContext.LIZ(0, new int[]{R.attr.src, com.ss.android.ugc.aweme.R.attr.srcCompat, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c2a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c46});
        x2cContext.LIZ(0, new int[]{R.attr.background, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400d0, com.ss.android.ugc.aweme.R.attr.__res_0x7f04017e});
        x2cContext.LIZ(R.attr.textViewStyle, new int[]{R.attr.background, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400d0, com.ss.android.ugc.aweme.R.attr.__res_0x7f04017e});
        x2cContext.LIZ(0, new int[]{R.attr.textAppearance, com.ss.android.ugc.aweme.R.attr.autoSizeMaxTextSize, com.ss.android.ugc.aweme.R.attr.autoSizeMinTextSize, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400c0, com.ss.android.ugc.aweme.R.attr.autoSizeStepGranularity, com.ss.android.ugc.aweme.R.attr.autoSizeTextType, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f04040e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040432, com.ss.android.ugc.aweme.R.attr.__res_0x7f040435, com.ss.android.ugc.aweme.R.attr.__res_0x7f040439, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043f, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04076f, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        x2cContext.LIZ(0, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        x2cContext.LIZ(R.attr.textViewStyle, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        x2cContext.LIZ(R.attr.textViewStyle, new int[]{R.attr.textAppearance, com.ss.android.ugc.aweme.R.attr.autoSizeMaxTextSize, com.ss.android.ugc.aweme.R.attr.autoSizeMinTextSize, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400c0, com.ss.android.ugc.aweme.R.attr.autoSizeStepGranularity, com.ss.android.ugc.aweme.R.attr.autoSizeTextType, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f04040e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040432, com.ss.android.ugc.aweme.R.attr.__res_0x7f040435, com.ss.android.ugc.aweme.R.attr.__res_0x7f040439, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043f, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04076f, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        x2cContext.LIZ(R.attr.textViewStyle, new int[]{R.attr.textAppearance, R.attr.drawableTop, R.attr.drawableBottom, R.attr.drawableLeft, R.attr.drawableRight, R.attr.drawableStart, R.attr.drawableEnd});
    }
}
