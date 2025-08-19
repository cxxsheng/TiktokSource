package com.ss.android.ugc.aweme.plugin.xground.ground;

import X.C0G0D;
import X.C1313980kBl;
import X.C1313990kBm;
import X.C20049013Px;
import X.InterfaceC1314000kBn;
import X.InterfaceC1314020kBp;
import Y.ACListenerS42S0100000_4;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameEntranceStruct;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.plugin.xground.ground.XGroundEntrance;
import com.ss.android.ugc.aweme.plugin.xground.ground.utils.XGroundEntranceHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class XGroundEntrance implements InterfaceC1314020kBp {
    public final Aweme a;
    public final InterfaceC1314000kBn b;
    public final C1313980kBl c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public GameState h;
    public boolean i;
    public final C1313990kBm j;

    @Override // X.InterfaceC1314020kBp
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC1314020kBp
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1314020kBp
    public final void LIZ() {
        this.c.getClass();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class GameState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GameState[] $VALUES;
        public static final GameState INIT;
        public static final GameState LOADED;
        public static final GameState SHOWING;

        public static EnumEntries<GameState> getEntries() {
            return $ENTRIES;
        }

        public static GameState[] values() {
            return (GameState[]) $VALUES.clone();
        }

        static {
            GameState gameState = new GameState("INIT", 0);
            INIT = gameState;
            GameState gameState2 = new GameState("LOADED", 1);
            LOADED = gameState2;
            GameState gameState3 = new GameState("SHOWING", 2);
            SHOWING = gameState3;
            GameState[] gameStateArr = {gameState, gameState2, gameState3};
            $VALUES = gameStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameStateArr);
        }

        public static GameState valueOf(String str) {
            return (GameState) Enum.valueOf(GameState.class, str);
        }

        public GameState(String str, int i) {
        }
    }

    @Override // X.InterfaceC1314020kBp
    public final void onPageSelected() {
        C1313980kBl c1313980kBl = this.c;
        if (!c1313980kBl.LJ.contains(c1313980kBl.LIZLLL)) {
            c1313980kBl.LJ.add(c1313980kBl.LIZLLL);
        }
    }

    public final void LJFF() {
        if (!this.f) {
            C1313980kBl c1313980kBl = this.c;
            c1313980kBl.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - c1313980kBl.LIZJ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1313980kBl.LIZIZ("show_enter_button", mapBuilder);
            this.f = true;
        }
    }

    public final void LIZLLL() {
        CloudGameEntranceStruct entranceStruct;
        String buttonColor;
        if (this.e) {
            return;
        }
        CloudGameStruct cloudGame = this.a.getCloudGame();
        String buttonTitle = null;
        if (cloudGame != null) {
            entranceStruct = cloudGame.getEntranceStruct();
        } else {
            entranceStruct = null;
        }
        View viewLLZ = this.b.LLZ();
        if (viewLLZ == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLZ, new ACListenerS42S0100000_4(this, 459));
        viewLLZ.setAlpha(0.0f);
        viewLLZ.animate().alpha(1.0f).setDuration(300L).start();
        if (entranceStruct == null || (buttonColor = entranceStruct.getButtonColor()) == null) {
            buttonColor = "";
        }
        if (buttonColor.length() > 0) {
            try {
                viewLLZ.getBackground().setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(buttonColor));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.gro4.xgr3", "bibutlay", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLZ, R.id.dzl);
        if (entranceStruct != null) {
            buttonTitle = entranceStruct.getButtonTitle();
        }
        textView.setText(buttonTitle);
        this.e = true;
    }

    @Override // X.InterfaceC1314020kBp
    public final void unbind() {
        GameState gameState = this.h;
        GameState gameState2 = GameState.INIT;
        if (gameState != gameState2) {
            if (gameState == GameState.SHOWING) {
                this.h = GameState.LOADED;
                this.b.S();
                C1313980kBl c1313980kBl = this.c;
                c1313980kBl.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis() - c1313980kBl.LIZIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1313980kBl.LIZIZ("exit", mapBuilder);
            }
            this.d = true;
            this.h = gameState2;
        }
        this.h = gameState2;
        this.b.LLZLL();
        this.e = false;
        this.i = true;
        if (this.b.getActivity() instanceof LifecycleOwner) {
            ComponentCallbacks2 activity = this.b.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) activity).getLifecycle().removeObserver(this.j);
        }
    }

    @Override // X.InterfaceC1314020kBp
    public final void bind() {
        CloudGameStruct cloudGame;
        CloudGameEntranceStruct entranceStruct;
        Integer stickerTime;
        CloudGameStruct cloudGame2 = this.a.getCloudGame();
        Boolean boolValueOf = null;
        if (cloudGame2 != null) {
            String stickerInfoUrl = cloudGame2.getEntranceStruct().getStickerInfoUrl();
            boolean z = true;
            if (stickerInfoUrl != null && stickerInfoUrl.length() != 0) {
                Lazy lazy = XGroundEntranceHelper.LIZ;
                String cloudGameId = cloudGame2.getCloudGameId();
                Intrinsics.checkNotNullExpressionValue(cloudGameId, "getCloudGameId(...)");
                Object value = XGroundEntranceHelper.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                String[] stringArray = ((Keva) value).getStringArray("show_mask_gameids", new String[0]);
                Intrinsics.checkNotNull(stringArray);
                if (!ArraysKt___ArraysKt.contains(stringArray, cloudGameId)) {
                    z = false;
                }
            }
            boolValueOf = Boolean.valueOf(z);
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        this.d = zLIZLLL;
        if (!zLIZLLL && (cloudGame = this.a.getCloudGame()) != null && (entranceStruct = cloudGame.getEntranceStruct()) != null && (stickerTime = entranceStruct.getStickerTime()) != null) {
            ThreadUtils.LIZJ(stickerTime.intValue() * 1000, new Runnable() { // from class: X.0UW3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    XGroundEntrance xGroundEntrance = this.a;
                    if (xGroundEntrance.h != XGroundEntrance.GameState.INIT) {
                        xGroundEntrance.g = true;
                        xGroundEntrance.LJ();
                    }
                }
            });
        }
        C1313980kBl c1313980kBl = this.c;
        c1313980kBl.LIZ = this.d;
        c1313980kBl.LIZJ = System.currentTimeMillis();
        c1313980kBl.LIZIZ("show_video", new HashMap());
        this.h = GameState.LOADED;
        C1313980kBl c1313980kBl2 = this.c;
        c1313980kBl2.getClass();
        System.currentTimeMillis();
        c1313980kBl2.LIZIZ("send_request", new HashMap());
        LJ();
        if (this.b.getActivity() instanceof LifecycleOwner) {
            ComponentCallbacks2 activity = this.b.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) activity).getLifecycle().addObserver(this.j);
        }
    }

    public final void LJ() {
        CloudGameEntranceStruct entranceStruct;
        String stickerInfoUrl;
        String cloudGameId;
        String[] strArr;
        if (this.h.compareTo(GameState.LOADED) < 0) {
            return;
        }
        if (this.d) {
            LIZLLL();
            LJFF();
            return;
        }
        if (this.g) {
            CloudGameStruct cloudGame = this.a.getCloudGame();
            String stickerTitle = null;
            if (cloudGame != null) {
                entranceStruct = cloudGame.getEntranceStruct();
            } else {
                entranceStruct = null;
            }
            View viewLLJLILLLLZIIL = this.b.LLJLILLLLZIIL();
            if (viewLLJLILLLLZIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJLILLLLZIIL, new View.OnClickListener() { // from class: X.04hY
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1209704hY.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1209704hY viewOnClickListenerC1209704hY, View view) {
                        String simpleName;
                        viewOnClickListenerC1209704hY.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1209704hY.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.gro4.XGroundEntrance$bindMaskLayout$1", "com_ss_android_ugc_aweme_plugin_xground_ground_XGroundEntrance$bindMaskLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJLILLLLZIIL, R.id.dzg);
                if (entranceStruct != null) {
                    stickerInfoUrl = entranceStruct.getStickerInfoUrl();
                } else {
                    stickerInfoUrl = null;
                }
                simpleDraweeView.setImageURI(stickerInfoUrl);
                boolean z = false;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(simpleDraweeView, "translationY", 0.0f, UnitUtils.dp2px(-20.0d) * 1.0f);
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat.setDuration(600L);
                objectAnimatorOfFloat.start();
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJLILLLLZIIL, R.id.dzh);
                if (entranceStruct != null) {
                    stickerTitle = entranceStruct.getStickerTitle();
                }
                textView.setText(stickerTitle);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJLILLLLZIIL, R.id.dzd), new ACListenerS42S0100000_4(this, 607));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJLILLLLZIIL, R.id.dze), new ACListenerS42S0100000_4(this, 608));
                Lazy lazy = XGroundEntranceHelper.LIZ;
                if (cloudGame == null || (cloudGameId = cloudGame.getCloudGameId()) == null) {
                    cloudGameId = "";
                }
                Lazy lazy2 = XGroundEntranceHelper.LIZ;
                Object value = lazy2.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                String[] stringArray = ((Keva) value).getStringArray("show_mask_gameids", new String[0]);
                Intrinsics.checkNotNull(stringArray);
                if (!ArraysKt___ArraysKt.contains(stringArray, cloudGameId)) {
                    if (stringArray.length >= 50) {
                        strArr = new String[50];
                        ArraysKt.copyInto$default(stringArray, strArr, 0, (stringArray.length - 50) + 1, 0, 8, (Object) null);
                    } else {
                        strArr = new String[stringArray.length + 1];
                        z = false;
                        ArraysKt.copyInto$default(stringArray, strArr, 0, 0, 0, 8, (Object) null);
                    }
                    strArr[strArr.length - 1] = cloudGameId;
                    Object value2 = lazy2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((Keva) value2).storeStringArray("show_mask_gameids", strArr);
                }
                this.e = z;
            }
            LJFF();
        }
    }

    public final void LJI() {
        JSONObject jSONObject;
        String uid;
        String str;
        String cloudGameId;
        String extra;
        this.h = GameState.SHOWING;
        CloudGameStruct cloudGame = this.a.getCloudGame();
        if (cloudGame != null && (extra = cloudGame.getExtra()) != null) {
            jSONObject = new JSONObject(extra);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put("enter_from", UGCMonitor.TYPE_VIDEO);
        jSONObject.put("video_enter_from", this.b.getEnterFrom());
        jSONObject.put("aweme_id", this.a.getAid());
        User author = this.a.getAuthor();
        if (author == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        jSONObject.put("aweme_author_id", uid);
        if (this.d) {
            str = "general";
        } else {
            str = "customize";
        }
        jSONObject.put("button_pattern", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        JSONObject jSONObject2 = new JSONObject();
        CloudGameStruct cloudGame2 = this.a.getCloudGame();
        if (cloudGame2 != null) {
            cloudGameId = cloudGame2.getCloudGameId();
        } else {
            cloudGameId = null;
        }
        jSONObject2.put("id", cloudGameId);
        jSONObject2.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        new WeakReference(this.b.getActivity());
        Activity activity = this.b.getActivity();
        Uri uriBuild = Uri.parse("//xground_player/play").buildUpon().appendQueryParameter("cloud_game_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).appendQueryParameter("game_reset", String.valueOf(this.i)).appendQueryParameter("game_keep", String.valueOf(true)).appendQueryParameter("cloud_game_is_boe", String.valueOf(false)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        SmartRouter.buildRoute(activity, uriBuild.toString()).open();
        this.i = false;
        this.b.LJJJIL();
        C1313980kBl c1313980kBl = this.c;
        c1313980kBl.getClass();
        c1313980kBl.LIZIZ = System.currentTimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis() - c1313980kBl.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("cur_speed", (long) C20049013Px.LJ().getSpeed());
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1313980kBl.LIZIZ("enter", mapBuilder);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kBm] */
    public XGroundEntrance(Aweme aweme, InterfaceC1314000kBn entranceHost) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(entranceHost, "entranceHost");
        this.a = aweme;
        this.b = entranceHost;
        entranceHost.getEnterFrom();
        this.c = new C1313980kBl(aweme);
        this.d = true;
        this.h = GameState.INIT;
        this.i = true;
        this.j = new GenericLifecycleObserver() { // from class: X.0kBm
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.a.unbind();
                }
            }
        };
    }
}
