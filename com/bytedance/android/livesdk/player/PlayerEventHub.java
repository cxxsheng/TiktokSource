package com.bytedance.android.livesdk.player;

import X.C0ZP4;
import X.C0ZYT;
import X.C1573505z8;
import X.C902970ZNs;
import X.C904440ZTj;
import X.C905610ZXw;
import X.C906210Za4;
import X.C907010ZbM;
import X.C907040ZbP;
import X.C907060ZbR;
import X.InterfaceC905600ZXv;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdkapi.model.LayoutEvent;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.SwitchResolutionResult;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PlayerEventHub implements IRoomEventHub {
    public static final Lazy<Boolean> LJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(523));
    public final InterfaceC905600ZXv LIZ;
    public final C907040ZbP<Boolean> LIZIZ;
    public final PlayerLoggerNextLiveData<Boolean> LIZJ;
    public final PlayerLoggerNextLiveData<Pair<Integer, Integer>> LIZLLL;
    public final C907040ZbP<String> LJ;
    public final C907040ZbP<String> LJFF;
    public final C907040ZbP<Long> LJI;
    public final C907040ZbP<C1573505z8> LJII;
    public final C907040ZbP<ByteBuffer> LJIIIIZZ;
    public final C907040ZbP<String> LJIIIZ;
    public final PlayerLoggerNextLiveData<Boolean> LJIIJ;
    public final PlayerLoggerNextLiveData<Boolean> LJIIJJI;
    public final PlayerLoggerNextLiveData<Boolean> LJIIL;
    public final PlayerLoggerNextLiveData<Boolean> LJIILIIL;
    public final PlayerLoggerNextLiveData<Boolean> LJIILJJIL;
    public final C907010ZbM<Boolean> LJIILL;
    public final C907010ZbM<Boolean> LJIILLIIL;
    public final PlayerLoggerNextLiveData<Boolean> LJIIZILJ;
    public final C907040ZbP<Boolean> LJIJ;
    public final C907040ZbP<Boolean> LJIJI;
    public final C907040ZbP<Boolean> LJIJJ;
    public final C907040ZbP<Boolean> LJIJJLI;
    public final C907040ZbP<String> LJIL;
    public final C907040ZbP<Boolean> LJJ;
    public final C907010ZbM<Boolean> LJJI;
    public final MutableLiveData<Boolean> LJJIFFI;
    public final MutableLiveData<Boolean> LJJII;
    public final MutableLiveData<Integer> LJJIII;
    public final MutableLiveData<Long> LJJIIJ;
    public final MutableLiveData<Integer> LJJIIJZLJL;
    public final MutableLiveData<Long> LJJIIZ;
    public final MutableLiveData<JSONObject> LJJIIZI;
    public final C907040ZbP<SwitchResolutionResult> LJJIJ;
    public final C907040ZbP<Integer> LJJIJIIJI;
    public final C907040ZbP<Integer> LJJIJIIJIL;
    public final C907040ZbP<String> LJJIJIL;
    public final C907040ZbP<Boolean> LJJIJL;
    public final C907040ZbP<Boolean> LJJIJLIJ;
    public final PlayerLoggerNextLiveData<Boolean> LJJIL;
    public final C904440ZTj LJJIZ;
    public final PlayerLoggerNextLiveData<Boolean> LJJJ;
    public final MutableLiveData<IRenderView> LJJJI;
    public final MutableLiveData<Boolean> LJJJIL;
    public final MutableLiveData<Boolean> LJJJJ;
    public MutableLiveData<Boolean> LJJJJI;
    public final MutableLiveData<String> LJJJJIZL;
    public final MutableLiveData<Boolean> LJJJJJ;
    public final MutableLiveData<LayoutEvent> LJJJJJL;
    public final C907040ZbP<Boolean> LJJJJL;
    public final C907040ZbP LJJJJLI;
    public final C907040ZbP LJJJJLL;
    public final MutableLiveData<Boolean> LJJJJZ;
    public final MutableLiveData<Pair<Integer, String>> LJJJJZI;
    public final MutableLiveData<Set<String>> LJJJLIIL;
    public volatile boolean LJJJLL;
    public final MutableLiveData<Boolean> LJJJLZIJ;
    public final C907040ZbP<Map<String, String>> LJJJZ;
    public final MutableLiveData<C906210Za4> LJJL;

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getAbrSwitch() {
        return this.LJJIJIIJIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<String> getAfterCdnDisasterToleranceStreamDataString() {
        return this.LJJJJIZL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getAllSurfaceReadyFirstFrameRender() {
        return this.LJIJJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Integer> getAudioRenderStall() {
        return this.LJJIIJZLJL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Long> getAudioRenderStallNew() {
        return this.LJJIIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getBackgroundHandlerRunning() {
        return this.LJJIJLIJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getBackgroundStopIn4G() {
        return this.LJJJJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getBinarySeiUpdate() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<IRenderView> getBindRenderView() {
        return this.LJJJI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getClientMobileTrafficUsedExceed() {
        return this.LJJJJI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Set<String>> getDisableResolutionList() {
        return this.LJJJLIIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getExtraSurfaceReadyFirstFrameRender() {
        return this.LJIJI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getFirstFrame() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getJsonObjectSeiUpdate() {
        return this.LJII;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getLastKeyFrameSei() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<LayoutEvent> getLayoutEvent() {
        return this.LJJJJJL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getLiveEnd() {
        return this.LJJI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getMainSurfaceReadyFirstFrameRender() {
        return this.LJIJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Pair<Integer, String>> getOnNetworkQualityChanged() {
        return this.LJJJJZI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlayComplete() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<JSONObject> getPlayMonitorLog() {
        return this.LJJIIZI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlayPrepared() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlayResume() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlayerBlur() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlayerMediaError() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlayerMute() {
        return this.LJIILL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlaying() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPlayingHandlerRunning() {
        return this.LJJIJL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getPtsUpdate() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getReleased() {
        return this.LJIIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getReset() {
        return this.LJJIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getResetSurface() {
        return this.LJJJJJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getResolutionDegrade() {
        return this.LJJIJIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final boolean getResolutionRemoved() {
        return this.LJJJLL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getRoomFinish() {
        return this.LJJJJZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<C0ZP4> getSceneChange() {
        return this.LJJIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getSeiUpdate() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getSmoothSwitchResolutionError() {
        return this.LJJIJIIJI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getStallEnd() {
        return this.LJJII;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getStallStart() {
        return this.LJJIFFI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getStartPullStream() {
        return this.LJJJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getStopped() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getSurfaceControlChange() {
        return this.LJJJLZIJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Boolean> getSurfaceReady() {
        return this.LJJJIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getSurfaceReadyFirstFrameRender() {
        return this.LJIIZILJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getSwitchResolutionResult() {
        return this.LJJIJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Integer> getVideoRenderStall() {
        return this.LJJIII;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<Long> getVideoRenderStallNew() {
        return this.LJJIIJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getVideoSizeChanged() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<C902970ZNs> getVrBgLogUpdateOrSend() {
        return this.LJJJJLL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getVrEffectEvent() {
        return this.LJIL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getVrLive() {
        return this.LJJJJL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData getVrStreamEnable() {
        return this.LJIJJLI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<List<Float>> getVrViewAngleChange() {
        return this.LJJJJLI;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData<C906210Za4> getWtnPlayEvent() {
        return this.LJJL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final MutableLiveData isSeiCropping() {
        return this.LJJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final void setResolutionRemoved(boolean z) {
        this.LJJJLL = z;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final void setClientMobileTrafficUsedExceed(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.LJJJJI = mutableLiveData;
    }

    /* JADX WARN: Type inference failed for: r0v47, types: [X.0ZTj] */
    public PlayerEventHub(final LivePlayerClient client) {
        C907040ZbP<String> c907040ZbP;
        MutableLiveData<IRenderView> c907040ZbP2;
        Intrinsics.checkNotNullParameter(client, "client");
        InterfaceC905600ZXv spmLogger = client.getSpmLogger();
        this.LIZ = spmLogger;
        C907040ZbP<Boolean> c907040ZbP3 = new C907040ZbP<>();
        Boolean bool = Boolean.FALSE;
        c907040ZbP3.setValue(bool);
        this.LIZIZ = c907040ZbP3;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData = new PlayerLoggerNextLiveData<>(spmLogger, "firstFrame");
        playerLoggerNextLiveData.setValue(bool);
        this.LIZJ = playerLoggerNextLiveData;
        this.LIZLLL = new PlayerLoggerNextLiveData<>(spmLogger, "videoSizeChanged");
        if (LJJLI.getValue().booleanValue()) {
            final C905610ZXw costTracer = client.getCostTracer();
            c907040ZbP = new C907040ZbP<String>(costTracer) { // from class: X.0ZbO
                public final C905610ZXw c;
                public final WeakHashMap<Observer<? super String>, C905860ZYv> d = new WeakHashMap<>();

                {
                    this.c = costTracer;
                }

                public final C905860ZYv LIZ(Observer observer) {
                    C905860ZYv c905860ZYv;
                    if (SettingKeyUtils.LIZ() && (c905860ZYv = this.d.get(observer)) != null) {
                        return c905860ZYv;
                    }
                    C905860ZYv c905860ZYv2 = new C905860ZYv(this.c, observer);
                    this.d.put(observer, c905860ZYv2);
                    return c905860ZYv2;
                }

                @Override // X.C907040ZbP, androidx.lifecycle.LiveData
                public final void removeObserver(Observer<? super String> observer) {
                    Object obj;
                    C905860ZYv c905860ZYv;
                    C907080ZbT c907080ZbT;
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    if (SettingKeyUtils.LIZ()) {
                        Set<Map.Entry<Observer<? super String>, C905860ZYv>> setEntrySet = this.d.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                        Iterator<T> it = setEntrySet.iterator();
                        while (true) {
                            obj = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            Object value = ((Map.Entry) next).getValue();
                            if ((observer instanceof C907080ZbT) && (c907080ZbT = (C907080ZbT) observer) != null) {
                                obj = c907080ZbT.b;
                            }
                            if (Intrinsics.areEqual(value, obj)) {
                                obj = next;
                                break;
                            }
                        }
                        Map.Entry entry = (Map.Entry) obj;
                        if (entry != null && (c905860ZYv = (C905860ZYv) entry.getValue()) != null) {
                            Observer<? super String> observer2 = c905860ZYv.b;
                            if (observer2 != null) {
                                this.d.remove(observer2);
                            }
                            super.removeObserver(c905860ZYv);
                            return;
                        }
                        C905860ZYv c905860ZYv2 = this.d.get(observer);
                        if (c905860ZYv2 != null) {
                            this.d.remove(observer);
                            super.removeObserver(c905860ZYv2);
                            return;
                        } else {
                            super.removeObserver(observer);
                            return;
                        }
                    }
                    C905860ZYv c905860ZYv3 = this.d.get(observer);
                    if (c905860ZYv3 != null) {
                        this.d.remove(observer);
                        super.removeObserver(c905860ZYv3);
                    } else {
                        super.removeObserver(observer);
                    }
                }

                @Override // X.C907040ZbP
                public final void observeForever(Observer<? super String> observer, boolean z) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    super.observeForever(LIZ(observer), false);
                }

                @Override // X.C907040ZbP
                public final void observe(LifecycleOwner owner, Observer<? super String> observer, boolean z) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    super.observe(owner, LIZ(observer), z);
                }
            };
        } else {
            c907040ZbP = new C907040ZbP<>();
        }
        this.LJ = c907040ZbP;
        this.LJFF = new C907040ZbP<>();
        C907040ZbP<Long> c907040ZbP4 = new C907040ZbP<>();
        c907040ZbP4.setValue(0L);
        this.LJI = c907040ZbP4;
        this.LJII = new C907040ZbP<>();
        this.LJIIIIZZ = new C907040ZbP<>();
        this.LJIIIZ = new C907040ZbP<>();
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData2 = new PlayerLoggerNextLiveData<>(spmLogger, "playing");
        playerLoggerNextLiveData2.setValue(bool);
        this.LJIIJ = playerLoggerNextLiveData2;
        Lazy<Boolean> lazy = PlayerLoggerNextLiveData.h;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData3 = new PlayerLoggerNextLiveData<>(spmLogger, "stopped", lazy.getValue().booleanValue());
        playerLoggerNextLiveData3.setValue(bool);
        this.LJIIJJI = playerLoggerNextLiveData3;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData4 = new PlayerLoggerNextLiveData<>(spmLogger, "released", lazy.getValue().booleanValue());
        playerLoggerNextLiveData4.setValue(bool);
        this.LJIIL = playerLoggerNextLiveData4;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData5 = new PlayerLoggerNextLiveData<>(spmLogger, "playComplete");
        playerLoggerNextLiveData5.setValue(bool);
        this.LJIILIIL = playerLoggerNextLiveData5;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData6 = new PlayerLoggerNextLiveData<>(spmLogger, "playResume");
        playerLoggerNextLiveData6.setValue(bool);
        this.LJIILJJIL = playerLoggerNextLiveData6;
        C907010ZbM<Boolean> c907010ZbM = new C907010ZbM<>(spmLogger, "playerMute");
        c907010ZbM.setValue(bool);
        this.LJIILL = c907010ZbM;
        C907010ZbM<Boolean> c907010ZbM2 = new C907010ZbM<>(spmLogger, "playerBlur");
        c907010ZbM2.setValue(bool);
        this.LJIILLIIL = c907010ZbM2;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData7 = new PlayerLoggerNextLiveData<>(spmLogger, "surfaceReadyFirstFrameRender");
        playerLoggerNextLiveData7.setValue(bool);
        this.LJIIZILJ = playerLoggerNextLiveData7;
        C907040ZbP<Boolean> c907040ZbP5 = new C907040ZbP<>();
        c907040ZbP5.setValue(bool);
        this.LJIJ = c907040ZbP5;
        C907040ZbP<Boolean> c907040ZbP6 = new C907040ZbP<>();
        c907040ZbP6.setValue(bool);
        this.LJIJI = c907040ZbP6;
        C907040ZbP<Boolean> c907040ZbP7 = new C907040ZbP<>();
        c907040ZbP7.setValue(bool);
        this.LJIJJ = c907040ZbP7;
        this.LJIJJLI = new C907040ZbP<>();
        this.LJIL = new C907040ZbP<>();
        C907040ZbP<Boolean> c907040ZbP8 = new C907040ZbP<>();
        c907040ZbP8.setValue(bool);
        this.LJJ = c907040ZbP8;
        C907010ZbM<Boolean> c907010ZbM3 = new C907010ZbM<>(spmLogger, "liveEnd");
        c907010ZbM3.setValue(bool);
        this.LJJI = c907010ZbM3;
        this.LJJIFFI = new MutableLiveData<>();
        this.LJJII = new MutableLiveData<>();
        this.LJJIII = new MutableLiveData<>();
        this.LJJIIJ = new MutableLiveData<>();
        this.LJJIIJZLJL = new MutableLiveData<>();
        this.LJJIIZ = new MutableLiveData<>();
        this.LJJIIZI = new MutableLiveData<>();
        C907040ZbP<SwitchResolutionResult> c907040ZbP9 = new C907040ZbP<>();
        c907040ZbP9.setValue(new SwitchResolutionResult(true));
        this.LJJIJ = c907040ZbP9;
        C907040ZbP<Integer> c907040ZbP10 = new C907040ZbP<>();
        c907040ZbP10.setValue(-1);
        this.LJJIJIIJI = c907040ZbP10;
        C907040ZbP<Integer> c907040ZbP11 = new C907040ZbP<>();
        c907040ZbP11.setValue(-1);
        this.LJJIJIIJIL = c907040ZbP11;
        this.LJJIJIL = new C907040ZbP<>();
        C907040ZbP<Boolean> c907040ZbP12 = new C907040ZbP<>();
        c907040ZbP12.setValue(bool);
        this.LJJIJL = c907040ZbP12;
        C907040ZbP<Boolean> c907040ZbP13 = new C907040ZbP<>();
        c907040ZbP13.setValue(bool);
        this.LJJIJLIJ = c907040ZbP13;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData8 = new PlayerLoggerNextLiveData<>(spmLogger, "reset");
        playerLoggerNextLiveData8.setValue(bool);
        this.LJJIL = playerLoggerNextLiveData8;
        this.LJJIZ = new MutableLiveData<C0ZP4>() { // from class: X.0ZTj
            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(Object obj) {
                super.setValue(obj);
                client.updatePreviewFlag$live_player_impl_release();
            }
        };
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData9 = new PlayerLoggerNextLiveData<>(spmLogger, "startPullStream");
        playerLoggerNextLiveData9.setValue(bool);
        this.LJJJ = playerLoggerNextLiveData9;
        if (((C0ZYT) LivePlayerService.INSTANCE.getConfig(C0ZYT.class)).LIZJ()) {
            c907040ZbP2 = new C907060ZbR<>();
        } else {
            c907040ZbP2 = new C907040ZbP<>();
        }
        this.LJJJI = c907040ZbP2;
        this.LJJJIL = new MutableLiveData<>();
        this.LJJJJ = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(bool);
        this.LJJJJI = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue("");
        this.LJJJJIZL = mutableLiveData2;
        this.LJJJJJ = new MutableLiveData<>(bool);
        this.LJJJJJL = new MutableLiveData<>();
        C907040ZbP<Boolean> c907040ZbP14 = new C907040ZbP<>();
        c907040ZbP14.setValue(bool);
        this.LJJJJL = c907040ZbP14;
        this.LJJJJLI = new C907040ZbP();
        this.LJJJJLL = new C907040ZbP();
        this.LJJJJZ = new MutableLiveData<>();
        this.LJJJJZI = new MutableLiveData<>();
        this.LJJJLIIL = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.LJJJLZIJ = mutableLiveData3;
        C907040ZbP<Map<String, String>> c907040ZbP15 = new C907040ZbP<>();
        c907040ZbP15.setValue(null);
        this.LJJJZ = c907040ZbP15;
        this.LJJL = new MutableLiveData<>();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public final void observeException(LifecycleOwner lifecycleOwner, com.ss.android.ugc.aweme.compat.nullable.Observer<Map<String, String>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LJJJZ.observe(lifecycleOwner, observer, false);
    }
}
