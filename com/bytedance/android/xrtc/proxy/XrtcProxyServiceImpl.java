package com.bytedance.android.xrtc.proxy;

import X.C1302430jt8;
import X.C1751720vZn;
import X.C1827130xXQ;
import X.C1837710xoU;
import X.C1837720xoV;
import X.C1837750xoY;
import X.InterfaceC1837770xoa;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.init.XRtcInitializer;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.xrtc.XrtcMainProxy;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrtcProxyServiceImpl implements IXrtcProxyService {
    public static volatile XrtcProxyServiceImpl LIZ;

    public static XrtcProxyServiceImpl LJJIJIIJI() {
        if (LIZ == null) {
            synchronized (XrtcProxyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrtcProxyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIJJ() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZ() {
        return C1837720xoV.LIZ.LIZ();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZIZ() {
        return C1837720xoV.LIZ.LIZIZ();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZLLL() {
        return C1837720xoV.LIZ.LIZLLL();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final String LJ() {
        return C1837720xoV.LIZ.LJ();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJII() {
        return C1837720xoV.LIZ.LJII();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIIIZZ() {
        return C1837720xoV.LIZ.LJIIIIZZ();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIIZ() {
        return C1837720xoV.LIZ.LJIIIZ();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIJJI() {
        return C1837720xoV.LIZ.LJIIJJI();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIL() {
        return C1837720xoV.LIZ.LJIIL();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIIZILJ() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        XrSettingsService xrSettingsService = XrSettingsService.LIZ;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIL() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        XRtcInitializer.forceInit();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final C1837710xoU LJJIIJ() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        return new C1837710xoU();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJJIIJZLJL() {
        return C1837720xoV.LIZ.LJJIIJZLJL();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJIIZ() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        XRtcInitializer.initFirst();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final C1302430jt8 LJJIIZI() {
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        return new C1302430jt8();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean isInAvCall() {
        return C1837720xoV.LIZ.isInAvCall();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIILIIL() {
        XrtcMainProxy mainProxy = XrtcMainProxy.LIZ;
        Intrinsics.checkNotNullParameter(mainProxy, "mainProxy");
        C1837720xoV.LIZ.LJIILIIL();
    }

    public static IXrtcProxyService LJJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrtcProxyService.class, false);
        if (serviceFromMap != null) {
            return (IXrtcProxyService) serviceFromMap;
        }
        return LJJIJIIJI();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIILJJIL(String str) {
        return C1837720xoV.LIZ.LJIILJJIL(str);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJJII(int i) {
        return C1837720xoV.LIZ.LJJII(i);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1837720xoV.LIZ.LIZJ(activity);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIILL(C1751720vZn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1837720xoV.LIZ.LJIILL(listener);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIJ(List uidList) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C1837720xoV.LIZ.LJIJ(uidList);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJ(InterfaceC1837770xoa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1837720xoV.LIZ.LJJ(listener);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final List<Pair<String, IJavaMethod>> LJIJI(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        return C1837720xoV.LIZ.LJIJI(weakReference, iESJsBridge);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJI(Aweme aweme, boolean z) {
        C1837720xoV.LIZ.LJJI(aweme, z);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJIFFI(Function0 function0, Function0 function02) {
        C1837720xoV.LIZ.LJJIFFI(function0, function02);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJFF(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1837720xoV.LIZ.LJFF(activity, uri);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIIJ(HashMap<String, String> dict, Function1<Object, Unit> onResult) {
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        C1837720xoV.LIZ.LJIIJ(dict, onResult);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIILLIIL(String str, Long l, boolean z) {
        C1837720xoV.LIZ.LJIILLIIL(str, l, z);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJI(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1837720xoV.LIZ.LJI(context, uri, z);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJIII(long j, String enterFrom, String clickFrom, String str, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        C1837720xoV.LIZ.LJJIII(j, enterFrom, clickFrom, str, xrMobParams);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIJJLI(Long l, List<Pair<Long, String>> uidList, String xrFromPage, String enterFrom, String clickFrom, String str, String editText, String subEventPage, C1837750xoY c1837750xoY, C1827130xXQ c1827130xXQ, int i, String str2, Integer num, boolean z, boolean z2, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(xrFromPage, "xrFromPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(subEventPage, "subEventPage");
        C1837720xoV.LIZ.LJIJJLI(l, uidList, xrFromPage, enterFrom, clickFrom, str, editText, subEventPage, c1837750xoY, c1827130xXQ, i, str2, num, z, z2, function1);
    }
}
