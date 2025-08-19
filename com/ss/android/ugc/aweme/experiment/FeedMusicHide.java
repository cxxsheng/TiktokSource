package com.ss.android.ugc.aweme.experiment;

import X.C02TQ;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class FeedMusicHide {
    public final boolean hideCollection;
    public final boolean hideCover;
    public final boolean hideTitle;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hideTitle), Boolean.valueOf(this.hideCover), Boolean.valueOf(this.hideCollection)};
    }

    public final FeedMusicHide copy(boolean z, boolean z2, boolean z3) {
        return new FeedMusicHide(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedMusicHide) {
            return CheckNpe.checkEqual(((FeedMusicHide) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return FeedMusicHide.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == 827686805) {
            if (str.equals("hideCover")) {
                this.hideCover = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 843206198) {
            if (str.equals("hideTitle")) {
                this.hideTitle = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 1685994880 && str.equals("hideCollection")) {
            this.hideCollection = C02TQ.LIZ(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedMusicHide:%s,%s,%s", getObjects());
    }

    public final boolean getHideCollection() {
        return this.hideCollection;
    }

    public final boolean getHideCover() {
        return this.hideCover;
    }

    public final boolean getHideTitle() {
        return this.hideTitle;
    }

    public FeedMusicHide() {
        this(false, false, false);
    }

    public FeedMusicHide(boolean z, boolean z2, boolean z3) {
        this.hideTitle = z;
        this.hideCover = z2;
        this.hideCollection = z3;
    }
}
