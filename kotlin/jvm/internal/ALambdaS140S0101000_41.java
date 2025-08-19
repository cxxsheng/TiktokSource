package kotlin.jvm.internal;

import X.AnonymousClass0356;
import X.AnonymousClass1562;
import X.C159Q;
import X.C15AA;
import X.C15AZ;
import X.C1745020vOz;
import X.C1857550yKU;
import X.C20460614v3;
import X.C20461414vB;
import X.C20461814vF;
import X.C20462914vQ;
import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeContentUILogic;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class ALambdaS140S0101000_41 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS140S0101000_41 aLambdaS140S0101000_41, Object obj) {
        C20462914vQ build = (C20462914vQ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZLLL = (Function0) aLambdaS140S0101000_41.l0;
        build.LJFF = aLambdaS140S0101000_41.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS140S0101000_41 aLambdaS140S0101000_41, Object obj) {
        C20462914vQ build = (C20462914vQ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZLLL = (Function0) aLambdaS140S0101000_41.l0;
        build.LJFF = aLambdaS140S0101000_41.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS140S0101000_41 aLambdaS140S0101000_41, Object obj) {
        C15AZ setState = (C15AZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = (List) aLambdaS140S0101000_41.l0;
        int i = aLambdaS140S0101000_41.i1;
        setState.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        return new C15AZ(list, i, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS140S0101000_41 aLambdaS140S0101000_41, Object obj) {
        C15AZ setState = (C15AZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = (List) aLambdaS140S0101000_41.l0;
        int i = aLambdaS140S0101000_41.i1;
        setState.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        return new C15AZ(list, i, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS140S0101000_41 aLambdaS140S0101000_41, Object obj) {
        boolean z;
        boolean z2;
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z3 = false;
        if (aLambdaS140S0101000_41.i1 == 0) {
            z = true;
        } else {
            z = false;
        }
        NoticeResponse noticeResponse = (NoticeResponse) aLambdaS140S0101000_41.l0;
        if (noticeResponse.disturb == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (noticeResponse.pinned == 1) {
            z3 = true;
        }
        return C15AA.LIZ(setState, null, null, null, Boolean.valueOf(z3), Boolean.valueOf(z2), null, z, 0, false, 423);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS140S0101000_41 aLambdaS140S0101000_41, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        IMModuleTag iMModuleTag = IMModuleTag.ERROR;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = "NoticeApiManager.fetchNotice error";
        }
        Intrinsics.checkNotNull(message);
        IMLog2.LIZJ(iMModuleTag, message);
        if (((GeneralNoticeContentUILogic) aLambdaS140S0101000_41.l0).getMListQueryType() == 4) {
            ((GeneralNoticeContentUILogic) aLambdaS140S0101000_41.l0).setState(AFLambdaS399S0000000_41.get$arr$(60));
        } else if (((GeneralNoticeContentUILogic) aLambdaS140S0101000_41.l0).getMListQueryType() == 1) {
            ((GeneralNoticeContentUILogic) aLambdaS140S0101000_41.l0).setState(AFLambdaS399S0000000_41.get$arr$(61));
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getSocialNotice().LJIILJJIL(aLambdaS140S0101000_41.i1, platformAbility.getNetwork().LJ(((GeneralNoticeContentUILogic) aLambdaS140S0101000_41.l0).generalNoticeParams.LJIILJJIL, th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS140S0101000_41 aLambdaS140S0101000_41, Object obj) {
        String str;
        List<Integer> listLJ;
        C20461814vF c20461814vF = (C20461814vF) obj;
        if (c20461814vF.LIZJ() == 0 && (c20461814vF.LJ() == null || (listLJ = c20461814vF.LJ()) == null || listLJ.isEmpty())) {
            int i = AnonymousClass0356.LIZ;
            if (C20461414vB.LIZLLL == null || (str = C20461414vB.LIZ) == null || !Intrinsics.areEqual(str, C1857550yKU.LIZIZ())) {
                C20461414vB.LIZ = C1857550yKU.LIZIZ();
                C20461414vB.LIZIZ();
            }
            Map<Integer, Long> map = C20461414vB.LIZLLL;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurrentNoticeMap");
                map = null;
            }
            Long l = map.get(Integer.valueOf(i));
            if (l != null && l.longValue() > 0) {
                C20461414vB.LIZLLL(i, 0L);
            }
            NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
            C20460614v3.LIZ(aLambdaS140S0101000_41.i1);
            AnonymousClass1562.LIZ.LJFF();
        } else {
            Context context = (Context) aLambdaS140S0101000_41.l0;
            C1745020vOz.LIZJ(context, context.getString(R.string.__res_0x7f110b3f), 12);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0101000_41(int i, NoticeResponse noticeResponse, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = noticeResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0101000_41(int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0101000_41(List list, List<C159Q> list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.i1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0101000_41(Function0 function0, Function0<Unit> function02, int i) {
        super(1);
        this.$t = i;
        this.l0 = function0;
        this.i1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0101000_41(GeneralNoticeContentUILogic generalNoticeContentUILogic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = generalNoticeContentUILogic;
        this.i1 = i;
    }
}
