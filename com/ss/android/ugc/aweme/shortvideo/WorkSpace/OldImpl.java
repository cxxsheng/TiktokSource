package com.ss.android.ugc.aweme.shortvideo.WorkSpace;

import X.C0GHI;
import X.C1ANL;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.C542850LAq;
import X.C752950TYs;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.property.ABToolsCompileSingleVideoFile;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.OldImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class OldImpl implements WorkspaceImpl, C1ANL {
    public static final Parcelable.Creator<OldImpl> CREATOR = new Parcelable.Creator<OldImpl>() { // from class: X.1FEa
        @Override // android.os.Parcelable.Creator
        public final OldImpl[] newArray(int i) {
            return new OldImpl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OldImpl createFromParcel(Parcel parcel) {
            return new OldImpl(parcel);
        }
    };
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f12366m;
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
    public final File cv() {
        return new File(this.b);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final String getMusicPath() {
        String str = this.g;
        if (str == null) {
            return null;
        }
        return str;
    }

    public OldImpl() {
        this.b = C1FEY.LIZIZ;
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
    public final File KR() {
        if (this.k == null) {
            this.k = C752950TYs.LIZ(M4().getPath());
        }
        return new File(this.k);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File M4() {
        if (TextUtils.isEmpty(this.e)) {
            this.e = C1FEY.LIZJ("-concat-a");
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
        if (TextUtils.isEmpty(this.d)) {
            this.d = C1FEY.LIZJ("-concat-v");
        }
        return new File(this.d);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File vJ() {
        if (FileUtils.LIZJ(this.f12366m)) {
            return new File(this.f12366m);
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
    public final File uf() {
        String str = C1FEY.LJI;
        FileUtils.ensureDirExists(new File(str));
        if (TextUtils.isEmpty(this.q)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(C542850LAq.LJII(".mp4"));
            this.q = StringBuilderCache.release(sb);
        }
        return new File(this.q);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File NR() {
        String name;
        if (ABToolsCompileSingleVideoFile.LIZ()) {
            return Qn();
        }
        if (this.j == null) {
            String concatVideoPath = sv().getPath();
            Intrinsics.checkNotNullParameter(concatVideoPath, "concatVideoPath");
            File file = new File(concatVideoPath);
            if (Intrinsics.areEqual("1_frag_v", file.getName())) {
                name = new File(C1FEY.LIZJ("-concat-v")).getName();
            } else {
                name = file.getName();
            }
            String str = C1FEY.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("synthetise_");
            sb.append(name);
            String path = new File(str, StringBuilderCache.release(sb)).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            this.j = path;
        }
        return new File(this.j);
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
            this.h = new File(C1FEY.LIZ, "mix.wav").getPath();
        }
        File file2 = new File(this.h);
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File Qn() {
        String name;
        if (this.l == null) {
            String concatVideoPath = sv().getPath();
            Intrinsics.checkNotNullParameter(concatVideoPath, "concatVideoPath");
            File file = new File(concatVideoPath);
            if (Intrinsics.areEqual("1_frag_v", file.getName())) {
                name = new File(C1FEY.LIZJ("-concat-v")).getName();
            } else {
                name = file.getName();
            }
            File file2 = new File(C1FEY.LJIILIIL, name);
            File parentFile = file2.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("calculateParallelUploadFile, ");
                sb.append(parentFile.getAbsoluteFile());
                sb.append(" not exists");
                C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                parentFile.mkdirs();
            }
            String path = file2.getPath();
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
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.PROP);
        if (!FileUtils.LIZJ(strLIZIZ)) {
            FileUtils.LJII(strLIZIZ, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append(C542850LAq.LJII("-diy.mp3"));
        this.n = StringBuilderCache.release(sb);
        return new File(this.n);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File MO(String str) {
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.PROP);
        if (!FileUtils.LIZJ(strLIZIZ)) {
            FileUtils.LJII(strLIZIZ, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append(C542850LAq.LJII("-diy.mp4"));
        this.f12366m = StringBuilderCache.release(sb);
        return new File(this.f12366m);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File WT(String str) {
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.BACKGROUND_VIDEO);
        if (!FileUtils.LIZJ(strLIZIZ)) {
            FileUtils.LJII(strLIZIZ, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append(C542850LAq.LJII("-bgv-a"));
        this.p = StringBuilderCache.release(sb);
        return new File(this.p);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.WorkSpace.WorkspaceImpl
    public final File oK(String str) {
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.BACKGROUND_VIDEO);
        if (!FileUtils.LIZJ(strLIZIZ)) {
            FileUtils.LJII(strLIZIZ, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append(C542850LAq.LJII("-bgv-v"));
        this.o = StringBuilderCache.release(sb);
        return new File(this.o);
    }

    public OldImpl(Parcel parcel) {
        this.b = C1FEY.LIZIZ;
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
