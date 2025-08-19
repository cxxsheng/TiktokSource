package com.ss.android.ugc.aweme.contact.synccontactnames.model;

import X.C19440310us;
import X.C1D5L;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesApi;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesModel$handleSyncRespAsync$1", f = "SyncContactFriendNamesModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class SyncContactFriendNamesModel$handleSyncRespAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SyncContactFriendNamesApi.SetFriendRemarksResponse $resp;
    public final /* synthetic */ List<UserLiteStruct> $selectedUserList;
    public int label;
    public final /* synthetic */ SyncContactFriendNamesModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncContactFriendNamesModel$handleSyncRespAsync$1(SyncContactFriendNamesModel syncContactFriendNamesModel, List<UserLiteStruct> list, SyncContactFriendNamesApi.SetFriendRemarksResponse setFriendRemarksResponse, Continuation<? super SyncContactFriendNamesModel$handleSyncRespAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = syncContactFriendNamesModel;
        this.$selectedUserList = list;
        this.$resp = setFriendRemarksResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SyncContactFriendNamesModel$handleSyncRespAsync$1(this.this$0, this.$selectedUserList, this.$resp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        User user;
        String strLIZ;
        Object next;
        IExternalContactService contactService;
        List<IMUser> listLJIIL;
        IExternalContactService contactService2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SyncContactFriendNamesModel syncContactFriendNamesModel = this.this$0;
            List<UserLiteStruct> list = this.$selectedUserList;
            SyncContactFriendNamesApi.SetFriendRemarksResponse setFriendRemarksResponse = this.$resp;
            syncContactFriendNamesModel.getClass();
            if (list != null) {
                for (final UserLiteStruct userLiteStruct : list) {
                    if (setFriendRemarksResponse != null) {
                        List<String> listLJJLIIIJLLLLLLLZ = setFriendRemarksResponse.LJJLIIIJLLLLLLLZ();
                        if (listLJJLIIIJLLLLLLLZ == null || !CollectionsKt___CollectionsKt.contains(listLJJLIIIJLLLLLLLZ, userLiteStruct.getUid())) {
                            List<String> listLJJLIIIJLJLI = setFriendRemarksResponse.LJJLIIIJLJLI();
                            if (listLJJLIIIJLJLI == null || !CollectionsKt___CollectionsKt.contains(listLJJLIIIJLJLI, userLiteStruct.getUid())) {
                            }
                        }
                    }
                    final String strLIZ2 = C19440310us.LIZ(userLiteStruct.mkey);
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    IIMService iIMService = IMProxy.get();
                    if (iIMService != null && (contactService = iIMService.getContactService()) != null && (listLJIIL = contactService.LJIIL("sync_contact_names", CollectionsKt__CollectionsKt.mutableListOf(userLiteStruct.getSecUid()))) != null) {
                        for (IMUser iMUser : listLJIIL) {
                            iMUser.setRemarkName(strLIZ2);
                            IIMService iIMService2 = IMProxy.get();
                            if (iIMService2 != null && (contactService2 = iIMService2.getContactService()) != null) {
                                contactService2.LJIILLIIL(iMUser);
                            }
                        }
                    }
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1033
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IUserService iUserService = C556160Lkp.LIZ;
                            String uid = userLiteStruct.getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            String secUid = userLiteStruct.getSecUid();
                            if (secUid == null) {
                                secUid = "";
                            }
                            iUserService.LJJJJL(new C10W7(uid, secUid, strLIZ2, ""));
                        }
                    });
                }
            }
            SyncContactFriendNamesModel syncContactFriendNamesModel2 = this.this$0;
            List<UserLiteStruct> list2 = this.$selectedUserList;
            List<String> listLJJLIIIJLJLI2 = this.$resp.LJJLIIIJLJLI();
            syncContactFriendNamesModel2.getClass();
            if (listLJJLIIIJLJLI2 != null) {
                for (Object obj2 : listLJJLIIIJLJLI2) {
                    String str = null;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((User) next).getUid(), obj2)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        user = (User) next;
                    } else {
                        user = null;
                    }
                    SyncContactFriendNamesFailedCache syncContactFriendNamesFailedCache = syncContactFriendNamesModel2.e;
                    if (user != null) {
                        str = user.mkey;
                    }
                    syncContactFriendNamesFailedCache.getClass();
                    if (str != null && (strLIZ = C19440310us.LIZ(str)) != null) {
                        ((Keva) syncContactFriendNamesFailedCache.LIZ.getValue()).storeString(str, strLIZ);
                    }
                }
            }
            List<String> listLJJLIIIJLLLLLLLZ2 = this.$resp.LJJLIIIJLLLLLLLZ();
            if (listLJJLIIIJLLLLLLLZ2 == null || listLJJLIIIJLLLLLLLZ2.isEmpty()) {
                SyncContactFriendNamesSyncBeat.LJ.getClass();
                ((C1D5L) SyncContactFriendNamesSyncBeat.LJI.getValue()).trigger();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
