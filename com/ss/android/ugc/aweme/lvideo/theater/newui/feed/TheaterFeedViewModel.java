package com.ss.android.ugc.aweme.lvideo.theater.newui.feed;

import X.AbstractC554310Lhq;
import X.C410370FwG;
import X.C554320Lhr;
import X.C554370Lhw;
import Y.AConsumerS106S0100000_19;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.TheaterScene;
import com.ss.android.ugc.aweme.lvideo.theater.newui.common.EntCommonFeedApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes28.dex */
public final class TheaterFeedViewModel extends AbstractC554310Lhq<FlowAwemeSet> {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public boolean G;
    public final List<String> H;
    public FeedParam I;

    /* renamed from: J, reason: collision with root package name */
    public int f11156J;
    public boolean K;
    public boolean L;
    public int M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f11157O;
    public final MutableLiveData<String> P;
    public String Q;
    public int u;
    public Disposable v;
    public String w;
    public String x;
    public String y;
    public String z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void fl1() {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void il1() {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new FlowAwemeSet(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        this.v = null;
    }

    @Override // X.AbstractC554310Lhq, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        this.v = null;
    }

    public TheaterFeedViewModel() {
        super(new C554320Lhr(false, false, false, false, 27));
        this.w = "";
        this.x = "";
        this.y = "";
        this.z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.H = new ArrayList();
        this.f11156J = -1;
        this.M = -1;
        this.N = "";
        this.f11157O = "";
        this.P = new MutableLiveData<>();
        this.Q = "";
    }

    public final boolean Gl1() {
        if (TextUtils.isEmpty(this.x) && TextUtils.isEmpty(this.y) && TextUtils.isEmpty(this.A) && TextUtils.isEmpty(this.w)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        Hl1(LoadType.LOADDOWNWARD);
    }

    public final void Fl1(List<Aweme> list) {
        Boolean boolValueOf;
        if (!TextUtils.isEmpty(this.x) && !C410370FwG.LIZ(list)) {
            if (list != null) {
                boolean z = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), this.x)) {
                            z = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                this.P.postValue("无法查看，请浏览其他精彩内容吧");
            }
        }
        this.x = "";
        this.y = "";
        this.A = "";
        this.w = "";
    }

    public final void Hl1(LoadType loadType) {
        String str;
        String str2;
        Observable observableRequestSingleColumnData;
        if (!NetworkStateManager.getInstance().LIZ()) {
            bC0();
            return;
        }
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        Boolean boolValueOf = null;
        this.v = null;
        int iIntValue = 0;
        if (Intrinsics.areEqual(this.N, "commonFeed")) {
            EntCommonFeedApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(EntCommonFeedApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            EntCommonFeedApi entCommonFeedApi = (EntCommonFeedApi) objCreate;
            String str3 = this.x;
            int i = this.u;
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.D);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            }
            observableRequestSingleColumnData = entCommonFeedApi.requestCommonFeedData(str3, i, 10, iIntValue);
        } else {
            TheaterFeedApi.LIZ.getClass();
            Object objCreate2 = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(TheaterFeedApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate2, "create(...)");
            TheaterFeedApi theaterFeedApi = (TheaterFeedApi) objCreate2;
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(this.D);
            if (intOrNull2 != null) {
                iIntValue = intOrNull2.intValue();
            }
            int i2 = this.u;
            String str4 = this.B;
            String str5 = this.C;
            LoadType loadType2 = LoadType.REFRESH;
            String str6 = "";
            if (loadType != loadType2) {
                str = "";
            } else {
                str = this.w;
            }
            if (loadType != loadType2) {
                str2 = "";
            } else {
                str2 = this.z;
            }
            if (loadType == loadType2) {
                str6 = this.A;
            }
            String str7 = this.E;
            String str8 = this.F;
            if (!Intrinsics.areEqual(this.D, String.valueOf(TheaterScene.RELATE_RECOMMEND.getValue()))) {
                if (Gl1() && ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn()) {
                    boolValueOf = Boolean.valueOf(this.G);
                } else {
                    boolValueOf = Boolean.TRUE;
                }
            }
            observableRequestSingleColumnData = theaterFeedApi.requestSingleColumnData(iIntValue, i2, str4, str5, str, str2, str6, str7, str8, boolValueOf);
        }
        this.v = observableRequestSingleColumnData.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS106S0100000_19((Function1) new ALambdaS506S0200000_33(this, loadType, 40), 175)).observeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS362S0000000_9.get$arr$(150), 175), new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, loadType, 92), 175));
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0105, code lost:
    
        r1 = r11.I;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0107, code lost:
    
        if (r1 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
    
        r1.setAid(r5.getAid());
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0110, code lost:
    
        r2.add(r5);
        r6 = true;
     */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ml1(java.util.HashMap<java.lang.String, java.lang.Object> r12) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.feed.TheaterFeedViewModel.ml1(java.util.HashMap):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Dl1(List<Aweme> list, boolean z, boolean z2) {
        super.Dl1(list, z, false);
    }
}
