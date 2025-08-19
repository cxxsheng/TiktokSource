package kotlin.jvm.internal;

import X.C0LTH;
import X.C1316590kFy;
import X.C1340590ksg;
import X.C693630R2o;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.event.MusicEditStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS79S1000000_28 extends Lambda implements Function1 {
    public final int $t;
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
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S1000000_28(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        mainShoot.setLastGroupId(aLambdaS79S1000000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        mainShoot.setLastGroupId(aLambdaS79S1000000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        mainShoot.setGroupId(aLambdaS79S1000000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        EventMapBuilder onEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(onEvent, "$this$onEvent");
        onEvent.appendParam("activity_id", aLambdaS79S1000000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS79S1000000_28.s0);
        bizData.setShootWay("direct_shoot_long_press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        MovieDetailState setState = (MovieDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.favoriteStateChangedEvent, setState.favoriteSuccessEvent, new C693630R2o<>(aLambdaS79S1000000_28.s0), setState.shareEnable, setState.shareClickedEvent, setState.currentProfilePortraitData, setState.multiPortraitDataList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((BaseNotice) obj).getNid(), aLambdaS79S1000000_28.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        EventMapBuilder onEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(onEvent, "$this$onEvent");
        onEvent.appendParam("activity_id", aLambdaS79S1000000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        long jLongValue;
        Long l;
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object value = it.getValue();
        if ((value instanceof Long) && (l = (Long) value) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String str = aLambdaS79S1000000_28.s0;
        Object key = it.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
        return new C1316590kFy(str, Long.parseLong((String) key), jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.memoriesService().dataService().preloadRemoteVideo(aLambdaS79S1000000_28.s0);
        execute.memoriesService().dataService().preloadGenericTemplate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZJ((Aweme) obj);
        EventBusWrapper.post(new C0LTH(aLambdaS79S1000000_28.s0, MusicEditStatus.REFRESH.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS79S1000000_28 aLambdaS79S1000000_28, Object obj) {
        ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZJ((Aweme) obj);
        EventBusWrapper.post(new C0LTH(aLambdaS79S1000000_28.s0, MusicEditStatus.REFRESH.getValue()));
        return Unit.INSTANCE;
    }
}
