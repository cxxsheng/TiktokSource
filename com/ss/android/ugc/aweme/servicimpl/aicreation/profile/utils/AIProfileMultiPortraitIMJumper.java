package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils;

import X.C1DRD;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC428000Gjb;
import Y.ACListenerS538S0100000_9;
import android.content.DialogInterface;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitSlotRoleType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes2.dex */
public final class AIProfileMultiPortraitIMJumper {
    public static Job LIZ;

    public static void LIZ(final FragmentActivity fragmentActivity, final AigcGenerationStruct aigcGenerationStruct) {
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = fragmentActivity.getString(R.string.__res_0x7f110493);
        c1drd.LIZ(fragmentActivity.getString(R.string.__res_0x7f110491), new ACListenerS538S0100000_9(aigcGenerationStruct, 6));
        c1drd.LIZIZ(fragmentActivity.getString(R.string.__res_0x7f11048e), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2

            @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1", f = "AIProfileMultiPortraitIMJumper.kt", i = {}, l = {278, 280, 295}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ FragmentActivity $activity;
                public final /* synthetic */ AigcGenerationStruct $data;
                public Object L$0;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AigcGenerationStruct aigcGenerationStruct, FragmentActivity fragmentActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$data = aigcGenerationStruct;
                    this.$activity = fragmentActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$data, this.$activity, continuation);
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
                            if (i != 2 && i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                    } else {
                        ResultKt.throwOnFailure(obj);
                        LoraRecordRepo loraRecordRepo = new LoraRecordRepo();
                        List<AigcGenerationStruct> listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.$data);
                        this.label = 1;
                        obj = loraRecordRepo.LJIIJ(listListOf, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    FragmentActivity fragmentActivity = this.$activity;
                    AigcGenerationStruct aigcGenerationStruct = this.$data;
                    if (((Boolean) obj).booleanValue()) {
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1 aIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1 = new AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1(fragmentActivity, aigcGenerationStruct, null);
                        this.L$0 = obj;
                        this.label = 2;
                        if (BuildersKt.withContext(main, aIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$2 aIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$2 = new AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$2(fragmentActivity, null);
                        this.L$0 = obj;
                        this.label = 3;
                        if (BuildersKt.withContext(main2, aIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                boolean z;
                Integer taskStatusImpl = aigcGenerationStruct.getTaskStatusImpl();
                int value = AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue();
                if (taskStatusImpl != null && taskStatusImpl.intValue() == value) {
                    z = true;
                } else {
                    z = false;
                }
                AIProfilePortraitMobUtils.LIZIZ(0, 1, ObjectExtKt.toInt(z), "click_delete_lora_ai_record_button");
                dialogInterface.dismiss();
                if (!NetworkUtils.isNetworkAvailable(fragmentActivity)) {
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = fragmentActivity.getString(R.string.__res_0x7f11b489);
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(fragmentActivity2, c677850Qbc).show();
                    return;
                }
                AIProfileMultiPortraitIMJumper.LIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(aigcGenerationStruct, fragmentActivity, null), 3, null);
            }
        });
        c1drd.LIZ.LJFF = 2;
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(fragmentActivity, 1450, c1drd);
        TextView textViewLIZ = interfaceC428000GjbLIZ.LIZ();
        if (textViewLIZ != null) {
            textViewLIZ.setGravity(8388659);
        }
        interfaceC428000GjbLIZ.show();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlinx.coroutines.Job] */
    public static void LIZIZ(FragmentActivity activity, AigcGenerationStruct data, List list, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Integer roleTypeImpl = data.getRoleTypeImpl();
        int value = AiPortraitSlotRoleType.AiPortraitSlotRoleTypeInitiator.getValue();
        if (roleTypeImpl != null && roleTypeImpl.intValue() == value) {
            z = true;
        } else {
            z = false;
        }
        boolean zAbAILoraMultiPortraitWithFriendsEntrance = AvOutsideServiceImpl.LIZ().abTestService().abAILoraMultiPortraitWithFriendsEntrance();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1(data, activity, objectRef3, z, zAbAILoraMultiPortraitWithFriendsEntrance, objectRef2, objectRef, list, str, null), 3, null);
    }
}
