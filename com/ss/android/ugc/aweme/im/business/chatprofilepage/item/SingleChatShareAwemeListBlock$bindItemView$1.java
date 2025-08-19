package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.C0FSV;
import X.C394640FSp;
import Y.ACListenerS21S0200000_8;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatShareAwemeListBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgListView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatShareAwemeListBlock$bindItemView$1", f = "SingleChatShareAwemeListBlock.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleChatShareAwemeListBlock$bindItemView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SingleChatShareAwemeListBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatShareAwemeListBlock$bindItemView$1(SingleChatShareAwemeListBlock singleChatShareAwemeListBlock, Continuation<? super SingleChatShareAwemeListBlock$bindItemView$1> continuation) {
        super(2, continuation);
        this.this$0 = singleChatShareAwemeListBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleChatShareAwemeListBlock$bindItemView$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZ;
        MutableSharedFlow mutableSharedFlowLJIIIIZZ;
        Flow flowFilterNotNull;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C394640FSp c394640FSp = this.this$0.d;
            if (c394640FSp != null) {
                objLIZ = c394640FSp.LIZ(C0FSV.class);
            } else {
                objLIZ = null;
            }
            C0FSV c0fsv = (C0FSV) objLIZ;
            if (c0fsv != null && (mutableSharedFlowLJIIIIZZ = c0fsv.LJIIIIZZ()) != null && (flowFilterNotNull = FlowKt.filterNotNull(mutableSharedFlowLJIIIIZZ)) != null) {
                final SingleChatShareAwemeListBlock singleChatShareAwemeListBlock = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0FXZ
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        int i2;
                        String conversationId;
                        SingleChatShareAwemeListBlock singleChatShareAwemeListBlock2 = singleChatShareAwemeListBlock;
                        int i3 = 8;
                        if (singleChatShareAwemeListBlock2.LJJIJL((IMUser) obj2)) {
                            if (!singleChatShareAwemeListBlock2.x) {
                                Object value = singleChatShareAwemeListBlock2.v.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                ((TextView) value).setText(R.string.__res_0x7f113cdb);
                                int screenWidth = UIUtils.getScreenWidth(singleChatShareAwemeListBlock2.LJIILJJIL().getContext());
                                if (screenWidth > UExKt.LIZIZ(528)) {
                                    i2 = 5;
                                } else {
                                    i2 = 4;
                                }
                                int iLIZIZ = (((screenWidth - UExKt.LIZIZ(32)) - singleChatShareAwemeListBlock2.LJJIJIL(32)) - (UExKt.LIZIZ(8) * (i2 - 1))) / i2;
                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(singleChatShareAwemeListBlock2.f3733t);
                                Object value2 = singleChatShareAwemeListBlock2.w.getValue();
                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                SpecificMsgListView specificMsgListView = (SpecificMsgListView) value2;
                                if (conversationLJII != null) {
                                    conversationId = conversationLJII.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                C395790FXa c395790FXa = new C395790FXa();
                                c395790FXa.LIZ = 3;
                                c395790FXa.LIZIZ = i2;
                                c395790FXa.LIZJ = iLIZIZ;
                                c395790FXa.LIZLLL = (int) ((iLIZIZ / 75.0f) * 102);
                                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(C575280MaZ.LIZ);
                                Intrinsics.checkNotNullParameter(intArray, "<set-?>");
                                c395790FXa.LJ = intArray;
                                specificMsgListView.LIZJ(conversationId, c395790FXa);
                                Object value3 = singleChatShareAwemeListBlock2.w.getValue();
                                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                ((SpecificMsgListView) value3).LIZLLL();
                                singleChatShareAwemeListBlock2.x = true;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(singleChatShareAwemeListBlock2.LJIILJJIL(), new ACListenerS21S0200000_8(singleChatShareAwemeListBlock2, conversationLJII, 17));
                            }
                            i3 = 0;
                        }
                        singleChatShareAwemeListBlock2.LJJIIJ(i3);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowFilterNotNull.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
