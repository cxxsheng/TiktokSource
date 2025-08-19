package com.ss.android.ugc.aweme.account.business.pushverify;

import Y.AConsumerS106S0100000_19;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS127S1100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class PushConfirmHandler {
    public static final Lazy<PushConfirmHandler> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(246));
    public final Set<String> LIZ = new LinkedHashSet();

    /* JADX WARN: Type inference failed for: r0v24, types: [T, io.reactivex.disposables.Disposable] */
    public final void LIZ(String str, String str2) {
        boolean z;
        String host;
        boolean zAreEqual;
        String scheme;
        String host2;
        String[] strArr;
        String scheme2;
        Uri uri;
        String queryParameter;
        String host3;
        if (!CollectionsKt___CollectionsKt.contains(this.LIZ, str2) && str != null && str.length() != 0) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                zAreEqual = false;
            } else {
                Uri uri2 = Uri.parse(str);
                if (uri2 != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                zAreEqual = Intrinsics.areEqual(host, "webview");
            }
            if (zAreEqual && (uri = Uri.parse(str)) != null && (queryParameter = uri.getQueryParameter("url")) != null) {
                Uri uri3 = Uri.parse(queryParameter);
                if (uri3 == null || (host3 = uri3.getHost()) == null) {
                    host3 = "";
                }
                String[] strArr2 = (String[]) PushConfirmSafeUrlHostSettings.LIZIZ.getValue();
                if (strArr2 != null) {
                    for (String str3 : strArr2) {
                        if (!StringsKt__StringsJVMKt.endsWith$default(host3, str3, false, 2, null)) {
                        }
                    }
                    return;
                }
                return;
            }
            if (str != null && str.length() != 0) {
                Uri uri4 = Uri.parse(str);
                if (uri4 != null) {
                    scheme = uri4.getScheme();
                } else {
                    scheme = null;
                }
                if (!Intrinsics.areEqual(scheme, "http")) {
                    Uri uri5 = Uri.parse(str);
                    if (uri5 != null) {
                        scheme2 = uri5.getScheme();
                    } else {
                        scheme2 = null;
                    }
                    if (!Intrinsics.areEqual(scheme2, "https")) {
                        return;
                    }
                }
                Uri uri6 = Uri.parse(str);
                if (uri6 != null && (host2 = uri6.getHost()) != null && (strArr = (String[]) PushConfirmSafeUrlHostSettings.LIZIZ.getValue()) != null) {
                    for (String str4 : strArr) {
                        if (!StringsKt__StringsJVMKt.endsWith$default(host2, str4, false, 2, null)) {
                        }
                    }
                    return;
                }
                return;
            }
            return;
            if (str2 != null) {
                this.LIZ.add(str2);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (!appMonitor.isAppBackground()) {
                SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), str).open();
            } else {
                objectRef.element = appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS127S1100000_1(str, (String) objectRef, (Ref.ObjectRef<Disposable>) 0), 83));
            }
        }
    }
}
