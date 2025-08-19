package com.ss.android.ugc.aweme.welfare;

import X.C0UN5;
import X.C1039703vE;
import X.C1103070eha;
import X.C1104270ejW;
import X.InterfaceC1101640efH;
import X.InterfaceC1102410egW;
import X.InterfaceC1107040enz;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.match.MatchRuleManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class WelfareSunlightViewTrigger extends MatchRuleManager {
    public static final C1103070eha Companion = new Object() { // from class: X.0eha
    };
    public C0UN5 playData;
    public InterfaceC1107040enz videoData;

    public final C0UN5 getPlayData() {
        return this.playData;
    }

    public final InterfaceC1107040enz getVideoData() {
        return this.videoData;
    }

    public final boolean isNotLeaveCurPage() {
        return !WelfareSunlightTaskManager.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.match.MatchRuleManager, X.InterfaceC1102150eg6
    public void onDestory() {
        super.onDestory();
        CampaignLogger.INSTANCE.i(getTAG(), "trigger onDestory");
    }

    public final boolean isNotRepeat() {
        String str;
        C1104270ejW value;
        C0UN5 c0un5 = this.playData;
        boolean z = false;
        if (c0un5 != null) {
            InterfaceC1107040enz interfaceC1107040enz = this.videoData;
            if (interfaceC1107040enz != null && (value = interfaceC1107040enz.getValue()) != null) {
                str = value.LIZJ;
            } else {
                str = null;
            }
            if (c0un5.LIZIZ(str)) {
                z = true;
            }
        }
        return !z;
    }

    public final void setPlayData(C0UN5 c0un5) {
        this.playData = c0un5;
    }

    public final void setVideoData(InterfaceC1107040enz interfaceC1107040enz) {
        this.videoData = interfaceC1107040enz;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindRule(InterfaceC1102410egW task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        super.bindRule(task, new ALambdaS498S0200000_25(this, (WelfareSunlightViewTrigger) onRuleChange, (Function1<? super Boolean, Unit>) 60));
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.match.MatchRuleManager, X.InterfaceC1102150eg6
    public void onCreate(InterfaceC1102410egW task, InterfaceC1101640efH delegate) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        super.onCreate(task, delegate);
        CampaignLogger.INSTANCE.i(getTAG(), "trigger create");
        C1039703vE c1039703vE = C1039703vE.LIZ;
        c1039703vE.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UN5.class));
        if (obj instanceof C0UN5) {
            this.playData = (C0UN5) obj;
        }
        c1039703vE.getClass();
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj2 instanceof InterfaceC1107040enz) {
            this.videoData = (InterfaceC1107040enz) obj2;
        }
    }
}
