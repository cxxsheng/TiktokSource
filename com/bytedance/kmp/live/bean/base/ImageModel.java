package com.bytedance.kmp.live.bean.base;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class ImageModel {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null, null};
    public final List<String> LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ImageContent LJ;
    public final boolean LJFF;

    public static final class Companion {
        public final KSerializer<ImageModel> serializer() {
            return ImageModel$$serializer.LIZ;
        }
    }

    public ImageModel() {
        this.LIZ = CollectionsKt__CollectionsKt.emptyList();
        this.LIZIZ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public ImageModel(int i, @ProtoNumber(number = 1) List list, @ProtoNumber(number = 2) String str, @ProtoNumber(number = 3) int i2, @ProtoNumber(number = 4) int i3, @ProtoNumber(number = 8) ImageContent imageContent, @ProtoNumber(number = 9) boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, ImageModel$$serializer.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = i2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = imageContent;
        }
        if ((i & 32) == 0) {
            this.LJFF = false;
        } else {
            this.LJFF = z;
        }
    }
}
