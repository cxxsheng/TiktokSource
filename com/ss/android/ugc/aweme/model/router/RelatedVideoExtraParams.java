package com.ss.android.ugc.aweme.model.router;

import X.C319310CWw;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.api.IRelatedVideoActivityCallBack;
import com.ss.android.ugc.aweme.model.router.RelatedAnimationType;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RelatedVideoExtraParams implements Parcelable {
    public static final Parcelable.Creator<RelatedVideoExtraParams> CREATOR = new Parcelable.Creator<RelatedVideoExtraParams>() { // from class: X.10D4
        @Override // android.os.Parcelable.Creator
        public final RelatedVideoExtraParams[] newArray(int i) {
            return new RelatedVideoExtraParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RelatedVideoExtraParams createFromParcel(Parcel parcel) {
            RelatedAnimationType relatedAnimationTypeValueOf;
            List listSplit$default;
            HashMap<String, Object> map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Object obj = null;
            if (parcel.readInt() == 0) {
                relatedAnimationTypeValueOf = null;
            } else {
                relatedAnimationTypeValueOf = RelatedAnimationType.valueOf(parcel.readString());
            }
            int i = parcel.readInt();
            String string = parcel.readString();
            if (string != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"#"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 2 && (map = C319310CWw.LIZ.get(listSplit$default.get(0))) != null) {
                obj = map.get(listSplit$default.get(1));
            }
            return new RelatedVideoExtraParams(relatedAnimationTypeValueOf, i, (IRelatedVideoActivityCallBack) obj, parcel.readString());
        }
    };

    @SerializedName("activity_animation_type")
    public RelatedAnimationType a;

    @SerializedName("page_level")
    public int b;
    public IRelatedVideoActivityCallBack c;
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public RelatedVideoExtraParams() {
        this(RelatedAnimationType.DEFAULT, 0, null, "");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        RelatedAnimationType relatedAnimationType = this.a;
        if (relatedAnimationType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(relatedAnimationType.name());
        }
        dest.writeInt(this.b);
        IRelatedVideoActivityCallBack iRelatedVideoActivityCallBack = this.c;
        if (iRelatedVideoActivityCallBack == null) {
            dest.writeString(null);
        } else {
            String strValueOf = String.valueOf(dest.hashCode());
            String strValueOf2 = String.valueOf(iRelatedVideoActivityCallBack.hashCode());
            HashMap<String, HashMap<String, Object>> map = C319310CWw.LIZ;
            HashMap<String, Object> map2 = map.get(strValueOf);
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(strValueOf, map2);
            }
            map2.put(strValueOf2, iRelatedVideoActivityCallBack);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append('#');
            sb.append(strValueOf2);
            dest.writeString(StringBuilderCache.release(sb));
        }
        if (this.d == null) {
            dest.writeString(null);
        } else {
            dest.writeString(String.valueOf(dest.hashCode()));
        }
    }

    public RelatedVideoExtraParams(RelatedAnimationType relatedAnimationType, int i, IRelatedVideoActivityCallBack iRelatedVideoActivityCallBack, String str) {
        this.a = relatedAnimationType;
        this.b = i;
        this.c = iRelatedVideoActivityCallBack;
        this.d = str;
        System.currentTimeMillis();
    }
}
