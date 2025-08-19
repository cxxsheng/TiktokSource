package kotlin.jvm.internal;

import X.C1824700xTV;
import X.C425320GfH;
import X.C757910ThS;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import android.app.Activity;
import android.os.Bundle;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xr.group.IVoipService;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils;
import com.bytedance.android.xr.impl.notification.MissFeedNotificationWidget;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.XrFromPage;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS29S1400000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S1400000_36 aLambdaS29S1400000_36, Object obj) {
        String bizExtra;
        CKGenericTemplateModel genericTemplateModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C757910ThS.LIZIZ((Bundle) aLambdaS29S1400000_36.l2, creativeMobEvent);
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS29S1400000_36.l3);
        ((GenericEffectPanelMobHelper) aLambdaS29S1400000_36.l4).LJIILJJIL(creativeMobEvent);
        String str = aLambdaS29S1400000_36.s0;
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate((Effect) aLambdaS29S1400000_36.l1);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            bizExtra = genericTemplateModel.getBizExtra();
        } else {
            bizExtra = null;
        }
        C425320GfH.LIZJ(str, bizExtra, creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Pair] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S1400000_36 aLambdaS29S1400000_36, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((Ref.LongRef) aLambdaS29S1400000_36.l2).element = jLongValue;
        ((VoipMissCallInfo) aLambdaS29S1400000_36.l3).setLastActiveTime(jLongValue);
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS29S1400000_36.l1;
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        objectRef.element = XrHostUtils.LJIIIIZZ(((Ref.LongRef) aLambdaS29S1400000_36.l2).element);
        ((VoipMissCallInfo) aLambdaS29S1400000_36.l3).setOnline(((Boolean) ((Pair) ((Ref.ObjectRef) aLambdaS29S1400000_36.l1).element).getFirst()).booleanValue());
        MissCallNotificationUtils missCallNotificationUtils = MissCallNotificationUtils.LIZ;
        String str = aLambdaS29S1400000_36.s0;
        C1824700xTV c1824700xTV = (C1824700xTV) aLambdaS29S1400000_36.l4;
        VoipMissCallInfo voipMissCallInfo = (VoipMissCallInfo) aLambdaS29S1400000_36.l3;
        missCallNotificationUtils.getClass();
        MissCallNotificationUtils.LJ(voipMissCallInfo, str, c1824700xTV);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S1400000_36 aLambdaS29S1400000_36, Object obj) {
        Long l = (Long) obj;
        if (l != null && l.longValue() != 0) {
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String str = aLambdaS29S1400000_36.s0;
            String str2 = (String) ((Ref.ObjectRef) aLambdaS29S1400000_36.l1).element;
            InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
            if (interfaceC1817040xH9LJ != null) {
                interfaceC1817040xH9LJ.LJIIIIZZ(currentActivity, 3, str, null, "co_play_back_push", str2);
            }
        } else if (((MissFeedNotificationWidget) aLambdaS29S1400000_36.l4).r.isFeed()) {
            ((IVoipService) aLambdaS29S1400000_36.l2).LJJIFFI(Long.valueOf(Long.parseLong(aLambdaS29S1400000_36.s0)), (ArrayList) aLambdaS29S1400000_36.l3, new AwemeCallExtraParam(null, null, null, "co_play_back_push", "co_play_back_push", null, null, 0, null, null, null, false, null, false, null, null, null, null, true, null, 0, null, 0, false, false, null, null, XrFromPage.GROUP, null, null, new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.CALL_BACK_PUSH.getValue(), null, null)), "", null);
        } else {
            ((IVoipService) aLambdaS29S1400000_36.l2).LJJII(Long.valueOf(Long.parseLong(aLambdaS29S1400000_36.s0)), (ArrayList) aLambdaS29S1400000_36.l3, new AwemeCallExtraParam(null, null, null, "co_play_game_back_push", "co_play_game_back_push", null, 1, 0, null, null, null, false, new AwemeCallExtraParam.GameCallParams(true, true), false, null, null, null, null, true, null, 0, null, 0, false, false, null, null, null, null, null, new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.CALL_BACK_PUSH.getValue(), null, null)), AFLambdaS334S0000000_36.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S1400000_36(Bundle bundle, Bundle bundle2, Map<String, String> map, GenericEffectPanelMobHelper genericEffectPanelMobHelper, String str, Effect effect) {
        super(1);
        this.$t = effect;
        this.l2 = bundle;
        this.l3 = bundle2;
        this.l4 = map;
        this.s0 = genericEffectPanelMobHelper;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S1400000_36(String str, String str2, Ref.ObjectRef<String> objectRef, MissFeedNotificationWidget missFeedNotificationWidget, IVoipService iVoipService, ArrayList<Pair<Long, String>> arrayList) {
        super(1);
        this.$t = arrayList;
        this.s0 = str;
        this.l1 = str2;
        this.l4 = objectRef;
        this.l2 = missFeedNotificationWidget;
        this.l3 = iVoipService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S1400000_36(Ref.LongRef longRef, Ref.LongRef longRef2, VoipMissCallInfo voipMissCallInfo, Ref.ObjectRef<Pair<Boolean, String>> objectRef, String str, C1824700xTV c1824700xTV) {
        super(1);
        this.$t = c1824700xTV;
        this.l2 = longRef;
        this.l3 = longRef2;
        this.l1 = voipMissCallInfo;
        this.s0 = objectRef;
        this.l4 = str;
    }
}
