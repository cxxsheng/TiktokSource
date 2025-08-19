package com.ss.android.ugc.aweme.album.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEUtils;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MyMediaModel extends MediaModel {
    public static final /* synthetic */ int B = 0;
    public AiPortraitModelStruct A;
    public int a;
    public int b;
    public int c;
    public Boolean d;
    public int e;
    public MyMediaModel f;
    public int g;
    public String h;
    public VEUtils.VEVideoFileInfo i;
    public boolean j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8573m;
    public String n;
    public String o;
    public MediaSelectPage p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f8574t;
    public String u;
    public boolean v;
    public String w;
    public LivePhotoExportModel x;
    public LivePhotoMode y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.mediachoose.helper.MediaModel
    public final int hashCode() {
        return LIZIZ().hashCode();
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getId());
        sb.append('_');
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.mediachoose.helper.MediaModel
    public final String getFileLocalUriPath() {
        String fileLocalUriPath = super.getFileLocalUriPath();
        if (fileLocalUriPath == null) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "MyMediaModel getFileLocalUriPath return null");
            return "";
        }
        return fileLocalUriPath;
    }

    public final MyMediaModel LIZJ() {
        MyMediaModel myMediaModel = new MyMediaModel(getId());
        myMediaModel.setFileLocalUriPath(getFileLocalUriPath());
        myMediaModel.setRelativePath(getRelativePath());
        myMediaModel.setFileName(getFileName());
        myMediaModel.setDate(getDate());
        myMediaModel.setType(getType());
        myMediaModel.setDuration(getDuration());
        myMediaModel.setFileSize(getFileSize());
        myMediaModel.setMimeType(getMimeType());
        myMediaModel.setThumbnail(getThumbnail());
        myMediaModel.setWidth(getWidth());
        myMediaModel.setHeight(getHeight());
        myMediaModel.setLatitude(getLatitude());
        myMediaModel.setLongitude(getLongitude());
        myMediaModel.setModify(getModify());
        myMediaModel.v = this.v;
        myMediaModel.a = this.a;
        myMediaModel.e = this.e;
        MyMediaModel myMediaModel2 = this.f;
        if (myMediaModel2 == null) {
            myMediaModel2 = this;
        }
        myMediaModel.f = myMediaModel2;
        myMediaModel.setOrientation(getOrientation());
        myMediaModel.setDateToken(getDateToken());
        myMediaModel.n = this.n;
        myMediaModel.o = this.o;
        myMediaModel.p = this.p;
        myMediaModel.q = this.q;
        myMediaModel.w = this.w;
        myMediaModel.setFps(getFps());
        myMediaModel.setCodec(getCodec());
        myMediaModel.setSubtype(getSubtype());
        myMediaModel.x = this.x;
        myMediaModel.y = this.y;
        return myMediaModel;
    }

    public final String toString() {
        return "MyMediaModel(id=" + getId() + ", fileLocalUriPath=" + getFileLocalUriPath() + ", fileName=" + getFileName() + ", width=" + getWidth() + ", height=" + getHeight() + ", rotateDegree=" + getRotateDegree() + ", orientation=" + getOrientation() + ", type=" + getType() + ", fps=" + getFps() + ", codec=" + getCodec() + ", selectIndex=" + this.b + ", folderName='" + this.o + "', mimeType:" + getMimeType() + ')';
    }

    public final void LIZLLL(LivePhotoMode livePhotoMode) {
        Intrinsics.checkNotNullParameter(livePhotoMode, "<set-?>");
        this.y = livePhotoMode;
    }

    @Override // com.ss.android.ugc.aweme.mediachoose.helper.MediaModel
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MyMediaModel)) {
            return false;
        }
        return TextUtils.equals(LIZIZ(), ((MyMediaModel) obj).LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.mediachoose.helper.MediaModel
    public final void setFileLocalUriPath(String str) {
        if (str == null) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "MyMediaModel setFileLocalUriPath param null");
        }
        super.setFileLocalUriPath(str);
    }

    public MyMediaModel(long j) {
        super(j);
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.e = -1;
        this.h = "";
        this.l = -1;
        this.f8573m = -1;
        this.n = "";
        this.o = "";
        this.r = ProfileManager.VERSION;
        this.s = "";
        this.y = LivePhotoMode.UNKNOWN;
    }
}
