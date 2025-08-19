package kotlin.jvm.internal;

import X.C0TXG;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.JYToolAnchorLocalUploadEnabled;
import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ALambdaS0S2310000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2310000_18 aLambdaS0S2310000_18) {
        final CreationData creationData = (CreationData) aLambdaS0S2310000_18.l2;
        final String str = aLambdaS0S2310000_18.s1;
        final Boolean bool = (Boolean) aLambdaS0S2310000_18.l3;
        final String str2 = aLambdaS0S2310000_18.s0;
        final IVegaCacheManager.VegaAnchorInfo vegaAnchorInfo = (IVegaCacheManager.VegaAnchorInfo) aLambdaS0S2310000_18.l4;
        final boolean z = aLambdaS0S2310000_18.z5;
        new C0TXG(creationData, str, bool, str2, vegaAnchorInfo, z) { // from class: X.0TXH
            @Override // X.C0TXG
            public final String LIZIZ() {
                return "aw7c4z4ej0o3efzd";
            }

            @Override // X.C0TXG
            public final String LIZJ() {
                return "lv";
            }

            @Override // X.C0TXG
            public final int LIZLLL() {
                return R.drawable.__res_0x7f082784;
            }

            @Override // X.C0TXG
            public final String LJ(JSONObject jSONObject) {
                String strOptString;
                if ((!JYToolAnchorLocalUploadEnabled.LIZ() || !C0TQV.LIZIZ(jSONObject)) && C0TQV.LIZ(jSONObject) == null) {
                    if (jSONObject != null && (strOptString = jSONObject.optString("effect_type")) != null && !StringsKt__StringsKt.isBlank(strOptString) && !Intrinsics.areEqual("template", strOptString)) {
                        return "剪映 | 你的创意剪辑助手";
                    }
                    return "剪映 | 一键剪同款";
                }
                return "剪映 | 你的创意剪辑助手";
            }

            @Override // X.C0TXG
            public final Pair LJI(String str3, JSONObject jSONObject, boolean z2) {
                VegaAnchorDeleteReason vegaAnchorDeleteReason;
                boolean zLLIIII = CreationReviewerExtKt.LLIIII(this.LIZ, VegaAnchorConfig.LIZ().LIZ());
                if (zLLIIII) {
                    vegaAnchorDeleteReason = VegaAnchorDeleteReason.USE_EFFECT;
                } else {
                    if (!z2 && !CreationReviewerExtKt.m0(this.LIZ, str3)) {
                        zLLIIII = true;
                    } else {
                        zLLIIII = false;
                    }
                    if (zLLIIII) {
                        vegaAnchorDeleteReason = VegaAnchorDeleteReason.METADATA;
                    } else {
                        vegaAnchorDeleteReason = null;
                    }
                }
                return new Pair(Boolean.valueOf(zLLIIII), vegaAnchorDeleteReason);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(creationData, str, bool, str2, vegaAnchorInfo, z);
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(str2, "metadataProductName");
            }
        }.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2310000_18 aLambdaS0S2310000_18) {
        final CreationData creationData = (CreationData) aLambdaS0S2310000_18.l2;
        final String str = aLambdaS0S2310000_18.s1;
        final Boolean bool = (Boolean) aLambdaS0S2310000_18.l3;
        final String str2 = aLambdaS0S2310000_18.s0;
        final IVegaCacheManager.VegaAnchorInfo vegaAnchorInfo = (IVegaCacheManager.VegaAnchorInfo) aLambdaS0S2310000_18.l4;
        final boolean z = aLambdaS0S2310000_18.z5;
        new C0TXG(creationData, str, bool, str2, vegaAnchorInfo, z) { // from class: X.0TXJ
            @Override // X.C0TXG
            public final String LIZIZ() {
                return "awbojmysanphc8b0";
            }

            @Override // X.C0TXG
            public final String LIZJ() {
                return "retouch";
            }

            @Override // X.C0TXG
            public final int LIZLLL() {
                return R.drawable.__res_0x7f082793;
            }

            @Override // X.C0TXG
            public final String LJ(JSONObject jSONObject) {
                if (CreationReviewerExtKt.LLIIZ(this.LIZ)) {
                    return "醒图 | 同款模板";
                }
                return "醒图 | 全能修图";
            }

            @Override // X.C0TXG
            public final Pair LJI(String str3, JSONObject jSONObject, boolean z2) {
                VegaAnchorDeleteReason vegaAnchorDeleteReason;
                boolean zLLIIII = CreationReviewerExtKt.LLIIII(this.LIZ, VegaAnchorConfig.LIZ().LIZ());
                if (zLLIIII) {
                    vegaAnchorDeleteReason = VegaAnchorDeleteReason.USE_EFFECT;
                } else {
                    if (!z2 && !CreationReviewerExtKt.m0(this.LIZ, str3)) {
                        zLLIIII = true;
                    } else {
                        zLLIIII = false;
                    }
                    if (zLLIIII) {
                        vegaAnchorDeleteReason = VegaAnchorDeleteReason.METADATA;
                    } else {
                        vegaAnchorDeleteReason = null;
                    }
                }
                return new Pair(Boolean.valueOf(zLLIIII), vegaAnchorDeleteReason);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(creationData, str, bool, str2, vegaAnchorInfo, z);
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(str2, "metadataProductName");
            }
        }.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S2310000_18 aLambdaS0S2310000_18) {
        final CreationData creationData = (CreationData) aLambdaS0S2310000_18.l2;
        final String str = aLambdaS0S2310000_18.s1;
        final Boolean bool = (Boolean) aLambdaS0S2310000_18.l3;
        final String str2 = aLambdaS0S2310000_18.s0;
        final IVegaCacheManager.VegaAnchorInfo vegaAnchorInfo = (IVegaCacheManager.VegaAnchorInfo) aLambdaS0S2310000_18.l4;
        final boolean z = aLambdaS0S2310000_18.z5;
        new C0TXG(creationData, str, bool, str2, vegaAnchorInfo, z) { // from class: X.0TXI
            @Override // X.C0TXG
            public final String LIZIZ() {
                return "awtevpmmurz2w6kh";
            }

            @Override // X.C0TXG
            public final String LIZJ() {
                return "dreamina";
            }

            @Override // X.C0TXG
            public final int LIZLLL() {
                return R.drawable.__res_0x7f082780;
            }

            @Override // X.C0TXG
            public final String LJ(JSONObject jSONObject) {
                String strOptString;
                Boolean bool2 = this.LIZJ;
                if (bool2 != null) {
                    if (bool2.booleanValue()) {
                        return "即梦AI | 一键生图";
                    }
                    return "即梦AI | 一键生视频";
                }
                if (jSONObject != null && (strOptString = jSONObject.optString("pictureId")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    return "即梦AI | 一键生图";
                }
                return "即梦AI | 一键生视频";
            }

            @Override // X.C0TXG
            public final Pair LJI(String str3, JSONObject jSONObject, boolean z2) {
                VegaAnchorDeleteReason vegaAnchorDeleteReason;
                boolean z3 = false;
                if (jSONObject != null && jSONObject.optInt("disableAwemeAnchor", 0) == 1) {
                    z3 = true;
                } else {
                    if (!z2 && !CreationReviewerExtKt.l0(this.LIZ, jSONObject)) {
                        z3 = true;
                    }
                    if (!z3) {
                        vegaAnchorDeleteReason = null;
                    }
                    return new Pair(Boolean.valueOf(z3), vegaAnchorDeleteReason);
                }
                vegaAnchorDeleteReason = VegaAnchorDeleteReason.METADATA;
                return new Pair(Boolean.valueOf(z3), vegaAnchorDeleteReason);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(creationData, str, bool, str2, vegaAnchorInfo, z);
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(str2, "metadataProductName");
            }
        }.LJFF();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2310000_18(CreationData creationData, String str, Boolean bool, String str2, IVegaCacheManager.VegaAnchorInfo vegaAnchorInfo, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = creationData;
        this.s1 = str;
        this.l3 = bool;
        this.s0 = str2;
        this.l4 = vegaAnchorInfo;
        this.z5 = z;
    }
}
