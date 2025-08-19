package com.bytedance.bdp.appbase.media.chooser.view;

import X.C0JVG;
import Y.ACListenerS12S0300000_11;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0100000_11;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.media.BdpChooseMediaCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.image.AlbumMode;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes4.dex */
public class ChooseMediaMenuDialog extends WindowAdapterDialog {
    public final Activity mActivity;
    public final BdpChooseMediaCallback mCallback;
    public boolean mCancelCallBack;
    public final boolean mContainsAlbum;
    public final boolean mContainsCamera;
    public final int mMaxDuration;
    public final int mPickMediaType;
    public final int mSelectMaxCount;
    public TextView mTakeFromAlbum;
    public TextView mTakePhotoTv;
    public TextView mTakeVideoTv;
    public final AlbumMode mode;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_bdp_appbase_media_chooser_view_ChooseMediaMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        configDialogStyle();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        BdpChooseMediaCallback bdpChooseMediaCallback;
        super.dismiss();
        if (this.mCancelCallBack && (bdpChooseMediaCallback = this.mCallback) != null) {
            bdpChooseMediaCallback.onCancel();
        }
    }

    public void setOnClickTakePhotoListener() {
        TextView textView = this.mTakePhotoTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS48S0100000_11(this, 3));
        }
    }

    public void setOnClickTakeVideoListener() {
        TextView textView = this.mTakeVideoTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS48S0100000_11(this, 4));
        }
    }

    private void configDialogStyle() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setBackgroundDrawableResource(R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(this.mActivity);
            window.setAttributes(attributes);
        }
    }

    public void setOnClickTakeFromAlbumListener() {
        BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder();
        builder.setSelectMaxCount(this.mSelectMaxCount);
        builder.setPickMediaType(this.mPickMediaType);
        builder.setAlbumMode(this.mode);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (Build.VERSION.SDK_INT >= 33 && getContext().getApplicationInfo().targetSdkVersion >= 33) {
            int i = this.mPickMediaType;
            if (i == 100 || i == 101) {
                linkedHashSet.add("android.permission.READ_MEDIA_IMAGES");
            }
            int i2 = this.mPickMediaType;
            if (i2 == 102 || i2 == 101) {
                linkedHashSet.add("android.permission.READ_MEDIA_VIDEO");
            }
        } else {
            linkedHashSet.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        TextView textView = this.mTakeFromAlbum;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS12S0300000_11(linkedHashSet, builder, this, 0));
        }
    }

    public void dismiss(boolean z) {
        this.mCancelCallBack = z;
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_appbase_media_chooser_view_ChooseMediaMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(WindowAdapterDialog windowAdapterDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(windowAdapterDialog);
        }
        super.onStart();
    }

    private void initDialog(Context context) {
        setContentView(LayoutInflater.from(context).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0589, (ViewGroup) null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(com.ss.android.ugc.aweme.R.id.buf), new ACListenerS40S0100000_2(this, 1035));
        this.mTakePhotoTv = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.brk);
        this.mTakeVideoTv = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.brl);
        TextView textView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.brj);
        this.mTakeFromAlbum = textView;
        switch (this.mPickMediaType) {
            case 100:
                this.mTakeVideoTv.setVisibility(8);
                setOnClickTakePhotoListener();
                setOnClickTakeFromAlbumListener();
                break;
            case 101:
                setOnClickTakePhotoListener();
                setOnClickTakeVideoListener();
                setOnClickTakeFromAlbumListener();
                break;
            case 102:
                this.mTakePhotoTv.setVisibility(8);
                setOnClickTakeVideoListener();
                setOnClickTakeFromAlbumListener();
                break;
            case 103:
                textView.setVisibility(8);
                setOnClickTakePhotoListener();
                setOnClickTakeVideoListener();
                break;
        }
    }

    public void requestSystemPermission(String str, C0JVG c0jvg) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(str);
        requestSystemPermission(linkedHashSet, c0jvg);
    }

    public void requestSystemPermission(LinkedHashSet<String> linkedHashSet, final C0JVG c0jvg) {
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(this.mActivity, linkedHashSet, new PermissionRequestAction() { // from class: X.0JVF
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onGranted() {
                c0jvg.onGranted();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onDenied(List<BdpPermissionResult> list) {
                this.LIZIZ.mCallback.onFail(10, "");
            }
        }, "bpea-miniapp_ChooseMediaMenu_permission");
        dismiss(false);
    }

    public ChooseMediaMenuDialog(Activity activity, int i, int i2, int i3, boolean z, boolean z2, AlbumMode albumMode, BdpChooseMediaCallback bdpChooseMediaCallback) {
        super(activity, com.ss.android.ugc.aweme.R.style.__res_0x7f1202e0);
        this.mCancelCallBack = true;
        this.mActivity = activity;
        this.mPickMediaType = i;
        this.mSelectMaxCount = i2;
        this.mContainsAlbum = z;
        this.mContainsCamera = z2;
        this.mMaxDuration = i3;
        this.mCallback = bdpChooseMediaCallback;
        if (albumMode != null) {
            this.mode = albumMode;
        } else {
            this.mode = AlbumMode.CHOICE_COMPRESS;
        }
        initDialog(activity);
    }
}
