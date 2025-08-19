package com.ss.android.ugc.aweme.lynx;

import X.C09DR;
import X.C1683070tn4;
import X.C1687490tuC;
import X.C1687510tuE;
import X.C1687530tuG;
import X.C1689470txO;
import X.InterfaceC1685090tqK;
import android.content.Context;
import android.os.Handler;
import android.util.LruCache;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.LvVideoAwemeLoader;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class LynxLongVideoPlayer extends LynxUI<C1687490tuC> {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(957));

    @LynxUIMethod
    public final void pause() {
        ((C1687490tuC) this.mView).LJI();
    }

    @LynxUIMethod
    public final void play() {
        ((C1687490tuC) this.mView).LJII();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() throws JSONException {
        super.destroy();
        stop();
        C1687490tuC c1687490tuC = (C1687490tuC) this.mView;
        ISimPlayer iSimPlayer = c1687490tuC.f;
        if (iSimPlayer != null) {
            iSimPlayer.release();
        }
        c1687490tuC.f = null;
        c1687490tuC.c.unbind(DVideoContainerModule.class);
        InterfaceC1685090tqK interfaceC1685090tqKLIZIZ = c1687490tuC.LIZIZ(Boolean.FALSE);
        if (interfaceC1685090tqKLIZIZ != null) {
            interfaceC1685090tqKLIZIZ.release();
        }
    }

    @LynxUIMethod
    public final void stop() {
        C1687530tuG c1687530tuG;
        C1687490tuC c1687490tuC = (C1687490tuC) this.mView;
        C1687510tuE c1687510tuE = c1687490tuC.a;
        if (c1687510tuE != null && (c1687530tuG = c1687510tuE.LJI) != null) {
            QmiHandler.removeMessages2((Handler) c1687530tuG.b.getValue(), 16);
            LongVideoPlayerCore longVideoPlayerCore = c1687530tuG.a;
            if (longVideoPlayerCore != null) {
                longVideoPlayerCore.LIZJ();
            }
        }
        InterfaceC1685090tqK interfaceC1685090tqKLIZIZ = c1687490tuC.LIZIZ(Boolean.TRUE);
        if (interfaceC1685090tqKLIZIZ != null) {
            interfaceC1685090tqKLIZIZ.onHide();
        }
    }

    public LynxLongVideoPlayer(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(name = "isautoplay")
    public final void setIsAutoPlay(boolean z) {
        ((C1687490tuC) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((C1687490tuC) this.mView).setMuted(z);
    }

    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        ((C1687490tuC) this.mView).setRepeat(z);
    }

    @LynxProp(name = "startposition")
    public final void setStartPosition(int i) {
        ((C1687490tuC) this.mView).setStartPosition(i);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((C1687490tuC) this.mView).setObjectFit(objectFit);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        C1687490tuC c1687490tuC = new C1687490tuC(context);
        c1687490tuC.setEventChangeListener(new ALambdaS951S0100000_14(this, 62));
        return c1687490tuC;
    }

    @LynxUIMethod
    public final void mute(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((C1687490tuC) this.mView).setMuted(params.getBoolean("mute", true));
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            C1687490tuC c1687490tuC = (C1687490tuC) this.mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            c1687490tuC.setLogExtra(hashMap);
        }
    }

    @LynxProp(name = "awememodel")
    public final void bindData(ReadableMap readableMap) {
        boolean z;
        if (readableMap == null) {
            return;
        }
        String aid = readableMap.getString("aweme_id", "");
        if (StringUtilsKt.isNonNullOrEmpty(aid)) {
            LruCache<String, Aweme> lruCache = LvVideoAwemeLoader.LIZ;
            Intrinsics.checkNotNull(aid);
            Intrinsics.checkNotNullParameter(aid, "aid");
            Aweme aweme = LvVideoAwemeLoader.LIZ.get(aid);
            if (aweme != null) {
                ((C1687490tuC) this.mView).bind(aweme);
                return;
            }
        }
        try {
            String json = GsonHolder.LIZIZ().getGson().toJson(readableMap);
            if (json == null || json.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            Unit unit = null;
            if (!z) {
                Aweme aweme2 = (Aweme) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), json, new TypeToken<Aweme>() { // from class: X.0tuN
                }.getType());
                if (aweme2 != null) {
                    ((C1687490tuC) this.mView).bind(aweme2);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ly.lyn120", "bid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        C1689470txO videoInfo;
        C09DR mPlayer;
        DPlayerState playerState;
        Intrinsics.checkNotNullParameter(params, "params");
        C1687490tuC c1687490tuC = (C1687490tuC) this.mView;
        int i = params.getInt("position", 0);
        boolean z = params.getBoolean("shouldPlay", true);
        c1687490tuC.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek1: seekTime-");
        sb.append(i);
        sb.append(" play-");
        sb.append(z);
        sb.append(" extraParams-");
        DPlayerState playerState2 = null;
        sb.append((Object) null);
        sb.append(" playerState-");
        C09DR mPlayer2 = c1687490tuC.getMPlayer();
        if (mPlayer2 != null) {
            playerState2 = mPlayer2.getPlayerState();
        }
        sb.append(playerState2);
        StringBuilderCache.release(sb);
        C09DR mPlayer3 = c1687490tuC.getMPlayer();
        if (mPlayer3 != null && (videoInfo = mPlayer3.getVideoInfo()) != null) {
            float duration = (i / videoInfo.getDuration()) * 100;
            C09DR mPlayer4 = c1687490tuC.getMPlayer();
            if (mPlayer4 != null) {
                mPlayer4.seek(duration);
            }
            if (z && (mPlayer = c1687490tuC.getMPlayer()) != null && (playerState = mPlayer.getPlayerState()) != null) {
                int i2 = C1683070tn4.LIZ[playerState.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        C1687510tuE c1687510tuE = c1687490tuC.a;
                        if (c1687510tuE != null) {
                            c1687510tuE.LIZJ = i;
                        }
                        c1687490tuC.LJII();
                        return;
                    }
                    return;
                }
                C09DR mPlayer5 = c1687490tuC.getMPlayer();
                if (mPlayer5 == null) {
                    return;
                }
                mPlayer5.resume();
            }
        }
    }
}
