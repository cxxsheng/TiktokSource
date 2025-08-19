package com.ttreader.tthtmlparser.dyreader;

import X.C2222871BsY;
import com.ttreader.tthtmlparser.dyreader.TTEpubDefinition;

/* loaded from: classes43.dex */
public class JavaLayoutCallback {
    public final ILayoutCallback callback_;
    public final long instance_ = nativeCreateLayoutCallback();
    public C2222871BsY resource_manager_;
    public TTEpubChapter result_chapter_;

    private native long nativeCreateLayoutCallback();

    private native void nativeDestroyLayoutCallback(long j);

    private native void nativeSetResourceCallback(long j, long j2);

    public long GetInstance() {
        return this.instance_;
    }

    public void OnLayoutFinished() {
        this.callback_.OnLayoutFinished();
    }

    public void OnRelayout() {
        this.callback_.OnRelayout();
    }

    public void OnRelayoutFinished() {
        this.callback_.OnRelayoutFinished();
    }

    public void finalize() throws Throwable {
        super.finalize();
        nativeDestroyLayoutCallback(this.instance_);
    }

    public void SetManager(C2222871BsY c2222871BsY) {
        this.resource_manager_ = c2222871BsY;
    }

    public void SetResourceCallback(long j) {
        nativeSetResourceCallback(this.instance_, j);
    }

    public JavaLayoutCallback(ILayoutCallback iLayoutCallback) {
        this.callback_ = iLayoutCallback;
    }

    public void OnChapterCreated(long j) {
        TTEpubChapter tTEpubChapter = new TTEpubChapter(j, this.resource_manager_);
        this.result_chapter_ = tTEpubChapter;
        this.callback_.OnChapterCreated(tTEpubChapter);
    }

    public int OnPageLayout(int i, boolean z) {
        TTEpubDefinition.PageRelayout pageRelayout;
        if (this.callback_.OnPageLayout(i, z)) {
            pageRelayout = TTEpubDefinition.PageRelayout.kSuccess;
        } else {
            pageRelayout = TTEpubDefinition.PageRelayout.kRelayout;
        }
        return pageRelayout.ordinal();
    }
}
