package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C980660bW9;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpOptV3;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper$addDialogTaskObservers$1$1", f = "NearbyC2DialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2DialogHelper$addDialogTaskObservers$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $diamondData;
    public final /* synthetic */ String $groupId;
    public final /* synthetic */ NearbyBottomDialogStruct $guideContext;
    public final /* synthetic */ NearbyHalfScreenStruct $halfStruct;
    public final /* synthetic */ String $viewId;
    public int label;
    public final /* synthetic */ NearbyC2DialogHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2DialogHelper$addDialogTaskObservers$1$1(NearbyC2DialogHelper nearbyC2DialogHelper, String str, String str2, NearbyHalfScreenStruct nearbyHalfScreenStruct, NearbyBottomDialogStruct nearbyBottomDialogStruct, String str3, Continuation<? super NearbyC2DialogHelper$addDialogTaskObservers$1$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyC2DialogHelper;
        this.$groupId = str;
        this.$viewId = str2;
        this.$halfStruct = nearbyHalfScreenStruct;
        this.$guideContext = nearbyBottomDialogStruct;
        this.$diamondData = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2DialogHelper$addDialogTaskObservers$1$1(this.this$0, this.$groupId, this.$viewId, this.$halfStruct, this.$guideContext, this.$diamondData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final NearbyHalfDialogManager nearbyHalfDialogManager = this.this$0.LIZIZ;
            final String str = this.$groupId;
            final String str2 = this.$viewId;
            final NearbyHalfScreenStruct halfStruct = this.$halfStruct;
            final C980660bW9 c980660bW9 = new C980660bW9(this.$guideContext, this.$diamondData, 2);
            nearbyHalfDialogManager.getClass();
            Intrinsics.checkNotNullParameter(halfStruct, "halfStruct");
            new Runnable() { // from class: X.0bWA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<C980660bW9> mutableLiveData;
                    boolean z;
                    NearbyDiamondVM nearbyDiamondVM;
                    MutableLiveData<C980660bW9> mutableLiveData2;
                    MutableLiveData<C980660bW9> mutableLiveData3;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!Intrinsics.areEqual(str, "top_tab_area") && !Intrinsics.areEqual(str, "life_header_tool_entrance")) {
                        C972830bJW<DiamondPropsCacheManager> c972830bJW = DiamondPropsCacheManager.LJFF;
                        DiamondPropsCacheManager diamondPropsCacheManagerLIZ = C980630bW6.LIZ(nearbyHalfDialogManager.c);
                        if (diamondPropsCacheManagerLIZ != null) {
                            String str3 = str2;
                            String str4 = "";
                            if (str3 == null) {
                                str3 = "";
                            }
                            String str5 = str;
                            if (str5 != null) {
                                str4 = str5;
                            }
                            Pair<DiamondPropsCacheData, Boolean> pairLIZLLL = diamondPropsCacheManagerLIZ.LIZLLL(str3, str4, nearbyHalfDialogManager.a.isFull());
                            if (pairLIZLLL != null) {
                                NearbyHalfScreenStruct nearbyHalfScreenStruct = halfStruct;
                                NearbyHalfDialogManager nearbyHalfDialogManager2 = nearbyHalfDialogManager;
                                C980660bW9 c980660bW92 = c980660bW9;
                                String str6 = str;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getTriggerTask: ");
                                if (pairLIZLLL.getFirst() != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                sb.append("  ");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                StringBuilderCache.release(sb);
                                nearbyHalfScreenStruct.setPreParse(pairLIZLLL.getSecond().booleanValue());
                                if (pairLIZLLL.getFirst() != null) {
                                    if (nearbyHalfScreenStruct.getDataFrom() == 0 || nearbyHalfScreenStruct.getDataFrom() == 1) {
                                        nearbyHalfScreenStruct.setDataFrom(4);
                                    }
                                    NearbyDiamondVM nearbyDiamondVM2 = nearbyHalfDialogManager2.i;
                                    if (nearbyDiamondVM2 != null && (mutableLiveData3 = nearbyDiamondVM2.z) != null) {
                                        c980660bW92.LJ = pairLIZLLL.getFirst();
                                        C635702Tg.LIZ(mutableLiveData3, c980660bW92);
                                        return;
                                    }
                                    return;
                                }
                                if (!((Boolean) NearbyHalfFmpOptV3.LIZ.getValue()).booleanValue() || str6 == null || (nearbyDiamondVM = nearbyHalfDialogManager2.i) == null || (mutableLiveData2 = nearbyDiamondVM.z) == null) {
                                    return;
                                }
                                c980660bW92.LIZLLL = str6;
                                C635702Tg.LIZ(mutableLiveData2, c980660bW92);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    NearbyDiamondVM nearbyDiamondVM3 = nearbyHalfDialogManager.i;
                    if (nearbyDiamondVM3 == null || (mutableLiveData = nearbyDiamondVM3.z) == null) {
                        return;
                    }
                    C980660bW9 c980660bW93 = c980660bW9;
                    c980660bW93.LIZLLL = str;
                    C635702Tg.LIZ(mutableLiveData, c980660bW93);
                }
            }.run();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
