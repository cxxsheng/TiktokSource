package com.ss.android.ugc.aweme.services.external.ability;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.SurfaceHolder;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.aweme.services.bean.QuitRecordPageParams;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public interface IAVCameraService {

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
    }

    public interface IAVCameraReadyCallback<T> {
        void finish(T t2);
    }

    boolean canAddCameraWidgetPop(Context context, String str, String str2, String str3);

    IAVCameraView createAVCameraView(AppCompatActivity appCompatActivity);

    void getScanner(boolean z, Context context, SurfaceHolder surfaceHolder, Cert cert, Cert cert2, IAVCameraReadyCallback<IQRCodeScanner> iAVCameraReadyCallback);

    void getScannerForQR(Context context, SurfaceHolder surfaceHolder, Cert cert, Cert cert2, IAVCameraReadyCallback<IQRCodeScanner> iAVCameraReadyCallback, Fragment fragment);

    boolean isCameraWidgetPopInToday();

    boolean isRecordPermissionAllow(Context context);

    void jumpToRecordActivity(Context context, Uri uri, String str, Intent intent, boolean z);

    BehaviorSubject<QuitRecordPageParams> observeQuitRecordPage();

    void onUIFirstFrameListener(View view, Function0<Unit> function0);

    void openAddCameraWidgetPop(Context context, String str, String str2, String str3);

    void quitRecordPage(QuitRecordPageParams quitRecordPageParams);

    void saveCameraWidgetEffectPathExitCount();
}
