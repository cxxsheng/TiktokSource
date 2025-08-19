package com.ss.android.ugc.aweme.qrcode.ecom;

import X.C1224160hqt;
import X.C1HLN;
import X.InterfaceC2360561HLv;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.exps.SocialCampaignSettings;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.ISocialCampaignParamInjector;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.ecom.ScanQrCodeNewFragment;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ScanFragment(desc = "扫码页", owner = "xuxinneng@bytedance.com", priority = 1)
/* loaded from: classes48.dex */
public final class ScanQrCodeNewFragment extends AbstractScanFragment {
    public boolean mHasInitted;
    public boolean mIsKillSelfAfterScan;
    public int mPageFrom;
    public InterfaceC2360561HLv mScanPresenter;
    public final Lazy enterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 601));
    public IQRCodeScanner.OnEnigmaScanListener mOnEnigmaScanListener = new IQRCodeScanner.OnEnigmaScanListener() { // from class: X.1HKh
        @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
        public final void onFail(int i) {
            InterfaceC2360561HLv mScanPresenter;
            if (NetworkStateManager.getInstance().LIZ() && (mScanPresenter = this.LIZ.getMScanPresenter()) != null) {
                mScanPresenter.LJ(i, C2360181HKj.LIZ());
            }
        }

        @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner.OnEnigmaScanListener
        public final void onSuccess(AVEnigmaResult aVEnigmaResult) {
            AVEnigma[] result;
            String str;
            if (NetworkStateManager.getInstance().LIZ() && aVEnigmaResult != null && (result = aVEnigmaResult.getResult()) != null) {
                boolean z = true;
                if (result.length != 0 && !C2360181HKj.LIZ.getBoolean(C2360181HKj.LIZIZ, false)) {
                    ScanQrCodeNewFragment scanQrCodeNewFragment = this.LIZ;
                    String strLIZ = C1HKV.LIZ();
                    int iLIZJ = C1HKV.LIZJ();
                    if (C2360181HKj.LIZ()) {
                        str = "gallery";
                    } else {
                        str = "camera";
                    }
                    C14L8.LIZJ(iLIZJ, strLIZ, str);
                    C1HKV.LIZLLL(true);
                    if (scanQrCodeNewFragment.mIsKillSelfAfterScan) {
                        Intent intent = new Intent();
                        intent.putExtra("scan_code_result", result[0].getText());
                        intent.putExtra("scan_code_type", result[0].getType());
                        FragmentActivity activity = scanQrCodeNewFragment.getActivity();
                        if (activity != null) {
                            activity.setResult(-1, intent);
                        }
                        FragmentActivity activity2 = scanQrCodeNewFragment.getActivity();
                        if (activity2 != null) {
                            activity2.finish();
                            return;
                        }
                        return;
                    }
                    C2360181HKj.LIZJ(true);
                    Bundle arguments = scanQrCodeNewFragment.getArguments();
                    if (arguments == null || !arguments.getBoolean("isFromCommodityFragment", false)) {
                        z = false;
                    }
                    String str2 = "";
                    if (z) {
                        C2360181HKj.LIZIZ("ecom_photo_search_page");
                    } else {
                        C2360181HKj.LIZIZ("");
                    }
                    String enterFrom = scanQrCodeNewFragment.getEnterFrom();
                    if (StringsKt__StringsKt.isBlank(enterFrom)) {
                        enterFrom = "scan";
                    }
                    InterfaceC2360561HLv mScanPresenter = scanQrCodeNewFragment.getMScanPresenter();
                    if (mScanPresenter != null) {
                        boolean zLIZ = C2360181HKj.LIZ();
                        int type = result[0].getType();
                        String text = result[0].getText();
                        if (text != null) {
                            str2 = text;
                        }
                        mScanPresenter.LIZJ(type, scanQrCodeNewFragment.mPageFrom, str2, enterFrom, zLIZ);
                    }
                }
            }
        }
    };

    @Override // X.C1HLM
    public String getFragmentTag() {
        return "scan_qr_code";
    }

    @Override // X.C1HLM
    public IMessageCenter.Listener getPatternListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment, X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/ecom/ScanQrCodeNewFragment";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment, X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ScanQrCodeNewFragment";
    }

    @Override // X.C1HLM
    public int getTabName() {
        return R.string.__res_0x7f1172d9;
    }

    @Override // X.C1HLM
    public boolean needIcon() {
        return false;
    }

    public final IQRCodeScanner.OnEnigmaScanListener getMOnEnigmaScanListener() {
        return this.mOnEnigmaScanListener;
    }

    public final InterfaceC2360561HLv getMScanPresenter() {
        return this.mScanPresenter;
    }

    @Override // X.C1HLM
    public IQRCodeScanner.OnEnigmaScanListener getQRCodeListener() {
        return this.mOnEnigmaScanListener;
    }

    @Override // X.C1HLM
    public C1HLN getPageConfig() {
        return new C1HLN(true, true, true, true);
    }

    public final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC2360561HLv interfaceC2360561HLv = this.mScanPresenter;
        if (interfaceC2360561HLv != null) {
            interfaceC2360561HLv.onDestroy();
        }
        this.mScanPresenter = null;
    }

    public final void initArgument() {
        this.mIsKillSelfAfterScan = getBoolean("is_kill_self_after_scan", false);
        this.mPageFrom = getInt("scan_page_from", 0);
    }

    private final void handleSocialCampaign() {
        String string;
        String string2;
        Context context;
        ISocialCampaignParamInjector iSocialCampaignParamInjector;
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null) {
            string = arguments.getString("activity_id");
        } else {
            string = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString(MiPushMessage.KEY_TOPIC);
        } else {
            string2 = null;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("task_token");
        }
        SocialCampaignExpressParam socialCampaignExpressParam = new SocialCampaignExpressParam(string, string2, string3);
        InterfaceC2360561HLv interfaceC2360561HLv = this.mScanPresenter;
        if ((interfaceC2360561HLv instanceof ISocialCampaignParamInjector) && (iSocialCampaignParamInjector = (ISocialCampaignParamInjector) interfaceC2360561HLv) != null) {
            iSocialCampaignParamInjector.setSocialCampaignExpressParam(socialCampaignExpressParam);
        }
        if (socialCampaignExpressParam.LIZ() && Intrinsics.areEqual(socialCampaignExpressParam.b, "scan_follow") && (context = getContext()) != null) {
            DmtToast.makeNeutralToast(context, SocialCampaignSettings.LIZJ()).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public int isNeedShow() {
        Set set;
        String string;
        List listSplit$default;
        String string2;
        List listSplit$default2;
        Bundle arguments = getArguments();
        Set set2 = null;
        if (arguments != null && (string2 = arguments.getString("scan_fragment_tags")) != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            set = CollectionsKt___CollectionsKt.toSet(listSplit$default2);
        } else {
            set = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("scan_fragment_black_tags")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            set2 = CollectionsKt___CollectionsKt.toSet(listSplit$default);
        }
        boolean zLIZ = C1224160hqt.LIZ(getArguments());
        if (set == null || !set.contains("2") || ((set2 != null && set2.contains("2")) || !zLIZ)) {
            return super.isNeedShow();
        }
        return 2;
    }

    public final void setMScanPresenter(InterfaceC2360561HLv interfaceC2360561HLv) {
        this.mScanPresenter = interfaceC2360561HLv;
    }

    public final void setMOnEnigmaScanListener(IQRCodeScanner.OnEnigmaScanListener onEnigmaScanListener) {
        Intrinsics.checkNotNullParameter(onEnigmaScanListener, "<set-?>");
        this.mOnEnigmaScanListener = onEnigmaScanListener;
    }

    @Override // X.C1HLM
    public IScanPresenter getScanPresenter(FragmentActivity fragmentActivity) {
        AmeSSActivity ameSSActivity;
        if (this.mScanPresenter == null) {
            if (fragmentActivity instanceof AmeSSActivity) {
                ameSSActivity = (AmeSSActivity) fragmentActivity;
            } else {
                ameSSActivity = null;
            }
            initData(ameSSActivity);
        }
        return this.mScanPresenter;
    }

    public final void initData(AmeSSActivity ameSSActivity) {
        FragmentActivity activity = ameSSActivity;
        if (ameSSActivity == null) {
            activity = getActivity();
        }
        if (this.mScanPresenter == null) {
            IScanFragmentView parentScanView = getParentScanView();
            QRCodeScanPresenterV2 qRCodeScanPresenterV2 = null;
            if (parentScanView != null) {
                qRCodeScanPresenterV2 = new QRCodeScanPresenterV2((AmeSSActivity) activity, parentScanView, null);
            }
            this.mScanPresenter = qRCodeScanPresenterV2;
            if (qRCodeScanPresenterV2 != null) {
                qRCodeScanPresenterV2.onCreate();
            }
        }
        if (this.mHasInitted) {
            handleSocialCampaign();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initArgument();
        this.mHasInitted = true;
        initData(null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12b4, viewGroup, false);
    }
}
