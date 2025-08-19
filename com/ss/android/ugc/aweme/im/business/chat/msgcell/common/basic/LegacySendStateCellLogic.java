package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1706920uPX;
import X.C2171008Vt;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LegacySendStateCellLogic extends AbsCellLogic<LegacySendState, LegacySendCellUI> {
    public final C2171008Vt ctx;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy readStateViewModelV2$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ReadStateViewModelV2 getReadStateViewModelV2() {
        return (ReadStateViewModelV2) this.readStateViewModelV2$delegate.getValue();
    }

    private final C1706920uPX getReadStateDs() {
        String uuid;
        Message message = getReadStateViewModelV2().Yk1().LIZ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (!Intrinsics.areEqual(uuid, getCurrentMessage().getUuid())) {
            return null;
        }
        return getReadStateViewModelV2().Yk1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C1706920uPX readStateDs = getReadStateDs();
        boolean z = true;
        if ((readStateDs == null || readStateDs.LIZIZ() != -1) && getCurrentMessage().isSuccessOrNormal()) {
            z = false;
        }
        setState(new ALambdaS102S0110000_34(z, this, 6));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 13));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LegacySendStateCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.ctx = (C2171008Vt) getInjectionAware().LIZ(C2171008Vt.class, null);
        this.readStateViewModelV2$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 427));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        C1706920uPX readStateDs = getReadStateDs();
        boolean z = true;
        if ((readStateDs == null || readStateDs.LIZIZ() != -1) && getCurrentMessage().isSuccessOrNormal()) {
            z = false;
        }
        setState(new ALambdaS102S0110000_34(z, this, 7));
        super.syncUpdateEnqueued(i, visitor, payload);
    }
}
