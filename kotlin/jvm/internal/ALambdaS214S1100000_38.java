package kotlin.jvm.internal;

import X.C10ZA;
import X.C19315010af;
import X.C2242281Cil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.common.LengthLimitTextWatcher;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestPresenter;
import com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class ALambdaS214S1100000_38 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS214S1100000_38 aLambdaS214S1100000_38) {
        C19315010af.LIZJ(aLambdaS214S1100000_38.s0, ((User) aLambdaS214S1100000_38.l1).getUid(), "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS214S1100000_38 aLambdaS214S1100000_38) {
        C19315010af.LIZJ(aLambdaS214S1100000_38.s0, ((User) aLambdaS214S1100000_38.l1).getUid(), "impression");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS214S1100000_38 aLambdaS214S1100000_38) {
        C10ZA c10za = (C10ZA) aLambdaS214S1100000_38.l1;
        String str = aLambdaS214S1100000_38.s0;
        c10za.getClass();
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS214S1100000_38 aLambdaS214S1100000_38) {
        C10ZA c10za = (C10ZA) aLambdaS214S1100000_38.l1;
        String str = aLambdaS214S1100000_38.s0;
        c10za.getClass();
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS214S1100000_38 aLambdaS214S1100000_38) {
        LengthLimitTextWatcher lengthLimitTextWatcher = (LengthLimitTextWatcher) aLambdaS214S1100000_38.l1;
        String strSubstring = aLambdaS214S1100000_38.s0;
        int i = lengthLimitTextWatcher.b;
        lengthLimitTextWatcher.getClass();
        int length = strSubstring.length();
        while (length > i) {
            strSubstring = strSubstring.substring(0, strSubstring.offsetByCodePoints(0, strSubstring.codePointCount(0, strSubstring.length()) - 1));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            length = strSubstring.length();
        }
        return strSubstring;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS214S1100000_38 aLambdaS214S1100000_38) {
        String nid;
        String uid;
        String from;
        User user;
        FollowRequestPresenter followRequestPresenter = ((FansHolder) aLambdaS214S1100000_38.l1).f12730O;
        Object[] objArr = new Object[3];
        objArr[0] = 1;
        BaseNotice baseNotice = ((FansHolder) aLambdaS214S1100000_38.l1).S;
        String fromPre = null;
        if (baseNotice == null || (nid = baseNotice.getNid()) == null) {
            nid = "";
        }
        objArr[1] = nid;
        objArr[2] = 1;
        followRequestPresenter.sendRequest(objArr);
        FollowNotice followNotice = ((FansHolder) aLambdaS214S1100000_38.l1).P;
        if (followNotice != null && (user = followNotice.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        FansHolder fansHolder = (FansHolder) aLambdaS214S1100000_38.l1;
        String str = fansHolder.o;
        String str2 = (String) fansHolder.F.getValue();
        String str3 = aLambdaS214S1100000_38.s0;
        FollowNotice followNotice2 = ((FansHolder) aLambdaS214S1100000_38.l1).P;
        if (followNotice2 != null) {
            from = followNotice2.getFrom();
        } else {
            from = null;
        }
        FollowNotice followNotice3 = ((FansHolder) aLambdaS214S1100000_38.l1).P;
        if (followNotice3 != null) {
            fromPre = followNotice3.getFromPre();
        }
        C2242281Cil.LJFF(1, "message_fans", uid, str, str2, str3, from, fromPre, null, 256);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS214S1100000_38(String str, User user, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS214S1100000_38(LengthLimitTextWatcher lengthLimitTextWatcher, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lengthLimitTextWatcher;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS214S1100000_38(FansHolder fansHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = fansHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS214S1100000_38(C10ZA c10za, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c10za;
        this.s0 = str;
    }
}
