package com.ss.android.ugc.aweme.discover.absettings;

import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_local_test_toast_settings")
/* loaded from: classes.dex */
public final class SearchLocalTestToastSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLocalTestToastSettings$isTest$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchLocalTestToastSettings$isTest$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return false;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchLocalTestToastSettings$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchLocalTestToastSettings$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (SettingsManager.getInstance().getIntValue("search_local_test_toast_settings", 0) > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public static void LIZ(FragmentActivity context) {
        final String str = "enablePendingUIOpt";
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchLocalTestToastSettings$localToast$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), str, 0));
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
