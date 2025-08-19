package com.lynx.tasm.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.provider.ResProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes26.dex */
public class ResManager {
    public static ResManager sInstance;
    public LruCache<String, Integer> mIdCache = new LruCache<>(100);

    public static ResManager inst() {
        if (sInstance == null) {
            synchronized (ResManager.class) {
                if (sInstance == null) {
                    sInstance = new ResManager();
                }
            }
        }
        return sInstance;
    }

    public LynxResResponse requestResourceSync(LynxResRequest lynxResRequest) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final LynxResResponse[] lynxResResponseArr = new LynxResResponse[1];
        try {
            requestResource(lynxResRequest, new LynxResCallback() { // from class: com.lynx.tasm.core.ResManager.1
                @Override // com.lynx.tasm.provider.LynxResCallback
                public void onFailed(LynxResResponse lynxResResponse) {
                    lynxResResponseArr[0] = lynxResResponse;
                    countDownLatch.countDown();
                }

                @Override // com.lynx.tasm.provider.LynxResCallback
                public void onSuccess(LynxResResponse lynxResResponse) {
                    lynxResResponseArr[0] = lynxResResponse;
                    countDownLatch.countDown();
                }
            });
        } catch (Throwable unused) {
            countDownLatch.countDown();
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sync await failed:");
            sb.append(e.toString());
            LLog.e("lynx_ResManager", StringBuilderCache.release(sb));
        }
        return lynxResResponseArr[0];
    }

    public void doFetch(LynxResRequest lynxResRequest, LynxResCallback lynxResCallback) {
        boolean z;
        ResProvider resProvider = LynxEnv.inst().getResProvider();
        if (resProvider != null) {
            z = true;
        } else {
            z = false;
        }
        LLog.DCHECK(z);
        if (resProvider == null) {
            LynxResResponse lynxResResponse = new LynxResResponse();
            lynxResResponse.setReasonPhrase("don't have ResProvider.Can't Get Resource.");
            lynxResCallback.onFailed(lynxResResponse);
            return;
        }
        resProvider.request(lynxResRequest, lynxResCallback);
    }

    public void doFetchRes(String str, LynxResCallback lynxResCallback) throws IOException {
        Integer numFindResId = findResId(LynxEnv.inst().getAppContext(), str.substring(7));
        LynxResResponse lynxResResponse = new LynxResResponse();
        if (numFindResId != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new byte[]{numFindResId.byteValue()});
            lynxResResponse.setInputStream(byteArrayInputStream);
            lynxResCallback.onSuccess(lynxResResponse);
            try {
                byteArrayInputStream.close();
                return;
            } catch (IOException unused) {
                return;
            }
        }
        lynxResResponse.setReasonPhrase("resource not found!");
        lynxResCallback.onFailed(lynxResResponse);
    }

    public void doFetchAssets(String str, LynxResCallback lynxResCallback) throws IOException {
        LynxResResponse lynxResResponse = new LynxResResponse();
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = LynxEnv.inst().getAppContext().getAssets().open(str.substring(9));
                StringBuilder sb = new StringBuilder(inputStreamOpen.available());
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        sb.append(new String(bArr, 0, i));
                    }
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(sb.toString().getBytes());
                lynxResResponse.setInputStream(byteArrayInputStream);
                lynxResCallback.onSuccess(lynxResResponse);
                byteArrayInputStream.close();
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            lynxResResponse.setReasonPhrase(e.toString());
            lynxResCallback.onFailed(lynxResResponse);
            if (inputStreamOpen == null) {
                return;
            }
        }
        try {
            inputStreamOpen.close();
        } catch (IOException unused2) {
        }
    }

    public void doFetchFile(String str, LynxResCallback lynxResCallback) throws IOException {
        File file;
        String strSubstring = str.substring(7);
        if (strSubstring.startsWith("/")) {
            file = new File(strSubstring);
        } else {
            file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LynxEnv.inst().getAppContext()), strSubstring);
        }
        LynxResResponse lynxResResponse = new LynxResResponse();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            StringBuilder sb = new StringBuilder(fileInputStream.available());
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    sb.append(new String(bArr, 0, i));
                } else {
                    lynxResResponse.setInputStream(new ByteArrayInputStream(sb.toString().getBytes()));
                    lynxResCallback.onSuccess(lynxResResponse);
                    fileInputStream.close();
                    return;
                }
            }
        } catch (FileNotFoundException unused) {
            lynxResResponse.setReasonPhrase("file not found!");
            lynxResCallback.onFailed(lynxResResponse);
        } catch (IOException unused2) {
            lynxResResponse.setReasonPhrase("IO failed");
            lynxResCallback.onFailed(lynxResResponse);
        }
    }

    public Integer findResId(Context context, String str) {
        String strSubstring;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            String strReplace = str.toLowerCase().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "_");
            Integer num = this.mIdCache.get(strReplace);
            if (num != null) {
                return num;
            }
            int iIndexOf = strReplace.indexOf(".");
            if (iIndexOf > 0 && iIndexOf < strReplace.length()) {
                strSubstring = strReplace.substring(0, iIndexOf);
            } else {
                strSubstring = null;
            }
            if (TextUtils.isEmpty(strSubstring)) {
                return null;
            }
            synchronized (this) {
                Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), strReplace, strSubstring, context.getPackageName()));
                if (numValueOf.intValue() > 0) {
                    this.mIdCache.put(strReplace, numValueOf);
                }
                return numValueOf;
            }
        }
    }

    public void requestResource(final LynxResRequest lynxResRequest, final LynxResCallback lynxResCallback) {
        final LynxResResponse lynxResResponse = new LynxResResponse();
        final String url = lynxResRequest.getUrl();
        if (TextUtils.isEmpty(url)) {
            lynxResResponse.setReasonPhrase("url is empty!");
            lynxResCallback.onFailed(lynxResResponse);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url:");
            sb.append(url);
            sb.append(" is empty!");
            LLog.w("lynx_ResManager", StringBuilderCache.release(sb));
            return;
        }
        LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: com.lynx.tasm.core.ResManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws IOException {
                if ((url.startsWith("http://") || url.startsWith("https://")) && url.length() > 8) {
                    ResManager.this.doFetch(lynxResRequest, lynxResCallback);
                    return;
                }
                if (url.startsWith("asset:///") && url.length() > 9) {
                    ResManager.this.doFetchAssets(url, lynxResCallback);
                    return;
                }
                if (url.startsWith("res:///") && url.length() > 7) {
                    ResManager.this.doFetchRes(url, lynxResCallback);
                    return;
                }
                if (url.startsWith("file://") && url.length() > 7) {
                    ResManager.this.doFetchFile(url, lynxResCallback);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("illegal url:");
                sb2.append(url);
                LLog.DTHROW(new RuntimeException(StringBuilderCache.release(sb2)));
                LynxResResponse lynxResResponse2 = lynxResResponse;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("url is illegal:");
                sb3.append(url);
                lynxResResponse2.setReasonPhrase(StringBuilderCache.release(sb3));
                lynxResCallback.onFailed(lynxResResponse);
            }
        });
    }
}
