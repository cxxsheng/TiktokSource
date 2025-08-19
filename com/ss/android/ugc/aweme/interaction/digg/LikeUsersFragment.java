package com.ss.android.ugc.aweme.interaction.digg;

import X.C0W2H;
import X.C1046100dDh;
import X.C1052020dNF;
import X.C19444410vX;
import X.C19445810vl;
import X.C194814113p;
import X.C194815113q;
import X.C21629419e5;
import X.InterfaceC1057810dWa;
import X.InterfaceC1248404nn;
import X.InterfaceC1512505pI;
import X.InterfaceC194816113r;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class LikeUsersFragment extends AbsFragment implements InterfaceC194816113r, InterfaceC1512505pI, InterfaceC1057810dWa {
    public static final /* synthetic */ int F = 0;
    public long A;
    public IUserActiveViewModel D;
    public boolean E;
    public InterfaceC1248404nn d;
    public int p;
    public long r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10945t;
    public String w;
    public DmtStatusView.Builder x;
    public ICommentListPageContainer y;
    public VideoCommentPageParam z;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 415));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 410));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 414));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 412));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 413));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 411));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(401));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10944m = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 409));
    public final C194815113q n = new C194815113q();
    public String o = "";
    public String q = "";
    public String u = "";
    public String v = "";
    public List<String> B = new ArrayList();
    public int C = 7;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/interaction/digg/LikeUsersFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LikeUsersFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC194816113r
    public final void Qh() {
        vV().showLoadMoreLoading();
    }

    @Override // X.InterfaceC194816113r
    public final void onLoadLikeUserLoading() {
        getMStatusView().showLoading();
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return getMRecyclerView();
    }

    public final RecyclerView getMRecyclerView() {
        return (RecyclerView) this.j.getValue();
    }

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.g.getValue();
    }

    public final void jC() {
        resetStatus();
        this.n.LIZJ(this.p, this.o, this.q);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        this.n.LIZLLL(this.p, null, this.o, this.q);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (wV()) {
            this.A = System.currentTimeMillis();
        }
    }

    public final C19444410vX vV() {
        return (C19444410vX) this.f10944m.getValue();
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1150c3, CommentDisplayHelper.getDisplayCount(Long.valueOf(this.r)));
    }

    public final boolean isDarkMode() {
        if (getActivity() != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJIJIL(activity);
        }
        return false;
    }

    public final boolean isLightOrDarkMode() {
        if (getActivity() != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJII(activity);
        }
        return false;
    }

    public final boolean wV() {
        ICommentListPageContainer iCommentListPageContainer;
        if (!isVisible() || !getUserVisibleHint() || (iCommentListPageContainer = this.y) == null || !iCommentListPageContainer.isShowing()) {
            return false;
        }
        return true;
    }

    public final void AV() {
        if (!TextUtils.isEmpty(this.q)) {
            this.B = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(this.q, " ", "", false, 4, (Object) null), new String[]{"[", Constants.ACCEPT_TIME_SEPARATOR_SP, "]"}, false, 0, 6, (Object) null));
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C194815113q c194815113q = this.n;
        if (c194815113q.LIZ != null) {
            c194815113q.LIZ = null;
        }
        if (c194815113q.LIZIZ != null) {
            c194815113q.LIZIZ = null;
        }
        IUserActiveViewModel iUserActiveViewModel = this.D;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        EventBusWrapper.unregister(this);
        ((LinkedHashMap) this.c).clear();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (wV() && this.A > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.A;
            if (jCurrentTimeMillis < 0) {
                return;
            }
            zV(jCurrentTimeMillis);
            this.A = 0L;
        }
    }

    public final void resetStatus() {
        DmtStatusView.Builder builder = this.x;
        if (builder != null) {
            String string = getString(R.string.__res_0x7f112b44);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            builder.setEmptyView(uV(string));
            getMStatusView().setBuilder(this.x);
        }
    }

    public final DmtTextView getStatusTextView() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (isLightOrDarkMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        } else if (isDarkMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        }
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        dmtTextView.setTextSize(2, 14.0f);
        return dmtTextView;
    }

    @Override // X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.y = commentListPageContainer;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment
    public final void setUserVisibleHintCompat(boolean z) {
        super.setUserVisibleHintCompat(z);
        IUserActiveViewModel iUserActiveViewModel = this.D;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    public final View uV(CharSequence charSequence) {
        DmtTextView statusTextView = getStatusTextView();
        statusTextView.setText(charSequence);
        statusTextView.setMovementMethod(LinkMovementMethod.getInstance());
        return statusTextView;
    }

    @Override // X.InterfaceC194816113r
    public final void cL(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        getMRecyclerView().setVisibility(8);
        getMStatusView().showError();
    }

    @Override // X.InterfaceC194816113r
    public final void d6(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        vV().LLLLLLLZIL(getMRecyclerView(), false);
    }

    @Subscribe
    public final void favoriteSettingChange(C0W2H modifyFavoriteSettingEvent) {
        Intrinsics.checkNotNullParameter(modifyFavoriteSettingEvent, "modifyFavoriteSettingEvent");
        C19444410vX c19444410vXVV = vV();
        c19444410vXVV.setShowFooter(true);
        c19444410vXVV.clearData();
        c19444410vXVV.E.clear();
        ((HashSet) c19444410vXVV.G).clear();
        jC();
    }

    @Subscribe
    public final void onEvent(C1046100dDh changedEvent) {
        Intrinsics.checkNotNullParameter(changedEvent, "changedEvent");
        if (getMRecyclerView() != null && TextUtils.equals(changedEvent.LIZ, this.o)) {
            getMRecyclerView().scrollToPosition(0);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        VideoCommentPageParam videoCommentPageParam = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("page_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof VideoCommentPageParam) {
            videoCommentPageParam = (VideoCommentPageParam) serializable;
        }
        this.z = videoCommentPageParam;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    @Override // X.InterfaceC1057810dWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTabSelected(java.lang.String r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r3.z
            r2 = 0
            if (r0 == 0) goto L31
            java.lang.String r1 = r0.getEnterMethod()
        L9:
            java.lang.String r0 = "click_interaction_like_tag"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L21
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r3.z
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.getEnterMethod()
        L19:
            java.lang.String r0 = "click_interaction_tag"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L29
        L21:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r3.z
            if (r0 == 0) goto L2d
            java.lang.String r4 = r0.getEnterMethod()
        L29:
            r3.xV(r4)
            return
        L2d:
            r4 = r2
            goto L29
        L2f:
            r1 = r2
            goto L19
        L31:
            r1 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment.onTabSelected(java.lang.String):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        Number numberValueOf;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13) {
            long j = this.r;
            Aweme aweme = this.s;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                numberValueOf = Long.valueOf(statistics.getDiggCount());
            } else {
                numberValueOf = 0;
            }
            if (!(numberValueOf instanceof Long) || j != numberValueOf.longValue()) {
                ICommentListPageContainer iCommentListPageContainer = this.y;
                if (iCommentListPageContainer != null) {
                    iCommentListPageContainer.Lo(this);
                }
                jC();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            this.A = System.currentTimeMillis();
            return;
        }
        if (this.A == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.A;
        if (jCurrentTimeMillis < 0) {
            return;
        }
        zV(jCurrentTimeMillis);
        this.A = 0L;
    }

    public final void zV(long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.u);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_like_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment", "com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment", "sendClosePageEvent", "(J)V", "0");
    }

    @Override // X.InterfaceC194816113r
    public final void Wn(boolean z) {
        String enterFrom;
        if (z && !this.E && wV()) {
            this.E = true;
            String stringValue = SettingsManager.getInstance().getStringValue("social_insert_digg_cancel_toast", "仅展示未取消的点赞");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            Context context = getContext();
            if (context != null && !StringsKt__StringsKt.isBlank(stringValue)) {
                DuxToast.showText(context, stringValue);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            VideoCommentPageParam videoCommentPageParam = this.z;
            String groupId = null;
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            VideoCommentPageParam videoCommentPageParam2 = this.z;
            if (videoCommentPageParam2 != null) {
                groupId = videoCommentPageParam2.getGroupId();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_like_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment", "com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment", "mobNoticeLikeToast", "()V", "0");
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentRootChange(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        String aid;
        int awemeType;
        long diggCount;
        AwemeStatistics statistics;
        String aid2 = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        vV().D = awemeLIZIZ;
        String str = this.o;
        if (awemeLIZIZ != null) {
            aid2 = awemeLIZIZ.getAid();
        }
        if (Intrinsics.areEqual(str, aid2)) {
            return;
        }
        this.s = awemeLIZIZ;
        if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
            aid = "";
        }
        this.o = aid;
        if (awemeLIZIZ != null) {
            awemeType = awemeLIZIZ.getAwemeType();
        } else {
            awemeType = 0;
        }
        this.p = awemeType;
        if (awemeLIZIZ != null && (statistics = awemeLIZIZ.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.r = diggCount;
        ICommentListPageContainer iCommentListPageContainer = this.y;
        if (iCommentListPageContainer != null) {
            iCommentListPageContainer.Lo(this);
        }
        C19444410vX c19444410vXVV = vV();
        c19444410vXVV.setShowFooter(true);
        c19444410vXVV.clearData();
        c19444410vXVV.E.clear();
        ((HashSet) c19444410vXVV.G).clear();
        resetStatus();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xV(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment.xV(java.lang.String):void");
    }

    public final void BV(View view, boolean z) {
        int iDp2px;
        int iDp2px2;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                if (z) {
                    iDp2px2 = UnitUtils.dp2px(80.0d);
                } else {
                    iDp2px2 = UnitUtils.dp2px(60.0d);
                }
                layoutParams.height = iDp2px2;
            }
            if (view != null) {
                view.requestLayout();
                if (z && !((ILargeFontModeService) this.l.getValue()).isLargeFontMode()) {
                    iDp2px = UnitUtils.dp2px(20.0d);
                } else {
                    iDp2px = 0;
                }
                view.setPadding(0, 0, 0, iDp2px);
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (getUserVisibleHint() && isVisible() && this.A > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.A;
            if (jCurrentTimeMillis < 0) {
                return;
            }
            zV(jCurrentTimeMillis);
            this.A = 0L;
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        String str;
        AwemeStatistics statistics;
        String enterFrom;
        if (getUserVisibleHint() && isVisible()) {
            this.A = System.currentTimeMillis();
        }
        String enterMethod = null;
        if (num != null) {
            if (num.intValue() == 2) {
                str = "like_list";
            } else if (num.intValue() == 1) {
                str = UGCMonitor.EVENT_COMMENT;
            } else if (num.intValue() != 3) {
                return;
            } else {
                str = "";
            }
            Aweme aweme = this.s;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                long commentCount = statistics.getCommentCount();
                long diggCount = statistics.getDiggCount();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                VideoCommentPageParam videoCommentPageParam = this.z;
                if (videoCommentPageParam != null) {
                    enterFrom = videoCommentPageParam.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                VideoCommentPageParam videoCommentPageParam2 = this.z;
                if (videoCommentPageParam2 != null) {
                    enterMethod = videoCommentPageParam2.getEnterMethod();
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                eventMapBuilderNewBuilder.appendParam("landing_page", str);
                eventMapBuilderNewBuilder.appendParam("comment_cnt", commentCount);
                eventMapBuilderNewBuilder.appendParam("like_cnt", diggCount);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_comment_and_like", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment", "com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment", "sendMobShowCommentAndLike", "(Ljava/lang/String;)V", "0");
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        String insertLikeUserIds;
        Aweme aweme;
        RelationDynamicLabel relationLabel;
        Map<String, Object> extra;
        String str = "";
        if (!z) {
            if (videoCommentPageParam != null && (extra = videoCommentPageParam.getExtra()) != null && Intrinsics.areEqual(extra.get("should_send_mob_when_same_aweme"), (Object) 2)) {
                if (Intrinsics.areEqual(videoCommentPageParam.getEnterMethod(), "click_interaction_like_tag")) {
                    xV("click_interaction_like_tag");
                } else {
                    xV("click_label");
                }
            }
            getContext();
            vV().getBasicItemCount();
            if (videoCommentPageParam == null || (insertLikeUserIds = videoCommentPageParam.getInsertLikeUserIds()) == null) {
                insertLikeUserIds = "";
            }
            if (Intrinsics.areEqual(insertLikeUserIds, this.q) && ((aweme = this.s) == null || (relationLabel = aweme.getRelationLabel()) == null || relationLabel.subType != 1)) {
                return;
            }
        }
        this.z = videoCommentPageParam;
        if (videoCommentPageParam != null) {
            String insertLikeUserIds2 = videoCommentPageParam.getInsertLikeUserIds();
            if (insertLikeUserIds2 == null) {
                insertLikeUserIds2 = "";
            }
            this.q = insertLikeUserIds2;
            AV();
            String eventType = videoCommentPageParam.getEventType();
            if (eventType != null) {
                str = eventType;
            }
            this.u = str;
            this.w = videoCommentPageParam.getNoticeAccountType();
            C19444410vX c19444410vXVV = vV();
            List<String> highLightUserList = this.B;
            c19444410vXVV.getClass();
            Intrinsics.checkNotNullParameter(highLightUserList, "highLightUserList");
            c19444410vXVV.E = highLightUserList;
            String previousPage = this.u;
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            c19444410vXVV.z = previousPage;
            c19444410vXVV.B = videoCommentPageParam.getNoticeAccountType();
        }
        jC();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0145 A[PHI: r0 r13
      0x0145: PHI (r0v31 java.lang.String) = (r0v11 java.lang.String), (r0v36 java.lang.String), (r0v41 java.lang.String) binds: [B:62:0x0141, B:56:0x0125, B:22:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0145: PHI (r13v6 java.lang.String) = (r13v12 java.lang.String), (r13v13 java.lang.String), (r13v14 java.lang.String) binds: [B:62:0x0141, B:56:0x0125, B:22:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC194816113r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence dR(int r12, java.lang.String r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment.dR(int, java.lang.String):java.lang.CharSequence");
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        boolean z;
        String strJoinToString$default;
        String string2;
        String string3;
        String string4;
        int i;
        long j;
        boolean z2;
        String string5;
        int i2;
        IImUserActiveService userActiveStatusService;
        String string6;
        List list;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("likeUsers")) == null) {
            string = "";
        }
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        IUserActiveViewModel iUserActiveViewModelLIZJ = null;
        if (!z || (list = GsonUtil.toList(string, User[].class)) == null || list.isEmpty()) {
            strJoinToString$default = "";
        } else {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, (LikeUsersFragment$initParams$1) new Function1<User, CharSequence>() { // from class: com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment$initParams$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(User user) {
                    User it = user;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String uid = it.getUid();
                    if (uid == null) {
                        return "";
                    }
                    return uid;
                }
            }, 24, null);
        }
        this.q = strJoinToString$default;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("previousPage")) == null) {
            string2 = "";
        }
        this.u = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("likeUserIds")) == null) {
            string3 = "";
        }
        if (string3.length() != 0) {
            this.q = string3;
        }
        AV();
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("enterFrom")) == null) {
            string4 = "";
        }
        this.v = string4;
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string6 = arguments5.getString("awemeAid")) != null) {
            str = string6;
        }
        this.o = str;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            i = arguments6.getInt("awemeType");
        } else {
            i = 0;
        }
        this.p = i;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            j = arguments7.getLong("awemeLikeCount");
        } else {
            j = 0;
        }
        this.r = j;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            z2 = arguments8.getBoolean("keyShowTitle", true);
        } else {
            z2 = true;
        }
        this.f10945t = z2;
        this.s = AwemeService.LJIJI().getAwemeById(this.o);
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            string5 = arguments9.getString("account_type");
        } else {
            string5 = null;
        }
        this.w = string5;
        if (this.D == null) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(getActivity(), UserActiveFetchScene.SHARE_PULL);
            }
            this.D = iUserActiveViewModelLIZJ;
            if (iUserActiveViewModelLIZJ != null) {
                if (isDarkMode()) {
                    i2 = 1;
                } else if (isLightOrDarkMode()) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
                iUserActiveViewModelLIZJ.QE(i2);
            }
        }
        getMRecyclerView().setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        C19444410vX c19444410vXVV = vV();
        c19444410vXVV.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c19444410vXVV.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c19444410vXVV.LLLLLIL(appContextManager.getApplicationContext().getText(R.string.__res_0x7f11226e).toString());
        String previousPage = this.u;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        c19444410vXVV.z = previousPage;
        String enterFrom = this.v;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        c19444410vXVV.A = enterFrom;
        List<String> highLightUserList = this.B;
        Intrinsics.checkNotNullParameter(highLightUserList, "highLightUserList");
        c19444410vXVV.E = highLightUserList;
        c19444410vXVV.B = this.w;
        getMRecyclerView().setAdapter(vV());
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setColorMode(0);
        String string7 = getString(R.string.__res_0x7f112b44);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        builderCreateDefaultBuilder.setEmptyView(uV(string7));
        DmtTextView statusTextView = getStatusTextView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statusTextView, new ACListenerS40S0100000_2(this, 2986));
        statusTextView.setText(R.string.load_status_click_retry);
        builderCreateDefaultBuilder.setErrorView(statusTextView);
        this.x = builderCreateDefaultBuilder;
        getMStatusView().setBuilder(this.x);
        if (!this.f10945t) {
            ((View) this.h.getValue()).setVisibility(8);
        }
        Context context2 = getContext();
        if (context2 == null) {
            context2 = appContextManager.getApplicationContext();
        }
        if (isLightOrDarkMode()) {
            ((TextView) this.e.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060095));
            ((ImageView) this.f.getValue()).setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.__res_0x7f080ec3));
            ((View) this.k.getValue()).setBackgroundResource(R.drawable.__res_0x7f080eb0);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060198);
            vV().b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            vV().c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        } else if (isDarkMode()) {
            ((TextView) this.e.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060095));
            ((ImageView) this.f.getValue()).setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.__res_0x7f080ec3));
            ((View) this.k.getValue()).setBackgroundResource(R.drawable.__res_0x7f080eb0);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060096);
            vV().b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
            vV().c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        } else {
            ((TextView) this.e.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse));
        }
        vV().o = this;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f.getValue(), new ACListenerS40S0100000_2(this, 2987));
        C194815113q c194815113q = this.n;
        c194815113q.LIZ = new C194814113p(c194815113q, this.z);
        C194815113q c194815113q2 = this.n;
        c194815113q2.getClass();
        c194815113q2.LIZIZ = this;
        jC();
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0455, viewGroup, false);
    }

    @Override // X.InterfaceC194816113r
    public final void Cx(boolean z, boolean z2, CharSequence noDiggOrVcdInfoText, long j) {
        Intrinsics.checkNotNullParameter(noDiggOrVcdInfoText, "noDiggOrVcdInfoText");
        if (j != this.r) {
            this.r = j;
            ICommentListPageContainer iCommentListPageContainer = this.y;
            if (iCommentListPageContainer != null) {
                iCommentListPageContainer.Lo(this);
            }
        }
        if (z) {
            getMStatusView().reset();
            vV().x = z;
            vV().setShowFooter(false);
            vV().LLLLZIL();
            return;
        }
        vV().clearData();
        if (z2) {
            DmtStatusView.Builder builder = this.x;
            if (builder != null) {
                builder.setEmptyView(uV(noDiggOrVcdInfoText));
            }
            getMStatusView().setBuilder(this.x);
        }
        getMStatusView().showEmpty();
    }

    @Override // X.InterfaceC194816113r
    public final void Sh(CharSequence noDiggOrVcdInfoText, List list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(noDiggOrVcdInfoText, "noDiggOrVcdInfoText");
        C19444410vX c19444410vXVV = vV();
        c19444410vXVV.getClass();
        if (!list.isEmpty()) {
            c19444410vXVV.mItems.addAll(list);
            c19444410vXVV.LLLLZI(c19444410vXVV.mItems);
        }
        IUserActiveViewModel iUserActiveViewModel = this.D;
        if (iUserActiveViewModel != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C19445810vl) it.next()).LIZIZ);
            }
            iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), UserActiveFetchScene.SHARE_PULL, 1);
        }
        Collection collection = vV().mItems;
        if ((collection == null || collection.isEmpty()) && list.isEmpty()) {
            if (z) {
                vV().LLLLZIL();
                return;
            }
            if (z2) {
                DmtStatusView.Builder builder = this.x;
                if (builder != null) {
                    builder.setEmptyView(uV(noDiggOrVcdInfoText));
                }
                getMStatusView().setBuilder(this.x);
            }
            getMStatusView().showEmpty();
            return;
        }
        if (z && !list.isEmpty()) {
            vV().resetLoadMoreState();
            return;
        }
        C19444410vX c19444410vXVV2 = vV();
        if (!z2) {
            noDiggOrVcdInfoText = AppContextManager.INSTANCE.getApplicationContext().getText(R.string.__res_0x7f11226e).toString();
        }
        c19444410vXVV2.LLLLLILLIL(noDiggOrVcdInfoText);
        vV().LLLLLJLJLL(LinkMovementMethod.getInstance());
        vV().LLLLLLLLLL();
    }

    @Override // X.InterfaceC194816113r
    public final void Fp(List<C19445810vl> list, boolean z, boolean z2, CharSequence noDiggOrVcdInfoText, long j) {
        Intrinsics.checkNotNullParameter(noDiggOrVcdInfoText, "noDiggOrVcdInfoText");
        if (getMRecyclerView().getVisibility() != 0) {
            getMRecyclerView().setVisibility(0);
        }
        if (j != this.r) {
            this.r = j;
            ICommentListPageContainer iCommentListPageContainer = this.y;
            if (iCommentListPageContainer != null) {
                iCommentListPageContainer.Lo(this);
            }
        }
        vV().setData(list);
        IUserActiveViewModel iUserActiveViewModel = this.D;
        if (iUserActiveViewModel != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<C19445810vl> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().LIZIZ);
            }
            iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), UserActiveFetchScene.SHARE_PULL, 0);
        }
        getMStatusView().reset();
        if (z) {
            vV().resetLoadMoreState();
            return;
        }
        C19444410vX c19444410vXVV = vV();
        if (!z2) {
            noDiggOrVcdInfoText = AppContextManager.INSTANCE.getApplicationContext().getText(R.string.__res_0x7f11226e).toString();
        }
        c19444410vXVV.LLLLLILLIL(noDiggOrVcdInfoText);
        vV().LLLLLJLJLL(LinkMovementMethod.getInstance());
        vV().LLLLLLLLLL();
    }
}
