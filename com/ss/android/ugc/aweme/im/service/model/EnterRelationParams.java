package com.ss.android.ugc.aweme.im.service.model;

import X.C0FS4;
import X.C1842280xvr;
import X.InterfaceC1840010xsC;
import X.InterfaceC396580Fa1;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "该参数已完全废弃，新面板采用ContactParams参数构造")
/* loaded from: classes31.dex */
public final class EnterRelationParams implements Parcelable, InterfaceC396580Fa1 {
    public String A;
    public Long B;
    public int C;
    public boolean C1;
    public String C2;
    public int D;
    public String E;
    public String F;
    public String G;
    public String G2;
    public long H;
    public Bundle H0;
    public transient InterfaceC1840010xsC H1;
    public String H2;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10891J;
    public final List<EnterRelationParams> K;
    public final String L;
    public int L0;
    public C0FS4 L1;
    public long M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public int f10892O;
    public int P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public int Q;
    public boolean R;
    public int S;
    public int T;
    public ArrayList<String> T1;
    public boolean T2;
    public transient Callback<RelationPanelData> U;
    public transient Callback<C1842280xvr> V;
    public boolean V0;
    public boolean V1;
    public transient ITipParams W;

    /* renamed from: X, reason: collision with root package name */
    public Bundle f10893X;

