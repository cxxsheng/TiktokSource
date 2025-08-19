package com.ss.android.ugc.aweme.bigcard.manager;

import X.AnonymousClass1164;
import X.C014X;
import X.C192315105m;
import X.C19377810kn;
import X.C19453810x3;
import X.C20224513y4;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes33.dex */
public abstract class AbsFeedInsertRecUserCardManager {
    public static final /* synthetic */ int LJ = 0;
    public final List<User> LIZ = new ArrayList();
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public abstract String LJIIIIZZ();

    public boolean LJIIIZ() {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            C192315105m.LIZLLL("AbsFeedInsertRecUserCardManager.isMatchInsertBaseCondition: 个性化推荐开关关闭，return");
            return false;
        }
        if (AnonymousClass1164.LIZIZ.LJIIIIZZ().getEnable()) {
            C192315105m.LIZLLL("AbsFeedInsertRecUserCardManager.isMatchInsertBaseCondition: 命中减少推人过滤，return");
            return false;
        }
        return true;
    }

    public final void LJIIJ() {
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(C20224513y4.LIZLLL(this.LIZIZ, 5, this.LIZ)), AFLambdaS357S0000000_5.get$arr$(125))));
        C19453810x3.LIZIZ(list);
        this.LIZIZ += list.size();
    }

    public final void LJIIJJI(boolean z) {
        if (!z) {
            if (C014X.LIZ()) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.bigcard.manager.AbsFeedInsertRecUserCardManager$preloadPalletBgColorIfNeeded$1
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
                        this.a.LJIIJ();
                    }
                });
                transaction.commit();
                return;
            }
            LJIIJ();
        }
    }

    public final void LJIIL(String str, String str2) {
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsFeedInsertRecUserCardManager.syncUserList delete before: type=");
        sb.append(str2);
        sb.append(", uid=");
        sb.append(str);
        sb.append(", mIndex=");
        sb.append(this.LIZJ);
        sb.append(", size=");
        sb.append(((ArrayList) this.LIZ).size());
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        int size = ((ArrayList) this.LIZ).size() - 1;
        int i = this.LIZJ;
        boolean z = false;
        if (i <= size) {
            while (true) {
                if (size >= 0 && size < ((ArrayList) this.LIZ).size() && Intrinsics.areEqual(((User) ((ArrayList) this.LIZ).get(size)).getUid(), str)) {
                    ((ArrayList) this.LIZ).remove(size);
                    z = true;
                }
                if (size == i) {
                    break;
                } else {
                    size--;
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AbsFeedInsertRecUserCardManager.syncUserList delete after: removed=");
        sb2.append(z);
        sb2.append(", mIndex=");
        sb2.append(this.LIZJ);
        sb2.append(", size=");
        sb2.append(((ArrayList) this.LIZ).size());
        C192315105m.LIZLLL(StringBuilderCache.release(sb2));
        if (z && this.LIZJ >= ((ArrayList) this.LIZ).size()) {
            EventBusWrapper.post(new C19377810kn(2, "", "", LJIIIIZZ(), ""));
        }
    }
}
