package com.bytedance.android.livesdk.player.extrarender.multirender;

import X.C0UZL;
import X.C0ZP7;
import X.C0ZPG;
import X.C0ZPH;
import X.C0ZPO;
import X.C903140ZOj;
import X.C903440ZPn;
import X.C903460ZPp;
import X.C903470ZPq;
import X.C903550ZPy;
import Y.AObserverS252S0100000_22;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceView;
import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderController;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderView;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MultiRenderInfoHandler {
    public final MultiRenderController LIZ;
    public final C903440ZPn LIZIZ;
    public C903140ZOj LIZJ;
    public final AObserverS252S0100000_22 LIZLLL;
    public final AObserverS252S0100000_22 LJ;
    public final AObserverS252S0100000_22 LJFF;
    public final C903460ZPp LJI;
    public final AObserverS252S0100000_22 LJII;
    public final AObserverS252S0100000_22 LJIIIIZZ;
    public boolean LJIIIZ;

    public final Pair<Integer, Integer> LIZJ() {
        Point videoSize;
        Pair<Integer, Integer> pair;
        MultiRenderController multiRenderController = this.LIZ;
        ITTLivePlayer iTTLivePlayer = multiRenderController.LIZ.f2671m;
        if (iTTLivePlayer != null && (videoSize = iTTLivePlayer.getVideoSize()) != null && videoSize.x != 0 && videoSize.y != 0 && (pair = TuplesKt.to(Integer.valueOf(videoSize.x), Integer.valueOf(videoSize.y))) != null) {
            return pair;
        }
        LiveStreamData liveStreamData = multiRenderController.LIZ.y;
        if (liveStreamData != null) {
            Pair<Integer, Integer> pairLIZIZ = liveStreamData.LIZIZ();
            if (pairLIZIZ.getFirst().intValue() != 0 && pairLIZIZ.getSecond().intValue() != 0) {
                return pairLIZIZ;
            }
        }
        return null;
    }

    public final void LIZ(String str) {
        this.LIZJ = null;
        MultiRenderController multiRenderController = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearLastSeiInfo by ");
        sb.append(str);
        multiRenderController.LJIIIZ(StringBuilderCache.release(sb), true);
    }

    public final void LIZIZ(C0ZPO c0zpo, int i) {
        LivePlayerClient livePlayerClient = this.LIZ.LIZIZ;
        if (c0zpo != null) {
            IPlayerFeature.LIZ.getClass();
            livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("use_surface_crop"));
            livePlayerClient.cropSurfaceOrSurfaceHolder(c0zpo.LIZ, c0zpo.LIZIZ, c0zpo.LIZJ, c0zpo.LIZLLL, i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ZPp] */
    public MultiRenderInfoHandler(MultiRenderController controller, C903440ZPn multiRenderMgr) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(multiRenderMgr, "multiRenderMgr");
        this.LIZ = controller;
        this.LIZIZ = multiRenderMgr;
        this.LIZLLL = new AObserverS252S0100000_22(this, 9);
        this.LJ = new AObserverS252S0100000_22(this, 6);
        this.LJFF = new AObserverS252S0100000_22(this, 5);
        this.LJI = new Observer() { // from class: X.0ZPp
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                C903440ZPn c903440ZPn;
                LivePlayerView livePlayerViewLIZ;
                MultiRenderView multiRenderViewLIZIZ;
                Field declaredField;
                if (((Boolean) obj).booleanValue() && (livePlayerViewLIZ = (c903440ZPn = this.a.LIZIZ).LIZ()) != null && !(livePlayerViewLIZ.getRenderView() instanceof SurfaceView) && (multiRenderViewLIZIZ = c903440ZPn.LIZIZ()) != null && multiRenderViewLIZIZ.getVisibility() == 0) {
                    Iterator it = ((LinkedHashMap) multiRenderViewLIZIZ.d).entrySet().iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        IRenderView iRenderView = (IRenderView) ((Map.Entry) it.next()).getValue();
                        Rect rect = null;
                        obj = null;
                        Object obj2 = null;
                        if (!z) {
                            View selfView = iRenderView.getSelfView();
                            Intrinsics.checkNotNullExpressionValue(selfView, "getSelfView(...)");
                            if (selfView instanceof SurfaceView) {
                                try {
                                    Class<? super Object> superclass = selfView.getClass().getSuperclass();
                                    if (superclass != null && (declaredField = superclass.getDeclaredField("mRTLastReportedPosition")) != null) {
                                        declaredField.setAccessible(true);
                                        obj2 = declaredField.get(selfView);
                                    }
                                    if (!(obj2 instanceof Rect) || (((rect = (Rect) obj2) == null || rect.centerX() >= C0ZP9.LJ()) && !z)) {
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.multirender.MultiRenderView", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        MultiRenderController multiRenderController = multiRenderViewLIZIZ.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("abnormal case, unselected SurfaceView still on screen, try set gone/visible,");
                        sb.append(rect);
                        multiRenderController.LJIIIZ(StringBuilderCache.release(sb), false);
                        multiRenderViewLIZIZ.setVisibility(4);
                        multiRenderViewLIZIZ.setVisibility(0);
                        z = true;
                    }
                }
            }
        };
        this.LJII = new AObserverS252S0100000_22(this, 7);
        this.LJIIIIZZ = new AObserverS252S0100000_22(this, 8);
    }

    public final void LIZLLL(C903140ZOj c903140ZOj, String from, boolean z) {
        C0ZPO c0zpoB0;
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LIZ.LIZLLL && c903140ZOj != null) {
            if (!z && Intrinsics.areEqual(c903140ZOj, this.LIZJ)) {
                C903440ZPn c903440ZPn = this.LIZIZ;
                if (c903440ZPn.LIZIZ() != null) {
                    if (((C903470ZPq) c903440ZPn.LIZ.LIZJ.getValue()).LIZIZ()) {
                        Map<Integer, C0ZP7> map = c903440ZPn.LIZ.LJ.LIZIZ;
                        ArrayList arrayList = new ArrayList(map.size());
                        for (Map.Entry<Integer, C0ZP7> entry : map.entrySet()) {
                            arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue().LIZ));
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            int iIntValue = ((Number) pair.getFirst()).intValue();
                            Object second = pair.getSecond();
                            ITTLivePlayer iTTLivePlayer = c903440ZPn.LIZ.LIZ.f2671m;
                            if (iTTLivePlayer != null && (c0zpoB0 = iTTLivePlayer.b0(iIntValue)) != null && !Intrinsics.areEqual(c0zpoB0, second)) {
                                MultiRenderController multiRenderController = c903440ZPn.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("surface_");
                                sb.append(iIntValue);
                                sb.append(" player_crops[");
                                sb.append(c0zpoB0);
                                sb.append("] not match video_crops[");
                                sb.append(second);
                                sb.append(']');
                                multiRenderController.LJIIIZ(StringBuilderCache.release(sb), false);
                            }
                        }
                        return;
                    }
                    return;
                }
            }
            MultiRenderController multiRenderController2 = this.LIZ;
            ITTLivePlayer iTTLivePlayer2 = multiRenderController2.LIZ.f2671m;
            if (iTTLivePlayer2 != null) {
                if (!iTTLivePlayer2.isTextureRender() || this.LJIIIZ) {
                    this.LJIIIZ = false;
                    iTTLivePlayer2.E();
                    this.LIZ.LJIIIZ("dynamic switch texture_render", true);
                }
                Pair<Integer, Integer> pairLIZJ = LIZJ();
                if (pairLIZJ == null) {
                    this.LIZ.LJIIIZ("videoSize is error!", false);
                    return;
                }
                MultiRenderController multiRenderController3 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleMultiDisplay from: ");
                sb2.append(from);
                sb2.append(", stream_size: ");
                sb2.append(pairLIZJ);
                sb2.append(", display: ");
                sb2.append(c903140ZOj);
                multiRenderController3.LJIIIZ(StringBuilderCache.release(sb2), true);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<Integer, C0ZPH> map2 = c903140ZOj.LJFF;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<Integer, C0ZPH> entry2 : map2.entrySet()) {
                    if (entry2.getValue().LIZIZ.LIZIZ) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    int iIntValue2 = ((Number) entry3.getKey()).intValue();
                    C0ZPG c0zpg = ((C0ZPH) entry3.getValue()).LIZIZ;
                    LIZIZ(c0zpg.LIZ, iIntValue2);
                    C0ZP7 c0zp7 = this.LIZ.LJ.LIZIZ.get(Integer.valueOf(iIntValue2));
                    if (c0zp7 == null) {
                        c0zp7 = new C0ZP7(63);
                    }
                    C0ZP7 c0zp72 = c0zp7;
                    C0ZPO c0zpo = c0zpg.LIZ;
                    Intrinsics.checkNotNullParameter(c0zpo, "<set-?>");
                    c0zp72.LIZ = c0zpo;
                    c0zp72.LIZLLL = (int) (c0zpo.LIZJ * pairLIZJ.getFirst().floatValue());
                    c0zp72.LJ = (int) (c0zpo.LIZLLL * pairLIZJ.getSecond().floatValue());
                    linkedHashMap.put(Integer.valueOf(iIntValue2), c0zp72);
                }
                C0UZL c0uzl = this.LIZ.LJ;
                c0uzl.LIZ = c903140ZOj;
                c0uzl.LIZIZ = linkedHashMap;
                this.LIZJ = c903140ZOj;
                C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(this, 428), 5);
                C903550ZPy.LJ(0L, false, true, new ALambdaS853S0100000_22(this, 429), 3);
                return;
            }
            multiRenderController2.LJIIIZ("livePlayer is error", false);
        }
    }
}