    /* renamed from: Y, reason: collision with root package name */
    public int f10894Y;
    public boolean Z;
    public ListParams a;
    public SharePackage b;
    public final String b1;
    public int b2;
    public transient IImShareCallback c;
    public int d;
    public String e;
    public boolean f;
    public boolean g;
    public String g1;
    public ArrayList<String> g2;
    public List<? extends SharePackage> h;
    public boolean i;
    public CreateGroupParams j;
    public boolean k;
    public ShareParams l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10895m;
    public ChatEnterParams n;
    public boolean o;
    public boolean p;
    public String p1;
    public ArrayList<String> p2;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10896t;
    public boolean u;
    public boolean u1;
    public int u2;
    public LinkedHashSet<IMContact> v;
    public final String v1;
    public String v2;
    public LinkedHashSet<IMContact> w;
    public LinkedHashSet<IMContact> x;
    public boolean x1;
    public int x2;
    public boolean y;
    public GroupTypeFilter y1;
    public String y2;
    public int z;
    public static final Companion V2 = new Companion();
    public static final Parcelable.Creator<EnterRelationParams> CREATOR = new Parcelable.Creator<EnterRelationParams>() { // from class: X.0xws
        @Override // android.os.Parcelable.Creator
        public final EnterRelationParams[] newArray(int i) {
            return new EnterRelationParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EnterRelationParams createFromParcel(Parcel parcel) {
            boolean z;
            CreateGroupParams createGroupParams;
            ShareParams shareParams;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            SharePackage sharePackage;
            boolean z6;
            ChatEnterParams chatEnterParams;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            LinkedHashSet<IMContact> linkedHashSet;
            LinkedHashSet<IMContact> linkedHashSet2;
            LinkedHashSet<IMContact> linkedHashSet3;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            boolean z18;
            ArrayList<String> arrayList;
            ArrayList<String> arrayList2;
            ArrayList<String> arrayList3;
            boolean z19;
            boolean z20;
            boolean z21;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EnterRelationParams.Builder builder = new EnterRelationParams.Builder(-1);
            EnterRelationParams enterRelationParams = builder.LIZ;
            boolean z22 = false;
            if (parcel.readInt() == 1) {
                z = true;
            } else {
                z = false;
            }
            enterRelationParams.i = z;
            EnterRelationParams enterRelationParams2 = builder.LIZ;
            Serializable serializable = parcel.readSerializable();
            EnterRelationParams.GroupTypeFilter groupTypeFilter = null;
            if (serializable instanceof CreateGroupParams) {
                createGroupParams = (CreateGroupParams) serializable;
            } else {
                createGroupParams = null;
            }
            enterRelationParams2.j = createGroupParams;
            EnterRelationParams enterRelationParams3 = builder.LIZ;
            Parcelable parcelable = parcel.readParcelable(EnterRelationParams.Builder.class.getClassLoader());
            if (parcelable instanceof ShareParams) {
                shareParams = (ShareParams) parcelable;
            } else {
                shareParams = null;
            }
            enterRelationParams3.l = shareParams;
            EnterRelationParams enterRelationParams4 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            enterRelationParams4.k = z2;
            EnterRelationParams enterRelationParams5 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            enterRelationParams5.f10895m = z3;
            builder.LIZ.d = parcel.readInt();
            builder.LIZ.e = parcel.readString();
            EnterRelationParams enterRelationParams6 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            enterRelationParams6.f = z4;
            EnterRelationParams enterRelationParams7 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            enterRelationParams7.g = z5;
            EnterRelationParams enterRelationParams8 = builder.LIZ;
            Parcelable parcelable2 = parcel.readParcelable(EnterRelationParams.Builder.class.getClassLoader());
            if (parcelable2 instanceof SharePackage) {
                sharePackage = (SharePackage) parcelable2;
            } else {
                sharePackage = null;
            }
            enterRelationParams8.b = sharePackage;
            builder.LIZ.h = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            parcel.readList(arrayList4, EnterRelationParams.Builder.class.getClassLoader());
            EnterRelationParams enterRelationParams9 = builder.LIZ;
            enterRelationParams9.h = arrayList4;
            if (parcel.readInt() == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            enterRelationParams9.o = z6;
            EnterRelationParams enterRelationParams10 = builder.LIZ;
            Serializable serializable2 = parcel.readSerializable();
            if (serializable2 instanceof ChatEnterParams) {
                chatEnterParams = (ChatEnterParams) serializable2;
            } else {
                chatEnterParams = null;
            }
            enterRelationParams10.n = chatEnterParams;
            EnterRelationParams enterRelationParams11 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            enterRelationParams11.u = z7;
            EnterRelationParams enterRelationParams12 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            enterRelationParams12.p = z8;
            EnterRelationParams enterRelationParams13 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            enterRelationParams13.r = z9;
            EnterRelationParams enterRelationParams14 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            enterRelationParams14.s = z10;
            EnterRelationParams enterRelationParams15 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            enterRelationParams15.f10896t = z11;
            EnterRelationParams enterRelationParams16 = builder.LIZ;
            Serializable serializable3 = parcel.readSerializable();
            if (serializable3 instanceof LinkedHashSet) {
                linkedHashSet = (LinkedHashSet) serializable3;
            } else {
                linkedHashSet = null;
            }
            enterRelationParams16.v = linkedHashSet;
            EnterRelationParams enterRelationParams17 = builder.LIZ;
            Serializable serializable4 = parcel.readSerializable();
            if (serializable4 instanceof LinkedHashSet) {
                linkedHashSet2 = (LinkedHashSet) serializable4;
            } else {
                linkedHashSet2 = null;
            }
            enterRelationParams17.w = linkedHashSet2;
            EnterRelationParams enterRelationParams18 = builder.LIZ;
            Serializable serializable5 = parcel.readSerializable();
            if (serializable5 instanceof LinkedHashSet) {
                linkedHashSet3 = (LinkedHashSet) serializable5;
            } else {
                linkedHashSet3 = null;
            }
            enterRelationParams18.x = linkedHashSet3;
            EnterRelationParams enterRelationParams19 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            enterRelationParams19.y = z12;
            builder.LIZ.z = parcel.readInt();
            builder.LIZ.A = parcel.readString();
            builder.LIZ.C = parcel.readInt();
            builder.LIZ.D = parcel.readInt();
            builder.LIZ.E = parcel.readString();
            builder.LIZ.F = parcel.readString();
            builder.LIZ.H = parcel.readLong();
            EnterRelationParams enterRelationParams20 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z13 = true;
            } else {
                z13 = false;
            }
            enterRelationParams20.I = z13;
            EnterRelationParams enterRelationParams21 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            enterRelationParams21.f10891J = z14;
            builder.LIZ.f10892O = parcel.readInt();
            builder.LIZ.P = parcel.readInt();
            builder.LIZ.Q = parcel.readInt();
            EnterRelationParams enterRelationParams22 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z15 = true;
            } else {
                z15 = false;
            }
            enterRelationParams22.R = z15;
            builder.LIZ.S = parcel.readInt();
            builder.LIZ.T = parcel.readInt();
            builder.LIZ.f10893X = parcel.readBundle(EnterRelationParams.Builder.class.getClassLoader());
            builder.LIZ.f10894Y = parcel.readInt();
            builder.LIZ.L0 = parcel.readInt();
            EnterRelationParams enterRelationParams23 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z16 = true;
            } else {
                z16 = false;
            }
            enterRelationParams23.P0 = z16;
            builder.LIZ.B = Long.valueOf(parcel.readLong());
            EnterRelationParams enterRelationParams24 = builder.LIZ;
            Bundle bundle = parcel.readBundle(EnterRelationParams.Builder.class.getClassLoader());
            if (bundle == null) {
                bundle = new Bundle();
            }
            enterRelationParams24.H0 = bundle;
            builder.LIZ.P1 = parcel.readInt();
            EnterRelationParams enterRelationParams25 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z17 = true;
            } else {
                z17 = false;
            }
            enterRelationParams25.u1 = z17;
            EnterRelationParams enterRelationParams26 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z18 = true;
            } else {
                z18 = false;
            }
            enterRelationParams26.V1 = z18;
            EnterRelationParams enterRelationParams27 = builder.LIZ;
            Serializable serializable6 = parcel.readSerializable();
            if (serializable6 instanceof ArrayList) {
                arrayList = (ArrayList) serializable6;
            } else {
                arrayList = null;
            }
            enterRelationParams27.T1 = arrayList;
            builder.LIZ.b2 = parcel.readInt();
            builder.LIZ.u2 = parcel.readInt();
            builder.LIZ.v2 = parcel.readString();
            builder.LIZ.x2 = parcel.readInt();
            EnterRelationParams enterRelationParams28 = builder.LIZ;
            Serializable serializable7 = parcel.readSerializable();
            if (serializable7 instanceof ArrayList) {
                arrayList2 = (ArrayList) serializable7;
            } else {
                arrayList2 = null;
            }
            enterRelationParams28.g2 = arrayList2;
            EnterRelationParams enterRelationParams29 = builder.LIZ;
            Serializable serializable8 = parcel.readSerializable();
            if (serializable8 instanceof ArrayList) {
                arrayList3 = (ArrayList) serializable8;
            } else {
                arrayList3 = null;
            }
            enterRelationParams29.p2 = arrayList3;
            builder.LIZ.y2 = parcel.readString();
            builder.LIZ.G2 = parcel.readString();
            EnterRelationParams enterRelationParams30 = builder.LIZ;
            Serializable serializable9 = parcel.readSerializable();
            if (serializable9 instanceof EnterRelationParams.GroupTypeFilter) {
                groupTypeFilter = (EnterRelationParams.GroupTypeFilter) serializable9;
            }
            enterRelationParams30.y1 = groupTypeFilter;
            EnterRelationParams enterRelationParams31 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z19 = true;
            } else {
                z19 = false;
            }
            enterRelationParams31.P2 = z19;
            builder.LIZ.H2 = parcel.readString();
            builder.LIZ.G = parcel.readString();
            EnterRelationParams enterRelationParams32 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z20 = true;
            } else {
                z20 = false;
            }
            enterRelationParams32.q = z20;
            builder.LIZ.C2 = parcel.readString();
            builder.LIZ.p1 = parcel.readString();
            builder.LIZ.g1 = parcel.readString();
            builder.LIZ.M = parcel.readLong();
            EnterRelationParams enterRelationParams33 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z21 = true;
            } else {
                z21 = false;
            }
            enterRelationParams33.C1 = z21;
            EnterRelationParams enterRelationParams34 = builder.LIZ;
            if (parcel.readInt() == 1) {
                z22 = true;
            }
            enterRelationParams34.T2 = z22;
            return builder.LIZ;
        }
    };

    /* loaded from: classes6.dex */
    public interface GroupTypeFilter extends Serializable {
        boolean isCurrentTypeSupport(String str);

        boolean isSupportGroupCategory(String str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public EnterRelationParams() {
        this.a = new ListParams.Builder().build();
        this.d = -1;
        this.g = true;
        this.s = true;
        this.z = -1;
        this.K = CollectionsKt__CollectionsKt.emptyList();
        this.L = "";
        this.M = -1L;
        this.N = -1;
        this.f10892O = 10;
        this.Q = -1;
        this.f10894Y = -1;
        this.H0 = new Bundle();
        this.L0 = -2;
        this.b1 = "";
        this.v1 = "";
        this.P1 = -1;
        this.V1 = true;
    }

    @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
    public static final class Builder {
        public final EnterRelationParams LIZ;

        @Deprecated(message = "新面板能力：见panelDismissListener,数据更全")
        public final Builder setCallback(Callback<RelationPanelData> callback) {
            this.LIZ.U = callback;
            return this;
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final Builder setEnterMethod(String str) {
            this.LIZ.E = str;
            return this;
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final Builder setGroupTypeFilter(GroupTypeFilter groupTypeFilter) {
            this.LIZ.y1 = groupTypeFilter;
            return this;
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final Builder setOnlyShowMyOwnGroups(boolean z) {
            this.LIZ.x1 = z;
            return this;
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final Builder setUseNewDialogStyle(boolean z) {
            this.LIZ.f10891J = z;
            return this;
        }

        public Builder(int i) {
            this.LIZ = new EnterRelationParams(i);
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.LIZ.H0.putAll(bundle);
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final void LIZLLL(Bundle extraParams) {
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            EnterRelationParams enterRelationParams = this.LIZ;
            enterRelationParams.getClass();
            enterRelationParams.H0 = extraParams;
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final void LIZJ(Object obj, String str) {
            EnterRelationParams enterRelationParams = this.LIZ;
            if (enterRelationParams.f10893X == null) {
                enterRelationParams.f10893X = new Bundle();
            }
            if (obj instanceof String) {
                Bundle bundle = this.LIZ.f10893X;
                Intrinsics.checkNotNull(bundle);
                bundle.putString(str, (String) obj);
            } else {
                if (!(obj instanceof Integer)) {
                    return;
                }
                Bundle bundle2 = this.LIZ.f10893X;
                Intrinsics.checkNotNull(bundle2);
                bundle2.putInt(str, ((Integer) obj).intValue());
            }
        }

        @Deprecated(message = "Use new ContactSelectFragment with BuilderV2")
        public final void LIZIZ(Object obj, String str) {
            if (obj instanceof String) {
                this.LIZ.H0.putString(str, (String) obj);
                return;
            }
            if (obj instanceof Integer) {
                this.LIZ.H0.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                this.LIZ.H0.putLong(str, ((Long) obj).longValue());
            } else {
                if (!(obj instanceof Boolean)) {
                    return;
                }
                this.LIZ.H0.putBoolean(str, ((Boolean) obj).booleanValue());
            }
        }
    }

    public EnterRelationParams(int i) {
        this.a = new ListParams.Builder().build();
        this.d = -1;
        this.g = true;
        this.s = true;
        this.z = -1;
        this.K = CollectionsKt__CollectionsKt.emptyList();
        this.L = "";
        this.M = -1L;
        this.N = -1;
        this.f10892O = 10;
        this.Q = -1;
        this.f10894Y = -1;
        this.H0 = new Bundle();
        this.L0 = -2;
        this.b1 = "";
        this.v1 = "";
        this.P1 = -1;
        this.V1 = true;
        this.d = i;
    }

    public static final class Companion {
        @Deprecated(message = "use builderV2 for ContactSelectFragment")
        @JvmStatic
        public static Builder LIZ(int i, String str) {
            Builder builder = new Builder(i);
            builder.LIZ.e = str;
            return builder;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.i ? 1 : 0);
        dest.writeSerializable(this.j);
        dest.writeParcelable(this.l, i);
        dest.writeInt(this.k ? 1 : 0);
        dest.writeInt(this.f10895m ? 1 : 0);
        dest.writeInt(this.d);
        dest.writeString(this.e);
        dest.writeInt(this.f ? 1 : 0);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeParcelable(this.b, i);
        dest.writeList(this.h);
        dest.writeInt(this.o ? 1 : 0);
        dest.writeSerializable(this.n);
        dest.writeInt(this.u ? 1 : 0);
        dest.writeInt(this.p ? 1 : 0);
        dest.writeInt(this.r ? 1 : 0);
        dest.writeInt(this.s ? 1 : 0);
        dest.writeInt(this.f10896t ? 1 : 0);
        dest.writeSerializable(this.v);
        dest.writeSerializable(this.w);
        dest.writeSerializable(this.x);
        dest.writeInt(this.y ? 1 : 0);
        dest.writeInt(this.z);
        dest.writeString(this.A);
        dest.writeInt(this.C);
        dest.writeInt(this.D);
        dest.writeString(this.E);
        dest.writeString(this.F);
        dest.writeLong(this.H);
        dest.writeInt(this.I ? 1 : 0);
        dest.writeInt(this.f10891J ? 1 : 0);
        dest.writeInt(this.f10892O);
        dest.writeInt(this.P);
        dest.writeInt(this.Q);
        dest.writeInt(this.R ? 1 : 0);
        dest.writeInt(this.S);
        dest.writeInt(this.T);
        dest.writeBundle(this.f10893X);
        dest.writeInt(this.f10894Y);
        dest.writeInt(this.L0);
        dest.writeInt(this.P0 ? 1 : 0);
        Long l = this.B;
        if (l != null) {
            Intrinsics.checkNotNull(l);
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        dest.writeLong(jLongValue);
        dest.writeBundle(this.H0);
        dest.writeInt(this.P1);
        dest.writeInt(this.u1 ? 1 : 0);
        dest.writeInt(this.V1 ? 1 : 0);
        dest.writeSerializable(this.T1);
        dest.writeInt(this.b2);
        dest.writeInt(this.u2);
        dest.writeString(this.v2);
        dest.writeInt(this.x2);
        dest.writeSerializable(this.g2);
        dest.writeSerializable(this.p2);
        dest.writeString(this.y2);
        dest.writeString(this.G2);
        dest.writeSerializable(this.y1);
        dest.writeInt(this.P2 ? 1 : 0);
        dest.writeString(this.H2);
        dest.writeString(this.G);
        dest.writeInt(this.q ? 1 : 0);
        dest.writeString(this.C2);
        dest.writeString(this.p1);
        dest.writeString(this.g1);
        dest.writeLong(this.M);
        dest.writeInt(this.C1 ? 1 : 0);
        dest.writeInt(this.T2 ? 1 : 0);
    }
}
