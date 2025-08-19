package com.ss.android.ugc.aweme.album.model;

import X.C673880QOp;
import X.C674180QPt;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumOriginModeChoice;
import com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition;
import com.ss.android.ugc.aweme.album.AlbumTimeConstraint;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.NoteAlbumModel;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.com.ss.android.ugc.aweme.mediachoose.helper.EditMediaModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AvAlbumModel implements Parcelable {
    public static final C674180QPt CREATOR = new Parcelable.Creator<AvAlbumModel>() { // from class: X.0QPt
        @Override // android.os.Parcelable.Creator
        public final AvAlbumModel[] newArray(int i) {
            return new AvAlbumModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AvAlbumModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AvAlbumModel(parcel);
        }
    };
    public String A;
    public String A4;
    public int B;
    public boolean B4;
    public String C;
    public long C1;
    public boolean C2;
    public float C3;
    public String C4;
    public int D;
    public String D4;
    public String E;
    public String E4;
    public String F;
    public boolean F4;
    public String G;
    public Boolean G2;
    public float G3;
    public int G4;
    public boolean H;
    public String H0;
    public EffectSdkExtra H1;
    public Boolean H2;
    public String H3;
    public int H4;
    public String I;
    public int I4;

    /* renamed from: J, reason: collision with root package name */
    public String f8565J;
    public int J4;
    public String K;
    public String K4;
    public int L;
    public int L0;
    public String L1;
    public String L4;
    public int M;
    public String M4;
    public int N;
    public int N4;

    /* renamed from: O, reason: collision with root package name */
    public int f8566O;
    public ShootPlaylistAnchorConfig O4;
    public final int P;
    public int P0;
    public boolean P1;
    public boolean P2;
    public String P3;
    public int P4;
    public int Q;
    public boolean Q4;
    public String R;
    public AICreationModel R4;
    public int S;
    public String S4;
    public double T;
    public String T1;
    public boolean T2;
    public String T4;
    public double U;
    public String U4;
    public int V;
    public String V0;
    public boolean V1;
    public int V2;
    public AlbumSmartVideoBanCondition V3;
    public AICreationLoraMobParams V4;
    public int W;
    public NoteAlbumModel W4;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8567X;
    public RecordInspireModel X4;

    /* renamed from: Y, reason: collision with root package name */
    public int f8568Y;
    public boolean Y4;
    public float Z;
    public PixelPlasticModel Z4;
    public final int a;
    public CKGenericTemplateModel a5;
    public ShortVideoContext b;
    public long b1;
    public String b2;
    public String b4;
    public List<PixelRequireMaterial> b5;
    public String c;
    public boolean c5;
    public String d;
    public AlbumComposerFlow d5;
    public String e;
    public String e5;
    public String f;
    public AlbumRecommendModel f5;
    public String g;
    public String g1;
    public int g2;
    public AlbumSearchTagModel g5;
    public String h;
    public Boolean h5;
    public String i;
    public String i5;
    public String j;
    public int j5;
    public boolean k;
    public String k4;
    public int k5;
    public boolean l;
    public String l4;
    public String l5;

    /* renamed from: m, reason: collision with root package name */
    public final List<TarotProcessorScene> f8569m;
    public String m4;
    public final List<TarotProcessorScene> n;
    public int n4;
    public String o;
    public float o3;
    public String o4;
    public String p;
    public String p1;
    public ArrayList<String> p2;
    public String p4;
    public int q;
    public long q4;
    public boolean r;
    public int r4;
    public boolean s;
    public String s4;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8570t;
    public Anchor t4;
    public boolean u;
    public float u1;
    public ArrayList<EditMediaModel> u2;
    public String u4;
    public boolean v;
    public int v1;
    public boolean v2;
    public boolean v4;
    public boolean w;
    public String w4;
    public boolean x;
    public long x1;
    public boolean x2;
    public String x4;
    public boolean y;
    public long y1;
    public String y2;
    public String y4;
    public String z;
    public AlbumTimeConstraint z4;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public AvAlbumModel() {
        this(-1);
    }

    public AvAlbumModel(int i) {
        this.a = i;
        this.f8569m = new ArrayList();
        this.n = new ArrayList();
        this.o = "upload_entrance";
        this.p = "album";
        this.q = -1;
        this.C = "";
        this.E = "general_mode";
        this.F = "";
        this.G = "";
        this.M = 35;
        this.N = -1;
        this.f8566O = -1;
        this.P = -1;
        this.Q = 100;
        this.S = 3;
        this.V = -1;
        this.W = -1;
        this.f8568Y = 3145728;
        this.Z = AlbumImageRatio.INSTANCE.getRatioValue();
        this.b1 = -1L;
        this.u1 = -1.0f;
        this.v1 = AlbumOriginModeChoice.CHOICE_DEFAULT.getValue();
        String str = ShortVideoConfig.LJJIIZI;
        this.x1 = 0L;
        this.y1 = 3600000L;
        this.C1 = -1L;
        this.b2 = "";
        this.g2 = AlbumItemIconMode.MODE_ICON_NUMBER.getValue();
        this.x2 = true;
        this.C2 = true;
        this.V2 = 4;
        this.o3 = -1.0f;
        this.C3 = -1.0f;
        this.G3 = -1.0f;
        this.V3 = AlbumSmartVideoBanCondition.NORMAL;
        this.k4 = "";
        this.m4 = "mv_list";
        this.o4 = "";
        this.p4 = "";
        this.s4 = "";
        this.B4 = true;
        this.h5 = Boolean.TRUE;
        this.j5 = -1;
        this.k5 = -1;
    }

    public AvAlbumModel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        AlbumTimeConstraint albumTimeConstraint;
        boolean z15;
        boolean z16;
        RecordInspireModel recordInspireModel;
        boolean z17;
        this(parcel.readInt());
        this.b = (ShortVideoContext) parcel.readParcelable(ShortVideoContext.class.getClassLoader());
        this.c = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.q = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.s = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f8570t = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.u = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.v = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.w = z6;
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.f8566O = parcel.readInt();
        this.P = parcel.readInt();
        this.Q = parcel.readInt();
        this.V = parcel.readInt();
        this.W = parcel.readInt();
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f8567X = z7;
        this.f8568Y = parcel.readInt();
        this.Z = parcel.readFloat();
        this.H0 = parcel.readString();
        this.L0 = parcel.readInt();
        this.P0 = parcel.readInt();
        this.V0 = parcel.readString();
        this.p1 = parcel.readString();
        this.v1 = parcel.readInt();
        this.x1 = parcel.readLong();
        this.y1 = parcel.readLong();
        this.C1 = parcel.readLong();
        this.H1 = (EffectSdkExtra) parcel.readParcelable(EffectSdkExtra.class.getClassLoader());
        this.L1 = parcel.readString();
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.P1 = z8;
        this.T1 = parcel.readString();
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.V1 = z9;
        String string = parcel.readString();
        this.b2 = string == null ? "" : string;
        this.g2 = parcel.readInt();
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.x2 = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.C2 = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.P2 = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.T2 = z13;
        this.V2 = parcel.readInt();
        this.P3 = parcel.readString();
        this.y2 = parcel.readString();
        this.b1 = parcel.readLong();
        this.g1 = parcel.readString();
        this.o3 = parcel.readFloat();
        this.C3 = parcel.readFloat();
        this.G3 = parcel.readFloat();
        this.B = parcel.readInt();
        String string2 = parcel.readString();
        this.C = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.F = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.G = string4 == null ? "" : string4;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.H = z14;
        this.I = parcel.readString();
        this.D = parcel.readInt();
        String string5 = parcel.readString();
        this.E = string5 == null ? "" : string5;
        this.V3 = C673880QOp.LIZ(parcel.readString());
        this.b4 = parcel.readString();
        this.l4 = parcel.readString();
        String string6 = parcel.readString();
        this.m4 = string6 == null ? "" : string6;
        this.n4 = parcel.readInt();
        String string7 = parcel.readString();
        this.o4 = string7 == null ? "" : string7;
        String string8 = parcel.readString();
        this.p4 = string8 == null ? "" : string8;
        this.q4 = parcel.readLong();
        this.r4 = parcel.readInt();
        String string9 = parcel.readString();
        this.s4 = string9 == null ? "" : string9;
        String string10 = parcel.readString();
        this.k4 = string10 == null ? "" : string10;
        this.t4 = (Anchor) parcel.readParcelable(Anchor.class.getClassLoader());
        String string11 = parcel.readString();
        this.C4 = string11 == null ? "" : string11;
        String string12 = parcel.readString();
        this.D4 = string12 == null ? "" : string12;
        String string13 = parcel.readString();
        this.E4 = string13 != null ? string13 : "";
        this.w4 = parcel.readString();
        this.x4 = parcel.readString();
        Serializable serializable = parcel.readSerializable();
        if (serializable instanceof AlbumTimeConstraint) {
            albumTimeConstraint = (AlbumTimeConstraint) serializable;
        } else {
            albumTimeConstraint = null;
        }
        this.z4 = albumTimeConstraint;
        this.A4 = parcel.readString();
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.B4 = z15;
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.F4 = z16;
        this.G4 = parcel.readInt();
        this.H4 = parcel.readInt();
        this.I4 = parcel.readInt();
        this.J4 = parcel.readInt();
        this.O4 = (ShootPlaylistAnchorConfig) parcel.readParcelable(ShootPlaylistAnchorConfig.class.getClassLoader());
        this.L4 = parcel.readString();
        this.M4 = parcel.readString();
        this.N4 = parcel.readInt();
        this.S4 = parcel.readString();
        this.R = parcel.readString();
        this.S = parcel.readInt();
        this.T = parcel.readDouble();
        this.U = parcel.readDouble();
        this.T4 = parcel.readString();
        this.U4 = parcel.readString();
        Parcelable parcelable = parcel.readParcelable(RecordInspireModel.class.getClassLoader());
        if (parcelable instanceof RecordInspireModel) {
            recordInspireModel = (RecordInspireModel) parcelable;
        } else {
            recordInspireModel = null;
        }
        this.X4 = recordInspireModel;
        Parcelable parcelable2 = parcel.readParcelable(AICreationLoraMobParams.class.getClassLoader());
        this.V4 = parcelable2 instanceof AICreationLoraMobParams ? (AICreationLoraMobParams) parcelable2 : null;
        this.u4 = parcel.readString();
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.x = z17;
        this.y = parcel.readByte() != 0;
        this.e5 = parcel.readString();
        this.k5 = parcel.readInt();
        this.i5 = parcel.readString();
        this.j5 = parcel.readInt();
        this.l5 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeString(this.c);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.q);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f8570t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.w ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeInt(this.f8566O);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.V);
        parcel.writeInt(this.W);
        parcel.writeByte(this.f8567X ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f8568Y);
        parcel.writeFloat(this.Z);
        parcel.writeString(this.H0);
        parcel.writeInt(this.L0);
        parcel.writeInt(this.P0);
        parcel.writeString(this.V0);
        parcel.writeString(this.p1);
        parcel.writeInt(this.v1);
        parcel.writeLong(this.x1);
        parcel.writeLong(this.y1);
        parcel.writeLong(this.C1);
        parcel.writeParcelable(this.H1, i);
        parcel.writeString(this.L1);
        parcel.writeByte(this.P1 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.T1);
        parcel.writeByte(this.V1 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.b2);
        parcel.writeInt(this.g2);
        parcel.writeByte(this.x2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.C2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.P2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.T2 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.V2);
        parcel.writeString(this.P3);
        parcel.writeString(this.y2);
        parcel.writeLong(this.b1);
        parcel.writeString(this.g1);
        parcel.writeFloat(this.o3);
        parcel.writeFloat(this.C3);
        parcel.writeFloat(this.G3);
        parcel.writeInt(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.F);
        parcel.writeString(this.G);
        parcel.writeByte(this.H ? (byte) 1 : (byte) 0);
        parcel.writeString(this.I);
        parcel.writeInt(this.D);
        parcel.writeString(this.E);
        parcel.writeString(this.V3.name());
        parcel.writeString(this.b4);
        parcel.writeString(this.l4);
        parcel.writeString(this.m4);
        parcel.writeInt(this.n4);
        parcel.writeString(this.o4);
        parcel.writeString(this.p4);
        parcel.writeLong(this.q4);
        parcel.writeInt(this.r4);
        parcel.writeString(this.s4);
        parcel.writeString(this.k4);
        parcel.writeParcelable(this.t4, i);
        parcel.writeString(this.C4);
        parcel.writeString(this.D4);
        parcel.writeString(this.E4);
        parcel.writeString(this.w4);
        parcel.writeString(this.x4);
        parcel.writeSerializable(this.z4);
        parcel.writeString(this.A4);
        parcel.writeByte(this.B4 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.F4 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.G4);
        parcel.writeInt(this.H4);
        parcel.writeInt(this.I4);
        parcel.writeInt(this.J4);
        parcel.writeParcelable(this.O4, i);
        parcel.writeString(this.L4);
        parcel.writeString(this.M4);
        parcel.writeInt(this.N4);
        parcel.writeString(this.S4);
        parcel.writeString(this.R);
        parcel.writeInt(this.S);
        parcel.writeDouble(this.T);
        parcel.writeDouble(this.U);
        parcel.writeString(this.T4);
        parcel.writeString(this.U4);
        parcel.writeParcelable(this.X4, i);
        parcel.writeParcelable(this.V4, i);
        parcel.writeString(this.u4);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.y ? (byte) 1 : (byte) 0);
        parcel.writeString(this.e5);
        parcel.writeInt(this.k5);
        parcel.writeString(this.i5);
        parcel.writeInt(this.j5);
        parcel.writeString(this.l5);
    }
}
