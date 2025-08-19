package com.ss.android.ugc.aweme.im.service.rips;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FastMediaState {

    @SerializedName("type")
    public final Type LIZ;
    public final transient Function1<Integer, Unit> LIZIZ;
    public final transient String LIZJ;
    public final transient String LIZLLL;
    public transient boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FastMediaState)) {
            return false;
        }
        FastMediaState fastMediaState = (FastMediaState) obj;
        return this.LIZ == fastMediaState.LIZ && Intrinsics.areEqual(this.LIZIZ, fastMediaState.LIZIZ) && Intrinsics.areEqual(this.LIZJ, fastMediaState.LIZJ) && Intrinsics.areEqual(this.LIZLLL, fastMediaState.LIZLLL) && this.LJ == fastMediaState.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Function1<Integer, Unit> function1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastMediaState(type=");
        sb.append(this.LIZ);
        sb.append(", showCallback=");
        sb.append(this.LIZIZ);
        sb.append(", showBtnUrl=");
        sb.append(this.LIZJ);
        sb.append(", showText=");
        sb.append(this.LIZLLL);
        sb.append(", visible=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Type LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type BIRTHDAY_SAY_HELLO_INTERACTION;
        public static final Type ContinueChatLight;
        public static final Type ExchangePicture;
        public static final Type FOLLOW_SAY_HELLO_INTERACTION;
        public static final Type MissVoipCall;
        public static final Type OnlineSayHelloLight;
        public static final Type ReplyExchangePicture;
        public static final Type SCENE_SAY_HELLO_INTERACTION;
        public static final Type Shoot;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("FOLLOW_SAY_HELLO_INTERACTION", 0);
            FOLLOW_SAY_HELLO_INTERACTION = type;
            Type type2 = new Type("BIRTHDAY_SAY_HELLO_INTERACTION", 1);
            BIRTHDAY_SAY_HELLO_INTERACTION = type2;
            Type type3 = new Type("Shoot", 2);
            Shoot = type3;
            Type type4 = new Type("ExchangePicture", 3);
            ExchangePicture = type4;
            Type type5 = new Type("MissVoipCall", 4);
            MissVoipCall = type5;
            Type type6 = new Type("ReplyExchangePicture", 5);
            ReplyExchangePicture = type6;
            Type type7 = new Type("SCENE_SAY_HELLO_INTERACTION", 6);
            SCENE_SAY_HELLO_INTERACTION = type7;
            Type type8 = new Type("ContinueChatLight", 7);
            ContinueChatLight = type8;
            Type type9 = new Type("OnlineSayHelloLight", 8);
            OnlineSayHelloLight = type9;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastMediaState(Type type, Function1<? super Integer, Unit> function1, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = function1;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = z;
    }
}
