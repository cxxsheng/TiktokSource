package kotlin.jvm.internal;

import X.C0ITQ;
import X.C967490bAu;
import com.ss.android.ugc.luckybird.pendant.feature.photoflow.PhotoFlowPlayerComponent;
import com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent$onStartPlayInsInner$1$1$1;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ALambdaS41S2100000_23 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S2100000_23 aLambdaS41S2100000_23, Object obj) throws JSONException {
        String strJoinToString$default;
        JSONObject jSONObject = (JSONObject) obj;
        C967490bAu c967490bAu = C967490bAu.LIZ;
        String str = aLambdaS41S2100000_23.s1;
        c967490bAu.getClass();
        jSONObject.put("btm_page", C967490bAu.LIZ(str));
        jSONObject.put("btm", aLambdaS41S2100000_23.s1);
        List list = (List) aLambdaS41S2100000_23.l2;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "|", null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("expect_bst_group_type", strJoinToString$default);
        jSONObject.put("actual_bst_group_type", aLambdaS41S2100000_23.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S2100000_23 aLambdaS41S2100000_23, Object obj) {
        String str = aLambdaS41S2100000_23.s0;
        if (str != null) {
            PhotoFlowPlayerComponent photoFlowPlayerComponent = (PhotoFlowPlayerComponent) aLambdaS41S2100000_23.l2;
            String str2 = aLambdaS41S2100000_23.s1;
            long j = photoFlowPlayerComponent.LJ - 1;
            photoFlowPlayerComponent.LJ = j;
            if (j == 0) {
                C0ITQ.LIZ(new ALambdaS72S2100000_25(photoFlowPlayerComponent, str2, str, 1), false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S2100000_23 aLambdaS41S2100000_23, Object obj) {
        String str = aLambdaS41S2100000_23.s0;
        if (str != null) {
            com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent photoFlowPlayerComponent = (com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent) aLambdaS41S2100000_23.l2;
            String str2 = aLambdaS41S2100000_23.s1;
            long j = photoFlowPlayerComponent.f - 1;
            photoFlowPlayerComponent.f = j;
            if (j == 0) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new PhotoFlowPlayerComponent$onStartPlayInsInner$1$1$1(photoFlowPlayerComponent, str2, str, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S2100000_23(String str, List list, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = list;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S2100000_23(String str, PhotoFlowPlayerComponent photoFlowPlayerComponent, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = photoFlowPlayerComponent;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S2100000_23(String str, com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent photoFlowPlayerComponent, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = photoFlowPlayerComponent;
        this.s1 = str2;
    }
}
