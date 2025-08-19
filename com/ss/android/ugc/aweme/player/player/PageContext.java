package com.ss.android.ugc.aweme.player.player;

import X.C2191591AjC;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.MiniLunaInteractParams;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PageContext implements Parcelable {
    public static final C2191591AjC CREATOR = new C2191591AjC();
    public String a;
    public final MDPageKey b;
    public MobParam c;
    public PageParam d;
    public DiversionEntranceParam e;
    public final MiniLunaPageParams f;
    public MiniLunaPageParams g;
    public MiniLunaInteractParams h;
    public AggregatedParams i;
    public MobParam j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageContext)) {
            return false;
        }
        PageContext pageContext = (PageContext) obj;
        return Intrinsics.areEqual(this.a, pageContext.a) && Intrinsics.areEqual(this.b, pageContext.b);
    }

    public final int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageContext(pageName=");
        sb.append(this.a);
        sb.append(", pageKey=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PageContext(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        MDPageKey mDPageKey = (MDPageKey) parcel.readParcelable(MDPageKey.class.getClassLoader());
        this(mDPageKey == null ? new MDPageKey("") : mDPageKey, string);
        this.c = (MobParam) parcel.readParcelable(MobParam.class.getClassLoader());
        this.d = (PageParam) parcel.readParcelable(PageParam.class.getClassLoader());
        this.e = (DiversionEntranceParam) parcel.readParcelable(DiversionEntranceParam.class.getClassLoader());
        this.f = (MiniLunaPageParams) parcel.readParcelable(MiniLunaPageParams.class.getClassLoader());
        this.g = (MiniLunaPageParams) parcel.readParcelable(MiniLunaPageParams.class.getClassLoader());
        this.j = (MobParam) parcel.readParcelable(MobParam.class.getClassLoader());
        this.h = (MiniLunaInteractParams) parcel.readParcelable(MiniLunaInteractParams.class.getClassLoader());
        this.i = (AggregatedParams) parcel.readParcelable(AggregatedParams.class.getClassLoader());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageContext(MDPageKey pageKey, String str) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.a = str;
        this.b = pageKey;
        this.c = new MobParam();
        this.d = new PageParam();
        boolean z = false;
        this.e = new DiversionEntranceParam(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 4095);
        this.f = new MiniLunaPageParams();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
        parcel.writeParcelable(this.d, i);
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f, i);
        parcel.writeParcelable(this.g, i);
        parcel.writeParcelable(this.j, i);
        parcel.writeParcelable(this.h, i);
        parcel.writeParcelable(this.i, i);
    }
}
