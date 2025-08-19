package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS50S0010000_48;
import kotlin.jvm.internal.ALambdaS97S1000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LiveStatusCellLogic extends AbsCellLogic<LiveStatusState, LiveStatusCellUI> {
    public final ShareLiveContent content;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(AFLambdaS407S0000000_48.get$arr$(65));
    }

    public final void changeToUnLive() {
        setState(AFLambdaS407S0000000_48.get$arr$(66));
    }

    public final boolean isLiving() {
        if (((LiveStatusState) getStateReference().LIZ).getLiveStatus() != LiveStatus.NORMAL_UN_LIVE) {
            return true;
        }
        return false;
    }

    public final void changeToLive(boolean z) {
        setState(new ALambdaS50S0010000_48(z, 2));
    }

    public final void changeToPaidLive(String str) {
        setState(new ALambdaS97S1000000_48(str, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveStatusCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent");
        this.content = (ShareLiveContent) t2;
    }
}
