package com.ss.android.ugc.aweme.discover.commodity.vision;

import X.C03XP;
import X.C1146530fpg;
import X.C1164060gHx;
import X.C1171070gTG;
import X.C1197700hAD;
import X.C1197860hAT;
import X.C1197950hAc;
import X.C1198550hBa;
import X.C1214150hak;
import X.C1214260hav;
import X.C1217850hgi;
import X.C1218180hhF;
import X.C1223940hqX;
import X.C1224010hqe;
import X.C1224020hqf;
import X.C1224060hqj;
import X.C1224160hqt;
import X.C1224170hqu;
import X.C1224230hr0;
import X.C1224250hr2;
import X.C1653806Sv;
import X.C1HLN;
import X.C526720KeR;
import X.InterfaceC1220280hkd;
import X.InterfaceC1220340hkj;
import X.InterfaceC1224240hr1;
import X.InterfaceC539680KzL;
import Y.ACListenerS41S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import com.ss.android.ugc.aweme.discover.commodity.mob.ExtendAlbumMobEvent;
import com.ss.android.ugc.aweme.discover.commodity.mob.PhotoSearchPageMobEvent;
import com.ss.android.ugc.aweme.discover.commodity.mob.QRCodeScanEnterMobEvent;
import com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView;
import com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumViewV2;
import com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.search.vision.ScanPageParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@ScanFragment(desc = "扫商品", owner = "gaoyang.kaka@bytedance.com", priority = 100)
/* loaded from: classes20.dex */
public final class ScanCommodityFragment extends AbstractScanFragment implements InterfaceC539680KzL {
    public static final C1224250hr2 Companion = new Object() { // from class: X.0hr2
    };
    public C1224010hqe activityConfigRule;
    public Application.ActivityLifecycleCallbacks activityLifecycleCallback;
    public String clientEngineExtra;
    public ExtendAlbumViewV2 extendAlbumViewV2;
    public FrameLayout floatPendantContainer;
    public FrameLayout guideContainer;
    public View mAlbumView;
    public String mEcomSceneId;
    public String mEnterFrom;
    public String mEnterFromSecond;
    public String mEnterScanCommodityMethod;
    public ExtendAlbumView mExtendAlbumView;
    public String mFirstImagePath;
    public View mFlipView;
    public boolean mIsExitAfterSearch;
    public String mPhotoSearchPreviousPage;
    public View mTakePicView;
    public DmtTextView mTipsContentView;
    public String openUrl;
    public C1223940hqX scanCommodityViewModel;
    public C1224060hqj scanForceTipHelper;
    public SmartImageView scanTipsView;
    public String searchEntrance;
    public String hideScanPageWhenSearch = "";
    public boolean mIsFirstVisible = true;
    public String mAlbumType = "";
    public final C1224020hqf pendantObserver = new Observer<C1224170hqu>() { // from class: X.0hqf
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws JSONException {
            C1197860hAT c1197860hATLIZIZ;
            C1224010hqe c1224010hqeLIZ;
            C1197860hAT c1197860hATLIZJ;
            C1224170hqu c1224170hqu = (C1224170hqu) obj;
            if (c1224170hqu != null && c1224170hqu.LIZ() == 0) {
                C1224180hqv c1224180hqvLIZIZ = c1224170hqu.LIZIZ();
                if (c1224180hqvLIZIZ != null && (c1197860hATLIZJ = c1224180hqvLIZIZ.LIZJ()) != null) {
                    this.a.showFloatPendant(c1197860hATLIZJ);
                }
                C1224180hqv c1224180hqvLIZIZ2 = c1224170hqu.LIZIZ();
                if (c1224180hqvLIZIZ2 != null && (c1224010hqeLIZ = c1224180hqvLIZIZ2.LIZ()) != null) {
                    this.a.showBanner(c1224010hqeLIZ);
                }
                C1224180hqv c1224180hqvLIZIZ3 = c1224170hqu.LIZIZ();
                if (c1224180hqvLIZIZ3 != null && (c1197860hATLIZIZ = c1224180hqvLIZIZ3.LIZIZ()) != null) {
                    this.a.showGuide(c1197860hATLIZIZ);
                }
            }
        }
    };

    @Override // X.C1HLM
    public String getFragmentTag() {
        return "2";
    }

    @Override // X.C1HLM
    public IMessageCenter.Listener getPatternListener() {
        return null;
    }

