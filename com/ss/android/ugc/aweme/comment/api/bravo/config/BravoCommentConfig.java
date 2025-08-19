package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.C1056210dU0;
import X.InterfaceC1051350dMA;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.ImagePageConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BravoCommentConfig {
    public final CommentListScene LIZ;
    public final long LIZIZ;
    public final TopAreaConfig LIZJ;
    public final CommentListConfig LIZLLL;
    public final BravoInputConfig LJ;
    public final ImagePageConfig LJFF;
    public final InterfaceC1051350dMA LJI;
    public final C1056210dU0 LJII;
    public final CommentColorMode LJIIIIZZ;
    public final CommentCompatConfig LJIIIZ;
    public final transient IHeaderViewDependency LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BravoCommentConfig)) {
            return false;
        }
        BravoCommentConfig bravoCommentConfig = (BravoCommentConfig) obj;
        return this.LIZ == bravoCommentConfig.LIZ && this.LIZIZ == bravoCommentConfig.LIZIZ && Intrinsics.areEqual(this.LIZJ, bravoCommentConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, bravoCommentConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, bravoCommentConfig.LJ) && Intrinsics.areEqual(this.LJFF, bravoCommentConfig.LJFF) && Intrinsics.areEqual(this.LJI, bravoCommentConfig.LJI) && Intrinsics.areEqual(this.LJII, bravoCommentConfig.LJII) && this.LJIIIIZZ == bravoCommentConfig.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, bravoCommentConfig.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, bravoCommentConfig.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        TopAreaConfig topAreaConfig = this.LIZJ;
        int iHashCode2 = (((i + (topAreaConfig == null ? 0 : topAreaConfig.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        BravoInputConfig bravoInputConfig = this.LJ;
        int iHashCode3 = (iHashCode2 + (bravoInputConfig == null ? 0 : bravoInputConfig.hashCode())) * 31;
        ImagePageConfig imagePageConfig = this.LJFF;
        int iHashCode4 = (iHashCode3 + (imagePageConfig == null ? 0 : imagePageConfig.hashCode())) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LJI;
        int iHashCode5 = (iHashCode4 + (interfaceC1051350dMA == null ? 0 : interfaceC1051350dMA.hashCode())) * 31;
        C1056210dU0 c1056210dU0 = this.LJII;
        int iHashCode6 = (iHashCode5 + (c1056210dU0 == null ? 0 : c1056210dU0.hashCode())) * 31;
        CommentColorMode commentColorMode = this.LJIIIIZZ;
        int iHashCode7 = (((iHashCode6 + (commentColorMode == null ? 0 : commentColorMode.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        IHeaderViewDependency iHeaderViewDependency = this.LJIIJ;
        return iHashCode7 + (iHeaderViewDependency != null ? iHeaderViewDependency.hashCode() : 0);
    }

    public final String toString() {
        return "BravoCommentConfig(scene=" + this.LIZ + ", commentCount=" + this.LIZIZ + ", topAreaConfig=" + this.LIZJ + ", commentListConfig=" + this.LIZLLL + ", inputPanelConfig=" + this.LJ + ", imagePageConfig=" + this.LJFF + ", commentTrackNode=" + this.LJI + ", data=" + this.LJII + ", colorMode=" + this.LJIIIIZZ + ", compatConfig=" + this.LJIIIZ + ", headerDependency=" + this.LJIIJ + ')';
    }

    public final CommentCompatConfig getCompatConfig() {
        return this.LJIIIZ;
    }

    public BravoCommentConfig(CommentListScene scene, long j, TopAreaConfig topAreaConfig, CommentListConfig commentListConfig, BravoInputConfig bravoInputConfig, ImagePageConfig imagePageConfig, InterfaceC1051350dMA interfaceC1051350dMA, C1056210dU0 c1056210dU0, CommentColorMode commentColorMode, CommentCompatConfig commentCompatConfig, int i) {
        CommentCompatConfig compatConfig = commentCompatConfig;
        CommentColorMode commentColorMode2 = commentColorMode;
        C1056210dU0 c1056210dU02 = c1056210dU0;
        InterfaceC1051350dMA interfaceC1051350dMA2 = interfaceC1051350dMA;
        ImagePageConfig imagePageConfig2 = imagePageConfig;
        BravoInputConfig bravoInputConfig2 = bravoInputConfig;
        CommentListConfig commentListConfig2 = commentListConfig;
        TopAreaConfig topAreaConfig2 = (i & 4) != 0 ? null : topAreaConfig;
        commentListConfig2 = (i & 8) != 0 ? new CommentListConfig(null, false, false, false, false, null, false, false, false, false, false, false, false, null, null, 0, false, null, null, null, null, null, null, 0, null, 134217727) : commentListConfig2;
        bravoInputConfig2 = (i & 16) != 0 ? null : bravoInputConfig2;
        imagePageConfig2 = (i & 32) != 0 ? null : imagePageConfig2;
        interfaceC1051350dMA2 = (i & 64) != 0 ? null : interfaceC1051350dMA2;
        c1056210dU02 = (i & 128) != 0 ? null : c1056210dU02;
        commentColorMode2 = (i & 256) != 0 ? null : commentColorMode2;
        compatConfig = (i & 512) != 0 ? new CommentCompatConfig(0, 0, null, false, null, false, 8388607) : compatConfig;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(commentListConfig2, "commentListConfig");
        Intrinsics.checkNotNullParameter(compatConfig, "compatConfig");
        this.LIZ = scene;
        this.LIZIZ = j;
        this.LIZJ = topAreaConfig2;
        this.LIZLLL = commentListConfig2;
        this.LJ = bravoInputConfig2;
        this.LJFF = imagePageConfig2;
        this.LJI = interfaceC1051350dMA2;
        this.LJII = c1056210dU02;
        this.LJIIIIZZ = commentColorMode2;
        this.LJIIIZ = compatConfig;
        this.LJIIJ = null;
    }
}
