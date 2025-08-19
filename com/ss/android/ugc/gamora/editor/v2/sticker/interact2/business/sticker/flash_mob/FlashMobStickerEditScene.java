package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import O.O;
import X.AbstractC2274651Dts;
import X.C0R1K;
import X.C0RKH;
import X.C1365670lX8;
import X.C1473905j4;
import X.C2250008kx;
import X.C2306101F8j;
import X.C23661098u;
import X.C418520GMl;
import X.C513570JyK;
import X.C559490LqC;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C706770RhA;
import X.C738770Srg;
import X.C738780Srh;
import X.C738790Sri;
import X.C739020Ss5;
import X.C739360Ssd;
import X.C739400Ssh;
import X.C739520Sst;
import X.C741900Swj;
import X.C742400SxX;
import X.C742430Sxa;
import X.C742500Sxh;
import X.C742640Sxv;
import X.C743250Syu;
import X.C743300Syz;
import X.C743850Szs;
import X.C901003Xh;
import X.InterfaceC2159208Rf;
import X.InterfaceC2306071F8g;
import X.InterfaceC732660Shp;
import X.InterfaceC737360SpP;
import X.InterfaceC739320SsZ;
import X.InterfaceC739530Ssu;
import X.InterfaceC742630Sxu;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Application;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.sticker.FlashMobCreateFrom;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListKeva;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListModule;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecScene;
import com.ss.android.ugc.aweme.sticker.flash_mob.ItemVisibleLinearLayoutManager;
import com.ss.android.ugc.aweme.sticker.interact.animator.InteractStickerAnimatorHelper;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene$checkHasFlashMobDefaultRecData$1;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.text_read.FlashMobReadHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.gamora.scene.KeyEventScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.model.TextReadModel;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS31S0200100_17;
import kotlin.jvm.internal.ALambdaS38S2100000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class FlashMobStickerEditScene extends KeyEventScene implements BaseJediView {
    public static final /* synthetic */ KProperty<Object>[] P;
    public final FlashMobStickerEditScene$inputWatcher$1 A;
    public final C742430Sxa B;
    public final C742500Sxh C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public C23661098u I;

    /* renamed from: J, reason: collision with root package name */
    public FlashMobRecListModule f13928J;
    public final FlashMobReadHelper K;
    public boolean L;
    public int M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13929O;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C741900Swj f13930m;
    public C739520Sst n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public View r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f13931t;
    public final TransmitHandler u;
    public int v;
    public List<C2306101F8j> w;
    public boolean x;
    public Job y;
    public C738790Sri z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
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

    public final InteractStickerAnimatorHelper LLJJJIL() {
        return (InteractStickerAnimatorHelper) this.l.getValue();
    }

    public final LinearLayout LLJJL() {
        return (LinearLayout) this.F.getValue();
    }

    public final TextView LLJLIL() {
        return (TextView) this.q.getValue();
    }

    public final MeasureFrameLayout LLJLLIL() {
        return (MeasureFrameLayout) this.E.getValue();
    }

    public final IEditDataDelegate LLJLLL() {
        return (IEditDataDelegate) this.e.getValue();
    }

    public final InterfaceC739320SsZ LLJZIJLIL() {
        return (InterfaceC739320SsZ) this.f.getValue();
    }

    public final InterfaceC739530Ssu LLL() {
        return (InterfaceC739530Ssu) this.j.getValue();
    }

    public final RecyclerView LLLIIIIL() {
        return (RecyclerView) this.H.getValue();
    }

    public final FlashMobInteractCommonStickerView LLLIIL() {
        return (FlashMobInteractCommonStickerView) this.D.getValue();
    }

    public final FlashMobStickerEditViewModel LLLIILIL() {
        return (FlashMobStickerEditViewModel) this.k.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashMobStickerEditScene.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        P = new KProperty[]{propertyReference1Impl};
    }

    public final String LLLFF() {
        return LLJLLL().getShortVideoContext().getEditReportModel().getFlashMobTitleFrom();
    }

    public final void b8() {
        View view = this.r;
        if (view != null) {
            view.setVisibility(4);
        }
        Job job = this.y;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.y = null;
    }

    public final void LLJJIJIIJIL() {
        C559490LqC.LIZIZ(10L);
        if (StringsKt__StringsKt.isBlank(String.valueOf(LLLIIL().getTitleEt().getText()))) {
            return;
        }
        C1365670lX8.LIZ(requireSceneContext(), LLLIIL().getTitleEt());
    }

    public final void LLJJIJIL() {
        C739400Ssh c739400Ssh;
        C739360Ssd c739360Ssd;
        View coreView;
        C739020Ss5 value = LLLIILIL().a.getValue();
        if (value != null && (c739400Ssh = value.N) != null && (c739360Ssd = c739400Ssh.LJ) != null && (coreView = c739360Ssd.getCoreView()) != null) {
            C741900Swj c741900Swj = this.f13930m;
            if (c741900Swj != null) {
                c741900Swj.LIZLLL = coreView;
                return;
            }
            MeasureFrameLayout measureFrameLayoutLLJLLIL = LLJLLIL();
            ViewParent parent = coreView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            this.f13930m = new C741900Swj(measureFrameLayoutLLJLLIL, (ViewGroup) parent, LLLIIL(), coreView);
        }
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene
    public final boolean onBackPressed() {
        AbstractC2274651Dts abstractC2274651Dts;
        Scene parentScene = getParentScene();
        if ((parentScene instanceof AbstractC2274651Dts) && (abstractC2274651Dts = (AbstractC2274651Dts) parentScene) != null && abstractC2274651Dts.isShowing(this) && this.M != 0) {
            LLJLIL().performClick();
            return true;
        }
        return false;
    }

    public final void LLLLIILL() {
        this.n = LLL().Wf0(LLLIIL().getWidth(), LLLIIL().getHeight());
        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL = LLJJJIL();
        C739520Sst c739520Sst = this.n;
        PointF pointFLJIIJ = interactStickerAnimatorHelperLLJJJIL.LJIIJ(c739520Sst.LIZ, c739520Sst.LIZIZ);
        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL2 = LLJJJIL();
        C739520Sst c739520Sst2 = new C739520Sst(0.0f, 0.0f, 1.0f, 0.0f, 27);
        interactStickerAnimatorHelperLLJJJIL2.getClass();
        interactStickerAnimatorHelperLLJJJIL2.LIZIZ = c739520Sst2;
        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL3 = LLJJJIL();
        C739520Sst c739520Sst3 = new C739520Sst(pointFLJIIJ.x, pointFLJIIJ.y, FlashMobInteractCommonStickerView.Companion.getActualDefaultScale(), 0.0f, 24);
        interactStickerAnimatorHelperLLJJJIL3.getClass();
        interactStickerAnimatorHelperLLJJJIL3.LIZJ = c739520Sst3;
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flash position initPosition:");
        sb.append(this.n);
        c743850Szs.LJIILIIL("FlashMobStickerEditScene", "updateAddStickerAnimatorParams", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene, com.bytedance.scene.Scene
    public final void onDestroyView() {
        TextReadModel textReadModel;
        super.onDestroyView();
        Object objCreateFailure = null;
        LLLIIL().setHeightChangeListener(null);
        this.s = "";
        this.w = null;
        FlashMobRecListKeva.LIZIZ.getValue().LIZ();
        QmiHandler.removeCallbacksAndMessages2(this.u, null);
        try {
            C739020Ss5 value = LLLIILIL().a.getValue();
            if (value != null) {
                C738780Srh c738780Srh = C738770Srg.LIZ;
                if (c738780Srh != null) {
                    textReadModel = c738780Srh.a;
                } else {
                    textReadModel = null;
                }
                if ((textReadModel instanceof TextReadModel) && textReadModel != null) {
                    value.M.getBizModel().setTextReadModel(textReadModel.getSpeakerID(), Boolean.valueOf(textReadModel.getHasReadTextAudio()), textReadModel.getAudioTrackIndex(), textReadModel.getNleAudioTrackUuid(), textReadModel.getAudioTrackDuration(), textReadModel.getAudioTrackFilePath(), textReadModel.getAudioText(), textReadModel.getAudioPathList(), textReadModel.getReadTextList(), textReadModel.getTtsChallenges(), textReadModel.getVoiceEffectId(), textReadModel.getSelectTabName());
                }
                C738770Srg.LIZ = null;
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.fla6", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C743850Szs.LIZJ.LJII(thM1869exceptionOrNullimpl);
        }
    }

    public final String LLLII(String str) {
        String string;
        Editable text = LLLIIL().getTitleEt().getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (str == null || str.length() == 0) {
            return string;
        }
        return str;
    }

    public final void LLLILZ(String str) {
        FlashMobRecListModule flashMobRecListModule = this.f13928J;
        if (flashMobRecListModule != null) {
            flashMobRecListModule.LIZ(new FlashMobStickerEditScene$handleStickerTitle$1(this, str));
        } else {
            LLLILZJ(this, str);
        }
    }

    public final void LLLIZZ(int i) {
        LLJJL().setVisibility(i);
        if (i == 0) {
            LLJJL().setAlpha(1.0f);
        }
    }

    public final String LLLILZLLLI(String str) {
        try {
            String strReplaceAll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\r|\n").matcher(str).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
            return strReplaceAll;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.fla6", "remnelin1", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, O.C("[FlashMobStickerEditScene.kt removeBlankChar] crash: ", th.getMessage()), th);
            return str;
        }
    }

    public final void LLJJJ(String str) {
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        this.v = 1;
        InteractStickerStruct interactStickerStructLJ = LLJLLL().LJZ().LJ();
        if (interactStickerStructLJ != null && (flashMobInfoStruct2 = interactStickerStructLJ.flashMobInfo) != null) {
            flashMobInfoStruct2.id = "";
        }
        InteractStickerStruct interactStickerStructLJ2 = LLJLLL().LJZ().LJ();
        if (interactStickerStructLJ2 != null && (flashMobInfoStruct = interactStickerStructLJ2.flashMobInfo) != null) {
            flashMobInfoStruct.creatorUid = 0L;
        }
        String strLLLII = LLLII(str);
        C742400SxX c742400SxX = new C742400SxX(this, strLLLII);
        LLL().kX0(strLLLII, new FlashMobStickerEditScene$gatherSameTitle$1(c742400SxX), new FlashMobStickerEditScene$gatherSameTitle$2(c742400SxX));
    }

    public final void LLLJIL(FlashMobDefaultRecListApi.FlashMobRecList flashMobRecList) {
        boolean z;
        FlashMobDefaultRecListApi.FlashMobRecList.FlashMobRecType flashMobRecType;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(flashMobRecList.LIZ);
        C23661098u c23661098u = this.I;
        if (c23661098u != null) {
            Editable text = LLLIIL().getTitleEt().getText();
            boolean z2 = false;
            if ((text != null && (string = text.toString()) != null && string.length() == 0) || (Intrinsics.areEqual(LLLFF(), "auto") && ((flashMobRecType = flashMobRecList.LIZIZ) == FlashMobDefaultRecListApi.FlashMobRecList.FlashMobRecType.FRAME_REC || flashMobRecType == FlashMobDefaultRecListApi.FlashMobRecList.FlashMobRecType.CONFIG_REC))) {
                z = true;
            } else {
                z = false;
            }
            if (!(!((ArrayList) c23661098u.c).isEmpty())) {
                FlashMobDefaultRecListApi.FlashMobRecList.FlashMobRecType flashMobRecType2 = flashMobRecList.LIZIZ;
                if (flashMobRecType2 == FlashMobDefaultRecListApi.FlashMobRecList.FlashMobRecType.FRAME_REC || flashMobRecType2 == FlashMobDefaultRecListApi.FlashMobRecList.FlashMobRecType.CONFIG_REC) {
                    z2 = true;
                }
                c23661098u.LLLLLIL(arrayList, z2, z);
            }
            b8();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene$inputWatcher$1] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0Sxa] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0Sxh] */
    public FlashMobStickerEditScene(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1181));
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC739320SsZ.class);
        this.g = GamoraAlsExtKt.LIZ(this, EditStickerAdaptApi.class);
        this.h = GamoraAlsExtKt.LIZ(this, FlashMobDefaultRecListApi.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.j = GamoraAlsExtKt.LIZ(this, InterfaceC739530Ssu.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(FlashMobStickerEditViewModel.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 46));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1176));
        this.n = new C739520Sst(0.0f, 0.35f, 0.0f, 0.0f, 29);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1178));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1186));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1179));
        this.s = "";
        this.f13931t = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FlashMobStickerEditScene_<init>_mPropHandler");
        this.u = transmitHandler;
        this.A = new TextWatcher() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene$inputWatcher$1
            public String a = "";

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String flashMobTitleHint;
                FlashMobInteractCommonStickerView flashMobInteractCommonStickerView;
                C739400Ssh c739400Ssh;
                C739360Ssd c739360Ssd;
                if (editable == null) {
                    return;
                }
                this.b.LLLIIL().e2(editable.toString());
                C739020Ss5 value = this.b.LLLIILIL().a.getValue();
                View coreView = null;
                if (value != null && (c739400Ssh = value.N) != null && (c739360Ssd = c739400Ssh.LJ) != null) {
                    coreView = c739360Ssd.getCoreView();
                }
                if ((coreView instanceof FlashMobInteractCommonStickerView) && (flashMobInteractCommonStickerView = (FlashMobInteractCommonStickerView) coreView) != null) {
                    flashMobInteractCommonStickerView.e2(editable.toString());
                }
                int stickerTitleMaxLine = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMaxLine();
                if (stickerTitleMaxLine == 1) {
                    FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
                    String string = editable.toString();
                    TextPaint paint = this.b.LLLIIL().getTitleEt().getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                    FlashMobInteractCommonStickerView flashMobInteractCommonStickerViewLLLIIL = this.b.LLLIIL();
                    flashMobUtils.getClass();
                    if (FlashMobUtils.LJIIJJI(string, paint, flashMobInteractCommonStickerViewLLLIIL)) {
                        this.b.LLLILZ(this.a);
                        C559490LqC.LIZIZ(10L);
                    } else {
                        this.a = editable.toString();
                    }
                } else {
                    FlashMobUtils flashMobUtils2 = FlashMobUtils.LIZ;
                    String string2 = editable.toString();
                    AppCompatEditText titleEt = this.b.LLLIIL().getTitleEt();
                    flashMobUtils2.getClass();
                    int iLJ = FlashMobUtils.LJ(titleEt, string2, 15.0f);
                    String string3 = editable.toString();
                    TextPaint paint2 = this.b.LLLIIL().getTitleEt().getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
                    FlashMobInteractCommonStickerView flashMobInteractCommonStickerViewLLLIIL2 = this.b.LLLIIL();
                    flashMobUtils2.getClass();
                    if (!FlashMobUtils.LJIIJJI(string3, paint2, flashMobInteractCommonStickerViewLLLIIL2) && iLJ <= stickerTitleMaxLine) {
                        this.a = editable.toString();
                    } else {
                        this.b.LLLILZ(this.a);
                        C559490LqC.LIZIZ(10L);
                    }
                }
                AppCompatEditText titleEt2 = this.b.LLLIIL().getTitleEt();
                if (editable.length() == 0) {
                    flashMobTitleHint = C742640Sxv.LIZ().getFlashMobTitleHint();
                } else {
                    flashMobTitleHint = "";
                }
                titleEt2.setHint(flashMobTitleHint);
                if (this.a.length() == 0) {
                    this.b.LLLIIL().getTitleEt().setGravity(3);
                    FlashMobStickerEditScene flashMobStickerEditScene = this.b;
                    flashMobStickerEditScene.LLLJL(flashMobStickerEditScene.LLJLIL(), false);
                    C1473905j4.LJ(this.b.LLJLIL(), new ALambdaS848S0100000_17(this.b, 1183));
                } else {
                    this.b.LLLIIL().getTitleEt().setGravity(1);
                    FlashMobStickerEditScene flashMobStickerEditScene2 = this.b;
                    flashMobStickerEditScene2.LLLJL(flashMobStickerEditScene2.LLJLIL(), true);
                    C1473905j4.LJ(this.b.LLJLIL(), new ALambdaS848S0100000_17(this.b, 1184));
                }
                final FlashMobStickerEditScene flashMobStickerEditScene3 = this.b;
                SceneExtensionsKt.LIZJ(flashMobStickerEditScene3, new Runnable() { // from class: X.0Sxj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FlashMobUtils flashMobUtils3 = FlashMobUtils.LIZ;
                        flashMobStickerEditScene3.getClass();
                        FlashMobInteractCommonStickerView flashMobInteractCommonStickerViewLLLIIL3 = flashMobStickerEditScene3.LLLIIL();
                        flashMobUtils3.getClass();
                        FlashMobUtils.LJIILJJIL(flashMobInteractCommonStickerViewLLLIIL3, null);
                    }
                });
                if (!TextUtils.equals(this.b.s, editable) && !TextUtils.equals(this.b.f13931t, editable)) {
                    FlashMobStickerEditScene flashMobStickerEditScene4 = this.b;
                    if (flashMobStickerEditScene4.x) {
                        flashMobStickerEditScene4.LLJLLL().getShortVideoContext().getEditReportModel().setFlashMobTitleFrom("input");
                        InteractStickerStruct flashMobStruct = this.b.LLJLLL().getShortVideoContext().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct != null) {
                            C743250Syu.LIZ(flashMobStruct, FlashMobCreateFrom.INPUT);
                        }
                    }
                }
            }
        };
        this.B = new DebounceOnClickListener() { // from class: X.0Sxa
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C559490LqC.LIZIZ(10L);
                FlashMobStickerEditScene flashMobStickerEditScene = this.a;
                flashMobStickerEditScene.f13929O = true;
                C1365670lX8.LIZ(this.a.requireSceneContext(), flashMobStickerEditScene.LLLIIL().getTitleEt());
                FlashMobStickerEditScene flashMobStickerEditScene2 = this.a;
                try {
                    if (!TextUtils.equals(flashMobStickerEditScene2.LLLIIL().getTitleEt().getText(), flashMobStickerEditScene2.s)) {
                        flashMobStickerEditScene2.LLLLIL(flashMobStickerEditScene2.s, false);
                        List<C2306101F8j> list = flashMobStickerEditScene2.w;
                        if (list == null) {
                            C23661098u c23661098u = flashMobStickerEditScene2.I;
                            if (c23661098u != null) {
                                c23661098u.LLLLLJIL();
                            }
                            C23661098u c23661098u2 = flashMobStickerEditScene2.I;
                            if (c23661098u2 != null && c23661098u2.getItemCount() > 0) {
                                flashMobStickerEditScene2.LLLIIIIL().scrollToPosition(0);
                            }
                        } else {
                            C23661098u c23661098u3 = flashMobStickerEditScene2.I;
                            if (c23661098u3 != null) {
                                Intrinsics.checkNotNull(list);
                                c23661098u3.LLLLLILLIL(list);
                            }
                            C23661098u c23661098u4 = flashMobStickerEditScene2.I;
                            if (c23661098u4 != null && c23661098u4.getItemCount() > 0) {
                                flashMobStickerEditScene2.LLLIIIIL().scrollToPosition(0);
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.FlashMobStickerEditScene$cancelClickListener$1", "doClick$resetInput", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        this.C = new DebounceOnClickListener() { // from class: X.0Sxh
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C559490LqC.LIZIZ(10L);
                C1365670lX8.LIZ(this.a.requireSceneContext(), this.a.LLLIIL().getTitleEt());
            }
        };
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1188));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1180));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1177));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1185));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1187));
        this.K = new FlashMobReadHelper(this);
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String str;
        InteractStickerStruct interactStickerStructLJ;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobExtraData flashMobExtraData;
        Integer mode;
        InteractStickerStruct flashMobStickerStruct;
        super.onActivityCreated(bundle);
        if (LLJLLL().LJZ().LJ() == null) {
            InterfaceC737360SpP interfaceC737360SpPLJZ = LLJLLL().LJZ();
            InfiniProjectStickerData infiniProjectStickerDataLJIIL = LLJLLL().LJZ().LJIIL();
            if (infiniProjectStickerDataLJIIL != null) {
                flashMobStickerStruct = infiniProjectStickerDataLJIIL.getFlashMobStickerStruct();
            } else {
                flashMobStickerStruct = null;
            }
            interfaceC737360SpPLJZ.LJI(flashMobStickerStruct);
        }
        EditReportModel editReportModel = LLJLLL().getShortVideoContext().getEditReportModel();
        if ((editReportModel != null && (flashMobExtraData = editReportModel.getFlashMobExtraData()) != null && (mode = flashMobExtraData.getMode()) != null && mode.intValue() == 3) || LLJLLL().LJIIIIZZ()) {
            if (LLJLLL().LJIIIIZZ() && (interactStickerStructLJ = LLJLLL().LJZ().LJ()) != null && (flashMobInfoStruct = interactStickerStructLJ.flashMobInfo) != null) {
                str = flashMobInfoStruct.text;
            } else {
                str = null;
            }
            LLJJJ(str);
        }
        FlashMobReadHelper flashMobReadHelper = this.K;
        ImageView readTextView = (ImageView) this.p.getValue();
        flashMobReadHelper.getClass();
        Intrinsics.checkNotNullParameter(readTextView, "readTextView");
        if (!flashMobReadHelper.LIZIZ()) {
            readTextView.setVisibility(8);
        } else {
            readTextView.setVisibility(8);
        }
        ((View) this.o.getValue()).setVisibility(8);
        LLJLIL().setVisibility(8);
        LLLIZZ(8);
        View viewFindViewById = findViewById(R.id.i8p);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = C706770RhA.LJIILIIL(SceneExtensionsKt.LJ(this));
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(LLJLLIL().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Sxf
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.LLJLLIL().getViewTreeObserver(), this);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LLJLLIL(), iArr);
                this.a.LLJJJIL().LJIIIIZZ(this.a.LLJLLIL().getWidth(), this.a.LLJLLIL().getHeight(), iArr[0], iArr[1]);
                final FlashMobStickerEditScene flashMobStickerEditScene = this.a;
                SceneExtensionsKt.LIZJ(flashMobStickerEditScene, new Runnable() { // from class: X.0Sxe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final FlashMobStickerEditScene flashMobStickerEditScene2 = flashMobStickerEditScene;
                        flashMobStickerEditScene2.selectNonNullSubscribe(flashMobStickerEditScene2.LLLIILIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene$initObservers$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((FlashMobStickerEditState) obj).getClickEntrance();
                            }
                        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(flashMobStickerEditScene2, 154));
                        FlashMobStickerEditViewModel flashMobStickerEditViewModelLLLIILIL = flashMobStickerEditScene2.LLLIILIL();
                        InterfaceC742620Sxt interfaceC742620Sxt = new InterfaceC742620Sxt() { // from class: X.0Sxn
                            @Override // X.InterfaceC742620Sxt
                            public final void b8() {
                                flashMobStickerEditScene2.b8();
                            }
                        };
                        flashMobStickerEditViewModelLLLIILIL.getClass();
                        flashMobStickerEditViewModelLLLIILIL.e = interfaceC742620Sxt;
                        flashMobStickerEditScene2.selectNonNullSubscribe(flashMobStickerEditScene2.LLLIILIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene$initObservers$4
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((FlashMobStickerEditState) obj).getCancelEditAutoRead();
                            }
                        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(flashMobStickerEditScene2, 155));
                        flashMobStickerEditScene2.selectNonNullSubscribe(flashMobStickerEditScene2.LLLIILIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene$initObservers$6
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((FlashMobStickerEditState) obj).getHasReadTextAudio();
                            }
                        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(flashMobStickerEditScene2, 156));
                        StickerContainerServiceImpl stickerContainerServiceImplPE0 = ((InterfaceC732660Shp) flashMobStickerEditScene2.i.getValue()).pE0();
                        if (stickerContainerServiceImplPE0 != null) {
                            stickerContainerServiceImplPE0.LJI(new InterfaceC736600SoB() { // from class: X.0Sxi
                                @Override // X.InterfaceC736600SoB
                                public final void LJLLLLLL() {
                                }

                                @Override // X.InterfaceC736600SoB
                                public final void LLJLIL(BaseSticker baseSticker, String str2) {
                                    C721720SCp.LIZJ(baseSticker, str2);
                                }

                                @Override // X.InterfaceC736600SoB
                                public final void LLLLLJIL(BaseSticker baseSticker, String str2) {
                                    C721720SCp.LIZIZ(baseSticker, str2);
                                }

                                @Override // X.InterfaceC736600SoB
                                public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
                                    Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                                    if (baseSticker instanceof C739020Ss5) {
                                        flashMobStickerEditScene2.LLLLIL("", false);
                                        C23661098u c23661098u = flashMobStickerEditScene2.I;
                                        if (c23661098u != null) {
                                            c23661098u.LLLLLJIL();
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLIL(), new DebounceOnClickListener() { // from class: X.0Sxm
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.LLJJIJIIJIL();
            }
        });
        C1473905j4.LJ(LLJLIL(), new ALambdaS848S0100000_17(this, 1182));
        LLLJL(LLJLIL(), false);
        LLLIIL().getTitleEt().setGravity(3);
        LLLIIL().getTitleEt().addTextChangedListener(this.A);
        LLLIIL().getTitleEt().setImeOptions(6);
        LLLIIL().getTitleEt().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Sxl
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                this.a.LLJJIJIIJIL();
                return true;
            }
        });
        LLLIIL().setHeightChangeListener(new InterfaceC742630Sxu() { // from class: X.0Sxq
        });
        LLLIIL().V1();
        LLLIIL().getClass();
        LLJLLIL().LIZ(new C0RKH() { // from class: X.0SxV
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v5, types: [X.0SxW] */
            @Override // X.C0RKH
            public final void LIZ(int i, boolean z) {
                boolean z2;
                C739400Ssh c739400Ssh;
                C739360Ssd c739360Ssd;
                final View coreView;
                HashMap<String, String> params;
                HashMap<String, String> params2;
                C739400Ssh c739400Ssh2;
                C739360Ssd c739360Ssd2;
                final View coreView2;
                TextReadModel textReadModel;
                InterfaceC742370SxU interfaceC742370SxU;
                TextReadModel textReadModel2;
                List<String> readTextList;
                CharSequence text;
                C23661098u c23661098u;
                String str2 = null;
                listLLLLIL = null;
                listLLLLIL = null;
                listLLLLIL = null;
                List listLLLLIL = null;
                str2 = null;
                str2 = null;
                if (z && i > 0) {
                    final FlashMobStickerEditScene flashMobStickerEditScene = this.LIZ;
                    flashMobStickerEditScene.LLLIILIL().g.LJI(Boolean.TRUE);
                    flashMobStickerEditScene.M = i;
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL = flashMobStickerEditScene.LLJJJIL();
                    LinearLayout linearLayoutLLJJL = flashMobStickerEditScene.LLJJL();
                    int i2 = flashMobStickerEditScene.M;
                    interactStickerAnimatorHelperLLJJJIL.getClass();
                    InteractStickerAnimatorHelper.LIZ(i2, linearLayoutLLJJL);
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL2 = flashMobStickerEditScene.LLJJJIL();
                    FlashMobInteractCommonStickerView flashMobInteractCommonStickerViewLLLIIL = flashMobStickerEditScene.LLLIIL();
                    MeasureFrameLayout measureFrameLayoutLLJLLIL = flashMobStickerEditScene.LLJLLIL();
                    int i3 = flashMobStickerEditScene.M;
                    interactStickerAnimatorHelperLLJJJIL2.getClass();
                    InteractStickerAnimatorHelper.LJIIIZ(i3, flashMobInteractCommonStickerViewLLLIIL, measureFrameLayoutLLJLLIL);
                    flashMobStickerEditScene.LLLIIL().setVisibility(4);
                    if (flashMobStickerEditScene.getView() != null) {
                        if (!Intrinsics.areEqual(flashMobStickerEditScene.LLLFF(), "auto") && (text = flashMobStickerEditScene.LLLIIL().getTitleTv().getText()) != null && text.length() != 0 && (c23661098u = flashMobStickerEditScene.I) != null) {
                            listLLLLIL = c23661098u.LLLLIL();
                        }
                        flashMobStickerEditScene.w = listLLLLIL;
                        CharSequence text2 = flashMobStickerEditScene.LLLIIL().getTitleTv().getText();
                        if (!TextUtils.isEmpty(text2)) {
                            flashMobStickerEditScene.s = text2.toString();
                            flashMobStickerEditScene.LLLILZ(text2.toString());
                        }
                        FlashMobInteractCommonStickerView flashMobInteractCommonStickerViewLLLIIL2 = flashMobStickerEditScene.LLLIIL();
                        flashMobStickerEditScene.LLJLLL().LJZ().LJ();
                        flashMobInteractCommonStickerViewLLLIIL2.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flashMobStickerEditScene.LLJLLIL(), flashMobStickerEditScene.C);
                        flashMobStickerEditScene.LLJLLIL().setEnabled(true);
                        flashMobStickerEditScene.LLJLLIL().setClickable(true);
                        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL3 = flashMobStickerEditScene.LLJJJIL();
                        LinearLayout linearLayoutLLJJL2 = flashMobStickerEditScene.LLJJL();
                        interactStickerAnimatorHelperLLJJJIL3.getClass();
                        InteractStickerAnimatorHelper.LIZIZ(linearLayoutLLJJL2, 200L, 0.0f, 1.0f).start();
                        ((View) flashMobStickerEditScene.G.getValue()).setVisibility(0);
                        ((View) flashMobStickerEditScene.G.getValue()).setAlpha(0.0f);
                        InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL4 = flashMobStickerEditScene.LLJJJIL();
                        View view = (View) flashMobStickerEditScene.G.getValue();
                        interactStickerAnimatorHelperLLJJJIL4.getClass();
                        InteractStickerAnimatorHelper.LIZIZ(view, 200L, 0.0f, 1.0f).start();
                        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0SxY
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                boolean z3;
                                LinearLayoutManager linearLayoutManager;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C737430SpW.LIZ("FlashMobStickerEditScene doEnterAnimator onAnimationEnd");
                                flashMobStickerEditScene.LLJLLIL().setEnabled(true);
                                flashMobStickerEditScene.LLJJL().setAlpha(1.0f);
                                FlashMobStickerEditScene flashMobStickerEditScene2 = flashMobStickerEditScene;
                                C23661098u c23661098u2 = flashMobStickerEditScene2.I;
                                RecyclerView recommendRV = flashMobStickerEditScene2.LLLIIIIL();
                                IEditDataDelegate editData = flashMobStickerEditScene.LLJLLL();
                                Editable text3 = flashMobStickerEditScene.LLLIIL().getTitleEt().getText();
                                if (text3 != null && text3.length() != 0) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                boolean z4 = true ^ z3;
                                Intrinsics.checkNotNullParameter(recommendRV, "recommendRV");
                                Intrinsics.checkNotNullParameter(editData, "editData");
                                if (c23661098u2 != null) {
                                    RecyclerView.LayoutManager layoutManager = recommendRV.getLayoutManager();
                                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                                        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                                        List listLLLLIL2 = c23661098u2.LLLLIL();
                                        if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                                            while (true) {
                                                if (iFindFirstVisibleItemPosition >= 0) {
                                                    C2306101F8j c2306101F8j = (C2306101F8j) CollectionsKt___CollectionsKt.getOrNull(listLLLLIL2, iFindFirstVisibleItemPosition);
                                                    if (c2306101F8j != null) {
                                                        FlashMobRecListMobHelper.LIZJ(editData, c2306101F8j, FlashMobRecScene.FLASH_MOB_EDIT_SCENE, z4);
                                                    }
                                                }
                                                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                                                    break;
                                                } else {
                                                    iFindFirstVisibleItemPosition++;
                                                }
                                            }
                                        }
                                    }
                                }
                                IEditDataDelegate editData2 = flashMobStickerEditScene.LLJLLL();
                                C738790Sri c738790Sri = flashMobStickerEditScene.z;
                                Intrinsics.checkNotNullParameter(editData2, "editData");
                                if (c738790Sri != null) {
                                    CreativeMonitorExperiment.LJII("tool_performance_flash_editor_enter", new ALambdaS31S0200100_17(SystemClock.elapsedRealtime(), c738790Sri, editData2, 7));
                                }
                                flashMobStickerEditScene.z = null;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                C739400Ssh c739400Ssh3;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                FlashMobStickerEditScene flashMobStickerEditScene2 = flashMobStickerEditScene;
                                FlashMobReadHelper flashMobReadHelper2 = flashMobStickerEditScene2.K;
                                ImageView readTextView2 = (ImageView) flashMobStickerEditScene2.p.getValue();
                                flashMobReadHelper2.getClass();
                                Intrinsics.checkNotNullParameter(readTextView2, "readTextView");
                                if (!flashMobReadHelper2.LIZIZ()) {
                                    readTextView2.setVisibility(8);
                                } else {
                                    readTextView2.setVisibility(0);
                                }
                                ((View) flashMobStickerEditScene2.o.getValue()).setVisibility(0);
                                flashMobStickerEditScene2.LLJLIL().setVisibility(0);
                                flashMobStickerEditScene2.LLJJL().setVisibility(0);
                                flashMobStickerEditScene2.LLJJL().setAlpha(0.0f);
                                C737430SpW.LIZ("FlashMobStickerEditScene doEnterAnimator onAnimationStart");
                                flashMobStickerEditScene.LLJLLIL().setEnabled(false);
                                FlashMobStickerEditScene flashMobStickerEditScene3 = flashMobStickerEditScene;
                                flashMobStickerEditScene3.x = true;
                                C739020Ss5 value = flashMobStickerEditScene3.LLLIILIL().a.getValue();
                                if (value != null && (c739400Ssh3 = value.N) != null) {
                                    c739400Ssh3.setVisible(false);
                                }
                                C739020Ss5 value2 = flashMobStickerEditScene.LLLIILIL().a.getValue();
                                if (value2 != null) {
                                    value2.w = false;
                                }
                            }
                        };
                        if (flashMobStickerEditScene.LLJZIJLIL().Ar0()) {
                            flashMobStickerEditScene.LLJJIJIL();
                            C741900Swj c741900Swj = flashMobStickerEditScene.f13930m;
                            if (c741900Swj != null) {
                                c741900Swj.LJIIL = ((c741900Swj.LIZ.getMeasuredHeight() - flashMobStickerEditScene.M) - c741900Swj.LIZJ.getMeasuredHeight()) / 2;
                            }
                            C741900Swj c741900Swj2 = flashMobStickerEditScene.f13930m;
                            if (c741900Swj2 != null) {
                                c741900Swj2.LIZIZ(animatorListenerAdapter);
                            }
                        } else {
                            flashMobStickerEditScene.LLLIIL().setTranslationX(0.0f);
                            flashMobStickerEditScene.LLLIIL().setTranslationY(0.0f);
                            flashMobStickerEditScene.LLLIIL().setScaleX(1.0f);
                            flashMobStickerEditScene.LLLIIL().setScaleY(1.0f);
                            flashMobStickerEditScene.LLLIIL().setRotation(0.0f);
                            flashMobStickerEditScene.LLLIIL().setVisibility(0);
                            InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL5 = flashMobStickerEditScene.LLJJJIL();
                            FlashMobInteractCommonStickerView flashMobInteractCommonStickerViewLLLIIL3 = flashMobStickerEditScene.LLLIIL();
                            interactStickerAnimatorHelperLLJJJIL5.getClass();
                            Animator animatorLIZIZ = InteractStickerAnimatorHelper.LIZIZ(flashMobInteractCommonStickerViewLLLIIL3, 200L, 0.0f, 1.0f);
                            TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, animatorListenerAdapter);
                            animatorLIZIZ.start();
                        }
                    }
                    if (((FlashMobDefaultRecListApi) flashMobStickerEditScene.h.getValue()).rS().getValue() == 0) {
                        ArrayList arrayList = new ArrayList();
                        if (flashMobStickerEditScene.I != null) {
                            C23661098u.LLLLJI(arrayList);
                        }
                        C23661098u c23661098u2 = flashMobStickerEditScene.I;
                        if (c23661098u2 != null) {
                            c23661098u2.LLLLLIL(arrayList, true, true);
                        }
                    } else {
                        FlashMobDefaultRecListApi.FlashMobRecList flashMobRecList = (FlashMobDefaultRecListApi.FlashMobRecList) ((FlashMobDefaultRecListApi) flashMobStickerEditScene.h.getValue()).rS().getValue();
                        if (flashMobRecList != null && flashMobRecList.LIZIZ == FlashMobDefaultRecListApi.FlashMobRecList.FlashMobRecType.FRAME_REC && !flashMobRecList.LIZ.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(flashMobRecList.LIZ);
                            if (flashMobStickerEditScene.I != null) {
                                C23661098u.LLLLJI(arrayList2);
                            }
                            C23661098u c23661098u3 = flashMobStickerEditScene.I;
                            if (c23661098u3 != null) {
                                c23661098u3.LLLLLIL(arrayList2, true, true);
                            }
                        }
                    }
                    ((FlashMobDefaultRecListApi) flashMobStickerEditScene.h.getValue()).mJ0(new FlashMobStickerEditScene$checkHasFlashMobDefaultRecData$1(flashMobStickerEditScene));
                    return;
                }
                final FlashMobStickerEditScene flashMobStickerEditScene2 = this.LIZ;
                final boolean z3 = !flashMobStickerEditScene2.L;
                flashMobStickerEditScene2.LLLIILIL().g.LJI(Boolean.FALSE);
                if (flashMobStickerEditScene2.LLLIILIL().a.getValue() == null) {
                    flashMobStickerEditScene2.LLLLIILL();
                }
                flashMobStickerEditScene2.b8();
                flashMobStickerEditScene2.LLJLLIL().setKeyboardCallbackEnabled(false);
                C23661098u c23661098u4 = flashMobStickerEditScene2.I;
                if (c23661098u4 != null) {
                    c23661098u4.LLLLL();
                }
                boolean z4 = !StringsKt__StringsKt.isBlank(String.valueOf(flashMobStickerEditScene2.LLLIIL().getTitleEt().getText()));
                if (flashMobStickerEditScene2.f13929O && flashMobStickerEditScene2.LLJZIJLIL().Ar0()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z4 && (z2 || !flashMobStickerEditScene2.f13929O)) {
                    if (flashMobStickerEditScene2.LLJZIJLIL().Ar0()) {
                        flashMobStickerEditScene2.LLJJJ(null);
                    }
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL6 = flashMobStickerEditScene2.LLJJJIL();
                    LinearLayout linearLayoutLLJJL3 = flashMobStickerEditScene2.LLJJL();
                    interactStickerAnimatorHelperLLJJJIL6.getClass();
                    InteractStickerAnimatorHelper.LIZIZ(linearLayoutLLJJL3, 200L, 1.0f, 0.0f).start();
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJIL7 = flashMobStickerEditScene2.LLJJJIL();
                    View view2 = (View) flashMobStickerEditScene2.G.getValue();
                    interactStickerAnimatorHelperLLJJJIL7.getClass();
                    InteractStickerAnimatorHelper.LIZIZ(view2, 200L, 1.0f, 0.0f).start();
                    final ?? r5 = new AnimatorListenerAdapter() { // from class: X.0SxW
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("FlashMobStickerEditScene doExitAnimator onAnimationStart");
                            flashMobStickerEditScene2.LLJLLIL().setEnabled(false);
                            FlashMobStickerEditScene flashMobStickerEditScene3 = flashMobStickerEditScene2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flashMobStickerEditScene3.LLJLLIL(), null);
                            flashMobStickerEditScene3.LLJLLIL().setEnabled(false);
                            flashMobStickerEditScene3.LLJLLIL().setClickable(false);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            String string;
                            int i4;
                            int i5;
                            FlashMobInfoStruct flashMobInfoStruct2;
                            FlashMobInfoStruct flashMobInfoStruct3;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("FlashMobStickerEditScene doExitAnimator onAnimationEnd");
                            flashMobStickerEditScene2.LLJLLIL().setEnabled(true);
                            final FlashMobStickerEditScene flashMobStickerEditScene3 = flashMobStickerEditScene2;
                            flashMobStickerEditScene3.x = false;
                            final boolean z5 = z3;
                            SceneExtensionsKt.LIZJ(flashMobStickerEditScene3, new Runnable() { // from class: X.0Sxc
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C739400Ssh c739400Ssh3;
                                    FlashMobStickerEditViewModel flashMobStickerEditViewModelLLLIILIL = flashMobStickerEditScene3.LLLIILIL();
                                    flashMobStickerEditViewModelLLLIILIL.getClass();
                                    flashMobStickerEditViewModelLLLIILIL.setState(AFLambdaS373S0000000_17.get$arr$(327));
                                    FlashMobStickerEditScene flashMobStickerEditScene4 = flashMobStickerEditScene3;
                                    boolean z6 = z5;
                                    ((IEditPageEventsDelegate) flashMobStickerEditScene4.d.getValue(flashMobStickerEditScene4, FlashMobStickerEditScene.P[0])).LJIIJJI().tc(z6, z6, z6);
                                    flashMobStickerEditScene4.LLLIZZ(4);
                                    flashMobStickerEditScene4.LLLIIL().setVisibility(4);
                                    C739020Ss5 value = flashMobStickerEditScene3.LLLIILIL().a.getValue();
                                    if (value != null && (c739400Ssh3 = value.N) != null) {
                                        c739400Ssh3.setVisible(true);
                                    }
                                    C1G59.LIZJ(C418520GMl.LIZIZ, "FlashMobStickerEditScene.kt, onAnimationEnd, flash position, 隐藏动画贴纸， 显示上屏贴纸");
                                }
                            });
                            FlashMobStickerEditViewModel flashMobStickerEditViewModelLLLIILIL = flashMobStickerEditScene2.LLLIILIL();
                            Editable text3 = flashMobStickerEditScene2.LLLIIL().getTitleEt().getText();
                            if (text3 == null || (string = text3.toString()) == null) {
                                string = "";
                            }
                            flashMobStickerEditViewModelLLLIILIL.getClass();
                            flashMobStickerEditViewModelLLLIILIL.b.setValue(string);
                            IEditDataDelegate editData = flashMobStickerEditScene2.LLJLLL();
                            String str3 = null;
                            String title = flashMobStickerEditScene2.LLLII(null);
                            InteractStickerStruct interactStickerStructLJ2 = flashMobStickerEditScene2.LLJLLL().LJZ().LJ();
                            if (interactStickerStructLJ2 != null && (flashMobInfoStruct3 = interactStickerStructLJ2.flashMobInfo) != null && flashMobInfoStruct3.isJoinMode) {
                                i4 = 1;
                            } else {
                                i4 = 0;
                            }
                            String flashMobTitleFrom = flashMobStickerEditScene2.LLLFF();
                            Intrinsics.checkNotNullParameter(editData, "editData");
                            Intrinsics.checkNotNullParameter(title, "title");
                            Intrinsics.checkNotNullParameter(flashMobTitleFrom, "flashMobTitleFrom");
                            InteractStickerStruct interactStickerStructLJ3 = editData.LJZ().LJ();
                            if (interactStickerStructLJ3 != null && interactStickerStructLJ3.flashMobInfo != null) {
                                i5 = 1;
                            } else {
                                i5 = 0;
                            }
                            FlashMobMobHelper flashMobMobHelper = FlashMobMobHelper.LIZ;
                            String str4 = FlashMobMobHelper.LIZIZ;
                            String contentSource = editData.getMobData().getContentSource();
                            String contentType = editData.getMobData().getContentType();
                            String creationId = editData.getShortVideoContext().getEditContextModel().getCreationId();
                            String shootWay = editData.getShortVideoContext().getEditReportModel().getShootWay();
                            int i6 = i4 ^ 1;
                            InteractStickerStruct flashMobStruct = editData.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                            if (flashMobStruct != null && (flashMobInfoStruct2 = flashMobStruct.flashMobInfo) != null) {
                                str3 = flashMobInfoStruct2.id;
                            }
                            ALambdaS38S2100000_17 aLambdaS38S2100000_17 = new ALambdaS38S2100000_17(title, editData, flashMobTitleFrom, 10);
                            flashMobMobHelper.getClass();
                            FlashMobMobHelper.LIZIZ("flash_mob_edit_complete", "video_edit_page", contentSource, contentType, creationId, shootWay, str4, i6, i5, str3, null, aLambdaS38S2100000_17);
                            ((EditStickerAdaptApi) flashMobStickerEditScene2.g.getValue()).onStickerEvent(flashMobStickerEditScene2.LLLIILIL().a.getValue(), "project", EditStickerAdaptApi.StickerEventType.POSITION_CHANGE);
                        }
                    };
                    if (flashMobStickerEditScene2.LLJZIJLIL().Ar0()) {
                        C739020Ss5 value = flashMobStickerEditScene2.LLLIILIL().a.getValue();
                        if (value != null) {
                            value.M.setBizModel(flashMobStickerEditScene2.LLLLIILLL(flashMobStickerEditScene2.LLLII(null), null));
                            flashMobStickerEditScene2.LLL().pL0(value, flashMobStickerEditScene2.LLLII(null), 0, AFLambdaS315S0000000_17.get$arr$(395));
                        }
                        C738780Srh c738780Srh = C738770Srg.LIZ;
                        if (c738780Srh != null && (textReadModel = c738780Srh.a) != null && textReadModel.getHasReadTextAudio()) {
                            String strLLLII = flashMobStickerEditScene2.LLLII(null);
                            C738780Srh c738780Srh2 = C738770Srg.LIZ;
                            if (c738780Srh2 != null && (textReadModel2 = c738780Srh2.a) != null && (readTextList = textReadModel2.getReadTextList()) != null) {
                                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(readTextList, 0);
                            }
                            if (!TextUtils.equals(str2, strLLLII)) {
                                C738770Srg.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(strLLLII));
                                FlashMobReadHelper flashMobReadHelper2 = flashMobStickerEditScene2.K;
                                C738780Srh c738780Srh3 = C738770Srg.LIZ;
                                if (flashMobReadHelper2.LIZIZ() && (interfaceC742370SxU = (InterfaceC742370SxU) flashMobReadHelper2.LIZIZ.getValue()) != null) {
                                    interfaceC742370SxU.xL0(c738780Srh3);
                                }
                            }
                        }
                        C739020Ss5 value2 = flashMobStickerEditScene2.LLLIILIL().a.getValue();
                        if (value2 != null && (c739400Ssh2 = value2.N) != null && (c739360Ssd2 = c739400Ssh2.LJ) != null && (coreView2 = c739360Ssd2.getCoreView()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(coreView2.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Swm
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(coreView2.getViewTreeObserver(), this);
                                    C741900Swj c741900Swj3 = flashMobStickerEditScene2.f13930m;
                                    if (c741900Swj3 != null) {
                                        c741900Swj3.LIZJ(r5);
                                    }
                                }
                            });
                        }
                    } else {
                        C739020Ss5 c739020Ss5Hg0 = flashMobStickerEditScene2.LLJZIJLIL().Hg0(SceneExtensionsKt.LJ(flashMobStickerEditScene2), flashMobStickerEditScene2.LLLLIILLL(flashMobStickerEditScene2.LLLII(null), null), new ALambdaS901S0100000_17(flashMobStickerEditScene2, 916));
                        c739020Ss5Hg0.N.setVisible(false);
                        flashMobStickerEditScene2.LLLIILIL().xQ0(c739020Ss5Hg0);
                        MapModeKtxKt.runOnUiThread(flashMobStickerEditScene2, 50L, new ALambdaS848S0100000_17(flashMobStickerEditScene2, 1175));
                        flashMobStickerEditScene2.LLJJJ(null);
                        InteractStickerStruct flashMobStruct = flashMobStickerEditScene2.LLJLLL().getShortVideoContext().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct != null && (params2 = flashMobStruct.getParams()) != null) {
                            params2.put("flash_report_delay", String.valueOf(flashMobStickerEditScene2.v));
                        }
                        InteractStickerStruct flashMobStruct2 = flashMobStickerEditScene2.LLJLLL().getShortVideoContext().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct2 != null && (params = flashMobStruct2.getParams()) != null) {
                            params.put("flash_mob_title_from", flashMobStickerEditScene2.LLLFF());
                        }
                        flashMobStickerEditScene2.LLJJIJIL();
                        C741900Swj c741900Swj3 = flashMobStickerEditScene2.f13930m;
                        if (c741900Swj3 != null) {
                            c741900Swj3.LJIIL = ((c741900Swj3.LIZ.getMeasuredHeight() - flashMobStickerEditScene2.M) - c741900Swj3.LIZJ.getMeasuredHeight()) / 2;
                        }
                        C739020Ss5 value3 = flashMobStickerEditScene2.LLLIILIL().a.getValue();
                        if (value3 != null && (c739400Ssh = value3.N) != null && (c739360Ssd = c739400Ssh.LJ) != null && (coreView = c739360Ssd.getCoreView()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(coreView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Swl
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(coreView.getViewTreeObserver(), this);
                                    C741900Swj c741900Swj4 = flashMobStickerEditScene2.f13930m;
                                    if (c741900Swj4 != null) {
                                        int x = (int) coreView.getX();
                                        int y = (int) coreView.getY();
                                        c741900Swj4.LJI = x;
                                        c741900Swj4.LJIIIIZZ = y;
                                    }
                                    C741900Swj c741900Swj5 = flashMobStickerEditScene2.f13930m;
                                    if (c741900Swj5 != null) {
                                        c741900Swj5.LIZJ(r5);
                                    }
                                }
                            });
                        }
                    }
                } else {
                    ((IEditPageEventsDelegate) flashMobStickerEditScene2.d.getValue(flashMobStickerEditScene2, FlashMobStickerEditScene.P[0])).LJIIJJI().tc(z3, z3, z3);
                    flashMobStickerEditScene2.LLLIZZ(4);
                    flashMobStickerEditScene2.LLLIIL().setVisibility(4);
                    flashMobStickerEditScene2.LLJZIJLIL().hy0(flashMobStickerEditScene2.LLLIILIL().a.getValue());
                    FlashMobStickerEditViewModel flashMobStickerEditViewModelLLLIILIL = flashMobStickerEditScene2.LLLIILIL();
                    flashMobStickerEditViewModelLLLIILIL.getClass();
                    flashMobStickerEditViewModelLLLIILIL.setState(AFLambdaS373S0000000_17.get$arr$(327));
                }
                flashMobStickerEditScene2.f13929O = false;
            }
        });
        LLJLLIL().setKeyboardCallbackEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.o.getValue(), this.B);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLLIL(), null);
        LLJLLIL().setEnabled(false);
        LLJLLIL().setClickable(false);
        LLJJL().setPadding(0, LLJJL().getPaddingTop(), 0, LLJJL().getPaddingBottom());
        LLLIIIIL().setVisibility(0);
        LLLIIIIL().setLayoutManager(new ItemVisibleLinearLayoutManager(SceneExtensionsKt.LJ(this)));
        InterfaceC2159208Rf interfaceC2159208Rf = new InterfaceC2159208Rf() { // from class: X.0Sxb
            @Override // X.InterfaceC2159208Rf
            public final void LIZ(C2306101F8j recommendItem, RecyclerView.ViewHolder holder) {
                boolean z;
                Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Editable text = this.LIZ.LLLIIL().getTitleEt().getText();
                if (text != null && text.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                FlashMobRecListMobHelper.LIZJ(this.LIZ.LLJLLL(), recommendItem, FlashMobRecScene.FLASH_MOB_EDIT_SCENE, !z);
            }

            @Override // X.InterfaceC2159208Rf
            public final void LIZIZ(C2306101F8j recommendItem, int i, C2320108wG holder) {
                boolean z;
                Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Editable text = this.LIZ.LLLIIL().getTitleEt().getText();
                if (text != null && text.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z2 = !z;
                this.LIZ.LLJLLL().getShortVideoContext().getEditReportModel().setFlashMobTitleFrom("edit_page_recom");
                InteractStickerStruct flashMobStruct = this.LIZ.LLJLLL().getShortVideoContext().getEditReportModel().getFlashMobStruct();
                if (flashMobStruct != null) {
                    C743250Syu.LIZ(flashMobStruct, FlashMobCreateFrom.SELECT);
                }
                FlashMobStickerEditScene flashMobStickerEditScene = this.LIZ;
                String strLIZIZ = recommendItem.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                flashMobStickerEditScene.f13931t = strLIZIZ;
                FlashMobRecListMobHelper.LJFF(this.LIZ.LLJLLL(), recommendItem, FlashMobRecScene.FLASH_MOB_EDIT_SCENE, z2);
                String strLIZIZ2 = recommendItem.LIZIZ();
                if (strLIZIZ2 != null) {
                    FlashMobStickerEditScene flashMobStickerEditScene2 = this.LIZ;
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf.intValue() >= 0) {
                        numValueOf.intValue();
                        flashMobStickerEditScene2.LLLIIIIL().scrollToPosition(i);
                    }
                    flashMobStickerEditScene2.LLLLIL(strLIZIZ2, true);
                }
            }
        };
        int iLIZ = (int) C901003Xh.LIZ(12.0f);
        LLLIIIIL().addItemDecoration(new C2250008kx(iLIZ, iLIZ));
        this.I = new C23661098u(interfaceC2159208Rf);
        LLLIIIIL().setAdapter(this.I);
        FlashMobRecListModule flashMobRecListModule = new FlashMobRecListModule(LLLIIL().getTitleEt(), FlashMobRecScene.FLASH_MOB_EDIT_SCENE, new InterfaceC2306071F8g() { // from class: X.0SxZ
            @Override // X.InterfaceC2306071F8g
            public final void LIZ(String query) {
                Intrinsics.checkNotNullParameter(query, "query");
            }

            @Override // X.InterfaceC2306071F8g
            public final String LIZIZ() {
                String creationId = this.LIZ.LLJLLL().getShortVideoContext().getEditContextModel().getCreationId();
                if (creationId == null) {
                    return "";
                }
                return creationId;
            }

            @Override // X.InterfaceC2306071F8g
            public final void LIZLLL() {
                C23661098u c23661098u = this.LIZ.I;
                if (c23661098u != null) {
                    c23661098u.LLLLLJIL();
                }
                this.LIZ.LLLIIIIL().scrollToPosition(0);
            }

            @Override // X.InterfaceC2306071F8g
            public final String LJ() {
                String value = ((InterfaceC730710Seg) this.LIZ.g.getValue()).B3().getValue();
                if (value == null) {
                    return "";
                }
                return value;
            }

            @Override // X.InterfaceC2306071F8g
            public final void LIZJ(String query, List<C2306101F8j> data, boolean z) {
                Intrinsics.checkNotNullParameter(query, "query");
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.b8();
                String strValueOf = String.valueOf(this.LIZ.LLLIIL().getTitleEt().getText());
                if (!z && Intrinsics.areEqual(query, strValueOf)) {
                    C23661098u c23661098u = this.LIZ.I;
                    if (c23661098u != null) {
                        c23661098u.LLLLLILLIL(CollectionsKt__CollectionsKt.emptyList());
                        return;
                    }
                    return;
                }
                if ((data.size() != 1 || !Intrinsics.areEqual(data.get(0).LIZIZ(), strValueOf)) && Intrinsics.areEqual(strValueOf, query) && !data.isEmpty()) {
                    C23661098u c23661098u2 = this.LIZ.I;
                    if (c23661098u2 != null) {
                        c23661098u2.LLLLLILLIL(data);
                    }
                    this.LIZ.LLLIIIIL().scrollToPosition(0);
                }
            }
        });
        this.f13928J = flashMobRecListModule;
        flashMobRecListModule.LIZIZ();
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0Sxd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long j;
                View coreView;
                C739400Ssh c739400Ssh;
                C739360Ssd c739360Ssd;
                FlashMobInfoStruct flashMobInfoStruct2;
                FlashMobStickerEditScene flashMobStickerEditScene = this.a;
                InteractStickerStruct interactStickerStructLJ2 = flashMobStickerEditScene.LLJLLL().LJZ().LJ();
                if (interactStickerStructLJ2 != null && (flashMobInfoStruct2 = interactStickerStructLJ2.flashMobInfo) != null) {
                    j = flashMobInfoStruct2.count;
                } else {
                    j = 0;
                }
                FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                String strGenerateTipsSafely = flashMobUtils.generateTipsSafely(applicationLIZIZ, j);
                C739020Ss5 value = this.a.LLLIILIL().a.getValue();
                if (value != null && (c739400Ssh = value.N) != null && (c739360Ssd = c739400Ssh.LJ) != null) {
                    coreView = c739360Ssd.getCoreView();
                } else {
                    coreView = null;
                }
                flashMobStickerEditScene.LLLL(coreView, strGenerateTipsSafely);
            }
        }, 50L);
        ((FlashMobDefaultRecListApi) this.h.getValue()).rS().observe(this, new C513570JyK(new FlashMobStickerEditScene$initRecListObserver$1(this)));
    }

    public final FlashMobInfoStruct LLLLIILLL(String str, String str2) {
        InterfaceC739530Ssu interfaceC739530SsuLLL = LLL();
        final InterfaceC737360SpP interfaceC737360SpPLJZ = LLJLLL().LJZ();
        return interfaceC739530SsuLLL.VC(new MutablePropertyReference0Impl(interfaceC737360SpPLJZ) { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene$updateFlashMobStruct$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC737360SpP) this.receiver).LJ();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC737360SpP) this.receiver).LJI((InteractStickerStruct) obj);
            }
        }, str, 0, str2);
    }

    public final void LLLLIL(String str, boolean z) {
        if (z) {
            C559490LqC.LIZIZ(10L);
        }
        String strLLLILZLLLI = LLLILZLLLI(str);
        FlashMobRecListModule flashMobRecListModule = this.f13928J;
        if (flashMobRecListModule != null) {
            flashMobRecListModule.LIZ(new FlashMobStickerEditScene$updateStickerTitle$1(this, strLLLILZLLLI));
        } else {
            LLLLJ(this, strLLLILZLLLI);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public static final void LLLLJ(FlashMobStickerEditScene flashMobStickerEditScene, String str) {
        flashMobStickerEditScene.LLLIIL().updateTitle(str);
        try {
            flashMobStickerEditScene.LLLIIL().getTitleEt().setSelection(flashMobStickerEditScene.LLLIIL().getTitleEt().length());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.fla6", "ustitit1ustitit", "java/lang/Exception", ProfileManager.VERSION);
            C743850Szs.LIZJ.LJIILL("FlashMobStickerEditScene", O.C("updateStickerTitle#title:", str), e);
        }
    }

    public final void LLLJL(TextView textView, boolean z) {
        if (z) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f061be9));
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f061bec));
        }
    }

    public final void LLLL(View view, String str) {
        View view2;
        Job job = this.y;
        Job job2 = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Pair pairQN0 = LLL().qN0(view, str);
        if (pairQN0 != null) {
            view2 = (View) pairQN0.getFirst();
        } else {
            view2 = null;
        }
        this.r = view2;
        if (pairQN0 != null) {
            job2 = (Job) pairQN0.getSecond();
        }
        this.y = job2;
    }

    public static final void LLLILZJ(FlashMobStickerEditScene flashMobStickerEditScene, String str) {
        String strLLLILZLLLI = flashMobStickerEditScene.LLLILZLLLI(str);
        flashMobStickerEditScene.LLLIIL().getTitleEt().setText(strLLLILZLLLI);
        try {
            flashMobStickerEditScene.LLLIIL().getTitleEt().setSelection(flashMobStickerEditScene.LLLIIL().getTitleEt().length());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.fla6", "hstitit1sestitit", "java/lang/Exception", ProfileManager.VERSION);
            C743850Szs.LIZJ.LJIILL("FlashMobStickerEditScene", O.C("handleStickerTitle#title:", strLLLILZLLLI), e);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fcd, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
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
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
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
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
