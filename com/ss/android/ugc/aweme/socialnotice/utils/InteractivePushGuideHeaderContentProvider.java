package com.ss.android.ugc.aweme.socialnotice.utils;

import X.C556160Lkp;
import Y.AFunctionS474S0100000_42;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.service.IPushGuideHeaderContentProvider;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.utils.InteractivePushGuideHeaderContentProvider;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class InteractivePushGuideHeaderContentProvider implements IPushGuideHeaderContentProvider {
    public static boolean LIZ;
    public static BehaviorSubject<Boolean> LIZIZ;

    @Override // com.ss.android.ugc.aweme.im.service.IPushGuideHeaderContentProvider
    public final Observable<PushGuideHeaderContentModel> provide() {
        Observable observableFlatMap = LIZIZ.flatMap(new AFunctionS474S0100000_42(AFLambdaS401S0000000_42.get$arr$(111), 32));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    static {
        AppContextManager.INSTANCE.getApplicationContext();
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LIZIZ = behaviorSubjectCreate;
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIII(new Observer() { // from class: X.15FD
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String userId = ((FollowStatus) obj).getUserId();
                boolean z = InteractivePushGuideHeaderContentProvider.LIZ;
                Intrinsics.areEqual(userId, (Object) null);
            }
        });
        iUserService.LJJJJZI(new Observer() { // from class: X.159S
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String str = ((C19312810aJ) obj).LIZ;
                boolean z = InteractivePushGuideHeaderContentProvider.LIZ;
                Intrinsics.areEqual(str, (Object) null);
            }
        });
        iUserService.LJIIIZ(new Observer() { // from class: X.15FC
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String str = ((C10W7) obj).LIZ;
                boolean z = InteractivePushGuideHeaderContentProvider.LIZ;
                Intrinsics.areEqual(str, (Object) null);
            }
        });
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.159Y
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "InteractivePushGuideHeaderContentProvider";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i == 2 && z) {
                    InteractivePushGuideHeaderContentProvider.LIZ = false;
                    BehaviorSubject<Boolean> behaviorSubjectCreate2 = BehaviorSubject.create();
                    Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
                    InteractivePushGuideHeaderContentProvider.LIZIZ = behaviorSubjectCreate2;
                }
            }
        });
    }
}
