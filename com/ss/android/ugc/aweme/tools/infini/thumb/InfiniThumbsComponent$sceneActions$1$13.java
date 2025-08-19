package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C2274291DtI;
import X.C676260QXt;
import X.C677850Qbc;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEnterMethod;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniThumbsComponent$sceneActions$1$13(Object obj) {
        super(0, obj, InfiniThumbsComponent.class, "onAddSelectFrameClick", "onAddSelectFrameClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        if (infiniThumbsComponent.vd0().LJJIJLIJ().size() >= 50) {
            Context context = infiniThumbsComponent.D0().getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C677850Qbc c677850Qbc = new C677850Qbc();
            String string = C2274291DtI.LJ(infiniThumbsComponent).getString(R.string.__res_0x7f117a7b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{50}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            c677850Qbc.LIZ.LIZ = str;
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
            return;
        }
        CreativeMonitorExperiment.LJII("click_select_frame", new ALambdaS902S0100000_18(infiniThumbsComponent, 783));
        infiniThumbsComponent.N0(null, InfiniSelectFrameEnterMethod.ADD_FRAME, 10105);
    }
}
