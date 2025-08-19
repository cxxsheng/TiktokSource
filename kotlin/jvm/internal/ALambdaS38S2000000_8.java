package kotlin.jvm.internal;

import X.C378670EmE;
import X.C379750Eny;
import X.C381400Eqd;
import X.C381410Eqe;
import X.InterfaceC379550Ene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2Model;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS38S2000000_8 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S2000000_8 aLambdaS38S2000000_8) {
        Pair[] pairArr = new Pair[2];
        String str = aLambdaS38S2000000_8.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("msg_type", str);
        String str3 = aLambdaS38S2000000_8.s0;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("awe_type", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S2000000_8 aLambdaS38S2000000_8) {
        Pair[] pairArr = new Pair[2];
        String str = aLambdaS38S2000000_8.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("msg_type", str);
        String str3 = aLambdaS38S2000000_8.s0;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("awe_type", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S2000000_8 aLambdaS38S2000000_8) {
        Pair[] pairArr = new Pair[2];
        String str = aLambdaS38S2000000_8.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("msg_type", str);
        String str3 = aLambdaS38S2000000_8.s0;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("awe_type", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S2000000_8 aLambdaS38S2000000_8) {
        Pair[] pairArr = new Pair[2];
        String str = aLambdaS38S2000000_8.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("msg_type", str);
        String str3 = aLambdaS38S2000000_8.s0;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("awe_type", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S2000000_8 aLambdaS38S2000000_8) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data_reset, delete database, version ");
        sb.append(aLambdaS38S2000000_8.s0);
        sb.append(" -> ");
        sb.append(aLambdaS38S2000000_8.s1);
        UserCenterUtils.LJFF(StringBuilderCache.release(sb));
        C379750Eny.LIZ(AccountProxyService.userService().getCurUserId());
        for (UCTable uCTable : UCTable.values()) {
            C378670EmE.LJIIIIZZ(uCTable, "", "debug");
            C378670EmE.LJIIIZ(uCTable, 0L);
            C378670EmE.LJII(uCTable, 0L);
            C378670EmE.LJIIJ(uCTable, false);
        }
        C378670EmE.LJI("");
        String version = aLambdaS38S2000000_8.s1;
        Intrinsics.checkNotNullParameter(version, "version");
        C378670EmE.LIZ().storeString("delete_db_version", version);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS38S2000000_8 aLambdaS38S2000000_8) {
        TableStorageIns tableStorageIns = TableStorageIns.LIZ;
        InterfaceC379550Ene<BasicUserModel, C381400Eqd> interfaceC379550EneLIZ = tableStorageIns.LIZ();
        String str = aLambdaS38S2000000_8.s1;
        String str2 = aLambdaS38S2000000_8.s0;
        C381400Eqd c381400Eqd = (C381400Eqd) interfaceC379550EneLIZ.LJI().query(str);
        String str3 = "";
        if (c381400Eqd != null) {
            if (str2 == null) {
                str2 = "";
            }
            c381400Eqd.LJIIIZ = str2;
            interfaceC379550EneLIZ.LIZJ("modify_remark_name").LIZ(CollectionsKt__CollectionsJVMKt.listOf(c381400Eqd));
        }
        InterfaceC379550Ene<BasicUserV2Model, C381410Eqe> interfaceC379550EneLIZIZ = tableStorageIns.LIZIZ();
        String str4 = aLambdaS38S2000000_8.s1;
        String str5 = aLambdaS38S2000000_8.s0;
        C381410Eqe c381410Eqe = (C381410Eqe) interfaceC379550EneLIZIZ.LJI().query(str4);
        if (c381410Eqe != null) {
            if (str5 != null) {
                str3 = str5;
            }
            c381410Eqe.LJIIIZ = str3;
            interfaceC379550EneLIZIZ.LIZJ("modify_remark_name").LIZ(CollectionsKt__CollectionsJVMKt.listOf(c381410Eqe));
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS38S2000000_8(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto Lf;
                case 3: goto Lf;
                case 4: goto L5;
                case 5: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS38S2000000_8.<init>(java.lang.String, java.lang.String, int):void");
    }
}
