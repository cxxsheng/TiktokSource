package com.ss.android.ugc.aweme.feed.group;

import X.C1070630drG;
import X.C1070640drH;
import X.C140A;
import X.C851280XKx;
import X.C985103mQ;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager;
import com.ss.android.ugc.aweme.model.FollowGroup;
import com.ss.android.ugc.aweme.model.GroupType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedGroupManager {
    public static final NextLiveData<C1070640drH> LIZ;
    public static final NextLiveData<Boolean> LIZIZ;
    public static final NextLiveData<FollowGroup> LIZJ;
    public static final NextLiveData<Boolean> LIZLLL;
    public static final Set<String> LJ;

    @JvmStatic
    public static final void LIZ() {
        AFLambdaS338S0000000_40.get$arr$(413);
        LIZ.setValue(null);
    }

    @JvmStatic
    public static final C1070640drH LIZJ() {
        C1070640drH value = LIZ.getValue();
        if (value == null) {
            return C1070630drG.LIZ();
        }
        return value;
    }

    @JvmStatic
    public static final String LIZIZ() {
        if (LIZJ().LIZ.getId() == -1) {
            return "time_order";
        }
        return "default";
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        C1070640drH c1070640drHLIZJ = LIZJ();
        if (c1070640drHLIZJ.LIZIZ == GroupType.ORDER_GROUP && c1070640drHLIZJ.LIZ.getId() == 0) {
            return true;
        }
        return false;
    }

    public static void LJ() {
        C1070640drH c1070640drHLIZ = C1070630drG.LIZ();
        if (!Intrinsics.areEqual(LIZJ(), c1070640drHLIZ)) {
            LIZ.setValue(c1070640drHLIZ);
        }
    }

    static {
        new FollowFeedGroupManager();
        LIZ = new NextLiveData<>();
        LIZIZ = new NextLiveData<>();
        LIZJ = new NextLiveData<>();
        new NextLiveData();
        new NextLiveData();
        LIZLLL = new NextLiveData<>();
        AFLambdaS338S0000000_40.get$arr$(414);
        LJ = new LinkedHashSet();
        Worker.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FollowFeedGroupManager.LIZ.observeForever(new Observer() { // from class: X.13zr
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        if (obj != null) {
                            C140A.LIZ = FollowFeedGroupManager.LIZIZ();
                        }
                    }
                }, false);
                C985103mQ.LIZ.LJIIIIZZ(C851280XKx.LIZ(AFLambdaS378S0000000_20.get$arr$(NitaOptAB.OPEN_ALL)), new Observer() { // from class: X.13zn
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C0XL1 c0xl1 = (C0XL1) obj;
                        int i = c0xl1.LIZ;
                        if (i == 0 || i == 2) {
                            FollowFeedGroupManager.LIZIZ.postValue(Boolean.TRUE);
                            if (c0xl1.LIZ == 2 && c0xl1.LIZIZ == FollowFeedGroupManager.LIZJ().LIZ.getId()) {
                                FollowFeedGroupManager.LJ();
                            }
                        }
                        if (c0xl1.LIZ == 1 && c0xl1.LIZIZ == FollowFeedGroupManager.LIZJ().LIZ.getId()) {
                            FollowGroup followGroup = FollowFeedGroupManager.LIZJ().LIZ;
                            followGroup.setName(c0xl1.LIZJ);
                            FollowFeedGroupManager.LIZJ.postValue(followGroup);
                        }
                    }
                });
                C140A.LIZ = FollowFeedGroupManager.LIZIZ();
                AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.13zo
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final String getListenerTag() {
                        return "FollowFeedGroupManager";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final void onAccountResult(int i, boolean z, int i2, User user) {
                        if (i == 1 || i == 2 || i == 3) {
                            FollowFeedGroupManager.LJ();
                            FollowFeedGroupManager.LIZLLL.setValue(Boolean.FALSE);
                        }
                        if (i != 1 && i != 2) {
                            return;
                        }
                        FollowFeedGroupManager.LIZIZ.postValue(Boolean.TRUE);
                        FollowFeedGroupManager.LJ.clear();
                    }
                });
            }
        });
    }
}
