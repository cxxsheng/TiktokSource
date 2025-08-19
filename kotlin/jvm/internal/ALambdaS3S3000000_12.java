package kotlin.jvm.internal;

import X.C2268221DjV;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS3S3000000_12 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("text", aLambdaS3S3000000_12.s2);
        creativeMobEvent.appendParam("shoot_way", aLambdaS3S3000000_12.s0);
        creativeMobEvent.appendParam("tabName", aLambdaS3S3000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        activity.setActivityVideoType(aLambdaS3S3000000_12.s2);
        activity.setActivityExtraJson(aLambdaS3S3000000_12.s0);
        activity.setActivityMobJson(aLambdaS3S3000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        activity.setActivityVideoType(aLambdaS3S3000000_12.s2);
        activity.setActivityExtraJson(aLambdaS3S3000000_12.s0);
        activity.setActivityMobJson(aLambdaS3S3000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS3S3000000_12.s2);
        bizData.setEnterFrom(aLambdaS3S3000000_12.s2);
        String str = aLambdaS3S3000000_12.s1;
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            bizData.getPublishTrackJson().put("shaidan_source_page", aLambdaS3S3000000_12.s1);
        }
        bizData.activity(new ALambdaS63S1000000_12(aLambdaS3S3000000_12.s0, 32));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS3S3000000_12.s2);
        bizData.setEnterFrom(aLambdaS3S3000000_12.s1);
        bizData.setCreationId(aLambdaS3S3000000_12.s0);
        bizData.setContentType("origin_text");
        bizData.setRequestCode(12350);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        String strRelease;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS3S3000000_12.s1);
        bizData.setEnterFrom(aLambdaS3S3000000_12.s0);
        if (TextUtils.isEmpty(aLambdaS3S3000000_12.s2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_announce_submit_");
            sb.append(aLambdaS3S3000000_12.s0);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS3S3000000_12.s2;
        }
        bizData.setShootWay(strRelease);
        bizData.setEnterMethod(aLambdaS3S3000000_12.s0);
        bizData.setShootEnterFrom("live_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.hotspot(new ALambdaS22S2000000_12(aLambdaS3S3000000_12.s1, aLambdaS3S3000000_12.s2, 0));
        String str = aLambdaS3S3000000_12.s0;
        if (str != null && str.length() != 0) {
            publish.challenge(new ALambdaS63S1000000_12(aLambdaS3S3000000_12.s0, 5));
        } else {
            String str2 = aLambdaS3S3000000_12.s1;
            if (str2 != null && str2.length() != 0) {
                publish.text(new ALambdaS63S1000000_12(aLambdaS3S3000000_12.s1, 7));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str = aLambdaS3S3000000_12.s2;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        String str2 = aLambdaS3S3000000_12.s1;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("click_area", aLambdaS3S3000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str = aLambdaS3S3000000_12.s2;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        String str2 = aLambdaS3S3000000_12.s1;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("click_area", aLambdaS3S3000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS3S3000000_12 aLambdaS3S3000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str = aLambdaS3S3000000_12.s2;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        String str2 = aLambdaS3S3000000_12.s1;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("click_area", aLambdaS3S3000000_12.s0);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS3S3000000_12(java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 0: goto L23;
                case 1: goto L1a;
                case 2: goto L11;
                case 3: goto L11;
                case 4: goto L5;
                case 5: goto L11;
                case 6: goto L11;
                case 7: goto L11;
                case 8: goto L1a;
                case 9: goto L1a;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s2 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.s2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Ld
        L1a:
            r1 = r2
            r1.s2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
            goto Ld
        L23:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.s2 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S3000000_12.<init>(java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
