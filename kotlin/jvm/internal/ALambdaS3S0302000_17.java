package kotlin.jvm.internal;

import X.C1371380lgL;
import X.C677710QbO;
import X.C733580SjJ;
import X.C734710Sl8;
import X.InterfaceC732660Shp;
import android.graphics.RectF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.nativetext.NativeTextTextStickerGestureInterceptor;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS3S0302000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0302000_17 aLambdaS3S0302000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS3S0302000_17.l1);
        eventMapBuilderLIZ.appendParam("font", ((C1371380lgL) aLambdaS3S0302000_17.l0).LIZIZ);
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        eventMapBuilderLIZ.appendParam("is_text_template_used", ((VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1) aLambdaS3S0302000_17.l2).LJIIZILJ());
        eventMapBuilderLIZ.appendParam("mix_type", C677710QbO.LIZ(aLambdaS3S0302000_17.i4, aLambdaS3S0302000_17.i3, 0));
        if (((VideoTextStickerInputLayoutHelper) aLambdaS3S0302000_17.l1).LIZ.getShortVideoContext().getEditReportModel().getRealFromDraft()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_draft", str);
        eventMapBuilderLIZ.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.tools.sticker.manager.BaseSticker, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0302000_17 aLambdaS3S0302000_17, Object obj) {
        InterfaceC732660Shp editStickerServiceApi = (InterfaceC732660Shp) obj;
        Intrinsics.checkNotNullParameter(editStickerServiceApi, "editStickerServiceApi");
        NativeTextTextStickerGestureInterceptor nativeTextTextStickerGestureInterceptor = (NativeTextTextStickerGestureInterceptor) aLambdaS3S0302000_17.l2;
        List<BaseSticker> listLJLLI = editStickerServiceApi.M6(((InfiniWindowsPreviewApi) nativeTextTextStickerGestureInterceptor.d.getValue(nativeTextTextStickerGestureInterceptor, NativeTextTextStickerGestureInterceptor.e[1])).r5().getData().getUuid()).LJLLI();
        NativeTextTextStickerGestureInterceptor nativeTextTextStickerGestureInterceptor2 = (NativeTextTextStickerGestureInterceptor) aLambdaS3S0302000_17.l2;
        int i = aLambdaS3S0302000_17.i3;
        int i2 = aLambdaS3S0302000_17.i4;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS3S0302000_17.l1;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS3S0302000_17.l0;
        Iterator<T> it = listLJLLI.iterator();
        while (it.hasNext()) {
            ?? r4 = (BaseSticker) it.next();
            RectF rectFLJJJJIZL = r4.LJJJJIZL();
            float fLJJJJLL = r4.LJJJJLL();
            C734710Sl8 c734710Sl8LJJIIZI = editStickerServiceApi.M6(((InfiniWindowsPreviewApi) nativeTextTextStickerGestureInterceptor2.d.getValue(nativeTextTextStickerGestureInterceptor2, NativeTextTextStickerGestureInterceptor.e[1])).r5().getData().getUuid()).LJJIIZI();
            float f = i;
            float f2 = i2;
            boolean zLIZ = C733580SjJ.LIZ(f, f2, fLJJJJLL, rectFLJJJJIZL);
            boolean zLJI = c734710Sl8LJJIIZI.LJI(r4, f, f2);
            if (zLIZ || zLJI) {
                if (nativeTextTextStickerGestureInterceptor2.LIZ(r4)) {
                    Intrinsics.checkNotNull(r4, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2");
                    objectRef.element = r4;
                } else {
                    booleanRef.element = true;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0302000_17(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper, C1371380lgL c1371380lgL, VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1 videoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = videoTextStickerInputLayoutHelper;
        this.l0 = c1371380lgL;
        this.l2 = videoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1;
        this.i4 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0302000_17(NativeTextTextStickerGestureInterceptor nativeTextTextStickerGestureInterceptor, NativeTextTextStickerGestureInterceptor nativeTextTextStickerGestureInterceptor2, int i, int i2, Ref.ObjectRef<TextStickerV2> objectRef, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l2 = nativeTextTextStickerGestureInterceptor;
        this.i3 = nativeTextTextStickerGestureInterceptor2;
        this.i4 = i;
        this.l1 = i2;
        this.l0 = objectRef;
    }
}
