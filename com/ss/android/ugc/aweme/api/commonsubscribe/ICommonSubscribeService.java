package com.ss.android.ugc.aweme.api.commonsubscribe;

import X.C389920FAl;
import X.C390130FBg;
import X.C390140FBh;
import X.InterfaceC390170FBk;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeGetResponse;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* loaded from: classes54.dex */
public interface ICommonSubscribeService {
    void LIZ(C389920FAl c389920FAl);

    boolean LIZIZ(boolean z);

    Disposable LIZJ(C390130FBg c390130FBg, C390140FBh c390140FBh);

    List<IInterceptor> LIZLLL();

    void LJ(C389920FAl c389920FAl);

    ICommonSubscribePanelService LJFF();

    void LJI(String str, InterfaceC390170FBk<SubscribeGetResponse> interfaceC390170FBk);

    boolean LJII(boolean z);

    void LJIIJJI(Context context, String str);

    List<Class<? extends XBridgeMethod>> registerXBridge();
}
