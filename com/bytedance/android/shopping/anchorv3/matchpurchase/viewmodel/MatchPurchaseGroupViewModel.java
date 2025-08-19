package com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel;

import X.C0E5M;
import X.C318760CUt;
import X.C342790DPe;
import X.C342800DPf;
import X.C342820DPh;
import X.InterfaceC338530D8u;
import Y.AConsumerS95S0100000_7;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.PurchaseButtonVO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.SkuProductDetailParam;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.SkuSelectStruct;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes53.dex */
public final class MatchPurchaseGroupViewModel extends BaseViewModel {
    public String a;
    public MatchPurchaseParams b;
    public final MatchPurchaseRepository c;
    public List<SkuProductDetailParam> d;
    public final QLiveData<CombinationVO> e;
    public final QLiveData<ECUrlModel> f;
    public final QLiveData<C342790DPe> g;
    public final QLiveData<PurchaseButtonVO> h;
    public final QLiveData<Boolean> i;
    public PurchaseButtonVO j;
    public List<Boolean> k;
    public List<C342800DPf> l;

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<List<SkuSelectStruct>> f7030m;
    public final QLiveData<Boolean> n;
    public final QLiveData<C318760CUt> o;
    public final QLiveData<Boolean> p;
    public boolean q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final QLiveData<String> f7031t;

    public final boolean isFullScreen() {
        return this.b.isFullScreen();
    }

    public final boolean al1() {
        if (this.b.getTag() == 0) {
            return true;
        }
        return false;
    }

    public final boolean Zk1() {
        String str;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.a);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Object obj = btmSDK.createReportParams("a1.b08434.c0.d0", pageFinderVia).get("btm_pre");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "a1.b0715", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "a1128.b3295", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "a1128.b7947", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final void Yk1() {
        SkuSelectStruct skuSelectStruct;
        C342790DPe value;
        List<C342820DPh> list;
        C342820DPh c342820DPh;
        QLiveData<List<SkuSelectStruct>> qLiveData = this.f7030m;
        List<Boolean> list2 = this.k;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((Boolean) obj).booleanValue() && ((value = this.g.getValue()) == null || (list = value.LIZIZ) == null || (c342820DPh = (C342820DPh) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || c342820DPh.j)) {
                skuSelectStruct = new SkuSelectStruct(this.d.get(i).getProductId(), this.d.get(i).getPromotionId(), this.l.get(i).LIZ);
            } else {
                skuSelectStruct = null;
            }
            arrayList.add(skuSelectStruct);
            i = i2;
        }
        qLiveData.setValue(CollectionsKt___CollectionsKt.filterNotNull(arrayList));
    }

    public MatchPurchaseGroupViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.b = new MatchPurchaseParams("", null, "", 0, 0, "", "", "", "", "", "", "", "", "", 0, true, true, "", "");
        this.c = MatchPurchaseRepository.LIZ;
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
        this.h = new QLiveData<>();
        QLiveData<Boolean> qLiveData = new QLiveData<>();
        this.i = qLiveData;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.f7030m = new QLiveData<>();
        QLiveData<Boolean> qLiveData2 = new QLiveData<>();
        this.n = qLiveData2;
        this.o = new QLiveData<>();
        QLiveData<Boolean> qLiveData3 = new QLiveData<>();
        this.p = qLiveData3;
        this.s = "";
        this.f7031t = new QLiveData<>();
        qLiveData2.setValue(Boolean.FALSE);
        Boolean bool = Boolean.TRUE;
        qLiveData3.setValue(bool);
        qLiveData.setValue(bool);
    }

    public final void cl1(MatchPurchaseParams matchPurchaseParams) {
        if (matchPurchaseParams != null) {
            this.b = matchPurchaseParams;
        }
        if (!isFullScreen()) {
            C0E5M c0e5m = C0E5M.LIZ;
            MatchPurchaseHelper.LIZ.getClass();
            InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(MatchPurchaseHelper.LIZIZ);
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZ("request_start");
            }
        }
        SchedulerUtilKt.io2main(this.c.LIZ(this.b, 0)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 78), 15), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel$getMatchPurchasePageInfo$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                ECExceptionMonitor.ensureNotReachHere(String.valueOf(th.getMessage()));
                return Unit.INSTANCE;
            }
        }, 15));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(java.util.List<com.bytedance.android.shopping.anchorv3.matchpurchase.model.SkuSelectStruct> r18) {
        /*
            r17 = this;
            java.lang.String r0 = "checkList"
            r3 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = r17
            com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository r2 = r0.c
            com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams r1 = r0.b
            r2.getClass()
            java.lang.String r2 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            X.0DPl r2 = com.bytedance.android.shopping.anchorv3.matchpurchase.repository.api.MatchPurchaseApi.LIZ
            r2.getClass()
            com.bytedance.android.shopping.anchorv3.matchpurchase.repository.api.MatchPurchaseApi r5 = X.C342860DPl.LIZIZ
            if (r5 == 0) goto L75
            java.lang.String r6 = r1.getCombinationIds()
            java.lang.String r2 = ","
            java.lang.String[] r7 = new java.lang.String[]{r2}
            r8 = 0
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r4 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            int r2 = r1.getCurPageIndex()
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r4, r2)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L3e
            java.lang.String r6 = ""
        L3e:
            java.lang.String r7 = r1.getKolId()
            java.lang.String r8 = r1.getEnterFrom()
            java.lang.String r9 = r1.getMetaParam()
            java.lang.String r10 = r1.getCpsTrack()
            java.lang.String r11 = r1.getMarketingChannel()
            com.google.gson.Gson r2 = com.bytedance.android.ec.core.utils.GsonHelper.get()
            java.lang.String r12 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r2, r3)
            java.lang.String r2 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.String r13 = r1.getProductId()
            java.lang.String r14 = r1.getPromotionId()
            java.lang.String r15 = r1.getRequestAdditions()
            java.lang.String r16 = r1.getCombinationPromotionList()
            io.reactivex.Observable r2 = r5.getMatchPurchaseInfoDynamic(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            if (r2 != 0) goto L85
        L75:
            java.lang.Exception r2 = new java.lang.Exception
            java.lang.String r1 = "MatchPurchaseApi INSTANCE NULL"
            r2.<init>(r1)
            io.reactivex.Observable r2 = io.reactivex.Observable.error(r2)
            java.lang.String r1 = "error(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
        L85:
            io.reactivex.Observable r4 = com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt.io2main(r2)
            kotlin.jvm.internal.ALambdaS891S0100000_7 r2 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r1 = 79
            r2.<init>(r0, r1)
            Y.AConsumerS95S0100000_7 r3 = new Y.AConsumerS95S0100000_7
            r1 = 15
            r3.<init>(r2, r1)
            kotlin.jvm.internal.ALambdaS891S0100000_7 r2 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r1 = 80
            r2.<init>(r0, r1)
            Y.AConsumerS95S0100000_7 r1 = new Y.AConsumerS95S0100000_7
            r0 = 15
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel.bl1(java.util.List):void");
    }
}
