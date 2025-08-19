package com.ss.android.ugc.aweme.goldbooster.client_ai;

import X.C039G;
import X.C0O4K;
import X.C1109630esA;
import X.C962250b2S;
import X.InterfaceC595170NFw;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;

/* loaded from: classes19.dex */
public final class DylitePendantOhrComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(334));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(274));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(273));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(275));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 187));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(543));

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "DylitePendantOhrComponent";
    }

    public final float LLFZ() {
        return LLI().getFloat("current_x", 0.0f);
    }

    public final Keva LLI() {
        return (Keva) this.b.getValue();
    }

    public final int LLII() {
        return LLI().getInt("lastPredictResult", 0);
    }

    public final int LLIIII() {
        return LLI().getInt("last_session_most_user_hand", 0);
    }

    public final int LLIIIL() {
        return LLI().getInt("mostUsedHand", 0);
    }

    public final SmartOHRService LLIIIZ() {
        return (SmartOHRService) this.d.getValue();
    }

    public final boolean LLIIJI() {
        return LLI().getBoolean("is_drag_up", false);
    }

    public static boolean LLIIJLIL() {
        if ((UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 2) - PendantConfigImpl.LIZ().getCurrentX() < 0.0f) {
            return true;
        }
        return false;
    }

    public final void LLIILII() {
        int iLIZ;
        boolean z;
        int iLIZ2;
        int iLIZ3;
        int iLIZ4;
        C962250b2S c962250b2SLIZ = LLIIIZ().LIZ();
        if (c962250b2SLIZ != null) {
            iLIZ = c962250b2SLIZ.LIZ();
        } else {
            iLIZ = 0;
        }
        Integer numValueOf = Integer.valueOf(iLIZ);
        if (numValueOf.intValue() != LLI().getInt("lastPredictResult", 0)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLastPredictResult is called, lastPredictResult = ");
            sb.append(iIntValue);
            ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb));
            LLI().storeInt("lastPredictResult", iIntValue);
        }
        C962250b2S c962250b2SMostUsedHand = LLIIIZ().mostUsedHand(true);
        if (c962250b2SMostUsedHand != null) {
            iLIZ2 = c962250b2SMostUsedHand.LIZ();
        } else {
            iLIZ2 = 0;
        }
        Integer numValueOf2 = Integer.valueOf(iLIZ2);
        if (numValueOf2.intValue() != LLI().getInt("mostUsedHand", 0)) {
            int iIntValue2 = numValueOf2.intValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateMostUsedHand is called, updateMostUsedHand = ");
            sb2.append(iIntValue2);
            ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb2));
            LLI().storeInt("mostUsedHand", iIntValue2);
        }
        InterfaceC595170NFw recentlyUsedHand = LLIIIZ().getRecentlyUsedHand();
        if (recentlyUsedHand != null) {
            iLIZ3 = recentlyUsedHand.LIZ();
        } else {
            iLIZ3 = 0;
        }
        Integer numValueOf3 = Integer.valueOf(iLIZ3);
        if (numValueOf3.intValue() != LLI().getInt("recentlyUsedHand", 0)) {
            int iIntValue3 = numValueOf3.intValue();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateRecentlyUsedHand is called, updateRecentlyUsedHand = ");
            sb3.append(iIntValue3);
            ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb3));
            LLI().storeInt("recentlyUsedHand", iIntValue3);
        }
        C962250b2S c962250b2SLIZJ = LLIIIZ().LIZJ(true);
        if (c962250b2SLIZJ != null) {
            iLIZ4 = c962250b2SLIZJ.LIZ();
        } else {
            iLIZ4 = 0;
        }
        Integer numValueOf4 = Integer.valueOf(iLIZ4);
        if (numValueOf4.intValue() != LLI().getInt("last_session_most_user_hand", 0)) {
            int iIntValue4 = numValueOf4.intValue();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("updateLastSessionMostUserHand is called, mostUserHand = ");
            sb4.append(iIntValue4);
            ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb4));
            LLI().storeInt("last_session_most_user_hand", iIntValue4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("readAllHandsValue is called, lastPredictResult = ");
        sb5.append(LLII());
        sb5.append(", mostUsedHand = ");
        sb5.append(LLIIIL());
        sb5.append(", recentlyUsedHand = ");
        sb5.append(LLI().getInt("recentlyUsedHand", 0));
        sb5.append(", lastSessionMostUserHand = ");
        sb5.append(LLIIII());
        ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb5));
    }

    public final void LLIILZL(float f, float f2, boolean z) {
        String str;
        LLI().storeBoolean("real_stay_on_right", z);
        LLI().storeFloat("current_x", f);
        LLI().storeFloat("current_y", f2);
        if (!((Boolean) DylitePendantOhrPredictOptExperiment.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePendantPosition is called, realStayOnRight = ");
            sb.append(z);
            sb.append(", x = ");
            sb.append(f);
            sb.append(", y = ");
            sb.append(f2);
            sb.append(", currentPosX = ");
            sb.append(LLFZ());
            sb.append(", currentPosY = ");
            sb.append(LLI().getFloat("current_y", 0.0f));
            ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb));
            int iLLII = LLII();
            String str2 = ProfileManager.VERSION;
            if (iLLII == 1) {
                str = "0";
            } else if (iLLII != 2) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            boolean z2 = LLI().getBoolean("real_stay_on_right", false);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("drag_hand", str);
            if (!z2) {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_stay_right", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_widget_drag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.client_ai.PendantClientAiMobHelper", "com.ss.android.ugc.aweme.goldbooster.client_ai.PendantClientAiMobHelper", "mobLuckycatWidgetDragEvent", "(Ljava/lang/String;Z)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrComponent$initOHRService$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    DylitePendantOhrComponent dylitePendantOhrComponent = this.a;
                    dylitePendantOhrComponent.getClass();
                    ALog.i("DylitePendantOhrComponent", "doOHRService is called.");
                    dylitePendantOhrComponent.LLIIIZ().LIZLLL((C1109630esA) dylitePendantOhrComponent.e.getValue());
                    dylitePendantOhrComponent.LLIILII();
                }
            });
        } else if (i == 102) {
            LLIIIZ().LJIIIIZZ((C1109630esA) this.e.getValue());
        }
    }
}
