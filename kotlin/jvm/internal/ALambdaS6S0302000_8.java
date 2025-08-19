package kotlin.jvm.internal;

import X.C0F2J;
import X.C0F43;
import X.C0F5S;
import X.C0FAS;
import X.C385010EwS;
import X.C385680ExX;
import X.InterfaceC385710Exa;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC388100F3l;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterLayoutKt;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.commonui.feed.DuxStatusEnum;
import com.bytedance.kmp.live.commonui.feed.FlexDuxStatusInfo;
import com.bytedance.kmp.live.commonui.feed.FlexListFeedTypeConfigKt;
import com.bytedance.kmp.live.commonui.feed.FlexListFooterStatusInfo;
import com.bytedance.kmp.live.commonui.feed.FlexStatusViewKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationFlexBannerTypeConfig;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationFlexFeedTypeConfig;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.ui.SkyLightPasterComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS6S0302000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0302000_8(int i, LiveTabPasterData liveTabPasterData, InterfaceC387190Ezy interfaceC387190Ezy, SkyLightPasterViewModel skyLightPasterViewModel, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.i4 = i;
        this.l0 = liveTabPasterData;
        this.l1 = interfaceC387190Ezy;
        this.l2 = skyLightPasterViewModel;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0302000_8(OperationFlexBannerTypeConfig operationFlexBannerTypeConfig, FeedItem feedItem, int i, C385680ExX c385680ExX, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l2 = operationFlexBannerTypeConfig;
        this.l0 = feedItem;
        this.i4 = i;
        this.l1 = c385680ExX;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0302000_8(Object obj, Object obj2, int i, C0FAS c0fas, Function2<? super C0F5S, ? super Integer, Unit> function2, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = obj;
        this.i4 = obj2;
        this.l2 = i;
        this.l0 = c0fas;
        this.i3 = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LazyLayoutItemContentFactoryKt.LIZ((C0F2J) aLambdaS6S0302000_8.l0, aLambdaS6S0302000_8.l2, aLambdaS6S0302000_8.i4, aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LazyLayoutPinnableItemKt.LIZ(aLambdaS6S0302000_8.l1, aLambdaS6S0302000_8.i4, (C0FAS) aLambdaS6S0302000_8.l2, (Function2) aLambdaS6S0302000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((OperationFlexBannerTypeConfig) aLambdaS6S0302000_8.l2).LIZJ((FeedItem) aLambdaS6S0302000_8.l0, aLambdaS6S0302000_8.i4, (C385680ExX) aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((OperationFlexFeedTypeConfig) aLambdaS6S0302000_8.l2).LIZJ((FeedItem) aLambdaS6S0302000_8.l0, aLambdaS6S0302000_8.i4, (C385680ExX) aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((OperationFlexFeedTypeConfig) aLambdaS6S0302000_8.l2).LIZJ((FeedItem) aLambdaS6S0302000_8.l0, aLambdaS6S0302000_8.i4, (C385680ExX) aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkyLightPasterComponentKt.LIZ(aLambdaS6S0302000_8.i4, (LiveTabPasterData) aLambdaS6S0302000_8.l0, (InterfaceC387190Ezy) aLambdaS6S0302000_8.l1, (SkyLightPasterViewModel) aLambdaS6S0302000_8.l2, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SubcomposeLayoutKt.LIZ((SubcomposeLayoutState) aLambdaS6S0302000_8.l2, (InterfaceC387190Ezy) aLambdaS6S0302000_8.l1, (Function2) aLambdaS6S0302000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1), aLambdaS6S0302000_8.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        DuxListFooterLayoutKt.LIZLLL((DuxListFooterStatusEnum) aLambdaS6S0302000_8.l2, (FlexListFooterStatusInfo) aLambdaS6S0302000_8.l0, (InterfaceC387190Ezy) aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1), aLambdaS6S0302000_8.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        DuxListFooterLayoutKt.LIZLLL((DuxListFooterStatusEnum) aLambdaS6S0302000_8.l2, (FlexListFooterStatusInfo) aLambdaS6S0302000_8.l0, (InterfaceC387190Ezy) aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1), aLambdaS6S0302000_8.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        FlexListFeedTypeConfigKt.LIZ((List) aLambdaS6S0302000_8.l2, aLambdaS6S0302000_8.l0, aLambdaS6S0302000_8.i4, (C385680ExX) aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        FlexStatusViewKt.LIZ((DuxStatusEnum) aLambdaS6S0302000_8.l1, (FlexDuxStatusInfo) aLambdaS6S0302000_8.l2, (InterfaceC387190Ezy) aLambdaS6S0302000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1), aLambdaS6S0302000_8.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        FlexStatusViewKt.LIZ((DuxStatusEnum) aLambdaS6S0302000_8.l1, (FlexDuxStatusInfo) aLambdaS6S0302000_8.l2, (InterfaceC387190Ezy) aLambdaS6S0302000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1), aLambdaS6S0302000_8.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        FlexStatusViewKt.LIZ((DuxStatusEnum) aLambdaS6S0302000_8.l1, (FlexDuxStatusInfo) aLambdaS6S0302000_8.l2, (InterfaceC387190Ezy) aLambdaS6S0302000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1), aLambdaS6S0302000_8.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS6S0302000_8 aLambdaS6S0302000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveRoomAvatarItemComponentKt.LJII((FeedItem) aLambdaS6S0302000_8.l0, aLambdaS6S0302000_8.i4, (SkyLightOftenWatchViewModel) aLambdaS6S0302000_8.l2, (Animatable) aLambdaS6S0302000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS6S0302000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0302000_8(DuxListFooterStatusEnum duxListFooterStatusEnum, FlexListFooterStatusInfo flexListFooterStatusInfo, InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l2 = duxListFooterStatusEnum;
        this.l0 = flexListFooterStatusInfo;
        this.l1 = interfaceC387190Ezy;
        this.i3 = i;
        this.i4 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0302000_8(DuxStatusEnum duxStatusEnum, FlexDuxStatusInfo flexDuxStatusInfo, InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = duxStatusEnum;
        this.l2 = flexDuxStatusInfo;
        this.l0 = interfaceC387190Ezy;
        this.i3 = i;
        this.i4 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0302000_8(SubcomposeLayoutState subcomposeLayoutState, SubcomposeLayoutState subcomposeLayoutState2, InterfaceC387190Ezy interfaceC387190Ezy, Function2<? super InterfaceC388100F3l, ? super C0F43, ? extends InterfaceC387300F0j> function2, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = subcomposeLayoutState;
        this.l1 = subcomposeLayoutState2;
        this.l0 = interfaceC387190Ezy;
        this.i3 = function2;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0302000_8(C0F2J c0f2j, Object obj, int i, Object obj2, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l0 = c0f2j;
        this.l2 = obj;
        this.i4 = i;
        this.l1 = obj2;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0302000_8(FeedItem feedItem, FeedItem feedItem2, int i, SkyLightOftenWatchViewModel skyLightOftenWatchViewModel, Animatable<Float, ?> animatable, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = feedItem;
        this.i4 = feedItem2;
        this.l2 = i;
        this.l1 = skyLightOftenWatchViewModel;
        this.i3 = animatable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0302000_8(OperationFlexFeedTypeConfig operationFlexFeedTypeConfig, FeedItem feedItem, int i, C385680ExX c385680ExX, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l2 = operationFlexFeedTypeConfig;
        this.l0 = feedItem;
        this.i4 = i;
        this.l1 = c385680ExX;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0302000_8(List list, List<? extends InterfaceC385710Exa<T>> list2, T t2, int i, C385680ExX c385680ExX, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = list;
        this.l0 = list2;
        this.i4 = t2;
        this.l1 = i;
        this.i3 = c385680ExX;
    }
}
