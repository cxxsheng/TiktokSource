package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment;

import X.C1499605nD;
import X.C1500805nP;
import X.C1500905nQ;
import X.C1501005nR;
import X.C1510505oy;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadingAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes23.dex */
public final class DownloadingFragment extends BaseFragment {
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 254));
    public boolean g;

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/cache/offlinemode/download_center/fragment/DownloadingFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DownloadingFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment
    public final int layoutResId() {
        return R.layout.__res_0x7f0d0966;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    public final DuxButton wV() {
        return (DuxButton) this.f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        NextLiveData<String> nextLiveData;
        super.onDestroy();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        C1501005nR c1501005nRVV = vV();
        if (c1501005nRVV != null && (nextLiveData = c1501005nRVV.b) != null) {
            nextLiveData.setValue("离线缓存");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment
    public final void initView() {
        NextLiveData<Integer> nextLiveData;
        C1501005nR c1501005nRVV = vV();
        if (c1501005nRVV != null && (nextLiveData = c1501005nRVV.a) != null) {
            nextLiveData.observe(this, new C1500805nP(new ALambdaS886S0100000_2(this, 214)), true);
        }
        DuxButton duxButtonWV = wV();
        if (duxButtonWV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButtonWV, new ACListenerS40S0100000_2(this, 2055));
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText("暂无正在缓存的内容");
        titleView.setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
            ViewExtensionsKt.makeGone(duxVacantView.getDescView());
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
            duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                ViewGroup.LayoutParams layoutParams2 = statusView.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    Context context2 = getContext();
                    if (context2 != null) {
                        AhaUtil.Companion.getClass();
                        marginLayoutParams2.height = UIUtils.getScreenHeight(context2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView, marginLayoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder.useDefaultLoadingView();
                builderCreateDefaultBuilder.setEmptyView(duxVacantView);
                statusView2.setBuilder(builderCreateDefaultBuilder);
            }
            initRecyclerView();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        NextLiveData<String> nextLiveData;
        super.onCreate(bundle);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        C1501005nR c1501005nRVV = vV();
        if (c1501005nRVV != null && (nextLiveData = c1501005nRVV.b) != null) {
            nextLiveData.setValue("正在缓存");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDownloadCountChanged(C1500905nQ event) {
        DmtStatusView statusView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 0 && event.LIZ == 0 && (statusView = getStatusView()) != null) {
            statusView.showEmpty();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDownloadStateEvent(C1510505oy event) {
        NextLiveData<Integer> nextLiveData;
        DownloadingAdapter downloadingAdapter;
        NextLiveData<Integer> nextLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZIZ;
        if (i == 5) {
            RecyclerView recyclerViewUV = uV();
            RecyclerView.Adapter adapter = null;
            if (recyclerViewUV != null) {
                adapter = recyclerViewUV.getAdapter();
            }
            if ((adapter instanceof DownloadingAdapter) && (downloadingAdapter = (DownloadingAdapter) adapter) != null) {
                Aweme aweme = event.LIZ;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Collection collection = downloadingAdapter.mItems;
                Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
                Iterator it = collection.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(aweme.getAid(), ((Aweme) next).getAid())) {
                        if (i2 >= 0 && i2 < downloadingAdapter.mItems.size()) {
                            downloadingAdapter.mItems.remove(i2);
                            downloadingAdapter.notifyItemRemoved(i2);
                            C1501005nR c1501005nR = (C1501005nR) downloadingAdapter.y.getValue();
                            if (c1501005nR != null && (nextLiveData2 = c1501005nR.a) != null) {
                                nextLiveData2.setValue(0);
                            }
                        }
                    } else {
                        i2 = i3;
                    }
                }
                if (downloadingAdapter.getBasicItemCount() == 0) {
                    DmtStatusView statusView = getStatusView();
                    if (statusView != null) {
                        statusView.showEmpty();
                    }
                    DuxButton duxButtonWV = wV();
                    if (duxButtonWV != null) {
                        ViewExtensionsKt.makeGone(duxButtonWV);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        C1501005nR c1501005nRVV = vV();
        if (c1501005nRVV != null && (nextLiveData = c1501005nRVV.a) != null) {
            nextLiveData.setValue(2);
        }
        DmtStatusView statusView2 = getStatusView();
        if (statusView2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(statusView2);
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DownloadingAdapter downloadingAdapter = new DownloadingAdapter(activity);
            RecyclerView recyclerViewUV = uV();
            if (recyclerViewUV != null) {
                recyclerViewUV.setAdapter(downloadingAdapter);
            }
            ALambdaS475S0200000_2 aLambdaS475S0200000_2 = new ALambdaS475S0200000_2(this, downloadingAdapter, 25);
            if (C1499605nD.LIZ) {
                Task.callInBackground(new Callable() { // from class: X.05nF
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                        List listLJIJ = OfflineActiveDownloadManager.LJIJ();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listLJIJ) {
                            String aid = ((Aweme) obj).getAid();
                            if (aid != null && aid.length() != 0) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                }).continueWith(new AContinuationS658S0100000_2((Function1) aLambdaS475S0200000_2, 6), Task.UI_THREAD_EXECUTOR);
            } else {
                Task.call(new Callable() { // from class: X.05nG
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                        List listLJIJ = OfflineActiveDownloadManager.LJIJ();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listLJIJ) {
                            String aid = ((Aweme) obj).getAid();
                            if (aid != null && aid.length() != 0) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                }).continueWith(new AContinuationS658S0100000_2((Function1) aLambdaS475S0200000_2, 6), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
