package com.ss.android.ugc.aweme.profile.edit.fragment;

import X.C1008230cEc;
import X.C1008260cEf;
import X.C10NM;
import X.C10RI;
import X.C10W6;
import X.C1313804yL;
import X.C192355107a;
import X.C192369107o;
import X.C192374107t;
import X.C19285910Qk;
import X.C19297110Us;
import X.C2227308hI;
import X.C300650Bjg;
import X.C540090L0a;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.widget.BannerViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileHeaderViewHelper;
import com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskOpt;
import com.ss.android.ugc.aweme.profile.model.ModuleDiffConf;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class ProfileHeaderViewHelper {
    public final ProfileEditFragmentV2 LIZ;
    public final C19285910Qk LIZIZ;
    public final DuxTextView LIZJ;
    public int LIZLLL;
    public final C10NM LJ;
    public final ChangeCoverPresenter LJFF;
    public final ArrayList<Integer> LJI;
    public final View LJII;

    public final void LIZ() {
        UrlModel urlModel;
        FragmentActivity activity;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser.getCanSetVideoCover()) {
            Intrinsics.checkNotNull(curUser);
            Aweme awemeLJIIJ = C10RI.LJIIJ(curUser);
            if (awemeLJIIJ != null) {
                FragmentActivity activity2 = this.LIZ.getActivity();
                if (activity2 != null) {
                    C540090L0a.LIZIZ(activity2, awemeLJIIJ, "edit_profile_page", 2, true, 0);
                    return;
                }
                return;
            }
            List<UrlModel> listLIZIZ = C19297110Us.LIZIZ(curUser);
            if (listLIZIZ == null || listLIZIZ.size() <= 0 || (urlModel = listLIZIZ.get(0)) == null || (activity = this.LIZ.getActivity()) == null) {
                return;
            }
            ProfileCoverPreviewActivity.Z3(activity, urlModel, true, "edit_profile_page", C19297110Us.LIZLLL(0, curUser), curUser.getUid(), true);
            return;
        }
        ChangeCoverPresenter changeCoverPresenter = this.LJFF;
        if (changeCoverPresenter == null) {
            return;
        }
        changeCoverPresenter.LIZ();
    }

    public final void LIZJ(View view) {
        UrlModel urlModel;
        ModuleDiffConf moduleDiffConf;
        Integer forbidCompanyEdit;
        if (!NoDoubleClickUtils.isDoubleClick(view) && !C10W6.LJIIIZ()) {
            User curUser = AccountProxyService.userService().getCurUser();
            boolean z = false;
            if (C192374107t.LIZ(curUser, "HeadImage") && (curUser == null || (moduleDiffConf = curUser.moduleDiffConf) == null || (forbidCompanyEdit = moduleDiffConf.getForbidCompanyEdit()) == null || forbidCompanyEdit.intValue() != 1)) {
                z = true;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "profile_edit_top");
            eventMapBuilderNewBuilder.appendParam("author_id", curUser.getUid());
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_cover");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileHeaderViewHelper", "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileHeaderViewHelper", "onCoverDisplayBannerClick", "(Landroid/view/View;)V", "0");
            Aweme awemeLJIIJ = C10RI.LJIIJ(curUser);
            if (awemeLJIIJ != null) {
                C540090L0a.LIZ(this.LIZ, awemeLJIIJ, "edit_profile_page", 2, false, 0);
                return;
            }
            if (C19297110Us.LJFF(curUser) && !z) {
                LIZ();
                return;
            }
            List<UrlModel> listLIZIZ = C19297110Us.LIZIZ(curUser);
            if (listLIZIZ != null && this.LIZLLL < listLIZIZ.size() && (urlModel = listLIZIZ.get(this.LIZLLL)) != null) {
                if (z) {
                    C192369107o.LIZIZ("home");
                } else {
                    ProfileCoverPreviewActivity.Z3(view.getContext(), urlModel, true, "edit_profile_page", C19297110Us.LIZLLL(this.LIZLLL, curUser), curUser.getUid(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.util.List] */
    public final void LIZLLL(User user) {
        T tLIZIZ;
        Video video;
        UrlModel cover;
        Intrinsics.checkNotNullParameter(user, "user");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Aweme awemeLJIIJ = C10RI.LJIIJ(user);
        if (awemeLJIIJ != null && (video = awemeLJIIJ.getVideo()) != null && (cover = video.getCover()) != null) {
            objectRef.element = LIZIZ(user, CollectionsKt__CollectionsJVMKt.listOf(cover), true);
        } else {
            List<UrlModel> listLIZIZ = C19297110Us.LIZIZ(user);
            if (listLIZIZ != null) {
                tLIZIZ = LIZIZ(user, listLIZIZ, false);
            } else {
                tLIZIZ = 0;
            }
            objectRef.element = tLIZIZ;
        }
        T t2 = objectRef.element;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            if (((List) t2).size() > 1) {
                this.LIZJ.setVisibility(0);
            } else {
                this.LIZJ.setVisibility(8);
            }
            DuxTextView duxTextView = this.LIZJ;
            StringBuilder sb = new StringBuilder("1/");
            T t3 = objectRef.element;
            Intrinsics.checkNotNull(t3);
            sb.append(((List) t3).size());
            duxTextView.setText(sb.toString());
        }
        C10NM c10nm = this.LJ;
        c10nm.a = (List) objectRef.element;
        c10nm.notifyDataSetChanged();
        Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.LJI, 0);
        if (num != null) {
            int iIntValue = num.intValue();
            C19285910Qk c19285910Qk = this.LIZIZ;
            c19285910Qk.LIZIZ = iIntValue;
            c19285910Qk.LIZJ = iIntValue;
            c19285910Qk.LIZLLL = true;
            c19285910Qk.invalidateSelf();
            this.LJII.invalidate();
        }
    }

    public ProfileHeaderViewHelper(ProfileEditFragmentV2 fragment, C300650Bjg bannerView) throws Resources.NotFoundException {
        int screenWidth;
        int screenHeight;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        this.LIZ = fragment;
        C19285910Qk c19285910Qk = new C19285910Qk(C19297110Us.LIZJ(), 0.0f);
        this.LIZIZ = c19285910Qk;
        C192355107a c192355107a = (C192355107a) ViewModelProviders.of(fragment.requireActivity()).get(C192355107a.class);
        BannerViewPager bannerView2 = bannerView.getBannerView();
        this.LIZJ = bannerView.getIndicator();
        Context context = bannerView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(bannerView2.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        C10NM c10nm = new C10NM(context, layoutInflaterFrom);
        this.LJ = c10nm;
        this.LJFF = new ChangeCoverPresenter(null, fragment, false);
        this.LJI = new ArrayList<>();
        View maskView = bannerView.getMaskView();
        this.LJII = maskView;
        if (fragment.getResources().getConfiguration() != null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            screenWidth = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), r10.screenWidthDp);
            screenHeight = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), r10.screenHeightDp);
        } else {
            AppContextManager appContextManager2 = AppContextManager.INSTANCE;
            screenWidth = UIUtils.getScreenWidth(appContextManager2.getApplicationContext());
            screenHeight = UIUtils.getScreenHeight(appContextManager2.getApplicationContext());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bannerView2, new FrameLayout.LayoutParams(-1, ((int) ((PadCommonServiceImpl.LIZJ().isInPadLandscapeMode() ? screenHeight : screenWidth) * 0.5625f)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        bannerView2.setAdapter(c10nm);
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            arguments.getString("enter_from");
        }
        bannerView2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.10II
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                DuxTextView duxTextView = this.a.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((i % this.a.LJ.getCount()) + 1);
                sb.append('/');
                sb.append(this.a.LJ.getCount());
                duxTextView.setText(StringBuilderCache.release(sb));
                ProfileHeaderViewHelper profileHeaderViewHelper = this.a;
                profileHeaderViewHelper.LIZLLL = i % profileHeaderViewHelper.LJ.getCount();
                ProfileHeaderViewHelper profileHeaderViewHelper2 = this.a;
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(profileHeaderViewHelper2.LJI, profileHeaderViewHelper2.LIZLLL);
                if (num != null) {
                    int iIntValue = num.intValue();
                    C19285910Qk c19285910Qk2 = profileHeaderViewHelper2.LIZIZ;
                    c19285910Qk2.LIZIZ = iIntValue;
                    c19285910Qk2.LIZJ = iIntValue;
                    c19285910Qk2.LIZLLL = true;
                    c19285910Qk2.invalidateSelf();
                    profileHeaderViewHelper2.LJII.invalidate();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bannerView2, new ACListenerS40S0100000_2(this, 3468));
        maskView.setBackground(c19285910Qk);
        c10nm.b = new ACListenerS40S0100000_2(this, 3469);
        c192355107a.a.observe(fragment, new C1313804yL(new ALambdaS922S0100000_38(this, 667)));
        c192355107a.j.observe(fragment, new C1313804yL(new ALambdaS922S0100000_38(this, 668)));
    }

    public final List LIZIZ(User user, List list, boolean z) {
        String uri;
        int iLIZLLL;
        this.LJI.clear();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            UrlModel urlModel = (UrlModel) list.get(i);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
            arrayList.add(lightenImageRequestBuilderLoad);
            if (z) {
                this.LJI.add(Integer.valueOf(C19297110Us.LIZJ()));
            } else if (BackgroundMaskOpt.LIZ(user.getUid())) {
                ArrayList<Integer> arrayList2 = this.LJI;
                C1008260cEf c1008260cEf = C1008230cEc.LIZ;
                if (urlModel != null) {
                    uri = urlModel.getUri();
                } else {
                    uri = null;
                }
                Integer numLIZ = C1008230cEc.LIZ(uri, Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), user.getUid()));
                if (numLIZ != null) {
                    iLIZLLL = numLIZ.intValue();
                } else {
                    iLIZLLL = C19297110Us.LIZLLL(i, user);
                }
                arrayList2.add(Integer.valueOf(iLIZLLL));
            } else {
                this.LJI.add(Integer.valueOf(C19297110Us.LIZLLL(i, user)));
            }
        }
        return arrayList;
    }
}
