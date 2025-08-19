package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema;

import X.C1707880uR5;
import X.C1849440y7P;
import X.C1D8O;
import X.C1DE0;
import X.C2256591DDy;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS698S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VoipBottomSheetDialog extends BaseBottomShareDialog implements C1D8O {
    public View cancel;
    public View chat_audio;
    public View chat_video;
    public final C1849440y7P params;
    public final TaskCompletionSource<Integer> source;
    public View space;
    public ImageView video_icon;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1a89;
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1849440y7P getParams() {
        return this.params;
    }

    public final Task<Integer> showWithTask() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        Task<Integer> task = this.source.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    private final void setupButtonVisible() {
        View view;
        View view2;
        if (!this.params.LIZJ && (view2 = this.chat_audio) != null) {
            C1707880uR5.LIZLLL(view2);
        }
        if (!this.params.LIZIZ && (view = this.chat_video) != null) {
            C1707880uR5.LIZLLL(view);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view = this.cancel;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.space;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 10.0f), null, false, false, false, false, false, false, 4091);
    }

    private final void initEvent() {
        View view = this.chat_video;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 360));
        }
        View view2 = this.chat_audio;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 361));
        }
        View view3 = this.cancel;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS42S0100000_4(this, 362));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS698S0100000_4(this, 4));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        if (getBottomSheetView() != null) {
            initEvent();
            setupButtonVisible();
            setupVideoButton();
        }
        this.chat_audio = findViewById(R.id.dev);
        this.chat_video = findViewById(R.id.dg4);
        this.video_icon = (ImageView) findViewById(R.id._4fe_res_0x7f0ac583);
        this.cancel = findViewById(R.id.b5b);
        this.space = findViewById(R.id.space);
    }

    private final void setupVideoButton() {
        TextView textView;
        View view = this.chat_video;
        if (view != null && ViewExtensionsKt.isVisibile(view)) {
            if (IMExtensionsKt.isNonNullOrEmpty(this.params.LIZLLL) && (textView = (TextView) findViewById(R.id._4j3_res_0x7f0ac63e)) != null) {
                textView.setText(this.params.LIZLLL);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(this.params.LJ)) {
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.video_icon);
                UrlModel urlModel = new UrlModel();
                urlModel.setUri(this.params.LJ);
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(this.params.LJ));
                frescoLoadParams.setUrlModel(urlModel);
                Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_action_bar_call_video_light);
                if (drawable != null) {
                    frescoLoadParams.LJJIIJ = drawable;
                    frescoLoadParams.LJJIIZ = drawable;
                }
                frescoLoadParams.setCallerId("ChatCallSelectBottomChannel");
                ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoipBottomSheetDialog(C1849440y7P params, Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.params = params;
        this.source = new TaskCompletionSource<>();
    }
}
