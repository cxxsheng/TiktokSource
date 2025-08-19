package com.bytedance.ies.ugc.aweme.photos.service;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes40.dex */
public interface IVideoConvertPhotoService {
    boolean LIZ(Bundle bundle);

    SpannableStringBuilder LIZIZ(Context context, Aweme aweme, String str, Integer num, boolean z, int i, Integer num2, boolean z2, Integer num3, Function0<Boolean> function0);

    boolean LIZJ(Context context, Aweme aweme, String str);

    void LIZLLL(Aweme aweme);

    boolean LJ(SpannableStringBuilder spannableStringBuilder);

    void LJFF(Aweme aweme, Context context, Function2<? super String, ? super String, ? extends Object> function2);

    void LJI(Context context, Bundle bundle);

    boolean LJII(Aweme aweme);

    JumpTargetType LJIIIIZZ(Aweme aweme);

    void init();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class JumpTargetType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ JumpTargetType[] $VALUES;
        public static final JumpTargetType NOTE;
        public static final JumpTargetType PHOTO;
        public static final JumpTargetType VIDEO;

        public static EnumEntries<JumpTargetType> getEntries() {
            return $ENTRIES;
        }

        public static JumpTargetType[] values() {
            return (JumpTargetType[]) $VALUES.clone();
        }

        static {
            JumpTargetType jumpTargetType = new JumpTargetType("PHOTO", 0);
            PHOTO = jumpTargetType;
            JumpTargetType jumpTargetType2 = new JumpTargetType("VIDEO", 1);
            VIDEO = jumpTargetType2;
            JumpTargetType jumpTargetType3 = new JumpTargetType("NOTE", 2);
            NOTE = jumpTargetType3;
            JumpTargetType[] jumpTargetTypeArr = {jumpTargetType, jumpTargetType2, jumpTargetType3};
            $VALUES = jumpTargetTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(jumpTargetTypeArr);
        }

        public static JumpTargetType valueOf(String str) {
            return (JumpTargetType) Enum.valueOf(JumpTargetType.class, str);
        }

        public JumpTargetType(String str, int i) {
        }
    }
}
