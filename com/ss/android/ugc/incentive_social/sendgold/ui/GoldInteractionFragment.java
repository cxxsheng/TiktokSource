package com.ss.android.ugc.incentive_social.sendgold.ui;

import X.AbstractC2184831AVy;
import X.C1052020dNF;
import X.C1065180diT;
import X.C1318704z8;
import X.C1621630sBy;
import X.C1AWE;
import X.C1AWF;
import X.C2184611AVc;
import X.C2184721AVn;
import X.InterfaceC1057810dWa;
import X.InterfaceC1057900dWj;
import X.InterfaceC1512505pI;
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
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GoldInteractionFragment extends AbsFragment implements InterfaceC1057810dWa, InterfaceC1512505pI {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f14043m = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public Aweme d;
    public String e;
    public VideoCommentPageParam f;
    public ICommentListPageContainer g;
    public boolean h;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/incentive_social/sendgold/ui/GoldInteractionFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoldInteractionFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
    }

    @Override // X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return (RecyclerView) _$_findCachedViewById(R.id.rou);
    }

    public final C2184611AVc uV() {
        return (C2184611AVc) this.k.getValue();
    }

    public final C2184721AVn vV() {
        return (C2184721AVn) this.l.getValue();
    }

    public GoldInteractionFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 1023));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 1024));
    }

    public final DmtTextView getStatusTextView() {
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        return dmtTextView;
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        String uid;
        String authorUid;
        String strLIZ;
        C1AWF c1awf = new Object() { // from class: X.1AWF
        };
        User curUser = AccountProxyService.userService().getCurUser();
        String str = "";
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        Aweme aweme = this.d;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        boolean zEquals = TextUtils.equals(uid, authorUid);
        c1awf.getClass();
        C1AWE c1awe = (C1AWE) SettingsManager.getInstance().getValueSafely("comment_gold_tab_config", C1AWE.class, null);
        if (!zEquals ? !(c1awe == null || (strLIZ = c1awe.LIZ()) == null) : !(c1awe == null || (strLIZ = c1awe.LIZIZ()) == null)) {
            str = strLIZ;
        }
        if (TextUtils.isEmpty(str)) {
            return "金币";
        }
        return str;
    }

    public final void jC() {
        String aid;
        Object liteInfoV2;
        String aid2;
        String str;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteStruct liteInfoV23;
        String authorUid;
        ((DmtStatusView) _$_findCachedViewById(R.id._4q0_res_0x7f0ac754)).showLoading();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRefresh, aid:");
        Aweme aweme = this.d;
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        sb.append(" sendGold, liteInfo:");
        Aweme aweme2 = this.d;
        if (aweme2 == null || (liteInfoV2 = aweme2.getLiteInfoV2()) == null) {
            liteInfoV2 = "";
        }
        sb.append(liteInfoV2);
        ALog.i("GoldInteractionFragment", StringBuilderCache.release(sb));
        C2184721AVn c2184721AVnVV = vV();
        if (c2184721AVnVV != null) {
            Aweme aweme3 = this.d;
            if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
                aid2 = "";
            }
            Aweme aweme4 = this.d;
            if (aweme4 != null && (authorUid = aweme4.getAuthorUid()) != null) {
                str2 = authorUid;
            }
            Aweme aweme5 = this.d;
            String str3 = null;
            if (aweme5 != null && (liteInfoV23 = aweme5.getLiteInfoV2()) != null) {
                str = liteInfoV23.taskToken;
            } else {
                str = null;
            }
            Aweme aweme6 = this.d;
            if (aweme6 != null && (liteInfoV22 = aweme6.getLiteInfoV2()) != null) {
                str3 = liteInfoV22.coinTabSource;
            }
            c2184721AVnVV.Yk1(aid2, str2, str, str3, false);
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        String aid;
        String authorUid;
        String str;
        AwemeLiteStruct liteInfoV2;
        String str2;
        AwemeLiteStruct liteInfoV22;
        C2184721AVn c2184721AVnVV = vV();
        if (c2184721AVnVV != null) {
            Aweme aweme = this.d;
            String str3 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Aweme aweme2 = this.d;
            if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                authorUid = "";
            }
            Aweme aweme3 = this.d;
            if (aweme3 == null || (liteInfoV22 = aweme3.getLiteInfoV2()) == null || (str = liteInfoV22.taskToken) == null) {
                str = "";
            }
            Aweme aweme4 = this.d;
            if (aweme4 != null && (liteInfoV2 = aweme4.getLiteInfoV2()) != null && (str2 = liteInfoV2.coinTabSource) != null) {
                str3 = str2;
            }
            c2184721AVnVV.bl1(aid, authorUid, str, str3);
        }
        uV().showLoadMoreLoading();
    }

    @Override // X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.g = commentListPageContainer;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && this.h && !this.j && getUserVisibleHint()) {
            jC();
            this.j = true;
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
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

    @Override // X.InterfaceC1057810dWa
    public final void onCommentRootChange(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        NextLiveData<Long> nextLiveData;
        long j;
        AwemeStatistics statistics;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        this.j = false;
        this.d = awemeLIZIZ;
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id._4q0_res_0x7f0ac754);
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        C2184611AVc c2184611AVcUV = uV();
        c2184611AVcUV.setShowFooter(true);
        c2184611AVcUV.clearData();
        if (this.h && isAdded()) {
            C2184721AVn c2184721AVnVV = vV();
            if (c2184721AVnVV != null) {
                c2184721AVnVV.g = this.d;
            }
            C2184721AVn c2184721AVnVV2 = vV();
            if (c2184721AVnVV2 != null && (nextLiveData = c2184721AVnVV2.c) != null) {
                Aweme aweme = this.d;
                if (aweme == null || (statistics = aweme.getStatistics()) == null || (j = statistics.admireCount) == null) {
                    j = 0L;
                }
                nextLiveData.setValue(j);
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        Map<String, Object> extra;
        String insertRefId;
        C2184721AVn c2184721AVnVV;
        String enterFrom;
        this.f = videoCommentPageParam;
        if (videoCommentPageParam != null) {
            this.e = videoCommentPageParam.getNoticeAccountType();
        }
        if (this.h && isAdded()) {
            C2184721AVn c2184721AVnVV2 = vV();
            if (c2184721AVnVV2 != null) {
                VideoCommentPageParam videoCommentPageParam2 = this.f;
                if (videoCommentPageParam2 == null || (enterFrom = videoCommentPageParam2.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                c2184721AVnVV2.k = enterFrom;
            }
            VideoCommentPageParam videoCommentPageParam3 = this.f;
            if (videoCommentPageParam3 != null && (insertRefId = videoCommentPageParam3.getInsertRefId()) != null && (c2184721AVnVV = vV()) != null) {
                c2184721AVnVV.j = insertRefId;
            }
            VideoCommentPageParam videoCommentPageParam4 = this.f;
            if (videoCommentPageParam4 != null && (extra = videoCommentPageParam4.getExtra()) != null && Intrinsics.areEqual(extra.get("force_refresh_gold_tab"), Boolean.TRUE)) {
                DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id._4q0_res_0x7f0ac754);
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
                C2184611AVc c2184611AVcUV = uV();
                c2184611AVcUV.setShowFooter(true);
                c2184611AVcUV.clearData();
                jC();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int locatePageType;
        String string;
        NextLiveData<Long> nextLiveData;
        long j;
        AwemeStatistics statistics;
        NextLiveData<AbstractC2184831AVy> nextLiveData2;
        String insertRefId;
        C2184721AVn c2184721AVnVV;
        String enterFrom;
        String enterFrom2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rou);
        recyclerView.setAdapter(uV());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(getActivity()));
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id._4q0_res_0x7f0ac754);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
        DmtTextView statusTextView = getStatusTextView();
        statusTextView.setText("暂无金币互动");
        statusTextView.setMovementMethod(LinkMovementMethod.getInstance());
        builderCreateDefaultBuilder.setEmptyView(statusTextView);
        DmtTextView statusTextView2 = getStatusTextView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statusTextView2, new ACListenerS40S0100000_2(this, 4458));
        statusTextView2.setText(getString(R.string.load_status_click_retry));
        builderCreateDefaultBuilder.setErrorView(statusTextView2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f06016f);
        uV().b = iLJ;
        uV().c = iLJ;
        uV().LLLLLILLIL(getResources().getString(R.string.__res_0x7f11226e));
        AccountProxyService.userService().getCurUser();
        this.h = true;
        C2184721AVn c2184721AVnVV2 = vV();
        String str = "";
        if (c2184721AVnVV2 != null) {
            VideoCommentPageParam videoCommentPageParam = this.f;
            if (videoCommentPageParam == null || (enterFrom2 = videoCommentPageParam.getEnterFrom()) == null) {
                enterFrom2 = "";
            }
            c2184721AVnVV2.h = enterFrom2;
        }
        VideoCommentPageParam videoCommentPageParam2 = this.f;
        if (videoCommentPageParam2 != null) {
            locatePageType = videoCommentPageParam2.getLocatePageType();
        } else {
            locatePageType = 1;
        }
        C2184721AVn c2184721AVnVV3 = vV();
        if (c2184721AVnVV3 != null) {
            InterfaceC1057900dWj.LIZ.getClass();
            String strLIZ = C1065180diT.LIZ(locatePageType);
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            c2184721AVnVV3.i = strLIZ;
        }
        C2184721AVn c2184721AVnVV4 = vV();
        if (c2184721AVnVV4 != null) {
            c2184721AVnVV4.g = this.d;
        }
        C2184721AVn c2184721AVnVV5 = vV();
        if (c2184721AVnVV5 != null) {
            VideoCommentPageParam videoCommentPageParam3 = this.f;
            if (videoCommentPageParam3 != null && (enterFrom = videoCommentPageParam3.getEnterFrom()) != null) {
                str = enterFrom;
            }
            c2184721AVnVV5.k = str;
        }
        VideoCommentPageParam videoCommentPageParam4 = this.f;
        if (videoCommentPageParam4 != null && (insertRefId = videoCommentPageParam4.getInsertRefId()) != null && (c2184721AVnVV = vV()) != null) {
            c2184721AVnVV.j = insertRefId;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("account_type");
        } else {
            string = null;
        }
        this.e = string;
        uV().o = this;
        C2184721AVn c2184721AVnVV6 = vV();
        if (c2184721AVnVV6 != null && (nextLiveData2 = c2184721AVnVV6.a) != null) {
            nextLiveData2.observe(this, new C1318704z8(new ALambdaS930S0100000_46(this, 812)));
        }
        C2184721AVn c2184721AVnVV7 = vV();
        if (c2184721AVnVV7 != null && (nextLiveData = c2184721AVnVV7.c) != null) {
            Aweme aweme = this.d;
            if (aweme == null || (statistics = aweme.getStatistics()) == null || (j = statistics.admireCount) == null) {
                j = 0L;
            }
            nextLiveData.setValue(j);
        }
        if (this.h && !this.j && getUserVisibleHint()) {
            jC();
            this.j = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d148f, viewGroup, false);
    }
}
