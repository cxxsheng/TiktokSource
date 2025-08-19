package kotlin.jvm.internal;

import X.C0IID;
import X.C1234800i83;
import X.C1363190lT8;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS22S1201000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1201000_29 aLambdaS22S1201000_29, Object obj) {
        C0IID c0iid = (C0IID) obj;
        C1363190lT8 c1363190lT8 = (C1363190lT8) aLambdaS22S1201000_29.l2;
        Intrinsics.checkNotNull(c0iid);
        c1363190lT8.Zk1(new C1234800i83(aLambdaS22S1201000_29.s0, aLambdaS22S1201000_29.i3, c1363190lT8.Yk1(c0iid)), (MDMusic) aLambdaS22S1201000_29.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1201000_29 aLambdaS22S1201000_29, Object obj) {
        ((C1363190lT8) aLambdaS22S1201000_29.l2).Zk1(new C1234800i83(aLambdaS22S1201000_29.s0, aLambdaS22S1201000_29.i3, null), (MDMusic) aLambdaS22S1201000_29.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S1201000_29 aLambdaS22S1201000_29, Object obj) {
        ComposerBeautyExtraBeautify.ItemsBean itemsBean;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILLIIL = RecordBeautyBuriedManager.LJIILLIIL((ComposerBeauty) aLambdaS22S1201000_29.l1, ((RecordBeautyBuriedManager) aLambdaS22S1201000_29.l2).LIZ);
        String str = aLambdaS22S1201000_29.s0;
        int i = aLambdaS22S1201000_29.i3;
        ComposerBeauty composerBeauty = (ComposerBeauty) aLambdaS22S1201000_29.l1;
        eventMapBuilderLJIILLIIL.appendParam("tab_name", str);
        eventMapBuilderLJIILLIIL.appendParam("value", i);
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && (itemsBean = (ComposerBeautyExtraBeautify.ItemsBean) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            eventMapBuilderLJIILLIIL.appendParam("default_value", itemsBean.getValue());
        }
        creativeMobEvent.appendParam(eventMapBuilderLJIILLIIL.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1201000_29(C1363190lT8 c1363190lT8, String str, int i, MDMusic mDMusic, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1363190lT8;
        this.s0 = str;
        this.i3 = i;
        this.l1 = mDMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1201000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, ComposerBeauty composerBeauty, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = recordBeautyBuriedManager;
        this.l1 = composerBeauty;
        this.s0 = str;
        this.i3 = i;
    }
}
