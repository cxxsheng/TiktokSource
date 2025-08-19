package com.ss.android.ugc.aweme.language;

import X.C058F;
import X.C058H;
import X.C2022107pI;
import X.C2322301FoX;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.AutoRTLImageView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class RegionSelectDialog extends AlertDialog {
    public final CompositeDisposable compositeDisposable;
    public C2022107pI countryData;
    public RecyclerView list;
    public DmtStatusView loadingView;
    public AutoRTLImageView mBackBtn;
    public View maskView;
    public final List<C058H> regionList;
    public int regionType;
    public C058H selectedCityModel;
    public C058H selectedCountryModel;
    public C058H selectedProvinceModel;
    public Function3<? super C058H, ? super C058H, ? super C058H, Unit> selectionResultCallBack;
    public DmtTextView title;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        this.compositeDisposable.dispose();
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.compositeDisposable.dispose();
        super.dismiss();
    }

    public final RecyclerView getList() {
        RecyclerView recyclerView = this.list;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("list");
        return null;
    }

    public final DmtStatusView getLoadingView() {
        DmtStatusView dmtStatusView = this.loadingView;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final AutoRTLImageView getMBackBtn() {
        AutoRTLImageView autoRTLImageView = this.mBackBtn;
        if (autoRTLImageView != null) {
            return autoRTLImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBackBtn");
        return null;
    }

    public final View getMaskView() {
        View view = this.maskView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("maskView");
        return null;
    }

    public final Function3<C058H, C058H, C058H, Unit> getSelectionResultCallBack() {
        Function3 function3 = this.selectionResultCallBack;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectionResultCallBack");
        return null;
    }

    public final DmtTextView getTitle() {
        DmtTextView dmtTextView = this.title;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    public final void showCountry() {
        this.regionType = 0;
        getTitle().setText(getContext().getString(R.string.__res_0x7f114fe0));
        C058F c058f = new C058F();
        List<C058H> list = this.regionList;
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c058f.a = list;
        c058f.c = this.selectedCountryModel;
        c058f.b = new ALambdaS934S0100000_50(this, 161);
        getList().setAdapter(c058f);
        RecyclerView.LayoutManager layoutManager = getList().getLayoutManager();
        if (layoutManager != null) {
            layoutManager.scrollToPosition(CollectionsKt___CollectionsKt.indexOf(c058f.a, this.selectedCountryModel));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showCity() {
        /*
            r8 = this;
            r7 = 1
            r8.showLoading(r7)
            r0 = 2
            r8.regionType = r0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r8.getTitle()
            android.content.Context r1 = r8.getContext()
            r0 = 2131840991(0x7f114fdf, float:1.9315277E38)
            java.lang.String r0 = r1.getString(r0)
            r2.setText(r0)
            X.058F r4 = new X.058F
            r4.<init>()
            X.058I r0 = new X.058I
            r0.<init>()
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r0)
            X.07pI r0 = r8.countryData
            if (r0 == 0) goto L96
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L96
            java.util.Iterator r5 = r0.iterator()
        L35:
            boolean r0 = r5.hasNext()
            r3 = 0
            if (r0 == 0) goto L58
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0Fff r0 = (X.C400080Fff) r0
            int r0 = r0.LIZIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            X.058H r0 = r8.selectedProvinceModel
            if (r0 == 0) goto L51
            java.lang.String r3 = r0.LIZIZ
        L51:
            boolean r0 = kotlin.text.StringsKt.equals(r1, r3, r7)
            if (r0 == 0) goto L35
            r3 = r2
        L58:
            X.0Fff r3 = (X.C400080Fff) r3
            if (r3 == 0) goto L96
            java.util.List r2 = r3.LIZ()
            if (r2 == 0) goto L96
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r5 = r2.iterator()
        L71:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L9a
            java.lang.Object r1 = r5.next()
            X.0Ffe r1 = (X.C400070Ffe) r1
            X.058H r3 = new X.058H
            java.lang.String r2 = r1.LIZIZ()
            if (r2 != 0) goto L87
            java.lang.String r2 = ""
        L87:
            int r1 = r1.LIZ()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r3.<init>(r2, r1)
            r0.add(r3)
            goto L71
        L96:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L9a:
            java.util.List r1 = kotlin.collections.CollectionsKt.plus(r6, r0)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.a = r1
            X.058H r0 = r8.selectedCityModel
            r4.c = r0
            kotlin.jvm.internal.ALambdaS934S0100000_50 r1 = new kotlin.jvm.internal.ALambdaS934S0100000_50
            r0 = 160(0xa0, float:2.24E-43)
            r1.<init>(r8, r0)
            r4.b = r1
            androidx.recyclerview.widget.RecyclerView r0 = r8.getList()
            r0.setAdapter(r4)
            androidx.recyclerview.widget.RecyclerView r0 = r8.getList()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r0.getLayoutManager()
            if (r2 == 0) goto Lce
            java.util.List<? extends X.058H> r1 = r4.a
            X.058H r0 = r8.selectedCityModel
            int r0 = kotlin.collections.CollectionsKt.indexOf(r1, r0)
            r2.scrollToPosition(r0)
        Lce:
            r0 = 0
            r8.showLoading(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.language.RegionSelectDialog.showCity():void");
    }

    public final void setList(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.list = recyclerView;
    }

    public final void setLoadingView(DmtStatusView dmtStatusView) {
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.loadingView = dmtStatusView;
    }

    public final void setMBackBtn(AutoRTLImageView autoRTLImageView) {
        Intrinsics.checkNotNullParameter(autoRTLImageView, "<set-?>");
        this.mBackBtn = autoRTLImageView;
    }

    public final void setMaskView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.maskView = view;
    }

    public final void setSelectionResultCallBack(Function3<? super C058H, ? super C058H, ? super C058H, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.selectionResultCallBack = function3;
    }

    public final void setTitle(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.title = dmtTextView;
    }

    public final void showLoading(boolean z) {
        if (z) {
            getMaskView().setVisibility(0);
            getLoadingView().showLoading();
        } else {
            getMaskView().setVisibility(8);
            getLoadingView().reset(true);
        }
    }

    public final void showProvince(boolean z) {
        Observable<C2022107pI> observableObserveOn;
        C058H c058h = this.selectedCountryModel;
        if (c058h == null) {
            return;
        }
        showLoading(true);
        C2022107pI c2022107pI = this.countryData;
        if (c2022107pI != null && !z) {
            observableObserveOn = Observable.just(c2022107pI);
        } else {
            C2322301FoX c2322301FoX = RegionApi.LIZ;
            String countryCode = c058h.LIZIZ;
            c2322301FoX.getClass();
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            RegionApi regionApi = C2322301FoX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(countryCode);
            sb.append("_en_L3.json");
            observableObserveOn = regionApi.getCountryDetail(StringBuilderCache.release(sb)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        }
        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 163), 39), new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(this, c058h, 33), 39));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.compositeDisposable.add(disposableSubscribe);
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2c4b);
        View viewFindViewById = findViewById(R.id.back_btn);
        Intrinsics.checkNotNull(viewFindViewById);
        setMBackBtn((AutoRTLImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNull(viewFindViewById2);
        setTitle((DmtTextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.list);
        Intrinsics.checkNotNull(viewFindViewById3);
        setList((RecyclerView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.loading_view);
        Intrinsics.checkNotNull(viewFindViewById4);
        setLoadingView((DmtStatusView) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.dvt);
        Intrinsics.checkNotNull(viewFindViewById5);
        setMaskView(viewFindViewById5);
        getList().setLayoutManager(new LinearLayoutManager(getContext()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMBackBtn(), new ACListenerS42S0100000_4(this, 384));
        Set<String> set = RegionHelper.LIZ;
        getLoadingView().setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        showCountry();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RegionSelectDialog(Context context, List<? extends C058H> regionList, C058H c058h) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(regionList, "regionList");
        this.regionList = regionList;
        this.selectedCountryModel = c058h;
        this.compositeDisposable = new CompositeDisposable();
    }
}
