package com.bytedance.android.xrtc.proxy;

import X.C1723450uqC;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1754270vdu;
import X.C1837720xoV;
import X.InterfaceC1302190jsk;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.xr.StartCallPointer;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.android.xrsdk.api.model.XrEmojiContent;
import com.bytedance.android.xrsdk.api.model.XrFlowerTaskParam;
import com.bytedance.android.xrsdk.api.model.XrTextContent;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupCallParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class IMXRtcProxyImpl implements IIMXRtcProxy {
    public static volatile IMXRtcProxyImpl LIZ;

    public static IMXRtcProxyImpl LJJJZ() {
        if (LIZ == null) {
            synchronized (IMXRtcProxyImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMXRtcProxyImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LIZ() {
        return C1837720xoV.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LIZLLL() {
        if (XrtcSdkProxy.LJI()) {
            return C1837720xoV.LIZ.LIZLLL();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIIL() {
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0xod
            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
            }

            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIILIIL() {
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0xoe
            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
            }

            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJIJIIJI() {
        if (XrtcSdkProxy.LJI()) {
            return C1837720xoV.LIZ.LJIIJJI();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJJJJL() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJJIZ();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJJJLL() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJJIIZI();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final Bundle LJJJJZI() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJJIJIL();
        }
        return null;
    }

    public static IIMXRtcProxy LJJJLZIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMXRtcProxy.class, false);
        if (serviceFromMap != null) {
            return (IIMXRtcProxy) serviceFromMap;
        }
        return LJJJZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final int LIZIZ() {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null) {
                return iXrtcSdkInquireServiceLIZLLL.LIZIZ();
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJ() {
        XrALogGlobal.LIZ.LJ("XrtcEntrance", "IMXRtcProxyImpl # unObserveChatCallRoomStatus", true);
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jsg
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJ();
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal.LIZ.LJI("XrtcEntrance", "IMXRtcProxyImpl # observeChatCallRoomStatus fail: versionUnAvailable", true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJIIIIZZ() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IXrtcSdkService iXrtcSdkService = (IXrtcSdkService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IXrtcSdkService.class));
        if (iXrtcSdkService != null) {
            return iXrtcSdkService.LJIIIIZZ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final long LJIIJ() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL;
        if (XrtcSdkProxy.LJI() && (iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL()) != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJIIJ();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJIIJJI() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL;
        if (XrtcSdkProxy.LJI() && (iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL()) != null) {
            return iXrtcSdkInquireServiceLIZLLL.isInAvCall();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJI() {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null && iXrtcSdkInquireServiceLIZLLL.LJJI()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final String LJJIIJ() {
        String strLJJIIJ;
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null && (strLJJIIJ = iXrtcSdkInquireServiceLIZLLL.LJJIIJ()) != null) {
                return strLJJIIJ;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJIIJZLJL() {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                return iXrtcSdkServiceLJ.LJJIIJZLJL();
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJIJ() {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                return iXrtcSdkServiceLJ.LJJIJ();
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJJI() {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null && iXrtcSdkServiceLJ.LJJJJI()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final Integer LJJJJJ() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jst
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                T tValueOf;
                Ref.ObjectRef<Integer> objectRef2 = objectRef;
                IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
                if (iXrtcSdkInquireServiceLIZLLL != null) {
                    tValueOf = Integer.valueOf(iXrtcSdkInquireServiceLIZLLL.LJJIJL());
                } else {
                    tValueOf = 0;
                }
                objectRef2.element = tValueOf;
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal.LIZ.LJI("XrtcEntrance", "IMXRtcProxyImpl # getGroupVideoLimit fail: versionUnAvailable", true);
            }
        });
        return (Integer) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final Boolean LJJJJL() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jsu
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                T tValueOf;
                Ref.ObjectRef<Boolean> objectRef2 = objectRef;
                IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
                if (iXrtcSdkInquireServiceLIZLLL != null) {
                    tValueOf = Boolean.valueOf(iXrtcSdkInquireServiceLIZLLL.LJJIJLIJ());
                } else {
                    tValueOf = 0;
                }
                objectRef2.element = tValueOf;
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal.LIZ.LJI("XrtcEntrance", "IMXRtcProxyImpl # getEnableGroupVoip fail", true);
            }
        });
        return (Boolean) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean isOnTheCall() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL;
        if (XrtcSdkProxy.LJI() && (iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL()) != null) {
            return iXrtcSdkInquireServiceLIZLLL.isOnTheCall();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final Boolean LJI() {
        boolean zBooleanValue;
        Boolean boolLJI;
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null && (boolLJI = iXrtcSdkInquireServiceLIZLLL.LJI()) != null) {
                zBooleanValue = boolLJI.booleanValue();
            } else {
                zBooleanValue = false;
            }
            return Boolean.valueOf(zBooleanValue);
        }
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final Pair<List<String>, List<String>> LJJIFFI() {
        Pair<List<String>, List<String>> pairLJJIFFI;
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ == null || (pairLJJIFFI = iXrtcSdkServiceLJ.LJJIFFI()) == null) {
                return new Pair<>(null, null);
            }
            return pairLJJIFFI;
        }
        return new Pair<>(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJIIIZ(long j) {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJIIIZ(j);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJFF(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null) {
                iXrtcSdkInquireServiceLIZLLL.LJFF(fragment);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJIILJJIL(long j) {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null) {
                return iXrtcSdkInquireServiceLIZLLL.LJIILJJIL(j);
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIILLIIL(final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrALogGlobal.LIZ.LJ("XrtcEntrance", "IMXRtcProxyImpl # observeChatCallRoomStatus", true);
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jsf
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJIILLIIL(callback);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal.LIZ.LJI("XrtcEntrance", "IMXRtcProxyImpl # observeChatCallRoomStatus fail: versionUnAvailable", true);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final String LJIIZILJ(final long j) {
        XrALogGlobal.LIZ.LJ("XrtcEntrance", "IMXRtcProxyImpl # getGroupChatRoomId", true);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jsw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                T tLJIIZILJ;
                Ref.ObjectRef<String> objectRef2 = objectRef;
                IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
                if (iXrtcSdkInquireServiceLIZLLL != null) {
                    tLJIIZILJ = iXrtcSdkInquireServiceLIZLLL.LJIIZILJ(j);
                } else {
                    tLJIIZILJ = 0;
                }
                objectRef2.element = tLJIIZILJ;
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMXRtcProxyImpl # getGroupChatRoomId fail: ");
                sb.append(i);
                xrALogGlobal.LJI("XrtcEntrance", StringBuilderCache.release(sb), true);
            }
        });
        return (String) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final Integer LJJII(String str) {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                return iXrtcSdkServiceLJ.LJJII(str);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final Map<String, String> LJJIII(String str) {
        Map<String, String> mapLJJIII;
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ == null || (mapLJJIII = iXrtcSdkServiceLJ.LJJIII(str)) == null) {
                return new HashMap();
            }
            return mapLJJIII;
        }
        return new HashMap();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJIJLIJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (XrtcSdkProxy.LJI()) {
            LJJL(message, new ALambdaS973S0100000_36(message, 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (XrtcSdkProxy.LJI()) {
            LJJL(message, new ALambdaS973S0100000_36(message, 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJJZ(FragmentActivity fragmentActivity) {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null) {
                iXrtcSdkInquireServiceLIZLLL.LJIIL(fragmentActivity);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LIZJ(Activity activity) {
        Class<? extends Activity> videoRecordActivityClass;
        IActivityNameService iActivityNameServiceClassnameService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Class<?> cls = activity.getClass();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iActivityNameServiceClassnameService = orNull.classnameService()) != null) {
            videoRecordActivityClass = iActivityNameServiceClassnameService.getVideoRecordActivityClass();
        } else {
            videoRecordActivityClass = null;
        }
        if (Intrinsics.areEqual(cls, videoRecordActivityClass) || !XrtcSdkProxy.LJI()) {
            return false;
        }
        return C1837720xoV.LIZ.LIZJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJIZ(final long j) {
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMXRtcProxyImpl # unObserveSimpleRoomInfo start: ");
        sb.append(j);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jse
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJIIZILJ(j);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal.LIZ.LJI("XrtcEntrance", "IMXRtcProxyImpl # unObserveSimpleRoomInfo fail: versionUnAvailable", true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJIL(final Long l) {
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMXRtcProxyImpl # unObserveCurrentRoomStatus conversationShortId: ");
        sb.append(l);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        if (l != null) {
            l.longValue();
            LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jt2
                @Override // X.InterfaceC1302190jsk
                public final void onFailed(int i) {
                }

                @Override // X.InterfaceC1302190jsk
                public final void onSuccess() {
                    IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
                    if (iXrtcSdkInquireServiceLIZLLL != null) {
                        iXrtcSdkInquireServiceLIZLLL.LJJIFFI(l.longValue());
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJ(String conversationId) {
        String str;
        Activity[] activityStack;
        String conversationId2;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        Message lastMessage = conversationLJII.getLastMessage();
        if (lastMessage != null && (localExt = lastMessage.getLocalExt()) != null) {
            str = localExt.get("real_name_cert_mark");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && (activityStack = ActivityStack.getActivityStack()) != null) {
            for (Activity activity : activityStack) {
                SessionInfo sessionInfoLJJIZ = C1754270vdu.LIZIZ().LJJIZ(activity, false, true);
                if (sessionInfoLJJIZ != null) {
                    conversationId2 = sessionInfoLJJIZ.getConversationId();
                } else {
                    conversationId2 = null;
                }
                if (Intrinsics.areEqual(conversationId2, conversationId)) {
                    if (activity != null) {
                        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                        c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
                        SystemContent systemContent = new SystemContent();
                        systemContent.setType(100602);
                        systemContent.setTips("为保证你的隐私和账号安全，请实名认证后和对方通话 {{1}}");
                        SystemContent.Key key = new SystemContent.Key();
                        key.setKey(ProfileManager.VERSION);
                        key.setAction(36);
                        key.setName("去认证");
                        systemContent.setTemplate(new SystemContent.Key[]{key});
                        c1743650vMmLIZIZ.LJIIJ(systemContent);
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("real_name_cert_mark", ProfileManager.VERSION));
                        MessageTask messageTask = c1743650vMmLIZIZ.LIZ;
                        messageTask.LJII = mapMutableMapOf;
                        messageTask.LJIIL = true;
                        MessageSender.LIZIZ(messageTask);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJIJIL(long j, Long l) {
        if (XrtcSdkProxy.LJI()) {
            return C1837720xoV.LIZ.LJJIJ(j, l, null);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJII(long j, Function1<? super Boolean, Unit> successCallback) {
        IXrtcSdkService iXrtcSdkServiceLJ;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        if (XrtcSdkProxy.LJI() && (iXrtcSdkServiceLJ = XrtcSdkProxy.LJ()) != null) {
            iXrtcSdkServiceLJ.LJII(j, successCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIILL(int i, boolean z) {
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null) {
                iXrtcSdkInquireServiceLIZLLL.LJIILL(i, z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIL(DialogFragment fragment, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null) {
                iXrtcSdkInquireServiceLIZLLL.LJIL(fragment, containerView);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJIIZ(String str, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL != null) {
                iXrtcSdkInquireServiceLIZLLL.LJJIIZ(str, callback);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIJI(final long j, final Function6<? super Long, ? super Integer, ? super String, ? super List<Long>, ? super List<String>, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMXRtcProxyImpl # observeSimpleRoomInfo start: ");
        sb.append(j);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jsh
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJIJI(j, callback);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMXRtcProxyImpl # observeSimpleRoomInfo fail: ");
                sb2.append(i);
                xrALogGlobal2.LJI("XrtcEntrance", StringBuilderCache.release(sb2), true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJJIZL(Context context, final StartIMSingleCallParams params) {
        final long jCalCulateRecordTime;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getToUser() == null) {
            XrALogGlobal.LIZ.LJI("XrtcEntrance", "IMXRtcProxyImpl # startChatCall params.toUse = null", true);
            return;
        }
        StartCallPointer startCallPointer = params.getStartCallPointer();
        if (startCallPointer != null) {
            jCalCulateRecordTime = startCallPointer.calCulateRecordTime();
        } else {
            jCalCulateRecordTime = 0;
        }
        LJJJLL(3, null, new InterfaceC1302190jsk() { // from class: X.0xoW
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                XrFlowerTaskParam xrFlowerTaskParam;
                Long lValueOf;
                String secUid;
                String selfApplyEffect;
                String otherApplyEffect;
                String uid;
                long jCalCulateRecordTime2;
                Integer taskType;
                String flowerTaskEnterFrom;
                String flowerTaskToken;
                String flowerTaskUniqueId;
                XrALogGlobal.LIZ.LJ("XrtcEntrance", "IMXRtcProxyImpl # startChatCall, real startAvCall1v1", true);
                String secUid2 = null;
                if (params.getFlowerTaskParams() != null) {
                    StartIMSingleCallParams.FlowerTaskParams flowerTaskParams = params.getFlowerTaskParams();
                    if (flowerTaskParams != null) {
                        taskType = flowerTaskParams.getTaskType();
                    } else {
                        taskType = null;
                    }
                    StartIMSingleCallParams.FlowerTaskParams flowerTaskParams2 = params.getFlowerTaskParams();
                    if (flowerTaskParams2 != null) {
                        flowerTaskEnterFrom = flowerTaskParams2.getFlowerTaskEnterFrom();
                    } else {
                        flowerTaskEnterFrom = null;
                    }
                    StartIMSingleCallParams.FlowerTaskParams flowerTaskParams3 = params.getFlowerTaskParams();
                    if (flowerTaskParams3 != null) {
                        flowerTaskToken = flowerTaskParams3.getFlowerTaskToken();
                    } else {
                        flowerTaskToken = null;
                    }
                    StartIMSingleCallParams.FlowerTaskParams flowerTaskParams4 = params.getFlowerTaskParams();
                    if (flowerTaskParams4 != null) {
                        flowerTaskUniqueId = flowerTaskParams4.getFlowerTaskUniqueId();
                    } else {
                        flowerTaskUniqueId = null;
                    }
                    xrFlowerTaskParam = new XrFlowerTaskParam(taskType, flowerTaskEnterFrom, flowerTaskToken, flowerTaskUniqueId, null, null);
                } else {
                    xrFlowerTaskParam = null;
                }
                StartCallPointer startCallPointer2 = params.getStartCallPointer();
                if (startCallPointer2 != null) {
                    StartCallPointer startCallPointer3 = params.getStartCallPointer();
                    if (startCallPointer3 != null) {
                        jCalCulateRecordTime2 = startCallPointer3.calCulateRecordTime();
                    } else {
                        jCalCulateRecordTime2 = 0;
                    }
                    startCallPointer2.setDurationPluginCheck(jCalCulateRecordTime2 - jCalCulateRecordTime);
                }
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJJJIL();
                }
                IXrtcSdkService iXrtcSdkServiceLJ2 = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ2 != null) {
                    IMUser toUser = params.getToUser();
                    if (toUser != null && (uid = toUser.getUid()) != null) {
                        lValueOf = Long.valueOf(Long.parseLong(uid));
                    } else {
                        lValueOf = null;
                    }
                    IMUser toUser2 = params.getToUser();
                    if (toUser2 != null) {
                        secUid = toUser2.getSecUid();
                    } else {
                        secUid = null;
                    }
                    int cameraOffStatus = params.getCameraOffStatus();
                    String enterFrom = params.getEnterFrom();
                    String clickFrom = params.getClickFrom();
                    Integer onlineDot = params.getOnlineDot();
                    HashMap<String, Object> eventExt = params.getEventExt();
                    String onlineStatus = params.getOnlineStatus();
                    AwemeCallExtraParam.GameCallParams gameCallParams = new AwemeCallExtraParam.GameCallParams(params.isGameCall(), true);
                    StartIMSingleCallParams.ApplyEffectParams effectParams = params.getEffectParams();
                    if (effectParams != null) {
                        selfApplyEffect = effectParams.getSelfApplyEffect();
                    } else {
                        selfApplyEffect = null;
                    }
                    StartIMSingleCallParams.ApplyEffectParams effectParams2 = params.getEffectParams();
                    if (effectParams2 != null) {
                        otherApplyEffect = effectParams2.getOtherApplyEffect();
                    } else {
                        otherApplyEffect = null;
                    }
                    AwemeCallExtraParam.ApplyEffectParams applyEffectParams = new AwemeCallExtraParam.ApplyEffectParams(0, selfApplyEffect, otherApplyEffect);
                    boolean inChatRoomUseDialogFragment = params.getInChatRoomUseDialogFragment();
                    String callEndEventParams = params.getCallEndEventParams();
                    StartCallPointer startCallPointer4 = params.getStartCallPointer();
                    Long convShortId = params.getConvShortId();
                    IMUser toUser3 = params.getToUser();
                    if (toUser3 != null) {
                        secUid2 = toUser3.getSecUid();
                    }
                    iXrtcSdkServiceLJ2.LJJJJ(lValueOf, secUid, 1, cameraOffStatus, new AwemeCallExtraParam(onlineStatus, onlineDot, callEndEventParams, enterFrom, clickFrom, null, null, 0, null, eventExt, xrFlowerTaskParam, false, gameCallParams, false, applyEffectParams, null, null, null, true, null, 0, null, 0, false, inChatRoomUseDialogFragment, null, startCallPointer4, null, convShortId, secUid2, params.getXrMobParams()), AFLambdaS326S0000000_28.get$arr$(19));
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMXRtcProxyImpl # startChatCall fail, ");
                sb.append(i);
                xrALogGlobal.LJI("XrtcEntrance", StringBuilderCache.release(sb), true);
            }
        });
    }

    public final void LJJL(Message message, Function2<? super Integer, Object, Unit> function2) {
        String displayName;
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        int msgType = message.getMsgType();
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null && iXrtcSdkInquireServiceLIZLLL.LJIJI(msgType)) {
            return;
        }
        int msgType2 = message.getMsgType();
        if (msgType2 != 5) {
            if (msgType2 != 27) {
                if (msgType2 != 30) {
                    if (msgType2 != 74) {
                        if (msgType2 != 90) {
                            if (msgType2 != 140) {
                                if (msgType2 != 502) {
                                    if (msgType2 != 7) {
                                        if (msgType2 != 8) {
                                            function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent("[暂不支持查看]"));
                                            return;
                                        } else {
                                            function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent("分享了一个[作品]"));
                                            return;
                                        }
                                    }
                                    function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent(((TextContent) GsonUtil.fromJson(message.getContent(), TextContent.class)).getText()));
                                    return;
                                }
                                function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent("[地理位置]"));
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent("[你收到一个红包]"));
                    return;
                }
                function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent("发送了一段[视频]"));
                return;
            }
            function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent("发送了一张[图片]"));
            return;
        }
        EmojiContent emojiContent = (EmojiContent) GsonUtil.fromJson(message.getContent(), EmojiContent.class);
        if (emojiContent.getType() == 507) {
            String displayName2 = emojiContent.getDisplayName();
            if (displayName2 != null && StringsKt__StringsKt.contains$default((CharSequence) displayName2, (CharSequence) "戳一戳", false, 2, (Object) null)) {
                displayName = "戳了一下你";
            } else {
                displayName = emojiContent.getDisplayName();
            }
        } else {
            displayName = "发送了一个[表情]";
        }
        if (LIZLLL()) {
            function2.invoke(Integer.valueOf(XrChatMsgType.TEXT.getValue()), new XrTextContent(displayName));
        } else {
            function2.invoke(Integer.valueOf(XrChatMsgType.INTERACTIVE_EMOJI.getValue()), new XrEmojiContent(Long.valueOf(emojiContent.getImageId()), emojiContent.getDisplayName(), null));
        }
    }

    public static void LJJJLL(int i, String str, InterfaceC1302190jsk interfaceC1302190jsk) {
        XrtcSdkProxy.LJFF(InitScene.USER_ACTION, i, str, interfaceC1302190jsk, false, 16);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIJJ(Long l, Long l2, String str) {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            iXrtcSdkInquireServiceLIZLLL.LJIJJ(l, l2, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJJ(Long l, Long l2, String str) {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJJ(l, l2, str);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJLIIL(Context context, final StartIMGroupCallParams params, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        XrALogGlobal.LIZ.LJ("XrtcEntrance", "IMXRtcProxyImpl # startChatCallMulti", true);
        LJJJLL(3, null, new InterfaceC1302190jsk() { // from class: X.0xoX
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                String selfApplyEffect;
                long jCalCulateRecordTime;
                StartCallPointer startCallPointer = params.getStartCallPointer();
                if (startCallPointer != null) {
                    StartCallPointer startCallPointer2 = params.getStartCallPointer();
                    long startTime = 0;
                    if (startCallPointer2 != null) {
                        jCalCulateRecordTime = startCallPointer2.calCulateRecordTime();
                    } else {
                        jCalCulateRecordTime = 0;
                    }
                    StartCallPointer startCallPointer3 = params.getStartCallPointer();
                    if (startCallPointer3 != null) {
                        startTime = startCallPointer3.getStartTime();
                    }
                    startCallPointer.setDurationPreCheck(jCalCulateRecordTime - startTime);
                }
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    Long lValueOf = Long.valueOf(params.getConversationId());
                    List<Pair<Long, String>> imUidList = params.getImUidList();
                    String enterFrom = params.getEnterFrom();
                    String clickFrom = params.getClickFrom();
                    String onlineStatus = params.getOnlineStatus();
                    Integer onlineDot = params.getOnlineDot();
                    int cameraOffStatus = params.getCameraOffStatus();
                    AwemeCallExtraParam.GameCallParams gameCallParams = new AwemeCallExtraParam.GameCallParams(params.isGameCall(), true);
                    HashMap<String, Object> eventExt = params.getEventExt();
                    StartIMSingleCallParams.ApplyEffectParams effectParams = params.getEffectParams();
                    String otherApplyEffect = null;
                    if (effectParams != null) {
                        selfApplyEffect = effectParams.getSelfApplyEffect();
                    } else {
                        selfApplyEffect = null;
                    }
                    StartIMSingleCallParams.ApplyEffectParams effectParams2 = params.getEffectParams();
                    if (effectParams2 != null) {
                        otherApplyEffect = effectParams2.getOtherApplyEffect();
                    }
                    iXrtcSdkServiceLJ.LJJJ(lValueOf, imUidList, new AwemeCallExtraParam(onlineStatus, onlineDot, params.getCallEndEventParams(), enterFrom, clickFrom, null, Integer.valueOf(cameraOffStatus), 0, null, eventExt, null, false, gameCallParams, false, new AwemeCallExtraParam.ApplyEffectParams(0, selfApplyEffect, otherApplyEffect), null, null, null, true, null, 0, null, 0, false, false, null, params.getStartCallPointer(), null, null, null, params.getXrMobParams()), function0);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMXRtcProxyImpl # startChatCallMulti fail: ");
                sb.append(i);
                xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final boolean LJIJ(long j, Long l, String str) {
        if (!XrtcSdkProxy.LJI()) {
            return true;
        }
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null && !iXrtcSdkInquireServiceLIZLLL.LJIJJLI(false)) {
            return false;
        }
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL2 = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL2 == null) {
            return true;
        }
        return iXrtcSdkInquireServiceLIZLLL2.LJIJ(j, l, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJIJJLI(String callId, Function0<Unit> onContinue, Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        if (XrtcSdkProxy.LJI()) {
            C1837720xoV c1837720xoV = C1837720xoV.LIZ;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                iXrtcSdkServiceLJ.LJIJJLI(callId, onContinue, onCancel);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJIJIIJIL(final String str, final Long l, final Function1<? super List<Pair<Long, String>>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMXRtcProxyImpl # getCurrentParticipants conversationShortId: ");
        sb.append(str);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        final ArrayList arrayList = new ArrayList();
        LJJJLL(1, null, new InterfaceC1302190jsk() { // from class: X.0jsb
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    List<InterfaceC1302110jsc> listLJJ = iXrtcSdkServiceLJ.LJJ(l, str);
                    if (listLJJ != null) {
                        List<Pair<Long, String>> list = arrayList;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJ, 10));
                        for (InterfaceC1302110jsc interfaceC1302110jsc : listLJJ) {
                            Long lValueOf = Long.valueOf(interfaceC1302110jsc.getUserImUid());
                            String userSecUid = interfaceC1302110jsc.getUserSecUid();
                            if (userSecUid == null) {
                                userSecUid = "";
                            }
                            arrayList2.add(new Pair(lValueOf, userSecUid));
                        }
                        list.addAll(arrayList2);
                    }
                }
                XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMXRtcProxyImpl # getCurrentParticipants conversationShortId: ");
                sb2.append(str);
                sb2.append(", resList=");
                sb2.append(arrayList);
                xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                callback.invoke(arrayList);
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                callback.invoke(arrayList);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJJI(final int i, String str, final Function1<? super Boolean, Unit> function1) {
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMXRtcProxyImpl # checkChatCallEnabled start, mode=");
        sb.append(i);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        LJJJLL(i, str, new InterfaceC1302190jsk() { // from class: X.0jsv
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL;
                boolean z = true;
                if (i != 4 && ((iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL()) == null || !iXrtcSdkInquireServiceLIZLLL.LJIJJLI(false))) {
                    z = false;
                }
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i2) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJIIZI(final Long l, final long j, final StartIMGroupFeedShareParams startIMGroupFeedShareParams, String str, final Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrALogGlobal.LIZ.LJ("XrtcEntrance", "IMXRtcProxyImpl # selectAndInvokeGroupCall.", true);
        LJJJLL(3, str, new InterfaceC1302190jsk() { // from class: X.0xXR
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                AwemeCallExtraParam awemeCallExtraParam;
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    Long l2 = l;
                    long j2 = j;
                    StartIMGroupFeedShareParams startIMGroupFeedShareParams2 = startIMGroupFeedShareParams;
                    if (startIMGroupFeedShareParams2 == null) {
                        awemeCallExtraParam = null;
                    } else {
                        awemeCallExtraParam = new AwemeCallExtraParam(null, null, null, startIMGroupFeedShareParams2.getEnterFrom(), startIMGroupFeedShareParams.getClickFrom(), startIMGroupFeedShareParams.getInvokeSource(), null, 0, null, null, null, false, null, false, null, null, null, null, true, null, 0, null, 0, false, false, null, null, C1818520xJX.LIZ(startIMGroupFeedShareParams.getXrFromPage()), null, null, startIMGroupFeedShareParams.getXrMobParams());
                    }
                    iXrtcSdkServiceLJ.LJJIL(j2, l2, awemeCallExtraParam, callback);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMXRtcProxyImpl # startCallFeedShare fail: ");
                sb.append(i);
                xrALogGlobal.LJI("XrtcEntrance", StringBuilderCache.release(sb), true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJIJL(final Long l, final List uidList, final String enterFrom, final String clickFrom, final String xrFromPage, final String str, final XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrFromPage, "xrFromPage");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        XrALogGlobal.LIZ.LJ("XrtcEntrance", "IMXRtcProxyImpl # startCallFeedShare.", true);
        LJJJLL(3, null, new InterfaceC1302190jsk() { // from class: X.0xXO
            public final /* synthetic */ boolean LJI = false;

            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJJIJLIJ(l, uidList, new AwemeCallExtraParam(null, null, null, enterFrom, clickFrom, str, null, 0, null, null, null, false, null, false, null, null, null, null, true, null, 0, null, 0, false, this.LJI, null, null, C1818520xJX.LIZ(xrFromPage), null, null, xrMobParams), "", null);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMXRtcProxyImpl # startCallFeedShare fail: ");
                sb.append(i);
                xrALogGlobal.LJI("XrtcEntrance", StringBuilderCache.release(sb), true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJJ(Context context, final long j, final List<Pair<Long, String>> imUidList, final List<String> list, final String str, final String str2, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imUidList, "imUidList");
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMXRtcProxyImpl # inviteChatCall start: callId: ");
        sb.append(j);
        sb.append(", imUidList: ");
        sb.append(imUidList);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        LJJJLL(3, null, new InterfaceC1302190jsk() { // from class: X.0jsd
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJIL(j, imUidList, list, str, str2, function0);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMXRtcProxyImpl # inviteChatCall fail: ");
                sb2.append(i);
                xrALogGlobal2.LJI("XrtcEntrance", StringBuilderCache.release(sb2), true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void LJJJJLI(Context context, final long j, final XrMobParams xrMobParams, final String enterFrom, final String clickFrom, final boolean z, final boolean z2, final Function2<? super Boolean, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMXRtcProxyImpl # joinChatCall start: ");
        sb.append(j);
        sb.append(", ");
        sb.append(enterFrom);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        LJJJLL(3, null, new InterfaceC1302190jsk() { // from class: X.0jt5
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJJJJJ(String.valueOf(j), enterFrom);
                }
                IXrtcSdkService iXrtcSdkServiceLJ2 = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ2 != null) {
                    iXrtcSdkServiceLJ2.LJIJ(j, enterFrom, clickFrom, z2, z, null, function2, xrMobParams);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMXRtcProxyImpl # joinChatCall fail: ");
                sb2.append(i);
                xrALogGlobal2.LJI("XrtcEntrance", StringBuilderCache.release(sb2), true);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcProxy
    public final void handleVoipCmd(final long j, final long j2, final long j3, final long j4, final int i, final boolean z, final long j5, final JsonElement traceInfo, final JsonElement callInfo, final JsonElement individual) {
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(callInfo, "callInfo");
        Intrinsics.checkNotNullParameter(individual, "individual");
        LJJJLL(2, null, new InterfaceC1302190jsk() { // from class: X.0jt6
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMXRtcProxyImpl # handleVoipCmd, roomId=");
                sb.append(j);
                sb.append(", sequenceId=");
                sb.append(j2);
                sb.append(", fromUserId=");
                sb.append(j3);
                sb.append(", payloadType=");
                sb.append(i);
                sb.append(", isInstantMsg=");
                sb.append(z);
                sb.append(", createAt=");
                sb.append(j5);
                xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.handleVoipCmd(j, j2, j3, j4, i, z, j5, traceInfo, callInfo, individual);
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i2) {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMXRtcProxyImpl # handleVoipCmd fail, ");
                sb.append(i2);
                xrALogGlobal.LJI("XrtcEntrance", StringBuilderCache.release(sb), true);
            }
        });
    }
}
