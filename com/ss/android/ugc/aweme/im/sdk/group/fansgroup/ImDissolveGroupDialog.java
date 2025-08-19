package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.C1723450uqC;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ImDissolveGroupDialog extends BaseBottomShareDialog {
    public DuxTextView cancelTv;
    public DuxTextView confirmTv;
    public String conversationId;
    public DialogInterface.OnClickListener listener;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d17bf;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.confirmTv = (DuxTextView) findViewById(R.id.edp);
        this.cancelTv = (DuxTextView) findViewById(R.id.bz6);
        DuxTextView duxTextView = this.confirmTv;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2743));
        }
        DuxTextView duxTextView2 = this.cancelTv;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 2744));
        }
        C1723450uqC.LIZ().LJIIIZ(this.conversationId, true, new IRequestListener<Conversation>() { // from class: X.05OF
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                String str = this.a.conversationId;
                if (str == null) {
                    str = "";
                }
                C1848800y6N.LJLZ(Integer.parseInt(ConversationExtKt.LJJJJ(conversation2)), str);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String statusMsg;
                String str = this.a.conversationId;
                if (str == null) {
                    str = "";
                }
                C1848800y6N.LJLZ(0, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get conversation failed, statusMsg: ");
                String checkMsg = null;
                if (iMError != null) {
                    statusMsg = iMError.getStatusMsg();
                } else {
                    statusMsg = null;
                }
                sb.append(statusMsg);
                sb.append(", checkMsg: ");
                if (iMError != null) {
                    checkMsg = iMError.getCheckMsg();
                }
                sb.append(checkMsg);
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImDissolveGroupDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setParams(String str, DialogInterface.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.conversationId = str;
        this.listener = listener;
    }
}
