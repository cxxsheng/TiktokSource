package com.ss.android.ugc.aweme.poi.nearby.ui;

import X.AbstractC1023460cdB;
import X.AbstractC817160Vup;
import X.C0XE4;
import X.C0XH9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321830kOQ;
import X.C163F;
import X.C207643167a;
import X.C410270Fw6;
import X.InterfaceC1321840kOR;
import X.InterfaceC1512505pI;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiHalfCardApi;
import com.ss.android.ugc.aweme.poi.model.PoiCouponScopeResponse;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PoiCouponScopeActivity extends C0XE4 implements InterfaceC1321840kOR, InterfaceC1512505pI, C0XH9<SimplePoiInfoStruct> {
    public Map<Integer, View> a = new LinkedHashMap();
    public Integer b = 0;
    public String c = "";
    public C163F d;
    public C1321830kOQ e;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d286a;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<SimplePoiInfoStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        StatusBarUtils.setTransparent(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C1321830kOQ c1321830kOQ = this.e;
        if (c1321830kOQ != null) {
            c1321830kOQ.unBindView();
        }
        super.onDestroy();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C163F c163f = this.d;
        if (c163f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c163f = null;
        }
        c163f.showLoadMoreLoading();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1321830kOQ c1321830kOQ = this.e;
        if (c1321830kOQ != null) {
            c1321830kOQ.sendRequest(4, this.b, this.c);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.ui.PoiCouponScopeActivity", "com_ss_android_ugc_aweme_poi_nearby_ui_PoiCouponScopeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.nea.ui.PoiCouponScopeActivity", "com_ss_android_ugc_aweme_poi_nearby_ui_PoiCouponScopeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0kOQ, X.1CmQ] */
    public final void onRefresh() {
        Integer num = this.b;
        if ((num == null || num.intValue() != 0) && !TextUtils.isEmpty(this.c)) {
            if (this.e == null) {
                ?? r1 = new BaseListPresenter<C410270Fw6>() { // from class: X.0kOQ
                };
                this.e = r1;
                r1.bindModel(new AbstractC1023460cdB<SimplePoiInfoStruct, PoiCouponScopeResponse>() { // from class: X.0Fw6
                    public long a;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1023460cdB
                    public final List<SimplePoiInfoStruct> getItems() {
                        PoiCouponScopeResponse poiCouponScopeResponse = (PoiCouponScopeResponse) this.mData;
                        if (poiCouponScopeResponse != null) {
                            return poiCouponScopeResponse.getPoiList();
                        }
                        return null;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1023460cdB
                    public final boolean isHasMore() {
                        PoiCouponScopeResponse poiCouponScopeResponse = (PoiCouponScopeResponse) this.mData;
                        if (poiCouponScopeResponse != null) {
                            return poiCouponScopeResponse.getHasMore();
                        }
                        return false;
                    }

                    @Override // X.C0G80
                    public final boolean checkParams(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (params.length == 3) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC1023460cdB
                    public final void loadMoreList(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Object obj = params[1];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) obj).intValue();
                        Object obj2 = params[2];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                        LJIIJJI(iIntValue, (String) obj2);
                    }

                    @Override // X.AbstractC1023460cdB
                    public final void refreshList(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Object obj = params[1];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) obj).intValue();
                        Object obj2 = params[2];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                        LJIIJJI(iIntValue, (String) obj2);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.poi.model.PoiCouponScopeResponse] */
                    @Override // X.C0G80
                    public final void handleData(Object obj) {
                        List<SimplePoiInfoStruct> poiList;
                        ?? r6 = (PoiCouponScopeResponse) obj;
                        int i = this.mListQueryType;
                        long cursor = 0;
                        if (i != 1) {
                            if (i == 4) {
                                List<SimplePoiInfoStruct> poiList2 = null;
                                if (r6 != 0) {
                                    poiList = r6.getPoiList();
                                } else {
                                    poiList = null;
                                }
                                boolean zIsEmpty = CollectionUtils.isEmpty(poiList);
                                this.mIsNewDataEmpty = zIsEmpty;
                                boolean hasMore = false;
                                if (zIsEmpty) {
                                    ((PoiCouponScopeResponse) this.mData).setHasMore(false);
                                    return;
                                }
                                List<SimplePoiInfoStruct> poiList3 = ((PoiCouponScopeResponse) this.mData).getPoiList();
                                if (poiList3 != null) {
                                    if (r6 != 0) {
                                        poiList2 = r6.getPoiList();
                                    }
                                    Intrinsics.checkNotNull(poiList2);
                                    poiList3.addAll(poiList2);
                                }
                                PoiCouponScopeResponse poiCouponScopeResponse = (PoiCouponScopeResponse) this.mData;
                                if (r6 != 0) {
                                    hasMore = r6.getHasMore();
                                }
                                poiCouponScopeResponse.setHasMore(hasMore);
                                if (r6 != 0) {
                                    cursor = r6.getCursor();
                                }
                                this.a = cursor;
                                return;
                            }
                            return;
                        }
                        this.mData = r6;
                        if (r6 != 0) {
                            cursor = r6.getCursor();
                        }
                        this.a = cursor;
                    }

                    public final void LJIIJJI(int i, String codeId) {
                        String cityCode = C1006140cBF.LIZJ();
                        PoiHalfCardApi.RealApi realApi = PoiHalfCardApi.LIZ;
                        long j = this.a;
                        Intrinsics.checkNotNull(cityCode);
                        Intrinsics.checkNotNullParameter(codeId, "codeId");
                        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
                        PoiHalfCardApi.LIZ.getPoiCouponScopeResp(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0, i, codeId, j, 20, cityCode).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
                    }
                });
                C1321830kOQ c1321830kOQ = this.e;
                if (c1321830kOQ != null) {
                    c1321830kOQ.LJJ(this);
                }
            }
            C163F c163f = this.d;
            if (c163f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f = null;
            }
            if (c163f.getItemCount() == 0) {
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
            }
            C1321830kOQ c1321830kOQ2 = this.e;
            if (c1321830kOQ2 != null) {
                c1321830kOQ2.sendRequest(1, this.b, this.c);
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        C163F c163f = this.d;
        C163F c163f2 = null;
        if (c163f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c163f = null;
        }
        if (c163f.isShowFooter()) {
            C163F c163f3 = this.d;
            if (c163f3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f3 = null;
            }
            c163f3.setShowFooter(false);
            C163F c163f4 = this.d;
            if (c163f4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f4 = null;
            }
            c163f4.notifyDataSetChanged();
            C163F c163f5 = this.d;
            if (c163f5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f5 = null;
            }
            c163f5.LLLLLLLLLL();
        }
        C163F c163f6 = this.d;
        if (c163f6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c163f2 = c163f6;
        }
        c163f2.clearData();
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0kiK, X.163F] */
    @Override // X.C0XE4
    public final void init() {
        Integer numValueOf;
        String stringExtra;
        super.init();
        Intent intent = getIntent();
        C163F c163f = null;
        if (intent != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra("poi_coupon_id", 0));
        } else {
            numValueOf = null;
        }
        this.b = numValueOf;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra = intent2.getStringExtra("poi_coupon_code_id");
        } else {
            stringExtra = null;
        }
        this.c = stringExtra;
        ((AbstractC817160Vup) _$_findCachedViewById(R.id.title_bar)).setTitle(R.string.__res_0x7f111f90);
        ((TextTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kOP
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        ?? r0 = new BaseAdapter<SimplePoiInfoStruct>(this) { // from class: X.163F
            public final InterfaceC1321840kOR x;
            public final LocationResult y = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-PoiTypeDetailAdapter_request_location_from_cache_longi_lanti"));
            public final boolean z = false;

            {
                this.x = this;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
                return new C163H(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2943, viewGroup, false), this.x, this.y);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
                /*
                    Method dump skipped, instructions count: 674
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C163F.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        this.d = r0;
        r0.o = this;
        ((RecyclerView) _$_findCachedViewById(R.id.txi)).setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.txi);
        C163F c163f2 = this.d;
        if (c163f2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c163f = c163f2;
        }
        recyclerView.setAdapter(c163f);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.title(R.string.__res_0x7f116952);
        builder.desc(R.string.__res_0x7f1169b3);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3386));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3385));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        onRefresh();
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C163F c163f = this.d;
        if (c163f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c163f = null;
        }
        c163f.showLoadMoreError();
    }

    @Override // X.InterfaceC1321840kOR
    public final void LLFII(SimplePoiInfoStruct simplePoiInfoStruct) {
        String poiId;
        C207643167a c207643167a = new C207643167a();
        String poiName = null;
        if (simplePoiInfoStruct != null) {
            poiId = simplePoiInfoStruct.getPoiId();
        } else {
            poiId = null;
        }
        c207643167a.LJII = poiId;
        if (simplePoiInfoStruct != null) {
            poiName = simplePoiInfoStruct.getPoiName();
        }
        c207643167a.LJIIJ = poiName;
        c207643167a.LJII(simplePoiInfoStruct);
        c207643167a.LJJIIJZLJL = "click_coupon_restaurant";
        c207643167a.LJIILIIL = "coupon_detail";
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//poi/detail");
        smartRouteBuildRoute.withParam("poi_bundle", c207643167a.LJI());
        smartRouteBuildRoute.open();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        C163F c163f = this.d;
        C163F c163f2 = null;
        if (c163f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c163f = null;
        }
        if (c163f.isShowFooter()) {
            C163F c163f3 = this.d;
            if (c163f3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f3 = null;
            }
            c163f3.setShowFooter(false);
            C163F c163f4 = this.d;
            if (c163f4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c163f2 = c163f4;
            }
            c163f2.notifyDataSetChanged();
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showError();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiCouponScopeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<SimplePoiInfoStruct> list, boolean z) {
        C163F c163f = null;
        if (list != null && !list.isEmpty() && z) {
            C163F c163f2 = this.d;
            if (c163f2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f2 = null;
            }
            c163f2.resetLoadMoreState();
        } else {
            C163F c163f3 = this.d;
            if (c163f3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f3 = null;
            }
            c163f3.LLLLLLLLLL();
        }
        C163F c163f4 = this.d;
        if (c163f4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c163f = c163f4;
        }
        c163f.LLLLZI(list);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<SimplePoiInfoStruct> list, boolean z) {
        C163F c163f = this.d;
        C163F c163f2 = null;
        if (c163f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c163f = null;
        }
        c163f.setShowFooter(true);
        if (!z) {
            C163F c163f3 = this.d;
            if (c163f3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f3 = null;
            }
            c163f3.LLLLLLLLLL();
        } else {
            C163F c163f4 = this.d;
            if (c163f4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c163f4 = null;
            }
            c163f4.resetLoadMoreState();
        }
        C163F c163f5 = this.d;
        if (c163f5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c163f2 = c163f5;
        }
        c163f2.setData(list);
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
    }
}
