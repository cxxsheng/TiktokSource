package com.bytedance.kmp.live.ug.livetab.skylight.operation.page.context;

import X.C384740Ew1;
import X.C384770Ew4;
import X.C384900EwH;
import X.C385400Ex5;
import X.C921403c9;
import X.InterfaceC384830EwA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.common.context.IUIContext;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationSingleRoom;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class OperationPageContext implements InterfaceC384830EwA {
    public Function3<? super FeedItem, ? super Integer, ? super Map<String, ? extends Object>, Unit> LIZ;
    public Function3<? super Room, ? super Integer, ? super Map<String, ? extends Object>, Unit> LIZIZ;
    public C385400Ex5 LIZJ;
    public float LIZLLL = 0;
    public String LJ = "";
    public int LJFF;

    @Override // X.InterfaceC384830EwA
    public final void LIZIZ(String rid) {
        Intrinsics.checkNotNullParameter(rid, "rid");
    }

    @Override // X.InterfaceC384830EwA
    public final C385400Ex5 LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC384830EwA
    public final Function3<FeedItem, Integer, Map<String, ? extends Object>, Unit> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC384830EwA
    public final float LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC384830EwA
    public final Function3<Room, Integer, Map<String, ? extends Object>, Unit> LJI() {
        return this.LIZIZ;
    }

    public OperationPageContext() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // X.InterfaceC384830EwA
    public final void LIZLLL(int i) {
        this.LJFF = i;
    }

    @Override // X.InterfaceC384830EwA
    public final void setFinishToast(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LJ = toast;
    }

    @DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.operation.page.context.OperationPageContext$1", f = "OperationPageContext.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.live.ug.livetab.skylight.operation.page.context.OperationPageContext$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OperationPageContext.this.new AnonymousClass1(continuation);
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
                OperationPageContext operationPageContext = OperationPageContext.this;
                IUIContext iUIContextLIZIZ = C921403c9.LIZIZ();
                operationPageContext.LIZLLL = iUIContextLIZIZ.LJJIJIIJIL(iUIContextLIZIZ.getScreenWidth());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC384830EwA
    public final void LJFF(C384900EwH params) {
        String str;
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        C384740Ew1 c384740Ew1 = new C384740Ew1();
        C385400Ex5 c385400Ex5 = this.LIZJ;
        String str3 = "";
        if (c385400Ex5 == null || (str = c385400Ex5.LIZIZ) == null) {
            str = "";
        }
        c384740Ew1.LIZ = str;
        C385400Ex5 c385400Ex52 = this.LIZJ;
        if (c385400Ex52 != null && (str2 = c385400Ex52.LIZJ) != null) {
            str3 = str2;
        }
        c384740Ew1.LIZIZ = str3;
        c384740Ew1.LIZJ = Long.valueOf(params.LIZ);
        String anchorId = params.LIZIZ;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        c384740Ew1.LIZLLL = anchorId;
        String requestId = params.LIZJ;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        c384740Ew1.LJFF = requestId;
        String str4 = params.LIZLLL;
        if (str4.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c384740Ew1.LIZ("recommend_reason", str4);
        }
        String str5 = params.LJ;
        if (str5.length() > 0) {
            c384740Ew1.LIZ("layout_type", str5);
        }
        String str6 = params.LJFF;
        if (str6.length() > 0) {
            c384740Ew1.LIZ("supply_type", str6);
        }
        C384770Ew4.LIZ.LIZ("livesdk_content_operation_page_click", c384740Ew1);
    }

    @Override // X.InterfaceC384830EwA
    public final int LJII(OperationBanner operationBanner) {
        int iIndexOf;
        int i;
        Room room;
        Long lValueOf;
        String str;
        if (this.LJFF <= 0) {
            Long lValueOf2 = null;
            try {
                C385400Ex5 c385400Ex5 = this.LIZJ;
                if (c385400Ex5 != null && (str = c385400Ex5.LIZ) != null) {
                    lValueOf2 = Long.valueOf(Long.parseLong(str));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.km.l.ug.liv254.sky.ope3.pag.con5.OperationPageContext", "getBannerInitIndex", "java/lang/Exception", ProfileManager.VERSION);
                lValueOf2 = 0L;
            }
            if (operationBanner != null) {
                List<OperationCard> list = operationBanner.LIZ;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        OperationSingleRoom operationSingleRoom = ((OperationCard) it.next()).LIZJ;
                        if (operationSingleRoom != null && (room = operationSingleRoom.LIZIZ) != null && (lValueOf = Long.valueOf(room.LIZ)) != null) {
                            arrayList.add(lValueOf);
                        }
                    }
                    iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Long>) arrayList, lValueOf2);
                } else {
                    iIndexOf = -1;
                    if (operationBanner != null) {
                    }
                }
                int i2 = operationBanner.LIZIZ;
                if (i2 > 0) {
                    int i3 = 1073741823 % i2;
                    if (iIndexOf > 0) {
                        i = (1073741823 - i3) + iIndexOf;
                    } else {
                        i = 1073741823 - i3;
                    }
                    this.LJFF = i;
                }
            }
            return this.LJFF;
        }
        return this.LJFF;
    }
}
