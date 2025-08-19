package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C05GM;
import X.C1707880uR5;
import X.C1740710vI2;
import X.C1866710yZG;
import X.C557000LmB;
import X.C817760Vvn;
import Y.ACListenerS7S0101000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.favoriteawemedialog.BottomSheetViewPager;
import com.ss.android.ugc.aweme.im.group.impl.business.create.api.CreateGroupApi;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class ActivePublicGroupDialog extends BaseBottomDialogFragment {
    public static final C05GM Companion = new C05GM();
    public final int PANEL_MAX_HEIGHT;
    public String enterMethod;
    public int floatModel;
    public final C557000LmB mDissatisfyConditionGroupFragment;
    public TextView mDissatisfyTabView;
    public final List<C557000LmB> mFragmentList;
    public final C557000LmB mSatisfyConditionGroupFragment;
    public TextView mSatisfyTabView;
    public DmtStatusView mStatusView;
    public final List<TextView> mTabList;
    public BottomSheetViewPager mViewPager;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1a70;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final int getFloatModel() {
        return this.floatModel;
    }

    private final void initStatusView() {
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView dmtStatusView = this.mStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
    }

    private final void mobShow() {
        C1866710yZG.LJFF("public_active_list_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", this.enterMethod)));
    }

    public ActivePublicGroupDialog() {
        C557000LmB c557000LmB = new C557000LmB();
        this.mDissatisfyConditionGroupFragment = c557000LmB;
        C557000LmB c557000LmB2 = new C557000LmB();
        this.mSatisfyConditionGroupFragment = c557000LmB2;
        this.PANEL_MAX_HEIGHT = (int) (UIUtils.getScreenHeight(C1740710vI2.LIZJ()) * 0.9f);
        this.enterMethod = "";
        this.mFragmentList = CollectionsKt__CollectionsKt.listOf((Object[]) new C557000LmB[]{c557000LmB, c557000LmB2});
        this.mTabList = new ArrayList();
    }

    private final void loadData() {
        try {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.showLoading();
            CreateGroupApi.LIZ.getClass();
            CreateGroupApi.Companion.LIZ().getActiveAndInactiveGroups().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 250), 81));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.ActivePublicGroupDialog", "lod", "java/lang/Exception", ProfileManager.VERSION);
            updateActiveGroupInfo(null);
        }
    }

    public final void setFloatModel(int i) {
        this.floatModel = i;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    private final void initDialogHeight(final View view) {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setState(3);
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05Im
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        bottomSheetBehaviorFrom.setPeekHeight(view.getMeasuredHeight());
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = this.PANEL_MAX_HEIGHT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
    }

    public final void setItemSelected(int i) {
        BottomSheetViewPager bottomSheetViewPager;
        int i2;
        int i3;
        if (i >= 0 && i <= this.mTabList.size()) {
            Iterator<T> it = this.mTabList.iterator();
            int i4 = 0;
            while (true) {
                bottomSheetViewPager = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TextView textView = (TextView) next;
                if (i4 == i) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                Resources resources = textView.getContext().getResources();
                if (i2 != 0) {
                    i3 = R.color.TextPrimary;
                } else {
                    i3 = R.color.__res_0x7f060198;
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i3));
                textView.setTypeface(null, i2);
                i4 = i5;
            }
            BottomSheetViewPager bottomSheetViewPager2 = this.mViewPager;
            if (bottomSheetViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            } else {
                bottomSheetViewPager = bottomSheetViewPager2;
            }
            bottomSheetViewPager.setCurrentItem(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.j_4_res_0x7f0a45f1);
        BottomSheetViewPager bottomSheetViewPager = (BottomSheetViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final FragmentManager childFragmentManager = getChildFragmentManager();
        bottomSheetViewPager.setAdapter(new FragmentPagerAdapter(childFragmentManager) { // from class: X.05Il
            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                return "";
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.mFragmentList.size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.mFragmentList.get(i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.mViewPager = bottomSheetViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.wr__res_0x7f0a94fc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mSatisfyTabView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.f9j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.mDissatisfyTabView = textView;
        List<TextView> list = this.mTabList;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDissatisfyTabView");
            textView = null;
        }
        list.add(textView);
        List<TextView> list2 = this.mTabList;
        TextView textView3 = this.mSatisfyTabView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSatisfyTabView");
        } else {
            textView2 = textView3;
        }
        list2.add(textView2);
        int i = 0;
        for (Object obj : this.mTabList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) obj, new ACListenerS7S0101000_2(i, this, 33));
            i = i2;
        }
        C557000LmB c557000LmB = this.mSatisfyConditionGroupFragment;
        int i3 = this.floatModel;
        c557000LmB.h = i3;
        this.mDissatisfyConditionGroupFragment.h = i3;
        setItemSelected(0);
        initDialogHeight(rootView);
        mobShow();
        initStatusView();
        loadData();
    }

    public final void updateActiveGroupInfo(ActiveGroupInfoModel activeGroupInfoModel) {
        int size;
        List<ActiveGroupItemModel> listLJJLIIIJLJLI;
        List<ActiveGroupItemModel> listLJJLIIIJLLLLLLLZ;
        List<ActiveGroupItemModel> listLJJLIIIJLJLI2;
        DmtStatusView dmtStatusView = this.mStatusView;
        List<ActiveGroupItemModel> listLJJLIIIJLLLLLLLZ2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        C1707880uR5.LIZIZ(dmtStatusView);
        TextView textView = this.mSatisfyTabView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSatisfyTabView");
            textView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C817760Vvn.LJFF(R.string.__res_0x7f1148b5));
        sb.append('(');
        int size2 = 0;
        if (activeGroupInfoModel != null && (listLJJLIIIJLJLI2 = activeGroupInfoModel.LJJLIIIJLJLI()) != null) {
            size = listLJJLIIIJLJLI2.size();
        } else {
            size = 0;
        }
        sb.append(size);
        sb.append(')');
        textView.setText(StringBuilderCache.release(sb));
        TextView textView2 = this.mDissatisfyTabView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDissatisfyTabView");
            textView2 = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C817760Vvn.LJFF(R.string.__res_0x7f113e6a));
        sb2.append('(');
        if (activeGroupInfoModel != null && (listLJJLIIIJLLLLLLLZ = activeGroupInfoModel.LJJLIIIJLLLLLLLZ()) != null) {
            size2 = listLJJLIIIJLLLLLLLZ.size();
        }
        sb2.append(size2);
        sb2.append(')');
        textView2.setText(StringBuilderCache.release(sb2));
        C557000LmB c557000LmB = this.mSatisfyConditionGroupFragment;
        if (activeGroupInfoModel != null) {
            listLJJLIIIJLJLI = activeGroupInfoModel.LJJLIIIJLJLI();
        } else {
            listLJJLIIIJLJLI = null;
        }
        c557000LmB.setData(listLJJLIIIJLJLI);
        C557000LmB c557000LmB2 = this.mDissatisfyConditionGroupFragment;
        if (activeGroupInfoModel != null) {
            listLJJLIIIJLLLLLLLZ2 = activeGroupInfoModel.LJJLIIIJLLLLLLLZ();
        }
        c557000LmB2.setData(listLJJLIIIJLLLLLLLZ2);
    }
}
