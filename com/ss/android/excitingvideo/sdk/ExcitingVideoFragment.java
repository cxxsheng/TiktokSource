package com.ss.android.excitingvideo.sdk;

import X.C12XF;
import X.C21432618nR;
import X.C21433118nW;
import X.C21454818r1;
import X.C21457218rP;
import X.C21458218rZ;
import X.C21458518rc;
import X.C21459218rj;
import X.InterfaceC21285518Bm;
import X.InterfaceC21387418g9;
import X.InterfaceC21433918ne;
import X.InterfaceC21459918rq;
import X.InterfaceC21460018rr;
import X.ViewOnClickListenerC21433818nd;
import Y.ARunnableS2S0111000_44;
import Y.ARunnableS380S0100000_44;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.IFallbackCallBack;
import com.bytedance.android.ad.rewarded.draw.IRewardAdDrawFragmentFactory;
import com.bytedance.android.ad.rewarded.draw.RewardAdDrawFragment;
import com.bytedance.android.ad.rewarded.lynx.AdLynxContainerType;
import com.bytedance.android.ad.rewarded.lynx.AdLynxRenderMode;
import com.bytedance.android.ad.rewarded.lynx.LynxTemplateLoadData;
import com.bytedance.android.ad.rewarded.pitaya.RewardAdDayLevelFeatureUtils;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.IDynamicAdListener;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;
import com.ss.android.excitingvideo.dynamicad.DynamicAdManager;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.FlavorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ExcitingVideoFragment extends Fragment implements IFragmentBack, IFragmentCloseListenerInner, IRewardOneMoreFragmentListener, SceneInterface {
    public FragmentActivity mActivity;
    public String mAdFrom;
    public ExcitingAdParamsModel mAdParamsModel;
    public String mCreatorId;
    public IDynamicAdListener mDynamicAdListener;
    public InterfaceC21459918rq mFpsTracer;
    public IFragmentBack mFragmentBack;
    public IFragmentCloseListener mFragmentClose;
    public InterfaceC21285518Bm mIRewardOneMoreMiniAppListener;
    public IRewardCompleteListener mRewardCompleteListener;
    public C21433118nW mRewardOnceMoreAdParams = new C21433118nW();
    public ViewOnClickListenerC21433818nd mRewardStateView;
    public FrameLayout mRootView;
    public VideoAd mVideoAd;
    public VideoCacheModel mVideoCacheModel;
    public Fragment mVideoDynamicAdFragment;

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public InterfaceC21285518Bm getRewardOneMoreMiniAppListener() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/excitingvideo/sdk/ExcitingVideoFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ExcitingVideoFragment";
    }

    public void setRewardOneMoreMiniAppListener(InterfaceC21285518Bm interfaceC21285518Bm) {
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public C21433118nW getRewardOnceMoreAdParams() {
        return this.mRewardOnceMoreAdParams;
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public boolean getEnableRewardOneMore() {
        return this.mRewardOnceMoreAdParams.LIZIZ;
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public int getRewardOneMoreCount() {
        return this.mRewardOnceMoreAdParams.LIZLLL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeRewardStateView$1() {
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd = this.mRewardStateView;
        if (viewOnClickListenerC21433818nd != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mRootView, viewOnClickListenerC21433818nd);
            this.mRewardStateView = null;
        }
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public boolean canChangeVideo() {
        if (this.mRewardOnceMoreAdParams.LJ == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public void removeRewardStateView() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new ARunnableS380S0100000_44(this, 25));
        }
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentBack
    public boolean onBackPressed() {
        IFragmentBack iFragmentBack;
        if (!isAdded() || (iFragmentBack = this.mFragmentBack) == null || !iFragmentBack.onBackPressed()) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null) {
            videoAd.getMonitorParams().updateStayDuration(System.currentTimeMillis());
        }
        InterfaceC21459918rq interfaceC21459918rq = this.mFpsTracer;
        if (interfaceC21459918rq != null) {
            interfaceC21459918rq.stop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null) {
            videoAd.getMonitorParams().setLatestShowCurtime(System.currentTimeMillis());
        }
        InterfaceC21459918rq interfaceC21459918rq = this.mFpsTracer;
        if (interfaceC21459918rq != null) {
            interfaceC21459918rq.start();
        }
    }

    public ExcitingVideoFragment() {
        if (BDASdkServiceManager.LIZ(InterfaceC21387418g9.class) != null) {
            this.mFpsTracer = ((InterfaceC21387418g9) BDASdkServiceManager.LIZ(InterfaceC21387418g9.class)).LIZ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addRewardStateView$0() {
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd = this.mRewardStateView;
        if (viewOnClickListenerC21433818nd != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mRootView, viewOnClickListenerC21433818nd);
            this.mRewardStateView = null;
        }
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd2 = new ViewOnClickListenerC21433818nd(this.mActivity, new InterfaceC21433918ne() { // from class: X.18rg
            @Override // X.InterfaceC21433918ne
            public final int LIZ() {
                return 1;
            }

            @Override // X.InterfaceC21433918ne
            public void onStateChangeEvent(int i) {
            }

            @Override // X.InterfaceC21433918ne
            public final void retry() {
            }

            @Override // X.InterfaceC21433918ne
            public final void close() {
                this.LIZ.removeRewardStateView();
                C21458518rc.LIZ.onReceiveEvent(new AbstractC21459318rk() { // from class: X.14VN
                    @Override // X.AbstractC21459318rk
                    public final JSONObject LIZ() {
                        return new JSONObject();
                    }
                });
            }
        });
        this.mRewardStateView = viewOnClickListenerC21433818nd2;
        viewOnClickListenerC21433818nd2.getBtnClose().setVisibility(0);
        this.mRootView.addView(this.mRewardStateView, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDrawAdFragmentFallback() throws JSONException {
        VideoCacheModel videoCacheModel = this.mVideoCacheModel;
        if (videoCacheModel != null && videoCacheModel.isLoadMoreDraw()) {
            if (this.mVideoCacheModel.getDrawRewardAdShowListener() != null) {
                this.mVideoCacheModel.getDrawRewardAdShowListener().onError(-1, "load more draw fallback", null);
                IFragmentCloseListener iFragmentCloseListener = this.mFragmentClose;
                if (iFragmentCloseListener != null) {
                    iFragmentCloseListener.closeFragment();
                    return;
                }
                return;
            }
            return;
        }
        createDynamicAdFragment();
    }

    private boolean checkLiveEnvAvailable() throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        VideoAd videoAd;
        if (DynamicAdManager.getInstance().isDynamicAdEnable() && (videoAd = this.mVideoAd) != null && videoAd.getAdMeta() != null) {
            z = true;
        } else {
            z = false;
        }
        ILiveService iLiveService = (ILiveService) BDAServiceManager.getService(ILiveService.class);
        if (iLiveService != null && iLiveService.isLiveAvailable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            ExcitingSdkMonitorUtils.monitorLogInfo(this.mVideoAd, 5, "", null, 1);
        } else if (!z) {
            VideoAd videoAd2 = this.mVideoAd;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dynamicNotAvailable hasMeta: ");
            if (this.mVideoAd.getAdMeta() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb.append(z3);
            ExcitingSdkMonitorUtils.monitorLogInfo(videoAd2, 6, StringBuilderCache.release(sb), null, 1);
        } else {
            ExcitingSdkMonitorUtils.monitorLogInfo(this.mVideoAd, 6, "liveNotAvailable", null, 1);
        }
        if (FlavorUtils.isToutiao()) {
            return z;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.18rn] */
    public void createDrawAdFragment() throws JSONException {
        if (!ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.main().execute(new ARunnableS380S0100000_44(this, 27));
            return;
        }
        if (!isAdded()) {
            return;
        }
        RewardLogUtils.aLogInfo("ExcitingVideoFragment createDrawAdFragment()");
        RewardAdDrawFragment rewardAdDrawFragmentLIZIZ = ((IRewardAdDrawFragmentFactory) BDAServiceManager.getService(IRewardAdDrawFragmentFactory.class)).LIZIZ(this.mVideoCacheModel, this, new IFallbackCallBack() { // from class: X.18rn
            @Override // com.bytedance.android.ad.rewarded.api.IFallbackCallBack
            public final void onFallback() throws JSONException {
                this.a.onDrawAdFragmentFallback();
            }
        });
        if (rewardAdDrawFragmentLIZIZ != null) {
            this.mFragmentBack = rewardAdDrawFragmentLIZIZ;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.h0h, rewardAdDrawFragmentLIZIZ);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        createDynamicAdFragment();
    }

    private void sendRewardWhenLiveNotAvailable() throws JSONException {
        boolean z;
        VideoAd videoAd;
        boolean z2 = true;
        if (DynamicAdManager.getInstance().isDynamicAdEnable() && (videoAd = this.mVideoAd) != null && videoAd.getAdMeta() != null) {
            z = true;
        } else {
            z = false;
        }
        ILiveService iLiveService = (ILiveService) BDAServiceManager.getService(ILiveService.class);
        if (iLiveService == null || !iLiveService.isLiveAvailable()) {
            z2 = false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_dynamic_available", z);
            jSONObject.put("is_live_available", z2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.exc19", "senrewwhlivnot1ava", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        executeReward(new C21457218rP("live_not_available", jSONObject));
    }

    private void updateMoreVideoStayTime() {
        VideoCacheModel videoCacheModel;
        ExcitingAdParamsModel excitingAdParamsModel = this.mAdParamsModel;
        if (excitingAdParamsModel != null && excitingAdParamsModel.getJsonExtra() != null && (videoCacheModel = this.mVideoCacheModel) != null && videoCacheModel.getVideoAd() != null && this.mVideoCacheModel.getVideoAd().getMonitorParams() != null) {
            JSONObject jsonExtra = this.mAdParamsModel.getJsonExtra();
            long jOptLong = jsonExtra.optLong("stay_duration");
            long jOptLong2 = jsonExtra.optLong("timestamp");
            this.mVideoCacheModel.getVideoAd().getMonitorParams().setStayDuration(jOptLong);
            this.mVideoCacheModel.getVideoAd().getMonitorParams().setLatestShowCurtime(jOptLong2);
        }
    }

    public void createNativeFragment() {
        if (!ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.main().execute(new ARunnableS380S0100000_44(this, 26));
            return;
        }
        if (!isAdded()) {
            return;
        }
        RewardLogUtils.aLogInfo("ExcitingVideoFragment createNativeFragment()");
        VideoAd videoAd = InnerVideoAd.inst().getVideoAd(this.mAdFrom, this.mCreatorId);
        if (videoAd != null) {
            videoAd.getMonitorParams().setNativeStartCurTime(System.currentTimeMillis());
        }
        ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV2 = new ExcitingVideoNativeFragmentV2();
        ExcitingAdParamsModel excitingAdParamsModel = this.mAdParamsModel;
        VideoCacheModel videoCacheModel = this.mVideoCacheModel;
        excitingVideoNativeFragmentV2.q = excitingAdParamsModel;
        excitingVideoNativeFragmentV2.s = videoCacheModel;
        if (excitingAdParamsModel != null) {
            Intrinsics.checkNotNull(excitingAdParamsModel);
            excitingVideoNativeFragmentV2.o = excitingAdParamsModel.getAdFrom();
            ExcitingAdParamsModel excitingAdParamsModel2 = excitingVideoNativeFragmentV2.q;
            Intrinsics.checkNotNull(excitingAdParamsModel2);
            excitingVideoNativeFragmentV2.p = excitingAdParamsModel2.getCreatorId();
        }
        excitingVideoNativeFragmentV2.v = this;
        this.mFragmentBack = excitingVideoNativeFragmentV2;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.h0h, excitingVideoNativeFragmentV2);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public boolean removeRewardOneMoreFragment() throws JSONException {
        boolean zIsAdded = isAdded();
        if (zIsAdded) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            if (this.mVideoDynamicAdFragment != null) {
                removeRewardStateView();
                fragmentTransactionBeginTransaction.remove(this.mVideoDynamicAdFragment);
            }
            return zIsAdded;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitingVideoFragment has not been attached yet. mVideoAd=");
        sb.append(this.mVideoAd);
        String strRelease = StringBuilderCache.release(sb);
        RewardLogUtils.LogInfo logInfo = new RewardLogUtils.LogInfo(strRelease, null);
        logInfo.appendParam("ad_from", this.mAdFrom);
        logInfo.appendParam("creator_id", this.mCreatorId);
        C21433118nW c21433118nW = this.mRewardOnceMoreAdParams;
        if (c21433118nW != null) {
            logInfo.appendParam("rewardCount", Integer.valueOf(c21433118nW.LIZLLL));
        }
        RewardLogUtils.aLogInfo(logInfo.toString());
        ExcitingSdkMonitorUtils.monitorLogInfo(this.mVideoAd, 19, strRelease, null, 1);
        closeFragment(false);
        return zIsAdded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void createDynamicAdFragment() throws JSONException {
        if (!ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.main().execute(new ARunnableS380S0100000_44(this, 28));
            return;
        }
        if (!isAdded()) {
            return;
        }
        RewardLogUtils.aLogInfo("ExcitingVideoFragment createDynamicAdFragment()");
        if (this.mDynamicAdListener == null) {
            this.mDynamicAdListener = (IDynamicAdListener) BDAServiceManager.getService(IDynamicAdListener.class);
        }
        if (this.mDynamicAdListener != null) {
            C21459218rj c21459218rj = new C21459218rj();
            ExcitingAdParamsModel excitingAdParamsModel = this.mAdParamsModel;
            C21458218rZ c21458218rZ = c21459218rj.LIZ;
            c21458218rZ.LIZ = excitingAdParamsModel;
            c21458218rZ.LIZIZ = this.mVideoCacheModel;
            c21458218rZ.LIZJ = this;
            c21458218rZ.LIZLLL = this;
            LynxTemplateLoadData lynxTemplateLoadData = new LynxTemplateLoadData(AdLynxContainerType.AD_ITEM_CONTAINER, String.valueOf(this.mVideoAd.getAdIndex()), AdLynxRenderMode.SINGLE, this.mVideoAd.getInspireTime());
            C21458218rZ c21458218rZ2 = c21459218rj.LIZ;
            c21458218rZ2.LJ = lynxTemplateLoadData;
            Fragment fragmentCreateDynamicAdFragment = this.mDynamicAdListener.createDynamicAdFragment(c21458218rZ2, new IFallbackCallBack() { // from class: X.18rm
                @Override // com.bytedance.android.ad.rewarded.api.IFallbackCallBack
                public final void onFallback() {
                    this.a.createNativeFragment();
                }
            });
            this.mVideoDynamicAdFragment = fragmentCreateDynamicAdFragment;
            if (fragmentCreateDynamicAdFragment instanceof IFragmentBack) {
                this.mFragmentBack = (IFragmentBack) fragmentCreateDynamicAdFragment;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.h0h, this.mVideoDynamicAdFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        createNativeFragment();
        ExcitingSdkMonitorUtils.monitorDynamicFallback(this.mVideoAd, false, 7, "mDynamicAdListener == null", 1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        Long l;
        SharedPreferences sharedPreferencesLIZ;
        super.onDestroy();
        InterfaceC21460018rr interfaceC21460018rr = C21458518rc.LIZIZ;
        if (interfaceC21460018rr != null) {
            interfaceC21460018rr.unregister();
        }
        C21458518rc.LIZJ.clear();
        C21458518rc.LIZLLL.clear();
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        if (bDARSettingsManager.getSettings() != null && bDARSettingsManager.getSettings().LJIIJ() && (l = C21454818r1.LIZ) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            if (jCurrentTimeMillis > 0) {
                C21454818r1.LIZIZ = Long.valueOf(jCurrentTimeMillis);
                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                if (lValueOf != null) {
                    String strValueOf = String.valueOf(lValueOf.longValue());
                    if (!TextUtils.isEmpty("exciting_video_sp_default_table") && !TextUtils.isEmpty("watch_reward_ad_duration") && (sharedPreferencesLIZ = C12XF.LIZ()) != null) {
                        sharedPreferencesLIZ.edit().putString("watch_reward_ad_duration", strValueOf).apply();
                    }
                }
            }
        }
        ExcitingSdkMonitorUtils.monitorUserIndicator(this.mVideoAd, "bdar_close", null);
        UIUtils.destroyFakeStatusBar(getActivity());
        InnerVideoAd.inst().removeAdCache(this.mAdFrom, this.mCreatorId);
        C21433118nW rewardOnceMoreAdParams = getRewardOnceMoreAdParams();
        if (rewardOnceMoreAdParams != null) {
            InnerVideoAd.inst().removeAdCache(rewardOnceMoreAdParams.LIZ(), rewardOnceMoreAdParams.LIZIZ());
        }
        IRewardCompleteListener iRewardCompleteListener = this.mRewardCompleteListener;
        if (iRewardCompleteListener != null) {
            iRewardCompleteListener.onDestroy();
        }
    }

    public void setFragmentCloseListener(IFragmentCloseListener iFragmentCloseListener) {
        this.mFragmentClose = iFragmentCloseListener;
    }

    public void setParamsModel(ExcitingAdParamsModel excitingAdParamsModel) {
        setParamsModel(excitingAdParamsModel, null);
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public void addRewardStateView(int i) {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new ARunnableS380S0100000_44(this, 29));
        }
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner
    public void closeFragment(boolean z) throws JSONException {
        if (z) {
            executeReward(new C21457218rP(0));
        }
        IFragmentCloseListener iFragmentCloseListener = this.mFragmentClose;
        if (iFragmentCloseListener != null) {
            iFragmentCloseListener.closeFragment();
        }
    }

    private void createAdFragment(boolean z) throws JSONException {
        ExcitingAdParamsModel excitingAdParamsModel = this.mAdParamsModel;
        if (excitingAdParamsModel != null) {
            C21433118nW c21433118nW = this.mRewardOnceMoreAdParams;
            String coinExtraStr = excitingAdParamsModel.getCoinExtraStr();
            c21433118nW.getClass();
            if (!TextUtils.isEmpty(coinExtraStr)) {
                ((ConcurrentHashMap) c21433118nW.LIZ).put("coin_stage_extra", coinExtraStr);
            }
            this.mRewardOnceMoreAdParams.LIZLLL(this.mAdParamsModel.getRewardInfo());
        }
        VideoCacheModel videoCacheModel = this.mVideoCacheModel;
        if (videoCacheModel != null) {
            this.mVideoAd = videoCacheModel.getVideoAd();
        } else {
            this.mVideoAd = InnerVideoAd.inst().getVideoAd(this.mAdFrom, this.mCreatorId);
        }
        C21433118nW c21433118nW2 = this.mRewardOnceMoreAdParams;
        VideoAd videoAd = this.mVideoAd;
        c21433118nW2.getClass();
        if (videoAd != null && videoAd.getRit() > 0) {
            String strValueOf = String.valueOf(videoAd.getRit());
            if (!TextUtils.isEmpty(strValueOf)) {
                ((ConcurrentHashMap) c21433118nW2.LIZ).put("rit", strValueOf);
            }
        }
        if ((this.mVideoAd instanceof LiveAd) && !checkLiveEnvAvailable()) {
            if (z) {
                C21433118nW c21433118nW3 = this.mRewardOnceMoreAdParams;
                synchronized (c21433118nW3) {
                    c21433118nW3.LIZLLL++;
                }
            }
            if (this.mVideoCacheModel.getDrawRewardAdShowListener() != null) {
                this.mVideoCacheModel.getDrawRewardAdShowListener().onError(-1, "live env not ready", null);
            }
            RewardLogUtils.aLogInfo("ExcitingVideoFragment 引流直播广告&&直播环境没有准备好时 => 直接退出广告并给用户发放奖励");
            sendRewardWhenLiveNotAvailable();
            closeFragment(false);
            return;
        }
        Lazy lazy = RewardAdDayLevelFeatureUtils.LIZ;
        RewardAdDayLevelFeatureUtils.LJ = System.currentTimeMillis();
        ExcitingAdParamsModel excitingAdParamsModel2 = this.mAdParamsModel;
        if (excitingAdParamsModel2 != null && ProfileManager.VERSION.equals(excitingAdParamsModel2.getCreatorScene())) {
            RewardAdDayLevelFeatureUtils.LIZ("WATCH_ONE_MORE_AD_TIMES", RewardAdDayLevelFeatureUtils.LIZIZ);
        }
        if (DynamicAdManager.getInstance().isEnableDynamic(this.mVideoAd, 1)) {
            if (((IRewardAdDrawFragmentFactory) BDAServiceManager.getService(IRewardAdDrawFragmentFactory.class)).LIZ(this.mVideoCacheModel)) {
                createDrawAdFragment();
                return;
            } else {
                createDynamicAdFragment();
                return;
            }
        }
        createNativeFragment();
    }

    private void executeReward(C21457218rP c21457218rP) throws JSONException {
        int inspireTime;
        if (this.mVideoCacheModel.getVideoAd() != null) {
            inspireTime = this.mVideoCacheModel.getVideoAd().getInspireTime();
        } else {
            inspireTime = 1;
        }
        C21433118nW c21433118nW = this.mRewardOnceMoreAdParams;
        if (c21433118nW != null && c21433118nW.LJ == 0) {
            if (this.mRewardCompleteListener != null) {
                IRewardCompleteListener.RewardCompleteParams rewardCompleteParamsBuildNextRewardParams = IRewardCompleteListener.buildNextRewardParams(inspireTime, inspireTime, this.mRewardOnceMoreAdParams, this.mVideoCacheModel);
                rewardCompleteParamsBuildNextRewardParams.getClass();
                Intrinsics.checkNotNullParameter(c21457218rP, "<set-?>");
                rewardCompleteParamsBuildNextRewardParams.LJ = c21457218rP;
                this.mRewardCompleteListener.onRewardComplete(4, rewardCompleteParamsBuildNextRewardParams);
            }
        } else {
            VideoCacheModel videoCacheModel = this.mVideoCacheModel;
            if (videoCacheModel != null) {
                ExcitingVideoListener videoListener = videoCacheModel.getVideoListener();
                if (videoListener != null) {
                    videoListener.onComplete(inspireTime, inspireTime, inspireTime);
                }
                if (this.mRewardCompleteListener != null) {
                    IRewardCompleteListener.RewardCompleteParams rewardCompleteParams = new IRewardCompleteListener.RewardCompleteParams(inspireTime, inspireTime);
                    Intrinsics.checkNotNullParameter(c21457218rP, "<set-?>");
                    rewardCompleteParams.LJ = c21457218rP;
                    this.mVideoCacheModel.getShowTimes();
                    rewardCompleteParams.LJFF = this.mVideoCacheModel.getShowTimesWithoutChangeAd();
                    this.mRewardCompleteListener.onRewardComplete(2, rewardCompleteParams);
                }
            }
        }
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null && videoAd.dispatchReward()) {
            AdLog.Log log = AdLog.get(this.mVideoAd);
            log.tag("detail_ad");
            log.label("receive_award");
            log.sendV1(this.mActivity);
            ExcitingSdkMonitorUtils.monitorReceiveAward(this.mVideoAd, inspireTime, inspireTime, this.mVideoCacheModel.getShowTimesWithoutChangeAd(), null);
        }
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public void setLoadingDesc(int i, boolean z) {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new ARunnableS2S0111000_44(this, z, i, 0));
        }
    }

    private void setParamsModel(ExcitingAdParamsModel excitingAdParamsModel, VideoCacheModel videoCacheModel) {
        if (excitingAdParamsModel == null) {
            return;
        }
        this.mAdParamsModel = excitingAdParamsModel;
        this.mAdFrom = excitingAdParamsModel.getAdFrom();
        this.mCreatorId = this.mAdParamsModel.getCreatorId();
        this.mVideoCacheModel = videoCacheModel;
        updateMoreVideoStayTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setLoadingDesc$2(int i, boolean z) {
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd;
        ProgressBar progressBar;
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null) {
            String string = fragmentActivity.getString(i);
            if (this.mRewardStateView != null && !TextUtils.isEmpty(string) && (progressBar = (viewOnClickListenerC21433818nd = this.mRewardStateView).a) != null && viewOnClickListenerC21433818nd.b != null) {
                if (!z) {
                    progressBar.setVisibility(8);
                }
                if (!TextUtils.isEmpty(string)) {
                    viewOnClickListenerC21433818nd.b.setText(string);
                }
            }
        }
    }

    @Override // com.ss.android.excitingvideo.IRewardOneMoreFragmentListener
    public void createRewardOneMoreFragment(ExcitingAdParamsModel excitingAdParamsModel, VideoCacheModel videoCacheModel) throws JSONException {
        int i;
        C21433118nW c21433118nW = this.mRewardOnceMoreAdParams;
        if (c21433118nW != null) {
            i = c21433118nW.LIZLLL - 1;
        } else {
            i = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitingVideoFragment createRewardOneMoreFragment(), mRewardedTimes=");
        sb.append(i);
        RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
        setParamsModel(excitingAdParamsModel, videoCacheModel);
        createAdFragment(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        FragmentActivity activity = getActivity();
        this.mActivity = activity;
        this.mRootView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d1f65, null, false);
        if (this.mVideoCacheModel == null) {
            this.mVideoCacheModel = InnerVideoAd.inst().getVideoCacheModel(this.mAdFrom, this.mCreatorId);
        }
        VideoCacheModel videoCacheModel = this.mVideoCacheModel;
        if (videoCacheModel != null) {
            this.mRewardCompleteListener = videoCacheModel.getRewardCompleteListener();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExcitingVideoFragment mVideoCacheModel is null mAdFrom = ");
            sb.append(this.mAdFrom);
            sb.append(" ;mCreatorId = ");
            sb.append(this.mCreatorId);
            RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
        }
        ExcitingAdParamsModel excitingAdParamsModel = this.mAdParamsModel;
        if (excitingAdParamsModel != null) {
            this.mRewardOnceMoreAdParams.LIZIZ = excitingAdParamsModel.getEnableRewardOneMore();
        }
        C21433118nW c21433118nW = this.mRewardOnceMoreAdParams;
        boolean enableRewardOneMore = getEnableRewardOneMore();
        synchronized (c21433118nW) {
            c21433118nW.LJ = enableRewardOneMore ? 1 : 0;
        }
        ExcitingAdParamsModel excitingAdParamsModel2 = this.mAdParamsModel;
        if (excitingAdParamsModel2 != null && !excitingAdParamsModel2.getRewardVideo()) {
            C21433118nW c21433118nW2 = this.mRewardOnceMoreAdParams;
            ExcitingAdParamsModel excitingAdParamsModel3 = this.mAdParamsModel;
            c21433118nW2.getClass();
            if (excitingAdParamsModel3 != null) {
                JSONObject jsonExtra = excitingAdParamsModel3.getJsonExtra();
                if (jsonExtra != null) {
                    String strOptString = jsonExtra.optString("ad_rit");
                    if (!TextUtils.isEmpty(strOptString)) {
                        ((ConcurrentHashMap) c21433118nW2.LIZ).put("ad_rit", strOptString);
                    }
                    String strOptString2 = jsonExtra.optString("task_key");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        ((ConcurrentHashMap) c21433118nW2.LIZ).put("task_key", strOptString2);
                    }
                }
                if (!TextUtils.isEmpty(excitingAdParamsModel3.getAdFrom())) {
                    ((ConcurrentHashMap) c21433118nW2.LIZ).put("ad_from", excitingAdParamsModel3.getAdFrom());
                }
                if (!TextUtils.isEmpty(excitingAdParamsModel3.getCreatorId())) {
                    ((ConcurrentHashMap) c21433118nW2.LIZ).put("creator_id", excitingAdParamsModel3.getCreatorId());
                }
                int bannerType = excitingAdParamsModel3.getBannerType();
                if (bannerType != -1) {
                    ((ConcurrentHashMap) c21433118nW2.LIZ).put("banner_type", String.valueOf(bannerType));
                }
                if (excitingAdParamsModel3.getMpParamsDataMap() != null) {
                    c21433118nW2.LJIIIIZZ = excitingAdParamsModel3.getMpParamsDataMap();
                }
                if (!TextUtils.isEmpty(excitingAdParamsModel3.getGroupId())) {
                    String groupId = excitingAdParamsModel3.getGroupId();
                    if (!TextUtils.isEmpty(groupId)) {
                        ((ConcurrentHashMap) c21433118nW2.LIZ).put("group_id", groupId);
                    }
                }
                c21433118nW2.LIZLLL(excitingAdParamsModel3.getRewardInfo());
                c21433118nW2.LIZJ = excitingAdParamsModel3.getEnableInnerPrecontrol();
                if (!TextUtils.isEmpty(excitingAdParamsModel3.getTaskParams())) {
                    String taskParams = excitingAdParamsModel3.getTaskParams();
                    if (!TextUtils.isEmpty(taskParams)) {
                        ((ConcurrentHashMap) c21433118nW2.LIZ).put("task_params", taskParams);
                    }
                }
                c21433118nW2.LJIIJJI = excitingAdParamsModel3.getCustomerEventExtra();
                c21433118nW2.LJIIL = excitingAdParamsModel3.getRitIdentity();
                c21433118nW2.LJIILIIL = excitingAdParamsModel3.getBusinessExtraData();
                c21433118nW2.LJIILJJIL = new C21432618nR(c21433118nW2);
            }
        }
        InterfaceC21460018rr interfaceC21460018rr = C21458518rc.LIZIZ;
        if (interfaceC21460018rr != null) {
            interfaceC21460018rr.register();
        }
        createAdFragment(false);
        ExcitingSdkMonitorUtils.monitorUserIndicator(this.mVideoAd, "bdar_show", null);
        Lazy lazy = RewardAdDayLevelFeatureUtils.LIZ;
        RewardAdDayLevelFeatureUtils.LIZLLL = System.currentTimeMillis();
        RewardAdDayLevelFeatureUtils.LIZ("WATCH_FIRST_AD_TIMES", RewardAdDayLevelFeatureUtils.LIZIZ);
        return this.mRootView;
    }
}
