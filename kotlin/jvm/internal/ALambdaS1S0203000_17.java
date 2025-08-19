package kotlin.jvm.internal;

import X.C677710QbO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS1S0203000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0203000_17 aLambdaS1S0203000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS1S0203000_17.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(Integer.toHexString(aLambdaS1S0203000_17.i2));
        eventMapBuilderLIZ.appendParam("color", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        eventMapBuilderLIZ.appendParam("is_text_template_used", ((VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1) aLambdaS1S0203000_17.l1).LJIIZILJ());
        eventMapBuilderLIZ.appendParam("mix_type", C677710QbO.LIZ(aLambdaS1S0203000_17.i4, aLambdaS1S0203000_17.i3, 0));
        if (((VideoTextStickerInputLayoutHelper) aLambdaS1S0203000_17.l0).LIZ.getShortVideoContext().getEditReportModel().getRealFromDraft()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_draft", str);
        eventMapBuilderLIZ.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0203000_17 aLambdaS1S0203000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS1S0203000_17.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(aLambdaS1S0203000_17.i3);
        eventMapBuilderLIZ.appendParam("text_style", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        eventMapBuilderLIZ.appendParam("is_text_template_used", ((VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1) aLambdaS1S0203000_17.l1).LJIIZILJ());
        eventMapBuilderLIZ.appendParam("mix_type", C677710QbO.LIZ(aLambdaS1S0203000_17.i4, aLambdaS1S0203000_17.i2, 0));
        if (((VideoTextStickerInputLayoutHelper) aLambdaS1S0203000_17.l0).LIZ.getShortVideoContext().getEditReportModel().getRealFromDraft()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_draft", str);
        eventMapBuilderLIZ.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S0203000_17(com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper r3, int r4, com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1 r5, int r6, int r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            if (r8 == 0) goto L14
            r1 = r2
            r1.l0 = r3
            r1.i3 = r4
            r1.l1 = r5
            r1.i4 = r6
            r1.i2 = r7
            r0 = 1
        L10:
            r1.<init>(r0)
            return
        L14:
            r1 = r2
            r1.l0 = r3
            r1.i2 = r4
            r1.l1 = r5
            r1.i4 = r6
            r1.i3 = r7
            r0 = 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0203000_17.<init>(com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper, int, com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1, int, int, int):void");
    }
}
