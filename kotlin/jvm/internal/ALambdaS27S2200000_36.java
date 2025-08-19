package kotlin.jvm.internal;

import X.C0SRQ;
import X.C1844660xzh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS27S2200000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S2200000_36 aLambdaS27S2200000_36, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericEffectPanelMob.LIZ(((GenericEffectPanelMobHelper) aLambdaS27S2200000_36.l3).a, creativeMobEvent);
        creativeMobEvent.appendParam("panel_type", aLambdaS27S2200000_36.s1);
        creativeMobEvent.appendParam("enter_method", aLambdaS27S2200000_36.s0);
        Boolean bool = (Boolean) aLambdaS27S2200000_36.l2;
        if (bool != null) {
            if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            creativeMobEvent.appendParam("is_show_chosen", str);
        }
        ((GenericEffectPanelMobHelper) aLambdaS27S2200000_36.l3).LJIILJJIL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S2200000_36 aLambdaS27S2200000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((ADVEditorEffectPanelMobHelper) aLambdaS27S2200000_36.l3).LJIILL((Effect) aLambdaS27S2200000_36.l2, aLambdaS27S2200000_36.s0);
        BottomBarMobHelper.LIZ(((ADVEditorEffectPanelMobHelper) aLambdaS27S2200000_36.l3).a, creativeMobEvent);
        creativeMobEvent.appendParam("category_name", aLambdaS27S2200000_36.s1);
        creativeMobEvent.appendParam("panel_type", "main_panel");
        creativeMobEvent.appendParam("effect_id", ((Effect) aLambdaS27S2200000_36.l2).getEffectId());
        creativeMobEvent.appendParam("effect_name", ((Effect) aLambdaS27S2200000_36.l2).getName());
        ADVEditorEffectApplyType aDVEditorEffectApplyTypeLJI = C0SRQ.LJI((Effect) aLambdaS27S2200000_36.l2);
        ((ADVEditorEffectPanelMobHelper) aLambdaS27S2200000_36.l3).getClass();
        String strLJJI = ADVEditorEffectPanelMobHelper.LJJI(aDVEditorEffectApplyTypeLJI);
        if (strLJJI == null) {
            strLJJI = aLambdaS27S2200000_36.s1;
        }
        creativeMobEvent.appendParam("tab_name", strLJJI);
        ((ADVEditorEffectPanelMobHelper) aLambdaS27S2200000_36.l3).LJIILJJIL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0145 A[PHI: r0
      0x0145: PHI (r0v40 java.lang.String) = (r0v38 java.lang.String), (r0v55 java.lang.String) binds: [B:40:0x0137, B:27:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS27S2200000_36 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS27S2200000_36.invoke$0(kotlin.jvm.internal.ALambdaS27S2200000_36, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S2200000_36(GenericEffectPanelMobHelper genericEffectPanelMobHelper, String str, String str2, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l3 = genericEffectPanelMobHelper;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S2200000_36(C1844660xzh c1844660xzh, String str, Object obj, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1844660xzh;
        this.s1 = str;
        this.l3 = obj;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S2200000_36(ADVEditorEffectPanelMobHelper aDVEditorEffectPanelMobHelper, Effect effect, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = aDVEditorEffectPanelMobHelper;
        this.l2 = effect;
        this.s0 = str;
        this.s1 = str2;
    }
}
