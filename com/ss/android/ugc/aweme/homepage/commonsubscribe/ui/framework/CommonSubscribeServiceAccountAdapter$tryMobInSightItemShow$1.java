package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework;

import X.C1227770hwi;
import X.C394950FTu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework.CommonSubscribeServiceAccountAdapter$tryMobInSightItemShow$1", f = "CommonSubscribeServiceAccountAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CommonSubscribeServiceAccountAdapter$tryMobInSightItemShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CommonSubscribeServiceAccountAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribeServiceAccountAdapter$tryMobInSightItemShow$1(CommonSubscribeServiceAccountAdapter commonSubscribeServiceAccountAdapter, Continuation<? super CommonSubscribeServiceAccountAdapter$tryMobInSightItemShow$1> continuation) {
        super(2, continuation);
        this.this$0 = commonSubscribeServiceAccountAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSubscribeServiceAccountAdapter$tryMobInSightItemShow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        C394950FTu c394950FTu;
        DuxTextView duxTextView;
        CharSequence text;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!C1227770hwi.LIZLLL(0.0f, 1, this.this$0.a, true)) {
                return Unit.INSTANCE;
            }
            CommonSubscribeServiceAccountAdapter commonSubscribeServiceAccountAdapter = this.this$0;
            int i = 0;
            for (Object obj2 : commonSubscribeServiceAccountAdapter.b) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ServiceAccount serviceAccount = (ServiceAccount) obj2;
                if (!commonSubscribeServiceAccountAdapter.d.contains(serviceAccount.getId()) && (layoutManager = commonSubscribeServiceAccountAdapter.a.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null && C1227770hwi.LIZLLL(0.0f, 1, viewFindViewByPosition, true) && !commonSubscribeServiceAccountAdapter.d.contains(serviceAccount.getId())) {
                    commonSubscribeServiceAccountAdapter.d.add(serviceAccount.getId());
                    RecyclerView.ViewHolder childViewHolder = commonSubscribeServiceAccountAdapter.a.getChildViewHolder(viewFindViewByPosition);
                    String string = null;
                    if ((childViewHolder instanceof C394950FTu) && (c394950FTu = (C394950FTu) childViewHolder) != null && (duxTextView = c394950FTu.c) != null && (text = duxTextView.getText()) != null) {
                        string = text.toString();
                    }
                    String id = serviceAccount.getId();
                    String name = serviceAccount.getName();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("notice_id", id);
                    eventMapBuilderNewBuilder.appendParam("notice_name", name);
                    eventMapBuilderNewBuilder.appendParam("notice_status", string);
                    eventMapBuilderNewBuilder.appendParam("platform", "android");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_manage_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "trackNoticeManageCellShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
                i = i2;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
