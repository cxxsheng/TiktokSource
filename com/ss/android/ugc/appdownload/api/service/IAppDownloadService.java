package com.ss.android.ugc.appdownload.api.service;

import X.AbstractC19578111c0;
import X.InterfaceC19579511cE;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.ugc.appdownload.impl.method.AbilityAppDownloadListener;
import com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public interface IAppDownloadService extends IBaseDownloadService {
    boolean LIZIZ(Map<String, String> map);

    AbstractC19578111c0 LIZLLL(Context context, Object obj, String str);

    AbstractC19578111c0 LJFF(Context context, String str);

    IAppDownloadEventListener LJII(String str, String str2, IAppDownloadEventListener iAppDownloadEventListener);

    IDownloadListener LJIIIIZZ(AbilityAppDownloadListener abilityAppDownloadListener);

    InterfaceC19579511cE LJIIJJI();

    void cancel(int i, boolean z);

    void init(Context context);

    void pause(int i);

    List<Class<? extends IDLXBridgeMethod>> provideIDLMethods();

    void resume(int i);

    void startInstall(int i);

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    AbstractC19578111c0 with(String str);

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    AbstractC19578111c0 with(String str, Object obj);
}
