package kotlin.jvm.internal;

import X.C1396120mKF;
import X.C1396220mKP;
import X.C1396230mKQ;
import X.C430810Go8;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS19S1110000_29 extends Lambda implements Function1 {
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
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1110000_29 aLambdaS19S1110000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, (Map) aLambdaS19S1110000_29.l1, new UIEvent(Boolean.TRUE), null, null, (C1396120mKF) ((Map) aLambdaS19S1110000_29.l1).get(aLambdaS19S1110000_29.s0), 0, 0, aLambdaS19S1110000_29.z2, 0, 0.0f, null, null, null, null, 16236);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S1110000_29 aLambdaS19S1110000_29, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(((RecordBeautyBuriedManager) aLambdaS19S1110000_29.l1).LIZ);
        if (aLambdaS19S1110000_29.z2) {
            str = "enable";
        } else {
            str = "disable";
        }
        eventMapBuilderLIZ.appendParam("status", str);
        if (aLambdaS19S1110000_29.z2) {
            eventMapBuilderLIZ.appendParam("enable_by", aLambdaS19S1110000_29.s0);
        }
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS19S1110000_29 aLambdaS19S1110000_29, Object obj) {
        C1396220mKP setState = (C1396220mKP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(Boolean.TRUE);
        Object obj2 = ((Map) aLambdaS19S1110000_29.l1).get(aLambdaS19S1110000_29.s0);
        Intrinsics.checkNotNull(obj2);
        return C1396220mKP.LIZ(setState, null, null, null, null, new UIEvent(obj2), 0, 0, uIEvent, (Map) aLambdaS19S1110000_29.l1, aLambdaS19S1110000_29.z2, false, null, 31855);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS19S1110000_29 aLambdaS19S1110000_29, Object obj) {
        EditStickerPanelState setState = (EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.stickerViewVisibleEvent, setState.selectEffectEvent, setState.locationErrorEvent, setState.temperatureErrorEvent, new JediTripeEvent<>(new Triple((Effect) aLambdaS19S1110000_29.l1, aLambdaS19S1110000_29.s0, Boolean.valueOf(aLambdaS19S1110000_29.z2))), setState.launchSearchPanel, setState.hidePanelEvent, setState.refreshCustomStickerEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S1110000_29 aLambdaS19S1110000_29, Object obj) {
        String str;
        String enterMethod;
        Mob mob;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (Intrinsics.areEqual(aLambdaS19S1110000_29.s0, "click_share_button")) {
            str = "click";
        } else {
            str = aLambdaS19S1110000_29.s0;
        }
        creativeMobEvent.appendParam("click_method", str);
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS19S1110000_29.l1;
        String strLJJIIZI = null;
        if (launchConfig != null && (mob = launchConfig.getMob()) != null) {
            enterMethod = mob.getEnterMethod();
        } else {
            enterMethod = null;
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS19S1110000_29.l1;
        if (launchConfig2 != null) {
            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig2);
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
        creativeMobEvent.appendParam("story_category", "memories");
        creativeMobEvent.appendParam("flashback_status", aLambdaS19S1110000_29.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S1110000_29 aLambdaS19S1110000_29, Object obj) {
        String enterMethod;
        int i;
        List<MemoriesThemeVideoServerInfo> themeVideoInfo;
        Mob mob;
        String activityTitle;
        Mob mob2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS19S1110000_29.s0);
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS19S1110000_29.l1;
        String strLJJIIZI = null;
        if (launchConfig != null && (mob2 = launchConfig.getMob()) != null) {
            enterMethod = mob2.getEnterMethod();
        } else {
            enterMethod = null;
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS19S1110000_29.l1;
        if (launchConfig2 != null) {
            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig2);
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
        creativeMobEvent.appendParam("agreement_status", aLambdaS19S1110000_29.z2 ? 1 : 0);
        int i2 = 0;
        if (!Intrinsics.areEqual(aLambdaS19S1110000_29.s0, "message") && !Intrinsics.areEqual(aLambdaS19S1110000_29.s0, "private_tab")) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_own_photo", i);
        LaunchConfig launchConfig3 = (LaunchConfig) aLambdaS19S1110000_29.l1;
        if (launchConfig3 != null && (mob = launchConfig3.getMob()) != null && (activityTitle = mob.getActivityTitle()) != null) {
            creativeMobEvent.appendParam("activity_title", activityTitle);
        }
        creativeMobEvent.appendParam("is_new_agreement", 1);
        LaunchConfig launchConfig4 = (LaunchConfig) aLambdaS19S1110000_29.l1;
        if (launchConfig4 == null || (themeVideoInfo = launchConfig4.getThemeVideoInfo()) == null || themeVideoInfo.isEmpty()) {
            i2 = 1;
        }
        creativeMobEvent.appendParam("has_memories_recall", i2 ^ 1);
        creativeMobEvent.appendParam("story_category", "memories");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1110000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordBeautyBuriedManager;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1110000_29(String str, LaunchConfig launchConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = launchConfig;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1110000_29(Effect effect, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = effect;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S1110000_29(Map map, Map<String, C1396120mKF> map2, String str, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = map;
        this.s0 = map2;
        this.z2 = str;
    }
}
