package com.ss.android.ugc.aweme.face2face.shake;

import X.C1465305hg;
import X.C2246981CqL;
import X.RunnableC2250401Cvr;
import Y.AConsumerS129S0100000_42;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeManager;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeStateObserver;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class FamiliarShakeStateObserver implements ByteXGenericLifecycleObserver {
    public static final FamiliarShakeStateObserver a = new FamiliarShakeStateObserver();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static boolean c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onAppForeground();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onAppBackground();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onAppBackground() {
        C2246981CqL.LIZ("onAppBackground");
        c = true;
        FamiliarShakeManager.LIZLLL("");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onAppForeground() {
        C2246981CqL.LIZ("onAppForeground");
        if (c) {
            int i = FamiliarShakeManager.LIZ;
            C2246981CqL.LIZ("refreshSensorState");
            FamiliarShakeManager.LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(128)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, io.reactivex.disposables.Disposable] */
    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarShakeStateObserver prepare ");
        AtomicBoolean atomicBoolean = b;
        sb.append(atomicBoolean.get());
        C2246981CqL.LIZ(StringBuilderCache.release(sb));
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        EventBusWrapper.register(this);
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1Cvp
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "FamiliarShakeStateObserver";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                int i = FamiliarShakeManager.LIZ;
                C2246981CqL.LIZ("refreshSensorState");
                FamiliarShakeManager.LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(128)));
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                int i = FamiliarShakeManager.LIZ;
                C2246981CqL.LIZ("refreshSensorState");
                FamiliarShakeManager.LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(128)));
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                int i = FamiliarShakeManager.LIZ;
                C2246981CqL.LIZ("refreshSensorState");
                FamiliarShakeManager.LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(128)));
            }
        });
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.15Mj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(FamiliarShakeStateObserver.a);
            }
        });
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C2246981CqL.LIZ("observeUserAgreePrivacyPolicy -> start");
            objectRef.element = RelationService.INSTANCE.appArchService().LIZIZ().subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS932S0100000_48(objectRef, (Ref.ObjectRef<Disposable>) 87), 46), new AConsumerS129S0100000_42((Function1) AFLambdaS356S0000000_4.get$arr$(267), 46));
        }
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.1Cvs
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                if (z) {
                    int i = FamiliarShakeManager.LIZ;
                    FamiliarShakeManager.LIZLLL("teenModeOn");
                }
            }
        }, false);
    }

    @Subscribe
    public final void onGuestModeChangeEvent(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getStatus()) {
            FamiliarShakeManager.LIZLLL("");
        }
    }

    @Subscribe
    public final void onShakeSwitchEvent(C1465305hg shakeSwitch) {
        Intrinsics.checkNotNullParameter(shakeSwitch, "shakeSwitch");
        if (shakeSwitch.LIZ) {
            int i = FamiliarShakeManager.LIZ;
            C2246981CqL.LIZ("startAsync");
            FamiliarShakeManager.LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(129)));
            return;
        }
        FamiliarShakeManager.LIZLLL("");
    }
}
