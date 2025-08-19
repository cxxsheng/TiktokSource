package com.bytedance.im.core.internal.link.handler.conversation.member;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.SyncScene;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ProcessResult {
    public final String LIZ;
    public Conversation LIZIZ;
    public ProcessType LIZJ;
    public ProcessStatus LIZLLL;
    public final HashMap<Long, Member> LJ;
    public final Set<Member> LJFF;
    public final Set<Long> LJI;
    public final Set<Long> LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public SyncScene LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessResult)) {
            return false;
        }
        ProcessResult processResult = (ProcessResult) obj;
        return Intrinsics.areEqual(this.LIZ, processResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, processResult.LIZIZ) && this.LIZJ == processResult.LIZJ && this.LIZLLL == processResult.LIZLLL && Intrinsics.areEqual(this.LJ, processResult.LJ) && Intrinsics.areEqual(this.LJFF, processResult.LJFF) && Intrinsics.areEqual(this.LJI, processResult.LJI) && Intrinsics.areEqual(this.LJII, processResult.LJII) && this.LJIIIIZZ == processResult.LJIIIIZZ && this.LJIIIZ == processResult.LJIIIZ && this.LJIIJ == processResult.LJIIJ && this.LJIIJJI == processResult.LJIIJJI && this.LJIIL == processResult.LJIIL && this.LJIILIIL == processResult.LJIILIIL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Conversation conversation = this.LIZIZ;
        int iHashCode2 = (((((((((((((((iHashCode + (conversation == null ? 0 : conversation.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31;
        long j = this.LJIIIZ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        int i2 = this.LJIIJ ? 1231 : 1237;
        long j2 = this.LJIIJJI;
        int i3 = (((i + i2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIL;
        return ((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJIILIIL.hashCode();
    }

    public final String toString() {
        return "ProcessResult(convId=" + this.LIZ + ", conversation=" + this.LIZIZ + ", type=" + this.LIZJ + ", status=" + this.LIZLLL + ", memberMap=" + this.LJ + ", insertOrUpdateMemberSet=" + this.LJFF + ", exceptedMemberIdSet=" + this.LJI + ", removedMemberIdSet=" + this.LJII + ", memberCount=" + this.LJIIIIZZ + ", memberVersion=" + this.LJIIIZ + ", hasMore=" + this.LJIIJ + ", localMemberVersion=" + this.LJIIJJI + ", nextCursor=" + this.LJIIL + ", syncScene=" + this.LJIILIIL + ')';
    }

    public final void LIZ(ProcessStatus processStatus) {
        Intrinsics.checkNotNullParameter(processStatus, "<set-?>");
        this.LIZLLL = processStatus;
    }

    public ProcessResult(String convId, Conversation conversation, ProcessType type, ProcessStatus status, HashMap<Long, Member> memberMap, Set<Member> insertOrUpdateMemberSet, Set<Long> exceptedMemberIdSet, Set<Long> removedMemberIdSet, int i, long j, boolean z, long j2, long j3, SyncScene syncScene) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(memberMap, "memberMap");
        Intrinsics.checkNotNullParameter(insertOrUpdateMemberSet, "insertOrUpdateMemberSet");
        Intrinsics.checkNotNullParameter(exceptedMemberIdSet, "exceptedMemberIdSet");
        Intrinsics.checkNotNullParameter(removedMemberIdSet, "removedMemberIdSet");
        Intrinsics.checkNotNullParameter(syncScene, "syncScene");
        this.LIZ = convId;
        this.LIZIZ = conversation;
        this.LIZJ = type;
        this.LIZLLL = status;
        this.LJ = memberMap;
        this.LJFF = insertOrUpdateMemberSet;
        this.LJI = exceptedMemberIdSet;
        this.LJII = removedMemberIdSet;
        this.LJIIIIZZ = i;
        this.LJIIIZ = j;
        this.LJIIJ = z;
        this.LJIIJJI = j2;
        this.LJIIL = j3;
        this.LJIILIIL = syncScene;
    }
}
