package com.ss.android.ugc.aweme.draft;

import X.C0GGK;
import X.C0JX3;
import X.C0TQ4;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C2313071FZe;
import X.C416000GCt;
import X.C426320Ggt;
import X.C739390Ssg;
import X.InterfaceC21600519Yq;
import X.InterfaceC2260331DSi;
import X.InterfaceC428000Gjb;
import X.InterfaceC750720TQd;
import X.InterfaceC765020Tsv;
import Y.ACListenerS244S0200000_9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS538S0100000_9;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.experiment.AIGCStickerTaskNotificationContent;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.property.DraftBoxSupportsAIAndTemplateReshoot;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.publish.IntentCallback;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.social.push.AIGCDraftInnerPushHandler;
import com.ss.android.ugc.aweme.services.social.push.AIGCPushData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S1600100_12;
import kotlin.jvm.internal.ALambdaS34S2100000_12;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class AIGCDraftServiceImpl implements C0JX3 {
    public static final AIGCDraftServiceImpl LIZ = new AIGCDraftServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(197));

    public static InterfaceC21600519Yq LIZ() {
        return (InterfaceC21600519Yq) LIZIZ.getValue();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$updateConsumed$1", f = "AIGCDraftServiceImpl.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$updateConsumed$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $draftId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430821(String str, Continuation<? super C2430821> continuation) {
            super(2, continuation);
            this.$draftId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430821(this.$draftId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                String str = this.$draftId;
                SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AIGC, AFLambdaS362S0000000_9.get$arr$(111));
                this.label = 1;
                if (draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.C0JX3
    public final void updateConsumed(String draftId) {
        AIGCStickerModel aigcStickerModel;
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCDraftServiceImpl updateConsumed; draftId = ");
        sb.append(draftId);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (!C416000GCt.LIZ()) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            AwemeDraft awemeDraftQueryDraft = draftServiceOld.queryDraft(draftId);
            if (awemeDraftQueryDraft == null) {
                return;
            }
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null) {
                aigcStickerModel.setTaskStatus(4);
            }
            C2268221DjV.LIZ().LJJIIZ();
            draftServiceOld.LJ(DraftSaveFrom.AIGC.getUniqueCode(), null, awemeDraftQueryDraft);
            draftServiceOld.getDataWatcher().notifyDraftUpdate(awemeDraftQueryDraft);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2430821(draftId, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$enqueueInnerPush$1", f = "AIGCDraftServiceImpl.kt", i = {0}, l = {394}, m = "invokeSuspend", n = {"draft"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$enqueueInnerPush$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $ctx;
        public final /* synthetic */ String $draftId;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$draftId = str;
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$draftId, this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwemeDraft awemeDraftQueryDraft;
            Object string;
            AIGCStickerModel aigcStickerModel;
            String effectName;
            Object orThrow = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    awemeDraftQueryDraft = (AwemeDraft) this.L$0;
                    ResultKt.throwOnFailure(orThrow);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(orThrow);
                C2268221DjV.LIZ().LJJIIZ();
                awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(this.$draftId);
                if (awemeDraftQueryDraft == null) {
                    return Unit.INSTANCE;
                }
                AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
                this.L$0 = awemeDraftQueryDraft;
                this.label = 1;
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                AwemeDraftExtension.LJJIFFI(awemeDraftQueryDraft, new InterfaceC750720TQd() { // from class: X.0Geu
                    @Override // X.InterfaceC750720TQd
                    public final void LIZIZ(C427880GjP coverResult) {
                        Intrinsics.checkNotNullParameter(coverResult, "coverResult");
                        Continuation<String> continuation = safeContinuation;
                        String str = coverResult.LIZ;
                        Result.m1866constructorimpl(str);
                        continuation.resumeWith(str);
                    }

                    @Override // X.InterfaceC750720TQd
                    public final void onGetVideoCoverFailed(int i2) {
                        Continuation<String> continuation = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation.resumeWith(null);
                    }
                }, false);
                orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String string2 = (String) orThrow;
            if (string2 != null) {
                AIGCDraftServiceImpl aIGCDraftServiceImpl2 = AIGCDraftServiceImpl.LIZ;
                if (!FileAdapterUtils.LJIJJLI(string2)) {
                    string2 = Uri.fromFile(new File(string2)).toString();
                    Intrinsics.checkNotNull(string2);
                }
            } else {
                string2 = null;
            }
            Lazy lazy = AIGCStickerTaskNotificationContent.LIZ;
            if (StringUtilsKt.isNonNullOrEmpty((String) lazy.getValue())) {
                string = lazy.getValue();
            } else {
                string = this.$ctx.getString(R.string.__res_0x7f111ee3);
            }
            String string3 = this.$ctx.getString(R.string.__res_0x7f111ee2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Object[] objArr = new Object[1];
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null && (effectName = aigcStickerModel.getEffectName()) != null) {
                string = effectName;
            }
            objArr[0] = string;
            String str = String.format(string3, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            new AIGCDraftInnerPushHandler(new AIGCPushData("aigc_generate_success", str, this.$ctx.getString(R.string.__res_0x7f111ee1), string2, this.$ctx.getString(R.string.__res_0x7f111ee8), new ALambdaS534S0200000_9(this.$ctx, awemeDraftQueryDraft, 13)), IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).avInnerPushService().getAsyncEffectPushWidget()).showInnerPush(new InnerPushMessage());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIGCDraftServiceImpl enqueueInnerPush; draftId = ");
            sb.append(this.$draftId);
            sb.append("; end");
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
    }

    @Override // X.C0JX3
    public final void enqueueInnerPush(Context ctx, String draftId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCDraftServiceImpl enqueueInnerPush; draftId = ");
        sb.append(draftId);
        sb.append("; start");
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(draftId, ctx, null), 3, null);
    }

    @Override // X.C0JX3
    public final void editDraft(Context ctx, String draftId) {
        AwemeDraftModel awemeDraftModelLJJIJ;
        AIGCStickerModel aigcStickerModel;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCDraftServiceImpl editDraft; draftId = ");
        sb.append(draftId);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LJJIIZ();
        AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(draftId);
        if (awemeDraftQueryDraft != null && (awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ()) != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null && C2313071FZe.LJ(aigcStickerModel)) {
            C0TQ4.LIZ.LIZIZ(ctx, awemeDraftQueryDraft, new DraftLoadFrom(16, true), null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, android.app.Dialog] */
    @Override // X.C0JX3
    public final Dialog createRestoreDialog(Context ctx, String draftId) {
        IAVDraftService iAVDraftServiceDraftService;
        AwemeDraft awemeDraftQueryDraft;
        Object string;
        AIGCStickerModel aigcStickerModel;
        String effectName;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        DraftMonitorLog.LIZIZ("AIGCDraftServiceImpl createRestoreDialog; start");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DraftMonitorLog.LIZIZ("AIGCDraftServiceImpl createRestoreDialog; create view");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null && (awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(1, draftId)) != null) {
            final View viewInflate = LayoutInflater.from(ctx).inflate(R.layout.__res_0x7f0d0bac, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            final WeakReference weakReference = new WeakReference(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cover));
            AwemeDraftExtension.LJJIFFI(awemeDraftQueryDraft, new InterfaceC750720TQd() { // from class: X.0Get
                @Override // X.InterfaceC750720TQd
                public final void onGetVideoCoverFailed(int i) {
                }

                @Override // X.InterfaceC750720TQd
                public final void LIZIZ(C427880GjP coverResult) {
                    Intrinsics.checkNotNullParameter(coverResult, "coverResult");
                    String string2 = coverResult.LIZ;
                    if (string2 != null) {
                        AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
                        if (!FileAdapterUtils.LJIJJLI(string2)) {
                            string2 = Uri.fromFile(new File(string2)).toString();
                            Intrinsics.checkNotNull(string2);
                            if (string2 == null) {
                                return;
                            }
                        }
                        SmartImageView smartImageView = weakReference.get();
                        if (smartImageView != null) {
                            smartImageView.setImageURI(string2);
                        }
                    }
                }
            }, false);
            Lazy lazy = AIGCStickerTaskNotificationContent.LIZ;
            if (StringUtilsKt.isNonNullOrEmpty((String) lazy.getValue())) {
                string = lazy.getValue();
            } else {
                string = ctx.getString(R.string.__res_0x7f111ee3);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
            String string2 = ctx.getString(R.string.__res_0x7f111ee2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Object[] objArr = new Object[1];
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null && (effectName = aigcStickerModel.getEffectName()) != null) {
                string = effectName;
            }
            objArr[0] = string;
            String str = String.format(string2, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b), new ACListenerS40S0100000_2(objectRef, 1905));
            DraftMonitorLog.LIZIZ("AIGCDraftServiceImpl createRestoreDialog; create dialog");
            C1DRD c1drd = new C1DRD();
            c1drd.LIZJ(new InterfaceC2260331DSi() { // from class: X.05EH
                @Override // X.InterfaceC2260331DSi
                public final void LIZ(Dialog dialog) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                }

                @Override // X.InterfaceC2260331DSi
                public final void LIZIZ(Context context, FrameLayout parentView) {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(parentView, "parentView");
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    parentView.setPadding(0, 0, 0, 0);
                    ViewGroup.LayoutParams layoutParams2 = parentView.getLayoutParams();
                    if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.setMargins(0, 0, 0, 0);
                    }
                    parentView.addView(viewInflate, layoutParams);
                }
            });
            c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1121e3), new ACListenerS244S0200000_9(ctx, awemeDraftQueryDraft, 0));
            c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1121e4), new ACListenerS538S0100000_9(awemeDraftQueryDraft, 3));
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LJIILL = false;
            c2260271DSc.LJIILLIIL = false;
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(ctx, 1510, c1drd);
            interfaceC428000GjbLIZ.show();
            objectRef.element = interfaceC428000GjbLIZ.LIZIZ();
            DraftMonitorLog.LIZIZ("AIGCDraftServiceImpl createRestoreDialog; end");
            return (Dialog) objectRef.element;
        }
        DraftMonitorLog.LIZIZ("AIGCDraftServiceImpl createRestoreDialog; draft null");
        return null;
    }

    @Override // X.C0JX3
    public final String getStatusTag(Context ctx, Integer num, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (num != null) {
            if (num.intValue() == 1) {
                i = R.string.__res_0x7f111ee6;
            } else if (num.intValue() != 4 && num.intValue() != 3) {
                if (num.intValue() == -1) {
                    if (AIGCRetryConfig.LIZ()) {
                        i = R.string.__res_0x7f110496;
                    } else {
                        i = R.string.__res_0x7f111ee4;
                    }
                } else {
                    return null;
                }
            } else if (DraftBoxSupportsAIAndTemplateReshoot.LIZIZ() && !z) {
                i = R.string.__res_0x7f117340;
            } else {
                i = R.string.__res_0x7f111ee7;
            }
            return ctx.getString(i);
        }
        return null;
    }

    @Override // X.C0JX3
    public final void buildDraft(final Activity activity, final AIGCStickerModel params, final Intent intent, final Function0<Unit> function0, final Function0<Unit> function02) {
        AIGCStickerModel aigcStickerModel;
        String coverPath;
        IExternalService orNull;
        IComposerService iComposerServiceComposerService;
        String coverPath2;
        IExternalService orNull2;
        IComposerService iComposerServiceComposerService2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        DraftMonitorLog.LIZIZ("AIGCDraftServiceImpl buildDraft; start");
        final String str = "AIGCDraftServiceImpl buildDraft; task_status =";
        final long jCurrentTimeMillis = System.currentTimeMillis();
        int taskStatus = params.getTaskStatus();
        if (taskStatus != -1) {
            if (taskStatus != 1) {
                if (taskStatus == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AIGCDraftServiceImpl buildDraft; task_status =");
                    sb.append(" COMPLETE; start composeIntent; src=");
                    sb.append(params.getSrcPath());
                    sb.append("; cover=");
                    sb.append(params.getCoverPath());
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    String srcPath = params.getSrcPath();
                    if (srcPath == null || (coverPath2 = params.getCoverPath()) == null) {
                        return;
                    }
                    C2268221DjV.LIZ().LJJIIZ();
                    AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(params.getDraftId());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AIGCDraftServiceImpl buildDraft; task_status =");
                    sb2.append(" COMPLETE; error has no draft");
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                    if (awemeDraftQueryDraft != null && (orNull2 = IExternalService.Companion.getOrNull()) != null && (iComposerServiceComposerService2 = orNull2.composerService()) != null) {
                        IComposerService.DefaultImpls.composeIntent$default(iComposerServiceComposerService2, activity, CreationDslKt.editor(new ALambdaS34S2100000_12(srcPath, params, coverPath2, 9)), null, null, CreationDslKt.callback(new ALambdaS0S1600100_12(intent, (Intent) awemeDraftQueryDraft, (AwemeDraft) activity, (Activity) "AIGCDraftServiceImpl buildDraft; task_status =", (String) params, (AIGCStickerModel) jCurrentTimeMillis, (long) function0, function02, (Function0<Unit>) 0)), 12, null);
                        return;
                    }
                    return;
                }
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AIGCDraftServiceImpl buildDraft; task_status =");
            sb3.append(" IN_PROGRESS; start composeIntent");
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
            String srcPath2 = params.getSrcPath();
            if (srcPath2 != null && (coverPath = params.getCoverPath()) != null && (orNull = IExternalService.Companion.getOrNull()) != null && (iComposerServiceComposerService = orNull.composerService()) != null) {
                IComposerService.DefaultImpls.composeIntent$default(iComposerServiceComposerService, activity, CreationDslKt.editor(new ALambdaS34S2100000_12(srcPath2, params, coverPath, 8)), null, null, CreationDslKt.callback(new Function1<CallbackDsl, Unit>() { // from class: com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl.buildDraft.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CallbackDsl callbackDsl) {
                        CallbackDsl callback = callbackDsl;
                        Intrinsics.checkNotNullParameter(callback, "$this$callback");
                        final Intent intent2 = intent;
                        callback.setIntentCallback(new IntentCallback() { // from class: com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl.buildDraft.2.1
                            @Override // com.ss.android.ugc.aweme.services.composer.publish.IntentCallback
                            public Intent defaultIntent() {
                                Intent intent3 = intent2;
                                if (intent3 != null) {
                                    return new Intent().putExtras(intent3);
                                }
                                return null;
                            }
                        });
                        final String str2 = str;
                        final AIGCStickerModel aIGCStickerModel = params;
                        final long j = jCurrentTimeMillis;
                        final Function0<Unit> function03 = function0;
                        final Function0<Unit> function04 = function02;
                        final Activity activity2 = activity;
                        callback.setEditCallback(new EditCallback() { // from class: com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl.buildDraft.2.2
                            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                            public boolean isRemainInIntent() {
                                return EditCallback.DefaultImpls.isRemainInIntent(this);
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                            public void onNavEditAction(boolean z) {
                                if (!z) {
                                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS840S0100000_9(activity2, 51));
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                            public void onIntentAction(Intent intent3) {
                                Intrinsics.checkNotNullParameter(intent3, "intent");
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(str2);
                                sb4.append(" IN_PROGRESS; onIntentAction");
                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                                final VideoPublishEditModel videoPublishEditModelLIZ = C2268221DjV.LIZ().LJIIZILJ().LIZ(intent3, "AigcDraftService");
                                videoPublishEditModelLIZ.aigcStickerModel = C2313071FZe.LIZ(aIGCStickerModel);
                                if (!C416000GCt.LIZ()) {
                                    AwemeDraft awemeDraftLJIIL = C2268221DjV.LIZ().LJIIZILJ().LJIIL(videoPublishEditModelLIZ, "AigcDraftService", "AigcDraftService");
                                    C2268221DjV.LIZ().LJJIIZ();
                                    DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                                    C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.AIGC, awemeDraftLJIIL, videoPublishEditModelLIZ, DraftVisibility.VISIBLE);
                                    final String str3 = str2;
                                    final long j2 = j;
                                    final Function0<Unit> function05 = function03;
                                    final Function0<Unit> function06 = function04;
                                    draftServiceOld.LJIL(true, c426320Ggt, null, new IDraftSaveCallback() { // from class: X.0GEf
                                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                                        public final void onDraftSaveSuccess() {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append(str3);
                                            sb5.append(" IN_PROGRESS; onDraftSaveSuccess");
                                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb5));
                                            AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
                                            AIGCDraftServiceImpl.LIZ().LJ(videoPublishEditModelLIZ.aigcStickerModel, j2, true, "photo_draft");
                                            Function0<Unit> function07 = function05;
                                            if (function07 != null) {
                                                function07.invoke();
                                            }
                                        }

                                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                                        public final void onDraftSaveFailed(String str4) {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append(str3);
                                            sb5.append(" IN_PROGRESS; onDraftSaveFailed; errorMsg = ");
                                            sb5.append(str4);
                                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb5));
                                            AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
                                            AIGCDraftServiceImpl.LIZ().LJ(videoPublishEditModelLIZ.aigcStickerModel, j2, false, "photo_draft");
                                            Function0<Unit> function07 = function06;
                                            if (function07 != null) {
                                                function07.invoke();
                                            }
                                        }
                                    });
                                    return;
                                }
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AIGCDraftServiceImpl$buildDraft$2$2$onIntentAction$1(videoPublishEditModelLIZ, str2, j, function03, function04, null), 2, null);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }), 12, null);
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("AIGCDraftServiceImpl buildDraft; task_status =");
        sb4.append(" ERROR;");
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
        if (C416000GCt.LIZ()) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null) {
                interfaceC765020TsvLIZ.LJJLIIIJL();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AIGCDraftServiceImpl$buildDraft$5$1(C0GGK.LIZ, params, null), 2, null);
                return;
            }
            return;
        }
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        AwemeDraft awemeDraftQueryDraft2 = draftServiceOld.queryDraft(params.getDraftId());
        if (awemeDraftQueryDraft2 != null) {
            C2313071FZe.LIZIZ(params, awemeDraftQueryDraft2.LJJIJ().getAigcStickerModel());
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraftQueryDraft2.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null) {
                C2313071FZe.LIZJ(aigcStickerModel, params);
            }
            draftServiceOld.LJ(DraftSaveFrom.AIGC.getUniqueCode(), DraftVisibility.VISIBLE, awemeDraftQueryDraft2);
            draftServiceOld.getDataWatcher().notifyDraftUpdate(awemeDraftQueryDraft2);
        }
    }
}
