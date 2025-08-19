package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1719980ukb;
import X.C1720070ukk;
import X.C1720080ukl;
import X.C1721850unc;
import X.C1723450uqC;
import X.C1723700uqb;
import X.C1726000uuJ;
import X.C1729780v0P;
import X.C1730100v0v;
import X.C1737240vCR;
import X.C1748690vUu;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABServiceAcbSceneUnify;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.SupportSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarResourceConfigs;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarShowInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.DynamicBtn;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes29.dex */
public final class ActionbarNetConfig {
    public SessionInfo LIZ;
    public ActionbarConf LIZIZ;
    public List<C1721850unc> LIZJ;
    public final Map<String, List<Integer>> LIZLLL;
    public C1720070ukk LJ;
    public final C1729780v0P LJFF;
    public boolean LJI;

    public final List<StrategyNode> LJI() {
        ArrayList arrayList = new ArrayList();
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        Pair pairLJJII = StrategyConfigManager.LJJII("actionbar", LJII(), false);
        C1730100v0v c1730100v0vLJII = LJII();
        c1730100v0vLJII.LJIIL = new ALambdaS918S0100000_34(pairLJJII, (Pair<? extends List<String>, ? extends List<StrategyNode>>) 56);
        Pair pairLJJII2 = StrategyConfigManager.LJJII("actionbar_diff", c1730100v0vLJII, true);
        arrayList.addAll((Collection) pairLJJII.getSecond());
        arrayList.addAll((Collection) pairLJJII2.getSecond());
        if (ABServiceAcbSceneUnify.LIZ()) {
            Pair pairLJJII3 = StrategyConfigManager.LJJII("service_im_action_bar", LJII(), false);
            C1730100v0v c1730100v0vLJII2 = LJII();
            c1730100v0vLJII2.LJIIL = new ALambdaS918S0100000_34(pairLJJII, (Pair<? extends List<String>, ? extends List<StrategyNode>>) 57);
            Pair pairLJJII4 = StrategyConfigManager.LJJII("service_im_action_bar_diff", c1730100v0vLJII2, true);
            arrayList.addAll((Collection) pairLJJII3.getSecond());
            arrayList.addAll((Collection) pairLJJII4.getSecond());
        }
        return arrayList;
    }

