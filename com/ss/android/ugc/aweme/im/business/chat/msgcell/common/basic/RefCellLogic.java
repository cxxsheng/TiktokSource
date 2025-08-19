package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0IRJ;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1732790v5G;
import X.C572130MPg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RefCellLogic extends AbsCellLogic<RefState, RefCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy textOnceViewManager$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final C572130MPg getTextOnceViewManager() {
        return (C572130MPg) this.textOnceViewManager$delegate.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        if (com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZ().LJII().contains(java.lang.Integer.valueOf(getCurrentMessage().getMsgType())) == false) goto L13;
     */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() {
        /*
            r4 = this;
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            com.bytedance.im.core.proto.ReferenceInfo r1 = r0.getReferenceInfo()
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp.LIZ()
            if (r0 != 0) goto L52
            if (r1 == 0) goto L52
            java.lang.Long r0 = r1.ref_message_type
            if (r0 == 0) goto L52
            long r2 = r0.longValue()
            int r1 = (int) r2
            r0 = 150(0x96, float:2.1E-43)
            if (r1 != r0) goto L52
            X.0L1A r0 = com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZ
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            int r0 = r0.getConversationType()
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZIZ(r0)
            if (r0 == 0) goto L47
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            int r2 = r0.getMsgType()
            X.0L1A r0 = com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZ()
            java.util.List r1 = r0.LJII()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L52
        L47:
            kotlin.jvm.internal.ALambdaS897S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS897S0100000_13
            r0 = 229(0xe5, float:3.21E-43)
            r1.<init>(r4, r0)
            r4.setState(r1)
            return
        L52:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZ
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZIZ(r0)
            if (r0 == 0) goto L78
            com.bytedance.im.core.model.Message r1 = r4.getCurrentMessage()
            X.0MPg r0 = r4.getTextOnceViewManager()
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r2 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJIJI(r1, r0)
            kotlin.jvm.internal.ALambdaS486S0200000_13 r1 = new kotlin.jvm.internal.ALambdaS486S0200000_13
            r0 = 55
            r1.<init>(r4, r2, r0)
            r4.setState(r1)
            return
        L78:
            kotlin.jvm.internal.ALambdaS897S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS897S0100000_13
            r0 = 230(0xe6, float:3.22E-43)
            r1.<init>(r4, r0)
            r4.setState(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic.asyncUpdateState():void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS23S0010000_13(z, 4));
    }

    public final void setHighLight(boolean z) {
        setState(new ALambdaS23S0010000_13(z, 5));
    }

    public final void setIsLimitedWidth(boolean z) {
        setState(new ALambdaS23S0010000_13(z, 6));
    }

    public final void setShowMsgBubble(boolean z) {
        setState(new ALambdaS23S0010000_13(z, 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RefCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.textOnceViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 315));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (!C0IRJ.LIZIZ) {
            return;
        }
        if (((RefState) getStateReference().LIZ).getRefHint() != null) {
            boolValueOf = Boolean.valueOf(!r0.isInvalid());
        } else {
            boolValueOf = null;
        }
        if ((!ImAbChatRoomScrollOptimizeV1.LIZ() || boolValueOf != null) && !Intrinsics.areEqual(boolValueOf, Boolean.valueOf(C1732790v5G.LJIIIIZZ(getCurrentMessage())))) {
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wyh xxxx refresh ref position is ");
            sb.append(i);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            asyncUpdateState();
        }
    }
}
