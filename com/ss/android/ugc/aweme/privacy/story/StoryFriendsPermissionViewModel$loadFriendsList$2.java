package com.ss.android.ugc.aweme.privacy.story;

import X.C097R;
import X.C375020EgL;
import X.C375030EgM;
import X.C375050EgO;
import X.C375060EgP;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.model.DataSource;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.model.SortSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionViewModel$loadFriendsList$2", f = "StoryFriendsPermissionViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StoryFriendsPermissionViewModel$loadFriendsList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ C375060EgP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFriendsPermissionViewModel$loadFriendsList$2(C375060EgP c375060EgP, Continuation<? super StoryFriendsPermissionViewModel$loadFriendsList$2> continuation) {
        super(2, continuation);
        this.this$0 = c375060EgP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoryFriendsPermissionViewModel$loadFriendsList$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        C375060EgP c375060EgP;
        int i;
        int i2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    c375060EgP = (C375060EgP) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.this$0.c.postValue(new C375020EgL());
                c375060EgP = this.this$0;
                C097R c097r = new C097R();
                PermissionDialogConfig permissionDialogConfig = c375060EgP.a;
                List<DataSource> list = permissionDialogConfig.LJIIIIZZ;
                List<SortSource> list2 = permissionDialogConfig.LJIIJ;
                boolean z = permissionDialogConfig.LJIIIZ;
                ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(c375060EgP, 387);
                this.L$0 = c375060EgP;
                this.label = 1;
                obj = C097R.LIZIZ(c097r, list, list2, z, aLambdaS839S0100000_8, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Pair pair = (Pair) obj;
            List list3 = (List) pair.getFirst();
            Map<? extends String, ? extends Boolean> map = (Map) pair.getSecond();
            ((ArrayList) c375060EgP.g).clear();
            ((ArrayList) c375060EgP.g).addAll(list3);
            MutableLiveData<Integer> mutableLiveData = c375060EgP.j;
            if (map.isEmpty()) {
                i = 0;
            } else {
                Iterator<Map.Entry<? extends String, ? extends Boolean>> it = map.entrySet().iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((Boolean) it.next().getValue()).booleanValue()) {
                        i++;
                    }
                }
            }
            mutableLiveData.postValue(Boxing.boxInt(i));
            MutableLiveData<Integer> mutableLiveData2 = c375060EgP.l;
            if (map.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<Map.Entry<? extends String, ? extends Boolean>> it2 = map.entrySet().iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if (!((Boolean) it2.next().getValue()).booleanValue()) {
                        i2++;
                    }
                }
            }
            mutableLiveData2.postValue(Boxing.boxInt(i2));
            ((LinkedHashMap) c375060EgP.h).clear();
            c375060EgP.h.putAll(map);
            c375060EgP.c.postValue(new C375050EgO(c375060EgP.g, false));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pri.sto2.StoryFriendsPermissionViewModel$loadFriendsList$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C375060EgP c375060EgP2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            c375060EgP2.c.postValue(new C375030EgM(thM1869exceptionOrNullimpl.toString()));
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
