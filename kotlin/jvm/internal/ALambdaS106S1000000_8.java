package kotlin.jvm.internal;

import X.C379350EnK;
import X.C380470Ep8;
import X.C381400Eqd;
import X.C381410Eqe;
import X.C381420Eqf;
import X.C384910EwI;
import X.InterfaceC379550Ene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2Model;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS106S1000000_8 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
        }
        return this.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS106S1000000_8 aLambdaS106S1000000_8) {
        TableStorageIns tableStorageIns = TableStorageIns.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS106S1000000_8 aLambdaS106S1000000_8) {
        C384910EwI.LIZIZ.LJ("OperationPageALogger", aLambdaS106S1000000_8.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS106S1000000_8 aLambdaS106S1000000_8) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local update, onRemoveFollower, ");
        sb.append(aLambdaS106S1000000_8.s0);
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
        TableStorageIns tableStorageIns = TableStorageIns.LIZ;
        InterfaceC379550Ene<BasicUserModel, C381400Eqd> interfaceC379550EneLIZ = tableStorageIns.LIZ();
        C381400Eqd c381400Eqd = (C381400Eqd) interfaceC379550EneLIZ.LJI().query(aLambdaS106S1000000_8.s0);
        if (c381400Eqd != null) {
            if (c381400Eqd.LJIIJ == 2) {
                c381400Eqd.LJIIJ = 1;
            }
            c381400Eqd.LJIIJJI = 0;
            interfaceC379550EneLIZ.LIZJ("remove_fans").LIZ(CollectionsKt__CollectionsJVMKt.listOf(c381400Eqd));
        }
        InterfaceC379550Ene<CloseFriendModel, C381420Eqf> interfaceC379550EneLIZLLL = tableStorageIns.LIZLLL();
        C381420Eqf c381420Eqf = (C381420Eqf) interfaceC379550EneLIZLLL.LJI().query(aLambdaS106S1000000_8.s0);
        if (c381420Eqf != null) {
            int i2 = c381420Eqf.LJ;
            if (i2 != 2) {
                if (i2 != 3) {
                    i = i2;
                } else {
                    i = 1;
                }
            } else {
                i = 0;
            }
            c381420Eqf.LJ = i;
            if (i2 != i) {
                interfaceC379550EneLIZLLL.LIZJ("remove_fans").LIZ(CollectionsKt__CollectionsJVMKt.listOf(c381420Eqf));
            }
        }
        InterfaceC379550Ene<BasicUserV2Model, C381410Eqe> interfaceC379550EneLIZIZ = tableStorageIns.LIZIZ();
        C381410Eqe c381410Eqe = (C381410Eqe) interfaceC379550EneLIZIZ.LJI().query(aLambdaS106S1000000_8.s0);
        if (c381410Eqe != null) {
            if (c381410Eqe.LJIIJ == 2) {
                c381410Eqe.LJIIJ = 1;
            }
            c381410Eqe.LJIIJJI = 0;
            interfaceC379550EneLIZIZ.LIZJ("remove_fans").LIZ(CollectionsKt__CollectionsJVMKt.listOf(c381410Eqe));
        }
        UCUserRelationStatusLocalUpdateService.LJIILJJIL("remove_fans", null, aLambdaS106S1000000_8.s0, true);
        UCUserRelationStatusLocalUpdateService.LJII(aLambdaS106S1000000_8.s0, "remove_fans");
        InterfaceC379550Ene<FriendModel, C380470Ep8> interfaceC379550EneLJI = tableStorageIns.LJI();
        String str = aLambdaS106S1000000_8.s0;
        if (interfaceC379550EneLJI.LJI().query(str) != null) {
            interfaceC379550EneLJI.LIZJ("remove_fans").LJI(CollectionsKt__CollectionsJVMKt.listOf(str), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1000000_8(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
