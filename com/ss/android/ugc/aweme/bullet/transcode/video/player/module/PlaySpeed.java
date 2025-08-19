package com.ss.android.ugc.aweme.bullet.transcode.video.player.module;

import X.C0Y0Y;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class PlaySpeed {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaySpeed[] $VALUES;
    public static final C0Y0Y Companion;
    public static final PlaySpeed X0_50;
    public static final PlaySpeed X0_75;
    public static final PlaySpeed X1_00;
    public static final PlaySpeed X1_25;
    public static final PlaySpeed X1_50;
    public static final PlaySpeed X2_00;
    public static final PlaySpeed X3_00;
    public final int source;
    public final float speed;

    public static EnumEntries<PlaySpeed> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public static PlaySpeed[] values() {
        return (PlaySpeed[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Y0Y] */
    static {
        PlaySpeed playSpeed = new PlaySpeed("X0_50", 0, 0.5f, R.drawable.__res_0x7f08307b);
        X0_50 = playSpeed;
        PlaySpeed playSpeed2 = new PlaySpeed("X0_75", 1, 0.75f, R.drawable.__res_0x7f08307c);
        X0_75 = playSpeed2;
        PlaySpeed playSpeed3 = new PlaySpeed("X1_00", 2, 1.0f, R.drawable.__res_0x7f08307d);
        X1_00 = playSpeed3;
        PlaySpeed playSpeed4 = new PlaySpeed("X1_25", 3, 1.25f, R.drawable.__res_0x7f08307e);
        X1_25 = playSpeed4;
        PlaySpeed playSpeed5 = new PlaySpeed("X1_50", 4, 1.5f, R.drawable.__res_0x7f08307f);
        X1_50 = playSpeed5;
        PlaySpeed playSpeed6 = new PlaySpeed("X2_00", 5, 2.0f, R.drawable.__res_0x7f083080);
        X2_00 = playSpeed6;
        PlaySpeed playSpeed7 = new PlaySpeed("X3_00", 6, 3.0f, R.drawable.__res_0x7f083081);
        X3_00 = playSpeed7;
        PlaySpeed[] playSpeedArr = {playSpeed, playSpeed2, playSpeed3, playSpeed4, playSpeed5, playSpeed6, playSpeed7};
        $VALUES = playSpeedArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playSpeedArr);
        Companion = new Object() { // from class: X.0Y0Y
        };
    }

    public static PlaySpeed valueOf(String str) {
        return (PlaySpeed) Enum.valueOf(PlaySpeed.class, str);
    }

    public PlaySpeed(String str, int i, float f, int i2) {
        this.speed = f;
        this.source = i2;
    }
}
