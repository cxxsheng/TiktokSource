package com.bytedance.minigame.merge.cpapi.impl.handler.share;

import X.C0IZ9;
import X.C473260IaP;
import X.C482310Ip0;
import android.app.Application;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SendMessageDialog$Companion$realSendMessage$callbackInner$1 implements MessageSendCallback {
    public final /* synthetic */ MessageSendCallback $callback;
    public final /* synthetic */ BdpAppContext $context;
    public final /* synthetic */ String $from;
    public final /* synthetic */ boolean $isFriend;

    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback
    public void onResult(int i, String str, int i2) {
        int i3;
        MessageSendCallback.Companion companion = MessageSendCallback.Companion;
        if (i == companion.getRESILT_SEND_SUCCEED()) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application applicationContext = this.$context.getApplicationContext();
            String string = this.$context.getApplicationContext().getString(R.string.__res_0x7f115837);
            Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…mgl_message_send_succeed)");
            toastUtils.showToast(applicationContext, string, 0);
            BdpAppContext bdpAppContext = this.$context;
            String str2 = this.$from;
            int i4 = C482310Ip0.LIZIZ;
            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_message_result_toast", bdpAppContext, null, null);
            c473260IaPLIZ.LIZ.kv("toast_type", "success");
            c473260IaPLIZ.LIZ.kv("function_from", str2);
            c473260IaPLIZ.LIZ();
        } else if (i == companion.getRESULT_SEND_FAIL()) {
            ToastUtils toastUtils2 = ToastUtils.INSTANCE;
            Application applicationContext2 = this.$context.getApplicationContext();
            Application applicationContext3 = this.$context.getApplicationContext();
            if (this.$isFriend) {
                i3 = R.string.__res_0x7f115835;
            } else {
                i3 = R.string.__res_0x7f115836;
            }
            String string2 = applicationContext3.getString(i3);
            Intrinsics.checkNotNullExpressionValue(string2, "context.applicationConte…age_send_fail_not_friend)");
            toastUtils2.showToast(applicationContext2, string2, 0);
        }
        MessageSendCallback messageSendCallback = this.$callback;
        if (messageSendCallback != null) {
            messageSendCallback.onResult(i, str, i2);
        }
    }

    public SendMessageDialog$Companion$realSendMessage$callbackInner$1(BdpAppContext bdpAppContext, String str, boolean z, MessageSendCallback messageSendCallback) {
        this.$context = bdpAppContext;
        this.$from = str;
        this.$isFriend = z;
        this.$callback = messageSendCallback;
    }
}
