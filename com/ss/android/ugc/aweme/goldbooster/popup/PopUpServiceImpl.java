package com.ss.android.ugc.aweme.goldbooster.popup;

import X.AbstractC1633080sUR;
import Y.AConsumerS132S0100000_45;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.lucky.service.popup.IDialogProxy;
import com.bytedance.ug.sdk.lucky.service.popup.IPopUpService;
import com.bytedance.ug.sdk.lucky.service.popup.PopUpState;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS929S0100000_45;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class PopUpServiceImpl implements IPopUpService {
    public volatile Disposable loading;
    public final ConcurrentHashMap<String, IDialogProxy> proxyMap = new ConcurrentHashMap<>();
    public final LinkedBlockingQueue<AbstractC1633080sUR<Object>> waitingList = new LinkedBlockingQueue<>();

    private final void startLoading() {
        if (this.loading != null) {
            return;
        }
        Observable<Long> observableInterval = Observable.interval(SettingsManager.getInstance().getLongValue("popup_check_setting", 3L), TimeUnit.SECONDS);
        final ALambdaS929S0100000_45 aLambdaS929S0100000_45 = new ALambdaS929S0100000_45(this, 0);
        this.loading = observableInterval.filter(new Predicate(aLambdaS929S0100000_45) { // from class: X.19nN
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS929S0100000_45, "function");
                this.a = aLambdaS929S0100000_45;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS132S0100000_45((Function1) new ALambdaS929S0100000_45(this, 1), 1));
    }

    public final synchronized boolean isDialogShowing() {
        boolean z;
        z = true;
        if (!PopViewManager.isAnyTriggerRunning()) {
            ConcurrentHashMap<String, IDialogProxy> concurrentHashMap = this.proxyMap;
            if (!concurrentHashMap.isEmpty()) {
                Iterator<Map.Entry<String, IDialogProxy>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().isShowing()) {
                        break;
                    }
                }
            }
            if (!ShareServiceImpl.LIZIZ().isCommandDialogShowing(AppMonitor.INSTANCE.getCurrentActivity())) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.popup.IPopUpService
    public PopUpState checkState() {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceBusinessServiceImpl.LIZ().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.isHomeActivityTop()) {
                IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
                Activity currentActivity = appMonitor.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                if (iHomepageServiceLJII.isHomeDialogTriggerEnable((FragmentActivity) currentActivity)) {
                    ALog.d("PopUpService", "Unsafe State, EnterHomeTrigger has not trigger");
                    return PopUpState.Unsafe.LIZ;
                }
            }
            if (!Intrinsics.areEqual(GoldBoosterDowngradeImpl.LIZ().luckyCatVisibleChange().getValue(), Boolean.FALSE)) {
                ALog.d("PopUpService", "Optional State");
                return PopUpState.Optional.LIZ;
            }
            if (!isDialogShowing() && !(!this.waitingList.isEmpty())) {
                ALog.d("PopUpService", "Safe State");
                return PopUpState.Safe.LIZ;
            }
            PublishSubject publishSubjectCreate = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
            this.waitingList.offer(publishSubjectCreate);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dialog is showing, add to list, size = ");
            sb.append(this.waitingList.size());
            ALog.d("PopUpService", StringBuilderCache.release(sb));
            startLoading();
            return new PopUpState.Blocking();
        }
        ALog.d("PopUpService", "Unsafe State, Not allowed to show");
        return PopUpState.Unsafe.LIZ;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.popup.IPopUpService
    public IDialogProxy registerDialog(final String id) {
        IDialogProxy iDialogProxyPutIfAbsent;
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, IDialogProxy> concurrentHashMap = this.proxyMap;
        IDialogProxy iDialogProxy = concurrentHashMap.get(id);
        if (iDialogProxy == null && (iDialogProxyPutIfAbsent = concurrentHashMap.putIfAbsent(id, (iDialogProxy = new IDialogProxy() { // from class: X.19nO
            public boolean LIZ;

            @Override // com.bytedance.ug.sdk.lucky.service.popup.IDialogProxy
            public final boolean isShowing() {
                return this.LIZ;
            }

            @Override // com.bytedance.ug.sdk.lucky.service.popup.IDialogProxy
            public final void onShow() {
                this.LIZ = true;
                C21687319nQ scene = C21687319nQ.LIZ;
                Intrinsics.checkNotNullParameter(scene, "scene");
                PopViewManagerDelegate.LJIJI(scene);
            }

            @Override // com.bytedance.ug.sdk.lucky.service.popup.IDialogProxy
            public final void onDismiss() {
                this.LIZ = false;
                this.LIZIZ.proxyMap.remove(id);
                C21687319nQ scene = C21687319nQ.LIZ;
                Intrinsics.checkNotNullParameter(scene, "scene");
                PopViewManagerDelegate.LJIILL(scene);
            }
        }))) != null) {
            iDialogProxy = iDialogProxyPutIfAbsent;
        }
        return iDialogProxy;
    }
}
