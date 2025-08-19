package com.bytedance.gamecp.cloudgame_impl.xplaylistener;

import X.C197412125n;
import X.C19758012Bz;
import X.InterfaceC197468127r;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CGXPlayWrapperListener implements IXPlayApiForLive.PlayerListener {
    public final C19758012Bz a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(18));

    public final Map<String, C197412125n> LIZ() {
        return (Map) this.b.getValue();
    }

    public final InterfaceC197468127r LIZIZ() {
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeProviderDispatcher = c19758012Bz.LIZJ) != null) {
            return cGRuntimeProviderDispatcher.LIZIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onInitReqSuccess();
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onInitReqSuccess();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onInitSuccess();
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onInitSuccess();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onLogin();
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onLogin();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onPlaySuccess();
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onPlaySuccess();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onReceiveExitGameRequest();
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onReceiveExitGameRequest();
        }
    }

    public CGXPlayWrapperListener(C19758012Bz c19758012Bz) {
        this.a = c19758012Bz;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onCommonNotify(map);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onCommonNotify(map);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onPlayEvent(event);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onPlayEvent(event);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onReceiveCustomMsg(str);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onReceiveCustomMsg(str);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onReceivePodInfo(jSONObject);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onReceivePodInfo(jSONObject);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.LJJIFFI(action, jSONObject);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onCommonBizEvent(i, map);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onCommonBizEvent(i, map);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onError(str, str2);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onError(str, str2);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onFirstFrameCancel(i, error);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onFirstFrameCancel(i, error);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onInitFail(i, str);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onInitFail(i, str);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onPlayFail(i, str);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onPlayFail(i, str);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onReceiveLoginResult(i, str);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onReceiveLoginResult(i, str);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onSwitchResolution(num, str);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onSwitchResolution(num, str);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).showShareImageDialog(imagePath, z);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.showShareImageDialog(imagePath, z);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        Iterator<T> it = LIZ().values().iterator();
        while (it.hasNext()) {
            ((C197412125n) it.next()).onAudioFrame(byteBuffer, i, i2, i3);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onAudioFrame(byteBuffer, i, i2, i3);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        for (C197412125n c197412125n : LIZ().values()) {
            c197412125n.getClass();
            IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(c197412125n, byteBuffer, str, i, i2, j);
        }
        InterfaceC197468127r interfaceC197468127rLIZIZ = LIZIZ();
        if (interfaceC197468127rLIZIZ != null) {
            interfaceC197468127rLIZIZ.onVideoFrame(byteBuffer, str, i, i2, j);
        }
    }
}
