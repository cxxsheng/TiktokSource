package com.bytedance.ies.ugc.classroom_host_impl.platform;

import X.C0K5G;
import X.C1516405pv;
import X.C681840Qi3;
import Y.ACListenerS247S0200000_12;
import Y.ACListenerS540S0100000_12;
import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.webkit.MimeTypeMap;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.filepicker.CameraParam;
import com.bytedance.classroom.hostapi.dependency.filepicker.FilePickInfo;
import com.bytedance.classroom.hostapi.dependency.filepicker.ImagePickParam;
import com.bytedance.classroom.hostapi.platform.IHostFilePicker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class ClassroomHostFilePicker implements IHostFilePicker {
    public final String LIZ = "EditorCompileAndClosePageFlowControl";
    public final String LIZIZ = "AwemeClassroomFlowControlNextService";
    public final String LIZJ = "aweme_classroom";
    public AlertDialog LIZLLL;

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostFilePicker
    public final void openCamera(FragmentActivity activity, CameraParam param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12(activity, this, param, 6));
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostFilePicker
    public final void pickAudio(final FragmentActivity activity, final C0K5G callback) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Build.VERSION.SDK_INT >= 34) {
            str = "android.permission.READ_MEDIA_AUDIO";
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity);
        ezPermissionRequestBuilderWith.permissions(listListOf);
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker.pickAudio.1
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (z) {
                    final ClassroomHostFilePicker classroomHostFilePicker = this;
                    final C0K5G c0k5g = callback;
                    C1516405pv c1516405pv = new C1516405pv(new Function4<Context, Integer, Integer, Intent, Unit>() { // from class: com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker$pickAudio$1$proxyRequestFragment$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Context context, Integer num, Integer num2, Intent intent) {
                            Uri data;
                            String strConvertUriToPath;
                            Context context2 = context;
                            int iIntValue = num.intValue();
                            int iIntValue2 = num2.intValue();
                            Intent intent2 = intent;
                            Intrinsics.checkNotNullParameter(context2, "context");
                            ClassroomHostFilePicker classroomHostFilePicker2 = classroomHostFilePicker;
                            C0K5G c0k5g2 = c0k5g;
                            classroomHostFilePicker2.getClass();
                            if (iIntValue == 124 && iIntValue2 == -1 && intent2 != null && (data = intent2.getData()) != null && (strConvertUriToPath = BdFileUtils.convertUriToPath(context2, data)) != null) {
                                c0k5g2.LIZ(CollectionsKt__CollectionsJVMKt.listOf(ClassroomHostFilePicker.LIZIZ(3, strConvertUriToPath, null)));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.add(c1516405pv, (String) null);
                    fragmentTransactionBeginTransaction.commitNow();
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension("mp3");
                    if (mimeTypeFromExtension == null) {
                        mimeTypeFromExtension = "audio/mpeg";
                    }
                    Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(mimeTypeFromExtension);
                    Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
                    c1516405pv.startActivityForResult(type, 124, ActivityOptionsCompat.LIZIZ(R.anim.slide_in_bottom, R.anim.__res_0x7f010257, activity).toBundle());
                    return;
                }
                ClassroomHostFilePicker classroomHostFilePicker2 = this;
                AlertDialog alertDialogCreate = classroomHostFilePicker2.LIZLLL;
                if (alertDialogCreate == null) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                    builder.setMessage(R.string.__res_0x7f110662);
                    builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS540S0100000_12(this, 0));
                    builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS247S0200000_12(activity, this, 2));
                    alertDialogCreate = builder.create();
                    Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
                }
                classroomHostFilePicker2.LIZLLL = alertDialogCreate;
                AlertDialog alertDialog = this.LIZLLL;
                if (alertDialog == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
            }
        });
    }

    public static FilePickInfo LIZ(Context context, MediaModel mediaModel) {
        FilePickInfo filePickInfo = new FilePickInfo();
        filePickInfo.LJFF(mediaModel.getId());
        int type = mediaModel.getType();
        int i = 1;
        if (type != 1) {
            if (type != 4) {
                i = 0;
            }
        } else {
            i = 2;
        }
        filePickInfo.LJIIJJI(i);
        filePickInfo.LJIIIZ(mediaModel.getFileName());
        filePickInfo.LJIIJ(mediaModel.getFileSize());
        filePickInfo.LJIIIIZZ(mediaModel.getMimeType());
        String fileLocalUriPath = mediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNull(fileLocalUriPath);
        if (StringsKt__StringsJVMKt.startsWith$default(fileLocalUriPath, "/", false, 2, null)) {
            fileLocalUriPath = Uri.fromFile(new File(fileLocalUriPath)).toString();
        }
        filePickInfo.LJI(fileLocalUriPath);
        filePickInfo.LJII(BdFileUtils.convertUriToPath(context, Uri.parse(mediaModel.getFileLocalUriPath())));
        filePickInfo.setDuration(mediaModel.getDuration());
        return filePickInfo;
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostFilePicker
    public final void pickPhoto(FragmentActivity activity, final ImagePickParam param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        C1516405pv c1516405pv = new C1516405pv(new Function4<Context, Integer, Integer, Intent, Unit>() { // from class: com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker$pickPhoto$proxyRequestFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Context context, Integer num, Integer num2, Intent intent) {
                ArrayList arrayList;
                ArrayList parcelableArrayListExtra;
                Context context2 = context;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Intent intent2 = intent;
                Intrinsics.checkNotNullParameter(context2, "context");
                ClassroomHostFilePicker classroomHostFilePicker = this.this$0;
                C0K5G c0k5g = param.LIZ;
                classroomHostFilePicker.getClass();
                if (iIntValue == 123 && iIntValue2 == -1 && c0k5g != null) {
                    if (intent2 != null && (parcelableArrayListExtra = intent2.getParcelableArrayListExtra("key_choose_media_data")) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parcelableArrayListExtra, 10));
                        Iterator it = parcelableArrayListExtra.iterator();
                        while (it.hasNext()) {
                            MediaModel mediaModel = (MediaModel) it.next();
                            Intrinsics.checkNotNull(mediaModel);
                            arrayList.add(ClassroomHostFilePicker.LIZ(context2, mediaModel));
                        }
                    } else {
                        arrayList = null;
                    }
                    c0k5g.LIZ(arrayList);
                }
                return Unit.INSTANCE;
            }
        });
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(c1516405pv, (String) null);
        fragmentTransactionBeginTransaction.commitNow();
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS485S0200000_12(this, param, 11));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(c1516405pv, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(15);
        c681840Qi3.LIZIZ = UUID.randomUUID().toString();
        String str = this.LIZJ;
        c681840Qi3.LIZLLL = str;
        c681840Qi3.LIZJ = str;
        c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        c681840Qi3.LJFF(param.LIZIZ, param.LIZJ);
        c681840Qi3.LJIILLIIL("all");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().startChooseMediaActivityForResult(c1516405pv, c681840Qi3.LIZLLL(), 123);
    }

    public static FilePickInfo LIZIZ(int i, String str, String str2) {
        String str3;
        long j;
        File file = new File(str);
        if (str2 != null) {
            File file2 = new File(str2, file.getName());
            file.renameTo(file2);
            file = file2;
        }
        FilePickInfo filePickInfo = new FilePickInfo();
        filePickInfo.LJIIJJI(i);
        filePickInfo.LJIIIZ(file.getName());
        filePickInfo.LJIIJ(file.length());
        filePickInfo.LJI(Uri.fromFile(file).toString());
        filePickInfo.LJII(file.getAbsolutePath());
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str3 = null;
                } else {
                    str3 = "audio/*";
                }
            } else {
                str3 = "image/*";
            }
        } else {
            str3 = "video/*";
        }
        filePickInfo.LJIIIIZZ(str3);
        if (i != 1 && i != 3) {
            return filePickInfo;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(filePickInfo.LIZIZ());
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                j = Long.parseLong(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
            } else {
                j = 0;
            }
            filePickInfo.setDuration(j);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return filePickInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.pla.cla20", "trmovandtra2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return filePickInfo;
        }
    }
}
