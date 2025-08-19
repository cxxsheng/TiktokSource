package com.ss.android.ugc.aweme.im.sdk.group;

import X.C0FF8;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupCreateFragment$handleInjectUser$1", f = "GroupCreateFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupCreateFragment$handleInjectUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $secUidList;
    public int label;
    public final /* synthetic */ GroupCreateFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCreateFragment$handleInjectUser$1(List<String> list, GroupCreateFragment groupCreateFragment, Continuation<? super GroupCreateFragment$handleInjectUser$1> continuation) {
        super(2, continuation);
        this.$secUidList = list;
        this.this$0 = groupCreateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupCreateFragment$handleInjectUser$1(this.$secUidList, this.this$0, continuation);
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
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LJ = "GroupCreateFragment-handleInjectUser";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            List<String> list = this.$secUidList;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZLLL = list;
            final List<IMUser> listLJIJ = IMUserRepository.LJIJ(userRequestParam);
            final List<String> list2 = this.$secUidList;
            final GroupCreateFragment groupCreateFragment = this.this$0;
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0FaT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    if (!listLJIJ.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        List<String> list3 = list2;
                        List<IMUser> list4 = listLJIJ;
                        for (Object obj2 : list3) {
                            for (IMContact iMContact : list4) {
                                if (iMContact.getSecUid() != null && Intrinsics.areEqual(iMContact.getSecUid(), obj2)) {
                                    arrayList.add(iMContact);
                                }
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            IMUser iMUserClone = ((IMUser) next).clone();
                            if (i2 == 0) {
                                i = 29;
                            } else {
                                i = 30;
                            }
                            iMUserClone.setType(i);
                            arrayList2.add(iMUserClone);
                            i2 = i3;
                        }
                        RelationMemberListViewModel relationMemberListViewModelUV = groupCreateFragment.UV();
                        List<IMUser> injectUsers = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                        relationMemberListViewModelUV.getClass();
                        Intrinsics.checkNotNullParameter(injectUsers, "injectUsers");
                        relationMemberListViewModelUV.U = injectUsers;
                        relationMemberListViewModelUV.W = true;
                        relationMemberListViewModelUV.V = true;
                        relationMemberListViewModelUV.f10817X = "relevant";
                        groupCreateFragment.UV().V0 = false;
                        C396870FaU c396870FaU = groupCreateFragment.UV().b1;
                        if (c396870FaU != null) {
                            RelationMemberListViewModel relationMemberListViewModelUV2 = groupCreateFragment.UV();
                            List<IMContact> arrayList3 = c396870FaU.LIZ;
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList<>();
                            }
                            relationMemberListViewModelUV2.CO(arrayList3, c396870FaU.LIZIZ);
                        }
                    }
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
