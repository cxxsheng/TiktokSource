package kotlin.jvm.internal;

import X.C1474180oM9;
import X.C1475220oNp;
import X.C1476450oPo;
import X.C268930AZc;
import X.InterfaceC1476330oPc;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.navigator.LynxRoute;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS58S1300000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS58S1300000_30 aLambdaS58S1300000_30, Object obj) {
        String url = (String) obj;
        Intrinsics.checkNotNullParameter(url, "url");
        AnchorShelfContextService.putCardOnShelf$default((AnchorShelfContextService) aLambdaS58S1300000_30.l3, ((ExplainCardSettingsInfo) aLambdaS58S1300000_30.l2).LIZIZ((GetPresetCardResponse) aLambdaS58S1300000_30.l1, url, aLambdaS58S1300000_30.s0), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S1300000_30 aLambdaS58S1300000_30, Object obj) {
        Object obj2;
        C268930AZc.LIZIZ("BootConfigContextService", "requestBootConfig error", (Throwable) obj);
        C1474180oM9 c1474180oM9 = (C1474180oM9) aLambdaS58S1300000_30.l3;
        String str = aLambdaS58S1300000_30.s0;
        c1474180oM9.getClass();
        HashMap<String, String> mapLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_LOCAL_BOOT_CONFIG_MAP.LIZ();
        Intrinsics.checkNotNull(mapLIZ);
        if (mapLIZ.containsKey(str) && (obj2 = JsonUtil.parse(mapLIZ.get(str), new TypeToken<C1475220oNp>() { // from class: X.0oMD
        }.getType())) != null) {
            C1474180oM9 c1474180oM92 = (C1474180oM9) aLambdaS58S1300000_30.l3;
            String str2 = aLambdaS58S1300000_30.s0;
            Function1 function1 = (Function1) aLambdaS58S1300000_30.l2;
            c1474180oM92.a.put(str2, obj2);
            function1.invoke(obj2);
        } else {
            Function0 function0 = (Function0) aLambdaS58S1300000_30.l1;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S1300000_30 aLambdaS58S1300000_30, Object obj) throws Throwable {
        String templateUrl;
        String templateUrl2;
        String templateUrl3;
        File file = (File) obj;
        Map<String, Object> param = null;
        Map<String, Object> param2 = null;
        String templateUrl4 = null;
        if (file == null) {
            InterfaceC1476330oPc interfaceC1476330oPc = ((LynxOpenPlugin) aLambdaS58S1300000_30.l3).A;
            if (interfaceC1476330oPc != null) {
                interfaceC1476330oPc.hideDoubleBallLoading();
            }
            ToastUtil.centerToast(aLambdaS58S1300000_30.s0);
            LynxOpenPlugin lynxOpenPlugin = (LynxOpenPlugin) aLambdaS58S1300000_30.l3;
            LynxRoute lynxRoute = (LynxRoute) aLambdaS58S1300000_30.l2;
            if (lynxRoute != null) {
                param2 = lynxRoute.getParam();
            }
            int i = BaseOpenMethod.g;
            lynxOpenPlugin.getClass();
            LynxOpenPlugin.LJJII(i, param2);
        } else {
            LynxRoute lynxRoute2 = (LynxRoute) aLambdaS58S1300000_30.l2;
            if (lynxRoute2 != null) {
                templateUrl = lynxRoute2.getTemplateUrl();
            } else {
                templateUrl = null;
            }
            if (Intrinsics.areEqual(templateUrl, "introduce")) {
                String absolutePath = FilesKt__UtilsKt.resolve(file, C1476450oPo.LIZ(file)).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                byte[] bArrLIZIZ = C1476450oPo.LIZIZ(absolutePath);
                if (bArrLIZIZ != null) {
                    ((IOpenLynxComponent) aLambdaS58S1300000_30.l1).LIZ(C1476450oPo.LIZ(file), ((LynxOpenPlugin) aLambdaS58S1300000_30.l3).LJIJ(), bArrLIZIZ);
                } else {
                    InterfaceC1476330oPc interfaceC1476330oPc2 = ((LynxOpenPlugin) aLambdaS58S1300000_30.l3).A;
                    if (interfaceC1476330oPc2 != null) {
                        interfaceC1476330oPc2.hideDoubleBallLoading();
                    }
                    ToastUtil.centerToast(aLambdaS58S1300000_30.s0);
                    LynxOpenPlugin lynxOpenPlugin2 = (LynxOpenPlugin) aLambdaS58S1300000_30.l3;
                    Map<String, Object> param3 = ((LynxRoute) aLambdaS58S1300000_30.l2).getParam();
                    int i2 = BaseOpenMethod.g;
                    lynxOpenPlugin2.getClass();
                    LynxOpenPlugin.LJJII(i2, param3);
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((LynxOpenPlugin) aLambdaS58S1300000_30.l3).v);
                LynxRoute lynxRoute3 = (LynxRoute) aLambdaS58S1300000_30.l2;
                if (lynxRoute3 != null) {
                    templateUrl2 = lynxRoute3.getTemplateUrl();
                } else {
                    templateUrl2 = null;
                }
                sb.append(templateUrl2);
                sb.append("/template.js");
                byte[] bArrLIZIZ2 = C1476450oPo.LIZIZ(StringBuilderCache.release(sb));
                if (bArrLIZIZ2 != null) {
                    Map<String, Object> mapLJIJ = ((LynxOpenPlugin) aLambdaS58S1300000_30.l3).LJIJ();
                    LynxRoute lynxRoute4 = (LynxRoute) aLambdaS58S1300000_30.l2;
                    if (lynxRoute4 != null) {
                        templateUrl3 = lynxRoute4.getTemplateUrl();
                    } else {
                        templateUrl3 = null;
                    }
                    mapLJIJ.put("location", templateUrl3);
                    IOpenLynxComponent iOpenLynxComponent = (IOpenLynxComponent) aLambdaS58S1300000_30.l1;
                    StringBuilder sb2 = StringBuilderCache.get();
                    LynxRoute lynxRoute5 = (LynxRoute) aLambdaS58S1300000_30.l2;
                    if (lynxRoute5 != null) {
                        templateUrl4 = lynxRoute5.getTemplateUrl();
                    }
                    sb2.append(templateUrl4);
                    sb2.append("/template.js");
                    iOpenLynxComponent.LIZ(StringBuilderCache.release(sb2), mapLJIJ, bArrLIZIZ2);
                } else {
                    InterfaceC1476330oPc interfaceC1476330oPc3 = ((LynxOpenPlugin) aLambdaS58S1300000_30.l3).A;
                    if (interfaceC1476330oPc3 != null) {
                        interfaceC1476330oPc3.hideDoubleBallLoading();
                    }
                    ToastUtil.centerToast(aLambdaS58S1300000_30.s0);
                    LynxOpenPlugin lynxOpenPlugin3 = (LynxOpenPlugin) aLambdaS58S1300000_30.l3;
                    LynxRoute lynxRoute6 = (LynxRoute) aLambdaS58S1300000_30.l2;
                    if (lynxRoute6 != null) {
                        param = lynxRoute6.getParam();
                    }
                    int i3 = BaseOpenMethod.g;
                    lynxOpenPlugin3.getClass();
                    LynxOpenPlugin.LJJII(i3, param);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S1300000_30(LynxOpenPlugin lynxOpenPlugin, String str, LynxRoute lynxRoute, IOpenLynxComponent iOpenLynxComponent, int i) {
        super(1);
        this.$t = i;
        this.l3 = lynxOpenPlugin;
        this.s0 = str;
        this.l2 = lynxRoute;
        this.l1 = iOpenLynxComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S1300000_30(AnchorShelfContextService anchorShelfContextService, ExplainCardSettingsInfo explainCardSettingsInfo, GetPresetCardResponse getPresetCardResponse, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = anchorShelfContextService;
        this.l2 = explainCardSettingsInfo;
        this.l1 = getPresetCardResponse;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS58S1300000_30(C1474180oM9 c1474180oM9, C1474180oM9 c1474180oM92, String str, Function0<Unit> function0, Function1<? super C1475220oNp, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = c1474180oM9;
        this.s0 = c1474180oM92;
        this.l1 = str;
        this.l2 = function0;
    }
}
