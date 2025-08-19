package com.ss.android.ugc.aweme.challenge;

import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes9.dex */
public interface IChallengeCenter extends Parcelable {
    List<AVChallenge> getChallenges(Status status);

    ArrayList<AVChallenge> getNonRedundantChallenges();

    boolean removeChallenge(AVChallenge aVChallenge);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes11.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status EDIT;
        public static final Status PUBLISH;
        public static final Status SHOOT;
        public static final Status UNKNOWN;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("UNKNOWN", 0);
            UNKNOWN = status;
            Status status2 = new Status("SHOOT", 1);
            SHOOT = status2;
            Status status3 = new Status("EDIT", 2);
            EDIT = status3;
            Status status4 = new Status("PUBLISH", 3);
            PUBLISH = status4;
            Status[] statusArr = {status, status2, status3, status4};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes10.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AUDIO_EFFECT;
        public static final Type EDIT_EFFECT;
        public static final Type EFFECT;
        public static final Type GENERIC_TEMPLATE;
        public static final Type MUSIC;
        public static final Type READ_TEXT;
        public static final Type RECORD;
        public static final Type STICKER;
        public static final Type SUBTITLE;
        public static final Type UNKNOWN;
        public static final Type VFX;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("UNKNOWN", 0);
            UNKNOWN = type;
            Type type2 = new Type("EFFECT", 1);
            EFFECT = type2;
            Type type3 = new Type("AUDIO_EFFECT", 2);
            AUDIO_EFFECT = type3;
            Type type4 = new Type("MUSIC", 3);
            MUSIC = type4;
            Type type5 = new Type("STICKER", 4);
            STICKER = type5;
            Type type6 = new Type("RECORD", 5);
            RECORD = type6;
            Type type7 = new Type("SUBTITLE", 6);
            SUBTITLE = type7;
            Type type8 = new Type("READ_TEXT", 7);
            READ_TEXT = type8;
            Type type9 = new Type("VFX", 8);
            VFX = type9;
            Type type10 = new Type("EDIT_EFFECT", 9);
            EDIT_EFFECT = type10;
            Type type11 = new Type("GENERIC_TEMPLATE", 10);
            GENERIC_TEMPLATE = type11;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9, type10, type11};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }
}
