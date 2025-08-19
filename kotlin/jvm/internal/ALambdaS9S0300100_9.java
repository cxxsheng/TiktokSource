package kotlin.jvm.internal;

import X.C0GB2;
import X.C0GB3;
import X.C0GFS;
import X.C1G59;
import X.C2039107s2;
import X.C2039207s3;
import X.C426770Ghc;
import bolts.Continuation;
import bolts.Task;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.profile.OrderType;
import com.ss.android.ugc.aweme.profile.experiment.OrderCenterSnackBarRequestTime;
import com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam;
import com.ss.android.ugc.aweme.profile.panda.network.response.OrderGuideResponse;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.tc21.def.RedPacketDetailStatus;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ALambdaS9S0300100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0300100_9 aLambdaS9S0300100_9, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        final long j = aLambdaS9S0300100_9.j3;
        final OrderCenterComponent orderCenterComponent = (OrderCenterComponent) aLambdaS9S0300100_9.l2;
        final OrderType orderType = (OrderType) aLambdaS9S0300100_9.l1;
        final Map map = (Map) aLambdaS9S0300100_9.l0;
        callProfileApiV2.LIZJ = new Function2<C0GB3, OrderGuideResponse, Unit>() { // from class: com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent$doTrigger$1$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C0GB3 c0gb3, OrderGuideResponse orderGuideResponse) {
                final OrderGuideResponse orderGuideResponse2 = orderGuideResponse;
                Intrinsics.checkNotNullParameter(c0gb3, "<unused var>");
                final long jCurrentTimeMillis = System.currentTimeMillis() - j;
                Task<Void> taskDelay = Task.delay(Math.max(((C0GB2) OrderCenterSnackBarRequestTime.LIZIZ.getValue()).LIZ() - jCurrentTimeMillis, 0L));
                final OrderCenterComponent orderCenterComponent2 = orderCenterComponent;
                final OrderType orderType2 = orderType;
                final Map<String, String> map2 = map;
                taskDelay.continueWith(new Continuation() { // from class: X.10IH
                    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8 A[PHI: r7
                      0x00a8: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v8 java.lang.String) binds: [B:31:0x00a5, B:12:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac A[PHI: r7 r8
                      0x00ac: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v7 java.lang.String) binds: [B:34:0x00a9, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]
                      0x00ac: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String) binds: [B:34:0x00a9, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0 A[PHI: r7 r8 r10
                      0x00b0: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v6 java.lang.String) binds: [B:37:0x00ad, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
                      0x00b0: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:37:0x00ad, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
                      0x00b0: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:37:0x00ad, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // bolts.Continuation
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object then(bolts.Task r16) {
                        /*
                            r15 = this;
                            com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent r0 = r1
                            boolean r0 = r0.l
                            r1 = 1
                            r0 = r0 ^ 1
                            r6 = 0
                            if (r0 == 0) goto Lb4
                            long r4 = r2
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.experiment.OrderCenterSnackBarRequestTime.LIZIZ
                            java.lang.Object r0 = r0.getValue()
                            X.0GB2 r0 = (X.C0GB2) r0
                            long r2 = r0.LIZJ()
                            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                            if (r0 >= 0) goto Lb4
                            com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent r13 = r1
                            com.ss.android.ugc.aweme.profile.panda.network.response.OrderGuideResponse r2 = r4
                            com.ss.android.ugc.aweme.profile.OrderType r11 = r5
                            java.util.Map<java.lang.String, java.lang.String> r14 = r6
                            r13.getClass()
                            r12 = 0
                            if (r2 == 0) goto La4
                            X.0zxH r0 = r2.getOrderGuideInfo()
                            if (r0 == 0) goto La4
                            java.lang.String r7 = r0.LJ()
                        L34:
                            X.0zxH r0 = r2.getOrderGuideInfo()
                            if (r0 == 0) goto La8
                            java.lang.String r8 = r0.LIZ()
                        L3e:
                            X.0zxH r0 = r2.getOrderGuideInfo()
                            if (r0 == 0) goto Lac
                            java.lang.String r10 = r0.LIZLLL()
                        L48:
                            X.0zxH r0 = r2.getOrderGuideInfo()
                            if (r0 == 0) goto Lb0
                            java.lang.String r9 = r0.LIZJ()
                        L52:
                            X.0zxH r0 = r2.getOrderGuideInfo()
                            if (r0 == 0) goto L5c
                            com.ss.android.ugc.aweme.base.model.UrlModel r12 = r0.LIZIZ()
                        L5c:
                            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r7)
                            if (r0 == 0) goto L9a
                            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r9)
                            if (r0 == 0) goto L9a
                            androidx.fragment.app.FragmentActivity r2 = r13.LJJLIIJ()
                            java.lang.String r4 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
                            java.lang.String[] r1 = new java.lang.String[r1]
                            com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterGuideTrigger r3 = com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterGuideTrigger.LIZ
                            r3.getClass()
                            java.lang.String r0 = X.C0LNW.LIZ(r3)
                            r1[r6] = r0
                            com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent$tryShowSnackBar$1 r6 = new com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent$tryShowSnackBar$1
                            r6.<init>()
                            com.bytedance.ies.popviewmanager.PopViewManager.LJIIIIZZ(r2, r1, r6)
                            X.112K r2 = X.C112J.LIZJ
                            androidx.fragment.app.FragmentActivity r1 = r13.LJJLIIJ()
                            androidx.fragment.app.FragmentActivity r0 = r13.LJJLIIJ()
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
                            X.112J r0 = X.C112K.LIZ(r2, r1, r0)
                            com.bytedance.ies.popviewmanager.PopViewManager.LJIIJJI(r0, r3)
                        L9a:
                            com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent r1 = r1
                            r0 = 0
                            r1.k = r0
                            r1.l = r0
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        La4:
                            r7 = r12
                            if (r2 == 0) goto La8
                            goto L34
                        La8:
                            r8 = r12
                            if (r2 == 0) goto Lac
                            goto L3e
                        Lac:
                            r10 = r12
                            if (r2 == 0) goto Lb0
                            goto L48
                        Lb0:
                            r9 = r12
                            if (r2 == 0) goto L5c
                            goto L52
                        Lb4:
                            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "check show snackBar failed, condition1 = "
                            r2.append(r0)
                            com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent r0 = r1
                            boolean r0 = r0.l
                            r1 = r1 ^ r0
                            r2.append(r1)
                            java.lang.String r0 = ", condition2 = "
                            r2.append(r0)
                            long r0 = r2
                            r2.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                            java.lang.String r0 = "OrderCenter"
                            com.ss.android.ugc.aweme.profile.panda.utils.PandaLog.LIZIZ(r0, r1)
                            goto L9a
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C10IH.then(bolts.Task):java.lang.Object");
                    }
                });
                return Unit.INSTANCE;
            }
        };
        callProfileApiV2.LJ = new ALambdaS946S0100000_9((OrderCenterComponent) aLambdaS9S0300100_9.l2, 17);
        callProfileApiV2.LIZ(AFLambdaS422S0000000_9.get$arr$(14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0300100_9 aLambdaS9S0300100_9, Object obj) {
        C2039207s3 response = (C2039207s3) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LIZ() == null) {
            ((Function1) aLambdaS9S0300100_9.l0).invoke(new Throwable("detail failed"));
            RedPacketMonitorHelper.LIZ(2, Integer.valueOf(BuildConfig.VERSION_CODE), "data = null");
        } else {
            C2039107s2 c2039107s2LIZ = response.LIZ();
            Intrinsics.checkNotNull(c2039107s2LIZ);
            int iLIZIZ = c2039107s2LIZ.LIZIZ();
            if (iLIZIZ == RedPacketDetailStatus.RP_SEND_SUCCESS.getValue()) {
                ((Function2) aLambdaS9S0300100_9.l1).invoke("", Boolean.FALSE);
            } else {
                ((RedPacketInfo) aLambdaS9S0300100_9.l2).setRedPacketId(null);
                ((RedPacketInfo) aLambdaS9S0300100_9.l2).setRedPacketOrderId(null);
                ((Function2) aLambdaS9S0300100_9.l1).invoke(C426770Ghc.LIZ(R.string.__res_0x7f1138c5), Boolean.TRUE);
            }
            RedPacketMonitorHelper.LIZIZ(2, System.currentTimeMillis() - aLambdaS9S0300100_9.j3, Integer.valueOf(iLIZIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0300100_9 aLambdaS9S0300100_9, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((IAICreationQueueService) aLambdaS9S0300100_9.l0).updateTaskInfo(new ALambdaS893S0100000_9((AICreationTaskInfo) aLambdaS9S0300100_9.l1, 792));
        String taskId = ((AICreationTaskInfo) aLambdaS9S0300100_9.l1).getTaskId();
        int aITypeScene = IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(((AICreationTaskInfo) aLambdaS9S0300100_9.l1).getAigcType()));
        AICreationQueueStateHandlerKt.LIZLLL(aLambdaS9S0300100_9.j3, true, taskId, ((AICreationTaskInfo) aLambdaS9S0300100_9.l1).getEffectId(), aITypeScene, Integer.valueOf(((AICreationTaskInfo) aLambdaS9S0300100_9.l1).getMediaType().getValue()), null, 5, null, ((InfiniSaveDraftComponent) aLambdaS9S0300100_9.l2).b.getEditReportModel().getContentSource());
        C1G59.LJIILJJIL(C0GFS.LIZIZ, "ai_creation_async", "aigc_unify: update Async Video Draft, success");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS9S0300100_9) (LINE:84017152) kotlin.jvm.internal.ALambdaS9S0300100_9.$t int, block:B:2:0x0000 */
    public ALambdaS9S0300100_9(Function1 function1, Function1<? super Throwable, Unit> function12, Function2<? super String, ? super Boolean, Unit> function2, RedPacketInfo redPacketInfo, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = function2;
        this.j3 = redPacketInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0300100_9(IAICreationQueueService iAICreationQueueService, AICreationTaskInfo aICreationTaskInfo, long j, InfiniSaveDraftComponent infiniSaveDraftComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = iAICreationQueueService;
        this.l1 = aICreationTaskInfo;
        this.j3 = j;
        this.l2 = infiniSaveDraftComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS9S0300100_9) (LINE:84148227) kotlin.jvm.internal.ALambdaS9S0300100_9.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS9S0300100_9) (LINE:84148229) kotlin.jvm.internal.ALambdaS9S0300100_9.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS9S0300100_9, kotlin.jvm.internal.Lambda] */
    public ALambdaS9S0300100_9(long j, long j2, OrderCenterComponent orderCenterComponent, OrderType orderType, Map<String, String> map) {
        long j3;
        Object obj;
        lambda.$t = map;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = orderCenterComponent;
        lambda.l0 = orderType;
        ?? lambda = new Lambda(1);
    }
}
