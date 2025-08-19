package com.bytedance.ug.sdk.luckydog.business.tab;

import X.C0XNL;
import X.C1153870g1W;
import X.C1153880g1X;
import X.C2352451Gw4;
import X.C2352551GwE;
import X.C2352611GwK;
import X.C2352621GwL;
import Y.ACListenerS87S0100000_51;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.view.LuckyDogTabViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class LuckyDogTabViewLayout extends LuckyDogTabViewGroup implements WeakHandler.IHandler {
    public volatile boolean mClickDisappear;
    public Handler mHandler;
    public volatile boolean mIsClickDismiss;
    public volatile long mIsShowingTipId;
    public volatile boolean mIsVisible;
    public volatile long mLottieId;
    public LottieAnimationView mLottieView;
    public C2352621GwL mPendingLottieBean;
    public C2352551GwE mPendingTipsBean;
    public Map<String, Object> mTabEventParam;
    public TextView mTvTips;

    public boolean com_bytedance_ug_sdk_luckydog_business_tab_LuckyDogTabViewLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.LuckyDogTabViewGroup, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ug_sdk_luckydog_business_tab_LuckyDogTabViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void dismissLottieAndTips() throws JSONException {
        dismissLottieView(false);
        dismissTips();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.LuckyDogTabViewGroup
    public boolean isTipsShowing() {
        if (this.mTvTips.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.LuckyDogTabViewGroup
    public void onClickTab() throws JSONException {
        LuckyDogLogger.i("LuckyDogTabViewLayout", "onClickTab() is called");
        if (this.mIsClickDismiss) {
            dismissTips();
        }
        if (this.mClickDisappear) {
            dismissLottieView(true);
        }
        Map<String, Object> map = this.mTabEventParam;
        if (map != null) {
            LuckyDogEventHelper.onTabClickEvent(map);
        } else {
            LuckyDogEventHelper.onTabClickEvent(new HashMap());
        }
    }

    public void dismissTips() throws JSONException {
        LuckyDogLogger.i("LuckyDogTabViewLayout", "dismissTips() called");
        this.mPendingTipsBean = null;
        if (isTipsShowing()) {
            this.mTvTips.setVisibility(4);
            this.mTvTips.setText("");
            LuckyDogLogger.i("LuckyDogTabViewLayout", "dismissTips(), mTvTips set invisible and null");
            C1153880g1X c1153880g1X = C1153870g1W.LIZ;
            if (c1153880g1X.LIZ != null) {
                LuckyDogLogger.i("LuckyDogTabAdaptManager", "dismissTabTips is called");
                c1153880g1X.LIZ.dismissTabTips();
            }
            LuckyDogTabViewGroup.ITipsStatusObserver iTipsStatusObserver = this.mTipsStatusObserver;
            if (iTipsStatusObserver != null) {
                iTipsStatusObserver.onTipsStatus(false);
            }
            LuckyDogEventHelper.sendTipsDismissEvent(this.mIsShowingTipId, TimeManager.inst().getCurrentTimeStamp());
            this.mIsShowingTipId = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setImageBitmap$0(View view) {
        onClickTab();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.LuckyDogTabViewGroup
    public void initView(Context context) {
        View.inflate(context, R.layout.__res_0x7f0d235b, this);
        this.mIvTab = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p_s_res_0x7f0a6bd7);
        this.mLottieView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p_t_res_0x7f0a6bd8);
        this.mTvTips = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p_0_res_0x7f0a6bdf);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) throws JSONException, NumberFormatException {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.mIsVisible = z;
        if (this.mIsVisible) {
            if (this.mPendingTipsBean != null) {
                LuckyDogLogger.i("LuckyDogTabViewLayout", "onWindowVisibilityChanged(), mPendingTipsBean is not null");
                showTips(this.mPendingTipsBean);
                this.mPendingTipsBean = null;
            }
            if (this.mPendingLottieBean != null) {
                LuckyDogLogger.i("LuckyDogTabViewLayout", "onWindowVisibilityChanged(), mPendingLottieBean is not null");
                playLottie(this.mPendingLottieBean);
                this.mPendingLottieBean = null;
            }
        }
    }

    public void dismissLottieView(boolean z) throws JSONException {
        LuckyDogLogger.i("LuckyDogTabViewLayout", "dismissLottieView() called");
        this.mPendingLottieBean = null;
        this.mIvTab.setVisibility(0);
        if (this.mLottieView.getVisibility() == 0) {
            LuckyDogLogger.i("LuckyDogTabViewLayout", "dismissLottieView(), mLottieView set gone");
            this.mLottieView.setVisibility(8);
            this.mLottieView.cancelAnimation();
            C1153880g1X c1153880g1X = C1153870g1W.LIZ;
            if (c1153880g1X.LIZ != null) {
                LuckyDogLogger.i("LuckyDogTabAdaptManager", "dismissTabLottie is called");
                c1153880g1X.LIZ.dismissTabLottie();
            }
            if (z && this.mLottieId > 0) {
                LuckyDogLocalStorage.setShownLottieId(this.mLottieId);
            }
            this.mClickDisappear = false;
            this.mLottieId = 0L;
            LuckyDogEventHelper.sendLottieDismissEvent(this.mLottieId, TimeManager.inst().getCurrentTimeStamp());
        }
    }

    public void showRainLottie(C2352611GwK c2352611GwK) throws JSONException {
        if (c2352611GwK == null) {
            return;
        }
        QmiHandler.removeMessages2(this.mHandler, 1002);
        QmiHandler.removeMessages2(this.mHandler, 1005);
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1002;
        messageObtain.obj = c2352611GwK;
        if (currentTimeStamp < c2352611GwK.LJ) {
            LuckyDogLogger.i("LuckyDogTabViewLayout", "showRainLottie(), is preheat period");
            C2352621GwL c2352621GwL = new C2352621GwL();
            c2352621GwL.LIZLLL = c2352611GwK.LIZLLL;
            c2352621GwL.LIZJ = c2352611GwK.LIZJ;
            c2352621GwL.LIZ = c2352611GwK.LIZ;
            c2352621GwL.LIZIZ = c2352611GwK.LJI;
            playLottie(c2352621GwL);
            this.mHandler.sendMessageDelayed(messageObtain, c2352611GwK.LJ - currentTimeStamp);
            return;
        }
        if (currentTimeStamp < c2352611GwK.LJFF) {
            LuckyDogLogger.i("LuckyDogTabViewLayout", "showRainLottie(), is raining period");
            this.mHandler.sendMessageDelayed(messageObtain, 0L);
        } else {
            LuckyDogLogger.i("LuckyDogTabViewLayout", "showRainLottie(), is end rain period");
            this.mHandler.sendEmptyMessage(1005);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showRainTips(X.C2352451Gw4 r14) {
        /*
            r13 = this;
            java.lang.String r0 = "showRainTips() called"
            java.lang.String r8 = "LuckyDogTabViewLayout"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r8, r0)
            if (r14 != 0) goto La
            return
        La:
            android.os.Handler r0 = r13.mHandler
            r6 = 1000(0x3e8, float:1.401E-42)
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r6)
            android.os.Handler r0 = r13.mHandler
            r5 = 1001(0x3e9, float:1.403E-42)
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r5)
            android.os.Handler r0 = r13.mHandler
            r10 = 1003(0x3eb, float:1.406E-42)
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r10)
            android.os.Handler r0 = r13.mHandler
            r9 = 1004(0x3ec, float:1.407E-42)
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r9)
            android.os.Message r7 = android.os.Message.obtain()
            r7.obj = r14
            com.bytedance.ug.sdk.luckydog.api.time.TimeManager r0 = com.bytedance.ug.sdk.luckydog.api.time.TimeManager.inst()
            long r11 = r0.getCurrentTimeStamp()
            long r0 = r14.LJIIIZ
            int r3 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            r1 = 0
            if (r3 >= 0) goto L71
            long r3 = r14.LJIIIIZZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L6e
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 >= 0) goto L6b
            r7.what = r6
        L48:
            android.os.Handler r0 = r13.mHandler
            r0.sendMessage(r7)
        L4d:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showRainTips(), message.what = "
            r3.append(r0)
            int r0 = r7.what
            r3.append(r0)
            java.lang.String r0 = ", delayMillis = "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r8, r0)
            return
        L6b:
            r7.what = r5
            goto L48
        L6e:
            r7.what = r6
            goto L48
        L71:
            long r3 = r14.LJIIL
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 >= 0) goto Lc1
            long r5 = r14.LJIIJ
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L9b
            long r3 = r14.LJIIJJI
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L9b
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 < 0) goto L8f
            r7.what = r9
        L89:
            android.os.Handler r0 = r13.mHandler
            r0.sendMessageDelayed(r7, r1)
            goto L4d
        L8f:
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 < 0) goto L96
            r7.what = r10
            goto L89
        L96:
            r7.what = r10
            long r1 = r5 - r11
            goto L89
        L9b:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lad
            r7.what = r10
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 >= 0) goto La7
            long r1 = r5 - r11
        La7:
            android.os.Handler r0 = r13.mHandler
            r0.sendMessageDelayed(r7, r1)
            goto L4d
        Lad:
            long r3 = r14.LJIIJJI
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L4d
            r7.what = r9
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 >= 0) goto Lbb
            long r1 = r3 - r11
        Lbb:
            android.os.Handler r0 = r13.mHandler
            r0.sendMessageDelayed(r7, r1)
            goto L4d
        Lc1:
            r0 = 1005(0x3ed, float:1.408E-42)
            r7.what = r0
            android.os.Handler r0 = r13.mHandler
            r0.sendMessage(r7)
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.business.tab.LuckyDogTabViewLayout.showRainTips(X.1Gw4):void");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) throws JSONException, NumberFormatException {
        if (message == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMsg(), message.what = ");
        sb.append(message.what);
        LuckyDogLogger.i("LuckyDogTabViewLayout", StringBuilderCache.release(sb));
        int i = message.what;
        if (i == 1002) {
            C2352611GwK c2352611GwK = (C2352611GwK) message.obj;
            playLottie(c2352611GwK);
            dismissTips();
            this.mHandler.sendEmptyMessageDelayed(1005, c2352611GwK.LJFF - TimeManager.inst().getCurrentTimeStamp());
            return;
        }
        if (i == 1000) {
            C2352451Gw4 c2352451Gw4 = (C2352451Gw4) message.obj;
            c2352451Gw4.LIZIZ = c2352451Gw4.LJIILIIL;
            showTips(c2352451Gw4);
            if (c2352451Gw4.LJIIIIZZ <= 0) {
                return;
            }
            Message messageObtainMessage = this.mHandler.obtainMessage();
            messageObtainMessage.obj = c2352451Gw4;
            messageObtainMessage.what = 1001;
            this.mHandler.sendMessageDelayed(messageObtainMessage, c2352451Gw4.LJIIIIZZ - TimeManager.inst().getCurrentTimeStamp());
            return;
        }
        if (i == 1001) {
            C2352451Gw4 c2352451Gw42 = (C2352451Gw4) message.obj;
            long currentTimeStamp = (c2352451Gw42.LJIIIZ - TimeManager.inst().getCurrentTimeStamp()) / 1000;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(currentTimeStamp);
            sb2.append(c2352451Gw42.LJIILJJIL);
            c2352451Gw42.LIZIZ = StringBuilderCache.release(sb2);
            showTips(c2352451Gw42);
            if (currentTimeStamp > 0) {
                Message messageObtainMessage2 = this.mHandler.obtainMessage();
                messageObtainMessage2.obj = c2352451Gw42;
                messageObtainMessage2.what = 1001;
                this.mHandler.sendMessageDelayed(messageObtainMessage2, 1000L);
                return;
            }
            dismissTips();
            return;
        }
        if (i == 1003) {
            C2352451Gw4 c2352451Gw43 = (C2352451Gw4) message.obj;
            long currentTimeStamp2 = (c2352451Gw43.LJIIL - TimeManager.inst().getCurrentTimeStamp()) / 1000;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((currentTimeStamp2 / 60) + 1);
            sb3.append(c2352451Gw43.LJIILL);
            c2352451Gw43.LIZIZ = StringBuilderCache.release(sb3);
            showTips(c2352451Gw43);
            Message messageObtainMessage3 = this.mHandler.obtainMessage();
            messageObtainMessage3.obj = c2352451Gw43;
            long j = c2352451Gw43.LJIIJJI;
            if (j > 0) {
                long j2 = currentTimeStamp2 - ((c2352451Gw43.LJIIL - j) / 1000);
                if (j2 <= currentTimeStamp2 % 60) {
                    messageObtainMessage3.what = 1004;
                    this.mHandler.sendMessageDelayed(messageObtainMessage3, j2 * 1000);
                    return;
                }
            }
            messageObtainMessage3.what = 1003;
            this.mHandler.sendMessageDelayed(messageObtainMessage3, ((currentTimeStamp2 % 60) + 1) * 1000);
            return;
        }
        if (i == 1004) {
            C2352451Gw4 c2352451Gw44 = (C2352451Gw4) message.obj;
            long currentTimeStamp3 = (c2352451Gw44.LJIIL - TimeManager.inst().getCurrentTimeStamp()) / 1000;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(currentTimeStamp3);
            sb4.append(c2352451Gw44.LJIILLIIL);
            c2352451Gw44.LIZIZ = StringBuilderCache.release(sb4);
            showTips(c2352451Gw44);
            if (currentTimeStamp3 > 0) {
                Message messageObtainMessage4 = this.mHandler.obtainMessage();
                messageObtainMessage4.obj = c2352451Gw44;
                messageObtainMessage4.what = 1004;
                this.mHandler.sendMessageDelayed(messageObtainMessage4, 1000L);
                return;
            }
            dismissTips();
            return;
        }
        if (i != 1005) {
            return;
        }
        dismissLottieAndTips();
    }

    public void playLottie(final C2352621GwL c2352621GwL) throws JSONException {
        long j;
        LuckyDogLogger.i("LuckyDogTabViewLayout", "playLottie() is called");
        if (c2352621GwL != null && !TextUtils.isEmpty(c2352621GwL.LIZIZ)) {
            if (!this.mIsVisible) {
                LuckyDogLogger.i("LuckyDogTabViewLayout", "playLottie(), window is invisible");
                this.mPendingLottieBean = c2352621GwL;
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mLottieView.getLayoutParams();
            layoutParams.width = this.mIvTab.getLayoutParams().width;
            layoutParams.height = this.mIvTab.getLayoutParams().height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mLottieView, layoutParams);
            C1153880g1X c1153880g1X = C1153870g1W.LIZ;
            String str = c2352621GwL.LIZIZ;
            int iPx2sp = (int) px2sp(this.mContext, layoutParams.width);
            int iPx2sp2 = (int) px2sp(this.mContext, layoutParams.height);
            boolean z = c2352621GwL.LIZJ;
            boolean z2 = c2352621GwL.LIZLLL;
            if (c1153880g1X.LIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showTabLottie lottieFilePath: ");
                sb.append(str);
                sb.append(", width: ");
                sb.append(iPx2sp);
                sb.append(", height: ");
                sb.append(iPx2sp2);
                sb.append(", isRepeat: ");
                sb.append(z);
                sb.append(", isClickDisappear: ");
                sb.append(z2);
                LuckyDogLogger.i("LuckyDogTabAdaptManager", StringBuilderCache.release(sb));
                c1153880g1X.LIZ.showTabLottie(str, iPx2sp, iPx2sp2, z, z2);
            }
            this.mClickDisappear = c2352621GwL.LIZLLL;
            this.mLottieId = c2352621GwL.LIZ;
            try {
                final FileInputStream fileInputStream = new FileInputStream(new File(c2352621GwL.LIZIZ));
                this.mLottieView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0g1b
                    @Override // com.airbnb.lottie.ImageAssetDelegate
                    public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        C2352481Gw7 c2352481Gw7 = C1153820g1R.LIZ;
                        String str2 = c2352621GwL.LIZIZ;
                        c2352481Gw7.getClass();
                        sb2.append(C2352481Gw7.LJIJI(str2));
                        sb2.append(lottieImageAsset.getFileName());
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(StringBuilderCache.release(sb2));
                    }
                });
                LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(fileInputStream, c2352621GwL.LIZIZ);
                lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.1GwG
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) throws JSONException, IOException {
                        this.LIZ.lambda$playLottie$1(fileInputStream, c2352621GwL, (LottieComposition) obj);
                    }
                });
                lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.1GwI
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) throws JSONException, IOException {
                        this.LIZ.lambda$playLottie$2(fileInputStream, (Throwable) obj);
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.tab.luc7", "pllot", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("playLottie exception: ");
                sb2.append(e.getMessage());
                LuckyDogLogger.e("LuckyDogTabViewLayout", StringBuilderCache.release(sb2));
                return;
            }
        }
        dismissLottieView(false);
        if (c2352621GwL != null) {
            j = c2352621GwL.LIZ;
        } else {
            j = 0;
        }
        LuckyDogEventHelper.sendLottieShowEvent(j, "fail", "lottie path is empty");
    }

    public void showTips(C2352551GwE c2352551GwE) throws JSONException, NumberFormatException {
        LuckyDogLogger.i("LuckyDogTabViewLayout", "showTips() called");
        if (c2352551GwE != null && !TextUtils.isEmpty(c2352551GwE.LIZIZ)) {
            Bitmap bitmap = c2352551GwE.LJ;
            if (bitmap == null) {
                LuckyDogLogger.i("LuckyDogTabViewLayout", "tips background bitmap is empty");
                LuckyDogEventHelper.sendTipsShowEvent(c2352551GwE.LIZ, "fail");
                return;
            }
            if (!this.mIsVisible) {
                LuckyDogLogger.i("LuckyDogTabViewLayout", "showTips(), window is invisible");
                this.mPendingTipsBean = c2352551GwE;
                return;
            }
            this.mTvTips.setText(c2352551GwE.LIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tips show = ");
            sb.append(this.mTvTips.getText().toString());
            LuckyDogLogger.i("LuckyDogTabViewLayout", StringBuilderCache.release(sb));
            boolean zIsTipsShowing = isTipsShowing();
            C1153880g1X c1153880g1X = C1153870g1W.LIZ;
            String str = c2352551GwE.LIZIZ;
            long j = c2352551GwE.LJFF;
            boolean z = c2352551GwE.LJI;
            boolean z2 = !zIsTipsShowing;
            if (c1153880g1X.LIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showTabTips tipsContent: ");
                sb2.append(str);
                sb2.append(", showDuration: ");
                sb2.append(j);
                sb2.append(", isClickDisappear: ");
                sb2.append(z);
                LuckyDogLogger.i("LuckyDogTabAdaptManager", StringBuilderCache.release(sb2));
                c1153880g1X.LIZ.showTabTips(str, j, z, z2);
            }
            if (zIsTipsShowing) {
                return;
            }
            this.mTvTips.setVisibility(0);
            String str2 = c2352551GwE.LJII;
            try {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mTvTips.getLayoutParams();
                if (!TextUtils.isEmpty(str2)) {
                    String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 4) {
                        int i = Integer.parseInt(strArrSplit[0]);
                        int i2 = Integer.parseInt(strArrSplit[1]);
                        int i3 = Integer.parseInt(strArrSplit[2]);
                        int i4 = Integer.parseInt(strArrSplit[3]);
                        if (i3 > 0) {
                            layoutParams.width = (int) sp2Px(this.mContext, i3);
                        }
                        if (i4 > 0) {
                            layoutParams.height = (int) sp2Px(this.mContext, i4);
                        }
                        if (i > Integer.MIN_VALUE) {
                            layoutParams.leftMargin = (int) sp2Px(this.mContext, i);
                        }
                        if (i2 > Integer.MIN_VALUE) {
                            layoutParams.topMargin = (int) sp2Px(this.mContext, i2);
                        }
                        this.mTvTips.setPadding(0, 0, 0, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mTvTips, layoutParams);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.tab.luc7", "stip", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("parse icon size exception:");
                sb3.append(e);
                LuckyDogLogger.e("LuckyDogTabViewLayout", StringBuilderCache.release(sb3));
            }
            int i5 = c2352551GwE.LIZLLL;
            if (i5 > 0) {
                this.mTvTips.setTextSize(2, i5);
            }
            if (!TextUtils.isEmpty(c2352551GwE.LIZJ)) {
                try {
                    this.mTvTips.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c2352551GwE.LIZJ));
                } catch (IllegalArgumentException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.bu.tab.luc7", "stip", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                }
            }
            byte[] ninePatchChunk = bitmap.getNinePatchChunk();
            if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                this.mTvTips.setBackground(new NinePatchDrawable(bitmap, ninePatchChunk, new Rect(), null));
            } else {
                this.mTvTips.setBackground(new BitmapDrawable(bitmap));
            }
            LuckyDogTabViewGroup.ITipsStatusObserver iTipsStatusObserver = this.mTipsStatusObserver;
            if (iTipsStatusObserver != null) {
                iTipsStatusObserver.onTipsStatus(true);
            }
            long j2 = c2352551GwE.LJFF;
            if (j2 > 0) {
                this.mHandler.postDelayed(new Runnable() { // from class: X.1GwF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        LuckyDogLogger.i("LuckyDogTabViewLayout", "tips show time over");
                        this.a.dismissTips();
                    }
                }, j2);
            }
            this.mIsClickDismiss = c2352551GwE.LJI;
            this.mIsShowingTipId = c2352551GwE.LIZ;
            LuckyDogEventHelper.sendTipsShowEvent(this.mIsShowingTipId, "success");
            return;
        }
        long j3 = 0;
        LuckyDogLogger.i("LuckyDogTabViewLayout", "tips content is empty");
        dismissTips();
        if (c2352551GwE != null) {
            j3 = c2352551GwE.LIZ;
        }
        LuckyDogEventHelper.sendTipsShowEvent(j3, "fail");
    }

    public LuckyDogTabViewLayout(Context context, Map<String, Object> map) {
        super(context);
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LuckyDogTabViewLayout_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mIsVisible = true;
        this.mIsClickDismiss = true;
        this.mTabEventParam = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playLottie$2(FileInputStream fileInputStream, Throwable th) throws JSONException, IOException {
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.tab.luc7", "lam77lot2", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LuckyDogEventHelper.sendLottieShowEvent(this.mLottieId, "fail", "lottie composition callback fail");
    }

    public static boolean com_bytedance_ug_sdk_luckydog_business_tab_LuckyDogTabViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LuckyDogTabViewLayout luckyDogTabViewLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(luckyDogTabViewLayout.com_bytedance_ug_sdk_luckydog_business_tab_LuckyDogTabViewLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, luckyDogTabViewLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.tab.luc7", "com_bytedance_ug_sdk_luckydog_business_tab_LuckyDogTabViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void onPlay(LottieComposition lottieComposition, boolean z) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlay() called, isRepeat: ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogTabViewLayout", StringBuilderCache.release(sb));
        if (lottieComposition == null) {
            LuckyDogEventHelper.sendLottieShowEvent(this.mLottieId, "fail", "lottie composition is null");
            return;
        }
        this.mLottieView.setComposition(lottieComposition);
        this.mLottieView.setProgress(0.0f);
        if (z) {
            this.mLottieView.setRepeatMode(1);
            this.mLottieView.setRepeatCount(-1);
        } else {
            this.mLottieView.setRepeatCount(0);
        }
        this.mLottieView.removeAllAnimatorListeners();
        this.mLottieView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.1Gw3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) throws JSONException {
                LuckyDogLogger.i("LuckyDogTabViewLayout", "onAnimationEnd is called");
                this.a.dismissLottieView(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) throws JSONException {
                LuckyDogLogger.i("LuckyDogTabViewLayout", "onAnimationStart is called");
                this.a.mLottieView.setImageAlpha(255);
                this.a.mIvTab.setVisibility(4);
                LuckyDogEventHelper.sendLottieShowEvent(this.a.mLottieId, "success", "");
            }
        });
        this.mLottieView.setVisibility(0);
        this.mLottieView.setImageAlpha(0);
        this.mLottieView.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$playLottie$1(FileInputStream fileInputStream, C2352621GwL c2352621GwL, LottieComposition lottieComposition) throws JSONException, IOException {
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.tab.luc7", "lam77lot3", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        onPlay(lottieComposition, c2352621GwL.LIZJ);
    }

    public void setImageBitmap(String str, Bitmap bitmap, String str2) {
        setImageBitmap(bitmap, str2);
        C1153880g1X c1153880g1X = C1153870g1W.LIZ;
        int iPx2sp = (int) px2sp(this.mContext, this.mIvTab.getLayoutParams().width);
        int iPx2sp2 = (int) px2sp(this.mContext, this.mIvTab.getLayoutParams().height);
        ACListenerS87S0100000_51 aCListenerS87S0100000_51 = new ACListenerS87S0100000_51(this, 5);
        if (c1153880g1X.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showTabIcon iconPath: ");
            sb.append(str);
            sb.append(", width: ");
            sb.append(iPx2sp);
            sb.append(", height: ");
            sb.append(iPx2sp2);
            LuckyDogLogger.i("LuckyDogTabAdaptManager", StringBuilderCache.release(sb));
            c1153880g1X.LIZ.showTabIcon(str, iPx2sp, iPx2sp2, aCListenerS87S0100000_51);
        }
    }
}
