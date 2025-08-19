package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import X.C0FF8;
import X.C1720800ulv;
import X.C1723450uqC;
import X.C1729590v06;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1745320vPT;
import X.C1746680vRf;
import Y.ACListenerS14S1200000_34;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TopMessageModel;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMsgConfirmDialog;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TopMsgConfirmDialog extends BottomSheetDialog {
    public static final C1746680vRf Companion = new Object() { // from class: X.0vRf
    };
    public final boolean isUnTop;
    public final Message message;
    public Pair<Message, Message> msgReplaceOldOnePair;

    public final Pair<Message, Message> getMsgReplaceOldOnePair() {
        return this.msgReplaceOldOnePair;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.msgReplaceOldOnePair = null;
    }

    private final void initView() {
        String str;
        TopMessageModel topMessageModel;
        Long lValueOf;
        C1720800ulv.LIZIZ(findViewById(R.id._0zs_res_0x7f0aaf88));
        C1720800ulv.LIZIZ(findViewById(R.id.bz6));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.message.getConversationId());
        if (conversationLJII == null) {
            IMLog.i("conversation is null");
            return;
        }
        List<TopMessageModel> topMessageModels = conversationLJII.getTopMessageModels();
        if (topMessageModels == null || topMessageModels.isEmpty()) {
            IMLog.i(String.valueOf(topMessageModels));
        }
        if (this.isUnTop) {
            View viewFindViewById = findViewById(R.id._0zr_res_0x7f0aaf87);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            TextView textView = (TextView) findViewById(R.id._0zs_res_0x7f0aaf88);
            if (textView != null) {
                textView.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114889));
            }
            str = "top_cancel";
        } else if (topMessageModels != null && topMessageModels.size() >= 5) {
            TextView textView2 = (TextView) findViewById(R.id._0zr_res_0x7f0aaf87);
            if (textView2 != null) {
                textView2.setText(getContext().getString(R.string.__res_0x7f114bf5));
            }
            if (topMessageModels != null && (topMessageModel = (TopMessageModel) CollectionsKt___CollectionsKt.last((List) topMessageModels)) != null && (lValueOf = Long.valueOf(topMessageModel.getTopMessageId())) != null) {
                C1745320vPT.LIZ().LJFF(lValueOf.longValue(), conversationLJII, new IRequestListener<Message>() { // from class: X.0vRe
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String string;
                        if (iMError == null || (string = iMError.toString()) == null) {
                            string = "";
                        }
                        IMLog.LIZJ(string);
                        this.a.setReplaceTopMsgTips(null);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        Message message2 = message;
                        this.a.setReplaceTopMsgTips(message2);
                        TopMsgConfirmDialog topMsgConfirmDialog = this.a;
                        topMsgConfirmDialog.setMsgReplaceOldOnePair(new Pair<>(topMsgConfirmDialog.message, message2));
                    }
                });
            }
            TextView textView3 = (TextView) findViewById(R.id._0zs_res_0x7f0aaf88);
            if (textView3 != null) {
                textView3.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11488f));
            }
            str = "top_replace";
        } else {
            TextView textView4 = (TextView) findViewById(R.id._0zr_res_0x7f0aaf87);
            if (textView4 != null) {
                textView4.setText(getContext().getString(R.string.__res_0x7f114bf3));
            }
            TextView textView5 = (TextView) findViewById(R.id._0zs_res_0x7f0aaf88);
            if (textView5 != null) {
                textView5.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114649));
            }
            str = "top";
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._0zs_res_0x7f0aaf88), new ACListenerS14S1200000_34(this, str, conversationLJII, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bz6), new ACListenerS40S0100000_2(this, 2390));
    }

    public final void setMsgReplaceOldOnePair(Pair<Message, Message> pair) {
        this.msgReplaceOldOnePair = pair;
    }

    public final void mayUnmarkTheOneReplaced(Pair<Message, Message> pair) {
        if (pair != null) {
            Message first = pair.getFirst();
            final Message second = pair.getSecond();
            if (Intrinsics.areEqual(this.message, first)) {
                C1736770vBg.LJIILJJIL(second, false, ActionType.CONV_TOP_MSG, new IRequestListener<Long>() { // from class: X.0Jhw
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        Long lValueOf;
                        IMModuleTag iMModuleTag = IMModuleTag.TopMsg;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unmark old msg been replaced:");
                        Message message = second;
                        if (message != null) {
                            lValueOf = Long.valueOf(message.getMsgId());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        sb.append(" onFailure");
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Long l) {
                        Long lValueOf;
                        IMModuleTag iMModuleTag = IMModuleTag.TopMsg;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unmark old msg been replaced:");
                        Message message = second;
                        if (message != null) {
                            lValueOf = Long.valueOf(message.getMsgId());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        sb.append(" onSuccess");
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                });
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        setContentView(R.layout.__res_0x7f0d1b65);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        initView();
    }

    public final void setReplaceTopMsgTips(Message message) {
        String strLIZ = C1729590v06.LIZ(message);
        TextView textView = (TextView) findViewById(R.id._0zr_res_0x7f0aaf87);
        if (message == null) {
            if (textView != null) {
                textView.setText(getContext().getString(R.string.__res_0x7f114bf4, strLIZ));
            }
        } else {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
            c0ff8.LIZ.LIZIZ = message.getSecSender();
            c0ff8.LIZ.LJ = "top_message_bind";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS231S0300000_8(message, textView, this, 19));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMsgConfirmDialog(Message message, Context context, boolean z) {
        super(context, R.style.__res_0x7f1208a2);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(context, "context");
        this.message = message;
        this.isUnTop = z;
    }
}
