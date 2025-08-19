package com.ss.android.ugc.aweme.shortvideo.cut.videoedit;

import X.C1AMT;
import X.InterfaceC2181821AKj;
import androidx.core.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.CutVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes42.dex */
public final class VideoEditViewModel extends ViewModel {
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Float> c = new MutableLiveData<>();
    public final MutableLiveData<Long> d = new MutableLiveData<>();
    public final MutableLiveData<Void> e = new MutableLiveData<>();
    public final MutableLiveData<Void> f = new MutableLiveData<>();
    public final MutableLiveData<Void> g = new MutableLiveData<>();
    public final MutableLiveData<Void> h = new MutableLiveData<>();
    public final MutableLiveData<Void> i = new MutableLiveData<>();
    public final MutableLiveData<Void> j = new MutableLiveData<>();
    public final MutableLiveData<Void> k = new MutableLiveData<>();
    public final MutableLiveData<Void> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Float> f12392m = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Integer>> n = new MutableLiveData<>();
    public final MutableLiveData<Void> o = new MutableLiveData<>();
    public final MutableLiveData<Void> p = new MutableLiveData<>();
    public final MutableLiveData<VideoSegment> q = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<Void> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Void> f12393t = new MutableLiveData<>();
    public final MutableLiveData<Void> u = new MutableLiveData<>();
    public final MutableLiveData<CutVideoContext> v = new MutableLiveData<>();
    public final HashMap<String, Integer> w = new HashMap<>();
    public final HashMap<String, Integer> x = new HashMap<>();
    public InterfaceC2181821AKj y;

    public final List<VideoSegment> bl1() {
        return this.v.getValue().getVideoSegmentList();
    }

    public final float el1() {
        return this.v.getValue().totalSpeed;
    }

    public final List<VideoSegment> fl1() {
        return this.v.getValue().getVideoSegmentList();
    }

    public final boolean Zk1() {
        if (this.v.getValue() == null || this.v.getValue().getVideoSegmentList() == null || this.v.getValue().getVideoSegmentList().isEmpty()) {
            return false;
        }
        VideoSegment videoSegment = this.v.getValue().getVideoSegmentList().get(0);
        if (videoSegment.g <= 0 || videoSegment.h <= 0) {
            return false;
        }
        return true;
    }

    public final void gl1(float f) {
        this.c.setValue(Float.valueOf(f));
    }

    public final void hl1(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    public final void ll1(int i) {
        this.a.setValue(Integer.valueOf(i));
    }

    public final VideoSegment dl1(int i) {
        CutVideoContext value = this.v.getValue();
        if (value == null) {
            return null;
        }
        return value.getVideoSegmentList().get(i);
    }

    public final void kl1(List<VideoSegment> list) {
        CutVideoContext cutVideoContext = new CutVideoContext();
        cutVideoContext.setVideoSegmentList(list);
        cutVideoContext.totalSpeed = RecordingSpeed.NORMAL.value();
        this.v.setValue(cutVideoContext);
    }

    public final void Yk1(List<VideoSegment> list) {
        if (!((ArrayList) list).isEmpty()) {
            CutVideoContext value = this.v.getValue();
            if (value != null) {
                value.getVideoSegmentList().addAll(list);
            }
            MutableLiveData<CutVideoContext> mutableLiveData = this.v;
            mutableLiveData.postValue(mutableLiveData.getValue());
        }
    }

    public final void al1(String str) {
        CutVideoContext value = this.v.getValue();
        if (value != null) {
            for (VideoSegment videoSegment : value.getVideoSegmentList()) {
                if (videoSegment.LJI(true).equals(str)) {
                    videoSegment.j = true;
                    return;
                }
            }
        }
    }

    public final int cl1(int i) {
        CutVideoContext value = this.v.getValue();
        if (value != null) {
            VideoSegment videoSegment = value.getVideoSegmentList().get(i);
            if (this.w.containsKey(videoSegment.LJI(true))) {
                return this.w.get(videoSegment.LJI(true)).intValue();
            }
            return 0;
        }
        return 0;
    }

    public final void il1(C1AMT c1amt, int i) {
        CutVideoContext value = this.v.getValue();
        if (value != null) {
            VideoSegment videoSegment = value.getVideoSegmentList().get(i);
            videoSegment.LJIIJJI(c1amt.LIZLLL);
            videoSegment.LJIIL(c1amt.LIZ);
            videoSegment.LJIIJ(c1amt.LIZIZ);
            videoSegment.k = c1amt.LIZJ;
            InterfaceC2181821AKj interfaceC2181821AKj = this.y;
            if (interfaceC2181821AKj != null) {
                interfaceC2181821AKj.LIZ(videoSegment);
            }
        }
    }

    public final void jl1(int i, int i2) {
        CutVideoContext value = this.v.getValue();
        if (value != null) {
            this.w.put(value.getVideoSegmentList().get(i).LJI(true), Integer.valueOf(i2));
        }
    }
}
