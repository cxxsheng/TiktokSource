package com.ss.android.ugc.aweme.backflow.textcode;

import O.O;
import X.C20670515no;
import X.C20702515sy;
import X.InterfaceC20668915nY;
import X.InterfaceC20701615sp;
import Y.AContinuationS682S0100000_37;
import Y.AContinuationS687S0100000_42;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class ImageTokenQRCodeViewModel extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public RemoteImageView a;
    public RemoteImageView b;
    public View c;
    public boolean g;
    public TokenShareDialogParams h;
    public boolean i;
    public boolean j;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 123));
    public final CompositeDisposable e = new CompositeDisposable();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final ImageTokenQRCodeViewModel$iQRPresenterView$1 k = new InterfaceC20701615sp() { // from class: com.ss.android.ugc.aweme.backflow.textcode.ImageTokenQRCodeViewModel$iQRPresenterView$1
        @Override // X.InterfaceC20701615sp
        public final void getQRCodeFailed(Exception exc) {
            String message;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getQRCodeFailed, ");
            if (exc != null) {
                message = exc.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            C20670515no.LIZIZ(StringBuilderCache.release(sb));
            this.a.bl1(3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:20:0x005d A[PHI: r1
          0x005d: PHI (r1v18 java.lang.String) = (r1v17 java.lang.String), (r1v20 java.lang.String) binds: [B:17:0x0053, B:19:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r0v25, types: [T, android.net.Uri] */
        @Override // X.InterfaceC20701615sp
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onGetQRCodeInfoSuccess(com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo r14) {
            /*
                Method dump skipped, instructions count: 288
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.textcode.ImageTokenQRCodeViewModel$iQRPresenterView$1.onGetQRCodeInfoSuccess(com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo):void");
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1() {
        /*
            r6 = this;
            java.lang.String r0 = "loadQr, getRQCodeV2"
            X.C20670515no.LIZIZ(r0)
            r5 = 1
            r6.bl1(r5)
            kotlin.Lazy r0 = r6.d
            java.lang.Object r4 = r0.getValue()
            X.15sy r4 = (X.C20702515sy) r4
            com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams r0 = r6.h
            r3 = 0
            if (r0 == 0) goto L38
            int r0 = r0.getSchemaType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L38
            int r2 = r1.intValue()
        L28:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            M extends X.15nZ r0 = r4.a
            X.15p7 r0 = (X.C20678615p7) r0
            r0.LIZIZ(r2, r5, r1, r3)
            return
        L38:
            r2 = 16
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.textcode.ImageTokenQRCodeViewModel.al1():void");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a = null;
        this.b = null;
        this.e.clear();
        C20702515sy c20702515sy = (C20702515sy) this.d.getValue();
        M m2 = c20702515sy.a;
        if (m2 != 0) {
            m2.onDestroy();
        }
        c20702515sy.a = null;
        c20702515sy.b = null;
    }

    public final void Yk1(UrlModel urlModel) {
        String strZk1;
        RemoteImageView remoteImageView;
        if (urlModel != null && (strZk1 = Zk1(urlModel)) != null && strZk1.length() != 0 && (remoteImageView = this.a) != null) {
            FrescoHelper.bindImage(remoteImageView, strZk1);
        }
    }

    public static String Zk1(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            for (String str : urlList) {
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    return str;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return "";
    }

    public final void bl1(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postTokenState ");
        sb.append(i);
        C20670515no.LIZIZ(StringBuilderCache.release(sb));
        if (i == 3) {
            this.i = true;
        }
        this.f.postValue(Integer.valueOf(i));
    }

    public final void cl1(final Function1<? super Boolean, Unit> function1) {
        final View view = this.c;
        if (view == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        C20670515no.LIZIZ("saveViewSnapshotAsFile start");
        final float fMin = Math.min(750 / Math.min(ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 1.0f);
        InterfaceC20668915nY interfaceC20668915nY = new InterfaceC20668915nY() { // from class: X.15nX
            @Override // X.InterfaceC20668915nY
            public final void LIZIZ(Exception exc) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveViewSnapshotAsFile failed, ");
                sb.append(exc.getMessage());
                C20670515no.LIZIZ(StringBuilderCache.release(sb));
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC20668915nY
            public final void LIZ(String str) {
                C20670515no.LIZIZ("saveViewSnapshotAsFile ok");
                this.LIZ.g = true;
                if (str != null && str.length() != 0) {
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    try {
                        new StringBuilder();
                        String strC = O.C(UGFileUtilsKt.getExternalStorageDirectory("/Camera", true), "/share_", new File(str).getName());
                        UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
                        boolean zCopyFile = UGFileUtilsKt.copyFile(str, strC, UGPermissionsCert.LJJI);
                        C2027907qE.LIZ(AppContextManager.INSTANCE.getApplicationContext(), zCopyFile);
                        if (zCopyFile) {
                            str2 = strC;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.tex15.ima86", "satgal", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(4, "ImageTokenShareCompactHelper", "save video fail");
                        new StringBuilder();
                        String strC2 = O.C(UGFileUtilsKt.getExternalStorageDirectory("/Camera", true), "/share_", new File(str).getName());
                        UGPermissionsCert uGPermissionsCert2 = UGPermissionsCert.LIZ;
                        boolean zCopyFile2 = UGFileUtilsKt.copyFile(str, strC2, UGPermissionsCert.LJJI);
                        C2027907qE.LIZ(AppContextManager.INSTANCE.getApplicationContext(), zCopyFile2);
                        if (zCopyFile2) {
                            str2 = strC2;
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        UGPermissionsCert uGPermissionsCert3 = UGPermissionsCert.LIZ;
                        iCommandServiceLIZJ.saveImgFileName(applicationContext, UGFileUtilsKt.convertToAbsPath(str2, false, UGPermissionsCert.LJJI));
                    }
                }
                TokenShareDialogParams tokenShareDialogParams = this.LIZ.h;
                if (tokenShareDialogParams != null) {
                    String targetChannelKey = tokenShareDialogParams.getTargetChannelKey();
                    QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
                    qrCodeSaveEvent.LJIJJ = tokenShareDialogParams.getEnterFrom();
                    qrCodeSaveEvent.LJIJJLI = targetChannelKey;
                    qrCodeSaveEvent.LJIL = "shaped";
                    qrCodeSaveEvent.post();
                }
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            }
        };
        Task taskCallInBackground = Task.callInBackground(new Callable() { // from class: X.05jW
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                float f = fMin;
                View view2 = view;
                C20670515no.LIZIZ("saveViewSnapshotAsFile, start createBitmap, scale=" + f);
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (view2.getWidth() * f), (int) (view2.getHeight() * f), Bitmap.Config.ARGB_8888);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ut.vie48", "lam23vsnasfil10", "java/lang/Exception", ProfileManager.VERSION);
                    C20670515no.LIZIZ("saveViewSnapshotAsFile, createBitmap, error, " + e.getMessage());
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                }
                C20670515no.LIZIZ("saveViewSnapshotAsFile, createBitmap, finish");
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
        });
        Continuation continuation = new Continuation() { // from class: X.0zdm
            @Override // bolts.Continuation
            public final Object then(Task task) {
                float f = fMin;
                View view2 = view;
                if (task.getResult() != null) {
                    C20670515no.LIZIZ("saveViewSnapshotAsFile, draw");
                    Canvas canvas = new Canvas((Bitmap) task.getResult());
                    if (f > 0.0f && f != 1.0f) {
                        canvas.scale(f, f);
                    }
                    view2.draw(canvas);
                    return task.getResult();
                }
                C20670515no.LIZIZ("saveViewSnapshotAsFile, draw skip");
                return null;
            }
        };
        Executor executor = Task.UI_THREAD_EXECUTOR;
        taskCallInBackground.continueWith(continuation, executor).continueWith(new AContinuationS682S0100000_37(view, 1), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS687S0100000_42(interfaceC20668915nY, 0), executor);
    }
}
