package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C0PFP;
import X.C123Y;
import X.C197323122c;
import X.C197347123a;
import X.C19758012Bz;
import X.InterfaceC197322122b;
import X.InterfaceC197466127p;
import Y.ACListenerS51S0200000_39;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.cloudgame.CGDownloadMediaType;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGAlbumSaveProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.view.DownloadProgressDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGAlbumSaveProvider extends C123Y {
    public final String b = "CGAlbumSaveProvider";
    public final Map<InterfaceC197322122b, DownloadProgressDialog> c = new LinkedHashMap();

    public final void LJJJJZI(InterfaceC197322122b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(this, callback, 71));
    }

    public final void LJJJLIIL(String url, CGDownloadMediaType mediaType, TokenCert cert, final C0PFP rawCallback) {
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        FragmentActivity activity;
        InterfaceC197466127p interfaceC197466127p2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(rawCallback, "rawCallback");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            DownloadProgressDialog downloadProgressDialog = new DownloadProgressDialog(context);
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(downloadProgressDialog, 324));
            final WeakReference weakReference = new WeakReference(this);
            InterfaceC197322122b interfaceC197322122b = new InterfaceC197322122b(weakReference, rawCallback) { // from class: X.122d
                public final WeakReference<CGAlbumSaveProvider> LIZ;
                public final InterfaceC197322122b LIZIZ;

                @Override // X.InterfaceC197322122b
                public final void LIZ() {
                    CGAlbumSaveProvider cGAlbumSaveProvider = this.LIZ.get();
                    if (cGAlbumSaveProvider != null) {
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(cGAlbumSaveProvider, this, 72));
                    }
                    InterfaceC197322122b interfaceC197322122b2 = this.LIZIZ;
                    if (interfaceC197322122b2 != null) {
                        interfaceC197322122b2.LIZ();
                    }
                }

                @Override // X.InterfaceC197322122b
                public final void cancel() {
                    CGAlbumSaveProvider cGAlbumSaveProvider = this.LIZ.get();
                    if (cGAlbumSaveProvider != null) {
                        cGAlbumSaveProvider.LJJJJZI(this);
                    }
                    InterfaceC197322122b interfaceC197322122b2 = this.LIZIZ;
                    if (interfaceC197322122b2 != null) {
                        interfaceC197322122b2.cancel();
                    }
                }

                @Override // X.InterfaceC197322122b
                public final void onSuccess() {
                    CGAlbumSaveProvider cGAlbumSaveProvider = this.LIZ.get();
                    if (cGAlbumSaveProvider != null) {
                        cGAlbumSaveProvider.LJJJJZI(this);
                    }
                    InterfaceC197322122b interfaceC197322122b2 = this.LIZIZ;
                    if (interfaceC197322122b2 != null) {
                        interfaceC197322122b2.onSuccess();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "albumSaveProvider");
                    this.LIZ = weakReference;
                    this.LIZIZ = rawCallback;
                }

                @Override // X.InterfaceC197322122b
                public final void onFail(int i, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    CGAlbumSaveProvider cGAlbumSaveProvider = this.LIZ.get();
                    if (cGAlbumSaveProvider != null) {
                        cGAlbumSaveProvider.LJJJJZI(this);
                    }
                    InterfaceC197322122b interfaceC197322122b2 = this.LIZIZ;
                    if (interfaceC197322122b2 != null) {
                        interfaceC197322122b2.onFail(i, msg);
                    }
                }

                @Override // X.InterfaceC197322122b
                public final void onProgress(final int i, final float f) {
                    final CGAlbumSaveProvider cGAlbumSaveProvider = this.LIZ.get();
                    if (cGAlbumSaveProvider != null) {
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.CGAlbumSaveProvider$updateDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                Object objCreateFailure;
                                CGAlbumSaveProvider cGAlbumSaveProvider2 = cGAlbumSaveProvider;
                                InterfaceC197322122b interfaceC197322122b2 = this;
                                int i2 = i;
                                float f2 = f;
                                try {
                                    DownloadProgressDialog downloadProgressDialog2 = (DownloadProgressDialog) ((LinkedHashMap) cGAlbumSaveProvider2.c).get(interfaceC197322122b2);
                                    if (downloadProgressDialog2 != null) {
                                        downloadProgressDialog2.setProgress(i2);
                                        downloadProgressDialog2.setRemainSize(f2);
                                        objCreateFailure = Unit.INSTANCE;
                                    } else {
                                        objCreateFailure = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGAlbumSaveProvider$updateDialog$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C197347123a.LIZIZ(cGAlbumSaveProvider.b, "updateDialog err", thM1869exceptionOrNullimpl);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    InterfaceC197322122b interfaceC197322122b2 = this.LIZIZ;
                    if (interfaceC197322122b2 != null) {
                        interfaceC197322122b2.onProgress(i, f);
                    }
                }
            };
            C197323122c c197323122c = new C197323122c(url, mediaType, cert);
            c197323122c.LJFF = interfaceC197322122b;
            this.c.put(interfaceC197322122b, downloadProgressDialog);
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (interfaceC197466127p2 = c19758012Bz2.LIZ) != null) {
                activity = interfaceC197466127p2.getActivity();
            } else {
                activity = null;
            }
            c197323122c.LIZLLL(activity);
            downloadProgressDialog.setCloseViewClickListener(new ACListenerS51S0200000_39(c197323122c, this, 10));
        }
    }
}
