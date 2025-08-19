package com.ss.android.ugc.aweme.closefriends;

import Y.ACallableS416S0100000_29;
import Y.AConsumerS116S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class CloseUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF(String str) {
        if (str != null && !Intrinsics.areEqual(str, "camera")) {
            return false;
        }
        return true;
    }

    public static boolean LJ(String str) {
        if (!TextUtils.equals(str, "others_homepage") && !Intrinsics.areEqual(str, "others_homepage_tab")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Integer num) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{31, 32, 34, 33}), num);
    }

    public static boolean LIZLLL(String str) {
        if (!TextUtils.equals(str, "message_icon_click") && !TextUtils.equals(str, "homepage_familiar_icon_click") && !TextUtils.equals(str, "online_board") && !TextUtils.equals(str, "homepage_familiar_online_board")) {
            return false;
        }
        return true;
    }

    public static void LJIIIIZZ(RoundedFrameLayout roundedFrameLayout) {
        int iMin = Math.min(ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 480, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius((int) (iMin * 0.09f));
        }
    }

    public static boolean LIZJ(String str, String str2) {
        if ((!TextUtils.equals(str, "close_friends_invitation") && !TextUtils.equals(str, "close_friends_accepttance")) || !Intrinsics.areEqual(str2, "feed")) {
            return false;
        }
        return true;
    }

    public static void LIZ(IMomentPublishModel iMomentPublishModel, Function0 deleteSuccessCallback) {
        Intrinsics.checkNotNullParameter(deleteSuccessCallback, "deleteSuccessCallback");
        if (iMomentPublishModel == null) {
            return;
        }
        Observable.fromCallable(new ACallableS416S0100000_29(iMomentPublishModel, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(iMomentPublishModel, (IMomentPublishModel) deleteSuccessCallback, (Function0<Unit>) 10), 32), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(199), 32));
    }

    public static void LJI(final Activity activity, String cert, Function0 task) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(task, "task");
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            if (Build.VERSION.SDK_INT >= 30) {
                task.invoke();
                return;
            }
            final ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(activity, 59);
            final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(task, (Function0<Unit>) 118);
            if (EzPermission.isGranted(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                aLambdaS913S0100000_29.invoke(Boolean.TRUE);
                return;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with(cert));
            ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0JhP
                public final /* synthetic */ String c = "android.permission.WRITE_EXTERNAL_STORAGE";

                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z) {
                        aLambdaS913S0100000_29.invoke(Boolean.TRUE);
                        return;
                    }
                    if (!ActivityCompat.shouldShowRequestPermissionRationale(activity, this.c)) {
                        aLambdaS843S0100000_12.invoke();
                    }
                    aLambdaS913S0100000_29.invoke(Boolean.FALSE);
                }
            });
        }
    }

    public static void LJII(Context context, final String localFile, final boolean z, final String str) {
        final Activity activity;
        final boolean z2 = true;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing() && !activity.isDestroyed()) {
            LJI(activity, "bpea-familiar_moment_save_storage_permission", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.CloseUtils$saveLocalMomentToAlbumAsync$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    final Activity activity2 = activity;
                    final String str2 = localFile;
                    final boolean z3 = z;
                    final String str3 = str;
                    final boolean z4 = z2;
                    boolean z5 = true;
                    if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNowComponentService().LJIIIZ().getMomentDownloadPicSettings() == null || z3) {
                        z5 = false;
                    }
                    Observable.fromCallable(new Callable() { // from class: X.0LBG
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String str4;
                            boolean zLIZIZ;
                            String str5 = str2;
                            boolean z6 = z3;
                            Context context2 = activity2;
                            String str6 = str3;
                            boolean z7 = z4;
                            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(context2, 154);
                            if (str5 == null) {
                                str4 = "";
                            } else {
                                str4 = str5;
                            }
                            if (!C0HQ8.LJIILL(str4)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("File does not exist file path = ");
                                sb.append(str5);
                                ALog.e("CloseUtils", StringBuilderCache.release(sb));
                                zLIZIZ = false;
                            } else if (!z6) {
                                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNowComponentService().saveLocalMomentToAlbumAsync(context2, str6, str5, null, z7, aLambdaS888S0100000_4);
                                zLIZIZ = true;
                            } else {
                                zLIZIZ = C0LBF.LIZIZ(str5, z6);
                            }
                            return Boolean.valueOf(zLIZIZ);
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS75S0110000_4(z5, (Context) activity2, 2), 32), new AConsumerS116S0100000_29((Function1) new ALambdaS888S0100000_4((Context) activity2, 155), 32));
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
