package com.ss.android.ugc.dynamic.commerce.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.ecommerce.core.DynamicEffectResourceCache;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.ui.PublishState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DynamicRecordContext implements Parcelable {
    public static final Parcelable.Creator<DynamicRecordContext> CREATOR = new Parcelable.Creator<DynamicRecordContext>() { // from class: X.0m8X
        @Override // android.os.Parcelable.Creator
        public final DynamicRecordContext[] newArray(int i) {
            return new DynamicRecordContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DynamicRecordContext createFromParcel(Parcel parcel) {
            boolean z;
            ActivityInfoApi.ActivityInfo activityInfoCreateFromParcel;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(DynamicRecordContext.class.getClassLoader());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) parcel.readParcelable(DynamicRecordContext.class.getClassLoader());
            DynamicEffectResourceCache dynamicEffectResourceCacheCreateFromParcel = DynamicEffectResourceCache.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(DynamicRecordContext.class.getClassLoader()));
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                activityInfoCreateFromParcel = null;
            } else {
                activityInfoCreateFromParcel = ActivityInfoApi.ActivityInfo.CREATOR.createFromParcel(parcel);
            }
            ActivityInfoApi.ActivityInfo activityInfo = activityInfoCreateFromParcel;
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            PublishState publishState = (PublishState) parcel.readParcelable(DynamicRecordContext.class.getClassLoader());
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            AVMusic aVMusic = (AVMusic) parcel.readSerializable();
            String string11 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new DynamicRecordContext(string, effect, string2, string3, string4, videoPublishEditModel, dynamicEffectResourceCacheCreateFromParcel, arrayList, z, string5, activityInfo, string6, string7, string8, publishState, string9, string10, arrayListCreateStringArrayList, aVMusic, string11, z2);
        }
    };
    public String a;
    public Effect b;
    public String c;
    public String d;
    public String e;
    public VideoPublishEditModel f;
    public final DynamicEffectResourceCache g;
    public final List<ComposerInfo> h;
    public boolean i;
    public String j;
    public ActivityInfoApi.ActivityInfo k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f13796m;
    public String n;
    public PublishState o;
    public String p;
    public String q;
    public ArrayList<String> r;
    public AVMusic s;

    /* renamed from: t, reason: collision with root package name */
    public String f13797t;
    public boolean u;

    public DynamicRecordContext() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicRecordContext)) {
            return false;
        }
        DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) obj;
        return Intrinsics.areEqual(this.a, dynamicRecordContext.a) && Intrinsics.areEqual(this.b, dynamicRecordContext.b) && Intrinsics.areEqual(this.c, dynamicRecordContext.c) && Intrinsics.areEqual(this.d, dynamicRecordContext.d) && Intrinsics.areEqual(this.e, dynamicRecordContext.e) && Intrinsics.areEqual(this.f, dynamicRecordContext.f) && Intrinsics.areEqual(this.g, dynamicRecordContext.g) && Intrinsics.areEqual(this.h, dynamicRecordContext.h) && this.i == dynamicRecordContext.i && Intrinsics.areEqual(this.j, dynamicRecordContext.j) && Intrinsics.areEqual(this.k, dynamicRecordContext.k) && Intrinsics.areEqual(this.l, dynamicRecordContext.l) && Intrinsics.areEqual(this.f13796m, dynamicRecordContext.f13796m) && Intrinsics.areEqual(this.n, dynamicRecordContext.n) && Intrinsics.areEqual(this.o, dynamicRecordContext.o) && Intrinsics.areEqual(this.p, dynamicRecordContext.p) && Intrinsics.areEqual(this.q, dynamicRecordContext.q) && Intrinsics.areEqual(this.r, dynamicRecordContext.r) && Intrinsics.areEqual(this.s, dynamicRecordContext.s) && Intrinsics.areEqual(this.f13797t, dynamicRecordContext.f13797t) && this.u == dynamicRecordContext.u;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Effect effect = this.b;
        int iHashCode2 = (iHashCode + (effect == null ? 0 : effect.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        VideoPublishEditModel videoPublishEditModel = this.f;
        int iHashCode6 = (((((((iHashCode5 + (videoPublishEditModel == null ? 0 : videoPublishEditModel.hashCode())) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + (this.i ? 1231 : 1237)) * 31;
        String str5 = this.j;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ActivityInfoApi.ActivityInfo activityInfo = this.k;
        int iHashCode8 = (iHashCode7 + (activityInfo == null ? 0 : activityInfo.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f13796m;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode11 = (((iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.o.hashCode()) * 31;
        String str9 = this.p;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.q;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        ArrayList<String> arrayList = this.r;
        int iHashCode14 = (iHashCode13 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        AVMusic aVMusic = this.s;
        int iHashCode15 = (iHashCode14 + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31;
        String str11 = this.f13797t;
        return ((iHashCode15 + (str11 != null ? str11.hashCode() : 0)) * 31) + (this.u ? 1231 : 1237);
    }

    public final String toString() {
        return "DynamicRecordContext(stickerId=" + this.a + ", effect=" + this.b + ", musicId=" + this.c + ", activityID=" + this.d + ", schemaModeId=" + this.e + ", editModel=" + this.f + ", effectCache=" + this.g + ", appliedComposerList=" + this.h + ", enableEnterPublishEnd=" + this.i + ", recordingVideoPath=" + this.j + ", activityInfo=" + this.k + ", routerSchema=" + this.l + ", enterFrom=" + this.f13796m + ", shootWay=" + this.n + ", publishState=" + this.o + ", poiId=" + this.p + ", poiName=" + this.q + ", hashtagList=" + this.r + ", music=" + this.s + ", itemId=" + this.f13797t + ", returnSourcePageAfterPublish=" + this.u + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeParcelable(this.b, i);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeParcelable(this.f, i);
        this.g.writeToParcel(dest, i);
        List<ComposerInfo> list = this.h;
        dest.writeInt(list.size());
        Iterator<ComposerInfo> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.i ? 1 : 0);
        dest.writeString(this.j);
        ActivityInfoApi.ActivityInfo activityInfo = this.k;
        if (activityInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            activityInfo.writeToParcel(dest, i);
        }
        dest.writeString(this.l);
        dest.writeString(this.f13796m);
        dest.writeString(this.n);
        dest.writeParcelable(this.o, i);
        dest.writeString(this.p);
        dest.writeString(this.q);
        dest.writeStringList(this.r);
        dest.writeSerializable(this.s);
        dest.writeString(this.f13797t);
        dest.writeInt(this.u ? 1 : 0);
    }

    public /* synthetic */ DynamicRecordContext(int i) {
        this(null, null, null, null, null, null, new DynamicEffectResourceCache(), new ArrayList(), false, null, null, null, null, null, PublishState.Start.a, null, null, null, null, null, true);
    }

    public DynamicRecordContext(String str, Effect effect, String str2, String str3, String str4, VideoPublishEditModel videoPublishEditModel, DynamicEffectResourceCache effectCache, List<ComposerInfo> appliedComposerList, boolean z, String str5, ActivityInfoApi.ActivityInfo activityInfo, String str6, String str7, String str8, PublishState publishState, String str9, String str10, ArrayList<String> arrayList, AVMusic aVMusic, String str11, boolean z2) {
        Intrinsics.checkNotNullParameter(effectCache, "effectCache");
        Intrinsics.checkNotNullParameter(appliedComposerList, "appliedComposerList");
        Intrinsics.checkNotNullParameter(publishState, "publishState");
        this.a = str;
        this.b = effect;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = videoPublishEditModel;
        this.g = effectCache;
        this.h = appliedComposerList;
        this.i = z;
        this.j = str5;
        this.k = activityInfo;
        this.l = str6;
        this.f13796m = str7;
        this.n = str8;
        this.o = publishState;
        this.p = str9;
        this.q = str10;
        this.r = arrayList;
        this.s = aVMusic;
        this.f13797t = str11;
        this.u = z2;
    }
}
