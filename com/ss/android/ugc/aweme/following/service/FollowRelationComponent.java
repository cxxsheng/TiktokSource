package com.ss.android.ugc.aweme.following.service;

import X.C039G;
import X.C0O4K;
import X.C111Q;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.following.utils.FollowUpdateWidgetManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS856S0100000_25;

/* loaded from: classes19.dex */
public final class FollowRelationComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "FollowRelationComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 185);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZJ("follow_relation_component", aLambdaS856S0100000_25, false);
            Keva keva = C111Q.LIZ;
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0fAq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IUserService iUserService = C556160Lkp.LIZ;
                    iUserService.LJJIII(new Observer() { // from class: X.0fAp
                        /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
                        @Override // androidx.lifecycle.Observer
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onChanged(java.lang.Object r3) {
                            /*
                                r2 = this;
                                com.ss.android.ugc.aweme.profile.model.FollowStatus r3 = (com.ss.android.ugc.aweme.profile.model.FollowStatus) r3
                                r1 = 1
                                if (r3 == 0) goto L16
                                int r0 = r3.getFollowStatus()
                                if (r0 == r1) goto L12
                                int r0 = r3.getFollowStatus()
                                if (r0 != 0) goto L16
                                r1 = 2
                            L12:
                                X.C111Q.LIZ(r1)
                                return
                            L16:
                                r1 = 0
                                goto L12
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1121200fAp.onChanged(java.lang.Object):void");
                        }
                    });
                    iUserService.LIZJ(new Observer() { // from class: X.0fAr
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            C111Q.LIZ(3);
                        }
                    });
                }
            });
            AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0fAo
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "FollowingListCache";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i2, boolean z2, int i3, User user) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAccountResult, success=");
                    sb.append(z2);
                    sb.append(", type=");
                    sb.append(i2);
                    CrashlyticsWrapper.log("FollowingListCache", StringBuilderCache.release(sb));
                    if (z2) {
                        if (i2 == 2 || i2 == 3) {
                            C111Q.LIZ(4);
                        }
                    }
                }
            });
            return;
        }
        if (i == 102) {
            AccountProxyService.userService().removeUserChangeListener(FollowUpdateWidgetManager.LIZIZ);
            ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener(FollowUpdateWidgetManager.LIZJ);
            IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
            if (imMainProxy != null) {
                imMainProxy.unregisterAppStateCallback(FollowUpdateWidgetManager.LIZLLL);
            }
            CrashlyticsWrapper.log("FollowUpdateWidgetManager", "remove observers");
        }
    }
}
