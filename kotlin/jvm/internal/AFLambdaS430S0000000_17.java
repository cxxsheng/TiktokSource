package kotlin.jvm.internal;

import X.C0S2H;
import X.C2268221DjV;
import X.C545340LKf;
import X.C545480LKt;
import X.C709710Rlu;
import X.InterfaceC726840SWh;
import X.InterfaceC744660T2v;
import android.app.Activity;
import android.content.Intent;
import android.graphics.PointF;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.jedi.arch.BaseJediView;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AFLambdaS430S0000000_17 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(17);
    public final int $t;

    public static AFLambdaS430S0000000_17 get$arr$(int i) {
        AFLambdaS430S0000000_17 aFLambdaS430S0000000_17 = (AFLambdaS430S0000000_17) arr$.get(i);
        if (aFLambdaS430S0000000_17 != null) {
            return aFLambdaS430S0000000_17;
        }
        arr$.compareAndSet(i, null, new AFLambdaS430S0000000_17(i));
        return (AFLambdaS430S0000000_17) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS430S0000000_17(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String[]) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((InterfaceC744660T2v) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        PointF size = (PointF) obj;
        Intrinsics.checkNotNullParameter(size, "size");
        return size;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        PointF size = (PointF) obj;
        Intrinsics.checkNotNullParameter(size, "size");
        return size;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        PointF size = (PointF) obj;
        Intrinsics.checkNotNullParameter(size, "size");
        return size;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String[]) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((InterfaceC726840SWh) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        return Integer.valueOf(((StickerItemModel) obj2).layerWeight - ((StickerItemModel) obj).layerWeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        boolean z;
        TrackPanelSlotType trackPanelSlotType = (TrackPanelSlotType) obj2;
        Intrinsics.checkNotNullParameter((NLETrackSlot) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(trackPanelSlotType, "trackPanelSlotType");
        if (trackPanelSlotType == TrackPanelSlotType.SUBTITLE_TEXT_TEMPLATE) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        return Integer.valueOf(((InteractStickerStruct) obj).getIndex() - ((InteractStickerStruct) obj2).getIndex());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        String[] renderAry = (String[]) obj;
        final InterfaceC744660T2v listener = (InterfaceC744660T2v) obj2;
        Intrinsics.checkNotNullParameter(renderAry, "renderAry");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AVServiceImpl.LIZIZ().fetchResourcesNeededByRequirements(renderAry, new IFoundationAVService.IFetchResourcesListener() { // from class: X.0T2u
            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                listener.onFailed(e);
            }

            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                listener.onSuccess(requirements);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        Runnable task = (Runnable) obj2;
        Intrinsics.checkNotNullParameter((C0S2H) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(task, "task");
        task.run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        StickerItemModel o1 = (StickerItemModel) obj;
        StickerItemModel o2 = (StickerItemModel) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Integer.valueOf(o1.startTime - o2.startTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        StickerItemModel o1 = (StickerItemModel) obj;
        StickerItemModel o2 = (StickerItemModel) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Integer.valueOf(o1.startTime - o2.startTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        String[] renderAry = (String[]) obj;
        final InterfaceC726840SWh listener = (InterfaceC726840SWh) obj2;
        Intrinsics.checkNotNullParameter(renderAry, "renderAry");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AVServiceImpl.LIZ().fetchResourcesNeededByRequirements(renderAry, new IFoundationAVService.IFetchResourcesListener() { // from class: X.0SWi
            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                listener.onFailed(e);
            }

            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                listener.onSuccess(requirements);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        C545340LKf p1 = (C545340LKf) obj;
        C545480LKt p2 = (C545480LKt) obj2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return new C709710Rlu(p1, p2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object activity, Object intent) {
        Activity activity2;
        Intent intent2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if ((activity instanceof Activity) && (activity2 = (Activity) activity) != null && (intent instanceof Intent) && (intent2 = (Intent) intent) != null) {
            C2268221DjV.LIZ().getPublishService().LJIILJJIL(activity2, intent2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS430S0000000_17 aFLambdaS430S0000000_17, Object obj, Object obj2) {
        boolean z;
        Boolean contentResult = (Boolean) obj;
        Boolean snapShotResult = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(contentResult, "contentResult");
        Intrinsics.checkNotNullParameter(snapShotResult, "snapShotResult");
        if (contentResult.booleanValue() && snapShotResult.booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
