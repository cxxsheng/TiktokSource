package com.ss.android.ugc.aweme.servicimpl.aicreation.model;

import X.InterfaceC419650GQu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsPageSnapshot {
    public final Type LIZ;
    public final InterfaceC419650GQu LIZIZ;
    public final AIGCUgcFusionToolsData.ContentType LIZJ;
    public final AigcMediaEnum LIZLLL;
    public final LoraUgcPrompt LJ;
    public final List<AigcRefImageResource> LJFF;
    public final AIAutoPromptRespJson LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCUgcFusionToolsPageSnapshot)) {
            return false;
        }
        AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot = (AIGCUgcFusionToolsPageSnapshot) obj;
        return this.LIZ == aIGCUgcFusionToolsPageSnapshot.LIZ && Intrinsics.areEqual(this.LIZIZ, aIGCUgcFusionToolsPageSnapshot.LIZIZ) && this.LIZJ == aIGCUgcFusionToolsPageSnapshot.LIZJ && this.LIZLLL == aIGCUgcFusionToolsPageSnapshot.LIZLLL && Intrinsics.areEqual(this.LJ, aIGCUgcFusionToolsPageSnapshot.LJ) && Intrinsics.areEqual(this.LJFF, aIGCUgcFusionToolsPageSnapshot.LJFF) && Intrinsics.areEqual(this.LJI, aIGCUgcFusionToolsPageSnapshot.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC419650GQu interfaceC419650GQu = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (interfaceC419650GQu == null ? 0 : interfaceC419650GQu.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        AigcMediaEnum aigcMediaEnum = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (aigcMediaEnum == null ? 0 : aigcMediaEnum.hashCode())) * 31;
        LoraUgcPrompt loraUgcPrompt = this.LJ;
        int iHashCode4 = (iHashCode3 + (loraUgcPrompt == null ? 0 : loraUgcPrompt.hashCode())) * 31;
        List<AigcRefImageResource> list = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        AIAutoPromptRespJson aIAutoPromptRespJson = this.LJI;
        return iHashCode5 + (aIAutoPromptRespJson != null ? aIAutoPromptRespJson.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCUgcFusionToolsPageSnapshot(type=");
        sb.append(this.LIZ);
        sb.append(", createObject=");
        sb.append(this.LIZIZ);
        sb.append(", createObjectType=");
        sb.append(this.LIZJ);
        sb.append(", resourceType=");
        sb.append(this.LIZLLL);
        sb.append(", aigcUgcPrompts=");
        sb.append(this.LJ);
        sb.append(", refImageResources=");
        sb.append(this.LJFF);
        sb.append(", aiAutoPrompt=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type HELPER;
        public static final Type INSPIRATION;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("INSPIRATION", 0);
            INSPIRATION = type;
            Type type2 = new Type("HELPER", 1);
            HELPER = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public /* synthetic */ AIGCUgcFusionToolsPageSnapshot(Type type, InterfaceC419650GQu interfaceC419650GQu, AIGCUgcFusionToolsData.ContentType contentType, AigcMediaEnum aigcMediaEnum, LoraUgcPrompt loraUgcPrompt, List list, int i) {
        this(type, (i & 2) != 0 ? null : interfaceC419650GQu, contentType, (i & 8) != 0 ? null : aigcMediaEnum, (i & 16) != 0 ? null : loraUgcPrompt, (List<AigcRefImageResource>) ((i & 32) != 0 ? null : list), (AIAutoPromptRespJson) null);
    }

    public AIGCUgcFusionToolsPageSnapshot(Type type, InterfaceC419650GQu interfaceC419650GQu, AIGCUgcFusionToolsData.ContentType createObjectType, AigcMediaEnum aigcMediaEnum, LoraUgcPrompt loraUgcPrompt, List<AigcRefImageResource> list, AIAutoPromptRespJson aIAutoPromptRespJson) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(createObjectType, "createObjectType");
        this.LIZ = type;
        this.LIZIZ = interfaceC419650GQu;
        this.LIZJ = createObjectType;
        this.LIZLLL = aigcMediaEnum;
        this.LJ = loraUgcPrompt;
        this.LJFF = list;
        this.LJI = aIAutoPromptRespJson;
    }
}
