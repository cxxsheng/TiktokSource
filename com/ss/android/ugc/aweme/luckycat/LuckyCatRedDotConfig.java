package com.ss.android.ugc.aweme.luckycat;

import X.C1139240fdv;
import X.C1143870flO;
import X.C1143880flP;
import X.C1143890flQ;
import X.C1143920flT;
import X.C779860Ubl;
import X.InterfaceC1159620gAn;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster.entrance.task.DowngradeEntranceTaskManager;
import com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatRedDotConfig implements InterfaceC1159620gAn {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(352));

    @Override // X.InterfaceC1159620gAn
    public final void LIZ() {
    }

    @Override // X.InterfaceC1159620gAn
    public final void LIZIZ(String str, JSONObject jSONObject) {
        long jElapsedRealtime;
        if (jSONObject != null) {
            C1143880flP c1143880flP = new C1143880flP();
            c1143880flP.LIZ = jSONObject.optLong("next_time") * 1000;
            c1143880flP.LIZIZ = jSONObject.optBoolean("is_signed");
            c1143880flP.LIZJ = jSONObject.optInt("sign_times");
            c1143880flP.LIZLLL = jSONObject.optLong("cur_time") * 1000;
            c1143880flP.LJFF = jSONObject.optString("sign_toast_text");
            c1143880flP.LJI = jSONObject.optInt("sign_toast_max_show_time");
            try {
                String strOptString = jSONObject.optString("lucky_pack_pendant_info", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                c1143880flP.LJII = (C1143920flT) JsonParseUtils.LIZJ(strOptString, C1143920flT.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sig1.use46", "ext", "java/lang/Throwable", ProfileManager.VERSION);
                c1143880flP.LJII = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task info change error:");
                sb.append(th.getMessage());
                C779860Ubl.LIZJ("UserSignState", StringBuilderCache.release(sb));
            }
            c1143880flP.LJ = SystemClock.elapsedRealtime();
            int i = C1143890flQ.LIZ;
            int i2 = c1143880flP.LJI;
            if (C1143890flQ.LIZ != i2) {
                C1143890flQ.LIZ = i2;
                C1143870flO.LIZ().LIZJ("sign_toast_max_show_times", i2);
            }
            if (AccountProxyService.userService().isLogin()) {
                if (((IDyliteAssistantService) this.LIZ.getValue()).isShowingAssistantTips()) {
                    C779860Ubl.LIZJ("LuckyCatRedDotConfig", "isShowingAssistantTips.");
                    return;
                }
                C1143920flT c1143920flT = c1143880flP.LJII;
                if (c1143920flT != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("命中福袋促活实验 scene:");
                    sb2.append(str);
                    C779860Ubl.LIZJ("LuckyCatRedDotConfig", StringBuilderCache.release(sb2));
                    IEntranceTaskManager iEntranceTaskManagerLIZ = DowngradeEntranceTaskManager.LIZ();
                    if (iEntranceTaskManagerLIZ != null) {
                        iEntranceTaskManagerLIZ.updateTask(c1143920flT, str);
                        return;
                    }
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("福袋原有更新逻辑 scene:");
                sb3.append(str);
                C779860Ubl.LIZJ("LuckyCatRedDotConfig", StringBuilderCache.release(sb3));
                if (C1143890flQ.LIZLLL) {
                    return;
                }
                if (!c1143880flP.LIZIZ && !TextUtils.isEmpty(c1143880flP.LJFF)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(new Date(jCurrentTimeMillis));
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTime(new Date(C1143890flQ.LIZJ));
                    if ((calendar2.get(1) != calendar.get(1) || calendar2.get(2) != calendar.get(2) || calendar2.get(5) != calendar.get(5)) && C1143890flQ.LIZIZ <= C1143890flQ.LIZ && !TextUtils.isEmpty(c1143880flP.LJFF)) {
                        C1143890flQ.LIZLLL = true;
                        C1143890flQ.LIZIZ++;
                        C1143870flO.LIZ().LIZJ("sign_toast_show_times", C1143890flQ.LIZIZ);
                        C1143890flQ.LIZJ = System.currentTimeMillis();
                        C1143870flO c1143870flOLIZ = C1143870flO.LIZ();
                        long j = C1143890flQ.LIZJ;
                        SharedPreferences.Editor editorEdit = c1143870flOLIZ.LIZ.edit();
                        editorEdit.putLong("sign_toast_pre_show_time", j);
                        editorEdit.apply();
                        OperateLevel.Companion.getClass();
                        ExtKt.LIZJ(OperateLevel.LIZLLL).operate(new TipsData(new ALambdaS909S0100000_25(c1143880flP, 138)));
                        return;
                    }
                }
                long j2 = c1143880flP.LIZ;
                long j3 = c1143880flP.LIZLLL;
                if (j3 <= 0) {
                    jElapsedRealtime = 0;
                } else {
                    jElapsedRealtime = (SystemClock.elapsedRealtime() - c1143880flP.LJ) + j3;
                }
                if (j2 - jElapsedRealtime <= 0 && !C1139240fdv.LIZ()) {
                    OperateLevel.Companion.getClass();
                    ExtKt.LIZJ(OperateLevel.LJ).operate(new TipsData(AFLambdaS383S0000000_25.get$arr$(434)));
                    return;
                }
                return;
            }
        }
        IOperator.Companion companion = IOperator.Companion;
        OperateLevel.Companion.getClass();
        companion.from(OperateLevel.LIZJ).recoverDefault(EntranceComponents.Tips);
    }
}
