package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1743506lS;
import X.C21248617yr;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.PSSelectedMessageApi;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class PSSelectedMessageShowHandler implements IBaseSchemaHandler<C1743506lS> {
    public Disposable mDisposable;

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_public_screen_featured_area");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1743506lS c1743506lS) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        C04YG c04yg = RoomContext.R9;
        Disposable disposableSubscribe = null;
        long roomId = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            IPSFeaturedSettingMessage iPSFeaturedSettingMessage = (IPSFeaturedSettingMessage) ((FlexModel) C21248617yr.LIZLLL(IPSFeaturedSettingMessage.class));
            iPSFeaturedSettingMessage.setStatus(1L);
            iPSFeaturedSettingMessage.setSource("NotifyEffectMessage");
            iPSFeaturedSettingMessage.setToast(C1621630sBy.LJJIII(R.string.__res_0x7f11aee1));
            value.insertMessage(iPSFeaturedSettingMessage, true);
            Disposable disposable = this.mDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            PSSelectedMessageApi pSSelectedMessageApi = (PSSelectedMessageApi) LiveClient.get().getService(PSSelectedMessageApi.class);
            if (pSSelectedMessageApi != null) {
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value2 = room.getValue()) != null) {
                    roomId = value2.getRoomId();
                }
                Observable<C941030aUE<Object>> observableSendShowStatusChange = pSSelectedMessageApi.sendShowStatusChange(roomId, "only_switch", 1L);
                if (observableSendShowStatusChange != null) {
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Observable<R> observableCompose = observableSendShowStatusChange.compose(new C945080aal());
                    if (observableCompose != 0) {
                        disposableSubscribe = observableCompose.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 847), 550), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 848), 550));
                    }
                }
            }
            this.mDisposable = disposableSubscribe;
            return true;
        }
        return false;
    }
}
