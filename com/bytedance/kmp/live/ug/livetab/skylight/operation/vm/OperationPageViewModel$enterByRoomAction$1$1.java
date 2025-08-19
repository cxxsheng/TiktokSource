package com.bytedance.kmp.live.ug.livetab.skylight.operation.vm;

import X.C371930EbM;
import X.C384840EwB;
import X.C384850EwC;
import X.C385390Ex4;
import X.C385400Ex5;
import X.C922640a0Z;
import X.InterfaceC384830EwA;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationSingleRoom;
import com.bytedance.kmp.live.commonui.uiinfo.ExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.OperationPageViewModel$enterByRoomAction$1$1", f = "OperationPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class OperationPageViewModel$enterByRoomAction$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $itemType;
    public final /* synthetic */ Map<String, String> $newMap;
    public final /* synthetic */ Room $room;
    public int label;
    public final /* synthetic */ C385390Ex4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationPageViewModel$enterByRoomAction$1$1(Room room, C385390Ex4 c385390Ex4, int i, Map<String, String> map, Continuation<? super OperationPageViewModel$enterByRoomAction$1$1> continuation) {
        super(2, continuation);
        this.$room = room;
        this.this$0 = c385390Ex4;
        this.$itemType = i;
        this.$newMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OperationPageViewModel$enterByRoomAction$1$1(this.$room, this.this$0, this.$itemType, this.$newMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String string;
        String str3;
        List<OperationCard> list;
        Room room;
        C385400Ex5 c385400Ex5LIZ;
        C385400Ex5 c385400Ex5LIZ2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C384840EwB c384840EwB = C384840EwB.LIZIZ;
            Room room2 = this.$room;
            C385390Ex4 c385390Ex4 = this.this$0;
            InterfaceC384830EwA interfaceC384830EwA = c385390Ex4.a;
            int i = this.$itemType;
            List<FeedItem> data = c385390Ex4.d.LJ.LIZJ();
            Intrinsics.checkNotNullParameter(room2, "<this>");
            Intrinsics.checkNotNullParameter(data, "data");
            List listLIZLLL = ExtKt.LIZLLL(i, ExtKt.LIZ(i, data));
            ArrayList arrayList = (ArrayList) listLIZLLL;
            int iIndexOf = arrayList.indexOf(String.valueOf(room2.LIZ));
            if (interfaceC384830EwA == null || (c385400Ex5LIZ2 = interfaceC384830EwA.LIZ()) == null || (str = c385400Ex5LIZ2.LIZIZ) == null) {
                str = "homepage_tablive";
            }
            if (interfaceC384830EwA == null || (c385400Ex5LIZ = interfaceC384830EwA.LIZ()) == null || (str2 = c385400Ex5LIZ.LIZIZ) == null) {
                str2 = "operation_people_like";
            }
            String strValueOf = String.valueOf(room2.LIZ);
            User user = room2.LJII;
            if (user == null || (string = Long.valueOf(user.LIZ).toString()) == null) {
                string = "0";
            }
            long j = room2.LIZ;
            Iterator<T> it = data.iterator();
            loop0: while (true) {
                if (it.hasNext()) {
                    FeedItem feedItem = (FeedItem) it.next();
                    if (feedItem.LIZ == 23) {
                        OperationBanner operationBanner = feedItem.LJFF;
                        if (operationBanner != null && (list = operationBanner.LIZ) != null) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                OperationSingleRoom operationSingleRoom = ((OperationCard) it2.next()).LIZJ;
                                if (operationSingleRoom != null && (room = operationSingleRoom.LIZIZ) != null && room.LIZ == j) {
                                    str3 = feedItem.LIZIZ;
                                    break loop0;
                                }
                            }
                        }
                    } else {
                        Room room3 = feedItem.LIZJ;
                        if (room3 != null && room3.LIZ == j) {
                            str3 = feedItem.LIZIZ;
                            break;
                        }
                    }
                } else {
                    str3 = "";
                    break;
                }
            }
            C384850EwC c384850EwC = new C384850EwC(C371930EbM.LIZ(room2), C371930EbM.LIZIZ(room2));
            if (iIndexOf < 0 || arrayList.size() <= 1) {
                listLIZLLL = null;
            }
            c384840EwB.LJIIL(new C922640a0Z(str, str2, strValueOf, string, listLIZLLL, str3, c384850EwC), this.$newMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
