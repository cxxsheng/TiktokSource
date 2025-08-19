package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist;

import X.InterfaceC374110Ees;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListModuleState implements InterfaceC374110Ees {
    public static int LJIIJJI;
    public final List<ICommentItem> LIZ;
    public ActionType LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public Object LJ;
    public int LJFF;
    public int LJI;
    public List<Integer> LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public final int LJIIJ;

    public static CommentListModuleState LIZ(List commentItemList) {
        Intrinsics.checkNotNullParameter(commentItemList, "commentItemList");
        return new CommentListModuleState(commentItemList);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListModuleState(commentItemList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType APPEND;
        public static final ActionType AUTO_DIFF;
        public static final ActionType CHANGED;
        public static final ActionType CHUNK_UPDATE;
        public static final ActionType DELETE;
        public static final ActionType INSERT;
        public static final ActionType REPLACE;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("REPLACE", 0);
            REPLACE = actionType;
            ActionType actionType2 = new ActionType("APPEND", 1);
            APPEND = actionType2;
            ActionType actionType3 = new ActionType("INSERT", 2);
            INSERT = actionType3;
            ActionType actionType4 = new ActionType("DELETE", 3);
            DELETE = actionType4;
            ActionType actionType5 = new ActionType("AUTO_DIFF", 4);
            AUTO_DIFF = actionType5;
            ActionType actionType6 = new ActionType("CHANGED", 5);
            CHANGED = actionType6;
            ActionType actionType7 = new ActionType("CHUNK_UPDATE", 6);
            CHUNK_UPDATE = actionType7;
            ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, actionType7};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i) {
        }
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LJIIJ;
    }

    public final void LIZIZ(ActionType actionType) {
        Intrinsics.checkNotNullParameter(actionType, "<set-?>");
        this.LIZIZ = actionType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListModuleState(List<? extends ICommentItem> commentItemList) {
        Intrinsics.checkNotNullParameter(commentItemList, "commentItemList");
        this.LIZ = commentItemList;
        this.LIZIZ = ActionType.REPLACE;
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJIIIZ = "DEFAULT";
        int i = LJIIJJI;
        LJIIJJI = i + 1;
        this.LJIIJ = i;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CommentListModuleState.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState");
        CommentListModuleState commentListModuleState = (CommentListModuleState) obj;
        if (Intrinsics.areEqual(this.LIZ, commentListModuleState.LIZ) && this.LJIIJ == commentListModuleState.LJIIJ) {
            return true;
        }
        return false;
    }
}
