package com.ss.android.ugc.aweme.lvideo.theater.newui.player.container;

import O.O;
import X.AbstractC942050aVs;
import X.C1444660naX;
import X.C943450aY8;
import X.InterfaceC942030aVq;
import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LynxEntMixPlayer extends LynxUI<C943450aY8> {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(956));

    @LynxUIMethod
    public void play() {
        ALog.d("ent-mix-player", "play");
        ((C943450aY8) this.mView).LIZJ();
    }

    @LynxUIMethod
    public void pause() {
        ALog.d("ent-mix-player", "pause");
        C943450aY8 c943450aY8 = (C943450aY8) this.mView;
        c943450aY8.d = false;
        AbstractC942050aVs abstractC942050aVs = c943450aY8.a;
        if (abstractC942050aVs != null) {
            abstractC942050aVs.pause();
        }
    }

    @LynxUIMethod
    public void stop() {
        ALog.d("ent-mix-player", "stop");
        C943450aY8 c943450aY8 = (C943450aY8) this.mView;
        c943450aY8.d = false;
        AbstractC942050aVs abstractC942050aVs = c943450aY8.a;
        if (abstractC942050aVs != null) {
            abstractC942050aVs.stop();
        }
    }

    public LynxEntMixPlayer(LynxContext lynxContext) {
        super(lynxContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0aYA] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        C943450aY8 c943450aY8 = new C943450aY8(context);
        final ALambdaS951S0100000_14 aLambdaS951S0100000_14 = new ALambdaS951S0100000_14(this, 61);
        c943450aY8.setEventChangeListener(new InterfaceC942030aVq(aLambdaS951S0100000_14) { // from class: X.0aYA
            public final Function2<String, Map<String, ? extends Object>, Unit> LIZ;

            @Override // X.InterfaceC942030aVq
            public final void LJ() {
                this.LIZ.invoke("play", MapsKt__MapsKt.emptyMap());
            }

            @Override // X.InterfaceC942030aVq
            public final void onEnded() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    function2.invoke("ended", MapsKt__MapsKt.emptyMap());
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onLoading() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    function2.invoke("loading", MapsKt__MapsKt.emptyMap());
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onPause() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    function2.invoke("pause", MapsKt__MapsKt.emptyMap());
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onStop() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    function2.invoke("stop", MapsKt__MapsKt.emptyMap());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS951S0100000_14, "listener");
                this.LIZ = aLambdaS951S0100000_14;
            }

            @Override // X.InterfaceC942030aVq
            public final void LIZ(int i) {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    function2.invoke("blockshow", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("blockType", Integer.valueOf(i))));
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onTimeUpdate(long j) {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    function2.invoke("timeupdate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("playTime", Long.valueOf(j))));
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void LIZIZ(List hasRightAidList, boolean z) {
                int i;
                Intrinsics.checkNotNullParameter(hasRightAidList, "hasRightAidList");
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    Pair[] pairArr = new Pair[2];
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    pairArr[0] = TuplesKt.to("hasRight", Integer.valueOf(i));
                    pairArr[1] = TuplesKt.to("hasRightAidList", C599902Fm.LJII(hasRightAidList));
                    function2.invoke("rightupdate", MapsKt__MapsKt.mapOf(pairArr));
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void LIZJ(int i, long j) {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZ;
                if (function2 != null) {
                    function2.invoke("remaintimeupdate", MapsKt__MapsKt.mapOf(TuplesKt.to("remainDuration", Long.valueOf(j)), TuplesKt.to("remaimType", Integer.valueOf(i))));
                }
            }
        });
        Intrinsics.checkNotNull(c943450aY8);
        return c943450aY8;
    }

    @LynxProp(name = "log-extra")
    public void logExtra(ReadableMap readableMap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logExtra : ");
        sb.append(readableMap);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        if (readableMap != null) {
            ((C943450aY8) this.mView).setLogExtra(readableMap);
        }
    }

    @LynxProp(name = "mute")
    public void mute(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute: ");
        sb.append(z);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        C943450aY8 c943450aY8 = (C943450aY8) this.mView;
        Map<String, Object> map = c943450aY8.f;
        if (map != null) {
            map.put("mute", Boolean.valueOf(z));
        }
        AbstractC942050aVs abstractC942050aVs = c943450aY8.a;
        if (abstractC942050aVs != null) {
            abstractC942050aVs.mute(z);
        }
    }

    @LynxProp(name = "object-fit")
    public void objectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("objectfit : ");
        sb.append(objectFit);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        ((C943450aY8) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "poster")
    public void poster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poster : ");
        sb.append(poster);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        ((C943450aY8) this.mView).setPoster(poster);
    }

    @LynxProp(name = "repeat")
    public void repeat(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repeat: ");
        sb.append(z);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        Map<String, Object> map = ((C943450aY8) this.mView).f;
        if (map != null) {
            map.put("repeat", Boolean.valueOf(z));
        }
    }

    @LynxUIMethod
    public void seek(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek: ");
        sb.append(readableMap);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        C943450aY8 c943450aY8 = (C943450aY8) this.mView;
        c943450aY8.getClass();
        AbstractC942050aVs abstractC942050aVs = c943450aY8.a;
        if (abstractC942050aVs != null) {
            HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            abstractC942050aVs.LIZIZ(mapAsHashMap);
        }
    }

    @LynxProp(name = "aweme-model")
    public void setAwemeModel(String awemeModel) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        ALog.d("ent-mix-player", O.C("awemeModel: ", awemeModel));
        try {
            Aweme aweme = (Aweme) C1444660naX.LIZIZ.fromJson(awemeModel, Aweme.class);
            C943450aY8 c943450aY8 = (C943450aY8) this.mView;
            Intrinsics.checkNotNull(aweme);
            c943450aY8.LIZIZ(aweme);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pl.con.LynxEntMixPlayer", "setAwemeModel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxProp(name = "episode")
    public void setEpisodeModel(String episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        ALog.d("ent-mix-player", O.C("episodeData: ", episodeData));
        try {
            Episode episode = (Episode) C1444660naX.LIZIZ.fromJson(episodeData, Episode.class);
            C943450aY8 c943450aY8 = (C943450aY8) this.mView;
            Intrinsics.checkNotNull(episode);
            c943450aY8.LIZIZ(episode);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pl.con.LynxEntMixPlayer", "setEpisodeModel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxProp(name = "room-data")
    public void setRoomModel(String roomData) {
        Intrinsics.checkNotNullParameter(roomData, "roomData");
        ALog.d("ent-mix-player", O.C("roomModel: ", roomData));
        try {
            Room room = (Room) C1444660naX.LIZIZ.fromJson(roomData, Room.class);
            C943450aY8 c943450aY8 = (C943450aY8) this.mView;
            Intrinsics.checkNotNull(room);
            c943450aY8.LIZIZ(room);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pl.con.LynxEntMixPlayer", "setRoomModel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxProp(name = "speed")
    public void speed(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("speed: ");
        sb.append(f);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        Map<String, Object> map = ((C943450aY8) this.mView).f;
        if (map != null) {
            map.put("speed", Float.valueOf(f));
        }
    }

    @LynxProp(name = "start-position")
    public void startPosition(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPosition : ");
        sb.append(i);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        Map<String, Object> map = ((C943450aY8) this.mView).f;
        if (map != null) {
            map.put("start-position", Integer.valueOf(i));
        }
    }

    @LynxProp(name = "loop-range")
    public void setLoopRange(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoopRange: ");
        sb.append(readableMap);
        ALog.d("ent-mix-player", StringBuilderCache.release(sb));
        try {
            long j = readableMap.getLong("loopStart");
            try {
                long j2 = readableMap.getLong("loopEnd");
                C943450aY8 c943450aY8 = (C943450aY8) this.mView;
                Map<String, Object> map = c943450aY8.f;
                if (map != null) {
                    map.put("loop-start", Long.valueOf(j));
                }
                Map<String, Object> map2 = c943450aY8.f;
                if (map2 != null) {
                    map2.put("loop-end", Long.valueOf(j2));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pl.con.LynxEntMixPlayer", "setLoopRange", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.new5.pl.con.LynxEntMixPlayer", "setLoopRange", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
