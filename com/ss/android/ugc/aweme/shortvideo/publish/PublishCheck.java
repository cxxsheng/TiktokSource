package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C1DRD;
import X.C2268221DjV;
import X.InterfaceC428000Gjb;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS25S2000000_18;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes11.dex */
public final class PublishCheck {
    public static final PublishCheck LIZ = new PublishCheck();
    public static PublishCheckModel LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static float LJFF;
    public static volatile boolean LJI;
    public static boolean LJII;
    public static Function1<? super Boolean, Unit> LJIIIIZZ;

    @JvmStatic
    public static final void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @JvmStatic
    public static final void LJIIJJI() {
        LJII = false;
        LIZIZ = null;
        LIZJ = null;
        LJ = null;
        LJFF = 0.0f;
    }

    public static final boolean LIZIZ() {
        String str;
        String str2 = LIZJ;
        if (str2 == null || str2.length() == 0 || (str = LJ) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_publish_assistant", 31744, false) && C2268221DjV.LIZ().LJIJJLI().getEnablePreUploadByUser(true) && CreativeLoginDSLKt.LJFF()) {
            return true;
        }
        return false;
    }

    public static String LJ() {
        int size;
        List<String> listLJJLIIJ;
        List<String> listLJJLIIJ2;
        if (LIZIZ == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        PublishCheckModel publishCheckModel = LIZIZ;
        int i = 0;
        if (publishCheckModel != null && (listLJJLIIJ2 = publishCheckModel.LJJLIIJ()) != null) {
            size = listLJJLIIJ2.size();
        } else {
            size = 0;
        }
        PublishCheckModel publishCheckModel2 = LIZIZ;
        if (publishCheckModel2 != null && (listLJJLIIJ = publishCheckModel2.LJJLIIJ()) != null) {
            for (Object obj : listLJJLIIJ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb.append((String) obj);
                if (i < size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i = i2;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void LJFF(int i) {
        CreativeMonitorExperiment.LJII("dismiss_post_review_hint", new ALambdaS33S0001000_18(i, 0));
    }

    @JvmStatic
    public static final void LIZ(Function1<? super PublishCheckModel, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (!LIZLLL() || !LIZIZ()) {
            return;
        }
        PublishCheckModel publishCheckModel = LIZIZ;
        if (publishCheckModel != null) {
            Intrinsics.checkNotNull(publishCheckModel);
            if (publishCheckModel.LJJLIIIJLLLLLLLZ()) {
                PublishCheckModel publishCheckModel2 = LIZIZ;
                Intrinsics.checkNotNull(publishCheckModel2);
                onSuccess.invoke(publishCheckModel2);
                return;
            }
        }
        if (LJI) {
            return;
        }
        LJI = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PublishCheck$check$1(onSuccess, null), 3, null);
    }

    @JvmStatic
    public static final void LJI(String creationId, String uploadUri) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(uploadUri, "uploadUri");
        if (LIZLLL()) {
            CreativeMonitorExperiment.LJII("trigger_post_review", new ALambdaS25S2000000_18(creationId, uploadUri, 1));
        }
    }

    public static void LJIIJ(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = str;
        c1drd.LIZIZ(activity.getString(R.string.__res_0x7f1171fc), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck$showDialog$builder$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CreativeMonitorExperiment.LJII("click_post_review_detail", AFLambdaS375S0000000_18.get$arr$(87));
            }
        });
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(activity, 1816, c1drd);
        TextView textViewLIZ = interfaceC428000GjbLIZ.LIZ();
        if (textViewLIZ != null) {
            textViewLIZ.setGravity(17);
        }
        interfaceC428000GjbLIZ.show();
    }

    @JvmStatic
    public static final DuxPopupNotice LJIIIIZZ(FragmentActivity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || LJII) {
            return null;
        }
        LJII = true;
        CreativeMonitorExperiment.LJII("show_post_review_hint", AFLambdaS375S0000000_18.get$arr$(83));
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, NoticeBizProxy.INSTANCE.getCREATIVE_PUBLISH_CHECK());
        builder.setLeftTitle(str);
        builder.setRightTitle("查看");
        builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(408));
        builder.setDuration(8000L);
        builder.setLeftIcon(R.drawable.__res_0x7f082d41);
        builder.setPopViewClickAction(new ALambdaS143S1100000_18((Activity) activity, str2, 23));
        DuxPopupNotice duxPopupNoticeBuild = builder.build();
        duxPopupNoticeBuild.show();
        return duxPopupNoticeBuild;
    }

    @JvmStatic
    public static final <T> T LJIIIZ(Activity activity, String str, String str2, Function1<? super Function1<? super DuxPopupNotice.Builder, Unit>, ? extends T> noticeShowHook) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(noticeShowHook, "noticeShowHook");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || LJII) {
            return null;
        }
        LJII = true;
        CreativeMonitorExperiment.LJII("show_post_review_hint", AFLambdaS375S0000000_18.get$arr$(85));
        return noticeShowHook.invoke(new ALambdaS39S2100000_18(str, activity, str2, 7));
    }

    @JvmStatic
    public static final void LIZJ(String zipUrl, String creationId, float f, final Function1<? super PublishCheckModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (!LIZLLL()) {
            return;
        }
        LIZJ = zipUrl;
        LJ = creationId;
        LJFF = f;
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((PublishCheckApi) CreativeNetworkFactory.LIZ(strLIZIZ, PublishCheckApi.class, 1313, null)).checkPublish(zipUrl, creationId, f).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PublishCheckModel>() { // from class: X.0TFQ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onNext(PublishCheckModel publishCheckModel) {
                PublishCheckModel response = publishCheckModel;
                Intrinsics.checkNotNullParameter(response, "response");
                Function1<PublishCheckModel, Unit> function12 = function1;
                PublishCheck.LIZIZ = response;
                Intrinsics.checkNotNull(response);
                if (response.LJJLIIIJLLLLLLLZ() && function12 != null) {
                    PublishCheckModel publishCheckModel2 = PublishCheck.LIZIZ;
                    Intrinsics.checkNotNull(publishCheckModel2);
                    function12.invoke(publishCheckModel2);
                }
            }
        });
    }
}
