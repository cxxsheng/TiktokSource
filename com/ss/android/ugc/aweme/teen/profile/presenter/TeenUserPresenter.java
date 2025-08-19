package com.ss.android.ugc.aweme.teen.profile.presenter;

import X.AbstractC1515405pl;
import X.C0L5O;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserResponse;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TeenUserPresenter {
    public C0L5O LIZ;

    public TeenUserPresenter() {
    }

    public TeenUserPresenter(int i) {
    }

    public final void LIZ(final int i, HashMap map) {
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi.Companion.LIZ().postEditProfile(1, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<TeenUserResponse>() { // from class: X.0L5P
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZIZ((Exception) e, i);
            }

            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object obj) {
                TeenUserResponse t2 = (TeenUserResponse) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                int action = t2.getAction();
                String str = "";
                if (action != 1) {
                    if (action != 2) {
                        TeenUserSelf teenUserSelfLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                        if (teenUserSelfLJJLIIIJLJLI != null) {
                            teenUserSelfLJJLIIIJLJLI.setHasLogin(true);
                        }
                        TeenUserPresenter teenUserPresenter = this.a;
                        TeenUserSelf teenUserSelfLJJLIIIJLJLI2 = t2.LJJLIIIJLJLI();
                        int i2 = i;
                        String str2 = t2.status_msg;
                        teenUserPresenter.getClass();
                        if (teenUserSelfLJJLIIIJLJLI2 != null) {
                            if (i2 == 0 || i2 == 1 || i2 != 2) {
                            }
                            C1305620jyH.LIZIZ.updateCurrentUser(teenUserSelfLJJLIIIJLJLI2);
                            C0L5O c0l5o = teenUserPresenter.LIZ;
                            if (c0l5o != null) {
                                Intrinsics.checkNotNull(c0l5o);
                                c0l5o.onUserUpdateSuccess(C1314160kC3.LIZLLL(teenUserSelfLJJLIIIJLJLI2), i2, str2);
                                C0L5O c0l5o2 = teenUserPresenter.LIZ;
                                Intrinsics.checkNotNull(c0l5o2);
                                c0l5o2.onAllUpdateFinish(true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TeenUserPresenter teenUserPresenter2 = this.a;
                    String str3 = t2.status_msg;
                    if (str3 != null) {
                        str = str3;
                    }
                    C0L5O c0l5o3 = teenUserPresenter2.LIZ;
                    if (c0l5o3 != null) {
                        Intrinsics.checkNotNull(c0l5o3);
                        c0l5o3.onHitIllegalMsg(str, false);
                    }
                    this.a.LIZIZ(null, i);
                    return;
                }
                TeenUserPresenter teenUserPresenter3 = this.a;
                String str4 = t2.status_msg;
                if (str4 != null) {
                    str = str4;
                }
                C0L5O c0l5o4 = teenUserPresenter3.LIZ;
                if (c0l5o4 != null) {
                    Intrinsics.checkNotNull(c0l5o4);
                    c0l5o4.onHitIllegalMsg(str, true);
                }
                this.a.LIZIZ(null, i);
            }
        });
    }

    public final void LIZIZ(Exception exc, int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3 || i != 4) {
        }
        C0L5O c0l5o = this.LIZ;
        if (c0l5o != null && exc != null) {
            Intrinsics.checkNotNull(c0l5o);
            c0l5o.onUserUpdateFailed(exc, i);
            C0L5O c0l5o2 = this.LIZ;
            Intrinsics.checkNotNull(c0l5o2);
            c0l5o2.onAllUpdateFinish(false);
        }
    }
}
