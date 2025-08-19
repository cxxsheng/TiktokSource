package kotlin.jvm.internal;

import X.C1295704vQ;
import X.C1442240nWd;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.toolbar.item.PreviewMoreDialogToolbarItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS2S4200000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS2S4200000_30 r10) throws org.json.JSONException {
        /*
            java.lang.Object r4 = r10.l5
            X.0oNe r4 = (X.C1475110oNe) r4
            java.lang.String r6 = r10.s3
            java.lang.String r7 = r10.s1
            kotlin.jvm.internal.ALambdaS2S4200000_30 r3 = new kotlin.jvm.internal.ALambdaS2S4200000_30
            java.lang.String r5 = r10.s0
            java.lang.Object r8 = r10.l4
            X.0oNg r8 = (X.C1475130oNg) r8
            java.lang.String r9 = r10.s2
            r10 = 1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r4.getClass()
            com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
            r0.getClass()
            boolean r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LJ()
            r2 = 0
            if (r0 == 0) goto L56
            com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r0 = r4.b
            X.0o6g r0 = r0.getPluginInfo()
            java.lang.String r1 = r0.LJI
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo$Companion r0 = com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo.Companion
            com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo r0 = r0.parse(r1)
            if (r0 == 0) goto L54
            java.lang.String r1 = r0.getVersionType()
        L3e:
            java.lang.String r0 = "current"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L56
            boolean r0 = X.C423501e2.LIZ(r7)
            if (r0 == 0) goto L56
            r3.invoke()
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            r1 = r2
            goto L3e
        L56:
            java.lang.String r0 = "https"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L62
            r3.invoke()
            goto L51
        L62:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.NET_REQUEST_PRE_VERIFY_NOT_HTTPS
            r4.LJIILIIL(r0, r2)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S4200000_30.invoke$2(kotlin.jvm.internal.ALambdaS2S4200000_30):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S4200000_30 aLambdaS2S4200000_30) {
        Long l;
        InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<CategoryNode> interfaceC1162204ZtKl1;
        CategoryNode value;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(((PreviewMoreDialogToolbarItem) aLambdaS2S4200000_30.l5).N);
        if (fragmentActivityLIZIZ != null) {
            String str = aLambdaS2S4200000_30.s1;
            String str2 = aLambdaS2S4200000_30.s0;
            String str3 = aLambdaS2S4200000_30.s2;
            String str4 = aLambdaS2S4200000_30.s3;
            Map<String, String> map = (Map) aLambdaS2S4200000_30.l4;
            PreviewMoreDialogToolbarItem previewMoreDialogToolbarItem = (PreviewMoreDialogToolbarItem) aLambdaS2S4200000_30.l5;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("live_type", str);
            linkedHashMap.put("anchor_id", str2);
            linkedHashMap.put("toast_text", str3);
            linkedHashMap.put("toast_type", str4);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_room_detail_poi_toast_click", map, new Object[0]);
            LiveMode value2 = previewMoreDialogToolbarItem.M.a.gl1().getValue();
            StartLiveViewModel startLiveViewModel = previewMoreDialogToolbarItem.L;
            C1442240nWd value3 = null;
            if (startLiveViewModel != null && (interfaceC1162204ZtKl1 = startLiveViewModel.kl1()) != null && (value = interfaceC1162204ZtKl1.getValue()) != null) {
                l = value.categoryId;
            } else {
                l = null;
            }
            IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iMiddlewareBroadcastService != null) {
                StartLiveViewModel startLiveViewModel2 = previewMoreDialogToolbarItem.L;
                if (startLiveViewModel2 != null && (interfaceC1162204ZtHl1 = startLiveViewModel2.Hl1()) != null) {
                    value3 = interfaceC1162204ZtHl1.getValue();
                }
                iMiddlewareBroadcastService.openRoomIntroDialog(fragmentActivityLIZIZ, null, value2, l, value3, new ALambdaS914S0100000_30(previewMoreDialogToolbarItem, 274), new ALambdaS914S0100000_30(previewMoreDialogToolbarItem, 275));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS2S4200000_30 r13) throws org.json.JSONException {
        /*
            java.lang.Object r9 = r13.l5
            X.0oNe r9 = (X.C1475110oNe) r9
            java.lang.String r11 = r13.s0
            java.lang.String r5 = r13.s3
            java.lang.String r2 = r13.s1
            kotlin.jvm.internal.ALambdaS43S2200000_30 r8 = new kotlin.jvm.internal.ALambdaS43S2200000_30
            java.lang.Object r10 = r13.l4
            X.0oNg r10 = (X.C1475130oNg) r10
            java.lang.String r12 = r13.s2
            r13 = 2
            r8.<init>(r9, r10, r11, r12, r13)
            r9.getClass()
            com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
            r0.getClass()
            boolean r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LJ()
            r6 = 0
            if (r0 == 0) goto L56
            com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r0 = r9.b
            X.0o6g r0 = r0.getPluginInfo()
            java.lang.String r1 = r0.LJI
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo$Companion r0 = com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo.Companion
            com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo r0 = r0.parse(r1)
            if (r0 == 0) goto L54
            java.lang.String r1 = r0.getVersionType()
        L3e:
            java.lang.String r0 = "current"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L56
            boolean r0 = X.C423501e2.LIZ(r2)
            if (r0 == 0) goto L56
            r8.invoke()
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            r1 = r6
            goto L3e
        L56:
            com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r1 = r9.b
            java.lang.Class<com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService> r0 = com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService.class
            X.0oA4 r1 = r1.getService(r0)
            com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService r1 = (com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService) r1
            r1.getClass()
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0o8F r0 = r1.LIZJ()
            if (r0 == 0) goto La7
            X.0o9v r0 = r0.LIZIZ
            if (r0 == 0) goto La7
            java.util.List<X.0oNj> r0 = r0.LIZIZ
            if (r0 == 0) goto La7
            java.util.Iterator r7 = r0.iterator()
        L7f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La7
            java.lang.Object r1 = r7.next()
            X.0oNj r1 = (X.C1475160oNj) r1
            java.lang.String r0 = r1.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 == 0) goto L7f
            java.lang.String r0 = "https"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L7f
            long r3 = r1.LIZIZ
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L7f
            r8.invoke()
            goto L51
        La7:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.NET_REQUEST_PRE_VERIFY_HOST_ILLEGAL
            r9.LJIILIIL(r0, r6)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S4200000_30.invoke$1(kotlin.jvm.internal.ALambdaS2S4200000_30):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S4200000_30(PreviewMoreDialogToolbarItem previewMoreDialogToolbarItem, PreviewMoreDialogToolbarItem previewMoreDialogToolbarItem2, String str, String str2, String str3, String str4, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l5 = previewMoreDialogToolbarItem;
        this.s1 = previewMoreDialogToolbarItem2;
        this.s0 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.l4 = str4;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S4200000_30(X.C1475110oNe r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, X.C1475130oNg r7, java.lang.String r8, int r9) {
        /*
            r2 = this;
            r2.$t = r9
            int r9 = 1 - r9
            if (r9 == 0) goto L18
            r1 = r2
            r1.l5 = r3
            r1.s3 = r4
            r1.s1 = r5
            r1.s0 = r6
            r1.l4 = r7
            r1.s2 = r8
            r0 = 0
        L14:
            r1.<init>(r0)
            return
        L18:
            r1 = r2
            r1.l5 = r3
            r1.s0 = r4
            r1.s3 = r5
            r1.s1 = r6
            r1.l4 = r7
            r1.s2 = r8
            r0 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S4200000_30.<init>(X.0oNe, java.lang.String, java.lang.String, java.lang.String, X.0oNg, java.lang.String, int):void");
    }
}
