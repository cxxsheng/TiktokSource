package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C0MFH;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C579810Mhs;
import X.C579820Mht;
import X.C579910Mi2;
import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicDetailInfoCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicDetailInfoCellLogic extends AbsCellLogic<MusicDetailInfoCellState, MusicDetailInfoCellUI> {
    public static final C579820Mht Companion = new C579820Mht();
    public final C579810Mhs cellClickListener;
    public final DspMusicContent dspMusicContent;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Function0<Unit> reportCallback;

    @JvmStatic
    public static final void playMusic(Message message, DspMusicContent dspMusicContent, Context context) {
        Companion.getClass();
        C579820Mht.LIZ(message, dspMusicContent, context);
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Mhs] */
    public MusicDetailInfoCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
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
        this.cellClickListener = new C0MFH() { // from class: X.0Mhs
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                C579820Mht c579820Mht = MusicDetailInfoCellLogic.Companion;
                Message currentMessage = this.a.getCurrentMessage();
                MusicDetailInfoCellLogic musicDetailInfoCellLogic = this.a;
                DspMusicContent dspMusicContent2 = musicDetailInfoCellLogic.dspMusicContent;
                Context context = musicDetailInfoCellLogic.getContext();
                c579820Mht.getClass();
                C579820Mht.LIZ(currentMessage, dspMusicContent2, context);
            }
        };
        this.reportCallback = new ALambdaS844S0100000_13(this, 533);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        if (C579910Mi2.LJ(getCurrentMessage(), this.dspMusicContent)) {
            setState(new ALambdaS897S0100000_13(this, 495));
        } else {
            setState(AFLambdaS367S0000000_13.get$arr$(154));
        }
    }
}
