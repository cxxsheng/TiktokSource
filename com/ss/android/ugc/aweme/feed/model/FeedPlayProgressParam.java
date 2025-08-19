package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPlayProgressParam extends FeedPlayBaseParam {
    public String aid;
    public long duration;
    public boolean isAd;
    public IBaseListFragmentPanel listFragmentPanel;
    public long position;
    public float progress;
    public String secAuthorUid;

    public final String LIZJ() {
        return this.aid;
    }

    public final long LIZLLL() {
        return this.duration;
    }

    public final long LJ() {
        return this.position;
    }

    public final float LJFF() {
        return this.progress;
    }

    public final boolean LJI() {
        return this.isAd;
    }

    public final IBaseListFragmentPanel getListFragmentPanel() {
        return this.listFragmentPanel;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPlayProgressParam(progress=");
        sb.append(this.progress);
        sb.append(", aid=");
        sb.append(this.aid);
        sb.append(", secAuthorUid='");
        sb.append(this.secAuthorUid);
        sb.append("', duration=");
        sb.append(this.duration);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJII(boolean z) {
        this.isAd = z;
    }

    public final void LJIIIIZZ(String str) {
        this.aid = str;
    }

    public final void LJIIIZ(long j) {
        this.duration = j;
    }

    public final void LJIIJ(long j) {
        this.position = j;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secAuthorUid = str;
    }

    public FeedPlayProgressParam(float f, IBaseListFragmentPanel listFragmentPanel) {
        Intrinsics.checkNotNullParameter(listFragmentPanel, "listFragmentPanel");
        this.progress = f;
        this.listFragmentPanel = listFragmentPanel;
        this.secAuthorUid = "";
    }
}
