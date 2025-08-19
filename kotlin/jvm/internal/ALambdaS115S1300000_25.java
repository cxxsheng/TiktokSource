package kotlin.jvm.internal;

import android.content.Context;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility;
import com.ss.android.ugc.aweme.deeplink.route.SearchWidgetDeeplinkRoute;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS115S1300000_25 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS115S1300000_25 aLambdaS115S1300000_25, Object obj, Object obj2) throws JSONException {
        DesktopRequestData desktopRequestData = (DesktopRequestData) obj2;
        if (((Boolean) obj).booleanValue()) {
            if (desktopRequestData == null) {
                desktopRequestData = (DesktopRequestData) aLambdaS115S1300000_25.l2;
            }
            LoadResourceAbility.LJ(desktopRequestData, (Long) aLambdaS115S1300000_25.l3, aLambdaS115S1300000_25.s0, (Function2) aLambdaS115S1300000_25.l1);
        } else {
            DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
            DesktopGuideMonitorModel.LIZJ((DesktopRequestData) aLambdaS115S1300000_25.l2, null, null, "pitaya_refuse_preload");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS115S1300000_25 aLambdaS115S1300000_25, Object obj, Object obj2) {
        ISearchService loadServiceByUser = (ISearchService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtilsKt.runOnMainThread(new ALambdaS93S1300000_25((SearchWidgetDeeplinkRoute) aLambdaS115S1300000_25.l3, (Ref.BooleanRef) aLambdaS115S1300000_25.l2, (Context) aLambdaS115S1300000_25.l1, aLambdaS115S1300000_25.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS115S1300000_25 aLambdaS115S1300000_25, Object obj, Object obj2) {
        ISearchService loadServiceByUser = (ISearchService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtilsKt.runOnMainThread(new ALambdaS93S1300000_25((SearchWidgetDeeplinkRoute) aLambdaS115S1300000_25.l3, (Ref.BooleanRef) aLambdaS115S1300000_25.l2, (Context) aLambdaS115S1300000_25.l1, aLambdaS115S1300000_25.s0, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1300000_25(SearchWidgetDeeplinkRoute searchWidgetDeeplinkRoute, Ref.BooleanRef booleanRef, Context context, String str, int i) {
        super(2);
        this.$t = i;
        this.l3 = searchWidgetDeeplinkRoute;
        this.l2 = booleanRef;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S1300000_25(DesktopRequestData desktopRequestData, DesktopRequestData desktopRequestData2, Long l, String str, Function2<? super Boolean, ? super SceneStrategyData, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l2 = desktopRequestData;
        this.l3 = desktopRequestData2;
        this.s0 = l;
        this.l1 = str;
    }
}
