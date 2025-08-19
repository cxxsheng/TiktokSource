package com.lynx.animax.loader;

import X.C2353731Gy8;
import X.InterfaceC2349091Gqe;
import X.InterfaceC2349101Gqf;
import android.net.Uri;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.loader.AnimaXLoaderCompletionHandler;
import com.lynx.animax.loader.AnimaXLoaderRequest;
import com.lynx.animax.loader.AnimaXLoaderResponse;
import com.lynx.animax.loader.AnimaXLoaderScheme;
import com.lynx.animax.loader.AnimaXResourceLoaderHolder;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes48.dex */
public class AnimaXResourceLoaderHolder {
    public final C2353731Gy8 LIZJ;
    public final List<AnimaXLoader> LIZIZ = new ArrayList();
    public long LIZ = nativeCreate();

    public static native long nativeCreate();

    public static native void nativeDestroy(long j);

    public static native void nativeRegisterLoaderForScheme(long j, AnimaXLoader animaXLoader, int i);

    public final void LIZ(InterfaceC2349091Gqe interfaceC2349091Gqe) {
        AnimaXLoader animaXLoaderCreate = AnimaXLoader.create(interfaceC2349091Gqe);
        this.LIZIZ.add(animaXLoaderCreate);
        nativeRegisterLoaderForScheme(this.LIZ, animaXLoaderCreate, interfaceC2349091Gqe.getScheme().ordinal());
    }

