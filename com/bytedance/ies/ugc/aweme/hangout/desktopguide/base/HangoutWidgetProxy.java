package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import X.AbstractC21647719h2;
import X.C0FG2;
import X.C440180H7t;
import X.C565630M0g;
import X.C840820Wrt;
import X.InterfaceC1121460fBF;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.HangoutWidgetProxy;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponseKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes54.dex */
public final class HangoutWidgetProxy implements InterfaceC1121460fBF, TeenModeStatusListener, C0FG2 {
    public final BaseHangoutWidgetAction<?> a;
    public final AtomicBoolean b;

    @Override // X.C0FG2
    public final void LJFF(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a.LJFF(msg, th);
    }

    @Override // X.C0FG2
    public final String LJI() {
        return this.a.LJI();
    }

    @Override // X.C0FG2
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a.log(msg);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onReceiveServerStatus(boolean z) {
    }

    @Override // X.C0FG2
    public final AppWidgetKey LJII() {
        return this.a.f;
    }

    public static Fragment LIZJ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null) {
            return null;
        }
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
        if (abstractC21647719h2LIZ == null) {
            return null;
        }
        return abstractC21647719h2LIZ.cl1();
    }

    @Override // X.InterfaceC1121460fBF
    public final void LJIIL() {
        Lazy lazy = HangoutWidgetUtils.LIZ;
        Context contextLIZJ = C840820Wrt.LIZJ();
        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "getAppContext(...)");
        LIZIZ(contextLIZJ, BaseHangoutWidgetAction.Companion.Command.INIT_REFRESH, new Pair[0]);
    }

    @Override // X.InterfaceC1121460fBF
    public final void onInit() {
        if (!this.b.compareAndSet(false, true)) {
            LJFF("init duplicate", null);
        } else {
            if (!C440180H7t.LIZJ()) {
                return;
            }
            log("onInit");
            EventBusWrapper.register(this);
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(TeenModeServiceProxy.INSTANCE, this, false, 2, null);
        }
    }

    public HangoutWidgetProxy(BaseHangoutWidgetAction<?> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = action;
        this.b = new AtomicBoolean(false);
    }

    @Subscribe
    public final void onGuestModeChange(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean status = event.getStatus();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGuestModeChange ");
        sb.append(status);
        log(StringBuilderCache.release(sb));
        Lazy lazy = HangoutWidgetUtils.LIZ;
        Context contextLIZJ = C840820Wrt.LIZJ();
        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "getAppContext(...)");
        LIZIZ(contextLIZJ, BaseHangoutWidgetAction.Companion.Command.MODE_CHANGE, new Pair[0]);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onTeenModeStatusChange(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTeenModeStatusChange ");
        sb.append(z);
        log(StringBuilderCache.release(sb));
        Lazy lazy = HangoutWidgetUtils.LIZ;
        Context contextLIZJ = C840820Wrt.LIZJ();
        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "getAppContext(...)");
        LIZIZ(contextLIZJ, BaseHangoutWidgetAction.Companion.Command.MODE_CHANGE, new Pair[0]);
    }

    @Override // X.InterfaceC1121460fBF
    public final void LIZ(Activity activity) {
        Intent intent;
        boolean zIsGuestMode;
        if (activity != null && (intent = activity.getIntent()) != null) {
            String stringExtra = intent.getStringExtra("enter_from_widget");
            if (!Intrinsics.areEqual(stringExtra, LJI())) {
                return;
            }
            HangoutWidgetProcessHelper.LIZ.getClass();
            if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
                Lazy lazy = WidgetProcessSPHelper.LIZ;
                zIsGuestMode = WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.GUEST_MODE);
            } else {
                zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
            }
            if (!zIsGuestMode) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeeplinkResultFailed ");
            sb.append(stringExtra);
            log(StringBuilderCache.release(sb));
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0EiL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy2 = HangoutWidgetUtils.LIZ;
                    Context contextLIZJ = C840820Wrt.LIZJ();
                    Intrinsics.checkNotNullExpressionValue(contextLIZJ, "getAppContext(...)");
                    DmtToast.makeNeutralToast(contextLIZJ, R.string.__res_0x7f11386c).show();
                }
            });
        }
    }

    @Override // X.InterfaceC1121460fBF
    public final void LIZLLL(Context context, Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme != null && (aid = aweme.getAid()) != null && !StringsKt__StringsKt.isBlank(aid)) {
            Lazy lazy = HangoutWidgetUtils.LIZ;
            AppWidgetKey appWidgetKey = this.a.f;
            Intrinsics.checkNotNullParameter(appWidgetKey, "<this>");
            InstallStatusUtil.LIZ.getClass();
            if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
                return;
            }
            BaseHangoutWidgetAction<?> baseHangoutWidgetAction = this.a;
            ALambdaS137S1200000_8 aLambdaS137S1200000_8 = new ALambdaS137S1200000_8(this, context, aid, 1);
            baseHangoutWidgetAction.getClass();
            Intrinsics.checkNotNullParameter(aid, "aid");
            BaseHangoutWidgetRepository<?> baseHangoutWidgetRepository = baseHangoutWidgetAction.j;
            baseHangoutWidgetRepository.getClass();
            HangoutWidgetUtils.LIZ(new BaseHangoutWidgetRepository$checkHistory$1(baseHangoutWidgetRepository, aid, aLambdaS137S1200000_8, null));
        }
    }

    @Override // X.InterfaceC1121460fBF
    public final void LJ(Context context, Bundle bundle) {
        Fragment fragmentLIZJ;
        List<Aweme> listLJIIIZ;
        StaggeredFeedRequestVM staggeredFeedRequestVM;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return;
        }
        String string = bundle.getString("is_from_widget");
        String string2 = bundle.getString("widget_type");
        if (!Intrinsics.areEqual(string, "true") || !Intrinsics.areEqual(string2, LJI())) {
            return;
        }
        Lazy lazy = HangoutWidgetUtils.LIZ;
        AppWidgetKey appWidgetKey = this.a.f;
        Intrinsics.checkNotNullParameter(appWidgetKey, "<this>");
        InstallStatusUtil.LIZ.getClass();
        if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
            return;
        }
        String string3 = bundle.getString("insert_items");
        List<String> listSplit$default = null;
        if (string3 != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRouteHangout ");
        sb.append(string2);
        sb.append(' ');
        sb.append(listSplit$default);
        log(StringBuilderCache.release(sb));
        if (listSplit$default != null && !listSplit$default.isEmpty()) {
            for (String str : listSplit$default) {
                Set<String> set = HangoutFeedListResponseKt.LIZ;
                if (set.contains(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onRouteHangout exist ");
                    sb2.append(str);
                    log(StringBuilderCache.release(sb2));
                    set.remove(str);
                }
            }
            if (Intrinsics.areEqual(bundle.getString("insert_items_whole"), "true") && (((fragmentLIZJ = LIZJ()) == null || (staggeredFeedRequestVM = (StaggeredFeedRequestVM) CommonUtilsKt.LJJIJIIJIL(StaggeredFeedRequestVM.class, fragmentLIZJ)) == null || staggeredFeedRequestVM.j) && (listLJIIIZ = this.a.j.LJIIIZ()) != null && !listLJIIIZ.isEmpty())) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onRouteHangout widgetRouterCache ");
                sb3.append(CollectionsKt___CollectionsKt.joinToString$default(listLJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (HangoutWidgetProxy$onRouteHangout$2) new Function1<Aweme, CharSequence>() { // from class: com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.HangoutWidgetProxy$onRouteHangout$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Aweme aweme) {
                        Aweme it = aweme;
                        Intrinsics.checkNotNullParameter(it, "it");
                        String aid = it.getAid();
                        if (aid == null) {
                            return "";
                        }
                        return aid;
                    }
                }, 30, null));
                log(StringBuilderCache.release(sb3));
                if (HangoutUtilsKt.LJIIJ(listLJIIIZ, listSplit$default, (HangoutWidgetProxy$onRouteHangout$3) new Function2<Aweme, String, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.HangoutWidgetProxy$onRouteHangout$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme, String str2) {
                        Aweme aweme2 = aweme;
                        String aid = str2;
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        Intrinsics.checkNotNullParameter(aid, "aid");
                        return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aid));
                    }
                })) {
                    HangoutFeedHistoryManager.LJIIJ = listLJIIIZ;
                }
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0FVu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StaggeredFeedRequestVM staggeredFeedRequestVM2;
                Fragment fragmentLIZJ2;
                StaggeredFeedRequestVM staggeredFeedRequestVM3;
                C395500FVx<Boolean> c395500FVx;
                HangoutWidgetProxy hangoutWidgetProxy = this.a;
                String strLJI = hangoutWidgetProxy.LJI();
                Fragment fragmentLIZJ3 = HangoutWidgetProxy.LIZJ();
                if (fragmentLIZJ3 != null && (staggeredFeedRequestVM2 = (StaggeredFeedRequestVM) CommonUtilsKt.LJJIJIIJIL(StaggeredFeedRequestVM.class, fragmentLIZJ3)) != null && !staggeredFeedRequestVM2.j && (fragmentLIZJ2 = HangoutWidgetProxy.LIZJ()) != null) {
                    Fragment fragmentLIZJ4 = HangoutWidgetProxy.LIZJ();
                    if (fragmentLIZJ4 != null && (staggeredFeedRequestVM3 = (StaggeredFeedRequestVM) CommonUtilsKt.LJJIJIIJIL(StaggeredFeedRequestVM.class, fragmentLIZJ4)) != null && (c395500FVx = staggeredFeedRequestVM3.k) != null) {
                        c395500FVx.setValue(Boolean.TRUE);
                    }
                    C20293114Lu c20293114Lu = (C20293114Lu) CommonUtilsKt.LJJIJIIJIL(C20293114Lu.class, fragmentLIZJ2);
                    if (c20293114Lu != null) {
                        c20293114Lu.f.setValue(new C395480FVv(strLJI));
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("refreshStaggered ");
                    sb4.append(strLJI);
                    hangoutWidgetProxy.log(StringBuilderCache.release(sb4));
                }
            }
        });
        LIZIZ(context, BaseHangoutWidgetAction.Companion.Command.REFRESH_FORCE, new Pair[0]);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZIZ(Context context, BaseHangoutWidgetAction.Companion.Command command, Pair<String, String>... pairArr) {
        String string;
        Bundle bundle = new Bundle();
        bundle.putString("command_type", command.getType());
        for (Pair<String, String> pair : pairArr) {
            bundle.putString(pair.getFirst(), pair.getSecond());
        }
        BaseHangoutWidgetAction<?> baseHangoutWidgetAction = this.a;
        baseHangoutWidgetAction.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        String string2 = bundle.getString("command_type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCommand ");
        sb.append(string2);
        baseHangoutWidgetAction.log(StringBuilderCache.release(sb));
        if (string2 == null) {
            return;
        }
        switch (string2.hashCode()) {
            case -2012132916:
                if (string2.equals("mode_change")) {
                    Lazy lazy = HangoutWidgetUtils.LIZ;
                    HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$performModeChange$1(baseHangoutWidgetAction, context, null));
                    break;
                }
                break;
            case -1444958073:
                if (string2.equals("refresh_force")) {
                    Lazy lazy2 = HangoutWidgetUtils.LIZ;
                    HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$performRefreshForce$1(baseHangoutWidgetAction, context, null));
                    break;
                }
                break;
            case -518351916:
                if (string2.equals("check_show") && (string = bundle.getString("aid")) != null && string.length() != 0) {
                    Lazy lazy3 = HangoutWidgetUtils.LIZ;
                    HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$performCheckShow$1(baseHangoutWidgetAction, context, string, null));
                    break;
                }
                break;
            case 1350930092:
                if (string2.equals("init_refresh")) {
                    Lazy lazy4 = HangoutWidgetUtils.LIZ;
                    HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$performInitRefresh$1(baseHangoutWidgetAction, context, null));
                    break;
                }
                break;
        }
    }
}
