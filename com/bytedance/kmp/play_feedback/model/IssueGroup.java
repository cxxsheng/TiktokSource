package com.bytedance.kmp.play_feedback.model;

import X.C369150ESo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class IssueGroup {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public static final class Companion {
        public final KSerializer<IssueGroup> serializer() {
            return C369150ESo.LIZ;
        }
    }

    public IssueGroup() {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IssueGroup(groupName='");
        sb.append(this.LIZ);
        sb.append("', groupId='");
        sb.append(this.LIZIZ);
        sb.append("', items=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public IssueGroup(String groupName, String groupId, List<String> items) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
        this.LIZ = groupName;
        this.LIZIZ = groupId;
        this.LIZJ = items;
    }

    public IssueGroup(int i, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369150ESo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = "";
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
        } else {
            this.LIZJ = list;
        }
    }
}
