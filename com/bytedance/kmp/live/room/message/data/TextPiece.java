package com.bytedance.kmp.live.room.message.data;

import X.C372410Ec8;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class TextPiece {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final TextFormat LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final TextPieceUser LJ;
    public final TextPieceGift LJFF;
    public final TextPiecePatternRef LJI;
    public final TextPieceImage LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextPiece)) {
            return false;
        }
        TextPiece textPiece = (TextPiece) obj;
        return this.LIZ == textPiece.LIZ && Intrinsics.areEqual(this.LIZIZ, textPiece.LIZIZ) && Intrinsics.areEqual(this.LIZJ, textPiece.LIZJ) && Intrinsics.areEqual(this.LIZLLL, textPiece.LIZLLL) && Intrinsics.areEqual(this.LJ, textPiece.LJ) && Intrinsics.areEqual(this.LJFF, textPiece.LJFF) && Intrinsics.areEqual(this.LJI, textPiece.LJI) && Intrinsics.areEqual(this.LJII, textPiece.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, textPiece.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        TextFormat textFormat = this.LIZIZ;
        int iHashCode = (i + (textFormat == null ? 0 : textFormat.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextPieceUser textPieceUser = this.LJ;
        int iHashCode4 = (iHashCode3 + (textPieceUser == null ? 0 : textPieceUser.hashCode())) * 31;
        TextPieceGift textPieceGift = this.LJFF;
        int iHashCode5 = (iHashCode4 + (textPieceGift == null ? 0 : textPieceGift.hashCode())) * 31;
        TextPiecePatternRef textPiecePatternRef = this.LJI;
        int iHashCode6 = (iHashCode5 + (textPiecePatternRef == null ? 0 : textPiecePatternRef.hashCode())) * 31;
        TextPieceImage textPieceImage = this.LJII;
        int iHashCode7 = (iHashCode6 + (textPieceImage == null ? 0 : textPieceImage.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPiece(type=");
        sb.append(this.LIZ);
        sb.append(", format=");
        sb.append(this.LIZIZ);
        sb.append(", refKey=");
        sb.append(this.LIZJ);
        sb.append(", stringValue=");
        sb.append(this.LIZLLL);
        sb.append(", userValue=");
        sb.append(this.LJ);
        sb.append(", giftValue=");
        sb.append(this.LJFF);
        sb.append(", patternValue=");
        sb.append(this.LJI);
        sb.append(", imageValue=");
        sb.append(this.LJII);
        sb.append(", schemaKey=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<TextPiece> serializer() {
            return C372410Ec8.LIZ;
        }
    }

    public TextPiece() {
        this.LIZ = 0;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public TextPiece(int i, @ProtoNumber(number = 1) int i2, @ProtoNumber(number = 2) TextFormat textFormat, @ProtoNumber(number = 3) String str, @ProtoNumber(number = 11) String str2, @ProtoNumber(number = 21) TextPieceUser textPieceUser, @ProtoNumber(number = MotionEventCompat.AXIS_GAS) TextPieceGift textPieceGift, @ProtoNumber(number = 24) TextPiecePatternRef textPiecePatternRef, @ProtoNumber(number = MotionEventCompat.AXIS_TILT) TextPieceImage textPieceImage, @ProtoNumber(number = 100) String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372410Ec8.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = textFormat;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = textPieceUser;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = textPieceGift;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = textPiecePatternRef;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = textPieceImage;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str3;
        }
    }
}
