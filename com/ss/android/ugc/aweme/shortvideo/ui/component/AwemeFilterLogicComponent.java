package com.ss.android.ugc.aweme.shortvideo.ui.component;

import X.C0MDO;
import X.C0R29;
import X.C0R31;
import X.C0R71;
import X.C0R73;
import X.C0R77;
import X.C0R78;
import X.C0R7B;
import X.C0SYF;
import X.C2317371Fga;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC687550QrG;
import X.InterfaceC689830Quw;
import X.InterfaceC690560Qw7;
import Y.AObjectS286S0100000_16;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.creativex.recorder.filter.core.FilterLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class AwemeFilterLogicComponent extends FilterLogicComponent<InterfaceC689830Quw> implements InterfaceC689830Quw {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final FragmentActivity A;
    public final Lazy B;
    public final C680150QfK z;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AwemeFilterLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        C = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.creativex.recorder.filter.core.FilterLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "FilterLogicComponent#onCreateStart");
        }
        super.onCreate();
        final C0R7B c0r7b = (C0R7B) this.B.getValue();
        final ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 730);
        final ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, 728);
        c0r7b.getClass();
        RecordTaskManager.LIZIZ(new ITask() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterDataMigrationHelper$migration$1
            @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
            public final boolean directlyRun() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
            public final void run() {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDO.LIZ, null, new AwemeFilterDataMigrationHelper$migration$1$run$1(c0r7b, aLambdaS847S0100000_16, aLambdaS900S0100000_16, null), 2, null);
            }
        });
        this.w.observe(this, new AObjectS286S0100000_16(this, 289));
        this.s.observe(this, new AObjectS286S0100000_16(this, 290));
    }

    public final void onRecordFilterUpdateEvent(C0R29 c0r29) {
        if (Intrinsics.areEqual(c0r29.LIZIZ.LIZ, "live")) {
            C2317371Fga.LJIIZILJ.LJ(c0r29.LIZ, C0SYF.LJII(c0r29.LIZ, c0r29.LIZIZ.LIZIZ.LJIIL()));
        }
    }

    @Override // com.bytedance.creativex.recorder.filter.core.FilterLogicComponent
    public final void s0(C0R71 c0r71) {
        InterfaceC690560Qw7 interfaceC690560Qw7;
        if (getCameraApiComponent() instanceof InterfaceC690560Qw7) {
            InterfaceC687550QrG cameraApiComponent = getCameraApiComponent();
            if ((cameraApiComponent instanceof InterfaceC690560Qw7) && (interfaceC690560Qw7 = (InterfaceC690560Qw7) cameraApiComponent) != null) {
                if (c0r71 == null) {
                    interfaceC690560Qw7.j40(this.s.getValue());
                    return;
                }
                c0r71.LIZ.setFilterFolder(c0r71.LIZJ);
                Float f = c0r71.LIZLLL;
                if (f == null) {
                    interfaceC690560Qw7.Ep0(c0r71.LIZ, null);
                    return;
                } else {
                    interfaceC690560Qw7.Ep0(c0r71.LIZ, f);
                    return;
                }
            }
            super.s0(c0r71);
            return;
        }
        super.s0(c0r71);
    }

    @Override // com.bytedance.creativex.recorder.filter.core.FilterLogicComponent
    public final void t0(FilterBean filterBean, C0R77 filterLogicStore) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        Intrinsics.checkNotNullParameter(filterLogicStore, "filterLogicStore");
        if (filterLogicStore instanceof C0R78) {
            String resId = filterBean.getResId();
            Intrinsics.checkNotNullExpressionValue(resId, "getResId(...)");
            ((C0R78) filterLogicStore).LIZLLL(resId);
            return;
        }
        super.t0(filterBean, filterLogicStore);
    }

    @Override // com.bytedance.creativex.recorder.filter.core.FilterLogicComponent
    public final void u0(C0R71 leftFilter, C0R71 rightFilter, float f) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(leftFilter, "leftFilter");
        Intrinsics.checkNotNullParameter(rightFilter, "rightFilter");
        InterfaceC687550QrG cameraApiComponent = getCameraApiComponent();
        if ((cameraApiComponent instanceof InterfaceC690560Qw7) && cameraApiComponent != null) {
            FilterBean filterBean = leftFilter.LIZ;
            Float f2 = leftFilter.LIZLLL;
            float fFloatValue2 = 0.0f;
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            C0R31 c0r31 = new C0R31(filterBean, fFloatValue, leftFilter.LIZIZ);
            FilterBean filterBean2 = rightFilter.LIZ;
            Float f3 = rightFilter.LIZLLL;
            if (f3 != null) {
                fFloatValue2 = f3.floatValue();
            }
            cameraApiComponent.FU0(c0r31, new C0R31(filterBean2, fFloatValue2, rightFilter.LIZIZ), f);
            return;
        }
        super.u0(leftFilter, rightFilter, f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeFilterLogicComponent(ObjectContainer objectContainer, AppCompatActivity activity, C0R73 buildIn, Function1<? super C0R71, C0R71> function1, Function0<Boolean> function0) {
        super(objectContainer, activity, buildIn, function1, function0, AFLambdaS371S0000000_16.get$arr$(313));
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(buildIn, "buildIn");
        this.z = C680170QfM.LIZ(this.a, ShortVideoContext.class);
        this.A = (FragmentActivity) this.a.LJII(null, FragmentActivity.class);
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, buildIn, 78));
    }
}
