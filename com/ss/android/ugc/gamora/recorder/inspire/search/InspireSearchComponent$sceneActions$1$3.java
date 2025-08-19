package com.ss.android.ugc.gamora.recorder.inspire.search;

import X.C424510Gdy;
import X.C592102Cm;
import com.bytedance.als.ui.UIStateComponent;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireSearchComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function2<InspireSearchHistoryOperation, List<? extends String>, Unit> {
    public InspireSearchComponent$sceneActions$1$3(Object obj) {
        super(2, obj, InspireSearchComponent.class, "updateHistoryList", "updateHistoryList(Lcom/ss/android/ugc/gamora/recorder/inspire/search/InspireSearchHistoryOperation;Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InspireSearchHistoryOperation inspireSearchHistoryOperation, List<? extends String> list) {
        invoke2(inspireSearchHistoryOperation, (List<String>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InspireSearchHistoryOperation p0, List<String> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        int i = C424510Gdy.LIZ[p0.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C592102Cm.LIZIZ().clear();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                for (String str : p1) {
                    if ((!StringsKt__StringsKt.isBlank(str)) && str != null) {
                        C592102Cm.LIZIZ().erase(str);
                    }
                }
            }
        } else {
            for (String str2 : p1) {
                if ((!StringsKt__StringsKt.isBlank(str2)) && str2 != null) {
                    C592102Cm.LIZIZ().storeLong(str2, System.currentTimeMillis());
                }
            }
        }
        uIStateComponent.setState(AFLambdaS362S0000000_9.get$arr$(619));
    }
}