    public final C1730100v0v LJII() {
        String str;
        Boolean bool;
        boolean z;
        SessionInfo sessionInfo;
        SessionInfo sessionInfo2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.getConversationId());
        SessionInfo sessionInfo3 = this.LIZ;
        Intrinsics.checkNotNullParameter(sessionInfo3, "sessionInfo");
        if ((sessionInfo3.getEnterFrom() == 13 || sessionInfo3.getEnterFrom() == 14) && sessionInfo3.getScene() == 3) {
            str = "consecutive_chat_push";
        } else {
            SessionInfo sessionInfo4 = this.LIZ;
            if (sessionInfo4 != null && sessionInfo4.getEnterFrom() == 47) {
                z = true;
            } else {
                z = false;
            }
            if ((z || ((sessionInfo2 = this.LIZ) != null && sessionInfo2.getEnterFrom() == 46)) && this.LIZ.getScene() == 7 && !this.LIZ.isClickedInteractiveAcb()) {
                str = "online_push_light_flame";
            } else {
                SessionInfo sessionInfo5 = this.LIZ;
                if (((sessionInfo5 != null && sessionInfo5.getEnterFrom() == 46) || ((sessionInfo = this.LIZ) != null && sessionInfo.getEnterFrom() == 47 && this.LIZ.getScene() == 4)) && !this.LIZ.isClickedInteractiveAcb()) {
                    str = "online_push_interactive";
                } else {
                    SessionInfo sessionInfo6 = this.LIZ;
                    if (sessionInfo6 != null && sessionInfo6.getEnterFrom() == 47 && this.LIZ.getScene() == 5 && !this.LIZ.isClickedInteractiveAcb()) {
                        str = "online_push_call";
                    } else {
                        SessionInfo sessionInfo7 = this.LIZ;
                        if (sessionInfo7 != null && sessionInfo7.getEnterFrom() == 47 && this.LIZ.getScene() == 6 && !this.LIZ.isClickedInteractiveAcb()) {
                            str = "online_push_call_feed_live";
                        } else {
                            str = "";
                        }
                    }
                }
            }
        }
        String str2 = C1719980ukb.LIZLLL(this.LIZ.getConversationId()).LIZLLL;
        SessionInfo sessionInfo8 = this.LIZ;
        C1720070ukk c1720070ukk = this.LJ;
        if (c1720070ukk != null) {
            bool = c1720070ukk.LJIIIIZZ;
        } else {
            bool = null;
        }
        return new C1730100v0v(conversationLJII, null, null, str2, null, str, null, null, null, null, sessionInfo8, new ALambdaS918S0100000_34(this, 58), bool, null, false, 51126);
    }

    public ActionbarNetConfig(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
        this.LIZLLL = new LinkedHashMap();
        this.LJFF = new C1729780v0P();
    }

    public static boolean LJFF(ActionbarShowInfo actionbarShowInfo) {
        if (actionbarShowInfo == null || !actionbarShowInfo.LJIJI()) {
            return false;
        }
        EmojiServiceProxy.get().LJJIL();
        if (C1737240vCR.LIZ.LJI(actionbarShowInfo.LJIIJJI(), false) != null) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wrapActionbarEmojiShowInfo emoji ");
        sb.append(actionbarShowInfo.LJIIJJI());
        sb.append(" null");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b9 A[PHI: r2
      0x02b9: PHI (r2v16 java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyAcbResult>) = 
      (r2v15 java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyAcbResult>)
      (r2v22 java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyAcbResult>)
      (r2v22 java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyAcbResult>)
      (r2v26 java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyAcbResult>)
     binds: [B:123:0x022a, B:131:0x023e, B:133:0x0242, B:129:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf, java.util.List<X.C1721850unc>> LIZJ(X.C1720070ukk r18) {
        /*
            Method dump skipped, instructions count: 1473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarNetConfig.LIZJ(X.0ukk):kotlin.Pair");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    public final C1721850unc LIZ(ActionbarConf actionbarConf, ActionbarButtonConf actionbarButtonConf) {
        Integer numLJIILIIL;
        ActionbarShowInfo actionbarShowInfoLIZLLL;
        String strLJI;
        Integer numLJII;
        Integer numLJIIIIZZ;
        String configName;
        String id;
        String strLJIIJJI;
        String strLJIILJJIL;
        String strLJIILL;
        String strLJIILLIIL;
        String strLIZJ;
        String strLIZLLL;
        String strLJIJ;
        String strLJFF;
        String strLJIIZILJ;
        String strLJ;
        Map<String, String> mapLJIIL;
        List listListOf;
        Map<String, String> mapLIZIZ;
        List<ActionbarResourceConfigs> listLJIILIIL;
        Integer numLJIILIIL2 = actionbarButtonConf.LJIILIIL();
        List<ActionbarResourceConfigs> listLJIILIIL2 = null;
        if ((numLJIILIIL2 != null && numLJIILIIL2.intValue() == 1) || ((numLJIILIIL = actionbarButtonConf.LJIILIIL()) != null && numLJIILIIL.intValue() == 22)) {
            actionbarShowInfoLIZLLL = LIZLLL(actionbarButtonConf.getId(), actionbarButtonConf.LJIIJJI(), actionbarButtonConf.LJI(), new ALambdaS918S0100000_34(this, 54));
            if (actionbarShowInfoLIZLLL == null && (actionbarShowInfoLIZLLL = LIZLLL(actionbarButtonConf.getId(), actionbarButtonConf.LJIIJJI(), CollectionsKt__CollectionsJVMKt.listOf(actionbarButtonConf.LIZJ()), new ALambdaS918S0100000_34(this, 55))) == null) {
                IMLog.i("getShowInteractiveEmoji null");
                actionbarShowInfoLIZLLL = null;
            }
        } else if (!C1748690vUu.LIZIZ(actionbarButtonConf.LJI()) || (actionbarShowInfoLIZLLL = LIZLLL(actionbarButtonConf.getId(), actionbarButtonConf.LJIIJJI(), actionbarButtonConf.LJI(), new ALambdaS507S0200000_34(actionbarButtonConf, this, 14))) == null) {
            actionbarShowInfoLIZLLL = LIZLLL(actionbarButtonConf.getId(), 0, CollectionsKt__CollectionsJVMKt.listOf(actionbarButtonConf.LIZJ()), new ALambdaS507S0200000_34(actionbarButtonConf, this, 13));
        }
        Integer numLJIILIIL3 = actionbarButtonConf.LJIILIIL();
        if (numLJIILIIL3 != null && numLJIILIIL3.intValue() == 22 && actionbarShowInfoLIZLLL == null) {
            return null;
        }
        Integer numLJIILIIL4 = actionbarButtonConf.LJIILIIL();
        Float fLJIIJ = actionbarButtonConf.LJIIJ();
        if (fLJIIJ == null) {
            if (actionbarButtonConf.LJIIIIZZ() != null) {
                fLJIIJ = Float.valueOf(r0.intValue());
            } else {
                fLJIIJ = null;
            }
        }
        String id2 = actionbarButtonConf.getId();
        String strLIZIZ = C1720080ukl.LIZIZ(actionbarButtonConf);
        if (actionbarShowInfoLIZLLL != null) {
            strLJI = actionbarShowInfoLIZLLL.LJI();
            numLJII = actionbarShowInfoLIZLLL.LJII();
            numLJIIIIZZ = actionbarShowInfoLIZLLL.LJIIIIZZ();
        } else {
            strLJI = null;
            numLJII = null;
            numLJIIIIZZ = null;
        }
        if (actionbarConf != null) {
            configName = actionbarConf.getConfigName();
        } else {
            configName = null;
        }
        if (actionbarShowInfoLIZLLL != null) {
            id = actionbarShowInfoLIZLLL.getId();
            strLJIIJJI = actionbarShowInfoLIZLLL.LJIIJJI();
            strLJIILJJIL = actionbarShowInfoLIZLLL.LJIILJJIL();
        } else {
            id = null;
            strLJIIJJI = null;
            strLJIILJJIL = null;
        }
        String strLJIIL = actionbarButtonConf.LJIIL();
        if (actionbarShowInfoLIZLLL != null) {
            strLJIILL = actionbarShowInfoLIZLLL.LJIILL();
            strLJIILLIIL = actionbarShowInfoLIZLLL.LJIILLIIL();
            strLIZJ = actionbarShowInfoLIZLLL.LIZJ();
            strLIZLLL = actionbarShowInfoLIZLLL.LIZLLL();
            strLJIJ = actionbarShowInfoLIZLLL.LJIJ();
            strLJFF = actionbarShowInfoLIZLLL.LJFF();
            strLJIIZILJ = actionbarShowInfoLIZLLL.LJIIZILJ();
            strLJ = actionbarShowInfoLIZLLL.LJ();
        } else {
            strLJIILL = null;
            strLJIILLIIL = null;
            strLIZJ = null;
            strLIZLLL = null;
            strLJIJ = null;
            strLJFF = null;
            strLJIIZILJ = null;
            strLJ = null;
        }
        Integer numLIZIZ = actionbarButtonConf.LIZIZ();
        if (actionbarShowInfoLIZLLL != null) {
            listLJIILIIL2 = actionbarShowInfoLIZLLL.LJIILIIL();
        }
        if (C1748690vUu.LIZIZ(listLJIILIIL2)) {
            if (actionbarShowInfoLIZLLL != null && (listLJIILIIL = actionbarShowInfoLIZLLL.LJIILIIL()) != null) {
                listListOf = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILIIL, 10));
                Iterator it = listLJIILIIL.iterator();
                while (it.hasNext()) {
                    listListOf.add(((ActionbarResourceConfigs) it.next()).LIZ());
                }
            } else {
                listListOf = 0;
            }
        } else {
            if (actionbarShowInfoLIZLLL != null) {
                mapLJIIL = actionbarShowInfoLIZLLL.LJIIL();
            } else {
                mapLJIIL = null;
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(mapLJIIL);
        }
        DynamicBtn dynamicBtnLJ = actionbarButtonConf.LJ();
        if (dynamicBtnLJ != null) {
            mapLIZIZ = dynamicBtnLJ.LIZIZ();
        } else {
            mapLIZIZ = null;
        }
        return new C1721850unc(numLJIILIIL4, id2, strLIZIZ, fLJIIJ, strLJI, numLJII, numLJIIIIZZ, id, configName, strLJIIJJI, strLJIILJJIL, strLJIIL, numLIZIZ, strLJIILL, strLJIILLIIL, strLIZJ, strLIZLLL, strLJIJ, strLJFF, strLJIIZILJ, strLJ, listListOf, mapLIZIZ, actionbarButtonConf.LJII(), actionbarButtonConf, 128);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<ActionbarShowInfo> LIZIZ(String str, List<ActionbarShowInfo> list, Function1<? super ActionbarShowInfo, Boolean> function1) {
        List<String> list2;
        List list3;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C1720070ukk c1720070ukk = this.LJ;
            if (c1720070ukk == null || (list2 = c1720070ukk.LJ) == null || !CollectionsKt___CollectionsKt.contains(list2, str) || (list3 = (List) ((LinkedHashMap) this.LIZLLL).get(str)) == null || !list3.contains(Integer.valueOf(list.indexOf(obj)))) {
                if (function1.invoke(obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static final boolean LJ(ActionbarButtonConf actionbarButtonConf, ActionbarNetConfig actionbarNetConfig, ActionbarShowInfo actionbarShowInfo) {
        Integer numLJIILIIL;
        Integer numLJIILIIL2;
        Integer numLJIILIIL3;
        Map<String, String> mapLJIIL;
        ActionbarResourceConfigs actionbarResourceConfigs;
        if (actionbarShowInfo == null || !actionbarShowInfo.LJIJI()) {
            return false;
        }
        Integer numLJIILIIL4 = actionbarButtonConf.LJIILIIL();
        if ((numLJIILIIL4 == null || numLJIILIIL4.intValue() != 24) && (((numLJIILIIL = actionbarButtonConf.LJIILIIL()) == null || numLJIILIIL.intValue() != 28) && (((numLJIILIIL2 = actionbarButtonConf.LJIILIIL()) == null || numLJIILIIL2.intValue() != 29) && ((numLJIILIIL3 = actionbarButtonConf.LJIILIIL()) == null || numLJIILIIL3.intValue() != 33)))) {
            return true;
        }
        List<ActionbarResourceConfigs> listLJIILIIL = actionbarShowInfo.LJIILIIL();
        if (listLJIILIIL == null || (actionbarResourceConfigs = (ActionbarResourceConfigs) CollectionsKt___CollectionsKt.getOrNull(listLJIILIIL, 0)) == null || (mapLJIIL = actionbarResourceConfigs.LIZ()) == null) {
            mapLJIIL = actionbarShowInfo.LJIIL();
        }
        String strLIZ = C1723700uqb.LIZ(actionbarNetConfig.LIZ, mapLJIIL);
        boolean zLIZIZ = SupportSchemaUtils.LIZIZ(strLIZ, new C1726000uuJ(actionbarNetConfig.LIZ, null, 2));
        if (!zLIZIZ) {
            IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(actionbarButtonConf.getId());
            sb.append('-');
            sb.append(actionbarShowInfo.LJI());
            sb.append(" fail,because schema is not support:");
            sb.append(strLIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        return zLIZIZ;
    }

    public final ActionbarShowInfo LIZLLL(String str, Integer num, List<ActionbarShowInfo> list, Function1<? super ActionbarShowInfo, Boolean> function1) {
        boolean z;
        ActionbarShowInfo actionbarShowInfo;
        List<String> list2;
        List list3;
        List list4;
        int iIntValue;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (list.size() == 1) {
            if (function1.invoke(list.get(0)).booleanValue()) {
                return list.get(0);
            }
        } else if (list.size() > 1) {
            C1720070ukk c1720070ukk = this.LJ;
            if (c1720070ukk != null && c1720070ukk.LIZJ && str != null && str.length() != 0 && (list4 = (List) ((LinkedHashMap) this.LIZLLL).get(str)) != null) {
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.lastOrNull(list4);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (function1.invoke(list.get(iIntValue)).booleanValue()) {
                    return list.get(iIntValue);
                }
            }
            List<ActionbarShowInfo> listLIZIZ = LIZIZ(str, list, function1);
            C1720070ukk c1720070ukk2 = this.LJ;
            if (c1720070ukk2 != null && (list2 = c1720070ukk2.LJ) != null && CollectionsKt___CollectionsKt.contains(list2, str) && ((ArrayList) listLIZIZ).isEmpty() && (list3 = (List) ((LinkedHashMap) this.LIZLLL).get(str)) != null) {
                int iIntValue2 = ((Number) CollectionsKt___CollectionsKt.last(list3)).intValue();
                list3.clear();
                list3.add(Integer.valueOf(iIntValue2));
                listLIZIZ = LIZIZ(str, list, function1);
                if (((ArrayList) listLIZIZ).isEmpty()) {
                    list3.clear();
                    listLIZIZ = LIZIZ(str, list, function1);
                }
            }
            if (num != null && num.intValue() != 0) {
                actionbarShowInfo = (ActionbarShowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ);
            } else {
                actionbarShowInfo = (ActionbarShowInfo) CollectionsKt___CollectionsKt.randomOrNull(listLIZIZ, Random.Default);
            }
            if (actionbarShowInfo != null && str != null && str.length() != 0) {
                int iIndexOf = list.indexOf(actionbarShowInfo);
                if (((LinkedHashMap) this.LIZLLL).get(str) == null) {
                    this.LIZLLL.put(str, new ArrayList());
                }
                List list5 = (List) ((LinkedHashMap) this.LIZLLL).get(str);
                if (list5 != null) {
                    list5.add(Integer.valueOf(iIndexOf));
                }
            }
            return actionbarShowInfo;
        }
        return null;
    }
}
