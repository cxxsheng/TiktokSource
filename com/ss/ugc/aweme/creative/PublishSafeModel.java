package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishSafeModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishSafeModel> CREATOR = new Parcelable.Creator<PublishSafeModel>() { // from class: X.0T57
        @Override // android.os.Parcelable.Creator
        public final PublishSafeModel[] newArray(int i) {
            return new PublishSafeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishSafeModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            Long lValueOf2;
            Long lValueOf3;
            Long lValueOf4;
            Long lValueOf5;
            Long lValueOf6;
            Long lValueOf7;
            Long lValueOf8;
            Long lValueOf9;
            Long lValueOf10;
            Long lValueOf11;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Long lValueOf12 = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf3 = null;
            } else {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf4 = null;
            } else {
                lValueOf4 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf5 = null;
            } else {
                lValueOf5 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf6 = null;
            } else {
                lValueOf6 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf7 = null;
            } else {
                lValueOf7 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf8 = null;
            } else {
                lValueOf8 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf9 = null;
            } else {
                lValueOf9 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf10 = null;
            } else {
                lValueOf10 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf11 = null;
            } else {
                lValueOf11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                lValueOf12 = Long.valueOf(parcel.readLong());
            }
            return new PublishSafeModel(lValueOf, lValueOf2, lValueOf3, lValueOf4, lValueOf5, lValueOf6, lValueOf7, lValueOf8, lValueOf9, lValueOf10, lValueOf11, lValueOf12);
        }
    };

    @SerializedName("app_restart_recover_publish_task_time")
    public Long appRestartRecoverPublishTaskTime;

    @SerializedName("click_publish_btn_time")
    public Long clickPublishBtnTime;

    @SerializedName("click_save_draft_btn_time")
    public Long clickSaveDraftBtnTime;

    @SerializedName("click_story_publish_btn_time")
    public Long clickStoryPublishBtnTime;

    @SerializedName("enter_edit_page_time")
    public Long enterEditPageTime;

    @SerializedName("enter_publish_page_time")
    public Long enterPublishPageTime;

    @SerializedName("pre_publish_task_start_time")
    public Long prePublishTaskStartTime;

    @SerializedName("pre_synthetic_task_start_time")
    public Long preSyntheticTaskStartTime;

    @SerializedName("publish_task_create_aweme_start_time")
    public Long publishTaskCreateAwemeStartTime;

    @SerializedName("publish_task_finish_time")
    public Long publishTaskFinishTime;

    @SerializedName("publish_task_start_time")
    public Long publishTaskStartTime;

    @SerializedName("publish_task_upload_finish_time")
    public Long publishTaskUploadFinishTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.enterEditPageTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.enterPublishPageTime;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Long l3 = this.clickStoryPublishBtnTime;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        Long l4 = this.clickSaveDraftBtnTime;
        if (l4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l4.longValue());
        }
        Long l5 = this.clickPublishBtnTime;
        if (l5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l5.longValue());
        }
        Long l6 = this.prePublishTaskStartTime;
        if (l6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l6.longValue());
        }
        Long l7 = this.preSyntheticTaskStartTime;
        if (l7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l7.longValue());
        }
        Long l8 = this.publishTaskStartTime;
        if (l8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l8.longValue());
        }
        Long l9 = this.publishTaskUploadFinishTime;
        if (l9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l9.longValue());
        }
        Long l10 = this.publishTaskCreateAwemeStartTime;
        if (l10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l10.longValue());
        }
        Long l11 = this.publishTaskFinishTime;
        if (l11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l11.longValue());
        }
        Long l12 = this.appRestartRecoverPublishTaskTime;
        if (l12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l12.longValue());
        }
    }

    public final Long getAppRestartRecoverPublishTaskTime() {
        return this.appRestartRecoverPublishTaskTime;
    }

    public final Long getClickPublishBtnTime() {
        return this.clickPublishBtnTime;
    }

    public final Long getClickSaveDraftBtnTime() {
        return this.clickSaveDraftBtnTime;
    }

    public final Long getClickStoryPublishBtnTime() {
        return this.clickStoryPublishBtnTime;
    }

    public final Long getEnterEditPageTime() {
        return this.enterEditPageTime;
    }

    public final Long getEnterPublishPageTime() {
        return this.enterPublishPageTime;
    }

    public final Long getPrePublishTaskStartTime() {
        return this.prePublishTaskStartTime;
    }

    public final Long getPreSyntheticTaskStartTime() {
        return this.preSyntheticTaskStartTime;
    }

    public final Long getPublishTaskCreateAwemeStartTime() {
        return this.publishTaskCreateAwemeStartTime;
    }

    public final Long getPublishTaskFinishTime() {
        return this.publishTaskFinishTime;
    }

    public final Long getPublishTaskStartTime() {
        return this.publishTaskStartTime;
    }

    public final Long getPublishTaskUploadFinishTime() {
        return this.publishTaskUploadFinishTime;
    }

    public PublishSafeModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAppRestartRecoverPublishTaskTime(Long l) {
        this.appRestartRecoverPublishTaskTime = l;
    }

    public final void setClickPublishBtnTime(Long l) {
        this.clickPublishBtnTime = l;
    }

    public final void setClickSaveDraftBtnTime(Long l) {
        this.clickSaveDraftBtnTime = l;
    }

    public final void setClickStoryPublishBtnTime(Long l) {
        this.clickStoryPublishBtnTime = l;
    }

    public final void setEnterEditPageTime(Long l) {
        this.enterEditPageTime = l;
    }

    public final void setEnterPublishPageTime(Long l) {
        this.enterPublishPageTime = l;
    }

    public final void setPrePublishTaskStartTime(Long l) {
        this.prePublishTaskStartTime = l;
    }

    public final void setPreSyntheticTaskStartTime(Long l) {
        this.preSyntheticTaskStartTime = l;
    }

    public final void setPublishTaskCreateAwemeStartTime(Long l) {
        this.publishTaskCreateAwemeStartTime = l;
    }

    public final void setPublishTaskFinishTime(Long l) {
        this.publishTaskFinishTime = l;
    }

    public final void setPublishTaskStartTime(Long l) {
        this.publishTaskStartTime = l;
    }

    public final void setPublishTaskUploadFinishTime(Long l) {
        this.publishTaskUploadFinishTime = l;
    }

    public PublishSafeModel(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Long l12) {
        this.enterEditPageTime = l;
        this.enterPublishPageTime = l2;
        this.clickStoryPublishBtnTime = l3;
        this.clickSaveDraftBtnTime = l4;
        this.clickPublishBtnTime = l5;
        this.prePublishTaskStartTime = l6;
        this.preSyntheticTaskStartTime = l7;
        this.publishTaskStartTime = l8;
        this.publishTaskUploadFinishTime = l9;
        this.publishTaskCreateAwemeStartTime = l10;
        this.publishTaskFinishTime = l11;
        this.appRestartRecoverPublishTaskTime = l12;
    }
}
