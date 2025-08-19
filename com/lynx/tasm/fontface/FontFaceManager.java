package com.lynx.tasm.fontface;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.fontface.FontFace;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.utils.CallStackUtil;
import com.lynx.tasm.utils.TypefaceUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes21.dex */
public class FontFaceManager {
    public Map<String, StyledTypeface> mCacheTypeface = new HashMap();
    public List<FontFaceGroup> mLoadingFontFace = new ArrayList();

    public static class Holder {
        public static final FontFaceManager INSTANCE = new FontFaceManager();
    }

    public static FontFaceManager getInstance() {
        return Holder.INSTANCE;
    }

    private synchronized StyledTypeface getCacheTypeface(FontFace fontFace) {
        Iterator<Pair<FontFace.TYPE, String>> it = fontFace.getSrc().iterator();
        if (it.hasNext()) {
            Pair<FontFace.TYPE, String> next = it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((FontFace.TYPE) next.first).name());
            sb.append((String) next.second);
            return this.mCacheTypeface.get(StringBuilderCache.release(sb));
        }
        return null;
    }

    private Typeface createTypefaceFromFile(String str, LynxContext lynxContext) {
        try {
            return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(str);
        } catch (RuntimeException e) {
            reportError(30205, "Create typeface from local path failed", str, e, lynxContext);
            return null;
        }
    }

    private synchronized void cacheSrc(FontFace fontFace, StyledTypeface styledTypeface) {
        for (Pair<FontFace.TYPE, String> pair : fontFace.getSrc()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((FontFace.TYPE) pair.first).name());
            sb.append((String) pair.second);
            this.mCacheTypeface.put(StringBuilderCache.release(sb), styledTypeface);
        }
    }

    private Typeface loadTypeFaceFromHttpSRCByGenericResourceFetcher(final LynxContext lynxContext, final String str) {
        LynxResourceRequest lynxResourceRequest = new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeFont);
        lynxResourceRequest.setAsyncMode(LynxResourceRequest.AsyncMode.MOST_SYNC);
        LynxGenericResourceFetcher genericResourceFetcher = lynxContext.getGenericResourceFetcher();
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (genericResourceFetcher != null) {
            genericResourceFetcher.fetchResource(lynxResourceRequest, new LynxResourceCallback<byte[]>() { // from class: com.lynx.tasm.fontface.FontFaceManager.7
                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                public void onResponse(LynxResourceResponse<byte[]> lynxResourceResponse) {
                    if (lynxResourceResponse.getState() == LynxResourceResponse.ResponseState.SUCCESS && lynxResourceResponse.getData() != null) {
                        atomicReference.set(lynxResourceResponse.getData());
                    } else {
                        FontFaceManager fontFaceManager = FontFaceManager.this;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Load font with genericResourceFetcher failed:");
                        sb.append(lynxResourceResponse.getError().getMessage());
                        fontFaceManager.reportError(30202, StringBuilderCache.release(sb), str, null, lynxContext);
                    }
                    countDownLatch.countDown();
                }
            });
        }
        try {
            if (!countDownLatch.await(30L, TimeUnit.SECONDS)) {
                reportError(30202, "Load font with genericResourceFetcher failed:request timeout", str, null, lynxContext);
                return null;
            }
            byte[] bArr = (byte[]) atomicReference.get();
            if (bArr == null || bArr.length == 0) {
                return null;
            }
            return TypefaceUtils.createFromBytes(lynxContext, bArr);
        } catch (InterruptedException e) {
            ThreadMethodProxy.currentThread().interrupt();
            reportError(30202, "Load font with genericResourceFetcher failed", str, e, lynxContext);
            return null;
        }
    }

    private Typeface loadFromBase64(LynxContext lynxContext, FontFace.TYPE type, String str) {
        if (!TextUtils.isEmpty(str) && type != FontFace.TYPE.LOCAL) {
            int iIndexOf = str.indexOf("base64,");
            if (str.startsWith("data:") && iIndexOf != -1) {
                try {
                    return TypefaceUtils.createFromBytes(lynxContext, Base64.decode(str.substring(iIndexOf + 7), 0));
                } catch (Exception e) {
                    reportError(30203, "Error when parsing base64 resource", str, e, lynxContext);
                }
            }
        }
        return null;
    }

    public void invokeTypefaceListenerOnUIThread(final Handler handler, final TypefaceCache.TypefaceListener typefaceListener, final StyledTypeface styledTypeface, final int i) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.fontface.FontFaceManager.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                final Typeface styledTypeFace = styledTypeface.getStyledTypeFace(i);
                handler.post(new Runnable() { // from class: com.lynx.tasm.fontface.FontFaceManager.8.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LLog.i("FontFaceManager", "Lynx load font success.");
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        typefaceListener.onTypefaceUpdate(styledTypeFace, i);
                    }
                });
            }
        });
    }

    private String getPathFromFontResourceProvider(LynxResourceProvider lynxResourceProvider, final LynxContext lynxContext, FontFace.TYPE type, final String str) {
        final String[] strArr = new String[1];
        Bundle bundle = new Bundle();
        bundle.putString("type", type.toString());
        lynxResourceProvider.request(new com.lynx.tasm.provider.LynxResourceRequest(str, bundle), new com.lynx.tasm.provider.LynxResourceCallback<String>() { // from class: com.lynx.tasm.fontface.FontFaceManager.4
            @Override // com.lynx.tasm.provider.LynxResourceCallback
            public void onResponse(com.lynx.tasm.provider.LynxResourceResponse<String> lynxResourceResponse) {
                super.onResponse(lynxResourceResponse);
                String data = lynxResourceResponse.getData();
                if (lynxResourceResponse.success()) {
                    strArr[0] = data;
                } else {
                    FontFaceManager.this.reportError(30202, lynxResourceResponse.getError().getMessage(), str, null, lynxContext);
                }
            }
        });
        return strArr[0];
    }

    public void typefaceHandlerPost(Handler handler, TypefaceCache.TypefaceListener typefaceListener, StyledTypeface styledTypeface, Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LLog.i("FontFaceManager", "Lynx load font success.");
            typefaceListener.onTypefaceUpdate(styledTypeface.getStyledTypeFace(iIntValue), iIntValue);
        } else {
            invokeTypefaceListenerOnUIThread(handler, typefaceListener, styledTypeface, iIntValue);
        }
    }

    public Typeface getTypeface(final LynxContext lynxContext, final String str, final int i, final TypefaceCache.TypefaceListener typefaceListener) {
        final FontFace fontFace = lynxContext.getFontFace(str);
        if (fontFace == null) {
            return null;
        }
        synchronized (this) {
            StyledTypeface cacheTypeface = getCacheTypeface(fontFace);
            if (cacheTypeface != null && cacheTypeface.checkTypefaceHasCreated(i)) {
                return cacheTypeface.getStyledTypeFace(i);
            }
            final StyledTypeface typeface = fontFace.getTypeface();
            final TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
            QmiHandler.setName2(transmitHandler, "FontFaceManager_getTypeface_cached_typeface");
            if (typeface != null) {
                if (typefaceListener != null) {
                    transmitHandler.post(new Runnable() { // from class: com.lynx.tasm.fontface.FontFaceManager.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("load font success ");
                            sb.append(str);
                            sb.append(i);
                            LLog.i("Lynx", StringBuilderCache.release(sb));
                            if (Build.VERSION.SDK_INT >= 28) {
                                typefaceListener.onTypefaceUpdate(typeface.getStyledTypeFace(i), i);
                            } else {
                                FontFaceManager.this.invokeTypefaceListenerOnUIThread(transmitHandler, typefaceListener, typeface, i);
                            }
                        }
                    });
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    return typeface.getStyledTypeFace(i);
                }
                return typeface.getStyledTypeFace(0);
            }
            LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: com.lynx.tasm.fontface.FontFaceManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FontFaceManager.this.findOrLoadFontFace(lynxContext, fontFace, i, typefaceListener, transmitHandler);
                }
            });
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadTypeface(com.lynx.tasm.behavior.LynxContext r11, final com.lynx.tasm.fontface.FontFaceGroup r12, java.util.Iterator<android.util.Pair<com.lynx.tasm.fontface.FontFace.TYPE, java.lang.String>> r13, final android.os.Handler r14) {
        /*
            r10 = this;
            boolean r0 = r13.hasNext()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.Object r2 = r13.next()
            android.util.Pair r2 = (android.util.Pair) r2
            r9 = r11
            com.lynx.tasm.provider.LynxProviderRegistry r1 = r9.getProviderRegistry()
            java.lang.String r0 = "FONT"
            com.lynx.tasm.provider.LynxResourceProvider r3 = r1.getProviderByKey(r0)
            r4 = r10
            if (r3 == 0) goto L49
            java.lang.Object r1 = r2.second
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "data:"
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L49
            java.lang.Object r1 = r2.first
            com.lynx.tasm.fontface.FontFace$TYPE r1 = (com.lynx.tasm.fontface.FontFace.TYPE) r1
            java.lang.Object r0 = r2.second
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r7 = r4.getPathFromFontResourceProvider(r3, r9, r1, r0)
            if (r7 == 0) goto L49
            java.lang.String r0 = "https"
            boolean r0 = r7.startsWith(r0)
            if (r0 == 0) goto L5f
            com.lynx.tasm.loader.LynxFontFaceLoader$Loader r1 = com.lynx.tasm.loader.LynxFontFaceLoader.getLoader(r9)
            com.lynx.tasm.fontface.FontFace$TYPE r0 = com.lynx.tasm.fontface.FontFace.TYPE.URL
            android.graphics.Typeface r0 = r1.loadFontFace(r9, r0, r7)
        L47:
            if (r0 != 0) goto L99
        L49:
            com.lynx.tasm.loader.LynxFontFaceLoader$Loader r3 = com.lynx.tasm.loader.LynxFontFaceLoader.getLoader(r9)
            java.lang.Object r1 = r2.first
            com.lynx.tasm.fontface.FontFace$TYPE r1 = (com.lynx.tasm.fontface.FontFace.TYPE) r1
            java.lang.Object r0 = r2.second
            java.lang.String r0 = (java.lang.String) r0
            android.graphics.Typeface r0 = r3.loadFontFace(r9, r1, r0)
            if (r0 != 0) goto L99
            r4.loadTypeface(r9, r12, r13, r14)
            return
        L5f:
            java.lang.String r0 = "file://"
            boolean r0 = r7.startsWith(r0)
            if (r0 == 0) goto L71
            r0 = 7
            java.lang.String r0 = r7.substring(r0)
            android.graphics.Typeface r0 = r4.createTypefaceFromFile(r0, r9)
            goto L47
        L71:
            java.lang.String r0 = "asset:///"
            boolean r0 = r7.startsWith(r0)
            if (r0 == 0) goto L49
            com.lynx.tasm.LynxEnv r0 = com.lynx.tasm.LynxEnv.inst()     // Catch: java.lang.RuntimeException -> L90
            android.content.Context r0 = r0.getAppContext()     // Catch: java.lang.RuntimeException -> L90
            android.content.res.AssetManager r1 = r0.getAssets()     // Catch: java.lang.RuntimeException -> L90
            r0 = 9
            java.lang.String r0 = r7.substring(r0)     // Catch: java.lang.RuntimeException -> L90
            android.graphics.Typeface r0 = android.graphics.Typeface.createFromAsset(r1, r0)     // Catch: java.lang.RuntimeException -> L90
            goto L47
        L90:
            r8 = move-exception
            r5 = 30205(0x75fd, float:4.2326E-41)
            java.lang.String r6 = "Create typeface from local asset failed"
            r4.reportError(r5, r6, r7, r8, r9)
            goto L49
        L99:
            com.lynx.tasm.fontface.StyledTypeface r2 = new com.lynx.tasm.fontface.StyledTypeface
            r2.<init>(r0)
            monitor-enter(r4)
            java.util.Set r0 = r12.getFontFaces()     // Catch: java.lang.Throwable -> Lef
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> Lef
        La7:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Lef
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Lef
            com.lynx.tasm.fontface.FontFace r0 = (com.lynx.tasm.fontface.FontFace) r0     // Catch: java.lang.Throwable -> Lef
            r0.setStyledTypeface(r2)     // Catch: java.lang.Throwable -> Lef
            r4.cacheSrc(r0, r2)     // Catch: java.lang.Throwable -> Lef
            goto La7
        Lba:
            java.util.List<com.lynx.tasm.fontface.FontFaceGroup> r0 = r4.mLoadingFontFace     // Catch: java.lang.Throwable -> Lef
            r0.remove(r12)     // Catch: java.lang.Throwable -> Lef
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lef
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto Le6
            java.util.List r0 = r12.getListeners()
            java.util.Iterator r1 = r0.iterator()
        Lce:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r1.next()
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r0 = r0.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.getStyledTypeFace(r0)
            goto Lce
        Le6:
            com.lynx.tasm.fontface.FontFaceManager$5 r0 = new com.lynx.tasm.fontface.FontFaceManager$5
            r0.<init>()
            r14.post(r0)
            return
        Lef:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lef
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.fontface.FontFaceManager.loadTypeface(com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.fontface.FontFaceGroup, java.util.Iterator, android.os.Handler):void");
    }

    public void reportError(int i, String str, String str2, Exception exc, LynxContext lynxContext) {
        LynxError lynxError = new LynxError(i, str);
        if (exc != null) {
            lynxError.setCallStack(CallStackUtil.getStackTraceStringTrimmed(exc));
            LLog.e("FontFaceManager", exc.getMessage());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(",src:");
            sb.append(str2);
            LLog.e("FontFaceManager", StringBuilderCache.release(sb));
        }
        lynxContext.reportResourceError(str2, "font", lynxError);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadTypefaceWithGenericLynxResourceFetcher(com.lynx.tasm.behavior.LynxContext r17, final com.lynx.tasm.fontface.FontFaceGroup r18, java.util.Iterator<android.util.Pair<com.lynx.tasm.fontface.FontFace.TYPE, java.lang.String>> r19, java.util.Iterator<android.util.Pair<com.lynx.tasm.fontface.FontFace.TYPE, java.lang.String>> r20, final android.os.Handler r21) {
        /*
            r16 = this;
            r7 = r19
            boolean r0 = r7.hasNext()
            r9 = r21
            r8 = r20
            r6 = r18
            r5 = r17
            r4 = r16
            if (r0 != 0) goto L1d
            java.lang.String r1 = "FontFaceManager"
            java.lang.String r0 = "load typeface with GenericLynxResourceFetcher failed, try loadTypeface."
            com.lynx.tasm.base.LLog.w(r1, r0)
            r4.loadTypeface(r5, r6, r8, r9)
            return
        L1d:
            java.lang.Object r2 = r7.next()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r13 = r2.second
            java.lang.String r13 = (java.lang.String) r13
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto Ld7
            com.lynx.tasm.fontface.FontFace$TYPE r1 = com.lynx.tasm.fontface.FontFace.TYPE.LOCAL
            java.lang.Object r0 = r2.first
            if (r1 != r0) goto L54
            java.lang.String r0 = "file://"
            boolean r0 = r13.startsWith(r0)
            if (r0 == 0) goto Ld7
            r0 = 7
            java.lang.String r0 = r13.substring(r0)
            android.graphics.Typeface r3 = r4.createTypefaceFromFile(r0, r5)
        L44:
            if (r3 == 0) goto Ld7
            java.lang.String r1 = "FontFaceManager"
            java.lang.String r0 = "Lynx load typeface with GenericLynxResourceFetcher success."
            com.lynx.tasm.base.LLog.i(r1, r0)
            com.lynx.tasm.fontface.StyledTypeface r2 = new com.lynx.tasm.fontface.StyledTypeface
            r2.<init>(r3)
            monitor-enter(r4)
            goto L7a
        L54:
            java.lang.String r0 = "data:"
            boolean r0 = r13.startsWith(r0)
            if (r0 == 0) goto L6d
            java.lang.String r0 = "base64,"
            boolean r0 = r13.contains(r0)
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r2.first
            com.lynx.tasm.fontface.FontFace$TYPE r0 = (com.lynx.tasm.fontface.FontFace.TYPE) r0
            android.graphics.Typeface r3 = r4.loadFromBase64(r5, r0, r13)
            goto L44
        L6d:
            java.lang.String r0 = "http"
            boolean r0 = r13.startsWith(r0)
            if (r0 == 0) goto Lcd
            android.graphics.Typeface r3 = r4.loadTypeFaceFromHttpSRCByGenericResourceFetcher(r5, r13)
            goto L44
        L7a:
            java.util.Set r0 = r6.getFontFaces()     // Catch: java.lang.Throwable -> Lca
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> Lca
        L82:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto L95
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Lca
            com.lynx.tasm.fontface.FontFace r0 = (com.lynx.tasm.fontface.FontFace) r0     // Catch: java.lang.Throwable -> Lca
            r0.setStyledTypeface(r2)     // Catch: java.lang.Throwable -> Lca
            r4.cacheSrc(r0, r2)     // Catch: java.lang.Throwable -> Lca
            goto L82
        L95:
            java.util.List<com.lynx.tasm.fontface.FontFaceGroup> r0 = r4.mLoadingFontFace     // Catch: java.lang.Throwable -> Lca
            r0.remove(r6)     // Catch: java.lang.Throwable -> Lca
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lca
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto Lc1
            java.util.List r0 = r6.getListeners()
            java.util.Iterator r1 = r0.iterator()
        La9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r1.next()
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r0 = r0.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.getStyledTypeFace(r0)
            goto La9
        Lc1:
            com.lynx.tasm.fontface.FontFaceManager$6 r0 = new com.lynx.tasm.fontface.FontFaceManager$6
            r0.<init>()
            r9.post(r0)
            return
        Lca:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lca
            throw r0
        Lcd:
            r11 = 30201(0x75f9, float:4.232E-41)
            java.lang.String r12 = "Src format is incorrect"
            r14 = 0
            r10 = r4
            r15 = r5
            r10.reportError(r11, r12, r13, r14, r15)
        Ld7:
            r4.loadTypefaceWithGenericLynxResourceFetcher(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.fontface.FontFaceManager.loadTypefaceWithGenericLynxResourceFetcher(com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.fontface.FontFaceGroup, java.util.Iterator, java.util.Iterator, android.os.Handler):void");
    }

    public void findOrLoadFontFace(LynxContext lynxContext, FontFace fontFace, final int i, final TypefaceCache.TypefaceListener typefaceListener, Handler handler) {
        synchronized (this) {
            StyledTypeface cacheTypeface = getCacheTypeface(fontFace);
            if (cacheTypeface != null) {
                fontFace.setStyledTypeface(cacheTypeface);
                cacheSrc(fontFace, cacheTypeface);
                if (Build.VERSION.SDK_INT >= 28) {
                    final Typeface styledTypeFace = cacheTypeface.getStyledTypeFace(i);
                    if (typefaceListener == null) {
                        return;
                    } else {
                        handler.post(new Runnable() { // from class: com.lynx.tasm.fontface.FontFaceManager.3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                LLog.i("Lynx", "load font success");
                                typefaceListener.onTypefaceUpdate(styledTypeFace, i);
                            }
                        });
                    }
                } else if (typefaceListener == null) {
                    return;
                } else {
                    invokeTypefaceListenerOnUIThread(handler, typefaceListener, cacheTypeface, i);
                }
                return;
            }
            for (FontFaceGroup fontFaceGroup : this.mLoadingFontFace) {
                if (fontFaceGroup.isSameFontFace(fontFace)) {
                    fontFaceGroup.addFontFace(fontFace);
                    fontFaceGroup.addListener(new Pair<>(typefaceListener, Integer.valueOf(i)));
                    return;
                }
            }
            FontFaceGroup fontFaceGroup2 = new FontFaceGroup();
            fontFaceGroup2.addListener(new Pair<>(typefaceListener, Integer.valueOf(i)));
            fontFaceGroup2.addFontFace(fontFace);
            this.mLoadingFontFace.add(fontFaceGroup2);
            Iterator<Pair<FontFace.TYPE, String>> it = fontFace.getSrc().iterator();
            Iterator<Pair<FontFace.TYPE, String>> it2 = fontFace.getSrc().iterator();
            if (lynxContext.getGenericResourceFetcher() != null) {
                TraceEvent.beginSection("FontFaceManager.loadTypefaceWithGenericLynxResourceFetcher");
                LLog.i("FontFaceManager", "Try to loadTypeface with GenericLynxResourceFetcher.");
                loadTypefaceWithGenericLynxResourceFetcher(lynxContext, fontFaceGroup2, it, it2, handler);
                TraceEvent.endSection("FontFaceManager.loadTypefaceWithGenericLynxResourceFetcher");
                return;
            }
            TraceEvent.beginSection("FontFaceManager.loadTypeface");
            loadTypeface(lynxContext, fontFaceGroup2, it, handler);
            TraceEvent.endSection("FontFaceManager.loadTypeface");
        }
    }
}
