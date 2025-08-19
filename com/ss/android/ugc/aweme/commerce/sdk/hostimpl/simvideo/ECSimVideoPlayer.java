package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo;

import X.C01VX;
import X.C0XK3;
import X.C1323470kR4;
import X.C13T0;
import X.C13TV;
import X.C13ZW;
import X.C144M;
import X.C15VR;
import X.C1690670tzK;
import X.C1690690tzM;
import X.C20059413Tx;
import X.C20076713aE;
import X.C20119813hB;
import X.C20180513qy;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664220tIf;
import X.InterfaceC20076613aD;
import X.InterfaceC20091213cZ;
import X.InterfaceC20176913qO;
import X.InterfaceC20177513qU;
import X.InterfaceC20180213qv;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.Surface;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.playback.IECSubTitleListener;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoViewHelper;
import com.bytedance.android.shopping.api.video.PlayerActionFactory$ACTION;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECSimVideoExplainSwitchSurfaceAB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECSimVideoMallGuessLikeSwitchSurfaceAB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECSimVideoSurfaceOptSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.aweme.simkit.impl.player.SurfaceViewHolder;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ECSimVideoPlayer implements IECVideoPlayer, C144M {
    public final String a;
    public final SimPlayerStrategyConfig b;
    public final ECPlayerPoolManager c;
    public Boolean d;
    public final Lazy e;
    public final Lazy f;
    public final C1323470kR4 g;
    public C1690670tzK h;
    public String i;
    public final Lazy j;
    public IECVideoViewHelper k;
    public InterfaceC20076613aD l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9066m;

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final String getCurrentSimInfo() {
        return "";
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isMute() {
        return this.f9066m;
    }

    public final InterfaceC1662260tFV LIZ() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC1662260tFV) value;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILIIL() {
        Boolean bool = this.d;
        if (bool != null) {
            C01VX.LIZ().setAutoAudioFocus(bool.booleanValue());
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final long getCurPosition() {
        return LIZ().getVideoInfoProvider().getCurrentPosition();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final long getDuration() {
        return LIZ().getVideoInfoProvider().getDuration();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final long getWatchedDuration() {
        return LIZ().getVideoInfoProvider().getWatchedDuration();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isLoading() {
        return LIZ().getPlayState().isLoading();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isPaused() {
        return LIZ().getPlayState().isPaused();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isPlaying() {
        return LIZ().getPlayState().isPlaying();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void resume() {
        LIZ().resume();
        LJIILJJIL(PlayerActionFactory$ACTION.RESUME);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final int getVideoHeight() {
        IPlayer.VideoInfo videoInfo;
        InterfaceC20180213qv videoInfoProvider = LIZ().getVideoInfoProvider();
        if (videoInfoProvider != null && (videoInfo = videoInfoProvider.getVideoInfo()) != null) {
            return videoInfo.height;
        }
        return -1;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final int getVideoWidth() {
        IPlayer.VideoInfo videoInfo;
        InterfaceC20180213qv videoInfoProvider = LIZ().getVideoInfoProvider();
        if (videoInfoProvider != null && (videoInfo = videoInfoProvider.getVideoInfo()) != null) {
            return videoInfo.width;
        }
        return -1;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isIdle() {
        if (LIZ().getPlayState().getState() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isPreparing() {
        if (LIZ().getPlayState().getState() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void pause() {
        if (LIZ().getPlayState().isPaused()) {
            return;
        }
        LIZ().pause();
        LJIILJJIL(PlayerActionFactory$ACTION.PAUSE);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void preRender() {
        if (this.l != null) {
            LIZ().LJIIJ(this.l);
        } else {
            ECALogService.INSTANCE.logERROR(this.a, "preRender error, play request is null.");
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void stop() {
        if (this.i != null) {
            InterfaceC1662260tFV interfaceC1662260tFVLIZ = LIZ();
            String str = this.i;
            if (str == null) {
                str = "";
            }
            interfaceC1662260tFVLIZ.stop(str);
        } else {
            LIZ().stop();
        }
        LJIILJJIL(PlayerActionFactory$ACTION.STOP);
    }

    @Override // X.C144M
    public final IPlayerManager getPlayerManager() {
        if (this.h == null && LIZ().LLIIJLIL() != null) {
            ISimPlayer iSimPlayerLLIIJLIL = LIZ().LLIIJLIL();
            Intrinsics.checkNotNullExpressionValue(iSimPlayerLLIIJLIL, "getSimPlayer(...)");
            this.h = C1690690tzM.LIZIZ(iSimPlayerLLIIJLIL);
        }
        return this.h;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0065 A[RETURN] */
    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void release() {
        /*
            r9 = this;
            java.lang.Boolean r0 = r9.d
            if (r0 == 0) goto Lf
            boolean r1 = r0.booleanValue()
            X.13Sv r0 = X.C01VX.LIZ()
            r0.setAutoAudioFocus(r1)
        Lf:
            com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager r0 = r9.c
            r8 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r7 = "ec_player_listener_release_fix"
            r3 = 0
            r6 = 0
            r5 = 1
            if (r0 == 0) goto L7b
            com.bytedance.android.shopping.api.video.AVScene$Companion r1 = com.bytedance.android.shopping.api.video.AVScene.Companion
            com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig r0 = r9.b
            com.bytedance.android.shopping.api.video.AVScene r0 = r0.LIZ
            java.lang.String r1 = r1.avSceneConvert2String(r0)
            X.0tFV r4 = r9.LIZ()
            java.lang.String r0 = "sceneName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "player"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<X.13qw>> r0 = com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            if (r0 == 0) goto L79
            java.util.Iterator r2 = r0.iterator()
        L40:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r1 = r2.next()
            X.13qw r1 = (X.C20180313qw) r1
            X.0tFV r0 = r1.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L40
            r4.stop()
            r1.LIZIZ = r6
            r4 = 1
        L5a:
            com.bytedance.android.ec.sdk.helper.ECALogService r2 = com.bytedance.android.ec.sdk.helper.ECALogService.INSTANCE
            java.lang.String r1 = r9.a
            java.lang.String r0 = "release from player pool"
            r2.logINFO(r1, r0)
            if (r4 == 0) goto L7b
            return
        L66:
            r4.stop()
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            boolean r0 = r0.getBooleanValue(r5, r7, r8, r6)
            if (r0 == 0) goto L76
            r4.LJIIIZ(r3)
        L76:
            r4.release()
        L79:
            r4 = 0
            goto L5a
        L7b:
            kotlin.Lazy r0 = r9.j
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Lcd
            kotlin.Lazy r0 = r9.j
            java.lang.Object r4 = r0.getValue()
            X.15VR r4 = (X.C15VR) r4
            if (r4 == 0) goto Lb3
            java.lang.String r2 = r9.i
            com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.PlayerState r0 = r4.b
            if (r0 == 0) goto Lbb
            int[] r1 = X.C0NHC.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 != r5) goto Lbb
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            boolean r0 = r0.getBooleanValue(r5, r7, r8, r6)
            if (r0 == 0) goto Lac
            X.0tFV r0 = r4.a
            r0.LJIIIZ(r3)
        Lac:
            X.0tFV r0 = r4.a
            r0.release()
            r4.b = r3
        Lb3:
            r9.i = r3
            com.bytedance.android.shopping.api.video.PlayerActionFactory$ACTION r0 = com.bytedance.android.shopping.api.video.PlayerActionFactory$ACTION.RELEASE
            r9.LJIILJJIL(r0)
            return
        Lbb:
            if (r2 == 0) goto Lc7
            X.0tFV r0 = r4.a
            r0.stop(r2)
        Lc2:
            com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.PlayerState r0 = com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.PlayerState.NEED_RELEASE
            r4.b = r0
            goto Lb3
        Lc7:
            X.0tFV r0 = r4.a
            r0.stop()
            goto Lc2
        Lcd:
            X.0tFV r0 = r9.LIZ()
            r0.LJIIIZ(r3)
            X.0tFV r0 = r9.LIZ()
            r0.release()
            goto Lb3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer.release():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean play() {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer.play():boolean");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILL(IECVideoViewHelper iECVideoViewHelper) {
        this.k = iECVideoViewHelper;
    }

    @Override // X.C144M
    public final void LIZIZ(Video video) {
        Intrinsics.checkNotNullParameter(video, "video");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILJJIL(PlayerActionFactory$ACTION actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void loop(boolean z) {
        LIZ().setLoop(z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void preLoad(int i) {
        LJ(this.l, i);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void setSpeed(float f) {
        LIZ().setSpeed(f);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void configGaussianParams(Bundle bundle) {
        ISimPlayer iSimPlayerLLIIJLIL;
        InterfaceC1662260tFV interfaceC1662260tFVLIZ = LIZ();
        if (interfaceC1662260tFVLIZ != null && (iSimPlayerLLIIJLIL = interfaceC1662260tFVLIZ.LLIIJLIL()) != null) {
            iSimPlayerLLIIJLIL.configGaussianParams(bundle);
        }
    }

    @Override // X.C144M
    public final void LIZJ(OnUIPlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        C1323470kR4 c1323470kR4 = this.g;
        c1323470kR4.getClass();
        if (!c1323470kR4.c.remove(playListener)) {
            ECALogService.INSTANCE.logWARN(c1323470kR4.a, "remove legacy listener which doesn't exist in list.");
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void seekTo(float f) {
        LIZ().seek(f);
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo, ");
        sb.append(f);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void bindVideoModel(final ECVideoModel model) throws JSONException {
        Intrinsics.checkNotNullParameter(model, "model");
        final AVScene scene = this.b.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC20076613aD interfaceC20076613aD = new InterfaceC20076613aD() { // from class: X.13kB
            @Override // X.InterfaceC20076613aD
            public final String LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ void LIZLLL() {
            }

            @Override // X.InterfaceC20076613aD
            public final String LJII() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ String getAwemeId() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ InterfaceC20084013bP getVideoModel() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final List<JsonElement> LIZ() {
                return model.LJIIIIZZ;
            }

            @Override // X.InterfaceC20076613aD
            public final long LIZJ() {
                return model.LJI;
            }

            @Override // X.InterfaceC20076613aD
            public final float getAspectRatio() {
                return model.LJII;
            }

            @Override // X.InterfaceC20076613aD
            public final long getDuration() {
                return model.getDuration();
            }

            @Override // X.InterfaceC20076613aD
            public final String getKey() {
                return model.getKey();
            }

            @Override // X.InterfaceC20076613aD
            public final String getRatio() {
                return model.LIZJ;
            }

            @Override // X.InterfaceC20076613aD
            public final HashMap<String, Object> LJFF() {
                return MapsKt__MapsKt.hashMapOf(TuplesKt.to("sub_enter_from", scene.getSubTag()));
            }

            @Override // X.InterfaceC20076613aD
            public final String getSubTag() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene.getSubTag());
                sb.append("_sim");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC20076613aD
            public final List<InterfaceC20079613ah> LJI() {
                List<ECPlayItem> list = model.LJ;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (ECPlayItem eCPlayItem : list) {
                        Intrinsics.checkNotNullParameter(eCPlayItem, "<this>");
                        arrayList.add(new C20185013rh(eCPlayItem));
                    }
                    return arrayList;
                }
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final List<InterfaceC20079613ah> LJIIIIZZ() {
                List<ECPlayItem> list = model.LIZLLL;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (ECPlayItem eCPlayItem : list) {
                    Intrinsics.checkNotNullParameter(eCPlayItem, "<this>");
                    arrayList.add(new C20185013rh(eCPlayItem));
                }
                return arrayList;
            }

            @Override // X.InterfaceC20076613aD
            public final C13ZW LJ() {
                long jIntValue;
                Integer numValueOf;
                ECPlayerOptions eCPlayerOptions = model.LJFF;
                C13ZW c13zwLIZ = null;
                if (eCPlayerOptions != null) {
                    c13zwLIZ = C20119813hB.LIZ(eCPlayerOptions);
                    AVScene aVScene = scene;
                    ECVideoModel eCVideoModel = model;
                    c13zwLIZ.LJJ = aVScene.getTag();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aVScene.getSubTag());
                    sb.append("_sim");
                    c13zwLIZ.LJJI = StringBuilderCache.release(sb);
                    List<ExplainReplaySubTitle> list = eCVideoModel.LJIIJJI;
                    final IECSubTitleListener iECSubTitleListener = eCVideoModel.LJIIL;
                    if (list != null && iECSubTitleListener != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(aVScene.getTag());
                        sb2.append('_');
                        sb2.append(aVScene.getSubTag());
                        SimPlayOption simPlayOption = new SimPlayOption(StringBuilderCache.release(sb2));
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (true) {
                            jIntValue = 0;
                            if (!it.hasNext()) {
                                break;
                            }
                            ExplainReplaySubTitle explainReplaySubTitle = (ExplainReplaySubTitle) it.next();
                            long id = explainReplaySubTitle.getId();
                            String languageCode = explainReplaySubTitle.getLanguageCode();
                            String str = "";
                            if (languageCode == null) {
                                languageCode = "";
                            }
                            long jLJFF = C1027390cjW.LJFF(0L, explainReplaySubTitle.getLanguageId());
                            String url = explainReplaySubTitle.getUrl();
                            if (url == null) {
                                url = "";
                            }
                            long urlExpire = explainReplaySubTitle.getUrlExpire();
                            String format = explainReplaySubTitle.getFormat();
                            if (format != null) {
                                str = format;
                            }
                            Integer numValueOf2 = Integer.valueOf(explainReplaySubTitle.getVideoSubTitleId());
                            if (numValueOf2 != null) {
                                jIntValue = numValueOf2.intValue();
                            }
                            arrayList.add(new SubTitle.SubTitleInfo(id, languageCode, jLJFF, url, urlExpire, str, jIntValue));
                        }
                        SubTitle.C0340SubTitle c0340SubTitle = new SubTitle.C0340SubTitle(arrayList);
                        InterfaceC20072113Yu interfaceC20072113Yu = new InterfaceC20072113Yu() { // from class: X.13kC
                            @Override // X.InterfaceC20072113Yu
                            public final void onSubInfo(String info) {
                                Intrinsics.checkNotNullParameter(info, "info");
                                iECSubTitleListener.onSubInfo(info);
                            }
                        };
                        ExplainReplaySubTitle explainReplaySubTitle2 = (ExplainReplaySubTitle) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        if (explainReplaySubTitle2 != null && (numValueOf = Integer.valueOf(explainReplaySubTitle2.getVideoSubTitleId())) != null) {
                            jIntValue = numValueOf.intValue();
                        }
                        simPlayOption.LJ = new SubTitle(c0340SubTitle, interfaceC20072113Yu, jIntValue);
                        c13zwLIZ.LJJJIL = simPlayOption;
                    }
                }
                return c13zwLIZ;
            }
        };
        this.l = interfaceC20076613aD;
        PlayerActionFactory$ACTION playerActionFactory$ACTION = PlayerActionFactory$ACTION.BIND_DATA;
        C20076713aE.LIZIZ(interfaceC20076613aD);
        LJIILJJIL(playerActionFactory$ACTION);
        this.i = interfaceC20076613aD.getKey();
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindVideoModel, ");
        sb.append(model);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void registerPlayerListener(IECPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.LIZ(listener);
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerPlayerListener,，");
        sb.append(listener);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void removePlayerListener(IECPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1323470kR4 c1323470kR4 = this.g;
        c1323470kR4.getClass();
        if (!c1323470kR4.b.remove(listener)) {
            ECALogService.INSTANCE.logWARN(c1323470kR4.a, "remove listener which doesn't exist in list.");
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removePlayerListener, ");
        sb.append(listener);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // X.C144M
    public final void setPlayListener(OnUIPlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        C1323470kR4 c1323470kR4 = this.g;
        c1323470kR4.getClass();
        if (c1323470kR4.c.contains(playListener)) {
            ECALogService.INSTANCE.logWARN(c1323470kR4.a, "Add legacy listener which has already existed in list.");
        } else {
            c1323470kR4.c.add(playListener);
        }
    }

    public ECSimVideoPlayer(final SimPlayerStrategyConfig config) {
        ECPlayerPoolManager eCPlayerPoolManager;
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSimVideoPlayer[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
        this.b = config;
        if (config.LIZJ) {
            eCPlayerPoolManager = ECPlayerPoolManager.LIZ;
        } else {
            eCPlayerPoolManager = null;
        }
        this.c = eCPlayerPoolManager;
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC1662260tFV>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer$player$2
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ X.InterfaceC1662260tFV invoke() {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer r0 = r8.this$0
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager r6 = r0.c
                    r4 = 0
                    if (r6 == 0) goto L57
                    com.bytedance.android.shopping.api.video.AVScene$Companion r1 = com.bytedance.android.shopping.api.video.AVScene.Companion
                    com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig r0 = r0.b
                    com.bytedance.android.shopping.api.video.AVScene r0 = r0.LIZ
                    java.lang.String r7 = r1.avSceneConvert2String(r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer r0 = r8.this$0
                    com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig r0 = r0.b
                    int r5 = r0.LIZLLL
                    monitor-enter(r6)
                    java.lang.String r0 = "sceneName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)     // Catch: java.lang.Throwable -> L51
                    com.bytedance.android.ec.sdk.helper.ECALogService r3 = com.bytedance.android.ec.sdk.helper.ECALogService.INSTANCE     // Catch: java.lang.Throwable -> L51
                    java.lang.String r2 = "ECPlayerPoolManager"
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L51
                    java.lang.String r0 = "try to allocPlayer in: "
                    r1.append(r0)     // Catch: java.lang.Throwable -> L51
                    r1.append(r7)     // Catch: java.lang.Throwable -> L51
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L51
                    r3.logINFO(r2, r0)     // Catch: java.lang.Throwable -> L51
                    com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Throwable -> L51
                    java.lang.String r2 = "ec_player_home_detail_release_fix_v2"
                    r1 = 31744(0x7c00, float:4.4483E-41)
                    r0 = 1
                    boolean r0 = r3.getBooleanValue(r0, r2, r1, r4)     // Catch: java.lang.Throwable -> L51
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager.LIZJ(r7)     // Catch: java.lang.Throwable -> L51
                L46:
                    X.0tFV r2 = com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager.LIZIZ(r7)     // Catch: java.lang.Throwable -> L51
                    if (r2 != 0) goto L54
                    X.0tFV r2 = com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager.LIZ(r5, r7)     // Catch: java.lang.Throwable -> L51
                    goto L54
                L51:
                    r0 = move-exception
                    monitor-exit(r6)
                    throw r0
                L54:
                    monitor-exit(r6)
                    if (r2 != 0) goto L5f
                L57:
                    X.13Sv r0 = X.C01VX.LIZ()
                    X.0tFV r2 = r0.createPlayer()
                L5f:
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer r1 = r8.this$0
                    X.13Sv r0 = X.C01VX.LIZ()
                    boolean r0 = r0.getAutoAudioFocus()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r1.d = r0
                    X.13Sv r0 = X.C01VX.LIZ()
                    r0.setAutoAudioFocus(r4)
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer r0 = r8.this$0
                    X.0kR4 r0 = r0.g
                    r2.LJIIIZ(r0)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer$player$2.invoke():java.lang.Object");
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy((ECSimVideoPlayer$preLoader$2) new Function0<InterfaceC1664220tIf>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer$preLoader$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ InterfaceC1664220tIf invoke() {
                return C01VX.LIZ().getPreLoader();
            }
        });
        this.g = new C1323470kR4();
        this.j = LazyKt__LazyJVMKt.lazy(new Function0<C15VR>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer$stopReleaseHelper$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C15VR invoke() {
                if (config.LJ) {
                    C15VR c15vr = new C15VR(this.LIZ());
                    this.g.LIZ(c15vr);
                    return c15vr;
                }
                return null;
            }
        });
    }

    @Override // X.C144M
    public final void LIZLLL(final Aweme awe) throws JSONException {
        Intrinsics.checkNotNullParameter(awe, "awe");
        C13TV c13tv = C13TV.LIZ;
        final AVScene scene = this.b.LIZ;
        c13tv.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        final C13T0 c13t0 = null;
        if (awe.getVideo() == null) {
            ECLogService.INSTANCE.tag("AwemeVideoConverter").e("", new Exception("toRequest fail, video is null"));
            return;
        }
        final Video video = awe.getVideo();
        if (video == null) {
            return;
        }
        if (video.getPlayAddrH265() != null) {
            VideoUrlModel playAddrH265 = video.getPlayAddrH265();
            Intrinsics.checkNotNullExpressionValue(playAddrH265, "getPlayAddrH265(...)");
            c13t0 = new C13T0(playAddrH265);
        }
        InterfaceC20076613aD interfaceC20076613aD = new InterfaceC20076613aD() { // from class: X.13TU
            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ List LIZ() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ String LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ void LIZLLL() {
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ String LJII() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ String getAwemeId() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final InterfaceC20084013bP getVideoModel() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final long LIZJ() {
                return video.cdnUrlExpired;
            }

            @Override // X.InterfaceC20076613aD
            public final long getDuration() {
                return video.getDuration();
            }

            @Override // X.InterfaceC20076613aD
            public final String getSubTag() {
                return scene.getSubTag();
            }

            @Override // X.InterfaceC20076613aD
            public final String getKey() {
                String aid = awe.getAid();
                if (aid == null) {
                    return "";
                }
                return aid;
            }

            @Override // X.InterfaceC20076613aD
            public final String getRatio() {
                String ratio = video.getRatio();
                if (ratio == null) {
                    return "";
                }
                return ratio;
            }

            @Override // X.InterfaceC20076613aD
            public final C13ZW LJ() {
                C13ZW c13zw = new C13ZW();
                AVScene aVScene = scene;
                c13zw.LJJ = aVScene.getTag();
                c13zw.LJJI = aVScene.getSubTag();
                return c13zw;
            }

            @Override // X.InterfaceC20076613aD
            public final HashMap<String, Object> LJFF() {
                return MapsKt__MapsKt.hashMapOf(TuplesKt.to("sub_enter_from", scene.getSubTag()));
            }

            @Override // X.InterfaceC20076613aD
            public final float getAspectRatio() {
                if (video.getWidth() != 0 && video.getHeight() != 0) {
                    return (video.getWidth() * 1.0f) / video.getHeight();
                }
                return 0.0f;
            }

            @Override // X.InterfaceC20076613aD
            public final List<InterfaceC20079613ah> LJI() {
                ArrayList arrayList = new ArrayList();
                List<BitRate> bitRate = video.getBitRate();
                if (bitRate != null && bitRate.size() != 0) {
                    for (final BitRate bitRate2 : bitRate) {
                        C13TV c13tv2 = C13TV.LIZ;
                        Aweme aweme = awe;
                        Intrinsics.checkNotNull(bitRate2);
                        c13tv2.getClass();
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(bitRate2, "bitRate");
                        final UrlModel playAddr = bitRate2.getPlayAddr();
                        arrayList.add(new InterfaceC20079613ah() { // from class: X.13Sr
                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getHeight() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ void getUri() {
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getWidth() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final int getBitRate() {
                                return bitRate2.getBitRate();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final int getQualityType() {
                                return bitRate2.getQualityType();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final int LIZ() {
                                Integer num = bitRate2.isBytevc1;
                                if (num != null && num.intValue() == 1) {
                                    return 1;
                                }
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final String LIZIZ() {
                                String uri;
                                UrlModel urlModel = playAddr;
                                if (urlModel == null || (uri = urlModel.getUri()) == null) {
                                    return "";
                                }
                                return uri;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final String getGearName() {
                                String gearName = bitRate2.getGearName();
                                if (gearName == null) {
                                    return "";
                                }
                                return gearName;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final String getKey() {
                                String urlKey;
                                UrlModel urlModel = playAddr;
                                if (urlModel == null || (urlKey = urlModel.getUrlKey()) == null) {
                                    return "";
                                }
                                return urlKey;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final long getSize() {
                                UrlModel urlModel = playAddr;
                                if (urlModel != null) {
                                    return urlModel.getSize();
                                }
                                return 0L;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final List<String> getUrls() {
                                UrlModel urlModel = playAddr;
                                if (urlModel == null) {
                                    return CollectionsKt__CollectionsKt.emptyList();
                                }
                                List<String> urlList = urlModel.getUrlList();
                                if (urlList != null) {
                                    return urlList;
                                }
                                return new ArrayList();
                            }
                        });
                    }
                    return arrayList;
                }
                if (c13t0 != null) {
                    C13TV c13tv3 = C13TV.LIZ;
                    VideoUrlModel playAddrH2652 = video.getPlayAddrH265();
                    Intrinsics.checkNotNullExpressionValue(playAddrH2652, "getPlayAddrH265(...)");
                    c13tv3.getClass();
                    arrayList.add(new C13T0(playAddrH2652));
                }
                return arrayList;
            }

            @Override // X.InterfaceC20076613aD
            public final List<InterfaceC20079613ah> LJIIIIZZ() {
                ArrayList arrayList = new ArrayList();
                if (video.getPlayAddrH264() != null) {
                    C13TV c13tv2 = C13TV.LIZ;
                    VideoUrlModel playAddrH264 = video.getPlayAddrH264();
                    Intrinsics.checkNotNullExpressionValue(playAddrH264, "getPlayAddrH264(...)");
                    c13tv2.getClass();
                    arrayList.add(new C13T0(playAddrH264));
                }
                if (video.getPlayAddrH265() != null) {
                    C13TV c13tv3 = C13TV.LIZ;
                    VideoUrlModel playAddrH2652 = video.getPlayAddrH265();
                    Intrinsics.checkNotNullExpressionValue(playAddrH2652, "getPlayAddrH265(...)");
                    c13tv3.getClass();
                    arrayList.add(new C13T0(playAddrH2652));
                }
                return arrayList;
            }
        };
        this.l = interfaceC20076613aD;
        PlayerActionFactory$ACTION playerActionFactory$ACTION = PlayerActionFactory$ACTION.BIND_DATA;
        C20076713aE.LIZIZ(interfaceC20076613aD);
        LJIILJJIL(playerActionFactory$ACTION);
        this.i = interfaceC20076613aD.getKey();
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindAwemeVideoModel, ");
        sb.append(interfaceC20076613aD);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void mergeVideoPlayOptions(ECPlayerOptions options) throws JSONException {
        Intrinsics.checkNotNullParameter(options, "options");
        final InterfaceC20076613aD interfaceC20076613aD = this.l;
        if (interfaceC20076613aD != null) {
            C13TV c13tv = C13TV.LIZ;
            final C13ZW c13zwLIZ = C20119813hB.LIZ(options);
            final AVScene scene = this.b.LIZ;
            c13tv.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.l = new InterfaceC20076613aD() { // from class: X.13aB
                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ List LIZ() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ void LIZLLL() {
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String LJII() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String getAwemeId() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final long LIZJ() {
                    return interfaceC20076613aD.LIZJ();
                }

                @Override // X.InterfaceC20076613aD
                public final HashMap<String, Object> LJFF() {
                    return interfaceC20076613aD.LJFF();
                }

                @Override // X.InterfaceC20076613aD
                public final List<InterfaceC20079613ah> LJI() {
                    return interfaceC20076613aD.LJI();
                }

                @Override // X.InterfaceC20076613aD
                public final float getAspectRatio() {
                    return interfaceC20076613aD.getAspectRatio();
                }

                @Override // X.InterfaceC20076613aD
                public final long getDuration() {
                    return interfaceC20076613aD.getDuration();
                }

                @Override // X.InterfaceC20076613aD
                public final String getRatio() {
                    return interfaceC20076613aD.getRatio();
                }

                @Override // X.InterfaceC20076613aD
                public final String getSubTag() {
                    return interfaceC20076613aD.getSubTag();
                }

                @Override // X.InterfaceC20076613aD
                public final InterfaceC20084013bP getVideoModel() {
                    return interfaceC20076613aD.getVideoModel();
                }

                @Override // X.InterfaceC20076613aD
                public final List<InterfaceC20079613ah> LJIIIIZZ() {
                    List<InterfaceC20079613ah> listLJIIIIZZ = interfaceC20076613aD.LJIIIIZZ();
                    if (listLJIIIIZZ == null) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    return listLJIIIIZZ;
                }

                @Override // X.InterfaceC20076613aD
                public final String getKey() {
                    String key = interfaceC20076613aD.getKey();
                    if (key == null) {
                        return "";
                    }
                    return key;
                }

                @Override // X.InterfaceC20076613aD
                public final C13ZW LJ() {
                    C13ZW c13zw = c13zwLIZ;
                    AVScene aVScene = scene;
                    if (c13zw != null) {
                        c13zw.LJJ = aVScene.getTag();
                        c13zw.LJJI = aVScene.getSubTag();
                    }
                    return c13zw;
                }
            };
        }
        PlayerActionFactory$ACTION playerActionFactory$ACTION = PlayerActionFactory$ACTION.BIND_DATA;
        InterfaceC20076613aD interfaceC20076613aD2 = this.l;
        if (interfaceC20076613aD2 != null) {
            C20076713aE.LIZIZ(interfaceC20076613aD2);
        }
        LJIILJJIL(playerActionFactory$ACTION);
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindVideoPlayOptions, ");
        sb.append(options);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void mute(boolean z) throws JSONException {
        if (z) {
            LIZ().getConfigSetter().mute();
        } else {
            LIZ().getConfigSetter().unmute();
        }
        this.f9066m = z;
        PlayerActionFactory$ACTION playerActionFactory$ACTION = PlayerActionFactory$ACTION.MUTE;
        new JSONObject().put("isMute", this.f9066m);
        LJIILJJIL(playerActionFactory$ACTION);
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute, ");
        sb.append(z);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIIJJI(float f, float f2) {
        LIZ().getConfigSetter().setVolume(f, f2);
    }

    public final void LJ(InterfaceC20076613aD interfaceC20076613aD, int i) {
        if (interfaceC20076613aD != null && i > 0) {
            Object value = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((InterfaceC1664220tIf) value).preload(CollectionsKt__CollectionsJVMKt.listOf(interfaceC20076613aD), i);
            ECALogService eCALogService = ECALogService.INSTANCE;
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareVideoModel, ");
            sb.append(interfaceC20076613aD);
            sb.append(", ");
            sb.append(i);
            eCALogService.logINFO(str, StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIIL(final C20180513qy host, final boolean z) {
        AVScene aVScene;
        Intrinsics.checkNotNullParameter(host, "host");
        SimPlayerStrategyConfig config = this.b;
        Intrinsics.checkNotNullParameter(config, "config");
        boolean z2 = false;
        if (VideoSurfaceHolderImpl.LJIILIIL() && (((aVScene = config.LIZ) == AVScene.CONTENT_LIVE_REPLAY && ((Boolean) ECSimVideoExplainSwitchSurfaceAB.LIZ.getValue()).booleanValue()) || (ArraysKt___ArraysKt.contains(new AVScene[]{AVScene.MALL, AVScene.MALL_HEVC}, aVScene) && ((Boolean) ECSimVideoMallGuessLikeSwitchSurfaceAB.LIZ.getValue()).booleanValue()))) {
            z2 = true;
        }
        if (!z2) {
            LIZ().LJ(new InterfaceC20091213cZ() { // from class: X.13qx
                @Override // X.InterfaceC20091213cZ
                public final /* synthetic */ Surface getSurface() {
                    return null;
                }

                @Override // X.InterfaceC20091213cZ
                public final boolean isUseTextureViewDirectly() {
                    return true;
                }

                @Override // X.InterfaceC20091213cZ
                public final boolean useForSharePlayer() {
                    return z;
                }

                @Override // X.InterfaceC20091213cZ
                public final FrameLayout getPlayViewContainer() {
                    return host.LIZ;
                }
            });
        } else {
            final InterfaceC1662260tFV interfaceC1662260tFVLIZ = LIZ();
            AVScene scene = this.b.LIZ;
            FrameLayout container = host.LIZ;
            Intrinsics.checkNotNullParameter(interfaceC1662260tFVLIZ, "<this>");
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(container, "container");
            container.setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            if (((List) ECSimVideoSurfaceOptSetting.LIZIZ.getValue()).contains(scene.getSubTag())) {
                final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(container, true);
                videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0tfI
                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed() {
                        ECLogService.INSTANCE.tag("ECSimVideoPlayerUtils").i("onSurfaceDestroyed");
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                        onSurfaceDestroyed();
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(int i, int i2) {
                        ISimPlayer iSimPlayerLLIIJLIL = interfaceC1662260tFVLIZ.LLIIJLIL();
                        if (iSimPlayerLLIIJLIL != null) {
                            iSimPlayerLLIIJLIL.setSurface(videoSurfaceHolderImplLJIIJ.getSurface());
                        }
                        ECLogService.INSTANCE.tag("ECSimVideoPlayerUtils").i("onSurfaceAvailable");
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                        onSurfaceAvailable(i, i2);
                    }
                });
            } else {
                C0XK3 c0xk3 = new C0XK3(C20059413Tx.LIZ);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                container.addView(c0xk3, layoutParams);
                final SurfaceViewHolder surfaceViewHolder = new SurfaceViewHolder(c0xk3);
                surfaceViewHolder.c = new InterfaceC20177513qU() { // from class: X.13qf
                    @Override // X.InterfaceC20177513qU
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC20177513qU
                    public final void onSurfaceDestroy() {
                    }

                    @Override // X.InterfaceC20177513qU
                    public final void LIZ() {
                        ISimPlayer iSimPlayerLLIIJLIL = interfaceC1662260tFVLIZ.LLIIJLIL();
                        if (iSimPlayerLLIIJLIL != null) {
                            iSimPlayerLLIIJLIL.setSurface(surfaceViewHolder.b, true);
                        }
                    }
                };
            }
            ECALogService eCALogService = ECALogService.INSTANCE;
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changePlayerHost with SurfaceView, ");
            sb.append(host);
            eCALogService.logINFO(str, StringBuilderCache.release(sb));
        }
        ECALogService eCALogService2 = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("changePlayerHost, ");
        sb2.append(host);
        eCALogService2.logINFO(str2, StringBuilderCache.release(sb2));
    }
}
