package com.ss.android.ugc.aweme.feed.widget.extendarea.adapter;

import X.AbstractC923030a1C;
import X.AbstractC924020a2n;
import X.C09E0;
import X.C922050Zzc;
import X.C923480a1v;
import X.InterfaceC923930a2e;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdkapi.depend.model.live.ECPreviewExtendAreaExtra;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendAreaConfig;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendViewFlipper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ShoppingSlideChangeAdapter implements InterfaceC923930a2e {
    public final ExtendViewFlipper LIZ;
    public final VHPreviewContext LIZIZ;
    public Aweme LIZJ;
    public Room LIZLLL;
    public long LJ;
    public final ArrayList<PreviewExtendArea> LJFF = new ArrayList<>();
    public int LJI;
    public Disposable LJII;

    @Override // X.InterfaceC923930a2e
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC923930a2e
    public final void onResume() {
    }

    @Override // X.InterfaceC923930a2e
    public final void LIZIZ() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJ();
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LIZJ() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJFF();
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void onPause() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJ();
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LJFF() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJ();
        }
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = null;
    }

    @Override // X.InterfaceC923930a2e
    public final void unBind() {
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = null;
        this.LJ = 0L;
        this.LJFF.clear();
        this.LJI = 0;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null) {
            extendViewFlipper.LIZJ();
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LIZ() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJFF();
        }
        long j = this.LJ;
        if (j > 0) {
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            observableCompat.getClass();
            this.LJII = ObservableCompat.LIZJ(j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 521), 194), new AConsumerS109S0100000_22((Function1) AFLambdaS356S0000000_4.get$arr$(325), 194));
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LJI(PreviewExtendArea previewExtendArea) {
        PreviewExposeData previewExposeData;
        Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
        LJII(previewExtendArea);
        Room room = this.LIZLLL;
        if (room != null && (previewExposeData = room.exposeData) != null) {
            previewExposeData.setPreviewExtend(previewExtendArea);
        }
    }

    public final void LJII(PreviewExtendArea previewExtendArea) {
        Object objCreateFailure;
        long jLIZ;
        C923480a1v ecom;
        List<PreviewExtendArea> listLIZIZ;
        C923480a1v ecom2;
        String extraBusiness;
        this.LJFF.clear();
        this.LJI = 0;
        if (previewExtendArea != null) {
            this.LJFF.add(previewExtendArea);
        }
        Object obj = null;
        try {
            Gson gsonLIZ = C09E0.LIZ();
            if (previewExtendArea != null) {
                extraBusiness = previewExtendArea.getExtraBusiness();
            } else {
                extraBusiness = null;
            }
            objCreateFailure = (ECPreviewExtendAreaExtra) gsonLIZ.fromJson(extraBusiness, ECPreviewExtendAreaExtra.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.ext8.ada.ShoppingSlideChangeAdapter", "updateExtendAreaList", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        ECPreviewExtendAreaExtra eCPreviewExtendAreaExtra = (ECPreviewExtendAreaExtra) obj;
        if (eCPreviewExtendAreaExtra != null && (ecom2 = eCPreviewExtendAreaExtra.getEcom()) != null) {
            jLIZ = ecom2.LIZ();
        } else {
            jLIZ = 0;
        }
        this.LJ = jLIZ;
        if (eCPreviewExtendAreaExtra != null && (ecom = eCPreviewExtendAreaExtra.getEcom()) != null && (listLIZIZ = ecom.LIZIZ()) != null) {
            this.LJFF.addAll(listLIZIZ);
        }
    }

    public ShoppingSlideChangeAdapter(ExtendViewFlipper extendViewFlipper, VHPreviewContext vHPreviewContext) {
        this.LIZ = extendViewFlipper;
        this.LIZIZ = vHPreviewContext;
    }

    @Override // X.InterfaceC923930a2e
    public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
        Room room;
        PreviewExtendArea previewExtend;
        AbstractC923030a1C abstractC923030a1CLIZ;
        Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
        if (aweme == null) {
            return;
        }
        this.LIZJ = aweme;
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            this.LIZLLL = room;
            PreviewExposeData previewExposeData = room.exposeData;
            String str = null;
            if (previewExposeData != null) {
                previewExtend = previewExposeData.getPreviewExtend();
            } else {
                previewExtend = null;
            }
            LJII(previewExtend);
            AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
            if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                PreviewExtendArea previewExtendArea = (PreviewExtendArea) CollectionsKt___CollectionsKt.getOrNull(this.LJFF, this.LJI);
                VHPreviewContext vHPreviewContext = this.LIZIZ;
                if (vHPreviewContext != null) {
                    str = vHPreviewContext.j;
                }
                abstractC923030a1CLIZ.LIZ(previewExtendArea, aweme, str);
                ExtendViewFlipper extendViewFlipper = this.LIZ;
                if (extendViewFlipper != null) {
                    extendViewFlipper.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                }
            }
        }
    }
}
