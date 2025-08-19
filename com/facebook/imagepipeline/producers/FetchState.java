package com.facebook.imagepipeline.producers;

import X.C1791730wcK;
import android.net.Uri;
import com.facebook.imagepipeline.image.EncodedImage;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class FetchState {
    public final Consumer<EncodedImage> mConsumer;
    public final ProducerContext mContext;
    public Map<String, String> mEncodeImageExtraInfo;
    public long mLastIntermediateResultTimeMs;
    public String mMd5;
    public boolean mNeedMd5 = true;
    public int mOnNewResultStatusFlags;
    public C1791730wcK mResponseBytesRange;

    public Consumer<EncodedImage> getConsumer() {
        return this.mConsumer;
    }

    public ProducerContext getContext() {
        return this.mContext;
    }

    public Map<String, String> getEncodeImageExtraInfo() {
        return this.mEncodeImageExtraInfo;
    }

    public long getLastIntermediateResultTimeMs() {
        return this.mLastIntermediateResultTimeMs;
    }

    public String getMd5() {
        return this.mMd5;
    }

    public int getOnNewResultStatusFlags() {
        return this.mOnNewResultStatusFlags;
    }

    public C1791730wcK getResponseBytesRange() {
        return this.mResponseBytesRange;
    }

    public boolean needMd5() {
        return this.mNeedMd5;
    }

    public String getId() {
        return this.mContext.getId();
    }

    public ProducerListener getListener() {
        return this.mContext.getListener();
    }

    public List<Uri> getBackupUris() {
        return this.mContext.getImageRequest().getBackupUris();
    }

    public Uri getUri() {
        return this.mContext.getImageRequest().getSourceUri();
    }

    public void setEncodeImageExtraInfo(Map<String, String> map) {
        this.mEncodeImageExtraInfo = map;
    }

    public void setLastIntermediateResultTimeMs(long j) {
        this.mLastIntermediateResultTimeMs = j;
    }

    public void setMd5(String str) {
        this.mMd5 = str;
    }

    public void setNeedMd5(boolean z) {
        this.mNeedMd5 = z;
    }

    public void setOnNewResultStatusFlags(int i) {
        this.mOnNewResultStatusFlags = i;
    }

    public void setResponseBytesRange(C1791730wcK c1791730wcK) {
        this.mResponseBytesRange = c1791730wcK;
    }

    public FetchState(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        this.mConsumer = consumer;
        this.mContext = producerContext;
    }
}
