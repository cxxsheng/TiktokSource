package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.camera.ModeDsl;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS2S3000000_9 extends Lambda implements Function1 {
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
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("role_id", aLambdaS2S3000000_9.s2);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS2S3000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS2S3000000_9.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS2S3000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS2S3000000_9.s2);
        creativeMobEvent.appendParam("lora_ai_ugc_type", aLambdaS2S3000000_9.s0);
        creativeMobEvent.appendParam("prop_id", aLambdaS2S3000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cancel_type", aLambdaS2S3000000_9.s0);
        creativeMobEvent.appendParam("click_type", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S3000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("text_template_id", aLambdaS2S3000000_9.s0);
        creativeMobEvent.appendParam("template_tab", aLambdaS2S3000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS2S3000000_9.s0);
        creativeMobEvent.appendParam("role_id", aLambdaS2S3000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS2S3000000_9.s2);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS2S3000000_9.s0);
        creativeMobEvent.appendParam("key_words", aLambdaS2S3000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_enter_from", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS2S3000000_9.s2);
        creativeMobEvent.appendParam("creation_id", aLambdaS2S3000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        HashMap map = new HashMap();
        String str = aLambdaS2S3000000_9.s1;
        String str2 = aLambdaS2S3000000_9.s0;
        String str3 = aLambdaS2S3000000_9.s2;
        map.put("state", ProfileManager.VERSION);
        map.put("aweme_id", str);
        map.put("album_id", str2);
        map.put("episode_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_pre_load_aweme_request", map, "com.ss.android.ugc.aweme.RelatedVideoServiceImpl", "com.ss.android.ugc.aweme.RelatedVideoServiceImpl$preloadLongVideoAweme$3", "invoke", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        HashMap map = new HashMap();
        String str = aLambdaS2S3000000_9.s1;
        String str2 = aLambdaS2S3000000_9.s0;
        String str3 = aLambdaS2S3000000_9.s2;
        map.put("state", "2");
        map.put("aweme_id", str);
        map.put("album_id", str2);
        map.put("episode_id", str3);
        map.put("error", ((Throwable) obj).toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_pre_load_aweme_request", map, "com.ss.android.ugc.aweme.RelatedVideoServiceImpl", "com.ss.android.ugc.aweme.RelatedVideoServiceImpl$preloadLongVideoAweme$4", "invoke", "(Ljava/lang/Throwable;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("role_id_list", CollectionsKt__CollectionsJVMKt.listOf(aLambdaS2S3000000_9.s2));
        creativeMobEvent.appendParam("enter_from", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS2S3000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("click_type", aLambdaS2S3000000_9.s0);
        creativeMobEvent.appendParam("creation_id", aLambdaS2S3000000_9.s1);
        creativeMobEvent.appendParam("music_id", aLambdaS2S3000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS2S3000000_9.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        String str3 = aLambdaS2S3000000_9.s0;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("music_id", str3);
        String str4 = aLambdaS2S3000000_9.s2;
        if (str4 != null) {
            str2 = str4;
        }
        creativeMobEvent.appendParam("shoot_way", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setCurrentMode(aLambdaS2S3000000_9.s1);
        mode.setAllowMode(CollectionsKt__CollectionsKt.mutableListOf(aLambdaS2S3000000_9.s0, aLambdaS2S3000000_9.s2, aLambdaS2S3000000_9.s1));
        mode.setSubModeIndicator(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(aLambdaS2S3000000_9.s1, aLambdaS2S3000000_9.s2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S3000000_9 aLambdaS2S3000000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(new ALambdaS2S3000000_9(aLambdaS2S3000000_9.s1, aLambdaS2S3000000_9.s0, aLambdaS2S3000000_9.s2, 2));
        camera.feature(AFLambdaS362S0000000_9.get$arr$(140));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S3000000_9(java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 0: goto L2c;
                case 1: goto L2c;
                case 2: goto L2c;
                case 3: goto L2c;
                case 4: goto L23;
                case 5: goto L1a;
                case 6: goto L2c;
                case 7: goto L2c;
                case 8: goto L23;
                case 9: goto L11;
                case 10: goto L5;
                case 11: goto L5;
                case 12: goto L2c;
                case 13: goto L1a;
                case 14: goto L2c;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.s1 = r3
            r1.s2 = r4
            r1.s0 = r5
            r0 = 1
            goto Ld
        L1a:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.s2 = r5
            r0 = 1
            goto Ld
        L23:
            r1 = r2
            r1.s2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
            goto Ld
        L2c:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s2 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S3000000_9.<init>(java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
