package com.ss.android.ugc.aweme.poi.dou.ui;

import X.C0XH9;
import X.C1002310c54;
import X.C16D7;
import X.C16DD;
import X.C16DG;
import X.C16DJ;
import X.C20226013yJ;
import X.C20779816Cz;
import X.C20781316Do;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dou.ui.PoiTradeDouListModalViewDialogFragment;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiTradeDouListModalViewDialogFragment extends PoiInnerListModalViewDialogFragment implements C0XH9<Aweme>, InterfaceC1512505pI {
    public static final C16DG Companion = new Object() { // from class: X.16DG
    };
    public static final int DIALOG_HEIGHT = (ScreenUtil.INSTANCE.getScreenHeight() * 7) / 10;
    public static C20779816Cz mPoiTradeDouDiscountListModel;
    public Integer isNameL3;
    public C20781316Do mAdapter;
    public Boolean mCanCloseInnerAnchorCard;
    public int mFeedUiColorExp;
    public int mFeedUiExp;
    public String mIsAutoShowDialog;
    public String mListBackUrl;
    public String mOuterGroupType;
    public C20226013yJ mPresenter;
    public int mSelectedCategoryIndex;
    public String outerGroupId;
    public boolean scrolledFlag;
    public long startTime;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String mFromTab = "";
    public String mToTab = "";
    public String mCurAwemeId = "";
    public String mCurAuthorId = "";
    public String innerSubtitle = "";
    public int mTradeTextId = -1;
    public boolean isNeedToMobDismiss = true;

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/dou/ui/PoiTradeDouListModalViewDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PoiTradeDouListModalViewDialogFragment";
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

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment
    public void updateFloatIcon(PoiRankFeedResStruct poiRankFeedResStruct) {
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment
    public void updateTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    public final String getMListBackUrl() {
        return this.mListBackUrl;
    }

    public final boolean getScrolledFlag() {
        return this.scrolledFlag;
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

    private final RecyclerView.LayoutManager getLayoutManager() {
        return new WrapLinearLayoutManager(getContext(), 1);
    }

    private final int getUIThemeExp() {
        if (this.mFeedUiColorExp == 0) {
            return R.layout.__res_0x7f0d29b2;
        }
        return R.layout.__res_0x7f0d29b3;
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
    }

    @Override // X.C0XH9
    public void showLoadMoreLoading() {
        C20781316Do c20781316Do = this.mAdapter;
        if (c20781316Do == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do = null;
        }
        c20781316Do.showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public void showLoading() {
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public final void showMob() {
        C1002310c54.LIZJ("inner_store_list_show", getMobDouDiscountParams());
    }

    private final void mobPerform() {
        ((RecyclerView) _$_findCachedViewById(R.id._04s_res_0x7f0ab050)).addOnScrollListener(new ASListenerS30S0100000_42(this, 12));
    }

    private final void setTitle() {
        ((TextView) _$_findCachedViewById(R.id._048_res_0x7f0ab060)).setText(this.innerSubtitle);
        _$_findCachedViewById(R.id._048_res_0x7f0ab060).requestLayout();
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        C20226013yJ c20226013yJ = this.mPresenter;
        if (c20226013yJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c20226013yJ = null;
        }
        c20226013yJ.sendRequest(4);
    }

    private final Map<String, String> getMobDouDiscountParams() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "dou_discount_video_page");
        eventMapBuilderNewBuilder.appendParam("is_name_l3", this.isNameL3);
        eventMapBuilderNewBuilder.appendParam("text_id", this.mTradeTextId);
        eventMapBuilderNewBuilder.appendParam("outer_group_id", this.outerGroupId);
        eventMapBuilderNewBuilder.appendParam("is_auto", this.mIsAutoShowDialog);
        eventMapBuilderNewBuilder.appendParam("outer_group_type", this.mOuterGroupType);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final void initData() {
        setTitle();
        C20781316Do c20781316Do = this.mAdapter;
        List<Aweme> list = null;
        if (c20781316Do == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do = null;
        }
        C20779816Cz c20779816Cz = mPoiTradeDouDiscountListModel;
        if (c20779816Cz != null) {
            list = c20779816Cz.i;
        }
        c20781316Do.setData(list);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._04q_res_0x7f0ab04e), new ACListenerS40S0100000_2(this, 3372));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._04s_res_0x7f0ab050);
        if (view_$_findCachedViewById != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.16D8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int size;
                    RecyclerView.LayoutManager layoutManager;
                    LinearLayoutManager linearLayoutManager;
                    String aid;
                    List<Aweme> list2;
                    Aweme aweme;
                    List<Aweme> list3;
                    C20779816Cz c20779816Cz2 = PoiTradeDouListModalViewDialogFragment.mPoiTradeDouDiscountListModel;
                    if (c20779816Cz2 != null && (list3 = c20779816Cz2.i) != null) {
                        size = ((ArrayList) list3).size();
                    } else {
                        size = 0;
                    }
                    int i = 0;
                    while (true) {
                        layoutManager = null;
                        if (i < size) {
                            C20779816Cz c20779816Cz3 = PoiTradeDouListModalViewDialogFragment.mPoiTradeDouDiscountListModel;
                            if (c20779816Cz3 != null && (list2 = c20779816Cz3.i) != null && (aweme = (Aweme) ((ArrayList) list2).get(i)) != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            if (Intrinsics.areEqual(aid, this.a.mCurAwemeId)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    RecyclerView recyclerView = (RecyclerView) this.a._$_findCachedViewById(R.id._04s_res_0x7f0ab050);
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        linearLayoutManager.scrollToPositionWithOffset(i, 0);
                    }
                }
            });
        }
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
            int r0 = com.ss.android.ugc.aweme.poi.dou.ui.PoiTradeDouListModalViewDialogFragment.DIALOG_HEIGHT
            r2.setPeekHeight(r0)
        L30:
            if (r3 == 0) goto L36
            int r0 = com.ss.android.ugc.aweme.poi.dou.ui.PoiTradeDouListModalViewDialogFragment.DIALOG_HEIGHT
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dou.ui.PoiTradeDouListModalViewDialogFragment.setPeekHeight():void");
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
            eventMapBuilderNewBuilder.appendParam("has_bhv", this.scrolledFlag ? 1 : 0);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("inner_list_close", mapBuilder);
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "dou_discount_video_page");
        eventMapBuilderNewBuilder2.appendParam("stay_duration", SystemClock.elapsedRealtime() - this.startTime);
        eventMapBuilderNewBuilder2.appendParam("outer_group_id", this.outerGroupId);
        eventMapBuilderNewBuilder2.appendParam("outer_group_type", this.mOuterGroupType);
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        C1002310c54.LIZJ("inner_list_stay_time", mapBuilder2);
        C20226013yJ c20226013yJ = null;
        mPoiTradeDouDiscountListModel = null;
        C16D7.LIZ = 0L;
        C16D7.LIZIZ = 0L;
        C16D7.LIZJ = 0L;
        C16D7.LIZLLL = 0L;
        C16D7.LJ = 0;
        C20226013yJ c20226013yJ2 = this.mPresenter;
        if (c20226013yJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        } else {
            c20226013yJ = c20226013yJ2;
        }
        c20226013yJ.unBindView();
        if (TextUtils.equals(this.mIsAutoShowDialog, ProfileManager.VERSION) && Intrinsics.areEqual(this.mCanCloseInnerAnchorCard, Boolean.TRUE)) {
            EventBusWrapper.post(new Object() { // from class: X.16DK
            });
            C16DJ.LIZ = false;
        }
        super.onDestroy();
    }

    public final void initView() {
        String str;
        DmtStatusView dmtStatusView;
        ((GenericDraweeHierarchy) ((DraweeView) _$_findCachedViewById(R.id.m8z)).getHierarchy()).setRoundingParams(RoundingParams.fromCornersRadii(DimensUtilKt.getDp(12), DimensUtilKt.getDp(12), 0.0f, 0.0f));
        C20226013yJ c20226013yJ = new C20226013yJ();
        this.mPresenter = c20226013yJ;
        c20226013yJ.LJJ(this);
        C20226013yJ c20226013yJ2 = this.mPresenter;
        C20781316Do c20781316Do = null;
        if (c20226013yJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c20226013yJ2 = null;
        }
        c20226013yJ2.bindModel(mPoiTradeDouDiscountListModel);
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f116944);
            builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3373));
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        if (this.mFeedUiColorExp == 0) {
            DmtStatusView dmtStatusView3 = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
            if (dmtStatusView3 != null) {
                dmtStatusView3.setForceDarkTheme(Boolean.TRUE);
            }
        } else {
            DmtStatusView dmtStatusView4 = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
            if (dmtStatusView4 != null) {
                dmtStatusView4.setForceLightTheme(Boolean.TRUE);
            }
        }
        C20779816Cz c20779816Cz = mPoiTradeDouDiscountListModel;
        if (c20779816Cz != null && c20779816Cz.isDataEmpty() && (dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f)) != null) {
            dmtStatusView.showLoading();
        }
        C16DD mPoiInnerListConfig = getMPoiInnerListConfig();
        if (mPoiInnerListConfig != null && (str = mPoiInnerListConfig.LIZIZ) != null && !TextUtils.isEmpty(str)) {
            setBackGroundImage(str);
        }
        C20781316Do c20781316Do2 = new C20781316Do(this.outerGroupId, Integer.valueOf(this.mFeedUiExp), Integer.valueOf(this.mFeedUiColorExp), this.mIsAutoShowDialog, this.mOuterGroupType, new ALambdaS873S0100000_42(this, 469));
        this.mAdapter = c20781316Do2;
        c20781316Do2.F = this.mCurAwemeId;
        c20781316Do2.E = new ALambdaS926S0100000_42(this, 400);
        C20781316Do c20781316Do3 = this.mAdapter;
        if (c20781316Do3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do3 = null;
        }
        c20781316Do3.setShowFooter(true);
        Context context = getContext();
        int i = R.color.__res_0x7f060097;
        if (context != null) {
            C20781316Do c20781316Do4 = this.mAdapter;
            if (c20781316Do4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20781316Do4 = null;
            }
            c20781316Do4.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097);
        }
        C20781316Do c20781316Do5 = this.mAdapter;
        if (c20781316Do5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do5 = null;
        }
        c20781316Do5.o = this;
        C20781316Do c20781316Do6 = this.mAdapter;
        if (c20781316Do6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do6 = null;
        }
        c20781316Do6.LLLLLJIL(R.string.__res_0x7f116ae7);
        Context context2 = getContext();
        if (context2 != null) {
            C20781316Do c20781316Do7 = this.mAdapter;
            if (c20781316Do7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20781316Do7 = null;
            }
            if (this.mFeedUiColorExp != 0) {
                i = R.color.TextReverse3;
            }
            c20781316Do7.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i);
        }
        C20779816Cz c20779816Cz2 = mPoiTradeDouDiscountListModel;
        if (c20779816Cz2 != null && c20779816Cz2.isHasMore()) {
            C20781316Do c20781316Do8 = this.mAdapter;
            if (c20781316Do8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20781316Do8 = null;
            }
            c20781316Do8.resetLoadMoreState();
        } else {
            C20781316Do c20781316Do9 = this.mAdapter;
            if (c20781316Do9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20781316Do9 = null;
            }
            c20781316Do9.LLLLLLLLLL();
        }
        ((RecyclerView) _$_findCachedViewById(R.id._04s_res_0x7f0ab050)).setLayoutManager(getLayoutManager());
        ((RecyclerView) _$_findCachedViewById(R.id._04s_res_0x7f0ab050)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sn
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.top = DimensUtilKt.getDp(8);
            }
        });
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id._04s_res_0x7f0ab050);
        C20781316Do c20781316Do10 = this.mAdapter;
        if (c20781316Do10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c20781316Do = c20781316Do10;
        }
        recyclerView.setAdapter(c20781316Do);
    }

    public final void setMListBackUrl(String str) {
        this.mListBackUrl = str;
    }

    public final void setNeedToMobDismiss(boolean z) {
        this.isNeedToMobDismiss = z;
    }

    public final void setScrolledFlag(boolean z) {
        this.scrolledFlag = z;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        if (dmtStatusView != null) {
            dmtStatusView.showError(false);
        }
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
        C20781316Do c20781316Do = this.mAdapter;
        if (c20781316Do == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do = null;
        }
        c20781316Do.showLoadMoreError();
    }

    @Override // com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment
    public void setBackGroundImage(String backImageUrl) {
        Intrinsics.checkNotNullParameter(backImageUrl, "backImageUrl");
        FrescoHelper.bindImage((SimpleDraweeView) _$_findCachedViewById(R.id.m8z), backImageUrl);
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

    @Override // X.C0XH9
    public void onLoadMoreResult(List<Aweme> list, boolean z) {
        C20781316Do c20781316Do = null;
        if (list == null || list.isEmpty()) {
            C20781316Do c20781316Do2 = this.mAdapter;
            if (c20781316Do2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20781316Do2 = null;
            }
            c20781316Do2.resetLoadMoreState();
        }
        C20781316Do c20781316Do3 = this.mAdapter;
        if (c20781316Do3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do3 = null;
        }
        c20781316Do3.LLLLZI(list);
        if (!z) {
            C20781316Do c20781316Do4 = this.mAdapter;
            if (c20781316Do4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c20781316Do = c20781316Do4;
            }
            c20781316Do.LLLLLLLLLL();
            return;
        }
        C20781316Do c20781316Do5 = this.mAdapter;
        if (c20781316Do5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c20781316Do = c20781316Do5;
        }
        c20781316Do.resetLoadMoreState();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (TextUtils.equals(this.mIsAutoShowDialog, ProfileManager.VERSION) && Intrinsics.areEqual(this.mCanCloseInnerAnchorCard, Boolean.TRUE)) {
            C16DJ.LIZ = true;
        }
        initView();
        initData();
        showMob();
        mobPerform();
    }

    @Override // X.C0XH9
    public void onRefreshResult(List<Aweme> list, boolean z) {
        boolean z2;
        C16D7.LIZLLL = SystemClock.elapsedRealtime();
        C16D7.LIZ();
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._04s_res_0x7f0ab050);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
            if (dmtStatusView != null) {
                dmtStatusView.showEmpty();
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.y0f);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(8);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._04s_res_0x7f0ab050);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(0);
        }
        C20781316Do c20781316Do = null;
        if (z) {
            C20781316Do c20781316Do2 = this.mAdapter;
            if (c20781316Do2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20781316Do2 = null;
            }
            c20781316Do2.resetLoadMoreState();
        } else {
            C20781316Do c20781316Do3 = this.mAdapter;
            if (c20781316Do3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c20781316Do3 = null;
            }
            c20781316Do3.LLLLLLLLLL();
        }
        C20781316Do c20781316Do4 = this.mAdapter;
        if (c20781316Do4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c20781316Do4 = null;
        }
        c20781316Do4.F = list.get(0).getAid();
        C20781316Do c20781316Do5 = this.mAdapter;
        if (c20781316Do5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c20781316Do = c20781316Do5;
        }
        c20781316Do.setData(list);
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._04s_res_0x7f0ab050);
        if (view_$_findCachedViewById4 != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById4, new Runnable() { // from class: X.16D9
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        int i;
        int i2;
        int i3;
        String string5;
        Boolean boolValueOf;
        String string6;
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
        if (arguments3 == null || (string3 = arguments3.getString("inner_feed_subtile")) == null) {
            string3 = "";
        }
        this.innerSubtitle = string3;
        Bundle arguments4 = getArguments();
        Integer numValueOf = null;
        if (arguments4 != null) {
            string4 = arguments4.getString("outer_group_id");
        } else {
            string4 = null;
        }
        this.outerGroupId = string4;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            i = arguments5.getInt("text_id");
        } else {
            i = -1;
        }
        this.mTradeTextId = i;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            numValueOf = Integer.valueOf(arguments6.getInt("is_name_l3"));
        }
        this.isNameL3 = numValueOf;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            i2 = arguments7.getInt("inner_feed_list_ui_exp");
        } else {
            i2 = 0;
        }
        this.mFeedUiExp = i2;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            i3 = arguments8.getInt("inner_feed_list_ui_color_exp");
        } else {
            i3 = 0;
        }
        this.mFeedUiColorExp = i3;
        Bundle arguments9 = getArguments();
        if (arguments9 == null || (string5 = arguments9.getString("is_auto")) == null) {
            string5 = "";
        }
        this.mIsAutoShowDialog = string5;
        Bundle arguments10 = getArguments();
        if (arguments10 != null && (string6 = arguments10.getString("outer_group_type")) != null) {
            str = string6;
        }
        this.mOuterGroupType = str;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            boolValueOf = Boolean.valueOf(arguments11.getBoolean("trade_inner_card_can_close"));
        } else {
            boolValueOf = Boolean.FALSE;
        }
        this.mCanCloseInnerAnchorCard = boolValueOf;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getUIThemeExp(), viewGroup, false);
    }
}
