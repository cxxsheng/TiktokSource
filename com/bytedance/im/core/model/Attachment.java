package com.bytedance.im.core.model;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes37.dex */
public class Attachment implements Serializable {
    public String algorithm;
    public String conversationId;
    public String displayType;
    public String encryptUrl;
    public Map<String, String> ext;
    public String hash;
    public int index;
    public long length;
    public String localPath;
    public String mimeType;
    public String msgUuid;
    public String remoteUrl;
    public String secretKey;
    public int status;
    public String type;
    public int uploadProgress;
    public Uri uploadUri;

    public static class ExtKeyAndValue {
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public String getDisplayType() {
        return this.displayType;
    }

    public Map<String, String> getExt() {
        return this.ext;
    }

    public String getHash() {
        return this.hash;
    }

    public int getIndex() {
        return this.index;
    }

    public long getLength() {
        return this.length;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getMsgUuid() {
        return this.msgUuid;
    }

    public String getRemoteUrl() {
        return this.remoteUrl;
    }

    public int getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    public int getUploadProgress() {
        return this.uploadProgress;
    }

    public String getExtStr() {
        return GsonUtil.convertMap(this.ext);
    }

    public String toString() {
        return GsonProtectorUtils.toJson(GsonUtil.getGson(), this);
    }

    public String getAlgorithm() {
        if (!TextUtils.isEmpty(this.algorithm)) {
            return this.algorithm;
        }
        String str = getExt().get("s:algorithm");
        this.algorithm = str;
        return str;
    }

    public String getEncryptUrl() {
        if (!TextUtils.isEmpty(this.encryptUrl)) {
            return this.encryptUrl;
        }
        String str = getExt().get("s:encryptUrl");
        this.encryptUrl = str;
        return str;
    }

    public Uri getLocalUri() {
        if (this.localPath.startsWith("/")) {
            return Uri.fromFile(new File(this.localPath));
        }
        return Uri.parse(this.localPath);
    }

    public String getSecretKey() {
        if (!TextUtils.isEmpty(this.secretKey)) {
            return this.secretKey;
        }
        String str = getExt().get("s:secretKey");
        this.secretKey = str;
        return str;
    }

    public String getUri() {
        Map<String, String> map = this.ext;
        if (map != null && map.containsKey("s:file_ext_key_uri")) {
            return this.ext.get("s:file_ext_key_uri");
        }
        return "";
    }

    public String getVid() {
        Map<String, String> map = this.ext;
        if (map != null && map.containsKey("s:file_ext_key_vid")) {
            return this.ext.get("s:file_ext_key_vid");
        }
        return "";
    }

    public String getVideoCoverUrl() {
        Map<String, String> map = this.ext;
        if (map != null && map.containsKey("s:file_ext_key_video_cover_url")) {
            return this.ext.get("s:file_ext_key_video_cover_url");
        }
        return "";
    }

    public boolean isEncrypt() {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        return ProfileManager.VERSION.equals(this.ext.get("s:file_ext_key_need_encrypt"));
    }

    public Uri getUploadUri() {
        Uri uri = this.uploadUri;
        if (uri != null) {
            return uri;
        }
        if (getExt() != null && getExt().get("s:uploadUri") != null) {
            this.uploadUri = Uri.parse(getExt().get("s:uploadUri"));
        }
        return this.uploadUri;
    }

    public boolean isUseImageX() {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        if (!isEncrypt() && !ProfileManager.VERSION.equals(this.ext.get("s:file_ext_key_use_imagex"))) {
            return false;
        }
        return true;
    }

    public class ExtSelfKeys {
        public ExtSelfKeys(Attachment attachment) {
        }
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setDisplayType(String str) {
        this.displayType = str;
    }

    public void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public void setHash(String str) {
        this.hash = str;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setLength(long j) {
        this.length = j;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setMsgUuid(String str) {
        this.msgUuid = str;
    }

    public void setRemoteUrl(String str) {
        this.remoteUrl = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUploadProgress(int i) {
        this.uploadProgress = i;
    }

    public void setExtStr(String str) {
        this.ext = GsonUtil.convertMap(str);
    }

    public void setAlgorithm(String str) {
        this.algorithm = str;
        getExt().put("s:algorithm", str);
    }

    public void setEncryptUrl(String str) {
        this.encryptUrl = str;
        getExt().put("s:encryptUrl", str);
    }

    public void setLocalUri(Uri uri) {
        String string;
        if (uri != null) {
            string = uri.toString();
        } else {
            string = "";
        }
        this.localPath = string;
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
        getExt().put("s:secretKey", str);
    }

    public void setCoverUri(String str) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        if (!TextUtils.isEmpty(str)) {
            this.ext.put("s:file_ext_key_video_cover_uri", str);
        }
    }

    public void setNeedEncrypt(boolean z) {
        String str;
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        Map<String, String> map = this.ext;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("s:file_ext_key_need_encrypt", str);
    }

    public void setUploadUri(Uri uri) {
        this.uploadUri = uri;
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        getExt().put("s:uploadUri", uri.toString());
    }

    public void setUri(String str) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        if (!TextUtils.isEmpty(str)) {
            this.ext.put("s:file_ext_key_uri", str);
        }
    }

    public void setUseImageX(boolean z) {
        String str;
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        Map<String, String> map = this.ext;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("s:file_ext_key_use_imagex", str);
    }

    public void setVid(String str) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        if (!TextUtils.isEmpty(str)) {
            this.ext.put("s:file_ext_key_vid", str);
        }
    }

    public void updateExt(Map<String, String> map) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        if (map != null && !map.isEmpty()) {
            this.ext.putAll(map);
        }
    }

    public void setEncryptUri(String str, String str2, String str3, String str4) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        if (!TextUtils.isEmpty(str)) {
            this.ext.put("s:file_ext_key_uri", str);
        }
        if (!TextUtils.isEmpty(str)) {
            this.ext.put("s:file_ext_key_encrypt_uri", str2);
        }
        this.secretKey = str3;
        this.algorithm = str4;
    }
}
