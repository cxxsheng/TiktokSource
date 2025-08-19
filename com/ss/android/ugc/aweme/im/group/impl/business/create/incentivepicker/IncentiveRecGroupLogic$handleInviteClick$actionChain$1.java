package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public final /* synthetic */ class IncentiveRecGroupLogic$handleInviteClick$actionChain$1 extends FunctionReferenceImpl implements Function3<Integer, ChainAction, Boolean, Unit> {
    public IncentiveRecGroupLogic$handleInviteClick$actionChain$1(Object obj) {
        super(3, obj, IncentiveRecGroupLogic.class, "finishedAction", "finishedAction(ILcom/ss/android/ugc/aweme/im/picker/ChainAction;Z)V", 0);
    }

    public final void invoke(int i, ChainAction chainAction, boolean z) {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        IncentiveRecGroupLogic incentiveRecGroupLogic = (IncentiveRecGroupLogic) this.receiver;
        if (z) {
            InterfaceC1838040xp1 interfaceC1838040xp1LIZ = incentiveRecGroupLogic.LIZ.LIZ();
            if (interfaceC1838040xp1LIZ != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1LIZ.LIZIZ()) != null) {
                interfaceC1838030xp0LIZIZ.finish();
                return;
            }
            return;
        }
        incentiveRecGroupLogic.getClass();
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, ChainAction chainAction, Boolean bool) {
        invoke(num.intValue(), chainAction, bool.booleanValue());
        return Unit.INSTANCE;
    }
}
