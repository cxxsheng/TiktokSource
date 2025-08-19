package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C2199921Awd;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.AddWatchLaterPresenter$upsertWatchLater$1", f = "AddWatchLaterModule.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AddWatchLaterPresenter$upsertWatchLater$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ AbstractC2228708hW $itemView;
    public final /* synthetic */ LandscapeActivityVM $vm;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddWatchLaterPresenter$upsertWatchLater$1(Context context, Aweme aweme, AbstractC2228708hW abstractC2228708hW, LandscapeActivityVM landscapeActivityVM, Continuation<? super AddWatchLaterPresenter$upsertWatchLater$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$aweme = aweme;
        this.$itemView = abstractC2228708hW;
        this.$vm = landscapeActivityVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddWatchLaterPresenter$upsertWatchLater$1(this.$context, this.$aweme, this.$itemView, this.$vm, continuation);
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
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
            Context context = this.$context;
            Aweme aweme = this.$aweme;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", this.$vm.g1);
            linkedHashMap.put("enter_method", "long_press");
            linkedHashMap.put("toast_enter_method", "long_press_toast");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("turn", ProfileManager.VERSION);
            linkedHashMap.put("extras", linkedHashMap2);
            this.label = 1;
            obj = c2199921Awd.LIZ(context, aweme, false, false, linkedHashMap, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            this.$itemView.setText("已添加");
        }
        return Unit.INSTANCE;
    }
}
