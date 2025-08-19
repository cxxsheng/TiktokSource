package com.bytedance.kmp.live.bean;

import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.kmp.live.bean.follow.FollowInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class User {
    public static final Companion Companion = new Companion();
    public static final int LJII = 8;
    public long LIZ;
    public final ImageModel LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final PayGrade LJFF;
    public final FollowInfo LJI;

    public static final class Companion {
        public final KSerializer<User> serializer() {
            return User$$serializer.LIZ;
        }
    }

    public User() {
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("User(avatarMedium=");
        sb.append(this.LIZIZ);
        sb.append(", nickName='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public User(int i, @ProtoNumber(number = 1) long j, @ProtoNumber(number = 10) ImageModel imageModel, @ProtoNumber(number = 3) String str, @ProtoNumber(number = 68) String str2, @ProtoNumber(number = 73) String str3, @ProtoNumber(number = MotionEventCompat.AXIS_BRAKE) PayGrade payGrade, @ProtoNumber(number = MotionEventCompat.AXIS_GAS) FollowInfo followInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, User$$serializer.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = imageModel;
        }
        if ((i & 4) == 0) {
            this.LIZJ = "";
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = "";
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = "";
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = payGrade;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = followInfo;
        }
    }
}
