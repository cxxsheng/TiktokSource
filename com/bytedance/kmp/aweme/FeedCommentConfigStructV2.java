package com.bytedance.kmp.aweme;

import X.C0E90;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCommentConfigStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;
    public final CommentBarStructV2 LIZJ;
    public final Boolean LIZLLL;
    public final ImageChallengeStructV2 LJ;
    public final Long LJFF;

    public static final class Companion {
        public final KSerializer<FeedCommentConfigStructV2> serializer() {
            return C0E90.LIZ;
        }
    }

    public FeedCommentConfigStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public FeedCommentConfigStructV2(int i, String str, Integer num, CommentBarStructV2 commentBarStructV2, Boolean bool, ImageChallengeStructV2 imageChallengeStructV2, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E90.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = commentBarStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = imageChallengeStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l;
        }
    }
}
