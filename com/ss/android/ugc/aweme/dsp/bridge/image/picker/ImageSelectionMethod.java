package com.ss.android.ugc.aweme.dsp.bridge.image.picker;

import X.AbstractC537600Kvz;
import X.C2199881AwZ;
import X.C536620KuP;
import X.C539050KyK;
import X.C539080KyN;
import X.C681840Qi3;
import X.InterfaceC537610Kw0;
import Y.AConsumerS273S0200000_12;
import Y.AConsumerS99S0100000_12;
import Y.ADListenerS426S0200000_12;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.ui.LoadingDialog;
import io.reactivex.Observable;
import io.reactivex.subjects.AsyncSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0011000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class ImageSelectionMethod extends AbstractC537600Kvz {
    public FragmentActivity d;
    public IActivityResult e;
    public CompletionBlock<InterfaceC537610Kw0> f;
    public boolean g;
    public String h;
    public C539080KyN i = new C539080KyN(0);
    public Integer j;

    public final void LIZLLL(C539050KyK<Unit> c539050KyK) {
        CompletionBlock<InterfaceC537610Kw0> completionBlock = this.f;
        if (completionBlock != null) {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, c539050KyK.LIZ.getValue(), c539050KyK.LIZIZ, null, 4, null);
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final JSBImageResultCode LIZ(File file) {
        if (!file.exists()) {
            return JSBImageResultCode.FILE_NOT_FOUND;
        }
        if (this.i.LIZLLL > 0 && file.length() > this.i.LIZLLL) {
            return JSBImageResultCode.FILE_TOO_LARGE;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
        C539080KyN c539080KyN = this.i;
        int i = c539080KyN.LIZIZ;
        if (i > 0 && options.outWidth < i) {
            return JSBImageResultCode.IMAGE_SIZE_TOO_SMALL;
        }
        int i2 = c539080KyN.LIZJ;
        if (i2 > 0 && options.outHeight < i2) {
            return JSBImageResultCode.IMAGE_SIZE_TOO_SMALL;
        }
        return JSBImageResultCode.SUCCESS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(List<? extends File> list) {
        T loadingDialog;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        FragmentActivity fragmentActivity = this.d;
        if (fragmentActivity != null) {
            loadingDialog = new LoadingDialog(fragmentActivity);
        } else {
            loadingDialog = 0;
        }
        objectRef.element = loadingDialog;
        AsyncSubject asyncSubject = new AsyncSubject();
        Dialog dialog = (Dialog) objectRef.element;
        if (dialog != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialog, new ADListenerS426S0200000_12(objectRef, asyncSubject, 0));
        }
        Dialog dialog2 = (Dialog) objectRef.element;
        if (dialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog2);
        }
        IDspApiHelper iDspApiHelper = (IDspApiHelper) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IDspApiHelper.class));
        if (iDspApiHelper == null) {
            return;
        }
        Observable observableAmb = Observable.amb(CollectionsKt__CollectionsKt.listOf((Object[]) new Observable[]{asyncSubject, Observable.timer(30L, TimeUnit.SECONDS), iDspApiHelper.LIZIZ(String.valueOf(this.j), list)}));
        Intrinsics.checkNotNullExpressionValue(observableAmb, "amb(...)");
        RxExtKt.io2main(observableAmb).subscribe(new AConsumerS273S0200000_12(this, objectRef, 0), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(this, (ImageSelectionMethod) objectRef, (Ref.ObjectRef<LoadingDialog>) 80), 24));
    }

    public final boolean LIZJ(int i, boolean z) {
        AlbumSelectState albumSelectState;
        int i2;
        String str;
        FragmentActivity fragmentActivity = this.d;
        if (fragmentActivity == null) {
            return false;
        }
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS0S0011000_9(z, i, 1));
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(fragmentActivity);
            asyncServiceAsyncSpi.withDialog(fragmentActivity);
            asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(fragmentActivity, creation, 23));
            return true;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(15);
        c681840Qi3.LIZJ = "album_upload";
        if (z) {
            albumSelectState = AlbumSelectState.ONLY_MULTI_PHOTO;
        } else {
            albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
        }
        c681840Qi3.LJJIIJ(albumSelectState);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
        if (z) {
            i2 = i;
        } else {
            i2 = 1;
        }
        c681840Qi3.LJFF(1, i2);
        if (z) {
            str = String.format("最多可选择%d张图片", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "请选择一张图片";
        }
        c681840Qi3.LJIIL(str);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putBoolean("key_photo_select_show_gif", false);
        AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi(fragmentActivity);
        asyncServiceAsyncSpi2.withDialog(fragmentActivity);
        asyncServiceAsyncSpi2.execute(new ALambdaS482S0200000_9(fragmentActivity, bundleLIZLLL, 24));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(int r12, int r13, android.content.Intent r14) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.bridge.image.picker.ImageSelectionMethod.LJ(int, int, android.content.Intent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0143  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r21, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r22, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r23) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.bridge.image.picker.ImageSelectionMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    public final void LIZIZ(final FragmentActivity fragmentActivity, final String[] strArr, final String str, final boolean z, final Function0<Unit> function0) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            if (EzPermission.isGranted(fragmentActivity, str2)) {
                arrayList.add(str2);
            }
        }
        if (!z ? strArr.length != arrayList.size() : !C536620KuP.LIZIZ(arrayList)) {
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(fragmentActivity, TokenCert.Companion.with("bpea-musician_upload_jsb"));
            ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(strArr, strArr.length));
            ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: com.ss.android.ugc.aweme.dsp.bridge.image.picker.ImageSelectionMethod$checkPermission$1
                @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                public final void onPermanentDenied(List<String> deniedList, final Continuation<? super Boolean> continuation) {
                    boolean zContains;
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    Intrinsics.checkNotNullParameter(continuation, "continuation");
                    if (z) {
                        if (TargetSdkAdaptKt.needAdaptToTarget34() && !Intrinsics.areEqual((Object) null, Boolean.FALSE)) {
                            if (!deniedList.contains("android.permission.READ_MEDIA_IMAGES") || !deniedList.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                                return;
                            }
                        } else {
                            if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                                zContains = deniedList.contains("android.permission.READ_MEDIA_IMAGES");
                            } else {
                                zContains = deniedList.contains("android.permission.READ_EXTERNAL_STORAGE");
                            }
                            if (!zContains) {
                                return;
                            }
                        }
                    }
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                    duxAlertDialogBuilder.message("是否需要跳转至权限设置页");
                    duxAlertDialogBuilder.title(str);
                    duxAlertDialogBuilder.negativeButton("取消", new ALambdaS939S0100000_2(booleanRef, 28));
                    duxAlertDialogBuilder.positiveButton("去授权", new ALambdaS939S0100000_2(booleanRef, 29));
                    duxAlertDialogBuilder.onDismiss(new DialogInterface.OnDismissListener() { // from class: X.094d
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            Continuation<Boolean> continuation2 = continuation;
                            boolean z2 = true;
                            if (!booleanRef.element) {
                                z2 = false;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z2);
                            Result.m1866constructorimpl(boolValueOf);
                            continuation2.resumeWith(boolValueOf);
                        }
                    });
                    duxAlertDialogBuilder.cancelable(true);
                    duxAlertDialogBuilder.show();
                }
            });
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KyI
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z2, List<String> grantList, List<String> list) {
                    Intrinsics.checkNotNullParameter(grantList, "grantList");
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    if (z && C536620KuP.LIZIZ(grantList)) {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                            return;
                        }
                        return;
                    }
                    if (!z && grantList.size() == strArr.length) {
                        Function0<Unit> function03 = function0;
                        if (function03 == null) {
                            return;
                        }
                        function03.invoke();
                        return;
                    }
                    this.LIZLLL(new C539050KyK<>(JSBImageResultCode.PERMISSON_DENIED, (String) null, 6));
                }
            });
            return;
        }
        function0.invoke();
    }
}
