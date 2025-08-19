package com.bytedance.ies.ugc.aweme.slides.repository;

import X.C1660370tCS;
import X.InterfaceC1660390tCU;
import X.InterfaceC1660450tCa;
import Y.AConsumerS114S0100000_27;
import com.bytedance.ies.ugc.aweme.slides.api.SlidesClipsApi;
import com.bytedance.ies.ugc.aweme.slides.api.SlidesClipsParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ClipPagingStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesClipsRepository implements InterfaceC1660390tCU {
    public final C1660370tCS LIZ;
    public boolean LIZIZ;
    public final CompositeDisposable LIZJ;
    public volatile boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;

    @Override // X.InterfaceC1660390tCU
    public final void onClear() {
        this.LIZIZ = false;
        this.LIZLLL = false;
        this.LIZJ.clear();
    }

    public SlidesClipsRepository(C1660370tCS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZJ = new CompositeDisposable();
        this.LJ = true;
        this.LJFF = params.LIZJ;
        this.LJI = params.LIZLLL;
    }

    @Override // X.InterfaceC1660390tCU
    public final void bind(Aweme aweme) {
        int i;
        ClipPagingStruct clipPagingStruct;
        ClipPagingStruct clipPagingStruct2;
        ClipPagingStruct clipPagingStruct3;
        boolean z = true;
        this.LIZIZ = true;
        this.LIZ.LIZIZ = aweme;
        int i2 = 0;
        if (aweme == null || (clipPagingStruct3 = aweme.clipPaging) == null || !clipPagingStruct3.hasMore) {
            z = false;
        }
        this.LJ = z;
        if (aweme != null && (clipPagingStruct2 = aweme.clipPaging) != null) {
            i = clipPagingStruct2.nextCursor;
        } else {
            i = 0;
        }
        this.LJFF = i;
        if (aweme != null && (clipPagingStruct = aweme.clipPaging) != null) {
            i2 = clipPagingStruct.direct;
        }
        this.LJI = i2;
    }

    @Override // X.InterfaceC1660390tCU
    public final void LIZ(InterfaceC1660450tCa interfaceC1660450tCa) {
        String aid;
        if (this.LIZIZ && this.LJ && !this.LIZLLL) {
            this.LIZLLL = true;
            Aweme aweme = this.LIZ.LIZIZ;
            if (aweme != null) {
                SlidesClipsApi slidesClipsApi = SlidesClipsApi.LIZ;
                SlidesClipsParam slidesClipsParam = new SlidesClipsParam();
                Aweme aweme2 = this.LIZ.LIZIZ;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                slidesClipsParam.awemeId(aid);
                slidesClipsParam.direction(this.LJI);
                slidesClipsParam.nextCursor(this.LJFF);
                this.LIZJ.add(slidesClipsApi.getClips(slidesClipsParam).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS256S0300000_33(this, aweme, interfaceC1660450tCa, 2), 4), new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(this, 3), 4)));
            }
        }
    }
}
