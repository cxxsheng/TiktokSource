package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.C1579790r6U;
import X.C784920Ujv;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS47S2100000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S2100000_32 aLambdaS47S2100000_32, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZ = aLambdaS47S2100000_32.s1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(aLambdaS47S2100000_32.s0);
        sb.append(" success, gecko load from = ");
        sb.append(((ResourceInfo) aLambdaS47S2100000_32.l2).getStatisticFrom());
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0sxX, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S2100000_32 aLambdaS47S2100000_32, Object obj) {
        byte[] rawPB;
        AbstractC1443570nYm abstractC1443570nYm;
        IGiftExtraWrapper iGiftExtraWrapper;
        AbstractC1443570nYm abstractC1443570nYm2;
        IGiftExtraWrapper iGiftExtraWrapper2;
        IGift it = (IGift) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ?? r2 = new Object() { // from class: X.0sxX

            @SerializedName("gift")
            public IGift LIZ;

            @SerializedName("extra_object")
            public Object LIZIZ;

            public final void LIZ(JsonObject jsonObject) {
                this.LIZIZ = jsonObject;
            }

            public final void LIZIZ(IGift iGift) {
                this.LIZ = iGift;
            }
        };
        GiftDialogStateDataStore giftDialogStateDataStore = (GiftDialogStateDataStore) aLambdaS47S2100000_32.l2;
        String str = aLambdaS47S2100000_32.s0;
        String str2 = aLambdaS47S2100000_32.s1;
        r2.LIZIZ(it);
        GiftExtraRepo giftExtraRepo = giftDialogStateDataStore.g;
        long id = it.getId();
        BehaviorSubject behaviorSubject = (BehaviorSubject) ((LinkedHashMap) giftExtraRepo.h).get(Long.valueOf(id));
        JsonObject rawJson = null;
        if (behaviorSubject != null && (abstractC1443570nYm2 = (AbstractC1443570nYm) behaviorSubject.getValue()) != null && (iGiftExtraWrapper2 = (IGiftExtraWrapper) C1579790r6U.LIZIZ(abstractC1443570nYm2)) != null) {
            rawPB = iGiftExtraWrapper2.getRawPB();
        } else {
            rawPB = null;
        }
        BehaviorSubject behaviorSubject2 = (BehaviorSubject) ((LinkedHashMap) giftExtraRepo.h).get(Long.valueOf(id));
        if (behaviorSubject2 != null && (abstractC1443570nYm = (AbstractC1443570nYm) behaviorSubject2.getValue()) != null && (iGiftExtraWrapper = (IGiftExtraWrapper) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
            rawJson = iGiftExtraWrapper.getRawJson();
        }
        r2.LIZ(giftExtraRepo.LJIIIZ(id, rawPB, rawJson, str, str2));
        return r2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S2100000_32(String str, String str2, ResourceInfo resourceInfo, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = resourceInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S2100000_32(GiftDialogStateDataStore giftDialogStateDataStore, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = giftDialogStateDataStore;
        this.s0 = str;
        this.s1 = str2;
    }
}
