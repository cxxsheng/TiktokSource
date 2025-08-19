package kotlin.jvm.internal;

import X.C0TEZ;
import X.C0TFA;
import X.C746760TAx;
import X.C747580TEb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DanmukuSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public class ALambdaS245S1100000_18 extends Lambda implements Function3 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S1100000_18(DanmukuSettingItem danmukuSettingItem, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = danmukuSettingItem;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS245S1100000_18(PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = publishAdvancedSettingsPanelManager;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS245S1100000_18 aLambdaS245S1100000_18, Object obj, Object obj2, Object obj3) {
        C0TFA data = (C0TFA) obj;
        String fromStatus = (String) obj2;
        String toStatus = (String) obj3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        ((PublishAdvancedSettingsPanelManager) aLambdaS245S1100000_18.l1).LIZIZ.getEditPermissionModel().setDanType(data.LIZ);
        C746760TAx c746760TAx = ((PublishAdvancedSettingsPanelManager) aLambdaS245S1100000_18.l1).LIZLLL;
        if (c746760TAx != null) {
            c746760TAx.LJ();
        }
        CreativeMonitorExperiment.LJII("set_danmaku_privacy", new ALambdaS12S3100000_18((PublishAdvancedSettingsPanelManager) aLambdaS245S1100000_18.l1, fromStatus, toStatus, aLambdaS245S1100000_18.s0, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS245S1100000_18 aLambdaS245S1100000_18, Object obj, Object obj2, Object obj3) {
        C0TFA data = (C0TFA) obj;
        String fromStatus = (String) obj2;
        String toStatus = (String) obj3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        ((DanmukuSettingItem) aLambdaS245S1100000_18.l1).LIZ.getEditPermissionModel().setDanType(data.LIZ);
        CreativeMonitorExperiment.LJII("set_danmaku_privacy", new ALambdaS12S3100000_18((DanmukuSettingItem) aLambdaS245S1100000_18.l1, fromStatus, toStatus, aLambdaS245S1100000_18.s0, 4));
        DanmukuSettingItem danmukuSettingItem = (DanmukuSettingItem) aLambdaS245S1100000_18.l1;
        C0TEZ c0tezLJJIJIIJI = danmukuSettingItem.LJJIJIIJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("谁可以发弹幕");
        sb.append(((DanmukuSettingItem) aLambdaS245S1100000_18.l1).LJJIJIIJIL());
        BasePublishButtonSettingItem.LJJIIJ(danmukuSettingItem, c0tezLJJIJIIJI, new C747580TEb(StringBuilderCache.release(sb)), false, 19);
        return Unit.INSTANCE;
    }
}
