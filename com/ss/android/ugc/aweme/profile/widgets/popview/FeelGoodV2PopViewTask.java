package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC1022380cbR;
import X.C10WB;
import X.C1115700f1x;
import X.C112J;
import X.C162700d4;
import X.C1BQH;
import X.C412650Fzw;
import X.C549160LYx;
import X.C856600XcF;
import android.net.Uri;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.survey.v2.QuestionnaireInfo;
import com.ss.android.ugc.aweme.profile.survey.v2.SurveyV2Api;
import com.ss.android.ugc.aweme.profile.survey.v2.SurveyV2Struct;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.service.TabChangeService;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes33.dex */
public final class FeelGoodV2PopViewTask extends AbstractC1022380cbR {
    public SurveyV2Struct a;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(1400)) {
            return true;
        }
        return C10WB.LIZ();
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(1400)) {
            C549160LYx.LIZ(this, true);
            return;
        }
        int i = C162700d4.LIZ;
        if (C162700d4.LIZ == 1) {
            C549160LYx.LIZ(this, false);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask$runAsyncTask$1", f = "FeelGoodV2Registry.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask$runAsyncTask$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeelGoodV2PopViewTask.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask$runAsyncTask$1$1", f = "FeelGoodV2Registry.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask$runAsyncTask$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SurveyV2Struct>, Object> {
            public int label;

            public C03461(Continuation<? super C03461> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03461(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SurveyV2Struct> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    } else {
                        ResultKt.throwOnFailure(obj);
                        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask$runAsyncTask$1$1$buildBDNetworkTag$1
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                return 0;
                            }
                        });
                        C412650Fzw c412650Fzw = SurveyV2Api.LIZ;
                        String str = (String) pairBuildBDNetworkTag.second;
                        this.label = 1;
                        c412650Fzw.getClass();
                        obj = C412650Fzw.LIZIZ.getSurveyV2Internal(4, str, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return (SurveyV2Struct) obj;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.wid.pop1.FeelGoodV2PopViewTask$runAsyncTask$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r4 = 0
                r3 = 1
                if (r0 == 0) goto L54
                if (r0 != r3) goto L6d
                java.lang.Object r2 = r6.L$0
                com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask r2 = (com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask) r2
                kotlin.ResultKt.throwOnFailure(r7)
            L13:
                com.ss.android.ugc.aweme.profile.survey.v2.SurveyV2Struct r7 = (com.ss.android.ugc.aweme.profile.survey.v2.SurveyV2Struct) r7
                r2.a = r7
                com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask r0 = com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask.this
                com.ss.android.ugc.aweme.profile.survey.v2.SurveyV2Struct r0 = r0.a
                if (r0 == 0) goto L52
                com.ss.android.ugc.aweme.profile.survey.v2.QuestionnaireInfo r0 = r0.getQuestionnaireInfo()
                if (r0 == 0) goto L52
                java.lang.String r0 = r0.getSchema()
            L27:
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L4b
                com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask r0 = com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask.this
                com.ss.android.ugc.aweme.profile.survey.v2.SurveyV2Struct r0 = r0.a
                if (r0 == 0) goto L3d
                com.ss.android.ugc.aweme.profile.survey.v2.QuestionnaireInfo r0 = r0.getQuestionnaireInfo()
                if (r0 == 0) goto L3d
                java.lang.String r4 = r0.getFeData()
            L3d:
                boolean r0 = android.text.TextUtils.isEmpty(r4)
                if (r0 != 0) goto L4b
                com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask r0 = com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask.this
                X.C549160LYx.LIZ(r0, r3)
            L48:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L4b:
                com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask r1 = com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask.this
                r0 = 0
                X.C549160LYx.LIZ(r1, r0)
                goto L48
            L52:
                r0 = r4
                goto L27
            L54:
                kotlin.ResultKt.throwOnFailure(r7)
                com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask r2 = com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask.this
                kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask$runAsyncTask$1$1 r0 = new com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask$runAsyncTask$1$1
                r0.<init>(r4)
                r6.L$0 = r2
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
                if (r7 != r5) goto L13
                return r5
            L6d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        String from;
        TabChangeService tabChangeServiceLIZJ;
        C1BQH c1bqhLIZ;
        ProfileState profileStateLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        String strSc = null;
        if (myProfileGuideWidgetLIZJ != null && (profileStateLJFF = myProfileGuideWidgetLIZJ.LJFF()) != null) {
            from = profileStateLJFF.getFrom();
        } else {
            from = null;
        }
        if (Intrinsics.areEqual(from, "from_main")) {
            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            if (fragmentActivityLIZJ != null && (tabChangeServiceLIZJ = TabChangeServiceImpl.LIZJ()) != null && (c1bqhLIZ = tabChangeServiceLIZJ.LIZ(fragmentActivityLIZJ)) != null) {
                strSc = c1bqhLIZ.sc();
            }
            if (Intrinsics.areEqual(strSc, "USER")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        String schema;
        String feData;
        Object taskId;
        QuestionnaireInfo questionnaireInfo;
        QuestionnaireInfo questionnaireInfo2;
        QuestionnaireInfo questionnaireInfo3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        context.getClass();
        SurveyV2Struct surveyV2Struct = this.a;
        String extra = null;
        if (surveyV2Struct != null && (questionnaireInfo3 = surveyV2Struct.getQuestionnaireInfo()) != null) {
            schema = questionnaireInfo3.getSchema();
        } else {
            schema = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        SurveyV2Struct surveyV2Struct2 = this.a;
        if (surveyV2Struct2 != null && (questionnaireInfo2 = surveyV2Struct2.getQuestionnaireInfo()) != null) {
            feData = questionnaireInfo2.getFeData();
        } else {
            feData = null;
        }
        builderBuildUpon.appendQueryParameter("fe_data", feData);
        SurveyV2Struct surveyV2Struct3 = this.a;
        if (surveyV2Struct3 != null && (questionnaireInfo = surveyV2Struct3.getQuestionnaireInfo()) != null) {
            extra = questionnaireInfo.getExtra();
        }
        builderBuildUpon.appendQueryParameter(MiPushMessage.KEY_EXTRA, extra);
        SmartRouter.buildRoute(context.LIZJ(), builderBuildUpon.toString()).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        SurveyV2Struct surveyV2Struct4 = this.a;
        if (surveyV2Struct4 == null || (taskId = surveyV2Struct4.getTaskId()) == null) {
            taskId = 0;
        }
        eventMapBuilderNewBuilder.appendParam("task_id", taskId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_lynx_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask", "com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask", "showPopView", "(Lcom/bytedance/ies/popviewmanager/PopViewContext;Lcom/bytedance/ies/popviewmanager/PopViewStateWrapper;)V", "0");
    }
}
