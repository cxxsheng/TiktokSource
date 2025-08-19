package com.ss.android.ugc.aweme.o.oseekbar.model;

import X.C1387380m69;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes24.dex */
public final class OSeekbarConfig implements QModel {
    public Integer b;
    public boolean e;
    public boolean j;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11465m;
    public boolean n;
    public boolean o;
    public TimeDescConfig p;
    public ChapterConfig q;
    public FramePreviewConfig r;
    public C1387380m69 s;
    public final TotalSeekbarConfig a = new TotalSeekbarConfig();
    public final List<QIPresenter> c = new ArrayList();
    public final List<QUIModule> d = new ArrayList();
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;
    public boolean i = true;
    public boolean k = true;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final TotalSeekbarConfig getSeekbarConfig() {
        return this.a;
    }

    public final ChapterConfig getChapterConfig() {
        if (this.h) {
            if (this.q == null) {
                this.q = new ChapterConfig();
            }
            return this.q;
        }
        return null;
    }

    public final FramePreviewConfig getFramePreviewConfig() {
        if (this.i) {
            if (this.r == null) {
                this.r = new FramePreviewConfig();
            }
            return this.r;
        }
        return null;
    }

    public final TimeDescConfig getTimeDescConfig() {
        if (this.g) {
            if (this.p == null) {
                this.p = new TimeDescConfig();
            }
            return this.p;
        }
        return null;
    }

    public final void setUseChapter(boolean z) {
        this.h = z;
    }

    public final void setUseFramePreview(boolean z) {
        this.i = z;
    }

    public final void setUseTimeDesc(boolean z) {
        this.g = z;
    }
}
