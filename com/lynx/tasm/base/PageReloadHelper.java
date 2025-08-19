package com.lynx.tasm.base;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.shadow.text.TextRendererCache;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class PageReloadHelper {
    public InitData mInitBinaryData;
    public InitBundleData mInitBundleData;
    public InitUrlData mInitUrlData;
    public WeakReference<LynxTemplateRender> mTemplateRender;
    public TemplateData mInitTemplateData = TemplateData.fromMap(new HashMap());
    public String mUrl = null;
    public boolean mInitWithBinary = false;
    public boolean mInitWithUrl = false;
    public boolean mInitWithBundle = false;
    public ByteBuffer mFragmentsBuffer = null;
    public boolean mIgnoreCache = false;

    public String getURL() {
        return this.mUrl;
    }

    public void clearCache() {
        TextRendererCache.cache().clearCache();
    }

    public long getTemplateDataPtr() {
        TemplateData templateData = this.mInitTemplateData;
        if (templateData != null) {
            return templateData.getNativePtr();
        }
        return 0L;
    }

    public void update(TemplateData templateData) {
        updateInitTemplateData(templateData);
    }

    public class InitBundleData {
        public String mBaseUrl;
        public TemplateBundle mTemplateBundle;

        public InitBundleData() {
        }
    }

    public class InitData {
        public String mBaseUrl;
        public byte[] mTemplate;

        public InitData() {
        }
    }

    public class InitUrlData {
        public String mInitUrl;
        public byte[] mTemplate;

        public InitUrlData() {
        }
    }

    public void attach(LynxTemplateRender lynxTemplateRender) {
        this.mTemplateRender = new WeakReference<>(lynxTemplateRender);
    }

    public void onTemplateLoadSuccess(byte[] bArr) {
        this.mInitUrlData.mTemplate = bArr;
    }

    public void reload(boolean z) {
        reload(z, null);
    }

    private void updateInitTemplateData(TemplateData templateData) {
        if (templateData == null) {
            return;
        }
        this.mInitTemplateData.updateWithTemplateData(templateData.deepClone());
    }

    public PageReloadHelper(LynxTemplateRender lynxTemplateRender) {
        this.mTemplateRender = new WeakReference<>(lynxTemplateRender);
        this.mInitBinaryData = new InitData();
        this.mInitBundleData = new InitBundleData();
        this.mInitUrlData = new InitUrlData();
    }

    public void navigate(String str) {
        this.mInitWithBinary = false;
        this.mInitWithBundle = false;
        this.mInitWithUrl = true;
        this.mInitUrlData.mInitUrl = str;
        this.mInitTemplateData = TemplateData.fromString("");
        LynxTemplateRender lynxTemplateRender = this.mTemplateRender.get();
        if (lynxTemplateRender != null) {
            lynxTemplateRender.renderTemplateUrl(this.mInitUrlData.mInitUrl, this.mInitTemplateData);
        }
    }

    public String getTemplateJsInfo(int i, int i2) {
        byte[] bArr;
        if (this.mInitWithBinary) {
            bArr = this.mInitBinaryData.mTemplate;
        } else if (this.mInitWithUrl) {
            bArr = this.mInitUrlData.mTemplate;
        } else {
            return "";
        }
        if (bArr != null && i < bArr.length) {
            int length = bArr.length;
            if (i + i2 > length) {
                i2 = length - i;
            }
            return Base64.encodeToString(bArr, i, i2, 0);
        }
        return "";
    }

    public void loadFromURL(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadFromURL:");
        sb.append(str);
        LLog.i("PageReloadHelper", StringBuilderCache.release(sb));
        this.mInitWithBinary = false;
        this.mInitWithBundle = false;
        this.mInitWithUrl = true;
        this.mInitUrlData.mInitUrl = str;
        updateInitTemplateData(templateData);
        this.mUrl = str;
    }

    public void onReceiveTemplateFragment(String str, boolean z) {
        byte[] bArrDecode;
        LLog.i("PageReloadHelper", "on receive template fragment");
        try {
            if (!TextUtils.isEmpty(str) && this.mFragmentsBuffer != null && (bArrDecode = Base64.decode(str, 0)) != null && bArrDecode.length > 0 && this.mFragmentsBuffer.remaining() >= bArrDecode.length) {
                this.mFragmentsBuffer.put(bArrDecode);
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Template fragments base64 decode failed:");
            sb.append(e.getMessage());
            LLog.e("PageReloadHelper", StringBuilderCache.release(sb));
        }
        if (z) {
            LLog.i("PageReloadHelper", "end of template fragments");
            ByteBuffer byteBuffer = this.mFragmentsBuffer;
            if (byteBuffer != null && byteBuffer.position() > 0) {
                reload(this.mIgnoreCache, this.mFragmentsBuffer.array());
            } else {
                reload(this.mIgnoreCache, null);
            }
            this.mFragmentsBuffer = null;
        }
    }

    private void reload(boolean z, byte[] bArr) {
        String strRelease;
        String strRelease2;
        if (z) {
            clearCache();
        }
        LynxTemplateRender lynxTemplateRender = this.mTemplateRender.get();
        if (lynxTemplateRender == null) {
            return;
        }
        TemplateBundle templateBundle = null;
        if (this.mInitWithBinary) {
            if ((TextUtils.isEmpty(this.mUrl) || !this.mUrl.startsWith("http")) && bArr == null) {
                bArr = this.mInitBinaryData.mTemplate;
                LLog.w("PageReloadHelper", "Reloading lynx view with the old template binary data, the code changes may not take effect.");
            }
            strRelease = this.mUrl;
        } else if (this.mInitWithBundle) {
            templateBundle = this.mInitBundleData.mTemplateBundle;
            strRelease = this.mUrl;
        } else {
            strRelease = this.mInitUrlData.mInitUrl;
            if (strRelease != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iLastIndexOf = strRelease.lastIndexOf("?");
                if (iLastIndexOf != -1) {
                    strRelease2 = strRelease.substring(0, iLastIndexOf + 1);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append("?");
                    strRelease2 = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append(String.valueOf(jCurrentTimeMillis));
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        if (bArr != null) {
            lynxTemplateRender.renderTemplateWithBaseUrl(bArr, this.mInitTemplateData, strRelease);
            return;
        }
        if (templateBundle != null) {
            lynxTemplateRender.renderTemplateBundle(templateBundle, this.mInitTemplateData, strRelease);
        } else if (strRelease != null) {
            lynxTemplateRender.renderTemplateUrl(strRelease, this.mInitTemplateData);
        } else {
            LLog.w("PageReloadHelper", "Failed to reload, the lynx view may not have been loaded before.");
        }
    }

    public void loadFromBundle(TemplateBundle templateBundle, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadFromBundle:");
        sb.append(str);
        LLog.i("PageReloadHelper", StringBuilderCache.release(sb));
        this.mInitWithBinary = false;
        this.mInitWithUrl = false;
        this.mInitWithBundle = true;
        InitBundleData initBundleData = this.mInitBundleData;
        initBundleData.mTemplateBundle = templateBundle;
        initBundleData.mBaseUrl = str;
        updateInitTemplateData(templateData);
        this.mUrl = str;
    }

    public void loadFromLocalFile(byte[] bArr, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadFromLocalFile:");
        sb.append(str);
        LLog.i("PageReloadHelper", StringBuilderCache.release(sb));
        this.mInitWithUrl = false;
        this.mInitWithBundle = false;
        this.mInitWithBinary = true;
        InitData initData = this.mInitBinaryData;
        initData.mTemplate = bArr;
        initData.mBaseUrl = str;
        updateInitTemplateData(templateData);
        this.mUrl = str;
    }

    public void saveURL(String str, TemplateData templateData, Map<String, Object> map, String str2) {
        if (templateData != null) {
            loadFromURL(str, templateData);
            return;
        }
        if (map != null) {
            loadFromURL(str, TemplateData.fromMap(map));
        } else if (str2 != null) {
            loadFromURL(str, TemplateData.fromString(str2));
        } else {
            loadFromURL(str, null);
        }
    }

    public void reload(boolean z, String str, boolean z2, int i) {
        byte[] bArrDecode = null;
        if (!TextUtils.isEmpty(str)) {
            LLog.i("PageReloadHelper", "reload with single template binary transferred by usb");
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Template base64 decode failed:");
                sb.append(e.getMessage());
                LLog.e("PageReloadHelper", StringBuilderCache.release(sb));
            }
            reload(z, bArrDecode);
            return;
        }
        if (z2 && i > 0) {
            LLog.i("PageReloadHelper", "reload with template fragments transferred by usb");
            this.mFragmentsBuffer = ByteBuffer.allocate(i);
            this.mIgnoreCache = z;
            return;
        }
        reload(z, null);
    }
}
