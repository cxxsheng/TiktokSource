package com.ss.android.ugc.aweme.interaction.clonex.service;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl$getFriendsList$job$1", f = "CloneXServiceBridgeImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CloneXServiceBridgeImpl$getFriendsList$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<ObservableEmitter<List<User>>> $emitter;
    public final /* synthetic */ Integer $recommendType;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CloneXServiceBridgeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneXServiceBridgeImpl$getFriendsList$job$1(CloneXServiceBridgeImpl cloneXServiceBridgeImpl, Integer num, Ref.ObjectRef<ObservableEmitter<List<User>>> objectRef, Continuation<? super CloneXServiceBridgeImpl$getFriendsList$job$1> continuation) {
        super(2, continuation);
        this.this$0 = cloneXServiceBridgeImpl;
        this.$recommendType = num;
        this.$emitter = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloneXServiceBridgeImpl$getFriendsList$job$1 cloneXServiceBridgeImpl$getFriendsList$job$1 = new CloneXServiceBridgeImpl$getFriendsList$job$1(this.this$0, this.$recommendType, this.$emitter, continuation);
        cloneXServiceBridgeImpl$getFriendsList$job$1.L$0 = obj;
        return cloneXServiceBridgeImpl$getFriendsList$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<IMUser> list;
        Object next;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CloneXServiceBridgeImpl cloneXServiceBridgeImpl = this.this$0;
            synchronized (cloneXServiceBridgeImpl) {
                if (cloneXServiceBridgeImpl.LIZ.isEmpty()) {
                    cloneXServiceBridgeImpl.LIZ = IMProxy.get().getContactService().LJIILIIL("CloneXServiceBridgeImpl-getAllFollowIMUsersSync");
                }
                list = cloneXServiceBridgeImpl.LIZ;
            }
            ArrayList arrayList = new ArrayList();
            try {
                Lazy lazy = CloneXApiService.LIZ;
                SsResponse<FamiliarUserList> ssResponseExecute = ((ICloneXApi) CloneXApiService.LIZ.getValue()).getFamiliarList(0, 100, this.$recommendType, 1, 0, 2, 0, false, true, null).execute();
                if (ssResponseExecute.isSuccessful()) {
                    ArrayList arrayList2 = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    FamiliarUserList familiarUserListBody = ssResponseExecute.body();
                    if (familiarUserListBody.status_code == 0) {
                        List<String> listLJJLIIIJLLLLLLLZ = familiarUserListBody.LJJLIIIJLLLLLLLZ();
                        if (listLJJLIIIJLLLLLLLZ == null) {
                            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
                        }
                        for (String str : listLJJLIIIJLLLLLLLZ) {
                            Iterator<T> it = list.iterator();
                            do {
                                next = null;
                                if (!it.hasNext()) {
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((IMUser) next).getUid(), str));
                            IMUser iMUser = (IMUser) next;
                            if (iMUser != null) {
                                IMUser.Companion.getClass();
                                User userLIZLLL = IMUser.Companion.LIZLLL(iMUser);
                                if (userLIZLLL != null) {
                                    linkedHashMap.put(str, userLIZLLL);
                                }
                            }
                            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                            if (longOrNull != null) {
                                arrayList2.add(Boxing.boxLong(longOrNull.longValue()));
                            }
                        }
                        this.this$0.getClass();
                        for (User user : CloneXServiceBridgeImpl.LJIILIIL(arrayList2)) {
                            String uid = user.getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            linkedHashMap.put(uid, user);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it2 = listLJJLIIIJLLLLLLLZ.iterator();
                        while (it2.hasNext()) {
                            User user2 = (User) linkedHashMap.get((String) it2.next());
                            if (user2 != null) {
                                arrayList3.add(user2);
                            }
                        }
                        arrayList.addAll(CollectionsKt___CollectionsKt.toList(arrayList3));
                        ObservableEmitter<List<User>> observableEmitter = this.$emitter.element;
                        if (observableEmitter != null) {
                            observableEmitter.onNext(arrayList);
                        }
                    } else {
                        ObservableEmitter<List<User>> observableEmitter2 = this.$emitter.element;
                        if (observableEmitter2 != null) {
                            observableEmitter2.onNext(CollectionsKt__CollectionsKt.emptyList());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.se.CloneXServiceBridgeImpl$getFriendsList$job$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                CoroutineScopeKt.cancel(coroutineScope, BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
