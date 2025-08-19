package com.ss.android.ugc.aweme.feed.detail_page_panel.utils;

import X.C01MZ;
import X.C2177071A2c;
import X.InterfaceC21721819sz;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.ss.android.common.applog.TeaAgent;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes21.dex */
public interface ZlinkUtils {
    public static final Companion LIZ = Companion.LIZ;

    @GET("api/click_event")
    Observable<C01MZ> clickEvent(@Query("db") String str, @Query("dm") String str2, @Query("sw") String str3, @Query("sh") String str4, @Query("nw") String str5, @Query("did") String str6, @Query("device_id") String str7, @Query("link") String str8, @Query("scheme") String str9, @Query("zlinkData") String str10);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ZlinkUtils> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(850));

        public static Observable LIZ(String link, String scheme, String aid) {
            Integer numValueOf;
            String str;
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(aid, "aid");
            ZlinkApi.INSTANCE.generateCBToken(link, scheme, new InterfaceC21721819sz() { // from class: X.0jJW
                @Override // X.InterfaceC21721819sz
                public final void onFailed(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                }

                @Override // X.InterfaceC21721819sz
                public final void onSuccess(String token) {
                    Intrinsics.checkNotNullParameter(token, "token");
                }
            }, true);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            DisplayMetrics displayMetrics = appContextManager.getApplicationContext().getResources().getDisplayMetrics();
            SAppContext.LIZ.context();
            ZlinkUtils value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ZlinkUtils zlinkUtils = value;
            String str2 = Build.BRAND;
            String str3 = Build.MODEL;
            StringBuilder sb = StringBuilderCache.get();
            Integer numValueOf2 = null;
            if (displayMetrics != null) {
                numValueOf = Integer.valueOf(displayMetrics.widthPixels);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append("px");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            if (displayMetrics != null) {
                numValueOf2 = Integer.valueOf(displayMetrics.heightPixels);
            }
            sb2.append(numValueOf2);
            sb2.append("px");
            String strRelease2 = StringBuilderCache.release(sb2);
            NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(appContextManager.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(networkType, "getNetworkType(...)");
            switch (C2177071A2c.LIZ[networkType.ordinal()]) {
                case 1:
                case 2:
                    str = "UNKNOWN";
                    break;
                case 3:
                    str = "MOBILE";
                    break;
                case 4:
                    str = "2G";
                    break;
                case 5:
                case 6:
                case 7:
                    str = "3G";
                    break;
                case 8:
                    str = "4G";
                    break;
                case 9:
                    str = "5G";
                    break;
                case 10:
                case 11:
                case 12:
                    str = "WIFI";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return zlinkUtils.clickEvent(str2, str3, strRelease, strRelease2, str, TeaAgent.getServerDeviceId(), TeaAgent.getServerDeviceId(), link, scheme, null);
        }
    }
}
