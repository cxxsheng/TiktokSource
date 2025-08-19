package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import X.C835690Wjc;
import X.InterfaceC1735810vA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes29.dex */
public final class InteractiveEmojiResource implements InterfaceC1735810vA8<InteractiveEmojiResource>, Parcelable {
    public static final Parcelable.Creator<InteractiveEmojiResource> CREATOR = new C445510HSg(InteractiveEmojiResource.class);

    @SerializedName("index_local")
    public Integer a;

    @SerializedName("display_name")
    public String b;

    @SerializedName("hide")
    public Boolean c;

    @SerializedName("static_url")
    public String d;

    @SerializedName("static_type")
    public String e;

    @SerializedName("animate_url")
    public String f;

    @SerializedName("animate_type")
    public String g;

    @SerializedName("width")
    public int h;

    @SerializedName("height")
    public int i;

    @SerializedName("resource_type")
    public int j;

    @SerializedName("version")
    public Long k;

    @SerializedName("id")
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("static_url_list")
    public List<StaticUrlModel> f9693m;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> n;

    @SerializedName("visible_start_time")
    public Long o;

    @SerializedName("visible_end_time")
    public Long p;

    @SerializedName("sticker_info_source")
    public String q;

    @SerializedName("sticker_quick_reply")
    public List<StickerQuickReply> r;

