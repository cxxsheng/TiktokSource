package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C579910Mi2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicInvaildCellLogic extends AbsCellLogic<MusicInvaildCellState, MusicInvaildCellUI> {
    public final DspMusicContent dspMusicContent;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicInvaildCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        DspMusicContent dspMusicContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof DspMusicContent) {
            dspMusicContent = (DspMusicContent) t2;
        } else {
            dspMusicContent = null;
        }
        this.dspMusicContent = dspMusicContent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        if (C579910Mi2.LJ(getCurrentMessage(), this.dspMusicContent)) {
            setState(AFLambdaS367S0000000_13.get$arr$(155));
        } else {
            setState(AFLambdaS367S0000000_13.get$arr$(156));
        }
    }
}
