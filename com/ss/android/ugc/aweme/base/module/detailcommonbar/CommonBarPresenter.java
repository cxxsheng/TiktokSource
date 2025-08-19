package com.ss.android.ugc.aweme.base.module.detailcommonbar;

import X.AbstractC1071590dso;
import X.C1071740dt3;
import X.C1074580dxd;
import X.C1079290e5E;
import X.C965500b7h;
import X.InterfaceC1064490dhM;
import X.InterfaceC1074520dxX;
import X.InterfaceC2206021BFl;
import android.view.View;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import java.util.List;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public class CommonBarPresenter extends AbstractC1071590dso implements InterfaceC2206021BFl, OnBreakPointChangeListener {
    public CommonBarView i;
    public final Lazy j;
    public final InterfaceC1074520dxX k;
    public Observer<BreakPointUpdate> l;

    /* renamed from: m, reason: collision with root package name */
    public Triple<SuggestOneWord, SuggestWord, C1074580dxd> f8622m;

    @Override // X.InterfaceC2206021BFl
    public final View LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC2206021BFl
    public final float LJIIL() {
        return 0.0f;
    }

    public int LJJJJ() {
        throw null;
    }

    public void LJJJJI(boolean z, boolean z2, boolean z3) {
        throw null;
    }

    @Override // X.InterfaceC2206021BFl
    public final void onHidden() {
    }

    @Override // X.InterfaceC2206021BFl
    public final View LJI() {
        return LJJIFFI();
    }

    @Override // X.InterfaceC2206021BFl
    public final Object LJIIZILJ() {
        return LJJJI().getAid();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.k.cancel();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.l;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
    }

    @Override // X.InterfaceC2206021BFl
    public final String getGroupId() {
        return String.valueOf(LJJJ().hashCode());
    }

    public CommonBarPresenter() {
        C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
        this.j = c1079290e5E.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1064490dhM.class), new ALambdaS855S0100000_24(this, 185));
        this.k = c1079290e5E.LIZLLL();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        CommonBarView commonBarView = (CommonBarView) LJJII(R.id.whk);
        Intrinsics.checkNotNullParameter(commonBarView, "<set-?>");
        this.i = commonBarView;
    }

    @Override // X.InterfaceC2206021BFl
    public final void LJJIIZI() {
        List<C965500b7h> listLIZIZ = C1071740dt3.LIZIZ(LJJJI());
        if (listLIZIZ != null) {
            for (C965500b7h c965500b7h : listLIZIZ) {
                String strLIZJ = c965500b7h.LIZJ();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL().getEventType());
                eventMapBuilderNewBuilder.appendParam("previous_page", LJJIJL().getEventType());
                eventMapBuilderNewBuilder.appendParam(c965500b7h.LIZIZ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZJ, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter", "com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter", "mobEventShow", "()V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x053c  */
    @Override // X.AbstractC1077990e38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 1525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter.LJJIIJZLJL():void");
    }

    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    public final void onChange(BreakPointUpdate breakPointUpdate) {
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        PhotosService photosService = PhotosService.LIZIZ;
        LJJJJI(photosService.LJJLIIIJJI(), photosService.LJIIJJI(), photosService.LJJIIZI());
    }
}
