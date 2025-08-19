package kotlin.jvm.internal;

import X.C20136713ju;
import X.C20193613t5;
import X.InterfaceC893803Un;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS46S0010000_40 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0010000_40(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0010000_40 aLambdaS46S0010000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onBuffering();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0010000_40 aLambdaS46S0010000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJZZIII(aLambdaS46S0010000_40.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS46S0010000_40 aLambdaS46S0010000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.LJ(aLambdaS46S0010000_40.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S0010000_40 aLambdaS46S0010000_40, Object obj) {
        int followingCount;
        C20136713ju c20136713ju = (C20136713ju) obj;
        if (!c20136713ju.LIZLLL()) {
            if (aLambdaS46S0010000_40.z0) {
                Lazy lazy = FollowFeedIndicatorReporter.LIZ;
                FollowFeedIndicatorReporter.LIZLLL = c20136713ju.LIZ();
            } else {
                Lazy lazy2 = FollowFeedIndicatorReporter.LIZ;
                boolean zLIZ = c20136713ju.LIZ();
                String strLIZIZ = c20136713ju.LIZIZ();
                int iLIZJ = c20136713ju.LIZJ();
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null) {
                    followingCount = curUser.getFollowingCount();
                } else {
                    followingCount = 0;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                eventMapBuilderNewBuilder.appendParam("sort_has_more", Boolean.valueOf(zLIZ));
                eventMapBuilderNewBuilder.appendParam("pre_sort_has_more", Boolean.valueOf(FollowFeedIndicatorReporter.LIZLLL));
                eventMapBuilderNewBuilder.appendParam("items_id", strLIZIZ);
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, iLIZJ);
                eventMapBuilderNewBuilder.appendParam("following_count", followingCount);
                eventMapBuilderNewBuilder.appendParam("interval_time", System.currentTimeMillis() - FollowFeedIndicatorReporter.LIZJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("has_more_sort", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter", "com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter", "mobHasMoreSortFeed", "(ZLjava/lang/String;I)V", "0");
            }
        }
        return Unit.INSTANCE;
    }
}
