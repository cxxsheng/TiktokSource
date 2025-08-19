package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.C07NN;
import X.C07O7;
import X.C07OF;
import X.C07PG;
import X.C07PL;
import X.C07U4;
import X.C07UP;
import X.C07UR;
import X.C07UW;
import X.C07UX;
import X.C07V0;
import X.C07V3;
import X.C07VL;
import X.C07VM;
import X.C07VX;
import X.C07W4;
import X.C1621630sBy;
import X.C1896007Nz;
import X.C1909507Te;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1913007Un;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1914207Uz;
import X.C1915807Vp;
import X.C1IM9;
import X.C2513809mP;
import X.C2555909tC;
import X.C2556109tE;
import X.C2556309tG;
import X.C2556709tK;
import X.C909610ZfY;
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913207Up;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.SubscribeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SubscribeRoomScene extends PaidRoomScene {
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.SUBSCRIBE_ROOM;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void onInit() {
        super.onInit();
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJJLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLIIL = LJLIIL();
        boolean z = false;
        if (c2556109tELJLIIL != null && (c2513809mP = c2556109tELJLIIL.d) != null && c2513809mP.c == 0) {
            z = true;
        }
        return !z;
    }

    public final C2556109tE LJLIIL() {
        PaidLiveData paidLiveData;
        Map<String, C2556109tE> privilegeInfo;
        PaidLiveData paidLiveData2;
        Map<String, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE;
        Room roomLJJJJLI = LJJJJLI();
        if (roomLJJJJLI == null || (paidLiveData2 = roomLJJJJLI.paidLiveData) == null || (privilegeInfo2 = paidLiveData2.getPrivilegeInfo()) == null || (c2556109tE = privilegeInfo2.get(String.valueOf(PaidSceneEnum.SUBSCRIBE_ROOM.getPaidLiveTypeInt()))) == null) {
            Room roomLJJJJLI2 = LJJJJLI();
            if (roomLJJJJLI2 != null && (paidLiveData = roomLJJJJLI2.paidLiveData) != null && (privilegeInfo = paidLiveData.getPrivilegeInfo()) != null) {
                return privilegeInfo.get("0");
            }
            return null;
        }
        return c2556109tE;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final Boolean NV() {
        long j;
        C2556709tK c2556709tK;
        C2555909tC c2555909tC;
        C2556109tE c2556109tELJLIIL = LJLIIL();
        if (c2556109tELJLIIL != null && (c2556709tK = c2556109tELJLIIL.h) != null && (c2555909tC = c2556709tK.f1336m) != null) {
            j = c2555909tC.b;
        } else {
            j = 0;
        }
        if (j >= LJJJJJ()) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C07UZ LJJIJIL() {
        /*
            r6 = this;
            X.07UZ r3 = new X.07UZ
            r3.<init>()
            X.09tE r0 = r6.LJLIIL()
            r2 = 0
            if (r0 == 0) goto L65
            java.util.List<X.09jo> r0 = r0.b
            if (r0 == 0) goto L65
            java.util.Iterator r5 = r0.iterator()
        L14:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r4 = r5.next()
            r0 = r4
            X.09jo r0 = (X.C2497709jo) r0
            int r1 = r0.b
            r0 = 3
            if (r1 != r0) goto L14
        L26:
            X.09jo r4 = (X.C2497709jo) r4
            if (r4 == 0) goto L65
            long r0 = r4.a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L30:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3.LIZIZ = r1
            X.09tE r0 = r6.LJLIIL()
            if (r0 == 0) goto L60
            long r0 = r0.a
        L43:
            r3.LIZJ = r0
            X.07UR r0 = r6.g
            r3.LIZ = r0
            com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope r0 = r6.a
            X.07PA r1 = X.C07NN.LIZIZ(r0)
            java.lang.Class<X.07V4> r0 = X.C07V4.class
            X.069m r0 = r1.Kg(r0)
            X.07V4 r0 = (X.C07V4) r0
            if (r0 == 0) goto L5d
            X.07V1 r2 = r0.F7()
        L5d:
            r3.LJFF = r2
            return r3
        L60:
            r0 = 0
            goto L43
        L63:
            r4 = r2
            goto L26
        L65:
            r0 = r2
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.SubscribeRoomScene.LJJIJIL():X.07UZ");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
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
        C2556109tE c2556109tELJLIIL = LJLIIL();
        if (c2556109tELJLIIL != null) {
            lValueOf = Long.valueOf(c2556109tELJLIIL.a);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        long jLJJJJJ = LJJJJJ();
        C2556109tE c2556109tELJLIIL2 = LJLIIL();
        if (c2556109tELJLIIL2 != null && (c2556709tK = c2556109tELJLIIL2.h) != null && (c2555909tC = c2556709tK.f1336m) != null) {
            j = c2555909tC.b;
        } else {
            j = 0;
        }
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.SUBSCRIBE_ROOM;
        Map map = (Map) ((LinkedHashMap) C07PG.LIZ).get(iPaidScope);
        if (map != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07OF.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidRoomTempWatchCard paidRoomTempWatchCard = (PaidRoomTempWatchCard) interfaceC1893907Ne;
        if (paidRoomTempWatchCard != null) {
            C2556109tE c2556109tELJLIIL3 = LJLIIL();
            if (c2556109tELJLIIL3 == null || (c2556309tG = c2556109tELJLIIL3.g) == null || (str = c2556309tG.i) == null) {
                str = "";
            }
            paidRoomTempWatchCard.d = str;
        } else {
            paidRoomTempWatchCard = null;
        }
        return new C07VL(c07ur, true, true, false, strValueOf, jLJJJJJ, j, paidRoomTempWatchCard, false, null, 1032);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final long LJJJJJ() {
        C2556309tG c2556309tG;
        C2556309tG c2556309tG2;
        if (C1913007Un.LIZ.getValue().booleanValue()) {
            return LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZIZ();
        }
        C2556109tE c2556109tELJLIIL = LJLIIL();
        if (c2556109tELJLIIL != null && (c2556309tG = c2556109tELJLIIL.g) != null && c2556309tG.d > 0) {
            C2556109tE c2556109tELJLIIL2 = LJLIIL();
            if (c2556109tELJLIIL2 != null && (c2556309tG2 = c2556109tELJLIIL2.g) != null) {
                return c2556309tG2.d;
            }
            return 0L;
        }
        return LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZIZ();
    }

    public final void LJLIL() {
        LJJ("start handlePaidLiveTypeRefreshInSearch");
        C07UR.LIZJ(this.g, new C1913607Ut());
        C07UR.LIZJ(this.g, new C07V0());
        ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
        if (iLivePlayerClientLJJJJI != null) {
            iLivePlayerClientLJJJJI.disableVideoRender(true);
        }
        ILivePlayerClient iLivePlayerClientLJJJJI2 = LJJJJI();
        if (iLivePlayerClientLJJJJI2 != null) {
            iLivePlayerClientLJJJJI2.stop();
        }
        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) this.a.getPaidScopeDataProvider().getActivityContext(), "主播已切换为会员直播，请进入直播间观看", 0, false, false, 28, (Object) null);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJJI() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        C07PL c07pl;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1893907Ne interfaceC1893907Ne3;
        InterfaceC1530005s7 interfaceC1530005s75;
        InterfaceC1530005s7 interfaceC1530005s76;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        if (map != null && (interfaceC1530005s76 = (InterfaceC1530005s7) map.get(PaidSceneEnum.SUBSCRIBE_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s76, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne4 != null) {
                u20(C07UW.class, interfaceC1893907Ne4);
            }
        }
        if (C1909507Te.LIZ[this.b.ordinal()] == 1) {
            Map map2 = (Map) linkedHashMap.get(this.a);
            if (map2 != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.SUBSCRIBE_ROOM)) != null) {
                ScopeManager.LIZ.getClass();
                interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, C07VX.class);
            } else {
                interfaceC1893907Ne3 = null;
            }
            c07pl = (C07PL) interfaceC1893907Ne3;
        } else {
            Map map3 = (Map) linkedHashMap.get(this.a);
            if (map3 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.SUBSCRIBE_ROOM)) != null) {
                ScopeManager.LIZ.getClass();
                interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07U4.class);
            } else {
                interfaceC1893907Ne = null;
            }
            c07pl = (C07PL) interfaceC1893907Ne;
        }
        if (c07pl != null) {
            c07pl.setUIInfo(LJJIJLIJ(1));
            u20(C07PL.class, c07pl);
        }
        Map map4 = (Map) linkedHashMap.get(this.a);
        if (map4 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.SUBSCRIBE_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, SubscribeAuthenticationAbility.class);
        } else {
            interfaceC1893907Ne2 = null;
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne2;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), null);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.SUBSCRIBE_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, C1896007Nz.class);
            if (interfaceC1893907Ne5 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne5);
            }
        }
        Map map6 = (Map) linkedHashMap.get(this.a);
        if (map6 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map6.get(PaidSceneEnum.SUBSCRIBE_ROOM)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne6 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C07O7.class);
            if (interfaceC1893907Ne6 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne6);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PaidSceneEnum.SUBSCRIBE_ROOM.name());
            sb.append('[');
            sb.append(this.b);
            sb.append(']');
            interfaceC1913207Up.L9(StringBuilderCache.release(sb), this);
        }
    }

    public final void LJLJI() {
        boolean z;
        Long lValueOf;
        Long lValueOf2;
        long j;
        NextLiveData<Integer> nextLiveDataQb0;
        Integer value;
        C2556709tK c2556709tK;
        C2555909tC c2555909tC;
        C2513809mP c2513809mP;
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
        if (LJLIIL() == null) {
            C07UR.LIZJ(this.g, new C1913807Uv());
            return;
        }
        C07UR.LIZJ(this.g, new C1913607Ut());
        C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
        if (c07v3 != null) {
            c07v3.T3(PaidSceneEnum.SUBSCRIBE_ROOM, true);
        }
        C2556109tE c2556109tELJLIIL = LJLIIL();
        if (c2556109tELJLIIL != null && (c2513809mP = c2556109tELJLIIL.d) != null && c2513809mP.b == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            if (this.b.isSearchLive()) {
                LJLIL();
                return;
            }
            if (Intrinsics.areEqual(NV(), Boolean.TRUE)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startCheckSubscribeInfo duration:");
                C2556109tE c2556109tELJLIIL2 = LJLIIL();
                if (c2556109tELJLIIL2 != null && (c2556709tK = c2556109tELJLIIL2.h) != null && (c2555909tC = c2556709tK.f1336m) != null) {
                    j = c2555909tC.b;
                } else {
                    j = 0;
                }
                sb.append(j);
                sb.append(" > maxDuration:");
                sb.append(LJJJJJ());
                sb.append(", tempWatchEndDirect");
                LJJ(StringBuilderCache.release(sb));
                C07UR.LIZJ(this.g, new C07V0());
                C07UW c07uwLJJJJZ = LJJJJZ();
                if (c07uwLJJJJZ != null && (nextLiveDataQb0 = c07uwLJJJJZ.qb0()) != null && (value = nextLiveDataQb0.getValue()) != null && value.intValue() == 1) {
                    return;
                }
                C07UX c07uxLJJJJ = LJJJJ();
                if (c07uxLJJJJ != null) {
                    c07uxLJJJJ.BN0(LJJIJIL(), null);
                }
                C07UW c07uwLJJJJZ2 = LJJJJZ();
                if (c07uwLJJJJZ2 == null) {
                    return;
                }
                c07uwLJJJJZ2.RB(LJJIJL());
                return;
            }
            C07UR.LIZJ(this.g, new C1914207Uz());
        } else {
            if (LJJJLL()) {
                C07UR c07ur = this.g;
                C2556109tE c2556109tELJLIIL3 = LJLIIL();
                if (c2556109tELJLIIL3 != null) {
                    lValueOf2 = Long.valueOf(c2556109tELJLIIL3.a);
                } else {
                    lValueOf2 = null;
                }
                C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf2), null));
            } else {
                C07UR c07ur2 = this.g;
                C2556109tE c2556109tELJLIIL4 = LJLIIL();
                if (c2556109tELJLIIL4 != null) {
                    lValueOf = Long.valueOf(c2556109tELJLIIL4.a);
                } else {
                    lValueOf = null;
                }
                C07UR.LIZJ(c07ur2, new C1912607Uj(String.valueOf(lValueOf), null));
            }
            InterfaceC1910507To interfaceC1910507ToLJII2 = C1915807Vp.LJII(this);
            if (interfaceC1910507ToLJII2 != null) {
                interfaceC1910507ToLJII2.wH0();
            }
        }
        LJJLIIIJLLLLLLLZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeRoomScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerPlaying, playing:");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        LJLJI();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIIJZLJL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (this.b.isSearchLive()) {
            LJJ("onShowTempWatchEndView in search, skip");
        } else {
            super.LJJIIJZLJL(transition);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJFF(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerFirstFrame, firstFrame:");
        sb.append(z);
        sb.append(", isPreview:");
        sb.append(this.b.isPreview());
        LJJ(StringBuilderCache.release(sb));
        super.LJFF(z);
        if (this.b.isPreview()) {
            LJIIJJI(z);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJII(boolean z) {
        ILivePlayerClient iLivePlayerClientLJJJJI;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerStopped stopped: ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        if (z && (iLivePlayerClientLJJJJI = LJJJJI()) != null && (eventHub = iLivePlayerClientLJJJJI.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) {
            C07UR.LIZJ(this.g, new C07V0());
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIJIIJIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> validTransition) {
        Intrinsics.checkNotNullParameter(validTransition, "validTransition");
        if (validTransition.LIZLLL instanceof C1IM9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive RefreshPaidLiveType start check subscribeInfo, current entry:");
            sb.append(this.b);
            LJJ(StringBuilderCache.release(sb));
            if (this.b.isSearchLive()) {
                LJLIL();
                return;
            } else {
                LJLJI();
                return;
            }
        }
        super.LJJIJIIJIL(validTransition);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LIZLLL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerReleased release: ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        if (pn0().isTempWatchEnd() && !this.s) {
            InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
            if (interfaceC1910507ToLJII != null) {
                interfaceC1910507ToLJII.CH0(System.currentTimeMillis() - this.d.el1().getValue().longValue(), MapsKt__MapsKt.emptyMap());
            }
            this.s = true;
        }
        if (this.b == PaidSceneViewEntry.FEED_PREVIEW) {
            return;
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        Boolean value;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomEnter, entry = ");
        sb.append(this.b);
        sb.append(", playing:");
        ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
        if (iLivePlayerClientLJJJJI != null && (eventHub = iLivePlayerClientLJJJJI.getEventHub()) != null && (playing = eventHub.getPlaying()) != null) {
            value = playing.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        LJJ(StringBuilderCache.release(sb));
        this.d.dl1().setValue(Boolean.TRUE);
        LJLJI();
        C07PL c07pl = (C07PL) getAbility(C07PL.class);
        if (c07pl != null) {
            c07pl.onEnter();
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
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
        C2556109tE c2556109tELJLIIL = LJLIIL();
        String str7 = null;
        if (c2556109tELJLIIL != null) {
            c2556309tG = c2556109tELJLIIL.g;
        } else {
            c2556309tG = null;
        }
        C2556109tE c2556109tELJLIIL2 = LJLIIL();
        if (c2556109tELJLIIL2 != null) {
            c2556709tK = c2556109tELJLIIL2.h;
        } else {
            c2556709tK = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", "paidlive_window_tryend");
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
                str2 = "开通含有会员直播权益的会员即可观看";
            }
            c07up.LJFF = str2;
            String str8 = "去开通";
            if (C1909507Te.LIZ[this.b.ordinal()] != 1 ? !(c2556309tG == null || (str3 = c2556309tG.l) == null) : !(c2556309tG == null || (str3 = c2556309tG.k) == null)) {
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
        c07up.LJIIIZ = new ALambdaS887S0100000_3(this, 940);
        c07up.LJIIJJI = new ALambdaS476S0200000_3(bundle, this, 135);
        return c07up;
    }
}
