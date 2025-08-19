package com.bytedance.im.core.model.csbbox;

import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBConversationModel {
    public String LIZ;
    public int LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public long LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIJ;
    public CSBMessageModel LJIIJJI;
    public Map<String, String> LJIIL;

    public CSBConversationModel() {
        this.LIZ = "";
        this.LIZJ = -1L;
        this.LJII = -1L;
        this.LJIIL = MapsKt__MapsKt.emptyMap();
    }

    public final String toString() {
        return "Conversation(id='" + this.LIZ + "', shortId=" + this.LIZJ + ", badgeCount=" + this.LIZLLL + ", readBadgeCount=" + this.LJ + ", importantBadgeCount=" + this.LJFF + ", readImportantBadgeCount=" + this.LJI + ", minIndex=" + this.LJII + ", countStatus=" + this.LJIIIIZZ + ", status=" + this.LJIIIZ + ", sort=" + this.LJIIJ + ", lastMsg=" + this.LJIIJJI + ')';
    }

    public CSBConversationModel(CSBConversationModel other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.LIZ = "";
        this.LIZJ = -1L;
        this.LJII = -1L;
        this.LJIIL = MapsKt__MapsKt.emptyMap();
        this.LIZ = other.LIZ;
        this.LIZIZ = other.LIZIZ;
        this.LIZJ = other.LIZJ;
        this.LIZLLL = other.LIZLLL;
        this.LJ = other.LJ;
        this.LJFF = other.LJFF;
        this.LJI = other.LJI;
        this.LJII = other.LJII;
        this.LJIIIIZZ = other.LJIIIIZZ;
        this.LJIIIZ = other.LJIIIZ;
        this.LJIIJ = other.LJIIJ;
        CSBMessageModel cSBMessageModel = other.LJIIJJI;
        if (cSBMessageModel != null) {
            this.LJIIJJI = new CSBMessageModel(cSBMessageModel);
        }
        Map<String, String> map = other.LJIIL;
        if (map != null) {
            this.LJIIL = new HashMap(map);
        }
    }
}
