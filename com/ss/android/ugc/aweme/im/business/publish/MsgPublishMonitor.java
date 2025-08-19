package com.ss.android.ugc.aweme.im.business.publish;

import android.os.Bundle;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MsgPublishMonitor {
    public final SessionInfo LIZ;
    public final int LIZIZ;
    public Bundle LIZJ = new Bundle();
    public long LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Stage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Stage[] $VALUES;
        public static final Stage IMAGE_TO_VIDEO;
        public static final Stage PUBLISH;
        public static final Stage SCREENSHOT;
        public final String value;

        public static EnumEntries<Stage> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Stage[] values() {
            return (Stage[]) $VALUES.clone();
        }

        static {
            Stage stage = new Stage("SCREENSHOT", 0, "screenshot");
            SCREENSHOT = stage;
            Stage stage2 = new Stage("IMAGE_TO_VIDEO", 1, "image_to_video");
            IMAGE_TO_VIDEO = stage2;
            Stage stage3 = new Stage("PUBLISH", 2, "publish");
            PUBLISH = stage3;
            Stage[] stageArr = {stage, stage2, stage3};
            $VALUES = stageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stageArr);
        }

        public static Stage valueOf(String str) {
            return (Stage) Enum.valueOf(Stage.class, str);
        }

        public Stage(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final void LIZIZ(Stage stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Bundle bundle = new Bundle();
        bundle.putAll(this.LIZJ);
        this.LIZJ = bundle;
        bundle.putString("stage", stage.getValue());
        this.LIZLLL = System.currentTimeMillis();
    }

    public final void LIZ(String str) {
        this.LIZJ.putLong("duration", System.currentTimeMillis() - this.LIZLLL);
        this.LIZJ.putInt("success", 0);
        this.LIZJ.putString("fail_reason", str);
        PlatformAbility.LIZIZ.getMobEvent().LJIJJLI("im_msg_publish", this.LIZJ);
    }

    public MsgPublishMonitor(int i, SessionInfo sessionInfo) {
        this.LIZ = sessionInfo;
        this.LIZIZ = i;
    }
}
