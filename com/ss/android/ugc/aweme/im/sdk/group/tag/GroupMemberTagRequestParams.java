package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1748690vUu;
import X.C1749330vVw;
import X.InterfaceC375780EhZ;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes29.dex */
public final class GroupMemberTagRequestParams {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public Long LIZJ;
    public Conversation LIZLLL;
    public List<? extends IMMember> LJ;
    public List<C1749330vVw> LJFF;
    public boolean LJII;
    public InterfaceC375780EhZ LJIIIZ;
    public boolean LJIIJJI;
    public Context LJIIL;
    public boolean LJIILIIL;
    public Type LIZ = Type.DB;
    public String LIZIZ = "";
    public String LJI = "";
    public ResultType LJIIIIZZ = ResultType.MEMBER;
    public boolean LJIIJ = true;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResultType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType MEMBER;
        public static final ResultType TAG_INFO;
        public final int value;

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType resultType = new ResultType("MEMBER", 0, 0);
            MEMBER = resultType;
            ResultType resultType2 = new ResultType("TAG_INFO", 1, 1);
            TAG_INFO = resultType2;
            ResultType[] resultTypeArr = {resultType, resultType2};
            $VALUES = resultTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }

        public ResultType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CACHE_DB;
        public static final Type DB;
        public static final Type NET;
        public final int value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("DB", 0, 0);
            DB = type;
            Type type2 = new Type("NET", 1, 1);
            NET = type2;
            Type type3 = new Type("CACHE_DB", 2, 2);
            CACHE_DB = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean LIZIZ() {
        List<? extends IMMember> list = this.LJ;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        List<C1749330vVw> list2 = this.LJFF;
        if (list2 != null && !list2.isEmpty()) {
            return false;
        }
        return true;
    }

    public final List<String> LIZ() {
        if (C1748690vUu.LIZIZ(this.LJ)) {
            List<? extends IMMember> list = this.LJ;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String secUid = ((IMContact) it.next()).getSecUid();
                    if (secUid != null) {
                        arrayList.add(secUid);
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<C1749330vVw> list2 = this.LJFF;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                String str = ((C1749330vVw) it2.next()).LIZIZ;
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
