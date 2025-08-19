package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ENW;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchNormalAnchorInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final String LJ;
    public final SearchAnchorStatusStruct LJFF;
    public final RawMapStruct LJI;
    public final SearchAnchorTrack LJII;
    public final AnchorUiStrongInfo LJIIIIZZ;
    public final RawMapStruct LJIIIZ;

    public static final class Companion {
        public final KSerializer<SearchNormalAnchorInfoStruct> serializer() {
            return C0ENW.LIZ;
        }
    }

    public SearchNormalAnchorInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }

    public SearchNormalAnchorInfoStruct(int i, String str, String str2, String str3, UrlModel urlModel, String str4, SearchAnchorStatusStruct searchAnchorStatusStruct, RawMapStruct rawMapStruct, SearchAnchorTrack searchAnchorTrack, AnchorUiStrongInfo anchorUiStrongInfo, RawMapStruct rawMapStruct2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ENW.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = searchAnchorStatusStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = rawMapStruct;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = searchAnchorTrack;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = anchorUiStrongInfo;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = rawMapStruct2;
        }
    }
}
