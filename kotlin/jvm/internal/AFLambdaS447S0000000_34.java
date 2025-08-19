package kotlin.jvm.internal;

import X.AbstractC1721230umc;
import X.C0FQ7;
import X.C0MKN;
import X.C0MM5;
import X.C0MM7;
import X.C0MWL;
import X.C0MWM;
import X.C0MWT;
import X.C1703660uKH;
import X.C1703780uKT;
import X.C1703800uKV;
import X.C1703810uKW;
import X.C1703820uKX;
import X.C1703830uKY;
import X.C1703840uKZ;
import X.C1703850uKa;
import X.C1703870uKc;
import X.C1703880uKd;
import X.C1703890uKe;
import X.C1703900uKf;
import X.C1703980uKn;
import X.C1703990uKo;
import X.C1704040uKt;
import X.C1704050uKu;
import X.C1704130uL2;
import X.C1704220uLB;
import X.C1704260uLF;
import X.C1704310uLK;
import X.C1704460uLZ;
import X.C1704670uLu;
import X.C1704680uLv;
import X.C1704690uLw;
import X.C1704700uLx;
import X.C1704710uLy;
import X.C1704720uLz;
import X.C1705070uMY;
import X.C1705100uMb;
import X.C1705190uMk;
import X.C1705200uMl;
import X.C1717490uga;
import X.C1721370umq;
import X.C1733210v5w;
import X.C1755030vf8;
import X.C1755080vfD;
import X.C1755100vfF;
import X.C20553215Nv;
import X.C575180MaP;
import X.C575220MaT;
import X.C577040MdP;
import X.C579170Mgq;
import X.InterfaceC1719600ujz;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterChatFromVideoCommentLinkContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardWithFixedHeightContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.customerservice.EnterpriseIMConnectionContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.product.ProductListContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLiveSubscriptionModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.TagType;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AFLambdaS447S0000000_34 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(82);
    public final int $t;

    public static AFLambdaS447S0000000_34 get$arr$(int i) {
        AFLambdaS447S0000000_34 aFLambdaS447S0000000_34 = (AFLambdaS447S0000000_34) arr$.get(i);
        if (aFLambdaS447S0000000_34 != null) {
            return aFLambdaS447S0000000_34;
        }
        arr$.compareAndSet(i, null, new AFLambdaS447S0000000_34(i));
        return (AFLambdaS447S0000000_34) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS447S0000000_34(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        C1717490uga pre = (C1717490uga) obj;
        C1717490uga next = (C1717490uga) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703880uKd(msg);
        }
        return C1703880uKd.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703870uKc(msg);
        }
        return C1703870uKc.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703870uKc(msg);
        }
        return C1703870uKc.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703810uKW(msg);
        }
        return C1703810uKW.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703810uKW(msg);
        }
        return C1703810uKW.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703830uKY(msg);
        }
        return C1703830uKY.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703830uKY(msg);
        }
        return C1703830uKY.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703890uKe(msg);
        }
        return C1703890uKe.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703890uKe(msg);
        }
        return C1703890uKe.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703900uKf(msg);
        }
        return C1703900uKf.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703900uKf(msg);
        }
        return C1703900uKf.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703880uKd(msg);
        }
        return C1703880uKd.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C579170Mgq(msg);
        }
        return C579170Mgq.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MWL(msg);
        }
        return C0MWL.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MWL(msg);
        }
        return C0MWL.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MKN(msg);
        }
        return C0MKN.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MKN(msg);
        }
        return C0MKN.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C575180MaP(msg);
        }
        return C575180MaP.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C575180MaP(msg);
        }
        return C575180MaP.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MWM(msg);
        }
        return C0MWM.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MWM(msg);
        }
        return C0MWM.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703660uKH(msg);
        }
        return C1703660uKH.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703660uKH(msg);
        }
        return C1703660uKH.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705070uMY(msg);
        }
        return C1705070uMY.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705070uMY(msg);
        }
        return C1705070uMY.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705100uMb(msg);
        }
        return C1705100uMb.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705100uMb(msg);
        }
        return C1705100uMb.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C575220MaT(msg);
        }
        return C575220MaT.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C575220MaT(msg);
        }
        return C575220MaT.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C579170Mgq(msg);
        }
        return C579170Mgq.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1733210v5w(msg);
        }
        return C1733210v5w.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704710uLy(msg);
        }
        return C1704710uLy.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704710uLy(msg);
        }
        return C1704710uLy.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704460uLZ(msg);
        }
        return C1704460uLZ.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704460uLZ(msg);
        }
        return C1704460uLZ.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703800uKV(msg);
        }
        return C1703800uKV.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703800uKV(msg);
        }
        return C1703800uKV.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703820uKX(msg);
        }
        return C1703820uKX.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704670uLu(msg);
        }
        return C1704670uLu.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        return Integer.valueOf(((InterfaceC1719600ujz) obj).getPriority() - ((InterfaceC1719600ujz) obj2).getPriority());
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703820uKX(msg);
        }
        return C1703820uKX.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        final Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C577040MdP<EnterpriseIMConnectionContent>(msg) { // from class: X.0uKt
                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final int LJIIIIZZ() {
                    return 3;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final CellInteract LJI(InjectionAware injectionAware) {
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
                        return new C1704090uKy(injectionAware, this);
                    }
                    return LJFF(injectionAware);
                }
            };
        }
        return C1704040uKt.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        final Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C577040MdP<EnterpriseImageCardContent>(msg) { // from class: X.0uL2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final CellInteract LJI(InjectionAware injectionAware) {
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
                        return new C1704120uL1(injectionAware, this);
                    }
                    return LJFF(injectionAware);
                }
            };
        }
        return C1704130uL2.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        final Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C577040MdP<EnterpriseCustomizedCardWithFixedHeightContent>(msg) { // from class: X.0uLK
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final CellInteract LJI(InjectionAware injectionAware) {
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
                        return new C1704300uLJ(injectionAware, this);
                    }
                    return LJFF(injectionAware);
                }
            };
        }
        return C1704310uLK.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        final Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C577040MdP<EnterpriseCustomizedCardContent>(msg) { // from class: X.0uKu
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final CellInteract LJI(InjectionAware injectionAware) {
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
                        return new C1704060uKv(injectionAware, this);
                    }
                    return LJFF(injectionAware);
                }
            };
        }
        return C1704050uKu.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        final Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C577040MdP<ProductListContent>(msg) { // from class: X.0uLF
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final CellInteract LJI(InjectionAware injectionAware) {
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
                        return new C1704240uLD(injectionAware, this);
                    }
                    return LJFF(injectionAware);
                }
            };
        }
        return C1704260uLF.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        final Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C577040MdP<EnterChatFromVideoCommentLinkContent>(msg) { // from class: X.0uLB
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final CellInteract LJI(InjectionAware injectionAware) {
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
                        return new C1704210uLA(injectionAware, this);
                    }
                    return LJFF(injectionAware);
                }
            };
        }
        return C1704220uLB.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        final Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C577040MdP<FeedLiveShareContent>(msg) { // from class: X.0uKT
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
                public final CellInteract LJI(InjectionAware injectionAware) {
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
                        return new C1703530uK4(injectionAware, this);
                    }
                    return LJFF(injectionAware);
                }
            };
        }
        return C1703780uKT.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704670uLu(msg);
        }
        return C1704670uLu.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704720uLz(msg);
        }
        return C1704720uLz.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C1755080vfD(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704720uLz(msg);
        }
        return C1704720uLz.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704680uLv(msg);
        }
        return C1704680uLv.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704680uLv(msg);
        }
        return C1704680uLv.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704690uLw(msg);
        }
        return C1704690uLw.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704690uLw(msg);
        }
        return C1704690uLw.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704700uLx(msg);
        }
        return C1704700uLx.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1704700uLx(msg);
        }
        return C1704700uLx.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1733210v5w(msg);
        }
        return C1733210v5w.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MWT(msg);
        }
        return C0MWT.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MWT(msg);
        }
        return C0MWT.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C1755100vfF(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705190uMk(msg);
        }
        return C1705190uMk.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705190uMk(msg);
        }
        return C1705190uMk.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MM7(msg);
        }
        return C0MM7.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MM7(msg);
        }
        return C0MM7.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705200uMl(msg);
        }
        return C1705200uMl.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1705200uMl(msg);
        }
        return C1705200uMl.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MM5(msg);
        }
        return C0MM5.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C0MM5(msg);
        }
        return C0MM5.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703990uKo(msg);
        }
        return C1703990uKo.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703980uKn(msg);
        }
        return C1703980uKn.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C1755030vf8(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703840uKZ(msg);
        }
        return C1703840uKZ.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        Message msg = (Message) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            return new C1703850uKa(msg);
        }
        return C1703850uKa.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        Object objLJIL = C20553215Nv.LIZIZ.LJIL();
        if (objLJIL instanceof Block) {
            return (Block) objLJIL;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        boolean z;
        AbstractC1721230umc old = (AbstractC1721230umc) obj;
        AbstractC1721230umc abstractC1721230umc = (AbstractC1721230umc) obj2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(abstractC1721230umc, "new");
        if (old.LIZJ() == abstractC1721230umc.LIZJ() && old.LIZ() == abstractC1721230umc.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        boolean z;
        C1721370umq left = (C1721370umq) obj;
        C1721370umq right = (C1721370umq) obj2;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        if (Intrinsics.areEqual(left.a, right.a) && Intrinsics.areEqual(left.b, right.b) && left.e == right.e) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS447S0000000_34 aFLambdaS447S0000000_34, Object obj, Object obj2) {
        BaseMemberTagModel model = (BaseMemberTagModel) obj;
        Map userTagMap = (Map) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(userTagMap, "userTagMap");
        if (model instanceof GroupMemberActiveTagModel) {
            userTagMap.put(Integer.valueOf(TagType.Active.getValue()), model);
        } else if (model instanceof GroupMemberClubTagModel) {
            userTagMap.put(Integer.valueOf(TagType.Club.getValue()), model);
        } else if (model instanceof GroupMemberLiveSubscriptionModel) {
            userTagMap.put(Integer.valueOf(TagType.Subscription.getValue()), model);
        } else if (model instanceof GroupMemberFansValueTagModel) {
            userTagMap.put(Integer.valueOf(TagType.FansValue.getValue()), model);
        }
        return Unit.INSTANCE;
    }
}
