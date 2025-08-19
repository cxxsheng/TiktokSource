package com.ss.android.ugc.aweme.commerce.profile;

import X.C1016590cS6;
import X.C1016600cS7;
import X.C1261570ipE;
import X.C818860VxZ;
import X.C879350YUw;
import android.app.Activity;
import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class UserDataDialog extends Dialog {
    public static final C1016590cS6 Companion = new Object() { // from class: X.0cS6
    };
    public final Activity activity;
    public final int animationType;
    public final int bgColor;
    public final float corner;
    public final int halfHeight;
    public final boolean outCancel;
    public final String url;

    public void com_ss_android_ugc_aweme_commerce_profile_UserDataDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_commerce_profile_UserDataDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_commerce_profile_UserDataDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        EventBusWrapper.unregister(this);
        ((BulletCardView) findViewById(R.id.wem)).release();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(UserDataDialog userDataDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(userDataDialog, false);
        }
        userDataDialog.com_ss_android_ugc_aweme_commerce_profile_UserDataDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(UserDataDialog userDataDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(userDataDialog, true);
        }
        userDataDialog.com_ss_android_ugc_aweme_commerce_profile_UserDataDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commerce_profile_UserDataDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(UserDataDialog userDataDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(userDataDialog, false);
        }
        userDataDialog.com_ss_android_ugc_aweme_commerce_profile_UserDataDialog__onStop$___twin___();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void closeHalfDialog(C1016600cS7 event) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZ)).getAsJsonObject();
        if (asJsonObject != null) {
            JsonElement jsonElement = asJsonObject.get("reactId");
            if (jsonElement != null && !jsonElement.isJsonNull()) {
                zAreEqual = Intrinsics.areEqual(jsonElement.getAsString(), ((BulletCardView) findViewById(R.id.wem)).getSessionId());
            } else {
                zAreEqual = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zAreEqual);
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
            } else {
                return;
            }
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        WindowManager.LayoutParams attributes = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0b7d, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(ScreenUtils.getScreenWidth(getContext()), this.halfHeight));
        int i = this.bgColor;
        float f = this.corner;
        viewInflate.setBackground(new C879350YUw(i, f, f));
        setContentView(viewInflate);
        setCanceledOnTouchOutside(this.outCancel);
        View bulletLoadingView = BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(this.activity);
        if (bulletLoadingView != null) {
            ((BulletCardView) findViewById(R.id.wem)).setLoadingView(bulletLoadingView, 17, 0, 0, 0, 0);
        }
        IBulletContainer iBulletContainer = (IBulletContainer) findViewById(R.id.wem);
        Uri uri = Uri.parse(this.url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        IBulletContainer.DefaultImpls.loadUri$default(iBulletContainer, uri, null, null, 6, null);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(80);
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = this.halfHeight;
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setAttributes(attributes);
        }
        EventBusWrapper.register(this);
        if (this.animationType == 1 && (window = getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120b26);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataDialog(Activity activity, int i, String url, float f, boolean z, int i2, int i3) {
        super(activity, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        this.activity = activity;
        this.halfHeight = i;
        this.url = url;
        this.corner = f;
        this.outCancel = z;
        this.bgColor = i2;
        this.animationType = i3;
    }
}
