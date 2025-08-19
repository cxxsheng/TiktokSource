package com.ss.android.ugc.aweme.dylite_assistant;

import X.C016Y;
import X.C1136690fZo;
import X.C1137930fbo;
import X.C1137950fbq;
import X.InterfaceC1137960fbr;
import X.InterfaceC396901Zk;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dylite_assistant.exp.DyliteAssistantPitayaExpV2;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DyliteAssistantServiceImpl implements IDyliteAssistantService {
    public static final C1137950fbq Companion = new Object() { // from class: X.0fbq
    };
    public boolean isShowingOnClicked;
    public final Lazy assistantAbility$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(201));
    public final Lazy assistantAnchor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(202));
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(463));

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public int getTipsShowCounts() {
        return getShowCounts();
    }

    public boolean isOpen() {
        return C016Y.LIZIZ();
    }

    private final InterfaceC1137960fbr getAssistantAbility() {
        return (InterfaceC1137960fbr) this.assistantAbility$delegate.getValue();
    }

    private final InterfaceC396901Zk getAssistantAnchor() {
        return (InterfaceC396901Zk) this.assistantAnchor$delegate.getValue();
    }

    private final Keva getKeva() {
        return (Keva) this.keva$delegate.getValue();
    }

    private final boolean isOpenAnchorBySelf() {
        if (this.isShowingOnClicked) {
            ALog.i("DyliteAssistantServiceImpl", "isOpenAnchorBySelf is called, isShowingAssistantTipsOnClicked");
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public InterfaceC1137960fbr assistantAbility() {
        if (!isOpen()) {
            return null;
        }
        return getAssistantAbility();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public int getDelaySeconds() {
        return DyliteAssistantPitayaExpV2.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public int getMaxShowCounts() {
        return DyliteAssistantPitayaExpV2.LIZ().LJ();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public int getProtectTime() {
        return DyliteAssistantPitayaExpV2.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public int getRequestInterval() {
        return DyliteAssistantPitayaExpV2.LIZ().LJI();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public List<Integer> getTaskList() {
        return DyliteAssistantPitayaExpV2.LIZ().LJII();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public boolean queryIsShowingOnClicked() {
        if (!isOpen()) {
            return false;
        }
        boolean zIsShowingAssistantTips = isShowingAssistantTips();
        this.isShowingOnClicked = zIsShowingAssistantTips;
        return zIsShowingAssistantTips;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public void storeTipsShowCounts() {
        getKeva().storeInt("show_counts", getShowCounts() + 1);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public boolean isShowingAssistantTips() {
        if (!isOpen()) {
            return false;
        }
        return getAssistantAbility().isShowingAssistantTips();
    }

    private final int getShowCounts() {
        int i = Calendar.getInstance().get(6);
        int i2 = getKeva().getInt("last_day", 0);
        if (i2 == 0) {
            getKeva().storeInt("last_day", i);
            return getKeva().getInt("show_counts", 0);
        }
        if (i2 != i) {
            getKeva().storeInt("last_day", i);
            getKeva().storeInt("show_counts", 0);
            return 0;
        }
        return getKeva().getInt("show_counts", 0);
    }

    public boolean checkAssistantModelValidFromLowRetain(C1136690fZo assistantModel) {
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        return getAssistantAbility().LIZJ(assistantModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057 A[PHI: r2
      0x0057: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:25:0x0055, B:23:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063 A[PHI: r2
      0x0063: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:25:0x0055, B:27:0x005b, B:29:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.HashMap<java.lang.String, java.lang.Object> getLogExtra(boolean r9) {
        /*
            r8 = this;
            boolean r0 = r8.isOpen()
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTrigger r0 = com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTrigger.LIZ
            r0.getClass()
            java.lang.String r0 = X.C0LNW.LIZ(r0)
            java.lang.Object r7 = com.bytedance.ies.popviewmanager.PopViewManager.LIZLLL(r0)
            X.0fZo r7 = (X.C1136690fZo) r7
            com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils r1 = com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils.INSTANCE
            if (r7 == 0) goto L89
            X.0faO r0 = r7.LJ()
            if (r0 == 0) goto L89
            java.lang.String r0 = r0.LIZ()
        L2a:
            boolean r0 = r1.isNotNullOrEmpty(r0)
            if (r9 == 0) goto L86
            if (r0 == 0) goto L83
            java.lang.String r5 = "assistant_complex"
        L34:
            if (r7 == 0) goto L40
            X.0fbp r0 = r7.LJIIIIZZ()
            if (r0 == 0) goto L40
            java.lang.Integer r2 = r0.LIZLLL()
        L40:
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r3 = ""
            if (r7 == 0) goto L54
            X.0fbp r0 = r7.LJIIIIZZ()
            if (r0 == 0) goto L54
            java.lang.String r2 = r0.LJ()
            if (r2 != 0) goto L57
        L54:
            r2 = r3
            if (r7 == 0) goto L63
        L57:
            X.0fbp r0 = r7.LJIIIIZZ()
            if (r0 == 0) goto L63
            java.util.Map r1 = r0.LIZIZ()
            if (r1 != 0) goto L64
        L63:
            r1 = r3
        L64:
            java.lang.String r0 = com.ss.android.ugc.aweme.dylite_assistant.ablity.XTTLogIdInterceptor.a
            if (r0 == 0) goto L69
            r3 = r0
        L69:
            java.lang.String r0 = "type"
            r6.put(r0, r5)
            java.lang.String r0 = "log_id"
            r6.put(r0, r3)
            java.lang.String r0 = "task_id"
            r6.put(r0, r4)
            java.lang.String r0 = "task_name"
            r6.put(r0, r2)
            java.lang.String r0 = "extra"
            r6.put(r0, r1)
            return r6
        L83:
            java.lang.String r5 = "assistant_simple"
            goto L34
        L86:
            java.lang.String r5 = "regular"
            goto L34
        L89:
            r0 = r2
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dylite_assistant.DyliteAssistantServiceImpl.getLogExtra(boolean):java.util.HashMap");
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService
    public boolean anchorBySelf(String str, String str2, JSONObject originEvent, Function2<? super String, ? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isOpen()) {
            C1137930fbo.LIZLLL("AssistantExperiment is not open.", false);
            return false;
        }
        if (!isOpenAnchorBySelf()) {
            C1137930fbo.LIZLLL("AnchorBySelf is not open.", false);
            ALog.i("DyliteAssistantServiceImpl", "isOpenAnchorBySelf false.");
            return false;
        }
        this.isShowingOnClicked = false;
        Pair<Boolean, String> pairAnchorBySelf = getAssistantAnchor().anchorBySelf(str, str2, originEvent, callback);
        boolean zBooleanValue = pairAnchorBySelf.getFirst().booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorBySelfResultFirst = ");
        sb.append(zBooleanValue);
        ALog.i("DyliteAssistantServiceImpl", StringBuilderCache.release(sb));
        C1137930fbo.LIZLLL(pairAnchorBySelf.getSecond(), zBooleanValue);
        return zBooleanValue;
    }
}
