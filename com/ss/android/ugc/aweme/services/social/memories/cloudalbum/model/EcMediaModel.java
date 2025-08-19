package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.security.SecureRandom;

/* loaded from: classes5.dex */
public class EcMediaModel extends MediaModel {
    public boolean deleteOnEnd;
    public boolean isValid;
    public boolean needCopy;
    public long takenMs;

    public boolean getDeleteOnEnd() {
        return this.deleteOnEnd;
    }

    public boolean getNeedCopy() {
        return this.needCopy;
    }

    public long getTakenMs() {
        return this.takenMs;
    }

    public boolean isValid() {
        return this.isValid;
    }

    public static long generateId() {
        return new SecureRandom().nextInt() - 2147483647L;
    }

    public EcMediaModel setNeedCopy(boolean z) {
        this.needCopy = z;
        return this;
    }

    public EcMediaModel setNeedDeleteOnEnd(boolean z) {
        this.deleteOnEnd = z;
        return this;
    }

    public EcMediaModel setValid(boolean z) {
        this.isValid = z;
        return this;
    }

    public static long getTakenMs(MediaModel mediaModel) {
        long date = mediaModel.getDate() * 1000;
        long modify = mediaModel.getModify() * 1000;
        if (date <= 0) {
            date = System.currentTimeMillis();
        }
        if (modify <= 0) {
            modify = date;
        }
        return Math.max(date, modify);
    }

    public static EcMediaModel createFromMediaStore(MediaModel mediaModel) {
        return new EcMediaModel(mediaModel.getId(), mediaModel.getFileLocalUriPath(), getTakenMs(mediaModel), mediaModel.getDuration(), mediaModel.getMimeType(), mediaModel.getWidth(), mediaModel.getHeight(), mediaModel.getRotateDegree(), mediaModel.getFileSize());
    }

    public static EcMediaModel createFromOtherSource(String str, long j) {
        EcMediaModel ecMediaModel = new EcMediaModel(generateId(), str, j);
        ecMediaModel.setNeedCopy(true);
        return ecMediaModel;
    }

    public EcMediaModel(long j, String str, long j2) {
        super(j);
        setFileLocalUriPath(str);
        this.takenMs = j2;
    }

    public static EcMediaModel createFromOtherSource(String str, long j, long j2, String str2, int i, int i2, int i3, long j3) {
        EcMediaModel ecMediaModel = new EcMediaModel(generateId(), str, j, j2, str2, i, i2, i3, j3);
        ecMediaModel.setNeedCopy(true);
        return ecMediaModel;
    }

    public static EcMediaModel createFromMediaStore(long j, String str, long j2, long j3, String str2, int i, int i2, int i3, long j4) {
        return new EcMediaModel(j, str, j2, j3, str2, i, i2, i3, j4);
    }

    public EcMediaModel(long j, String str, long j2, long j3, String str2, int i, int i2, int i3, long j4) {
        super(j);
        setFileLocalUriPath(str);
        setDuration(j3);
        setMimeType(str2);
        setWidth(i);
        setHeight(i2);
        setRotateDegree(i3);
        this.takenMs = j2;
        this.isValid = true;
        setFileSize(j4);
    }
}
