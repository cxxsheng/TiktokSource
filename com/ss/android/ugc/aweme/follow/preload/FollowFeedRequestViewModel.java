package com.ss.android.ugc.aweme.follow.preload;

import X.AbstractC21647719h2;
import X.C20192613sv;
import X.C20221313xY;
import X.C20222613xl;
import X.C2397141Ilx;
import X.C565630M0g;
import X.C782040UfH;
import X.C782140UfR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.follow.gson.GsonGetter;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedRequestViewModel extends ViewModel {
    public static boolean g;
    public static final FollowFeedModelV2 h = new FollowFeedModelV2();
    public float c;
    public boolean d;
    public final C20222613xl f;
    public final String a = "FollowFeedRequestViewModel";
    public boolean b = true;
    public String e = "";

    public FollowFeedRequestViewModel() {
        C20222613xl c20222613xl = new C20222613xl();
        c20222613xl.bindModel(new FollowFeedModelV2());
        this.f = c20222613xl;
    }

    public final void Zk1(FragmentActivity activity) {
        FpsMonitorFactory.Companion.create("cold_start_follow_feed").LJIIIIZZ(PageSessionHandleDelay.DEFAULT);
        int i = 1;
        g = true;
        Lazy lazy = GsonGetter.LIZ;
        Observable.create(C20221313xY.LIZ).subscribeOn(Schedulers.newThread()).subscribe();
        String str = C782140UfR.LIZ(activity).a;
        String str2 = C782140UfR.LIZ(activity).b;
        C20192613sv c20192613svLIZ = C782140UfR.LIZ(activity);
        String value = C782140UfR.LIZ(activity).b;
        c20192613svLIZ.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c20192613svLIZ.a = value;
        String str3 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startOptFeed beginRecord current page= ");
        sb.append(str2);
        sb.append(" currentPrePage = ");
        sb.append(str);
        CrashlyticsWrapper.log(str3, StringBuilderCache.release(sb));
        if (AccountProxyService.userService().isLogin() && !HtsFollowTwoColumnsAb.LIZ()) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C20222613xl c20222613xl = this.f;
            boolean z = C782040UfH.LIZ(activity).a;
            c20222613xl.LJJLIIIJ(activity, false, true, "", z ? 1 : 0, RefreshTrigger.DEFAULT, true, true);
        }
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        if (!abstractC21647719h2LIZ.Vl1()) {
            if (abstractC21647719h2LIZ.Wl1()) {
                i = 4;
            } else if (abstractC21647719h2LIZ.Ul1()) {
                i = 2;
            } else {
                i = 0;
            }
        }
        String str4 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheDouyinFollowDotInfo() dotType: ");
        sb2.append(i);
        CrashlyticsWrapper.log(str4, StringBuilderCache.release(sb2));
        C2397141Ilx.LIZIZ.LJJIII().LJJIFFI(i);
    }

    public final void Yk1(String insertAidStr, List<Long> roomList) {
        Intrinsics.checkNotNullParameter(insertAidStr, "insertAidStr");
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(insertAidStr);
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(roomList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(327), 30, null));
        this.e = StringBuilderCache.release(sb);
    }
}
