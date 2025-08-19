package com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.subviewmodel;

import X.AbstractC2345681Gl9;
import X.C0OP6;
import X.C0OUH;
import X.C2330211G3c;
import X.C2344511GjG;
import X.C2344561GjL;
import X.C2344571GjM;
import X.C621910OKs;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes48.dex */
public final class LivePromotionListExplainBarViewModel extends AbstractC2345681Gl9 {
    public final LivePromotionListViewModel c;
    public C0OP6 d;
    public boolean e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData g;
    public boolean h;
    public boolean i;

    public final boolean LJIIJ() {
        Integer numValueOf;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("LivePromotionListExplainBarViewModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUserStateCanShowExplainBar isExplainPromotionInTab: ");
        sb.append(this.i);
        sb.append(" isUserInDefaultTab: ");
        sb.append(this.h);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Integer numValueOf2 = null;
        if (!this.i) {
            ECRoomState eCRoomStateLJJJJZ = this.c.o.LJJJJZ();
            if (eCRoomStateLJJJJZ != null) {
                numValueOf2 = Integer.valueOf(eCRoomStateLJJJJZ.getInstantType());
            }
            boolean zLIZ = C0OUH.LIZ(numValueOf2, ECLiveABUtils.INSTANCE.getECOM_LIVE_EXPLAIN_BAR_SHOW_IN_OTHER_TAB());
            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("LivePromotionListExplainBarViewModel");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkUserStateCanShowExplainBar explainPromotion not in tab ab: ");
            sb2.append(zLIZ);
            eCLoggerTag2.d(StringBuilderCache.release(sb2));
            return zLIZ;
        }
        ECRoomState eCRoomStateLJJJJZ2 = this.c.o.LJJJJZ();
        if (eCRoomStateLJJJJZ2 != null) {
            numValueOf = Integer.valueOf(eCRoomStateLJJJJZ2.getInstantType());
        } else {
            numValueOf = null;
        }
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        boolean zLIZ2 = C0OUH.LIZ(numValueOf, eCLiveABUtils.getECOM_LIVE_EXPLAIN_BAR_SHOW_IN_ALL_TAB());
        if (this.h && !zLIZ2) {
            ECLogService.ECLogger eCLoggerTag3 = eCLogService.tag("LivePromotionListExplainBarViewModel");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkUserStateCanShowExplainBar user in default tab && ab: ");
            sb3.append(zLIZ2);
            eCLoggerTag3.d(StringBuilderCache.release(sb3));
            return false;
        }
        ECRoomState eCRoomStateLJJJJZ3 = this.c.o.LJJJJZ();
        if (eCRoomStateLJJJJZ3 != null) {
            numValueOf2 = Integer.valueOf(eCRoomStateLJJJJZ3.getInstantType());
        }
        boolean zLIZ3 = C0OUH.LIZ(numValueOf2, eCLiveABUtils.getECOM_LIVE_EXPLAIN_BAR_SHOW_UNDER_TOP_EXPLAIN());
        ECLogService.ECLogger eCLoggerTag4 = eCLogService.tag("LivePromotionListExplainBarViewModel");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("checkUserStateCanShowExplainBar isExplainPromotionInScreen: ");
        sb4.append(this.e);
        sb4.append(" ab: ");
        sb4.append(zLIZ3);
        eCLoggerTag4.d(StringBuilderCache.release(sb4));
        if (!zLIZ3 || this.e) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListExplainBarViewModel(LivePromotionListViewModel parentVM) {
        super(0);
        Intrinsics.checkNotNullParameter(parentVM, "parentVM");
        this.c = parentVM;
        this.e = true;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        this.g = mutableLiveData;
        this.h = true;
        this.i = true;
        C2330211G3c.LIZ(parentVM, Reflection.getOrCreateKotlinClass(C2344511GjG.class), Dispatchers.getMain(), new ALambdaS935S0100000_51(this, 105));
        C2330211G3c.LIZ(parentVM, Reflection.getOrCreateKotlinClass(C2344561GjL.class), Dispatchers.getMain(), new ALambdaS935S0100000_51(this, 106));
        C2330211G3c.LIZ(parentVM, Reflection.getOrCreateKotlinClass(C2344571GjM.class), Dispatchers.getMain(), new ALambdaS935S0100000_51(this, 107));
    }

    public final void LJIIIIZZ(String str) {
        C0OP6 c0op6 = this.c.p.LJIIJ.LJFF;
        String promotionId = null;
        C0OP6 c0op62 = null;
        if (str != null && c0op6 != null && Intrinsics.areEqual(c0op6.getPromotionId(), str)) {
            if (this.d == null) {
                this.e = true;
            }
            C0OP6 c0op6LIZ = C621910OKs.LIZ(c0op6);
            if (c0op6LIZ != null) {
                c0op6LIZ.getClientData().LIZ = true;
                c0op62 = c0op6LIZ;
            }
            this.d = c0op62;
            LJIIIZ(true);
            return;
        }
        C0OP6 c0op6LIZ2 = C621910OKs.LIZ(null);
        if (c0op6LIZ2 != null) {
            c0op6LIZ2.getClientData().LIZ = true;
        } else {
            c0op6LIZ2 = null;
        }
        this.d = c0op6LIZ2;
        LJIIIZ(true);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LivePromotionListExplainBarViewModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeExplainingPromotion check null explainPromotionId: ");
        sb.append(str);
        sb.append(" topPromotion: ");
        sb.append(c0op6);
        sb.append(" topPromotion?.promotionId: ");
        if (c0op6 != null) {
            promotionId = c0op6.getPromotionId();
        }
        sb.append(promotionId);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public final void LJIIIZ(boolean z) {
        boolean z2;
        Object value = this.f.getValue();
        boolean z3 = false;
        if (value == null) {
            value = 0;
        }
        if (this.d != null && LJIIJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!Intrinsics.areEqual(Boolean.valueOf(z2), value) || z) {
            MutableLiveData<Boolean> mutableLiveData = this.f;
            if (this.d != null && LJIIJ()) {
                z3 = true;
            }
            mutableLiveData.setValue(Boolean.valueOf(z3));
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LivePromotionListExplainBarViewModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanShowExplainBar updatePromotion: ");
        sb.append(z);
        sb.append(" topPromotion: ");
        sb.append(this.d);
        sb.append(" value: ");
        sb.append(value);
        sb.append(" newValue: ");
        sb.append(z2);
        sb.append(" result: ");
        sb.append(this.g.getValue());
        eCLoggerTag.d(StringBuilderCache.release(sb));
    }
}
