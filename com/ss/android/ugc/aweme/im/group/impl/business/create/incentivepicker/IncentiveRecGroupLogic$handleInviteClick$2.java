package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import X.AbstractC1838200xpH;
import X.C1070370dqq;
import X.C1740710vI2;
import X.C1838210xpI;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final /* synthetic */ class IncentiveRecGroupLogic$handleInviteClick$2 extends FunctionReferenceImpl implements Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> {
    public IncentiveRecGroupLogic$handleInviteClick$2(Object obj) {
        super(2, obj, IncentiveRecGroupLogic.class, "handleCreateGroupResult", "handleCreateGroupResult(Lcom/ss/android/ugc/aweme/im/service/model/CallbackStatus;Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1838200xpH abstractC1838200xpH, BottomSheetDialog bottomSheetDialog) {
        invoke2(abstractC1838200xpH, bottomSheetDialog);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1838200xpH p0, BottomSheetDialog bottomSheetDialog) {
        Context contextLIZJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((IncentiveRecGroupLogic) this.receiver).LIZ.LIZIZ().invoke(p0, bottomSheetDialog);
        if ((p0 instanceof C1070370dqq) && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            DuxToast.showText(contextLIZJ, R.string.__res_0x7f113dd8);
        }
        if (p0 instanceof C1838210xpI) {
            IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create group fail with ");
            p0.getClass();
            sb.append(C1838210xpI.LIZLLL);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
    }
}
