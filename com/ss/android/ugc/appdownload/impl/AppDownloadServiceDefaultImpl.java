package com.ss.android.ugc.appdownload.impl;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import X.AbstractC19578111c0;
import X.InterfaceC19579511cE;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.appdownload.impl.method.AbilityAppDownloadListener;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class AppDownloadServiceDefaultImpl implements IAppDownloadService {
    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final boolean LIZIZ(Map<String, String> map) {
        return false;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final AbstractC19578111c0 LIZLLL(Context context, Object obj, String str) {
        return null;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final AbstractC19578111c0 LJFF(Context context, String str) {
        return null;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final IAppDownloadEventListener LJII(String str, String str2, IAppDownloadEventListener iAppDownloadEventListener) {
        return iAppDownloadEventListener;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final IDownloadListener LJIIIIZZ(AbilityAppDownloadListener abilityAppDownloadListener) {
        return abilityAppDownloadListener;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final InterfaceC19579511cE LJIIJJI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void cancel(int i) {
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void cancel(int i, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final int getDownloadId(String str, String str2) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(String str, String str2) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask getDownloadTask(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577611bv getPageLifeMonitor(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577011bp getViewLifeMonitor(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void init(Context context) {
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void pause(int i) {
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final List<Class<? extends IDLXBridgeMethod>> provideIDLMethods() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void restart(int i) {
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void resume(int i) {
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void startInstall(int i) {
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService, com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19578111c0 with(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService, com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19578111c0 with(String str, Object obj) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final /* bridge */ /* synthetic */ AbsDownloadTask with(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final /* bridge */ /* synthetic */ AbsDownloadTask with(String str, Object obj) {
        return null;
    }
}
