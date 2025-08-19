package kotlin.jvm.internal;

import X.C2342908zw;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.functions.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ALambdaS10S1110000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1110000_4 aLambdaS10S1110000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS10S1110000_4.l1);
        creativeMobEvent.appendParam("scene_type", aLambdaS10S1110000_4.s0);
        creativeMobEvent.appendParam("authority_status", aLambdaS10S1110000_4.z2 ? 1 : 0);
        AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, (AvAlbumModel) aLambdaS10S1110000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1110000_4 aLambdaS10S1110000_4, Object obj) throws JSONException {
        String str;
        int i;
        Integer numValueOf;
        C2342908zw mobAsync = (C2342908zw) obj;
        Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
        mobAsync.LIZIZ("enter_from", aLambdaS10S1110000_4.s0);
        if (aLambdaS10S1110000_4.z2) {
            str = "auto";
        } else {
            str = "scroll";
        }
        mobAsync.LIZIZ("type", str);
        Boolean bool = (Boolean) aLambdaS10S1110000_4.l1;
        if (bool == null) {
            numValueOf = null;
        } else {
            if (bool.booleanValue()) {
                i = 1;
            } else {
                i = 0;
            }
            numValueOf = Integer.valueOf(i);
        }
        mobAsync.LIZ(numValueOf, "is_model_from_local_cache");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S1110000_4 aLambdaS10S1110000_4, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        ((Consumer) aLambdaS10S1110000_4.l1).accept(baseResponse);
        if (baseResponse != null && baseResponse.status_code == 0) {
            EventBusWrapper.post(new SubscribeAndBlockEvent(aLambdaS10S1110000_4.s0, false, aLambdaS10S1110000_4.z2, "teen_other_follow_button"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1110000_4(String str, boolean z, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S1110000_4(Consumer consumer, Consumer<BaseResponse> consumer2, String str, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = consumer;
        this.s0 = consumer2;
        this.z2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1110000_4(AvAlbumModel avAlbumModel, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = avAlbumModel;
        this.s0 = str;
        this.z2 = z;
    }
}
