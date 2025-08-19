package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0EGV;
import X.C0ESC;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable(with = C0ESC.class)
/* loaded from: classes54.dex */
public interface LottieAsset {
    public static final Companion Companion = Companion.LIZ;

    @Serializable
    public static final class UnsupportedAsset implements LottieAsset {
        public static final Companion Companion = new Companion();

        @Override // io.github.alexzhirkevich.compottie.internal.assets.LottieAsset
        public final String getId() {
            return "";
        }

        public static final class Companion {
            public final KSerializer<UnsupportedAsset> serializer() {
                return C0EGV.LIZ;
            }
        }

        public UnsupportedAsset() {
        }

        @Override // io.github.alexzhirkevich.compottie.internal.assets.LottieAsset
        public final LottieAsset copy() {
            return new UnsupportedAsset();
        }

        public UnsupportedAsset(int i) {
        }
    }

    LottieAsset copy();

    String getId();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final KSerializer<LottieAsset> serializer() {
            return new C0ESC();
        }
    }
}
