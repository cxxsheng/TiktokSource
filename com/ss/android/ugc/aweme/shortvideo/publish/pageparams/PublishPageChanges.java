package com.ss.android.ugc.aweme.shortvideo.publish.pageparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageChanges;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPageChanges implements Parcelable {
    public static final Parcelable.Creator<PublishPageChanges> CREATOR = new Parcelable.Creator<PublishPageChanges>() { // from class: X.0QQ0
        @Override // android.os.Parcelable.Creator
        public final PublishPageChanges[] newArray(int i) {
            return new PublishPageChanges[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishPageChanges createFromParcel(Parcel parcel) {
            InfiniPackData infiniPackDataCreateFromParcel;
            ArrayList arrayList;
            CompileProbeResult compileProbeResultCreateFromParcel;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Integer numValueOf4;
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf5;
            Integer numValueOf6;
            Boolean boolValueOf2;
            Integer numValueOf7;
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PublishModel publishModel = (PublishModel) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            POIModel pOIModel = (POIModel) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            DefaultSelectStickerPoi defaultSelectStickerPoi = (DefaultSelectStickerPoi) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                infiniPackDataCreateFromParcel = null;
            } else {
                infiniPackDataCreateFromParcel = InfiniPackData.CREATOR.createFromParcel(parcel);
            }
            InfiniPackData infiniPackData = infiniPackDataCreateFromParcel;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(PublishPageChanges.class.getClassLoader()));
                }
            }
            StickerChallenge stickerChallenge = (StickerChallenge) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            if (parcel.readInt() == 0) {
                compileProbeResultCreateFromParcel = null;
            } else {
                compileProbeResultCreateFromParcel = CompileProbeResult.CREATOR.createFromParcel(parcel);
            }
            CompileProbeResult compileProbeResult = compileProbeResultCreateFromParcel;
            PublishExternalModel publishExternalModel = (PublishExternalModel) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            NearbyModel nearbyModel = (NearbyModel) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            CommerceModel commerceModel = (CommerceModel) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i5 = parcel.readInt();
                arrayList3 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList3.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            ImageAlbumData imageAlbumData = (ImageAlbumData) parcel.readSerializable();
            MainBusinessContext mainBusinessContext = (MainBusinessContext) parcel.readSerializable();
            boolean z2 = true;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf5 = null;
            } else {
                numValueOf5 = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf6 = null;
            } else {
                numValueOf6 = Integer.valueOf(parcel.readInt());
            }
            AnchorNoteModel anchorNoteModel = (AnchorNoteModel) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            int i7 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList4.add(InfiniPackData.CREATOR.createFromParcel(parcel));
            }
            EditShareModel editShareModel = (EditShareModel) parcel.readSerializable();
            OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo = (OpenPlatformMicroAppExtraInfo) parcel.readSerializable();
            AVMusic aVMusic = (AVMusic) parcel.readSerializable();
            Creation creation = (Creation) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                numValueOf7 = null;
            } else {
                numValueOf7 = Integer.valueOf(parcel.readInt());
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            VideoQualityParams videoQualityParams = (VideoQualityParams) parcel.readParcelable(PublishPageChanges.class.getClassLoader());
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i9 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            return new PublishPageChanges(publishModel, pOIModel, defaultSelectStickerPoi, infiniPackData, arrayList, stickerChallenge, compileProbeResult, publishExternalModel, nearbyModel, numValueOf, commerceModel, numValueOf2, numValueOf3, arrayList2, arrayList3, numValueOf4, imageAlbumData, mainBusinessContext, boolValueOf, string, numValueOf5, string2, numValueOf6, anchorNoteModel, boolValueOf2, arrayList4, editShareModel, openPlatformMicroAppExtraInfo, aVMusic, creation, numValueOf7, arrayListCreateStringArrayList, videoQualityParams, linkedHashMap);
        }
    };
    public final EditShareModel A;
    public final OpenPlatformMicroAppExtraInfo B;
    public final AVMusic C;
    public final Creation D;
    public final Integer E;
    public final List<String> F;
    public final VideoQualityParams G;
    public final Map<String, String> H;
    public final PublishModel a;
    public final POIModel b;
    public final DefaultSelectStickerPoi c;
    public final InfiniPackData d;
    public final List<AVChallenge> e;
    public final StickerChallenge f;
    public final CompileProbeResult g;
    public final PublishExternalModel h;
    public final NearbyModel i;
    public final Integer j;
    public final CommerceModel k;
    public final Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f12501m;
    public final List<User> n;
    public final List<User> o;
    public final Integer p;
    public final ImageAlbumData q;
    public final MainBusinessContext r;
    public final Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final String f12502t;
    public final Integer u;
    public final String v;
    public final Integer w;
    public final AnchorNoteModel x;
    public final Boolean y;
    public final List<InfiniPackData> z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        dest.writeParcelable(this.b, i);
        dest.writeSerializable(this.c);
        InfiniPackData infiniPackData = this.d;
        if (infiniPackData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniPackData.writeToParcel(dest, i);
        }
        List<AVChallenge> list = this.e;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AVChallenge> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeParcelable(this.f, i);
        CompileProbeResult compileProbeResult = this.g;
        if (compileProbeResult == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            compileProbeResult.writeToParcel(dest, i);
        }
        dest.writeParcelable(this.h, i);
        dest.writeParcelable(this.i, i);
        Integer num = this.j;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeParcelable(this.k, i);
        Integer num2 = this.l;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.f12501m;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        List<User> list2 = this.n;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<User> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeSerializable(it2.next());
            }
        }
        List<User> list3 = this.o;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<User> it3 = list3.iterator();
            while (it3.hasNext()) {
                dest.writeSerializable(it3.next());
            }
        }
        Integer num4 = this.p;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeSerializable(this.q);
        dest.writeSerializable(this.r);
        Boolean bool = this.s;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.f12502t);
        Integer num5 = this.u;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        dest.writeString(this.v);
        Integer num6 = this.w;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        dest.writeParcelable(this.x, i);
        Boolean bool2 = this.y;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        List<InfiniPackData> list4 = this.z;
        dest.writeInt(list4.size());
        Iterator<InfiniPackData> it4 = list4.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, i);
        }
        dest.writeSerializable(this.A);
        dest.writeSerializable(this.B);
        dest.writeSerializable(this.C);
        dest.writeSerializable(this.D);
        Integer num7 = this.E;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        dest.writeStringList(this.F);
        dest.writeParcelable(this.G, i);
        Map<String, String> map = this.H;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublishPageChanges(PublishModel publishModel, POIModel pOIModel, DefaultSelectStickerPoi defaultSelectStickerPoi, InfiniPackData infiniPackData, List<? extends AVChallenge> list, StickerChallenge stickerChallenge, CompileProbeResult compileProbeResult, PublishExternalModel publishExternalModel, NearbyModel nearbyModel, Integer num, CommerceModel commerceModel, Integer num2, Integer num3, List<? extends User> list2, List<? extends User> list3, Integer num4, ImageAlbumData imageAlbumData, MainBusinessContext mainBusinessContext, Boolean bool, String str, Integer num5, String str2, Integer num6, AnchorNoteModel anchorNoteModel, Boolean bool2, List<InfiniPackData> infiniPackDatas, EditShareModel shareModel, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, AVMusic aVMusic, Creation creation, Integer num7, List<String> list4, VideoQualityParams videoQualityParams, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(infiniPackDatas, "infiniPackDatas");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        this.a = publishModel;
        this.b = pOIModel;
        this.c = defaultSelectStickerPoi;
        this.d = infiniPackData;
        this.e = list;
        this.f = stickerChallenge;
        this.g = compileProbeResult;
        this.h = publishExternalModel;
        this.i = nearbyModel;
        this.j = num;
        this.k = commerceModel;
        this.l = num2;
        this.f12501m = num3;
        this.n = list2;
        this.o = list3;
        this.p = num4;
        this.q = imageAlbumData;
        this.r = mainBusinessContext;
        this.s = bool;
        this.f12502t = str;
        this.u = num5;
        this.v = str2;
        this.w = num6;
        this.x = anchorNoteModel;
        this.y = bool2;
        this.z = infiniPackDatas;
        this.A = shareModel;
        this.B = openPlatformMicroAppExtraInfo;
        this.C = aVMusic;
        this.D = creation;
        this.E = num7;
        this.F = list4;
        this.G = videoQualityParams;
        this.H = map;
    }
}
