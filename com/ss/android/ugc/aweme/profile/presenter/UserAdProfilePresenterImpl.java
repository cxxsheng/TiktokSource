package com.ss.android.ugc.aweme.profile.presenter;

import X.C108Q;
import X.C19385310m0;
import X.C19385510m2;
import X.InterfaceC19385710m4;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserAdProfilePresenterImpl implements IUserAdProfilePresenter {
    public static volatile UserAdProfilePresenterImpl LIZIZ;
    public final C19385310m0 LIZ = new C19385310m0();

    public static UserAdProfilePresenterImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (UserAdProfilePresenterImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UserAdProfilePresenterImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.presenter.IUserAdProfilePresenter
    public final void LIZ(String str, String str2, final InterfaceC19385710m4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.sendRequest(new C19385510m2(str, str2));
        this.LIZ.LJJ(new C108Q() { // from class: X.10m3
            @Override // X.C108Q
            public final void onAllUpdateFinish(boolean z) {
            }

            @Override // X.C108Q
            public final void onHitIllegalMsg(String toast, boolean z) {
                Intrinsics.checkNotNullParameter(toast, "toast");
            }

            @Override // X.C108Q
            public final void onUserUpdateFailed(Exception e, int i) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C108Q
            public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
                Intrinsics.checkNotNullParameter(toast, "toast");
                if (user == null) {
                    return;
                }
                listener.LIZ(C10RI.LJIIIZ(user), user);
            }
        });
    }
}
