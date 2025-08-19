package com.ss.android.ugc.aweme.im.business.readedpage.bottom;

import X.AbstractC675860QWf;
import X.C0QX0;
import X.C396290FYy;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS103S0100000_16;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IndexOfBugfixSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class HaveReadItemFragment extends AbstractC675860QWf {
    public Disposable e;

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/readedpage/bottom/HaveReadItemFragment";
    }

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HaveReadItemFragment";
    }

    @Override // X.AbstractC675860QWf
    public final int uV() {
        return R.string.__res_0x7f114261;
    }

    public HaveReadItemFragment() {
        super(true);
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    public final void vV() {
        Disposable disposableSubscribe;
        Observable<List<IMMember>> observableInvoke;
        Observable<List<IMMember>> observableObserveOn;
        if (getContext() != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView.setText(R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2516));
            builderCreateDefaultBuilder.setErrorView(dmtTextView);
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
        HasReadLikeBottomDialog.Companion.getClass();
        Function0<? extends Observable<List<IMMember>>> function0 = HasReadLikeBottomDialog.loadingReadData;
        if (function0 != null && (observableInvoke = function0.invoke()) != null && (observableObserveOn = observableInvoke.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 265), 14), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 266), 14));
        } else {
            disposableSubscribe = null;
        }
        this.e = disposableSubscribe;
    }

    public HaveReadItemFragment(Object obj) {
        super(true);
    }

    public HaveReadItemFragment(int i) {
        super(false);
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C396290FYy c396290FYy;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.yfj);
        C0QX0 c0qx0 = HasReadLikeBottomDialog.Companion;
        c0qx0.getClass();
        if (HasReadLikeBottomDialog.loadingReadData != null) {
            vV();
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Lazy lazy = IndexOfBugfixSetting.LIZ;
        if (((Boolean) IndexOfBugfixSetting.LIZ.getValue()).booleanValue()) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c0qx0.getClass();
            String str = HasReadLikeBottomDialog.CONVERSATION_ID;
            c0qx0.getClass();
            List<IMMember> list = HasReadLikeBottomDialog.readedItemList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            c396290FYy = new C396290FYy(context, str, arrayList);
        } else {
            Context context2 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c0qx0.getClass();
            String str2 = HasReadLikeBottomDialog.CONVERSATION_ID;
            c0qx0.getClass();
            c396290FYy = new C396290FYy(context2, str2, HasReadLikeBottomDialog.readedItemList);
        }
        recyclerView.setAdapter(c396290FYy);
    }
}
