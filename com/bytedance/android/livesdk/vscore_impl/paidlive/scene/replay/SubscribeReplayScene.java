package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.C07NN;
import X.C07O4;
import X.C07OI;
import X.C07PG;
import X.C07PL;
import X.C07UP;
import X.C07UR;
import X.C07UW;
import X.C07UX;
import X.C07VL;
import X.C1621630sBy;
import X.C1756906nc;
import X.C1893607Nb;
import X.C1893707Nc;
import X.C1895507Nu;
import X.C1911107Tu;
import X.C2513809mP;
import X.C2555909tC;
import X.C2556109tE;
import X.C2556309tG;
import X.C2556709tK;
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913207Up;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.SubscribeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS10S0401000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SubscribeReplayScene extends PaidReplayRoomScene {
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final long LJLJL() {
        C2556309tG c2556309tG;
        C2556109tE c2556109tELJLZ = LJLZ();
        if (c2556109tELJLZ != null && (c2556309tG = c2556109tELJLZ.g) != null) {
            return c2556309tG.d;
        }
        return 180L;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final boolean LJLL() {
        if (LJLZ() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJJLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLZ = LJLZ();
        boolean z = false;
        if (c2556109tELJLZ != null && (c2513809mP = c2556109tELJLZ.d) != null && c2513809mP.c == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final String LJLJI() {
        String string;
        C2556109tE c2556109tELJLZ = LJLZ();
        if (c2556109tELJLZ == null || (string = Long.valueOf(c2556109tELJLZ.a).toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final boolean LJLJLLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLZ = LJLZ();
        boolean z = false;
        if (c2556109tELJLZ != null && (c2513809mP = c2556109tELJLZ.d) != null && c2513809mP.b == 0) {
            z = true;
        }
        return !z;
    }

    public final C2556109tE LJLZ() {
        Map<Integer, C2556109tE> privilegeInfo;
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL != null && (privilegeInfo = iMainEpisodeLJLIL.getPrivilegeInfo()) != null) {
            return privilegeInfo.get(101);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C07UZ LJJIJIL() {
        /*
            r6 = this;
            X.07UZ r3 = new X.07UZ
            r3.<init>()
            X.09tE r0 = r6.LJLZ()
            r2 = 0
            if (r0 == 0) goto L6b
            java.util.List<X.09jo> r0 = r0.b
            if (r0 == 0) goto L6b
            java.util.Iterator r5 = r0.iterator()
        L14:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r4 = r5.next()
            r0 = r4
            X.09jo r0 = (X.C2497709jo) r0
            int r1 = r0.b
            r0 = 3
            if (r1 != r0) goto L14
        L26:
            X.09jo r4 = (X.C2497709jo) r4
            if (r4 == 0) goto L6b
            long r0 = r4.a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L30:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3.LIZIZ = r1
            X.09tE r0 = r6.LJLZ()
            if (r0 == 0) goto L66
            long r0 = r0.a
        L43:
            r3.LIZJ = r0
            X.07UR r0 = r6.g
            r3.LIZ = r0
            r0 = 4
            r3.LIZLLL = r0
            r0 = 5
            r3.LJ = r0
            com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope r0 = r6.a
            X.07PA r1 = X.C07NN.LIZIZ(r0)
            java.lang.Class<X.07V4> r0 = X.C07V4.class
            X.069m r0 = r1.Kg(r0)
            X.07V4 r0 = (X.C07V4) r0
            if (r0 == 0) goto L63
            X.07V1 r2 = r0.F7()
        L63:
            r3.LJFF = r2
            return r3
        L66:
            r0 = 0
            goto L43
        L69:
            r4 = r2
            goto L26
        L6b:
            r0 = r2
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.SubscribeReplayScene.LJJIJIL():X.07UZ");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07VL LJJIJL() {
        Long lValueOf;
        long j;
        InterfaceC1893907Ne interfaceC1893907Ne;
        String str;
        C2556309tG c2556309tG;
        InterfaceC1530005s7 interfaceC1530005s7;
        C2556709tK c2556709tK;
        C2555909tC c2555909tC;
        C07UR c07ur = this.g;
        C2556109tE c2556109tELJLZ = LJLZ();
        if (c2556109tELJLZ != null) {
            lValueOf = Long.valueOf(c2556109tELJLZ.a);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        long jLJLJL = LJLJL();
        C2556109tE c2556109tELJLZ2 = LJLZ();
        if (c2556109tELJLZ2 != null && (c2556709tK = c2556109tELJLZ2.h) != null && (c2555909tC = c2556709tK.f1336m) != null) {
            j = c2555909tC.b;
        } else {
            j = 0;
        }
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM;
        Map map = (Map) ((LinkedHashMap) C07PG.LIZ).get(iPaidScope);
        if (map != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C1893707Nc.class);
        } else {
            interfaceC1893907Ne = null;
        }
        C1893607Nb c1893607Nb = (C1893607Nb) interfaceC1893907Ne;
        if (c1893607Nb != null) {
            C2556109tE c2556109tELJLZ3 = LJLZ();
            if (c2556109tELJLZ3 == null || (c2556309tG = c2556109tELJLZ3.g) == null || (str = c2556309tG.i) == null) {
                str = "";
            }
            c1893607Nb.c = str;
        } else {
            c1893607Nb = null;
        }
        return new C07VL(c07ur, false, true, false, strValueOf, jLJLJL, j, c1893607Nb, false, null, 1032);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJJI() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1530005s7 interfaceC1530005s75;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        InterfaceC1893907Ne interfaceC1893907Ne2 = null;
        if (map != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map.get(PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne3 != null) {
                u20(C07UW.class, interfaceC1893907Ne3);
            }
        }
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, C1911107Tu.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidReplayRoomWatchEndView paidReplayRoomWatchEndView = (PaidReplayRoomWatchEndView) interfaceC1893907Ne;
        if (paidReplayRoomWatchEndView != null) {
            paidReplayRoomWatchEndView.setUIInfo(LJJIJLIJ(1));
            u20(C07PL.class, paidReplayRoomWatchEndView);
        }
        Map map3 = (Map) linkedHashMap.get(this.a);
        if (map3 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, SubscribeAuthenticationAbility.class);
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne2;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), this.E);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map4 = (Map) linkedHashMap.get(this.a);
        if (map4 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C1895507Nu.class);
            if (interfaceC1893907Ne4 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne4);
            }
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07O4.class);
            if (interfaceC1893907Ne5 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne5);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM.name(), this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeReplayScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UP LJJIJLIJ(int i) {
        C2556309tG c2556309tG;
        C2556709tK c2556709tK;
        String str;
        String str2;
        String str3;
        String[] strArr;
        String str4;
        List<String> list;
        String str5;
        String str6;
        C2556109tE c2556109tELJLZ = LJLZ();
        String str7 = null;
        if (c2556109tELJLZ != null) {
            c2556309tG = c2556109tELJLZ.g;
        } else {
            c2556309tG = null;
        }
        C2556109tE c2556109tELJLZ2 = LJLZ();
        if (c2556109tELJLZ2 != null) {
            c2556709tK = c2556109tELJLZ2.h;
        } else {
            c2556709tK = null;
        }
        C07UP c07up = new C07UP();
        c07up.LIZ = i;
        if (i != 1) {
            if (i == 2) {
                if (c2556309tG != null) {
                    str5 = c2556309tG.g;
                } else {
                    str5 = null;
                }
                c07up.LJ = str5;
                if (c2556309tG != null) {
                    str6 = c2556309tG.h;
                } else {
                    str6 = null;
                }
                c07up.LJFF = str6;
                c07up.LJII = C1621630sBy.LJJIII(R.string.__res_0x7f11a345);
            }
        } else {
            if (c2556309tG == null || (str = c2556309tG.e) == null) {
                str = "免费试看结束";
            }
            c07up.LJ = str;
            if (c2556309tG == null || (str2 = c2556309tG.f) == null) {
                str2 = "需开通会员才可观看完整回放视频";
            }
            c07up.LJFF = str2;
            String str8 = "去开通";
            if (C07OI.LIZ[this.b.ordinal()] != 1 ? !(c2556309tG == null || (str3 = c2556309tG.l) == null) : !(c2556309tG == null || (str3 = c2556309tG.k) == null)) {
                str8 = str3;
            }
            c07up.LJII = str8;
        }
        if (c2556709tK == null || (list = c2556709tK.g) == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
            strArr = new String[0];
        }
        c07up.LIZLLL = strArr;
        if (c2556709tK != null) {
            str4 = c2556709tK.e;
        } else {
            str4 = null;
        }
        c07up.LIZIZ = str4;
        if (c2556709tK != null) {
            str7 = c2556709tK.f;
        }
        c07up.LIZJ = str7;
        c07up.LJIIIZ = new ALambdaS887S0100000_3(this, 945);
        return c07up;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final void LJLLL(int i, Integer num, Integer num2, Long l, Long l2) {
        int iIntValue;
        C2556109tE c2556109tEPrivilegeCameraReplayInfo;
        IReplayExternalVideoService iReplayExternalVideoServiceLJIIIZ;
        Observable<List<EpisodeGroup>> playList;
        C2556109tE c2556109tESubscribeReplayInfo;
        C2513809mP c2513809mP;
        C2556109tE c2556109tESubscribeReplayInfo2;
        C2513809mP c2513809mP2;
        if (num != null) {
            int iIntValue2 = num.intValue();
            IMainEpisode iMainEpisodeLJLIL = LJLIL();
            if (iMainEpisodeLJLIL != null && (c2556109tESubscribeReplayInfo2 = iMainEpisodeLJLIL.subscribeReplayInfo()) != null && (c2513809mP2 = c2556109tESubscribeReplayInfo2.d) != null) {
                c2513809mP2.b = iIntValue2;
            }
        }
        if (num2 != null) {
            int iIntValue3 = num2.intValue();
            IMainEpisode iMainEpisodeLJLIL2 = LJLIL();
            if (iMainEpisodeLJLIL2 != null && (c2556109tESubscribeReplayInfo = iMainEpisodeLJLIL2.subscribeReplayInfo()) != null && (c2513809mP = c2556109tESubscribeReplayInfo.d) != null) {
                c2513809mP.c = iIntValue3;
            }
        }
        getDataCenter().lambda$put$1("data_vs_episode_data", getEpisode());
        LJLLLL();
        C2556109tE c2556109tELJLZ = LJLZ();
        long j = 0;
        if (c2556109tELJLZ != null && c2556109tELJLZ.a > 0 && (iReplayExternalVideoServiceLJIIIZ = C1756906nc.LJIIIZ()) != null && (playList = iReplayExternalVideoServiceLJIIIZ.getPlayList(getDataCenter())) != null) {
            RxUtilKt.LJII(playList, new ALambdaS10S0401000_3(101, num, num2, iReplayExternalVideoServiceLJIIIZ, this, 1));
        }
        MutableLiveData<ReplayUpdatePaidData> mutableLiveData = this.h.b;
        ReplayUpdatePaidData replayUpdatePaidData = new ReplayUpdatePaidData();
        int iIntValue4 = 0;
        replayUpdatePaidData.LIZ = 0;
        IMainEpisode iMainEpisodeLJLIL3 = LJLIL();
        if (iMainEpisodeLJLIL3 != null && (c2556109tEPrivilegeCameraReplayInfo = iMainEpisodeLJLIL3.privilegeCameraReplayInfo()) != null) {
            j = c2556109tEPrivilegeCameraReplayInfo.a;
        }
        replayUpdatePaidData.LIZIZ = j;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        replayUpdatePaidData.LJ = iIntValue;
        if (num2 != null) {
            iIntValue4 = num2.intValue();
        }
        replayUpdatePaidData.LIZLLL = iIntValue4;
        mutableLiveData.setValue(replayUpdatePaidData);
    }
}
