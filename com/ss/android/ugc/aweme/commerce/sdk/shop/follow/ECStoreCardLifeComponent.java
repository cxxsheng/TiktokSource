package com.ss.android.ugc.aweme.commerce.sdk.shop.follow;

import X.AbstractC1676830td0;
import X.C793302wa;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676670tck;
import X.InterfaceC1676680tcl;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECStoreCardLifeComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public final List<Aweme> c;
    public Aweme d;
    public long e;
    public final int f;

    public final boolean LIZ() {
        if (this.d != null && System.currentTimeMillis() - this.e < 3300000) {
            return true;
        }
        return false;
    }

    public final void insert() {
        if (this.d == null) {
            return;
        }
        AlienCardTemplateManager.LIZ.LJIJI(BusinessIdModel.ECOM_STORE_MOMENT.getBusinessId(), this.d, this.f, this.b, new InterfaceC1676680tcl() { // from class: X.0coe
            @Override // X.InterfaceC1676680tcl
            public final void LIZ(C1030540cob result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("Follow_Insert_Shop_Card");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert_success: ");
                sb.append(result.LIZ);
                eCLoggerTag.d(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1676680tcl
            public final void LJIIIIZZ(C1030540cob result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("Follow_Insert_Shop_Card");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert_failure: ");
                sb.append(result.LIZ);
                eCLoggerTag.d(StringBuilderCache.release(sb));
            }
        }, null);
    }

    public ECStoreCardLifeComponent(InterfaceC1659530tB6 context) {
        int iIntValue;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.c = new ArrayList();
        this.e = Long.MAX_VALUE;
        C793302wa c793302wa = (C793302wa) ECStoreMomentCardShowAB.LIZ.getValue();
        if (c793302wa != null && (numLIZIZ = c793302wa.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        this.f = iIntValue;
    }

    public final void LIZIZ(final Function1<? super Aweme, Unit> function1) {
        if (LIZ()) {
            return;
        }
        this.e = System.currentTimeMillis();
        AlienCardTemplateManager.LIZ.LJIIIIZZ(BusinessIdModel.ECOM_STORE_MOMENT.getBusinessId(), this.b, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("follow_req_index", "shop_moments")), new InterfaceC1676670tck() { // from class: X.0csu
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1676670tck
            public final void LIZ(C1110170et2 result) {
                Object objFirstOrNull;
                List<Aweme> awemeList;
                Intrinsics.checkNotNullParameter(result, "result");
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                if (alienCardFetchResponse != null && (awemeList = alienCardFetchResponse.getAwemeList()) != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) awemeList);
                } else {
                    objFirstOrNull = null;
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("Follow_Insert_Shop_Card");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryFetch_success: ");
                sb.append(result.LIZ);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                function1.invoke(objFirstOrNull);
            }

            @Override // X.InterfaceC1676670tck
            public final void LIZIZ(C1110170et2 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("Follow_Insert_Shop_Card");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryFetch_fialure: ");
                sb.append(result.LIZ);
                eCLoggerTag.d(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.AbstractC1676830td0
    public void handleRefreshResult(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.handleRefreshResult(list, z);
        ((ArrayList) this.c).clear();
    }

    @Override // X.AbstractC1676830td0
    public void onAttach(Activity activity, Fragment fragment) {
        super.onAttach(activity, fragment);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("Follow_Insert_Shop_Card");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onattch: 插入的index");
        sb.append(this.f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LIZIZ(new ALambdaS908S0100000_24(this, 365));
    }

    @Override // X.AbstractC1676830td0
    public void handleLoadMore(List<? extends Aweme> list, boolean z) {
        int size;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) this.c).iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                size = list.size() - 1;
                while (-1 < size) {
                    if (Intrinsics.areEqual(aweme.getAid(), list.get(size).getAid())) {
                        break loop0;
                    } else {
                        size--;
                    }
                }
            } else {
                size = 0;
                break;
            }
        }
        if (size <= this.f) {
            if (!LIZ()) {
                LIZIZ(new ALambdaS908S0100000_24(this, 366));
            } else {
                insert();
            }
        }
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(list);
    }
}
