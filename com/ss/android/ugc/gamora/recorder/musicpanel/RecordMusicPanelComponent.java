package com.ss.android.ugc.gamora.recorder.musicpanel;

import X.AbstractC2274651Dts;
import X.C0RGR;
import X.C0TRM;
import X.C1339120kqJ;
import X.C1DQ2;
import X.C429650GmG;
import X.C432510Gqs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C701330RWe;
import X.C701690RXo;
import X.C704130Rcu;
import X.C706030Rfy;
import X.C706060Rg1;
import X.InterfaceC429660GmH;
import X.InterfaceC429680GmJ;
import X.InterfaceC680210QfQ;
import X.InterfaceC681350QhG;
import X.InterfaceC683460Qkf;
import X.InterfaceC684500QmL;
import X.InterfaceC688480Qsl;
import X.InterfaceC688630Qt0;
import X.InterfaceC700130RRo;
import X.InterfaceC720800S9b;
import android.content.Intent;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.music.proxy.OldMusicService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordMusicPanelComponent extends UIStateComponent<InterfaceC683460Qkf, C706030Rfy, Unit> implements InterfaceC683460Qkf, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final RecordMusicPanelScene d;
    public boolean e;
    public final C680150QfK f;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> g;
    public final C680160QfL h;
    public final Lazy i;
    public final Function0<C706030Rfy> j;
    public final Function0<Unit> k;

    @Override // X.InterfaceC683460Qkf
    public final boolean LJJII() {
        return this.e;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C706030Rfy> getDefaultStates() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Unit> getSceneActions() {
        return this.k;
    }

    @Override // X.InterfaceC683460Qkf
    public final void LJJIJL() {
        setState(AFLambdaS371S0000000_16.get$arr$(554));
    }

    @Override // X.InterfaceC683460Qkf
    public final void hide() {
        this.e = false;
        this.d.LLJJL().hide();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        attachStateAndAction(this.d);
        if (!this.b.isAdded(this.d)) {
            this.b.add(this.c, this.d, "RecordMusicPanelScene");
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordMusicPanelComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordMusicPanelComponent.class, "activityCallbackRegisterApi", "getActivityCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC683460Qkf
    public final void show() {
        Effect currentEffect;
        String effectId;
        String musicId;
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        Effect currentEffect2;
        C692300Qyv<Boolean> c692300QyvEa;
        InterfaceC700130RRo interfaceC700130RRoB;
        C429650GmG<InterfaceC429680GmJ> c429650GmGLI;
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = l;
        if (C701330RWe.LJJJ((ShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0]))) {
            ToolsLogUtil.d(C1339120kqJ.LIZIZ, "show musicPanel return");
            return;
        }
        this.e = true;
        InterfaceC688480Qsl interfaceC688480Qsl = (InterfaceC688480Qsl) this.h.getValue(this, kPropertyArr[1]);
        if (interfaceC688480Qsl != null && (c429650GmGLI = interfaceC688480Qsl.lI()) != null) {
            c429650GmGLI.LIZIZ((InterfaceC429660GmH) this.i.getValue());
        }
        RecordMusicPanelScene recordMusicPanelScene = this.d;
        recordMusicPanelScene.getClass();
        C1DQ2 c1dq2LJIIIIZZ = OldMusicService.LIZJ().LJIIIIZZ("record_music_panel");
        recordMusicPanelScene.x = c1dq2LJIIIIZZ;
        if (c1dq2LJIIIIZZ != null) {
            c1dq2LJIIIIZZ.setVolume(1.0f, 1.0f);
        }
        C1DQ2 c1dq2 = recordMusicPanelScene.x;
        if (c1dq2 != null) {
            c1dq2.LJII((C706060Rg1) recordMusicPanelScene.z.getValue());
        }
        C0RGR c0rgrLLJJJ = recordMusicPanelScene.LLJJJ();
        if (c0rgrLLJJJ != null) {
            c0rgrLLJJJ.U8();
        }
        ((InterfaceC684500QmL) recordMusicPanelScene.f14014m.getValue(recordMusicPanelScene, RecordMusicPanelScene.A[9])).VT0(false, false, true);
        recordMusicPanelScene.LLJJL().setVideoDuration(recordMusicPanelScene.LLJLIL());
        recordMusicPanelScene.LLJJL().LJIJI(MusicRecommendControl.LIZIZ());
        recordMusicPanelScene.LLJLLL();
        InterfaceC688630Qt0 interfaceC688630Qt0LLJLLIL = recordMusicPanelScene.LLJLLIL();
        if (interfaceC688630Qt0LLJLLIL != null && (interfaceC700130RRoB = interfaceC688630Qt0LLJLLIL.B()) != null) {
            currentEffect = interfaceC700130RRoB.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        boolean z = !C701330RWe.LJJI(recordMusicPanelScene.getShortVideoContext(), currentEffect);
        recordMusicPanelScene.LLJJL().LJJI(z);
        recordMusicPanelScene.LLJJL().LJIIZILJ(true);
        InterfaceC720800S9b interfaceC720800S9bLLJJL = recordMusicPanelScene.LLJJL();
        String jSONString = "";
        if (C0TRM.LJIJI()) {
            try {
                JsonObject jsonObject = new JsonObject();
                String shootWay = recordMusicPanelScene.getShortVideoContext().getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                jsonObject.addProperty("shoot_way", shootWay);
                String contentSource = recordMusicPanelScene.getShortVideoContext().getEditReportModel().getContentSource();
                if (contentSource == null) {
                    contentSource = "";
                }
                jsonObject.addProperty("content_source", contentSource);
                String contentType = recordMusicPanelScene.getShortVideoContext().getEditReportModel().getContentType();
                if (contentType == null) {
                    contentType = "";
                }
                jsonObject.addProperty("content_type", contentType);
                InterfaceC688630Qt0 interfaceC688630Qt0LLJLLIL2 = recordMusicPanelScene.LLJLLIL();
                if (interfaceC688630Qt0LLJLLIL2 == null || (currentEffect2 = interfaceC688630Qt0LLJLLIL2.getCurrentEffect()) == null || (effectId = currentEffect2.getEffectId()) == null) {
                    effectId = "";
                }
                jsonObject.addProperty("prop_list", effectId);
                AVMusic aVMusic = C701690RXo.LJ().LIZ;
                if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
                    musicId = "";
                }
                jsonObject.addProperty("music_id", musicId);
                InteractStickerStruct interactStickerStructLJIIIZ = recordMusicPanelScene.getShortVideoContext().LJIIIZ();
                if (interactStickerStructLJIIIZ == null || (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) == null || (str = flashMobInfoStruct.id) == null) {
                    str = "";
                }
                jsonObject.addProperty("flash_mob_id", str);
                jsonObject.addProperty("material_info", recordMusicPanelScene.getShortVideoContext().getEditReportModel().getMaterialInfo());
                jsonObject.addProperty("follow_item_id", recordMusicPanelScene.getShortVideoContext().getEditReportModel().getFollowItemId());
                jSONString = FormatExtensionKtKt.toJSONString(jsonObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.mus65.rec89", "grec2exp", "java/lang/Exception", ProfileManager.VERSION);
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ToolsLogUtil.e(c432510Gqs, String.valueOf(Unit.INSTANCE));
            }
        }
        interfaceC720800S9bLLJJL.LJJIFFI(jSONString);
        recordMusicPanelScene.LLJJL().show();
        recordMusicPanelScene.LLJJL().LJJIJLIJ(z);
        recordMusicPanelScene.f14015t = true;
        C0RGR c0rgrLLJJJ2 = recordMusicPanelScene.LLJJJ();
        if (c0rgrLLJJJ2 != null && (c692300QyvEa = c0rgrLLJJJ2.ea()) != null) {
            c692300QyvEa.LJFF(Boolean.TRUE);
        }
        recordMusicPanelScene.LLJJIJIL().gR(new C704130Rcu(false, false, false));
        InterfaceC681350QhG interfaceC681350QhG = (InterfaceC681350QhG) recordMusicPanelScene.n.getValue(recordMusicPanelScene, RecordMusicPanelScene.A[10]);
        if (interfaceC681350QhG != null) {
            interfaceC681350QhG.Q51(false);
        }
    }

    public RecordMusicPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.vo4;
        this.d = new RecordMusicPanelScene(diContainer, this, new ALambdaS900S0100000_16(this, 1296));
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = new MutableLiveData<>();
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC688480Qsl.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1241));
        this.j = new ALambdaS847S0100000_16(this, 1240);
        this.k = AFLambdaS314S0000000_16.get$arr$(854);
    }
}
