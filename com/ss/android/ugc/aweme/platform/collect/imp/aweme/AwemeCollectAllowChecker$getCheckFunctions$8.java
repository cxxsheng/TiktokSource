package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1340970ktI;
import X.C1341050ktQ;
import X.C1ISK;
import X.InterfaceC1340110kru;
import X.InterfaceC1658650t9g;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class AwemeCollectAllowChecker$getCheckFunctions$8 extends FunctionReferenceImpl implements Function4<InterfaceC1340110kru, C1341050ktQ, Function0<? extends Unit>, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit>, Boolean> {
    public AwemeCollectAllowChecker$getCheckFunctions$8(Object obj) {
        super(4, obj, C1340970ktI.class, "checkCloseFriend", "checkCloseFriend(Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectClient;Lcom/ss/android/ugc/aweme/platform/collect/imp/aweme/CollectDataAweme;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC1340110kru interfaceC1340110kru, C1341050ktQ c1341050ktQ, Function0<? extends Unit> function0, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit> function2) {
        return invoke2(interfaceC1340110kru, c1341050ktQ, (Function0<Unit>) function0, (Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>) function2);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(InterfaceC1340110kru p0, C1341050ktQ p1, Function0<Unit> p2, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> p3) {
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        this.receiver.getClass();
        Aweme aweme = p1.LIZ;
        boolean z = true;
        if (!aweme.isCollected() && (interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL()) != null && interfaceC1658650t9gLJIILIIL.LJIIL(aweme)) {
            MomentService.INSTANCE.LJJJI().LIZIZ();
            final int i = R.string.__res_0x7f1115b8;
            p3.invoke(9, new Function1<Context, Unit>() { // from class: com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$checkCloseFriend$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    Context it = context;
                    Intrinsics.checkNotNullParameter(it, "it");
                    BrandService brandService = BrandService.INSTANCE;
                    int i2 = i;
                    brandService.getClass();
                    DmtToast.makeNeutralToast(it, brandService.getString(i2, BrandService.LIZIZ)).show();
                    return Unit.INSTANCE;
                }
            });
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
