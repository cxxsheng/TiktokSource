package com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest;

import X.C0LT3;
import X.C0LTB;
import X.C0LVD;
import X.C0LVE;
import X.C0LZN;
import X.C1745020vOz;
import X.C393520FOh;
import X.C552560Lf1;
import X.C556850Llw;
import X.C556930Lm4;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumSireCell$singleClick$1", f = "SharedAlbumSireCell.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SharedAlbumSireCell$singleClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $currentMessage;
    public final /* synthetic */ String $mediaID;
    public int label;
    public final /* synthetic */ SharedAlbumSireCell this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumSireCell$singleClick$1(Message message, String str, SharedAlbumSireCell sharedAlbumSireCell, Continuation<? super SharedAlbumSireCell$singleClick$1> continuation) {
        super(2, continuation);
        this.$currentMessage = message;
        this.$mediaID = str;
        this.this$0 = sharedAlbumSireCell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumSireCell$singleClick$1(this.$currentMessage, this.$mediaID, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        C556930Lm4 c556930Lm4;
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("singleClick conv_id: ");
            sb.append(this.$currentMessage.getConversationShortId());
            sb.append(" mediaId: ");
            sb.append(this.$mediaID);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb));
            SharedAlbumDataController sharedAlbumDataController = SharedAlbumDataController.LIZ;
            long conversationShortId = this.$currentMessage.getConversationShortId();
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.$mediaID);
            this.label = 1;
            sharedAlbumDataController.getClass();
            obj = SharedAlbumDataController.LIZLLL(conversationShortId, listListOf, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C393520FOh c393520FOh = (C393520FOh) obj;
        String str = this.$mediaID;
        SharedAlbumSireCell sharedAlbumSireCell = this.this$0;
        if (c393520FOh != null && c393520FOh.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<C556930Lm4> listLJFF = ((C0LTB) c393520FOh).LJFF();
            if (listLJFF != null) {
                c556930Lm4 = (C556930Lm4) CollectionsKt___CollectionsKt.firstOrNull((List) listLJFF);
            } else {
                c556930Lm4 = null;
            }
            C552560Lf1.LIZ.LIZIZ(str, c556930Lm4);
            if (c556930Lm4 != null) {
                C0LVE c0lve = new C0LVE();
                c0lve.LIZ.LIZIZ = String.valueOf(c556930Lm4.LIZIZ());
                String strLJ = c556930Lm4.LJ();
                C0LVD c0lvd = c0lve.LIZ;
                c0lvd.LIZ = strLJ;
                c0lvd.LIZLLL = sharedAlbumSireCell.j;
                Map<String, String> map = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "chat"));
                Intrinsics.checkNotNullParameter(map, "map");
                C0LVD c0lvd2 = c0lve.LIZ;
                c0lvd2.LIZJ = map;
                Context context = sharedAlbumSireCell.f;
                final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c556930Lm4);
                C0LZN.LIZ(context, new C0LT3(listMutableListOf) { // from class: X.0LSz
                    public final List<C556930Lm4> a;
                    public final MutableStateFlow<C0LT6> b;

                    @Override // X.C0LT3
                    public final boolean hasMore() {
                        return false;
                    }

                    @Override // X.C0LT3
                    public final boolean isLoading() {
                        return false;
                    }

                    @Override // X.C0LT3
                    public final void loadMore() {
                    }

                    @Override // X.C0LT3
                    public final MutableStateFlow Nh0() {
                        return this.b;
                    }

                    @Override // X.C0LT3
                    public final List<C556930Lm4> wc() {
                        return this.a;
                    }

                    @Override // kotlinx.coroutines.CoroutineScope
                    public final CoroutineContext getCoroutineContext() {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
                    }

                    {
                        Intrinsics.checkNotNullParameter(listMutableListOf, "data");
                        this.a = listMutableListOf;
                        this.b = StateFlowKt.MutableStateFlow(null);
                    }
                }, c0lvd2);
            } else {
                C1745020vOz.LJII(sharedAlbumSireCell.f, R.string.__res_0x7f114aa3, 0, 12);
                sharedAlbumSireCell.LJIJJ();
            }
        }
        SharedAlbumSireCell sharedAlbumSireCell2 = this.this$0;
        if (c393520FOh == null || !c393520FOh.LIZLLL()) {
            C1745020vOz.LJII(sharedAlbumSireCell2.f, R.string.__res_0x7f114aa6, 0, 12);
        }
        return Unit.INSTANCE;
    }
}
