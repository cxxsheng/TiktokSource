package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C1704980uMP;
import X.C1736770vBg;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS28S0001000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TimeCellLogic extends AbsCellLogic<TimeState, TimeCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final void hideTime() {
        setState(AFLambdaS367S0000000_13.get$arr$(97));
    }

    public final boolean isShow() {
        return ((TimeState) getStateReference().LIZ).getVisible();
    }

    public final void showTime() {
        setState(AFLambdaS367S0000000_13.get$arr$(98));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS486S0200000_13((Pair) TimeUtils.getNewCreateTimeDescriptionForChat2(getContext(), C1736770vBg.LJII(getCurrentMessage())), (Pair<String, String>) this, (TimeCellLogic) 56));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TimeCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS23S0010000_13(z, 8));
    }

    public final void setTimeTvMarginBottom(int i) {
        setState(new ALambdaS28S0001000_13(i, 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void syncUpdateEnqueued(int r7, X.C0MXW r8, java.util.List<java.lang.Object> r9) {
        /*
            r6 = this;
            java.lang.String r0 = "visitor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "payload"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            super.syncUpdateEnqueued(r7, r8, r9)
            r5 = 1
            int r7 = r7 - r5
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r8.visit(r7)
            r3 = 0
            if (r0 == 0) goto Lb5
            X.0MXR<?> r0 = r0.b
            if (r0 == 0) goto Lb5
            com.bytedance.im.core.model.Message r2 = r0.LIZ
        L1c:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r6.getCellInteract()
            X.0MkE r0 = r0.styleConfigOverlay()
            if (r0 == 0) goto L3a
            X.0MiD r0 = r0.LIZJ
            if (r0 == 0) goto L3a
            boolean r0 = r0.LIZ
            if (r0 != r5) goto L3a
        L2e:
            r5 = 0
        L2f:
            kotlin.jvm.internal.ALambdaS23S0010000_13 r1 = new kotlin.jvm.internal.ALambdaS23S0010000_13
            r0 = 9
            r1.<init>(r5, r0)
            r6.setState(r1)
            return
        L3a:
            X.0MXR r0 = r6.getSplitData()
            T r1 = r0.LIZIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r1
            if (r1 == 0) goto L55
            java.lang.Boolean r1 = r1.isSystemType()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L55
            goto L2e
        L55:
            int r0 = X.C571820MOb.LJII
            com.bytedance.im.core.model.Message r0 = r6.getCurrentMessage()
            boolean r0 = X.C571890MOi.LIZ(r0)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r1 = r6.getCellInteract()
            boolean r0 = r1 instanceof X.C571880MOh
            if (r0 == 0) goto L2e
            X.0MOh r1 = (X.C571880MOh) r1
            if (r1 == 0) goto L2e
            boolean r0 = r1.f1727O
            if (r0 != r5) goto L2e
        L71:
            com.bytedance.im.core.model.Message r0 = r6.getCurrentMessage()
            java.util.Map r1 = r0.getLocalExt()
            if (r1 == 0) goto L81
            java.lang.String r0 = "s:message_index_is_first"
            java.lang.Object r3 = r1.get(r0)
        L81:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L2e
            if (r2 == 0) goto L2f
            int r1 = r2.getMsgType()
            r0 = 9980(0x26fc, float:1.3985E-41)
            if (r1 == r0) goto L2f
            com.bytedance.im.core.model.Message r0 = r6.getCurrentMessage()
            int r1 = r0.getMsgType()
            r0 = 199(0xc7, float:2.79E-43)
            if (r1 == r0) goto L2e
            com.bytedance.im.core.model.Message r0 = r6.getCurrentMessage()
            long r3 = X.C1736770vBg.LJII(r0)
            long r0 = X.C1736770vBg.LJII(r2)
            long r3 = r3 - r0
            r1 = 300000(0x493e0, double:1.482197E-318)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L2e
            goto L2f
        Lb5:
            r2 = r3
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic.syncUpdateEnqueued(int, X.0MXW, java.util.List):void");
    }
}
