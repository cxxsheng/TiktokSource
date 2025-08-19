package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0ETY;
import X.C369680EUp;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CharacterData {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, null, null, null, new C0ETY()};
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;
    public final Float LJ;
    public final CharacterPath LJFF;

    public static final class Companion {
        public final KSerializer<CharacterData> serializer() {
            return C369680EUp.LIZ;
        }
    }

    public CharacterData(String character, String fontFamily, float f, String str, Float f2, CharacterPath characterPath) {
        Intrinsics.checkNotNullParameter(character, "character");
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        this.LIZ = character;
        this.LIZIZ = fontFamily;
        this.LIZJ = f;
        this.LIZLLL = str;
        this.LJ = f2;
        this.LJFF = characterPath;
    }

    public CharacterData(int i, String str, String str2, float f, String str3, Float f2, CharacterPath characterPath) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, C369680EUp.LIZIZ);
        }
        this.LIZ = str;
        this.LIZIZ = str2;
        if ((i & 4) == 0) {
            this.LIZJ = 10.0f;
        } else {
            this.LIZJ = f;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = f2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = characterPath;
        }
    }
}
