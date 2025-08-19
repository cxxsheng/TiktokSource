package kotlin.jvm.internal;

import X.C1104670ekA;
import X.C1115450f1Y;
import X.C1115580f1l;
import X.C1134380fW5;
import X.C1135690fYC;
import X.InterfaceC1125360fHX;
import X.InterfaceC1137420faz;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility;
import com.bytedance.android.ug.legacy.material.model.MaterialSchemaConfigManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.scheduler.TaskDispatcher;
import com.bytedance.ug.sdk.luckycat.container.preload.LuckyCatPreLoadResult;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageAnchorManager;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetOperator;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class AFLambdaS438S0000000_25 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(22);
    public final int $t;

    public static AFLambdaS438S0000000_25 get$arr$(int i) {
        AFLambdaS438S0000000_25 aFLambdaS438S0000000_25 = (AFLambdaS438S0000000_25) arr$.get(i);
        if (aFLambdaS438S0000000_25 != null) {
            return aFLambdaS438S0000000_25;
        }
        arr$.compareAndSet(i, null, new AFLambdaS438S0000000_25(i));
        return (AFLambdaS438S0000000_25) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS438S0000000_25(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        SearchWidgetOperator.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        VideoTaskCacheImpl.LIZ.getClass();
        VideoTaskCacheImpl.LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        return Integer.valueOf(((C1104670ekA) obj2).LIZJ - ((C1104670ekA) obj).LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        AFLambdaS323S0000000_25.get$arr$(141);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        String preloadKey = (String) obj;
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
        LoadResourceAbility.LIZ.put(preloadKey, sceneStrategyData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        List list = (List) obj;
        List uiData = (List) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        list.addAll(uiData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        TaskDispatcher.LIZ(TaskDispatcher.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        TaskDispatcher.LIZ(TaskDispatcher.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        TaskDispatcher.LIZ(TaskDispatcher.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        String str;
        String enterFrom;
        ((Boolean) obj).booleanValue();
        DesktopRequestData desktopRequestData = (DesktopRequestData) obj2;
        String str2 = null;
        if (desktopRequestData != null) {
            str = desktopRequestData.LIZ;
            enterFrom = desktopRequestData.getEnterFrom();
            str2 = desktopRequestData.LIZJ;
        } else {
            str = null;
            enterFrom = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(enterFrom);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        LoadResourceAbility.LIZIZ.remove(strRelease);
        LoadResourceAbility.LIZ.remove(strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        FormatTextView formatTextView;
        View view = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        if (view instanceof FormatTextView) {
            formatTextView = (FormatTextView) view;
        } else {
            formatTextView = null;
        }
        C1135690fYC.LJFF(formatTextView, new C1134380fW5(String.valueOf(fFloatValue), null, 20, "#FFFFFFFF", null, Boolean.TRUE, null, null, null, null, null, null, null, true, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Iterator<InterfaceC1137420faz> it = TaskDataModel.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ("COLD_START", AFLambdaS383S0000000_25.get$arr$(220));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success: ");
        sb.append(zBooleanValue);
        sb.append(" , code : ");
        sb.append((LuckyCatPreLoadResult) obj2);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        JSONObject json = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            if (json.has("positions")) {
                TaskPageAnchorManager taskPageAnchorManager = TaskPageAnchorManager.LIZ;
                EventCenter.enqueueEvent(new Event("scroll_to", System.currentTimeMillis(), new DefaultXReadableMapImpl(json)));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendTaskPageAnchorEvent, event is ");
                sb.append(json);
                ALog.i("TaskPageAnchorManager", StringBuilderCache.release(sb));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.TaskPageAnchorManager$onClickView$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TaskPageAnchorManager", "has Exception");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.AFLambdaS438S0000000_25 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r5 = r8
            X.0elb r7 = (X.C1105560elb) r7
            java.lang.String r5 = (java.lang.String) r5
            r2 = 0
            if (r7 == 0) goto L16
            java.util.List r0 = r7.LJ()     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L16
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L47
            if (r0 != 0) goto L18
        L16:
            java.lang.String r0 = ""
        L18:
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L47
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "followType"
            java.lang.String r1 = com.bytedance.ies.bullet.service.router.RouterServiceKt.getQueryParameterSafely(r1, r0)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "serial_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L66
            com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService r0 = com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl.LJJIJLIJ()     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L66
            X.0elS r1 = new X.0elS     // Catch: java.lang.Exception -> L47
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L47
            r3 = 0
            java.lang.String r4 = ""
            r8 = 96
            r6 = r3
            r7 = r3
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L47
            r0.onCoinFollowTaskSuccess(r1)     // Catch: java.lang.Exception -> L47
            goto L66
        L47:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pro17.cam.ta.FollowTask$schemaCallback$1"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "schemaCallback parse exception: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1105550ela.LIZ(r0)
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS438S0000000_25.invoke$16(kotlin.jvm.internal.AFLambdaS438S0000000_25, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        Object objCreateFailure;
        InterfaceC1125360fHX interfaceC1125360fHXLLZLLIL;
        String str = (String) obj;
        String jumpReason = (String) obj2;
        Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
        try {
            IGameCPService gameCPService = GameCPManager.getGameCPService();
            if (gameCPService == null || (interfaceC1125360fHXLLZLLIL = gameCPService.LLZLLIL()) == null || (objCreateFailure = interfaceC1125360fHXLLZLLIL.LJIILIIL(str, jumpReason)) == null) {
                objCreateFailure = new LinkedHashMap();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.GameCenterRouteCertDataUtil$downloadRouteOutCertDataCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new LinkedHashMap();
        }
        return (Map) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS438S0000000_25 aFLambdaS438S0000000_25, Object obj, Object obj2) {
        List<C1115580f1l> mutableList;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1115450f1Y c1115450f1Y = (C1115450f1Y) obj2;
        int i = 0;
        MaterialSchemaConfigManager.LJ.set(false);
        if (zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestNetwork SUCCESS. data:{");
            sb.append(c1115450f1Y);
            sb.append('}');
            CrashlyticsWrapper.log(3, "MaterialSchemaConfigManager", StringBuilderCache.release(sb));
            MaterialSchemaConfigManager.LIZ = c1115450f1Y;
        } else {
            CrashlyticsWrapper.log(5, "MaterialSchemaConfigManager", "requestNetwork FAILED");
        }
        synchronized (MaterialSchemaConfigManager.LIZJ) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) MaterialSchemaConfigManager.LIZIZ);
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                Runnable runnable = ((C1115580f1l) it.next()).LJFF;
                if (runnable != null) {
                    QmiHandler.removeCallbacks2(MaterialSchemaConfigManager.LJFF, runnable);
                }
            }
            ((ArrayList) MaterialSchemaConfigManager.LIZIZ).clear();
        }
        if (!zBooleanValue) {
            i = -104;
        }
        for (C1115580f1l c1115580f1l : mutableList) {
            if (c1115450f1Y == null) {
                C1115450f1Y c1115450f1Y2 = MaterialSchemaConfigManager.LIZ;
                MaterialSchemaConfigManager.LIZ(c1115580f1l.LIZIZ, i, null, 12);
            } else {
                c1115580f1l.LIZJ.LIZ(c1115450f1Y);
                C1115450f1Y c1115450f1Y3 = MaterialSchemaConfigManager.LIZ;
                MaterialSchemaConfigManager.LIZ(c1115580f1l.LIZIZ, i, c1115450f1Y, 8);
            }
        }
        return Unit.INSTANCE;
    }
}