    @SerializedName("resource_variant_list")
    public List<ResourceVariant> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9694t;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeString(this.b);
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.c.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        if (this.k == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.k.longValue());
        }
        if (this.l == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.l.longValue());
        }
        parcel.writeTypedList(this.f9693m);
        parcel.writeMap(this.n);
        if (this.o == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.o.longValue());
        }
        if (this.p == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.p.longValue());
        }
        parcel.writeString(this.q);
        parcel.writeTypedList(this.r);
        parcel.writeTypedList(this.s);
        parcel.writeByte(this.f9694t ? (byte) 1 : (byte) 0);
    }

    public InteractiveEmojiResource() {
    }

    public final String LJ() {
        return this.g;
    }

    public final String LJFF() {
        return this.f;
    }

    public final String LJI() {
        return this.b;
    }

    public final Map<String, String> LJII() {
        return this.n;
    }

    public final Boolean LJIIIIZZ() {
        return this.c;
    }

    public final Long LJIIIZ() {
        return this.l;
    }

    public final Integer LJIIJ() {
        return this.a;
    }

    public final int LJIIL() {
        return this.j;
    }

    public final List<ResourceVariant> LJIILIIL() {
        return this.s;
    }

    public final String LJIILJJIL() {
        return this.e;
    }

    public final String LJIILL() {
        return this.d;
    }

    public final String LJIILLIIL() {
        return this.q;
    }

    public final List<StickerQuickReply> LJIIZILJ() {
        return this.r;
    }

    public final Long LJIJ() {
        return this.k;
    }

    public final Long LJIJI() {
        return this.p;
    }

    public final Long LJIJJ() {
        return this.o;
    }

    public final int getHeight() {
        return this.i;
    }

    public final int getWidth() {
        return this.h;
    }

    @Override // X.InterfaceC1735810vA8
    public final String buildIndex() {
        String str = this.b;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LJIIJJI() {
        Map<String, String> map = this.n;
        if (map != null) {
            return map.get("light_interaction");
        }
        return null;
    }

    public final int hashCode() {
        String str = this.b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final List<IDUrlModel> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        List<StaticUrlModel> list = this.f9693m;
        if (list != null) {
            for (StaticUrlModel staticUrlModel : list) {
                IDUrlModel iDUrlModel = new IDUrlModel();
                iDUrlModel.setId(staticUrlModel.getId());
                iDUrlModel.setImageType(staticUrlModel.getImageType());
                iDUrlModel.setUrlModel(C835690Wjc.LIZ(this.h, this.i, null, staticUrlModel.getUrl()));
                arrayList.add(iDUrlModel);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    public final InteractiveEmojiResource LJIJJLI() {
        ?? arrayList;
        float fFloatValue;
        String str;
        Float floatOrNull;
        List<ResourceVariant> list = this.s;
        Integer numValueOf = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map<String, String> extra = ((ResourceVariant) it.next()).getExtra();
                if (extra != null && (str = extra.get("random_show")) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                arrayList2.add(Float.valueOf(fFloatValue));
            }
            Iterator it2 = arrayList2.iterator();
            if (!it2.hasNext()) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                Object next = it2.next();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                arrayList.add(next);
                while (it2.hasNext()) {
                    next = Float.valueOf(((Number) next).floatValue() + ((Number) it2.next()).floatValue());
                    arrayList.add(next);
                }
            }
            float fSumOfFloat = CollectionsKt___CollectionsKt.sumOfFloat(arrayList2);
            float fNextFloat = new SecureRandom().nextFloat() * fSumOfFloat;
            int iIntValue = -1;
            if (arrayList != 0) {
                Iterator it3 = arrayList.iterator();
                int i = 0;
                while (true) {
                    if (it3.hasNext()) {
                        if (fNextFloat <= ((Number) it3.next()).floatValue()) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                numValueOf = Integer.valueOf(i);
            }
            IMLog.i("randomChooseSubEmoji random chose (" + fSumOfFloat + " ," + fNextFloat + ", " + numValueOf + ") from " + this.b + " succes");
            List<ResourceVariant> list2 = this.s;
            if (list2 != null) {
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
                ResourceVariant resourceVariant = (ResourceVariant) CollectionsKt___CollectionsKt.getOrNull(list2, iIntValue);
                if (resourceVariant != null) {
                    InteractiveEmojiResource interactiveEmojiResource = new InteractiveEmojiResource();
                    LIZJ(interactiveEmojiResource, this);
                    interactiveEmojiResource.LIZLLL(resourceVariant);
                    return interactiveEmojiResource;
                }
            }
            IMLog.LIZJ("randomChooseSubEmoji random chose (" + fSumOfFloat + " ," + fNextFloat + ", " + numValueOf + ") from " + this.b + " not find");
            return this;
        }
        return this;
    }

    @Override // X.InterfaceC1735810vA8
    public final void clearWithIndex(int i) {
        LIZJ(this, null);
        this.a = Integer.valueOf(i);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource, java.lang.Object] */
    @Override // X.InterfaceC1735810vA8
    public final InteractiveEmojiResource buildIndexNode(int i) {
        ?? FromJson = GsonUtil.fromJson(GsonUtil.toJson(this), (Class<??>) InteractiveEmojiResource.class);
        if (FromJson == 0) {
            InteractiveEmojiResource interactiveEmojiResource = new InteractiveEmojiResource();
            LIZJ(interactiveEmojiResource, this);
            return interactiveEmojiResource;
        }
        return FromJson;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InteractiveEmojiResource)) {
            return false;
        }
        return Intrinsics.areEqual(this.b, ((InteractiveEmojiResource) obj).b);
    }

    public final void LIZLLL(ResourceVariant resourceVariant) {
        Map<String, String> mutableMap;
        this.b = resourceVariant.getDisplayName();
        this.d = resourceVariant.getStaticUrl();
        this.e = resourceVariant.getStaticType();
        this.f = resourceVariant.getAnimateUrl();
        this.g = resourceVariant.getAnimateType();
        Map<String, String> extra = resourceVariant.getExtra();
        if (extra != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(extra);
        } else {
            mutableMap = null;
        }
        this.n = mutableMap;
        this.r = resourceVariant.getStickerQuickReply();
        this.s = null;
        this.f9694t = true;
    }

    public final InteractiveEmojiResource LIZ(String str) {
        Object next;
        List<ResourceVariant> list = this.s;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ResourceVariant) next).getDisplayName(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ResourceVariant resourceVariant = (ResourceVariant) next;
            if (resourceVariant != null) {
                InteractiveEmojiResource interactiveEmojiResource = new InteractiveEmojiResource();
                LIZJ(interactiveEmojiResource, this);
                interactiveEmojiResource.LIZLLL(resourceVariant);
                return interactiveEmojiResource;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chooseSubEmoji chose (");
        sb.append(str);
        sb.append(") from ");
        sb.append(this.b);
        sb.append(" not find");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return null;
    }

    public InteractiveEmojiResource(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Integer.valueOf(parcel.readInt());
        }
        this.b = parcel.readString();
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = Boolean.valueOf(z);
        }
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.k = null;
        } else {
            this.k = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.l = null;
        } else {
            this.l = Long.valueOf(parcel.readLong());
        }
        this.f9693m = parcel.createTypedArrayList(StaticUrlModel.CREATOR);
        this.n = parcel.readHashMap(InteractiveEmojiResource.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.o = null;
        } else {
            this.o = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.p = null;
        } else {
            this.p = Long.valueOf(parcel.readLong());
        }
        this.q = parcel.readString();
        this.r = parcel.createTypedArrayList(StickerQuickReply.f33CREATOR);
        this.s = parcel.createTypedArrayList(ResourceVariant.CREATOR);
        this.f9694t = parcel.readByte() != 0;
    }

    public static void LIZJ(InteractiveEmojiResource interactiveEmojiResource, InteractiveEmojiResource interactiveEmojiResource2) {
        Integer num;
        String str;
        Boolean bool;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        int i2;
        Long l;
        Long l2;
        List<StaticUrlModel> list;
        Map<String, String> map;
        String str6;
        List<StickerQuickReply> list2;
        List<ResourceVariant> list3 = null;
        if (interactiveEmojiResource2 != null) {
            num = interactiveEmojiResource2.a;
        } else {
            num = null;
        }
        interactiveEmojiResource.a = num;
        if (interactiveEmojiResource2 != null) {
            str = interactiveEmojiResource2.b;
        } else {
            str = null;
        }
        interactiveEmojiResource.b = str;
        if (interactiveEmojiResource2 != null) {
            bool = interactiveEmojiResource2.c;
        } else {
            bool = null;
        }
        interactiveEmojiResource.c = bool;
        if (interactiveEmojiResource2 != null) {
            str2 = interactiveEmojiResource2.d;
        } else {
            str2 = null;
        }
        interactiveEmojiResource.d = str2;
        if (interactiveEmojiResource2 != null) {
            str3 = interactiveEmojiResource2.e;
        } else {
            str3 = null;
        }
        interactiveEmojiResource.e = str3;
        if (interactiveEmojiResource2 != null) {
            str4 = interactiveEmojiResource2.f;
        } else {
            str4 = null;
        }
        interactiveEmojiResource.f = str4;
        if (interactiveEmojiResource2 != null) {
            str5 = interactiveEmojiResource2.g;
        } else {
            str5 = null;
        }
        interactiveEmojiResource.g = str5;
        int i3 = 0;
        if (interactiveEmojiResource2 != null) {
            i = interactiveEmojiResource2.h;
        } else {
            i = 0;
        }
        interactiveEmojiResource.h = i;
        if (interactiveEmojiResource2 != null) {
            i2 = interactiveEmojiResource2.i;
        } else {
            i2 = 0;
        }
        interactiveEmojiResource.i = i2;
        if (interactiveEmojiResource2 != null) {
            i3 = interactiveEmojiResource2.j;
        }
        interactiveEmojiResource.j = i3;
        if (interactiveEmojiResource2 != null) {
            l = interactiveEmojiResource2.k;
        } else {
            l = null;
        }
        interactiveEmojiResource.k = l;
        if (interactiveEmojiResource2 != null) {
            l2 = interactiveEmojiResource2.l;
        } else {
            l2 = null;
        }
        interactiveEmojiResource.l = l2;
        if (interactiveEmojiResource2 != null) {
            list = interactiveEmojiResource2.f9693m;
        } else {
            list = null;
        }
        interactiveEmojiResource.f9693m = list;
        if (interactiveEmojiResource2 != null) {
            map = interactiveEmojiResource2.n;
        } else {
            map = null;
        }
        interactiveEmojiResource.n = map;
        if (interactiveEmojiResource2 != null) {
            str6 = interactiveEmojiResource2.q;
        } else {
            str6 = null;
        }
        interactiveEmojiResource.q = str6;
        if (interactiveEmojiResource2 != null) {
            list2 = interactiveEmojiResource2.r;
        } else {
            list2 = null;
        }
        interactiveEmojiResource.r = list2;
        if (interactiveEmojiResource2 != null) {
            list3 = interactiveEmojiResource2.s;
        }
        interactiveEmojiResource.s = list3;
    }
}
