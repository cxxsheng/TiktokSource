package com.ss.android.ugc.campaign.coin.task.digg;

import X.C1039703vE;
import X.C1102600egp;
import X.C1102690egy;
import X.C1102700egz;
import X.C1102710eh0;
import X.C1102720eh1;
import X.C1102730eh2;
import X.C1107970epU;
import X.InterfaceC1106530enA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.coin.manager.Server;
import com.ss.android.ugc.campaign.coin.task.common.CantRetryException;
import com.ss.android.ugc.campaign.coin.task.common.NoReqParamException;
import com.ss.android.ugc.campaign.coin.task.common.ServerReadTaskFailedException;
import com.ss.android.ugc.campaign.coin.task.common.ShareTaskFailCode;
import com.ss.android.ugc.campaign.coin.task.common.UnexpectedStatusCodeException;
import com.ss.android.ugc.campaign.coin.task.common.UserNotLoginException;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class CoinCollectFriendDiggTaskConnector {
    public static volatile C1102690egy LIZJ;
    public static final Companion LIZ = new Companion();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final CopyOnWriteArrayList<Function1<C1102690egy, Unit>> LIZLLL = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<Function1<Exception, Unit>> LJ = new CopyOnWriteArrayList<>();

    public final void LIZIZ(C1102600egp c1102600egp, Function1<? super C1102690egy, Unit> onSuccess, boolean z, Function1<? super Exception, Unit> onFailed) {
        String str;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String str2 = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
            onFailed.invoke(new UserNotLoginException());
            CampaignLogger.INSTANCE.w("CoinCollectFriendDiggTaskConnector", "getFriendDiggPanel: not login");
            return;
        }
        Companion companion = LIZ;
        if (c1102600egp != null) {
            str = c1102600egp.LIZ;
            str2 = c1102600egp.LIZIZ;
        } else {
            str = null;
        }
        companion.getClass();
        Companion.LIZ(str, str2, true, z, onSuccess, onFailed);
    }

    public final void LIZ(C1102600egp c1102600egp, Function1<? super C1102690egy, Unit> onSuccess, boolean z, Function1<? super Exception, Unit> onFailed) {
        boolean z2;
        String str;
        C1102730eh2 c1102730eh2LIZIZ;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            onFailed.invoke(new UserNotLoginException());
            CampaignLogger.INSTANCE.w("CoinCollectFriendDiggTaskConnector", "getBottomBarFriendDigg: not login");
            return;
        }
        try {
            Server.CoinApi coinApi = Server.LIZ;
            if (c1102600egp != null) {
                str = c1102600egp.LIZ;
            } else {
                str = null;
            }
            C1102710eh0 c1102710eh0 = coinApi.getBottomBarInfo(str).get();
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getBottomBarFriendDigg: ");
            sb2.append(c1102710eh0);
            campaignLogger2.d("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb2));
            C1102720eh1 c1102720eh1LIZIZ = c1102710eh0.LIZIZ();
            if (c1102720eh1LIZIZ != null && c1102720eh1LIZIZ.LIZIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getBottomBarFriendDigg: needRetry = ");
                sb3.append(c1102710eh0);
                sb3.append(", canRetry = ");
                sb3.append(z);
                campaignLogger2.w("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb3));
                if (z) {
                    LIZ(c1102600egp, onSuccess, false, onFailed);
                    return;
                } else {
                    onFailed.invoke(new CantRetryException());
                    return;
                }
            }
            Integer numLIZJ = c1102710eh0.LIZJ();
            if (numLIZJ != null && numLIZJ.intValue() == 0) {
                C1102700egz c1102700egzLIZ = c1102710eh0.LIZ();
                if (c1102700egzLIZ != null) {
                    C1102690egy c1102690egyLIZ = c1102700egzLIZ.LIZ();
                    if (c1102690egyLIZ != null && (c1102730eh2LIZIZ = c1102690egyLIZ.LIZIZ()) != null && Intrinsics.areEqual(c1102730eh2LIZIZ.LJ(), Boolean.TRUE)) {
                        onSuccess.invoke(c1102690egyLIZ);
                        return;
                    } else {
                        onSuccess.invoke(null);
                        return;
                    }
                }
                return;
            }
            int code = ShareTaskFailCode.SERVER_READ_TASK_FAILED.getCode();
            if (numLIZJ != null && numLIZJ.intValue() == code) {
                onFailed.invoke(new ServerReadTaskFailedException());
            } else {
                onFailed.invoke(new UnexpectedStatusCodeException(c1102710eh0.LIZJ()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.dig1.coi5", "gbotbarfri1dig", "java/lang/Exception", ProfileManager.VERSION);
            onFailed.invoke(e);
            CampaignLogger.INSTANCE.e("CoinCollectFriendDiggTaskConnector", "getBottomBarFriendDigg: throw = " + e);
        }
    }

    public static final class Companion {
        public static void LIZIZ(String str, String str2, Function1 function1, Function1 function12, boolean z) throws ExecutionException, InterruptedException {
            C1107970epU c1107970epULIZJ;
            try {
                C1102710eh0 c1102710eh0 = Server.LIZ.getTaskDetailPanel(str, str2, "android").get();
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFriendDiggPanelInner: ");
                sb.append(c1102710eh0);
                campaignLogger.d("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb));
                C1102720eh1 c1102720eh1LIZIZ = c1102710eh0.LIZIZ();
                if (c1102720eh1LIZIZ != null && c1102720eh1LIZIZ.LIZIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getFriendDiggPanelInner: needRetry = ");
                    sb2.append(c1102710eh0);
                    sb2.append(", canRetry = ");
                    sb2.append(z);
                    campaignLogger.w("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb2));
                    if (z) {
                        LIZIZ(str, str2, function1, function12, z);
                        return;
                    } else {
                        function12.invoke(new CantRetryException());
                        return;
                    }
                }
                Integer numLIZJ = c1102710eh0.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 0) {
                    C1102700egz c1102700egzLIZ = c1102710eh0.LIZ();
                    if (c1102700egzLIZ != null) {
                        C1102690egy c1102690egyLIZ = c1102700egzLIZ.LIZ();
                        if (c1102690egyLIZ != null && (c1107970epULIZJ = c1102690egyLIZ.LIZJ()) != null && Intrinsics.areEqual(c1107970epULIZJ.LIZJ(), Boolean.TRUE)) {
                            function1.invoke(c1102690egyLIZ);
                            return;
                        } else {
                            function1.invoke(null);
                            return;
                        }
                    }
                    return;
                }
                int code = ShareTaskFailCode.REQ_PARAM_WRONG.getCode();
                if (numLIZJ != null && numLIZJ.intValue() == code) {
                    function12.invoke(new NoReqParamException());
                } else {
                    function12.invoke(new UnexpectedStatusCodeException(c1102710eh0.LIZJ()));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.dig1.coi15", "gfri1digpaninn", "java/lang/Exception", ProfileManager.VERSION);
                function12.invoke(e);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getFriendDiggPanelInner: throw = ");
                sb3.append(e);
                campaignLogger2.e("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb3));
            }
        }

        public static void LIZ(String str, String str2, boolean z, boolean z2, Function1 onSuccess, Function1 onFailed) {
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailed, "onFailed");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFriendDiggPanel, needRequest=");
            sb.append(z);
            sb.append(", friendDiggTask=");
            sb.append(CoinCollectFriendDiggTaskConnector.LIZJ);
            campaignLogger.d("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb));
            AtomicBoolean atomicBoolean = CoinCollectFriendDiggTaskConnector.LIZIZ;
            if (atomicBoolean.get() && !z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getFriendDiggPanel: hasRequest ");
                sb2.append(atomicBoolean);
                campaignLogger.d("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb2));
                C1102690egy c1102690egy = CoinCollectFriendDiggTaskConnector.LIZJ;
                if (c1102690egy != null) {
                    onSuccess.invoke(c1102690egy);
                    campaignLogger.d("CoinCollectFriendDiggTaskConnector", "getFriendDiggPanel: get lastData");
                    return;
                } else {
                    CoinCollectFriendDiggTaskConnector.LIZLLL.add(onSuccess);
                    CoinCollectFriendDiggTaskConnector.LJ.add(onFailed);
                    campaignLogger.d("CoinCollectFriendDiggTaskConnector", "getFriendDiggPanel: wait for resp");
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFriendDiggPanel: hasRequest ");
            sb3.append(atomicBoolean);
            campaignLogger.d("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb3));
            atomicBoolean.set(true);
            CoinCollectFriendDiggTaskConnector.LIZLLL.add(onSuccess);
            CoinCollectFriendDiggTaskConnector.LJ.add(onFailed);
            LIZIZ(str, str2, AFLambdaS383S0000000_25.get$arr$(608), AFLambdaS383S0000000_25.get$arr$(609), z2);
        }
    }
}
