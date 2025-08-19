package com.ss.android.ugc.aweme.im.business.readedpage.hades.dialog;

import X.AbstractC675860QWf;
import X.C396290FYy;
import X.C675830QWc;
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
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ReadDetailFragmentV3 extends AbstractC675860QWf {
    public Map<Integer, View> e;
    public Disposable f;
    public String g;

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/readedpage/hades/dialog/ReadDetailFragmentV3";
    }

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReadDetailFragmentV3";
    }

    @Override // X.AbstractC675860QWf
    public final int uV() {
        return R.string.__res_0x7f114261;
    }

    @Override // X.AbstractC675860QWf
    public final void _$_clearFindViewByIdCache() {
        this.e.clear();
    }

    public ReadDetailFragmentV3() {
        super(false);
        this.e = new LinkedHashMap();
        this.g = "";
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        _$_clearFindViewByIdCache();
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2517));
            builderCreateDefaultBuilder.setErrorView(dmtTextView);
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
        LikeReadDetailDialogV3.Companion.getClass();
        Function0<? extends Observable<List<IMMember>>> function0 = LikeReadDetailDialogV3.loadingReadData;
        if (function0 != null && (observableInvoke = function0.invoke()) != null && (observableObserveOn = observableInvoke.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 267), 15), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 268), 15));
        } else {
            disposableSubscribe = null;
        }
        this.f = disposableSubscribe;
    }

    @Override // X.AbstractC675860QWf
    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("key_conversation_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.g = string;
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.yfj);
        C675830QWc c675830QWc = LikeReadDetailDialogV3.Companion;
        c675830QWc.getClass();
        if (LikeReadDetailDialogV3.loadingReadData != null) {
            vV();
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = this.g;
        c675830QWc.getClass();
        List<IMMember> list = LikeReadDetailDialogV3.readedItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        recyclerView.setAdapter(new C396290FYy(context, str, arrayList));
    }
}
