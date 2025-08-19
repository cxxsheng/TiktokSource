package com.bytedance.ies.xelement;

import X.AbstractC2143408Ld;
import X.C2143208Lb;
import X.C2201721AzX;
import X.C2349671Gra;
import X.C2349691Grc;
import X.C2349701Grd;
import X.InterfaceC2143508Le;
import X.InterfaceC2200551Axe;
import X.InterfaceC2201931Azs;
import X.InterfaceC2349661GrZ;
import X.InterfaceC2349751Gri;
import android.content.Context;
import com.bytedance.ies.xelement.common.IPlayerConfig;
import com.bytedance.ies.xelement.common.LoopMode;
import com.bytedance.ies.xelement.common.LynxPlaybackState;
import com.bytedance.ies.xelement.common.PlayerType;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.impl.DefaultLynxAudioPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LynxAudio extends UISimpleView<AbstractC2143408Ld> implements InterfaceC2349751Gri, InterfaceC2143508Le, InterfaceC2201931Azs {
    public static final C2349671Gra Companion = new Object() { // from class: X.1Gra
    };
    public static final String TAG = "LynxAudio";
    public InterfaceC2200551Axe mActivityMonitor;
    public Long mLastCacheTime;
    public IPlayerConfig mPlayerConfig;

    @Override // X.InterfaceC2201931Azs
    public void onAppBackground() {
    }

    @Override // X.InterfaceC2201931Azs
    public void onAppForeground() {
    }

    @Override // X.InterfaceC2143508Le
    public void onAttachedToWindow() {
    }

    @Override // X.InterfaceC2143508Le
    public void onDetachedFromWindow() {
        InterfaceC2200551Axe interfaceC2200551Axe = this.mActivityMonitor;
        if (interfaceC2200551Axe != null) {
            interfaceC2200551Axe.LIZJ(this);
        }
    }

    @Override // X.InterfaceC2349751Gri
    public void onCurrentPlaylistChanged() {
        EventEmitter eventEmitter;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(new LynxDetailEvent(getSign(), "listchange"));
        }
    }

    public LynxAudio(LynxContext lynxContext) {
        super(lynxContext);
        this.mLastCacheTime = 0L;
    }

    public final void setActivityMonitor(InterfaceC2200551Axe activityMonitor) {
        Intrinsics.checkNotNullParameter(activityMonitor, "activityMonitor");
        InterfaceC2200551Axe interfaceC2200551Axe = this.mActivityMonitor;
        if (interfaceC2200551Axe != null) {
            interfaceC2200551Axe.LIZJ(this);
        }
        this.mActivityMonitor = activityMonitor;
        activityMonitor.LIZIZ(this);
    }

    public final void setPlayerConfig(IPlayerConfig config) {
        InterfaceC2349661GrZ player;
        Intrinsics.checkNotNullParameter(config, "config");
        this.mPlayerConfig = config;
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.LJIIIZ(config);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AbstractC2143408Ld createView(Context context) {
        if (context == null) {
            return null;
        }
        C2143208Lb c2143208LbLIZ = C2349691Grc.LIZIZ.LIZ(context);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "lynxContext");
        DefaultLynxAudioPlayer defaultLynxAudioPlayer = new DefaultLynxAudioPlayer(applicationContext, lynxContext, getSign());
        defaultLynxAudioPlayer.LIZIZ = this;
        IPlayerConfig iPlayerConfig = this.mPlayerConfig;
        if (iPlayerConfig != null) {
            defaultLynxAudioPlayer.LJIIIZ(iPlayerConfig);
        }
        c2143208LbLIZ.setPlayer(defaultLynxAudioPlayer);
        c2143208LbLIZ.setLifecycle(this);
        return c2143208LbLIZ;
    }

    @LynxUIMethod
    public final void currentSrcID(Callback callback) {
        String strLJFF;
        InterfaceC2349661GrZ player;
        C2349701Grd.LIZ.LIZJ(TAG, "Getter method: -> currentSrcID");
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
                strLJFF = player.LJFF();
            } else {
                strLJFF = null;
            }
            javaOnlyMap.put("currentSrcID", strLJFF);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void currentTime(Callback callback) {
        Integer numValueOf;
        InterfaceC2349661GrZ player;
        C2349701Grd.LIZ.LIZJ(TAG, "Getter method: -> currentTime");
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
                numValueOf = Integer.valueOf(player.getCurrentPlaybackTime());
            } else {
                numValueOf = null;
            }
            javaOnlyMap.put("currentTime", numValueOf);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void duration(Callback callback) {
        Integer numValueOf;
        InterfaceC2349661GrZ player;
        C2349701Grd.LIZ.LIZJ(TAG, "Getter method: -> duration");
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
                numValueOf = Integer.valueOf(player.getDuration());
            } else {
                numValueOf = null;
            }
            javaOnlyMap.put("duration", numValueOf);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxProp(name = "autoplay")
    public final void isAutoPlay(boolean z) {
        InterfaceC2349661GrZ player;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAutoPlay -> ");
        sb.append(z);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.LIZLLL(z);
        }
    }

    @Override // X.InterfaceC2349751Gri
    public void onCurrentSrcChanged(String currentSrcID) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(currentSrcID, "currentSrcID");
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCurrentSrcChanged -> ");
        sb.append(currentSrcID);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "srcchange");
            lynxDetailEvent.addDetail("currentSrcID", currentSrcID);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // X.InterfaceC2349751Gri
    public void onSeekCompleted(int i) {
        EventEmitter eventEmitter;
        String strLJFF;
        InterfaceC2349661GrZ player;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "seek");
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld == null || (player = abstractC2143408Ld.getPlayer()) == null || (strLJFF = player.LJFF()) == null) {
                strLJFF = "";
            }
            lynxDetailEvent.addDetail("currentSrcID", strLJFF);
            lynxDetailEvent.addDetail("currentTime", Integer.valueOf(i));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxUIMethod
    public final void pause(Callback callback) {
        InterfaceC2349661GrZ player;
        C2349701Grd.LIZ.LIZJ(TAG, "Control method: --> pause()");
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.pause();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public final void play(Callback callback) {
        InterfaceC2349661GrZ player;
        C2349701Grd.LIZ.LIZJ(TAG, "Control method: --> play()");
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.play();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public final void playBitrate(Callback callback) {
        Long lValueOf;
        InterfaceC2349661GrZ player;
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
                lValueOf = Long.valueOf(player.LIZJ());
            } else {
                lValueOf = null;
            }
            javaOnlyMap.put("playBitrate", lValueOf);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxProp(name = "list")
    public final void setList(String str) {
        InterfaceC2349661GrZ player;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append("- list -> ");
            sb.append(str);
            System.out.println((Object) StringBuilderCache.release(sb));
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
                player.LJIIL(str);
            }
        }
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) {
        AbstractC2143408Ld abstractC2143408Ld;
        InterfaceC2349661GrZ player;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSrc -> ");
        sb.append(str);
        c2349701Grd.LIZJ(str2, StringBuilderCache.release(sb));
        if (str != null && str.length() > 0 && (abstractC2143408Ld = (AbstractC2143408Ld) this.mView) != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.setSrc(str);
        }
    }

    @LynxProp(name = "focusable")
    public final void setSupportFocusable(boolean z) {
        InterfaceC2349661GrZ player;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSupportFocusable -> ");
        sb.append(z);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.LJIIJ(z);
        }
    }

    @LynxProp(name = "nativecontrol")
    public final void setSupportNativeControl(boolean z) {
        InterfaceC2349661GrZ player;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSupportNativeControl -> ");
        sb.append(z);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.LJII(z);
        }
    }

    public final void setVirtualAid(String virtualAid) {
        InterfaceC2349661GrZ player;
        Intrinsics.checkNotNullParameter(virtualAid, "virtualAid");
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("virtualAid -> ");
        sb.append(virtualAid);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.LJI(virtualAid);
        }
    }

    @LynxUIMethod
    public final void status(Callback callback) {
        String desc;
        InterfaceC2349661GrZ player;
        LynxPlaybackState lynxPlaybackStateLIZ;
        C2349701Grd.LIZ.LIZJ(TAG, "Getter method: -> status");
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null && (lynxPlaybackStateLIZ = player.LIZ()) != null) {
                desc = lynxPlaybackStateLIZ.getDesc();
            } else {
                desc = null;
            }
            javaOnlyMap.put("status", desc);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void stop(Callback callback) {
        InterfaceC2349661GrZ player;
        C2349701Grd.LIZ.LIZJ(TAG, "Control method: --> stop()");
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.stop();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public final void cacheTime(Callback callback) {
        Long lValueOf;
        InterfaceC2349661GrZ player;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TAG);
        sb.append(" Getter method: cacheTime");
        System.out.println((Object) StringBuilderCache.release(sb));
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
                lValueOf = Long.valueOf(player.getCacheTime());
            } else {
                lValueOf = null;
            }
            javaOnlyMap.put("cacheTime", lValueOf);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @Override // X.InterfaceC2349751Gri
    public void onLoadStateChanged(LoadingState loadingState) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TAG);
        sb.append("- onLoadStateChanged, state:");
        sb.append(loadingState);
        System.out.println((Object) StringBuilderCache.release(sb));
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "loadstatechanged");
            lynxDetailEvent.addDetail("loadState", loadingState.name());
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxProp(name = "loop")
    public final void setLoop(String mode) {
        InterfaceC2349661GrZ player;
        Intrinsics.checkNotNullParameter(mode, "mode");
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoop -> ");
        sb.append(mode);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            LoopMode loopMode = LoopMode.SINGLE;
            if (!Intrinsics.areEqual(mode, loopMode.getDesc())) {
                loopMode = LoopMode.LIST;
                if (!Intrinsics.areEqual(mode, loopMode.getDesc())) {
                    loopMode = LoopMode.ORDER;
                }
            }
            player.LJIIIIZZ(loopMode);
        }
    }

    @LynxProp(name = "nativeplugins")
    public final void setNativePlugins(String plugins) {
        InterfaceC2349661GrZ player;
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNativePlugins -> ");
        sb.append(plugins);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("- nativeplugins -> ");
        sb2.append(plugins);
        System.out.println((Object) StringBuilderCache.release(sb2));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.LJ(plugins);
        }
    }

    @LynxProp(name = "playerType")
    public final void setPlayerType(String mode) {
        InterfaceC2349661GrZ player;
        Intrinsics.checkNotNullParameter(mode, "mode");
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayerType -> ");
        sb.append(mode);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            PlayerType playerType = PlayerType.DEFAULT;
            if (!Intrinsics.areEqual(mode, playerType.getDesc()) && (Intrinsics.areEqual(mode, PlayerType.SHORT.getDesc()) || Intrinsics.areEqual(mode, PlayerType.LIGHT.getDesc()))) {
                playerType = PlayerType.LIGHT;
            }
            player.LJIILIIL(playerType);
        }
    }

    @Override // X.InterfaceC2349751Gri
    public void onPlaybackStateChanged(LynxPlaybackState playbackState) {
        String str;
        EventEmitter eventEmitter;
        String strLJFF;
        InterfaceC2349661GrZ player;
        String strLJFF2;
        InterfaceC2349661GrZ player2;
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaybackStateChanged -> ");
        sb.append(playbackState.name());
        c2349701Grd.LIZJ(str2, StringBuilderCache.release(sb));
        switch (C2201721AzX.LIZ[playbackState.ordinal()]) {
            case 1:
            case 2:
                str = "play";
                break;
            case 3:
                str = "pause";
                break;
            case 4:
                str = "error";
                break;
            case 5:
                str = "stop";
                break;
            case 6:
                str = "ended";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            String str3 = "";
            if (abstractC2143408Ld == null || (player2 = abstractC2143408Ld.getPlayer()) == null || (strLJFF = player2.LJFF()) == null) {
                strLJFF = "";
            }
            lynxDetailEvent.addDetail("currentSrcID", strLJFF);
            lynxDetailEvent.addDetail("status", playbackState.getDesc());
            eventEmitter.sendCustomEvent(lynxDetailEvent);
            LynxDetailEvent lynxDetailEvent2 = new LynxDetailEvent(getSign(), "statuschange");
            AbstractC2143408Ld abstractC2143408Ld2 = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld2 != null && (player = abstractC2143408Ld2.getPlayer()) != null && (strLJFF2 = player.LJFF()) != null) {
                str3 = strLJFF2;
            }
            lynxDetailEvent2.addDetail("currentSrcID", str3);
            lynxDetailEvent2.addDetail("status", playbackState.getDesc());
            eventEmitter.sendCustomEvent(lynxDetailEvent2);
        }
    }

    @Override // X.InterfaceC2349751Gri
    public void onPlaybackTimeChanged(int i) {
        EventEmitter eventEmitter;
        String strLJFF;
        Long lValueOf;
        InterfaceC2349661GrZ player;
        String strLJFF2;
        InterfaceC2349661GrZ player2;
        InterfaceC2349661GrZ player3;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "timeupdate");
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            String str = "";
            if (abstractC2143408Ld == null || (player3 = abstractC2143408Ld.getPlayer()) == null || (strLJFF = player3.LJFF()) == null) {
                strLJFF = "";
            }
            lynxDetailEvent.addDetail("currentSrcID", strLJFF);
            lynxDetailEvent.addDetail("currentTime", Integer.valueOf(i));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
            AbstractC2143408Ld abstractC2143408Ld2 = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld2 != null && (player2 = abstractC2143408Ld2.getPlayer()) != null) {
                lValueOf = Long.valueOf(player2.getCacheTime());
            } else {
                lValueOf = null;
            }
            if (!Intrinsics.areEqual(lValueOf, this.mLastCacheTime)) {
                this.mLastCacheTime = lValueOf;
                LynxDetailEvent lynxDetailEvent2 = new LynxDetailEvent(getSign(), "cachetimeupdate");
                AbstractC2143408Ld abstractC2143408Ld3 = (AbstractC2143408Ld) this.mView;
                if (abstractC2143408Ld3 != null && (player = abstractC2143408Ld3.getPlayer()) != null && (strLJFF2 = player.LJFF()) != null) {
                    str = strLJFF2;
                }
                lynxDetailEvent2.addDetail("currentSrcID", str);
                lynxDetailEvent2.addDetail("cacheTime", lValueOf);
                eventEmitter.sendCustomEvent(lynxDetailEvent2);
            }
        }
    }

    public final void setDebug(boolean z, boolean z2) {
        C2349691Grc.LIZ = z;
        TTVideoEngineLog.turnOn(1, z2 ? 1 : 0);
        AVMDLLog.turnOn(1, z2 ? 1 : 0);
    }

    @Override // X.InterfaceC2349751Gri
    public void onError(int i, String str) {
        EventEmitter eventEmitter;
        String strLJFF;
        InterfaceC2349661GrZ player;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError -> ");
        sb.append(i);
        sb.append(", ");
        sb.append(str);
        c2349701Grd.LIZIZ(str2, StringBuilderCache.release(sb));
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "error");
            AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
            if (abstractC2143408Ld == null || (player = abstractC2143408Ld.getPlayer()) == null || (strLJFF = player.LJFF()) == null) {
                strLJFF = "";
            }
            lynxDetailEvent.addDetail("currentSrcID", strLJFF);
            lynxDetailEvent.addDetail("code", Integer.valueOf(i));
            if (str == null) {
                str = "";
            }
            lynxDetailEvent.addDetail("msg", str);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        InterfaceC2349661GrZ player;
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("currentTime", 0);
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Control method: --> seek(), param is: ");
        sb.append(i);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        AbstractC2143408Ld abstractC2143408Ld = (AbstractC2143408Ld) this.mView;
        if (abstractC2143408Ld != null && (player = abstractC2143408Ld.getPlayer()) != null) {
            player.LJIIJJI(i);
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }
}
