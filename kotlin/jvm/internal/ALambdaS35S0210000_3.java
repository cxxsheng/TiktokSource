package kotlin.jvm.internal;

import X.C1545505uc;
import X.C1906107Rw;
import X.C289910BHu;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.LongPressPanelFollowWidget;
import com.bytedance.android.livesdk.chatroom.ui.setting.LiveRoomCommentSettingItem;
import com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS35S0210000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0210000_3 aLambdaS35S0210000_3, Object obj) {
        ((LongPressPanelFollowWidget) aLambdaS35S0210000_3.l1).Kg((C1545505uc) aLambdaS35S0210000_3.l0, aLambdaS35S0210000_3.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0210000_3 aLambdaS35S0210000_3, Object obj) {
        C1906107Rw it = (C1906107Rw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_COMMENT_OPEN;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS35S0210000_3.z2);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        LiveRoomCommentSettingItem liveRoomCommentSettingItem = (LiveRoomCommentSettingItem) aLambdaS35S0210000_3.l1;
        Room room = (Room) aLambdaS35S0210000_3.l0;
        boolean z = aLambdaS35S0210000_3.z2;
        liveRoomCommentSettingItem.getClass();
        LiveRoomCommentSettingItem.LJIIIIZZ(room, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S0210000_3 aLambdaS35S0210000_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.setDuration(250L);
        quickAnimate.setOnEnd(new ALambdaS117S0110000_1((Function1) aLambdaS35S0210000_3.l0, (Function1<? super Boolean, Unit>) aLambdaS35S0210000_3.z2, true));
        quickAnimate.play(new ALambdaS74S0110000_3((NormalRoomMicListWidget) aLambdaS35S0210000_3.l1, aLambdaS35S0210000_3.z2, 17));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0210000_3(boolean z, LiveRoomCommentSettingItem liveRoomCommentSettingItem, Room room, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = liveRoomCommentSettingItem;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0210000_3(LongPressPanelFollowWidget longPressPanelFollowWidget, C1545505uc c1545505uc, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = longPressPanelFollowWidget;
        this.l0 = c1545505uc;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0210000_3(Function1 function1, Function1<? super Boolean, Unit> function12, boolean z, NormalRoomMicListWidget normalRoomMicListWidget) {
        super(1);
        this.$t = normalRoomMicListWidget;
        this.l0 = function1;
        this.z2 = function12;
        this.l1 = z;
    }
}
