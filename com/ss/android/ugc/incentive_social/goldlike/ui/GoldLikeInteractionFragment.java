package com.ss.android.ugc.incentive_social.goldlike.ui;

import X.AbstractC1060640db9;
import X.AbstractC2184831AVy;
import X.C05HM;
import X.C1065180diT;
import X.C1621630sBy;
import X.C1AW4;
import X.C1AW9;
import X.C779860Ubl;
import X.C847820X7p;
import X.InterfaceC1057900dWj;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class GoldLikeInteractionFragment extends AbstractC1060640db9 implements InterfaceC1512505pI {
    public static final /* synthetic */ int q = 0;
    public String j;
    public long l;
    public boolean n;
    public final Lazy o;
    public final Lazy p;
    public Map<Integer, View> h = new LinkedHashMap();
    public List<String> k = CollectionsKt__CollectionsKt.emptyList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f14041m = CollectionsKt__CollectionsKt.arrayListOf("comment_button", "message", "barrage");

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/incentive_social/goldlike/ui/GoldLikeInteractionFragment";
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoldLikeInteractionFragment";
    }

    @Override // X.AbstractC1060640db9
    public final int uV() {
        return 11;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.h.clear();
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return (RecyclerView) _$_findCachedViewById(R.id.j51);
    }

    public final C1AW4 xV() {
        return (C1AW4) this.p.getValue();
    }

    public final C1AW9 zV() {
        return (C1AW9) this.o.getValue();
    }

    public GoldLikeInteractionFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 1016));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 1015));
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
        String displayCount;
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (iGoldLikeInteractionLIZ == null || (displayCount = iGoldLikeInteractionLIZ.getDisplayCount(Long.valueOf(this.l))) == null || Intrinsics.areEqual(displayCount, "0")) {
            displayCount = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(this.c).getTitle());
        sb.append(' ');
        sb.append(displayCount);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        String aid;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        String str;
        xV().showLoadMoreLoading();
        C1AW9 c1aw9ZV = zV();
        if (c1aw9ZV != null) {
            Aweme aweme = this.c;
            String str2 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Aweme aweme2 = this.c;
            if (aweme2 != null && (liteInfoV2 = aweme2.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null && (str = awemeLiteInteractionStruct.itemToken) != null) {
                str2 = str;
            }
            c1aw9ZV.Yk1(aid, str2, c1aw9ZV.j, true);
        }
    }

    @Override // X.AbstractC1060640db9
    public final void refresh() {
        String aid;
        Object liteInfoV2;
        String aid2;
        String str;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh aid:");
        Aweme aweme = this.c;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        sb.append(" liteInfo:");
        Aweme aweme2 = this.c;
        if (aweme2 == null || (liteInfoV2 = aweme2.getLiteInfoV2()) == null) {
            liteInfoV2 = "";
        }
        sb.append(liteInfoV2);
        C779860Ubl.LIZJ("GoldLikeInteractionFragment", StringBuilderCache.release(sb));
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.j59);
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        C1AW9 c1aw9ZV = zV();
        if (c1aw9ZV != null) {
            Aweme aweme3 = this.c;
            if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
                aid2 = "";
            }
            Aweme aweme4 = this.c;
            if (aweme4 == null || (liteInfoV22 = aweme4.getLiteInfoV2()) == null || (awemeLiteInteractionStruct = liteInfoV22.awemeLiteInteractionInfo) == null || (str = awemeLiteInteractionStruct.itemToken) == null) {
                str = "";
            }
            c1aw9ZV.j = "";
            c1aw9ZV.i = 0;
            c1aw9ZV.k = "0";
            c1aw9ZV.Yk1(aid2, str, "", false);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.h.get(Integer.valueOf(i));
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

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        Map<String, Object> extra;
        String previousPage;
        String enterFrom;
        C1AW9 c1aw9ZV;
        String insertRefId;
        long j;
        C1AW9 c1aw9ZV2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        super.onPageParamChange(videoCommentPageParam, z);
        if (z) {
            Aweme aweme = this.c;
            if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
                j = awemeLiteInteractionStruct.diggNum;
            } else {
                j = 0;
            }
            this.l = j;
            ICommentListPageContainer iCommentListPageContainer = this.g;
            if (iCommentListPageContainer != null) {
                iCommentListPageContainer.Lo(this);
            }
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.j59);
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            C1AW4 c1aw4XV = xV();
            c1aw4XV.setShowFooter(true);
            c1aw4XV.clearData();
            if (this.e && isAdded() && (c1aw9ZV2 = zV()) != null) {
                c1aw9ZV2.c = this.c;
            }
        }
        if (videoCommentPageParam != null) {
            this.j = videoCommentPageParam.getNoticeAccountType();
        }
        VideoCommentPageParam videoCommentPageParam2 = this.d;
        if (videoCommentPageParam2 != null && (insertRefId = videoCommentPageParam2.getInsertRefId()) != null) {
            C1AW9 c1aw9ZV3 = zV();
            if (c1aw9ZV3 != null) {
                c1aw9ZV3.h = insertRefId;
            }
            if (!TextUtils.isEmpty(insertRefId)) {
                this.k = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(insertRefId, " ", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                xV().LLLLZLL(this.k);
            }
        }
        VideoCommentPageParam videoCommentPageParam3 = this.d;
        if (videoCommentPageParam3 != null && (enterFrom = videoCommentPageParam3.getEnterFrom()) != null && this.f14041m.contains(enterFrom) && (c1aw9ZV = zV()) != null) {
            c1aw9ZV.f = enterFrom;
        }
        if (this.e && isAdded()) {
            C1AW9 c1aw9ZV4 = zV();
            if (c1aw9ZV4 != null) {
                VideoCommentPageParam videoCommentPageParam4 = this.d;
                if (videoCommentPageParam4 == null || (previousPage = videoCommentPageParam4.getPreviousPage()) == null) {
                    previousPage = "";
                }
                c1aw9ZV4.d = previousPage;
            }
            VideoCommentPageParam videoCommentPageParam5 = this.d;
            if (videoCommentPageParam5 != null && (extra = videoCommentPageParam5.getExtra()) != null && Intrinsics.areEqual(extra.get("force_refresh_gold_like_tab"), Boolean.TRUE)) {
                DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.j59);
                if (dmtStatusView2 != null) {
                    dmtStatusView2.reset();
                }
                C1AW4 c1aw4XV2 = xV();
                c1aw4XV2.setShowFooter(true);
                c1aw4XV2.clearData();
                refresh();
            }
        }
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean zLJJIJIL;
        String string;
        int locatePageType;
        String insertRefId;
        NextLiveData<Long> nextLiveData;
        long j;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        NextLiveData<Long> nextLiveData2;
        NextLiveData<AbstractC2184831AVy> nextLiveData3;
        View view_$_findCachedViewById;
        int iLIZ;
        String insertRefId2;
        String enterFrom;
        String enterFrom2;
        String enterFrom3;
        C1AW9 c1aw9ZV;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            zLJJIJIL = CommentServiceImpl.LLLL().LJJIJIL(activity);
        } else {
            zLJJIJIL = false;
        }
        this.n = zLJJIJIL;
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            string = arguments.getString("account_type");
        } else {
            string = null;
        }
        this.j = string;
        VideoCommentPageParam videoCommentPageParam = this.d;
        if (videoCommentPageParam != null && (enterFrom3 = videoCommentPageParam.getEnterFrom()) != null && this.f14041m.contains(enterFrom3) && (c1aw9ZV = zV()) != null) {
            c1aw9ZV.f = enterFrom3;
        }
        VideoCommentPageParam videoCommentPageParam2 = this.d;
        if (videoCommentPageParam2 != null) {
            locatePageType = videoCommentPageParam2.getLocatePageType();
        } else {
            locatePageType = 1;
        }
        C1AW9 c1aw9ZV2 = zV();
        if (c1aw9ZV2 != null) {
            InterfaceC1057900dWj.LIZ.getClass();
            String strLIZ = C1065180diT.LIZ(locatePageType);
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            c1aw9ZV2.g = strLIZ;
        }
        C1AW9 c1aw9ZV3 = zV();
        if (c1aw9ZV3 != null) {
            c1aw9ZV3.c = this.c;
        }
        C1AW9 c1aw9ZV4 = zV();
        if (c1aw9ZV4 != null) {
            VideoCommentPageParam videoCommentPageParam3 = this.d;
            if (videoCommentPageParam3 == null || (enterFrom2 = videoCommentPageParam3.getEnterFrom()) == null) {
                enterFrom2 = "";
            }
            c1aw9ZV4.d = enterFrom2;
        }
        C1AW9 c1aw9ZV5 = zV();
        if (c1aw9ZV5 != null) {
            VideoCommentPageParam videoCommentPageParam4 = this.d;
            if (videoCommentPageParam4 == null || (enterFrom = videoCommentPageParam4.getEnterFrom()) == null) {
                enterFrom = "";
            }
            c1aw9ZV5.e = enterFrom;
        }
        VideoCommentPageParam videoCommentPageParam5 = this.d;
        if (videoCommentPageParam5 != null && (insertRefId2 = videoCommentPageParam5.getInsertRefId()) != null) {
            C1AW9 c1aw9ZV6 = zV();
            if (c1aw9ZV6 != null) {
                c1aw9ZV6.h = insertRefId2;
            }
            if (!TextUtils.isEmpty(insertRefId2)) {
                str = null;
                this.k = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(insertRefId2, " ", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData insertRefId:");
        VideoCommentPageParam videoCommentPageParam6 = this.d;
        if (videoCommentPageParam6 != null) {
            insertRefId = videoCommentPageParam6.getInsertRefId();
        } else {
            insertRefId = str;
        }
        sb.append(insertRefId);
        sb.append(" enterFrom:");
        C1AW9 c1aw9ZV7 = zV();
        if (c1aw9ZV7 != null) {
            str = c1aw9ZV7.f;
        }
        sb.append(str);
        C779860Ubl.LIZJ("GoldLikeInteractionFragment", StringBuilderCache.release(sb));
        Context context = getContext();
        if (context != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.j52)) != null) {
            if (this.n) {
                iLIZ = C847820X7p.LIZJ(R.color.__res_0x7f060004, context);
            } else {
                iLIZ = C847820X7p.LIZ(R.color.__res_0x7f060004, context);
            }
            view_$_findCachedViewById.setBackgroundColor(iLIZ);
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.j51);
        if (recyclerView != null) {
            recyclerView.setAdapter(xV());
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(getActivity()));
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.j59);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
            DmtTextView statusTextView = getStatusTextView();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("暂无");
            sb2.append(GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(this.c).getTitle());
            sb2.append("互动");
            statusTextView.setText(StringBuilderCache.release(sb2));
            statusTextView.setMovementMethod(LinkMovementMethod.getInstance());
            builderCreateDefaultBuilder.setEmptyView(statusTextView);
            builderCreateDefaultBuilder.setColorMode(this.n ? 1 : 0);
            DmtTextView statusTextView2 = getStatusTextView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statusTextView2, new ACListenerS40S0100000_2(this, 4452));
            statusTextView2.setText(getString(R.string.load_status_click_retry));
            builderCreateDefaultBuilder.setErrorView(statusTextView2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f06016f);
        xV().LLLLZLL(this.k);
        xV().b = iLJ;
        xV().c = iLJ;
        xV().LLLLLILLIL(getResources().getString(R.string.__res_0x7f11226e));
        xV().o = this;
        C1AW9 c1aw9ZV8 = zV();
        if (c1aw9ZV8 != null && (nextLiveData3 = c1aw9ZV8.a) != null) {
            nextLiveData3.observe(this, new C05HM(new ALambdaS930S0100000_46(this, 797)));
        }
        C1AW9 c1aw9ZV9 = zV();
        if (c1aw9ZV9 != null && (nextLiveData2 = c1aw9ZV9.b) != null) {
            nextLiveData2.observe(this, new C05HM(new ALambdaS926S0100000_42(this, 555)));
        }
        C1AW9 c1aw9ZV10 = zV();
        if (c1aw9ZV10 != null && (nextLiveData = c1aw9ZV10.b) != null) {
            Aweme aweme = this.c;
            if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
                j = awemeLiteInteractionStruct.diggNum;
            } else {
                j = 0;
            }
            nextLiveData.setValue(Long.valueOf(j));
        }
        vV("");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1494, viewGroup, false);
    }
}
