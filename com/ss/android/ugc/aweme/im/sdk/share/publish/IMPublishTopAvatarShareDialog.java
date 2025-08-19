package com.ss.android.ugc.aweme.im.sdk.share.publish;

import X.C1069570dpY;
import X.C1083220eBZ;
import X.C1261570ipE;
import X.C396430FZm;
import X.C460201jx;
import X.C818860VxZ;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class IMPublishTopAvatarShareDialog extends Dialog implements ByteXGenericLifecycleObserver {
    public static final C1083220eBZ Companion = new Object() { // from class: X.0eBZ
    };
    public IUserActiveViewModel activeViewModel;
    public final Activity activity;
    public final List<InterfaceC1094210eTI> channelList;
    public final Runnable dismissAction;
    public boolean isNormalClose;
    public final List<IMContact> list;
    public final GestureDetector mGestureDetector;
    public View mRootView;
    public final SharePackage sharePackage;
    public final long startTime;
    public TextView tvTitle;

    public void com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestroy();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final List<InterfaceC1094210eTI> getChannelList() {
        return this.channelList;
    }

    public final List<IMContact> getList() {
        return this.list;
    }

    public final SharePackage getSharePackage() {
        return this.sharePackage;
    }

    private final void getActiveStatus() {
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
        Context context = getContext();
        UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.LONG_PRESS_PULL;
        imUserActiveServiceImplLIZ.getClass();
        IUserActiveViewModel iUserActiveViewModelLJIILIIL = ImUserActiveServiceImpl.LJIILIIL(context, userActiveFetchScene, true, true);
        this.activeViewModel = iUserActiveViewModelLJIILIIL;
        if (iUserActiveViewModelLJIILIIL != null) {
            iUserActiveViewModelLJIILIIL.l80(this.list, userActiveFetchScene, 0);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        try {
            if (isShowing()) {
                dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pu.imp10", "oacdes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void closeMob() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.sharePackage.getExtras().getString("enter_from"));
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.startTime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video_notify_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishTopAvatarShareDialog", "com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishTopAvatarShareDialog", "closeMob", "()V", "0");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.mRootView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        }
        View view = this.mRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        TimonTransmit.android_view_View_removeCallbacks(view, this.dismissAction);
        try {
            super.dismiss();
            IUserActiveViewModel iUserActiveViewModel = this.activeViewModel;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.onDialogDismiss();
            }
            Activity activity = this.activity;
            if (activity instanceof AppCompatActivity) {
                ((AppCompatActivity) activity).getLifecycle().removeObserver(this);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pu.imp10", "dis", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!this.isNormalClose) {
            closeMob();
        }
    }

    private final void initView() {
        TextView textView;
        View viewFindViewById = findViewById(R.id.root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mRootView = viewFindViewById;
        View view = null;
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.tv_title);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1069570dpY c1069570dpY = new C1069570dpY(context, this.sharePackage, this.activity, new ALambdaS855S0100000_24(this, 626));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.bac);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(c1069570dpY);
        List<IMContact> list = this.list;
        List<InterfaceC1094210eTI> channel = this.channelList;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(channel, "channel");
        c1069570dpY.f = channel;
        if (list.size() >= 5) {
            if (!c1069570dpY.f.isEmpty()) {
                c1069570dpY.f = C460201jx.LIZ(1, c1069570dpY.f);
                list = C460201jx.LIZ(4, list);
            } else {
                list = C460201jx.LIZ(5, list);
            }
        } else {
            c1069570dpY.f = C460201jx.LIZ(5 - list.size(), c1069570dpY.f);
        }
        c1069570dpY.e = list;
        c1069570dpY.notifyDataSetChanged();
        View view2 = this.mRootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view2;
        }
        TimonTransmit.android_view_View_postDelayed(view, this.dismissAction, 5000L);
        if (this.list.isEmpty() && (textView = this.tvTitle) != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f1146af));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(IMPublishTopAvatarShareDialog iMPublishTopAvatarShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iMPublishTopAvatarShareDialog, false);
        }
        iMPublishTopAvatarShareDialog.com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(IMPublishTopAvatarShareDialog iMPublishTopAvatarShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iMPublishTopAvatarShareDialog, true);
        }
        iMPublishTopAvatarShareDialog.com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(IMPublishTopAvatarShareDialog iMPublishTopAvatarShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iMPublishTopAvatarShareDialog, false);
        }
        iMPublishTopAvatarShareDialog.com_ss_android_ugc_aweme_im_sdk_share_publish_IMPublishTopAvatarShareDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            dismiss();
        }
        return super.onTouchEvent(event);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            View view = this.mRootView;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view = null;
            }
            TimonTransmit.android_view_View_removeCallbacks(view, this.dismissAction);
            View view3 = this.mRootView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            } else {
                view2 = view3;
            }
            TimonTransmit.android_view_View_postDelayed(view2, this.dismissAction, 5000L);
        }
        this.mGestureDetector.onTouchEvent(ev);
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Activity activity = this.activity;
        if (activity instanceof AppCompatActivity) {
            ((ComponentActivity) activity).getLifecycle().addObserver(this);
        }
        setContentView(R.layout.__res_0x7f0d1bd9);
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.width = PadCustomViewServiceImpl.LIZIZ().LJIIIZ(UIUtils.getScreenWidth(getContext()), false);
            attributes.height = (int) UIUtils.dip2Px(getContext(), 200.0f);
            attributes.gravity = 49;
        }
        setCancelable(true);
        initView();
        getActiveStatus();
        PhotosService.LIZIZ.LJJJLZIJ();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video_notify_show", new JSONObject().put("enter_from", this.sharePackage.getExtras().getString("enter_from")), "com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishTopAvatarShareDialog", "com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishTopAvatarShareDialog", "onCreate", "(Landroid/os/Bundle;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPublishTopAvatarShareDialog(Activity activity, SharePackage sharePackage, List<IMContact> list, List<InterfaceC1094210eTI> channelList) {
        super(activity, R.style.__res_0x7f1208f0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        this.activity = activity;
        this.sharePackage = sharePackage;
        this.list = list;
        this.channelList = channelList;
        this.startTime = System.currentTimeMillis();
        this.dismissAction = new Runnable() { // from class: X.0eBY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        };
        this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0eBX
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return super.onFling(motionEvent, e2, f, f2);
                }
                float x = motionEvent.getX() - e2.getX();
                if (motionEvent.getY() > e2.getY()) {
                    float y = motionEvent.getY() - e2.getY();
                    if (x == 0.0f) {
                        x = 1.0f;
                    }
                    if (y / Math.abs(x) > 0.65f) {
                        this.a.dismiss();
                        return true;
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
    }
}
