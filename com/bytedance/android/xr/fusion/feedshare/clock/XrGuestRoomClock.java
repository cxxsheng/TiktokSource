package com.bytedance.android.xr.fusion.feedshare.clock;

import X.C1758570vkq;
import X.C1815490xEe;
import X.C1815600xEp;
import X.C1822560xQ3;
import X.InterfaceC1815310xEM;
import Y.AConsumerS123S0100000_36;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrGuestRoomClock implements InterfaceC1815310xEM {
    public final ServerRoom LIZ;
    public final C1815600xEp LIZIZ;
    public final Function1<C1758570vkq, Unit> LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;
    public long LJII;
    public long LJIIIIZZ;
    public Disposable LJIIIZ;
    public Disposable LJIIJ;
    public boolean LJIIJJI;

    @Override // X.InterfaceC1815310xEM
    public final long LIZIZ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        if (C1815490xEe.LIZ.getSupportClockCorrect() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1815310xEM
    public final boolean LIZLLL() {
        if (this.LJFF < C1815490xEe.LIZ.getDiffTimeMax()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1815310xEM
    public final void release() {
        if (!LJFF() || !this.LJIIJJI) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guest release mTargetUid = ");
        sb.append(this.LJI);
        sb.append(" >>>>>");
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_guest", StringBuilderCache.release(sb), 1);
        this.LJIIJJI = false;
        String str = this.LJI;
        if (str != null) {
            LJ(str);
        }
    }

    @Override // X.InterfaceC1815310xEM
    public final void LIZ(String correctUser) {
        Intrinsics.checkNotNullParameter(correctUser, "correctUser");
        if (!LJFF() || this.LJIIJJI) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guest process correctUser = ");
        sb.append(correctUser);
        sb.append(" >>>>>");
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_guest", StringBuilderCache.release(sb), 1);
        String str = this.LJI;
        if (str != null && !Intrinsics.areEqual(correctUser, str)) {
            LJ(correctUser);
        }
        this.LJIIJJI = true;
        this.LJIIJ = Observable.interval(0L, C1815490xEe.LIZ.getIntervalNextRound() * 1, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS161S1100000_36(this, correctUser, 2), 2));
    }

    public final void LJ(String targetUserId) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalidateCorrectClock targetUid = ");
        sb.append(targetUserId);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_guest", StringBuilderCache.release(sb), 1);
        if (LJFF() && Intrinsics.areEqual(targetUserId, this.LJI)) {
            this.LJI = null;
            Disposable disposable = this.LJIIJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJIIJ = null;
            Disposable disposable2 = this.LJIIIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LJIIIZ = null;
            this.LIZLLL = 0L;
            this.LJ = 0L;
            this.LJFF = 0L;
        }
    }

    public XrGuestRoomClock(ServerRoom serverRoom, Function1 onClockCorrectStateChange) {
        C1815600xEp c1815600xEp = C1815600xEp.a;
        Intrinsics.checkNotNullParameter(onClockCorrectStateChange, "onClockCorrectStateChange");
        this.LIZ = serverRoom;
        this.LIZIZ = c1815600xEp;
        this.LIZJ = onClockCorrectStateChange;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01a1  */
    @Override // X.InterfaceC1815310xEM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r19, java.lang.String r20, com.bytedance.android.xr.xrsdk_api.model.RTMClockMsg r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.clock.XrGuestRoomClock.LIZJ(java.lang.String, java.lang.String, com.bytedance.android.xr.xrsdk_api.model.RTMClockMsg):void");
    }
}
