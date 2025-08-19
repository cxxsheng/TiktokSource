package com.ss.android.ugc.aweme.tools.infini.cutsame.helper;

import X.C1776250wDM;
import X.C1G59;
import X.InterfaceC1378100lrB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS0S0210101_16;
import kotlin.jvm.internal.ALambdaS0S2201100_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class InfiniCutSameMonitorHelper implements InterfaceC1378100lrB {
    public final CreationData LIZ;
    public final String LIZIZ;

    public InfiniCutSameMonitorHelper(CreationData model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        int iLJLJI = CreationReviewerExtKt.LJLJI(model);
        if (iLJLJI != 2) {
            if (iLJLJI != 3) {
                str = "";
            } else {
                str = "smart_mv";
            }
        } else {
            str = "smart_video";
        }
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC1378100lrB
    public final void LIZ(long j, Long l, float f, boolean z) {
        long jLongValue;
        if (j < 0) {
            return;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("serviceName=cut_same_template_loading_success_rate, scene=");
        sb.append(this.LIZIZ);
        sb.append(", templateId=");
        sb.append(l);
        sb.append(", duration=");
        sb.append(j);
        C1G59.LIZLLL(c1776250wDM, "CutSameAccessMonitor", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZIZ);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            jSONObject.put("template_id", jLongValue);
            jSONObject.put("duration", j);
            TerminalMonitor.monitorStatusRate("cut_same_template_loading_success_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cut1.h.inf26", "temloasumo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CreativeMonitorExperiment.LJII("cut_same_template_loading_success_rate", new ALambdaS0S0210101_16(this, l, f, z, j, 0));
    }

    @Override // X.InterfaceC1378100lrB
    public final void LIZIZ(long j, Long l, String errorState, int i, String errorMsg) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(errorState, "errorState");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (j < 0) {
            return;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("serviceName=cut_same_template_loading_success_rate, scene=");
        sb.append(this.LIZIZ);
        sb.append(", templateId=");
        long jLongValue2 = -1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", duration=");
        sb.append(j);
        sb.append(", errorState=");
        sb.append(errorState);
        sb.append(", errorCode=");
        sb.append(i);
        sb.append(", errorMessage=");
        sb.append(errorMsg);
        C1G59.LIZLLL(c1776250wDM, "CutSameAccessMonitor", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZIZ);
            if (l != null) {
                jLongValue2 = l.longValue();
            }
            jSONObject.put("template_id", jLongValue2);
            jSONObject.put("duration", j);
            jSONObject.put("error_state", errorState);
            jSONObject.put("error_code", i);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, errorMsg);
            TerminalMonitor.monitorStatusRate("cut_same_template_loading_success_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cut1.h.inf26", "temloaermo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CreativeMonitorExperiment.LJII("cut_same_template_loading_success_rate", new ALambdaS0S2201100_16(this, l, j, errorState, i, errorMsg, 0));
    }
}
