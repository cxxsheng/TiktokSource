package com.ss.android.ugc.aweme.poi.content.rank.ui.inner;

import X.C0XH9;
import X.C1002310c54;
import X.C160M;
import X.C16D0;
import X.C16D7;
import X.C16DD;
import X.C16DF;
import X.C20226013yJ;
import X.C20779816Cz;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS50S0300000_12;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.poi.model.feed.RankConfig;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS90S1000000_39;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiRankListModalViewDialogFragment extends PoiInnerListModalViewDialogFragment implements C0XH9<Aweme>, InterfaceC1512505pI {
    public static final C16DF Companion = new Object() { // from class: X.16DF
    };
    public static final int DIALOG_HEIGHT = (ScreenUtil.INSTANCE.getScreenHeight() * 7) / 10;
    public static C20779816Cz mPoiTradeDouDiscountListModel;
    public PoiTradeDouRankListAdapter mAdapter;
    public String mIsAutoShowDialog;
    public String mOuterGroupType;
    public C20226013yJ mPresenter;
    public int mSelectedCategoryIndex;
    public boolean mTitleShown;
    public boolean onlyTop;
    public String outerGroupId;
    public long startTime;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String mFromTab = "";
    public String mToTab = "";
    public String mCurAwemeId = "";
    public String mCurAuthorId = "";
    public boolean isNeedToMobDismiss = true;
    public String enterFrom = "poi_video";
    public int sceneType = 15;

    private final int getUIThemeExp() {
        return R.layout.__res_0x7f0d29b4;
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/content/rank/ui/inner/PoiRankListModalViewDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PoiRankListModalViewDialogFragment";
    }

    @Override // X.C0XH9
    public void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public void showLoadLatestLoading() {
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final boolean isNeedToMobDismiss() {
        return this.isNeedToMobDismiss;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setPeekHeight();
    }

    @Override // X.C0XH9
    public void showLoadMoreLoading() {
        PoiTradeDouRankListAdapter poiTradeDouRankListAdapter = this.mAdapter;
        if (poiTradeDouRankListAdapter != null) {
            poiTradeDouRankListAdapter.showLoadMoreLoading();
        }
    }

    private final RecyclerView.LayoutManager getLayoutManager() {
        return new WrapLinearLayoutManager(getContext(), 1);
    }

    @Override // X.C0XH9
    public void showLoading() {
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showLoading();
    }

    public final void showMob() {
        C1002310c54.LIZJ("inner_store_list_show", getMobDouRankParams(null));
    }

    private final void checkShowJumpHint() {
        FragmentActivity activity = getActivity();
        DmtTextView dmtTextView = (DmtTextView) _$_findCachedViewById(R.id._048_res_0x7f0ab060);
        if (activity != null && dmtTextView != null) {
            Task.callInBackground(new ACallableS50S0300000_12(activity, dmtTextView, this, 7));
        }
    }

    public final int getInnerStoreListTheme() {
        PoiRankFeedResStruct poiRankFeedResStruct;
        RankConfig rankConfig;
        C16DD mPoiInnerListConfig = getMPoiInnerListConfig();
        if (mPoiInnerListConfig != null && (poiRankFeedResStruct = mPoiInnerListConfig.LJ) != null && (rankConfig = poiRankFeedResStruct.getRankConfig()) != null) {
            return rankConfig.getInnerStoreListTheme();
        }
        RankConfig.Companion.getClass();
        return RankConfig.INNER_STORE_LIST_THEME_DEFAULT;
    }

    public final int getRankType() {
        PoiRankFeedResStruct poiRankFeedResStruct;
        C16DD mPoiInnerListConfig = getMPoiInnerListConfig();
        if (mPoiInnerListConfig != null && (poiRankFeedResStruct = mPoiInnerListConfig.LJ) != null) {
            return poiRankFeedResStruct.getRankType();
        }
        PoiRankFeedResStruct.Companion.getClass();
        return PoiRankFeedResStruct.RANK_TYPE_DATA;
    }

    public final boolean isNewTheme() {
        int innerStoreListTheme = getInnerStoreListTheme();
        RankConfig.Companion.getClass();
        if (innerStoreListTheme == RankConfig.INNER_STORE_LIST_THEME_DEFAULT) {
            int rankType = getRankType();
            PoiRankFeedResStruct.Companion.getClass();
            if (rankType == PoiRankFeedResStruct.RANK_TYPE_DATA) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        C20226013yJ c20226013yJ = this.mPresenter;
        if (c20226013yJ != null) {
            c20226013yJ.sendRequest(4);
        }
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        C20779816Cz c20779816Cz = mPoiTradeDouDiscountListModel;
        boolean z = false;
        if (c20779816Cz != null && c20779816Cz.isHasMore()) {
            z = true;
        }
        updateListData(null, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPeekHeight() {
        /*
            r4 = this;
            android.view.View r0 = r4.getView()
            r1 = 0
            if (r0 == 0) goto L52
            android.view.ViewParent r2 = r0.getParent()
        Lb:
            boolean r0 = r2 instanceof android.view.View
            if (r0 == 0) goto L50
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L50
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
        L17:
            boolean r0 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L4d
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r3
            if (r3 == 0) goto L4e
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r2 = r3.getBehavior()
        L23:
            boolean r0 = r2 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
            if (r0 == 0) goto L30
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r2
            if (r2 == 0) goto L30
            int r0 = com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.DIALOG_HEIGHT
            r2.setPeekHeight(r0)
        L30:
            if (r3 == 0) goto L36
            int r0 = com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.DIALOG_HEIGHT
            r3.height = r0
        L36:
            android.view.View r0 = r4.getView()
            if (r0 == 0) goto L40
            android.view.ViewParent r1 = r0.getParent()
        L40:
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L4c
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L4c
            r0 = 0
            r1.setBackgroundColor(r0)
        L4c:
            return
        L4d:
            r3 = r1
        L4e:
            r2 = r1
            goto L23
        L50:
            r3 = r1
            goto L17
        L52:
            r2 = r1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.setPeekHeight():void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Function0<Unit> dismissFun = getDismissFun();
        if (dismissFun != null) {
            dismissFun.invoke();
        }
        if (this.isNeedToMobDismiss) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_auto", this.mIsAutoShowDialog);
            eventMapBuilderNewBuilder.appendParam("outer_group_id", this.outerGroupId);
            eventMapBuilderNewBuilder.appendParam("outer_group_type", this.mOuterGroupType);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("inner_list_close", mapBuilder);
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder2.appendParam("stay_duration", SystemClock.elapsedRealtime() - this.startTime);
        eventMapBuilderNewBuilder2.appendParam("outer_group_id", this.outerGroupId);
        eventMapBuilderNewBuilder2.appendParam("outer_group_type", this.mOuterGroupType);
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        C1002310c54.LIZJ("inner_list_stay_time", mapBuilder2);
        C20226013yJ c20226013yJ = this.mPresenter;
        if (c20226013yJ != null) {
            c20226013yJ.unBindView();
        }
        mPoiTradeDouDiscountListModel = null;
        C16D7.LIZ = 0L;
        C16D7.LIZIZ = 0L;
        C16D7.LIZJ = 0L;
        C16D7.LIZLLL = 0L;
        C16D7.LJ = 0;
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initData() {
        /*
            r7 = this;
            X.16DD r0 = r7.getMPoiInnerListConfig()
            r6 = 0
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct r0 = r0.LJ
            if (r0 == 0) goto L97
            boolean r0 = r0.isOnlyShowTop()
        Lf:
            r7.onlyTop = r0
            X.16Cz r0 = com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.mPoiTradeDouDiscountListModel
            r5 = 0
            if (r0 == 0) goto L94
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct> r3 = r0.j
            if (r3 == 0) goto L95
            int r4 = r3.size()
        L1e:
            com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiTradeDouRankListAdapter r2 = r7.mAdapter
            if (r2 == 0) goto L59
            boolean r0 = r7.onlyTop
            r1 = 1
            if (r0 == 0) goto L80
            X.16D2 r0 = com.ss.android.ugc.aweme.poi.model.feed.RankConfig.Companion
            r0.getClass()
            int r0 = com.ss.android.ugc.aweme.poi.model.feed.RankConfig.ONLY_RANK_TOP_NUMBER
            if (r4 >= r0) goto L3a
            X.16Cz r0 = com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.mPoiTradeDouDiscountListModel
            if (r0 == 0) goto L80
            boolean r0 = r0.isHasMore()
            if (r0 != 0) goto L80
        L3a:
            r2.C = r1
            r2.setShowFooter(r6)
            r2.notifyDataSetChanged()
        L42:
            boolean r0 = r7.isNewTheme()
            r2.D = r0
            X.16DD r0 = r7.getMPoiInnerListConfig()
            r2.K = r0
            X.16Cz r0 = com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.mPoiTradeDouDiscountListModel
            if (r0 == 0) goto L54
            java.lang.String r5 = r0.d
        L54:
            r2.L = r5
            r2.setData(r3)
        L59:
            r0 = 2131406926(0x7f0ab04e, float:1.8434889E38)
            android.view.View r2 = r7._$_findCachedViewById(r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 3366(0xd26, float:4.717E-42)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            if (r3 == 0) goto L7f
            if (r4 <= 0) goto L7f
            r0 = 2131406928(0x7f0ab050, float:1.8434893E38)
            android.view.View r1 = r7._$_findCachedViewById(r0)
            if (r1 == 0) goto L7f
            X.16D6 r0 = new X.16D6
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L7f:
            return
        L80:
            r2.setShowFooter(r1)
            if (r4 <= 0) goto L42
            X.16Cz r0 = com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.mPoiTradeDouDiscountListModel
            if (r0 == 0) goto L90
            boolean r0 = r0.isHasMore()
            if (r0 != r1) goto L90
            goto L42
        L90:
            r2.LLLLLLLLLL()
            goto L42
        L94:
            r3 = r5
        L95:
            r4 = 0
            goto L1e
        L97:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.initData():void");
    }

    public final void initView() {
        String str;
        String str2;
        C20779816Cz c20779816Cz;
        CopyOnWriteArrayList<PoiRankFeedPoiStruct> copyOnWriteArrayList;
        ((GenericDraweeHierarchy) ((DraweeView) _$_findCachedViewById(R.id.m8z)).getHierarchy()).setRoundingParams(RoundingParams.fromCornersRadii(DimensUtilKt.getDp(12), DimensUtilKt.getDp(12), 0.0f, 0.0f));
        C16DD mPoiInnerListConfig = getMPoiInnerListConfig();
        if (mPoiInnerListConfig != null) {
            String str3 = mPoiInnerListConfig.LIZIZ;
            if (str3 != null) {
                FrescoHelper.bindImage((SimpleDraweeView) _$_findCachedViewById(R.id.m8z), str3);
            }
            updateFloatIcon(mPoiInnerListConfig.LJ);
        }
        C20226013yJ c20226013yJ = new C20226013yJ();
        this.mPresenter = c20226013yJ;
        c20226013yJ.LJJ(this);
        c20226013yJ.bindModel(mPoiTradeDouDiscountListModel);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f116a75);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3367));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).setForceLightTheme(Boolean.TRUE);
        C20779816Cz c20779816Cz2 = mPoiTradeDouDiscountListModel;
        if (c20779816Cz2 != null && c20779816Cz2.isDataEmpty() && ((c20779816Cz = mPoiTradeDouDiscountListModel) == null || (copyOnWriteArrayList = c20779816Cz.j) == null || copyOnWriteArrayList.size() == 0)) {
            ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showLoading();
        }
        C16DD mPoiInnerListConfig2 = getMPoiInnerListConfig();
        if (mPoiInnerListConfig2 != null && (str2 = mPoiInnerListConfig2.LIZIZ) != null && !TextUtils.isEmpty(str2)) {
            setBackGroundImage(str2);
        }
        PoiTradeDouRankListAdapter poiTradeDouRankListAdapter = new PoiTradeDouRankListAdapter(this.outerGroupId, this.mIsAutoShowDialog, this.mOuterGroupType, new ALambdaS873S0100000_42(this, 465));
        this.mAdapter = poiTradeDouRankListAdapter;
        poiTradeDouRankListAdapter.f11684J = this.mCurAwemeId;
        poiTradeDouRankListAdapter.I = new ALambdaS926S0100000_42(this, 398);
        poiTradeDouRankListAdapter.o = this;
        poiTradeDouRankListAdapter.LLLLLJIL(R.string.__res_0x7f116a78);
        Context context = getContext();
        if (context != null) {
            poiTradeDouRankListAdapter.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        }
        ((RecyclerView) _$_findCachedViewById(R.id._04s_res_0x7f0ab050)).setLayoutManager(getLayoutManager());
        ((RecyclerView) _$_findCachedViewById(R.id._04s_res_0x7f0ab050)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sm
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.bottom = DimensUtilKt.getDp(8);
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id._04s_res_0x7f0ab050)).setAdapter(this.mAdapter);
        C16DD mPoiInnerListConfig3 = getMPoiInnerListConfig();
        if (mPoiInnerListConfig3 != null && (str = mPoiInnerListConfig3.LIZJ) != null) {
            updateTitle(str);
        }
    }

    public final void setNeedToMobDismiss(boolean z) {
        this.isNeedToMobDismiss = z;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
        PoiTradeDouRankListAdapter poiTradeDouRankListAdapter = this.mAdapter;
        if (poiTradeDouRankListAdapter != null) {
            poiTradeDouRankListAdapter.showLoadMoreError();
        }
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showError(false);
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment
    public void setBackGroundImage(String backImageUrl) {
        Intrinsics.checkNotNullParameter(backImageUrl, "backImageUrl");
        if (isViewReady()) {
            FrescoHelper.bindImage((SimpleDraweeView) _$_findCachedViewById(R.id.m8z), backImageUrl);
        }
    }

    private final void updateStateAfterRequest(boolean z) {
        if (z) {
            PoiTradeDouRankListAdapter poiTradeDouRankListAdapter = this.mAdapter;
            if (poiTradeDouRankListAdapter != null) {
                poiTradeDouRankListAdapter.resetLoadMoreState();
                return;
            }
            return;
        }
        if (this.onlyTop) {
            PoiTradeDouRankListAdapter poiTradeDouRankListAdapter2 = this.mAdapter;
            if (poiTradeDouRankListAdapter2 == null) {
                return;
            }
            poiTradeDouRankListAdapter2.C = true;
            poiTradeDouRankListAdapter2.setShowFooter(false);
            poiTradeDouRankListAdapter2.notifyDataSetChanged();
            return;
        }
        PoiTradeDouRankListAdapter poiTradeDouRankListAdapter3 = this.mAdapter;
        if (poiTradeDouRankListAdapter3 == null) {
            return;
        }
        poiTradeDouRankListAdapter3.LLLLLLLLLL();
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment
    public void updateFloatIcon(PoiRankFeedResStruct poiRankFeedResStruct) {
        SimpleDraweeView simpleDraweeView;
        UrlModel rankFloatIconUrl;
        if (isViewReady() && (simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.vdd)) != null && poiRankFeedResStruct != null && (rankFloatIconUrl = poiRankFeedResStruct.getRankFloatIconUrl()) != null) {
            FrescoHelper.LIZJ(simpleDraweeView, rankFloatIconUrl);
            ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
            layoutParams.width = DimensUtilKt.getDp(Integer.valueOf(poiRankFeedResStruct.getRankFloatIconWidth()));
            layoutParams.height = DimensUtilKt.getDp(Integer.valueOf(poiRankFeedResStruct.getRankFloatIconHeight()));
            simpleDraweeView.requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment
    public void updateTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (isViewReady()) {
            ((TextView) _$_findCachedViewById(R.id._048_res_0x7f0ab060)).setText(title);
            _$_findCachedViewById(R.id._048_res_0x7f0ab060).setVisibility(0);
            _$_findCachedViewById(R.id._048_res_0x7f0ab060).requestLayout();
            if (isNewTheme()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._048_res_0x7f0ab060), new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment.updateTitle.1
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        String rankUrlTop;
                        PoiRankFeedResStruct poiRankFeedResStruct;
                        FragmentActivity activity = PoiRankListModalViewDialogFragment.this.getActivity();
                        C16DD mPoiInnerListConfig = PoiRankListModalViewDialogFragment.this.getMPoiInnerListConfig();
                        if (mPoiInnerListConfig != null && (poiRankFeedResStruct = mPoiInnerListConfig.LJ) != null) {
                            rankUrlTop = poiRankFeedResStruct.getRankUrlTop();
                        } else {
                            rankUrlTop = null;
                        }
                        SmartRouter.buildRoute(activity, rankUrlTop).open();
                        C1002310c54.LIZJ("inner_store_detail_leaderboard_click", PoiRankListModalViewDialogFragment.this.getMobDouRankParams(new ALambdaS90S1000000_39("top", 8)));
                    }
                });
                checkShowJumpHint();
                if (!this.mTitleShown) {
                    this.mTitleShown = true;
                    C1002310c54.LIZJ("inner_store_detail_leaderboard_show", getMobDouRankParams(new ALambdaS90S1000000_39("top", 9)));
                    return;
                }
                return;
            }
            ((AppCompatTextView) _$_findCachedViewById(R.id._048_res_0x7f0ab060)).setCompoundDrawables(null, null, null, null);
        }
    }

    public final Map<String, String> getMobDouRankParams(Function1<? super EventMapBuilder, Unit> function1) {
        PoiRankFeedResStruct poiRankFeedResStruct;
        PoiFeedParam poiFeedParam;
        String str;
        String tab;
        String genre;
        String detailRank;
        Integer rankType;
        String ipName;
        String ipTheme;
        String str2;
        String str3;
        C16DD mPoiInnerListConfig = getMPoiInnerListConfig();
        String str4 = null;
        if (mPoiInnerListConfig != null) {
            poiRankFeedResStruct = mPoiInnerListConfig.LJ;
        } else {
            poiRankFeedResStruct = null;
        }
        C16DD mPoiInnerListConfig2 = getMPoiInnerListConfig();
        if (mPoiInnerListConfig2 != null) {
            poiFeedParam = mPoiInnerListConfig2.LIZ;
        } else {
            poiFeedParam = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("outer_group_id", this.outerGroupId);
        eventMapBuilderNewBuilder.appendParam("is_auto", this.mIsAutoShowDialog);
        eventMapBuilderNewBuilder.appendParam("outer_group_type", this.mOuterGroupType);
        C16DD mPoiInnerListConfig3 = getMPoiInnerListConfig();
        if (mPoiInnerListConfig3 != null) {
            str = mPoiInnerListConfig3.LIZLLL;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("rank_code", str);
        if (poiRankFeedResStruct == null || (tab = poiRankFeedResStruct.getRankTab()) == null) {
            if (poiFeedParam != null) {
                tab = poiFeedParam.getTab();
            } else {
                tab = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("tab", tab);
        if (poiRankFeedResStruct == null || (genre = poiRankFeedResStruct.getRankGenre()) == null) {
            if (poiFeedParam != null) {
                genre = poiFeedParam.getGenre();
            } else {
                genre = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("genre", genre);
        if (poiRankFeedResStruct == null || (detailRank = poiRankFeedResStruct.getDetailRank()) == null) {
            if (poiFeedParam != null) {
                detailRank = poiFeedParam.getDetailRank();
            } else {
                detailRank = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("detail_rank", detailRank);
        C16D0 c16d0 = PoiRankFeedResStruct.Companion;
        if (poiRankFeedResStruct != null) {
            rankType = Integer.valueOf(poiRankFeedResStruct.getRankType());
        } else if (poiFeedParam != null) {
            rankType = poiFeedParam.getRankType();
        } else {
            rankType = null;
        }
        c16d0.getClass();
        eventMapBuilderNewBuilder.appendParam("leaderboard_type", C16D0.LIZ(rankType));
        if (poiRankFeedResStruct == null || (ipName = poiRankFeedResStruct.getIpName()) == null) {
            if (poiFeedParam != null) {
                ipName = poiFeedParam.getIpName();
            } else {
                ipName = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("ip_name", ipName);
        if (poiRankFeedResStruct == null || (ipTheme = poiRankFeedResStruct.getIpTheme()) == null) {
            if (poiFeedParam != null) {
                ipTheme = poiFeedParam.getIpTheme();
            } else {
                ipTheme = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("ip_theme", ipTheme);
        C20779816Cz c20779816Cz = mPoiTradeDouDiscountListModel;
        if (c20779816Cz != null) {
            str2 = c20779816Cz.d;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_city", str2);
        C20779816Cz c20779816Cz2 = mPoiTradeDouDiscountListModel;
        if (c20779816Cz2 != null) {
            str4 = c20779816Cz2.d;
        }
        if (C160M.LIZJ(str4)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str3);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List<Aweme> list, boolean z) {
        CopyOnWriteArrayList<PoiRankFeedPoiStruct> copyOnWriteArrayList;
        PoiTradeDouRankListAdapter poiTradeDouRankListAdapter = this.mAdapter;
        if (poiTradeDouRankListAdapter != null) {
            C20779816Cz c20779816Cz = mPoiTradeDouDiscountListModel;
            if (c20779816Cz != null) {
                copyOnWriteArrayList = c20779816Cz.j;
            } else {
                copyOnWriteArrayList = null;
            }
            poiTradeDouRankListAdapter.LLLLZI(copyOnWriteArrayList);
        }
        updateStateAfterRequest(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setViewReady(true);
        initView();
        initData();
        showMob();
    }

    @Override // X.C0XH9
    public void onRefreshResult(List<Aweme> list, boolean z) {
        View view_$_findCachedViewById;
        C16D7.LIZLLL = SystemClock.elapsedRealtime();
        C16D7.LIZ();
        if (updateListData(list, z) && (view_$_findCachedViewById = _$_findCachedViewById(R.id._04s_res_0x7f0ab050)) != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0XTq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    RecyclerView recyclerView = (RecyclerView) this.a._$_findCachedViewById(R.id._04s_res_0x7f0ab050);
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        linearLayoutManager.scrollToPositionWithOffset(0, 0);
                    }
                }
            });
        }
    }

    private final boolean updateListData(List<Aweme> list, boolean z) {
        CopyOnWriteArrayList<PoiRankFeedPoiStruct> copyOnWriteArrayList;
        boolean z2;
        PoiRankFeedResStruct poiRankFeedResStruct;
        PoiTradeDouRankListAdapter poiTradeDouRankListAdapter;
        C20779816Cz c20779816Cz = mPoiTradeDouDiscountListModel;
        String str = null;
        if (c20779816Cz != null) {
            copyOnWriteArrayList = c20779816Cz.j;
        } else {
            copyOnWriteArrayList = null;
        }
        boolean zIsOnlyShowTop = false;
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty())) {
            _$_findCachedViewById(R.id.y0f).setVisibility(0);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._04s_res_0x7f0ab050);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
            ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showEmpty();
            return false;
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).reset();
        _$_findCachedViewById(R.id.y0f).setVisibility(8);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._04s_res_0x7f0ab050);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        if (list != null && (poiTradeDouRankListAdapter = this.mAdapter) != null) {
            poiTradeDouRankListAdapter.f11684J = list.get(0).getAid();
        }
        C16DD mPoiInnerListConfig = getMPoiInnerListConfig();
        if (mPoiInnerListConfig != null && (poiRankFeedResStruct = mPoiInnerListConfig.LJ) != null) {
            zIsOnlyShowTop = poiRankFeedResStruct.isOnlyShowTop();
        }
        this.onlyTop = zIsOnlyShowTop;
        PoiTradeDouRankListAdapter poiTradeDouRankListAdapter2 = this.mAdapter;
        if (poiTradeDouRankListAdapter2 != null) {
            poiTradeDouRankListAdapter2.D = isNewTheme();
            poiTradeDouRankListAdapter2.K = getMPoiInnerListConfig();
            C20779816Cz c20779816Cz2 = mPoiTradeDouDiscountListModel;
            if (c20779816Cz2 != null) {
                str = c20779816Cz2.d;
            }
            poiTradeDouRankListAdapter2.L = str;
            poiTradeDouRankListAdapter2.setData(copyOnWriteArrayList);
        }
        updateStateAfterRequest(z);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        int i;
        String string5;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.startTime = SystemClock.elapsedRealtime();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("cur_aweme_id")) == null) {
            string = "";
        }
        this.mCurAwemeId = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("cur_author_id")) == null) {
            string2 = "";
        }
        this.mCurAuthorId = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("outer_group_id");
        } else {
            string3 = null;
        }
        this.outerGroupId = string3;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("is_auto")) == null) {
            string4 = "";
        }
        this.mIsAutoShowDialog = string4;
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string5 = arguments5.getString("outer_group_type")) != null) {
            str = string5;
        }
        this.mOuterGroupType = str;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            i = arguments6.getInt("scene_type");
        } else {
            i = this.sceneType;
        }
        this.sceneType = i;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getUIThemeExp(), viewGroup, false);
    }
}
