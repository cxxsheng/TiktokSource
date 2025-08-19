package com.ss.android.ugc.aweme.mate.matelist.search;

import X.C194776112d;
import X.C375070EgQ;
import X.InterfaceC375080EgR;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.experiment.EnableSimpleMateListStyle;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$search$2$foundList$1", f = "MateSearchVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSearchVM$search$2$foundList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C375070EgQ>>, Object> {
    public final /* synthetic */ String $keyword;
    public int label;
    public final /* synthetic */ MateSearchVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSearchVM$search$2$foundList$1(MateSearchVM mateSearchVM, String str, Continuation<? super MateSearchVM$search$2$foundList$1> continuation) {
        super(2, continuation);
        this.this$0 = mateSearchVM;
        this.$keyword = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSearchVM$search$2$foundList$1(this.this$0, this.$keyword, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C375070EgQ>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C375070EgQ>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C375070EgQ>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<? extends InterfaceC375080EgR> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Function0<? extends List<? extends InterfaceC375080EgR>> function0 = this.this$0.g;
            if (function0 == null || (listEmptyList = function0.invoke()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            MateSearchVM mateSearchVM = this.this$0;
            String str = this.$keyword;
            mateSearchVM.getClass();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                User user = ((InterfaceC375080EgR) it.next()).getUser();
                Intrinsics.checkNotNullParameter(user, "user");
                IMUser iMUserFromUser = IMUser.Companion.fromUser(user);
                C194776112d.LIZ(iMUserFromUser);
                arrayList.add(iMUserFromUser);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10)), 16));
            for (Object obj2 : listEmptyList) {
                String uid = ((InterfaceC375080EgR) obj2).getUser().getUid();
                if (uid == null) {
                    uid = "";
                }
                linkedHashMap.put(uid, obj2);
            }
            List<IMUser> listSearchFollowIMUser = IMProxy.get().getContactService().searchFollowIMUser(arrayList, str, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search finish,im found:");
            sb.append(listSearchFollowIMUser.size());
            MateListUtils.LJFF(StringBuilderCache.release(sb));
            ArrayList arrayList2 = new ArrayList();
            for (IMUser iMUser : listSearchFollowIMUser) {
                InterfaceC375080EgR interfaceC375080EgR = (InterfaceC375080EgR) linkedHashMap.get(iMUser.getUid());
                if (interfaceC375080EgR != null) {
                    int searchType = iMUser.getSearchType();
                    if (!EnableSimpleMateListStyle.LIZ() || CollectionsKt__CollectionsKt.arrayListOf(5, 3).contains(Integer.valueOf(searchType))) {
                        C375070EgQ c375070EgQ = new C375070EgQ(interfaceC375080EgR.getUser());
                        c375070EgQ.LIZIZ = iMUser;
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        c375070EgQ.LIZJ = str;
                        arrayList2.add(c375070EgQ);
                    }
                }
            }
            return arrayList2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
