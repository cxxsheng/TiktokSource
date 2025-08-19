package com.ss.android.ugc.aweme.favorites.ui;

import X.AbstractC1023460cdB;
import X.C10HT;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS4S0101100_23;
import Y.AConsumerS125S0100000_38;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.experiment.ProfileCGGameCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameCollectStruct;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.profile.model.CloudGameListCollectionResponse;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloudGameCollectListFragment extends C10HT {
    public Disposable z;

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/CloudGameCollectListFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CloudGameCollectListFragment";
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        return new BaseAdapter<CloudGameCollectStruct>() { // from class: X.10PT
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d32fa, parent, false);
                ProfileDarkBgExp.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C10PU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
                boolean z;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C10PU c10pu = (C10PU) holder;
                CloudGameCollectStruct cloudGameCollectStruct = (CloudGameCollectStruct) this.mItems.get(i);
                c10pu.c.setImageURI(cloudGameCollectStruct.getGameIcon());
                if (((Number) ProfileCGGameCollectLargeFontModeExp.LIZ.getValue()).intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextView textView = c10pu.a;
                    if (textView != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                    TextView textView2 = c10pu.b;
                    if (textView2 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
                    }
                } else {
                    TextView textView3 = c10pu.a;
                    if (textView3 != null) {
                        textView3.setTextSize(0, TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    TextView textView4 = c10pu.b;
                    if (textView4 != null) {
                        textView4.setTextSize(0, TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
                TextView textView5 = c10pu.a;
                String gameName = cloudGameCollectStruct.getGameName();
                String str = "";
                if (gameName == null) {
                    gameName = "";
                }
                textView5.setText(gameName);
                TextView textView6 = c10pu.b;
                String gameDescription = cloudGameCollectStruct.getGameDescription();
                if (gameDescription != null) {
                    str = gameDescription;
                }
                textView6.setText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10pu.itemView, new ACListenerS40S0100000_2(cloudGameCollectStruct, 2007));
            }
        };
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        if (getActivity() == null) {
            return null;
        }
        return super.createEmptyView();
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.z;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            final String str = this.p;
            final String str2 = this.q;
            baseListPresenter.bindModel(new AbstractC1023460cdB<CloudGameCollectStruct, CloudGameListCollectionResponse>(str, str2) { // from class: X.0cfM
                @Override // X.C0G80
                public final boolean checkParams(Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return true;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final List<CloudGameCollectStruct> getItems() {
                    CloudGameListCollectionResponse cloudGameListCollectionResponse = (CloudGameListCollectionResponse) this.mData;
                    if (cloudGameListCollectionResponse != null) {
                        return cloudGameListCollectionResponse.LJJLIIIJLJLI();
                    }
                    return null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final boolean isHasMore() {
                    CloudGameListCollectionResponse cloudGameListCollectionResponse = (CloudGameListCollectionResponse) this.mData;
                    if (cloudGameListCollectionResponse == null || cloudGameListCollectionResponse.getHasMore() != 1) {
                        return false;
                    }
                    return true;
                }

                @Override // X.AbstractC1023460cdB
                public final void refreshList(Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS4S0101100_23(this, 0L, 1), 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final void loadMoreList(Object... params) {
                    long cursor;
                    Intrinsics.checkNotNullParameter(params, "params");
                    CloudGameListCollectionResponse cloudGameListCollectionResponse = (CloudGameListCollectionResponse) this.mData;
                    if (cloudGameListCollectionResponse != null) {
                        cursor = cloudGameListCollectionResponse.getCursor();
                    } else {
                        cursor = 0;
                    }
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS4S0101100_23(this, cursor, 1), 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.profile.model.CloudGameListCollectionResponse, java.lang.Object] */
                @Override // X.C0G80
                public final void handleData(Object obj) {
                    List<CloudGameCollectStruct> listLJJLIIIJLJLI;
                    int hasMore;
                    long cursor;
                    List<CloudGameCollectStruct> listLJJLIIIJLJLI2;
                    List<CloudGameCollectStruct> listLJJLIIIJLJLI3;
                    ?? r4 = (CloudGameListCollectionResponse) obj;
                    if (r4 != 0) {
                        listLJJLIIIJLJLI = r4.LJJLIIIJLJLI();
                    } else {
                        listLJJLIIIJLJLI = null;
                    }
                    boolean zIsEmpty = CollectionUtils.isEmpty(listLJJLIIIJLJLI);
                    this.mIsNewDataEmpty = zIsEmpty;
                    if (!zIsEmpty) {
                        int i = this.mListQueryType;
                        if (i != 1) {
                            if (i == 4) {
                                if (this.mData == 0) {
                                    this.mData = r4;
                                    return;
                                }
                                if (r4 != 0 && (listLJJLIIIJLJLI2 = r4.LJJLIIIJLJLI()) != null && (listLJJLIIIJLJLI3 = ((CloudGameListCollectionResponse) this.mData).LJJLIIIJLJLI()) != null) {
                                    listLJJLIIIJLJLI3.addAll(listLJJLIIIJLJLI2);
                                }
                                CloudGameListCollectionResponse cloudGameListCollectionResponse = (CloudGameListCollectionResponse) this.mData;
                                if (r4 != 0) {
                                    hasMore = r4.getHasMore();
                                } else {
                                    hasMore = 0;
                                }
                                cloudGameListCollectionResponse.setHasMore(hasMore);
                                CloudGameListCollectionResponse cloudGameListCollectionResponse2 = (CloudGameListCollectionResponse) this.mData;
                                if (r4 != 0) {
                                    cursor = r4.getCursor();
                                } else {
                                    cursor = 0;
                                }
                                cloudGameListCollectionResponse2.setCursor(cursor);
                                return;
                            }
                            return;
                        }
                        EventBusWrapper.post(r4);
                        this.mData = r4;
                    }
                }

                {
                    setUid(str);
                    setSecUid(str2);
                }
            });
        }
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

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w) {
            refreshData();
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f11157f), "getString(...)");
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.z = XGroundPlayerService.Companion.get().getCloudGameCollectChangedEvent().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 315), 52));
        if (this.w) {
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f11157f), "getString(...)");
        }
    }
}