    public AnimaXResourceLoaderHolder(InterfaceC2349101Gqf interfaceC2349101Gqf) {
        this.LIZJ = null;
        final long j = this.LIZ;
        this.LIZJ = new C2353731Gy8(this, new Runnable(j) { // from class: X.1Gqd
            public CallbackRunnable _d_p;
            public long a;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a == 0) {
                    return;
                }
                AnimaXLog.LIZIZ("AnimaXResourceLoaderHolder", "Call nativeDestroy.");
                AnimaXResourceLoaderHolder.nativeDestroy(this.a);
                this.a = 0L;
            }

            {
                this.a = j;
            }
        }, true);
        LIZ(new InterfaceC2349091Gqe() { // from class: X.1GqY
            @Override // X.InterfaceC2349091Gqe
            public final AnimaXLoaderScheme getScheme() {
                return AnimaXLoaderScheme.ASSET;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
            @Override // X.InterfaceC2349091Gqe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.InterfaceC2349121Gqh r5, X.InterfaceC2348971GqS r6) throws java.io.IOException {
                /*
                    r4 = this;
                    boolean r0 = X.C2349011GqW.LIZ(r5, r6)
                    if (r0 == 0) goto L7
                    return
                L7:
                    com.lynx.animax.loader.AnimaXLoaderRequest r5 = (com.lynx.animax.loader.AnimaXLoaderRequest) r5
                    java.lang.String r0 = r5.LIZIZ()
                    r1 = 0
                    if (r0 == 0) goto L14
                    android.net.Uri r1 = android.net.Uri.parse(r0)
                L14:
                    com.lynx.animax.util.AnimaX r0 = com.lynx.animax.util.AnimaX.LIZJ()
                    android.content.Context r0 = r0.LIZJ
                    if (r0 == 0) goto L58
                    android.content.res.AssetManager r2 = r0.getAssets()
                    if (r2 == 0) goto L58
                    java.lang.String r1 = r1.getPath()
                    r0 = 1
                    java.lang.String r3 = r1.substring(r0)
                    java.io.InputStream r1 = r2.open(r3)     // Catch: java.io.IOException -> L3a
                    int r0 = r1.available()     // Catch: java.io.IOException -> L3a
                    byte[] r2 = X.C1783430wOw.LIZJ(r0, r1)     // Catch: java.io.IOException -> L3a
                    if (r2 == 0) goto L58
                    goto L64
                L3a:
                    r2 = move-exception
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "Failed to open asset: "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = " , reason: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "ResourceUtil"
                    com.lynx.animax.util.AnimaXLog.LIZ(r0, r1)
                L58:
                    java.lang.Throwable r1 = new java.lang.Throwable
                    java.lang.String r0 = "failed to load asset"
                    r1.<init>(r0)
                    com.lynx.animax.loader.AnimaXLoaderResponse r1 = com.lynx.animax.loader.AnimaXLoaderResponse.LIZ(r1)
                    goto L6b
                L64:
                    com.lynx.animax.loader.AnimaXLoaderResponse r1 = new com.lynx.animax.loader.AnimaXLoaderResponse
                    com.lynx.animax.loader.AnimaXLoaderResponse$Type r0 = com.lynx.animax.loader.AnimaXLoaderResponse.Type.BYTE_ARRAY
                    r1.<init>(r0, r2)
                L6b:
                    com.lynx.animax.loader.AnimaXLoaderCompletionHandler r6 = (com.lynx.animax.loader.AnimaXLoaderCompletionHandler) r6
                    r6.LIZ(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2349031GqY.LIZ(X.1Gqh, X.1GqS):void");
            }
        });
        LIZ(new InterfaceC2349091Gqe() { // from class: X.1Gqa
            @Override // X.InterfaceC2349091Gqe
            public final AnimaXLoaderScheme getScheme() {
                return AnimaXLoaderScheme.FILE;
            }

            @Override // X.InterfaceC2349091Gqe
            public final void LIZ(InterfaceC2349121Gqh interfaceC2349121Gqh, InterfaceC2348971GqS interfaceC2348971GqS) {
                AnimaXLoaderResponse<Throwable> animaXLoaderResponseLIZ;
                byte[] bArrLIZJ;
                if (C2349011GqW.LIZ(interfaceC2349121Gqh, interfaceC2348971GqS)) {
                    return;
                }
                String strLIZIZ = ((AnimaXLoaderRequest) interfaceC2349121Gqh).LIZIZ();
                Uri uri = null;
                if (strLIZIZ != null) {
                    uri = Uri.parse(strLIZIZ);
                }
                String path = uri.getPath();
                try {
                    FileInputStream fileInputStream = new FileInputStream(path);
                    bArrLIZJ = C1783430wOw.LIZJ(fileInputStream.available(), fileInputStream);
                } catch (IOException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to open local file:");
                    sb.append(path);
                    sb.append(" , reason: ");
                    sb.append(e);
                    AnimaXLog.LIZ("ResourceUtil", StringBuilderCache.release(sb));
                }
                if (bArrLIZJ == null) {
                    animaXLoaderResponseLIZ = AnimaXLoaderResponse.LIZ(new Throwable("load file failed, getByteArrayFromFile returned null."));
                } else {
                    animaXLoaderResponseLIZ = new AnimaXLoaderResponse<>(AnimaXLoaderResponse.Type.BYTE_ARRAY, bArrLIZJ);
                }
                ((AnimaXLoaderCompletionHandler) interfaceC2348971GqS).LIZ(animaXLoaderResponseLIZ);
            }
        });
        LIZ(new InterfaceC2349091Gqe() { // from class: X.1GqX
            @Override // X.InterfaceC2349091Gqe
            public final AnimaXLoaderScheme getScheme() {
                return AnimaXLoaderScheme.DATA_URL;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.1GqS] */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v3, types: [com.lynx.animax.loader.AnimaXLoaderCompletionHandler] */
            @Override // X.InterfaceC2349091Gqe
            public final void LIZ(InterfaceC2349121Gqh interfaceC2349121Gqh, InterfaceC2348971GqS interfaceC2348971GqS) {
                AnimaXLoaderResponse<Throwable> animaXLoaderResponseLIZ;
                try {
                    try {
                        AnimaXLoaderRequest animaXLoaderRequest = (AnimaXLoaderRequest) interfaceC2349121Gqh;
                        String strLIZIZ = animaXLoaderRequest.LIZIZ();
                        byte[] bArrDecode = Base64.decode(strLIZIZ.substring(strLIZIZ.indexOf("base64,") + 7), 0);
                        if (animaXLoaderRequest.LIZ() != null) {
                            animaXLoaderResponseLIZ = new AnimaXLoaderResponse<>(AnimaXLoaderResponse.Type.BITMAP, new C1903920zXH(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length)));
                        } else {
                            animaXLoaderResponseLIZ = new AnimaXLoaderResponse<>(AnimaXLoaderResponse.Type.BYTE_ARRAY, bArrDecode);
                        }
                    } catch (Exception e) {
                        animaXLoaderResponseLIZ = AnimaXLoaderResponse.LIZ(e);
                    }
                    interfaceC2348971GqS = (AnimaXLoaderCompletionHandler) interfaceC2348971GqS;
                    interfaceC2348971GqS.LIZ(animaXLoaderResponseLIZ);
                } catch (Throwable th) {
                    ((AnimaXLoaderCompletionHandler) interfaceC2348971GqS).LIZ(null);
                    throw th;
                }
            }
        });
        if (interfaceC2349101Gqf == null) {
            AnimaXLog.LIZ("AnimaXResourceLoaderHolder", "resourceFactory is null");
            return;
        }
        List<InterfaceC2349091Gqe> listLIZLLL = interfaceC2349101Gqf.LIZLLL();
        if (listLIZLLL == null) {
            AnimaXLog.LIZ("AnimaXResourceLoaderHolder", "loaders is null");
            return;
        }
        Iterator<InterfaceC2349091Gqe> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            LIZ(it.next());
        }
    }
}
