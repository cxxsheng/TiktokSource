package kotlin.jvm.internal;

import android.content.DialogInterface;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowBackGuideParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.FollowRequestIntensifyManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes33.dex */
public class ALambdaS89S2100000_38 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S2100000_38 aLambdaS89S2100000_38, Object obj, Object obj2) {
        String uid;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        FollowRequestIntensifyManager followRequestIntensifyManager = FollowRequestIntensifyManager.LIZ;
        String str = aLambdaS89S2100000_38.s1;
        String str2 = aLambdaS89S2100000_38.s0;
        User userLJ = ((FollowBackGuideParams) aLambdaS89S2100000_38.l2).LJ();
        if (userLJ != null) {
            uid = userLJ.getUid();
        } else {
            uid = null;
        }
        followRequestIntensifyManager.getClass();
        FollowRequestIntensifyManager.LIZ("secret_follow_back_popup", "reject", str, str2, uid);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S2100000_38 aLambdaS89S2100000_38, Object obj, Object obj2) {
        String uid;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Function0<Unit> function0LIZ = ((FollowBackGuideParams) aLambdaS89S2100000_38.l2).LIZ();
        if (function0LIZ != null) {
            function0LIZ.invoke();
        }
        FollowUserEvent followUserEvent = new FollowUserEvent("follow");
        followUserEvent.LIZJ = aLambdaS89S2100000_38.s0;
        followUserEvent.LJJLI = aLambdaS89S2100000_38.s1;
        User userLJ = ((FollowBackGuideParams) aLambdaS89S2100000_38.l2).LJ();
        String uid2 = null;
        if (userLJ != null) {
            uid = userLJ.getUid();
        } else {
            uid = null;
        }
        followUserEvent.LJJJLL = uid;
        followUserEvent.LLFII = uid;
        followUserEvent.LJJZ = "mutual";
        followUserEvent.LJJJJZI = "secret_follow_back_popup";
        followUserEvent.post();
        FollowRequestIntensifyManager followRequestIntensifyManager = FollowRequestIntensifyManager.LIZ;
        String str = aLambdaS89S2100000_38.s1;
        String str2 = aLambdaS89S2100000_38.s0;
        User userLJ2 = ((FollowBackGuideParams) aLambdaS89S2100000_38.l2).LJ();
        if (userLJ2 != null) {
            uid2 = userLJ2.getUid();
        }
        followRequestIntensifyManager.getClass();
        FollowRequestIntensifyManager.LIZ("secret_follow_back_popup", "click", str, str2, uid2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S2100000_38(FollowBackGuideParams followBackGuideParams, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = followBackGuideParams;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S2100000_38(String str, String str2, FollowBackGuideParams followBackGuideParams, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = followBackGuideParams;
    }
}
