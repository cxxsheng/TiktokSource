package com.ss.android.ugc.aweme.teen.host.service;

import X.C0RNN;
import X.C1298460jmj;
import X.C1314940kDJ;
import X.C1324470kSg;
import X.C2388961IXb;
import X.C335401Bt;
import X.C370830EZa;
import X.C966370b96;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.LruCache;
import android.view.View;
import android.webkit.WebView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.api.ITeenInnerService;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarBalanceEntranceResponse;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarTakeCashEntranceResponse;
import com.ss.android.ugc.aweme.teen.host.TeenGoldBalanceApi;
import com.ss.android.ugc.aweme.teen.host.TeenWalletApi;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor$reportGrayWindowShow$1;
import com.ss.android.ugc.aweme.teen.host.utils.TeenWebMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes22.dex */
public final class TeenInnerServiceImpl implements ITeenInnerService {
    public static volatile TeenInnerServiceImpl LIZIZ;
    public boolean LIZ;

    public static TeenInnerServiceImpl LJII() {
        if (LIZIZ == null) {
            synchronized (TeenInnerServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TeenInnerServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final C0RNN LIZLLL() {
        return C1298460jmj.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final boolean LJ() {
        return this.LIZ;
    }

    public static ITeenInnerService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenInnerService.class, false);
        if (serviceFromMap != null) {
            return (ITeenInnerService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final Observable<SidebarTakeCashEntranceResponse> LIZIZ() {
        TeenWalletApi.LIZ.getClass();
        Object objCreate = C1314940kDJ.LIZIZ.createBuilder("https://webcast.amemv.com").build().create(TeenWalletApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<SidebarTakeCashEntranceResponse> observableObserveOn = ((TeenWalletApi) objCreate).getTeenCashOutInfo(1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final Observable<SidebarBalanceEntranceResponse> LJFF() {
        TeenGoldBalanceApi.LIZ.getClass();
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        Object objCreate = c1314940kDJ.createBuilder(StringBuilderCache.release(sb)).build().create(TeenGoldBalanceApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<SidebarBalanceEntranceResponse> observableObserveOn = ((TeenGoldBalanceApi) objCreate).getTeenGoldPermissionInfo().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final void LIZJ(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final boolean LIZ(String str, String renderMethodName) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(renderMethodName, "renderMethodName");
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() || !C966370b96.LIZ().LIZLLL() || str == null || str.length() == 0) {
            return false;
        }
        if (C966370b96.LIZ().LIZJ() && (listLIZ = C966370b96.LIZ().LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    C370830EZa.LIZ("teen_illegal_lynx_black_intercept", str);
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1188fc);
                    return true;
                }
            }
        }
        List<String> listLIZIZ = C966370b96.LIZ().LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it2 = listLIZIZ.iterator();
            while (it2.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it2.next(), false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        C370830EZa.LIZ("teen_illegal_lynx_report", str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        LruCache<String, Pair<Byte, String>> lruCache = TeenWebMonitor.LIZ;
        if (TeenWebMonitor.LIZJ(str)) {
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            if (webView.hashCode() != TeenWebMonitor.LIZJ) {
                TeenWebMonitor.LIZJ = webView.hashCode();
                LruCache<String, Pair<Byte, String>> lruCache2 = TeenWebMonitor.LIZ;
                Pair<Byte, String> pair = lruCache2.get(str);
                if (pair != null) {
                    if (pair.getFirst().byteValue() == 1) {
                        TeenWebMonitor.LIZLLL("teen_illegal_web_black_intercept", str);
                    } else if (pair.getFirst().byteValue() == 2) {
                        TeenWebMonitor.LIZLLL("teen_illegal_web_load", str);
                    }
                    return pair.getSecond();
                }
                if (C2388961IXb.LIZ().LIZ() && TeenWebMonitor.LIZ(str)) {
                    lruCache2.put(str, TuplesKt.to((byte) 1, "https://web.byteky.com/ky/web/h5/client-placeholder-page"));
                    TeenWebMonitor.LIZLLL("teen_illegal_web_black_intercept", str);
                    return "https://web.byteky.com/ky/web/h5/client-placeholder-page";
                }
                if (TeenWebMonitor.LIZIZ(str)) {
                    lruCache2.put(str, TuplesKt.to((byte) 0, str));
                    return str;
                }
                lruCache2.put(str, TuplesKt.to((byte) 2, str));
                TeenWebMonitor.LIZLLL("teen_illegal_web_load", str);
                return str;
            }
            return str;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        LruCache<String, Pair<Byte, String>> lruCache = TeenWebMonitor.LIZ;
        if (TeenWebMonitor.LIZJ(str)) {
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            if (webView.hashCode() != TeenWebMonitor.LIZLLL || !Intrinsics.areEqual(str, TeenWebMonitor.LJ)) {
                TeenWebMonitor.LIZLLL = webView.hashCode();
                TeenWebMonitor.LJ = str;
                LruCache<String, Pair<Byte, Boolean>> lruCache2 = TeenWebMonitor.LIZIZ;
                Pair<Byte, Boolean> pair = lruCache2.get(str);
                if (pair != null) {
                    if (pair.getFirst().byteValue() == 1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "https://web.byteky.com/ky/web/h5/client-placeholder-page");
                        TeenWebMonitor.LIZLLL("teen_illegal_web_black_intercept", str);
                    } else if (pair.getFirst().byteValue() == 2) {
                        TeenWebMonitor.LIZLLL("teen_illegal_web_load", str);
                    }
                    return pair.getSecond().booleanValue();
                }
                if (C2388961IXb.LIZ().LIZ() && TeenWebMonitor.LIZ(str)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "https://web.byteky.com/ky/web/h5/client-placeholder-page");
                    lruCache2.put(str, TuplesKt.to((byte) 1, Boolean.TRUE));
                    TeenWebMonitor.LIZLLL("teen_illegal_web_black_intercept", str);
                    return true;
                }
                if (TeenWebMonitor.LIZIZ(str)) {
                    lruCache2.put(str, TuplesKt.to((byte) 0, Boolean.FALSE));
                    return false;
                }
                lruCache2.put(str, TuplesKt.to((byte) 2, Boolean.FALSE));
                TeenWebMonitor.LIZLLL("teen_illegal_web_load", str);
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final void monitorPopupWindowShow(final PopupWindow popupWindow, View view) {
        final String name;
        Context baseContext;
        final String name2;
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && C1324470kSg.LIZ().LJFF() && popupWindow.hashCode() != TeenPopupWindowMonitor.LIZ) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                name = topActivity.getClass().getName();
            } else {
                name = null;
            }
            if (view != null) {
                baseContext = view.getContext();
            } else {
                baseContext = null;
            }
            Activity activity = null;
            while (baseContext != null) {
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                    if (activity != null) {
                        name2 = activity.getClass().getName();
                        break;
                    }
                } else if (!(baseContext instanceof ContextWrapper)) {
                    break;
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
            }
            name2 = null;
            TeenPopupWindowMonitor.LIZ = popupWindow.hashCode();
            final String name3 = popupWindow.getClass().getName();
            Intrinsics.checkNotNull(name3);
            List<String> listLJ = C1324470kSg.LIZ().LJ();
            if (listLJ != null) {
                Iterator<T> it = listLJ.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) name3, (CharSequence) it.next(), false, 2, (Object) null)) {
                        return;
                    }
                }
            }
            if (C1324470kSg.LIZ().LIZ() && (listLIZLLL = C1324470kSg.LIZ().LIZLLL()) != null) {
                Iterator<T> it2 = listLIZLLL.iterator();
                while (it2.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) name3, (CharSequence) it2.next(), false, 2, (Object) null)) {
                        TeenPopupWindowMonitor.LIZJ("hit_window_name_black_list", name3, name2, name, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                        return;
                    }
                }
            }
            if (topActivity != null && !TeenPopupWindowMonitor.LIZIZ(topActivity)) {
                return;
            }
            if (activity != null && TeenPopupWindowMonitor.LIZIZ(activity)) {
                return;
            }
            if (C1324470kSg.LIZ().LIZ() && activity != null) {
                String simpleName = activity.getClass().getSimpleName();
                List<String> listLJ2 = C335401Bt.LIZ().LJ();
                if (listLJ2 != null && listLJ2.contains(simpleName)) {
                    TeenPopupWindowMonitor.LIZJ("hit_activity_name_black_list", name3, name2, name, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                    return;
                }
            }
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0kSc
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    List<String> listLIZIZ;
                    View contentView = popupWindow.getContentView();
                    if (contentView != null) {
                        contentView.removeOnLayoutChangeListener(this);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (view2 != null) {
                        TeenPopupWindowMonitor.LIZ(view2, arrayList);
                    }
                    String string = arrayList.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    List<String> listLIZJ = C1324470kSg.LIZ().LIZJ();
                    if (listLIZJ != null) {
                        Iterator<T> it3 = listLIZJ.iterator();
                        while (it3.hasNext()) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                return;
                            }
                        }
                    }
                    if (C1324470kSg.LIZ().LIZ() && (listLIZIZ = C1324470kSg.LIZ().LIZIZ()) != null) {
                        Iterator<T> it4 = listLIZIZ.iterator();
                        while (it4.hasNext()) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it4.next(), false, 2, (Object) null)) {
                                TeenPopupWindowMonitor.LIZJ("hit_window_content_black_list", name3, name2, name, string);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                                return;
                            }
                        }
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new TeenPopupWindowMonitor$reportGrayWindowShow$1(name3, name2, name, arrayList, null), 2, null);
                }
            };
            View contentView = popupWindow.getContentView();
            if (contentView == null) {
                return;
            }
            contentView.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }
}
