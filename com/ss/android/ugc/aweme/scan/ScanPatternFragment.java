package com.ss.android.ugc.aweme.scan;

import X.C0G8J;
import X.C1008460cEz;
import X.C1354110lEU;
import X.C1HLN;
import X.C1HLU;
import X.C1HLY;
import X.C2360361HLb;
import X.InterfaceC410620Fwf;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.model.ScanGuideInfo;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.scan.ScanPatternFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyEffectSDKService;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

@ScanFragment(desc = "扫图案", owner = "gexiangjie@bytedance.com", priority = CameraPositionSearchWaitTime.DEFAULT)
/* loaded from: classes48.dex */
public final class ScanPatternFragment extends AbstractScanFragment {
    public static final C2360361HLb Companion = new Object() { // from class: X.1HLb
    };
    public final IMessageCenter.Listener mBrandScanListener = new IMessageCenter.Listener() { // from class: X.1HL9
        @Override // com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter.Listener
        public final void onMessageReceived(int i, int i2, int i3, String str) {
            ScanGuideInfo scanGuideInfo;
            List<String> listLJJLIIIJLLLLLLLZ;
            long j = i;
            if (j == 53 && str != null) {
                C1HLU c1hlu = this.LIZ.mScanPresenter;
                if (c1hlu != null) {
                    c1hlu.LIZLLL(i2, str);
                    return;
                }
                return;
            }
            if (j == 26) {
                ScanGuideInfo scanGuideInfo2 = this.LIZ.mGuideData;
                if (scanGuideInfo2 == null || CollectionUtils.isEmpty(scanGuideInfo2.LJJLIIIJLLLLLLLZ()) || (scanGuideInfo = this.LIZ.mGuideData) == null || (listLJJLIIIJLLLLLLLZ = scanGuideInfo.LJJLIIIJLLLLLLLZ()) == null || !listLJJLIIIJLLLLLLLZ.contains(str) || !NetworkStateManager.getInstance().LIZ() || str == null) {
                    return;
                }
                Keva keva = C2360181HKj.LIZ;
                String str2 = C2360181HKj.LIZJ;
                if (keva.getBoolean(str2, false)) {
                    return;
                }
                ScanPatternFragment scanPatternFragment = this.LIZ;
                C1HLU c1hlu2 = scanPatternFragment.mScanPresenter;
                if (c1hlu2 != null) {
                    c1hlu2.LIZJ(i, scanPatternFragment.mPageFrom, str, "scan", false);
                }
                keva.storeBoolean(str2, true);
                return;
            }
            if (j != 70 || i2 != 1) {
                return;
            }
            ScanPatternFragment scanPatternFragment2 = this.LIZ;
            scanPatternFragment2.showNoDetectMessage(scanPatternFragment2.getContext());
        }
    };
    public ScanGuideInfo mGuideData;
    public int mPageFrom;
    public DmtTextView mPatternHint;
    public C1HLU mScanPresenter;

    @Override // X.C1HLM
    public String getFragmentTag() {
        return "scan_pattern";
    }

