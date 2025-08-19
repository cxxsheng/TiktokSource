package com.ss.android.ugc.aweme.shortvideo;

import X.C410370FwG;
import X.C701490RWu;
import X.InterfaceC699050RNk;
import Y.AObjectS110S0000000_16;
import Y.AObjectS307S0100000_16;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.GameDuetResource;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class CameraComponentModel implements Parcelable {
    public static final Parcelable.Creator<CameraComponentModel> CREATOR = new Parcelable.Creator<CameraComponentModel>() { // from class: X.0RNj
        @Override // android.os.Parcelable.Creator
        public final CameraComponentModel[] newArray(int i) {
            return new CameraComponentModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CameraComponentModel createFromParcel(Parcel parcel) {
            return new CameraComponentModel(parcel);
        }
    };
    public GameDuetResource A;
    public ExtractFramesModel B;
    public RetakeVideoContext C;
    public String D;
    public boolean E;
    public float F;
    public boolean G;
    public final int H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public final int f12344J;
    public Map<String, Object> K;
    public boolean L;
    public final boolean M;
    public RecordContext N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12345O;
    public final InterfaceC699050RNk P;
    public final int a;
    public long b;
    public long c;
    public int d;
    public int e;
    public int f;
    public ShortVideoSegments g;
    public final ShortVideoSegments h;
    public long i;
    public Workspace j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f12346m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ClientCherEffectParam r;
    public DuetContext s;

    /* renamed from: t, reason: collision with root package name */
    public int f12347t;
    public BackgroundVideo u;
    public final boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final ShortVideoSegments LIZIZ() {
        if (this.k) {
            return this.h;
        }
        return this.g;
    }

    public final long LIZJ() {
        if (this.k) {
            return this.l;
        }
        return this.i;
    }

    public final long LIZLLL() {
        if (this.k) {
            return this.f12346m;
        }
        return this.b;
    }

    public final String getMusicPath() {
        if (LJFF()) {
            return this.j.getMusicPath();
        }
        return null;
    }

    public final boolean LJFF() {
        Workspace workspace = this.j;
        if (workspace != null && workspace.getMusicPath() != null && !LJII()) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (!TextUtils.isEmpty(this.s.c) && !TextUtils.isEmpty(this.s.d)) {
            return true;
        }
        return false;
    }

    public final boolean isMuted() {
        InterfaceC699050RNk interfaceC699050RNk = this.P;
        if (interfaceC699050RNk != null && interfaceC699050RNk.LIZ() && !this.o) {
            return false;
        }
        return this.n;
    }

    public final ShortVideoSegments LIZ() {
        int i;
        if (this.k && !C410370FwG.LIZ(this.h)) {
            ShortVideoSegments shortVideoSegments = new ShortVideoSegments(this.g);
            RetakeVideoContext retakeVideoContext = this.C;
            if (retakeVideoContext != null && retakeVideoContext.c < shortVideoSegments.size() && (i = this.C.c) >= 0) {
                shortVideoSegments.remove(i);
                shortVideoSegments.addAll(this.C.c, this.h);
            }
            return shortVideoSegments;
        }
        return this.g;
    }

    public CameraComponentModel() {
        this.g = new ShortVideoSegments();
        this.h = new ShortVideoSegments();
        this.i = 0L;
        this.l = 0L;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.s = new DuetContext();
        this.w = true;
        this.x = true;
        this.z = 0;
        this.F = -1.0f;
        this.f12344J = 0;
        this.L = false;
        this.M = false;
        this.N = new RecordContext();
        this.f12345O = false;
        this.P = null;
        this.a = 0;
    }

    public final long LJ() {
        if (this.k) {
            return this.C.b + this.f12347t;
        }
        if (C701490RWu.LIZ(this.g, new AObjectS110S0000000_16(2))) {
            AtomicLong atomicLong = new AtomicLong(0L);
            ShortVideoSegments shortVideoSegments = this.g;
            AObjectS307S0100000_16 aObjectS307S0100000_16 = new AObjectS307S0100000_16(atomicLong, 4);
            Intrinsics.checkNotNullParameter(shortVideoSegments, "<this>");
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LJFF()) {
                synchronized (shortVideoSegments) {
                    try {
                        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            TimeSpeedModelExtension next = it.next();
                            Intrinsics.checkNotNull(next);
                            aObjectS307S0100000_16.invoke(next);
                        }
                        InlineMarker.finallyStart(1);
                    } catch (Throwable th) {
                        InlineMarker.finallyStart(1);
                        InlineMarker.finallyEnd(1);
                        throw th;
                    }
                }
                InlineMarker.finallyEnd(1);
            } else {
                Iterator<TimeSpeedModelExtension> it2 = shortVideoSegments.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    TimeSpeedModelExtension next2 = it2.next();
                    Intrinsics.checkNotNull(next2);
                    aObjectS307S0100000_16.invoke(next2);
                }
            }
            return atomicLong.get() + this.f12347t;
        }
        return this.f12347t;
    }

    public static ArrayList<TimeSpeedModelExtension> LJI(String str) {
        ArrayList arrayList = (ArrayList) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), str, new TypeToken<ArrayList<JsonObject>>() { // from class: X.0FyS
        }.getType());
        ArrayList<TimeSpeedModelExtension> arrayList2 = new ArrayList<>(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(TimeSpeedModelExtension.fromJson(CukaieManifest.LJ(), (JsonObject) it.next()));
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0108 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CameraComponentModel(android.os.Parcel r24) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.CameraComponentModel.<init>(android.os.Parcel):void");
    }

    public CameraComponentModel(int i, InterfaceC699050RNk interfaceC699050RNk) {
        this.g = new ShortVideoSegments();
        this.h = new ShortVideoSegments();
        this.i = 0L;
        this.l = 0L;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.s = new DuetContext();
        this.w = true;
        this.x = true;
        this.z = 0;
        this.F = -1.0f;
        this.f12344J = 0;
        this.L = false;
        this.M = false;
        this.N = new RecordContext();
        this.f12345O = false;
        this.P = null;
        this.a = i;
        this.P = interfaceC699050RNk;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeLong(this.b);
        parcel.writeString(this.D);
        parcel.writeInt(this.f12347t);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeParcelable(this.j, i);
        parcel.writeString(C701490RWu.LIZIZ(this.g));
        parcel.writeLong(this.i);
        parcel.writeInt(this.f);
        parcel.writeInt(this.G ? 1 : 0);
        parcel.writeInt(this.H);
        parcel.writeString(this.I);
        parcel.writeInt(this.f12344J);
        parcel.writeParcelable(this.s, i);
        parcel.writeParcelable(this.N, i);
        parcel.writeByte(this.w ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.y);
        parcel.writeParcelable(this.A, i);
        parcel.writeSerializable(this.B);
        parcel.writeParcelable(this.r, i);
        parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.F);
        parcel.writeByte(this.v ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.M ? 1 : 0);
    }
}
