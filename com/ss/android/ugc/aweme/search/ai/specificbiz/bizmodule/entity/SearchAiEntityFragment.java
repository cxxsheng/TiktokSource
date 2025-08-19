package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity;

import X.C1200510hEk;
import X.C1207750hQQ;
import X.C1207780hQT;
import X.C518740KFx;
import X.C518750KFy;
import X.C846220X1l;
import X.C897670Z3i;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS164S0100000_26;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiEntityClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiEntityShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageStayEvent;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiEntityFragment extends DialogFragment implements SceneInterface {
    public static final C1207780hQT Companion = new Object() { // from class: X.0hQT
    };
    public C1207750hQQ entityParams;
    public Fragment moduleFragment;
    public SearchAiEntityViewModel viewModel;
    public final Lazy pageView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 597));
    public final Lazy titleView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 598));
    public final Lazy closeBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 596));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/entity/SearchAiEntityFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchAiEntityFragment";
    }

    public final C1207750hQQ getEntityParams() {
        return this.entityParams;
    }

    private final ImageView getCloseBtn() {
        return (ImageView) this.closeBtn$delegate.getValue();
    }

    private final View getPageView() {
        return (View) this.pageView$delegate.getValue();
    }

    private final DuxTextView getTitleView() {
        return (DuxTextView) this.titleView$delegate.getValue();
    }

    public final C518750KFy getEntityStatusVM() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return C518740KFx.LIZ(fragmentActivityRequireActivity);
    }

    private final void addModuleFragment() {
        SearchAiEntityModuleFragment searchAiEntityModuleFragment = new SearchAiEntityModuleFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.w11, searchAiEntityModuleFragment);
        fragmentTransactionBeginTransaction.commitNow();
        this.moduleFragment = searchAiEntityModuleFragment;
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getPageView(), new ACListenerS40S0100000_2(this, 3672));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCloseBtn(), new ACListenerS40S0100000_2(this, 3673));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04sL
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent.getAction() == 1) {
                        this.a.finish();
                        return false;
                    }
                    return false;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView() {
        /*
            r6 = this;
            com.bytedance.dux.text.DuxTextView r5 = r6.getTitleView()
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel r0 = r6.viewModel
            r4 = 0
            java.lang.String r3 = "viewModel"
            if (r0 != 0) goto Lf
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r4
        Lf:
            X.0hQQ r2 = r0.a
            if (r2 == 0) goto L23
            java.lang.String r1 = r2.LJIILJJIL
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 == 0) goto L1d
            java.lang.String r1 = r2.LIZ
        L1d:
            if (r1 == 0) goto L23
        L1f:
            r5.setText(r1)
            return
        L23:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initView, viewModel["
            r1.append(r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel r0 = r6.viewModel
            if (r0 != 0) goto L47
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L33:
            r1.append(r4)
            java.lang.String r0 = "] entityParams is null!"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SearchAiEntityFragment"
            X.C1200500hEj.LJIIIIZZ(r0, r1)
            java.lang.String r1 = ""
            goto L1f
        L47:
            r4 = r0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityFragment.initView():void");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setWindowAnimations(R.style.__res_0x7f1205e5);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            NavigationBarHelper navigationBarHelperLIZ = C846220X1l.LIZ(fragmentActivityRequireActivity);
            navigationBarHelperLIZ.Zk1(new NavigationBarHelper.ColorInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06013d)));
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            navigationBarHelperLIZ.Yk1(fragmentActivityRequireActivity2, new AObjectS164S0100000_26(window, 115));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        long jLongValue;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        super.onPause();
        SearchAiEntityViewModel searchAiEntityViewModel = this.viewModel;
        String str14 = null;
        if (searchAiEntityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel = null;
        }
        C1207750hQQ c1207750hQQ = searchAiEntityViewModel.a;
        SearchAiEntityViewModel searchAiEntityViewModel2 = this.viewModel;
        if (searchAiEntityViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel2 = null;
        }
        Long lValueOf = Long.valueOf(searchAiEntityViewModel2.b);
        Fragment fragment = this.moduleFragment;
        SearchAiPageStayEvent searchAiPageStayEvent = new SearchAiPageStayEvent();
        if (c1207750hQQ != null) {
            str = c1207750hQQ.LIZLLL;
        } else {
            str = null;
        }
        searchAiPageStayEvent.LJJIJIIJI(str);
        if (c1207750hQQ != null) {
            str2 = c1207750hQQ.LJ;
        } else {
            str2 = null;
        }
        searchAiPageStayEvent.LJJJLL(str2);
        searchAiPageStayEvent.LJLJLLL("viewpoint_tracing");
        if (c1207750hQQ != null) {
            str3 = c1207750hQQ.LJFF;
        } else {
            str3 = null;
        }
        searchAiPageStayEvent.LJJJLZIJ(str3);
        if (c1207750hQQ != null) {
            str4 = c1207750hQQ.LIZ;
        } else {
            str4 = null;
        }
        searchAiPageStayEvent.LJJZ(str4);
        if (c1207750hQQ != null) {
            str5 = c1207750hQQ.LIZJ;
        } else {
            str5 = null;
        }
        searchAiPageStayEvent.LJLL(str5);
        if (c1207750hQQ != null) {
            str6 = c1207750hQQ.LJIJI;
        } else {
            str6 = null;
        }
        searchAiPageStayEvent.LJJLL(str6);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        searchAiPageStayEvent.LJJJLIIL(jCurrentTimeMillis - jLongValue);
        searchAiPageStayEvent.LJJIIZ(C897670Z3i.LIZ(fragment, "c556164.d0"));
        String enterFromButton = C1200510hEk.LIZ(c1207750hQQ);
        Intrinsics.checkNotNullParameter(enterFromButton, "enterFromButton");
        searchAiPageStayEvent.LJJI("enter_from_button", enterFromButton);
        Intrinsics.checkNotNull(searchAiPageStayEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        String str15 = "";
        if (c1207750hQQ == null || (str7 = c1207750hQQ.LJIILL) == null) {
            str7 = "";
        }
        searchAiPageStayEvent.LJJI("list_result_type", str7);
        Intrinsics.checkNotNull(searchAiPageStayEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ != null) {
            str8 = c1207750hQQ.LJIILLIIL;
        } else {
            str8 = null;
        }
        searchAiPageStayEvent.LJLI(str8);
        if (c1207750hQQ == null || (str9 = c1207750hQQ.LJIJ) == null) {
            str9 = "";
        }
        searchAiPageStayEvent.LJJI("entity_type", str9);
        Intrinsics.checkNotNull(searchAiPageStayEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ == null || (str10 = c1207750hQQ.LJIIZILJ) == null) {
            str10 = "";
        }
        searchAiPageStayEvent.LJJI("token_type", str10);
        Intrinsics.checkNotNull(searchAiPageStayEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ != null) {
            str11 = c1207750hQQ.LJJIFFI;
        } else {
            str11 = null;
        }
        searchAiPageStayEvent.LJLJLJ(str11);
        if (c1207750hQQ != null) {
            str12 = c1207750hQQ.LJIL;
        } else {
            str12 = null;
        }
        searchAiPageStayEvent.LJJLIIIJ(str12);
        if (c1207750hQQ != null) {
            str14 = c1207750hQQ.LJJ;
        }
        searchAiPageStayEvent.LJJLIIIJL(str14);
        if (c1207750hQQ != null && (str13 = c1207750hQQ.LJJI) != null) {
            str15 = str13;
        }
        searchAiPageStayEvent.LJJI("list_item_id", str15);
        Intrinsics.checkNotNull(searchAiPageStayEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        searchAiPageStayEvent.post();
    }

    public final void finish() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Integer numValueOf;
        Integer numValueOf2;
        String str12;
        String str13;
        FragmentTransaction fragmentTransactionBeginTransaction = getParentFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        SearchAiEntityViewModel searchAiEntityViewModel = this.viewModel;
        String str14 = null;
        if (searchAiEntityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel = null;
        }
        C1207750hQQ c1207750hQQ = searchAiEntityViewModel.a;
        Fragment fragment = this.moduleFragment;
        SearchAiEntityClickEvent searchAiEntityClickEvent = new SearchAiEntityClickEvent();
        if (c1207750hQQ != null) {
            str = c1207750hQQ.LIZLLL;
        } else {
            str = null;
        }
        searchAiEntityClickEvent.LJJIJIIJI(str);
        if (c1207750hQQ != null) {
            str2 = c1207750hQQ.LJ;
        } else {
            str2 = null;
        }
        searchAiEntityClickEvent.LJJJLL(str2);
        searchAiEntityClickEvent.LJLJLLL("viewpoint_tracing");
        if (c1207750hQQ != null) {
            str3 = c1207750hQQ.LJFF;
        } else {
            str3 = null;
        }
        searchAiEntityClickEvent.LJJJLZIJ(str3);
        if (c1207750hQQ != null) {
            str4 = c1207750hQQ.LIZ;
        } else {
            str4 = null;
        }
        searchAiEntityClickEvent.LJJZ(str4);
        if (c1207750hQQ != null) {
            str5 = c1207750hQQ.LIZJ;
        } else {
            str5 = null;
        }
        searchAiEntityClickEvent.LJLL(str5);
        if (c1207750hQQ != null) {
            str6 = c1207750hQQ.LJIJI;
        } else {
            str6 = null;
        }
        searchAiEntityClickEvent.LJJLL(str6);
        searchAiEntityClickEvent.LJLJL("click_close");
        searchAiEntityClickEvent.LJJIIZ(C897670Z3i.LIZ(fragment, "c556164.d423597"));
        String enterFromButton = C1200510hEk.LIZ(c1207750hQQ);
        Intrinsics.checkNotNullParameter(enterFromButton, "enterFromButton");
        searchAiEntityClickEvent.LJJI("enter_from_button", enterFromButton);
        Intrinsics.checkNotNull(searchAiEntityClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        String str15 = "";
        if (c1207750hQQ == null || (str7 = c1207750hQQ.LJIILL) == null) {
            str7 = "";
        }
        searchAiEntityClickEvent.LJJI("list_result_type", str7);
        Intrinsics.checkNotNull(searchAiEntityClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ != null) {
            str8 = c1207750hQQ.LJIILLIIL;
        } else {
            str8 = null;
        }
        searchAiEntityClickEvent.LJLI(str8);
        if (c1207750hQQ == null || (str9 = c1207750hQQ.LJIJ) == null) {
            str9 = "";
        }
        searchAiEntityClickEvent.LJJI("entity_type", str9);
        Intrinsics.checkNotNull(searchAiEntityClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ == null || (str10 = c1207750hQQ.LJIIZILJ) == null) {
            str10 = "";
        }
        searchAiEntityClickEvent.LJJI("token_type", str10);
        Intrinsics.checkNotNull(searchAiEntityClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ != null) {
            str11 = c1207750hQQ.LJJIFFI;
        } else {
            str11 = null;
        }
        searchAiEntityClickEvent.LJLJLJ(str11);
        if (c1207750hQQ != null) {
            numValueOf = Integer.valueOf(c1207750hQQ.LJIJJ);
        } else {
            numValueOf = null;
        }
        String totalViewPointLike = String.valueOf(numValueOf);
        Intrinsics.checkNotNullParameter(totalViewPointLike, "totalViewPointLike");
        searchAiEntityClickEvent.LJJI("total_viewpoint_like", totalViewPointLike);
        Intrinsics.checkNotNull(searchAiEntityClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiEntityEvent");
        if (c1207750hQQ != null) {
            numValueOf2 = Integer.valueOf(c1207750hQQ.LJIJJLI);
        } else {
            numValueOf2 = null;
        }
        String totalViewPointDislike = String.valueOf(numValueOf2);
        Intrinsics.checkNotNullParameter(totalViewPointDislike, "totalViewPointDislike");
        searchAiEntityClickEvent.LJJI("total_viewpoint_dislike", totalViewPointDislike);
        Intrinsics.checkNotNull(searchAiEntityClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiEntityEvent");
        if (c1207750hQQ != null) {
            str12 = c1207750hQQ.LJIL;
        } else {
            str12 = null;
        }
        searchAiEntityClickEvent.LJJLIIIJ(str12);
        if (c1207750hQQ != null) {
            str14 = c1207750hQQ.LJJ;
        }
        searchAiEntityClickEvent.LJJLIIIJL(str14);
        if (c1207750hQQ != null && (str13 = c1207750hQQ.LJJI) != null) {
            str15 = str13;
        }
        searchAiEntityClickEvent.LJJI("list_item_id", str15);
        Intrinsics.checkNotNull(searchAiEntityClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        searchAiEntityClickEvent.post();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Integer numValueOf;
        Integer numValueOf2;
        String str12;
        String str13;
        super.onResume();
        SearchAiEntityViewModel searchAiEntityViewModel = this.viewModel;
        String str14 = null;
        if (searchAiEntityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel = null;
        }
        searchAiEntityViewModel.b = System.currentTimeMillis();
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZJ = hashCode();
        SearchAiEntityViewModel searchAiEntityViewModel2 = this.viewModel;
        if (searchAiEntityViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel2 = null;
        }
        C1207750hQQ c1207750hQQ = searchAiEntityViewModel2.a;
        Fragment fragment = this.moduleFragment;
        SearchAiEntityShowEvent searchAiEntityShowEvent = new SearchAiEntityShowEvent();
        if (c1207750hQQ != null) {
            str = c1207750hQQ.LIZLLL;
        } else {
            str = null;
        }
        searchAiEntityShowEvent.LJJIJIIJI(str);
        if (c1207750hQQ != null) {
            str2 = c1207750hQQ.LJ;
        } else {
            str2 = null;
        }
        searchAiEntityShowEvent.LJJJLL(str2);
        searchAiEntityShowEvent.LJLJLLL("viewpoint_tracing");
        if (c1207750hQQ != null) {
            str3 = c1207750hQQ.LJFF;
        } else {
            str3 = null;
        }
        searchAiEntityShowEvent.LJJJLZIJ(str3);
        if (c1207750hQQ != null) {
            str4 = c1207750hQQ.LIZ;
        } else {
            str4 = null;
        }
        searchAiEntityShowEvent.LJJZ(str4);
        if (c1207750hQQ != null) {
            str5 = c1207750hQQ.LIZJ;
        } else {
            str5 = null;
        }
        searchAiEntityShowEvent.LJLL(str5);
        if (c1207750hQQ != null) {
            str6 = c1207750hQQ.LJIJI;
        } else {
            str6 = null;
        }
        searchAiEntityShowEvent.LJJLL(str6);
        searchAiEntityShowEvent.LJJIIZ(C897670Z3i.LIZ(fragment, "c556164.d0"));
        String enterFromButton = C1200510hEk.LIZ(c1207750hQQ);
        Intrinsics.checkNotNullParameter(enterFromButton, "enterFromButton");
        searchAiEntityShowEvent.LJJI("enter_from_button", enterFromButton);
        Intrinsics.checkNotNull(searchAiEntityShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        String str15 = "";
        if (c1207750hQQ == null || (str7 = c1207750hQQ.LJIILL) == null) {
            str7 = "";
        }
        searchAiEntityShowEvent.LJJI("list_result_type", str7);
        Intrinsics.checkNotNull(searchAiEntityShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ != null) {
            str8 = c1207750hQQ.LJIILLIIL;
        } else {
            str8 = null;
        }
        searchAiEntityShowEvent.LJLI(str8);
        if (c1207750hQQ == null || (str9 = c1207750hQQ.LJIJ) == null) {
            str9 = "";
        }
        searchAiEntityShowEvent.LJJI("entity_type", str9);
        Intrinsics.checkNotNull(searchAiEntityShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ == null || (str10 = c1207750hQQ.LJIIZILJ) == null) {
            str10 = "";
        }
        searchAiEntityShowEvent.LJJI("token_type", str10);
        Intrinsics.checkNotNull(searchAiEntityShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        if (c1207750hQQ != null) {
            str11 = c1207750hQQ.LJJIFFI;
        } else {
            str11 = null;
        }
        searchAiEntityShowEvent.LJLJLJ(str11);
        if (c1207750hQQ != null) {
            numValueOf = Integer.valueOf(c1207750hQQ.LJIJJ);
        } else {
            numValueOf = null;
        }
        String totalViewPointLike = String.valueOf(numValueOf);
        Intrinsics.checkNotNullParameter(totalViewPointLike, "totalViewPointLike");
        searchAiEntityShowEvent.LJJI("total_viewpoint_like", totalViewPointLike);
        Intrinsics.checkNotNull(searchAiEntityShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiEntityEvent");
        if (c1207750hQQ != null) {
            numValueOf2 = Integer.valueOf(c1207750hQQ.LJIJJLI);
        } else {
            numValueOf2 = null;
        }
        String totalViewPointDislike = String.valueOf(numValueOf2);
        Intrinsics.checkNotNullParameter(totalViewPointDislike, "totalViewPointDislike");
        searchAiEntityShowEvent.LJJI("total_viewpoint_dislike", totalViewPointDislike);
        Intrinsics.checkNotNull(searchAiEntityShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiEntityEvent");
        if (c1207750hQQ != null) {
            str12 = c1207750hQQ.LJIL;
        } else {
            str12 = null;
        }
        searchAiEntityShowEvent.LJJLIIIJ(str12);
        if (c1207750hQQ != null) {
            str14 = c1207750hQQ.LJJ;
        }
        searchAiEntityShowEvent.LJJLIIIJL(str14);
        if (c1207750hQQ != null && (str13 = c1207750hQQ.LJJI) != null) {
            str15 = str13;
        }
        searchAiEntityShowEvent.LJJI("list_item_id", str15);
        Intrinsics.checkNotNull(searchAiEntityShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
        searchAiEntityShowEvent.post();
    }

    public final void setEntityParams(C1207750hQQ c1207750hQQ) {
        this.entityParams = c1207750hQQ;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0hQS
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                MutableLiveData<Boolean> mutableLiveData;
                C518750KFy entityStatusVM = this.a.getEntityStatusVM();
                if (entityStatusVM != null && (mutableLiveData = entityStatusVM.a) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207f2);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SearchAiEntityViewModel searchAiEntityViewModel = (SearchAiEntityViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SearchAiEntityViewModel.class);
        this.viewModel = searchAiEntityViewModel;
        if (searchAiEntityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel = null;
        }
        searchAiEntityViewModel.a = this.entityParams;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LJIIJ(hashCode());
        C518750KFy entityStatusVM = getEntityStatusVM();
        if (entityStatusVM != null && (mutableLiveData = entityStatusVM.a) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12b6, viewGroup, false);
        addModuleFragment();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