    @Override // X.C1HLM
    public IQRCodeScanner.OnEnigmaScanListener getQRCodeListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment, X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/vision/ScanCommodityFragment";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment, X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ScanCommodityFragment";
    }

    @Override // X.C1HLM
    public int getTabName() {
        return R.string.__res_0x7f117972;
    }

    @Override // X.C1HLM
    public boolean needIcon() {
        return false;
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadFailed(Exception exc) {
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadSuccess(AvatarUri avatarUri) {
    }

    public void onChooseAvatarFailed() {
    }

    public final FrameLayout getFloatPendantContainer() {
        return this.floatPendantContainer;
    }

    public final FrameLayout getGuideContainer() {
        return this.guideContainer;
    }

    public final View getMAlbumView() {
        return this.mAlbumView;
    }

    public final String getMFirstImagePath() {
        return this.mFirstImagePath;
    }

    public final View getMFlipView() {
        return this.mFlipView;
    }

    public final View getMTakePicView() {
        return this.mTakePicView;
    }

    public final DmtTextView getMTipsContentView() {
        return this.mTipsContentView;
    }

    public final SmartImageView getScanTipsView() {
        return this.scanTipsView;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public void onCameraPermissionGranted() {
        super.onCameraPermissionGranted();
    }

    @Override // X.C1HLM
    public C1HLN getPageConfig() {
        return new C1HLN(false, false, false, false);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public void onBackClick() {
        pageClickMobEvent("exit_photo_search");
    }

    public final InterfaceC1224240hr1 getMSurfaceView() {
        IScanFragmentView parentScanView = getParentScanView();
        if (parentScanView != null) {
            return parentScanView.rJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public int isNeedShow() {
        if (C1224160hqt.LIZ(getArguments())) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C1214260hav.LIZ(getActivity(), "photo_search", false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1214260hav.LIZ(getActivity(), "photo_search", true);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public void performAlbumClick() {
        super.performAlbumClick();
        View view = this.mAlbumView;
        if (view != null) {
            view.performClick();
        }
    }

    private final void getData() {
        C1223940hqX c1223940hqX;
        if (isCameraAuthorized() && (c1223940hqX = this.scanCommodityViewModel) != null) {
            c1223940hqX.bl1(this.mEnterFrom, this.mEnterFromSecond, this.searchEntrance, this.mEcomSceneId, this.clientEngineExtra);
        }
    }

    private final boolean isCameraAuthorized() {
        FragmentActivity activity = getActivity();
        if (activity == null || ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        QLiveData<C1224170hqu> qLiveData;
        super.onDestroy();
        C1223940hqX c1223940hqX = this.scanCommodityViewModel;
        if (c1223940hqX != null && (qLiveData = c1223940hqX.a) != null) {
            qLiveData.removeObserver(this.pendantObserver);
        }
        C1171070gTG.LIZLLL(this);
        C1223940hqX c1223940hqX2 = this.scanCommodityViewModel;
        if (c1223940hqX2 != null) {
            c1223940hqX2.d.setValue(null);
        }
    }

    public final void pageShowMobEvent() {
        String str;
        String str2 = this.mEnterScanCommodityMethod;
        boolean zIsCameraAuthorized = isCameraAuthorized();
        String str3 = ProfileManager.VERSION;
        if (!zIsCameraAuthorized) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!isAlbumAuthorized()) {
            str3 = "0";
        }
        PhotoSearchPageMobEvent.LIZIZ(str2, str, str3);
    }

    private final boolean isAlbumAuthorized() {
        String[] strArr;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_VIDEO"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(applicationContext, str) != 0) {
                return false;
            }
        }
        return true;
    }

    private final void loadAlbumPhoto() {
        if (!isAlbumAuthorized() || this.mFirstImagePath != null) {
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumPhotoMedia(1, 0, new ALambdaS963S0100000_26(this, 3));
    }

    public final void openAlbumActivity() {
        int i;
        if (C1198550hBa.LIZIZ() && !Intrinsics.areEqual(this.hideScanPageWhenSearch, ProfileManager.VERSION)) {
            i = 15;
        } else {
            i = 2;
        }
        InterfaceC1224240hr1 mSurfaceView = getMSurfaceView();
        if (mSurfaceView != null) {
            mSurfaceView.closeCamera();
        }
        IScanFragmentView parentScanView = getParentScanView();
        if (parentScanView != null) {
            parentScanView.chooseImage(i);
        }
    }

    private final void initShowForceTips() {
        View view;
        if (!isCameraAuthorized()) {
            return;
        }
        if (this.activityConfigRule != null) {
            DmtTextView dmtTextView = this.mTipsContentView;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.mTipsContentView;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (view = this.mTakePicView) == null) {
            return;
        }
        C1224060hqj c1224060hqj = new C1224060hqj(activity, view, this.mTipsContentView);
        this.scanForceTipHelper = c1224060hqj;
        if (C03XP.LIZ() < 3) {
            TimonTransmit.android_view_View_postDelayed(c1224060hqj.LIZIZ, c1224060hqj.LJ, c1224060hqj.LIZLLL);
        }
    }

    private final void initViewModel() {
        QLiveData<C1224170hqu> qLiveData;
        MutableLiveData<Intent> mutableLiveData;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1223940hqX c1223940hqX = (C1223940hqX) ViewModelProviders.of(activity).get(C1223940hqX.class);
            this.scanCommodityViewModel = c1223940hqX;
            if (c1223940hqX != null && (mutableLiveData = c1223940hqX.d) != null) {
                mutableLiveData.observe(getViewLifecycleOwner(), new C1653806Sv(new ALambdaS910S0100000_26(this, 48)));
            }
            String str = this.openUrl;
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                return;
            }
            C1223940hqX c1223940hqX2 = this.scanCommodityViewModel;
            if (c1223940hqX2 != null && (qLiveData = c1223940hqX2.a) != null) {
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                qLiveData.observe(viewLifecycleOwner, this.pendantObserver);
            }
            getData();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void configMarketInfo() {
        /*
            r7 = this;
            X.01Je r0 = X.C354601Jd.LIZ
            java.lang.String r1 = r7.mEnterFrom
            r6 = 0
            if (r1 == 0) goto L62
            X.01Je r2 = X.C354601Jd.LIZ
            if (r2 == 0) goto L62
            java.util.HashMap r0 = r2.LIZIZ()
            if (r0 == 0) goto L62
            java.lang.Object r1 = r0.get(r1)
            if (r1 == 0) goto L62
            java.util.HashMap r0 = r2.LIZ()
            if (r0 == 0) goto L62
            java.lang.Object r5 = r0.get(r1)
            X.0hqe r5 = (X.C1224010hqe) r5
            if (r5 == 0) goto L62
            long r3 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 / r0
            long r1 = r5.LJI()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L62
            long r1 = r5.LIZIZ()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L62
        L3d:
            r2 = 0
            r1 = 8
            if (r5 != 0) goto L64
            com.bytedance.lighten.loader.SmartImageView r0 = r7.scanTipsView
            if (r0 == 0) goto L49
            r0.setVisibility(r1)
        L49:
            android.widget.FrameLayout r0 = r7.floatPendantContainer
            if (r0 == 0) goto L50
            r0.setVisibility(r2)
        L50:
            X.0hqX r0 = r7.scanCommodityViewModel
            if (r0 == 0) goto L61
            java.lang.String r1 = r7.mEnterFrom
            java.lang.String r2 = r7.mEnterFromSecond
            java.lang.String r3 = r7.searchEntrance
            java.lang.String r4 = r7.mEcomSceneId
            java.lang.String r5 = r7.clientEngineExtra
            r0.bl1(r1, r2, r3, r4, r5)
        L61:
            return
        L62:
            r5 = r6
            goto L3d
        L64:
            android.widget.FrameLayout r0 = r7.floatPendantContainer
            if (r0 == 0) goto L6b
            r0.setVisibility(r1)
        L6b:
            r7.activityConfigRule = r5
            com.bytedance.lighten.loader.SmartImageView r4 = r7.scanTipsView
            if (r4 == 0) goto Lb3
            r4.setVisibility(r2)
            r0 = 0
            r4.setAlpha(r0)
            android.content.Context r0 = r7.getContext()
            int r0 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            float r3 = (float) r0
            android.content.Context r2 = r7.getContext()
            int r1 = r5.LJ()
            int r0 = r5.LJFF()
            int r1 = r1 + r0
            float r0 = (float) r1
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r2, r0)
            float r3 = r3 - r0
            float r2 = r5.LIZJ()
            float r2 = r2 * r3
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            if (r1 == 0) goto La6
            int r0 = (int) r3
            r1.width = r0
            int r0 = (int) r2
            r1.height = r0
            r6 = r1
        La6:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r6)
            java.lang.String r0 = r5.LIZLLL()
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r4, r0)
            r7.configMarketInfoAnim(r5, r3, r2)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityFragment.configMarketInfo():void");
    }

    private final void initArguments() {
        String photoSearchPreviousPage;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String enterFromSecond;
        C1197700hAD c1197700hAD = ScanPageParams.Companion;
        FragmentActivity activity = getActivity();
        c1197700hAD.getClass();
        ScanPageParams scanPageParamsLIZ = C1197700hAD.LIZ(activity);
        String string7 = null;
        if (scanPageParamsLIZ != null) {
            photoSearchPreviousPage = scanPageParamsLIZ.getPhotoSearchPreviousPage();
        } else {
            photoSearchPreviousPage = null;
        }
        this.mPhotoSearchPreviousPage = photoSearchPreviousPage;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from_second");
        } else {
            string = null;
        }
        this.mEnterFromSecond = string;
        if (C1146530fpg.LIZIZ(string)) {
            if (scanPageParamsLIZ != null) {
                enterFromSecond = scanPageParamsLIZ.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            this.mEnterFromSecond = enterFromSecond;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("search_from");
        } else {
            string2 = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(C1164060gHx.LIZIZ, string2) && !Intrinsics.areEqual(string2, "search_store")) {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                string2 = arguments3.getString("previous_page");
            } else {
                string2 = null;
            }
        }
        this.mEnterFrom = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string3 = arguments4.getString("ecom_scene_id");
        } else {
            string3 = null;
        }
        this.mEcomSceneId = string3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string4 = arguments5.getString("search_entrance");
        } else {
            string4 = null;
        }
        this.searchEntrance = string4;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            string5 = arguments6.getString("client_engine_extra");
        } else {
            string5 = null;
        }
        this.clientEngineExtra = string5;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            string6 = arguments7.getString("hide_scan_page_when_search");
        } else {
            string6 = null;
        }
        this.hideScanPageWhenSearch = string6;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            string7 = arguments8.getString("open_url");
        }
        this.openUrl = string7;
        String str = this.mEnterFrom;
        String str2 = this.mEnterFromSecond;
        String str3 = this.mPhotoSearchPreviousPage;
        PhotoSearchPageMobEvent.LIZ = str;
        PhotoSearchPageMobEvent.LIZIZ = str2;
        PhotoSearchPageMobEvent.LIZJ = str3;
    }

    private final void initExAlbumAndAutoScan() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int statusBarHeight;
        View view;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        View view2 = getView();
        View viewFindViewWithTag = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sl7);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                }
            }
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (view = parentFragment.getView()) != null) {
            viewFindViewWithTag = view.findViewWithTag("scan_tab_layout");
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.u_1_res_0x7f0a8ba4)) != null) {
            View view4 = this.mFlipView;
            if (view4 != null) {
                statusBarHeight = C1214150hak.LIZLLL(view4);
            } else {
                statusBarHeight = UIUtils.getStatusBarHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext()) + UnitUtils.dp2px(14.5d);
            }
            C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, statusBarHeight);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            C1197950hAc.LIZ(1000L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS910S0100000_26(this, 47));
        }
        initExtendAlbum(CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewFindViewWithTag}));
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }

    public final void setFloatPendantContainer(FrameLayout frameLayout) {
        this.floatPendantContainer = frameLayout;
    }

    public final void setGuideContainer(FrameLayout frameLayout) {
        this.guideContainer = frameLayout;
    }

    public final void setMAlbumView(View view) {
        this.mAlbumView = view;
    }

    public final void setMFirstImagePath(String str) {
        this.mFirstImagePath = str;
    }

    public final void setMFlipView(View view) {
        this.mFlipView = view;
    }

    public final void setMTakePicView(View view) {
        this.mTakePicView = view;
    }

    public final void setMTipsContentView(DmtTextView dmtTextView) {
        this.mTipsContentView = dmtTextView;
    }

    public final void setScanTipsView(SmartImageView smartImageView) {
        this.scanTipsView = smartImageView;
    }

    @Override // X.C1HLM
    public IScanPresenter getScanPresenter(FragmentActivity fragmentActivity) {
        return new C1224230hr0() { // from class: X.0hqq
            @Override // X.C1224230hr0, com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void onActivityResult(int i, int i2, Intent intent) {
                super.onActivityResult(i, i2, intent);
                if (i == 10007) {
                    ScanCommodityFragment scanCommodityFragment = this.LIZ;
                    scanCommodityFragment.mIsExitAfterSearch = true;
                    if (i2 == 100017) {
                        scanCommodityFragment.mEnterScanCommodityMethod = "switch_from_cancel";
                        scanCommodityFragment.pageShowMobEvent();
                    } else {
                        scanCommodityFragment.mEnterScanCommodityMethod = "close_result_page";
                        scanCommodityFragment.pageShowMobEvent();
                    }
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1171070gTG.LIZ(this);
    }

    private final void finishPage(final Activity activity) {
        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this.activityLifecycleCallback);
        if (this.activityLifecycleCallback == null) {
            this.activityLifecycleCallback = new Application.ActivityLifecycleCallbacks(activity) { // from class: X.0hqh
                public final Activity a;

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity p0, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(p1, "p1");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "hostActivity");
                    this.a = activity;
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                    this.a.finish();
                }
            };
        }
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(this.activityLifecycleCallback);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public void isNetworkAvailable(boolean z) {
        if (z) {
            DmtTextView dmtTextView = this.mTipsContentView;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.mTipsContentView;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(8);
    }

    @Override // X.InterfaceC539680KzL
    public void onChooseAvatarSuccess(String str) throws JSONException {
        loadAlbumPhoto();
        onPicSelected(str, "choose_album", "choose_album", Keva.getRepo("album_photo_click").getInt("photo_position", -1));
    }

    private final void initExtendAlbumV2(List<? extends View> list) {
        ExtendAlbumViewV2 extendAlbumViewV2;
        View view = getView();
        if (view != null) {
            extendAlbumViewV2 = (ExtendAlbumViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h38);
        } else {
            extendAlbumViewV2 = null;
        }
        this.extendAlbumViewV2 = extendAlbumViewV2;
        if (extendAlbumViewV2 != null) {
            extendAlbumViewV2.setDependViews(list);
        }
        ExtendAlbumViewV2 extendAlbumViewV22 = this.extendAlbumViewV2;
        if (extendAlbumViewV22 != null) {
            extendAlbumViewV22.setOnItemClickListener(new InterfaceC1220280hkd() { // from class: X.0hqm
                @Override // X.InterfaceC1220280hkd
                public final void LIZ(int i, MediaModel mediaModel) throws JSONException {
                    if (this.LIZ.isAdded() && mediaModel != null) {
                        ScanCommodityFragment scanCommodityFragment = this.LIZ;
                        scanCommodityFragment.mAlbumType = "extend_panel";
                        scanCommodityFragment.onPicSelected(mediaModel.getFileLocalUriPath(), "choose_album", "choose_album_extend", i);
                    }
                }
            });
        }
        ExtendAlbumViewV2 extendAlbumViewV23 = this.extendAlbumViewV2;
        if (extendAlbumViewV23 != null) {
            extendAlbumViewV23.setOnMoreBtnClickListener(new ACListenerS41S0100000_3(this, 308));
        }
        ExtendAlbumViewV2 extendAlbumViewV24 = this.extendAlbumViewV2;
        if (extendAlbumViewV24 != null) {
            extendAlbumViewV24.LIZIZ();
        }
        initShowForceTips();
    }

    private final boolean isLocalPicExist(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (new File(str).exists() || BdFileSystem.isUriExists(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void pageClickMobEvent(String str) {
        String str2;
        String str3;
        String str4 = this.mEnterScanCommodityMethod;
        boolean zIsCameraAuthorized = isCameraAuthorized();
        String str5 = ProfileManager.VERSION;
        if (!zIsCameraAuthorized) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        if (!isAlbumAuthorized()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        if (!this.mIsExitAfterSearch) {
            str5 = "0";
        }
        PhotoSearchPageMobEvent.LIZ(str, str4, str2, str3, str5);
    }

    private final boolean needInterceptor(String str) throws Throwable {
        byte[] bArrLIZJ;
        Context applicationContext;
        String str2 = this.openUrl;
        if (str2 != null) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                C1217850hgi.LIZ(uri);
                Bitmap bitmapLJ = C1218180hhF.LJ(Uri.parse(C526720KeR.LIZ(str)), getContext());
                if (bitmapLJ != null && (bArrLIZJ = C1218180hhF.LIZJ(95, bitmapLJ)) != null) {
                    String strEncodeToString = Base64.encodeToString(bArrLIZJ, 0);
                    Context context = getContext();
                    if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                        NativeProviderFactory.providerNativeStorage(applicationContext).setStorageItem("photo_scan_bridge_storage", strEncodeToString);
                        SmartRouter.buildRoute(getContext(), str2).open();
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.vis.sca15", "neeint5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
    
        if (r4 != false) goto L8;
     */
    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setUserVisibleHint(boolean r4) {
        /*
            r3 = this;
            super.setUserVisibleHint(r4)
            com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView r2 = r3.mExtendAlbumView
            r1 = 0
            if (r2 == 0) goto L33
            if (r4 == 0) goto L36
            boolean r0 = r3.mIsFirstVisible
            if (r0 == 0) goto L13
            r3.mIsFirstVisible = r1
            r2.LIZLLL()
        L13:
            r3.loadAlbumPhoto()
            android.view.View r0 = r3.mFlipView
            if (r0 == 0) goto L1d
            r0.setVisibility(r1)
        L1d:
            android.view.View r0 = r3.mAlbumView
            if (r0 == 0) goto L24
            r0.setVisibility(r1)
        L24:
            android.view.View r0 = r3.mTakePicView
            if (r0 == 0) goto L2b
            r0.setVisibility(r1)
        L2b:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r3.mTipsContentView
            if (r0 == 0) goto L32
            r0.setVisibility(r1)
        L32:
            return
        L33:
            if (r4 == 0) goto L36
            goto L13
        L36:
            android.view.View r0 = r3.mFlipView
            r1 = 8
            if (r0 == 0) goto L3f
            r0.setVisibility(r1)
        L3f:
            android.view.View r0 = r3.mAlbumView
            if (r0 == 0) goto L46
            r0.setVisibility(r1)
        L46:
            android.view.View r0 = r3.mTakePicView
            if (r0 == 0) goto L4d
            r0.setVisibility(r1)
        L4d:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r3.mTipsContentView
            if (r0 == 0) goto L32
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityFragment.setUserVisibleHint(boolean):void");
    }

    public final void showBanner(C1224010hqe c1224010hqe) {
        this.activityConfigRule = c1224010hqe;
        SmartImageView smartImageView = this.scanTipsView;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
            smartImageView.setAlpha(0.0f);
            float screenWidth = UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), c1224010hqe.LJ() + c1224010hqe.LJFF());
            float fLIZJ = c1224010hqe.LIZJ() * screenWidth;
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) screenWidth;
                layoutParams.height = (int) fLIZJ;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            FrescoHelper.bindImage(smartImageView, c1224010hqe.LIZLLL());
            configMarketInfoAnim(c1224010hqe, screenWidth, fLIZJ);
        }
    }

    public final void showFloatPendant(C1197860hAT c1197860hAT) throws JSONException {
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        FrameLayout frameLayout = this.floatPendantContainer;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", this.mEnterFrom);
        MarketingRitService marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this);
        if (marketingRitServiceLIZIZ != null && (marketingRitServiceImplLJ = marketingRitServiceLIZIZ.LJ(getActivity())) != null) {
            marketingRitServiceImplLJ.LJIJ(this);
            marketingRitServiceImplLJ.LJIIZILJ(this.floatPendantContainer);
            String strLIZ = c1197860hAT.LIZ();
            if (strLIZ != null) {
                marketingRitServiceImplLJ.LJII = strLIZ;
            }
            String strLIZLLL = c1197860hAT.LIZLLL();
            if (strLIZLLL != null) {
                marketingRitServiceImplLJ.LJI = strLIZLLL;
            }
            marketingRitServiceImplLJ.LJIIJ(Boolean.FALSE);
            marketingRitServiceImplLJ.LIZ = "scan_float_pendant";
            marketingRitServiceImplLJ.LJIILJJIL(jSONObject, "search_params");
            marketingRitServiceImplLJ.LJFF();
        }
    }

    public final void showGuide(C1197860hAT c1197860hAT) throws JSONException {
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        FrameLayout frameLayout = this.guideContainer;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", this.mEnterFrom);
        jSONObject.put("enter_from_second", this.mEnterFromSecond);
        MarketingRitService marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this);
        if (marketingRitServiceLIZIZ != null && (marketingRitServiceImplLJ = marketingRitServiceLIZIZ.LJ(getActivity())) != null) {
            marketingRitServiceImplLJ.LJIJ(this);
            marketingRitServiceImplLJ.LJIIZILJ(this.guideContainer);
            String strLIZ = c1197860hAT.LIZ();
            if (strLIZ != null) {
                marketingRitServiceImplLJ.LJII = strLIZ;
            }
            marketingRitServiceImplLJ.LJIIIIZZ = c1197860hAT.LIZIZ();
            marketingRitServiceImplLJ.LJIIJ(c1197860hAT.LIZJ());
            String strLIZLLL = c1197860hAT.LIZLLL();
            if (strLIZLLL != null) {
                marketingRitServiceImplLJ.LJI = strLIZLLL;
            }
            marketingRitServiceImplLJ.LIZ = "scan_guide";
            marketingRitServiceImplLJ.LJIILJJIL(jSONObject, "search_params");
            marketingRitServiceImplLJ.LJFF();
        }
    }

    private final void initExtendAlbum(List<? extends View> list) {
        ExtendAlbumView extendAlbumView;
        if (isCameraAuthorized() && isAlbumAuthorized()) {
            View view = getView();
            Boolean boolValueOf = null;
            if (view != null) {
                extendAlbumView = (ExtendAlbumView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h37);
            } else {
                extendAlbumView = null;
            }
            this.mExtendAlbumView = extendAlbumView;
            if (C1198550hBa.LIZIZ()) {
                ExtendAlbumView extendAlbumView2 = this.mExtendAlbumView;
                if (extendAlbumView2 != null) {
                    extendAlbumView2.setVisibility(8);
                }
                initExtendAlbumV2(list);
                return;
            }
            ExtendAlbumView extendAlbumView3 = this.mExtendAlbumView;
            if (extendAlbumView3 != null) {
                extendAlbumView3.setVisibility(0);
            }
            final ExtendAlbumView extendAlbumView4 = this.mExtendAlbumView;
            if (extendAlbumView4 != null) {
                extendAlbumView4.setHideListener(new InterfaceC1220340hkj() { // from class: X.0hqd
                    @Override // X.InterfaceC1220340hkj
                    public final void LIZ(int i) {
                        if (!this.LIZ.isAdded()) {
                            return;
                        }
                        extendAlbumView4.setHideListener(null);
                        String str = "";
                        if (i != 10011) {
                            if (i != 10012) {
                                if (i != 10011) {
                                    return;
                                }
                            } else {
                                ScanCommodityFragment scanCommodityFragment = this.LIZ;
                                String str2 = scanCommodityFragment.mPhotoSearchPreviousPage;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                String str3 = scanCommodityFragment.mEnterFrom;
                                if (str3 != null) {
                                    str = str3;
                                }
                                ExtendAlbumMobEvent.LIZJ(str2, str, "downward");
                                return;
                            }
                        } else {
                            ScanCommodityFragment scanCommodityFragment2 = this.LIZ;
                            String str4 = scanCommodityFragment2.mPhotoSearchPreviousPage;
                            if (str4 == null) {
                                str4 = "";
                            }
                            String str5 = scanCommodityFragment2.mEnterFrom;
                            if (str5 != null) {
                                str = str5;
                            }
                            ExtendAlbumMobEvent.LIZJ(str4, str, "upward");
                        }
                        ScanCommodityFragment scanCommodityFragment3 = this.LIZ;
                        scanCommodityFragment3.mAlbumType = "extend_album";
                        scanCommodityFragment3.openAlbumActivity();
                    }
                });
                extendAlbumView4.setOnItemClickListener(new InterfaceC1220280hkd() { // from class: X.0hql
                    @Override // X.InterfaceC1220280hkd
                    public final void LIZ(int i, MediaModel mediaModel) throws JSONException {
                        if (this.LIZ.isAdded() && mediaModel != null) {
                            ScanCommodityFragment scanCommodityFragment = this.LIZ;
                            scanCommodityFragment.mAlbumType = "extend_panel";
                            scanCommodityFragment.onPicSelected(mediaModel.getFileLocalUriPath(), "choose_album", "choose_album_extend", i);
                        }
                    }
                });
                extendAlbumView4.setAnimSetView(list);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    boolValueOf = Boolean.valueOf(arguments.getBoolean("exAlbumShowed", false));
                }
                if (getUserVisibleHint() && this.mIsFirstVisible && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    this.mIsFirstVisible = false;
                    Bundle arguments2 = getArguments();
                    if (arguments2 != null) {
                        arguments2.putBoolean("exAlbumShowed", true);
                    }
                    String str = this.mPhotoSearchPreviousPage;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String str3 = this.mEnterFrom;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    ExtendAlbumMobEvent.LIZIZ(str, str2);
                    extendAlbumView4.LIZLLL();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FrameLayout frameLayout;
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FrameLayout frameLayout2;
        String str;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TextPaint paint;
        DmtTextView dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        super.onActivityCreated(bundle);
        initArguments();
        initViewModel();
        View view = getView();
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m2x);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mFlipView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.no1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.mTakePicView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = getView();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.maa);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.mAlbumView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = getView();
        if (view4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.izj);
        } else {
            frameLayout = null;
        }
        this.floatPendantContainer = frameLayout;
        View view5 = getView();
        if (view5 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.mix);
        } else {
            smartImageView = null;
        }
        this.scanTipsView = smartImageView;
        View view6 = getView();
        if (view6 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._3fa_res_0x7f0abf2e);
        } else {
            dmtTextView = null;
        }
        this.mTipsContentView = dmtTextView;
        if (C1198550hBa.LIZIZ()) {
            View view7 = getView();
            if (view7 != null) {
                dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._3fb_res_0x7f0abf2f);
            } else {
                dmtTextView3 = null;
            }
            this.mTipsContentView = dmtTextView3;
            View view8 = getView();
            if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.gdn)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
        } else {
            View view9 = getView();
            if (view9 != null) {
                dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._3fa_res_0x7f0abf2e);
            } else {
                dmtTextView2 = null;
            }
            this.mTipsContentView = dmtTextView2;
            View view10 = getView();
            if (view10 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.i0l)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
        }
        DmtTextView dmtTextView4 = this.mTipsContentView;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(0);
        }
        DmtTextView dmtTextView5 = this.mTipsContentView;
        if (dmtTextView5 != null && (paint = dmtTextView5.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        View view11 = getView();
        if (view11 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.gc__res_0x7f0a2d84);
        } else {
            frameLayout2 = null;
        }
        this.guideContainer = frameLayout2;
        View view12 = this.mFlipView;
        if (view12 != null) {
            layoutParams = view12.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = UIUtils.getStatusBarHeight(getContext()) + UnitUtils.dp2px(14.5d);
        }
        View view13 = this.mFlipView;
        if (view13 != null) {
            view13.requestLayout();
        }
        View view14 = this.mFlipView;
        if (view14 != null) {
            C1197950hAc.LIZ(1000L, view14, new ALambdaS910S0100000_26(this, 49));
        }
        View view15 = this.mAlbumView;
        if (view15 != null) {
            C1197950hAc.LIZ(1000L, view15, new ALambdaS910S0100000_26(this, 50));
        }
        View view16 = this.mTakePicView;
        if (view16 != null) {
            C1197950hAc.LIZ(1000L, view16, new ALambdaS910S0100000_26(this, 51));
        }
        if (getUserVisibleHint() && this.mIsFirstVisible) {
            Bundle arguments = getArguments();
            if (arguments != null && arguments.containsKey("isFromCommodityFragment")) {
                str = "switch_from_code";
            } else {
                str = "auto";
            }
            this.mEnterScanCommodityMethod = str;
            pageShowMobEvent();
        }
        initExAlbumAndAutoScan();
    }

    private final Animator createContentTipsViewAnimation(long j, boolean z) {
        DmtTextView dmtTextView = this.mTipsContentView;
        if (dmtTextView == null) {
            return null;
        }
        return createAlphaAnimation(dmtTextView, j, z);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment
    public void onFragmentSelected(int i, String str) {
        if (getActivity() == null) {
            return;
        }
        if (!Intrinsics.areEqual("2", str)) {
            if (Intrinsics.areEqual("scan_qr_code", str)) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    arguments.putBoolean("isFromCommodityFragment", true);
                }
                QRCodeScanEnterMobEvent qRCodeScanEnterMobEvent = new QRCodeScanEnterMobEvent();
                qRCodeScanEnterMobEvent.LJIJJLI("ecom_photo_search_page");
                qRCodeScanEnterMobEvent.enterMethod("slide");
                qRCodeScanEnterMobEvent.post();
            }
            ExtendAlbumView extendAlbumView = this.mExtendAlbumView;
            if (extendAlbumView != null) {
                extendAlbumView.LIZIZ(10014);
                return;
            }
            return;
        }
        this.mEnterScanCommodityMethod = "switch_from_code";
        pageShowMobEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3000, viewGroup, false);
    }

    private final Animator createAlphaAnimation(View view, long j, boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        }
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new CubicBezierInterpolator(0.0f, 0.4f, 0.2f, 1.0f));
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    private final void configMarketInfoAnim(C1224010hqe c1224010hqe, float f, float f2) {
        SmartImageView smartImageView = this.scanTipsView;
        if (smartImageView == null) {
            return;
        }
        int i = (int) f;
        int i2 = (int) f2;
        AnimatorSet animatorSetCreateActivityTipsAnimation = createActivityTipsAnimation(c1224010hqe.LIZ(), i, i2, true);
        Animator animatorCreateContentTipsViewAnimation = createContentTipsViewAnimation(c1224010hqe.LIZ(), false);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(c1224010hqe.LIZ());
        animatorSet.setStartDelay(300L);
        animatorSet.playTogether(animatorSetCreateActivityTipsAnimation, animatorCreateContentTipsViewAnimation);
        animatorSet.start();
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("KEVA_PHOTO_SCAN_ACTIVITY_TIPS_REPO", 1).getBoolean("KEVA_PHOTO_SCAN_ACTIVITY_TIPS_SHOWN", false)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("KEVA_PHOTO_SCAN_ACTIVITY_TIPS_REPO", 1).storeBoolean("KEVA_PHOTO_SCAN_ACTIVITY_TIPS_SHOWN", true);
            return;
        }
        long jLJII = c1224010hqe.LJII() * 1000;
        AnimatorSet animatorSetCreateActivityTipsAnimation2 = createActivityTipsAnimation(c1224010hqe.LIZ(), i, i2, false);
        Animator animatorCreateContentTipsViewAnimation2 = createContentTipsViewAnimation(c1224010hqe.LIZ(), true);
        final AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(c1224010hqe.LIZ());
        animatorSet2.playTogether(animatorSetCreateActivityTipsAnimation2, animatorCreateContentTipsViewAnimation2);
        TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0hqw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                animatorSet2.start();
            }
        }, jLJII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, org.json.JSONObject] */
    private final void openPhotoSearchActivity(String str, String str2, String str3) throws JSONException {
        FragmentActivity activity;
        int iLIZ;
        String stringExtra;
        if (!isLocalPicExist(str)) {
            DmtToast.makeNeutralToast(getActivity(), "加载图片失败，请重试！").show();
            return;
        }
        Context context = getContext();
        if (context == null || context.getPackageName() == null || (activity = getActivity()) == null || needInterceptor(str)) {
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            C1217850hgi.LIZ(uri);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.vis.sca15", "opphseaac", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (this.mEcomSceneId != null) {
            ?? jSONObject = new JSONObject();
            jSONObject.put("ecom_scene_id", this.mEcomSceneId);
            objectRef.element = jSONObject;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//search/photo");
        smartRouteBuildRoute.withParam("file_path", str);
        smartRouteBuildRoute.withParam("enter_method", str2);
        T t2 = objectRef.element;
        if (t2 != 0) {
            smartRouteBuildRoute.withParam(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) t2));
        }
        if (Intrinsics.areEqual(str2, "choose_album")) {
            try {
                File file = new File(str);
                long j = 1000;
                smartRouteBuildRoute.withParam("pic_time", String.valueOf(file.lastModified() / j));
                smartRouteBuildRoute.withParam("pic_search_duration", String.valueOf((System.currentTimeMillis() - file.lastModified()) / j));
                if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "screenshot", true)) {
                    smartRouteBuildRoute.withParam("pic_type", "screen_shot");
                } else if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "camera", true)) {
                    smartRouteBuildRoute.withParam("pic_type", "camera");
                } else {
                    smartRouteBuildRoute.withParam("pic_type", "other");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.vis.sca15", "opphseaac", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        smartRouteBuildRoute.withParam("photo_search_type_detail", str3);
        smartRouteBuildRoute.withParam("enter_from", this.mEnterFrom);
        smartRouteBuildRoute.withParam("enter_from_second", this.mEnterFromSecond);
        smartRouteBuildRoute.withParam("search_entrance", this.searchEntrance);
        smartRouteBuildRoute.withParam("client_engine_extra", this.clientEngineExtra);
        Intent intent = activity.getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("search_scan_params")) != null) {
            smartRouteBuildRoute.withParam("search_scan_params", stringExtra);
        }
        Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
        IScanFragmentView parentScanView = getParentScanView();
        if (parentScanView != null) {
            parentScanView.startScan();
        }
        if (intentBuildIntent != null) {
            IScanFragmentView parentScanView2 = getParentScanView();
            if (parentScanView2 != null) {
                parentScanView2.Wz(intentBuildIntent);
            }
            C1224060hqj c1224060hqj = this.scanForceTipHelper;
            if (c1224060hqj != null && (iLIZ = C03XP.LIZ()) < 3) {
                C03XP.LIZIZ(iLIZ + 1);
                TimonTransmit.android_view_View_removeCallbacks(c1224060hqj.LIZIZ, c1224060hqj.LJ);
            }
            if (Intrinsics.areEqual(this.hideScanPageWhenSearch, ProfileManager.VERSION)) {
                finishPage(activity);
            }
        }
    }

    public final void onPicSelected(String str, String str2, String str3, int i) throws JSONException {
        if (str == null) {
            return;
        }
        if (Intrinsics.areEqual(str2, "choose_album") && this.mAlbumType.length() > 0) {
            String str4 = this.mPhotoSearchPreviousPage;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            String str6 = this.mEnterFrom;
            if (str6 != null) {
                str5 = str6;
            }
            ExtendAlbumMobEvent.LIZ(i, str4, str5, this.mAlbumType);
        }
        InterfaceC1224240hr1 mSurfaceView = getMSurfaceView();
        if (mSurfaceView != null) {
            mSurfaceView.closeCamera();
        }
        openPhotoSearchActivity(str, str2, str3);
    }

    private final AnimatorSet createActivityTipsAnimation(long j, int i, int i2, boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        SmartImageView smartImageView = this.scanTipsView;
        if (smartImageView == null) {
            return null;
        }
        Animator animatorCreateAlphaAnimation = createAlphaAnimation(smartImageView, j, z);
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "scaleX", 0.5f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "scaleX", 1.0f, 0.5f);
        }
        if (z) {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(smartImageView, "scaleY", 0.5f, 1.0f);
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(smartImageView, "scaleY", 1.0f, 0.5f);
        }
        smartImageView.setPivotX(i / 2);
        smartImageView.setPivotY(i2);
        objectAnimatorOfFloat.setInterpolator(new CubicBezierInterpolator(0.0f, 0.0f, 0.4f, 1.0f));
        objectAnimatorOfFloat2.setInterpolator(new CubicBezierInterpolator(0.0f, 0.0f, 0.4f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.playTogether(animatorCreateAlphaAnimation, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    public static /* synthetic */ void openPhotoSearchActivity$default(ScanCommodityFragment scanCommodityFragment, String str, String str2, String str3, int i, Object obj) throws JSONException {
        if ((i & 4) != 0) {
            str3 = "";
        }
        scanCommodityFragment.openPhotoSearchActivity(str, str2, str3);
    }
}
