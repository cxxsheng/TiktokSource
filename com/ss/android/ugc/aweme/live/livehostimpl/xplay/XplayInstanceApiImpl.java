package com.ss.android.ugc.aweme.live.livehostimpl.xplay;

import X.C12D2;
import X.C1477980oSH;
import X.C19760312Cw;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.depend.xplay.CloudGameState;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayAudioCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayVideoCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.XplayEnvParams;
import com.bytedance.android.livehostapi.business.depend.xplay.XplayStartParams;
import com.bytedance.cloudplay.common.api.CloudPlayer;
import com.bytedance.cloudplay.common.model.CloudPlayerInfo;
import com.bytedance.cloudplay.common.model.VideoFrame;
import com.bytedance.cloudplay.common.render.CapCutSharpen;
import com.bytedance.cloudplay.common.render.None;
import com.bytedance.cloudplay.common.render.ProcessorType;
import com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.SeparateBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayManagerInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplaySceneConfig;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class XplayInstanceApiImpl implements IXplayInstanceApi {
    public final XplayEnvParams LIZ;
    public final XGroundPlayerService LIZIZ;
    public final C19760312Cw LIZJ;
    public CloudGameBizInterface LIZLLL;
    public XplayViewInterface LJ;
    public XplayManagerInterface LJFF;
    public boolean LJI;
    public CloudPlayer LJII;
    public CloudPlayer LJIIIIZZ;
    public final CopyOnWriteArrayList<CloudPlayer> LJIIIZ;

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final boolean isInitialized() {
        if (this.LJ != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final boolean h() {
        CloudPlayer cloudPlayer = this.LJIIIIZZ;
        if (cloudPlayer != null) {
            return cloudPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void LLZZZIL() {
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.disableGestureRecognizer(true);
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final View LLZZZZ() {
        CloudPlayer cloudPlayer = this.LJIIIIZZ;
        if (cloudPlayer != null) {
            View view = cloudPlayer.getView();
            Intrinsics.checkNotNull(view);
            return view;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void g() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJIIIIZZ;
            if (cloudPlayer != null) {
                cloudPlayer.play();
                CloudGameBizInterface cloudGameBizInterface = this.LIZLLL;
                if (cloudGameBizInterface != null) {
                    cloudGameBizInterface.setFocusedCloudPlayer(cloudPlayer);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Xplay instance is not initialized");
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final boolean isPlaying() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            if (cloudPlayer == null) {
                return false;
            }
            return cloudPlayer.isPlaying();
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface == null) {
            return false;
        }
        return xplayViewInterface.isPlaying();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void preloadScene() {
        XGroundPlayerService xGroundPlayerService = this.LIZIZ;
        FragmentActivity fragmentActivity = this.LIZ.LIZ;
        Intrinsics.checkNotNull(fragmentActivity);
        SeparateBizInterface separateBizInterfaceCreateSeparateBusiness = xGroundPlayerService.createSeparateBusiness(fragmentActivity, null);
        if (separateBizInterfaceCreateSeparateBusiness != null) {
            separateBizInterfaceCreateSeparateBusiness.preloadScene(new XplaySceneConfig("detailPage"));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final List<C1477980oSH> LLZZLLIL() {
        ArrayList arrayList = new ArrayList();
        Iterator<CloudPlayer> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            CloudPlayer next = it.next();
            CloudPlayerInfo info = next.getInfo();
            if (info != null) {
                C1477980oSH c1477980oSH = new C1477980oSH();
                c1477980oSH.LIZ = next.getName();
                c1477980oSH.LIZIZ = info.getRtcRoomId();
                c1477980oSH.LIZJ = info.getRemoteUserId();
                arrayList.add(c1477980oSH);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void f() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJIIIIZZ;
            if (cloudPlayer != null) {
                cloudPlayer.stop();
                CloudPlayer cloudPlayer2 = this.LJII;
                if (cloudPlayer2 != null) {
                    CloudGameBizInterface cloudGameBizInterface = this.LIZLLL;
                    if (cloudGameBizInterface != null) {
                        cloudGameBizInterface.setFocusedCloudPlayer(cloudPlayer2);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("Xplay instance is not initialized");
            }
            throw new IllegalStateException("Xplay instance is not initialized");
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final CloudGameState getCloudGameState() {
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            com.bytedance.cloudplay.common.model.CloudGameState cloudGameState = xplayViewInterface.getCloudGameState();
            if (cloudGameState == null) {
                return null;
            }
            return new CloudGameState(cloudGameState.getInitLogId(), cloudGameState.getCodecType(), cloudGameState.getCore(), cloudGameState.getRoomId(), cloudGameState.getBusinessParams(), cloudGameState.getMergeStreamToken(), cloudGameState.getPodRtcUserId(), cloudGameState.isPodReconnect());
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final View getGameView() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            if (cloudPlayer != null) {
                View view = cloudPlayer.getView();
                Intrinsics.checkNotNull(view);
                return view;
            }
            throw new IllegalStateException("Xplay instance is not initialized");
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            View view2 = xplayViewInterface.getView();
            Intrinsics.checkNotNull(view2);
            return view2;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void pauseGame() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            if (cloudPlayer != null) {
                cloudPlayer.pause();
            }
            CloudPlayer cloudPlayer2 = this.LJIIIIZZ;
            if (cloudPlayer2 != null) {
                cloudPlayer2.pause();
                return;
            }
            return;
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.pausePlay();
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void playGame() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            if (cloudPlayer != null) {
                cloudPlayer.play();
                return;
            }
            throw new IllegalStateException("Xplay instance is not initialized");
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.play();
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void resumeGame() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            if (cloudPlayer != null) {
                cloudPlayer.resume();
            }
            CloudPlayer cloudPlayer2 = this.LJIIIIZZ;
            if (cloudPlayer2 != null) {
                cloudPlayer2.resume();
                return;
            }
            return;
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.resumePlay();
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void stopGame() {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            if (cloudPlayer != null) {
                cloudPlayer.stop();
            }
            CloudPlayer cloudPlayer2 = this.LJIIIIZZ;
            if (cloudPlayer2 != null) {
                cloudPlayer2.stop();
            }
        }
        if (!this.LJIIIZ.isEmpty()) {
            CopyOnWriteArrayList<CloudPlayer> copyOnWriteArrayList = this.LJIIIZ;
            if (copyOnWriteArrayList != null) {
                Iterator<CloudPlayer> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().stop();
                }
            }
            this.LJIIIZ.clear();
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.stop(true);
            CloudGameBizInterface cloudGameBizInterface = this.LIZLLL;
            if (cloudGameBizInterface != null) {
                cloudGameBizInterface.release();
            }
            XplayManagerInterface xplayManagerInterface = this.LJFF;
            if (xplayManagerInterface != null) {
                xplayManagerInterface.release();
            }
            this.LIZLLL = null;
            this.LJ = null;
            this.LJFF = null;
            this.LJII = null;
            this.LJIIIIZZ = null;
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void updateEnableAudioFrame(boolean z) {
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.updateEnableAudioFrame(z);
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface
    public final void registerReceiveMsgListener(final IXplayMessageInterface.ReceiveMsgListener receiveMsgListener) {
        CloudGameBizInterface cloudGameBizInterface;
        if (receiveMsgListener == null || (cloudGameBizInterface = this.LIZLLL) == null) {
            return;
        }
        cloudGameBizInterface.setBusinessListener(new BusinessListener() { // from class: X.0JL7
            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveAuthRequest() {
                BusinessListener.DefaultImpls.onReceiveAuthRequest(this);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveRealNameAuthRequest() {
                BusinessListener.DefaultImpls.onReceiveRealNameAuthRequest(this);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveExitGameRequest() {
                receiveMsgListener.onReceiveExitGameRequest();
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent) {
                BusinessListener.DefaultImpls.onCommonBizEvent(this, cloudGameBizEvent);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onCommonNotify(Map<String, Object> map) {
                BusinessListener.DefaultImpls.onCommonNotify(this, map);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveMiddlewareCustomMsg(JSONObject jSONObject) {
                BusinessListener.DefaultImpls.onReceiveMiddlewareCustomMsg(this, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceivePodInfo(JSONObject jSONObject) {
                BusinessListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveCustomMsg(String str) {
                receiveMsgListener.onReceiveCustomMsg(str);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void showShareImageDialog(String str, boolean z) {
                BusinessListener.DefaultImpls.showShareImageDialog(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void cloudFileTransfer(String str, String[] strArr, String str2, Function2<? super Boolean, ? super String, Unit> function2) {
                BusinessListener.DefaultImpls.cloudFileTransfer(this, str, strArr, str2, function2);
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface
    public final void sendFrequentCustomMessage(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.sendFrequentCustomMessage(msg);
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final int switchRemoteSimulcastStreamType(int i) {
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            return xplayViewInterface.switchRemoteSimulcastStreamType(i);
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void LJJLL(boolean z) {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            CloudPlayer cloudPlayer2 = this.LJIIIIZZ;
            if (h()) {
                if (cloudPlayer2 != null) {
                    cloudPlayer2.enableVideoFrame(z);
                    return;
                }
                return;
            } else {
                if (cloudPlayer == null) {
                    return;
                }
                cloudPlayer.enableVideoFrame(z);
                return;
            }
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.enableVideoFrame(Boolean.valueOf(z));
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final View LLZZ(String str) {
        CloudPlayer next;
        Iterator<CloudPlayer> it = this.LJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CloudPlayer cloudPlayer = next;
        if (cloudPlayer == null) {
            return null;
        }
        return cloudPlayer.getView();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void addCallback(IXplayInstanceCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C19760312Cw c19760312Cw = this.LIZJ;
        c19760312Cw.getClass();
        if (callback instanceof IXplayPlayerCallback) {
            c19760312Cw.LIZ.LIZ(callback);
        }
        if (callback instanceof IXplayVideoCallback) {
            c19760312Cw.LIZIZ.LIZ(callback);
        }
        if (callback instanceof IXplayAudioCallback) {
            c19760312Cw.LIZJ.LIZ(callback);
        }
        if (callback instanceof C12D2) {
            c19760312Cw.LIZLLL.LIZ(callback);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void b(String name) {
        CloudPlayer next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<CloudPlayer> it = this.LJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), name)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CloudPlayer cloudPlayer = next;
        if (cloudPlayer != null) {
            cloudPlayer.pause();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void c(String name) {
        CloudPlayer next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<CloudPlayer> it = this.LJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), name)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CloudPlayer cloudPlayer = next;
        if (cloudPlayer != null) {
            cloudPlayer.play();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final C1477980oSH d(String str) {
        CloudPlayer next;
        CloudPlayerInfo info;
        CopyOnWriteArrayList<CloudPlayer> copyOnWriteArrayList = this.LJIIIZ;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        Iterator<CloudPlayer> it = copyOnWriteArrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CloudPlayer cloudPlayer = next;
        if (cloudPlayer == null || (info = cloudPlayer.getInfo()) == null) {
            return null;
        }
        C1477980oSH c1477980oSH = new C1477980oSH();
        c1477980oSH.LIZ = str;
        c1477980oSH.LIZIZ = info.getRtcRoomId();
        c1477980oSH.LIZJ = info.getRemoteUserId();
        return c1477980oSH;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void e(String name) {
        CloudPlayer next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<CloudPlayer> it = this.LJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), name)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CloudPlayer cloudPlayer = next;
        if (cloudPlayer != null) {
            cloudPlayer.resume();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void showKeyboard(boolean z) {
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            CloudPlayer cloudPlayer2 = this.LJIIIIZZ;
            if (h()) {
                if (cloudPlayer2 != null) {
                    cloudPlayer2.showKeyboard(z);
                    return;
                }
                return;
            } else {
                if (cloudPlayer == null) {
                    return;
                }
                cloudPlayer.showKeyboard(z);
                return;
            }
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.showKeyboard(z);
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void initGame(XplayStartParams startParams) {
        Context context;
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        if (!isInitialized()) {
            FragmentActivity fragmentActivity = this.LIZ.LIZ;
            Intrinsics.checkNotNull(fragmentActivity);
            if (startParams.LJJ) {
                context = startParams.LJJI;
                Intrinsics.checkNotNull(context);
            } else {
                context = fragmentActivity;
            }
            XGroundPlayerService xGroundPlayerService = this.LIZIZ;
            XplayEnvParams xplayEnvParams = this.LIZ;
            xGroundPlayerService.initialize(context, xplayEnvParams.LIZIZ, xplayEnvParams.LIZJ);
            if (startParams.LJJ) {
                fragmentActivity = null;
            }
            CloudGameBizInterface cloudGameBizInterfaceCreateCloudGameBusiness = this.LIZIZ.createCloudGameBusiness(fragmentActivity);
            Intrinsics.checkNotNull(cloudGameBizInterfaceCreateCloudGameBusiness);
            XplayViewInterface xplayViewInterfaceCreateXplayView = this.LIZIZ.createXplayView(cloudGameBizInterfaceCreateCloudGameBusiness);
            Intrinsics.checkNotNull(xplayViewInterfaceCreateXplayView);
            XplayManagerInterface xplayManagerInterfaceCreateXplayManager = this.LIZIZ.createXplayManager();
            Intrinsics.checkNotNull(xplayManagerInterfaceCreateXplayManager);
            this.LIZLLL = cloudGameBizInterfaceCreateCloudGameBusiness;
            this.LJ = xplayViewInterfaceCreateXplayView;
            this.LJFF = xplayManagerInterfaceCreateXplayManager;
            if (startParams.LJJ) {
                xplayViewInterfaceCreateXplayView.attachContext(startParams.LJJI);
            }
            com.ss.android.ugc.aweme.plugin.xground.player.api.XplayStartParams xplayStartParams = new com.ss.android.ugc.aweme.plugin.xground.player.api.XplayStartParams();
            String str = startParams.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            xplayStartParams.LIZ = str;
            String str2 = startParams.LIZIZ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            xplayStartParams.LIZIZ = str2;
            xplayStartParams.LIZJ = startParams.LIZJ;
            xplayStartParams.LIZLLL = startParams.LIZLLL;
            String str3 = startParams.LJ;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            xplayStartParams.LJ = str3;
            xplayStartParams.LJFF = startParams.LJFF;
            xplayStartParams.LJI = startParams.LJI;
            Map<String, ? extends Object> map = startParams.LJII;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            xplayStartParams.LJII = map;
            Map<String, ? extends Object> map2 = startParams.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(map2, "<set-?>");
            xplayStartParams.LJIIIIZZ = map2;
            Map<String, ? extends Object> map3 = startParams.LJIIJ;
            Intrinsics.checkNotNullParameter(map3, "<set-?>");
            xplayStartParams.LJIIIZ = map3;
            Map<String, ? extends Object> map4 = startParams.LJIIIZ;
            Intrinsics.checkNotNullParameter(map4, "<set-?>");
            xplayStartParams.LJIIJ = map4;
            xplayStartParams.LJIIJJI = startParams.LJIIJJI;
            xplayStartParams.LJIIL = startParams.LJIIL;
            xplayStartParams.LJIILIIL = startParams.LJIILIIL;
            xplayStartParams.LJIILJJIL = startParams.LJIILJJIL;
            xplayStartParams.LJIILL = startParams.LJIILL;
            xplayStartParams.LJIILLIIL = startParams.LJIILLIIL;
            xplayStartParams.LJIJ = startParams.LJIIZILJ;
            xplayStartParams.LJIJI = startParams.LJIJ;
            xplayStartParams.LIZLLL(startParams.LJIJI);
            xplayStartParams.LIZJ(startParams.LJIJJ);
            xplayStartParams.LIZIZ(startParams.LJIJJLI);
            xplayStartParams.LJI(startParams.LJJIFFI);
            xplayStartParams.LJIJJLI = startParams.LJJII;
            final C19760312Cw c19760312Cw = this.LIZJ;
            final ALambdaS512S0200000_39 aLambdaS512S0200000_39 = new ALambdaS512S0200000_39(startParams, this, 177);
            xplayViewInterfaceCreateXplayView.init(xplayStartParams, new PlayerListener(c19760312Cw, aLambdaS512S0200000_39) { // from class: X.12Cx
                public final Function1<List<? extends CloudPlayer>, Unit> LIZ;
                public final C12D1<IXplayPlayerCallback> LIZIZ;
                public final C12D1<IXplayVideoCallback> LIZJ;
                public final C12D1<IXplayAudioCallback> LIZLLL;

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onInitReqSuccess() {
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onSwitchResolution(Integer num, String str4) {
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onInitSuccess() {
                    Iterator<T> it = this.LIZIZ.LIZ.iterator();
                    while (it.hasNext()) {
                        ((IXplayPlayerCallback) it.next()).onInitSuccess();
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onPlaySuccess() {
                    Iterator<T> it = this.LIZIZ.LIZ.iterator();
                    while (it.hasNext()) {
                        ((IXplayPlayerCallback) it.next()).onPlaySuccess();
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onVideoFrame(VideoFrame videoFrame) {
                    if (videoFrame != null) {
                        C2405291Iz6 c2405291Iz6 = new C2405291Iz6(videoFrame);
                        Iterator<T> it = this.LIZJ.LIZ.iterator();
                        while (it.hasNext()) {
                            ((IXplayVideoCallback) it.next()).onVideoFrame(c2405291Iz6);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public void onPlayEvent(PlayerEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    for (IXplayPlayerCallback iXplayPlayerCallback : this.LIZIZ.LIZ) {
                        int i = event.LIZ;
                        JSONObject jSONObject = event.LIZIZ;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        iXplayPlayerCallback.onPlayEvent(new com.bytedance.android.livehostapi.business.depend.xplay.PlayerEvent(i, jSONObject));
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onCloudPlayerList(List<? extends CloudPlayer> players) {
                    Intrinsics.checkNotNullParameter(players, "players");
                    this.LIZ.invoke(players);
                    ArrayList arrayList = new ArrayList();
                    for (CloudPlayer cloudPlayer : players) {
                        String name = cloudPlayer.getName();
                        if (name != null && name.length() > 0) {
                            arrayList.add(cloudPlayer.getName());
                        }
                    }
                    Iterator<T> it = this.LIZIZ.LIZ.iterator();
                    while (it.hasNext()) {
                        ((IXplayPlayerCallback) it.next()).onCloudPlayerList(arrayList);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(c19760312Cw, "callbackManager");
                    Intrinsics.checkNotNullParameter(aLambdaS512S0200000_39, "onCloudPlayer");
                    this.LIZ = aLambdaS512S0200000_39;
                    this.LIZIZ = c19760312Cw.LIZ;
                    this.LIZJ = c19760312Cw.LIZIZ;
                    this.LIZLLL = c19760312Cw.LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onInitFail(int i, String str4) {
                    String str5;
                    for (IXplayPlayerCallback iXplayPlayerCallback : this.LIZIZ.LIZ) {
                        if (str4 == null) {
                            str5 = "";
                        } else {
                            str5 = str4;
                        }
                        iXplayPlayerCallback.onInitFail(i, str5);
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onPlayFail(int i, String str4) {
                    String str5;
                    for (IXplayPlayerCallback iXplayPlayerCallback : this.LIZIZ.LIZ) {
                        if (str4 == null) {
                            str5 = "";
                        } else {
                            str5 = str4;
                        }
                        iXplayPlayerCallback.onPlayFail(i, str5);
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onError(String str4, String str5) {
                    String str6;
                    for (IXplayPlayerCallback iXplayPlayerCallback : this.LIZIZ.LIZ) {
                        String str7 = "";
                        if (str4 == null) {
                            str6 = "";
                        } else {
                            str6 = str4;
                        }
                        if (str5 != null) {
                            str7 = str5;
                        }
                        iXplayPlayerCallback.onError(str6, str7);
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
                public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                    if (byteBuffer == null) {
                        return;
                    }
                    Iterator<T> it = this.LIZLLL.LIZ.iterator();
                    while (it.hasNext()) {
                        ((IXplayAudioCallback) it.next()).onAudioFrame(byteBuffer, i, i2, i3);
                    }
                }
            });
            Map<String, ? extends Object> map5 = startParams.LJIIIZ;
            if (map5 != null) {
                for (Map.Entry<String, ? extends Object> entry : map5.entrySet()) {
                    cloudGameBizInterfaceCreateCloudGameBusiness.addMonitorCommonParams(entry.getKey(), entry.getValue());
                }
                return;
            }
            return;
        }
        "Xplay instance is already initialized".toString();
        throw new IllegalStateException("Xplay instance is already initialized");
    }

    public XplayInstanceApiImpl(XplayEnvParams envParams, XGroundPlayerService xGroundPlayerService) {
        Intrinsics.checkNotNullParameter(envParams, "envParams");
        Intrinsics.checkNotNullParameter(xGroundPlayerService, "xGroundPlayerService");
        this.LIZ = envParams;
        this.LIZIZ = xGroundPlayerService;
        this.LIZJ = new C19760312Cw();
        this.LJIIIZ = new CopyOnWriteArrayList<>();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void LIZ(String str, boolean z) {
        CloudPlayer next;
        Iterator<CloudPlayer> it = this.LJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CloudPlayer cloudPlayer = next;
        if (cloudPlayer != null) {
            cloudPlayer.enableAudio(z);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface
    public final void sendMsgWithListener(String msg, final IXplayMessageInterface.SendMsgListener sendMsgListener) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.LJI) {
            CloudPlayer cloudPlayer = this.LJII;
            if (cloudPlayer != null) {
                cloudPlayer.sendCustomMessage(msg, new Function4<Boolean, Integer, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.xplay.XplayInstanceApiImpl$sendMsgWithListener$1$1
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, String str, String str2) {
                        boolean zBooleanValue = bool.booleanValue();
                        int iIntValue = num.intValue();
                        String str3 = str;
                        String str4 = str2;
                        IXplayMessageInterface.SendMsgListener sendMsgListener2 = sendMsgListener;
                        if (sendMsgListener2 != null) {
                            sendMsgListener2.onSendResult(zBooleanValue, iIntValue, str3, str4);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            throw new IllegalStateException("Xplay instance is not initialized");
        }
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.sendCustomMessage(msg, new ITransfer$SendListener() { // from class: X.12DB
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener
                public final void onSendResult(boolean z, int i, String str, String str2) {
                    IXplayMessageInterface.SendMsgListener sendMsgListener2 = sendMsgListener;
                    if (sendMsgListener2 != null) {
                        sendMsgListener2.onSendResult(z, i, str, str2);
                    }
                }
            });
            return;
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void a(float f, float f2, float f3, boolean z) {
        XplayViewInterface xplayViewInterface = this.LJ;
        if (xplayViewInterface != null) {
            if (z) {
                xplayViewInterface.setVideoProcessor(new CapCutSharpen(f, f2, f3));
                return;
            } else {
                xplayViewInterface.setVideoProcessor(None.INSTANCE);
                return;
            }
        }
        throw new IllegalStateException("Xplay instance is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi
    public final void LIZIZ(String str, float f, float f2, float f3, boolean z) {
        ProcessorType capCutSharpen;
        CloudPlayer next;
        if (z) {
            capCutSharpen = new CapCutSharpen(f, f2, f3);
        } else {
            capCutSharpen = None.INSTANCE;
        }
        Iterator<CloudPlayer> it = this.LJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CloudPlayer cloudPlayer = next;
        if (cloudPlayer != null) {
            cloudPlayer.setVideoProcessor(capCutSharpen);
        }
    }
}
