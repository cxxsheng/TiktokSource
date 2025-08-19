package kotlin.jvm.internal;

import X.C21560619Jh;
import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.udpsocket.UdpSocketServiceImpl;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ALambdaS103S1300000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    public static String LIZ$0(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-32267680);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS103S1300000_44 aLambdaS103S1300000_44) throws JSONException {
        AdLpSecResourceProxy adLpSecResourceProxy = (AdLpSecResourceProxy) aLambdaS103S1300000_44.l3;
        Context context = ((WebView) aLambdaS103S1300000_44.l1).getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
        String str = aLambdaS103S1300000_44.s0;
        if (str == null) {
            str = "";
        }
        adLpSecResourceProxy.LJIJI(context, str, (WebResourceRequest) aLambdaS103S1300000_44.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS103S1300000_44 aLambdaS103S1300000_44) throws JSONException, IOException {
        Object obj;
        while (!((DatagramSocket) aLambdaS103S1300000_44.l2).isClosed()) {
            try {
                ((DatagramSocket) aLambdaS103S1300000_44.l2).receive((DatagramPacket) aLambdaS103S1300000_44.l1);
                byte[] data = ((DatagramPacket) aLambdaS103S1300000_44.l1).getData();
                Intrinsics.checkNotNullExpressionValue(data, "packet.data");
                byte[] byteArray = CollectionsKt___CollectionsKt.toByteArray(ArraysKt___ArraysKt.slice(data, RangesKt___RangesKt.until(((DatagramPacket) aLambdaS103S1300000_44.l1).getOffset(), ((DatagramPacket) aLambdaS103S1300000_44.l1).getOffset() + ((DatagramPacket) aLambdaS103S1300000_44.l1).getLength())));
                String str = new String(byteArray, 0, byteArray.length, Charsets.UTF_8);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive message: ");
                sb.append(str);
                sb.append(" from ");
                sb.append(LIZ$0(((DatagramPacket) aLambdaS103S1300000_44.l1).getAddress()));
                sb.append(':');
                sb.append(((DatagramPacket) aLambdaS103S1300000_44.l1).getPort());
                BdpLogger.i("UdpSocketService", StringBuilderCache.release(sb));
                UdpSocketServiceImpl udpSocketServiceImpl = (UdpSocketServiceImpl) aLambdaS103S1300000_44.l3;
                C21560619Jh c21560619Jh = new C21560619Jh();
                c21560619Jh.LIZJ("message");
                c21560619Jh.LIZIZ(aLambdaS103S1300000_44.s0);
                c21560619Jh.LIZ.put("__nativeBuffers__", ArrayBufferUtil.fillDataInArrayBuffer(byteArray, "message"));
                JSONObject jSONObject = new JSONObject();
                DatagramPacket datagramPacket = (DatagramPacket) aLambdaS103S1300000_44.l1;
                UdpSocketServiceImpl udpSocketServiceImpl2 = (UdpSocketServiceImpl) aLambdaS103S1300000_44.l3;
                try {
                    jSONObject.put("address", LIZ$0(datagramPacket.getAddress()));
                    jSONObject.put("port", datagramPacket.getPort());
                    InetAddress address = datagramPacket.getAddress();
                    Intrinsics.checkNotNullExpressionValue(address, "packet.address");
                    String str2 = "IPv6";
                    if (udpSocketServiceImpl2.isIPv6(address)) {
                        obj = "IPv6";
                    } else {
                        obj = "IPv4";
                    }
                    jSONObject.put("family", obj);
                    jSONObject.put("size", byteArray.length);
                    c21560619Jh.LIZ.put("remoteInfo", jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    DatagramSocket datagramSocket = (DatagramSocket) aLambdaS103S1300000_44.l2;
                    UdpSocketServiceImpl udpSocketServiceImpl3 = (UdpSocketServiceImpl) aLambdaS103S1300000_44.l3;
                    jSONObject2.put("address", LIZ$0(InetAddress.getLocalHost()));
                    jSONObject2.put("port", datagramSocket.getLocalPort());
                    InetAddress localHost = InetAddress.getLocalHost();
                    Intrinsics.checkNotNullExpressionValue(localHost, "getLocalHost()");
                    if (!udpSocketServiceImpl3.isIPv6(localHost)) {
                        str2 = "IPv4";
                    }
                    jSONObject2.put("family", str2);
                    c21560619Jh.LIZ.put("localInfo", jSONObject2);
                    BdpCpApiInvokeParam bdpCpApiInvokeParamLIZ = c21560619Jh.LIZ();
                    Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamLIZ, "create()\n               …                 .build()");
                    udpSocketServiceImpl.sendMsg2JsCore(bdpCpApiInvokeParamLIZ);
                } catch (SocketTimeoutException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ud.UdpSocketServiceImpl$startListening$1", "inv1", "java/net/SocketTimeoutException", ProfileManager.VERSION);
                    if (!((UdpSocketServiceImpl) aLambdaS103S1300000_44.l3).socketMap.containsKey(aLambdaS103S1300000_44.s0)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(aLambdaS103S1300000_44.s0);
                        sb2.append(" real close");
                        BdpLogger.i("UdpSocketService", StringBuilderCache.release(sb2));
                        ((DatagramSocket) aLambdaS103S1300000_44.l2).close();
                        UdpSocketServiceImpl udpSocketServiceImpl4 = (UdpSocketServiceImpl) aLambdaS103S1300000_44.l3;
                        C21560619Jh c21560619Jh2 = new C21560619Jh();
                        c21560619Jh2.LIZJ("close");
                        c21560619Jh2.LIZIZ(aLambdaS103S1300000_44.s0);
                        BdpCpApiInvokeParam bdpCpApiInvokeParamLIZ2 = c21560619Jh2.LIZ();
                        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamLIZ2, "create()\n               …                 .build()");
                        udpSocketServiceImpl4.sendMsg2JsCore(bdpCpApiInvokeParamLIZ2);
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ud.UdpSocketServiceImpl$startListening$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("UdpSocketService", e);
                    ((UdpSocketServiceImpl) aLambdaS103S1300000_44.l3).sendErrorEvent2JsCore(e.getMessage(), aLambdaS103S1300000_44.s0);
                }
            } catch (SocketTimeoutException e3) {
                e = e3;
            } catch (Exception e4) {
                e = e4;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(aLambdaS103S1300000_44.s0);
        sb3.append(" exit while loop");
        BdpLogger.i("UdpSocketService", StringBuilderCache.release(sb3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S1300000_44(String str, AdLpSecResourceProxy adLpSecResourceProxy, WebView webView, WebResourceRequest webResourceRequest, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = adLpSecResourceProxy;
        this.l1 = webView;
        this.l2 = webResourceRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S1300000_44(DatagramSocket datagramSocket, DatagramPacket datagramPacket, UdpSocketServiceImpl udpSocketServiceImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = datagramSocket;
        this.l1 = datagramPacket;
        this.l3 = udpSocketServiceImpl;
        this.s0 = str;
    }
}
