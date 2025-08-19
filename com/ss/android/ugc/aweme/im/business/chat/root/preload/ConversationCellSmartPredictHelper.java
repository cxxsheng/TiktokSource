package com.ss.android.ugc.aweme.im.business.chat.root.preload;

import X.C0FF8;
import X.C1222980hoz;
import X.C14EM;
import X.C14PT;
import X.C14TP;
import X.C1736950vBy;
import X.C1754620veT;
import X.C1860760yPf;
import X.C579310Mh4;
import X.InterfaceC2247951Cru;
import X.InterfaceC2247961Crv;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictCleanSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictSwitchThreadSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictTestTool;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.smartclient.ImSmartClientBusiness;
import com.ss.android.ugc.aweme.im.smartclient.ImSmartClientScene;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ConversationCellSmartPredictHelper {
    public static boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(229));
    public static final ConcurrentHashMap<String, Long> LIZJ = new ConcurrentHashMap<>();
    public static float LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static int LJII;
    public static int LJIIIIZZ;
    public static CoroutineScope LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Crt] */
    static {
        ?? r1 = new C14EM() { // from class: X.1Crt
            @Override // X.C14EM
            public final void LIZ(String tabId, C14EK otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                String str = otherTabChangeInfo.LIZJ;
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getAwemeMain().u0();
                if (Intrinsics.areEqual(str, "homepage_notification") && !Intrinsics.areEqual(tabId, otherTabChangeInfo.LIZJ)) {
                    if (ConvCellSmartPredictExp.LIZ()) {
                        IMModuleTag iMModuleTag = IMModuleTag.SMART_CLIENT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("exit msg tab registry handler hasRegistry: ");
                        sb.append(ConversationCellSmartPredictHelper.LIZ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (ConversationCellSmartPredictHelper.LIZ) {
                            platformAbility.getPitaya().LIZ((InterfaceC2247961Crv) ConversationCellSmartPredictHelper.LIZIZ.getValue(), ImSmartClientBusiness.CONVERSATION_CELL_CLICK_PREDICT.getBusinessName());
                            ConversationCellSmartPredictHelper.LIZ = false;
                        }
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJIL(ConversationCellSmartPredictHelper.LJ, "receive_result_count");
                        c1849320y7D.LJIL(ConversationCellSmartPredictHelper.LJFF, "more_threshold_count");
                        c1849320y7D.LJIL(ConversationCellSmartPredictHelper.LJI, "preload_count");
                        c1849320y7D.LJIL(ConversationCellSmartPredictHelper.LJII, "consume_preload_count");
                        c1849320y7D.LJIL(ConversationCellSmartPredictHelper.LJIIIIZZ, "pitaya_is_ready");
                        C1866710yZG.LJFF("conv_cell_click_smart_preload", c1849320y7D.builder());
                        CoroutineScope coroutineScope = ConversationCellSmartPredictHelper.LJIIIZ;
                        if (coroutineScope != null) {
                            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                        }
                        ConversationCellSmartPredictHelper.LJIIIZ = null;
                        ConversationCellSmartPredictHelper.LIZJ.clear();
                        ConversationCellSmartPredictHelper.LJ = 0;
                        ConversationCellSmartPredictHelper.LJFF = 0;
                        ConversationCellSmartPredictHelper.LJI = 0;
                        ConversationCellSmartPredictHelper.LJII = 0;
                        ConversationCellSmartPredictHelper.LIZLLL = 0.0f;
                        ConversationCellSmartPredictHelper.LJIIIIZZ = 0;
                    }
                    IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
                    Iterator it = ImPreloadHelper.LIZLLL().iterator();
                    while (it.hasNext()) {
                        ((AbstractC1712730uYu) it.next()).LIZJ();
                    }
                    ImPreloadHelper.LIZJ.clear();
                    ImPreloadHelper.LIZLLL.clear();
                    ImPreloadHelper.LJI.clear();
                    ImPreloadHelper.LJ.clear();
                    ((LinkedHashMap) C1715240ucx.LIZIZ).clear();
                    Map<String, ConcurrentHashSet<Integer>> map = C1715240ucx.LIZJ;
                    if (map != null) {
                        ((LinkedHashMap) map).clear();
                    }
                }
            }
        };
        if (ConvCellSmartPredictExp.LIZ()) {
            PlatformAbility.LIZIZ.getAwemeMain().f0(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.14TO] */
    public static void LIZIZ() {
        if (!ConvCellSmartPredictExp.LIZ()) {
            return;
        }
        if (PlatformAbility.LIZIZ.getPitaya().LIZJ((InterfaceC2247961Crv) LIZIZ.getValue())) {
            LJIIIIZZ = 1;
        }
        if (((Number) ConvCellSmartPredictCleanSetting.LIZ.getValue()).intValue() > 0) {
            if (LJIIIZ == null) {
                LJIIIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
            }
            CoroutineScope coroutineScope = LJIIIZ;
            if (coroutineScope != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ConversationCellSmartPredictHelper$registryHandler$1(null), 3, null);
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.SMART_CLIENT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click msg tab registry handler hasRegistry: ");
        sb.append(LIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ConvCellSmartPredictTestTool.LIZ.getClass();
        Lazy lazy = ConvCellSmartPredictTestTool.LIZJ;
        if (!((HashSet) lazy.getValue()).isEmpty()) {
            Iterator it = ((HashSet) lazy.getValue()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                IMModuleTag iMModuleTag2 = IMModuleTag.SMART_CLIENT;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("test preload cid: ");
                sb2.append(str);
                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                LIZLLL(str);
            }
        }
        if (!LIZ) {
            PlatformAbility.LIZIZ.getPitaya().LJ((InterfaceC2247961Crv) LIZIZ.getValue(), ImSmartClientBusiness.CONVERSATION_CELL_CLICK_PREDICT.getBusinessName(), new C14TP() { // from class: X.14TO
                @Override // X.C14TP
                public final void onMessage(JSONObject message) {
                    float fFloatValue;
                    float fFloatValue2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    IMModuleTag iMModuleTag3 = IMModuleTag.SMART_CLIENT;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("receive conv cell predict, result= ");
                    sb3.append(message);
                    sb3.append(", threshold = ");
                    sb3.append(ConvCellSmartPredictExp.LIZIZ());
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    C1140270ffa c1140270ffa = (C1140270ffa) GsonUtil.LJII(C1140270ffa.class, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message));
                    ConversationCellSmartPredictHelper.LJ++;
                    if (c1140270ffa != null && c1140270ffa.LIZ() != null) {
                        Float fLIZIZ = c1140270ffa.LIZIZ();
                        float fFloatValue3 = 0.0f;
                        if (fLIZIZ != null) {
                            fFloatValue = fLIZIZ.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        if (fFloatValue < ConvCellSmartPredictExp.LIZIZ()) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("predict < threshold conversation = ");
                            sb4.append(c1140270ffa.LIZ());
                            IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                            return;
                        }
                        ConcurrentHashMap<String, Long> concurrentHashMap = ConversationCellSmartPredictHelper.LIZJ;
                        if (concurrentHashMap.containsKey(c1140270ffa.LIZ())) {
                            String strLIZ = c1140270ffa.LIZ();
                            Intrinsics.checkNotNull(strLIZ);
                            if (!ConversationCellSmartPredictHelper.LIZ(strLIZ)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("has preload conversation = ");
                                sb5.append(c1140270ffa.LIZ());
                                IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb5), null);
                                return;
                            }
                        }
                        ConversationCellSmartPredictHelper.LJFF++;
                        if (concurrentHashMap.size() < ((C14PT) ConvCellSmartPredictExp.LIZIZ.getValue()).LIZLLL()) {
                            String strLIZ2 = c1140270ffa.LIZ();
                            Intrinsics.checkNotNull(strLIZ2);
                            ConversationCellSmartPredictHelper.LIZLLL(strLIZ2);
                            float f = ConversationCellSmartPredictHelper.LIZLLL;
                            Float fLIZIZ2 = c1140270ffa.LIZIZ();
                            if (fLIZIZ2 != null) {
                                fFloatValue3 = fLIZIZ2.floatValue();
                            }
                            ConversationCellSmartPredictHelper.LIZLLL = Math.max(f, fFloatValue3);
                            return;
                        }
                        Float fLIZIZ3 = c1140270ffa.LIZIZ();
                        if (fLIZIZ3 != null) {
                            fFloatValue2 = fLIZIZ3.floatValue();
                        } else {
                            fFloatValue2 = 0.0f;
                        }
                        if (fFloatValue2 <= ConversationCellSmartPredictHelper.LIZLLL) {
                            return;
                        }
                        String strLIZ3 = c1140270ffa.LIZ();
                        Intrinsics.checkNotNull(strLIZ3);
                        ConversationCellSmartPredictHelper.LIZLLL(strLIZ3);
                        float f2 = ConversationCellSmartPredictHelper.LIZLLL;
                        Float fLIZIZ4 = c1140270ffa.LIZIZ();
                        if (fLIZIZ4 != null) {
                            fFloatValue3 = fLIZIZ4.floatValue();
                        }
                        ConversationCellSmartPredictHelper.LIZLLL = Math.max(f2, fFloatValue3);
                        return;
                    }
                    IMLog2.LIZ(iMModuleTag3, "result parse null", null);
                }
            });
            LIZ = true;
        }
    }

    public static boolean LIZ(String cid) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(cid, "cid");
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZJ;
        if (concurrentHashMap.containsKey(cid)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = concurrentHashMap.get(cid);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis - jLongValue > ((C14PT) ConvCellSmartPredictExp.LIZIZ.getValue()).LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(C1860760yPf c1860760yPf) {
        JSONObject jSONObject;
        FragmentActivity fragmentActivity;
        if (c1860760yPf != null) {
            if (c1860760yPf.LIZ == ImSmartClientScene.MESSAGE_SCENE) {
                C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) topActivity;
                } else {
                    fragmentActivity = null;
                }
                c1736950vByLIZJ.getClass();
                Fragment fragmentLIZIZ = C1736950vBy.LIZIZ(fragmentActivity);
                if (fragmentLIZIZ != null && !fragmentLIZIZ.isVisible()) {
                    IMLog2.LJIIJ(IMModuleTag.SMART_CLIENT, "not can request because not in message fragment", null);
                    return;
                }
            }
            String str = c1860760yPf.LIZIZ;
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                return;
            }
            if (LIZJ.contains(str) && !LIZ(str)) {
                IMLog2.LJIIJ(IMModuleTag.SMART_CLIENT, "not can request because has preload", null);
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.SMART_CLIENT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("smartParams ");
            sb.append(c1860760yPf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InterfaceC2247951Cru pitaya = PlatformAbility.LIZIZ.getPitaya();
            InterfaceC2247961Crv interfaceC2247961Crv = (InterfaceC2247961Crv) LIZIZ.getValue();
            String businessName = ImSmartClientBusiness.CONVERSATION_CELL_CLICK_PREDICT.getBusinessName();
            if (c1860760yPf == null || (jSONObject = FormatExtensionKtKt.toJSONObject(c1860760yPf.LIZJ)) == null) {
                jSONObject = new JSONObject();
            }
            C1222980hoz c1222980hoz = new C1222980hoz(0);
            c1222980hoz.LIZLLL = 14;
            pitaya.LIZLLL(interfaceC2247961Crv, businessName, jSONObject, c1222980hoz, AFLambdaS399S0000000_41.get$arr$(36));
        }
    }

    public static void LIZLLL(final String str) {
        int i;
        if (!ConvCellSmartPredictExp.LIZ()) {
            return;
        }
        final long jLJ = C1754620veT.LJ(str);
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(jLJ);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "ConversationCellSmartPredictHelper-startPreload";
        final IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
        if (LIZ(str)) {
            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
            ImPreloadHelper.LIZ(str);
        }
        if (((Number) ConvCellSmartPredictSwitchThreadSetting.LIZ.getValue()).intValue() > 0) {
            ImThreadManager.LJFF().submit(new Runnable() { // from class: X.0uYs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    String str2 = str;
                    if (jLJ > 0) {
                        i2 = 0;
                    } else {
                        i2 = 3;
                    }
                    ImPreloadHelper.LIZIZ(new ChatEarlyPreloadParam(str2, i2, iMUserLJJ, 0L), PreloadScene.SMART_PREDICT);
                }
            });
        } else {
            if (jLJ > 0) {
                i = 0;
            } else {
                i = 3;
            }
            ImPreloadHelper.LIZIZ(new ChatEarlyPreloadParam(str, i, iMUserLJJ, 0L), PreloadScene.SMART_PREDICT);
        }
        LIZJ.put(str, Long.valueOf(System.currentTimeMillis()));
        LJI++;
        IMModuleTag iMModuleTag2 = IMModuleTag.SMART_CLIENT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预加载 cid: ");
        sb.append(str);
        sb.append(" fromUser ");
        sb.append(iMUserLJJ);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
    }
}
