package kotlin.jvm.internal;

import X.C1723450uqC;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C561100Lsn;
import X.C561120Lsp;
import X.InterfaceC1866480yYt;
import X.InterfaceC559030LpS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.snapshot.SnapActionBarOp;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonTagRender;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.SnapBoostEnterConvUtil;
import com.ss.android.ugc.aweme.im.service.experiment.IMClassPreloadScatterExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS127S1000000_34 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS127S1000000_34 aLambdaS127S1000000_34) {
        SnapActionBarOp.a.LIZ(aLambdaS127S1000000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS127S1000000_34 aLambdaS127S1000000_34) {
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, aLambdaS127S1000000_34.s0);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("action_type", "show");
        C561100Lsn.LIZ(c1849320y7D, "fast_emoji_guide");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS127S1000000_34 aLambdaS127S1000000_34) {
        if (ConversationExtKt.LLJLLIL(C1723450uqC.LIZ().LJII(aLambdaS127S1000000_34.s0))) {
            return SetsKt__SetsKt.mutableSetOf(GroupMemberCommonTagRender.TagType.IDENTITY, GroupMemberCommonTagRender.TagType.MEMBER_TAG);
        }
        return SetsKt__SetsKt.mutableSetOf(GroupMemberCommonTagRender.TagType.IDENTITY, GroupMemberCommonTagRender.TagType.ACTIVE, GroupMemberCommonTagRender.TagType.FANS_VALUE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS127S1000000_34 aLambdaS127S1000000_34) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap<String, Boolean> concurrentHashMap = SnapBoostEnterConvUtil.LIZ;
            String str = aLambdaS127S1000000_34.s0;
            Boolean bool = Boolean.TRUE;
            concurrentHashMap.put(str, bool);
            SnapBoostEnterConvUtil.LIZIZ.put(aLambdaS127S1000000_34.s0, Long.valueOf(jCurrentTimeMillis));
            if (!SnapBoost.hasInited()) {
                SnapBoost.init(C1740710vI2.LIZJ(), false);
            }
            if (((Boolean) IMClassPreloadScatterExp.LIZ.getValue()).booleanValue()) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aLambdaS127S1000000_34.s0);
                sb.append(".txt");
                perfOpt.LJJJJIZL(StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(aLambdaS127S1000000_34.s0, "snap_boost_im_enter_conv") && C1740710vI2.LIZ() == 1128) {
                    InterfaceC1866480yYt perfOpt2 = platformAbility.getPerfOpt();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(aLambdaS127S1000000_34.s0);
                    sb2.append("_other.txt");
                    perfOpt2.LJJJJIZL(StringBuilderCache.release(sb2));
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(aLambdaS127S1000000_34.s0);
                sb3.append(".txt");
                ClassList.PreloadResult preloadResultTryPreloadClasses = SnapBoost.findClassList(StringBuilderCache.release(sb3)).tryPreloadClasses();
                int notFoundCount = preloadResultTryPreloadClasses.getNotFoundCount();
                int loadedCount = preloadResultTryPreloadClasses.getLoadedCount();
                if (!Intrinsics.areEqual(aLambdaS127S1000000_34.s0, "snap_boost_im_enter_conv") && C1740710vI2.LIZ() == 1128) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(aLambdaS127S1000000_34.s0);
                    sb4.append("_other.txt");
                    ClassList.PreloadResult preloadResultTryPreloadClasses2 = SnapBoost.findClassList(StringBuilderCache.release(sb4)).tryPreloadClasses();
                    notFoundCount += preloadResultTryPreloadClasses2.getNotFoundCount();
                    loadedCount += preloadResultTryPreloadClasses2.getLoadedCount();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                SnapBoostEnterConvUtil.LIZJ.put(aLambdaS127S1000000_34.s0, Long.valueOf(jCurrentTimeMillis2));
                C1866710yZG.LJFF("im_snapboost_benchmark", MapsKt__MapsKt.mapOf(TuplesKt.to("not_found_count", String.valueOf(notFoundCount)), TuplesKt.to("load_count", String.valueOf(loadedCount)), TuplesKt.to("is_success", ProfileManager.VERSION), TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)), TuplesKt.to("class_list_name", aLambdaS127S1000000_34.s0)));
                SnapBoostEnterConvUtil.LIZLLL.put(aLambdaS127S1000000_34.s0, bool);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.SnapBoostEnterConvUtil$start$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1866710yZG.LJFF("im_snapboost_benchmark", MapsKt__MapsKt.mapOf(TuplesKt.to("is_success", "0"), TuplesKt.to("class_list_name", aLambdaS127S1000000_34.s0)));
            SnapBoostEnterConvUtil.LIZLLL.put(aLambdaS127S1000000_34.s0, Boolean.FALSE);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("fail ");
            sb5.append(e);
            IMLog.LIZJ(StringBuilderCache.release(sb5));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S1000000_34(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
