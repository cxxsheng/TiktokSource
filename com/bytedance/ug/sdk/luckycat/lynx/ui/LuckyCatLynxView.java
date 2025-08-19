package com.bytedance.ug.sdk.luckycat.lynx.ui;

import X.AbstractC1525370pgi;
import X.C1157710g7i;
import X.C1157730g7k;
import X.C1158480g8x;
import X.C1160410gC4;
import X.C1527310pjq;
import X.C1985707jQ;
import X.HandlerC1150100fvR;
import X.InterfaceC1150110fvS;
import X.InterfaceC1152050fya;
import X.InterfaceC1156830g6I;
import X.InterfaceC1156860g6L;
import X.InterfaceC1157750g7m;
import X.InterfaceC1157760g7n;
import X.InterfaceC1525420pgn;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxTransparentActivity;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.facebook.common.references.CloseableReference;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.lang.ref.WeakReference;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class LuckyCatLynxView extends AbstractC1525370pgi implements InterfaceC1150110fvS {
    public final String o;
    public FrameLayout p;
    public final LuckyCatLynxClient q;
    public boolean r;
    public final HandlerC1150100fvR s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1156830g6I f8128t;
    public final C1157710g7i u;

    @Override // X.AbstractC1525370pgi
    public final LynxViewClient LJ() {
        return this.q;
    }

    @Override // X.AbstractC1525370pgi, X.InterfaceC1155450g44
    public final View getRealView() {
        return this.p;
    }

    @Override // X.AbstractC1525370pgi
    public final C1527310pjq LJFF() {
        final C1157710g7i c1157710g7i = this.u;
        return new C1527310pjq(c1157710g7i) { // from class: X.0g7l
            public final C1157710g7i LIZ;

            @Override // X.C1527310pjq
            public final void afterRender() {
                super.afterRender();
                PageInfo pageInfo = this.LIZ.c;
                if (pageInfo != null) {
                    pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.RENDER_END;
                }
            }

            @Override // X.C1527310pjq
            public final void beforeRender() {
                super.beforeRender();
                PageInfo pageInfo = this.LIZ.c;
                if (pageInfo != null) {
                    pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.RENDER_START;
                }
            }

            @Override // X.C1527310pjq
            public final TaskConfig provideTaskConfig() {
                PageInfo pageInfo = this.LIZ.c;
                if (pageInfo != null) {
                    pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.LOAD_TEMPLATE_READY_START;
                }
                return super.provideTaskConfig();
            }

            @Override // X.C1527310pjq
            public final void beforeReadTemplate() {
                super.beforeReadTemplate();
                PageInfo pageInfo = this.LIZ.c;
                if (pageInfo != null) {
                    pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.READ_TEMPLATE_START;
                    if (pageInfo.LJIL == -1) {
                        pageInfo.LJIL = System.currentTimeMillis();
                    }
                }
            }

            {
                this.LIZ = c1157710g7i;
            }

            @Override // X.C1527310pjq
            public final void loadTemplateReady(ResourceInfo resourceInfo) {
                super.loadTemplateReady(resourceInfo);
                PageInfo pageInfo = this.LIZ.c;
                if (pageInfo != null) {
                    pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.LOAD_TEMPLATE_READY_END;
                    if (pageInfo.LJIJJ == -1) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        pageInfo.LJIJJ = jCurrentTimeMillis;
                        long j = pageInfo.LJIJ;
                        if (j != -1) {
                            pageInfo.LJIJJLI = jCurrentTimeMillis - j;
                        }
                    }
                }
            }

            @Override // X.C1527310pjq
            public final void afterReadTemplate(String str, byte[] bArr, IBulletLifeCycle iBulletLifeCycle) {
                super.afterReadTemplate(str, bArr, iBulletLifeCycle);
                PageInfo pageInfo = this.LIZ.c;
                if (pageInfo != null) {
                    pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.READ_TEMPLATE_END;
                    if (pageInfo.LJJ == -1) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        pageInfo.LJJ = jCurrentTimeMillis;
                        long j = pageInfo.LJIL;
                        if (j != -1 && jCurrentTimeMillis > j) {
                            pageInfo.LJJI = jCurrentTimeMillis - j;
                        }
                        long j2 = pageInfo.LJIJ;
                        if (j2 != -1 && jCurrentTimeMillis > j2) {
                            pageInfo.LJJIFFI = jCurrentTimeMillis - j2;
                        }
                    }
                }
            }
        };
    }

    @Override // X.AbstractC1525370pgi, X.InterfaceC1155450g44
    public final void destroy() {
        LuckyCatLynxView luckyCatLynxView;
        super.destroy();
        WeakReference<LuckyCatLynxView> weakReference = C1157730g7k.a;
        WeakReference<LuckyCatLynxView> weakReference2 = C1157730g7k.a;
        if (weakReference2 != null) {
            luckyCatLynxView = weakReference2.get();
        } else {
            luckyCatLynxView = null;
        }
        if (Intrinsics.areEqual(luckyCatLynxView, this)) {
            C1157730g7k.a = null;
        }
        QmiHandler.removeCallbacksAndMessages2(this.s, null);
    }

    @Override // X.AbstractC1525370pgi, X.InterfaceC1155450g44
    public final void onHide() {
        String str = this.o;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHide ");
        sb.append(this);
        C1160410gC4.LIZJ(str, StringBuilderCache.release(sb));
        super.onHide();
        WeakReference<LuckyCatLynxView> weakReference = C1157730g7k.a;
    }

    public final class LuckyCatLynxClient extends LynxViewClient {
        @Override // com.lynx.tasm.LynxViewClient
        public final void onFirstScreen() {
            C1160410gC4.LIZJ("LuckycatContainer", "onFirstScreen");
            super.onFirstScreen();
            PageInfo pageInfo = LuckyCatLynxView.this.u.c;
            if (pageInfo != null) {
                pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.FIRST_SCREEN;
                if (pageInfo.LJJIIJZLJL == -1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    pageInfo.LJJIIJZLJL = jCurrentTimeMillis;
                    long j = pageInfo.LJJII;
                    if (j != -1) {
                        long j2 = jCurrentTimeMillis - j;
                        pageInfo.LJJIJIL = j2;
                        if (j2 < 0) {
                            pageInfo.LJJIJIL = -1L;
                        }
                    }
                }
            }
            C1985707jQ.LIZ(new ALambdaS856S0100000_25(this, 86));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onLoadSuccess() {
            C1160410gC4.LIZJ("LuckycatContainer", "onLoadSuccess");
            super.onLoadSuccess();
            LuckyCatLynxView luckyCatLynxView = LuckyCatLynxView.this;
            luckyCatLynxView.r = true;
            QmiHandler.removeMessages2(luckyCatLynxView.s, 1);
            QmiHandler.removeMessages2(LuckyCatLynxView.this.s, 2);
            LuckyCatLynxView.this.u.LJIIJ();
            LuckyCatLynxView.this.u.LJIIIZ();
            InterfaceC1156830g6I interfaceC1156830g6I = LuckyCatLynxView.this.f8128t;
            if ((interfaceC1156830g6I instanceof InterfaceC1156860g6L) && interfaceC1156830g6I != null) {
                ((InterfaceC1156860g6L) interfaceC1156830g6I).LIZ();
            }
        }

        public LuckyCatLynxClient() {
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onPageStart(String str) {
            C1160410gC4.LIZJ("LuckycatContainer", "onPageStart url");
            super.onPageStart(str);
            LuckyCatLynxView.this.u.LJIILJJIL(str);
            C1985707jQ.LIZ(new ALambdaS856S0100000_25(this, 87));
        }

        @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
        public final void onReceivedError(LynxError lynxError) {
            String msg;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceivedError ");
            Integer numValueOf = null;
            if (lynxError != null) {
                msg = lynxError.getMsg();
            } else {
                msg = null;
            }
            sb.append(msg);
            sb.append(' ');
            if (lynxError != null) {
                numValueOf = Integer.valueOf(lynxError.getErrorCode());
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onReceivedError ");
            sb2.append(lynxError);
            C1160410gC4.LIZJ("LuckycatContainer", StringBuilderCache.release(sb2));
            super.onReceivedError(lynxError);
            LuckyCatLynxView luckyCatLynxView = LuckyCatLynxView.this;
            if (luckyCatLynxView.f8128t == null && (luckyCatLynxView.k instanceof LuckyCatLynxTransparentActivity) && !luckyCatLynxView.k.isFinishing()) {
                luckyCatLynxView.k.finish();
            }
            if (lynxError != null) {
                C1985707jQ.LIZ(new ALambdaS550S0200000_25(this, lynxError, 19));
            }
        }

        @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
        public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
            CloseableReference closeableReferenceLIZJ;
            boolean z;
            if (TextUtils.isEmpty(str2)) {
                completionHandler.imageLoadCompletion(null, null);
                return;
            }
            InterfaceC1157750g7m interfaceC1157750g7m = (InterfaceC1157750g7m) ServiceCenter.Companion.instance().get("luckycat", InterfaceC1157760g7n.class);
            if (interfaceC1157750g7m == null) {
                completionHandler.imageLoadCompletion(null, null);
                return;
            }
            if (str2 != null) {
                closeableReferenceLIZJ = interfaceC1157750g7m.LIZJ(str2);
            } else {
                closeableReferenceLIZJ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache hit, src = ");
            sb.append(str2);
            sb.append(' ');
            if (closeableReferenceLIZJ != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            completionHandler.imageLoadCompletion(closeableReferenceLIZJ, null);
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void initView() {
        this.p = new FrameLayout(this.k);
        LIZLLL();
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayout = this.p;
            if (frameLayout != null) {
                frameLayout.addView(view, 0);
            }
        }
        InterfaceC1156830g6I interfaceC1156830g6I = this.f8128t;
        if (interfaceC1156830g6I != null) {
            interfaceC1156830g6I.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 1181));
            interfaceC1156830g6I.setOnRetryClickListener(new ACListenerS18S0200000_4(interfaceC1156830g6I, this, 81));
        }
    }

    @Override // X.AbstractC1525370pgi, X.InterfaceC1155450g44
    public final void onShow() {
        WeakReference<LuckyCatLynxView> weakReference = C1157730g7k.a;
        C1157730g7k.a = new WeakReference<>(this);
        String str = this.o;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow  ");
        sb.append(this);
        C1160410gC4.LIZJ(str, StringBuilderCache.release(sb));
        super.onShow();
        if (this.l.enableAutoRetry() && !this.r) {
            LJI(PageLoadReason.KEEP_LIVE_RETRY);
        }
    }

    public final void LJI(PageLoadReason pageLoadReason) {
        this.u.LJIILLIIL(this.d, pageLoadReason);
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        this.u.LJIJI(luckyCatConfigManager.isLynxInited());
        this.l.loadUrl(pageLoadReason);
    }

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) throws JSONException {
        Integer numValueOf;
        InterfaceC1156830g6I interfaceC1156830g6I;
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                C1160410gC4.LIZJ("LuckycatContainer", "MSG_ENABLE_AUTO_RETRY");
                this.r = false;
                return;
            }
            if (numValueOf.intValue() != 2) {
                return;
            }
            C1160410gC4.LIZJ("LuckycatContainer", "加载url timeout");
            if (!this.r && (interfaceC1156830g6I = this.f8128t) != null && interfaceC1156830g6I.isShowLoadingView()) {
                this.f8128t.dismissLoadingView();
                this.u.LIZJ("time_out");
                InterfaceC1156830g6I interfaceC1156830g6I2 = this.f8128t;
                if (interfaceC1156830g6I2 instanceof InterfaceC1156860g6L) {
                    InterfaceC1156860g6L interfaceC1156860g6L = (InterfaceC1156860g6L) interfaceC1156830g6I2;
                    StringBuilder sb = StringBuilderCache.get();
                    long j = this.l.getExtra().getLong("load_timeout");
                    if (j < 20000) {
                        j = 20000;
                    }
                    sb.append(j);
                    sb.append("ms内没有回调LynxViewClient#onLoadSuccess, 所以timeout了.");
                    StringBuilderCache.release(sb);
                    interfaceC1156860g6L.LIZIZ();
                } else {
                    interfaceC1156830g6I2.showRetryView();
                }
                this.u.LJ(90071, "loading_url_time_out");
            }
            QmiHandler.removeMessages2(this.s, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0g7p] */
    @Override // X.AbstractC1525370pgi, X.InterfaceC1155450g44
    public final void loadUrl(String str) {
        this.r = true;
        QmiHandler.removeMessages2(this.s, 1);
        HandlerC1150100fvR handlerC1150100fvR = this.s;
        long j = this.l.getExtra().getLong("auto_retry_interval");
        long j2 = 20000;
        if (j < 20000) {
            j = 20000;
        }
        handlerC1150100fvR.sendEmptyMessageDelayed(1, j);
        InterfaceC1156830g6I interfaceC1156830g6I = this.f8128t;
        if (interfaceC1156830g6I != null && !interfaceC1156830g6I.isShowLoadingView()) {
            this.f8128t.showLoadingView();
            this.u.LJIJ();
        }
        InterfaceC1156830g6I interfaceC1156830g6I2 = this.f8128t;
        if (interfaceC1156830g6I2 != null) {
            interfaceC1156830g6I2.dismissRetryView();
        }
        InterfaceC1157750g7m interfaceC1157750g7m = (InterfaceC1157750g7m) ServiceCenter.Companion.instance().get("luckycat", InterfaceC1157760g7n.class);
        if (interfaceC1157750g7m != 0) {
            interfaceC1157750g7m.LJJIJIL(str, new Object() { // from class: X.0g7p
            }, AFLambdaS438S0000000_25.get$arr$(7));
        }
        if (this.l.getExtra().getBoolean("enable_load_timeout", true)) {
            QmiHandler.removeMessages2(this.s, 2);
            HandlerC1150100fvR handlerC1150100fvR2 = this.s;
            long j3 = this.l.getExtra().getLong("load_timeout");
            if (j3 >= 20000) {
                j2 = j3;
            }
            handlerC1150100fvR2.sendEmptyMessageDelayed(2, j2);
        }
        this.u.LJII(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real load url ");
        sb.append(str);
        C1160410gC4.LIZJ("LuckycatContainer", StringBuilderCache.release(sb));
        super.loadUrl(str);
    }

    public LuckyCatLynxView(Activity activity, InterfaceC1152050fya interfaceC1152050fya, InterfaceC1525420pgn interfaceC1525420pgn, InterfaceC1156830g6I interfaceC1156830g6I, C1157710g7i c1157710g7i, C1158480g8x c1158480g8x) {
        super(activity, interfaceC1152050fya, interfaceC1525420pgn, c1158480g8x);
        this.f8128t = interfaceC1156830g6I;
        this.u = c1157710g7i;
        this.o = "LuckyCatLynxView";
        this.q = new LuckyCatLynxClient();
        this.r = true;
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC1150100fvR, "LuckyCatLynxView_<init>_mainHandler");
        this.s = handlerC1150100fvR;
    }
}
