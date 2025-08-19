package com.bytedance.android.xr.impl.sdk;

import X.C1825860xVN;
import X.C1825870xVO;
import X.InterfaceC1825850xVM;
import Y.AObserverS274S0100000_48;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneManager;
import com.bytedance.android.xr.ringtone.ui.XrRingToneDetailToneDlgFragment;
import com.bytedance.android.xr.ringtone.ui.select.XrRingToneSelectRootPageFragment;
import com.bytedance.android.xrsdk.api.sdk.IXrRingToneService;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneServiceImpl implements IXrRingToneService {
    public static volatile XrRingToneServiceImpl LIZ;

    public static XrRingToneServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (XrRingToneServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrRingToneServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        XrRingToneManager.LIZ.getClass();
        XrRingToneManager.LIZLLL.removeObservers(owner);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZIZ(long j) {
        XrRingToneManager.LIZ.getClass();
        XrRingToneManager.LIZJ().LIZ(Long.valueOf(j), "key_current_ring_tone_id");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LJ(LifecycleOwner owner, AObserverS274S0100000_48 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        XrRingToneManager.LIZ.getClass();
        XrRingToneManager.LIZLLL.observe(owner, observer);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZ(FragmentActivity fragmentActivity, InterfaceC1825850xVM params) {
        JumpRingToneParams jumpRingToneParams;
        Intrinsics.checkNotNullParameter(params, "params");
        XrRtcLogger.LIZ.LJI("XrCustomRingServiceImpl", "showCustomRingChooseDialog");
        if ((params instanceof JumpRingToneParams) && (jumpRingToneParams = (JumpRingToneParams) params) != null && fragmentActivity != null) {
            C1825870xVO c1825870xVO = XrRingToneSelectRootPageFragment.Companion;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c1825870xVO.getClass();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("XrRingToneSelectRootPageFragment");
            if (fragmentFindFragmentByTag != null) {
                IMLog.i("old fragment is not null");
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commit();
            }
            XrRingToneSelectRootPageFragment xrRingToneSelectRootPageFragment = new XrRingToneSelectRootPageFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("jump_ring_tone_params", jumpRingToneParams);
            xrRingToneSelectRootPageFragment.setArguments(bundle);
            xrRingToneSelectRootPageFragment.show(supportFragmentManager, "XrRingToneSelectRootPageFragment");
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZJ(FragmentActivity fragmentActivity, JumpRingToneParams params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        XrRtcLogger.LIZ.LJI("XrCustomRingServiceImpl", "showCustomRingDetailDialog");
        if (fragmentActivity == null) {
            return;
        }
        C1825860xVN c1825860xVN = XrRingToneDetailToneDlgFragment.Companion;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        c1825860xVN.getClass();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("XrRingToneDetailToneDlgFragment");
        if (fragmentFindFragmentByTag != null) {
            IMLog.i("old fragment is not null");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commit();
        }
        XrRingToneDetailToneDlgFragment xrRingToneDetailToneDlgFragment = new XrRingToneDetailToneDlgFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("jump_ring_tone_params", params);
        bundle.putBoolean("key_show_play_icon", z);
        xrRingToneDetailToneDlgFragment.setArguments(bundle);
        xrRingToneDetailToneDlgFragment.show(supportFragmentManager, "XrRingToneDetailToneDlgFragment");
    }
}
