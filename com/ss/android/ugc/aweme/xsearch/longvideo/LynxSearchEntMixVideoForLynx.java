package com.ss.android.ugc.aweme.xsearch.longvideo;

import O.O;
import X.C0YAO;
import X.C0YAV;
import X.C0YD0;
import X.C2281071EAc;
import X.C876030YIc;
import X.C943490aYC;
import X.InterfaceC942030aVq;
import X.InterfaceC943460aY9;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS198S1100000_22;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LynxSearchEntMixVideoForLynx extends PreloadedLynxUI<C943490aYC> implements C0YAV {
    public static final Lazy<Set<String>> b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(996));
    public int a;

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-ent-mix-player";
    }

    @LynxUIMethod
    public void pause() {
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.LJIIIZ();
        }
    }

    @LynxUIMethod
    public void play() {
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.LJJLIIIJLJLI();
        }
    }

    @LynxUIMethod
    public void stop() {
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.e = false;
            InterfaceC943460aY9 interfaceC943460aY9 = c943490aYC.a;
            if (interfaceC943460aY9 != null) {
                interfaceC943460aY9.stop();
            }
        }
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    public LynxSearchEntMixVideoForLynx(LynxContext lynxContext) {
        super(lynxContext);
        this.a = -1;
    }

    @LynxProp(name = "mute")
    public void mute(boolean z) {
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.setMuted(z);
        }
    }

    @LynxProp(name = "object-fit")
    public void objectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.setObjectFit(objectFit);
        }
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNull(context);
        return new C943490aYC(context);
    }

    @LynxProp(name = "repeat")
    public void repeat(boolean z) {
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.setRepeat(z);
        }
    }

    @LynxProp(name = "loop-range")
    public void setLoopRange(ReadableMap readableMap) {
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.setLoopRange(readableMap);
        }
    }

    @LynxProp(name = "speed")
    public void speed(float f) {
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null) {
            c943490aYC.setPlaybackRate(f);
        }
    }

    @LynxProp(name = "log-extra")
    public void logExtra(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap;
        C943490aYC c943490aYC;
        if (readableMap != null && (mapAsHashMap = readableMap.asHashMap()) != null && (c943490aYC = (C943490aYC) this.mView) != null) {
            c943490aYC.setLogExtra(mapAsHashMap);
        }
    }

    @LynxProp(name = "poster")
    public void poster(String poster) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(poster, "poster");
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null && (map = c943490aYC.g) != null) {
            map.put("poster", poster);
        }
    }

    @LynxUIMethod
    public void seek(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap;
        InterfaceC943460aY9 interfaceC943460aY9;
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null && readableMap != null && (mapAsHashMap = readableMap.asHashMap()) != null && (interfaceC943460aY9 = c943490aYC.a) != null) {
            interfaceC943460aY9.LIZIZ(mapAsHashMap);
        }
    }

    @LynxProp(name = "start-position")
    public void startPosition(int i) {
        Map<String, Object> map;
        C943490aYC c943490aYC = (C943490aYC) this.mView;
        if (c943490aYC != null && (map = c943490aYC.g) != null) {
            map.put("start-position", Integer.valueOf(i));
        }
    }

    @LynxProp(name = "episode")
    public void setEpisodeModel(String episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        ALog.d("LynxSearchEntMixVideoForLynx", O.C("episodeData: ", episodeData));
        try {
            Episode episode = (Episode) GsonUtil.fromJson(episodeData, Episode.class);
            C943490aYC c943490aYC = (C943490aYC) this.mView;
            Intrinsics.checkNotNull(episode);
            c943490aYC.LIZIZ(episode);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lon10.LynxSearchEntMixVideoForLynx", "setEpisodeModel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxProp(name = "room-data")
    public void setRoomModel(String roomData) {
        Intrinsics.checkNotNullParameter(roomData, "roomData");
        ALog.d("LynxSearchEntMixVideoForLynx", O.C("roomModel: ", roomData));
        try {
            Room room = (Room) GsonUtil.fromJson(roomData, Room.class);
            C943490aYC c943490aYC = (C943490aYC) this.mView;
            Intrinsics.checkNotNull(room);
            c943490aYC.LIZIZ(room);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lon10.LynxSearchEntMixVideoForLynx", "setRoomModel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        final C943490aYC view2 = (C943490aYC) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        final ALambdaS951S0100000_14 aLambdaS951S0100000_14 = new ALambdaS951S0100000_14(this, 66);
        view2.setEventChangeListener(new InterfaceC942030aVq(view2, aLambdaS951S0100000_14) { // from class: X.0aYB
            public final C943490aYC LIZ;
            public final Function2<String, Map<String, ? extends Object>, Unit> LIZIZ;

            @Override // X.InterfaceC942030aVq
            public final void LJ() {
                this.LIZIZ.invoke("play", MapsKt__MapsKt.emptyMap());
            }

            @Override // X.InterfaceC942030aVq
            public final void onEnded() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke("ended", MapsKt__MapsKt.emptyMap());
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onLoading() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke("loading", MapsKt__MapsKt.emptyMap());
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onPause() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke("pause", MapsKt__MapsKt.emptyMap());
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onStop() {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke("stop", MapsKt__MapsKt.emptyMap());
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void onTimeUpdate(long j) {
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke("timeupdate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("playTime", Long.valueOf(j))));
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void LIZ(int i) {
                View view3;
                LinearLayout linearLayout;
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke("blockshow", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("blockType", Integer.valueOf(i))));
                }
                C943490aYC c943490aYC = this.LIZ;
                View view4 = c943490aYC.j;
                if ((view4 == null || view4.getVisibility() != 0) && (view3 = c943490aYC.j) != null) {
                    view3.setVisibility(0);
                }
                LinearLayout linearLayout2 = c943490aYC.k;
                if ((linearLayout2 != null && linearLayout2.getVisibility() == 0) || (linearLayout = c943490aYC.k) == null) {
                    return;
                }
                linearLayout.setVisibility(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(aLambdaS951S0100000_14, "listener");
                this.LIZ = view2;
                this.LIZIZ = aLambdaS951S0100000_14;
            }

            @Override // X.InterfaceC942030aVq
            public final void LIZIZ(List hasRightAidList, boolean z) {
                int i;
                Intrinsics.checkNotNullParameter(hasRightAidList, "hasRightAidList");
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    Pair[] pairArr = new Pair[2];
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    pairArr[0] = TuplesKt.to("hasRight", Integer.valueOf(i));
                    pairArr[1] = TuplesKt.to("hasRightAidList", C599902Fm.LJII(hasRightAidList));
                    function2.invoke("rightUpdate", MapsKt__MapsKt.mapOf(pairArr));
                }
            }

            @Override // X.InterfaceC942030aVq
            public final void LIZJ(int i, long j) {
                View view3;
                LinearLayout linearLayout;
                Function2<String, Map<String, ? extends Object>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke("remaintimeupdate", MapsKt__MapsKt.mapOf(TuplesKt.to("remainDuration", Long.valueOf(j)), TuplesKt.to("remaimType", Integer.valueOf(i))));
                }
                C943490aYC c943490aYC = this.LIZ;
                View view4 = c943490aYC.j;
                if ((view4 == null || view4.getVisibility() != 8) && (view3 = c943490aYC.j) != null) {
                    view3.setVisibility(8);
                }
                LinearLayout linearLayout2 = c943490aYC.k;
                if ((linearLayout2 != null && linearLayout2.getVisibility() == 8) || (linearLayout = c943490aYC.k) == null) {
                    return;
                }
                linearLayout.setVisibility(8);
            }
        });
        C2281071EAc.LIZ(String.valueOf(System.identityHashCode(view2)));
    }

    @LynxProp(name = "aweme-model")
    public void setAwemeModel(String awemeModel) {
        C0YD0 c0yd0LIZIZ;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Object next;
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        ALog.d("LynxSearchEntMixVideoForLynx", O.C("awemeModel: ", awemeModel));
        try {
            Aweme aweme = (Aweme) GsonUtil.fromJson(awemeModel, Aweme.class);
            int i = this.a;
            if (i != -1 && (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i)) != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                Iterator<T> it = awemeList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        String aid = ((Aweme) next).getAid();
                        String aid2 = aweme.getAid();
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        if (Intrinsics.areEqual(aid, aid2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Aweme aweme2 = (Aweme) next;
                if (aweme2 != null) {
                    aweme = aweme2;
                }
            }
            C943490aYC c943490aYC = (C943490aYC) this.mView;
            Intrinsics.checkNotNull(aweme);
            c943490aYC.LIZIZ(aweme);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lon10.LynxSearchEntMixVideoForLynx", "setAwemeModel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        Object objCreateFailure;
        if (str != null && str.length() != 0) {
            try {
                objCreateFailure = Integer.valueOf(Integer.parseInt(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xs.lon10.LynxSearchEntMixVideoForLynx", "sesesid", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = -1;
            }
            this.a = ((Number) objCreateFailure).intValue();
            C2281071EAc.LIZIZ(AFLambdaS408S0000000_49.get$arr$(54), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS198S1100000_22(this, str, 13));
        }
    }
}
