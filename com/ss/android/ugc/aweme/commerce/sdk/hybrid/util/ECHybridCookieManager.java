package com.ss.android.ugc.aweme.commerce.sdk.hybrid.util;

import X.C0NF5;
import X.C588560Mvz;
import Y.AConsumerS101S0100000_14;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridCookieManager implements IAccountUserService.IAccountUserChangeListener {
    public static volatile String currentUid;
    public static Disposable disposable;
    public static boolean isInitialized;
    public static final ECHybridCookieManager INSTANCE = new ECHybridCookieManager();
    public static final Lazy isEnableLazy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(519));
    public static final SharedPreferences sCookieStore = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "ec_hybrid_cookie_store", 0);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(518));

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public String getListenerTag() {
        return "ECHybridCookieManager";
    }

    public final boolean isEnable() {
        return isEnableLazy();
    }

    private final boolean isEnableLazy() {
        return ((Boolean) isEnableLazy$delegate.getValue()).booleanValue();
    }

    public final ECHybridCookieStoreConfig getConfig() {
        return (ECHybridCookieStoreConfig) config$delegate.getValue();
    }

    public final void release() {
        Disposable disposable2 = disposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        disposable = null;
    }

    public final void clear() {
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZ(C588560Mvz.LIZIZ, "on clear cookie");
        sCookieStore.edit().clear().apply();
    }

    public final void init() {
        if (isEnable() && !isInitialized) {
            disposable = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(245), 110));
            isInitialized = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NF5.LIZIZ, "ECHybridCookieManager#onUserLogout()");
        clear();
    }

    public final String get(String apiKey) {
        String provideCookieUrl;
        String string;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (!isEnable() || (provideCookieUrl = getConfig().getProvideCookieUrl(apiKey)) == null || (string = sCookieStore.getString(provideCookieUrl, null)) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public void onUserLogin(User user) {
        String uid;
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NF5.LIZIZ, "ECHybridCookieManager#onUserLogin()");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        String str = currentUid;
        if (str != null && str.length() != 0 && uid != null && uid.length() != 0 && !Intrinsics.areEqual(currentUid, uid)) {
            clear();
        }
        currentUid = uid;
    }

    public final void update(final List<String> list) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on submit update cookie task, urls = ");
        sb.append(list);
        ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
        final String str = currentUid;
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0O3Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!Intrinsics.areEqual(str, ECHybridCookieManager.currentUid)) {
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZ(C588560Mvz.LIZIZ, "cancel update cookie, because uid changed");
                    return;
                }
                List<String> urls = list;
                if (((urls != null && (!urls.isEmpty())) || (urls = ECHybridCookieManager.INSTANCE.getConfig().getUrls()) != null) && !urls.isEmpty()) {
                    Lazy lazy3 = ECMallLogUtil.LIZ;
                    C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on update cookie, urls = ");
                    sb2.append(urls);
                    ECMallLogUtil.LIZ(c588560Mvz2, StringBuilderCache.release(sb2));
                    Iterator<T> it = urls.iterator();
                    while (it.hasNext()) {
                        ECHybridCookieManager.INSTANCE.put((String) it.next());
                    }
                    return;
                }
                Lazy lazy4 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZ(C588560Mvz.LIZIZ, "cancel update cookie, because urls is null or empty");
            }
        });
    }

    public final void put(String url) {
        List<String> urls;
        Intrinsics.checkNotNullParameter(url, "url");
        if (isEnable() && (urls = getConfig().getUrls()) != null && (!urls.isEmpty())) {
            if (!urls.contains(url)) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("won't save cookie, because ");
                sb.append(url);
                sb.append(" is not in list");
                ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
                return;
            }
            String cookie = CookieManager.getInstance().getCookie(url);
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on save cookie, url = ");
            sb2.append(url);
            sb2.append(", cookie = ");
            sb2.append(cookie);
            ECMallLogUtil.LIZ(c588560Mvz2, StringBuilderCache.release(sb2));
            sCookieStore.edit().putString(url, cookie).apply();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NF5.LIZIZ, "ECHybridCookieManager#onUserSwitched()");
        clear();
        currentUid = newUser.getUid();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NF5.LIZIZ, "ECHybridCookieManager#onUserInfoUpdate()");
        String uid = newUser.getUid();
        String str = currentUid;
        if (str != null && str.length() != 0 && uid != null && uid.length() != 0 && !Intrinsics.areEqual(currentUid, uid)) {
            clear();
        }
        currentUid = uid;
    }

    public final boolean handleCookie(final String str, String str2, final ValueCallback<Boolean> valueCallback) {
        if (!isEnable() || str == null || str.length() == 0) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(CookieManager.getInstance(), str, str2, new ValueCallback() { // from class: X.0W6t
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                String cookie;
                ValueCallback<Boolean> valueCallback2 = valueCallback;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(obj);
                }
                ECHybridCookieManager.INSTANCE.put(str);
                if (C1232530i4O.LIZ() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && !Intrinsics.areEqual(cookie, C826310WMw.LIZ())) {
                    C826310WMw.LIZIZ(cookie);
                }
            }
        });
        return true;
    }
}
