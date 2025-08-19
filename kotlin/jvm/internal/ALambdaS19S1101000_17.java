package kotlin.jvm.internal;

import X.InterfaceC744940T3x;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ALambdaS19S1101000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S1101000_17 aLambdaS19S1101000_17, Object obj) {
        final Boolean checkResult = (Boolean) obj;
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        final String str = aLambdaS19S1101000_17.s0;
        final int i = aLambdaS19S1101000_17.i2;
        final AwemeDraft awemeDraft = (AwemeDraft) aLambdaS19S1101000_17.l1;
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0SFW
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Bitmap> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (checkResult.booleanValue()) {
                    Bitmap bitmapLJIJJLI = AwemeDraftExtension.LJIJJLI(i, str);
                    if (bitmapLJIJJLI != null && (!bitmapLJIJJLI.isRecycled())) {
                        CoverPublishModel coverPublishModelLJJII = awemeDraft.LJJII();
                        if (coverPublishModelLJJII != null) {
                            bitmapLJIJJLI = coverPublishModelLJJII.getEffectTextModel().mergeCoverText(bitmapLJIJJLI);
                        }
                        emitter.onNext(bitmapLJIJJLI);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("draft load cover file decodeFile error ");
                    sb.append(str);
                    emitter.onError(new IllegalArgumentException(StringBuilderCache.release(sb)));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("draft load cover file not exist or format error ");
                sb2.append(str);
                emitter.onError(new IllegalArgumentException(StringBuilderCache.release(sb2)));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1101000_17 aLambdaS19S1101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL((InterfaceC744940T3x) aLambdaS19S1101000_17.l1);
        eventMapBuilderLJJIJIIJIL.appendParam("save_type", aLambdaS19S1101000_17.s0);
        eventMapBuilderLJJIJIIJIL.appendParam("is_adjust_range", aLambdaS19S1101000_17.i2);
        creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS19S1101000_17 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S1101000_17.invoke$2(kotlin.jvm.internal.ALambdaS19S1101000_17, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1101000_17(InterfaceC744940T3x interfaceC744940T3x, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = interfaceC744940T3x;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1101000_17(String str, int i, AwemeDraft awemeDraft, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1101000_17(PublishData publishData, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = publishData;
        this.s0 = str;
        this.i2 = i;
    }
}
