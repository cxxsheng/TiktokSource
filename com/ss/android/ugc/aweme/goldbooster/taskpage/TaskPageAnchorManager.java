package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C1030560cod;
import X.C1122690fDE;
import X.C1138290fcO;
import X.C1146650fps;
import X.C1146680fpv;
import X.C779860Ubl;
import X.InterfaceC1128600fMl;
import X.InterfaceC1131980fSD;
import android.text.TextUtils;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BubbleInfo;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardCallback;
import com.ss.android.ugc.aweme.goldbooster.entrance.task.DowngradeEntranceTaskManager;
import com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.pendant_bubble_tips.PendantBubbleTipsManager;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class TaskPageAnchorManager implements InterfaceC1131980fSD {
    public static final TaskPageAnchorManager LIZ = new TaskPageAnchorManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(306));
    public static final int LIZJ = ScreenUtils.getScreenWidth(UGFileUtilsKt.getContext());
    public static final int LIZLLL = ScreenUtils.getScreenHeight(UGFileUtilsKt.getContext());
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(305));

    @Override // X.InterfaceC1131980fSD
    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFrom = ");
        sb.append(str);
        ALog.i("TaskPageAnchorManager", StringBuilderCache.release(sb));
        ITaskPage taskPage = GoldBoosterDowngradeImpl.LIZ().getTaskPage();
        if (taskPage != null && taskPage.isExistTaskPageInstance()) {
            LJI(str, null, ((C1138290fcO) LIZIZ.getValue()).LIZ(str), AFLambdaS438S0000000_25.get$arr$(11));
        } else {
            ALog.i("TaskPageAnchorManager", "isExistTaskPageInstance is false");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.String] */
    public static String LJ(String schema, String str) {
        T tRelease;
        String str2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        ALog.i("TaskPageAnchorManager", "anchorWithSchema");
        Lazy lazy = LIZIZ;
        JSONObject jSONObjectLIZ = ((C1138290fcO) lazy.getValue()).LIZ(str);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1138290fcO c1138290fcO = (C1138290fcO) lazy.getValue();
        c1138290fcO.getClass();
        if (Intrinsics.areEqual(str, "entrance")) {
            IHomePageDLiteTabService iHomePageDLiteTabServiceLIZ = HomePageDLiteTabServiceDummy.LIZ();
            if (iHomePageDLiteTabServiceLIZ != null && !iHomePageDLiteTabServiceLIZ.isLuckyBagRightFirstEntrance()) {
                str2 = "bottom";
            } else {
                str2 = "top";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("&mobile_entrance=entrance&mobile_entrance_position=");
            sb.append(str2);
            tRelease = StringBuilderCache.release(sb);
        } else if (str != null && c1138290fcO.LIZ.contains(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(schema);
            sb2.append("&mobile_entrance=pendant&mobile_entrance_position=");
            sb2.append(str);
            tRelease = StringBuilderCache.release(sb2);
        } else {
            tRelease = schema;
        }
        objectRef.element = tRelease;
        LJI(str, schema, jSONObjectLIZ, new ALambdaS962S0100000_25(objectRef, (Ref.ObjectRef<String>) 9));
        String str3 = (String) objectRef.element;
        int i = LIZJ;
        int i2 = LIZLLL;
        int iMin = Math.min(i, i2);
        double dMax = Math.max(i, i2) / UGFileUtilsKt.getContext().getResources().getDisplayMetrics().ydpi;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str3);
        sb3.append("&x_inch=");
        sb3.append(iMin / UGFileUtilsKt.getContext().getResources().getDisplayMetrics().xdpi);
        String strRelease = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("&y_inch=");
        sb4.append(dMax);
        ?? Release = StringBuilderCache.release(sb4);
        objectRef.element = Release;
        ?? LIZ2 = C1122690fDE.LIZIZ.LIZ(Release, str);
        objectRef.element = LIZ2;
        return LIZ2;
    }

    public static String LJFF(Integer num, String str, String str2) {
        if (str2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("&scroll_to=");
            sb.append(str2);
            str = StringBuilderCache.release(sb);
        }
        if (num != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("&targetPosition=");
            sb2.append(num);
            str = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("appendScrollParam, schema is ");
        sb3.append(str);
        ALog.i("TaskPageAnchorManager", StringBuilderCache.release(sb3));
        return str;
    }

    public static void LJI(String str, String str2, JSONObject jSONObject, Function2 function2) throws JSONException {
        JSONObject jSONObject2;
        String taskKey;
        String text;
        C1146650fps c1146650fpsLIZ;
        BubbleInfo bubbleInfoLIZ;
        C1146650fps c1146650fpsLIZ2;
        BubbleInfo bubbleInfoLIZ2;
        Integer position;
        C1146650fps c1146650fpsLIZ3;
        BubbleInfo bubbleInfoLIZ3;
        String strLIZ;
        if (((IDyliteAssistantService) LJ.getValue()).anchorBySelf(str, str2, jSONObject, function2)) {
            ALog.i("TaskPageAnchorManager", "assistantService anchorBySelf is called.");
            return;
        }
        if (PendantBubbleTipsManager.LJFF) {
            return;
        }
        IEntranceTaskManager iEntranceTaskManagerLIZ = DowngradeEntranceTaskManager.LIZ();
        int iIntValue = 1;
        if (iEntranceTaskManagerLIZ != null && iEntranceTaskManagerLIZ.anchorBySelf(str, str2, jSONObject, function2)) {
            return;
        }
        InterfaceC1128600fMl interfaceC1128600fMl = (InterfaceC1128600fMl) GoldPendantService.INSTANCE.query(InterfaceC1128600fMl.class);
        if (interfaceC1128600fMl != null && interfaceC1128600fMl.anchorBySelf(str, str2, jSONObject, function2)) {
            return;
        }
        String strConcat = null;
        if (!Intrinsics.areEqual(str, "entrance")) {
            if (Intrinsics.areEqual("main_float_pendant", str)) {
                Aweme aweme = FeedTaskCardCallback.j;
                if (aweme != null) {
                    strLIZ = C1030560cod.LIZ(aweme);
                } else {
                    strLIZ = null;
                }
                if (!TextUtils.equals("luckycat_tv_live_card", strLIZ)) {
                    return;
                }
            } else {
                return;
            }
        }
        if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
            jSONObject2 = DowngradeFeedTaskGuideService.LIZ().getAnchorJSONObject();
            if (jSONObject2 == null) {
                return;
            }
        } else if (FeedTaskGuideCardManager.LJIIL) {
            jSONObject2 = new JSONObject();
            C1146680fpv c1146680fpv = FeedTaskGuideCardManager.LJIIJJI;
            if (c1146680fpv != null && (c1146650fpsLIZ3 = c1146680fpv.LIZ()) != null && (bubbleInfoLIZ3 = c1146650fpsLIZ3.LIZ()) != null) {
                taskKey = bubbleInfoLIZ3.getTaskKey();
            } else {
                taskKey = null;
            }
            jSONObject2.put("positions", taskKey);
            C1146680fpv c1146680fpv2 = FeedTaskGuideCardManager.LJIIJJI;
            if (c1146680fpv2 != null && (c1146650fpsLIZ2 = c1146680fpv2.LIZ()) != null && (bubbleInfoLIZ2 = c1146650fpsLIZ2.LIZ()) != null && (position = bubbleInfoLIZ2.getPosition()) != null) {
                iIntValue = position.intValue();
            }
            jSONObject2.put("targetPosition", iIntValue);
            C1146680fpv c1146680fpv3 = FeedTaskGuideCardManager.LJIIJJI;
            if (c1146680fpv3 != null && (c1146650fpsLIZ = c1146680fpv3.LIZ()) != null && (bubbleInfoLIZ = c1146650fpsLIZ.LIZ()) != null) {
                text = bubbleInfoLIZ.getText();
            } else {
                text = null;
            }
            jSONObject2.put("scrollText", text);
            jSONObject2.put("is_feed_redirect", false);
        } else {
            return;
        }
        try {
            if (jSONObject2.has("scrollText")) {
                if (str2 == null) {
                    str2 = null;
                } else {
                    str2 = str2 + "&scroll_text=" + jSONObject2.get("scrollText");
                }
            }
            if (jSONObject2.has("is_feed_redirect")) {
                if (Intrinsics.areEqual(jSONObject2.get("is_feed_redirect"), Boolean.FALSE)) {
                    if (str2 != null) {
                        strConcat = str2.concat("&is_feed_redirect=0");
                    }
                } else if (str2 != null) {
                    strConcat = str2.concat("&is_feed_redirect=1");
                }
                str2 = strConcat;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.tas25", "ancpfluc1bag", "java/lang/Throwable", ProfileManager.VERSION);
            C779860Ubl.LIZIZ("TaskPageAnchorManager", "anchorParamsFromLuckyBag e:" + th.getMessage());
        }
        function2.invoke(str2, jSONObject2);
    }
}
