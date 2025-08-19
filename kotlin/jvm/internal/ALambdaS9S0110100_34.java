package kotlin.jvm.internal;

import X.C0FQJ;
import X.C1702710uIk;
import X.C1724090urE;
import X.C1740330vHQ;
import X.C1740940vIP;
import X.C1747680vTH;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754270vdu;
import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ImCloneXApiOptSetting;
import com.ss.android.ugc.aweme.im.abtest.StrategyConfigDataParcelOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.SendCloneXEmojiRoute;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.IMStrategyRetryEnable;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbMemoryCacheOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyConfigData;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarResourceConfigs;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarShowInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.ExchangeAnswerResManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public class ALambdaS9S0110100_34 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S0110100_34 aLambdaS9S0110100_34, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt clientToAcceptPetElfInvite client accpect fail2 ");
        sb.append((Throwable) obj);
        IMLog.i(StringBuilderCache.release(sb));
        C1702710uIk.LIZ(aLambdaS9S0110100_34.j2, aLambdaS9S0110100_34.z1, false);
        C1747680vTH.LJI();
        Function0 function0 = (Function0) aLambdaS9S0110100_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0110100_34 aLambdaS9S0110100_34, Object obj) {
        ResourceConfig resourceConfig = (ResourceConfig) obj;
        C0FQJ.LIZIZ(System.currentTimeMillis() - aLambdaS9S0110100_34.j2, null, true);
        IMResourceManager.LIZJ = true;
        IMResourceManager.LIZLLL = resourceConfig;
        IMResourceManager iMResourceManager = IMResourceManager.LIZ;
        if (aLambdaS9S0110100_34.z1) {
            C1754270vdu.LIZIZ().LJJII(IMResourceManager.LIZLLL);
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("key_im_resource_config_time", System.currentTimeMillis());
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().saveByParcel("key_im_resource_config", resourceConfig, true);
        iMResourceManager.LJIIJJI(false, resourceConfig.LJJLIIIJLJLI(), "fetchResourceInfo");
        Function0 function0 = (Function0) aLambdaS9S0110100_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0110100_34 aLambdaS9S0110100_34, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt clientToAcceptPetElfInvite it.status_code ");
        sb.append(baseResponse.status_code);
        IMLog.i(StringBuilderCache.release(sb));
        if (baseResponse.status_code == 0) {
            IMLog.i("zyh ttt clientToAcceptPetElfInvite client accpect success");
            C1702710uIk.LIZ(aLambdaS9S0110100_34.j2, aLambdaS9S0110100_34.z1, true);
            Function0 function0 = (Function0) aLambdaS9S0110100_34.l0;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("zyh ttt clientToAcceptPetElfInvite client accpect fail1 it.status_code ");
            sb2.append(baseResponse.status_code);
            IMLog.i(StringBuilderCache.release(sb2));
            C1702710uIk.LIZ(aLambdaS9S0110100_34.j2, aLambdaS9S0110100_34.z1, false);
            C1747680vTH.LJI();
            Function0 function02 = (Function0) aLambdaS9S0110100_34.l0;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0110100_34 aLambdaS9S0110100_34, Object obj) {
        String str;
        Collection<ActionbarConf> collectionEmptyList;
        Collection<ActionbarConf> collectionEmptyList2;
        String str2;
        Map<String, ActionbarConf> mapLJJLIIIJLLLLLLLZ;
        Map<String, ActionbarConf> mapLJJLIIIJLJLI;
        boolean z;
        boolean z2;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        StrategyConfigData strategyConfigData = (StrategyConfigData) obj;
        C0FQJ.LIZJ(System.currentTimeMillis() - aLambdaS9S0110100_34.j2, true);
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchConfig request success ");
        if (strategyConfigData != null && (serverTimeExtra = strategyConfigData.extra) != null) {
            str = serverTimeExtra.logid;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        StrategyConfigManager.c = true;
        try {
            StrategyConfigManager strategyConfigManager2 = StrategyConfigManager.a;
            Intrinsics.checkNotNull(strategyConfigData);
            StrategyConfigManager.LJJIII(strategyConfigData, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveStrategy success ");
            StrategyConfigDataParcelOpt.LIZ.getClass();
            if (((Number) StrategyConfigDataParcelOpt.LIZIZ.getValue()).intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb2.append(z2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.str.StrategyConfigManager$fetchConfigInternal$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.STRATEGY, "saveStrategy", e);
        }
        try {
            if (Intrinsics.areEqual(AbMemoryCacheOpt.LIZ().LJFF(), Boolean.TRUE)) {
                strategyConfigData.LLJLLIL();
                StrategyConfigManager strategyConfigManager3 = StrategyConfigManager.a;
                Intrinsics.checkNotNull(strategyConfigData);
                StrategyConfigManager.LJJIII(strategyConfigData, true);
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.STRATEGY;
            StringBuilder sb3 = new StringBuilder("saveStrategy transform success ");
            StrategyConfigDataParcelOpt.LIZ.getClass();
            if (((Number) StrategyConfigDataParcelOpt.LIZIZ.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            sb3.append(z);
            IMLog2.LJIIJ(iMModuleTag2, sb3.toString(), null);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.roo.str.StrategyConfigManager$fetchConfigInternal$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.STRATEGY, "saveStrategy transform", e2);
        }
        StrategyConfigManager strategyConfigManager4 = StrategyConfigManager.a;
        StrategyConfigManager.d = strategyConfigData;
        StrategyConfigManager.LJIL(strategyConfigData);
        if (ImCloneXEmojiExperiment.LIZ()) {
            if (PlatformAbility.LIZIZ.getProfile().LJJIJLIJ(C1740940vIP.LIZIZ())) {
                ArrayList arrayList = new ArrayList();
                if (strategyConfigData == null || (mapLJJLIIIJLJLI = strategyConfigData.LJJLIIIJLJLI()) == null || (collectionEmptyList = mapLJJLIIIJLJLI.values()) == null) {
                    collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(collectionEmptyList);
                if (strategyConfigData == null || (mapLJJLIIIJLLLLLLLZ = strategyConfigData.LJJLIIIJLLLLLLLZ()) == null || (collectionEmptyList2 = mapLJJLIIIJLLLLLLLZ.values()) == null) {
                    collectionEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(collectionEmptyList2);
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        List<ActionbarButtonConf> listLIZJ = ((ActionbarConf) it.next()).LIZJ();
                        if (listLIZJ == null) {
                            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listLIZJ);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        List<ActionbarShowInfo> listLJI = ((ActionbarButtonConf) it2.next()).LJI();
                        if (listLJI == null) {
                            listLJI = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList3, listLJI);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        List<ActionbarResourceConfigs> listLJIILIIL = ((ActionbarShowInfo) it3.next()).LJIILIIL();
                        if (listLJIILIIL == null) {
                            listLJIILIIL = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList4, listLJIILIIL);
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        ActionbarResourceConfigs actionbarResourceConfigs = (ActionbarResourceConfigs) it4.next();
                        C1724090urE c1724090urE = SendCloneXEmojiRoute.Companion;
                        Map<String, String> mapLIZ = actionbarResourceConfigs.LIZ();
                        if (mapLIZ != null) {
                            str2 = mapLIZ.get("scheme");
                        } else {
                            str2 = null;
                        }
                        c1724090urE.getClass();
                        if (str2 != null && (!((Boolean) ImCloneXApiOptSetting.LIZ.getValue()).booleanValue() || StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "//im/send_avatar_emoji", false, 2, (Object) null))) {
                            String queryParameter = Uri.parse(str2).getQueryParameter("sticker_id");
                            if (queryParameter != null) {
                                arrayList5.add(queryParameter);
                            }
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it5 = arrayList5.iterator();
                    while (it5.hasNext()) {
                        Object next = it5.next();
                        if (((String) next).length() > 0) {
                            arrayList6.add(next);
                        }
                    }
                    EmojiServiceProxy.get().LIZLLL();
                    C1740330vHQ.LIZ.LJFF(arrayList6);
                }
            }
        }
        StrategyConfigManager.LJIJI("cold_launch", true, aLambdaS9S0110100_34.z1);
        StrategyConfigManager strategyConfigManager5 = StrategyConfigManager.a;
        strategyConfigManager5.LJIJJ(aLambdaS9S0110100_34.z1);
        strategyConfigManager5.LJIILL();
        StrategyConfigManager.LJIILLIIL(true, aLambdaS9S0110100_34.z1);
        Map mapLJ = StrategyConfigManager.LJ(strategyConfigData, "answer_trans");
        if (mapLJ != null) {
            ExchangeAnswerResManager.LIZJ(mapLJ);
        }
        StrategyConfigManager.LJIIZILJ();
        Function0 function0 = (Function0) aLambdaS9S0110100_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        if ((((Number) IMStrategyRetryEnable.LIZ.getValue()).intValue() & 2) > 0 && C1748690vUu.LIZIZ(strategyConfigData.LJLIL()) && !strategyConfigData.LJLI()) {
            Task.delay(30000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0v94
                @Override // bolts.Continuation
                public final Object then(Task<Void> task) {
                    StrategyConfigManager.LIZ(StrategyConfigManager.a, true, null, false, 1, 6);
                    return null;
                }
            }, ImThreadManager.LIZ());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS9S0110100_34) (LINE:67239939) kotlin.jvm.internal.ALambdaS9S0110100_34.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS9S0110100_34) (LINE:67239941) kotlin.jvm.internal.ALambdaS9S0110100_34.z1 boolean, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS9S0110100_34, kotlin.jvm.internal.Lambda] */
    public ALambdaS9S0110100_34(long j, long j2, boolean z, Function0<Unit> function0) {
        long j3;
        boolean z2;
        lambda.$t = function0;
        lambda.j2 = j3;
        lambda.z1 = z2;
        lambda.l0 = z;
        ?? lambda = new Lambda(1);
    }
}
