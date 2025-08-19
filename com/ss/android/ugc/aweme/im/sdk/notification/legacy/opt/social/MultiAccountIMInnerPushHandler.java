package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C1754270vdu;
import X.C1865790yXm;
import X.C2245771CoO;
import X.C2245781CoP;
import X.C2246801Cq3;
import X.InterfaceC2247141Cqb;
import Y.AObjectS183S0100000_48;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MultiAccountIMInnerPushHandler extends AbsBaseInnerPushHandler implements InterfaceC2247141Cqb {
    public static final C2245781CoP Companion = new Object() { // from class: X.1CoP
    };
    public boolean isBackGround;
    public volatile InnerPushMessage lastUnDisplayedMessage;
    public boolean isFirstLaunch = true;
    public final Lazy innerPushService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(335));

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "multi_account_im_private";
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterBackGround() {
        this.isBackGround = true;
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterForeground() {
        this.isBackGround = false;
    }

    @JvmStatic
    public static final MultiAccountIMInnerPushHandler getInstance() {
        Companion.getClass();
        return C2245771CoO.LIZ;
    }

    private final InnerPushMessageStateCallback getPushStateCallback() {
        return getInnerPushService().getMessageStateCallback();
    }

    public final IInnerPushService getInnerPushService() {
        return (IInnerPushService) this.innerPushService$delegate.getValue();
    }

    @Override // X.InterfaceC2247141Cqb
    public void onMainActivityResumed() {
        if (this.isFirstLaunch) {
            this.isFirstLaunch = false;
        } else {
            showLastUnDisplayedMessage();
        }
    }

    public final boolean shouldShowAssembleInnerPush() {
        return C2246801Cq3.LIZ.LIZIZ(null).getPass();
    }

    public final void showLastUnDisplayedMessage() {
        Context context = MultiAccountInnerPushManager.LIZ;
        MultiAccountInnerPushManager.LJFF(new ALambdaS879S0100000_48(this, 311));
    }

    private final boolean shouldAddToAssembleList() {
        if (!ProcessUtil.INSTANCE.isMainProcess() || !C1865790yXm.LIZ.LIZ(false) || IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            return false;
        }
        return true;
    }

    public final QueryResult isEnableToDisplayImPush() {
        if (shouldShow()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "need_switch_account");
    }

    public final void observeAntiAddictionState() {
        try {
            CommonFeedServiceImpl.LJJJ().LJIJJ().observeForever(new AObjectS183S0100000_48(this, 49));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.mul55", "obsantadd1sta1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public MultiAccountIMInnerPushHandler() {
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(this);
        }
        try {
            Context context = MultiAccountInnerPushManager.LIZ;
            MultiAccountInnerPushManager.LJFF(new ALambdaS879S0100000_48(this, 309));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.mul55", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final boolean shouldShow() {
        boolean z;
        if (C1865790yXm.LJI() && !C1865790yXm.LJIIIIZZ() && !C1865790yXm.LJIIIZ() && !C1865790yXm.LJIIJJI() && !C1865790yXm.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LIZJ(null).getPass()) {
            if (z || !C1865790yXm.LJI()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        AccountProxyService.loginService().LJJI("MultiAccountIM : showAssembleInnerPush");
        InnerPushMessage innerPushMessageLIZIZ = MultiAccountInnerPushManager.LIZIZ(messages);
        if (innerPushMessageLIZIZ == null) {
            return;
        }
        showInnerPush(innerPushMessageLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (MultiAccountInnerPushManager.LJ(MultiAccountInnerPushManager.LIZJ(message), message) && shouldShow()) {
            AccountProxyService.loginService().LJJI("MultiAccountIM : shouldShowInnerPush true");
            return new CheckResult(true, "");
        }
        AccountProxyService.loginService().LJJI("MultiAccountIM : shouldShowInnerPush false");
        return new CheckResult(false, "need_switch_account");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiAccountIM : showInnerPush ");
        sb.append(message.getOpenUrl());
        iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
        MultiAccountInnerPushManager.LIZLLL(message, new ALambdaS520S0200000_48(message, this, 63));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        InnerPushMessage innerPushMessageLIZIZ = MultiAccountInnerPushManager.LIZIZ(messages);
        if (innerPushMessageLIZIZ == null) {
            return new CheckResult(false, "need_switch_account");
        }
        if (MultiAccountInnerPushManager.LJ(MultiAccountInnerPushManager.LIZJ(innerPushMessageLIZIZ), innerPushMessageLIZIZ) && shouldShowAssembleInnerPush()) {
            AccountProxyService.loginService().LJJI("MultiAccountIM : shouldShowAssembleInnerPush true");
            return new CheckResult(true, "");
        }
        AccountProxyService.loginService().LJJI("MultiAccountIM : shouldShowAssembleInnerPush false");
        return new CheckResult(false, "need_switch_account");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void receiveInnerPush(InnerPushMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        Uri uriLIZJ = MultiAccountInnerPushManager.LIZJ(message);
        if (!z && MultiAccountInnerPushManager.LJ(uriLIZJ, message) && !shouldShow() && shouldAddToAssembleList()) {
            AccountProxyService.loginService().LJJI("MultiAccountIM : onReceiveInnerPush shouldAddToTempList");
            getPushStateCallback().onChange(message, InnerPushMessageStateCallback.State.ASSEMBLED);
            this.lastUnDisplayedMessage = message;
            return;
        }
        AccountProxyService.loginService().LJJI("MultiAccountIM : onReceiveInnerPush not shouldAddToTempList");
    }
}
