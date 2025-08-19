package kotlin.jvm.internal;

import X.C1DCK;
import X.C1DCN;
import X.C1DCO;
import X.C1DCP;
import X.C1DCR;
import X.C821320W3r;
import X.C821330W3s;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS53S0301000_48 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S0301000_48 aLambdaS53S0301000_48, Object obj) {
        String strStackTraceToString;
        Throwable th = (Throwable) obj;
        C1DCP c1dcp = (C1DCP) aLambdaS53S0301000_48.l2;
        Intrinsics.checkNotNull(th);
        int i = aLambdaS53S0301000_48.i3;
        C1DCO c1dco = (C1DCO) aLambdaS53S0301000_48.l1;
        C1DCO c1dco2 = (C1DCO) aLambdaS53S0301000_48.l0;
        c1dcp.getClass();
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_panel_data_request_result", 0, "follower_list");
        c821320W3r.LJ = -1;
        if (th != null) {
            strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(th);
        } else {
            strStackTraceToString = null;
        }
        c821320W3r.LJFF = strStackTraceToString;
        privacyPermissionService.LJJIFFI(new C821330W3s(c821320W3r));
        C1DCK.LIZ(C1DCN.LIZ(i, c1dco, c1dco2, new ALambdaS932S0100000_48(th, 330)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S0301000_48 aLambdaS53S0301000_48, Object obj) {
        FamiliarUserList familiarUserList = (FamiliarUserList) obj;
        if (familiarUserList.status_code == 0) {
            C1DCK.LIZIZ(C1DCN.LIZ(aLambdaS53S0301000_48.i3, (C1DCO) aLambdaS53S0301000_48.l1, (C1DCO) aLambdaS53S0301000_48.l0, new ALambdaS932S0100000_48(familiarUserList, 332)));
            ((C1DCR) aLambdaS53S0301000_48.l2).LIZIZ = familiarUserList.getCursor();
            ((C1DCR) aLambdaS53S0301000_48.l2).getClass();
            PrivacyPermissionService.LIZIZ.LJJIFFI(new C821330W3s(new C821320W3r("awe_privacy_panel_data_request_result", 1, "friends_list")));
        } else {
            C1DCK.LIZ(C1DCN.LIZ(aLambdaS53S0301000_48.i3, (C1DCO) aLambdaS53S0301000_48.l1, (C1DCO) aLambdaS53S0301000_48.l0, new ALambdaS932S0100000_48(familiarUserList, 333)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S0301000_48 aLambdaS53S0301000_48, Object obj) {
        String str;
        FollowerItemList followerItemList = (FollowerItemList) obj;
        if (followerItemList.status_code == 0) {
            C1DCP c1dcp = (C1DCP) aLambdaS53S0301000_48.l2;
            Intrinsics.checkNotNull(followerItemList);
            int i = aLambdaS53S0301000_48.i3;
            C1DCO c1dco = (C1DCO) aLambdaS53S0301000_48.l1;
            C1DCO c1dco2 = (C1DCO) aLambdaS53S0301000_48.l0;
            c1dcp.getClass();
            C1DCK.LIZIZ(C1DCN.LIZ(i, c1dco, c1dco2, new ALambdaS112S0110000_48((List) followerItemList.getItems(), (List<User>) followerItemList.isHasMore(), true)));
            c1dcp.LIZJ = followerItemList.getOffset();
            c1dcp.LIZLLL = followerItemList.LJJZZI();
            c1dcp.LIZIZ = followerItemList.getMinTime();
            c1dcp.LJ = followerItemList.LJJZ();
            PrivacyPermissionService.LIZIZ.LJJIFFI(new C821330W3s(new C821320W3r("awe_privacy_panel_data_request_result", 1, "follower_list")));
        } else {
            C1DCP c1dcp2 = (C1DCP) aLambdaS53S0301000_48.l2;
            Intrinsics.checkNotNull(followerItemList);
            int i2 = aLambdaS53S0301000_48.i3;
            C1DCO c1dco3 = (C1DCO) aLambdaS53S0301000_48.l1;
            C1DCO c1dco4 = (C1DCO) aLambdaS53S0301000_48.l0;
            c1dcp2.getClass();
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            C821320W3r c821320W3r = new C821320W3r("awe_privacy_panel_data_request_result", 0, "follower_list");
            c821320W3r.LJ = followerItemList.status_code;
            BaseResponse.ServerTimeExtra serverTimeExtra = followerItemList.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            c821320W3r.LJFF = str;
            privacyPermissionService.LJJIFFI(new C821330W3s(c821320W3r));
            C1DCK.LIZ(C1DCN.LIZ(i2, c1dco3, c1dco4, new ALambdaS932S0100000_48(followerItemList, 331)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS53S0301000_48(C1DCP c1dcp, C1DCP c1dcp2, int i, C1DCO<User> c1dco, C1DCO<User> c1dco2) {
        super(1);
        this.$t = c1dco2;
        this.l2 = c1dcp;
        this.i3 = c1dcp2;
        this.l1 = i;
        this.l0 = c1dco;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS53S0301000_48(int i, int i2, C1DCO<User> c1dco, C1DCO<User> c1dco2, C1DCR c1dcr) {
        super(1);
        this.$t = c1dcr;
        this.i3 = i;
        this.l1 = i2;
        this.l0 = c1dco;
        this.l2 = c1dco2;
    }
}
