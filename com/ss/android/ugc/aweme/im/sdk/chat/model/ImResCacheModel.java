package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.ImMediaCacheSwitch;
import com.ss.android.ugc.aweme.utils.StringExtKt;

/* loaded from: classes5.dex */
public final class ImResCacheModel {
    public static final Companion Companion = new Companion();
    public EncryptUrlModel encryptUrlModel;
    public EncryptedFileItem encryptedFileItem;
    public EncryptedVideoContent encryptedVideoContent;
    public String md5;
    public Integer type;
    public UrlModel urlModel;

    public static final class Companion {
    }

    public final EncryptUrlModel getEncryptUrlModel() {
        return this.encryptUrlModel;
    }

    public final EncryptedFileItem getEncryptedFileItem() {
        return this.encryptedFileItem;
    }

    public final EncryptedVideoContent getEncryptedVideoContent() {
        return this.encryptedVideoContent;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final Integer getType() {
        return this.type;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public final String getVideoJson() {
        Integer num = this.type;
        if (num != null && num.intValue() == 2 && this.encryptedVideoContent != null) {
            return GsonProtectorUtils.toJson(new Gson(), this.encryptedVideoContent);
        }
        return null;
    }

    private final boolean isEncryptedFileItemValid() {
        EncryptedFileItem encryptedFileItem = this.encryptedFileItem;
        if (encryptedFileItem != null && StringExtKt.isNotNullOrEmpty(encryptedFileItem.getSecretKey()) && StringExtKt.isNotNullOrEmpty(encryptedFileItem.getTosUri()) && Math.abs(System.currentTimeMillis() - encryptedFileItem.getUploadTime()) < SettingsFileMessageConfig.LIZ().LJIIIZ()) {
            return true;
        }
        return false;
    }

    private final boolean isImageValid() {
        UrlModel urlModel;
        String uri;
        if ((((Number) ImMediaCacheSwitch.LIZ.getValue()).intValue() & 1) == 1 && (urlModel = this.urlModel) != null && (uri = urlModel.getUri()) != null && uri.length() > 0) {
            return true;
        }
        return false;
    }

    public final UrlModel getImageContent() {
        Integer num = this.type;
        if (num != null) {
            if (num.intValue() != 0 && num.intValue() != 3) {
                if (num.intValue() == 1) {
                    return this.urlModel;
                }
                if (num.intValue() == 2) {
                    return this.encryptUrlModel;
                }
                return null;
            }
            return this.encryptUrlModel;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImResCacheModel(md5=");
        sb.append(this.md5);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", urlModel=");
        sb.append(this.urlModel);
        sb.append(", encryptUrlModel=");
        sb.append(this.encryptUrlModel);
        sb.append(", encryptedVideoContent=");
        sb.append(this.encryptedVideoContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    private final boolean isEncryptImageValid() {
        EncryptUrlModel encryptUrlModel;
        String oid;
        EncryptUrlModel encryptUrlModel2;
        String md5;
        EncryptUrlModel encryptUrlModel3;
        String skey;
        if ((((Number) ImMediaCacheSwitch.LIZ.getValue()).intValue() & 2) == 2 && (encryptUrlModel = this.encryptUrlModel) != null && (oid = encryptUrlModel.getOid()) != null && oid.length() > 0 && (encryptUrlModel2 = this.encryptUrlModel) != null && (md5 = encryptUrlModel2.getMd5()) != null && md5.length() > 0 && (encryptUrlModel3 = this.encryptUrlModel) != null && (skey = encryptUrlModel3.getSkey()) != null && skey.length() > 0) {
            return true;
        }
        return false;
    }

    private final boolean isEncryptVideoValid() {
        EncryptUrlModel encryptUrlModel;
        String oid;
        EncryptUrlModel encryptUrlModel2;
        String skey;
        EncryptedVideoContent encryptedVideoContent;
        String secretKey;
        EncryptedVideoContent encryptedVideoContent2;
        String sourceMD5;
        EncryptedVideoContent encryptedVideoContent3;
        String tosKey;
        if ((((Number) ImMediaCacheSwitch.LIZ.getValue()).intValue() & 4) == 4 && (encryptUrlModel = this.encryptUrlModel) != null && (oid = encryptUrlModel.getOid()) != null && oid.length() > 0 && (encryptUrlModel2 = this.encryptUrlModel) != null && (skey = encryptUrlModel2.getSkey()) != null && skey.length() > 0 && (encryptedVideoContent = this.encryptedVideoContent) != null && (secretKey = encryptedVideoContent.getSecretKey()) != null && secretKey.length() > 0 && (encryptedVideoContent2 = this.encryptedVideoContent) != null && (sourceMD5 = encryptedVideoContent2.getSourceMD5()) != null && sourceMD5.length() > 0 && (encryptedVideoContent3 = this.encryptedVideoContent) != null && (tosKey = encryptedVideoContent3.getTosKey()) != null && tosKey.length() > 0) {
            return true;
        }
        return false;
    }

    public final String getContentJson() {
        Integer num;
        Integer num2 = this.type;
        if ((num2 != null && num2.intValue() == 0) || ((num = this.type) != null && num.intValue() == 3)) {
            if (this.encryptUrlModel != null) {
                return GsonProtectorUtils.toJson(new Gson(), this.encryptUrlModel);
            }
            return null;
        }
        Integer num3 = this.type;
        if (num3 != null && num3.intValue() == 1) {
            if (this.urlModel != null) {
                return GsonProtectorUtils.toJson(new Gson(), this.urlModel);
            }
            return null;
        }
        Integer num4 = this.type;
        if (num4 != null && num4.intValue() == 2) {
            if (this.encryptUrlModel != null) {
                return GsonProtectorUtils.toJson(new Gson(), this.encryptUrlModel);
            }
            return null;
        }
        Integer num5 = this.type;
        if (num5 != null && num5.intValue() == 4 && this.encryptedFileItem != null) {
            return GsonProtectorUtils.toJson(new Gson(), this.encryptedFileItem);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isValid() {
        /*
            r4 = this;
            java.lang.Integer r2 = r4.type
            if (r2 == 0) goto L51
            int r0 = r2.intValue()
            if (r0 == 0) goto L4c
            int r1 = r2.intValue()
            r0 = 3
            if (r1 == r0) goto L4c
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L34
            boolean r3 = r4.isImageValid()
        L1c:
            java.lang.String r2 = com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModelKt.getTag()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "is  res cache valid "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)
            return r3
        L34:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L40
            boolean r3 = r4.isEncryptVideoValid()
            goto L1c
        L40:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L51
            boolean r3 = r4.isEncryptedFileItemValid()
            goto L1c
        L4c:
            boolean r3 = r4.isEncryptImageValid()
            goto L1c
        L51:
            r3 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel.isValid():boolean");
    }

    public final void setEncryptUrlModel(EncryptUrlModel encryptUrlModel) {
        this.encryptUrlModel = encryptUrlModel;
    }

    public final void setEncryptedFileItem(EncryptedFileItem encryptedFileItem) {
        this.encryptedFileItem = encryptedFileItem;
    }

    public final void setEncryptedVideoContent(EncryptedVideoContent encryptedVideoContent) {
        this.encryptedVideoContent = encryptedVideoContent;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUrlModel(UrlModel urlModel) {
        this.urlModel = urlModel;
    }

    public final void setContentJson(String str, String str2) {
        Integer num = this.type;
        if (num != null) {
            if (num.intValue() == 1) {
                this.urlModel = (UrlModel) GsonProtectorUtils.fromJson(new Gson(), str, UrlModel.class);
                return;
            }
            if (num.intValue() != 0 && num.intValue() != 3) {
                if (num.intValue() == 2) {
                    this.encryptUrlModel = (EncryptUrlModel) GsonProtectorUtils.fromJson(new Gson(), str, EncryptUrlModel.class);
                    this.encryptedVideoContent = (EncryptedVideoContent) GsonProtectorUtils.fromJson(new Gson(), str2, EncryptedVideoContent.class);
                    return;
                } else {
                    if (num.intValue() != 4) {
                        return;
                    }
                    this.encryptedFileItem = (EncryptedFileItem) GsonProtectorUtils.fromJson(new Gson(), str, EncryptedFileItem.class);
                    return;
                }
            }
            this.encryptUrlModel = (EncryptUrlModel) GsonProtectorUtils.fromJson(new Gson(), str, EncryptUrlModel.class);
        }
    }
}