    @Override // X.C1HLM
    public IQRCodeScanner.OnEnigmaScanListener getQRCodeListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment, X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/scan/ScanPatternFragment";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment, X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ScanPatternFragment";
    }

    @Override // X.C1HLM
    public int getTabName() {
        return R.string.__res_0x7f1172d8;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public int isNeedShow() {
        return 3;
    }

    @Override // X.C1HLM
    public boolean needIcon() {
        return true;
    }

    public final IMessageCenter.Listener getMBrandScanListener() {
        return this.mBrandScanListener;
    }

    @Override // X.C1HLM
    public IMessageCenter.Listener getPatternListener() {
        return this.mBrandScanListener;
    }

    @Override // X.C1HLM
    public C1HLN getPageConfig() {
        return new C1HLN(false, false, true, true);
    }

    public final void initArguments() {
        this.mPageFrom = getInt("scan_page_from", 0);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0G8J, X.15u5] */
    public final void fetchGuideData() {
        final ?? r1 = new C0G8J<ScanGuideInfo>() { // from class: X.15u5
        };
        r1.LIZ(new InterfaceC410620Fwf() { // from class: X.1HL8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                Unit unit;
                ScanGuideInfo scanGuideInfo = (ScanGuideInfo) r1.b;
                if (scanGuideInfo != null) {
                    ScanPatternFragment scanPatternFragment = this.a;
                    if (scanGuideInfo.status_code == 0) {
                        scanPatternFragment.mGuideData = scanGuideInfo;
                        C1HLY addFragmentCallback = scanPatternFragment.getAddFragmentCallback();
                        if (addFragmentCallback != null) {
                            addFragmentCallback.LIZ(scanPatternFragment, scanGuideInfo);
                        }
                        HashMap map = new HashMap();
                        map.put("enter_from", "qr_code_scan");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_variable_entrance", map, "com.ss.android.ugc.aweme.scan.ScanPatternFragment", "com.ss.android.ugc.aweme.scan.ScanPatternFragment$fetchGuideData$1", "onSuccess", "()V", "0");
                        unit = Unit.INSTANCE;
                    } else {
                        IScanFragmentView parentScanView = scanPatternFragment.getParentScanView();
                        if (parentScanView != null) {
                            parentScanView.refreshView();
                            unit = Unit.INSTANCE;
                        }
                    }
                    if (unit != null) {
                        return;
                    }
                }
                IScanFragmentView parentScanView2 = this.a.getParentScanView();
                if (parentScanView2 != null) {
                    parentScanView2.refreshView();
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IScanFragmentView parentScanView = this.a.getParentScanView();
                if (parentScanView != null) {
                    parentScanView.refreshView();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get guide info failed, the reason is ");
                sb.append(e.getMessage());
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.e("scan_", msg);
            }
        });
        C1008460cEz.LIZIZ().LIZ(r1.a, new Callable() { // from class: X.15u4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return QRCodeApi.LJ();
            }
        }, 0);
    }

    public final void initView() {
        DmtTextView dmtTextView;
        View view = getView();
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2n3_res_0x7f0aba43);
        } else {
            dmtTextView = null;
        }
        this.mPatternHint = dmtTextView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        IExternalService orNull;
        ILegacyService iLegacyServiceLegacyService;
        ILegacyEffectSDKService iLegacyEffectSDKServiceLegacyEffectSDKService;
        IMessageCenter iMessageCenterMessageCenter;
        super.onDestroyView();
        IMessageCenter.Listener listener = this.mBrandScanListener;
        if (listener != null && (orNull = IExternalService.Companion.getOrNull()) != null && (iLegacyServiceLegacyService = orNull.legacyService()) != null && (iLegacyEffectSDKServiceLegacyEffectSDKService = iLegacyServiceLegacyService.legacyEffectSDKService()) != null && (iMessageCenterMessageCenter = iLegacyEffectSDKServiceLegacyEffectSDKService.messageCenter()) != null) {
            iMessageCenterMessageCenter.removeListener(listener);
        }
        C1HLU c1hlu = this.mScanPresenter;
        if (c1hlu != null) {
            c1hlu.onDestroy();
        }
        this.mScanPresenter = null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public void asyncInit(C1HLY addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "addCallback");
        super.asyncInit(addCallback);
        fetchGuideData();
    }

    @Override // X.C1HLM
    public IScanPresenter getScanPresenter(FragmentActivity fragmentActivity) {
        if (this.mScanPresenter == null) {
            initData(fragmentActivity);
        }
        return this.mScanPresenter;
    }

    public final void showNoDetectMessage(Context context) {
        DmtToast.makeNeutralToast(context, R.string.__res_0x7f1100dd, 0).show();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            C1HLU c1hlu = this.mScanPresenter;
            if (c1hlu != null) {
                c1hlu.LJFF(new ALambdaS933S0100000_49(this, 226));
                return;
            }
            return;
        }
        C1HLU c1hlu2 = this.mScanPresenter;
        if (c1hlu2 == null) {
            return;
        }
        c1hlu2.LJII();
    }

    public final void initData(Activity activity) {
        String desc;
        Fragment fragmentFindFragmentByTag;
        IQRCodeScanner value;
        C1HLU c1hlu;
        CommercializeScanPresenter commercializeScanPresenter;
        if (activity == null) {
            activity = getActivity();
        }
        if (this.mScanPresenter == null) {
            if (activity != null) {
                IScanFragmentView parentScanView = getParentScanView();
                if (parentScanView != null) {
                    commercializeScanPresenter = new CommercializeScanPresenter(activity, parentScanView);
                } else {
                    commercializeScanPresenter = null;
                }
                this.mScanPresenter = commercializeScanPresenter;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (fragmentFindFragmentByTag = activity2.getSupportFragmentManager().findFragmentByTag("scan_fragment")) != null && (value = ((C1354110lEU) ViewModelProviders.of(fragmentFindFragmentByTag).get(C1354110lEU.class)).a.getValue()) != null && (c1hlu = this.mScanPresenter) != null) {
                c1hlu.LJI(value);
            }
        }
        ScanGuideInfo scanGuideInfo = this.mGuideData;
        if (scanGuideInfo != null && (desc = scanGuideInfo.getDesc()) != null) {
            DmtTextView dmtTextView = this.mPatternHint;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.mPatternHint;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(desc);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initArguments();
        initView();
        initData(null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12b2, viewGroup, false);
    }
}
