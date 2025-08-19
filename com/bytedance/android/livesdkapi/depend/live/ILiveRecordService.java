package com.bytedance.android.livesdkapi.depend.live;

import X.AnonymousClass0681;
import X.InterfaceC1766906pE;
import android.content.Intent;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public interface ILiveRecordService {
    Intent LIZ();

    void LIZIZ(RecordStatus recordStatus);

    void LIZJ(boolean z);

    void LIZLLL(Intent intent);

    boolean LJ();

    void LJFF();

    void LJI(String str);

    void LJII(InterfaceC1766906pE interfaceC1766906pE);

    void LJIIIIZZ(String str);

    void LJIIIZ(InterfaceC1766906pE interfaceC1766906pE);

    void addRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681);

    void changePublishStatus(PublishStatus publishStatus, int i);

    String getSource();

    boolean isPreview();

    boolean isRecording();

    void release();

    void removeRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681);

    void setSource(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PublishStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PublishStatus[] $VALUES;
        public static final PublishStatus ADMIN_RECORD_ANCHOR_PUBLISH_SUCCESS;
        public static final PublishStatus PUBLISH_FAILED;
        public static final PublishStatus PUBLISH_FINISH;
        public static final PublishStatus PUBLISH_PROGRESS;
        public static final PublishStatus PUBLISH_START;
        public static final PublishStatus SAVE_DRAFT_FAILED;
        public static final PublishStatus SAVE_DRAFT_SUCCESS;
        public static final PublishStatus UNKNOW;

        public static EnumEntries<PublishStatus> getEntries() {
            return $ENTRIES;
        }

        public static PublishStatus[] values() {
            return (PublishStatus[]) $VALUES.clone();
        }

        static {
            PublishStatus publishStatus = new PublishStatus("UNKNOW", 0);
            UNKNOW = publishStatus;
            PublishStatus publishStatus2 = new PublishStatus("PUBLISH_START", 1);
            PUBLISH_START = publishStatus2;
            PublishStatus publishStatus3 = new PublishStatus("PUBLISH_PROGRESS", 2);
            PUBLISH_PROGRESS = publishStatus3;
            PublishStatus publishStatus4 = new PublishStatus("PUBLISH_FAILED", 3);
            PUBLISH_FAILED = publishStatus4;
            PublishStatus publishStatus5 = new PublishStatus("PUBLISH_FINISH", 4);
            PUBLISH_FINISH = publishStatus5;
            PublishStatus publishStatus6 = new PublishStatus("SAVE_DRAFT_SUCCESS", 5);
            SAVE_DRAFT_SUCCESS = publishStatus6;
            PublishStatus publishStatus7 = new PublishStatus("SAVE_DRAFT_FAILED", 6);
            SAVE_DRAFT_FAILED = publishStatus7;
            PublishStatus publishStatus8 = new PublishStatus("ADMIN_RECORD_ANCHOR_PUBLISH_SUCCESS", 7);
            ADMIN_RECORD_ANCHOR_PUBLISH_SUCCESS = publishStatus8;
            PublishStatus[] publishStatusArr = {publishStatus, publishStatus2, publishStatus3, publishStatus4, publishStatus5, publishStatus6, publishStatus7, publishStatus8};
            $VALUES = publishStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(publishStatusArr);
        }

        public static PublishStatus valueOf(String str) {
            return (PublishStatus) Enum.valueOf(PublishStatus.class, str);
        }

        public PublishStatus(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RecordStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RecordStatus[] $VALUES;
        public static final RecordStatus FINISH;
        public static final RecordStatus PREVIEW;
        public static final RecordStatus READY;
        public static final RecordStatus RECORDING;
        public static final RecordStatus UNKONW;

        public static EnumEntries<RecordStatus> getEntries() {
            return $ENTRIES;
        }

        public static RecordStatus[] values() {
            return (RecordStatus[]) $VALUES.clone();
        }

        static {
            RecordStatus recordStatus = new RecordStatus("UNKONW", 0);
            UNKONW = recordStatus;
            RecordStatus recordStatus2 = new RecordStatus("READY", 1);
            READY = recordStatus2;
            RecordStatus recordStatus3 = new RecordStatus("RECORDING", 2);
            RECORDING = recordStatus3;
            RecordStatus recordStatus4 = new RecordStatus("PREVIEW", 3);
            PREVIEW = recordStatus4;
            RecordStatus recordStatus5 = new RecordStatus("FINISH", 4);
            FINISH = recordStatus5;
            RecordStatus[] recordStatusArr = {recordStatus, recordStatus2, recordStatus3, recordStatus4, recordStatus5};
            $VALUES = recordStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(recordStatusArr);
        }

        public static RecordStatus valueOf(String str) {
            return (RecordStatus) Enum.valueOf(RecordStatus.class, str);
        }

        public RecordStatus(String str, int i) {
        }
    }
}
