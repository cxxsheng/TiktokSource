package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.BizData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class BizDataSchemaCompat extends BizData {
    public static final Parcelable.Creator<BizDataSchemaCompat> CREATOR = new Creator();
    public Map<String, ? extends Map<String, String>> composerMob;
    public String rawSchema;

    @SerializedName("theme_config")
    public final ThemeConfig themeConfig;

    @SerializedName("yuan_dan_config")
    public final YuandanBizData yuanDanConfig;

    public static final class Creator implements Parcelable.Creator<BizDataSchemaCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BizDataSchemaCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BizDataSchemaCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BizDataSchemaCompat[] newArray(int i) {
            return new BizDataSchemaCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.BizData, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Map<String, Map<String, String>> getComposerMob() {
        return this.composerMob;
    }

    public final String getRawSchema() {
        return this.rawSchema;
    }

    public final ThemeConfig getThemeConfig() {
        return this.themeConfig;
    }

    public final YuandanBizData getYuanDanConfig() {
        return this.yuanDanConfig;
    }

    public BizDataSchemaCompat() {
        super(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setComposerMob(Map<String, ? extends Map<String, String>> map) {
        this.composerMob = map;
    }

    public final void setRawSchema(String str) {
        this.rawSchema = str;
    }
}
