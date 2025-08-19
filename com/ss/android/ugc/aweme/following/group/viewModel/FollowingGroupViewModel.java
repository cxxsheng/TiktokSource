package com.ss.android.ugc.aweme.following.group.viewModel;

import X.AbstractC851310XLa;
import X.C0G0B;
import X.C0XL0;
import X.C1489270okU;
import X.C19343010fB;
import X.C556160Lkp;
import Y.AConsumerS107S0100000_20;
import androidx.lifecycle.ViewModel;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.group.QueryFollowingGroupListResponse;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS904S0100000_20;

/* loaded from: classes14.dex */
public final class FollowingGroupViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public Disposable c;
    public String a = "";
    public final NextLiveData<AbstractC851310XLa> b = new NextLiveData<>();
    public final C0XL0 d = new C0XL0(null);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static void al1(QueryFollowingGroupListResponse queryFollowingGroupListResponse) {
        C556160Lkp.LIZ.LJJJJJ();
        BasicUserService basicUserService = BasicUserService.LIZ;
        C19343010fB c19343010fB = SyncConfig.Companion;
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(BuildConfig.VERSION_CODE);
        c19343010fB.getClass();
        SyncConfig syncConfigLIZ = C19343010fB.LIZ(aFLambdaS396S0000000_38);
        List<FollowGroup> groups = queryFollowingGroupListResponse.getGroups();
        if (groups != null) {
            for (FollowGroup followGroup : groups) {
                if (followGroup.getUserList() != null) {
                    basicUserService.LJ(syncConfigLIZ, followGroup.getUserList());
                }
            }
        }
    }

    public final void Yk1(int i) {
        int i2;
        FollowingGroupApi.LIZ.getClass();
        FollowingGroupApi followingGroupApiLIZ = C1489270okU.LIZ();
        long j = this.d.LIZJ;
        if (i == 0) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        this.c = C0G0B.LIZ(followingGroupApiLIZ.queryFollowingGroupList(j, 20, i2, this.a, i, 1, 0)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 197), 32), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 198), 32), new Action() { // from class: X.0XLA
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 199), 32));
    }

    public final void Zk1(int i, int i2) {
        int i3;
        FollowingGroupApi.LIZ.getClass();
        FollowingGroupApi followingGroupApiLIZ = C1489270okU.LIZ();
        if (i == 0) {
            i3 = 6;
        } else {
            i3 = 5;
        }
        this.c = C0G0B.LIZ(followingGroupApiLIZ.queryFollowingGroupList(0L, 20, i3, this.a, i, 1, 0)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, CameraPositionSearchWaitTime.DEFAULT), 32), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 201), 32), new Action() { // from class: X.0XL9
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 202), 32));
    }
}
