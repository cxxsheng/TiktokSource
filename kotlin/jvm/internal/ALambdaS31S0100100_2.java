package kotlin.jvm.internal;

import X.C04QB;
import X.C06ZD;
import X.C1486070ofK;
import X.C1854550yFe;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1485280oe3;
import android.media.AudioManager;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastSilentHelper;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlBottomDialog;
import com.bytedance.android.live.broadcastgame.opengame.runtime.AudiencePluginRuntime;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.feedback.service.InnerFeedbackWithMessageConfig;
import com.bytedance.android.livesdk.log.ContentDurationLogger;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class ALambdaS31S0100100_2 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S0100100_2 aLambdaS31S0100100_2, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare background error, episode id ");
        sb.append(aLambdaS31S0100100_2.j1);
        sb.append(", image model ");
        sb.append((IImageModel) aLambdaS31S0100100_2.l0);
        ALogger.e("ReplayVideoPrepareService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS31S0100100_2 aLambdaS31S0100100_2, Object obj) {
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ("livesdk_live_content_duration", MapsKt__MapsKt.hashMapOf(TuplesKt.to("vs_content_id", String.valueOf(((ContentDurationLogger) aLambdaS31S0100100_2.l0).LIZJ)), TuplesKt.to("duration", String.valueOf(aLambdaS31S0100100_2.j1))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS31S0100100_2 aLambdaS31S0100100_2, Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS31S0100100_2.j1;
        error.getMessage();
        C1854550yFe.LJJJJJL(jCurrentTimeMillis, 0L, 0L, false);
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the exception is ");
        sb.append(error);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((ChatCleanStorageActivity) aLambdaS31S0100100_2.l0).Z3(0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS31S0100100_2 aLambdaS31S0100100_2, Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error is ");
        sb.append(error);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS31S0100100_2.j1;
        error.getMessage();
        C1854550yFe.LJJJJJL(jCurrentTimeMillis, 0L, 0L, false);
        ((CountDownLatch) aLambdaS31S0100100_2.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0100100_2 aLambdaS31S0100100_2, Object obj) {
        String strRelease;
        Long l = (Long) obj;
        Button button = ((OpenControlBottomDialog) aLambdaS31S0100100_2.l0).getButton();
        if (button != null) {
            String btnDescription = ((OpenControlBottomDialog) aLambdaS31S0100100_2.l0).getBtnDescription();
            if (btnDescription != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(btnDescription);
                sb.append(' ');
                long j = aLambdaS31S0100100_2.j1;
                Intrinsics.checkNotNull(l);
                sb.append((j - l.longValue()) - 1);
                sb.append('s');
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = null;
            }
            button.setText(strRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0100100_2 aLambdaS31S0100100_2, Object obj) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        AudioManager audioManager = ((LiveBroadcastSilentHelper) aLambdaS31S0100100_2.l0).LJII;
        if (audioManager != null) {
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
            long j = aLambdaS31S0100100_2.j1;
            if (j == 5) {
                ((LiveBroadcastSilentHelper) aLambdaS31S0100100_2.l0).LIZLLL = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
            } else if (j == 10) {
                ((LiveBroadcastSilentHelper) aLambdaS31S0100100_2.l0).LJ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
            } else if (j == 30) {
                ((LiveBroadcastSilentHelper) aLambdaS31S0100100_2.l0).LJFF = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
            } else if (j == 60) {
                ((LiveBroadcastSilentHelper) aLambdaS31S0100100_2.l0).LJI = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
            }
            if (j == 60) {
                LiveBroadcastSilentHelper liveBroadcastSilentHelper = (LiveBroadcastSilentHelper) aLambdaS31S0100100_2.l0;
                liveBroadcastSilentHelper.getClass();
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("volume_5S", String.valueOf(liveBroadcastSilentHelper.LIZLLL));
                pairArr[1] = TuplesKt.to("volume_10S", String.valueOf(liveBroadcastSilentHelper.LJ));
                pairArr[2] = TuplesKt.to("volume_30S", String.valueOf(liveBroadcastSilentHelper.LJFF));
                pairArr[3] = TuplesKt.to("volume_60S", String.valueOf(liveBroadcastSilentHelper.LJI));
                pairArr[4] = TuplesKt.to("live_type", liveBroadcastSilentHelper.LIZ());
                C04QB hostService = TTLiveSDKContext.getHostService();
                if (hostService == null || (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) == null || (currentUserIdStr = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                pairArr[5] = TuplesKt.to("anchor_id", currentUserIdStr);
                pairArr[6] = TuplesKt.to("room_id", LiveBroadcastSilentHelper.LIZIZ());
                iLiveLoggerLIZLLL.sendLog("livesdk_volume_adjuesting", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0100100_2 aLambdaS31S0100100_2, Object obj) throws JSONException {
        AudiencePluginRuntime audiencePluginRuntime = (AudiencePluginRuntime) aLambdaS31S0100100_2.l0;
        String strValueOf = String.valueOf(aLambdaS31S0100100_2.j1);
        audiencePluginRuntime.getClass();
        Map<String, String> mapLIZ = LivePluginProperties.LIVE_OPEN_AUDIENCE_COMMENT_COUNT.LIZ();
        if (mapLIZ.size() >= 3 && !mapLIZ.containsKey(strValueOf)) {
            Intrinsics.checkNotNull(mapLIZ);
            long j = Long.MAX_VALUE;
            String key = null;
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                String value = entry.getValue();
                if (value != null) {
                    try {
                        long jOptLong = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(value).optLong("timestamp");
                        if (jOptLong < j) {
                            key = entry.getKey();
                            j = jOptLong;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ru.aud50", "ucom1cou", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            if (j != Long.MAX_VALUE) {
                mapLIZ.remove(key);
            }
        }
        String str = mapLIZ.get(strValueOf);
        int iIntValue = 0;
        if (str != null) {
            try {
                Integer numValueOf = Integer.valueOf(LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str).optInt("count", 0));
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.ru.aud50", "ucom1cou", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(mapLIZ);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", iIntValue + 1);
        jSONObject.put("timestamp", System.currentTimeMillis());
        mapLIZ.put(strValueOf, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_OPEN_AUDIENCE_COMMENT_COUNT;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, mapLIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS31S0100100_2 r7, java.lang.Object r8) {
        /*
            com.bytedance.android.live.base.model.feed.FeedItem r8 = (com.bytedance.android.live.base.model.feed.FeedItem) r8
            java.lang.String r0 = "feedItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r3 = r7.l0
            com.bytedance.android.livesdk.feedback.service.InnerFeedbackWithMessageConfig r3 = (com.bytedance.android.livesdk.feedback.service.InnerFeedbackWithMessageConfig) r3
            com.bytedance.android.live.base.model.feedback.FeedbackCard r5 = r8.feedbackCard
            java.lang.String r0 = "feedbackCard"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            long r1 = r7.j1
            r3.getClass()
            java.lang.Integer r4 = r5.inflowFeedbackType
            r6 = 1
            if (r4 == 0) goto L37
            int r0 = r4.intValue()
            if (r0 == r6) goto Lb3
            r3 = 2
            if (r4 == 0) goto L37
            int r0 = r4.intValue()
            if (r0 == r3) goto Lb3
            int r0 = r4.intValue()
            if (r0 == r6) goto L65
            int r0 = r4.intValue()
            if (r0 == r3) goto L65
        L37:
            com.bytedance.android.live.base.model.feedback.Condition r0 = r5.condition
            if (r0 == 0) goto L65
            java.util.List<java.lang.Long> r5 = r0.actionIds
            if (r5 == 0) goto L65
            r3 = 99
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            boolean r0 = r5.contains(r0)
            if (r0 != r6) goto L65
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_IS_FEEDBACK_CARD_CAN_SHOW_PREVIEW
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r0.getClass()
            X.C289910BHu.LJ(r0, r4)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<android.util.LongSparseArray<java.lang.Boolean>> r3 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW
            android.util.LongSparseArray r0 = new android.util.LongSparseArray
            r0.<init>()
            r0.put(r1, r4)
            r3.getClass()
            X.C289910BHu.LJ(r3, r0)
        L65:
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.feedback.service.InnerFeedbackWithMessageConfig r0 = (com.bytedance.android.livesdk.feedback.service.InnerFeedbackWithMessageConfig) r0
            com.bytedance.android.livesdk.chatroom.room.RoomSession r0 = r0.LIZ
            com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub r0 = r0.LJ
            com.bytedance.ies.sdk.widgets.NextLiveData r6 = r0.getInsertFeedItem()
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = new com.bytedance.android.livesdkapi.depend.model.live.Room
            r5.<init>()
            com.bytedance.android.live.base.model.feedback.FeedbackCard r0 = r8.feedbackCard
            r1 = 0
            if (r0 == 0) goto Lb0
            java.lang.Long r0 = r0.feedbackId
            if (r0 == 0) goto Lb0
            long r3 = r0.longValue()
        L84:
            r5.setId(r3)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.bytedance.android.live.base.model.feedback.FeedbackCard r0 = r8.feedbackCard
            if (r0 == 0) goto L98
            java.lang.Long r0 = r0.feedbackId
            if (r0 == 0) goto L98
            long r1 = r0.longValue()
        L98:
            java.lang.String r0 = "live.intent.extra.ROOM_ID"
            r3.putLong(r0, r1)
            com.bytedance.android.live.base.model.feedback.FeedbackCard r0 = r8.feedbackCard
            if (r0 == 0) goto Lae
            java.lang.Long r1 = r0.roomId
        La3:
            com.bytedance.android.livesdk.feedback.view.model.InsertItemInfo r0 = new com.bytedance.android.livesdk.feedback.view.model.InsertItemInfo
            r0.<init>(r8, r5, r3, r1)
            r6.postValue(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lae:
            r1 = 0
            goto La3
        Lb0:
            r3 = 0
            goto L84
        Lb3:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_IS_FEEDBACK_CARD_CAN_SHOW_PREVIEW
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r0.getClass()
            X.C289910BHu.LJ(r0, r4)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<android.util.LongSparseArray<java.lang.Boolean>> r3 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW
            android.util.LongSparseArray r0 = new android.util.LongSparseArray
            r0.<init>()
            r0.put(r1, r4)
            r3.getClass()
            X.C289910BHu.LJ(r3, r0)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS31S0100100_2.invoke$4(kotlin.jvm.internal.ALambdaS31S0100100_2, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(long j, IImageModel iImageModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = iImageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(long j, ChatCleanStorageActivity chatCleanStorageActivity, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = chatCleanStorageActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(long j, CountDownLatch countDownLatch, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = countDownLatch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(ContentDurationLogger contentDurationLogger, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = contentDurationLogger;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(OpenControlBottomDialog openControlBottomDialog, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = openControlBottomDialog;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(InnerFeedbackWithMessageConfig innerFeedbackWithMessageConfig, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = innerFeedbackWithMessageConfig;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(LiveBroadcastSilentHelper liveBroadcastSilentHelper, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveBroadcastSilentHelper;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0100100_2(AudiencePluginRuntime audiencePluginRuntime, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = audiencePluginRuntime;
        this.j1 = j;
    }
}
