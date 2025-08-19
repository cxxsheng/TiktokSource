package com.ss.android.ugc.aweme.miniluna.util.state;

import X.AbstractC2193511AmI;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SyncServiceManager {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Lazy LIZ;

    public SyncServiceManager() {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1AnH
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "SyncServiceManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                this.a.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                this.a.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                this.a.LIZIZ();
            }
        });
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(388));
    }

    public final void LIZIZ() {
        Iterator it = ((Map) this.LIZ.getValue()).values().iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        ((Map) this.LIZ.getValue()).clear();
    }

    public final <T extends AbstractC2193511AmI<?, ?>> T LIZ(Class<T> clazz) {
        T tNewInstance;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mSyncServices>(...)");
        synchronized (value) {
            Object obj = ((Map) this.LIZ.getValue()).get(clazz);
            if (!(obj instanceof AbstractC2193511AmI) || (tNewInstance = (T) obj) == null) {
                tNewInstance = clazz.newInstance();
                Map map = (Map) this.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(map, "<get-mSyncServices>(...)");
                map.put(clazz, tNewInstance);
            }
        }
        return tNewInstance;
    }
}
