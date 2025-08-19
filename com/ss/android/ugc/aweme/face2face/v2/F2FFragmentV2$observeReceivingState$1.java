package com.ss.android.ugc.aweme.face2face.v2;

import X.C1835810xlQ;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.VideoReceivingState;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareMessageStruct;
import com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FReceivingVideoDialogFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2$observeReceivingState$1", f = "F2FFragmentV2.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class F2FFragmentV2$observeReceivingState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ F2FFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FFragmentV2$observeReceivingState$1(F2FFragmentV2 f2FFragmentV2, Continuation<? super F2FFragmentV2$observeReceivingState$1> continuation) {
        super(2, continuation);
        this.this$0 = f2FFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FFragmentV2$observeReceivingState$1(this.this$0, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            SharedFlow sharedFlowAsSharedFlow = FlowKt.asSharedFlow(this.this$0.getVm().x);
            final F2FFragmentV2 f2FFragmentV2 = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0lp9
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    DialogFragment dialogFragment;
                    User user;
                    final String uid;
                    User user2;
                    Map map = (Map) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("videoReceivingStateFlow collect + ");
                    sb.append(map);
                    sb.append(" F2fOnboardingGuideDialog.isShow() ");
                    sb.append(((C1355310lGQ) f2FFragmentV2.x.getValue()).a);
                    RelationLog.i("F2FFragmentV2", StringBuilderCache.release(sb));
                    if (((C1355310lGQ) f2FFragmentV2.x.getValue()).a) {
                        return Unit.INSTANCE;
                    }
                    Set<Map.Entry> setEntrySet = map.entrySet();
                    final F2FFragmentV2 f2FFragmentV22 = f2FFragmentV2;
                    for (Map.Entry entry : setEntrySet) {
                        int i2 = C558840Lp9.LIZ[((VideoReceivingState) entry.getValue()).ordinal()];
                        boolean z = false;
                        if (i2 != 1) {
                            if (i2 != 2 && i2 != 3) {
                                if (i2 == 4) {
                                    String shareId = (String) entry.getKey();
                                    F2FUserViewModel vm = f2FFragmentV22.getVm();
                                    vm.getClass();
                                    Intrinsics.checkNotNullParameter(shareId, "shareId");
                                    InstantShareMessageStruct instantShareMessageStruct = (InstantShareMessageStruct) ((LinkedHashMap) vm.v).get(shareId);
                                    if (instantShareMessageStruct != null && (user = instantShareMessageStruct.getUser()) != null && (uid = user.getUid()) != null && !Intrinsics.areEqual(f2FFragmentV22.getVm().f9726m.getValue(), Boolean.TRUE)) {
                                        if (f2FFragmentV22.isVisible() && f2FFragmentV22.getLifecycle().getCurrentState().compareTo(Lifecycle.State.STARTED) >= 0) {
                                            z = true;
                                            IIMService iIMService = IMProxy.get();
                                            Function1<C1835810xlQ, Unit> function1 = new Function1<C1835810xlQ, Unit>() { // from class: com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2$tryToShowIMDialog$enterChatCallback$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(C1835810xlQ c1835810xlQ) {
                                                    Object systemService;
                                                    C1835810xlQ c1835810xlQ2 = c1835810xlQ;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("error: ");
                                                    sb2.append(c1835810xlQ2);
                                                    RelationLog.i("F2FFragmentV2", StringBuilderCache.release(sb2));
                                                    if (c1835810xlQ2 == null) {
                                                        F2FFragmentV2 f2FFragmentV23 = f2FFragmentV22;
                                                        f2FFragmentV23.q = uid;
                                                        f2FFragmentV23.getClass();
                                                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                                        if (currentActivity != null) {
                                                            systemService = currentActivity.getSystemService("vibrator");
                                                        } else {
                                                            systemService = null;
                                                        }
                                                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                                        Vibrator vibrator = (Vibrator) systemService;
                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                            vibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 50}, new int[]{0, 64}, -1));
                                                        } else {
                                                            vibrator.vibrate(new long[]{0, 50}, -1);
                                                        }
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            IExternalConversationService conversationService = iIMService.getConversationService();
                                            Context context = f2FFragmentV22.getContext();
                                            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                                            c0lkr.LIZIZ = uid;
                                            c0lkr.LJI = "f2f_video_share_receive";
                                            c0lkr.LJII = "f2f_video_share_receive";
                                            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                                            businessExtra.setNeedHalfScreen(true);
                                            c0lkr.LJIIIIZZ = businessExtra;
                                            conversationService.LJIILL(context, c0lkr.LIZ(), function1);
                                        }
                                        f2FFragmentV22.getVm().el1(shareId, !z);
                                    }
                                }
                            } else {
                                C558800Lp5 c558800Lp5 = F2FReceivingVideoDialogFragment.Companion;
                                FragmentManager childFragmentManager = f2FFragmentV22.getChildFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                                String shareId2 = (String) entry.getKey();
                                c558800Lp5.getClass();
                                Intrinsics.checkNotNullParameter(shareId2, "shareId");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("F2FReceivingVideoDialogFragment");
                                sb2.append(shareId2);
                                Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb2));
                                if ((fragmentFindFragmentByTag instanceof F2FReceivingVideoDialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                                    dialogFragment.dismissAllowingStateLoss();
                                }
                            }
                        } else {
                            String shareId3 = (String) entry.getKey();
                            f2FFragmentV22.getClass();
                            RelationLog.i("F2FFragmentV2", "tryToShowReceivingVideoDialogFragment");
                            F2FUserViewModel vm2 = f2FFragmentV22.getVm();
                            vm2.getClass();
                            Intrinsics.checkNotNullParameter(shareId3, "shareId");
                            if (!vm2.w.contains(shareId3)) {
                                F2FUserViewModel vm3 = f2FFragmentV22.getVm();
                                vm3.getClass();
                                InstantShareMessageStruct instantShareMessageStruct2 = (InstantShareMessageStruct) ((LinkedHashMap) vm3.v).get(shareId3);
                                if (instantShareMessageStruct2 != null && (user2 = instantShareMessageStruct2.getUser()) != null && !Intrinsics.areEqual(f2FFragmentV22.getVm().f9726m.getValue(), Boolean.TRUE)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("user = ");
                                    sb3.append(user2.getUid());
                                    RelationLog.i("F2FFragmentV2", StringBuilderCache.release(sb3));
                                    C558800Lp5 c558800Lp52 = F2FReceivingVideoDialogFragment.Companion;
                                    FragmentManager childFragmentManager2 = f2FFragmentV22.getChildFragmentManager();
                                    Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
                                    c558800Lp52.getClass();
                                    if (shareId3.length() != 0) {
                                        F2FReceivingVideoDialogFragment f2FReceivingVideoDialogFragment = new F2FReceivingVideoDialogFragment();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("share_id", shareId3);
                                        bundle.putSerializable("user", user2);
                                        f2FReceivingVideoDialogFragment.setArguments(bundle);
                                        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager2.beginTransaction();
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("F2FReceivingVideoDialogFragment");
                                        sb4.append(shareId3);
                                        fragmentTransactionBeginTransaction.add(f2FReceivingVideoDialogFragment, StringBuilderCache.release(sb4));
                                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                                        F2FUserViewModel vm4 = f2FFragmentV22.getVm();
                                        vm4.getClass();
                                        vm4.w.add(shareId3);
                                    }
                                }
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (sharedFlowAsSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
