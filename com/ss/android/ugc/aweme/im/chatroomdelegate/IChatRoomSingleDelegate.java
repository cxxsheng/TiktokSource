package com.ss.android.ugc.aweme.im.chatroomdelegate;

import X.InterfaceC1703370uJo;
import X.InterfaceC1728110uxi;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import java.util.List;

/* loaded from: classes29.dex */
public interface IChatRoomSingleDelegate {
    void LIZ(BaseSlotRipsUI baseSlotRipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    InterfaceC1703370uJo LIZIZ();

    void LIZJ(Context context, SessionInfo sessionInfo, String str, String str2);

    void LIZLLL(SessionInfo sessionInfo, List<Message> list);

    void LJ(BaseSlotRipsUI baseSlotRipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    void LJFF(NestedRipsUI nestedRipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    void LJI(BaseSlotRipsUI baseSlotRipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    void LJII(BaseSlotRipsUI baseSlotRipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    void LJIIIIZZ(BaseSlotRipsUI baseSlotRipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    boolean LJIIIZ(Message message, SessionInfo sessionInfo);

    void LJIIJ(IdleTipsUI idleTipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    void LJIIJJI(NestedRipsUI nestedRipsUI, InterfaceC1728110uxi interfaceC1728110uxi);

    void LJIIL(IdleTipsUI idleTipsUI, InterfaceC1728110uxi interfaceC1728110uxi, DisplayTiming displayTiming);
}
