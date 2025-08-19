package com.bytedance.ies.xelement.live;

import X.C943820aYj;
import X.C943830aYk;
import X.InterfaceC2386241IMp;
import X.InterfaceC907450Zc4;
import X.ViewTreeObserverOnGlobalLayoutListenerC943860aYn;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.xlive.XLivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.live.ILynxLiveLightPlayer;
import com.bytedance.ies.xelement.live.LynxLiveLight;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class LynxLiveLight extends LynxUI<View> {
    public static final /* synthetic */ int i = 0;
    public ILynxLiveLight a;
    public boolean b;
    public boolean c;
    public final ViewGroup d;
    public boolean e;
    public ILynxLiveLightPlayer f;
    public boolean g;
    public ViewTreeObserverOnGlobalLayoutListenerC943860aYn h;

    public final ILynxLiveLight getMILynxLiveLight() {
        return this.a;
    }

    public ILynxLiveLightPlayer player() {
        return this.f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        LIZIZ(null);
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.destroy();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onAttach() {
        super.onAttach();
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.onAttach();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        LIZIZ(null);
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.onDetach();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onNodeRemoved() {
        super.onNodeRemoved();
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.pause();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onPropsUpdated() {
        super.onPropsUpdated();
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.LJII();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onNodeReady() {
        super.onNodeReady();
        if (!this.g && this.e) {
            this.e = false;
            sendCustomEvents("error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("msg", "unable to create live player")));
        }
    }

    @LynxProp(name = "in-list")
    public final void setInList(boolean z) {
        this.c = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public View createView(Context context) {
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @LynxProp(name = "biz-domain")
    public final void setBizDomain(String str) {
        C943830aYk c943830aYkConfig;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            if (str == null) {
                str = "x-live-ng";
            }
            c943830aYkConfig.LIZ(str);
        }
    }

    @LynxProp(name = "log-extra")
    public final void setLogExtra(ReadableMap value) {
        C943830aYk c943830aYkConfig;
        Intrinsics.checkNotNullParameter(value, "value");
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            c943830aYkConfig.LIZ = value.asHashMap();
        }
    }

    public final void setMILynxLiveLight(ILynxLiveLight iLynxLiveLight) {
        this.a = iLynxLiveLight;
        if (!this.g) {
            ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
            if (iLynxLiveLightPlayer != null) {
                ((C943820aYj) iLynxLiveLightPlayer).LJFF = iLynxLiveLight;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.live.impl.LynxLiveLightPlayerDefaultImpl");
        }
    }

    @LynxProp(name = Scene.SCENE_SERVICE)
    public final void setPage(String str) {
        C943830aYk c943830aYkConfig;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            if (str == null) {
                str = "x-live-ng";
            }
            c943830aYkConfig.LJI(str);
        }
    }

    @LynxProp(name = "qualities")
    public final void setQualities(String str) {
        C943830aYk c943830aYkConfig;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            if (str == null) {
                str = "";
            }
            c943830aYkConfig.LIZLLL(str);
        }
    }

    @LynxProp(name = "room-id")
    public final void setRoomId(String str) {
        C943830aYk c943830aYkConfig;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            if (str == null) {
                str = "233";
            }
            c943830aYkConfig.LJ(str);
        }
    }

    @LynxProp(name = "android-share")
    public final void setShareToOther(Boolean bool) {
        C943830aYk c943830aYkConfig;
        boolean zBooleanValue;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c943830aYkConfig.LJIIIIZZ(zBooleanValue);
        }
    }

    @LynxProp(name = "stream-data")
    public final void setStreamData(String str) {
        C943830aYk c943830aYkConfig;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            if (str == null) {
                str = "";
            }
            c943830aYkConfig.LJIIIZ(str);
        }
    }

    @LynxProp(name = "mute")
    public void setVolume(Boolean bool) {
        C943830aYk c943830aYkConfig;
        boolean zBooleanValue;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            c943830aYkConfig.LIZJ(zBooleanValue);
        }
    }

    public final boolean LIZ(Callback callback) {
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            Intrinsics.checkNotNull(iLynxLiveLightPlayer);
            if (iLynxLiveLightPlayer.LJIIIIZZ()) {
                if (callback != null) {
                    callback.invoke(4, "The live player is shared to the live room, do not execute it");
                }
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ(Callback callback) {
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.stop();
            if (callback != null) {
                callback.invoke(0);
                if (Unit.INSTANCE != null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (callback != null) {
            callback.invoke(3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @com.lynx.tasm.behavior.LynxProp(name = "objectfit")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setObjectfit(java.lang.String r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1a
            int r1 = r3.hashCode()
            r0 = 3143043(0x2ff583, float:4.404341E-39)
            if (r1 == r0) goto L33
            r0 = 94852023(0x5a753b7, float:1.5735357E-35)
            if (r1 == r0) goto L29
            r0 = 951526612(0x38b724d4, float:8.73298E-5)
            if (r1 != r0) goto L1a
            java.lang.String r0 = "contain"
            r3.equals(r0)
        L1a:
            r1 = 0
        L1b:
            com.bytedance.ies.xelement.live.ILynxLiveLightPlayer r0 = r2.f
            if (r0 == 0) goto L28
            X.0aYk r0 = r0.config()
            if (r0 == 0) goto L28
            r0.LJFF(r1)
        L28:
            return
        L29:
            java.lang.String r0 = "cover"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1a
            r1 = 2
            goto L1b
        L33:
            java.lang.String r0 = "fill"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1a
            r1 = 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.live.LynxLiveLight.setObjectfit(java.lang.String):void");
    }

    public LynxLiveLight(LynxContext lynxContext) {
        XLivePlayerView xLivePlayerViewLIZ;
        super(lynxContext);
        this.d = (ViewGroup) getView();
        this.f = new C943820aYj();
        if (lynxContext != null) {
            try {
                InterfaceC907450Zc4 interfaceC907450Zc4Xlive = LivePlayer.playerService().xlive();
                Context context = lynxContext.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "it.context");
                xLivePlayerViewLIZ = interfaceC907450Zc4Xlive.LIZ(context);
            } catch (NoClassDefFoundError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.l.lyn93", "<i", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                LLog.e("x-live-ng", "unable to create live player");
                this.e = true;
            }
        } else {
            xLivePlayerViewLIZ = null;
        }
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            C943820aYj c943820aYj = (C943820aYj) iLynxLiveLightPlayer;
            c943820aYj.LJ = lynxContext;
            c943820aYj.LJFF = this.a;
            c943820aYj.LIZLLL = xLivePlayerViewLIZ;
            C943830aYk c943830aYk = c943820aYj.LIZ;
            c943830aYk.LIZIZ = xLivePlayerViewLIZ != null ? xLivePlayerViewLIZ.LIZIZ : null;
            c943830aYk.LIZJ = xLivePlayerViewLIZ;
            c943830aYk.LIZJ(true);
            c943820aYj.LIZ.LJFF(0);
            c943820aYj.LIZ.LJ("233");
            c943820aYj.LIZ.LJI("x-live-ng");
            c943820aYj.LIZ.LIZ("x-live-ng");
            c943820aYj.LIZIZ = this;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.live.impl.LynxLiveLightPlayerDefaultImpl");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0aYn] */
    public final void LIZJ(final ILynxLiveLightPlayer it) {
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLIZ = it.LIZ();
        if (viewLIZ != null && !Intrinsics.areEqual(viewLIZ.getParent(), this.d) && (viewGroup = this.d) != null) {
            viewGroup.addView(viewLIZ, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.c && this.h == null) {
            this.h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0aYn
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    LynxLiveLight this$0 = this.a;
                    ILynxLiveLightPlayer it2 = it;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(it2, "$it");
                    View viewLIZ2 = it2.LIZ();
                    this$0.getClass();
                    Rect rect = new Rect();
                    if (viewLIZ2 == null || !viewLIZ2.getGlobalVisibleRect(rect) || viewLIZ2.getVisibility() != 0 || viewLIZ2.getAlpha() == 0.0f || !viewLIZ2.isShown() || !viewLIZ2.isAttachedToWindow()) {
                        this$0.LIZIZ(null);
                    }
                }
            };
            View viewLIZ2 = it.LIZ();
            if (viewLIZ2 != null && (viewTreeObserver = viewLIZ2.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.h);
            }
        }
    }

    @LynxProp(name = "custom-player")
    public final void setCustomPlayer(Boolean bool) {
        ILynxLiveLight iLynxLiveLight;
        ILynxLiveLightPlayer iLynxLiveLightPlayerCustomPlayer;
        C943830aYk c943830aYkConfig;
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (iLynxLiveLight = this.a) != null && (iLynxLiveLightPlayerCustomPlayer = iLynxLiveLight.customPlayer()) != null) {
            this.g = true;
            ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
            if (iLynxLiveLightPlayer != null && (c943830aYkConfig = iLynxLiveLightPlayer.config()) != null) {
                iLynxLiveLightPlayerCustomPlayer.config().LJ(c943830aYkConfig.LIZLLL);
                iLynxLiveLightPlayerCustomPlayer.config().LIZ(c943830aYkConfig.LJ);
                iLynxLiveLightPlayerCustomPlayer.config().LJI(c943830aYkConfig.LJFF);
                iLynxLiveLightPlayerCustomPlayer.config().LJIIIIZZ(c943830aYkConfig.LJI);
                iLynxLiveLightPlayerCustomPlayer.config().LJII(c943830aYkConfig.LJII);
                iLynxLiveLightPlayerCustomPlayer.config().LJIIIZ(c943830aYkConfig.LJIIIIZZ);
                iLynxLiveLightPlayerCustomPlayer.config().LJFF(c943830aYkConfig.LJIIIZ);
                iLynxLiveLightPlayerCustomPlayer.config().LIZJ(c943830aYkConfig.LJIIJ);
                iLynxLiveLightPlayerCustomPlayer.config().LIZLLL(c943830aYkConfig.LJIIJJI);
                iLynxLiveLightPlayerCustomPlayer.config().LIZ = c943830aYkConfig.LIZ;
            }
            this.f = iLynxLiveLightPlayerCustomPlayer;
            iLynxLiveLightPlayerCustomPlayer.LJIIJ(this);
        }
    }

    @LynxUIMethod
    public void stop(ReadableMap readableMap, Callback callback) {
        if (LIZ(callback)) {
            return;
        }
        LIZIZ(callback);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onListCellAppear(String str, LynxBaseUI list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.onListCellAppear(str, list);
        this.b = false;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            if (str == null) {
                str = "";
            }
            iLynxLiveLightPlayer.LJ(str);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onListCellPrepareForReuse(String str, LynxBaseUI list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.onListCellPrepareForReuse(str, list);
        this.b = false;
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            if (str == null) {
                str = "";
            }
            iLynxLiveLightPlayer.LJFF(str);
        }
    }

    @LynxUIMethod
    public void requireOwnership(ReadableMap readableMap, Callback callback) {
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.LJIIJJI();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public void pause(ReadableMap readableMap, Callback callback) {
        if (LIZ(callback)) {
            return;
        }
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            iLynxLiveLightPlayer.pause();
            if (callback != null) {
                callback.invoke(0);
                if (Unit.INSTANCE != null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (callback != null) {
            callback.invoke(3);
        }
    }

    public final void sendCustomEvents(String type, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> linkedHashMap;
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(type, "type");
        int sign = getSign();
        if (map == null) {
            linkedHashMap = new LinkedHashMap<>();
        } else {
            linkedHashMap = map;
        }
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(sign, type, linkedHashMap);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            if (map == null) {
                map = new HashMap<>();
            }
            iLynxLiveLightPlayer.LIZJ(type, map);
        }
    }

    @LynxUIMethod
    public void enterLiveRoom(ReadableMap readableMap, Callback callback) {
        HashMap<String, Object> map;
        if (LIZ(callback)) {
            return;
        }
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            if (readableMap == null || (map = readableMap.asHashMap()) == null) {
                map = new HashMap<>();
            }
            ILynxLiveLightPlayer iLynxLiveLightPlayer2 = this.f;
            if (iLynxLiveLightPlayer2 != null) {
                iLynxLiveLightPlayer2.LIZ();
            }
            if (iLynxLiveLightPlayer.LJIIIZ(map)) {
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
        }
        if (callback == null) {
            return;
        }
        callback.invoke(1, "please implement ILynxLiveLight.xLiveEnterRoom in your App");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0aYm] */
    @LynxUIMethod
    public void play(ReadableMap readableMap, Callback callback) {
        ILynxLiveLightPlayer iLynxLiveLightPlayer;
        C943830aYk c943830aYkConfig;
        ILynxLiveLightPlayer iLynxLiveLightPlayer2;
        if (!this.b) {
            if (this.d != null && (iLynxLiveLightPlayer2 = this.f) != null) {
                if (iLynxLiveLightPlayer2.LIZ() == null) {
                    iLynxLiveLightPlayer2.LJI();
                }
                LIZJ(iLynxLiveLightPlayer2);
            }
            if (!LIZ(callback) && (iLynxLiveLightPlayer = this.f) != null && iLynxLiveLightPlayer.LIZ() != null) {
                ILynxLiveLightPlayer iLynxLiveLightPlayer3 = this.f;
                if (iLynxLiveLightPlayer3 != null && (c943830aYkConfig = iLynxLiveLightPlayer3.config()) != 0) {
                    c943830aYkConfig.LIZIZ(new InterfaceC2386241IMp() { // from class: X.0aYm
                        @Override // X.InterfaceC2386241IMp
                        public final void onRelease() {
                        }

                        @Override // X.InterfaceC2386241IMp
                        public final void onFirstFrame() {
                            this.LIZ.sendCustomEvents("firstframe", null);
                        }

                        @Override // X.InterfaceC2386241IMp
                        public final void onPlay() {
                            this.LIZ.sendCustomEvents("play", null);
                        }

                        @Override // X.InterfaceC2386241IMp
                        public final void onPrepared() {
                            this.LIZ.sendCustomEvents("prepared", null);
                        }

                        @Override // X.InterfaceC2386241IMp
                        public final void onStop() {
                            this.LIZ.sendCustomEvents("stop", null);
                        }

                        @Override // X.InterfaceC2386241IMp
                        public final void LIZ(String error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            this.LIZ.sendCustomEvents("error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", error)));
                        }

                        @Override // X.InterfaceC2386241IMp
                        public final void onSeiUpdate(String sei) {
                            Intrinsics.checkNotNullParameter(sei, "sei");
                            this.LIZ.sendCustomEvents("sei", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sei", sei)));
                        }
                    });
                }
                ILynxLiveLightPlayer iLynxLiveLightPlayer4 = this.f;
                if (iLynxLiveLightPlayer4 != null) {
                    iLynxLiveLightPlayer4.play();
                    if (callback != null) {
                        callback.invoke(0);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (callback != null) {
                    callback.invoke(3);
                    return;
                }
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(3, (AnonymousClass2) new Function0<Pair<? extends String, ? extends String>>() { // from class: com.bytedance.ies.xelement.live.LynxLiveLight.play.2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Pair<? extends String, ? extends String> invoke() {
                    return TuplesKt.to("msg", "hidden in list");
                }
            });
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onListCellDisAppear(String str, LynxBaseUI list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.onListCellDisAppear(str, list, z);
        if (this.c) {
            this.b = true;
            LIZIZ(null);
        }
        ILynxLiveLightPlayer iLynxLiveLightPlayer = this.f;
        if (iLynxLiveLightPlayer != null) {
            if (str == null) {
                str = "";
            }
            iLynxLiveLightPlayer.LIZIZ(str);
        }
    }
}
