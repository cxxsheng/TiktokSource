package kotlin.jvm.internal;

import X.AbstractC1460180nzZ;
import X.C12M5;
import X.C1430760nE7;
import X.C1440800nUJ;
import X.C1484160ocF;
import X.C1484730odA;
import X.C1484740odB;
import X.C1623280sEd;
import X.C1888507Lc;
import X.C1888707Le;
import X.C268930AZc;
import X.C941030aUE;
import X.InterfaceC1460300nzl;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.jsb.PaidPreviewVisibilityOptionsMethod;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.TextPosterHelper;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.business.stateservice.api.ToolBarComponentSwitchResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ButtonReplaceDialogManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarDataManager;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ALambdaS108S0400000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS108S0400000_30 aLambdaS108S0400000_30, Object obj) {
        ((PaidPreviewVisibilityOptionsMethod) aLambdaS108S0400000_30.l3).LJIIIIZZ((C1440800nUJ) aLambdaS108S0400000_30.l2, (CallContext) aLambdaS108S0400000_30.l0, ((Ref.BooleanRef) aLambdaS108S0400000_30.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS108S0400000_30 aLambdaS108S0400000_30, Object obj) {
        LiveMgMountContextService.LJIIZILJ((LiveMgMountContextService) aLambdaS108S0400000_30.l3, (List) aLambdaS108S0400000_30.l2, (Function0) aLambdaS108S0400000_30.l1, (LiveDialog) aLambdaS108S0400000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS108S0400000_30 aLambdaS108S0400000_30, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS108S0400000_30.l1;
        boolean z = true;
        if (((IBaseUser) ((C1430760nE7) obj).data).getSecret() != 1) {
            z = false;
        }
        booleanRef.element = z;
        ((PaidPreviewVisibilityOptionsMethod) aLambdaS108S0400000_30.l3).LJIIIIZZ((C1440800nUJ) aLambdaS108S0400000_30.l2, (CallContext) aLambdaS108S0400000_30.l0, ((Ref.BooleanRef) aLambdaS108S0400000_30.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS108S0400000_30 aLambdaS108S0400000_30, Object obj) {
        ShelfCardInfo shelfCardInfo = (ShelfCardInfo) obj;
        if (shelfCardInfo != null) {
            ((List) aLambdaS108S0400000_30.l1).add(shelfCardInfo);
            if (((List) aLambdaS108S0400000_30.l1).size() == ((List) aLambdaS108S0400000_30.l0).size()) {
                C268930AZc.LIZJ("MemoryContextService", "upgrade success");
                AnchorShelfContextService.onModifyShelfSuccess$default((AnchorShelfContextService) ((MemoryContextService) aLambdaS108S0400000_30.l3).getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class), ShelfInfo.LIZ((ShelfInfo) aLambdaS108S0400000_30.l2, null, (List) aLambdaS108S0400000_30.l1, false, null, null, null, 1048573), null, false, 6, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS108S0400000_30 aLambdaS108S0400000_30, Object obj) {
        ALogger.e("LiveShareService", (Throwable) obj);
        ((C1484740odB) aLambdaS108S0400000_30.l0).LIZ = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network failed. current config is ");
        sb.append((C1484740odB) aLambdaS108S0400000_30.l0);
        ALogger.i("LiveShareService", StringBuilderCache.release(sb));
        C1484730odA.LIZIZ((C1484160ocF) aLambdaS108S0400000_30.l1);
        ((ShareParams) aLambdaS108S0400000_30.l3).setLiveQrCodeConfig((C1484740odB) aLambdaS108S0400000_30.l0);
        Function0 function0 = (Function0) aLambdaS108S0400000_30.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS108S0400000_30 r6, java.lang.Object r7) {
        /*
            X.12M5 r7 = (X.C12M5) r7
            DATA r0 = r7.LIZJ
            X.09o8 r0 = (X.C2524509o8) r0
            if (r0 == 0) goto L5c
            java.lang.Integer r2 = r0.a
            if (r2 == 0) goto L5c
            com.bytedance.android.live.broadcast.api.model.UpdateStatus r0 = com.bytedance.android.live.broadcast.api.model.UpdateStatus.SUCCESS
            int r1 = r0.getValue()
            int r0 = r2.intValue()
            if (r0 == r1) goto L5c
            com.bytedance.android.live.broadcast.api.model.UpdateStatus r0 = com.bytedance.android.live.broadcast.api.model.UpdateStatus.PARTIAL_FAILED
            int r1 = r0.getValue()
            int r0 = r2.intValue()
            if (r0 != r1) goto L41
            java.lang.Object r3 = r6.l3
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r3 = (com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext) r3
            java.lang.Object r0 = r6.l2
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r2 = r0.element
            java.lang.String r2 = (java.lang.String) r2
            DATA r1 = r7.LIZJ
            X.09o8 r1 = (X.C2524509o8) r1
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.getClass()
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext.Ml1(r2, r1, r0)
        L3e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            java.lang.Object r3 = r6.l3
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r3 = (com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext) r3
            java.lang.Object r0 = r6.l2
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r2 = r0.element
            java.lang.String r2 = (java.lang.String) r2
            DATA r1 = r7.LIZJ
            X.09o8 r1 = (X.C2524509o8) r1
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.getClass()
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext.Ml1(r2, r1, r0)
            goto L3e
        L5c:
            java.lang.Object r5 = r6.l3
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r5 = (com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext) r5
            java.lang.Object r4 = r6.l1
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r0 = r6.l2
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r3 = r0.element
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r6.l0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            X.04Zt r1 = r5.ol1()
            if (r1 == 0) goto L7d
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r4)
            r1.setValue(r0)
        L7d:
            X.0s4A r1 = r5.ml1()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.LIZ(r0)
            r0 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 0
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext.Hl1(r0, r1, r3)
            r2.invoke()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS108S0400000_30.invoke$2(kotlin.jvm.internal.ALambdaS108S0400000_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS108S0400000_30 aLambdaS108S0400000_30, Object obj) {
        C1888507Lc to;
        ToolbarComponentData toolbarComponentData;
        C1888507Lc c1888507LcLIZ;
        ToolbarComponentData toolbarComponentData2;
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change success from ");
        sb.append((C1888507Lc) aLambdaS108S0400000_30.l1);
        sb.append(" to ");
        sb.append((C1888507Lc) aLambdaS108S0400000_30.l2);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        ButtonReplaceDialogManager buttonReplaceDialogManager = (ButtonReplaceDialogManager) aLambdaS108S0400000_30.l3;
        C1888507Lc from = (C1888507Lc) aLambdaS108S0400000_30.l1;
        Iterator<AbstractC1460180nzZ> it = buttonReplaceDialogManager.LIZJ.iterator();
        while (it.hasNext()) {
            AbstractC1460180nzZ next = it.next();
            next.getClass();
            Intrinsics.checkNotNullParameter(from, "from");
            if (next.LIZ.contains(Integer.valueOf(from.LIZ))) {
                next.LIZ();
            }
        }
        InterfaceC1460300nzl interfaceC1460300nzl = (InterfaceC1460300nzl) aLambdaS108S0400000_30.l0;
        if (interfaceC1460300nzl != null) {
            C1888507Lc c1888507Lc = (C1888507Lc) aLambdaS108S0400000_30.l1;
            List<ToolbarComponentData> list = ((ToolBarComponentSwitchResponse) c941030aUE.data).componentData;
            if (list != null && (toolbarComponentData2 = (ToolbarComponentData) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                c1888507LcLIZ = C1888707Le.LIZ(toolbarComponentData2);
            } else {
                c1888507LcLIZ = (C1888507Lc) aLambdaS108S0400000_30.l2;
            }
            interfaceC1460300nzl.LIZIZ(c1888507Lc, c1888507LcLIZ, true);
        }
        ButtonReplaceDialogManager buttonReplaceDialogManager2 = (ButtonReplaceDialogManager) aLambdaS108S0400000_30.l3;
        List<ToolbarComponentData> list2 = ((ToolBarComponentSwitchResponse) c941030aUE.data).componentData;
        if (list2 != null && (toolbarComponentData = (ToolbarComponentData) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
            to = C1888707Le.LIZ(toolbarComponentData);
        } else {
            to = (C1888507Lc) aLambdaS108S0400000_30.l2;
        }
        NewToolbarDataManager newToolbarDataManager = buttonReplaceDialogManager2.LIZLLL;
        if (newToolbarDataManager != null) {
            C1888507Lc c1888507Lc2 = new C1888507Lc();
            Intrinsics.checkNotNullParameter(to, "to");
            newToolbarDataManager.LJII(c1888507Lc2);
            newToolbarDataManager.LIZJ(c1888507Lc2);
            newToolbarDataManager.LIZ(to);
            newToolbarDataManager.LJII.LIZJ(new C1623280sEd(c1888507Lc2, to, 6, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS108S0400000_30 aLambdaS108S0400000_30, Object obj) {
        String strLJIJ;
        String strLJIJ2;
        GetPresetCardResponse getPresetCardResponse = (GetPresetCardResponse) ((C12M5) obj).LIZJ;
        ProductInfo productInfo = null;
        if (getPresetCardResponse.LIZLLL()) {
            strLJIJ2 = ((ShelfCardInfo) aLambdaS108S0400000_30.l2).LJIJ();
            strLJIJ = null;
        } else {
            strLJIJ = ((ShelfCardInfo) aLambdaS108S0400000_30.l2).LJIJ();
            strLJIJ2 = null;
        }
        ShelfCardInfo shelfCardInfo = (ShelfCardInfo) aLambdaS108S0400000_30.l2;
        if (shelfCardInfo != null) {
            productInfo = shelfCardInfo.getProductInfo();
        }
        String strLIZ = TextPosterHelper.LIZ(productInfo);
        String str = "";
        if (strLIZ == null && (shelfCardInfo == null || (strLIZ = shelfCardInfo.LJIJI()) == null)) {
            strLIZ = "";
        }
        ShelfCardInfo shelfCardInfoLJFF = ShelfCardInfo.LJFF((ShelfCardInfo) aLambdaS108S0400000_30.l2, null, null, null, null, false, null, 0L, 0, null, null, null, 0, null, strLJIJ2, null, strLIZ, strLJIJ, 0, 0, 1610612735, 6);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(shelfCardInfoLJFF.LJIILLIIL())) {
            ((Function1) aLambdaS108S0400000_30.l1).invoke(ShelfCardInfo.LJFF(shelfCardInfoLJFF, null, null, null, null, false, null, 0L, 0, null, null, null, 0, null, null, null, null, null, 4, 0, -1, 5));
        } else if (IsNotNullOrEmptyKt.isNotNullOrEmpty(shelfCardInfoLJFF.LJJII())) {
            ((Function1) aLambdaS108S0400000_30.l1).invoke(ShelfCardInfo.LJFF(shelfCardInfoLJFF, null, null, null, null, false, null, 0L, 0, null, null, null, 0, null, null, null, null, null, 1, 0, -1, 5));
        } else {
            Context context = ((MemoryContextService) aLambdaS108S0400000_30.l3).getOpenPlatformContext().b;
            String strLJ = getPresetCardResponse.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            String strLJII = getPresetCardResponse.LJII();
            if (strLJII != null) {
                str = strLJII;
            }
            TextPosterHelper.LIZIZ(context, strLJ, strLIZ, str, new ALambdaS503S0200000_30((Function1) aLambdaS108S0400000_30.l1, (Function1<? super ShelfCardInfo, Unit>) shelfCardInfoLJFF, (ShelfCardInfo) 96), new ALambdaS886S0100000_2((Function1) aLambdaS108S0400000_30.l0, (Function1<? super Bitmap, Unit>) 50));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S0400000_30(List list, List<ShelfCardInfo> list2, List<ShelfCardInfo> list3, MemoryContextService memoryContextService, ShelfInfo shelfInfo) {
        super(1);
        this.$t = shelfInfo;
        this.l1 = list;
        this.l0 = list2;
        this.l3 = list3;
        this.l2 = memoryContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0400000_30(Ref.BooleanRef booleanRef, PaidPreviewVisibilityOptionsMethod paidPreviewVisibilityOptionsMethod, C1440800nUJ c1440800nUJ, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l3 = paidPreviewVisibilityOptionsMethod;
        this.l2 = c1440800nUJ;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S0400000_30(C1484740odB c1484740odB, C1484740odB c1484740odB2, C1484160ocF c1484160ocF, ShareParams shareParams, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = c1484740odB;
        this.l1 = c1484740odB2;
        this.l3 = c1484160ocF;
        this.l2 = shareParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S0400000_30(ShelfCardInfo shelfCardInfo, ShelfCardInfo shelfCardInfo2, Function1<? super ShelfCardInfo, Unit> function1, MemoryContextService memoryContextService, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = shelfCardInfo;
        this.l1 = shelfCardInfo2;
        this.l3 = function1;
        this.l0 = memoryContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S0400000_30(LiveMgMountContextService liveMgMountContextService, LiveMgMountContextService liveMgMountContextService2, List<Integer> list, Function0<Unit> function0, LiveDialog liveDialog) {
        super(1);
        this.$t = liveDialog;
        this.l3 = liveMgMountContextService;
        this.l2 = liveMgMountContextService2;
        this.l1 = list;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0400000_30(ButtonReplaceDialogManager buttonReplaceDialogManager, C1888507Lc c1888507Lc, C1888507Lc c1888507Lc2, InterfaceC1460300nzl interfaceC1460300nzl, int i) {
        super(1);
        this.$t = i;
        this.l3 = buttonReplaceDialogManager;
        this.l1 = c1888507Lc;
        this.l2 = c1888507Lc2;
        this.l0 = interfaceC1460300nzl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0400000_30(PaidPreviewVisibilityOptionsMethod paidPreviewVisibilityOptionsMethod, C1440800nUJ c1440800nUJ, CallContext callContext, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l3 = paidPreviewVisibilityOptionsMethod;
        this.l2 = c1440800nUJ;
        this.l0 = callContext;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S0400000_30(StartLiveVisibilityContext startLiveVisibilityContext, StartLiveVisibilityContext startLiveVisibilityContext2, List<? extends User> list, Ref.ObjectRef<String> objectRef, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = startLiveVisibilityContext;
        this.l1 = startLiveVisibilityContext2;
        this.l2 = list;
        this.l0 = objectRef;
    }
}
