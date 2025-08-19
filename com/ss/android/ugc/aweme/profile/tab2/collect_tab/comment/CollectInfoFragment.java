package com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment;

import X.AbstractC1060640db9;
import X.C098S;
import X.C1314204yP;
import X.C19295510Uc;
import X.C19299210Vn;
import X.C19445910vm;
import X.C19448010w7;
import X.C847820X7p;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.experiment.CommentCollectTabTextConfigSettings;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class CollectInfoFragment extends AbstractC1060640db9 implements InterfaceC1512505pI {
    public static final /* synthetic */ int q = 0;
    public Map<Integer, View> h = new LinkedHashMap();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 611));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 610));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 608));

    /* renamed from: m, reason: collision with root package name */
    public String f11864m = "";
    public List<String> n = CollectionsKt__CollectionsKt.emptyList();
    public DmtStatusView.Builder o;
    public boolean p;

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/collect_tab/comment/CollectInfoFragment";
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectInfoFragment";
    }

    @Override // X.AbstractC1060640db9
    public final int uV() {
        return 12;
    }

    @Override // X.AbstractC1060640db9
    public final void refresh() {
        LLILZLL();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.k.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.h.clear();
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return (RecyclerView) this.j.getValue();
    }

    public final C19445910vm xV() {
        return (C19445910vm) this.l.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C19445910vm c19445910vmXV = xV();
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        c19445910vmXV.getClass();
        Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
        c19445910vmXV.A = listEmptyList;
    }

    public final CollectUserInfoViewModel AV() {
        if (C19295510Uc.LIZIZ(this)) {
            return (CollectUserInfoViewModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(CollectUserInfoViewModel.class), new ALambdaS857S0100000_26(new ALambdaS869S0100000_38((Fragment) this, 609), 445), new ALambdaS869S0100000_38(this, 612)).getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        String aid;
        int awemeType;
        CollectUserInfoViewModel collectUserInfoViewModelAV = AV();
        if (collectUserInfoViewModelAV != null) {
            Aweme aweme = this.c;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Aweme aweme2 = this.c;
            if (aweme2 != null) {
                awemeType = aweme2.getAwemeType();
            } else {
                awemeType = 0;
            }
            collectUserInfoViewModelAV.gl1(awemeType, aid, this.f11864m);
        }
        xV().showLoadMoreLoading();
    }

    public final void LLILZLL() {
        Boolean boolValueOf;
        String aid;
        int awemeType;
        if (AV() != null) {
            boolValueOf = Boolean.valueOf(!r0.al1().LIZ);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            CollectUserInfoViewModel collectUserInfoViewModelAV = AV();
            if (collectUserInfoViewModelAV != null) {
                Aweme aweme = this.c;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                Aweme aweme2 = this.c;
                if (aweme2 != null) {
                    awemeType = aweme2.getAwemeType();
                } else {
                    awemeType = 0;
                }
                String fromUsers = this.f11864m;
                Intrinsics.checkNotNullParameter(fromUsers, "fromUsers");
                collectUserInfoViewModelAV.f = aid;
                collectUserInfoViewModelAV.g = awemeType;
                collectUserInfoViewModelAV.h = fromUsers;
                collectUserInfoViewModelAV.refresh();
            }
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.showLoading();
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        Long value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收藏 ");
        CollectUserInfoViewModel collectUserInfoViewModelAV = AV();
        long jLongValue = 0;
        if (collectUserInfoViewModelAV != null && (value = collectUserInfoViewModelAV.j.getValue()) != null) {
            jLongValue = value.longValue();
        }
        String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(jLongValue));
        if (StringsKt__StringsKt.contains$default((CharSequence) displayCount, (CharSequence) "w", false, 2, (Object) null)) {
            displayCount = StringsKt__StringsJVMKt.replace$default(displayCount, "w", "万", false, 4, (Object) null);
        }
        sb.append((Object) displayCount);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.dux.text.DuxTextView zV() {
        /*
            r6 = this;
            android.content.Context r5 = r6.getContext()
            if (r5 != 0) goto Lc
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r5 = r0.getApplicationContext()
        Lc:
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            if (r0 == 0) goto L44
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            boolean r0 = r1.LJJII(r0)
            if (r0 == 0) goto L44
            r0 = 2131100056(0x7f060198, float:1.7812483E38)
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r5, r0)
        L31:
            com.bytedance.dux.text.DuxTextView r3 = new com.bytedance.dux.text.DuxTextView
            android.view.ContextThemeWrapper r2 = new android.view.ContextThemeWrapper
            r0 = 2131887904(0x7f120720, float:1.9410428E38)
            r2.<init>(r5, r0)
            r1 = 0
            r0 = 0
            r3.<init>(r2, r1, r0)
            r3.setTextColor(r4)
            return r3
        L44:
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto L68
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            boolean r0 = r1.LJJIJIL(r0)
            if (r0 == 0) goto L68
            r0 = 2131099799(0x7f060097, float:1.7811961E38)
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r5, r0)
            goto L31
        L68:
            r0 = 2131100049(0x7f060191, float:1.7812468E38)
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r5, r0)
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectInfoFragment.zV():com.bytedance.dux.text.DuxTextView");
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        if (!Intrinsics.areEqual(str, "click_label")) {
            mobPageShow("click_tab");
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.h).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.h.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void mobPageShow(String str) {
        Long lValueOf;
        long jLongValue;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        CollectUserInfoViewModel collectUserInfoViewModelAV = AV();
        if (collectUserInfoViewModelAV != null) {
            Long value = collectUserInfoViewModelAV.j.getValue();
            if (value != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("favourite_cnt", lValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_video_favourite_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectInfoFragment", "com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectInfoFragment", "mobPageShow", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Subscribe
    public final void onBlockUserEvent(C19299210Vn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C19445910vm c19445910vmXV = xV();
        c19445910vmXV.getClass();
        for (T t2 : c19445910vmXV.mItems) {
            if (Intrinsics.areEqual(event.LIZ.getUid(), t2.getUid())) {
                String str = event.LIZIZ;
                switch (str.hashCode()) {
                    case -614600890:
                        if (str.equals("block_user_see_me")) {
                            t2.userNotShow = 2;
                            break;
                        }
                        break;
                    case -61234302:
                        if (str.equals("block_not_see_him")) {
                            t2.userNotSee = 1;
                            break;
                        }
                        break;
                    case 1101763586:
                        if (str.equals("allow_user_see_me")) {
                            t2.userNotShow = 1;
                            break;
                        }
                        break;
                    case 1910995465:
                        if (str.equals("unblock_not_see_him")) {
                            t2.userNotSee = 0;
                            break;
                        }
                        break;
                }
                c19445910vmXV.notifyItemChanged(c19445910vmXV.mItems.indexOf(t2));
                return;
            }
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C19445910vm c19445910vmXV = xV();
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        c19445910vmXV.getClass();
        Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
        c19445910vmXV.A = listEmptyList;
        EventBus.getDefault().unregister(this);
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        long collectCount;
        AwemeStatistics statistics;
        super.onPageParamChange(videoCommentPageParam, z);
        if (z) {
            CollectUserInfoViewModel collectUserInfoViewModelAV = AV();
            if (collectUserInfoViewModelAV != null) {
                Aweme aweme = this.c;
                if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                    collectCount = statistics.getCollectCount();
                } else {
                    collectCount = 0;
                }
                collectUserInfoViewModelAV.j.setValue(Long.valueOf(collectCount));
            }
            List<T> list = xV().mItems;
            if (list != 0) {
                list.clear();
            }
            xV().notifyDataSetChanged();
        }
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int iLIZ;
        String string;
        String string2;
        String string3;
        int awemeType;
        String aid;
        long collectCount;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            this.p = CommentServiceImpl.LLLL().LJJIJIL(activity);
        }
        RecyclerView recyclerView = (RecyclerView) this.j.getValue();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext(), 1));
            recyclerView.setAdapter(xV());
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (this.p) {
            iLIZ = C847820X7p.LIZJ(R.color.__res_0x7f060198, context);
        } else {
            iLIZ = C847820X7p.LIZ(R.color.TextReverse3, context);
        }
        C19445910vm c19445910vmXV = xV();
        c19445910vmXV.b = iLIZ;
        c19445910vmXV.c = iLIZ;
        CommentCollectTabTextConfigSettings.LIZ.getClass();
        Lazy lazy = CommentCollectTabTextConfigSettings.LIZJ;
        String strLIZ = ((C19448010w7) lazy.getValue()).LIZ();
        if (strLIZ == null) {
            strLIZ = getString(R.string.__res_0x7f116e2f);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
        }
        c19445910vmXV.LLLLLIL(strLIZ);
        c19445910vmXV.o = this;
        boolean z = this.p;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setColorMode(z ? 1 : 0);
        String strLIZIZ = ((C19448010w7) lazy.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = getString(R.string.__res_0x7f116e2e);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        }
        DuxTextView duxTextViewZV = zV();
        duxTextViewZV.setText(strLIZIZ);
        duxTextViewZV.setMovementMethod(LinkMovementMethod.getInstance());
        builderCreateDefaultBuilder.setEmptyView(duxTextViewZV);
        DuxTextView duxTextViewZV2 = zV();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextViewZV2, new ACListenerS40S0100000_2(this, 3530));
        duxTextViewZV2.setText(R.string.__res_0x7f115413);
        builderCreateDefaultBuilder.setErrorView(duxTextViewZV2);
        this.o = builderCreateDefaultBuilder;
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setBuilder(this.o);
        }
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("key_collect_user_ids")) == null) {
            string = "";
        }
        this.f11864m = string;
        if (!TextUtils.isEmpty(string)) {
            this.n = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(this.f11864m, " ", "", false, 4, (Object) null), new String[]{"[", Constants.ACCEPT_TIME_SEPARATOR_SP, "]"}, false, 0, 6, (Object) null);
        }
        CollectUserInfoViewModel collectUserInfoViewModelAV = AV();
        if (collectUserInfoViewModelAV != null) {
            Aweme aweme = this.c;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                collectCount = statistics.getCollectCount();
            } else {
                collectCount = 0;
            }
            collectUserInfoViewModelAV.j.setValue(Long.valueOf(collectCount));
        }
        C19445910vm c19445910vmXV2 = xV();
        List<String> list = this.n;
        c19445910vmXV2.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c19445910vmXV2.A = list;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("key_notice_account_type")) == null) {
            string2 = "";
        }
        c19445910vmXV2.B = string2;
        c19445910vmXV2.z = this.c;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("key_previous_page")) == null) {
            string3 = "";
        }
        c19445910vmXV2.y = string3;
        CollectUserInfoViewModel collectUserInfoViewModelAV2 = AV();
        if (collectUserInfoViewModelAV2 != null) {
            collectUserInfoViewModelAV2.j.observe(getViewLifecycleOwner(), new C1314204yP(new ALambdaS922S0100000_38(this, 735)));
            collectUserInfoViewModelAV2.l.observe(getViewLifecycleOwner(), new C1314204yP(new ALambdaS922S0100000_38(this, 736)));
            collectUserInfoViewModelAV2.f11867m.observe(getViewLifecycleOwner(), new C1314204yP(new ALambdaS922S0100000_38(this, 737)));
            collectUserInfoViewModelAV2.n.observe(getViewLifecycleOwner(), new C1314204yP(new ALambdaS922S0100000_38(this, 738)));
            collectUserInfoViewModelAV2.o.observe(getViewLifecycleOwner(), new C1314204yP(new ALambdaS922S0100000_38(this, 739)));
        }
        EventBus.getDefault().register(this);
        CollectUserInfoViewModel collectUserInfoViewModelAV3 = AV();
        if (collectUserInfoViewModelAV3 != null) {
            Aweme aweme2 = this.c;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                str = aid;
            }
            Aweme aweme3 = this.c;
            if (aweme3 != null) {
                awemeType = aweme3.getAwemeType();
            } else {
                awemeType = 0;
            }
            String fromUsers = this.f11864m;
            Intrinsics.checkNotNullParameter(fromUsers, "fromUsers");
            collectUserInfoViewModelAV3.f = str;
            collectUserInfoViewModelAV3.g = awemeType;
            collectUserInfoViewModelAV3.h = fromUsers;
            collectUserInfoViewModelAV3.refresh();
        }
        DmtStatusView statusView2 = getStatusView();
        if (statusView2 != null) {
            statusView2.showLoading();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aa2, null, false);
    }
}
