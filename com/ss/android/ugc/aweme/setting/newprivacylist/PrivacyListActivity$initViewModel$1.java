package com.ss.android.ugc.aweme.setting.newprivacylist;

import X.C0XKL;
import X.C0XKN;
import X.C2396831IlS;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListActivity$initViewModel$1", f = "PrivacyListActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PrivacyListActivity$initViewModel$1 extends SuspendLambda implements Function2<EzPagingEvent.Success<C0XKL>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PrivacyListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyListActivity$initViewModel$1(PrivacyListActivity privacyListActivity, Continuation<? super PrivacyListActivity$initViewModel$1> continuation) {
        super(2, continuation);
        this.this$0 = privacyListActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PrivacyListActivity$initViewModel$1 privacyListActivity$initViewModel$1 = new PrivacyListActivity$initViewModel$1(this.this$0, continuation);
        privacyListActivity$initViewModel$1.L$0 = obj;
        return privacyListActivity$initViewModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<C0XKL> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EzPagingEvent.Success success = (EzPagingEvent.Success) this.L$0;
            if (success instanceof EzPagingEvent.Success.Refresh) {
                RecyclerView recyclerView = this.this$0.c;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(0, 0);
                }
            }
            if (this.this$0.Z3().size() == 0) {
                C0XKN c0xkn = this.this$0.g;
                if (c0xkn != null) {
                    c0xkn.LLLLLL(false, false);
                }
                this.this$0.X3(1);
            } else {
                C0XKN c0xkn2 = this.this$0.g;
                if (c0xkn2 != null) {
                    c0xkn2.LLLLLL(true, false);
                }
                this.this$0.X3(4);
            }
            int i = this.this$0.e;
            if (i == BlockType.NOT_SHOW.getType()) {
                numBoxInt = Boxing.boxInt(1);
            } else {
                if (i == BlockType.NOT_SEE.getType()) {
                    numBoxInt = Boxing.boxInt(2);
                }
                return Unit.INSTANCE;
            }
            if (numBoxInt != null) {
                int iIntValue = numBoxInt.intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        C2396831IlS c2396831IlS = C2396831IlS.LIZIZ;
                        List data = success.getData();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
                        Iterator it = data.iterator();
                        while (it.hasNext()) {
                            User user = ((C0XKL) it.next()).LIZ;
                            if (user == null || user.userNotSee != 1) {
                                user = null;
                            }
                            arrayList.add(user);
                        }
                        c2396831IlS.LIZLLL(iIntValue, arrayList);
                    }
                } else {
                    C2396831IlS c2396831IlS2 = C2396831IlS.LIZIZ;
                    List data2 = success.getData();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data2, 10));
                    Iterator it2 = data2.iterator();
                    while (it2.hasNext()) {
                        User user2 = ((C0XKL) it2.next()).LIZ;
                        if (user2 == null || user2.userNotShow != 2) {
                            user2 = null;
                        }
                        arrayList2.add(user2);
                    }
                    c2396831IlS2.LIZLLL(iIntValue, arrayList2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
