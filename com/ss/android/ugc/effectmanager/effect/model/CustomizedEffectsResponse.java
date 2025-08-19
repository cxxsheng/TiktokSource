package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CustomizedEffectsResponse implements Serializable, Parcelable {
    public static final Parcelable.Creator<CustomizedEffectsResponse> CREATOR = new Creator();
    public List<? extends Effect> customEffects;
    public List<? extends Effect> custom_effects;
    public String message;
    public int status_code;
    public List<? extends Effect> templateEffects;
    public List<? extends Effect> template_effects;

    public static final class Creator implements Parcelable.Creator<CustomizedEffectsResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomizedEffectsResponse createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(parcel.readParcelable(CustomizedEffectsResponse.class.getClassLoader()));
                }
            }
            if (parcel.readInt() != 0) {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList2.add(parcel.readParcelable(CustomizedEffectsResponse.class.getClassLoader()));
                }
            }
            return new CustomizedEffectsResponse(i, string, arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomizedEffectsResponse[] newArray(int i) {
            return new CustomizedEffectsResponse[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.status_code);
        out.writeString(this.message);
        List<? extends Effect> list = this.custom_effects;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator<? extends Effect> it = list.iterator();
            while (it.hasNext()) {
                out.writeParcelable(it.next(), i);
            }
        }
        List<? extends Effect> list2 = this.template_effects;
        if (list2 == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list2.size());
        Iterator<? extends Effect> it2 = list2.iterator();
        while (it2.hasNext()) {
            out.writeParcelable(it2.next(), i);
        }
    }

    public List<Effect> getCustom_effects() {
        return this.custom_effects;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public List<Effect> getTemplate_effects() {
        return this.template_effects;
    }

    public CustomizedEffectsResponse() {
        this(0, null, null, null);
    }

    public List<Effect> getCustomEffects() {
        List<Effect> custom_effects = getCustom_effects();
        if (custom_effects != null && !custom_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(custom_effects);
        }
        return null;
    }

    public List<Effect> getTemplateEffects() {
        List<Effect> template_effects = getTemplate_effects();
        if (template_effects != null && !template_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(template_effects);
        }
        return null;
    }

    public void setCustom_effects(List<? extends Effect> list) {
        this.custom_effects = list;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public void setTemplate_effects(List<? extends Effect> list) {
        this.template_effects = list;
    }

    public void setCustomEffects(List<? extends Effect> list) {
        this.customEffects = list;
        setCustom_effects(list);
    }

    public void setTemplateEffects(List<? extends Effect> list) {
        this.templateEffects = list;
        setTemplate_effects(list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomizedEffectsResponse(CustomizedEffectsResponse origin) {
        this(origin.getStatus_code(), origin.getMessage(), origin.getCustom_effects(), origin.getTemplate_effects());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public CustomizedEffectsResponse(int i, String str, List<? extends Effect> list, List<? extends Effect> list2) {
        this.status_code = i;
        this.message = str;
        this.custom_effects = list;
        this.template_effects = list2;
    }
}
