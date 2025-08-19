package com.ss.android.ugc.aweme.profile.presenter;

import X.C0L02;
import X.C0L5F;
import X.C19512111Fk;
import X.C2376871HuM;
import X.C536390Ku2;
import X.C536420Ku5;
import X.C536580KuL;
import X.C537320KvX;
import X.C539520Kz5;
import X.C539620KzF;
import X.C539650KzI;
import X.InterfaceC2201201Ayh;
import X.InterfaceC539640KzH;
import X.InterfaceC539680KzL;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS33S1000000_12;
import Y.AObjectS303S0100000_12;
import Y.ARunnableS348S0100000_12;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditAvatarHelper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.UpdateAvatarExtraParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarFileSelectEditController;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AvatarPresenter implements C0L02, InterfaceC2201201Ayh {
    public InterfaceC539640KzH mAccountHelper;
    public String mFilePath;
    public WeakHandler mHandler;
    public InterfaceC539680KzL mView;
    public String secureFrameFilePath;
    public String secureFrameUploadedFileUri;
    public long startUploadTime;
    public List<C2376871HuM> uploadParams;
    public HashMap<String, String> extraMob = new HashMap<>();
    public boolean isLatestAvatarChooseFromCamera = false;
    public String mobEnterFrom = "";
    public String mobEnterMethod = "";
    public AvatarFileSelectEditController avatarFileSelectController = null;

    public void clearFilePath() {
        this.mFilePath = null;
    }

    @Override // X.C0L02
    public void onUploadAvatar() {
    }

    @Override // X.InterfaceC2201201Ayh
    public InterfaceC539640KzH getHeadUploadHelper() {
        return this.mAccountHelper;
    }

    private void resetUploadAvatarSecureInfo() {
        setSecureFrameUploadedFileUri("");
        this.secureFrameFilePath = "";
    }

    @Override // X.InterfaceC2201201Ayh
    public void dismissProgressDialog() {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null) {
            interfaceC539640KzH.dismissProgressDialog();
        }
    }

    public void showProgressDialog() {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null) {
            interfaceC539640KzH.LJJIJ();
        }
    }

    public void onClickEnterpriseBackgroundImage() {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH == null) {
            return;
        }
        interfaceC539640KzH.LJIILLIIL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadAvatar$1() {
        if (this.mAccountHelper != null && !TextUtils.isEmpty(this.mFilePath)) {
            this.mAccountHelper.LJIL(this.mFilePath);
        }
    }

    public AvatarPresenter() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AvatarPresenter_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    @Override // X.InterfaceC2201201Ayh
    public void uploadAvatar() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call uploadAvatar no param, mFilePath:");
        sb.append(this.mFilePath);
        C536390Ku2.LIZ(StringBuilderCache.release(sb));
        this.startUploadTime = System.currentTimeMillis();
        if (TextUtils.isEmpty(this.secureFrameFilePath)) {
            InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
            if (interfaceC539640KzH != null) {
                interfaceC539640KzH.LJIL(this.mFilePath);
            }
            resetUploadAvatarSecureInfo();
            return;
        }
        uploadAvatar(new C539620KzF(this.mFilePath, this.secureFrameFilePath));
    }

    @Override // X.InterfaceC2201201Ayh
    public void bindView(InterfaceC539680KzL interfaceC539680KzL) {
        this.mView = interfaceC539680KzL;
    }

    @Override // X.InterfaceC2201201Ayh
    public void chooseImage(int i) {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null) {
            interfaceC539640KzH.LJIIJ(i);
        }
    }

    @Override // X.InterfaceC2201201Ayh
    public void chooseImageAfterPermissionReady(int i) {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null) {
            interfaceC539640KzH.LJIILL(i);
        }
    }

    @Override // X.InterfaceC2201201Ayh
    public void enableGalleryActivityAnimation(boolean z) {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null) {
            interfaceC539640KzH.LJIJI();
        }
    }

    private void doOnUploadAvatarFailed(Exception exc) {
        InterfaceC539680KzL interfaceC539680KzL = this.mView;
        if (interfaceC539680KzL != null) {
            interfaceC539680KzL.onAvatarUploadFailed(exc);
        }
        C539520Kz5.LIZIZ();
        resetUploadAvatarSecureInfo();
    }

    @Override // X.C0L02
    public void onChooseAvatar(String str) {
        this.mFilePath = str;
        InterfaceC539680KzL interfaceC539680KzL = this.mView;
        if (interfaceC539680KzL != null) {
            interfaceC539680KzL.onChooseAvatarSuccess(str);
        }
    }

    @Override // X.InterfaceC2201201Ayh
    public void onClickUploadAvatarImage(int i) {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH == null) {
            return;
        }
        interfaceC539640KzH.onClickUploadAvatarImage(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$startChangeAvatarWithCameraOpt$0(C536580KuL c536580KuL) {
        boolean z;
        if (c536580KuL.LIZIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        this.isLatestAvatarChooseFromCamera = z;
        if (c536580KuL.LIZ == 1 && this.mView != null) {
            this.secureFrameFilePath = c536580KuL.LIZLLL;
            onChooseAvatar(c536580KuL.LIZJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadAvatar$3(Throwable th) {
        String message;
        if (th == null) {
            message = "error";
        } else {
            message = th.getMessage();
        }
        doOnUploadAvatarFailed(new RuntimeException(message));
    }

    private void putUpdateAvatarExtraParam(AvatarUri avatarUri) {
        if (avatarUri == null) {
            return;
        }
        UpdateAvatarExtraParam updateAvatarExtraParam = new UpdateAvatarExtraParam();
        updateAvatarExtraParam.setEnterFrom(this.mobEnterFrom);
        updateAvatarExtraParam.setEnterMethod(this.mobEnterMethod);
        updateAvatarExtraParam.setChooseFromCamera(this.isLatestAvatarChooseFromCamera);
        avatarUri.setUpdateAvatarExtraParam(updateAvatarExtraParam);
    }

    private void setSecureFrameUploadedFileUri(String str) {
        if (!TextUtils.equals(str, this.secureFrameUploadedFileUri)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("avatarPresenter setSecureFrameUploadedFileUri, ");
            sb.append(str);
            C536390Ku2.LIZ(StringBuilderCache.release(sb));
        }
        this.secureFrameUploadedFileUri = str;
    }

    public void startChangeAvatarWithCameraOpt(C539650KzI c539650KzI) {
        LifecycleOwner lifecycleOwner = c539650KzI.LJII;
        if (lifecycleOwner == null) {
            Activity activity = c539650KzI.LIZIZ;
            if (activity instanceof FragmentActivity) {
                lifecycleOwner = (ComponentActivity) activity;
            } else {
                lifecycleOwner = null;
            }
        }
        if (this.avatarFileSelectController == null && lifecycleOwner != null) {
            AvatarFileSelectEditController avatarFileSelectEditController = new AvatarFileSelectEditController(lifecycleOwner, new C536420Ku5(c539650KzI.LJ, c539650KzI.LJFF));
            this.avatarFileSelectController = avatarFileSelectEditController;
            avatarFileSelectEditController.c = new AObjectS303S0100000_12(this, 18);
        }
        AvatarFileSelectEditController avatarFileSelectEditController2 = this.avatarFileSelectController;
        if (avatarFileSelectEditController2 != null) {
            avatarFileSelectEditController2.LIZIZ(c539650KzI.LIZIZ);
        }
    }

    public void uploadAvatar(final C539620KzF c539620KzF) {
        this.startUploadTime = System.currentTimeMillis();
        resetUploadAvatarSecureInfo();
        final ARunnableS348S0100000_12 aRunnableS348S0100000_12 = new ARunnableS348S0100000_12(this, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call uploadAvatar with param, ");
        sb.append(c539620KzF);
        C536390Ku2.LIZ(StringBuilderCache.release(sb));
        String filePath = c539620KzF.LIZIZ;
        if (!TextUtils.isEmpty(filePath)) {
            onUploadAvatar();
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uploadImageFile, ");
            sb2.append(filePath);
            RelationLog.i("avatar_setting_log", StringBuilderCache.release(sb2));
            Observable observableCreate = Observable.create(new AOSubscribeS33S1000000_12(filePath, 4));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0KzJ
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    this.a.lambda$uploadAvatar$2(c539620KzF, aRunnableS348S0100000_12, (String) obj);
                }
            }, new AConsumerS99S0100000_12(this, 86));
            return;
        }
        this.mFilePath = c539620KzF.LIZ;
        aRunnableS348S0100000_12.run();
    }

    @Override // X.InterfaceC2201201Ayh
    public void onClickAvatarImage(C539650KzI c539650KzI) {
        if (c539650KzI.LJI) {
            startChangeAvatarWithCameraOpt(c539650KzI);
            return;
        }
        int i = c539650KzI.LIZ;
        Activity activity = c539650KzI.LIZIZ;
        View view = c539650KzI.LIZJ;
        User user = c539650KzI.LIZLLL;
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null && user != null) {
            String string = null;
            if (activity instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) activity;
                if (!TextUtils.isEmpty(this.mFilePath)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(this.mFilePath);
                    string = Uri.parse(StringBuilderCache.release(sb)).toString();
                }
                interfaceC539640KzH.LJIIZILJ(i, fragmentActivity, view, user, string, ChooseType.ALL);
                return;
            }
            if (!TextUtils.isEmpty(this.mFilePath)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file://");
                sb2.append(this.mFilePath);
                string = Uri.parse(StringBuilderCache.release(sb2)).toString();
            }
            interfaceC539640KzH.LJIILIIL(i, activity, view, user, string, ChooseType.ALL);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AvatarPresenter, current Activity-");
            sb3.append(activity.getLocalClassName());
            sb3.append(" is not FragmentActivity");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        String str;
        String message2;
        String str2;
        String strValueOf;
        String message3;
        if (this.mView != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.startUploadTime);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "avatar");
            InterfaceC539680KzL interfaceC539680KzL = this.mView;
            boolean z = !(interfaceC539680KzL instanceof CropActivity);
            if (!z) {
                str = "";
            } else if (interfaceC539680KzL instanceof HeaderDetailActivity) {
                str = "personal_homepage";
            } else if (!(interfaceC539680KzL instanceof C0L5F) && !(interfaceC539680KzL instanceof ProfileEditAvatarHelper)) {
                str = "profile_photo_page";
            } else {
                str = "profile_edit";
            }
            Object obj = message.obj;
            if (obj instanceof Exception) {
                HashMap map = new HashMap();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) message.obj);
                Exception exc = (Exception) message.obj;
                File file = new File(this.mFilePath);
                boolean z2 = exc instanceof ApiServerException;
                if (z2) {
                    message2 = ((ApiServerException) exc).getErrorMsg();
                } else {
                    message2 = exc.getMessage();
                }
                map.put("error_desc", message2);
                String str3 = GeckoXAdapter.INVALID_BUCKET_ID;
                if (z2) {
                    str2 = ((ApiException) exc).getErrorCode() + "";
                } else {
                    str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                map.put("error_code", str2);
                map.put("file_path", this.mFilePath);
                map.put("is_file_exist", String.valueOf(file.exists()));
                if (file.exists()) {
                    strValueOf = String.valueOf(file.length());
                } else {
                    strValueOf = "0";
                }
                map.put("file_size", strValueOf);
                C537320KvX.LIZJ(3, map);
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                if (z2) {
                    message3 = ((ApiServerException) exc).getErrorMsg();
                } else {
                    message3 = exc.getMessage();
                }
                eventJsonBuilderNewBuilder.addValuePair("errorDesc", message3);
                if (z2) {
                    str3 = ((ApiException) exc).getErrorCode() + "";
                }
                eventJsonBuilderNewBuilder.addValuePair("errorCode", str3);
                eventJsonBuilderNewBuilder.addValuePair("imageUrl", this.mFilePath);
                TerminalMonitor.monitorStatusRate("aweme_avartar_upload_error_rate", 1, eventJsonBuilderNewBuilder.build());
                CrashlyticsWrapper.logException((Throwable) message.obj);
                doOnUploadAvatarFailed((Exception) message.obj);
                if (z) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) this.extraMob);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_profile_photo_error", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter", "com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter", "handleMsg", "(Landroid/os/Message;)V", "0");
                }
                eventMapBuilderNewBuilder.appendParam("is_success", Boolean.FALSE);
            } else if (obj instanceof AvatarUri) {
                AvatarUri avatarUri = (AvatarUri) obj;
                C536390Ku2.LIZ("afterUpload, avatarUri setSecureFrameUri " + this.secureFrameUploadedFileUri);
                avatarUri.setSecureFrameUri(this.secureFrameUploadedFileUri);
                putUpdateAvatarExtraParam(avatarUri);
                this.mView.onAvatarUploadSuccess((AvatarUri) message.obj);
                resetUploadAvatarSecureInfo();
                AvatarUri avatarUri2 = (AvatarUri) message.obj;
                if (C539520Kz5.LIZJ && avatarUri2 != null) {
                    C539520Kz5.LIZ = avatarUri2.getUri();
                }
                if (z) {
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder3.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder3.appendParam((HashMap<? extends String, ? extends String>) this.extraMob);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_profile_photo", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter", "com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter", "handleMsg", "(Landroid/os/Message;)V", "0");
                }
                eventMapBuilderNewBuilder.appendParam("is_success", Boolean.TRUE);
                TerminalMonitor.monitorStatusRate("aweme_avartar_upload_error_rate", 0, null);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_image_upload_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter", "com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter", "handleMsg", "(Landroid/os/Message;)V", "0");
        }
    }

    public void setMobInfo(String str, String str2) {
        this.mobEnterFrom = str;
        this.mobEnterMethod = str2;
    }

    @Override // X.InterfaceC2201201Ayh
    public void initHeadUploadHelper(Activity activity, Fragment fragment) {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AvatarPresenter_initHeadUploadHelper");
        this.mAccountHelper = c19512111Fk.createHeadUploadHelper(activity, fragment, weakHandler, this);
    }

    @Override // X.InterfaceC2201201Ayh
    public void uploadAvatar(String str, List<C2376871HuM> list) {
        resetUploadAvatarSecureInfo();
        this.startUploadTime = System.currentTimeMillis();
        this.mFilePath = str;
        this.uploadParams = list;
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null) {
            interfaceC539640KzH.LJIILJJIL(str, list);
        }
    }

    public void showChooseAvatarDialog(Bundle bundle, int i, short... sArr) {
        InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
        if (interfaceC539640KzH != null) {
            interfaceC539640KzH.LJIJ(bundle, i, sArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$uploadAvatar$2(C539620KzF c539620KzF, Runnable runnable, String str) {
        if (this.mView != null) {
            setSecureFrameUploadedFileUri(str);
            this.mFilePath = c539620KzF.LIZ;
            runnable.run();
        }
    }

    @Override // X.InterfaceC2201201Ayh
    public boolean onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        this.extraMob.clear();
        if (intent != null && intent.hasExtra("enter_from")) {
            this.extraMob.put("enter_from", intent.getStringExtra("enter_from"));
        }
        if (this.mAccountHelper == null) {
            return false;
        }
        if (intent != null && intent.getBooleanExtra("is_open_with_router_callback", false)) {
            return false;
        }
        if (i != 10019) {
            if (i == 10020) {
                z = false;
            }
            return this.mAccountHelper.onActivityResult(i, i2, intent);
        }
        z = true;
        this.isLatestAvatarChooseFromCamera = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult -> set isLatestAvatarChooseFromCamera ");
        sb.append(this.isLatestAvatarChooseFromCamera);
        C536390Ku2.LIZ(StringBuilderCache.release(sb));
        return this.mAccountHelper.onActivityResult(i, i2, intent);
    }

    public void onClickAvatarImage(int i, Activity activity, View view, User user) {
        onClickAvatarImage(new C539650KzI(i, activity, view, user));
    }

    public void onClickAvatarImageWithChooseType(int i, Activity activity, View view, User user, ChooseType chooseType) {
        String string = null;
        if (activity instanceof FragmentActivity) {
            InterfaceC539640KzH interfaceC539640KzH = this.mAccountHelper;
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            if (!TextUtils.isEmpty(this.mFilePath)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(this.mFilePath);
                string = Uri.parse(StringBuilderCache.release(sb)).toString();
            }
            interfaceC539640KzH.LJIIZILJ(i, fragmentActivity, view, user, string, chooseType);
            return;
        }
        InterfaceC539640KzH interfaceC539640KzH2 = this.mAccountHelper;
        if (!TextUtils.isEmpty(this.mFilePath)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("file://");
            sb2.append(this.mFilePath);
            string = Uri.parse(StringBuilderCache.release(sb2)).toString();
        }
        interfaceC539640KzH2.LJIILIIL(i, activity, view, user, string, ChooseType.ALL);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("AvatarPresenter, current Activity-");
        sb3.append(activity.getLocalClassName());
        sb3.append(" is not FragmentActivity");
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
    }
}
