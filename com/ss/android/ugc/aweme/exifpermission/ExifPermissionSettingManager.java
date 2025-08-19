package com.ss.android.ugc.aweme.exifpermission;

import X.InterfaceC411510Fy6;
import Y.AConsumerS97S0100000_9;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingApi;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ExifPermissionSettingManager {
    public static final List<InterfaceC411510Fy6> LIZ = new ArrayList();

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exif_permission_setting");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZJ(int i) {
        LIZIZ().storeInt("disable_post_item_location", i);
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC411510Fy6) it.next()).onChange(i);
        }
    }

    @JvmStatic
    public static final Observable<BaseResponse> LIZ(boolean z) {
        ExifPermissionSettingApi.Api api = ExifPermissionSettingApi.LIZ;
        Observable<BaseResponse> observableDoOnError = ExifPermissionSettingApi.LIZ.setSetting("disable_post_item_location", !z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS20S0010000_9(z, 1), 16)).doOnError(new AConsumerS97S0100000_9(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingManager$changeExifPermissionSettingTo$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeExifPermissionSettingTo doOnError() ");
                sb.append(th);
                CrashlyticsWrapper.logExcludePoorDevice(6, "ExifPermission", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 16));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
