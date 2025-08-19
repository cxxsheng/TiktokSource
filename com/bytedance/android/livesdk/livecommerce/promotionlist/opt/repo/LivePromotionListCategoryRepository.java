package com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo;

import X.C0OP6;
import X.C2211111BZa;
import X.C2335311GMs;
import X.C2339611GbM;
import X.C2344691GjY;
import X.C2345431Gkk;
import X.C2345571Gky;
import X.InterfaceC2345491Gkq;
import X.InterfaceC2345501Gkr;
import X.InterfaceC2345531Gku;
import X.InterfaceC2346111Glq;
import X.InterfaceC2346121Glr;
import X.InterfaceC2347081GnP;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryUniqueIndex;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.base.LivePromotionListBaseSubRepo;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LivePromotionListCategoryRepository extends LivePromotionListBaseSubRepo implements InterfaceC2346121Glr {
    public final InterfaceC2345531Gku LIZJ;
    public final InterfaceC2345491Gkq LIZLLL;
    public final Function0<InterfaceC2345501Gkr> LJ;
    public final Function0<InterfaceC2347081GnP> LJFF;

    @Override // X.InterfaceC2346121Glr
    public final PromotionCategory LIZLLL() {
        return this.LIZLLL.LJII();
    }

    @Override // X.InterfaceC2346121Glr
    public final void LJII() {
        this.LIZLLL.LJFF();
    }

    @Override // X.InterfaceC2346121Glr
    public final void LJI() {
        InterfaceC2346111Glq interfaceC2346111Glq;
        String uniqueIndex;
        PagedList<C2344691GjY> value;
        C0OP6 c0op6;
        MutableLiveData mutableLiveDataLJFF = this.LIZJ.LJFF();
        if (mutableLiveDataLJFF != null && (interfaceC2346111Glq = (InterfaceC2346111Glq) mutableLiveDataLJFF.getValue()) != null) {
            InterfaceC2345491Gkq interfaceC2345491Gkq = this.LIZLLL;
            PromotionCategory promotionCategoryLJII = interfaceC2345491Gkq.LJII();
            ArrayList arrayList = null;
            if (promotionCategoryLJII == null || (uniqueIndex = promotionCategoryLJII.getUniqueIndex()) == null) {
                uniqueIndex = "";
            }
            LiveData<PagedList<C2344691GjY>> liveDataLJI = this.LIZJ.LJI();
            if (liveDataLJI != null && (value = liveDataLJI.getValue()) != null) {
                PagedList pagedListLJIJI = value.LJIJI();
                arrayList = new ArrayList();
                Iterator<T> it = pagedListLJIJI.iterator();
                while (it.hasNext()) {
                    C2344691GjY c2344691GjY = (C2344691GjY) it.next();
                    if (c2344691GjY != null && (c0op6 = c2344691GjY.LIZ) != null) {
                        arrayList.add(c0op6);
                    }
                }
            }
            interfaceC2345491Gkq.LJIIIIZZ(uniqueIndex, arrayList, interfaceC2346111Glq.getStartPosition(), interfaceC2346111Glq.LIZIZ(), interfaceC2346111Glq.LIZJ(), interfaceC2346111Glq.LIZLLL());
        }
    }

    @Override // X.InterfaceC2346121Glr
    public final void LJ(PromotionCategory newSelectedTab) {
        Intrinsics.checkNotNullParameter(newSelectedTab, "newSelectedTab");
        LJI();
        this.LIZLLL.LIZIZ(newSelectedTab);
        C2345431Gkk c2345431GkkLIZLLL = this.LIZJ.LIZLLL();
        if (c2345431GkkLIZLLL != null) {
            c2345431GkkLIZLLL.LJIJI = newSelectedTab.getUniqueIndex();
        }
        LJIIIZ(7, null);
    }

    @Override // X.InterfaceC2346121Glr
    public final void LIZ(CategoryRefreshMessage message) {
        String str;
        long opTimestamp;
        TraceTimeMetricV2 traceTimeMetricV2;
        Intrinsics.checkNotNullParameter(message, "message");
        int i = C2339611GbM.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[repo] recv category refresh message, enableHandle=");
        sb.append(this.LIZJ.LJIIIIZZ());
        ECLogService.INSTANCE.tag("StreamOpt").i(StringBuilderCache.release(sb));
        if (!this.LIZJ.LJIIIIZZ()) {
            return;
        }
        C2335311GMs c2335311GMs = message.a;
        if (c2335311GMs != null) {
            str = c2335311GMs.LIZ;
        } else {
            str = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2335311GMs c2335311GMs2 = message.a;
        if (c2335311GMs2 != null && (traceTimeMetricV2 = c2335311GMs2.LIZLLL) != null) {
            opTimestamp = traceTimeMetricV2.getOpTimestamp();
        } else {
            opTimestamp = 0;
        }
        LJIIJJI(new C2211111BZa("category_msg", str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("server_to_local", String.valueOf(jCurrentTimeMillis - opTimestamp)))));
        ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(message, this, 22);
        ECSPService eCSPService = ECSPService.INSTANCE;
        if (message.c >= eCSPService.getLong("ec_category_refresh_timestamp", 0L)) {
            aLambdaS576S0200000_51.invoke();
            eCSPService.setLong("ec_category_refresh_timestamp", message.c);
        }
    }

    @Override // X.InterfaceC2346121Glr
    public final void LJFF(String str, boolean z) {
        String str2;
        if (z) {
            this.LIZLLL.LIZJ();
            return;
        }
        InterfaceC2345491Gkq interfaceC2345491Gkq = this.LIZLLL;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        interfaceC2345491Gkq.LJIIIZ(str2);
        PromotionCategory.Companion.getClass();
        if (!C2345571Gky.LIZIZ(str)) {
            return;
        }
        this.LIZLLL.LJIIIZ(NativeCategoryUniqueIndex.JUST_SEARCH_TAB_UNIQUE_INDEX.getUniqueIndex());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListCategoryRepository(InterfaceC2345531Gku repoContext, LivePromotionListLocalDataSource localDataSource, Function0 fragmentCallback, Function0 listStateProvider) {
        super(repoContext);
        Intrinsics.checkNotNullParameter(repoContext, "repoContext");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(fragmentCallback, "fragmentCallback");
        Intrinsics.checkNotNullParameter(listStateProvider, "listStateProvider");
        this.LIZJ = repoContext;
        this.LIZLLL = localDataSource;
        this.LJ = fragmentCallback;
        this.LJFF = listStateProvider;
    }
}
