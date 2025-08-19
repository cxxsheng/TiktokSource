package com.ss.android.ugc.aweme.openplatform.utils;

import X.C500380Jd3;
import X.C531730KmW;
import X.C535890KtE;
import X.C537720KwB;
import X.C681840Qi3;
import Y.ACallableS47S0300000_9;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.service.ProfileDependentComponentImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class ChooseMediaHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-openplatform_camera_request_permission"));
        ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KuN
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                String path;
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (z) {
                    Function5<Activity, Fragment, Integer, String, String, Unit> function5LJIILJJIL = ProfileDependentComponentImpl.LJIJ().LJIILJJIL();
                    Activity activity2 = activity;
                    File fileLIZ = C537720KwB.LIZ(activity);
                    if (fileLIZ == null || (path = fileLIZ.getPath()) == null) {
                        path = "";
                    }
                    function5LJIILJJIL.invoke(activity2, null, 20002, path, "head.data");
                    return;
                }
                DmtToast.makeNeutralToast(activity, "拍摄照片需要拍照权限").show();
            }
        });
    }

    public static void LJ(Activity activity) {
        String str = "";
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            String strLIZ = C500380Jd3.LIZ();
            if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                Creation creation = CreationDslKt.creation(new ALambdaS60S1000000_9(strLIZ, 13));
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi.withDialog(activity);
                AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(activity, creation, 48));
                asyncResultExecute.onSuccess(AFLambdaS365S0000000_12.get$arr$(545));
                asyncResultExecute.onFailure(AFLambdaS365S0000000_12.get$arr$(546));
                return;
            }
            C681840Qi3 c681840Qi3 = new C681840Qi3(15);
            c681840Qi3.LIZIZ = strLIZ;
            c681840Qi3.LIZLLL = "";
            c681840Qi3.LIZJ = "";
            c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, 1);
            c681840Qi3.LJIIL("最多选择1张图片");
            c681840Qi3.LJIILLIIL(UGCMonitor.TYPE_PHOTO);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
            AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi2.withDialog(activity);
            AsyncResult<R> asyncResultExecute2 = asyncServiceAsyncSpi2.execute(new ALambdaS485S0200000_12(activity, bundleLIZLLL, 226));
            asyncResultExecute2.onSuccess(AFLambdaS365S0000000_12.get$arr$(547));
            asyncResultExecute2.onFailure(AFLambdaS365S0000000_12.get$arr$(548));
        } catch (Exception e) {
            try {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.cho4", "stchomedac", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                C531730KmW.LIZ(activity, null, 20001);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ut.cho4", "stchomedac", "java/lang/Exception", ProfileManager.VERSION);
                String message = e2.getMessage();
                if (message != null) {
                    str = message;
                }
                ALog.i("ChooseMediaHelper", str);
            }
        }
    }

    public static void LIZ(Context context, String headDir) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headDir, "headDir");
        String str = headDir + "/head.data";
        File file = new File(str);
        if (!file.exists()) {
            try {
                File file2 = new File(headDir);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.cho4", "hcamacres", "java/io/IOException", ProfileManager.VERSION);
                ALog.e("ChooseMediaHelper", "handleCameraActivityResult fail " + e);
                CrashlyticsWrapper.catchException(e);
                return;
            }
        }
        LJFF(context, str);
    }

    public static void LJFF(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return;
        }
        float fDip2Px = UIUtils.dip2Px(context, 30.0f);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//profile/crop");
        smartRouteBuildRoute.withParam("original_url", str);
        smartRouteBuildRoute.withParam("is_oval", true);
        smartRouteBuildRoute.withParam("rect_ratio", 1.0f);
        smartRouteBuildRoute.withParam("rect_margin", fDip2Px);
        smartRouteBuildRoute.withParam("extra_min_width", 250);
        smartRouteBuildRoute.withParam("extra_min_height", 250);
        smartRouteBuildRoute.withParam("extra_is_from_camera", true);
        smartRouteBuildRoute.withParam("extra_disallow_avatar_story", true);
        smartRouteBuildRoute.withParam("enter_from", "auth_new_avatar");
        smartRouteBuildRoute.withParam("extra_request_code", 20003);
        smartRouteBuildRoute.open(20003);
    }

    public static void LIZJ(Context context, Intent intent, final Function1 handleResultFile) {
        Uri data;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handleResultFile, "handleResultFile");
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Task.callInBackground(new ACallableS47S0300000_9(context, data, objectRef, 3)).continueWith(new Continuation() { // from class: X.02e2
            @Override // bolts.Continuation
            public final Object then(Task task) {
                handleResultFile.invoke(objectRef.element);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZIZ(Context context, Intent intent, String headDir) {
        MediaModel mediaModel;
        Uri uri;
        String strLJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headDir, "headDir");
        if (intent == null) {
            return;
        }
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra != null && (!parcelableArrayListExtra.isEmpty()) && (mediaModel = (MediaModel) parcelableArrayListExtra.get(0)) != null && !TextUtils.isEmpty(mediaModel.getFileLocalUriPath()) && (uri = Uri.parse(mediaModel.getFileLocalUriPath())) != null) {
            if (!C537720KwB.LJ(context, uri) || (strLJI = C535890KtE.LJI(context, uri, headDir)) == null) {
                return;
            }
            LJFF(context, strLJI);
            return;
        }
        ALog.i("ChooseMediaHelper", "uri is null");
    }
}
