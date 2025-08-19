package com.bytedance.ies.ugc.aweme;

import X.AbstractC675602db;
import X.C03KY;
import X.C1094750eUA;
import X.C1094780eUD;
import X.C675702dc;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class Obey {
    public static final HashMap<String, ArrayList<AbstractC675602db>> LIZ;

    public static void LIZIZ(C1094750eUA mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    static {
        C1094780eUD c1094780eUD = C1094780eUD.LIZIZ;
        LIZ = new HashMap<>();
    }

    public static void LIZ(final C675702dc action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.LIZIZ.observeForever(new C03KY(new Function1<Boolean, Unit>() { // from class: com.bytedance.ies.ugc.aweme.Obey$addAction$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                ArrayList<AbstractC675602db> arrayList;
                if (bool.booleanValue() && (arrayList = Obey.LIZ.get(action.LIZ)) != null) {
                    Iterator<AbstractC675602db> it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        AbstractC675602db next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        final AbstractC675602db abstractC675602db = next;
                        HashMap<String, ArrayList<AbstractC675602db>> map = Obey.LIZ;
                        Lego.Transaction transaction = Lego.INSTANCE.transaction();
                        transaction.add(new LegoTask() { // from class: com.bytedance.ies.ugc.aweme.Obey$execute$1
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
                            public final /* synthetic */ TriggerType triggerType() {
                                return TriggerType.TASK_BOOT_FINISH;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask
                            public final WorkType type() {
                                abstractC675602db.getClass();
                                return WorkType.MAIN;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                            public final int targetProcess() {
                                abstractC675602db.getClass();
                                return 233832311;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                            public final void run(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                abstractC675602db.LIZ();
                            }
                        });
                        transaction.commit();
                    }
                    arrayList.clear();
                }
                return Unit.INSTANCE;
            }
        }));
    }
}
