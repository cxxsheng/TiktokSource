package com.ss.android.ugc.aweme.closefriends.relation.refactor;

import X.C382220Erx;
import X.C382230Ery;
import X.C382480EsN;
import X.InterfaceC19368610jJ;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsRefactorCompactObserver implements InterfaceC19368610jJ {
    public final String LIZ;

    public CloseFriendsRefactorCompactObserver(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
    }

    @Override // X.InterfaceC19368610jJ
    public final Disposable e3(LifecycleOwner lifecycleOwner, Observer<C382480EsN> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C382220Erx c382220ErxLIZ = C382230Ery.LIZ(new ALambdaS922S0100000_38(lifecycleOwner, 208));
        CloseFriendsDataService closeFriendsDataService = CloseFriendsDataService.INSTANCE;
        CloseFriendModel closeFriendModelLIZLLL = closeFriendsDataService.LIZLLL(this.LIZ);
        if (closeFriendModelLIZLLL != null) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS563S0200000_38((Observer) observer, (Observer<C382480EsN>) closeFriendModelLIZLLL, (CloseFriendModel) 12));
        }
        return closeFriendsDataService.LIZJ(c382220ErxLIZ, new ALambdaS511S0200000_38(this, (CloseFriendsRefactorCompactObserver) observer, (Observer<C382480EsN>) 16));
    }
}
