package kotlin.jvm.internal;

import X.C05M4;
import X.C0GIW;
import X.C1041510d6I;
import X.C416630GFe;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeListViewModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.ugc.aweme.EditorComposer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public class ALambdaS179S1200000_9 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS179S1200000_9 aLambdaS179S1200000_9, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS179S1200000_9.s0;
        final Context context = (Context) aLambdaS179S1200000_9.l2;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS179S1200000_9.l1;
        loadServiceByUser.asyncService(str, new IExternalService.ServiceLoadCallback() { // from class: X.0GdH
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().recordService().startRecord(context, builder.build());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS179S1200000_9 aLambdaS179S1200000_9, Object obj, Object obj2) {
        String str = (String) obj2;
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS179S1200000_9.l2).E0("save draft fail");
        ((Function0) aLambdaS179S1200000_9.l1).invoke();
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = (UnifyAIGCEditTaskLogicComponent) aLambdaS179S1200000_9.l2;
        String str2 = aLambdaS179S1200000_9.s0;
        if (str == null) {
            str = "default msg";
        }
        unifyAIGCEditTaskLogicComponent.s0(0, str2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS179S1200000_9 aLambdaS179S1200000_9, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        IComposerService iComposerServiceComposerService = loadServiceByUser.composerService();
        Activity activity = (Activity) aLambdaS179S1200000_9.l1;
        EditorComposer editorComposerInfiniEditor = CreationDslKt.infiniEditor(new ALambdaS896S0100000_12((C1041510d6I) aLambdaS179S1200000_9.l2, 173));
        C1041510d6I c1041510d6I = (C1041510d6I) aLambdaS179S1200000_9.l2;
        c1041510d6I.getClass();
        PublishComposerCompat publishComposerCompatPublish = CreationDslKt.publish(new ALambdaS896S0100000_12(c1041510d6I, 176));
        C1041510d6I c1041510d6I2 = (C1041510d6I) aLambdaS179S1200000_9.l2;
        String str = aLambdaS179S1200000_9.s0;
        c1041510d6I2.getClass();
        IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, editorComposerInfiniEditor, publishComposerCompatPublish, CreationDslKt.bizData(new ALambdaS149S1100000_24(c1041510d6I2, str, 1)), null, null, null, null, null, 384, null);
        ((LinkedHashMap) ((C1041510d6I) aLambdaS179S1200000_9.l2).LJFF).clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS179S1200000_9 aLambdaS179S1200000_9, Object obj, Object obj2) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService2;
        AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) obj;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) obj2;
        if (aigcProcessResponse == null && aigcProcessTaskInfoResponse == null) {
            return Boolean.FALSE;
        }
        AICreationTaskInfo aICreationTaskInfo = null;
        if (aigcProcessResponse != null) {
            if (aigcProcessResponse.getTaskIdImpl() == null) {
                return Boolean.FALSE;
            }
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService2 = orNull.aiCreationQueueService()) != null) {
                aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService2.getAICreationTaskInfo(aigcProcessResponse.getTaskIdImpl());
            }
            UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = (UnifyAIGCEditTaskLogicComponent) aLambdaS179S1200000_9.l2;
            String str = aLambdaS179S1200000_9.s0;
            Function1 function1 = (Function1) aLambdaS179S1200000_9.l1;
            return Boolean.valueOf(UnifyAIGCEditTaskLogicComponent.u0(unifyAIGCEditTaskLogicComponent, str, function1, aigcProcessResponse, new ALambdaS130S0400000_9(aICreationTaskInfo, (AICreationTaskInfo) aigcProcessResponse, (AigcProcessResponse) unifyAIGCEditTaskLogicComponent, (UnifyAIGCEditTaskLogicComponent) function1, (Function1<? super C416630GFe, Unit>) 10)));
        }
        if (aigcProcessTaskInfoResponse != null && aigcProcessTaskInfoResponse.getTaskIdImpl() != null) {
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 != null && (iAICreationQueueServiceAiCreationQueueService = orNull2.aiCreationQueueService()) != null) {
                aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfo(aigcProcessTaskInfoResponse.getTaskIdImpl());
            }
            return Boolean.valueOf(UnifyAIGCEditTaskLogicComponent.u0((UnifyAIGCEditTaskLogicComponent) aLambdaS179S1200000_9.l2, aLambdaS179S1200000_9.s0, (Function1) aLambdaS179S1200000_9.l1, new AigcProcessResponse(aigcProcessTaskInfoResponse.getTaskStatusImpl(), (String) null, aigcProcessTaskInfoResponse.getTaskIdImpl(), aigcProcessTaskInfoResponse.getRespJsonImpl(), aigcProcessTaskInfoResponse.getResourceMapImpl(), (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null), new ALambdaS130S0400000_9((UnifyAIGCEditTaskLogicComponent) aLambdaS179S1200000_9.l2, (UnifyAIGCEditTaskLogicComponent) aigcProcessTaskInfoResponse, (AigcProcessTaskInfoResponse) aICreationTaskInfo, (AICreationTaskInfo) aLambdaS179S1200000_9.l1, (Function1<? super C416630GFe, Unit>) 11)));
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS179S1200000_9 aLambdaS179S1200000_9, Object obj, Object obj2) {
        Job job;
        AICreationTaskInfo info = (AICreationTaskInfo) obj;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = (UnifyAIGCEditTaskLogicComponent) aLambdaS179S1200000_9.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[queryTaskStatus] querySuccess, info: ");
        sb.append(info);
        sb.append(", response: ");
        sb.append(aigcProcessTaskInfoResponse);
        unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb));
        C0GIW c0giw = (C0GIW) ((LinkedHashMap) ((UnifyAIGCEditTaskLogicComponent) aLambdaS179S1200000_9.l2).g).get(aLambdaS179S1200000_9.s0);
        if (c0giw != null && (job = c0giw.LIZIZ) != null && job.isActive() && aigcProcessTaskInfoResponse != null) {
            Continuation continuation = (Continuation) aLambdaS179S1200000_9.l1;
            C416630GFe c416630GFe = new C416630GFe(true, false, info, new AigcProcessResponse(0, (String) null, aigcProcessTaskInfoResponse.getTaskIdImpl(), (String) null, aigcProcessTaskInfoResponse.getResourceMapImpl(), (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null), null, UnifyAIGCLoadingSceneDisplay.TEMPLATE, 38);
            Result.m1866constructorimpl(c416630GFe);
            continuation.resumeWith(c416630GFe);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS179S1200000_9.l1;
            C416630GFe c416630GFe2 = new C416630GFe(true, false, info, null, null, UnifyAIGCLoadingSceneDisplay.TEMPLATE, 38);
            Result.m1866constructorimpl(c416630GFe2);
            continuation2.resumeWith(c416630GFe2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS179S1200000_9 aLambdaS179S1200000_9, Object obj, Object obj2) {
        String uid;
        List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        if (list != null) {
            List<User> list2 = (List) aLambdaS179S1200000_9.l1;
            ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS179S1200000_9.l2;
            String str = aLambdaS179S1200000_9.s0;
            if (list2 != null) {
                for (User user : list2) {
                    if (user != null && PublishPermissionUtilsKt.LIZLLL(user)) {
                        excludeListViewModel.getClass();
                        Iterator it = list.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            User user2 = (User) it.next();
                            if (user2 != null) {
                                uid = user2.getUid();
                            } else {
                                uid = null;
                            }
                            if (Intrinsics.areEqual(uid, user.getUid())) {
                                if (i == -1) {
                                }
                            } else {
                                i++;
                            }
                        }
                        ((ArrayList) excludeListViewModel.j).add(user);
                    }
                }
            }
            ((ArrayList) excludeListViewModel.e).clear();
            ((ArrayList) excludeListViewModel.e).addAll(list);
            if (!CollectionUtils.isEmpty(list)) {
                if (TextUtils.isEmpty(str)) {
                    ((ArrayList) excludeListViewModel.j).add(new C05M4(((Context) excludeListViewModel.u.getValue()).getString(R.string.__res_0x7f117216), 0));
                } else {
                    ((ArrayList) excludeListViewModel.j).add(new C05M4(((Context) excludeListViewModel.u.getValue()).getString(R.string.__res_0x7f11b741), 4));
                }
            }
            ((ArrayList) excludeListViewModel.j).addAll(list);
        }
        ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS179S1200000_9.l2;
        excludeListViewModel2.f12470m = true;
        if (((Number) excludeListViewModel2.r.getValue()).intValue() != 0) {
            ExcludeListViewModel excludeListViewModel3 = (ExcludeListViewModel) aLambdaS179S1200000_9.l2;
            ((ArrayList) excludeListViewModel3.j).add(new C05M4(((Context) excludeListViewModel3.u.getValue()).getString(R.string.__res_0x7f117217, Integer.valueOf(((Number) ((ExcludeListViewModel) aLambdaS179S1200000_9.l2).r.getValue()).intValue())), 1));
        }
        ExcludeListViewModel excludeListViewModel4 = (ExcludeListViewModel) aLambdaS179S1200000_9.l2;
        excludeListViewModel4.cl1(excludeListViewModel4.j, true);
        ExcludeListViewModel excludeListViewModel5 = (ExcludeListViewModel) aLambdaS179S1200000_9.l2;
        excludeListViewModel5.k = 1;
        excludeListViewModel5.l = true;
        if (CollectionUtils.isEmpty(excludeListViewModel5.j)) {
            ((ExcludeListViewModel) aLambdaS179S1200000_9.l2).loadMore(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS179S1200000_9(ExcludeListViewModel excludeListViewModel, ExcludeListViewModel excludeListViewModel2, List<? extends User> list, String str) {
        super(2);
        this.$t = str;
        this.l2 = excludeListViewModel;
        this.l1 = excludeListViewModel2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS179S1200000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, Function0<Unit> function0, String str) {
        super(2);
        this.$t = str;
        this.l2 = unifyAIGCEditTaskLogicComponent;
        this.l1 = unifyAIGCEditTaskLogicComponent2;
        this.s0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S1200000_9(Activity activity, C1041510d6I c1041510d6I, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = activity;
        this.l2 = c1041510d6I;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS179S1200000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, Function1<? super C416630GFe, Unit> function1, String str) {
        super(2);
        this.$t = str;
        this.l2 = unifyAIGCEditTaskLogicComponent;
        this.l1 = unifyAIGCEditTaskLogicComponent2;
        this.s0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S1200000_9(String str, Context context, RecordConfig.Builder builder, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = context;
        this.l1 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS179S1200000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, String str, Continuation<? super C416630GFe> continuation) {
        super(2);
        this.$t = continuation;
        this.l2 = unifyAIGCEditTaskLogicComponent;
        this.s0 = unifyAIGCEditTaskLogicComponent2;
        this.l1 = str;
    }
}
