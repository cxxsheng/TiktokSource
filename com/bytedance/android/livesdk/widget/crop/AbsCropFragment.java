package com.bytedance.android.livesdk.widget.crop;

import X.C2295081Elj;
import X.InterfaceC2295071Eli;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public abstract class AbsCropFragment extends DialogFragment implements SceneInterface {
    public static final C2295081Elj Companion = new Object() { // from class: X.1Elj
    };
    public volatile boolean isSavingFile;
    public TextView mCancel;
    public TextView mConfirm;
    public InterfaceC2295071Eli mCropCallback;
    public SwitchModeFrameLayout mCropContainer;
    public PinchImageView mCropImage;
    public DouyinLoadingLayout mLoadingLayout;
    public PreviewBoxView mPreviewWindow;
    public View mRootView;
    public String originPath = "original_url";
    public Bitmap originalBitmap;

    public abstract void bindOtherViewsById();

    public abstract boolean getMCancelable();

    public abstract int getMLayoutId();

    public abstract int getMaxBitmapSize();

    public abstract boolean getNeedCompress();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/crop/AbsCropFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsCropFragment";
    }

    public abstract void initView();

    public final TextView getMCancel() {
        return this.mCancel;
    }

    public final TextView getMConfirm() {
        return this.mConfirm;
    }

    public final InterfaceC2295071Eli getMCropCallback() {
        return this.mCropCallback;
    }

    public final SwitchModeFrameLayout getMCropContainer() {
        return this.mCropContainer;
    }

    public final PinchImageView getMCropImage() {
        return this.mCropImage;
    }

    public final DouyinLoadingLayout getMLoadingLayout() {
        return this.mLoadingLayout;
    }

    public final PreviewBoxView getMPreviewWindow() {
        return this.mPreviewWindow;
    }

    public final View getMRootView() {
        return this.mRootView;
    }

    public final String getOriginPath() {
        return this.originPath;
    }

    public final Bitmap getOriginalBitmap() {
        return this.originalBitmap;
    }

    public final boolean isSavingFile() {
        return this.isSavingFile;
    }

    public final void hideSavingLoading() {
        View view = this.mRootView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1Elf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setSavingFile(false);
                    DouyinLoadingLayout mLoadingLayout = this.a.getMLoadingLayout();
                    if (mLoadingLayout != null) {
                        mLoadingLayout.LIZJ();
                    }
                    DouyinLoadingLayout mLoadingLayout2 = this.a.getMLoadingLayout();
                    if (mLoadingLayout2 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(mLoadingLayout2);
                    }
                    DouyinLoadingLayout mLoadingLayout3 = this.a.getMLoadingLayout();
                    if (mLoadingLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mLoadingLayout3, null);
                    }
                }
            });
        }
    }

    public final void showSavingLoading() {
        View view = this.mRootView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1Elg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setSavingFile(true);
                    DouyinLoadingLayout mLoadingLayout = this.a.getMLoadingLayout();
                    if (mLoadingLayout != null) {
                        UtilityKotlinExtentionsKt.LJIL(mLoadingLayout);
                    }
                    DouyinLoadingLayout mLoadingLayout2 = this.a.getMLoadingLayout();
                    if (mLoadingLayout2 != null) {
                        mLoadingLayout2.LIZIZ();
                    }
                    DouyinLoadingLayout mLoadingLayout3 = this.a.getMLoadingLayout();
                    if (mLoadingLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mLoadingLayout3, new View.OnClickListener() { // from class: X.04f5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ViewEventTracker.onViewClick(view2);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view2);
                                } else {
                                    OperateMonitor.onClick(view2, ViewOnClickListenerC1194404f5.class.getName());
                                    LIZ(this, view2);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1194404f5 viewOnClickListenerC1194404f5, View view2) {
                                String simpleName;
                                viewOnClickListenerC1194404f5.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1194404f5.toString());
                                        sb.append(',');
                                        if (view2 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view2.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.AbsCropFragment$showSavingLoading$1$1", "com_bytedance_android_livesdk_widget_crop_AbsCropFragment$showSavingLoading$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    private final void bindViewById() {
        View view = this.mRootView;
        if (view != null) {
            this.mCropContainer = (SwitchModeFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ffm);
            this.mCropImage = (PinchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ffr);
            this.mPreviewWindow = (PreviewBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ffs);
            this.mCancel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_cancel);
            this.mConfirm = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_confirm);
        }
        bindOtherViewsById();
    }

    public final void setMCancel(TextView textView) {
        this.mCancel = textView;
    }

    public final void setMConfirm(TextView textView) {
        this.mConfirm = textView;
    }

    public final void setMCropCallback(InterfaceC2295071Eli interfaceC2295071Eli) {
        this.mCropCallback = interfaceC2295071Eli;
    }

    public final void setMCropContainer(SwitchModeFrameLayout switchModeFrameLayout) {
        this.mCropContainer = switchModeFrameLayout;
    }

    public final void setMCropImage(PinchImageView pinchImageView) {
        this.mCropImage = pinchImageView;
    }

    public final void setMLoadingLayout(DouyinLoadingLayout douyinLoadingLayout) {
        this.mLoadingLayout = douyinLoadingLayout;
    }

    public final void setMPreviewWindow(PreviewBoxView previewBoxView) {
        this.mPreviewWindow = previewBoxView;
    }

    public final void setMRootView(View view) {
        this.mRootView = view;
    }

    public final void setOriginalBitmap(Bitmap bitmap) {
        this.originalBitmap = bitmap;
    }

    public final void setSavingFile(boolean z) {
        this.isSavingFile = z;
    }

    public final void setOriginPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originPath = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bd8);
        setCancelable(getMCancelable());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getMLayoutId(), viewGroup, false);
        bindViewById();
        initView();
        return this.mRootView;
    }
}
