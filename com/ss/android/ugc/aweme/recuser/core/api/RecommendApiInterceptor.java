package com.ss.android.ugc.aweme.recuser.core.api;

import X.C381440Eqh;
import android.content.Context;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class RecommendApiInterceptor implements Interceptor {
    public final List<String> a = CollectionsKt__CollectionsJVMKt.listOf("/aweme/v2/user/recommend/");

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        List<User> userList;
        if (chain == null) {
            return null;
        }
        Request request = chain.request();
        String url = request.getUrl();
        if (url != null && url.length() != 0) {
            List<String> list = this.a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    String url2 = request.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                    if (StringsKt__StringsKt.contains((CharSequence) url2, (CharSequence) str, true)) {
                        if (UserCenterUtils.LIZ()) {
                            SsResponse<?> ssResponseProceed = chain.proceed(request);
                            final Object objBody = ssResponseProceed.body();
                            if (ssResponseProceed.isSuccessful() && (objBody instanceof RecommendList)) {
                                RecommendList recommendList = (RecommendList) objBody;
                                if (recommendList.status_code == 0 && recommendList.getStrategyType() != 1 && (userList = recommendList.getUserList()) != null && !userList.isEmpty()) {
                                    List<User> userList2 = recommendList.getUserList();
                                    Intrinsics.checkNotNullExpressionValue(userList2, "getUserList(...)");
                                    CollectionsKt__MutableCollectionsKt.removeAll((List) userList2, (Function1) AFLambdaS356S0000000_4.get$arr$(545));
                                    Task.callInBackground(new Callable() { // from class: X.02dZ
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            final ArrayList arrayList = new ArrayList(((RecommendList) objBody).getUserList());
                                            if (ABManager.getInstance().getBooleanValue(true, "recommend_api_bg_opt_enable", 31744, false)) {
                                                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                                                transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.recuser.core.api.RecommendApiInterceptor$intercept$3$1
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
                                                        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                                                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                                                        Iterator it2 = listFilterNotNull.iterator();
                                                        while (it2.hasNext()) {
                                                            arrayList2.add(((User) it2.next()).m949clone());
                                                        }
                                                        C381440Eqh.LJ("recommend_api", arrayList2);
                                                    }
                                                });
                                                transaction.commit();
                                            } else {
                                                List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                                                Iterator it2 = listFilterNotNull.iterator();
                                                while (it2.hasNext()) {
                                                    arrayList2.add(((User) it2.next()).m949clone());
                                                }
                                                C381440Eqh.LJ("recommend_api", arrayList2);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    });
                                }
                            }
                            return ssResponseProceed;
                        }
                    }
                }
            }
        }
        return chain.proceed(request);
    }
}
