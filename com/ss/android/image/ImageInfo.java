package com.ss.android.image;

import X.C02H0;
import X.C2376871HuM;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ImageInfo implements Serializable {
    public static final long serialVersionUID = -6027923654002990158L;
    public final transient boolean a;
    public volatile boolean mDownloaded;
    public String mExtraKey;
    public int mHeight;
    public boolean mIsGif;
    public boolean mIsVideo;
    public String mKey;
    public boolean mNeedAlpha;
    public String mOpenUrl;
    public String mUri;
    public String mUrlList;
    public int mWidth;

    public String getExtraKey() {
        return this.mExtraKey;
    }

    public boolean isFixedDisplaySize() {
        return this.a;
    }

    public boolean isValid() {
        if (this.mWidth > 0 && this.mHeight > 0 && !TextUtils.isEmpty(this.mUri) && !TextUtils.isEmpty(this.mUrlList)) {
            return true;
        }
        return false;
    }

    public JSONObject toJsonObj() throws JSONException {
        if (TextUtils.isEmpty(this.mUri)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uri", this.mUri);
            jSONObject.put("width", this.mWidth);
            jSONObject.put("height", this.mHeight);
            String str = this.mOpenUrl;
            if (str != null) {
                jSONObject.put("open_url", str);
            }
            if (!TextUtils.isEmpty(this.mUrlList)) {
                try {
                    jSONObject.put("url_list", new JSONArray(this.mUrlList));
                    return jSONObject;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ima.ImageInfo", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return jSONObject;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ima.ImageInfo", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public void setExtraKey(String str) {
        this.mExtraKey = str;
    }

    public static ImageInfo fromJsonStr(String str) {
        return fromJsonStr(str, true);
    }

    public static boolean isHttpUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return false;
        }
        return true;
    }

    public static JSONArray toJsonArray(List<ImageInfo> list) throws JSONException {
        if (list != null && list.size() != 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator<ImageInfo> it = list.iterator();
            while (it.hasNext()) {
                JSONObject jsonObj = it.next().toJsonObj();
                if (jsonObj != null) {
                    jSONArray.put(jsonObj);
                }
            }
            return jSONArray;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) obj;
        if (this.mWidth != imageInfo.mWidth || this.mHeight != imageInfo.mHeight || this.mIsGif != imageInfo.mIsGif || this.mDownloaded != imageInfo.mDownloaded || this.mIsVideo != imageInfo.mIsVideo || this.a != imageInfo.a) {
            return false;
        }
        String str = this.mUri;
        if (str != null) {
            if (!str.equals(imageInfo.mUri)) {
                return false;
            }
        } else if (imageInfo.mUri != null) {
            return false;
        }
        String str2 = this.mOpenUrl;
        if (str2 != null) {
            if (!str2.equals(imageInfo.mOpenUrl)) {
                return false;
            }
        } else if (imageInfo.mOpenUrl != null) {
            return false;
        }
        String str3 = this.mUrlList;
        if (str3 != null) {
            if (!str3.equals(imageInfo.mUrlList)) {
                return false;
            }
        } else if (imageInfo.mUrlList != null) {
            return false;
        }
        String str4 = this.mExtraKey;
        if (str4 != null) {
            if (!str4.equals(imageInfo.mExtraKey)) {
                return false;
            }
        } else if (imageInfo.mExtraKey != null) {
            return false;
        }
        String str5 = this.mKey;
        String str6 = imageInfo.mKey;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return true;
            }
        } else if (str6 == null) {
            return true;
        }
        return false;
    }

    public ImageInfo(String str, String str2) {
        this(str, str2, 0, 0, false);
    }

    public static ImageInfo fromJsonStr(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return fromJson(new JSONObject(str), z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.ImageInfo", "fromJsonStr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List<ImageInfo> parseImageList(JSONArray jSONArray, boolean z) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            ImageInfo imageInfoFromJson = fromJson(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), z);
            if (imageInfoFromJson != null) {
                arrayList.add(imageInfoFromJson);
            }
        }
        return arrayList;
    }

    public static String getUrlFromImageInfo(ImageInfo imageInfo, boolean z) {
        String str;
        if (imageInfo == null) {
            return null;
        }
        if (z) {
            str = imageInfo.mUri;
        } else {
            str = null;
        }
        List<C02H0> listExtractImageUrlList = extractImageUrlList(str, imageInfo.mUrlList);
        if (listExtractImageUrlList == null || listExtractImageUrlList.size() <= 0) {
            return null;
        }
        return listExtractImageUrlList.get(0).LIZ;
    }

    public static ArrayList<ImageInfo> optImageList(JSONArray jSONArray, boolean z) {
        ImageInfo imageInfoFromJson;
        ArrayList<ImageInfo> arrayList = null;
        if (jSONArray != null && jSONArray.length() != 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (imageInfoFromJson = fromJson(jSONObjectOptJSONObject, z)) != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(imageInfoFromJson);
                }
            }
        }
        return arrayList;
    }

    public static ImageInfo fromJson(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("uri");
        String strOptString2 = jSONObject.optString("url_list");
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        int iOptInt3 = jSONObject.optInt("r_width", -1);
        int iOptInt4 = jSONObject.optInt("r_height", -1);
        if (iOptInt3 != -1) {
            iOptInt = iOptInt3;
        }
        if (iOptInt4 != -1) {
            iOptInt2 = iOptInt4;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        if (z && (iOptInt <= 0 || iOptInt2 <= 0)) {
            return null;
        }
        ImageInfo imageInfo = new ImageInfo(strOptString, strOptString2, iOptInt, iOptInt2);
        imageInfo.mOpenUrl = jSONObject.optString("open_url", null);
        return imageInfo;
    }

    public static List<C02H0> extractImageUrlList(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                int length = jSONArray.length();
                if (length > 3) {
                    length = 3;
                }
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "url");
                    if (!TextUtils.isEmpty(string)) {
                        C02H0 c02h0 = new C02H0(string);
                        arrayList.add(c02h0);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string2 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, next);
                                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                                    ((ArrayList) c02h0.LIZIZ).add(new C2376871HuM(next, string2));
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ima.ImageInfo", "extimurli", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (arrayList.isEmpty() && !TextUtils.isEmpty(str) && isHttpUrl(str.toLowerCase())) {
            arrayList.add(new C02H0(str));
        }
        return arrayList;
    }

    public static ArrayList<ImageInfo> optImageList(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject != null && str != null && str.length() != 0 && jSONObject.has(str)) {
            return optImageList(jSONObject.optJSONArray(str), z);
        }
        return null;
    }

    public ImageInfo(String str, String str2, int i, int i2) {
        this(str, str2, i, i2, false);
    }

    public ImageInfo(String str, String str2, int i, int i2, boolean z) {
        this.mUri = str;
        this.mUrlList = str2;
        this.mKey = DigestUtils.md5Hex(str);
        this.mWidth = i;
        this.mHeight = i2;
        if (i > 0 && i2 > 0) {
            this.a = z;
        }
    }
}
