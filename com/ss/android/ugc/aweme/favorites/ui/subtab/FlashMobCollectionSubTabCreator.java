package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10HT;
import X.C10OS;
import X.C19269310Ka;
import Y.ACallableS0S0001100_9;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.flashmob.model.FlashMobCollectListResponse;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class FlashMobCollectionSubTabCreator implements IProfileCollectSubTabCreator {
    public static volatile FlashMobCollectionSubTabCreator LIZ;

    public static FlashMobCollectionSubTabCreator LIZ() {
        if (LIZ == null) {
            synchronized (FlashMobCollectionSubTabCreator.class) {
                if (LIZ == null) {
                    LIZ = new FlashMobCollectionSubTabCreator();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(21, "挑战");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        return new C10HT() { // from class: X.0kqU
            @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/favorites/ui/flashmob/FlashMobCollectListFragment";
            }

            @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "FlashMobCollectListFragment";
            }

            {
                this.c = true;
            }

            @Override // X.C10HT
            public final BaseAdapter<?> IV() {
                return new BaseAdapter<TrendCollectInfoStruct>() { // from class: X.0kkT
                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemViewType(int i) {
                        TrendCollectInfoStruct trendCollectInfoStruct;
                        List<T> list = this.mItems;
                        if (list != 0 && (trendCollectInfoStruct = (TrendCollectInfoStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                            if (trendCollectInfoStruct.getFlashMob() != null) {
                                return 10086;
                            }
                            return 10087;
                        }
                        return super.getItemViewType(i);
                    }

                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        if (i == 10086) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dc5, parent, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C1335760kkt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dc7, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        return new C1335450kkO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:43:0x0263  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x0286  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x0357  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x0374  */
                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, int r19) {
                        /*
                            Method dump skipped, instructions count: 916
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1335500kkT.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
                    }
                };
            }

            @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onDestroy() {
                super.onDestroy();
                EventBusWrapper.unregister(this);
            }

            @Override // X.C10HT
            public final void HV() {
                BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
                if (baseListPresenter != null) {
                    baseListPresenter.bindModel(new AbstractC1023460cdB<TrendCollectInfoStruct, FlashMobCollectListResponse>() { // from class: X.0Fvo
                        public long b;
                        public boolean a = true;
                        public final List<TrendCollectInfoStruct> c = new ArrayList();
                        public final HashSet<String> d = new HashSet<>();

                        @Override // X.C0G80
                        public final boolean checkParams(Object... params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            return true;
                        }

                        @Override // X.AbstractC1023460cdB
                        public final List<TrendCollectInfoStruct> getItems() {
                            return this.c;
                        }

                        @Override // X.AbstractC1023460cdB
                        public final boolean isHasMore() {
                            return this.a;
                        }

                        @Override // X.AbstractC1023460cdB
                        public final void loadMoreList(Object... params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S0001100_9(10, this.b, 0), 0);
                        }

                        @Override // X.AbstractC1023460cdB
                        public final void refreshList(Object... params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S0001100_9(10, 0L, 0), 0);
                        }

                        @Override // X.C0G80
                        public final void handleData(Object obj) {
                            List<TrendCollectInfoStruct> trendsCollectList;
                            String str;
                            String str2;
                            String str3;
                            FlashMobCollectListResponse flashMobCollectListResponse = (FlashMobCollectListResponse) obj;
                            super.handleData(flashMobCollectListResponse);
                            if (this.mListQueryType == 1) {
                                ((ArrayList) this.c).clear();
                                this.d.clear();
                            }
                            if (flashMobCollectListResponse != null) {
                                trendsCollectList = flashMobCollectListResponse.getTrendsCollectList();
                            } else {
                                trendsCollectList = null;
                            }
                            if (flashMobCollectListResponse != null && trendsCollectList != null && !trendsCollectList.isEmpty()) {
                                this.a = C0G0D.LIZLLL(flashMobCollectListResponse.getHasMore());
                                this.b = C0G0D.LJII(flashMobCollectListResponse.getNextCursor());
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : trendsCollectList) {
                                    TrendCollectInfoStruct trendCollectInfoStruct = (TrendCollectInfoStruct) obj2;
                                    if (!CollectionsKt___CollectionsKt.contains(this.d, trendCollectInfoStruct.getUniqueId())) {
                                        HashSet<String> hashSet = this.d;
                                        FlashMobInfoStruct flashMob = trendCollectInfoStruct.getFlashMob();
                                        if (flashMob != null) {
                                            str3 = flashMob.id;
                                        } else {
                                            str3 = null;
                                        }
                                        if (!CollectionsKt___CollectionsKt.contains(hashSet, str3)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    TrendCollectInfoStruct trendCollectInfoStruct2 = (TrendCollectInfoStruct) it.next();
                                    ((ArrayList) this.c).add(trendCollectInfoStruct2);
                                    String str4 = "";
                                    if (!TextUtils.isEmpty(trendCollectInfoStruct2.getUniqueId())) {
                                        HashSet<String> hashSet2 = this.d;
                                        String uniqueId = trendCollectInfoStruct2.getUniqueId();
                                        if (uniqueId != null) {
                                            str4 = uniqueId;
                                        }
                                        hashSet2.add(str4);
                                    } else {
                                        FlashMobInfoStruct flashMob2 = trendCollectInfoStruct2.getFlashMob();
                                        if (flashMob2 != null) {
                                            str = flashMob2.id;
                                        } else {
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            HashSet<String> hashSet3 = this.d;
                                            FlashMobInfoStruct flashMob3 = trendCollectInfoStruct2.getFlashMob();
                                            if (flashMob3 != null && (str2 = flashMob3.id) != null) {
                                                str4 = str2;
                                            }
                                            hashSet3.add(str4);
                                        }
                                    }
                                }
                                return;
                            }
                            this.a = false;
                        }
                    });
                }
            }

            @Override // X.C10HT
            public final View createEmptyView() {
                View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d2a3a, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return viewInflate;
            }

            @Override // X.C10HT
            public final void loadMore() {
                BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
                if (baseListPresenter != null) {
                    baseListPresenter.sendRequest(4);
                }
            }

            @Override // X.C10HT
            public final void refreshData() {
                BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
                if (baseListPresenter != null) {
                    baseListPresenter.sendRequest(1);
                }
            }

            @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onCreate(Bundle bundle) {
                super.onCreate(bundle);
                EventBusWrapper.register(this);
            }

            @Subscribe
            public final void observeCollectEvent(C1336290klk event) {
                Intrinsics.checkNotNullParameter(event, "event");
                refreshData();
            }

            @Subscribe
            public final void observeCollectEvent(C1335410kkK event) {
                Intrinsics.checkNotNullParameter(event, "event");
                refreshData();
            }
        };
    }
}
