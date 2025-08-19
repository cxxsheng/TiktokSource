package com.ss.android.ugc.aweme.shortvideo.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PublishBehaviorModel {
    public final String code;
    public int idIndex;
    public final String info;
    public final String publishId;
    public final String stage;
    public final long timeStamp;
    public final BehaviorType type;

    public final String getCode() {
        return this.code;
    }

    public final int getIdIndex() {
        return this.idIndex;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getPublishId() {
        return this.publishId;
    }

    public final String getStage() {
        return this.stage;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final BehaviorType getType() {
        return this.type;
    }

    public final String getSimpleTime() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-HHmmss", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC+0"));
        String str = simpleDateFormat.format(new Date(this.timeStamp));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void setIdIndex(int i) {
        this.idIndex = i;
    }

    public PublishBehaviorModel(long j, String publishId, BehaviorType type, String stage, String code, String info) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(info, "info");
        this.timeStamp = j;
        this.publishId = publishId;
        this.type = type;
        this.stage = stage;
        this.code = code;
        this.info = info;
        this.idIndex = -1;
    }
}
