package com.ss.android.ugc.aweme.session.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SmartVideoModelSession extends SmartVideoModel {
    public static final Parcelable.Creator<SmartVideoModelSession> CREATOR = new Parcelable.Creator<SmartVideoModelSession>() { // from class: X.0TNJ
        @Override // android.os.Parcelable.Creator
        public final SmartVideoModelSession[] newArray(int i) {
            return new SmartVideoModelSession[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SmartVideoModelSession createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new SmartVideoModelSession();
        }
    };

    @Override // com.ss.ugc.aweme.creative.SmartVideoModel, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public SmartVideoModelSession() {
        super(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
    }
}
