package com.ss.android.ugc.aweme.poi.ugc;

import X.C20605615dL;
import android.graphics.Typeface;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity;
import com.ss.android.ugc.aweme.poi.ugc.UgcListPopupHelper;
import com.ss.android.ugc.aweme.poi.ugc.api.UgcBrandListApi;
import com.ss.android.ugc.aweme.poi.ugc.api.UgcShopListApi;
import com.ss.android.ugc.aweme.poi.ugc.model.BrandSimplifyInfo;
import com.ss.android.ugc.aweme.poi.ugc.model.PoiSimplifyInfo;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSelectiveBarParams;
import com.ss.android.ugc.aweme.poi.ugc.response.UgcBrandListResponse;
import com.ss.android.ugc.aweme.poi.ugc.response.UgcShopListResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class UgcListPopupHelper {
    public DitoUgcRateListActivity LIZ;
    public final String LIZIZ;
    public final UgcSelectiveBarParams LIZJ;
    public final Map<String, String> LIZLLL;
    public PopupWindow LJ;
    public View LJFF;
    public View LJI;
    public DmtTextView LJII;
    public RecyclerView LJIIIIZZ;
    public final C20605615dL LJIIIZ;
    public DmtStatusView LJIIJ;
    public Disposable LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final Set<Integer> LJIILL = new LinkedHashSet();
    public boolean LJIILLIIL;
    public final Lazy LJIIZILJ;

    public final Map<String, Object> LIZ(int i) {
        UgcSelectiveBarParams ugcSelectiveBarParams;
        Map<String, Object> initialRequestParams;
        Map<String, Object> commonRequestParams;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UgcSelectiveBarParams ugcSelectiveBarParams2 = this.LIZJ;
        if (ugcSelectiveBarParams2 != null && (commonRequestParams = ugcSelectiveBarParams2.getCommonRequestParams()) != null) {
            linkedHashMap.putAll(commonRequestParams);
        }
        if (i == 1 && (ugcSelectiveBarParams = this.LIZJ) != null && (initialRequestParams = ugcSelectiveBarParams.getInitialRequestParams()) != null) {
            linkedHashMap.putAll(initialRequestParams);
        }
        return linkedHashMap;
    }

    public final void LIZIZ(int i, boolean z) {
        float fDip2Px;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (z) {
            fDip2Px = UIUtils.dip2Px(this.LIZ, 40.0f) + (Math.max(RangesKt___RangesKt.coerceAtMost(i, 6) - 1, 1) * UIUtils.dip2Px(this.LIZ, 62.0f));
        } else {
            fDip2Px = UIUtils.dip2Px(this.LIZ, 2.0f) + (RangesKt___RangesKt.coerceAtMost(i, 7) * (UIUtils.dip2Px(this.LIZ, 18.0f) + (UIUtils.dip2Px(this.LIZ, 12.0f) * 2)));
        }
        View view = this.LJI;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) fDip2Px;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
            }
        }
        View view2 = this.LJI;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.container)) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = (int) fDip2Px;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            }
        }
    }

    public final void LIZJ(final int i, final String str) {
        Integer type;
        boolean z = true;
        if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            if (i == 1) {
                DmtStatusView dmtStatusView = this.LJIIJ;
                if (dmtStatusView != null) {
                    dmtStatusView.showError();
                    return;
                }
                return;
            }
            C20605615dL c20605615dL = this.LJIIIZ;
            if (c20605615dL == null) {
                return;
            }
            c20605615dL.LLLLLLZZ();
            return;
        }
        if (this.LJIILLIIL) {
            return;
        }
        this.LJIILLIIL = true;
        if (i == 1) {
            DmtStatusView dmtStatusView2 = this.LJIIJ;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showLoading();
            }
        } else {
            C20605615dL c20605615dL2 = this.LJIIIZ;
            if (c20605615dL2 != null) {
                c20605615dL2.showLoadMoreLoading();
            }
        }
        UgcSelectiveBarParams ugcSelectiveBarParams = this.LIZJ;
        if (ugcSelectiveBarParams == null || (type = ugcSelectiveBarParams.getType()) == null || type.intValue() != 1) {
            z = false;
        }
        String str2 = "";
        if (z) {
            Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(UgcBrandListApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            UgcBrandListApi ugcBrandListApi = (UgcBrandListApi) objCreate;
            String str3 = this.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            ugcBrandListApi.requestAvailableBrands(str2, this.LJIIL, 20, LIZ(i)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Observer<UgcBrandListResponse>() { // from class: X.15jw
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.LJIIJJI = d;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    UgcListPopupHelper ugcListPopupHelper = this.a;
                    ugcListPopupHelper.LJIILLIIL = false;
                    if (i == 1) {
                        DmtStatusView dmtStatusView3 = ugcListPopupHelper.LJIIJ;
                        if (dmtStatusView3 != null) {
                            dmtStatusView3.showError();
                            return;
                        }
                        return;
                    }
                    C20605615dL c20605615dL3 = ugcListPopupHelper.LJIIIZ;
                    if (c20605615dL3 == null) {
                        return;
                    }
                    c20605615dL3.LLLLLLZZ();
                }

                @Override // io.reactivex.Observer
                public final void onNext(UgcBrandListResponse ugcBrandListResponse) {
                    int size;
                    String defaultId;
                    Object next;
                    C20605615dL c20605615dL3;
                    UgcBrandListResponse response = ugcBrandListResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    DmtStatusView dmtStatusView3 = this.a.LJIIJ;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.reset();
                    }
                    this.a.LJIILIIL = response.getHasMore();
                    this.a.LJIIL = response.getNextCursor();
                    UgcListPopupHelper ugcListPopupHelper = this.a;
                    if (!ugcListPopupHelper.LJIILIIL && (c20605615dL3 = ugcListPopupHelper.LJIIIZ) != null) {
                        c20605615dL3.LLLLLLLLLL();
                    }
                    List<BrandSimplifyInfo> listLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI != null) {
                        String str4 = str;
                        Iterator<T> it = listLJJLIIIJLJLI.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((UgcPopupSimplifyInfo) next).getId(), str4)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        UgcPopupSimplifyInfo ugcPopupSimplifyInfo = (UgcPopupSimplifyInfo) next;
                        if (ugcPopupSimplifyInfo != null) {
                            ugcPopupSimplifyInfo.setSelected(true);
                        }
                    }
                    List<BrandSimplifyInfo> listLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
                    if ((listLJJLIIIJLJLI2 instanceof List) && listLJJLIIIJLJLI2 != null) {
                        UgcListPopupHelper ugcListPopupHelper2 = this.a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listLJJLIIIJLJLI2) {
                            String id = ((UgcPopupSimplifyInfo) obj).getId();
                            UgcSelectiveBarParams ugcSelectiveBarParams2 = ugcListPopupHelper2.LIZJ;
                            if (ugcSelectiveBarParams2 != null) {
                                defaultId = ugcSelectiveBarParams2.getDefaultId();
                            } else {
                                defaultId = null;
                            }
                            if (!Intrinsics.areEqual(id, defaultId)) {
                                arrayList.add(obj);
                            }
                        }
                        C20605615dL c20605615dL4 = this.a.LJIIIZ;
                        if (c20605615dL4 != null) {
                            c20605615dL4.addData(arrayList);
                        }
                    }
                    if (i == 1) {
                        UgcListPopupHelper ugcListPopupHelper3 = this.a;
                        List<BrandSimplifyInfo> listLJJLIIIJLJLI3 = response.LJJLIIIJLJLI();
                        if (listLJJLIIIJLJLI3 != null) {
                            size = listLJJLIIIJLJLI3.size();
                        } else {
                            size = 1;
                        }
                        ugcListPopupHelper3.LIZIZ(size + 1, false);
                    }
                    this.a.LJIILLIIL = false;
                }
            });
            return;
        }
        Object objCreate2 = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(UgcShopListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate2, "create(...)");
        UgcShopListApi ugcShopListApi = (UgcShopListApi) objCreate2;
        String str4 = this.LIZIZ;
        if (str4 != null) {
            str2 = str4;
        }
        ugcShopListApi.requestAvailableShops(str2, this.LJIIL, 20, ((Boolean) this.LJIIZILJ.getValue()).booleanValue() ? 1 : 0, 5, 2, LIZ(i)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Observer<UgcShopListResponse>() { // from class: X.15jv
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.LJIIJJI = d;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (i == 1) {
                    DmtStatusView dmtStatusView3 = this.a.LJIIJ;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.showError();
                    }
                } else {
                    C20605615dL c20605615dL3 = this.a.LJIIIZ;
                    if (c20605615dL3 != null) {
                        c20605615dL3.LLLLLLZZ();
                    }
                }
                this.a.LJIILLIIL = false;
            }

            @Override // io.reactivex.Observer
            public final void onNext(UgcShopListResponse ugcShopListResponse) {
                int size;
                String defaultId;
                Object next;
                C20605615dL c20605615dL3;
                UgcShopListResponse response = ugcShopListResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                DmtStatusView dmtStatusView3 = this.a.LJIIJ;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.reset();
                }
                this.a.LJIILIIL = response.getHasMore();
                this.a.LJIIL = response.getCursor();
                UgcListPopupHelper ugcListPopupHelper = this.a;
                if (!ugcListPopupHelper.LJIILIIL && (c20605615dL3 = ugcListPopupHelper.LJIIIZ) != null) {
                    c20605615dL3.LLLLLLLLLL();
                }
                List<PoiSimplifyInfo> listLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI != null) {
                    String str5 = str;
                    Iterator<T> it = listLJJLIIIJLJLI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((UgcPopupSimplifyInfo) next).getId(), str5)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    UgcPopupSimplifyInfo ugcPopupSimplifyInfo = (UgcPopupSimplifyInfo) next;
                    if (ugcPopupSimplifyInfo != null) {
                        ugcPopupSimplifyInfo.setSelected(true);
                    }
                }
                List<PoiSimplifyInfo> listLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
                if ((listLJJLIIIJLJLI2 instanceof List) && listLJJLIIIJLJLI2 != null) {
                    UgcListPopupHelper ugcListPopupHelper2 = this.a;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLJJLIIIJLJLI2) {
                        String id = ((UgcPopupSimplifyInfo) obj).getId();
                        UgcSelectiveBarParams ugcSelectiveBarParams2 = ugcListPopupHelper2.LIZJ;
                        if (ugcSelectiveBarParams2 != null) {
                            defaultId = ugcSelectiveBarParams2.getDefaultId();
                        } else {
                            defaultId = null;
                        }
                        if (!Intrinsics.areEqual(id, defaultId)) {
                            arrayList.add(obj);
                        }
                    }
                    C20605615dL c20605615dL4 = this.a.LJIIIZ;
                    if (c20605615dL4 != null) {
                        c20605615dL4.addData(arrayList);
                    }
                }
                if (i == 1) {
                    this.a.LJIILJJIL = response.LJJLIIIJLLLLLLLZ();
                    UgcListPopupHelper ugcListPopupHelper3 = this.a;
                    List<PoiSimplifyInfo> listLJJLIIIJLJLI3 = response.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI3 != null) {
                        size = listLJJLIIIJLJLI3.size();
                    } else {
                        size = 1;
                    }
                    ugcListPopupHelper3.LIZIZ(size + 1, this.a.LJIILJJIL);
                }
                this.a.LJIILLIIL = false;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kiK, X.15dL] */
    public UgcListPopupHelper(DitoUgcRateListActivity ditoUgcRateListActivity, String str, UgcSelectiveBarParams ugcSelectiveBarParams, Map<String, String> map) {
        this.LIZ = ditoUgcRateListActivity;
        this.LIZIZ = str;
        this.LIZJ = ugcSelectiveBarParams;
        this.LIZLLL = map;
        ?? r1 = new BaseAdapter<UgcPopupSimplifyInfo>() { // from class: X.15dL
            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                String strX3;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                int adapterPosition = holder.getAdapterPosition();
                if (this.x.LJIILL.contains(Integer.valueOf(adapterPosition))) {
                    return;
                }
                List<T> list = this.mItems;
                Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                UgcPopupSimplifyInfo ugcPopupSimplifyInfo = (UgcPopupSimplifyInfo) CollectionsKt___CollectionsKt.getOrNull(list, adapterPosition);
                if (ugcPopupSimplifyInfo == null) {
                    return;
                }
                this.x.LJIILL.add(Integer.valueOf(adapterPosition));
                String poiScore = ugcPopupSimplifyInfo.getPoiScore();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                DitoUgcRateListActivity ditoUgcRateListActivity2 = this.x.LIZ;
                if (ditoUgcRateListActivity2 != null) {
                    strX3 = ditoUgcRateListActivity2.X3();
                } else {
                    strX3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("module_type", strX3);
                if (poiScore == null || StringsKt__StringsKt.isBlank(poiScore)) {
                    poiScore = "0";
                }
                eventMapBuilderNewBuilder.appendParam("poi_score", poiScore);
                eventMapBuilderNewBuilder.appendParam(this.x.LIZLLL);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("show_specific_poi", mapBuilder);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                TextView textView;
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d29be, parent, false);
                UgcListPopupHelper ugcListPopupHelper = this.x;
                if (Build.VERSION.SDK_INT >= 28 && ugcListPopupHelper.LJIILJJIL && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t63)) != null) {
                    textView.setTypeface(Typeface.create(textView.getTypeface(), LivePhotoEditExperiments.DEFAULT, false));
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C20605715dM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x.LJIILJJIL);
            }

            /* JADX WARN: Removed duplicated region for block: B:125:0x0238  */
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
                /*
                    Method dump skipped, instructions count: 613
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20605615dL.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        this.LJIIIZ = r1;
        r1.LLLLLJIL(R.string.__res_0x7f112929);
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(355));
    }
}
