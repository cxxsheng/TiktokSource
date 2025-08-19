package com.ss.android.ugc.aweme.qrcode.view;

import X.AbstractC20719615vj;
import X.C0X1W;
import X.C1224160hqt;
import X.C1224460hrN;
import X.C1HKV;
import X.C1HLF;
import X.C1HLK;
import X.C1HLN;
import X.C20717015vJ;
import X.C207616165z;
import X.C21327618Rr;
import X.C2343821Gi9;
import X.C2358181HCr;
import X.C2360181HKj;
import X.C459680Htb;
import X.C831770WdI;
import X.C834310WhO;
import X.InterfaceC20719915vm;
import X.InterfaceC2201201Ayh;
import X.InterfaceC539680KzL;
import Y.ACallableS437S0100000_51;
import android.animation.AnimatorSet;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.qrcode.data.BusinessInfoConfig;
import com.ss.android.ugc.aweme.qrcode.ecom.view.PermissionGuideView;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.model.ScanGuideInfo;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure;
import com.ss.android.ugc.aweme.qrcode.view.QRCodeBottomFunctionView;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS131S1200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class ScanFragment extends C2358181HCr implements InterfaceC539680KzL, IScanFragmentView {
    public static final /* synthetic */ int E = 0;
    public boolean A;
    public long B;
    public PermissionGuideView C;
    public C207616165z c;
    public IScanPresenter d;
    public boolean e;
    public boolean f;
    public String g;
    public C2343821Gi9 h;
    public InterfaceC2201201Ayh j;
    public MediaScanConfigure k;
    public AbstractScanFragment l;
    public ScanViewPager o;
    public ScanTabLayout p;
    public ScanSurfaceView q;
    public DmtTextView r;
    public ScanLineView s;

    /* renamed from: t, reason: collision with root package name */
    public LoadingDialog f11934t;
    public QRCodeBottomFunctionView u;
    public QRCodeBottomFunctionView v;
    public boolean x;
    public String y;
    public String z;

    /* renamed from: m, reason: collision with root package name */
    public final List<AbstractScanFragment> f11933m = new ArrayList();
    public final C1HLF n = new ViewPager.OnPageChangeListener() { // from class: X.1HLF
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            String fragmentTag;
            ScanSurfaceView scanSurfaceView;
            AbstractScanFragment abstractScanFragment = (AbstractScanFragment) CollectionsKt___CollectionsKt.getOrNull(this.a.f11933m, i);
            if (abstractScanFragment == null || (fragmentTag = abstractScanFragment.getFragmentTag()) == null) {
                fragmentTag = "";
            }
            Iterator it = ((ArrayList) this.a.f11933m).iterator();
            while (it.hasNext()) {
                ((AbstractScanFragment) it.next()).onFragmentSelected(i, fragmentTag);
            }
            this.a.BV(i, false);
            ScanSurfaceView scanSurfaceView2 = this.a.q;
            if ((scanSurfaceView2 == null || scanSurfaceView2.getMCameraPosition() != 0) && (scanSurfaceView = this.a.q) != null) {
                scanSurfaceView.LJII(0);
            }
            this.a.uV();
            this.a.AV();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            if (i < 1) {
                QRCodeBottomFunctionView qRCodeBottomFunctionView = this.a.u;
                if (qRCodeBottomFunctionView != null) {
                    qRCodeBottomFunctionView.setAlpha(1 - f);
                }
                QRCodeBottomFunctionView qRCodeBottomFunctionView2 = this.a.v;
                if (qRCodeBottomFunctionView2 != null) {
                    qRCodeBottomFunctionView2.setAlpha(1 - f);
                }
            }
        }
    };
    public boolean w = true;
    public final C1HLK D = new C1HLK(this);

    @Override // X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/view/ScanFragment";
    }

    @Override // X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ScanFragment";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void mq(boolean z) {
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final ScanSurfaceView rJ() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void LLLJL() {
        C0X1W.LIZ(this.f11934t);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void TK() {
        ScanLineView scanLineView = this.s;
        if (scanLineView != null) {
            scanLineView.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView, com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void startScan() {
        ScanSurfaceView scanSurfaceView = this.q;
        if (scanSurfaceView != null) {
            scanSurfaceView.LJIIJ();
        }
    }

    public final void xV() {
        this.B = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void YU() {
        ThreadUtils.LIZJ(4000L, new Runnable() { // from class: X.1HLC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IQRCodeScanner iQRCodeScanner;
                this.a.getClass();
                C2360181HKj.LIZJ(false);
                C2360181HKj.LIZ.storeBoolean(C2360181HKj.LIZJ, false);
                ScanSurfaceView scanSurfaceView = this.a.q;
                if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
                    iQRCodeScanner.enableCameraScan(true, 65536L);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void stopCamera() {
        ScanSurfaceView scanSurfaceView = this.q;
        if (scanSurfaceView != null) {
            Task.callInBackground(new ACallableS437S0100000_51(scanSurfaceView, 11));
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void vq() {
        C834310WhO c834310WhO;
        AnimatorSet animatorSet;
        ScanLineView scanLineView = this.s;
        if (scanLineView != null && (c834310WhO = scanLineView.e) != null && (animatorSet = c834310WhO.LIZ) != null) {
            animatorSet.cancel();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (this.f) {
            uV();
        }
        IScanPresenter iScanPresenter = this.d;
        if (iScanPresenter != null) {
            iScanPresenter.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        QrCodeScanImpl.LJIIL().LIZIZ();
        super.onResume();
        IScanPresenter iScanPresenter = this.d;
        if (iScanPresenter != null) {
            iScanPresenter.onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void showLoadingDialog() {
        LoadingDialog loadingDialog = this.f11934t;
        if (loadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog);
            loadingDialog.showLoading();
            return;
        }
        LoadingDialog loadingDialogShow = LoadingDialog.show(getContext(), "");
        this.f11934t = loadingDialogShow;
        if (loadingDialogShow == null) {
            return;
        }
        loadingDialogShow.setIndeterminate(false);
    }

    public final void AV() {
        IScanPresenter iScanPresenter = this.d;
        if (iScanPresenter != null) {
            iScanPresenter.start();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS935S0100000_51(this, 257));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBus.getDefault().unregister(this);
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.j;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.dismissProgressDialog();
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh2 = this.j;
        if (interfaceC2201201Ayh2 != null) {
            interfaceC2201201Ayh2.bindView(null);
        }
        ScanViewPager scanViewPager = this.o;
        if (scanViewPager != null) {
            scanViewPager.removeOnPageChangeListener(this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void refreshView() {
        if (((ArrayList) this.f11933m).size() <= 1) {
            ScanTabLayout scanTabLayout = this.p;
            if (scanTabLayout != null) {
                scanTabLayout.setVisibility(8);
            }
            C831770WdI.LJFF(getContext(), this.p);
            View view = getView();
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    public final void uV() {
        IQRCodeScanner iQRCodeScanner;
        ScanSurfaceView scanSurfaceView = this.q;
        if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
            iQRCodeScanner.closeLight();
        }
        this.f = false;
        DmtTextView dmtTextView = this.r;
        if (dmtTextView != null) {
            dmtTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(R.drawable.__res_0x7f0828cd), (Drawable) null, (Drawable) null);
        }
        DmtTextView dmtTextView2 = this.r;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(R.string.__res_0x7f115091);
        }
    }

    public final boolean wV() {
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
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void O4(ScanFrom scanFrom) {
        IScanView.DefaultImpls.setFinishScanFrom(this, scanFrom);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void chooseImage(int i) {
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.j;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.chooseImage(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void Kn(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IScanPresenter iScanPresenter = this.d;
        if (iScanPresenter != null) {
            iScanPresenter.onActivityResult(10007, -1, data);
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.j;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.onActivityResult(10007, -1, data);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void Ni(int i) {
        long j;
        if (i < 700 && TextUtils.equals(this.g, "qr_code_detail")) {
            j = 700;
        } else {
            j = i;
        }
        ScanSurfaceView scanSurfaceView = this.q;
        if (scanSurfaceView != null) {
            TimonTransmit.android_view_View_postDelayed(scanSurfaceView, new Runnable() { // from class: X.0hrE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null && !activity.isFinishing()) {
                        ScanFragment scanFragment = this.a;
                        scanFragment.A = true;
                        FragmentActivity activity2 = scanFragment.getActivity();
                        if (activity2 != null) {
                            activity2.onBackPressed();
                        }
                    }
                }
            }, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void Wz(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (getActivity() == null) {
            return;
        }
        startActivityForResult(intent, 10007);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            ScanSurfaceView scanSurfaceView = this.q;
            if (scanSurfaceView != null) {
                scanSurfaceView.closeCamera();
            }
            ScanSurfaceView scanSurfaceView2 = this.q;
            if (scanSurfaceView2 != null) {
                scanSurfaceView2.LJFF();
                return;
            }
            return;
        }
        C1HKV.LJ();
        C2360181HKj.LIZJ(false);
        C2360181HKj.LIZ.storeBoolean(C2360181HKj.LIZJ, false);
        ScanSurfaceView scanSurfaceView3 = this.q;
        if (scanSurfaceView3 != null) {
            scanSurfaceView3.LIZIZ(null);
        }
        ScanSurfaceView scanSurfaceView4 = this.q;
        if (scanSurfaceView4 != null) {
            scanSurfaceView4.LJI();
        }
        ScanSurfaceView scanSurfaceView5 = this.q;
        if (scanSurfaceView5 == null) {
            return;
        }
        scanSurfaceView5.LJIIJ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNetStateChangeEvent(C459680Htb c459680Htb) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (NetworkStateManager.getInstance().LIZ()) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xb_res_0x7f0ab56e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            AbstractScanFragment abstractScanFragment = this.l;
            if (abstractScanFragment != null) {
                abstractScanFragment.isNetworkAvailable(true);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1xb_res_0x7f0ab56e)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        AbstractScanFragment abstractScanFragment2 = this.l;
        if (abstractScanFragment2 == null) {
            return;
        }
        abstractScanFragment2.isNetworkAvailable(false);
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        ActivityResultCaller activityResultCaller = this.l;
        if (activityResultCaller instanceof InterfaceC539680KzL) {
            InterfaceC539680KzL interfaceC539680KzL = (InterfaceC539680KzL) activityResultCaller;
            if (interfaceC539680KzL != null) {
                interfaceC539680KzL.onChooseAvatarSuccess(str);
                return;
            }
            return;
        }
        if (str == null) {
            return;
        }
        C2360181HKj.LIZJ(false);
        C2360181HKj.LIZ.storeBoolean(C2360181HKj.LIZJ, false);
        showLoadingDialog();
        C2360181HKj.LIZLLL(true);
        if (C20717015vJ.LIZIZ()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InterfaceC20719915vm interfaceC20719915vm = (InterfaceC20719915vm) this.D.get();
            if (interfaceC20719915vm == null) {
                return;
            }
            interfaceC20719915vm.LIZIZ(str, C21327618Rr.LIZLLL(this.k), new ALambdaS131S1200000_51(objectRef, (Ref.ObjectRef<AbstractC20719615vj>) str, (String) this, (ScanFragment) 14));
            return;
        }
        ScanSurfaceView scanSurfaceView = this.q;
        if (scanSurfaceView == null) {
            return;
        }
        scanSurfaceView.LJIIIZ(str, scanSurfaceView.LIZJ(true));
    }

    public final void vV(ScanGuideInfo data) throws Resources.NotFoundException {
        int count;
        String string;
        ScanTabLayout scanTabLayout;
        ScanGuideInfo scanGuideInfo;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        ScanTabLayout scanTabLayout2 = this.p;
        int i2 = 0;
        if (scanTabLayout2 != null) {
            if (((ArrayList) this.f11933m).size() <= 1) {
                i = 8;
            } else {
                i = 0;
            }
            scanTabLayout2.setVisibility(i);
        }
        C831770WdI.LJ(getContext(), (UIUtils.getScreenWidth(getContext()) / 2) - ((int) FunctoolsKt.LIZJ(38)), this.p);
        C831770WdI.LJI(getContext(), this.p);
        C2343821Gi9 c2343821Gi9 = this.h;
        if (c2343821Gi9 != null) {
            count = c2343821Gi9.getCount();
        } else {
            count = 1;
        }
        int i3 = 0;
        while (true) {
            TabLayout.Tab tabAt = null;
            if (i3 >= count) {
                break;
            }
            AbstractScanFragment abstractScanFragment = (AbstractScanFragment) CollectionsKt___CollectionsKt.getOrNull(this.f11933m, i3);
            if (abstractScanFragment != null && (scanTabLayout = this.p) != null) {
                if (abstractScanFragment.needIcon()) {
                    scanGuideInfo = data;
                } else {
                    scanGuideInfo = null;
                }
                int tabName = abstractScanFragment.getTabName();
                ScanTabLayout scanTabLayout3 = this.p;
                if (scanTabLayout3 != null) {
                    tabAt = scanTabLayout3.getTabAt(i3);
                }
                scanTabLayout.LIZ(scanGuideInfo, tabName, tabAt);
            }
            i3++;
        }
        ScanTabLayout scanTabLayout4 = this.p;
        if (scanTabLayout4 != null) {
            scanTabLayout4.setSelectedTab(0);
        }
        ScanViewPager scanViewPager = this.o;
        if (scanViewPager != null) {
            scanViewPager.setCurrentItem(0);
        }
        this.l = (AbstractScanFragment) CollectionsKt___CollectionsKt.getOrNull(this.f11933m, 0);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("scan_type")) != null && this.w && (!((ArrayList) this.f11933m).isEmpty())) {
            Iterator it = ((ArrayList) this.f11933m).iterator();
            int i4 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i5 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (TextUtils.equals(string, ((AbstractScanFragment) next).getFragmentTag())) {
                    i4 = i2;
                }
                i2 = i5;
            }
            ScanTabLayout scanTabLayout5 = this.p;
            if (scanTabLayout5 != null) {
                scanTabLayout5.setSelectedTab(i4);
            }
            ScanViewPager scanViewPager2 = this.o;
            if (scanViewPager2 != null) {
                scanViewPager2.setCurrentItem(i4);
            }
            this.l = (AbstractScanFragment) CollectionsKt___CollectionsKt.getOrNull(this.f11933m, i4);
        }
        View view = getView();
        if (view != null) {
            view.requestLayout();
        }
    }

    public final void BV(int i, boolean z) {
        IScanPresenter scanPresenter;
        C1HLN c1hln;
        ScanLineView scanLineView;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener;
        if (i >= ((ArrayList) this.f11933m).size()) {
            return;
        }
        AbstractScanFragment abstractScanFragment = (AbstractScanFragment) ((ArrayList) this.f11933m).get(i);
        this.l = abstractScanFragment;
        IMessageCenter.Listener patternListener = null;
        if (abstractScanFragment != null) {
            scanPresenter = abstractScanFragment.getScanPresenter(getActivity());
        } else {
            scanPresenter = null;
        }
        this.d = scanPresenter;
        ScanSurfaceView scanSurfaceView = this.q;
        if (scanSurfaceView != null) {
            AbstractScanFragment abstractScanFragment2 = this.l;
            if (abstractScanFragment2 != null) {
                qRCodeListener = abstractScanFragment2.getQRCodeListener();
            } else {
                qRCodeListener = null;
            }
            AbstractScanFragment abstractScanFragment3 = this.l;
            if (abstractScanFragment3 != null) {
                patternListener = abstractScanFragment3.getPatternListener();
            }
            scanSurfaceView.LJIIIIZZ(qRCodeListener, patternListener);
        }
        AbstractScanFragment abstractScanFragment4 = this.l;
        if (abstractScanFragment4 == null || (c1hln = abstractScanFragment4.getPageConfig()) == null) {
            c1hln = new C1HLN(false, false, false, false);
        }
        if (c1hln.LIZLLL && (scanLineView = this.s) != null) {
            scanLineView.LJ();
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.j;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.bindView(this);
        }
        zV(this.u, c1hln.LIZ, z);
        zV(this.v, c1hln.LIZIZ, z);
        zV(this.r, c1hln.LIZJ, z);
        zV(this.s, c1hln.LIZLLL, z);
    }

    @Override // X.C2358181HCr
    public final void switchToFragment(String srcFragmentTag, String targetFragmentTag) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ScanSurfaceView scanSurfaceView;
        AbstractScanFragment abstractScanFragment;
        Intrinsics.checkNotNullParameter(srcFragmentTag, "srcFragmentTag");
        Intrinsics.checkNotNullParameter(targetFragmentTag, "targetFragmentTag");
        this.x = true;
        this.y = srcFragmentTag;
        this.z = targetFragmentTag;
        Iterator it = ((ArrayList) this.f11933m).iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((AbstractScanFragment) next).getFragmentTag(), srcFragmentTag)) {
                i2 = i;
            }
            i = i3;
        }
        Iterator it2 = ((ArrayList) BusinessInfoConfig.LJFF).iterator();
        while (it2.hasNext()) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(((C1224460hrN) it2.next()).LIZ).getConstructor(new Class[0]).newInstance(new Object[0]);
                if ((objNewInstance instanceof AbstractScanFragment) && (abstractScanFragment = (AbstractScanFragment) objNewInstance) != null && Intrinsics.areEqual(abstractScanFragment.getFragmentTag(), targetFragmentTag)) {
                    abstractScanFragment.setParentScanView(this);
                    abstractScanFragment.setArguments(getArguments());
                    ((ArrayList) this.f11933m).set(i2, abstractScanFragment);
                }
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.sca21", "swtfr", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
        }
        C2343821Gi9 c2343821Gi9 = this.h;
        if (c2343821Gi9 != null) {
            ScanViewPager scanViewPager = this.o;
            if (scanViewPager != null) {
                c2343821Gi9.LJJI(i2, scanViewPager);
            }
            c2343821Gi9.notifyDataSetChanged();
        }
        BV(i2, true);
        ScanSurfaceView scanSurfaceView2 = this.q;
        if ((scanSurfaceView2 == null || scanSurfaceView2.getMCameraPosition() != 0) && (scanSurfaceView = this.q) != null) {
            scanSurfaceView.LJII(0);
        }
        uV();
        AV();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0211  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.view.ScanFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12af, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        ScanSurfaceView scanSurfaceView;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 10007 && (scanSurfaceView = this.q) != null) {
            scanSurfaceView.LJI();
        }
        IScanPresenter iScanPresenter = this.d;
        if (iScanPresenter != null) {
            iScanPresenter.onActivityResult(i, i2, intent);
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.j;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void zV(View view, boolean z, boolean z2) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator interpolator;
        if (view != null) {
            if (z) {
                view.setVisibility(0);
                if (z2) {
                    view.setAlpha(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (interpolator = viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator())) != null) {
                        interpolator.start();
                        return;
                    }
                    return;
                }
                return;
            }
            view.setVisibility(8);
        }
    }
}
