package kotlin.jvm.internal;

import X.C0U81;
import X.C2268221DjV;
import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.ugc.aweme.poi.POIModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS1S4300000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S4300000_18 aLambdaS1S4300000_18, Object obj) {
        int i;
        int i2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS1S4300000_18.l6, creativeMobEvent);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS1S4300000_18.s0);
        int i3 = 1;
        creativeMobEvent.appendParam("is_note", 1);
        String str = aLambdaS1S4300000_18.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        String str3 = aLambdaS1S4300000_18.s2;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("template_name", str3);
        String str4 = aLambdaS1S4300000_18.s3;
        if (str4 != null) {
            str2 = str4;
        }
        creativeMobEvent.appendParam("template_type", str2);
        creativeMobEvent.appendParam("recommend_type", Intrinsics.areEqual((Boolean) aLambdaS1S4300000_18.l5, Boolean.TRUE) ? 1 : 0);
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS1S4300000_18.l4;
        if (genericTemplate != null && C0U81.LIZIZ(genericTemplate)) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_cutout_template", i);
        GenericTemplate genericTemplate2 = (GenericTemplate) aLambdaS1S4300000_18.l4;
        if (genericTemplate2 != null && C0U81.LIZLLL(genericTemplate2)) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        creativeMobEvent.appendParam("has_multi_photo_template", i2);
        GenericTemplate genericTemplate3 = (GenericTemplate) aLambdaS1S4300000_18.l4;
        if (genericTemplate3 == null || !C0U81.LIZ(genericTemplate3)) {
            i3 = 0;
        }
        creativeMobEvent.appendParam("is_aigc_photo_template", i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S4300000_18 aLambdaS1S4300000_18, Object obj) {
        String poiId;
        String sourcePoiId;
        String sourcePoiName;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS1S4300000_18.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS1S4300000_18.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S4300000_18.s2);
        POIModel pOIModel = (POIModel) aLambdaS1S4300000_18.l5;
        if (pOIModel != null) {
            poiId = pOIModel.getPoiId();
        } else {
            poiId = null;
        }
        creativeMobEvent.appendParam("commerce_data", poiId);
        creativeMobEvent.appendParam("step_type", aLambdaS1S4300000_18.s3);
        creativeMobEvent.appendParam("fans_count", C2268221DjV.LIZ().getAccountService().getCurUser().getFansCount());
        creativeMobEvent.appendParam("anchor_error", (Integer) aLambdaS1S4300000_18.l4);
        POIModel pOIModel2 = (POIModel) aLambdaS1S4300000_18.l6;
        if (pOIModel2 != null) {
            if (!TextUtils.isEmpty(pOIModel2.getSelectPoiId())) {
                sourcePoiId = pOIModel2.getSelectPoiId();
            } else {
                sourcePoiId = pOIModel2.getSourcePoiId();
            }
            creativeMobEvent.appendParam("poi_id", sourcePoiId);
            if (!TextUtils.isEmpty(pOIModel2.getSelectPoiName())) {
                sourcePoiName = pOIModel2.getSelectPoiName();
            } else {
                sourcePoiName = pOIModel2.getSourcePoiName();
            }
            creativeMobEvent.appendParam("poi_name", sourcePoiName);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S4300000_18(String str, String str2, String str3, POIModel pOIModel, String str4, Integer num, POIModel pOIModel2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.l5 = pOIModel;
        this.s3 = str4;
        this.l4 = num;
        this.l6 = pOIModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S4300000_18(CreationData creationData, String str, String str2, String str3, String str4, Boolean bool, GenericTemplate genericTemplate, int i) {
        super(1);
        this.$t = i;
        this.l6 = creationData;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
        this.l5 = bool;
        this.l4 = genericTemplate;
    }
}
