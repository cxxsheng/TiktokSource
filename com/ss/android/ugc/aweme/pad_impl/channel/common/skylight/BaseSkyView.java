package com.ss.android.ugc.aweme.pad_impl.channel.common.skylight;

import X.C0XNL;
import X.C1009230cGE;
import X.C109X;
import X.C10DP;
import X.C19249310Ci;
import X.C19249610Cl;
import X.C19250010Cp;
import X.C281680AuB;
import X.C958770awq;
import X.C963560b4Z;
import X.HandlerC537660Kw5;
import X.InterfaceC19249710Cm;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes33.dex */
public abstract class BaseSkyView extends FrameLayout implements InterfaceC19249710Cm {
    public static final C19249310Ci Companion = new Object() { // from class: X.10Ci
    };
    public long beginTime;
    public HandlerC537660Kw5 handler;
    public boolean hasOpen;
    public boolean isRefreshFromInit;
    public FullScreenFeedFragment mFeedFragment;
    public C1009230cGE mSkyLightViewModel;
    public boolean mSkyViewEnterShowShow;
    public C19250010Cp performanceMonitor;

    public boolean com_ss_android_ugc_aweme_pad_impl_channel_common_skylight_BaseSkyView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract String getMEntranceName();

    public abstract String getMEventType();

    public abstract int getResId();

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_pad_impl_channel_common_skylight_BaseSkyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void refreshData();

    @Override // X.InterfaceC19249710Cm
    public long getBeginTime() {
        return this.beginTime;
    }

    @Override // X.InterfaceC19249710Cm
    public boolean getHasOpen() {
        return this.hasOpen;
    }

    public final C1009230cGE getMSkyLightViewModel() {
        return this.mSkyLightViewModel;
    }

    public final boolean getMSkyViewEnterShowShow() {
        return this.mSkyViewEnterShowShow;
    }

    @Override // X.InterfaceC19249710Cm
    public C19250010Cp getPerformanceMonitor() {
        return this.performanceMonitor;
    }

    public final boolean isRefreshFromInit() {
        return this.isRefreshFromInit;
    }

    public final boolean isSkyEnterShouldShow() {
        return this.mSkyViewEnterShowShow;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public void onRenderView() throws JSONException {
        getPerformanceMonitor().LIZIZ();
    }

    public void onStartNetRequest() {
        setBeginTime(SystemClock.elapsedRealtime());
    }

    public final void openSkyLightViewSafely() {
        sendEmptyMessage(1);
    }

    public void setViewModel() {
        m946catch("BaseSkyView", new ALambdaS869S0100000_38(this, 497));
    }

    public void hideSkyLightView() {
        MutableLiveData<C963560b4Z> mutableLiveData;
        C1009230cGE c1009230cGE = this.mSkyLightViewModel;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.f) != null) {
            mutableLiveData.postValue(new C963560b4Z(3, 2));
        }
    }

    public void initView() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, getResId(), this, true);
        }
    }

    public void openSkyLightView() {
        MutableLiveData<C963560b4Z> mutableLiveData;
        C1009230cGE c1009230cGE = this.mSkyLightViewModel;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.f) != null) {
            mutableLiveData.postValue(new C963560b4Z(1, 2));
        }
    }

    public final FullScreenFeedFragment getFeedFragment() {
        FragmentActivity fragmentActivity;
        FullScreenFeedFragment fullScreenFeedFragment = this.mFeedFragment;
        if (fullScreenFeedFragment != null) {
            return fullScreenFeedFragment;
        }
        Activity activity = ViewUtils.getActivity(getContext());
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FullScreenFeedFragment fragmentInner = getFragmentInner(supportFragmentManager);
        this.mFeedFragment = fragmentInner;
        return fragmentInner;
    }

    @Override // X.InterfaceC19249710Cm
    public void setBeginTime(long j) {
        this.beginTime = j;
    }

    @Override // X.InterfaceC19249710Cm
    public void setHasOpen(boolean z) {
        this.hasOpen = z;
    }

    public final void setMSkyLightViewModel(C1009230cGE c1009230cGE) {
        this.mSkyLightViewModel = c1009230cGE;
    }

    public final void setMSkyViewEnterShowShow(boolean z) {
        this.mSkyViewEnterShowShow = z;
    }

    public final void setRefreshFromInit(boolean z) {
        this.isRefreshFromInit = z;
    }

    public void setPerformanceMonitor(C19250010Cp c19250010Cp) {
        Intrinsics.checkNotNullParameter(c19250010Cp, "<set-?>");
        this.performanceMonitor = c19250010Cp;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseSkyView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void mobRenderView(C958770awq event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        onRenderView();
    }

    private final FullScreenFeedFragment getFragmentInner(FragmentManager fragmentManager) {
        int size;
        List listLIZ = C281680AuB.LIZ(fragmentManager);
        if (!listLIZ.isEmpty() && listLIZ.size() - 1 >= 0) {
            while (true) {
                int i = size - 1;
                Fragment fragment = (Fragment) listLIZ.get(size);
                if (fragment.isAdded()) {
                    if (fragment instanceof FullScreenFeedFragment) {
                        FullScreenFeedFragment fullScreenFeedFragment = (FullScreenFeedFragment) fragment;
                        if (TextUtils.equals(fullScreenFeedFragment.d, getMEventType())) {
                            return fullScreenFeedFragment;
                        }
                    }
                    FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    FullScreenFeedFragment fragmentInner = getFragmentInner(childFragmentManager);
                    if (fragmentInner != null) {
                        return fragmentInner;
                    }
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return null;
    }

    public static boolean com_ss_android_ugc_aweme_pad_impl_channel_common_skylight_BaseSkyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseSkyView baseSkyView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseSkyView.com_ss_android_ugc_aweme_pad_impl_channel_common_skylight_BaseSkyView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseSkyView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sky.bas192", "com_ss_android_ugc_aweme_pad_impl_channel_common_skylight_BaseSkyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* renamed from: catch, reason: not valid java name */
    public final void m946catch(String tag, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sky.bas192", "cat1", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                C109X.LIZIZ(tag, message);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSkyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSkyViewEnterShowShow = true;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Kw5
            public int r = -1;

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 1) {
                        int height = this.s.getHeight();
                        if (this.r == height) {
                            QmiHandler.removeMessages2(this, 1);
                            this.s.openSkyLightView();
                        }
                        if (height > this.r) {
                            this.r = height;
                            sendEmptyMessageDelayed(1, 100L);
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseSkyView_<init>_handler");
        this.handler = (HandlerC537660Kw5) transmitHandler;
        initView();
        setViewModel();
        this.beginTime = SystemClock.elapsedRealtime();
        ArrayMap<String, C19250010Cp> arrayMap = C10DP.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMEventType());
        sb.append("_skylight");
        this.performanceMonitor = C10DP.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC19249710Cm
    public void onFetchedContent(boolean z, String str, String str2, Integer num) {
        C19249610Cl.LIZ(this, z, str, str2, num);
    }
}
