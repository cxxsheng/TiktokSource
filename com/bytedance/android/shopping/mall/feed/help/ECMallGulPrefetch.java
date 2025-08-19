package com.bytedance.android.shopping.mall.feed.help;

import X.C01X9;
import X.C0NBA;
import X.C363001Mj;
import X.C582800Mmh;
import X.C584280Mp5;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECMallGulPrefetch implements ECHybridNetworkTask.Callback {
    public static final Lazy<C584280Mp5> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(244));
    public HomePageDTO LIZIZ;
    public ECHybridNetworkVO LIZJ;
    public Function2<? super HomePageDTO, ? super ECHybridNetworkVO, Unit> LIZLLL;
    public Function0<Unit> LJ;
    public C363001Mj LJFF;
    public final Object LIZ = new Object();
    public String LJI = "init";

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
    }

    public static final class Companion {
        public static C584280Mp5 LIZ() {
            return ECMallGulPrefetch.LJII.getValue();
        }
    }

    public final void LJI() {
        synchronized (this.LIZ) {
            this.LJI = "running";
        }
    }

    public final void LIZ() {
        synchronized (this.LIZ) {
            this.LJI = "init";
            this.LIZIZ = null;
            this.LJ = null;
            this.LIZLLL = null;
        }
    }

    public final C363001Mj LJFF() {
        BffBizInfo bizInfo;
        List<String> filters;
        HomePageDTO homePageDTO = this.LIZIZ;
        if (homePageDTO != null) {
            ArrayList arrayList = new ArrayList();
            HomePageBffDTO bff = homePageDTO.getBff();
            if (bff != null && (bizInfo = bff.getBizInfo()) != null && (filters = bizInfo.getFilters()) != null) {
                Iterator<T> it = filters.iterator();
                while (it.hasNext()) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"_"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        arrayList.add(new C01X9(StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(0)), (String) listSplit$default.get(1)));
                    }
                }
            }
            return new C363001Mj(arrayList);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        synchronized (this.LIZ) {
            this.LJI = "init";
            Function0<Unit> function0 = this.LJ;
            if (function0 != null) {
                function0.invoke();
            }
            this.LJ = null;
            this.LIZLLL = null;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        C582800Mmh.LIZJ(apiKey, result, requestVO);
        if (!Intrinsics.areEqual(apiKey, "favorite_feed")) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBA c0nba = C0NBA.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on result in gul prefetch, state is ");
        sb.append(this.LJI);
        ECMallLogUtil.LIZLLL(c0nba, StringBuilderCache.release(sb));
        try {
            HomePageDTO homePageDTO = (HomePageDTO) new Gson().fromJson(result, HomePageDTO.class);
            if (homePageDTO == null) {
                Function0<Unit> function0 = this.LJ;
                if (function0 != null) {
                    function0.invoke();
                }
                LIZ();
                return;
            }
            synchronized (this.LIZ) {
                String str = this.LJI;
                int iHashCode = str.hashCode();
                if (iHashCode != -180585540) {
                    if (iHashCode != 3237136) {
                        if (iHashCode == 301635111 && str.equals("wait_result")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("success ballback is ");
                            sb2.append(this.LIZLLL);
                            ECMallLogUtil.LIZLLL(c0nba, StringBuilderCache.release(sb2));
                            ECHybridExtensionsKt.LIZJ(new ALambdaS288S0300000_14((Function2) this.LIZLLL, (Function2<? super HomePageDTO, ? super ECHybridNetworkVO, Unit>) homePageDTO, (HomePageDTO) requestVO, (ECHybridNetworkVO) 18));
                            this.LIZLLL = null;
                            this.LJ = null;
                            this.LJI = "init";
                            return;
                        }
                    } else if (str.equals("init")) {
                        LIZ();
                        return;
                    }
                } else if (str.equals("invalid_second")) {
                    Function0<Unit> function02 = this.LJ;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    LIZ();
                    return;
                }
                this.LIZIZ = homePageDTO;
                this.LIZJ = requestVO;
                this.LJI = "finish";
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.ecm38", "ores", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            Function0<Unit> function03 = this.LJ;
            if (function03 != null) {
                function03.invoke();
            }
        }
    }
}
