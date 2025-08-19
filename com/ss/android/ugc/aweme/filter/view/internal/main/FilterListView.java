package com.ss.android.ugc.aweme.filter.view.internal.main;

import X.AbstractC1021160cZT;
import X.AbstractC1359480lN9;
import X.C0D8K;
import X.C0D8L;
import X.C1359420lN3;
import X.C1359830lNi;
import X.C1361790lQs;
import X.C1361800lQt;
import X.InterfaceC1359800lNf;
import X.InterfaceC1367300lZl;
import X.RunnableC1359790lNe;
import Y.AObjectS166S0100000_29;
import Y.ASListenerS0S0111000_29;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterListView;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS487S0000000_29;
import kotlin.jvm.internal.ALambdaS130S0101000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class FilterListView implements InterfaceC1367300lZl {
    public static final Function3<InterfaceC1367300lZl, FilterBean, FilterState, Unit> LJIILLIIL = AFLambdaS487S0000000_29.get$arr$(4);
    public final RecyclerView LIZ;
    public final LifecycleOwner LIZIZ;
    public final IFilterListViewSelectionViewModel LIZJ;
    public final InterfaceC1359800lNf LIZLLL;
    public final Function3<InterfaceC1367300lZl, FilterBean, FilterState, Unit> LJ;
    public final C1361800lQt LJFF;
    public final C1361790lQs LJI;
    public final C1359420lN3 LJII;
    public Map<FilterBean, ? extends FilterState> LJIIIIZZ;
    public FilterBean LJIIIZ;
    public final PublishSubject LJIIJ;
    public final PublishSubject LJIIJJI;
    public final PublishSubject LJIIL;
    public final PublishSubject LJIILIIL;
    public final Function2<? super FilterBean, ? super FilterState, Unit> LJIILJJIL;
    public Function2<? super FilterBean, ? super FilterState, Unit> LJIILL;

    @Override // X.InterfaceC1367300lZl
    public final FilterBean getSelected() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1367300lZl
    public final Observable<FilterBean> LJII() {
        Observable observableHide = this.LJIIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1367300lZl
    public final Observable<C0D8K<C1359830lNi>> LJJI() {
        Observable observableHide = this.LJIIJJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1367300lZl
    public final Observable<FilterBean> LJJIIJ() {
        Observable observableHide = this.LJIILIIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final Observable<FilterBean> LJJIIJZLJL() {
        Observable observableHide = this.LJIIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1367300lZl
    public final void LIZ() {
        if (this.LIZ.getWidth() == 0) {
            TimonTransmit.android_view_View_post(this.LIZ, new RunnableC1359790lNe(this, 0, 0));
        } else {
            this.LIZ.scrollToPosition(0);
        }
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIILL(Function2<? super FilterBean, ? super FilterState, Unit> function2) {
        this.LJIILL = function2;
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIIIIZZ(FilterBean filterBean) {
        LJJIIZ(filterBean, new ALambdaS130S0101000_29(this, 0, 1));
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIIL(FilterBean filterBean) {
        LJJIIZ(filterBean, new ALambdaS913S0100000_29(this, 353));
    }

    public final void LJJIIZI(C1359830lNi c1359830lNi) {
        FilterBean filterBean = this.LJIIIZ;
        if (filterBean == null && c1359830lNi.LIZIZ == null) {
            return;
        }
        this.LJIIIZ = c1359830lNi.LIZIZ;
        ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 354);
        if (!Intrinsics.areEqual(filterBean, c1359830lNi.LIZIZ)) {
            aLambdaS913S0100000_29.invoke(filterBean);
            aLambdaS913S0100000_29.invoke(c1359830lNi.LIZIZ);
        }
        this.LJIIJJI.onNext(C0D8L.LIZ(c1359830lNi));
    }

    @Override // X.InterfaceC1367320lZn
    public final void LJIILIIL(Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> filterList) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = filterList.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            arrayList.addAll((Collection) ((Map.Entry) it.next()).getValue());
            if (i < filterList.size() - 1 && (!((Collection) r1.getValue()).isEmpty())) {
                arrayList2.add(TuplesKt.to(Integer.valueOf(arrayList.size() - 1), Unit.INSTANCE));
            }
            i = i2;
        }
        C1361790lQs c1361790lQs = this.LJI;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object filter = it2.next();
            Map<FilterBean, ? extends FilterState> states = this.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(states, "states");
            Intrinsics.checkNotNullParameter(filter, "filter");
            FilterState filterState = states.get(filter);
            if (filterState == null) {
                filterState = FilterState.FILTER_STATE_UNKNOWN;
            }
            arrayList3.add(TuplesKt.to(filter, filterState));
        }
        c1361790lQs.LLLLIL(arrayList3);
        LLLLLJIL(arrayList2);
        InterfaceC1359800lNf interfaceC1359800lNf = this.LIZLLL;
        if (interfaceC1359800lNf != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator<Map.Entry<EffectCategoryResponse, ? extends List<? extends FilterBean>>> it3 = filterList.entrySet().iterator();
            while (it3.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList4, it3.next().getValue());
            }
            interfaceC1359800lNf.hN(arrayList4);
        }
    }

    @Override // X.InterfaceC1367300lZl
    public final void LIZIZ(FilterBean filterBean, IFilterListViewSelectionViewModel.FilterSelectReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LJIIL(filterBean);
        IFilterListViewSelectionViewModel iFilterListViewSelectionViewModel = this.LIZJ;
        if (iFilterListViewSelectionViewModel != null) {
            iFilterListViewSelectionViewModel.rX0(filterBean, jElapsedRealtime, reason);
        } else {
            LJJIIZI(new C1359830lNi(jElapsedRealtime, filterBean, false, reason));
        }
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIIIZ(FilterBean data, FilterState state) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJIIJ.onNext(data);
        Function3<InterfaceC1367300lZl, FilterBean, FilterState, Unit> function3 = this.LJ;
        if (function3 != null) {
            function3.invoke(this, data, state);
        }
    }

    public final void LJJIIZ(FilterBean filterBean, Function1<? super Integer, Unit> function1) {
        if (filterBean != null) {
            Iterator<Pair<? extends FilterBean, ? extends FilterState>> it = getData().iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(filterBean, it.next().getFirst())) {
                    if (i >= 0) {
                        function1.invoke(Integer.valueOf(LLLLLIL(i)));
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0lQs] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0lN3, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public FilterListView(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, IFilterListViewSelectionViewModel iFilterListViewSelectionViewModel, InterfaceC1359800lNf interfaceC1359800lNf, Function3<? super InterfaceC1367300lZl, ? super FilterBean, ? super FilterState, Unit> function3, C1361800lQt filterListViewConfig) {
        LiveData<C1359830lNi> liveDataZj1;
        MutableLiveData mutableLiveDataTH;
        StyleRecyclerView styleRecyclerView;
        StyleRecyclerView styleRecyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(filterListViewConfig, "filterListViewConfig");
        this.LIZ = recyclerView;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = iFilterListViewSelectionViewModel;
        this.LIZLLL = interfaceC1359800lNf;
        this.LJ = function3;
        this.LJFF = filterListViewConfig;
        final ?? r0 = new AbstractC1359480lN9<Pair<? extends FilterBean, ? extends FilterState>>() { // from class: X.0lQs
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                FilterListView filterListView = this.b;
                Function2<? super FilterBean, ? super FilterState, Unit> clickListener = filterListView.LJIILJJIL;
                filterListView.getClass();
                Intrinsics.checkNotNullParameter(clickListener, "clickListener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02a1, parent, false);
                Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Function1<? super TextView, Unit> function1 = filterListView.LJFF.LIZLLL;
                ALambdaS502S0200000_29 aLambdaS502S0200000_29 = new ALambdaS502S0200000_29(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, filterListView, 32);
                C1827270xXe c1827270xXe = new C1827270xXe(context);
                aLambdaS502S0200000_29.invoke(c1827270xXe);
                C1827820xYX c1827820xYXBuild = c1827270xXe.build();
                TextView textView = c1827820xYXBuild.getTextView();
                if (textView != null) {
                    if (AVViewConfig.LJII.LIZ().LIZIZ) {
                        textView.setTextSize(12.0f);
                        C0X0R.LIZJ(textView);
                    } else {
                        textView.setTextSize(11.0f);
                        textView.setTypeface(Typeface.defaultFromStyle(0));
                    }
                    if (function1 != null) {
                        function1.invoke(textView);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1827820xYXBuild, new ViewGroup.LayoutParams(-2, -2));
                c1827820xYXBuild.setId(R.id.l___res_0x7f0a530e);
                SceneContextHookUtil.setViewInvokePoint(c1827820xYXBuild, "com.ss.android.ugc.aweme.filter.view.internal.main.FilterListView.createFilterViewHolder()");
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_1_res_0x7f0a52a3)).addView(c1827820xYXBuild, 0);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C679340Qe1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, filterListView.LJFF, clickListener);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
                Pair pair;
                C679340Qe1 c679340Qe1;
                boolean zAreEqual;
                String string;
                String string2;
                int iIntValue;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Pair<? extends FilterBean, ? extends FilterState> pairLJFF = LJFF(i);
                FilterListView filterListView = this.b;
                FilterBean filterBean = pairLJFF.getFirst();
                FilterState filterState = pairLJFF.getSecond();
                filterListView.getClass();
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                Intrinsics.checkNotNullParameter(filterState, "filterState");
                AbstractC1390720mBX abstractC1390720mBXInvoke = null;
                if ((holder instanceof C679340Qe1) && (c679340Qe1 = (C679340Qe1) holder) != null) {
                    FilterBean filterBean2 = filterListView.LJIIIZ;
                    if (filterBean2 != null) {
                        zAreEqual = Intrinsics.areEqual(filterBean, filterBean2);
                    } else {
                        zAreEqual = false;
                    }
                    CircleDraweeView imageView = c679340Qe1.d.getImageView();
                    Uri thumbnailFileUri = filterBean.getThumbnailFileUri();
                    if (thumbnailFileUri != null) {
                        string = thumbnailFileUri.toString();
                    } else {
                        string = null;
                    }
                    Function0<AbstractC1390720mBX> function0 = c679340Qe1.a.LJI;
                    if (function0 != null) {
                        abstractC1390720mBXInvoke = function0.invoke();
                    }
                    AVFrescoHelper.bindImage(imageView, string, abstractC1390720mBXInvoke);
                    c679340Qe1.d.setText(filterBean.getName());
                    c679340Qe1.d.setCustomSelected(zAreEqual);
                    C1827820xYX c1827820xYX = c679340Qe1.d;
                    if (zAreEqual) {
                        string2 = c679340Qe1.itemView.getContext().getString(R.string.__res_0x7f11308a, filterBean.getName());
                    } else {
                        string2 = c679340Qe1.itemView.getContext().getString(R.string.__res_0x7f11308b, filterBean.getName());
                    }
                    c1827820xYX.setContentDescription(string2);
                    if (c679340Qe1.g != filterState) {
                        int i2 = C1361810lQu.LIZ[filterState.ordinal()];
                        if (i2 != 1 && i2 != 2) {
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 5) {
                                    c679340Qe1.c.setVisibility(0);
                                    Integer numValueOf = Integer.valueOf(c679340Qe1.a.LJ);
                                    if (numValueOf.intValue() != 0) {
                                        iIntValue = numValueOf.intValue();
                                    } else {
                                        iIntValue = R.drawable.__res_0x7f080658;
                                    }
                                    c679340Qe1.c.setImageResource(iIntValue);
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c679340Qe1.c, "rotation", 0.0f, 360.0f);
                                    objectAnimatorOfFloat.setDuration(800L);
                                    objectAnimatorOfFloat.setRepeatMode(1);
                                    objectAnimatorOfFloat.setRepeatCount(-1);
                                    objectAnimatorOfFloat.start();
                                    c679340Qe1.e = objectAnimatorOfFloat;
                                }
                            } else {
                                c679340Qe1.h2();
                                c679340Qe1.c.setVisibility(8);
                            }
                        } else {
                            c679340Qe1.h2();
                            c679340Qe1.c.setVisibility(0);
                        }
                    }
                    c679340Qe1.f = filterBean;
                    c679340Qe1.g = filterState;
                }
                if (this.b.LJFF.LJII && (pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(getData(), LLLLLILLIL(i))) != null) {
                    this.b.LJIILIIL.onNext(pair.getFirst());
                }
            }
        };
        this.LJI = r0;
        ?? r4 = new AbstractC1021160cZT<Unit>(this, r0) { // from class: X.0lN3
            public final /* synthetic */ FilterListView d;

            @Override // X.AbstractC1021160cZT
            public final RecyclerView.ViewHolder LLLLL(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.d.getClass();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d029f, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1359270lMo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r0);
                Intrinsics.checkNotNullParameter(r0, "delegate");
                this.d = this;
            }

            @Override // X.AbstractC1021160cZT
            public final void LLLLJI(RecyclerView.ViewHolder holder, Unit data) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
            }
        };
        this.LJII = r4;
        this.LJIIIIZZ = MapsKt__MapsKt.emptyMap();
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIJ = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIIJJI = publishSubjectCreate2;
        PublishSubject publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIIL = publishSubjectCreate3;
        PublishSubject publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIILIIL = publishSubjectCreate4;
        this.LJIILJJIL = new ALambdaS966S0100000_29(this, 15);
        boolean z = recyclerView instanceof StyleRecyclerView;
        if (z && (styleRecyclerView2 = (StyleRecyclerView) recyclerView) != null) {
            styleRecyclerView2.setItemShowBorder(filterListViewConfig.LIZIZ);
        }
        Context context = recyclerView.getContext();
        if (context != null && z && (styleRecyclerView = (StyleRecyclerView) recyclerView) != null) {
            styleRecyclerView.setItemMargin((int) UIUtils.dip2Px(context, filterListViewConfig.LIZ));
        }
        recyclerView.setAdapter(r4);
        if (interfaceC1359800lNf != null && (mutableLiveDataTH = interfaceC1359800lNf.tH()) != null) {
            mutableLiveDataTH.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 142));
        }
        if (iFilterListViewSelectionViewModel != null && (liveDataZj1 = iFilterListViewSelectionViewModel.zj1()) != null) {
            liveDataZj1.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 143));
        }
        recyclerView.addOnScrollListener(new ASListenerS0S0111000_29(this, 0));
    }
}
