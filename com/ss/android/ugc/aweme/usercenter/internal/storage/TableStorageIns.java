package com.ss.android.ugc.aweme.usercenter.internal.storage;

import X.C379350EnK;
import X.C379820Eo5;
import X.C379960EoJ;
import X.C380020EoP;
import X.C380040EoR;
import X.C380060EoT;
import X.C380100EoX;
import X.C380120EoZ;
import X.C380130Eoa;
import X.C380140Eob;
import X.C380150Eoc;
import X.C380180Eof;
import X.C380190Eog;
import X.C380200Eoh;
import X.C380380Eoz;
import X.C380390Ep0;
import X.C380410Ep2;
import X.C380420Ep3;
import X.C380430Ep4;
import X.C380440Ep5;
import X.C380470Ep8;
import X.C380520EpD;
import X.C381400Eqd;
import X.C381410Eqe;
import X.C381420Eqf;
import X.C381450Eqi;
import X.InterfaceC379550Ene;
import X.InterfaceC379740Enx;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2Model;
import com.ss.android.ugc.aweme.usercenter.model.BlockModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.NotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.NotShowModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseBlockModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseNotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class TableStorageIns {
    public static final TableStorageIns LIZ = new TableStorageIns();
    public static final ConcurrentHashMap<UCTable, Pair<String, InterfaceC379550Ene<?, ?>>> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(383));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(382));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(385));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(384));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(386));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(377));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(378));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(381));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(380));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(379));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(389));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(388));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(387));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(390));
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(376));

    public final InterfaceC379550Ene<BasicUserModel, C381400Eqd> LIZ() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.BASIC_USER);
        if ((interfaceC379550EneLJII instanceof C380190Eog) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJII.getValue();
    }

    public final InterfaceC379550Ene<BasicUserV2Model, C381410Eqe> LIZIZ() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.BASIC_USER_V2);
        if ((interfaceC379550EneLJII instanceof C380020EoP) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJIIIIZZ.getValue();
    }

    public final InterfaceC379550Ene<BlockModel, C380420Ep3> LIZJ() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.BLOCK);
        if ((interfaceC379550EneLJII instanceof C380100EoX) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJIIJJI.getValue();
    }

    public final InterfaceC379550Ene<CloseFriendModel, C381420Eqf> LIZLLL() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.CLOSE_FRIEND);
        if ((interfaceC379550EneLJII instanceof C380040EoR) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJIIJ.getValue();
    }

    public final InterfaceC379550Ene<FamiliarModel, C381450Eqi> LJ() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.FAMILIAR);
        if ((interfaceC379550EneLJII instanceof C380180Eof) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LIZJ.getValue();
    }

    public final InterfaceC379550Ene<FollowRelationModel, C380520EpD> LJFF() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.FOLLOW);
        if ((interfaceC379550EneLJII instanceof C380060EoT) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJFF.getValue();
    }

    public final InterfaceC379550Ene<FriendModel, C380470Ep8> LJI() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.FRIEND);
        if ((interfaceC379550EneLJII instanceof C380200Eoh) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJ.getValue();
    }

    public final InterfaceC379550Ene<MateModel, C380410Ep2> LJIIIIZZ() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.MATE);
        if ((interfaceC379550EneLJII instanceof C379960EoJ) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJI.getValue();
    }

    public final InterfaceC379550Ene<NotOtherShowModel, C380430Ep4> LJIIIZ() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.NOT_OTHER_SHOW);
        if ((interfaceC379550EneLJII instanceof C380120EoZ) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJIILJJIL.getValue();
    }

    public final InterfaceC379550Ene<NotShowModel, C380440Ep5> LJIIJ() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.NOT_SHOW);
        if ((interfaceC379550EneLJII instanceof C380130Eoa) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJIILIIL.getValue();
    }

    public final InterfaceC379550Ene<ReverseBlockModel, C380380Eoz> LJIIL() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.REVERSE_BLOCK);
        if ((interfaceC379550EneLJII instanceof C380140Eob) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJIIL.getValue();
    }

    public final InterfaceC379550Ene<ReverseNotOtherShowModel, C380390Ep0> LJIILIIL() {
        InterfaceC379550Ene interfaceC379550EneLJII = LJII(UCTable.REVERSE_NOT_OTHER_SHOW);
        if ((interfaceC379550EneLJII instanceof C380150Eoc) && interfaceC379550EneLJII != null) {
            return interfaceC379550EneLJII;
        }
        return (C379820Eo5) LJIILL.getValue();
    }

    public static void LJIIJJI() {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        C379350EnK.LIZIZ("preloadMemoryCacheForCurrentUser");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) UCCoroutineTools.LIZJ.getValue(), null, null, new TableStorageIns$preloadMemoryCacheForCurrentUser$1(null), 3, null);
    }

    public final InterfaceC379550Ene<?, ?> LJII(UCTable table) {
        InterfaceC379550Ene<?, ?> interfaceC379550EneLIZIZ;
        InterfaceC379550Ene<?, ?> second;
        Intrinsics.checkNotNullParameter(table, "table");
        if (!table.isTableAndUCEnable()) {
            return (C379820Eo5) LJIILLIIL.getValue();
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        ConcurrentHashMap<UCTable, Pair<String, InterfaceC379550Ene<?, ?>>> concurrentHashMap = LIZIZ;
        Pair<String, InterfaceC379550Ene<?, ?>> pair = concurrentHashMap.get(table);
        if (pair != null && Intrinsics.areEqual(pair.getFirst(), curUserId)) {
            return pair.getSecond();
        }
        synchronized (this) {
            Pair<String, InterfaceC379550Ene<?, ?>> pair2 = concurrentHashMap.get(table);
            if (pair2 != null && Intrinsics.areEqual(pair2.getFirst(), curUserId)) {
                interfaceC379550EneLIZIZ = pair2.getSecond();
            } else {
                InterfaceC379740Enx delegate = table.getDelegate();
                Intrinsics.checkNotNull(curUserId);
                interfaceC379550EneLIZIZ = delegate.LIZIZ(curUserId);
                concurrentHashMap.put(table, TuplesKt.to(curUserId, interfaceC379550EneLIZIZ));
                if (pair != null && (second = pair.getSecond()) != null) {
                    second.release();
                }
            }
        }
        return interfaceC379550EneLIZIZ;
    }
}
