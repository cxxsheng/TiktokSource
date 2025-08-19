package com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.AudioConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ImSecurityInterventionConfig implements Parcelable {
    public static final Parcelable.Creator<ImSecurityInterventionConfig> CREATOR = new Parcelable.Creator<ImSecurityInterventionConfig>() { // from class: X.0zyY
        @Override // android.os.Parcelable.Creator
        public final ImSecurityInterventionConfig[] newArray(int i) {
            return new ImSecurityInterventionConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImSecurityInterventionConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            ArrayList arrayList;
            ImSecurityConfigParam imSecurityConfigParamCreateFromParcel;
            ArrayList arrayList2;
            ImSecurityButtonConfig imSecurityButtonConfigCreateFromParcel;
            SkyEyeOption skyEyeOptionCreateFromParcel;
            ArrayList arrayList3;
            ImSecurityInterventionConfig imSecurityInterventionConfigCreateFromParcel;
            boolean z3;
            Boolean boolValueOf3;
            AudioConfig audioConfigCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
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
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    if (parcel.readInt() == 0) {
                        imSecurityConfigParamCreateFromParcel = null;
                    } else {
                        imSecurityConfigParamCreateFromParcel = ImSecurityConfigParam.CREATOR.createFromParcel(parcel);
                    }
                    arrayList.add(imSecurityConfigParamCreateFromParcel);
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    if (parcel.readInt() == 0) {
                        imSecurityButtonConfigCreateFromParcel = null;
                    } else {
                        imSecurityButtonConfigCreateFromParcel = ImSecurityButtonConfig.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(imSecurityButtonConfigCreateFromParcel);
                }
            }
            if (parcel.readInt() == 0) {
                skyEyeOptionCreateFromParcel = null;
            } else {
                skyEyeOptionCreateFromParcel = SkyEyeOption.CREATOR.createFromParcel(parcel);
            }
            SkyEyeOption skyEyeOption = skyEyeOptionCreateFromParcel;
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i5 = parcel.readInt();
                arrayList3 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    if (parcel.readInt() == 0) {
                        imSecurityInterventionConfigCreateFromParcel = null;
                    } else {
                        imSecurityInterventionConfigCreateFromParcel = ImSecurityInterventionConfig.CREATOR.createFromParcel(parcel);
                    }
                    arrayList3.add(imSecurityInterventionConfigCreateFromParcel);
                }
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                audioConfigCreateFromParcel = null;
            } else {
                audioConfigCreateFromParcel = AudioConfig.CREATOR.createFromParcel(parcel);
            }
            return new ImSecurityInterventionConfig(numValueOf, numValueOf2, boolValueOf, string, string2, string3, boolValueOf2, numValueOf3, numValueOf4, arrayList, arrayList2, skyEyeOption, arrayList3, string4, string5, boolValueOf3, audioConfigCreateFromParcel);
        }
    };

    @SerializedName("toast_id")
    public final Integer a;

    @SerializedName("index")
    public final Integer b;

    @SerializedName("has_picture")
    public final Boolean c;

    @SerializedName("head_image_url")
    public final String d;

    @SerializedName("text")
    public final String e;

    @SerializedName("note_text")
    public final String f;

    @SerializedName("note_text_need_left_alignment")
    public final Boolean g;

    @SerializedName("notice_type")
    public final Integer h;

    @SerializedName("wait_time")
    public final Integer i;

    @SerializedName("params")
    public final List<ImSecurityConfigParam> j;

    @SerializedName("buttons")
    public final List<ImSecurityButtonConfig> k;

    @SerializedName("option")
    public final SkyEyeOption l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("toast_list")
    public final List<ImSecurityInterventionConfig> f10890m;

    @SerializedName("title_color")
    public final String n;

    @SerializedName("title_alert_url")
    public final String o;

    @SerializedName("can_be_close")
    public final Boolean p;

    @SerializedName("audio_info")
    public final AudioConfig q;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.a;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.b;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.c;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        Boolean bool2 = this.g;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num3 = this.h;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.i;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        List<ImSecurityConfigParam> list = this.j;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            for (ImSecurityConfigParam imSecurityConfigParam : list) {
                if (imSecurityConfigParam == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    imSecurityConfigParam.writeToParcel(dest, i);
                }
            }
        }
        List<ImSecurityButtonConfig> list2 = this.k;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            for (ImSecurityButtonConfig imSecurityButtonConfig : list2) {
                if (imSecurityButtonConfig == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    imSecurityButtonConfig.writeToParcel(dest, i);
                }
            }
        }
        SkyEyeOption skyEyeOption = this.l;
        if (skyEyeOption == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            skyEyeOption.writeToParcel(dest, i);
        }
        List<ImSecurityInterventionConfig> list3 = this.f10890m;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            for (ImSecurityInterventionConfig imSecurityInterventionConfig : list3) {
                if (imSecurityInterventionConfig == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    imSecurityInterventionConfig.writeToParcel(dest, i);
                }
            }
        }
        dest.writeString(this.n);
        dest.writeString(this.o);
        Boolean bool3 = this.p;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        AudioConfig audioConfig = this.q;
        if (audioConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            audioConfig.writeToParcel(dest, i);
        }
    }

    public final AudioConfig LIZ() {
        return this.q;
    }

    public final List<ImSecurityButtonConfig> LIZIZ() {
        return this.k;
    }

    public final List<ImSecurityInterventionConfig> LIZJ() {
        return this.f10890m;
    }

    public final Boolean LIZLLL() {
        return this.p;
    }

    public final Boolean LJ() {
        return this.c;
    }

    public final String LJFF() {
        return this.d;
    }

    public final Integer LJI() {
        return this.a;
    }

    public final Integer LJII() {
        return this.b;
    }

    public final String LJIIIIZZ() {
        return this.f;
    }

    public final Boolean LJIIIZ() {
        return this.g;
    }

    public final Integer LJIIJ() {
        return this.h;
    }

    public final SkyEyeOption LJIIJJI() {
        return this.l;
    }

    public final List<ImSecurityConfigParam> LJIIL() {
        return this.j;
    }

    public final String LJIILIIL() {
        return this.e;
    }

    public final String LJIILJJIL() {
        return this.o;
    }

    public final String LJIILL() {
        return this.n;
    }

    public final Integer LJIILLIIL() {
        return this.i;
    }

    public ImSecurityInterventionConfig() {
        this(null, null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public ImSecurityInterventionConfig(Integer num, Integer num2, Boolean bool, String str, String str2, String str3, Boolean bool2, Integer num3, Integer num4, List<ImSecurityConfigParam> list, List<ImSecurityButtonConfig> list2, SkyEyeOption skyEyeOption, List<ImSecurityInterventionConfig> list3, String str4, String str5, Boolean bool3, AudioConfig audioConfig) {
        this.a = num;
        this.b = num2;
        this.c = bool;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bool2;
        this.h = num3;
        this.i = num4;
        this.j = list;
        this.k = list2;
        this.l = skyEyeOption;
        this.f10890m = list3;
        this.n = str4;
        this.o = str5;
        this.p = bool3;
        this.q = audioConfig;
    }
}
