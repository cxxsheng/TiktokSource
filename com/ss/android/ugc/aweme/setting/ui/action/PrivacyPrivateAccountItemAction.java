package com.ss.android.ugc.aweme.setting.ui.action;

import X.AbstractC802420VSz;
import X.AbstractC820260Vzp;
import X.C01Z8;
import X.C0VMG;
import X.C0W28;
import X.C108Q;
import X.C1301290jrI;
import X.C19270310Kk;
import X.C411550FyA;
import X.C511720JvL;
import X.C748060TFx;
import X.C779810Ubg;
import X.C820240Vzn;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.repository.SecretAccountRepo;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyPrivateAccountItemAction extends AbstractC820260Vzp implements C108Q, ByteXGenericLifecycleObserver {
    public final CompositeDisposable d;
    public Boolean e;
    public boolean f;

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.d.clear();
        this.a.getLifecycle().removeObserver(this);
    }

    @Override // X.C0W08
    public final boolean isVisible() {
        boolean z;
        if (SettingsManager.getInstance().getIntValue("private_permission", 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final String LIZLLL() {
        String string = this.a.getString(R.string.__res_0x7f113989);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        try {
            return C01Z8.LIZIZ.LIZ.getVcdV1ConfigInfo().getAppName();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.pri4", "gappna", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return string;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ui.act1.pri4", "gappna", "java/lang/NullPointerException", ProfileManager.VERSION);
            return string;
        }
    }

    public static void LJ() {
        C748060TFx c748060TFx = new C748060TFx("toutiao", false);
        IBindService iBindServiceBindService = AccountProxyService.bindService();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        C0VMG c0vmg = (C0VMG) iBindServiceBindService;
        c0vmg.getClass();
        AbstractC802420VSz abstractC802420VSzLJII = c0vmg.LJII(applicationContext, c748060TFx.LIZ);
        if (abstractC802420VSzLJII != null) {
            abstractC802420VSzLJII.LIZLLL(null);
        }
        IBindService iBindServiceBindService2 = AccountProxyService.bindService();
        Context applicationContext2 = appContextManager.getApplicationContext();
        C748060TFx c748060TFx2 = new C748060TFx("toutiao_avatar", false);
        C0VMG c0vmg2 = (C0VMG) iBindServiceBindService2;
        c0vmg2.getClass();
        AbstractC802420VSz abstractC802420VSzLJII2 = c0vmg2.LJII(applicationContext2, c748060TFx2.LIZ);
        if (abstractC802420VSzLJII2 != null) {
            abstractC802420VSzLJII2.LIZLLL(null);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PrivacyPrivateAccountItemAction.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(Boolean bool) {
        String strLIZJ;
        if (bool == null) {
            C0W28.LIZJ(this.b.d, "private_account");
            strLIZJ = null;
        } else {
            strLIZJ = C820240Vzn.LIZJ(this.a, Intrinsics.areEqual(bool, Boolean.TRUE));
        }
        CommonItemView commonItemView = this.c;
        if (commonItemView != null) {
            commonItemView.setRightText(strLIZJ);
        }
    }

    public final void LIZJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePrivateAccount =");
        sb.append(z);
        C779810Ubg.LIZ(StringBuilderCache.release(sb));
        if (!this.f) {
            this.b.c.LIZLLL(0L);
            User curUser = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            SecretAccountRepo.LIZ.getClass();
            C411550FyA.LIZ(curUser, z).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS89S0110000_19(this, z, 9), 213), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 635), 213));
            this.f = true;
        }
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        this.b.c.LIZ();
        if (i == 122) {
            DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f117d7e).show();
        }
        this.f = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyPrivateAccountItemAction(final FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity, commonItemView);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PrivacyPrivateAccountItemAction.this.b.getClass();
                PrivacySettingViewModel.F.getValue().observe(fragmentActivity, new C511720JvL(new ALambdaS903S0100000_19(PrivacyPrivateAccountItemAction.this, 633)));
                fragmentActivity.getLifecycle().addObserver(PrivacyPrivateAccountItemAction.this);
            }
        });
        Disposable disposableSubscribe = C1301290jrI.LIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 634), 213), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(475), 213));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        C19270310Kk.LIZIZ.LJJIII().bindView(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction.LIZ(com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction, android.view.View):void");
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User data, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.b.c.LJ();
        PrivacySettingViewModel privacySettingViewModel = this.b;
        boolean zIsSecret = data.isSecret();
        privacySettingViewModel.getClass();
        PrivacySettingViewModel.F.getValue().setValue(Boolean.valueOf(zIsSecret));
        this.f = false;
        if (data.isSecret() && !SettingsManager.getInstance().getBooleanValue("private_sync_split_enable", true)) {
            LJ();
        }
    }
}
