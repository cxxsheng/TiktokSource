package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AudioCommentPlayStateModel {
    public final Comment comment;
    public final String id;
    public Integer pausedSceneHashCode;
    public final int playState;
    public boolean resetOtherMediaStatus;
    public boolean resumeOtherMedia = true;
    public String scene = "";
    public String pausedType = "";

    public final void LJIIJ() {
        this.resetOtherMediaStatus = true;
    }

    public final void LJIIJJI() {
        this.resumeOtherMedia = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCommentPlayStateModel)) {
            return false;
        }
        AudioCommentPlayStateModel audioCommentPlayStateModel = (AudioCommentPlayStateModel) obj;
        return Intrinsics.areEqual(this.comment, audioCommentPlayStateModel.comment) && this.playState == audioCommentPlayStateModel.playState && Intrinsics.areEqual(this.id, audioCommentPlayStateModel.id);
    }

    public final int hashCode() {
        Comment comment = this.comment;
        int iHashCode = (((comment == null ? 0 : comment.hashCode()) * 31) + this.playState) * 31;
        String str = this.id;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentPlayStateModel(comment=");
        sb.append(this.comment);
        sb.append(", playState=");
        sb.append(this.playState);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Comment LIZ() {
        return this.comment;
    }

    public final String LIZIZ() {
        return this.id;
    }

    public final Integer LIZJ() {
        return this.pausedSceneHashCode;
    }

    public final String LIZLLL() {
        return this.pausedType;
    }

    public final int LJ() {
        return this.playState;
    }

    public final boolean LJFF() {
        return this.resetOtherMediaStatus;
    }

    public final boolean LJI() {
        return this.resumeOtherMedia;
    }

    public final String LJII() {
        return this.scene;
    }

    public final void LJIIIIZZ(Integer num) {
        this.pausedSceneHashCode = num;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pausedType = str;
    }

    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public AudioCommentPlayStateModel(int i, Comment comment, String str) {
        this.comment = comment;
        this.playState = i;
        this.id = str;
    }
}
