package com.ss.android.ugc.aweme.school.select.ui;

import X.C0L2B;
import X.C108Q;
import X.C1380705Lu;
import X.C16NG;
import X.C16NH;
import X.C16NM;
import X.C296280Bcd;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS0S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.select.biz.SelectSchoolModel;
import com.ss.android.ugc.aweme.school.select.ui.SelectSchoolFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SelectSchoolFragment extends AmeBaseFragment implements C108Q {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11985m = 0;
    public EditText c;
    public View d;
    public View e;
    public RecyclerView f;
    public DmtStatusView g;
    public boolean h;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 518));
    public final C16NG k = new C16NG();
    public final C16NH l = new InterfaceC1512505pI() { // from class: X.16NH
        @Override // X.InterfaceC1512505pI
        public final void loadMore() {
            Editable text;
            this.a.uV().showLoadMoreLoading();
            SelectSchoolFragment selectSchoolFragment = this.a;
            C16NG c16ng = selectSchoolFragment.k;
            EditText editText = selectSchoolFragment.c;
            if (editText != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            String strValueOf = String.valueOf(text);
            SelectSchoolModel selectSchoolModel = c16ng.a;
            if (!selectSchoolModel.LIZJ) {
                selectSchoolModel.LIZIZ = 2;
                selectSchoolModel.LIZIZ(strValueOf);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/school/select/ui/SelectSchoolFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelectSchoolFragment";
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
    }

    public final C1380705Lu uV() {
        return (C1380705Lu) this.j.getValue();
    }

    public final void xV() {
        Editable text;
        DmtStatusView dmtStatusView;
        uV().resetLoadMoreState();
        uV().o = this.l;
        C16NG c16ng = this.k;
        EditText editText = this.c;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        if (C16NG.LIZJ(c16ng, String.valueOf(text))) {
            DmtStatusView dmtStatusView2 = this.g;
            if ((dmtStatusView2 != null && dmtStatusView2.isLoading()) || (dmtStatusView = this.g) == null) {
                return;
            }
            dmtStatusView.showLoading();
        }
    }

    public final void vV() {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (!companion.isLocationServiceEnabled()) {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 613);
                return;
            }
            return;
        }
        if (!companion.isLocationPermissionsGranted()) {
            AwemePermissionUtils.LIZJ(getActivity(), 1001, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new C0L2B() { // from class: X.16NK
                @Override // X.C0L2B
                public final void onPermissionGranted() {
                    SelectSchoolFragment.wV(this.LIZ);
                }

                @Override // X.C0L2B
                public final void onPermissionDenied() {
                    FragmentActivity activity2 = this.LIZ.getActivity();
                    if (activity2 == null) {
                        return;
                    }
                    boolean zShouldShowRequestPermissionRationale = ActivityCompat.shouldShowRequestPermissionRationale(activity2, "android.permission.ACCESS_FINE_LOCATION");
                    boolean zShouldShowRequestPermissionRationale2 = ActivityCompat.shouldShowRequestPermissionRationale(activity2, "android.permission.ACCESS_COARSE_LOCATION");
                    if (!zShouldShowRequestPermissionRationale && !zShouldShowRequestPermissionRationale2) {
                        FactoryPermissionUtils.openSettingActivity(activity2);
                    }
                }
            });
        } else {
            if (!companion.isLocationEnabled()) {
                return;
            }
            wV(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            z = arguments.getBoolean("can_set_self_school", false);
        }
        this.h = z;
    }

    public static boolean wV(final SelectSchoolFragment selectSchoolFragment) {
        DmtStatusView dmtStatusView;
        selectSchoolFragment.getClass();
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (!companion.isLocationEnabled()) {
            return false;
        }
        SimpleLocationHelper instance = companion.getINSTANCE();
        TokenCert.Companion companion2 = TokenCert.Companion;
        LocationResult locationFromCache = instance.getLocationFromCache(companion2.with("bpea-school_daily_change_school_cache"));
        final boolean z = true;
        if (locationFromCache != null) {
            selectSchoolFragment.k.LJ(locationFromCache.getLatitude(), locationFromCache.getLongitude());
            selectSchoolFragment.xV();
        } else {
            DmtStatusView dmtStatusView2 = selectSchoolFragment.g;
            if ((dmtStatusView2 == null || !dmtStatusView2.isLoading()) && (dmtStatusView = selectSchoolFragment.g) != null) {
                dmtStatusView.showLoading();
            }
            companion.getINSTANCE().tryToLocate(companion2.with("bpea-school_daily_change_school"), new LocationCallback() { // from class: X.16NJ
                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationError(LocationException locationException) {
                    Intrinsics.checkNotNullParameter(locationException, "locationException");
                    LocationCallback.DefaultImpls.onLocationError(this, locationException);
                    DmtStatusView dmtStatusView3 = this.a.g;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.reset();
                    }
                }

                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationSuccess(LocationResult locationResult) {
                    double latitude;
                    C16NG c16ng = this.a.k;
                    double longitude = 0.0d;
                    if (locationResult != null) {
                        latitude = locationResult.getLatitude();
                        longitude = locationResult.getLongitude();
                    } else {
                        latitude = 0.0d;
                    }
                    c16ng.LJ(latitude, longitude);
                    if (z) {
                        this.a.xV();
                    }
                }
            });
        }
        return true;
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        String msg = String.valueOf(exc);
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--school-->>");
        sb.append("SelectSchoolFragment");
        ALog.i(StringBuilderCache.release(sb), msg);
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f11bc2f, 0).show();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        this.c = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwn);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ljf);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wly);
        this.g = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y0f);
        View view2 = this.e;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3655));
        }
        View view3 = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d45a4, (ViewGroup) null);
        View viewInflate2 = getLayoutInflater().inflate(R.layout.__res_0x7f0d45a5, (ViewGroup) null);
        if (viewInflate2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._3n__res_0x7f0ac09a);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3659));
            }
            view3 = viewInflate2;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(viewInflate);
        builderCreateDefaultBuilder.setErrorView(view3);
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.g;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        C1380705Lu c1380705LuUV = uV();
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 519);
        c1380705LuUV.getClass();
        c1380705LuUV.x = aLambdaS873S0100000_42;
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(uV());
            recyclerView.addOnScrollListener(new ASListenerS0S0100000_2(this, 9));
        }
        View view4 = this.d;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 3658));
        }
        EditText editText = this.c;
        if (editText != null) {
            editText.setHint("搜索更多校园");
            editText.addTextChangedListener(new TextWatcher() { // from class: X.16NL
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (TextUtils.isEmpty(editable)) {
                        View view5 = this.a.d;
                        if (view5 != null) {
                            view5.setVisibility(4);
                        }
                    } else {
                        View view6 = this.a.d;
                        if (view6 != null) {
                            view6.setVisibility(0);
                        }
                    }
                    this.a.xV();
                }
            });
        }
        C16NG c16ng = this.k;
        C16NM c16nm = new C16NM() { // from class: X.16NI
            @Override // X.C16NM
            public final void onError() {
                RecyclerView recyclerView2 = this.LIZ.f;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(4);
                }
                DmtStatusView dmtStatusView3 = this.LIZ.g;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.showError();
                }
            }

            @Override // X.C16NM
            public final void LIZIZ(List<? extends InterfaceC1381205Lz> list, boolean z) {
                SelectSchoolFragment selectSchoolFragment = this.LIZ;
                if (!z) {
                    selectSchoolFragment.uV().LLLLLLLLLL();
                    selectSchoolFragment.uV().o = null;
                } else {
                    selectSchoolFragment.uV().resetLoadMoreState();
                }
                RecyclerView recyclerView2 = this.LIZ.f;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                this.LIZ.uV().addData(list);
            }

            @Override // X.C16NM
            public final void LIZLLL(List<? extends InterfaceC1381205Lz> list, boolean z) {
                SelectSchoolFragment selectSchoolFragment = this.LIZ;
                if (!z) {
                    selectSchoolFragment.uV().LLLLLLLLLL();
                    selectSchoolFragment.uV().o = null;
                } else {
                    selectSchoolFragment.uV().resetLoadMoreState();
                }
                RecyclerView recyclerView2 = this.LIZ.f;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                this.LIZ.uV().setData(list);
                if (C410370FwG.LIZ(list)) {
                    DmtStatusView dmtStatusView3 = this.LIZ.g;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.showEmpty();
                    }
                } else {
                    DmtStatusView dmtStatusView4 = this.LIZ.g;
                    if (dmtStatusView4 != null) {
                        dmtStatusView4.reset();
                    }
                }
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (next instanceof C16NN) {
                            if (next != null) {
                                this.LIZ.uV().LLLLLIL("");
                                return;
                            }
                        }
                    }
                }
                this.LIZ.uV().LLLLLIL("暂时没有更多了");
            }
        };
        c16ng.getClass();
        c16ng.c = c16nm;
        if (!wV(this)) {
            xV();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4587, viewGroup, false);
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        AccountProxyService.userService().queryUser("CollegeSelectGuideBottomSheetDialogFragment_onUserUpdateSuccess");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            curUser.getSchoolId();
        }
        EventBusWrapper.post(new C296280Bcd());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
