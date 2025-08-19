package com.tt.miniapp.component;

import android.net.Uri;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.io.ISonicResolver;
import com.bytedance.sonic.base.service.io.SonicLoaderService;
import com.tt.miniapp.jsbridge.JscLoader;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SonicLoaderServiceImpl implements SonicLoaderService {
    public static final Companion Companion = new Companion();
    public BdpAppContext appContext;
    public final Lazy loader$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 520));

    public static final class Companion {
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        this.appContext = null;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicLoaderService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicLoaderService.DefaultImpls.onResume(this);
    }

    public final JscLoader getLoader() {
        return (JscLoader) this.loader$delegate.getValue();
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        SonicLoaderService.DefaultImpls.onInit(this, sonicApp);
    }

    public final void setAppContext(BdpAppContext bdpAppContext) {
        this.appContext = bdpAppContext;
    }

    public SonicLoaderServiceImpl(BdpAppContext bdpAppContext) {
        this.appContext = bdpAppContext;
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public Uri loadMedia(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        JscLoader loader = getLoader();
        if (loader != null) {
            return loader.loadMedia(url);
        }
        return null;
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public byte[] loadSync(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        JscLoader loader = getLoader();
        if (loader != null) {
            return loader.loadFileNoThrow(path);
        }
        return null;
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public void load(String path, ISonicResolver info) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(info, "info");
        JscLoader loader = getLoader();
        if (loader != null) {
            loader.load(path, info);
        } else {
            info.reject(new IOException("loader is null"));
        }
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public void loadUrl(String url, ISonicResolver resolver) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        JscLoader loader = getLoader();
        if (loader != null) {
            loader.loadUrl(url, resolver);
        } else {
            resolver.reject(new IOException("loader is null"));
        }
    }
}
