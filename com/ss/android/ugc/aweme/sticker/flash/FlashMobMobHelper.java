package com.ss.android.ugc.aweme.sticker.flash;

import X.C1289670jYY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.data.AwemeModelManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobMobHelper {
    public static final FlashMobMobHelper LIZ = new FlashMobMobHelper();

    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f A[PHI: r11
      0x009f: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:54:0x009c, B:46:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r23, com.ss.android.ugc.aweme.feed.model.Aweme r24, com.ss.android.ugc.aweme.sticker.InteractStickerParams r25, com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r26) {
        /*
            r22 = this;
            java.lang.String r0 = "event"
            r5 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r1 = "enter_from"
            r13 = 0
            r2 = r25
            if (r2 == 0) goto Lab
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r2.LJIJ
            if (r0 == 0) goto Lab
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.logExtra
            if (r0 == 0) goto Lab
            java.lang.Object r3 = r0.get(r1)
            java.lang.String r3 = (java.lang.String) r3
        L1c:
            java.lang.String r8 = "flash_mob_detail"
            if (r2 == 0) goto L38
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r2.LJIJ
            if (r0 == 0) goto L30
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.logExtra
            if (r0 == 0) goto L30
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L39
        L30:
            X.0tKN r0 = r2.LJIJI
            if (r0 == 0) goto L38
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L39
        L38:
            r0 = r8
        L39:
            com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord r1 = com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord.INSTANCE
            java.lang.String r6 = r1.getVideoId()
            if (r2 == 0) goto La9
            com.ss.android.ugc.aweme.profile.model.User r1 = r2.LIZJ
            if (r1 == 0) goto La9
            java.lang.String r7 = r1.getUid()
        L49:
            if (r3 != 0) goto La7
            if (r2 == 0) goto L55
            X.0tKN r1 = r2.LJIJI
            if (r1 == 0) goto L55
            java.lang.String r3 = r1.LIZ
            if (r3 != 0) goto La7
        L55:
            r18 = r24
            if (r18 == 0) goto La5
            int r1 = r18.getAwemeType()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
        L61:
            if (r2 == 0) goto La3
            com.ss.android.ugc.aweme.profile.model.User r1 = r2.LIZJ
            if (r1 == 0) goto La3
            java.lang.String r10 = X.C10YG.LIZ(r1)
        L6b:
            r1 = r26
            if (r1 == 0) goto L9b
            com.ss.ugc.aweme.FlashMobInfoStruct r3 = r1.flashMobInfo
            if (r3 == 0) goto L9b
            java.lang.String r11 = r3.text
        L75:
            com.ss.ugc.aweme.FlashMobInfoStruct r3 = r1.flashMobInfo
            if (r3 == 0) goto L9f
            long r3 = r3.creatorUid
            java.lang.Long r12 = java.lang.Long.valueOf(r3)
        L7f:
            com.ss.ugc.aweme.FlashMobInfoStruct r3 = r1.flashMobInfo
            if (r3 == 0) goto L85
            java.lang.String r13 = r3.id
        L85:
            r15 = 0
            kotlin.jvm.internal.ALambdaS56S1300000_28 r16 = new kotlin.jvm.internal.ALambdaS56S1300000_28
            r21 = 4
            r19 = r2
            r20 = r1
            r17 = r0
            r16.<init>(r17, r18, r19, r20, r21)
            r14 = 0
            r22.getClass()
            LIZ(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        L9b:
            r11 = r13
            if (r1 == 0) goto L9f
            goto L75
        L9f:
            r12 = r13
            if (r1 == 0) goto L85
            goto L7f
        La3:
            r10 = r13
            goto L6b
        La5:
            r9 = r13
            goto L61
        La7:
            r8 = r3
            goto L55
        La9:
            r7 = r13
            goto L49
        Lab:
            r3 = r13
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper.LIZLLL(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.sticker.InteractStickerParams, com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct):void");
    }

    public static void LIZJ(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool, String str6, HashMap map) {
        String str7;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("creation_id", str2);
        eventMapBuilderNewBuilder.appendParam("shoot_way", str3);
        eventMapBuilderNewBuilder.appendParam("group_id", CurPlayVideoRecord.INSTANCE.getVideoId());
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", str5);
        if (z) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_from_publish_card", str7);
        eventMapBuilderNewBuilder.appendParam("is_meme_flash", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("prop_id", str6);
        AwemeModelManager.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("last_group_id", AwemeModelManager.LIZ().LIZ);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        if (str4 != null) {
            eventMapBuilderNewBuilder.appendParam("flash_mob_id", str4);
        }
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(eventMapBuilderNewBuilder, 640));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Integer r10, java.lang.String r11, java.lang.String r12, java.lang.Long r13, java.lang.String r14, boolean r15, java.lang.String r16, kotlin.jvm.functions.Function1 r17) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = "1"
            r5 = 0
            r1 = r16
            if (r1 == 0) goto L2c
            int r0 = r1.length()
            if (r0 == 0) goto L26
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L1c
            java.util.Map r1 = com.ss.android.ugc.effectmanager.common.utils.JsonExtKt.toMap(r0)     // Catch: java.lang.Exception -> L1c
            goto L27
        L1c:
            r3 = move-exception
            java.lang.String r2 = "maccon2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "c.s.a.u.aw.st.fla.fla20"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r4)
        L26:
            r1 = r5
        L27:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L2c
            r5 = r1
        L2c:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r7)
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r8)
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r9)
            java.lang.String r0 = "aweme_type"
            r2.appendParam(r0, r10)
            java.lang.String r0 = "relation_tag"
            r2.appendParam(r0, r11)
            java.lang.String r0 = "flash_mob_title"
            r2.appendParam(r0, r12)
            java.lang.String r0 = "from_flash_mob_initiator_uid"
            r2.appendParam(r0, r13)
            java.lang.String r0 = "flash_mob_initiator_uid"
            r2.appendParam(r0, r13)
            java.lang.String r0 = "flash_mob_id"
            r2.appendParam(r0, r14)
            java.lang.String r1 = "from_group_id"
            java.lang.String r0 = X.C1289670jYY.LIZIZ()
            r2.appendParam(r1, r0)
            if (r15 != 0) goto L6a
            java.lang.String r4 = "0"
        L6a:
            java.lang.String r0 = "is_from_publish_card"
            r2.appendParam(r0, r4)
            if (r5 == 0) goto L93
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L79:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r2.appendParam(r1, r0)
            goto L79
        L93:
            r0 = r17
            if (r0 == 0) goto L9d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0.invoke(r2)
        L9d:
            java.util.Map r7 = r2.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper"
            java.lang.String r9 = "com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper"
            java.lang.String r10 = "mobCommon"
            java.lang.String r11 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper.LIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, boolean, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
