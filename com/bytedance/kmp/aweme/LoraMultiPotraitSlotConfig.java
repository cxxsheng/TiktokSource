package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C364910ECg;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LoraMultiPotraitSlotConfig {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0])};
    public final Integer LIZ;
    public final UrlModel LIZIZ;

    public static final class Companion {
        public final KSerializer<LoraMultiPotraitSlotConfig> serializer() {
            return C364910ECg.LIZ;
        }
    }

    public LoraMultiPotraitSlotConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LoraMultiPotraitSlotConfig(int i, UrlModel urlModel, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364910ECg.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel;
        }
    }
}
