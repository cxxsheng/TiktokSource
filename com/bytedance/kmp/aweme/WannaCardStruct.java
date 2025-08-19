package com.bytedance.kmp.aweme;

import X.C0EMF;
import X.C0EMJ;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class WannaCardStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EMJ.LIZ), null};
    public final Integer LIZ;
    public final SearchCardStruct LIZIZ;
    public final OperationCardStruct LIZJ;
    public final WannaLightCardStruct LIZLLL;
    public final WannaJumpCardStruct LJ;
    public final WannaLynxCardStruct LJFF;
    public final WannaHotListCardStruct LJI;
    public final WannaPreTabStruct LJII;
    public final List<OperationCardStruct> LJIIIIZZ;
    public final InsertItemCardStruct LJIIIZ;

    public static final class Companion {
        public final KSerializer<WannaCardStruct> serializer() {
            return C0EMF.LIZ;
        }
    }

    public WannaCardStruct() {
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

    public WannaCardStruct(int i, Integer num, SearchCardStruct searchCardStruct, OperationCardStruct operationCardStruct, WannaLightCardStruct wannaLightCardStruct, WannaJumpCardStruct wannaJumpCardStruct, WannaLynxCardStruct wannaLynxCardStruct, WannaHotListCardStruct wannaHotListCardStruct, WannaPreTabStruct wannaPreTabStruct, List list, InsertItemCardStruct insertItemCardStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EMF.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = searchCardStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = operationCardStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = wannaLightCardStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = wannaJumpCardStruct;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = wannaLynxCardStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = wannaHotListCardStruct;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = wannaPreTabStruct;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = insertItemCardStruct;
        }
    }
}
