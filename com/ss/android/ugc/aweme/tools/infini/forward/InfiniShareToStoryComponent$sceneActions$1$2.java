package com.ss.android.ugc.aweme.tools.infini.forward;

import X.C0SXG;
import X.C763040Tpj;
import X.RunnableC762980Tpd;
import android.view.View;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniShareToStoryComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<C0SXG, Unit> {
    public InfiniShareToStoryComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniShareToStoryComponent.class, "initBorder", "initBorder(Lcom/ss/android/ugc/aweme/editSticker/interact/view/IBorderLineView;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0SXG c0sxg) {
        invoke2(c0sxg);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0SXG p0) {
        InfiniPackData infiniPackData;
        float fFloatValue;
        float fFloatValue2;
        Float scaleMaxLimit;
        Float scaleMinLimit;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniShareToStoryComponent infiniShareToStoryComponent = (InfiniShareToStoryComponent) this.receiver;
        C763040Tpj c763040Tpj = infiniShareToStoryComponent.l;
        c763040Tpj.getClass();
        View contentView = p0.getContentView();
        TimonTransmit.android_view_View_post(contentView, new RunnableC762980Tpd(contentView, c763040Tpj, p0));
        List<InfiniPackData> packData = infiniShareToStoryComponent.getCreationData().getEditorData().getPackData();
        if (packData != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null) {
            C763040Tpj c763040Tpj2 = infiniShareToStoryComponent.l;
            GestureSupport gestureSupport = infiniPackData.getGestureSupport();
            if (gestureSupport != null && (scaleMinLimit = gestureSupport.getScaleMinLimit()) != null) {
                fFloatValue = scaleMinLimit.floatValue();
            } else {
                fFloatValue = 0.25f;
            }
            GestureSupport gestureSupport2 = infiniPackData.getGestureSupport();
            if (gestureSupport2 != null && (scaleMaxLimit = gestureSupport2.getScaleMaxLimit()) != null) {
                fFloatValue2 = scaleMaxLimit.floatValue();
            } else {
                fFloatValue2 = 10.0f;
            }
            c763040Tpj2.LJI = fFloatValue;
            c763040Tpj2.LJII = fFloatValue2;
        }
    }
}
