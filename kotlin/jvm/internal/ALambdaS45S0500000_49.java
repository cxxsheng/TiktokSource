package kotlin.jvm.internal;

import X.AbstractActivityC763900Tr7;
import X.AbstractC716790RxK;
import X.C1897580zN3;
import X.C1ETO;
import X.C1ETU;
import X.C1ETW;
import X.C1ETX;
import X.C716760RxH;
import X.C763960TrD;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ALambdaS45S0500000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0500000_49 aLambdaS45S0500000_49, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1ETU.bl1((C1ETO) aLambdaS45S0500000_49.l1, (C1ETU) aLambdaS45S0500000_49.l4, (C1ETW) aLambdaS45S0500000_49.l0, (C1ETW) aLambdaS45S0500000_49.l3, (C1ETX) aLambdaS45S0500000_49.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0500000_49 aLambdaS45S0500000_49, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse == null || baseResponse.status_code != 0) {
            C1ETU.bl1((C1ETO) aLambdaS45S0500000_49.l1, (C1ETU) aLambdaS45S0500000_49.l4, (C1ETW) aLambdaS45S0500000_49.l0, (C1ETW) aLambdaS45S0500000_49.l3, (C1ETX) aLambdaS45S0500000_49.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S0500000_49 aLambdaS45S0500000_49, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        final AbstractActivityC763900Tr7 abstractActivityC763900Tr7 = (AbstractActivityC763900Tr7) aLambdaS45S0500000_49.l4;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C763960TrD.class, null, new AbstractC716790RxK<C763960TrD>() { // from class: X.0Tvb
            @Override // X.AbstractC716790RxK
            public final C763960TrD LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC763900Tr7.j;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final C1897580zN3 c1897580zN3 = (C1897580zN3) aLambdaS45S0500000_49.l3;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C1897580zN3.class, null, new AbstractC716790RxK<C1897580zN3>() { // from class: X.1Duz
            @Override // X.AbstractC716790RxK
            public final C1897580zN3 LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return c1897580zN3;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final IChapterEditData iChapterEditData = (IChapterEditData) aLambdaS45S0500000_49.l0;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(IChapterEditData.class, null, new AbstractC716790RxK<IChapterEditData>() { // from class: X.0RzP
            @Override // X.AbstractC716790RxK
            public final IChapterEditData LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return iChapterEditData;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final AbstractActivityC763900Tr7 abstractActivityC763900Tr72 = (AbstractActivityC763900Tr7) aLambdaS45S0500000_49.l4;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(AbstractActivityC763900Tr7.class, null, new AbstractC716790RxK<AbstractActivityC763900Tr7>() { // from class: X.1Dv0
            @Override // X.AbstractC716790RxK
            public final AbstractActivityC763900Tr7 LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC763900Tr72;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final VideoChapterManager videoChapterManager = (VideoChapterManager) aLambdaS45S0500000_49.l1;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(InterfaceC1897460zMr.class, null, new AbstractC716790RxK<InterfaceC1897460zMr>() { // from class: X.1Dv2
            @Override // X.AbstractC716790RxK
            public final InterfaceC1897460zMr LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return videoChapterManager.h;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final ChapterMob chapterMob = (ChapterMob) aLambdaS45S0500000_49.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(ChapterMob.class, null, new AbstractC716790RxK<ChapterMob>() { // from class: X.1Dv3
            @Override // X.AbstractC716790RxK
            public final ChapterMob LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return chapterMob;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final VideoChapterManager videoChapterManager2 = (VideoChapterManager) aLambdaS45S0500000_49.l1;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(VideoChapterManager.class, null, new AbstractC716790RxK<VideoChapterManager>() { // from class: X.1Dv4
            @Override // X.AbstractC716790RxK
            public final VideoChapterManager LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return videoChapterManager2;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final VideoChapterManager videoChapterManager3 = (VideoChapterManager) aLambdaS45S0500000_49.l1;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(InterfaceC1897500zMv.class, null, new AbstractC716790RxK<InterfaceC1897500zMv>() { // from class: X.1Dv1
            @Override // X.AbstractC716790RxK
            public final InterfaceC1897500zMv LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNull(videoChapterManager3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.chapter.IChapterManager");
                return videoChapterManager3;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0500000_49(C1ETO c1eto, C1ETU c1etu, C1ETW c1etw, C1ETW c1etw2, C1ETX c1etx, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1eto;
        this.l4 = c1etu;
        this.l0 = c1etw;
        this.l3 = c1etw2;
        this.l2 = c1etx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0500000_49(AbstractActivityC763900Tr7 abstractActivityC763900Tr7, C1897580zN3 c1897580zN3, IChapterEditData iChapterEditData, VideoChapterManager videoChapterManager, ChapterMob chapterMob, int i) {
        super(1);
        this.$t = i;
        this.l4 = abstractActivityC763900Tr7;
        this.l3 = c1897580zN3;
        this.l0 = iChapterEditData;
        this.l1 = videoChapterManager;
        this.l2 = chapterMob;
    }
}
