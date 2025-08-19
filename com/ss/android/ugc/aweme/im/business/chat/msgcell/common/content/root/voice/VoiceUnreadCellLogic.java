package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1746570vRU;
import X.C1746580vRV;
import X.C778890UaC;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioUnreadFixSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class VoiceUnreadCellLogic extends AbsCellLogic<VoiceUnreadCellState, VoiceUnreadCellUI> {
    public final boolean enableAudioUnreadFix;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final AudioContent voiceContent;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        if (this.enableAudioUnreadFix) {
            EventBusWrapper.register(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        if (this.enableAudioUnreadFix) {
            EventBusWrapper.unregister(this);
        }
    }

    public final void updateUnreadState() {
        if (this.enableAudioUnreadFix) {
            Set<Long> set = C778890UaC.LIZ;
            if (C778890UaC.LIZ.contains(Long.valueOf(getSplitData().LIZ.getMsgId()))) {
                setState(new ALambdaS918S0100000_34(this, 621));
                return;
            }
        }
        if (!isSelfMessage() && !C1746570vRU.LIZLLL(getSplitData().LIZ)) {
            setState(new ALambdaS918S0100000_34(this, 622));
        } else {
            setState(new ALambdaS918S0100000_34(this, 623));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VoiceUnreadCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        AudioContent audioContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof AudioContent) {
            audioContent = (AudioContent) t2;
        } else {
            audioContent = null;
        }
        this.voiceContent = audioContent;
        this.enableAudioUnreadFix = ((Boolean) ABIMAudioUnreadFixSetting.LIZ.getValue()).booleanValue();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVoiceUnreadReddotChangeEvent(C1746580vRV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == getSplitData().LIZ.getMsgId()) {
            Set<Long> set = C778890UaC.LIZ;
            C778890UaC.LIZ.add(Long.valueOf(getCurrentMessage().getMsgId()));
            setState(new ALambdaS918S0100000_34(this, 620));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        updateUnreadState();
    }
}
