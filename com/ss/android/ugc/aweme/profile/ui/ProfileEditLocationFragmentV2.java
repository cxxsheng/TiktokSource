package com.ss.android.ugc.aweme.profile.ui;

import O.O;
import X.C04B5;
import X.C0XMI;
import X.C0XMK;
import X.C0XMT;
import X.C1314404yR;
import X.C1327980kYL;
import X.C1327990kYM;
import X.C1328050kYS;
import X.C1FRZ;
import X.C400140Ffl;
import X.C851320XLb;
import X.C851370XLg;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.collection.RenamedLongSparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditLocationFragmentV2;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileEditLocationSideBar;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes22.dex */
public final class ProfileEditLocationFragmentV2 extends ProfileDetailEditFragment {
    public static final C1328050kYS Companion = new Object() { // from class: X.0kYS
    };
    public int currentRegionLevel;
    public ViewGroup locationListContainer;
    public ProfileEditLocationPresenter locationPresenter;
    public boolean mHideCurLocationItemIfNone;
    public boolean mHideDontSetLocationItem;
    public OnBackPressedCallback onBackPressed;
    public Function0<Unit> onLocationSelectFinish = AFLambdaS326S0000000_28.get$arr$(481);
    public SparseArray<Pair<RecyclerView, C1327990kYM>> recyclerViewList = new SparseArray<>();
    public ProfileEditLocationSideBar sideBar;
    public DmtStatusView statusView;
    public DuxTextTitleBar titleBar;

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileEditLocationFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEditLocationFragmentV2";
    }

    public final void initSideBar() {
        ProfileEditLocationSideBar profileEditLocationSideBar = this.sideBar;
        ProfileEditLocationPresenter profileEditLocationPresenter = null;
        if (profileEditLocationSideBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBar");
            profileEditLocationSideBar = null;
        }
        ProfileEditLocationPresenter profileEditLocationPresenter2 = this.locationPresenter;
        if (profileEditLocationPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
        } else {
            profileEditLocationPresenter = profileEditLocationPresenter2;
        }
        profileEditLocationSideBar.setItem(profileEditLocationPresenter.LJ(0));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ProfileEditLocationPresenter profileEditLocationPresenter = this.locationPresenter;
        if (profileEditLocationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
            profileEditLocationPresenter = null;
        }
        profileEditLocationPresenter.LJIIL();
        OnBackPressedCallback onBackPressedCallback = this.onBackPressed;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.remove();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ProfileEditLocationPresenter profileEditLocationPresenter = this.locationPresenter;
        if (profileEditLocationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
            profileEditLocationPresenter = null;
        }
        profileEditLocationPresenter.LJIILLIIL();
        showCurrentLocation();
    }

    private final String getBackgroundColorString() {
        Resources resources;
        try {
            Context context = getContext();
            if (context == null || (resources = context.getResources()) == null) {
                return null;
            }
            return O.C("#", Integer.toHexString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060004)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileEditLocationFragmentV2", "getBackgroundColorString", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void onBackPressed() {
        int i = this.currentRegionLevel;
        if (i <= 0) {
            dismissAllowingStateLoss();
            return;
        }
        this.currentRegionLevel = i - 1;
        ProfileEditLocationPresenter profileEditLocationPresenter = this.locationPresenter;
        if (profileEditLocationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
            profileEditLocationPresenter = null;
        }
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(profileEditLocationPresenter.LJIIIIZZ());
        showListDataWithLevel(this.currentRegionLevel, false);
    }

    private final void initLargeFontMode() {
        DuxTextTitleBar duxTextTitleBar = this.titleBar;
        DuxTextTitleBar duxTextTitleBar2 = null;
        if (duxTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar = null;
        }
        ImageView backBtn = duxTextTitleBar.getBackBtn();
        if (backBtn != null) {
            backBtn.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ProfileLargeFontModeUtil.LIZ.LIZLLL(40, backBtn);
        }
        DuxTextTitleBar duxTextTitleBar3 = this.titleBar;
        if (duxTextTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar3 = null;
        }
        TextView titleView = duxTextTitleBar3.getTitleView();
        if (titleView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            titleView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        }
        DuxTextTitleBar duxTextTitleBar4 = this.titleBar;
        if (duxTextTitleBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            duxTextTitleBar2 = duxTextTitleBar4;
        }
        TextView endText = duxTextTitleBar2.getEndText();
        if (endText != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            endText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
    }

    public final void showCurrentLocation() {
        C1327990kYM second;
        String currentLocation;
        C1327990kYM second2;
        ProfileEditLocationPresenter profileEditLocationPresenter = this.locationPresenter;
        if (profileEditLocationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
            profileEditLocationPresenter = null;
        }
        String strLIZJ = profileEditLocationPresenter.LIZJ();
        if (strLIZJ != null && !TextUtils.isEmpty(strLIZJ)) {
            Pair<RecyclerView, C1327990kYM> pair = this.recyclerViewList.get(0);
            if (pair != null && (second2 = pair.getSecond()) != null) {
                second2.a = true;
                second2.g = strLIZJ;
                return;
            }
            return;
        }
        Pair<RecyclerView, C1327990kYM> pair2 = this.recyclerViewList.get(0);
        if (pair2 == null || (second = pair2.getSecond()) == null) {
            return;
        }
        boolean z = true ^ this.mHideCurLocationItemIfNone;
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            currentLocation = getString(R.string.__res_0x7f117002);
        } else {
            currentLocation = getString(R.string.__res_0x7f117001);
        }
        Intrinsics.checkNotNull(currentLocation);
        Intrinsics.checkNotNullParameter(currentLocation, "currentLocation");
        second.a = z;
        if (!z) {
            return;
        }
        second.g = currentLocation;
    }

    private final void initPresenter() {
        boolean zExists;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ProfileEditLocationPresenter profileEditLocationPresenter = new ProfileEditLocationPresenter(fragmentActivityRequireActivity);
        profileEditLocationPresenter.LJIILL(this.onLocationSelectFinish);
        profileEditLocationPresenter.LJI().observe(getViewLifecycleOwner(), new C1314404yR(new ALambdaS912S0100000_28(this, 347)));
        profileEditLocationPresenter.LJFF().observe(getViewLifecycleOwner(), new C1314404yR(new ALambdaS912S0100000_28(this, 348)));
        profileEditLocationPresenter.LJIILLIIL();
        profileEditLocationPresenter.LJIIIZ();
        C1FRZ.LIZ.getClass();
        if (!GeckoUtils.checkIsExists("profile_city_list")) {
            zExists = false;
        } else {
            zExists = new File("profile/location_aweme_with_id_v2.json").exists();
        }
        DmtStatusView dmtStatusView = null;
        if (!zExists) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
            builder.LIZLLL(R.drawable.__res_0x7f0840bf);
            builder.title(R.string.__res_0x7f116dea);
            builder.desc(R.string.__res_0x7f116de8);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f117687, new ACListenerS16S0200000_2(this, profileEditLocationPresenter, 909));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView2 = this.statusView;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
            DmtStatusView dmtStatusView3 = this.statusView;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView3 = null;
            }
            dmtStatusView3.setVisibility(0);
            DmtStatusView dmtStatusView4 = this.statusView;
            if (dmtStatusView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView4;
            }
            dmtStatusView.showLoading();
        } else {
            DmtStatusView dmtStatusView5 = this.statusView;
            if (dmtStatusView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView5;
            }
            dmtStatusView.setVisibility(8);
        }
        profileEditLocationPresenter.LJIILLIIL();
        this.locationPresenter = profileEditLocationPresenter;
    }

    public final void initRecyclerView() {
        boolean z;
        ProfileEditLocationPresenter profileEditLocationPresenter = this.locationPresenter;
        if (profileEditLocationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
            profileEditLocationPresenter = null;
        }
        int iLJII = profileEditLocationPresenter.LJII();
        for (int i = 0; i < iLJII; i++) {
            if (i == 0 && !this.mHideCurLocationItemIfNone) {
                z = true;
            } else {
                z = false;
            }
            final C1327990kYM c1327990kYM = new C1327990kYM(z, new ACListenerS40S0100000_2(this, 3556), new ACListenerS40S0100000_2(this, 3557), new ACListenerS40S0100000_2(this, 3558));
            if (i == 0) {
                c1327990kYM.e = this.mHideDontSetLocationItem;
            }
            RecyclerView recyclerView = new RecyclerView(requireActivity());
            recyclerView.setOverScrollMode(2);
            recyclerView.setAdapter(c1327990kYM);
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(getActivity()));
            final C0XMT c0xmt = new C0XMT();
            C851320XLb c851320XLb = new C851320XLb();
            C851370XLg c851370XLg = new C851370XLg(c0xmt);
            final String backgroundColorString = getBackgroundColorString();
            recyclerView.addItemDecoration(new C0XMI(c1327990kYM, c0xmt, c851320XLb, c851370XLg, new C0XMK(c1327990kYM, c0xmt, backgroundColorString) { // from class: X.0XMS
                public final C0XMP LIZ;
                public final RenamedLongSparseArray<View> LIZIZ = new RenamedLongSparseArray<>();
                public final C0XML LIZJ;
                public final String LIZLLL;

                @Override // X.C0XMK
                public final void invalidate() {
                    this.LIZIZ.clear();
                }

                @Override // X.C0XMK
                public final View LIZ(RecyclerView recyclerView2, int i2) {
                    int iMakeMeasureSpec;
                    int iMakeMeasureSpec2;
                    long jLJIIJJI = this.LIZ.LJIIJJI(i2);
                    View view = this.LIZIZ.get(jLJIIJJI);
                    if (view == null) {
                        RecyclerView.ViewHolder viewHolderLLJLLL = this.LIZ.LLJLLL(recyclerView2);
                        this.LIZ.LJIJJ(i2, viewHolderLLJLLL);
                        view = viewHolderLLJLLL.itemView;
                        if (TextUtils.isEmpty(this.LIZLLL)) {
                            viewHolderLLJLLL.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView2.getContext(), R.color.BGPrimary));
                        } else {
                            viewHolderLLJLLL.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LIZLLL));
                        }
                        if (view.getLayoutParams() == null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-2, -2));
                        }
                        if (this.LIZJ.LIZIZ(recyclerView2) == 1) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView2.getWidth(), 1073741824);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView2.getHeight(), 0);
                        } else {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView2.getWidth(), 0);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView2.getHeight(), 1073741824);
                        }
                        view.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, recyclerView2.getPaddingLeft() + recyclerView2.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, recyclerView2.getPaddingTop() + recyclerView2.getPaddingBottom(), view.getLayoutParams().height));
                        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        this.LIZIZ.put(jLJIIJJI, view);
                    }
                    return view;
                }

                {
                    this.LIZ = c1327990kYM;
                    this.LIZJ = c0xmt;
                    this.LIZLLL = backgroundColorString;
                }
            }));
            ViewGroup viewGroup = this.locationListContainer;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationListContainer");
                viewGroup = null;
            }
            viewGroup.addView(recyclerView, 0, new FrameLayout.LayoutParams(-1, -1));
            this.recyclerViewList.put(i, new Pair<>(recyclerView, c1327990kYM));
        }
    }

    public final void setOnLocationSelectedListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onLocationSelectFinish = action;
    }

    public final void onDontSetYetClickListener(View view) {
        ProfileEditLocationPresenter profileEditLocationPresenter = this.locationPresenter;
        if (profileEditLocationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
            profileEditLocationPresenter = null;
        }
        profileEditLocationPresenter.LIZIZ(true);
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a4a);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mHideDontSetLocationItem = arguments.getBoolean("hide_dont_set_location_item", false);
            this.mHideCurLocationItemIfNone = arguments.getBoolean("hide_cur_location_item_if_none", false);
        }
    }

    public final void onCurrentLocationClickListener(View view) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("current_location_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileEditLocationFragmentV2", "com.ss.android.ugc.aweme.profile.ui.ProfileEditLocationFragmentV2", "onCurrentLocationClickListener", "(Landroid/view/View;)V", "0");
        ProfileEditLocationPresenter profileEditLocationPresenter = this.locationPresenter;
        if (profileEditLocationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
            profileEditLocationPresenter = null;
        }
        if (profileEditLocationPresenter.LJIIJJI()) {
            dismiss();
        }
    }

    public final void onItemClickListener(View view) {
        C1327980kYL c1327980kYL;
        Object tag = view.getTag();
        ProfileEditLocationPresenter profileEditLocationPresenter = null;
        if ((tag instanceof C1327980kYL) && (c1327980kYL = (C1327980kYL) tag) != null) {
            ProfileEditLocationPresenter profileEditLocationPresenter2 = this.locationPresenter;
            if (profileEditLocationPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
                profileEditLocationPresenter2 = null;
            }
            profileEditLocationPresenter2.LJIIIIZZ().add(c1327980kYL);
            if (c1327980kYL.LIZ() != null && (!r0.isEmpty())) {
                int i = this.currentRegionLevel + 1;
                this.currentRegionLevel = i;
                showListDataWithLevel$default(this, i, false, 2, null);
            } else {
                ProfileEditLocationPresenter profileEditLocationPresenter3 = this.locationPresenter;
                if (profileEditLocationPresenter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
                } else {
                    profileEditLocationPresenter = profileEditLocationPresenter3;
                }
                profileEditLocationPresenter.LIZIZ(false);
                dismiss();
            }
        }
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextTitleBar duxTextTitleBar = (DuxTextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.titleBar = duxTextTitleBar;
        DuxTextTitleBar duxTextTitleBar2 = null;
        if (duxTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar = null;
        }
        duxTextTitleBar.getEndText().setImportantForAccessibility(2);
        DuxTextTitleBar duxTextTitleBar3 = this.titleBar;
        if (duxTextTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar3 = null;
        }
        duxTextTitleBar3.setTitle(getString(R.string.__res_0x7f117a88));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.statusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.locationListContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yau);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ProfileEditLocationSideBar profileEditLocationSideBar = (ProfileEditLocationSideBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.sideBar = profileEditLocationSideBar;
        if (profileEditLocationSideBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBar");
            profileEditLocationSideBar = null;
        }
        profileEditLocationSideBar.setOnSelectListener(new C04B5() { // from class: X.0kYQ
            @Override // X.C04B5
            public final void LIZ(String item) {
                LinearLayoutManager linearLayoutManager;
                int i;
                Character chFirstOrNull;
                char cCharValue;
                int size;
                Intrinsics.checkNotNullParameter(item, "item");
                ProfileEditLocationFragmentV2 profileEditLocationFragmentV2 = this.LIZ;
                Pair<RecyclerView, C1327990kYM> pair = profileEditLocationFragmentV2.recyclerViewList.get(profileEditLocationFragmentV2.currentRegionLevel);
                if (pair != null) {
                    RecyclerView.LayoutManager layoutManager = pair.getFirst().getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        C1327990kYM second = pair.getSecond();
                        second.getClass();
                        if (!second.f.isEmpty() && (chFirstOrNull = StringsKt___StringsKt.firstOrNull(item)) != null && 'A' <= (cCharValue = chFirstOrNull.charValue()) && cCharValue < '[') {
                            Iterator<T> it = second.f.iterator();
                            i = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                C400140Ffl c400140Ffl = (C400140Ffl) it.next();
                                if (Intrinsics.areEqual(item, c400140Ffl.LIZIZ())) {
                                    i++;
                                    break;
                                }
                                List<C1327980kYL> listLIZ = c400140Ffl.LIZ();
                                if (listLIZ != null) {
                                    size = listLIZ.size();
                                } else {
                                    size = 0;
                                }
                                i += size;
                            }
                        } else {
                            i = 0;
                        }
                        linearLayoutManager.scrollToPositionWithOffset(i, 0);
                    }
                }
            }
        });
        DuxTextTitleBar duxTextTitleBar4 = this.titleBar;
        if (duxTextTitleBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            duxTextTitleBar2 = duxTextTitleBar4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextTitleBar2.getBackBtn(), new ACListenerS40S0100000_2(this, 3559));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04sK
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent.getAction() == 1) {
                        this.a.onBackPressed();
                        return true;
                    }
                    return false;
                }
            });
        }
        initLargeFontMode();
    }

    private final void showListDataWithLevel(int i, boolean z) {
        Pair<RecyclerView, C1327990kYM> pair;
        LinearLayoutManager linearLayoutManager;
        C1327990kYM second;
        int i2;
        SparseArray<Pair<RecyclerView, C1327990kYM>> sparseArray = this.recyclerViewList;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            RecyclerView first = sparseArray.valueAt(i3).getFirst();
            if (i == iKeyAt) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            first.setVisibility(i2);
        }
        Pair<RecyclerView, C1327990kYM> pair2 = this.recyclerViewList.get(i);
        ProfileEditLocationPresenter profileEditLocationPresenter = null;
        if (pair2 != null && (second = pair2.getSecond()) != null) {
            ProfileEditLocationPresenter profileEditLocationPresenter2 = this.locationPresenter;
            if (profileEditLocationPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
                profileEditLocationPresenter2 = null;
            }
            List<C400140Ffl> list = profileEditLocationPresenter2.LIZLLL(i);
            Intrinsics.checkNotNullParameter(list, "list");
            second.f = list;
            second.notifyDataSetChanged();
        }
        if (z && (pair = this.recyclerViewList.get(i)) != null) {
            RecyclerView.LayoutManager layoutManager = pair.getFirst().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(0, 0);
            }
        }
        ProfileEditLocationSideBar profileEditLocationSideBar = this.sideBar;
        if (profileEditLocationSideBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBar");
            profileEditLocationSideBar = null;
        }
        ProfileEditLocationPresenter profileEditLocationPresenter3 = this.locationPresenter;
        if (profileEditLocationPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPresenter");
        } else {
            profileEditLocationPresenter = profileEditLocationPresenter3;
        }
        profileEditLocationSideBar.setItem(profileEditLocationPresenter.LJ(i));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aa5, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initPresenter();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* synthetic */ void showListDataWithLevel$default(ProfileEditLocationFragmentV2 profileEditLocationFragmentV2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        profileEditLocationFragmentV2.showListDataWithLevel(i, z);
    }
}
