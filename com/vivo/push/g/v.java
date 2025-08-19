package com.vivo.push.g;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;

/* loaded from: classes43.dex */
public final class v implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InsideNotificationItem a;
    public final /* synthetic */ com.vivo.push.b.q b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ u d;

    @Override // java.lang.Runnable
    public final void run() {
        int type;
        if (this.a.isNoShowOnForeground()) {
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "msg " + this.a.getMsgId() + " no show on foreground");
            ((aa) this.d).b.onForegroundMessageArrived(com.vivo.push.util.u.a(this.a));
            return;
        }
        if (this.a.isAppInstallCompleteMsg()) {
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "msg " + this.a.getMsgId() + " notify app install");
            ((aa) this.d).b.onAppInstallCompleteShowMsg(this.a.getThirdPackageName());
            return;
        }
        u uVar = this.d;
        NotifyArriveCallbackByUser notifyArriveCallbackByUserOnNotificationMessageArrived = ((aa) uVar).b.onNotificationMessageArrived(uVar.a, com.vivo.push.util.u.a(this.a));
        int iA = this.d.a(notifyArriveCallbackByUserOnNotificationMessageArrived);
        if (iA > 0) {
            com.vivo.push.util.f.a(iA, this.d.a(this.b.g()));
            return;
        }
        int iB = this.d.b();
        if (iB > 0) {
            com.vivo.push.util.t.b("OnNotificationArrivedTask", "pkg name : " + this.d.a.getPackageName() + " notify channel switch is " + iB);
            com.vivo.push.util.t.b(this.d.a, "允许通知开关或者推送通知渠道开关关闭，导致通知无法展示，请到设置页打开应用通知开关 ".concat(String.valueOf(iB)));
            com.vivo.push.util.f.a((long) iB, this.d.a(this.b.g()));
            return;
        }
        if (this.c && this.a.isOperateMsg() && !com.vivo.push.util.ah.a().a(this.a.getWindowPeriod())) {
            com.vivo.push.util.f.a(1017L, this.d.a(this.b.g()));
            com.vivo.push.util.t.b(this.d.a, "内部运营消息不在窗口期内，不做展示");
            return;
        }
        Context context = this.d.a;
        InsideNotificationItem insideNotificationItem = this.a;
        long jG = this.b.g();
        u uVar2 = this.d;
        com.vivo.push.util.o oVar = new com.vivo.push.util.o(context, insideNotificationItem, jG, ((aa) uVar2).b.isAllowNet(uVar2.a), new w(this), notifyArriveCallbackByUserOnNotificationMessageArrived);
        boolean zIsShowBigPicOnMobileNet = this.a.isShowBigPicOnMobileNet();
        String purePicUrl = this.a.getPurePicUrl();
        if (TextUtils.isEmpty(purePicUrl)) {
            purePicUrl = this.a.getCoverUrl();
        }
        if (!TextUtils.isEmpty(purePicUrl)) {
            com.vivo.push.util.t.c("OnNotificationArrivedTask", "showCode=".concat(String.valueOf(zIsShowBigPicOnMobileNet)));
            if (!zIsShowBigPicOnMobileNet) {
                com.vivo.push.util.t.a(this.d.a, "mobile net unshow");
                NetworkInfo networkInfoA = com.vivo.push.util.w.a(this.d.a);
                if (networkInfoA != null && networkInfoA.getState() == NetworkInfo.State.CONNECTED && (type = networkInfoA.getType()) != 1 && type == 0) {
                    this.a.clearCoverUrl();
                    this.a.clearPurePicUrl();
                    purePicUrl = null;
                }
            } else {
                com.vivo.push.util.t.a(this.d.a, "mobile net show");
            }
        }
        AsyncTaskHook.execute(oVar, this.a.getIconUrl(), purePicUrl);
    }

    public v(u uVar, InsideNotificationItem insideNotificationItem, com.vivo.push.b.q qVar, boolean z) {
        this.d = uVar;
        this.a = insideNotificationItem;
        this.b = qVar;
        this.c = z;
    }
}
