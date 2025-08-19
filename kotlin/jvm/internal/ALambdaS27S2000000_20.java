package kotlin.jvm.internal;

import X.C0XPL;
import X.C1BQX;
import X.C852320XOx;
import X.C852990XRm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.api.CombineRequestScene;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS27S2000000_20 extends Lambda implements Function1 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S2000000_20 aLambdaS27S2000000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshSideBarConfig failed.");
            sb.append(aLambdaS27S2000000_20.s0);
            sb.append(" already exists. scene:");
            sb.append(aLambdaS27S2000000_20.s1);
            c1bqx.LIZLLL("HomeSideBarAbilityComponent", StringBuilderCache.release(sb));
        } else {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshSideBarConfig send req, id:");
            sb2.append(aLambdaS27S2000000_20.s0);
            sb2.append(" scene:");
            sb2.append(aLambdaS27S2000000_20.s1);
            c1bqx2.LIZLLL("HomeSideBarAbilityComponent", StringBuilderCache.release(sb2));
            String strLJI = C852320XOx.LJI();
            String str = aLambdaS27S2000000_20.s0;
            CombineRequestScene combineRequestScene = CombineRequestScene.FROM_SIDEBAR_BUSINESS;
            C852990XRm.LIZIZ.LIZ(C0XPL.LIZ(strLJI, str, combineRequestScene.getReason(), IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isImNewTitleBarEnablePlus()), combineRequestScene);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S2000000_20 aLambdaS27S2000000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshSideBarConfig failed.");
            sb.append(aLambdaS27S2000000_20.s0);
            sb.append(" already exists. scene:");
            sb.append(aLambdaS27S2000000_20.s1);
            c1bqx.LIZLLL("HomeSideBarAbility", StringBuilderCache.release(sb));
        } else {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshSideBarConfig send req, id:");
            sb2.append(aLambdaS27S2000000_20.s0);
            sb2.append(" scene:");
            sb2.append(aLambdaS27S2000000_20.s1);
            c1bqx2.LIZLLL("HomeSideBarAbility", StringBuilderCache.release(sb2));
            String strLJI = C852320XOx.LJI();
            String str = aLambdaS27S2000000_20.s0;
            CombineRequestScene combineRequestScene = CombineRequestScene.FROM_SIDEBAR_BUSINESS;
            C852990XRm.LIZIZ.LIZ(C0XPL.LIZ(strLJI, str, combineRequestScene.getReason(), IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isImNewTitleBarEnablePlus()), combineRequestScene);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S2000000_20 aLambdaS27S2000000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshSideBarConfig failed.");
            sb.append(aLambdaS27S2000000_20.s0);
            sb.append(" already exists. scene:");
            sb.append(aLambdaS27S2000000_20.s1);
            c1bqx.LIZLLL("HomeSideBarAbilityNew", StringBuilderCache.release(sb));
        } else {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshSideBarConfig send req, id:");
            sb2.append(aLambdaS27S2000000_20.s0);
            sb2.append(" scene:");
            sb2.append(aLambdaS27S2000000_20.s1);
            c1bqx2.LIZLLL("HomeSideBarAbilityNew", StringBuilderCache.release(sb2));
            String strLJI = C852320XOx.LJI();
            String str = aLambdaS27S2000000_20.s0;
            CombineRequestScene combineRequestScene = CombineRequestScene.FROM_SIDEBAR_BUSINESS;
            C852990XRm.LIZIZ.LIZ(C0XPL.LIZ(strLJI, str, combineRequestScene.getReason(), IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isImNewTitleBarEnablePlus()), combineRequestScene);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S2000000_20(String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
