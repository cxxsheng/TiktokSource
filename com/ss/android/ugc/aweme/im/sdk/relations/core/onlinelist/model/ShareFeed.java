package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import O.O;
import X.C445510HSg;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes19.dex */
public final class ShareFeed implements Parcelable {
    public static final Parcelable.Creator<ShareFeed> CREATOR = new C445510HSg(ShareFeed.class);

    @SerializedName("schema")
    public final String a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }

    public ShareFeed() {
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final String LIZ() {
        String str = this.a;
        String queryParameter = null;
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("room_id");
                return queryParameter;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.onl2.mo.sha156", "groid", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ(O.C("fail : ", e.getMessage(), ", schema: ", this.a));
        }
        return queryParameter;
    }

    public ShareFeed(Parcel parcel) {
        this.a = parcel.readString();
    }
}
