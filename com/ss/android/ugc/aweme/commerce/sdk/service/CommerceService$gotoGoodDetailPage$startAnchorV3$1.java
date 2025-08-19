package com.ss.android.ugc.aweme.commerce.sdk.service;

import X.C022H;
import X.C1027110cj4;
import X.C1027390cjW;
import X.C1033470ctK;
import android.app.Activity;
import com.bytedance.android.ec.model.plugin.ECEntryType;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommerceService$gotoGoodDetailPage$startAnchorV3$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ boolean $activityWillFinish;
    public final /* synthetic */ Ref.ObjectRef<String> $bcm;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ Ref.ObjectRef<String> $goodsMetaParams;
    public final /* synthetic */ Map<String, Object> $metaParams;
    public final /* synthetic */ List<String> $params;
    public final /* synthetic */ Ref.LongRef $promotionSource;
    public final /* synthetic */ Ref.ObjectRef<String> $requestAdditions;
    public final /* synthetic */ Ref.ObjectRef<String> $secUid;
    public final /* synthetic */ String $url;
    public final /* synthetic */ CommerceService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceService$gotoGoodDetailPage$startAnchorV3$1(String str, Map<String, ? extends Object> map, String str2, Activity activity, CommerceService commerceService, List<String> list, Ref.ObjectRef<String> objectRef, Ref.LongRef longRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<String> objectRef4, boolean z) {
        super(0);
        this.$url = str;
        this.$metaParams = map;
        this.$enterFrom = str2;
        this.$activity = activity;
        this.this$0 = commerceService;
        this.$params = list;
        this.$secUid = objectRef;
        this.$promotionSource = longRef;
        this.$goodsMetaParams = objectRef2;
        this.$requestAdditions = objectRef3;
        this.$bcm = objectRef4;
        this.$activityWillFinish = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Object obj;
        final String str;
        String str2;
        final String strLIZIZ = C022H.LIZIZ(this.$url, "cps_track");
        Map<String, Object> map = this.$metaParams;
        if (map != null) {
            obj = map.get("source_page");
        } else {
            obj = null;
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = this.$enterFrom;
        }
        ECEntryType eCEntryType = ECEntryType.FROM_SCHEMA;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        C1033470ctK c1033470ctK = new C1033470ctK(eCEntryType, str2, null, 28);
        ECSdk eCSdk = ECSdk.INSTANCE;
        final Activity activity = this.$activity;
        final List<String> list = this.$params;
        final Ref.ObjectRef<String> objectRef = this.$secUid;
        final Ref.LongRef longRef = this.$promotionSource;
        final Ref.ObjectRef<String> objectRef2 = this.$goodsMetaParams;
        final Ref.ObjectRef<String> objectRef3 = this.$requestAdditions;
        final Ref.ObjectRef<String> objectRef4 = this.$bcm;
        final boolean z = this.$activityWillFinish;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService$gotoGoodDetailPage$startAnchorV3$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strOptString;
                String str3 = list.get(1);
                String str4 = list.get(2);
                String str5 = list.get(0);
                String str6 = objectRef.element;
                long j = longRef.element;
                String str7 = objectRef2.element;
                JSONObject jSONObjectLJ = C1027390cjW.LJ(str7);
                if (jSONObjectLJ != null) {
                    strOptString = jSONObjectLJ.optString("entrance_info");
                } else {
                    strOptString = null;
                }
                C1027110cj4.LIZLLL(activity, str3, str4, str5, str6, str, "", Long.valueOf(j), str7, null, null, strOptString, null, null, strLIZIZ, z, null, objectRef3.element, false, list.get(3), null, objectRef4.element, 1324544);
                return Unit.INSTANCE;
            }
        };
        eCSdk.getClass();
        ECSdk.LIZ(activity, c1033470ctK, function0);
        this.this$0.getShareService().LJIL(20, this.$url, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_back_page", "product_detail_fullscreen")));
        return Unit.INSTANCE;
    }
}
