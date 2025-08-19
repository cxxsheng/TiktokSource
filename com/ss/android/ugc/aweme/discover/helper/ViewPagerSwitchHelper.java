package com.ss.android.ugc.aweme.discover.helper;

import Y.ATListenerS629S0100000_23;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.helper.ViewPagerSwitchHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes17.dex */
public class ViewPagerSwitchHelper implements WeakHandler.IHandler {
    public final boolean isRtl;
    public long mDuration;
    public boolean mEnableAutoScroll;
    public Handler mHandler;
    public boolean mIsAutoSwitching;
    public Method mMethod;
    public View.OnTouchListener mTouchListener;
    public ViewPager mViewPager;
    public int realCount;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    public void stopAutoSwitch() {
        if (!this.mIsAutoSwitching) {
            return;
        }
        this.mIsAutoSwitching = false;
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
    }

    public void startAutoSwitch() {
        if (this.mIsAutoSwitching) {
            return;
        }
        this.mIsAutoSwitching = true;
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        Handler handler = this.mHandler;
        final long j = this.mDuration;
        handler.postDelayed(new Runnable(this, j) { // from class: X.0cWQ
            public CallbackRunnable _d_p;
            public final long a;
            public final WeakReference<ViewPagerSwitchHelper> b;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                ViewPagerSwitchHelper viewPagerSwitchHelper;
                WeakReference<ViewPagerSwitchHelper> weakReference = this.b;
                if (weakReference != null && weakReference.get() != null && (viewPagerSwitchHelper = this.b.get()) != null && viewPagerSwitchHelper.mHandler != null && viewPagerSwitchHelper.mIsAutoSwitching) {
                    viewPagerSwitchHelper.nextPage();
                    if (!viewPagerSwitchHelper.mIsAutoSwitching) {
                        QmiHandler.removeCallbacksAndMessages2(viewPagerSwitchHelper.mHandler, null);
                    } else {
                        viewPagerSwitchHelper.mHandler.postDelayed(this, this.a);
                    }
                }
            }

            {
                this.b = new WeakReference<>(this);
                this.a = j;
            }
        }, this.mDuration);
    }

    public void nextPage() throws Resources.NotFoundException {
        int i;
        if (!this.mIsAutoSwitching) {
            QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
            return;
        }
        int currentItem = this.mViewPager.getCurrentItem();
        if (this.isRtl) {
            i = -1;
        } else {
            i = 1;
        }
        int i2 = currentItem + i;
        if (i2 < 0) {
            i2 += this.realCount;
        }
        Method method = this.mMethod;
        if (method != null) {
            try {
                ViewPager viewPager = this.mViewPager;
                Boolean bool = Boolean.TRUE;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, viewPager, new Object[]{Integer.valueOf(i2), bool, bool, 1});
                return;
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.vie13", "nexpag", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.h.vie13", "nexpag", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        this.mViewPager.setCurrentItem(i2, true);
    }

    public void enableAutoScroll(boolean z) {
        this.mEnableAutoScroll = z;
    }

    public void setRealCount(int i) {
        this.realCount = i;
    }

    public ViewPagerSwitchHelper(ViewPager viewPager) {
        this(viewPager, 5000L);
    }

    public static boolean isRTL(Context context) {
        if (context == null || context.getResources().getConfiguration().getLayoutDirection() != 1) {
            return false;
        }
        return true;
    }

    public ViewPagerSwitchHelper(ViewPager viewPager, long j) throws NoSuchMethodException, SecurityException {
        this.mEnableAutoScroll = true;
        this.mTouchListener = new ATListenerS629S0100000_23(this, 4);
        this.mViewPager = viewPager;
        this.mDuration = j;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ViewPagerSwitchHelper_<init>_mHandler");
        this.mHandler = weakHandler;
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", cls, cls2, cls2, cls);
            this.mMethod = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.vie13", "<i", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager, this.mTouchListener);
        this.isRtl = isRTL(viewPager.getContext());
    }
}
