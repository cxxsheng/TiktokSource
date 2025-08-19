package com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task;

import X.AbstractC1707970uRE;
import X.C1707990uRG;
import X.C1708040uRL;
import X.C1711350uWg;
import X.C1751770vZs;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702306eo;
import X.InterfaceC1708010uRI;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class PingFormatTask extends AbstractC1707970uRE {
    public static final /* synthetic */ int LJ = 0;
    public final InterfaceC1708010uRI LIZIZ;
    public final C1708040uRL LIZJ;
    public final C1711350uWg LIZLLL;

    public final void LIZIZ(long j) {
        CompositeDisposable compositeDisposable;
        if (j <= 0) {
            j = 60;
        }
        Disposable disposableSubscribe = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 709), 76));
        C1708040uRL c1708040uRL = this.LIZJ;
        if (c1708040uRL != null && (compositeDisposable = (CompositeDisposable) c1708040uRL.LJFF.getValue()) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    @Override // X.AbstractC1707970uRE
    public final void LIZ(Map<String, ? extends Object> map) {
        RoomState roomState;
        FormatChatMode value;
        FormatChatMode formatChatMode;
        String bizRoomId;
        Long longOrNull;
        String value2;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<FormatChatMode> interfaceC1162204ZtEl1;
        C1708040uRL c1708040uRL = this.LIZJ;
        ComponentActivity componentActivity = null;
        if (c1708040uRL != null) {
            roomState = c1708040uRL.LJI;
        } else {
            roomState = null;
        }
        if (roomState != RoomState.PREPARED) {
            return;
        }
        C1711350uWg c1711350uWg = this.LIZLLL;
        if (c1711350uWg == null || (interfaceC1162204ZtEl1 = c1711350uWg.el1()) == null || (value = interfaceC1162204ZtEl1.getValue()) == null) {
            value = FormatChatMode.TEXT;
        }
        C1711350uWg c1711350uWg2 = this.LIZLLL;
        if (c1711350uWg2 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1711350uWg2.x.LIZ(c1711350uWg2, C1711350uWg.F[22])) == null || (formatChatMode = (FormatChatMode) interfaceC1162304Zu.getValue()) == null) {
            formatChatMode = FormatChatMode.TEXT;
        }
        FormatRoom formatRoom = this.LIZJ.LJ;
        if (formatRoom != null && (bizRoomId = formatRoom.getBizRoomId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(bizRoomId)) != null) {
            long jLongValue = longOrNull.longValue();
            C1711350uWg c1711350uWg3 = this.LIZLLL;
            if (c1711350uWg3 != null && (interfaceC1702306eoFl1 = c1711350uWg3.fl1()) != null) {
                value2 = interfaceC1702306eoFl1.getValue();
            } else {
                value2 = null;
            }
            FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
            long j = this.LIZJ.LIZIZ;
            int code = value.getCode();
            int code2 = formatChatMode.getCode();
            FormatRoomApi formatRoomApi2 = C1751770vZs.LIZ;
            if (value2 == null) {
                value2 = "";
            }
            Disposable disposableSubscribe = formatRoomApi2.pingFormat(j, jLongValue, code, code2, value2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 707), 76), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 708), 76));
            if (disposableSubscribe != null) {
                Context context = this.LIZJ.LIZ;
                if (context instanceof FragmentActivity) {
                    componentActivity = (ComponentActivity) context;
                }
                IMExtKt.autoDispose(disposableSubscribe, componentActivity);
            }
        }
    }

    public PingFormatTask(C1707990uRG formatLifecycleDispatcher, C1708040uRL c1708040uRL, C1711350uWg c1711350uWg) {
        Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
        this.LIZIZ = formatLifecycleDispatcher;
        this.LIZJ = c1708040uRL;
        this.LIZLLL = c1711350uWg;
    }
}
