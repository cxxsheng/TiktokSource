package com.bytedance.creativex.recorder.camera.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class VideoForm {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoForm[] $VALUES;
    public static final VideoForm FORM_15S;
    public static final VideoForm FORM_60S;

    public static EnumEntries<VideoForm> getEntries() {
        return $ENTRIES;
    }

    public static VideoForm[] values() {
        return (VideoForm[]) $VALUES.clone();
    }

    static {
        VideoForm videoForm = new VideoForm("FORM_15S", 0);
        FORM_15S = videoForm;
        VideoForm videoForm2 = new VideoForm("FORM_60S", 1);
        FORM_60S = videoForm2;
        VideoForm[] videoFormArr = {videoForm, videoForm2};
        $VALUES = videoFormArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoFormArr);
    }

    public static VideoForm valueOf(String str) {
        return (VideoForm) Enum.valueOf(VideoForm.class, str);
    }

    public VideoForm(String str, int i) {
    }
}
