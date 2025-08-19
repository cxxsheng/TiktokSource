package com.ss.android.ugc.aweme.player.sdk.psmv3.control;

import X.C13Z0;
import X.C20108013fH;
import X.C20108113fI;
import X.C20108213fJ;
import X.C20108713fO;
import X.C20109213fT;
import X.C20110613fh;
import X.InterfaceC20110513fg;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS184S0101000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ColdBootAsyncControl implements InterfaceC20110513fg {
    public final PlayerConfig.Type LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Object LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public int LJIIIIZZ;
    public IPlayInfoCallback LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC20110013fb
    public final int LJ(String str) {
        return 0;
    }

    @Override // X.InterfaceC20110013fb
    public final void clean() {
    }

    public final AcceleratePlayHandler LJI() {
        return (AcceleratePlayHandler) this.LJII.getValue();
    }

    @Override // X.InterfaceC20108313fK
    public final void release() {
        if (LJFF(this.LJ)) {
            AcceleratePlayHandler acceleratePlayHandlerLJI = LJI();
            if (!acceleratePlayHandlerLJI.A) {
                acceleratePlayHandlerLJI.y = null;
                acceleratePlayHandlerLJI.sendEmptyMessage(acceleratePlayHandlerLJI.v);
            }
            this.LJI.getValue().getClass();
        }
    }

    @Override // X.InterfaceC20110513fg
    public final void LIZ(IPlayInfoCallback playerCreateCallback) {
        Intrinsics.checkNotNullParameter(playerCreateCallback, "playerCreateCallback");
        if (this.LJIIIIZZ == this.LJ) {
            return;
        }
        this.LJIIIZ = playerCreateCallback;
    }

    public ColdBootAsyncControl(PlayerConfig.Type playerType) {
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        this.LIZ = playerType;
        this.LIZIZ = 1;
        this.LIZJ = 2;
        this.LIZLLL = 3;
        this.LJ = 4;
        this.LJFF = new Object();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 228));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 227));
        this.LJIIIIZZ = 0;
        this.LJIIJ = true;
    }

    public final boolean LJFF(int i) {
        int i2 = this.LJIIIIZZ;
        if (i2 >= i) {
            C20108113fI.LIZ("ColdBootAsyncControl", new ALambdaS184S0101000_40(this, i, 6));
            return false;
        }
        if (i == this.LIZLLL && i2 == 0) {
            return false;
        }
        if (i == this.LJ && i2 == 0) {
            return false;
        }
        this.LJIIIIZZ = i;
        return true;
    }

    public static final class AcceleratePlayHandler extends TransmitHandler {
        public volatile boolean A;
        public final C20109213fT r;
        public final Object s;

        /* renamed from: t, reason: collision with root package name */
        public final int f11611t;
        public final int u;
        public final int v;
        public final int w;
        public final int x;
        public IPrePrepareEventTimeListener y;
        public volatile boolean z;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LJI(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public final void LJIIIIZZ(PrepareData prepareData) {
            if (prepareData != null && C20108013fH.LIZJ(this.r) && !this.r.LJJIFFI && !TextUtils.equals(prepareData.LJI, this.r.LIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doPreRender | ");
                sb.append(this.r);
                sb.append('}');
                C20108113fI.LIZIZ("ColdBootAsyncControl", StringBuilderCache.release(sb));
                IPrePrepareEventTimeListener iPrePrepareEventTimeListener = this.y;
                if (iPrePrepareEventTimeListener != null) {
                    iPrePrepareEventTimeListener.LIZJ();
                }
                prepareData.LJIJ = true;
                this.r.LJIL(prepareData.LJIJI);
                this.r.LJIIL(prepareData);
                this.r.LJJIFFI = true;
            }
        }

        public final void LJI(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            PrepareData prepareData = null;
            IPrePrepareEventTimeListener iPrePrepareEventTimeListener = null;
            if (i == this.f11611t) {
                if (this.A) {
                    C20108113fI.LIZ("ColdBootAsyncControl", AFLambdaS338S0000000_40.get$arr$(762));
                    return;
                }
                synchronized (this.s) {
                    if (this.z) {
                        return;
                    }
                    Object obj = msg.obj;
                    if (obj instanceof IPrePrepareEventTimeListener) {
                        iPrePrepareEventTimeListener = (IPrePrepareEventTimeListener) obj;
                    }
                    LJII(iPrePrepareEventTimeListener, this.w);
                    return;
                }
            }
            if (i == this.u) {
                if (this.A) {
                    C20108113fI.LIZ("ColdBootAsyncControl", AFLambdaS338S0000000_40.get$arr$(763));
                    return;
                }
                synchronized (this.s) {
                    if (!this.z && !this.r.LJJIFFI) {
                        if (!this.r.LJJII) {
                            LJII(this.y, this.x);
                        }
                        Object obj2 = msg.obj;
                        if (obj2 instanceof PrepareData) {
                            prepareData = (PrepareData) obj2;
                        }
                        LJIIIIZZ(prepareData);
                        return;
                    }
                    return;
                }
            }
            if (i == this.v) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doRelease | ");
                sb.append(this.r);
                sb.append('}');
                C20108113fI.LIZIZ("ColdBootAsyncControl", StringBuilderCache.release(sb));
                this.A = true;
                this.r.LJIILL();
                this.r.LJIILIIL();
                QmiHandler.removeCallbacksAndMessages2(this, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AcceleratePlayHandler(C20109213fT playSession, Object sessionLock) {
            super(playSession.LIZLLL.LIZIZ());
            Intrinsics.checkNotNullParameter(playSession, "playSession");
            Intrinsics.checkNotNullParameter(sessionLock, "sessionLock");
            this.r = playSession;
            this.s = sessionLock;
            this.f11611t = 1;
            this.u = 2;
            this.v = 3;
            this.w = 1;
            this.x = 2;
        }

        public final void LJII(IPrePrepareEventTimeListener iPrePrepareEventTimeListener, int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doPreCreate | ");
            sb.append(this.r);
            sb.append('}');
            C20108113fI.LIZIZ("ColdBootAsyncControl", StringBuilderCache.release(sb));
            if (iPrePrepareEventTimeListener != null) {
                iPrePrepareEventTimeListener.LJIIIZ(i);
            }
            this.r.LJIJJ(iPrePrepareEventTimeListener);
            this.r.LJIIJJI();
            if (PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_PRECREATE_DECODER()) {
                this.r.LJ.sendEmptyMessage(20);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doPreCreate - initDecoder | ");
                sb2.append(this.r);
                sb2.append('}');
                C20108113fI.LIZIZ("ColdBootAsyncControl", StringBuilderCache.release(sb2));
            }
            if (iPrePrepareEventTimeListener != null) {
                iPrePrepareEventTimeListener.LJIIIIZZ(i);
            }
        }
    }

    @Override // X.InterfaceC20110513fg
    public final void LIZJ(C20110613fh c20110613fh) {
        C20108113fI.LIZ("ColdBootAsyncControl", AFLambdaS338S0000000_40.get$arr$(765));
        this.LJIIJ = false;
        synchronized (this.LJFF) {
            if (LJFF(this.LIZIZ)) {
                AcceleratePlayHandler acceleratePlayHandlerLJI = LJI();
                if (!acceleratePlayHandlerLJI.A) {
                    C20108113fI.LIZ("ColdBootAsyncControl", AFLambdaS338S0000000_40.get$arr$(764));
                    acceleratePlayHandlerLJI.y = c20110613fh;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = acceleratePlayHandlerLJI.f11611t;
                    messageObtain.obj = c20110613fh;
                    acceleratePlayHandlerLJI.sendMessage(messageObtain);
                }
            }
        }
    }

    @Override // X.InterfaceC20110013fb
    public final C20108213fJ LIZLLL(PrepareData prepareData) {
        Intrinsics.checkNotNullParameter(prepareData, "prepareData");
        if (!prepareData.LJLI) {
            return C20108713fO.LIZ(new ALambdaS924S0100000_40(this, 203), 18, 0, 4);
        }
        this.LJIIJ = false;
        C20108113fI.LIZ("ColdBootAsyncControl", AFLambdaS338S0000000_40.get$arr$(766));
        synchronized (this.LJFF) {
            if (LJFF(this.LIZJ)) {
                AcceleratePlayHandler acceleratePlayHandlerLJI = LJI();
                acceleratePlayHandlerLJI.getClass();
                if (!acceleratePlayHandlerLJI.A) {
                    C20108113fI.LIZ("ColdBootAsyncControl", new ALambdaS871S0100000_40(prepareData, 226));
                    Message messageObtain = Message.obtain();
                    messageObtain.what = acceleratePlayHandlerLJI.u;
                    messageObtain.obj = prepareData;
                    acceleratePlayHandlerLJI.sendMessage(messageObtain);
                }
                return C20108713fO.LIZIZ(null, null);
            }
            return C20108713fO.LIZ(null, 22, this.LJIIIIZZ, 1);
        }
    }

    @Override // X.InterfaceC20108313fK
    public final C20108213fJ LIZIZ(PlaySessionV3 playSessionV3, PrepareData prepareData, OnUIPlayListener onUIPlayListener, Function0<Unit> clean) {
        boolean zAreEqual;
        boolean z;
        Intrinsics.checkNotNullParameter(prepareData, "prepareData");
        Intrinsics.checkNotNullParameter(clean, "clean");
        if (this.LJIIJ) {
            return C20108713fO.LIZ(null, 19, 0, 5);
        }
        if (playSessionV3 != null) {
            zAreEqual = Intrinsics.areEqual(playSessionV3.LIZIZ(null, new C13Z0(prepareData.LJI)), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (playSessionV3 != null && (playSessionV3 instanceof C20109213fT)) {
            z = true;
        } else {
            z = false;
        }
        if (z && !zAreEqual) {
            clean.invoke();
            prepareData.LJLL = 3;
            release();
            return C20108713fO.LIZ(new ALambdaS924S0100000_40(this, 196), 20, 0, 4);
        }
        synchronized (this.LJFF) {
            if (zAreEqual) {
                return C20108713fO.LIZIZ(LJI().r, null);
            }
            if (!LJFF(this.LIZLLL)) {
                return new C20108213fJ(false, null, new ALambdaS924S0100000_40(this, 197), 21, this.LJIIIIZZ);
            }
            if (prepareData.LJIJI == null) {
                return C20108713fO.LIZ(new ALambdaS924S0100000_40(this, 198), 23, 0, 4);
            }
            if (!LJI().A && !LJI().z) {
                LJI().z = true;
                C20109213fT c20109213fT = LJI().r;
                if (c20109213fT.LJJIFFI && TextUtils.equals(prepareData.LJI, c20109213fT.LIZ)) {
                    C20108113fI.LIZIZ("ColdBootAsyncControl", "start session (preRendered)");
                    return C20108713fO.LIZIZ(c20109213fT, new ALambdaS924S0100000_40(prepareData, CameraPositionSearchWaitTime.DEFAULT));
                }
                if (c20109213fT.LJJII) {
                    C20108113fI.LIZIZ("ColdBootAsyncControl", "start session (preCreated)");
                    return C20108713fO.LIZIZ(c20109213fT, new ALambdaS924S0100000_40(prepareData, 201));
                }
                C20108113fI.LIZIZ("ColdBootAsyncControl", "start session (release)");
                prepareData.LJLL = 4;
                release();
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPreRenderSessionMissed(c20109213fT.LIZ);
                }
                return C20108713fO.LIZ(new ALambdaS924S0100000_40(this, 202), 25, 0, 4);
            }
            return C20108713fO.LIZ(new ALambdaS924S0100000_40(this, 199), 24, 0, 4);
        }
    }
}
