package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C579820Mht;
import X.C579910Mi2;
import X.InterfaceC1714880ucN;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicPlayStatusCellLogic extends AbsCellLogic<MusicPlayStatusState, MusicPlayStatusCellUI> {
    public final DspMusicContent dspMusicContent;
    public final ListLogicApi listLogicApi;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final void playMusic() {
        C579820Mht c579820Mht = MusicDetailInfoCellLogic.Companion;
        Message currentMessage = getCurrentMessage();
        DspMusicContent dspMusicContent = this.dspMusicContent;
        Context context = getContext();
        c579820Mht.getClass();
        C579820Mht.LIZ(currentMessage, dspMusicContent, context);
    }

    public final void pauseMusic() {
        ChatListLogic chatListLogic;
        if (((MusicPlayStatusState) getStateReference().LIZ).getPlayState() == PlaybackState.PLAYBACK_STATE_PLAYING) {
            ListLogicApi listLogicApi = this.listLogicApi;
            InterfaceC1714880ucN dspMusicStateManager = null;
            if ((listLogicApi instanceof ChatListLogic) && (chatListLogic = (ChatListLogic) listLogicApi) != null) {
                dspMusicStateManager = chatListLogic.getDspMusicStateManager();
            }
            DspMusicStateManager dspMusicStateManager2 = (DspMusicStateManager) dspMusicStateManager;
            if (dspMusicStateManager2 != null) {
                dspMusicStateManager2.LJIIIZ(getCurrentMessage());
            }
        }
    }

    public final void resumeMusic() {
        ChatListLogic chatListLogic;
        if (((MusicPlayStatusState) getStateReference().LIZ).getPlayState() == PlaybackState.PLAYBACK_STATE_PAUSED) {
            ListLogicApi listLogicApi = this.listLogicApi;
            InterfaceC1714880ucN dspMusicStateManager = null;
            if ((listLogicApi instanceof ChatListLogic) && (chatListLogic = (ChatListLogic) listLogicApi) != null) {
                dspMusicStateManager = chatListLogic.getDspMusicStateManager();
            }
            DspMusicStateManager dspMusicStateManager2 = (DspMusicStateManager) dspMusicStateManager;
            if (dspMusicStateManager2 != null) {
                dspMusicStateManager2.LJIIJ(getCurrentMessage());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicPlayStatusCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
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
        this.listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(getContext(), ListLogicApi.class, RipsScene.ChatRoom);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        if (C579910Mi2.LJ(getCurrentMessage(), this.dspMusicContent)) {
            setState(new ALambdaS897S0100000_13(this, 496));
        } else {
            setState(AFLambdaS367S0000000_13.get$arr$(157));
        }
    }
}
