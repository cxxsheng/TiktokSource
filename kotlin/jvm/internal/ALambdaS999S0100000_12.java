package kotlin.jvm.internal;

import X.C0TF3;
import X.C1307760k1j;
import X.C405450FoK;
import X.C505610JlU;
import X.InterfaceC522780KVl;
import X.InterfaceC538600Kxb;
import X.InterfaceC538670Kxi;
import android.graphics.Bitmap;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.VSTextViewWapperBarrage;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.davinci.views.ImmutableFrameAdapter;
import com.ss.android.ugc.aweme.davinci.views.ImmutableFrameAdapterV2;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.VegaCacheManagerImpl;
import com.ss.android.ugc.aweme.teen.host.ui.PluginLoadingDialogFragment;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS999S0100000_12 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS999S0100000_12(ImmutableFrameAdapterV2 immutableFrameAdapterV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = immutableFrameAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS999S0100000_12(VegaCacheManagerImpl vegaCacheManagerImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = vegaCacheManagerImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS999S0100000_12(VSTextViewWapperBarrage vSTextViewWapperBarrage, int i) {
        super(3);
        this.$t = i;
        this.l0 = vSTextViewWapperBarrage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS999S0100000_12(ImmutableFrameAdapter immutableFrameAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = immutableFrameAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS999S0100000_12(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(3);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS999S0100000_12(PluginLoadingDialogFragment pluginLoadingDialogFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = pluginLoadingDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS999S0100000_12(IDLXBridgeMethod.JSEventDelegate jSEventDelegate, int i) {
        super(3);
        this.$t = i;
        this.l0 = jSEventDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS999S0100000_12(IMShareJoinGroupHandler iMShareJoinGroupHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = iMShareJoinGroupHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS999S0100000_12(CompletionBlock completionBlock, CompletionBlock<InterfaceC538600Kxb> completionBlock2) {
        super(3);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS999S0100000_12(Function2 function2, Function2<? super Boolean, ? super Integer, Unit> function22) {
        super(3);
        this.$t = function22;
        this.l0 = function2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj;
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ((VSTextViewWapperBarrage) aLambdaS999S0100000_12.l0).LJJ = bitmap;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map<String, ? extends Object> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) aLambdaS999S0100000_12.l0;
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent(eventName, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map<String, ? extends Object> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) aLambdaS999S0100000_12.l0;
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent(eventName, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map<String, ? extends Object> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) aLambdaS999S0100000_12.l0;
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent(eventName, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map<String, ? extends Object> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) aLambdaS999S0100000_12.l0;
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent(eventName, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (zBooleanValue) {
            ((ImmutableFrameAdapter) aLambdaS999S0100000_12.l0).notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (zBooleanValue) {
            ((ImmutableFrameAdapterV2) aLambdaS999S0100000_12.l0).notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map<String, ? extends Object> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) aLambdaS999S0100000_12.l0;
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent(eventName, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map<String, ? extends Object> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) aLambdaS999S0100000_12.l0;
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent(eventName, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        int iIntValue;
        Integer num = (Integer) obj;
        String str = (String) obj2;
        if (num != null && num.intValue() == 0) {
            ((IMShareJoinGroupHandler) aLambdaS999S0100000_12.l0).LJIIIZ();
        } else {
            IMShareJoinGroupHandler iMShareJoinGroupHandler = (IMShareJoinGroupHandler) aLambdaS999S0100000_12.l0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 20001;
            }
            if (str == null) {
                str = "Unknown";
            }
            iMShareJoinGroupHandler.LJIIIIZZ(iIntValue, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        int iIntValue;
        Integer num = (Integer) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        if (num != null && num.intValue() == 0) {
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS999S0100000_12.l0;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC522780KVl.class);
            InterfaceC522780KVl interfaceC522780KVl = (InterfaceC522780KVl) xBaseModelCreateXModel;
            HashMap map = new HashMap();
            if (str2 == null) {
                str2 = "";
            }
            map.put("scheme", str2);
            interfaceC522780KVl.setResult(map);
            completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "success");
        } else {
            CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS999S0100000_12.l0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            if (str == null) {
                str = "";
            }
            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC522780KVl.class);
            InterfaceC522780KVl interfaceC522780KVl2 = (InterfaceC522780KVl) xBaseModelCreateXModel2;
            HashMap map2 = new HashMap();
            if (str2 == null) {
                str2 = "";
            }
            map2.put("scheme", str2);
            interfaceC522780KVl2.setResult(map2);
            completionBlock2.onFailure(iIntValue, str, (XBaseResultModel) xBaseModelCreateXModel2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        String strLIZ;
        String from = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        C505610JlU c505610JlU = (C505610JlU) obj3;
        Intrinsics.checkNotNullParameter(from, "from");
        VegaCacheManagerImpl vegaCacheManagerImpl = (VegaCacheManagerImpl) aLambdaS999S0100000_12.l0;
        vegaCacheManagerImpl.getClass();
        if (c505610JlU != null && (strLIZ = c505610JlU.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            String strLIZ2 = c505610JlU.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            vegaCacheManagerImpl.LIZIZ.put(Integer.valueOf(iIntValue), c505610JlU);
            C0TF3 c0tf3 = vegaCacheManagerImpl.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache data from:");
            sb.append(from);
            sb.append(" anchorName: ");
            sb.append(strLIZ2);
            sb.append(", cacheId: ");
            sb.append(iIntValue);
            c0tf3.LIZJ(StringBuilderCache.release(sb));
            IVegaCacheManager.LazyNotifier lazyNotifierRemove = vegaCacheManagerImpl.LIZLLL.remove(Integer.valueOf(iIntValue));
            if (lazyNotifierRemove != null) {
                lazyNotifierRemove.onAnchorInfoLoaded(strLIZ2, VegaCacheManagerImpl.LIZIZ(c505610JlU), c505610JlU.LIZLLL());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                String str = TeenPluginManager.LIZ;
                C1307760k1j.LIZ("success", System.currentTimeMillis() - TeenPluginManager.LIZLLL, new ArrayList());
            }
        } else if (zBooleanValue2) {
            String str2 = TeenPluginManager.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis() - TeenPluginManager.LIZLLL;
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(iIntValue));
            C1307760k1j.LIZ("fail", jCurrentTimeMillis, arrayList);
        }
        Function2 function2 = (Function2) aLambdaS999S0100000_12.l0;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(zBooleanValue), Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        String str = TeenPluginManager.LIZ;
        if (zBooleanValue) {
            i = 2;
        } else {
            i = 1;
        }
        TeenPluginManager.LIZJ = i;
        if (zBooleanValue) {
            if (zBooleanValue2) {
                C1307760k1j.LIZIZ("success", System.currentTimeMillis() - TeenPluginManager.LJ, new ArrayList());
            }
        } else if (zBooleanValue2) {
            long jCurrentTimeMillis = System.currentTimeMillis() - TeenPluginManager.LJ;
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(iIntValue));
            C1307760k1j.LIZIZ("fail", jCurrentTimeMillis, arrayList);
        }
        ((Function1) aLambdaS999S0100000_12.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String str = (String) obj2;
        JSONObject data = (JSONObject) obj3;
        Intrinsics.checkNotNullParameter(data, "data");
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS999S0100000_12.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC538600Kxb.class));
        InterfaceC538600Kxb interfaceC538600Kxb = (InterfaceC538600Kxb) xBaseModelCreateXModel;
        interfaceC538600Kxb.setErrCode(Integer.valueOf(data.optInt("err_code")));
        interfaceC538600Kxb.setErrMessage(data.optString("err_message"));
        XBaseResultModel xBaseResultModel = (XBaseResultModel) xBaseModelCreateXModel;
        if (str == null) {
            str = "";
        }
        completionBlock.onSuccess(xBaseResultModel, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String str = (String) obj2;
        JSONObject data = (JSONObject) obj3;
        Intrinsics.checkNotNullParameter(data, "data");
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS999S0100000_12.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC538670Kxi.class));
        InterfaceC538670Kxi interfaceC538670Kxi = (InterfaceC538670Kxi) xBaseModelCreateXModel;
        interfaceC538670Kxi.setErrCode(Integer.valueOf(data.optInt("err_code")));
        interfaceC538670Kxi.setErrMessage(data.optString("err_message"));
        XBaseResultModel xBaseResultModel = (XBaseResultModel) xBaseModelCreateXModel;
        if (str == null) {
            str = "";
        }
        completionBlock.onSuccess(xBaseResultModel, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS999S0100000_12 aLambdaS999S0100000_12, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        if (zBooleanValue) {
            int installedVersion = ((PluginLoadingDialogFragment) aLambdaS999S0100000_12.l0).getPluginService().getInstalledVersion("com.ss.android.ugc.aweme.teen");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInstall onSuccess version = ");
            sb.append(installedVersion);
            C405450FoK.LIZ(4, "PluginLoadingDialogFragment", StringBuilderCache.release(sb));
            ((PluginLoadingDialogFragment) aLambdaS999S0100000_12.l0).showLoading(false);
            if (zBooleanValue2) {
                String str = TeenPluginManager.LIZ;
                C1307760k1j.LIZIZ("success", System.currentTimeMillis() - TeenPluginManager.LJ, new ArrayList());
            }
            Function2<? super Boolean, ? super Boolean, Unit> function2 = ((PluginLoadingDialogFragment) aLambdaS999S0100000_12.l0).callback;
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, Boolean.valueOf(zBooleanValue2));
            }
        } else {
            C405450FoK.LIZ(6, "PluginLoadingDialogFragment", "onInstall onFailed");
            ((PluginLoadingDialogFragment) aLambdaS999S0100000_12.l0).showLoading(false);
            if (zBooleanValue2) {
                String str2 = TeenPluginManager.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis() - TeenPluginManager.LJ;
                ArrayList arrayList = new ArrayList();
                arrayList.add(String.valueOf(iIntValue));
                C1307760k1j.LIZIZ("fail", jCurrentTimeMillis, arrayList);
            }
            Function2<? super Boolean, ? super Boolean, Unit> function22 = ((PluginLoadingDialogFragment) aLambdaS999S0100000_12.l0).callback;
            if (function22 != null) {
                function22.invoke(Boolean.FALSE, Boolean.valueOf(zBooleanValue2));
            }
        }
        return Unit.INSTANCE;
    }
}
