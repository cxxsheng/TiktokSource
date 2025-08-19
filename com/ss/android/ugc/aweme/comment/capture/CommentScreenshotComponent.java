package com.ss.android.ugc.aweme.comment.capture;

import O.O;
import X.C039G;
import X.C0I47;
import X.C0I48;
import X.C0I4K;
import X.C0O4K;
import X.C1053000dOp;
import X.C441740HDt;
import X.InterfaceC1277160jEN;
import X.InterfaceC1490310omA;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotComponent;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopviewManager;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopviewManager$tryRefreshData$1;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CommentScreenshotComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection e;
    public boolean a = true;
    public final C0I48 b = new InterfaceC1490310omA() { // from class: X.0I48
        @Override // X.InterfaceC1490310omA
        public final void LIZIZ(int i, long j, String relativePath) {
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        }

        @Override // X.InterfaceC1490310omA
        public final void LIZ(final int i, long j, final String absolutePath, String relativePath) {
            Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            this.a.getClass();
            if (CommentScreenshotComponent.LLFZ() && !this.a.a) {
                C1053000dOp.LJI("CommentScreenshot: onScreenshot: return because not foreground");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentScreenshot: onScreenshot: timeInterval -> ");
            sb.append(j);
            sb.append(" responseType -> ");
            sb.append(i);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            if ((i & 2) != 0) {
                C1053000dOp.LJI("CommentScreenshot: onScreenshot: match path failed!");
                return;
            }
            CommentScreenshotPopviewManager.LIZ.getClass();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((Handler) CommentScreenshotPopviewManager.LIZJ.getValue()).post(new Runnable() { // from class: X.0I4A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long j2;
                    CommentScreenshotPopviewManager commentScreenshotPopviewManager = CommentScreenshotPopviewManager.LIZ;
                    String str = absolutePath;
                    long j3 = jCurrentTimeMillis;
                    int i2 = i;
                    commentScreenshotPopviewManager.getClass();
                    if (CommentScreenshotPopviewManager.LJFF != null) {
                        CommentScreenshotPopviewManager.LJFF = null;
                    }
                    if ((i2 & 1) != 0) {
                        j2 = 300;
                    } else {
                        j2 = 0;
                    }
                    CommentScreenshotPopviewManager.LJII = j2;
                    CommentScreenshotPopviewManager.LJFF = new CommentScreenshotPopviewManager$tryRefreshData$1(j3, str);
                    ((Handler) CommentScreenshotPopviewManager.LIZJ.getValue()).postDelayed(new Runnable() { // from class: X.0I4B
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                CommentScreenshotPopviewManager$tryRefreshData$1 commentScreenshotPopviewManager$tryRefreshData$1 = CommentScreenshotPopviewManager.LJFF;
                                CommentScreenshotPopviewManager.LJFF = null;
                                if (commentScreenshotPopviewManager$tryRefreshData$1 != null) {
                                    commentScreenshotPopviewManager$tryRefreshData$1.run();
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.cap.CommentScreenshotPopviewManager$tryRefreshData$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                Ensure.ensureNotReachHere(e2, "comment_screenshot_refresh_failed");
                            }
                        }
                    }, CommentScreenshotPopviewManager.LJII);
                }
            });
        }
    };
    public final C0I47 c = new InterfaceC1277160jEN() { // from class: X.0I47
        @Override // X.InterfaceC1277160jEN
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterBackGround() {
            C1053000dOp.LJI("CommentScreenshot: app enter background, unregister screenshot listener");
            this.a.getClass();
            if (CommentScreenshotComponent.LLFZ()) {
                this.a.a = false;
            } else {
                String[] strArr = C441740HDt.LIZ;
                C441740HDt.LIZLLL(this.a.b);
            }
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterForeground() {
            if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                C1053000dOp.LJI("CommentScreenshot: user not agree privacy policy");
                return;
            }
            this.a.getClass();
            if (CommentScreenshotComponent.LLFZ()) {
                this.a.a = true;
            } else {
                this.a.LLI();
            }
        }
    };
    public final C0I4K d = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0I4K
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "CommentScreenshotComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            C1053000dOp.LJI("CommentScreenshot: on User switched, reset data");
            CommentScreenshotPopviewManager.LIZ.getClass();
            ThreadUtils.LIZIZ(RunnableC1051500dMP.a);
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "CommentScreenshotComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LLFZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public final void LLI() {
        InterfaceC1490310omA interfaceC1490310omA;
        boolean z;
        Object objCreateFailure;
        C1053000dOp.LJI("CommentScreenshot: app enter foreground, register screenshot listener");
        String[] strArr = C441740HDt.LIZ;
        C0I48 listener = this.b;
        Intrinsics.checkNotNullParameter(listener, "listener");
        AtomicBoolean atomicBoolean = C441740HDt.LJ;
        if (!atomicBoolean.get()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (!atomicBoolean.get()) {
                    if (Build.VERSION.SDK_INT > 28) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    try {
                        C441740HDt.LIZ(applicationContext.getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, C441740HDt.LIZJ);
                        C441740HDt.LIZ(applicationContext.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, C441740HDt.LIZLLL);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.cap.com190", "rea1regscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        CrashlyticsWrapper.log(6, "CommentScreenshotHelper", O.C("register content observer failed! ", thM1869exceptionOrNullimpl.getMessage()));
                    }
                    C441740HDt.LJ.set(true);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        Iterator<WeakReference<InterfaceC1490310omA>> it = C441740HDt.LJFF.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<InterfaceC1490310omA> next = it.next();
            if (next != null) {
                interfaceC1490310omA = next.get();
            } else {
                interfaceC1490310omA = null;
            }
            if (Intrinsics.areEqual(interfaceC1490310omA, listener)) {
                return;
            }
        }
        C441740HDt.LJFF.add(new WeakReference<>(listener));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0I46
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1053000dOp.LJI("CommentScreenshot: on create, register screenshot listener");
                    if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                        this.a.LLI();
                    }
                    HomepageComplexServiceImpl.LIZ().LJIILJJIL(this.a.c);
                    AccountProxyService.userService().addUserChangeListener(this.a.d);
                }
            });
            return;
        }
        if (i == 102) {
            C1053000dOp.LJI("CommentScreenshot: on destory, unregister screenshot listener");
            String[] strArr = C441740HDt.LIZ;
            C441740HDt.LIZLLL(this.b);
            HomepageComplexServiceImpl.LIZ().LJIIL(this.c);
            AccountProxyService.userService().removeUserChangeListener(this.d);
        }
    }
}
