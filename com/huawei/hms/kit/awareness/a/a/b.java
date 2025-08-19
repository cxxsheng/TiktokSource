package com.huawei.hms.kit.awareness.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.status.BeaconStatus;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes43.dex */
public class b extends BeaconStatus.Filter {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: com.huawei.hms.kit.awareness.a.a.b.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    };
    public final String d;
    public final String e;
    public byte[] f;

    public b(Parcel parcel) {
        String string = parcel.readString();
        this.d = string == null ? "" : string;
        String string2 = parcel.readString();
        this.e = string2 != null ? string2 : "";
        byte[] bArrCreateByteArray = parcel.createByteArray();
        this.f = bArrCreateByteArray == null ? new byte[0] : bArrCreateByteArray;
    }

    public b(b bVar) {
        this(bVar.d, bVar.e, bVar.f);
    }

    public b(String str) {
        this.d = "__BEACON__ID__";
        this.e = "!@#$%^&*()__!@#$%^&*()__!@#$%^&*()";
        this.f = str.getBytes(StandardCharsets.UTF_8);
    }

    public b(String str, String str2) {
        this.d = str;
        this.e = str2;
        this.f = new byte[0];
    }

    public b(String str, String str2, byte[] bArr) {
        this.d = str;
        this.e = str2;
        if (bArr != null) {
            this.f = Arrays.copyOf(bArr, bArr.length);
        }
    }

    public static b a(b bVar) {
        return bVar.g() ? new b(bVar.f()) : new b(bVar.a(), bVar.b(), com.huawei.hms.kit.awareness.barrier.internal.f.a.a(bVar.c()));
    }

    private boolean h() {
        return !com.huawei.hms.kit.awareness.barrier.internal.f.c.a(a()) && !com.huawei.hms.kit.awareness.barrier.internal.f.c.a(b()) && a().length() <= 64 && b().length() <= 32 && c().length <= 1024;
    }

    private boolean i() {
        return "__BEACON__ID__".equals(a()) && "!@#$%^&*()__!@#$%^&*()__!@#$%^&*()".equals(b()) && !com.huawei.hms.kit.awareness.barrier.internal.f.c.a(c()) && c().length <= 1024;
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public byte[] c() {
        return (byte[]) this.f.clone();
    }

    public boolean d() {
        return h() || i();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        boolean z = true;
        if (g()) {
            return true;
        }
        byte[] bArrA = com.huawei.hms.kit.awareness.barrier.internal.f.a.a(this.f);
        if (bArrA == null) {
            z = false;
            bArrA = this.f;
        }
        this.f = bArrA;
        return z;
    }

    public String f() {
        return g() ? new String(this.f, StandardCharsets.UTF_8) : "";
    }

    public boolean g() {
        return this.e.length() > 32;
    }

    public String toString() {
        if (g()) {
            return new String(this.f, StandardCharsets.UTF_8);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append("#");
        sb.append(this.e);
        sb.append("#");
        sb.append(new String(this.f, StandardCharsets.UTF_8));
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeByteArray(this.f);
    }
}
