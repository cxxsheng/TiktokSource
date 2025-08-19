package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S4000000_12 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S4000000_12 aLambdaS2S4000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS2S4000000_12.s2);
        creativeMobEvent.appendParam("acc_url", aLambdaS2S4000000_12.s1);
        creativeMobEvent.appendParam("acc_path", aLambdaS2S4000000_12.s0);
        creativeMobEvent.appendParam("acc_type", aLambdaS2S4000000_12.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S4000000_12 aLambdaS2S4000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(aLambdaS2S4000000_12.s0, 146)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS3S3000000_12(aLambdaS2S4000000_12.s2, aLambdaS2S4000000_12.s1, aLambdaS2S4000000_12.s3, 4)));
        creation.setPublish(CreationDslKt.publish(AFLambdaS365S0000000_12.get$arr$(782)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S4000000_12 aLambdaS2S4000000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.setCreationId(aLambdaS2S4000000_12.s2);
        videoComposer.setCover(null);
        videoComposer.setLandingBack(false);
        videoComposer.canvas(new ALambdaS63S1000000_12(aLambdaS2S4000000_12.s0, 143));
        videoComposer.music(AFLambdaS365S0000000_12.get$arr$(777));
        videoComposer.bizData(AFLambdaS365S0000000_12.get$arr$(778));
        videoComposer.mob(new ALambdaS22S2000000_12(aLambdaS2S4000000_12.s1, aLambdaS2S4000000_12.s3, 22));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S4000000_12(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 0: goto L1e;
                case 1: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s2 = r4
            r1.s1 = r5
            r1.s3 = r6
            r0 = 1
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.s2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r1.s3 = r6
            r0 = 1
            goto Lf
        L1e:
            r1 = r2
            r1.s2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r1.s3 = r6
            r0 = 1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S4000000_12.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
