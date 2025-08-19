package kotlin.jvm.internal;

import X.C1432260nGX;
import X.C1487830oiA;
import X.C17IY;
import X.C2359291HGy;
import X.C274780Aj3;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS45S2100000_30 extends Lambda implements Function1 {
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS45S2100000_30 aLambdaS45S2100000_30, Object obj) {
        ((C1487830oiA) aLambdaS45S2100000_30.l2).LIZLLL = false;
        C17IY.LIZIZ(aLambdaS45S2100000_30.s1, aLambdaS45S2100000_30.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S2100000_30 aLambdaS45S2100000_30, Object obj) {
        Sticker sticker = (Sticker) aLambdaS45S2100000_30.l2;
        String keyword = aLambdaS45S2100000_30.s1;
        String eventPage = aLambdaS45S2100000_30.s0;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap map = new HashMap();
        map.put("sticker_id", String.valueOf(sticker.getId()));
        map.put("sticker_type", sticker.getStickerType().getTypeName());
        map.put("connect_type", MultiAnchorEffectHelper.Companion.LIZIZ());
        map.put("key_word", keyword);
        C1432260nGX.LJI("livesdk_live_take_ai_sticker_effective_use", eventPage, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S2100000_30 aLambdaS45S2100000_30, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ExplainCardSettingViewModel explainCardSettingViewModel = (ExplainCardSettingViewModel) aLambdaS45S2100000_30.l2;
        ExplainCardSettingsInfo explainCardSettingsInfo = explainCardSettingViewModel.j;
        ShelfCardInfo shelfCardInfoLJFF = null;
        if (explainCardSettingsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo2 = ((ExplainCardSettingViewModel) aLambdaS45S2100000_30.l2).j;
        if (explainCardSettingsInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo2 = null;
        }
        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo2.b;
        if (shelfCardInfo != null) {
            shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfo, null, null, null, null, false, null, 0L, 0, null, null, null, 0, null, null, it, aLambdaS45S2100000_30.s1, null, 0, 0, 1073741823, 7);
        }
        explainCardSettingViewModel.j = ExplainCardSettingsInfo.LIZ(explainCardSettingsInfo, shelfCardInfoLJFF);
        if (!Intrinsics.areEqual(aLambdaS45S2100000_30.s1, aLambdaS45S2100000_30.s0)) {
            ((ExplainCardSettingViewModel) aLambdaS45S2100000_30.l2).jl1(4, 2, ImageModel.genBy(it));
        } else {
            ((ExplainCardSettingViewModel) aLambdaS45S2100000_30.l2).jl1(2, 0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S2100000_30 aLambdaS45S2100000_30, Object obj) {
        ((C1487830oiA) aLambdaS45S2100000_30.l2).LIZLLL = false;
        C17IY.LIZIZ(aLambdaS45S2100000_30.s1, aLambdaS45S2100000_30.s0, true);
        String userID = aLambdaS45S2100000_30.s1;
        ((C1487830oiA) aLambdaS45S2100000_30.l2).getClass();
        String requestPage = aLambdaS45S2100000_30.s0;
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        userID.toString();
        map.put("follow_anchor_id", userID);
        map.put("follow_identity", "anchor");
        map.put("request_page", requestPage);
        map.put("connection_type", "manual_link");
        C17IY.LIZJ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_counterpart_follow", map, Room.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S2100000_30(C1487830oiA c1487830oiA, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1487830oiA;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S2100000_30(Sticker sticker, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = sticker;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S2100000_30(ExplainCardSettingViewModel explainCardSettingViewModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = explainCardSettingViewModel;
        this.s1 = str;
        this.s0 = str2;
    }
}
