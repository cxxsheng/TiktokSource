package kotlin.jvm.internal;

import X.C1339120kqJ;
import X.C1473905j4;
import X.C1FRZ;
import X.C1G4J;
import X.C1G4K;
import X.C1G4Q;
import X.C1G59;
import X.HandlerC2306931FBo;
import android.os.Message;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.chatroom.replay.enter.preload.BasePreLoadExecutor;
import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayPreLoadRequest;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene$onProgressListener$1;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownState;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS94S0201000_50 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        SpannableStringBuilderEnv size = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.LIZ(new ALambdaS94S0201000_50((ECHotAtmosphere) aLambdaS94S0201000_50.l0, aLambdaS94S0201000_50.i2, (AuctionHotAtmosphereView) aLambdaS94S0201000_50.l1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        SpannableStringBuilderEnv size = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.LIZ(new ALambdaS94S0201000_50((ECHotAtmosphere) aLambdaS94S0201000_50.l0, aLambdaS94S0201000_50.i2, (ECHotAtmosphereView) aLambdaS94S0201000_50.l1, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1FRZ c1frz = C1FRZ.LIZ;
        String filePath = it.getFilePath();
        View view = (View) aLambdaS94S0201000_50.l1;
        int i = aLambdaS94S0201000_50.i2;
        DummyImageDisplayListener dummyImageDisplayListener = (DummyImageDisplayListener) aLambdaS94S0201000_50.l0;
        c1frz.getClass();
        C1FRZ.LJFF(filePath, view, i, dummyImageDisplayListener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        HandlerC2306931FBo handlerC2306931FBo;
        Message messageObtainMessage;
        ReplayVideoInfoApi.EpisodeInfoResponseData episodeInfoResponseData = (ReplayVideoInfoApi.EpisodeInfoResponseData) obj;
        BasePreLoadExecutor basePreLoadExecutor = (BasePreLoadExecutor) aLambdaS94S0201000_50.l1;
        IReplayPreLoadRequest iReplayPreLoadRequest = (IReplayPreLoadRequest) aLambdaS94S0201000_50.l0;
        int i = aLambdaS94S0201000_50.i2;
        List<? extends Episode> list = episodeInfoResponseData.c;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty() && (handlerC2306931FBo = basePreLoadExecutor.LJ) != null && (messageObtainMessage = handlerC2306931FBo.obtainMessage(1, new Pair(iReplayPreLoadRequest, episodeInfoResponseData.c))) != null) {
                messageObtainMessage.arg1 = i;
                HandlerC2306931FBo handlerC2306931FBo2 = basePreLoadExecutor.LJ;
                if (handlerC2306931FBo2 != null) {
                    handlerC2306931FBo2.sendMessage(messageObtainMessage);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS94S0201000_50 r4, java.lang.Object r5) {
        /*
            com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv r5 = (com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv) r5
            java.lang.String r0 = "$this$italic"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r3 = r4.l0
            com.bytedance.android.ec.model.response.ECHotAtmosphere r3 = (com.bytedance.android.ec.model.response.ECHotAtmosphere) r3
            int r1 = r3.type
            r0 = 1
            if (r1 == r0) goto L5f
            r0 = 2
            if (r1 == r0) goto L4f
            r0 = 3
            if (r1 == r0) goto L3c
            r0 = 4
            if (r1 == r0) goto L29
            r0 = 100
            if (r1 == r0) goto L4f
            int r0 = r4.i2
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L23:
            r5.append(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r4.i2
            r1.append(r0)
            r0 = 37
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L23
        L3c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TOP"
            r1.append(r0)
            int r0 = r4.i2
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L23
        L4f:
            java.lang.Object r2 = r4.l1
            com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView r2 = (com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView) r2
            int r1 = r4.i2
            int r0 = r3.uiType
            r2.getClass()
            java.lang.String r0 = com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView.LJ(r1, r0)
            goto L23
        L5f:
            int r0 = r4.i2
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS94S0201000_50.invoke$0(kotlin.jvm.internal.ALambdaS94S0201000_50, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        String strValueOf;
        SpannableStringBuilderEnv italic = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(italic, "$this$italic");
        ECHotAtmosphere eCHotAtmosphere = (ECHotAtmosphere) aLambdaS94S0201000_50.l0;
        int i = eCHotAtmosphere.type;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        strValueOf = String.valueOf(aLambdaS94S0201000_50.i2);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aLambdaS94S0201000_50.i2);
                        sb.append('%');
                        strValueOf = StringBuilderCache.release(sb);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("TOP");
                    sb2.append(aLambdaS94S0201000_50.i2);
                    strValueOf = StringBuilderCache.release(sb2);
                }
            } else {
                ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) aLambdaS94S0201000_50.l1;
                int i2 = aLambdaS94S0201000_50.i2;
                int i3 = eCHotAtmosphere.uiType;
                eCHotAtmosphereView.getClass();
                strValueOf = ECHotAtmosphereView.LIZLLL(i2, i3);
            }
        } else {
            strValueOf = String.valueOf(aLambdaS94S0201000_50.i2);
        }
        italic.append(strValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String strLIZIZ = C1G4J.LIZIZ((TagInteractionStickerStruct) aLambdaS94S0201000_50.l1);
        if (strLIZIZ == null) {
            strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("tag_type", C1G4K.LIZIZ((TagInteractionStickerStruct) aLambdaS94S0201000_50.l1));
        creativeMobEvent.appendParam("tag_id", strLIZIZ);
        C1G4K.LIZ((CreationData) aLambdaS94S0201000_50.l0, creativeMobEvent);
        creativeMobEvent.appendParam("pic_location", aLambdaS94S0201000_50.i2 + 1);
        TagInteractionStickerStruct tagInteractionStickerStruct = (TagInteractionStickerStruct) aLambdaS94S0201000_50.l1;
        ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct = tagInteractionStickerStruct.shootPositionTag;
        if (shootPositionTagInteractionStickerStruct != null) {
            creativeMobEvent.appendParam("shoot_position_id", shootPositionTagInteractionStickerStruct.shootPositionId);
            creativeMobEvent.appendParam("shoot_position_name", tagInteractionStickerStruct.title);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String strLIZIZ = C1G4J.LIZIZ((TagInteractionStickerStruct) aLambdaS94S0201000_50.l1);
        if (strLIZIZ == null) {
            strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("tag_type", C1G4K.LIZIZ((TagInteractionStickerStruct) aLambdaS94S0201000_50.l1));
        creativeMobEvent.appendParam("tag_id", strLIZIZ);
        C1G4K.LIZ((CreationData) aLambdaS94S0201000_50.l0, creativeMobEvent);
        creativeMobEvent.appendParam("pic_location", aLambdaS94S0201000_50.i2 + 1);
        TagInteractionStickerStruct tagInteractionStickerStruct = (TagInteractionStickerStruct) aLambdaS94S0201000_50.l1;
        ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct = tagInteractionStickerStruct.shootPositionTag;
        if (shootPositionTagInteractionStickerStruct != null) {
            creativeMobEvent.appendParam("shoot_position_id", shootPositionTagInteractionStickerStruct.shootPositionId);
            creativeMobEvent.appendParam("shoot_position_name", tagInteractionStickerStruct.title);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = C1G4Q.LIZ.get(((TagInteractionStickerStruct) aLambdaS94S0201000_50.l1).type);
        String strLIZIZ = C1G4J.LIZIZ((TagInteractionStickerStruct) aLambdaS94S0201000_50.l1);
        if (strLIZIZ == null) {
            strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("tag_type", str);
        creativeMobEvent.appendParam("tag_id", strLIZIZ);
        C1G4K.LIZ((CreationData) aLambdaS94S0201000_50.l0, creativeMobEvent);
        creativeMobEvent.appendParam("pic_location", aLambdaS94S0201000_50.i2 + 1);
        TagInteractionStickerStruct tagInteractionStickerStruct = (TagInteractionStickerStruct) aLambdaS94S0201000_50.l1;
        ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct = tagInteractionStickerStruct.shootPositionTag;
        if (shootPositionTagInteractionStickerStruct != null) {
            creativeMobEvent.appendParam("shoot_position_id", shootPositionTagInteractionStickerStruct.shootPositionId);
            creativeMobEvent.appendParam("shoot_position_name", tagInteractionStickerStruct.title);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS94S0201000_50 aLambdaS94S0201000_50, Object obj) {
        CountdownState state = (CountdownState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        AccessibilityManager accessibilityManager = (AccessibilityManager) ((CountdownScene$onProgressListener$1) aLambdaS94S0201000_50.l0).LIZIZ.getValue();
        if (accessibilityManager != null) {
            CountdownScene$onProgressListener$1 countdownScene$onProgressListener$1 = (CountdownScene$onProgressListener$1) aLambdaS94S0201000_50.l0;
            int i = aLambdaS94S0201000_50.i2;
            CountdownScene countdownScene = (CountdownScene) aLambdaS94S0201000_50.l1;
            try {
                if (accessibilityManager.isEnabled() && Math.abs(countdownScene$onProgressListener$1.LIZ - i) > 500) {
                    accessibilityManager.interrupt();
                    VolumeTapsView volumeTapsView = countdownScene.volumeTapsView;
                    VolumeTapsView volumeTapsView2 = null;
                    if (volumeTapsView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                        volumeTapsView = null;
                    }
                    Object[] objArr = new Object[1];
                    VolumeTapsView volumeTapsView3 = countdownScene.volumeTapsView;
                    if (volumeTapsView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    } else {
                        volumeTapsView2 = volumeTapsView3;
                    }
                    objArr[0] = Float.valueOf(volumeTapsView2.getStopPosition() / 1000.0f);
                    C1473905j4.LIZ(volumeTapsView, countdownScene.getString(R.string.__res_0x7f111f43, objArr));
                    countdownScene$onProgressListener$1.LIZ = i;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cou5.CountdownScene$onProgressListener$1$onStopXChange$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C1339120kqJ.LIZIZ, e);
            }
        }
        ((CountdownScene) aLambdaS94S0201000_50.l1).translateViews(aLambdaS94S0201000_50.i2, state.getStartTime(), state.getMaxDuration());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0201000_50(ECHotAtmosphere eCHotAtmosphere, int i, ECHotAtmosphereView eCHotAtmosphereView, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = eCHotAtmosphere;
        this.i2 = i;
        this.l1 = eCHotAtmosphereView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0201000_50(ECHotAtmosphere eCHotAtmosphere, int i, AuctionHotAtmosphereView auctionHotAtmosphereView, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = eCHotAtmosphere;
        this.i2 = i;
        this.l1 = auctionHotAtmosphereView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0201000_50(BasePreLoadExecutor basePreLoadExecutor, BasePreLoadExecutor basePreLoadExecutor2, T t2, int i) {
        super(1);
        this.$t = i;
        this.l1 = basePreLoadExecutor;
        this.l0 = basePreLoadExecutor2;
        this.i2 = t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0201000_50(CountdownScene$onProgressListener$1 countdownScene$onProgressListener$1, CountdownScene countdownScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = countdownScene$onProgressListener$1;
        this.l1 = countdownScene;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0201000_50(View view, int i, DummyImageDisplayListener dummyImageDisplayListener, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = view;
        this.i2 = i;
        this.l0 = dummyImageDisplayListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0201000_50(TagInteractionStickerStruct tagInteractionStickerStruct, CreationData creationData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = tagInteractionStickerStruct;
        this.l0 = creationData;
        this.i2 = i;
    }
}
