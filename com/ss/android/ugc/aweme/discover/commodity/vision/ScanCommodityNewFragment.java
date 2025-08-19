package com.ss.android.ugc.aweme.discover.commodity.vision;

import X.C03XP;
import X.C1171070gTG;
import X.C1197860hAT;
import X.C1197950hAc;
import X.C1198550hBa;
import X.C1214150hak;
import X.C1214260hav;
import X.C1217850hgi;
import X.C1218180hhF;
import X.C1223940hqX;
import X.C1223950hqY;
import X.C1224010hqe;
import X.C1224030hqg;
import X.C1224060hqj;
import X.C1224070hqk;
import X.C1224140hqr;
import X.C1224150hqs;
import X.C1224160hqt;
import X.C1224170hqu;
import X.C1224230hr0;
import X.C1224260hr3;
import X.C1653906Sw;
import X.C1HLN;
import X.C526720KeR;
import X.C681250Qh6;
import X.InterfaceC1220280hkd;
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
import android.widget.ImageView;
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
import com.ss.android.ugc.aweme.discover.commodity.mob.PhotoSearchPageMobEvent;
import com.ss.android.ugc.aweme.discover.commodity.mob.QRCodeScanEnterMobEvent;
import com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView;
import com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumViewV2;
import com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityNewFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@ScanFragment(desc = "扫商品", owner = "xuxinneng.kaka@bytedance.com", priority = 100)
/* loaded from: classes20.dex */
public final class ScanCommodityNewFragment extends AbstractScanFragment implements InterfaceC539680KzL {
    public static final C1224260hr3 Companion = new Object() { // from class: X.0hr3
    };
    public C1224010hqe activityConfigRule;
    public Application.ActivityLifecycleCallbacks activityLifecycleCallback;
    public C1224140hqr commodityIntentModel;
    public ExtendAlbumViewV2 extendAlbumViewV2;
    public FrameLayout floatPendantContainer;
    public FrameLayout guideContainer;
    public View mAlbumView;
    public String mEnterScanCommodityMethod;
    public ExtendAlbumView mExtendAlbumView;
    public String mFirstImagePath;
    public View mFlipView;
    public boolean mIsExitAfterSearch;
    public View mTakePicView;
    public DmtTextView mTipsContentView;
    public C1223940hqX scanCommodityViewModel;
    public C1224060hqj scanForceTipHelper;
    public SmartImageView scanTipsView;
    public boolean mIsFirstVisible = true;
    public String mAlbumType = "";
    public final C1224030hqg pendantObserver = new Observer<C1224170hqu>() { // from class: X.0hqg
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
    public final C1223950hqY loadAlbumObserver = new Observer<C681250Qh6>() { // from class: X.0hqY
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            List<MediaModel> list;
            String fileLocalUriPath;
            ImageView imageView;
            ImageView imageView2;
            C681250Qh6 c681250Qh6 = (C681250Qh6) obj;
            if (c681250Qh6 != null && (list = c681250Qh6.LIZ) != null && list.size() != 0 && this.a.getMFirstImagePath() == null && (fileLocalUriPath = list.get(0).getFileLocalUriPath()) != null) {
                Uri uriFromFile = Uri.fromFile(new File(fileLocalUriPath));
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                if (C1198550hBa.LIZIZ()) {
                    View mAlbumView = this.a.getMAlbumView();
                    if (mAlbumView != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mAlbumView, R.id.mj_)) != null) {
                        imageView2.setImageURI(uriFromFile);
                    }
                } else {
                    View mAlbumView2 = this.a.getMAlbumView();
                    if (mAlbumView2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mAlbumView2, R.id.mj6)) != null) {
                        imageView.setImageURI(uriFromFile);
                    }
                }
                this.a.setMFirstImagePath(fileLocalUriPath);
            }
        }
    };
    public final C1224070hqk takePhotoObserver = new Observer<C1224150hqs>() { // from class: X.0hqk
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws JSONException {
            String str;
            C1224150hqs c1224150hqs = (C1224150hqs) obj;
            if (c1224150hqs != null && (str = c1224150hqs.LIZ) != null) {
                ScanCommodityNewFragment.openPhotoSearchActivity$default(this.a, str, "take_photo", null, 4, null);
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
        return "com/ss/android/ugc/aweme/discover/commodity/vision/ScanCommodityNewFragment";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment, X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ScanCommodityNewFragment";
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

    private final void loadAlbumPhoto() {
        C1223940hqX c1223940hqX;
        if (isAlbumAuthorized() && this.mFirstImagePath == null && (c1223940hqX = this.scanCommodityViewModel) != null) {
            c1223940hqX.Zk1();
        }
    }

    public final boolean isCameraAuthorized() {
        FragmentActivity activity = getActivity();
        if (activity == null || ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0) {
            return false;
        }
        return true;
    }

    private final void getData() {
        C1223940hqX c1223940hqX;
        String str;
        String str2;
        String str3;
        String str4;
        if (isCameraAuthorized() && (c1223940hqX = this.scanCommodityViewModel) != null) {
            C1224140hqr c1224140hqr = this.commodityIntentModel;
            String str5 = null;
            if (c1224140hqr != null) {
                str5 = c1224140hqr.LIZ;
                str = c1224140hqr.LIZIZ;
                str2 = c1224140hqr.LJ;
                str3 = c1224140hqr.LIZLLL;
                str4 = c1224140hqr.LJFF;
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            }
            c1223940hqX.bl1(str5, str, str2, str3, str4);
        }
    }

    public final boolean isAlbumAuthorized() {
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        QLiveData<C1224150hqs> qLiveData;
        QLiveData<C681250Qh6> qLiveData2;
        QLiveData<C1224170hqu> qLiveData3;
        super.onDestroy();
        C1223940hqX c1223940hqX = this.scanCommodityViewModel;
        if (c1223940hqX != null && (qLiveData3 = c1223940hqX.a) != null) {
            qLiveData3.removeObserver(this.pendantObserver);
        }
        C1223940hqX c1223940hqX2 = this.scanCommodityViewModel;
        if (c1223940hqX2 != null && (qLiveData2 = c1223940hqX2.b) != null) {
            qLiveData2.removeObserver(this.loadAlbumObserver);
        }
        C1223940hqX c1223940hqX3 = this.scanCommodityViewModel;
        if (c1223940hqX3 != null && (qLiveData = c1223940hqX3.c) != null) {
            qLiveData.removeObserver(this.takePhotoObserver);
        }
        C1171070gTG.LIZLLL(this);
        C1223940hqX c1223940hqX4 = this.scanCommodityViewModel;
        if (c1223940hqX4 != null) {
            c1223940hqX4.d.setValue(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openAlbumActivity() {
        /*
            r2 = this;
            boolean r0 = X.C1198550hBa.LIZIZ()
            if (r0 == 0) goto L29
            X.0hqr r0 = r2.commodityIntentModel
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.LJI
        Lc:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L29
            r1 = 15
        L16:
            X.0hqX r0 = r2.scanCommodityViewModel
            if (r0 == 0) goto L1d
            X.C1223940hqX.Yk1(r2)
        L1d:
            com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView r0 = r2.getParentScanView()
            if (r0 == 0) goto L26
            r0.chooseImage(r1)
        L26:
            return
        L27:
            r1 = 0
            goto Lc
        L29:
            r1 = 2
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityNewFragment.openAlbumActivity():void");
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
        QLiveData<C1224150hqs> qLiveData;
        QLiveData<C681250Qh6> qLiveData2;
        QLiveData<C1224170hqu> qLiveData3;
        String str;
        MutableLiveData<Intent> mutableLiveData;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1223940hqX c1223940hqX = (C1223940hqX) ViewModelProviders.of(activity).get(C1223940hqX.class);
            this.scanCommodityViewModel = c1223940hqX;
            if (c1223940hqX != null && (mutableLiveData = c1223940hqX.d) != null) {
                mutableLiveData.observe(getViewLifecycleOwner(), new C1653906Sw(new ALambdaS910S0100000_26(this, 53)));
            }
            C1224140hqr c1224140hqr = this.commodityIntentModel;
            if (c1224140hqr != null && (str = c1224140hqr.LJII) != null && StringExtKt.isNotNullOrEmpty(str)) {
                return;
            }
            C1223940hqX c1223940hqX2 = this.scanCommodityViewModel;
            if (c1223940hqX2 != null && (qLiveData3 = c1223940hqX2.a) != null) {
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                qLiveData3.observe(viewLifecycleOwner, this.pendantObserver);
            }
            C1223940hqX c1223940hqX3 = this.scanCommodityViewModel;
            if (c1223940hqX3 != null && (qLiveData2 = c1223940hqX3.b) != null) {
                LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                qLiveData2.observe(viewLifecycleOwner2, this.loadAlbumObserver);
            }
            C1223940hqX c1223940hqX4 = this.scanCommodityViewModel;
            if (c1223940hqX4 != null && (qLiveData = c1223940hqX4.c) != null) {
                LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                qLiveData.observe(viewLifecycleOwner3, this.takePhotoObserver);
            }
            getData();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b A[PHI: r2
      0x007b: PHI (r2v6 java.lang.String) = (r2v4 java.lang.String), (r2v7 java.lang.String) binds: [B:19:0x004c, B:23:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initArguments() {
        /*
            r10 = this;
            androidx.fragment.app.FragmentActivity r2 = r10.getActivity()
            android.os.Bundle r1 = r10.getArguments()
            X.0hAD r0 = com.ss.android.ugc.aweme.search.vision.ScanPageParams.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.search.vision.ScanPageParams r2 = X.C1197700hAD.LIZ(r2)
            r9 = 0
            if (r2 == 0) goto L86
            java.lang.String r4 = r2.getPhotoSearchPreviousPage()
        L18:
            if (r1 == 0) goto L84
            java.lang.String r0 = "enter_from_second"
            java.lang.String r3 = r1.getString(r0)
        L20:
            boolean r0 = X.C1146530fpg.LIZIZ(r3)
            if (r0 == 0) goto L2c
            if (r2 == 0) goto L82
            java.lang.String r3 = r2.getEnterFromSecond()
        L2c:
            if (r1 == 0) goto L80
            java.lang.String r0 = "search_from"
            java.lang.String r2 = r1.getString(r0)
        L34:
            java.util.List<java.lang.String> r0 = X.C1164060gHx.LIZIZ
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r2)
            if (r0 != 0) goto L4c
            java.lang.String r0 = "search_store"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L4c
            if (r1 == 0) goto L7a
            java.lang.String r0 = "previous_page"
            java.lang.String r2 = r1.getString(r0)
        L4c:
            if (r1 == 0) goto L7b
            java.lang.String r0 = "ecom_scene_id"
            java.lang.String r5 = r1.getString(r0)
            java.lang.String r0 = "search_entrance"
            java.lang.String r6 = r1.getString(r0)
            java.lang.String r0 = "client_engine_extra"
            java.lang.String r7 = r1.getString(r0)
            java.lang.String r0 = "hide_scan_page_when_search"
            java.lang.String r8 = r1.getString(r0)
            java.lang.String r0 = "open_url"
            java.lang.String r9 = r1.getString(r0)
        L6c:
            X.0hqr r1 = new X.0hqr
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.commodityIntentModel = r1
            com.ss.android.ugc.aweme.discover.commodity.mob.PhotoSearchPageMobEvent.LIZ = r2
            com.ss.android.ugc.aweme.discover.commodity.mob.PhotoSearchPageMobEvent.LIZIZ = r3
            com.ss.android.ugc.aweme.discover.commodity.mob.PhotoSearchPageMobEvent.LIZJ = r4
            return
        L7a:
            r2 = r9
        L7b:
            r5 = r9
            r6 = r9
            r7 = r9
            r8 = r9
            goto L6c
        L80:
            r2 = r9
            goto L34
        L82:
            r3 = r9
            goto L2c
        L84:
            r3 = r9
            goto L20
        L86:
            r4 = r9
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityNewFragment.initArguments():void");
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
            C1197950hAc.LIZ(1000L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS910S0100000_26(this, 52));
        }
        initExtendAlbum(CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewFindViewWithTag}));
    }

    private final void initViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FrameLayout frameLayout;
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FrameLayout frameLayout2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TextPaint paint;
        DmtTextView dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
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
            C1197950hAc.LIZ(1000L, view14, new ALambdaS910S0100000_26(this, 54));
        }
        View view15 = this.mAlbumView;
        if (view15 != null) {
            C1197950hAc.LIZ(1000L, view15, new ALambdaS910S0100000_26(this, 55));
        }
        View view16 = this.mTakePicView;
        if (view16 != null) {
            C1197950hAc.LIZ(1000L, view16, new ALambdaS910S0100000_26(this, 56));
        }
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
        return new C1224230hr0() { // from class: X.0hqp
            @Override // X.C1224230hr0, com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter
            public final void onActivityResult(int i, int i2, Intent intent) {
                super.onActivityResult(i, i2, intent);
                if (i == 10007) {
                    ScanCommodityNewFragment scanCommodityNewFragment = this.LIZ;
                    scanCommodityNewFragment.mIsExitAfterSearch = true;
                    if (i2 == 100017) {
                        scanCommodityNewFragment.mEnterScanCommodityMethod = "switch_from_cancel";
                        if (scanCommodityNewFragment.scanCommodityViewModel != null) {
                            C1223940hqX.al1("switch_from_cancel", scanCommodityNewFragment.isCameraAuthorized(), this.LIZ.isAlbumAuthorized());
                            return;
                        }
                        return;
                    }
                    scanCommodityNewFragment.mEnterScanCommodityMethod = "close_result_page";
                    if (scanCommodityNewFragment.scanCommodityViewModel == null) {
                        return;
                    }
                    C1223940hqX.al1("close_result_page", scanCommodityNewFragment.isCameraAuthorized(), this.LIZ.isAlbumAuthorized());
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
            this.activityLifecycleCallback = new Application.ActivityLifecycleCallbacks(activity) { // from class: X.0hqi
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
        onPicSelected(str, "choose_album", "choose_album", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("album_photo_click", 1).getInt("photo_position", -1));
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
            extendAlbumViewV22.setOnItemClickListener(new InterfaceC1220280hkd() { // from class: X.0hqo
                @Override // X.InterfaceC1220280hkd
                public final void LIZ(int i, MediaModel mediaModel) throws JSONException {
                    if (this.LIZ.isAdded() && mediaModel != null) {
                        ScanCommodityNewFragment scanCommodityNewFragment = this.LIZ;
                        scanCommodityNewFragment.mAlbumType = "extend_panel";
                        scanCommodityNewFragment.onPicSelected(mediaModel.getFileLocalUriPath(), "choose_album", "choose_album_extend", i);
                    }
                }
            });
        }
        ExtendAlbumViewV2 extendAlbumViewV23 = this.extendAlbumViewV2;
        if (extendAlbumViewV23 != null) {
            extendAlbumViewV23.setOnMoreBtnClickListener(new ACListenerS41S0100000_3(this, 309));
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

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        String str;
        super.onActivityCreated(bundle);
        initArguments();
        initViewModel();
        initViews();
        if (getUserVisibleHint() && this.mIsFirstVisible) {
            Bundle arguments = getArguments();
            if (arguments != null && arguments.containsKey("isFromCommodityFragment")) {
                str = "switch_from_code";
            } else {
                str = "auto";
            }
            this.mEnterScanCommodityMethod = str;
            if (this.scanCommodityViewModel != null) {
                C1223940hqX.al1(str, isCameraAuthorized(), isAlbumAuthorized());
            }
        }
        initExAlbumAndAutoScan();
    }

    public final void pageClickMobEvent(String btnName) {
        String str;
        String str2;
        if (this.scanCommodityViewModel != null) {
            String str3 = this.mEnterScanCommodityMethod;
            boolean zIsCameraAuthorized = isCameraAuthorized();
            boolean zIsAlbumAuthorized = isAlbumAuthorized();
            boolean z = this.mIsExitAfterSearch;
            Intrinsics.checkNotNullParameter(btnName, "btnName");
            String str4 = ProfileManager.VERSION;
            if (!zIsCameraAuthorized) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            if (!zIsAlbumAuthorized) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            if (!z) {
                str4 = "0";
            }
            PhotoSearchPageMobEvent.LIZ(btnName, str3, str, str2, str4);
        }
    }

    private final boolean needInterceptor(String str) throws Throwable {
        String str2;
        byte[] bArrLIZJ;
        Context applicationContext;
        C1224140hqr c1224140hqr = this.commodityIntentModel;
        if (c1224140hqr != null && (str2 = c1224140hqr.LJII) != null) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.vis.sca13", "neeint5", "java/lang/Exception", ProfileManager.VERSION);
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityNewFragment.setUserVisibleHint(boolean):void");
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
        String str;
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        FrameLayout frameLayout = this.floatPendantContainer;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
        JSONObject jSONObject = new JSONObject();
        C1224140hqr c1224140hqr = this.commodityIntentModel;
        if (c1224140hqr != null) {
            str = c1224140hqr.LIZ;
        } else {
            str = null;
        }
        jSONObject.put("enter_from", str);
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
        String str;
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        FrameLayout frameLayout = this.guideContainer;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
        JSONObject jSONObject = new JSONObject();
        C1224140hqr c1224140hqr = this.commodityIntentModel;
        String str2 = null;
        if (c1224140hqr != null) {
            str = c1224140hqr.LIZ;
        } else {
            str = null;
        }
        jSONObject.put("enter_from", str);
        C1224140hqr c1224140hqr2 = this.commodityIntentModel;
        if (c1224140hqr2 != null) {
            str2 = c1224140hqr2.LIZIZ;
        }
        jSONObject.put("enter_from_second", str2);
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

    /* JADX WARN: Removed duplicated region for block: B:40:0x008d A[PHI: r1
      0x008d: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:39:0x008b, B:37:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initExtendAlbum(java.util.List<? extends android.view.View> r7) {
        /*
            r6 = this;
            boolean r0 = r6.isCameraAuthorized()
            if (r0 == 0) goto L98
            boolean r0 = r6.isAlbumAuthorized()
            r4 = 1
            if (r0 != r4) goto L98
            android.view.View r1 = r6.getView()
            r5 = 0
            if (r1 == 0) goto L32
            r0 = 2131376132(0x7f0a3804, float:1.8372431E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView r0 = (com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView) r0
        L1d:
            r6.mExtendAlbumView = r0
            boolean r0 = X.C1198550hBa.LIZIZ()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView r1 = r6.mExtendAlbumView
            if (r1 == 0) goto L2e
            r0 = 8
            r1.setVisibility(r0)
        L2e:
            r6.initExtendAlbumV2(r7)
            return
        L32:
            r0 = r5
            goto L1d
        L34:
            com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView r0 = r6.mExtendAlbumView
            r2 = 0
            if (r0 == 0) goto L3c
            r0.setVisibility(r2)
        L3c:
            com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView r3 = r6.mExtendAlbumView
            if (r3 == 0) goto L98
            X.0hqc r0 = new X.0hqc
            r0.<init>()
            r3.setHideListener(r0)
            X.0hqn r0 = new X.0hqn
            r0.<init>()
            r3.setOnItemClickListener(r0)
            r3.setAnimSetView(r7)
            android.os.Bundle r0 = r6.getArguments()
            java.lang.String r1 = "exAlbumShowed"
            if (r0 == 0) goto L63
            boolean r0 = r0.getBoolean(r1, r2)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
        L63:
            boolean r0 = r6.getUserVisibleHint()
            if (r0 == 0) goto L98
            boolean r0 = r6.mIsFirstVisible
            if (r0 == 0) goto L98
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L98
            r6.mIsFirstVisible = r2
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L80
            r0.putBoolean(r1, r4)
        L80:
            X.0hqr r0 = r6.commodityIntentModel
            java.lang.String r2 = ""
            if (r0 == 0) goto L8a
            java.lang.String r1 = r0.LIZJ
            if (r1 != 0) goto L8d
        L8a:
            r1 = r2
            if (r0 == 0) goto L92
        L8d:
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L92
            r2 = r0
        L92:
            com.ss.android.ugc.aweme.discover.commodity.mob.ExtendAlbumMobEvent.LIZIZ(r1, r2)
            r3.LIZLLL()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityNewFragment.initExtendAlbum(java.util.List):void");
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
        if (this.scanCommodityViewModel == null) {
            return;
        }
        C1223940hqX.al1("switch_from_code", isCameraAuthorized(), isAlbumAuthorized());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3001, viewGroup, false);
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
        TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0hqx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                animatorSet2.start();
            }
        }, jLJII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [T, org.json.JSONObject] */
    private final void openPhotoSearchActivity(String str, String str2, String str3) throws JSONException {
        FragmentActivity activity;
        String str4;
        String str5;
        String str6;
        String str7;
        int iLIZ;
        String stringExtra;
        String str8;
        if (!isLocalPicExist(str)) {
            DmtToast.makeNeutralToast(getActivity(), "加载图片失败，请重试！").show();
            return;
        }
        Context context = getContext();
        String str9 = null;
        if (context == null || context.getPackageName() == null || (activity = getActivity()) == null || needInterceptor(str)) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1224140hqr c1224140hqr = this.commodityIntentModel;
        if (c1224140hqr != null && (str8 = c1224140hqr.LIZLLL) != null) {
            ?? jSONObject = new JSONObject();
            jSONObject.put("ecom_scene_id", str8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.vis.sca13", "opphseaac", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        smartRouteBuildRoute.withParam("photo_search_type_detail", str3);
        C1224140hqr c1224140hqr2 = this.commodityIntentModel;
        if (c1224140hqr2 != null) {
            str4 = c1224140hqr2.LIZ;
        } else {
            str4 = null;
        }
        smartRouteBuildRoute.withParam("enter_from", str4);
        C1224140hqr c1224140hqr3 = this.commodityIntentModel;
        if (c1224140hqr3 != null) {
            str5 = c1224140hqr3.LIZIZ;
        } else {
            str5 = null;
        }
        smartRouteBuildRoute.withParam("enter_from_second", str5);
        C1224140hqr c1224140hqr4 = this.commodityIntentModel;
        if (c1224140hqr4 != null) {
            str6 = c1224140hqr4.LJ;
        } else {
            str6 = null;
        }
        smartRouteBuildRoute.withParam("search_entrance", str6);
        C1224140hqr c1224140hqr5 = this.commodityIntentModel;
        if (c1224140hqr5 != null) {
            str7 = c1224140hqr5.LJFF;
        } else {
            str7 = null;
        }
        smartRouteBuildRoute.withParam("client_engine_extra", str7);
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
            C1224140hqr c1224140hqr6 = this.commodityIntentModel;
            if (c1224140hqr6 != null) {
                str9 = c1224140hqr6.LJI;
            }
            if (Intrinsics.areEqual(str9, ProfileManager.VERSION)) {
                finishPage(activity);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020 A[PHI: r1
      0x0020: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:13:0x001e, B:11:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPicSelected(java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7) throws org.json.JSONException {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "choose_album"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L2a
            java.lang.String r0 = r3.mAlbumType
            int r0 = r0.length()
            if (r0 <= 0) goto L2a
            X.0hqr r0 = r3.commodityIntentModel
            java.lang.String r2 = ""
            if (r0 == 0) goto L1d
            java.lang.String r1 = r0.LIZJ
            if (r1 != 0) goto L20
        L1d:
            r1 = r2
            if (r0 == 0) goto L25
        L20:
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L25
            r2 = r0
        L25:
            java.lang.String r0 = r3.mAlbumType
            com.ss.android.ugc.aweme.discover.commodity.mob.ExtendAlbumMobEvent.LIZ(r7, r1, r2, r0)
        L2a:
            X.0hqX r0 = r3.scanCommodityViewModel
            if (r0 == 0) goto L31
            X.C1223940hqX.Yk1(r3)
        L31:
            r3.openPhotoSearchActivity(r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityNewFragment.onPicSelected(java.lang.String, java.lang.String, java.lang.String, int):void");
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

    public static /* synthetic */ void openPhotoSearchActivity$default(ScanCommodityNewFragment scanCommodityNewFragment, String str, String str2, String str3, int i, Object obj) throws JSONException {
        if ((i & 4) != 0) {
            str3 = "";
        }
        scanCommodityNewFragment.openPhotoSearchActivity(str, str2, str3);
    }
}
