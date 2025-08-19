package com.ss.android.ugc.aweme.teen.creation.base.space;

import X.C1ANL;
import X.C1FEX;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl;
import com.ss.android.ugc.aweme.teen.creation.base.space.OldImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class OldImpl implements WorkspaceImpl, C1ANL {
    public static final Parcelable.Creator<OldImpl> CREATOR = new Parcelable.Creator<OldImpl>() { // from class: X.1FEW
        @Override // android.os.Parcelable.Creator
        public final OldImpl[] newArray(int i) {
            return new OldImpl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OldImpl createFromParcel(Parcel parcel) {
            return new OldImpl(parcel);
        }
    };
    public final int a;
    public String b;
    public final String c;
    public String d;
    public String e;
    public final String f;
    public String g;
    public String h;
    public String i;
    public final String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f12943m;
    public String n;
    public String o;
    public String p;
    public String q;

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final void E8() {
        this.q = null;
    }

    @Override // X.C1ANL
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final void V3() {
        this.g = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final String getMusicPath() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File NR() {
        return Qn();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File cv() {
        return new File(this.b);
    }

    public OldImpl() {
        this.b = C1FEX.LIZJ;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "OldImpl_<init>_uiHandler");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File JH() {
        if (FileUtils.LIZJ(this.p)) {
            return new File(this.p);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File KP() {
        if (FileUtils.LIZJ(this.n)) {
            return new File(this.n);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File M4() {
        if (this.e == null) {
            this.e = C1FEX.LIZ("-concat-a");
        }
        return new File(this.e);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final void Oo() {
        if (!TextUtils.isEmpty(this.q)) {
            FileUtils.LJIJI(this.q);
            this.q = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final void Wh() {
        if (cv().exists()) {
            FileUtils.LJIIZILJ(cv());
        }
        O8();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File sv() {
        if (this.d == null) {
            this.d = C1FEX.LIZ("-concat-v");
        }
        return new File(this.d);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File uf() {
        if (TextUtils.isEmpty(this.q)) {
            this.q = C1FEX.LIZ("-dynamic.mp4");
        }
        return new File(this.q);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File vJ() {
        if (FileUtils.LIZJ(this.f12943m)) {
            return new File(this.f12943m);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File wG() {
        if (FileUtils.LIZJ(this.o)) {
            return new File(this.o);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File yw() {
        if (this.a == 0) {
            return new File(this.b, "data.txt");
        }
        return new File(this.c, "data.txt");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File KR() {
        if (this.k == null) {
            String concatAudioPath = M4().getPath();
            Intrinsics.checkNotNullParameter(concatAudioPath, "concatAudioPath");
            String path = new File(C1FEX.LJ, new File(concatAudioPath).getName()).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            this.k = path;
        }
        return new File(this.k);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final void O8() {
        if (this.i == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.g);
            sb.append(".wav");
            this.i = new File(StringBuilderCache.release(sb)).getPath();
        }
        File file = new File(this.i);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        if (this.h == null) {
            this.h = new File(C1FEX.LIZIZ, "mix.wav").getPath();
        }
        File file2 = new File(this.h);
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File Qn() {
        if (this.l == null) {
            String concatVideoPath = sv().getPath();
            Intrinsics.checkNotNullParameter(concatVideoPath, "concatVideoPath");
            File file = new File(C1FEX.LJI, new File(concatVideoPath).getName());
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            this.l = path;
        }
        return new File(this.l);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final void Jg(String str) {
        this.b = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final void xm(String str) {
        this.g = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File BR(String str) {
        String str2 = C1FEX.LJFF;
        if (!FileUtils.LIZJ(str2)) {
            FileUtils.LJII(str2, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(C1FEX.LIZIZ("-diy.mp3"));
        this.n = StringBuilderCache.release(sb);
        return new File(this.n);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File MO(String str) {
        String str2 = C1FEX.LJFF;
        if (!FileUtils.LIZJ(str2)) {
            FileUtils.LJII(str2, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(C1FEX.LIZIZ("-diy.mp4"));
        this.f12943m = StringBuilderCache.release(sb);
        return new File(this.f12943m);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File WT(String str) {
        String str2 = C1FEX.LIZLLL;
        if (!FileUtils.LIZJ(str2)) {
            FileUtils.LJII(str2, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(C1FEX.LIZIZ("-bgv-a"));
        this.p = StringBuilderCache.release(sb);
        return new File(this.p);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File oK(String str) {
        String str2 = C1FEX.LIZLLL;
        if (!FileUtils.LIZJ(str2)) {
            FileUtils.LJII(str2, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(C1FEX.LIZIZ("-bgv-v"));
        this.o = StringBuilderCache.release(sb);
        return new File(this.o);
    }

    public OldImpl(Parcel parcel) {
        this.b = C1FEX.LIZJ;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "OldImpl_<init>_uiHandler");
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.i = parcel.readString();
        this.h = parcel.readString();
        this.j = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.i);
        parcel.writeString(this.h);
        parcel.writeString(this.j);
    }
}
