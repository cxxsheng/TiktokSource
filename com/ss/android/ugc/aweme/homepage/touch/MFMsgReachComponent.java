package com.ss.android.ugc.aweme.homepage.touch;

import X.C01YM;
import X.C039G;
import X.C0O4K;
import X.C1021090cZM;
import X.C1021470cZy;
import X.C1021570ca8;
import X.C1021590caA;
import X.C14ED;
import X.C1BN0;
import X.C2397141Ilx;
import X.C547510LSo;
import X.C788130Up6;
import X.InterfaceC1005260c9p;
import X.InterfaceC1234520i7b;
import Y.AObjectS151S0100000_13;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBottomBarCompatibleAB;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachCacheUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS231S1100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class MFMsgReachComponent extends BaseComponent<ViewModel> implements InterfaceC1005260c9p {
    public static final /* synthetic */ Collection h;
    public C1021470cZy b;
    public boolean a = true;
    public final C01YM c = new C01YM();
    public final C1021590caA d = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0caA
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "MsgReachComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            MFMsgReachComponent mFMsgReachComponent = this.a;
            mFMsgReachComponent.c.LIZ(new ALambdaS231S1100000_13(mFMsgReachComponent, "onUserLogin", 0));
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            MFMsgReachComponent mFMsgReachComponent = this.a;
            mFMsgReachComponent.c.LIZ(new ALambdaS231S1100000_13(mFMsgReachComponent, "onUserLogout", 0));
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            MFMsgReachComponent mFMsgReachComponent = this.a;
            mFMsgReachComponent.c.LIZ(new ALambdaS231S1100000_13(mFMsgReachComponent, "onUserSwitched", 0));
        }
    };
    public final MFMsgReachComponent$teenModeStatusListener$1 e = new TeenModeStatusListener() { // from class: com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$teenModeStatusListener$1
        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onReceiveServerStatus(boolean z) {
        }

        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onTeenModeStatusChange(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTeenModeStatusChange: teenModeOn=");
            sb.append(z);
            ALog.w("MsgReachComponent", StringBuilderCache.release(sb));
            LifecycleCoroutineScope lifecycleCoroutineScopeLLI = this.a.LLI();
            if (lifecycleCoroutineScopeLLI != null) {
                lifecycleCoroutineScopeLLI.launchWhenCreated(new MFMsgReachComponent$teenModeStatusListener$1$onTeenModeStatusChange$1(this.a, null));
            }
        }
    };
    public final MFMsgReachComponent$tabChangeListener$1 f = new InterfaceC1234520i7b() { // from class: com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$tabChangeListener$1
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            boolean z;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            String str = otherTabChangeInfo.LIZJ;
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                str = "null";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTabChange: from ");
            sb.append(str);
            sb.append(" to ");
            sb.append(tabId);
            ALog.w("MsgReachComponent", StringBuilderCache.release(sb));
            MsgReachHandlerRecord msgReachHandlerRecordLIZJ = this.a.c.LIZJ(tabId);
            if (msgReachHandlerRecordLIZJ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ITabChangeListener#onChanged, enter=");
                sb2.append(tabId);
                ALog.w("MessageReachMob", StringBuilderCache.release(sb2));
                LifecycleCoroutineScope lifecycleCoroutineScopeLLI = this.a.LLI();
                if (lifecycleCoroutineScopeLLI != null) {
                    lifecycleCoroutineScopeLLI.launchWhenCreated(new MFMsgReachComponent$tabChangeListener$1$onChange$1(msgReachHandlerRecordLIZJ, str, tabId, null));
                }
            }
        }
    };
    public final AObjectS151S0100000_13 g = new AObjectS151S0100000_13(this, 47);

    static {
        ArrayList arrayList = new ArrayList(4);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.BEFORE_SUPER_ON_DESTROY_VIEW, false, "beforeSuperOnDestroyView"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFMsgReachComponent";
    }

    public final LifecycleCoroutineScope LLI() {
        Object objCreateFailure;
        Lifecycle lifecycle;
        Object obj = null;
        try {
            Fragment fragment = getFragment();
            if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
                objCreateFailure = LifecycleKt.getCoroutineScope(lifecycle);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.mfm", "gcor6sco1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (LifecycleCoroutineScope) obj;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1005260c9p.class, this, activity);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMsgReachClear(C1021090cZM batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMsgReachCleared, isColdStart=");
        sb.append(this.a);
        sb.append(" from ");
        sb.append(batch.LIZ);
        sb.append(" uid ");
        sb.append(batch.LIZIZ);
        sb.append(" size=");
        sb.append(batch.LIZJ.size());
        ALog.i("MsgReachComponent", StringBuilderCache.release(sb));
        EventBus.getDefault().removeStickyEvent(batch);
        for (String str : batch.LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMsgReachCleared, from ");
            sb2.append(batch.LIZ);
            sb2.append(" uid=");
            sb2.append(batch.LIZIZ);
            sb2.append(" send to ");
            sb2.append(str);
            ALog.i("MsgReachComponent", StringBuilderCache.release(sb2));
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (!Intrinsics.areEqual(curUserId, batch.LIZIZ)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onMsgReachCleared, uid not match: dataUid=");
                sb3.append(batch.LIZIZ);
                sb3.append(", currentUid=");
                sb3.append(curUserId);
                ALog.w("MsgReachComponent", StringBuilderCache.release(sb3));
            } else {
                MsgReachHandlerRecord msgReachHandlerRecordLIZJ = this.c.LIZJ(str);
                if (msgReachHandlerRecordLIZJ != null) {
                    msgReachHandlerRecordLIZJ.LIZIZ(new C547510LSo("server notice clear", 20));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0164  */
    @org.greenrobot.eventbus.Subscribe(sticky = true, threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMsgReachUpdated(X.C1021470cZy r11) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent.onMsgReachUpdated(X.0cZy):void");
    }

    @Override // X.InterfaceC1005260c9p
    public final void cf(String tabId, String reason) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MsgReachHandlerRecord msgReachHandlerRecordLIZJ = this.c.LIZJ(tabId);
        if (msgReachHandlerRecordLIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("client request hide, reason=");
            sb.append(reason);
            msgReachHandlerRecordLIZJ.LIZIZ(new C547510LSo(StringBuilderCache.release(sb), 26));
        }
    }

    public final MsgReachHandlerRecord LLFZ(String str, String str2, boolean z) {
        MsgReachHandlerRecord msgReachHandlerRecord = new MsgReachHandlerRecord(str, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start MsgReachHandler=");
        sb.append(msgReachHandlerRecord);
        sb.append(' ');
        sb.append(str);
        sb.append(" by ");
        sb.append(str2);
        ALog.d("MsgReachComponent", StringBuilderCache.release(sb));
        LifecycleCoroutineScope lifecycleCoroutineScopeLLI = LLI();
        if (lifecycleCoroutineScopeLLI != null) {
            lifecycleCoroutineScopeLLI.launchWhenCreated(new MFMsgReachComponent$createAndLaunchHandler$1$1(msgReachHandlerRecord, null));
        }
        return msgReachHandlerRecord;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C1BN0 mPFTabChangeAbility;
        C1BN0 mPFTabChangeAbility2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            AccountProxyService.userService().addUserChangeListener(this.d);
            C1BN0 mPFTabChangeAbility3 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility3 != null) {
                mPFTabChangeAbility3.yV(this.f, "homepage_home");
            }
            if (MsgReachBottomBarCompatibleAB.LIZ() && (mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null)) != null) {
                mPFTabChangeAbility2.yV(this.f, "root");
            }
            C2397141Ilx.LIZIZ.LJJIII().LJIJJLI(getActivity(), this.g);
            ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(this.e, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("beforeSuperOnViewCreate, this=");
            sb.append(hashCode());
            ALog.d("MsgReachComponent", StringBuilderCache.release(sb));
            return;
        }
        if (i == 102) {
            if (this.a) {
                this.a = false;
                C1021470cZy c1021470cZy = this.b;
                this.b = null;
                if (c1021470cZy != null) {
                    onMsgReachUpdated(c1021470cZy);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Lazy<Keva> lazy = MsgReachCacheUtil.LIZJ;
                    MsgReachCacheUtil msgReachCacheUtilLIZ = C1021570ca8.LIZ();
                    for (String str : msgReachCacheUtilLIZ.LIZ()) {
                        MsgReachHandlerRecord msgReachHandlerRecordLIZIZ = this.c.LIZIZ(str, new ALambdaS138S1100000_13(this, str, 9));
                        LifecycleCoroutineScope lifecycleCoroutineScopeLLI = LLI();
                        if (lifecycleCoroutineScopeLLI != null) {
                            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeLLI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new MFMsgReachComponent$recoverCache$1$1(str, jCurrentTimeMillis, msgReachCacheUtilLIZ, msgReachHandlerRecordLIZIZ, null), 2, null);
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recoverCache, duration=");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append("ms");
                    ALog.e("MsgReachComponent", StringBuilderCache.release(sb2));
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onViewCreated, this=");
            sb3.append(hashCode());
            ALog.d("MsgReachComponent", StringBuilderCache.release(sb3));
            return;
        }
        if (i == 103) {
            EventBusWrapper.unregister(this);
            AccountProxyService.userService().removeUserChangeListener(this.d);
            C1BN0 mPFTabChangeAbility4 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility4 != null) {
                mPFTabChangeAbility4.zM0(this.f, "homepage_home");
            }
            if (MsgReachBottomBarCompatibleAB.LIZ() && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
                mPFTabChangeAbility.zM0(this.f, "root");
            }
            ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener(this.e);
            C01YM c01ym = this.c;
            ((LinkedHashMap) c01ym.LIZ).clear();
            ((LinkedHashMap) c01ym.LIZIZ).clear();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("beforeSuperOnDestroyView, this=");
            sb4.append(hashCode());
            ALog.d("MsgReachComponent", StringBuilderCache.release(sb4));
            return;
        }
        if (i == 104) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC1005260c9p.class, this);
        }
    }
}
