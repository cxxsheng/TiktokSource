package com.bytedance.android.livesdk.revenue.service.livecore;

import X.C0P7L;
import X.C643470P5q;
import X.C643490P5s;
import X.InterfaceC406280Fpf;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface IRegion extends InterfaceC406280Fpf, C0P7L {
    @Override // X.InterfaceC406280Fpf
    /* synthetic */ Object LIZ();

    int LJIIJ();

    void LJJIJIIJIL(Type type);

    boolean LJJJJIZL();

    boolean LJJJLZIJ();

    IRegion LJJLI(boolean z);

    IRegion LJJZ(int i);

    IRegion LJLIIL(double d, double d2);

    boolean LLILZLL();

    void LLIZLLLIL(Status status);

    void LLJZ(boolean z);

    void LLLFZ(double d, double d2, double d3, double d4);

    IRegion LLLI(double d, double d2);

    double getHeight();

    String getInteractId();

    Type getMediaType();

    String getRoomId();

    Status getStatus();

    double getWidth();

    double getX();

    double getY();

    void setInteractId(String str);

    void setRoomId(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status BACKGROUND;
        public static final C643490P5s Companion;
        public static final Status FOREGROUND;
        public static final Status GAMEFULL;
        public static final Status UNKNOWN;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        public final int toSeiFormat() {
            if (this == FOREGROUND) {
                return 0;
            }
            if (this == BACKGROUND) {
                return 1;
            }
            if (this != GAMEFULL) {
                return 0;
            }
            return 2;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [X.0P5s] */
        static {
            Status status = new Status("FOREGROUND", 0);
            FOREGROUND = status;
            Status status2 = new Status("BACKGROUND", 1);
            BACKGROUND = status2;
            Status status3 = new Status("GAMEFULL", 2);
            GAMEFULL = status3;
            Status status4 = new Status("UNKNOWN", 3);
            UNKNOWN = status4;
            Status[] statusArr = {status, status2, status3, status4};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
            Companion = new Object() { // from class: X.0P5s
            };
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AUDIO;
        public static final C643470P5q Companion;
        public static final Type UNKNOWN;
        public static final Type VIDEO;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final int toSeiFormat() {
            if (this == VIDEO) {
                return 1;
            }
            if (this == AUDIO) {
                return 2;
            }
            return 0;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [X.0P5q] */
        static {
            Type type = new Type("UNKNOWN", 0);
            UNKNOWN = type;
            Type type2 = new Type("VIDEO", 1);
            VIDEO = type2;
            Type type3 = new Type("AUDIO", 2);
            AUDIO = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
            Companion = new Object() { // from class: X.0P5q
            };
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }
}
