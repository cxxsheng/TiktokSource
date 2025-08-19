package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C917190Zrm;
import X.C917210Zro;
import X.InterfaceC920150ZwY;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.OChannelSwitchRoomMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.area.api.PreviewRoomApi;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewMicFunctionWidget;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class LivePreviewMicFunctionWidget extends AbstractC925730a5Y {
    public static final /* synthetic */ int s = 0;
    public Disposable o;
    public Room p;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(851));
    public final C917190Zrm r = new OnMessageListener() { // from class: X.0Zrm
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            String messageMethod;
            Room room;
            Room room2;
            LivePreviewMicFunctionWidget livePreviewMicFunctionWidget;
            Room room3;
            IMessageManager iMessageManagerLJIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessageUpdate ");
            if (iMessage != null) {
                messageMethod = iMessage.getMessageMethod();
            } else {
                messageMethod = null;
            }
            sb.append(messageMethod);
            C917180Zrl.LIZ(StringBuilderCache.release(sb));
            if (iMessage instanceof OChannelSwitchRoomMessage) {
                long j = ((OChannelSwitchRoomMessage) iMessage).b;
                if (j == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("OChannelSwitchRoomMessage but roomId=");
                    sb2.append(j);
                    C917180Zrl.LIZ(StringBuilderCache.release(sb2));
                    return;
                }
                Room room4 = this.a.p;
                if (room4 != null && j == room4.getId() && (room3 = (livePreviewMicFunctionWidget = this.a).p) != null && room3.subMicRoom != null) {
                    if (room3 != null) {
                        room3.subMicRoom = null;
                    }
                    InterfaceC920150ZwY interfaceC920150ZwY = livePreviewMicFunctionWidget.Eh().Z;
                    if (interfaceC920150ZwY != null && (iMessageManagerLJIIL = interfaceC920150ZwY.LJIIL()) != null) {
                        iMessageManagerLJIIL.removeInterceptor(C917210Zro.a);
                    }
                    this.a.Eh().nl1().setValue(Boolean.TRUE);
                    C917180Zrl.LIZ("OChannelSwitchRoomMessage  change to main room");
                }
                Room room5 = this.a.p;
                if ((room5 != null && j == room5.getId()) || ((room = this.a.p) != null && (room2 = room.subMicRoom) != null && j == room2.getId())) {
                    C917180Zrl.LIZ("OChannelSwitchRoomMessage  same room");
                    return;
                }
                LivePreviewMicFunctionWidget livePreviewMicFunctionWidget2 = this.a;
                livePreviewMicFunctionWidget2.getClass();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start fetchRoom ");
                sb3.append(j);
                C917180Zrl.LIZ(StringBuilderCache.release(sb3));
                PreviewRoomApi.LIZ.getClass();
                livePreviewMicFunctionWidget2.o = C925280a4p.LIZ().fetchRoomInfo(j, "aweme_live_preview_official").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(livePreviewMicFunctionWidget2, 425), 162), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(181), 162));
            }
        }
    };

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManagerLJIIL;
        super.onDestroy();
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null && (iMessageManagerLJIIL = interfaceC920150ZwY.LJIIL()) != null) {
            iMessageManagerLJIIL.removeInterceptor(C917210Zro.a);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        IMessageManager iMessageManagerLJIIL;
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null && (iMessageManagerLJIIL = interfaceC920150ZwY.LJIIL()) != null) {
            iMessageManagerLJIIL.removeInterceptor(C917210Zro.a);
        }
        oi(MessageType.OFFICIAL_CHANNEL_SWITCH_ROOM_MESSAGE.getIntType(), this.r);
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        Room room = this.p;
        if (room != null) {
            room.subMicRoom = null;
        }
        this.p = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        this.p = room;
        Lg(MessageType.OFFICIAL_CHANNEL_SWITCH_ROOM_MESSAGE.getIntType(), this.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    @Override // X.InterfaceC925810a5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r2(com.bytedance.android.livesdkapi.depend.model.live.Room r6, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r7) {
        /*
            r5 = this;
            r3 = 1
            if (r6 == 0) goto L58
            boolean r0 = r6.isOfficialChannelRoom
            if (r0 != r3) goto L58
            r0 = 1
        L8:
            java.lang.String r4 = "live_msequence_sub_message_switch"
            if (r0 == 0) goto L56
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r1 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r1 = (X.InterfaceC925600a5L) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.getLiveSettingValue(r4, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L56
        L24:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canload  "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = "  "
            r2.append(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r1 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r1 = (X.InterfaceC925600a5L) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.getLiveSettingValue(r4, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C917180Zrl.LIZ(r0)
            return r3
        L56:
            r3 = 0
            goto L24
        L58:
            r0 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewMicFunctionWidget.r2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext):boolean");
    }
}
