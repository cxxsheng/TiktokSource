package com.ss.android.ugc.aweme.platform.collect.imp.music;

import X.C0G0A;
import X.C1340960ktH;
import X.C1ISK;
import X.InterfaceC1340110kru;
import X.InterfaceC1658650t9g;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS21S0001000_4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class MusicCardCollectAllowChecker$getCheckFunctions$8 extends FunctionReferenceImpl implements Function4<InterfaceC1340110kru, C0G0A, Function0<? extends Unit>, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit>, Boolean> {
    public MusicCardCollectAllowChecker$getCheckFunctions$8(Object obj) {
        super(4, obj, C1340960ktH.class, "checkCloseFriend", "checkCloseFriend(Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectClient;Lcom/ss/android/ugc/aweme/platform/collect/imp/music/CollectDataMusicCard;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC1340110kru interfaceC1340110kru, C0G0A c0g0a, Function0<? extends Unit> function0, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit> function2) {
        return invoke2(interfaceC1340110kru, c0g0a, (Function0<Unit>) function0, (Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>) function2);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(InterfaceC1340110kru p0, C0G0A p1, Function0<Unit> p2, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> p3) {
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
            p3.invoke(9, new ALambdaS21S0001000_4(R.string.__res_0x7f1115b8, 7));
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
