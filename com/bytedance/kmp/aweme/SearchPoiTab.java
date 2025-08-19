package com.bytedance.kmp.aweme;

import X.C0EN0;
import X.C366120EGx;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchPoiTab {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ = {null, null, null, new ArrayListSerializer(C366120EGx.LIZ), null, null, null, null};
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<SearchPoiBubble> LIZLLL;
    public final String LJ;
    public final Long LJFF;
    public final LoadMoreButtonConfig LJI;
    public final PoiSpuTag LJII;

    public static final class Companion {
        public final KSerializer<SearchPoiTab> serializer() {
            return C0EN0.LIZ;
        }
    }

    public SearchPoiTab() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public SearchPoiTab(int i, Long l, String str, String str2, List list, String str3, Long l2, LoadMoreButtonConfig loadMoreButtonConfig, PoiSpuTag poiSpuTag) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EN0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = loadMoreButtonConfig;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = poiSpuTag;
        }
    }
}
