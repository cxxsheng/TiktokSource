package kotlin.jvm.internal;

import X.InterfaceC1379550ltW;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S2110000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2110000_9 aLambdaS1S2110000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", DraftMobService.LIZJ((DraftSaveFrom) aLambdaS1S2110000_9.l2));
        creativeMobEvent.appendParam("error_name", aLambdaS1S2110000_9.s1);
        creativeMobEvent.appendParam("error_msg", aLambdaS1S2110000_9.s0);
        creativeMobEvent.appendParam("enter_from", DraftMobService.LIZJ((DraftSaveFrom) aLambdaS1S2110000_9.l2));
        creativeMobEvent.appendParam("is_infini", aLambdaS1S2110000_9.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2110000_9 aLambdaS1S2110000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS1S2110000_9.s0);
        creativeMobEvent.appendParam("sticker_type", aLambdaS1S2110000_9.s1);
        creativeMobEvent.appendParam("creation_id", ((StickerPanelMobComponent) aLambdaS1S2110000_9.l2).getDataProvider().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS1S2110000_9.l2).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((StickerPanelMobComponent) aLambdaS1S2110000_9.l2).getDataProvider().getContentType());
        creativeMobEvent.appendParam("content_source", ((StickerPanelMobComponent) aLambdaS1S2110000_9.l2).getDataProvider().getContentSource());
        creativeMobEvent.appendParam("is_multi_content", ((StickerPanelMobComponent) aLambdaS1S2110000_9.l2).getDataProvider().LIZ());
        creativeMobEvent.appendParam("is_emoji_sticker", aLambdaS1S2110000_9.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S2110000_9 aLambdaS1S2110000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS1S2110000_9.s0);
        creativeMobEvent.appendParam("sticker_type", aLambdaS1S2110000_9.s1);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC1379550ltW) aLambdaS1S2110000_9.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS1S2110000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC1379550ltW) aLambdaS1S2110000_9.l2).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC1379550ltW) aLambdaS1S2110000_9.l2).getContentSource());
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC1379550ltW) aLambdaS1S2110000_9.l2).LIZ());
        creativeMobEvent.appendParam("is_emoji_sticker", aLambdaS1S2110000_9.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2110000_9(String str, String str2, StickerPanelMobComponent stickerPanelMobComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = stickerPanelMobComponent;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2110000_9(DraftSaveFrom draftSaveFrom, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = draftSaveFrom;
        this.s1 = str;
        this.s0 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2110000_9(String str, String str2, InterfaceC1379550ltW interfaceC1379550ltW, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = interfaceC1379550ltW;
        this.z3 = z;
    }
}
