package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C2263631Dc6;
import X.C802800VUl;
import X.C802810VUm;
import X.C825810WKy;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AntiCrawlerNode extends ChainNode {
    public final AtomicBoolean antiCrawler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AntiCrawlerNode(ChainNode next) {
        super(next);
        Intrinsics.checkNotNullParameter(next, "next");
        this.antiCrawler = new AtomicBoolean(false);
    }

    private final void doAntiCrawler(final int i, final String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AntiCrawlerNode_doAntiCrawler");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.AntiCrawlerNode.doAntiCrawler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    AntiCrawlerNode.this.showDialog(currentActivity, i, str);
                    return;
                }
                TransmitHandler transmitHandler2 = new TransmitHandler();
                QmiHandler.setName2(transmitHandler2, "AntiCrawlerNode$doAntiCrawler$1_run");
                final AntiCrawlerNode antiCrawlerNode = AntiCrawlerNode.this;
                final int i2 = i;
                final String str2 = str;
                transmitHandler2.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.AntiCrawlerNode.doAntiCrawler.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity2 != null) {
                            antiCrawlerNode.showDialog(currentActivity2, i2, str2);
                        } else {
                            antiCrawlerNode.antiCrawler.set(false);
                        }
                    }
                }, 1000L);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse<?> ssResponse) {
        C802810VUm c802810VUm;
        C802810VUm c802810VUm2;
        C802810VUm c802810VUm3;
        String url;
        if (c802800VUl != null && ((((c802810VUm = c802800VUl.LIZ) != null && c802810VUm.LIZ == 3070) || (((c802810VUm2 = c802800VUl.LIZ) != null && c802810VUm2.LIZ == 3071) || ((c802810VUm3 = c802800VUl.LIZ) != null && c802810VUm3.LIZ == 3072))) && this.antiCrawler.compareAndSet(false, true))) {
            int i = c802800VUl.LIZ.LIZ;
            if (request != null) {
                url = request.getUrl();
            } else {
                url = null;
            }
            doAntiCrawler(i, url);
            return new ChainNode.Result(true, false);
        }
        ChainNode.Result IGNORE_RESULT = ChainManager.IGNORE_RESULT;
        Intrinsics.checkNotNullExpressionValue(IGNORE_RESULT, "IGNORE_RESULT");
        return IGNORE_RESULT;
    }

    public final void showDialog(final Activity activity, int i, final String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        switch (i) {
            case 3070:
            case 3072:
                SecApiImpl.LIZ().popCaptcha(activity, i, new C825810WKy() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.AntiCrawlerNode.showDialog.1
                    @Override // X.C825810WKy
                    public void onClose() {
                        this.antiCrawler.set(false);
                    }

                    @Override // X.C825810WKy
                    public void onError() {
                        this.antiCrawler.set(false);
                    }

                    @Override // X.C825810WKy
                    public void onResult(boolean z, int i2) {
                        if (z) {
                            EventBusWrapper.post(new C2263631Dc6(str));
                        }
                        this.antiCrawler.set(false);
                    }
                });
                break;
            case 3071:
                DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                if (AccountProxyService.userService().isLogin()) {
                    builder.setTitle(R.string.__res_0x7f11546e);
                    builder.setMessage(R.string.__res_0x7f11546c);
                    builder.setPositiveButton(R.string.__res_0x7f11247f, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.AntiCrawlerNode.showDialog.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            AccountProxyService.loginService().logout("expired_logout", "sdk_expired_logout");
                            AntiCrawlerNode.this.antiCrawler.set(false);
                        }
                    });
                } else {
                    builder.setMessage(R.string.__res_0x7f111d89);
                    builder.setNegativeButton(R.string.__res_0x7f110ebe, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.AntiCrawlerNode.showDialog.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            AntiCrawlerNode.this.antiCrawler.set(false);
                        }
                    });
                    builder.setPositiveButton(R.string.__res_0x7f111c9c, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.AntiCrawlerNode.showDialog.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            Activity activity2 = activity;
                            final String str2 = str;
                            final AntiCrawlerNode antiCrawlerNode = this;
                            AccountProxyService.showLogin(activity2, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.AntiCrawlerNode.showDialog.4.1
                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public void onResultOK() {
                                    EventBusWrapper.post(new C2263631Dc6(str2));
                                    antiCrawlerNode.antiCrawler.set(false);
                                }

                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public void onResultCancelled(Bundle bundle) {
                                    antiCrawlerNode.antiCrawler.set(false);
                                }
                            });
                        }
                    });
                }
                builder.create().showDefaultDialog().setCancelable(false);
                break;
        }
    }
}
