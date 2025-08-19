package kotlin.jvm.internal;

import X.C1339660krB;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS0S4310100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j8;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public boolean z7;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4310100_9 aLambdaS0S4310100_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay((String) ((Ref.ObjectRef) aLambdaS0S4310100_9.l6).element);
        bizData.setCreationId(aLambdaS0S4310100_9.s0);
        bizData.setEnterFrom(aLambdaS0S4310100_9.s1);
        bizData.setShootEnterFrom(aLambdaS0S4310100_9.s1);
        bizData.getCoreTrackParams().putAll((HashMap) aLambdaS0S4310100_9.l4);
        final String str = aLambdaS0S4310100_9.s2;
        final long j = aLambdaS0S4310100_9.j8;
        final String str2 = aLambdaS0S4310100_9.s3;
        final IExternalService iExternalService = (IExternalService) aLambdaS0S4310100_9.l5;
        final boolean z = aLambdaS0S4310100_9.z7;
        bizData.mainShoot(new Function1<MainShootBizData, Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper$recordWithMusic$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MainShootBizData mainShootBizData) {
                boolean z2;
                MainShootBizData mainShoot = mainShootBizData;
                Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
                mainShoot.setGroupId(str);
                mainShoot.setPrepareFilter(true);
                boolean z3 = HomePageStartRecordHelper.LIZIZ;
                if (HomePageStartRecordHelper.LIZIZ && Intrinsics.areEqual(C1339660krB.LIZ, "PUBLISH")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mainShoot.setStartInspireWhenEnter(Boolean.valueOf(z2));
                mainShoot.setFromMain(Boolean.TRUE);
                mainShoot.setStartRecordTime(Long.valueOf(j));
                mainShoot.setMusicType(1);
                mainShoot.setTranslationType(7);
                mainShoot.setPlusIconType(str2);
                mainShoot.setLastGroupId(str);
                mainShoot.setUseFragment(Boolean.valueOf(iExternalService.abTestService().enableVideoRecordFragment()));
                mainShoot.setSuperEntrance(Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4310100_9 aLambdaS0S4310100_9, Object obj) {
        boolean zBooleanValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", !aLambdaS0S4310100_9.z7 ? 1 : 0);
        creativeMobEvent.appendParam("category_id", aLambdaS0S4310100_9.s2);
        creativeMobEvent.appendParam("category_name", aLambdaS0S4310100_9.s0);
        creativeMobEvent.appendParam("duration", aLambdaS0S4310100_9.j8);
        Boolean bool = ((GenericEffectPanelInfoData) aLambdaS0S4310100_9.l6).isCache().get(aLambdaS0S4310100_9.s2);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        creativeMobEvent.appendParam("is_cache", Boolean.valueOf(zBooleanValue));
        Integer num = (Integer) aLambdaS0S4310100_9.l5;
        if (num != null) {
            creativeMobEvent.appendParam("error_code", num.intValue());
        }
        String str = aLambdaS0S4310100_9.s1;
        if (str != null) {
            creativeMobEvent.appendParam("error_msg", str);
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS0S4310100_9.s3);
        ((Function1) aLambdaS0S4310100_9.l4).invoke(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000f: IPUT (r10 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS0S4310100_9) (LINE:167968783) kotlin.jvm.internal.ALambdaS0S4310100_9.s3 java.lang.String, block:B:2:0x0000 */
    public ALambdaS0S4310100_9(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, String str, String str2, HashMap<String, String> map, String str3, long j, String str4, IExternalService iExternalService, boolean z) {
        String str5;
        super(1);
        this.$t = z ? 1 : 0;
        this.l6 = objectRef;
        this.s0 = objectRef2;
        this.s1 = str;
        this.l4 = str2;
        this.s2 = map;
        this.j8 = str3;
        this.s3 = str5;
        this.l5 = str4;
        this.z7 = iExternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S4310100_9) (LINE:168034315) kotlin.jvm.internal.ALambdaS0S4310100_9.l6 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S4310100_9(boolean z, boolean z2, String str, String str2, long j, GenericEffectPanelInfoData genericEffectPanelInfoData, Integer num, String str3, String str4, Function1<? super EventMapBuilder, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.z7 = z;
        this.s2 = z2;
        this.s0 = str;
        this.j8 = str2;
        this.l6 = obj;
        this.l5 = genericEffectPanelInfoData;
        this.s1 = num;
        this.s3 = str3;
        this.l4 = str4;
    }
}
