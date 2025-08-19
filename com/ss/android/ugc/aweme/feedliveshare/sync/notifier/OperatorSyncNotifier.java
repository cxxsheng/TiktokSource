package com.ss.android.ugc.aweme.feedliveshare.sync.notifier;

import X.AnonymousClass1477;
import X.C10LK;
import X.C147B;
import X.C147C;
import X.C147M;
import X.C147P;
import X.C147S;
import X.C147Y;
import X.C1681600tkh;
import X.C202558147l;
import X.InterfaceC202552147f;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class OperatorSyncNotifier extends C147B {
    public long LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.C147B
    public final void LIZ() {
        C147P.LIZJ(this, "sendMsg success");
        this.LIZLLL = System.currentTimeMillis();
    }

    @Override // X.C147B
    public final void LIZIZ() {
        C147P.LIZLLL("stopIntervalSyncMsg");
        C147C c147c = this.LIZJ;
        if (c147c != null) {
            Integer num = 100;
            C147M c147m = c147c.e;
            if (c147m != null && num != null) {
                num.intValue();
                C147Y c147y = c147m.c;
                if (c147y != null) {
                    QmiHandler.removeMessages2(c147y, num.intValue());
                }
                c147m.d.remove(num);
                c147m.e.remove(num);
            }
        }
    }

    @Override // X.C147B
    public final Msg LIZJ(boolean z, C202558147l c202558147l) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        int i;
        Integer numLIZJ;
        boolean z2;
        String aid;
        String second;
        Integer first;
        String second2;
        Integer first2;
        Msg msg;
        long currentPosition;
        IPlayerManager playerManager;
        InterfaceC202552147f interfaceC202552147f;
        InterfaceC202552147f interfaceC202552147f2;
        Aweme currentAweme;
        Aweme currentAweme2;
        Integer numValueOf;
        float speed;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Aweme currentAweme3;
        Aweme currentAweme4;
        IPlayerManager playerManager2;
        ISimPlayer iSimPlayerLLIIJLIL2;
        ISimPlayer.IPlayState playState;
        IPlayerManager playerManager3;
        ISimPlayer iSimPlayerLLIIJLIL3;
        ISimPlayer.IPlayState playState2;
        Long lValueOf = null;
        if (!z && System.currentTimeMillis() - this.LIZLLL < ((Number) this.LJFF.getValue()).longValue()) {
            return null;
        }
        InterfaceC202552147f interfaceC202552147f3 = this.LIZ;
        if (interfaceC202552147f3 != null && (playerManager3 = interfaceC202552147f3.getPlayerManager()) != null && (iSimPlayerLLIIJLIL3 = playerManager3.LLIIJLIL()) != null && (playState2 = iSimPlayerLLIIJLIL3.getPlayState()) != null) {
            boolValueOf = Boolean.valueOf(playState2.isPaused());
        } else {
            boolValueOf = null;
        }
        InterfaceC202552147f interfaceC202552147f4 = this.LIZ;
        if (interfaceC202552147f4 != null && (playerManager2 = interfaceC202552147f4.getPlayerManager()) != null && (iSimPlayerLLIIJLIL2 = playerManager2.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL2.getPlayState()) != null) {
            boolValueOf2 = Boolean.valueOf(playState.isPlaying());
        } else {
            boolValueOf2 = null;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf2, bool) || (c202558147l != null && (Intrinsics.areEqual(c202558147l.LIZIZ, bool) || (c202558147l != null && Intrinsics.areEqual(c202558147l.LIZ, bool))))) {
            i = 1;
        } else {
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                i = 2;
            }
            C147P.LIZLLL("sendSyncMsg() curCmd is null");
            return null;
        }
        if (i != null) {
            InterfaceC202552147f interfaceC202552147f5 = this.LIZ;
            if (interfaceC202552147f5 == null || (numLIZJ = interfaceC202552147f5.LIZJ()) == null) {
                return null;
            }
            int iIntValue = numLIZJ.intValue();
            Pair<Integer, String> pairLIZLLL = LIZLLL(Integer.valueOf(iIntValue));
            if (pairLIZLLL == null) {
                C147P.LIZLLL("sendSyncMsg() curAwePair is null");
                return null;
            }
            if (pairLIZLLL.getFirst().intValue() == 11) {
                z2 = true;
            } else {
                z2 = false;
            }
            String second3 = pairLIZLLL.getSecond();
            InterfaceC202552147f interfaceC202552147f6 = this.LIZ;
            if (interfaceC202552147f6 != null && (currentAweme4 = interfaceC202552147f6.getCurrentAweme()) != null) {
                aid = currentAweme4.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.equals(aid, second3) && !z) {
                return null;
            }
            int i2 = iIntValue - 1;
            Pair<Integer, String> pairLIZLLL2 = LIZLLL(Integer.valueOf(i2));
            if (pairLIZLLL2 != null) {
                second = pairLIZLLL2.getSecond();
            } else {
                second = null;
            }
            Pair<Integer, String> pairLIZLLL3 = LIZLLL(Integer.valueOf(i2));
            if (pairLIZLLL3 != null) {
                first = pairLIZLLL3.getFirst();
            } else {
                first = null;
            }
            int i3 = iIntValue + 1;
            Pair<Integer, String> pairLIZLLL4 = LIZLLL(Integer.valueOf(i3));
            if (pairLIZLLL4 != null) {
                second2 = pairLIZLLL4.getSecond();
            } else {
                second2 = null;
            }
            Pair<Integer, String> pairLIZLLL5 = LIZLLL(Integer.valueOf(i3));
            if (pairLIZLLL5 != null) {
                first2 = pairLIZLLL5.getFirst();
            } else {
                first2 = null;
            }
            C147S c147s = AnonymousClass1477.e;
            if (c147s != null && (msg = (Msg) c147s.LIZ(Msg.class)) != null) {
                Integer numLJ = C147B.LJ(Integer.valueOf(iIntValue), second3);
                if (numLJ != null) {
                    iIntValue = numLJ.intValue();
                }
                msg.setCmd(i);
                InterfaceC202552147f interfaceC202552147f7 = this.LIZ;
                if ((interfaceC202552147f7 == null || (currentAweme3 = interfaceC202552147f7.getCurrentAweme()) == null || !currentAweme3.isLive()) && (z || (((interfaceC202552147f = this.LIZ) == null || (currentAweme2 = interfaceC202552147f.getCurrentAweme()) == null || !currentAweme2.isMultiImage()) && ((interfaceC202552147f2 = this.LIZ) == null || (currentAweme = interfaceC202552147f2.getCurrentAweme()) == null || !currentAweme.isImage())))) {
                    InterfaceC202552147f interfaceC202552147f8 = this.LIZ;
                    if (interfaceC202552147f8 != null && (playerManager = interfaceC202552147f8.getPlayerManager()) != null) {
                        currentPosition = playerManager.getCurrentPosition();
                    } else {
                        currentPosition = -1;
                    }
                    lValueOf = Long.valueOf(currentPosition);
                }
                msg.setTs(lValueOf);
                if (AnonymousClass1477.x) {
                    IPlayerManager iPlayerManager = C1681600tkh.LIZ;
                    if (iPlayerManager != null && (iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                        speed = videoInfoProvider.getSpeed();
                    } else {
                        speed = 1.0f;
                    }
                    msg.setSpeed(Integer.valueOf((int) (C10LK.LIZJ(Float.valueOf(speed)) * 1000)));
                }
                ArrayList arrayList = new ArrayList();
                if (pairLIZLLL.getFirst().intValue() == 2 || pairLIZLLL.getFirst().intValue() == 68) {
                    arrayList.add(Integer.valueOf(AnonymousClass1477.E));
                }
                msg.setProgress(arrayList);
                msg.appendAweId(first, second);
                if (z2) {
                    msg.appendAweId(Integer.valueOf(iIntValue), pairLIZLLL.getFirst(), pairLIZLLL.getSecond(), second3);
                } else {
                    msg.appendAweId(Integer.valueOf(iIntValue), pairLIZLLL.getFirst(), second3);
                }
                msg.appendAweId(first2, second2);
                InterfaceC202552147f interfaceC202552147f9 = this.LIZ;
                if (interfaceC202552147f9 != null) {
                    numValueOf = Integer.valueOf(interfaceC202552147f9.LIZLLL());
                } else {
                    numValueOf = null;
                }
                msg.setType(numValueOf);
                return msg;
            }
            C147P.LIZLLL("sendSyncMsg() msg is null");
            return null;
        }
        C147P.LIZLLL("sendSyncMsg() curCmd is null");
        return null;
    }

    public OperatorSyncNotifier(BizMsgSynchronizer bizMsgSynchronizer, InterfaceC202552147f interfaceC202552147f, C147C c147c) {
        super(bizMsgSynchronizer, interfaceC202552147f, c147c);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 154));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier$anchorIntervalPeriod$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(SettingsManager.getInstance().getLongValue("co_play_watch_sync_interval", 2000L));
            }
        });
    }
}
