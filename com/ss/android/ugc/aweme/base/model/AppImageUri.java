package com.ss.android.ugc.aweme.base.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/* loaded from: classes31.dex */
public class AppImageUri {

    @SerializedName("type")
    public Type LIZ;

    @SerializedName("res_id")
    public int LIZIZ;

    @SerializedName("url")
    public String LIZJ;

    @SerializedName("url_model")
    public UrlModel LIZLLL;

    /* loaded from: classes32.dex */
    public enum Type {
        RES_ID,
        URL,
        URL_MODEL
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final Type LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final UrlModel LIZLLL() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        Type type = this.LIZ;
        int iHashCode2 = 0;
        if (type != null) {
            iHashCode = type.hashCode();
        } else {
            iHashCode = 0;
        }
        Type type2 = this.LIZ;
        if (type2 == Type.RES_ID) {
            i = iHashCode * 31;
            iHashCode2 = this.LIZIZ;
        } else if (type2 == Type.URL) {
            i = iHashCode * 31;
            String str = this.LIZJ;
            if (str != null) {
                iHashCode2 = str.hashCode();
            }
        } else {
            if (type2 != Type.URL_MODEL) {
                return iHashCode;
            }
            i = iHashCode * 31;
            UrlModel urlModel = this.LIZLLL;
            if (urlModel != null) {
                iHashCode2 = urlModel.hashCode();
            }
        }
        return i + iHashCode2;
    }

    public final String toString() {
        UrlModel urlModel;
        String str;
        Type type = this.LIZ;
        if (type == Type.RES_ID) {
            return String.valueOf(this.LIZIZ);
        }
        if (type == Type.URL) {
            String str2 = this.LIZJ;
            if (str2 != null) {
                return str2;
            }
            return "";
        }
        if (type == Type.URL_MODEL && (urlModel = this.LIZLLL) != null && (str = urlModel.uri) != null) {
            return str;
        }
        return "";
    }

    public static AppImageUri LJ(UrlModel urlModel) {
        return new AppImageUri(Type.URL_MODEL, 0, null, urlModel);
    }

    public static AppImageUri parse(int i) {
        return new AppImageUri(Type.RES_ID, i, null, null);
    }

    public static AppImageUri parse(String str) {
        return new AppImageUri(Type.URL, 0, str, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AppImageUri appImageUri = (AppImageUri) obj;
            Type type = this.LIZ;
            if (type != appImageUri.LIZ) {
                return false;
            }
            if (type == Type.RES_ID) {
                if (this.LIZIZ == appImageUri.LIZIZ) {
                    return true;
                }
                return false;
            }
            if (type == Type.URL) {
                return Objects.equals(this.LIZJ, appImageUri.LIZJ);
            }
            if (type == Type.URL_MODEL) {
                return Objects.equals(this.LIZLLL, appImageUri.LIZLLL);
            }
        }
        return false;
    }

    public AppImageUri(Type type, int i, String str, UrlModel urlModel) {
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = urlModel;
    }
}
