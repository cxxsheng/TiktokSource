package com.ss.android.ugc.gamora.recorder.musicpanel;

import X.C0GX3;
import X.C0R1K;
import X.C0R66;
import X.C0RGR;
import X.C14IP;
import X.C1AOH;
import X.C1DQ2;
import X.C1DQS;
import X.C1DU3;
import X.C1DUZ;
import X.C1DWL;
import X.C2317371Fga;
import X.C513650JyS;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680610Qg4;
import X.C690170QvU;
import X.C690520Qw3;
import X.C692300Qyv;
import X.C692320Qyx;
import X.C693630R2o;
import X.C694460R5t;
import X.C695330R9c;
import X.C701690RXo;
import X.C705960Rfr;
import X.C706030Rfy;
import X.C706040Rfz;
import X.C706050Rg0;
import X.InterfaceC2260621DTl;
import X.InterfaceC680210QfQ;
import X.InterfaceC681350QhG;
import X.InterfaceC683460Qkf;
import X.InterfaceC684500QmL;
import X.InterfaceC687510QrC;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC692550QzK;
import X.InterfaceC694490R5w;
import X.InterfaceC720800S9b;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.CutMusicParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene;
import com.ss.android.vesdk.VEListener;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class RecordMusicPanelScene extends UIScene<C706030Rfy, Unit> implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer a;
    public final InterfaceC683460Qkf b;
    public final Function1<Boolean, Unit> c;
    public final C680150QfK d;
    public final C690520Qw3 e;
    public final C680150QfK f;
    public final C680610Qg4 g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f14014m;
    public final C680160QfL n;
    public final Lazy o;
    public final C680160QfL p;
    public final Lazy q;
    public C706040Rfz r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14015t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public C1DQ2 x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final InterfaceC690560Qw7 LLJJIJIL() {
        return (InterfaceC690560Qw7) this.f.getValue(this, A[2]);
    }

    public final C0RGR LLJJJ() {
        return (C0RGR) this.e.getValue(this, A[1]);
    }

    public final MusicBuzModel LLJJJIL() {
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            return C1DWL.LIZIZ(aVMusic);
        }
        return null;
    }

    public final InterfaceC720800S9b LLJJL() {
        return (InterfaceC720800S9b) this.v.getValue();
    }

    public final InterfaceC688630Qt0 LLJLLIL() {
        return (InterfaceC688630Qt0) this.g.getValue(this, A[3]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.d.getValue(this, A[0]);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLJJL().onDestroy();
        C1DQ2 c1dq2 = this.x;
        if (c1dq2 != null) {
            c1dq2.LJII(null);
        }
        C1DQ2 c1dq22 = this.x;
        if (c1dq22 != null) {
            c1dq22.release();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        C1DQ2 c1dq2;
        super.onPause();
        if (LLJJL().isShowing() && (c1dq2 = this.x) != null) {
            c1dq2.pause();
        }
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        C0RGR c0rgrLLJJJ;
        C692300Qyv<Boolean> c692300QyvJN0;
        super.onResume();
        if (LLJJL().isShowing() && (c0rgrLLJJJ = LLJJJ()) != null && (c692300QyvJN0 = c0rgrLLJJJ.JN0()) != null && Intrinsics.areEqual(c692300QyvJN0.getValue(), Boolean.FALSE)) {
            LLJJIJIIJIL();
        }
        if (getShortVideoContext().S != AutoPlayType.AUTO_PLAY_TYPE_DEFAULT) {
            SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0Rfw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0RGR c0rgrLLJJJ2 = this.a.LLJJJ();
                    if (c0rgrLLJJJ2 != null) {
                        c0rgrLLJJJ2.T5(true);
                    }
                }
            }, 300L);
        }
    }

    public final long LLJLIL() {
        String localPath;
        long jLIZ = C694460R5t.LIZ(getShortVideoContext());
        if (!getShortVideoContext().b.x) {
            jLIZ = 15000;
        }
        if (!getShortVideoContext().b.E && LLJJJIL() != null && getShortVideoContext().b.f12347t > 0) {
            MusicBuzModel music = LLJJJIL();
            Intrinsics.checkNotNull(music);
            MusicBuzModel musicBuzModelLLJJJIL = LLJJJIL();
            if (musicBuzModelLLJJJIL != null) {
                localPath = musicBuzModelLLJJJIL.getLocalPath();
            } else {
                localPath = null;
            }
            Intrinsics.checkNotNullParameter(music, "music");
            return Math.min(jLIZ, C695330R9c.LIZIZ(music.getPresenterDuration(), localPath, C1DWL.LIZ(music)) - getShortVideoContext().b.f12347t);
        }
        return jLIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordMusicPanelScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordMusicPanelScene.class, "chooseMusicApi", "getChooseMusicApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/ChooseMusicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordMusicPanelScene.class, "cameraApi", "getCameraApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordMusicPanelScene.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordMusicPanelScene.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordMusicPanelScene.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordMusicPanelScene.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RecordMusicPanelScene.class, "smartScanComponent", "getSmartScanComponent()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(RecordMusicPanelScene.class, "activityRegistry", "getActivityRegistry()Lcom/ss/android/ugc/tools/view/activity/AVListenableActivityRegistry;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(RecordMusicPanelScene.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(RecordMusicPanelScene.class, "maskComponent", "getMaskComponent()Lcom/ss/android/ugc/gamora/recorder/mask/MaskApiComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(RecordMusicPanelScene.class, "delegateLogicActivity", "getDelegateLogicActivity()Lcom/ss/android/ugc/aweme/shortvideo/record/IDelegateLogicActivity;", 0);
        Reflection.property1(propertyReference1Impl12);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void LLJJIJIIJIL() {
        int iLLJLIL;
        String urlKey;
        MusicBuzModel musicBuzModelLLJJJIL = LLJJJIL();
        if (musicBuzModelLLJJJIL != null) {
            int i = getShortVideoContext().b.f12347t;
            if (i == 0) {
                iLLJLIL = musicBuzModelLLJJJIL.getPresenterDuration();
            } else {
                iLLJLIL = ((int) LLJLIL()) + i;
            }
            String localPath = musicBuzModelLLJJJIL.getLocalPath();
            if (localPath == null) {
                C1AOH c1aoh = C2317371Fga.LJII;
                UrlModel playUrl = musicBuzModelLLJJJIL.getMusic().getPlayUrl();
                String mid = musicBuzModelLLJJJIL.getMusic().getMid();
                if (mid == null) {
                    mid = "";
                }
                localPath = c1aoh.LIZ(playUrl, mid);
            }
            C1DQ2 c1dq2 = this.x;
            if (c1dq2 != null) {
                C14IP c14ip = new C14IP();
                UrlModel playUrl2 = musicBuzModelLLJJJIL.getMusic().getPlayUrl();
                List<String> urlList = null;
                if (playUrl2 != null) {
                    urlKey = playUrl2.getUrlKey();
                } else {
                    urlKey = null;
                }
                c14ip.LJIIIIZZ = urlKey;
                c14ip.LJII = musicBuzModelLLJJJIL.getMusic().getMid();
                c14ip.LJFF = musicBuzModelLLJJJIL.getPresenterDuration();
                if (StringsKt__StringsJVMKt.startsWith$default(localPath, "http", false, 2, null)) {
                    UrlModel playUrl3 = musicBuzModelLLJJJIL.getMusic().getPlayUrl();
                    if (playUrl3 != null) {
                        urlList = playUrl3.getUrlList();
                    }
                    c14ip.LIZIZ = urlList;
                } else {
                    c14ip.LIZ = localPath;
                }
                c1dq2.LJIIJ(i, iLLJLIL, c14ip, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011b A[PHI: r7
      0x011b: PHI (r7v2 com.ss.android.ugc.aweme.shortvideo.AVMusic) = 
      (r7v1 com.ss.android.ugc.aweme.shortvideo.AVMusic)
      (r7v1 com.ss.android.ugc.aweme.shortvideo.AVMusic)
      (r7v1 com.ss.android.ugc.aweme.shortvideo.AVMusic)
      (r7v4 com.ss.android.ugc.aweme.shortvideo.AVMusic)
     binds: [B:57:0x0106, B:59:0x010e, B:61:0x0118, B:50:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLLL() {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene.LLJLLL():void");
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C706030Rfy) obj).LIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1297), 2, null);
        C690170QvU.LJ(this, C0RGR.class, new ALambdaS900S0100000_16(this, 1298));
        LLJJIJIL().cY0().observe(this, new C513650JyS(new ALambdaS900S0100000_16(this, 1299)));
        LLJJL().LJJIJ(new C1DU3() { // from class: X.0Rfs
            @Override // X.C1DU3
            public final void LLILLJJLI(String tabName) {
                Intrinsics.checkNotNullParameter(tabName, "tabName");
            }

            @Override // X.C1DU3
            public final void LLII(MusicBuzModel musicBuzModel, int i, int i2, String tabName) {
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                this.a.getShortVideoContext().l = i2;
                this.a.getShortVideoContext().f12358m = i + 1;
            }
        });
        LLJJL().LJJIZ(new C706050Rg0() { // from class: X.0Rfq
            @Override // X.C706050Rg0, com.ss.android.ugc.aweme.music.ui.ITransition
            public final void onShowEnd() {
                this.LIZ.LLJJIJIIJIL();
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZIZ() {
                this.LIZ.c.invoke(Boolean.TRUE);
            }

            @Override // X.C706050Rg0, com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZJ() {
                this.LIZ.c.invoke(Boolean.FALSE);
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZ() {
                C692300Qyv<Boolean> c692300QyvEa;
                boolean z;
                C0RGR c0rgrLLJJJ;
                InterfaceC700130RRo interfaceC700130RRoB;
                final RecordMusicPanelScene recordMusicPanelScene = this.LIZ;
                if (recordMusicPanelScene.s) {
                    recordMusicPanelScene.s = false;
                    C1DQ2 c1dq2 = recordMusicPanelScene.x;
                    if (c1dq2 != null) {
                        c1dq2.pause();
                    }
                    MusicBuzModel musicBuzModelLLJJJIL = recordMusicPanelScene.LLJJJIL();
                    if (musicBuzModelLLJJJIL != null) {
                        recordMusicPanelScene.w.getValue();
                        InterfaceC706000Rfv interfaceC706000Rfv = (InterfaceC706000Rfv) recordMusicPanelScene.w.getValue();
                        if (interfaceC706000Rfv != null) {
                            View view = recordMusicPanelScene.getView();
                            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                            interfaceC706000Rfv.LJIIIZ(musicBuzModelLLJJJIL, view, recordMusicPanelScene.getActivity(), (int) recordMusicPanelScene.LLJLIL(), new CutMusicParams(recordMusicPanelScene.getShortVideoContext().b.f12347t, recordMusicPanelScene.getShortVideoContext().b.E, true, false, false, 0, 120), new ALambdaS1003S0100000_16(recordMusicPanelScene, 18), new Function7<Integer, Integer, Boolean, Boolean, Boolean, Long, Boolean, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene$clickCutMusic$1$3
                                {
                                    super(7);
                                }

                                @Override // kotlin.jvm.functions.Function7
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Boolean bool, Boolean bool2, Boolean bool3, Long l, Boolean bool4) {
                                    Object obj;
                                    String str;
                                    int iIntValue = num.intValue();
                                    int iIntValue2 = num2.intValue();
                                    boolean zBooleanValue = bool.booleanValue();
                                    bool2.booleanValue();
                                    boolean zBooleanValue2 = bool3.booleanValue();
                                    long jLongValue = l.longValue();
                                    boolean zBooleanValue3 = bool4.booleanValue();
                                    AVMusic aVMusic = C701690RXo.LJ().LIZ;
                                    if (aVMusic != null) {
                                        aVMusic.setMusicTrimState(new MusicTrimState(iIntValue, iIntValue2 + iIntValue, 0, 0));
                                    }
                                    RecordMusicPanelScene recordMusicPanelScene2 = recordMusicPanelScene;
                                    recordMusicPanelScene2.getShortVideoContext().z5 = "shoot_panel_music";
                                    recordMusicPanelScene2.LLJJL().show();
                                    MusicBuzModel musicBuzModelLLJJJIL2 = recordMusicPanelScene2.LLJJJIL();
                                    if (musicBuzModelLLJJJIL2 != null) {
                                        AVChooseMusicResult aVChooseMusicResult = new AVChooseMusicResult();
                                        aVChooseMusicResult.setCancelCurrentMusic(false);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("shoot_page_recommend");
                                        if (recordMusicPanelScene2.LLJJL().LJJJIL() == 0) {
                                            str = "";
                                        } else {
                                            str = "_favourite";
                                        }
                                        sb.append(str);
                                        aVChooseMusicResult.setMusicOrigin(StringBuilderCache.release(sb));
                                        aVChooseMusicResult.setMusic(C1DWL.LIZ(musicBuzModelLLJJJIL2));
                                        aVChooseMusicResult.setMusicLocalPath(musicBuzModelLLJJJIL2.getLocalPath());
                                        aVChooseMusicResult.setMusicStart(iIntValue);
                                        aVChooseMusicResult.setFromCutMusic(true);
                                        aVChooseMusicResult.setLoopSwitchOn(zBooleanValue);
                                        C0RGR c0rgrLLJJJ2 = recordMusicPanelScene2.LLJJJ();
                                        if (c0rgrLLJJJ2 != null) {
                                            c0rgrLLJJJ2.A7(aVChooseMusicResult.isCancelCurrentMusic(), aVChooseMusicResult.getMusicOrigin(), aVChooseMusicResult.getMusic(), aVChooseMusicResult.getMusicLocalPath());
                                        }
                                        C0RGR c0rgrLLJJJ3 = recordMusicPanelScene2.LLJJJ();
                                        if (c0rgrLLJJJ3 != null) {
                                            c0rgrLLJJJ3.xe(aVChooseMusicResult);
                                        }
                                    }
                                    C1DQS c1dqsLJIIJ = MusicExternalServiceImpl.LJIIJJI().LJIIJ();
                                    HashMap map = new HashMap();
                                    RecordMusicPanelScene recordMusicPanelScene3 = recordMusicPanelScene;
                                    map.put("enter_from", "video_shoot_page");
                                    MusicBuzModel musicBuzModelLLJJJIL3 = recordMusicPanelScene3.LLJJJIL();
                                    Intrinsics.checkNotNull(musicBuzModelLLJJJIL3);
                                    map.put("music_id", String.valueOf(musicBuzModelLLJJJIL3.getMusic().getMid()));
                                    map.put("creation_id", recordMusicPanelScene3.getShortVideoContext().F);
                                    map.put("music_edit_duration", String.valueOf(jLongValue));
                                    String str2 = ProfileManager.VERSION;
                                    if (!zBooleanValue2) {
                                        obj = "0";
                                    } else {
                                        obj = ProfileManager.VERSION;
                                    }
                                    map.put("is_edit", obj);
                                    map.put("shoot_way", String.valueOf(recordMusicPanelScene3.getShortVideoContext().getEditReportModel().getShootWay()));
                                    if (!zBooleanValue3) {
                                        str2 = "0";
                                    }
                                    map.put("is_click_blank_space", str2);
                                    c1dqsLJIIJ.onEventV3("save_music_clip", map);
                                    return Unit.INSTANCE;
                                }
                            }, (C705960Rfr) recordMusicPanelScene.y.getValue());
                        }
                        C1DQS c1dqsLJIIJ = MusicExternalServiceImpl.LJIIJJI().LJIIJ();
                        HashMap map = new HashMap();
                        map.put("enter_from", "video_shoot_page");
                        MusicBuzModel musicBuzModelLLJJJIL2 = recordMusicPanelScene.LLJJJIL();
                        Intrinsics.checkNotNull(musicBuzModelLLJJJIL2);
                        map.put("music_id", String.valueOf(musicBuzModelLLJJJIL2.getMusic().getMid()));
                        map.put("creation_id", recordMusicPanelScene.getShortVideoContext().F);
                        map.put("shoot_way", String.valueOf(recordMusicPanelScene.getShortVideoContext().getEditReportModel().getShootWay()));
                        c1dqsLJIIJ.onEventV3("edit_music", map);
                        return;
                    }
                    return;
                }
                C1DQ2 c1dq22 = recordMusicPanelScene.x;
                if (c1dq22 != null) {
                    c1dq22.pause();
                }
                C1DQ2 c1dq23 = recordMusicPanelScene.x;
                if (c1dq23 != null) {
                    c1dq23.release();
                }
                Effect currentEffect = null;
                recordMusicPanelScene.x = null;
                if (recordMusicPanelScene.LLJJJIL() != null) {
                    InterfaceC688630Qt0 interfaceC688630Qt0LLJLLIL = recordMusicPanelScene.LLJLLIL();
                    if (interfaceC688630Qt0LLJLLIL != null && (interfaceC700130RRoB = interfaceC688630Qt0LLJLLIL.B()) != null && (currentEffect = interfaceC700130RRoB.getCurrentEffect()) != null && (!Intrinsics.areEqual(recordMusicPanelScene.getShortVideoContext().getEditReportModel().getShootWay(), "single_song"))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((C699860RQn.LJIJJ(currentEffect) || z || ((C699860RQn.LJIL(currentEffect) && !C701690RXo.LJ().LJIIJJI) || recordMusicPanelScene.getShortVideoContext().S == AutoPlayType.AUTO_PLAY_TYPE_FIRST_APPLY_AND_SWITCH)) && (c0rgrLLJJJ = recordMusicPanelScene.LLJJJ()) != null) {
                        c0rgrLLJJJ.T5(true);
                    }
                }
                C680150QfK c680150QfK = recordMusicPanelScene.f14014m;
                KProperty<?>[] kPropertyArr = RecordMusicPanelScene.A;
                ((InterfaceC684500QmL) c680150QfK.getValue(recordMusicPanelScene, kPropertyArr[9])).VT0(true, false, true);
                recordMusicPanelScene.f14015t = false;
                AVMusic aVMusic = C701690RXo.LJ().LIZ;
                if (aVMusic != null) {
                    MusicServiceV2Impl.LIZJ().LJIJJ().LIZLLL(recordMusicPanelScene.getShortVideoContext().g, C1DWL.LIZIZ(aVMusic));
                }
                C0RGR c0rgrLLJJJ2 = recordMusicPanelScene.LLJJJ();
                if (c0rgrLLJJJ2 != null && (c692300QyvEa = c0rgrLLJJJ2.ea()) != null) {
                    c692300QyvEa.LJFF(Boolean.FALSE);
                }
                recordMusicPanelScene.LLJJIJIL().gR(new C704130Rcu(true, false, false));
                InterfaceC681350QhG interfaceC681350QhG = (InterfaceC681350QhG) recordMusicPanelScene.n.getValue(recordMusicPanelScene, kPropertyArr[10]);
                if (interfaceC681350QhG != null) {
                    interfaceC681350QhG.Q51(true);
                }
                if (this.LIZ.getShortVideoContext().e7) {
                    if (!TextUtils.isEmpty(this.LIZ.getShortVideoContext().getMusicPath())) {
                        this.LIZ.getShortVideoContext().g7 = true;
                    }
                    this.LIZ.getShortVideoContext().e7 = false;
                    return;
                }
                this.LIZ.getShortVideoContext().g7 = false;
            }
        });
        LLJJL().LJIJJ(new ALambdaS1003S0100000_16(this, 19));
        LLJJL().LJJIIJZLJL(new ALambdaS847S0100000_16(this, 1252));
        LLJJL().LJJJI(new InterfaceC2260621DTl() { // from class: X.0Rfp
            @Override // X.InterfaceC2260621DTl
            public final void LJIJJ(MusicBuzModel musicBuzModel, String categoryName, boolean z, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJJIL(MusicBuzModel musicBuzModel) {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJLILLLLZI() {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LLJJIJIL() {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LLL() {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LLLLZIL(boolean z) {
            }

            @Override // X.InterfaceC2260621DTl
            public final boolean Ti() {
                return false;
            }

            @Override // X.InterfaceC2260621DTl
            public final void g0(boolean z) {
            }

            @Override // X.InterfaceC2260621DTl
            public final void j() {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJJJ(MusicBuzModel musicBuzModel) {
                RecordMusicPanelScene recordMusicPanelScene = this.a;
                recordMusicPanelScene.s = true;
                recordMusicPanelScene.b.hide();
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJIILIIL(MusicEditMobParams musicEditMobParams) {
                Intrinsics.checkNotNullParameter(musicEditMobParams, "musicEditMobParams");
                RecordMusicPanelScene recordMusicPanelScene = this.a;
                C1DQ2 c1dq2 = recordMusicPanelScene.x;
                if (c1dq2 != null) {
                    c1dq2.pause();
                }
                final C0RGH c0rgh = (C0RGH) recordMusicPanelScene.u.getValue();
                InterfaceC688630Qt0 interfaceC688630Qt0Invoke = c0rgh.LIZLLL.invoke();
                if (c0rgh.LJIIIZ.b.u != null) {
                    interfaceC688630Qt0Invoke.Ue();
                }
                c0rgh.LIZJ.DM0(new VEListener.VECallListener() { // from class: X.0RYW
                    /* JADX WARN: Removed duplicated region for block: B:71:0x02d8  */
                    @Override // com.ss.android.vesdk.VEListener.VECallListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onDone(int r20) {
                        /*
                            Method dump skipped, instructions count: 803
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0RYW.onDone(int):void");
                    }
                });
                this.a.s = false;
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJIIL(int i, MusicBuzModel musicBuzModel, String str) {
                int iLongValue;
                String str2;
                C692300Qyv<Boolean> c692300QyvRx;
                C0RGR c0rgrLLJJJ;
                C692300Qyv<Boolean> c692300QyvJN0;
                String urlKey;
                List<String> urlList;
                AVMusic aVMusicLIZ;
                C692300Qyv<Boolean> c692300QyvRx2;
                if (musicBuzModel != null) {
                    final RecordMusicPanelScene recordMusicPanelScene = this.a;
                    SceneExtensionsKt.LIZJ(recordMusicPanelScene, new Runnable() { // from class: X.0Rfx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MusicPanelContentView musicPanelContentViewLJJJ = recordMusicPanelScene.LLJJL().LJJJ();
                            if (musicPanelContentViewLJJJ != null) {
                                musicPanelContentViewLJJJ.LJIILIIL(true);
                            }
                        }
                    });
                }
                RecordMusicPanelScene recordMusicPanelScene2 = this.a;
                recordMusicPanelScene2.getClass();
                AVChooseMusicResult aVChooseMusicResult = new AVChooseMusicResult();
                if (musicBuzModel == null) {
                    ((ICaptureSessionService) recordMusicPanelScene2.q.getValue()).getEffectController().LJJIJIIJIL(false);
                    ((ICaptureSessionService) recordMusicPanelScene2.q.getValue()).getEffectController().pauseEffectAudio(false);
                    C1DQ2 c1dq2 = recordMusicPanelScene2.x;
                    if (c1dq2 != null) {
                        c1dq2.pause();
                    }
                    C701690RXo.LJ().LIZIZ = true;
                    C701690RXo.LJ().LJI(null, false);
                    aVChooseMusicResult.setCancelCurrentMusic(true);
                    C0RGR c0rgrLLJJJ2 = recordMusicPanelScene2.LLJJJ();
                    if (c0rgrLLJJJ2 != null && (c692300QyvRx2 = c0rgrLLJJJ2.rx()) != null) {
                        c692300QyvRx2.LJFF(Boolean.FALSE);
                    }
                } else {
                    ((ICaptureSessionService) recordMusicPanelScene2.q.getValue()).getEffectController().pauseEffectAudio(true);
                    ((ICaptureSessionService) recordMusicPanelScene2.q.getValue()).getEffectController().LJJIJIIJIL(true);
                    if (Intrinsics.areEqual(musicBuzModel, recordMusicPanelScene2.LLJJJIL())) {
                        iLongValue = recordMusicPanelScene2.getShortVideoContext().b.f12347t;
                    } else {
                        musicBuzModel.getPresenterDuration();
                        recordMusicPanelScene2.getShortVideoContext();
                        musicBuzModel.getMusic();
                        Music music = musicBuzModel.getMusic();
                        if (music != null) {
                            music.getPreviewStartTime();
                        }
                        iLongValue = (int) ((Number) C639020OvB.LIZIZ().getFirst()).longValue();
                    }
                    if (recordMusicPanelScene2.LLJJL().isShowing() && (c0rgrLLJJJ = recordMusicPanelScene2.LLJJJ()) != null && (c692300QyvJN0 = c0rgrLLJJJ.JN0()) != null && Intrinsics.areEqual(c692300QyvJN0.getValue(), Boolean.FALSE)) {
                        C1DQ2 c1dq22 = recordMusicPanelScene2.x;
                        if (c1dq22 != null) {
                            c1dq22.pause();
                        }
                        C1DQ2 c1dq23 = recordMusicPanelScene2.x;
                        if (c1dq23 != null) {
                            C14IP c14ip = new C14IP();
                            UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
                            if (playUrl != null) {
                                urlKey = playUrl.getUrlKey();
                            } else {
                                urlKey = null;
                            }
                            c14ip.LJIIIIZZ = urlKey;
                            c14ip.LJII = musicBuzModel.getMusic().getMid();
                            c14ip.LJFF = musicBuzModel.getPresenterDuration();
                            String localPath = musicBuzModel.getLocalPath();
                            if (localPath != null && StringsKt__StringsJVMKt.startsWith$default(localPath, "http", false, 2, null)) {
                                UrlModel playUrl2 = musicBuzModel.getMusic().getPlayUrl();
                                if (playUrl2 != null) {
                                    urlList = playUrl2.getUrlList();
                                } else {
                                    urlList = null;
                                }
                                c14ip.LIZIZ = urlList;
                            } else {
                                c14ip.LIZ = musicBuzModel.getLocalPath();
                            }
                            c1dq23.LJIIJ(iLongValue, musicBuzModel.getPresenterDuration(), c14ip, true);
                        }
                    }
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        str2 = "";
                                    } else {
                                        str2 = "shoot_page_import";
                                    }
                                } else {
                                    str2 = "shoot_page_recent";
                                }
                            } else {
                                str2 = "shoot_page_recommend_favourite";
                            }
                        } else {
                            str2 = "shoot_page_hot";
                        }
                    } else {
                        str2 = "shoot_page_recommend";
                    }
                    aVChooseMusicResult.setCancelCurrentMusic(false);
                    aVChooseMusicResult.setMusicOrigin(str2);
                    aVChooseMusicResult.setMusic(C1DWL.LIZ(musicBuzModel));
                    aVChooseMusicResult.setMusicLocalPath(musicBuzModel.getLocalPath());
                    aVChooseMusicResult.setMusicStart(iLongValue);
                    aVChooseMusicResult.setFromCutMusic(true);
                    aVChooseMusicResult.setLoopSwitchOn(recordMusicPanelScene2.getShortVideoContext().b.E);
                    aVChooseMusicResult.setFromMusicPanel(true);
                    recordMusicPanelScene2.LLJJL().LJJIIZI(musicBuzModel);
                    C648760PPz.LIZ(musicBuzModel.getLocalPath());
                    C0RGR c0rgrLLJJJ3 = recordMusicPanelScene2.LLJJJ();
                    if (c0rgrLLJJJ3 != null && (c692300QyvRx = c0rgrLLJJJ3.rx()) != null) {
                        c692300QyvRx.LJFF(Boolean.TRUE);
                    }
                }
                Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
                MusicRecommendControl.MusicSource musicSource = MusicRecommendControl.MusicSource.USER_SELECT;
                if (musicBuzModel != null) {
                    aVMusicLIZ = C1DWL.LIZ(musicBuzModel);
                } else {
                    aVMusicLIZ = null;
                }
                MusicRecommendControl.LIZLLL(musicSource, aVMusicLIZ, null);
                C701690RXo.LJ().LJIIIIZZ = null;
                C0RGR c0rgrLLJJJ4 = recordMusicPanelScene2.LLJJJ();
                if (c0rgrLLJJJ4 != null) {
                    c0rgrLLJJJ4.A7(aVChooseMusicResult.isCancelCurrentMusic(), aVChooseMusicResult.getMusicOrigin(), aVChooseMusicResult.getMusic(), aVChooseMusicResult.getMusicLocalPath());
                }
                recordMusicPanelScene2.getShortVideoContext().T1 = false;
                C0RGR c0rgrLLJJJ5 = recordMusicPanelScene2.LLJJJ();
                if (c0rgrLLJJJ5 != null) {
                    c0rgrLLJJJ5.xe(aVChooseMusicResult);
                }
                C701690RXo.LJ().LJIIJJI = true;
            }
        });
        LLJJL().LJJII(new C1DUZ() { // from class: X.0Rft
            @Override // X.C1DUZ
            public final void LIZ(String str, boolean z) {
                String musicId;
                AVMusic aVMusic;
                if (str != null) {
                    AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
                    if (aVMusic2 != null) {
                        musicId = aVMusic2.getMusicId();
                    } else {
                        musicId = null;
                    }
                    if (Intrinsics.areEqual(str, musicId) && (aVMusic = C701690RXo.LJ().LIZ) != null) {
                        aVMusic.setCollected(z);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        String contentSource;
        String contentType;
        String str;
        String shootWay;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC720800S9b interfaceC720800S9bLLJJL = LLJJL();
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rtr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        LifecycleOwner lifecycleOwnerLJIIIZ = C0R66.LJIIIZ(this, (ComponentActivity) activity2);
        C705960Rfr c705960Rfr = (C705960Rfr) this.y.getValue();
        MusicEditMobParams.Builder builder = new MusicEditMobParams.Builder();
        String str2 = getShortVideoContext().F;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        builder.LIZ = str2;
        EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
        if (editReportModel == null || (contentSource = editReportModel.getContentSource()) == null) {
            contentSource = "";
        }
        builder.LIZIZ = contentSource;
        EditReportModel editReportModel2 = getShortVideoContext().getEditReportModel();
        if (editReportModel2 == null || (contentType = editReportModel2.getContentType()) == null) {
            contentType = "";
        }
        builder.LIZLLL = contentType;
        EditReportModel editReportModel3 = getShortVideoContext().getEditReportModel();
        if (editReportModel3 != null && (shootWay = editReportModel3.getShootWay()) != null) {
            str3 = shootWay;
        }
        builder.LIZJ = str3;
        builder.LJ = new ALambdaS847S0100000_16(this, 1246);
        builder.LJIIIIZZ = new ALambdaS847S0100000_16(this, 1247);
        if (C692320Qyx.LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.LJIIIZ = str;
        builder.LJIILJJIL = getShortVideoContext().getEditReportModel().getCoreTrackParams().get("from_clip_id");
        builder.LJIILL = getShortVideoContext().getEditReportModel().getCoreTrackParams().get("from_material_id");
        interfaceC720800S9bLLJJL.LJIIJ(appCompatActivity, frameLayout, lifecycleOwnerLJIIIZ, c705960Rfr, builder.LIZ());
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d20ac, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordMusicPanelScene(ObjectContainer diContainer, InterfaceC683460Qkf recordMusicPanelApi, Function1<? super Boolean, Unit> onShow) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(recordMusicPanelApi, "recordMusicPanelApi");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.a = diContainer;
        this.b = recordMusicPanelApi;
        this.c = onShow;
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = new C690520Qw3(diContainer);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.g = new C680610Qg4(diContainer);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC692550QzK.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0GX3.class);
        this.f14014m = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC681350QhG.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1245));
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC694490R5w.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1242));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1251));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1317));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 606));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1243));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1244));
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
