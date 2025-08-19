package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.R;

/* loaded from: classes18.dex */
public final class MulItemData {
    public int descriptionResId;
    public int guideBubbleResId = R.string.__res_0x7f1109ce;
    public long guideExpireAt;
    public boolean hasGuideBubble;
    public boolean hasGuidePoint;
    public Integer iconColor;
    public int iconResId;
    public boolean isGuideByUid;
    public int titleResId;

    public final void LJIIJJI() {
        this.isGuideByUid = true;
    }

    public final void LJIIL() {
        this.hasGuideBubble = true;
    }

    public final int LIZ() {
        return this.descriptionResId;
    }

    public final int LIZIZ() {
        return this.guideBubbleResId;
    }

    public final boolean LIZJ() {
        return this.hasGuideBubble;
    }

    public final boolean LIZLLL() {
        return this.hasGuidePoint;
    }

    public final Integer LJ() {
        return this.iconColor;
    }

    public final int LJFF() {
        return this.iconResId;
    }

    public final int LJI() {
        return this.titleResId;
    }

    public final boolean LJII() {
        return this.isGuideByUid;
    }

    public final boolean LJIIIIZZ() {
        if (this.guideExpireAt != 0 && System.currentTimeMillis() > this.guideExpireAt * 1000) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ(int i) {
        this.descriptionResId = i;
    }

    public final void LJIIJ(int i) {
        this.guideBubbleResId = i;
    }

    public final void LJIILIIL(boolean z) {
        this.hasGuidePoint = z;
    }

    public final void LJIILJJIL(Integer num) {
        this.iconColor = num;
    }

    public final void LJIILL(int i) {
        this.iconResId = i;
    }

    public final void LJIILLIIL(int i) {
        this.titleResId = i;
    }
}
