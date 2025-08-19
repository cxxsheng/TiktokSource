package kotlin.jvm.internal;

import X.C17SY;
import X.C21074317Sg;
import X.InterfaceC1641530si4;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere.AtmosphereDataStore;
import com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class ALambdaS70S1300000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S1300000_43 aLambdaS70S1300000_43, Object obj) {
        InterfaceC1641530si4 createCardOrNull = (InterfaceC1641530si4) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        final String str = aLambdaS70S1300000_43.s0;
        final Function0 function0 = (Function0) aLambdaS70S1300000_43.l1;
        Function2<Integer, String, Boolean> function2 = new Function2<Integer, String, Boolean>() { // from class: com.bytedance.android.live.profit.redpacket.RedPacketHybridService$generateRedPacketHybridCard$hybridCard$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, String str2) {
                boolean z;
                num.intValue();
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                if (TextUtils.isEmpty(str)) {
                    function0.invoke();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        new ALambdaS874S0100000_43((C21074317Sg) aLambdaS70S1300000_43.l2, 40);
        createCardOrNull.LJ(new ALambdaS927S0100000_43(function2, (Function2<? super Integer, ? super String, Boolean>) 203));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S1300000_43 aLambdaS70S1300000_43, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        if (((Number) ((Pair) aLambdaS70S1300000_43.l1).getFirst()).longValue() != ((IAtmosphereEffectMessage) aLambdaS70S1300000_43.l2).getAssetId() || !Intrinsics.areEqual(((Pair) aLambdaS70S1300000_43.l1).getSecond(), aLambdaS70S1300000_43.s0)) {
            mutateExternal.LIZ(((AtmosphereDataStore) aLambdaS70S1300000_43.l3).LJIIIZ(), new Pair(Long.valueOf(((IAtmosphereEffectMessage) aLambdaS70S1300000_43.l2).getAssetId()), aLambdaS70S1300000_43.s0));
        }
        AtmosphereDataStore atmosphereDataStore = (AtmosphereDataStore) aLambdaS70S1300000_43.l3;
        ReadOnlyProperty readOnlyProperty = atmosphereDataStore.g;
        KProperty<?>[] kPropertyArr = AtmosphereDataStore.n;
        mutateExternal.LIZ((InterfaceC21118217dp) readOnlyProperty.getValue(atmosphereDataStore, kPropertyArr[1]), ((IAtmosphereEffectMessage) aLambdaS70S1300000_43.l2).getActivityInformation());
        AtmosphereDataStore atmosphereDataStore2 = (AtmosphereDataStore) aLambdaS70S1300000_43.l3;
        mutateExternal.LIZ((InterfaceC21118217dp) atmosphereDataStore2.h.getValue(atmosphereDataStore2, kPropertyArr[2]), Long.valueOf(((IAtmosphereEffectMessage) aLambdaS70S1300000_43.l2).getEndTime()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("effect_id", String.valueOf(((IAtmosphereEffectMessage) aLambdaS70S1300000_43.l2).getAssetId()));
        linkedHashMap.put("activity_name", ((IAtmosphereEffectMessage) aLambdaS70S1300000_43.l2).getScene());
        AtmosphereDataStore atmosphereDataStore3 = (AtmosphereDataStore) aLambdaS70S1300000_43.l3;
        mutateExternal.LIZ((InterfaceC21118217dp) atmosphereDataStore3.i.getValue(atmosphereDataStore3, kPropertyArr[3]), linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS70S1300000_43(Pair pair, Pair<Long, String> pair2, IAtmosphereEffectMessage iAtmosphereEffectMessage, String str, AtmosphereDataStore atmosphereDataStore) {
        super(1);
        this.$t = atmosphereDataStore;
        this.l1 = pair;
        this.l2 = pair2;
        this.s0 = iAtmosphereEffectMessage;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS70S1300000_43(C17SY c17sy, C17SY c17sy2, String str, Function0<Boolean> function0, C21074317Sg c21074317Sg) {
        super(1);
        this.$t = c21074317Sg;
        this.l3 = c17sy;
        this.s0 = c17sy2;
        this.l1 = str;
        this.l2 = function0;
    }
}
