package com.ss.android.ugc.aweme.tools.infini.exit.v2.ability;

import X.C0SAF;
import X.C0TKL;
import X.C0TM2;
import X.C0TSE;
import X.C1G59;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C701690RXo;
import X.C756630TfO;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC720530S8a;
import X.InterfaceC744940T3x;
import X.InterfaceC748750TIo;
import X.InterfaceC756950Tfu;
import X.InterfaceC765020Tsv;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S0400000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class OnPreLogic implements InterfaceC720530S8a, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final InterfaceC756950Tfu d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC720530S8a
    public final void LIZJ() {
        InfiniEditPageMobKt.LJII(LJI());
    }

    @Override // X.InterfaceC720530S8a
    public final void LIZ() {
        InfiniEditPageMobKt.LJIIIIZZ(LJI(), "back_btn");
    }

    public final FragmentActivity LJFF() {
        return (FragmentActivity) this.b.getValue(this, i[0]);
    }

    public final CreationData LJI() {
        return (CreationData) this.c.getValue(this, i[1]);
    }

    public final InterfaceC748750TIo LJII() {
        return (InterfaceC748750TIo) this.f.getValue(this, i[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OnPreLogic.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(OnPreLogic.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(OnPreLogic.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(OnPreLogic.class, "handleDataApi", "getHandleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/mob/InfiniHandleDataApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(OnPreLogic.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(OnPreLogic.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC720530S8a
    public final void LJ() {
        InterfaceC744940T3x interfaceC744940T3xLIZIZ = C2268221DjV.LIZ().LJIIJJI().LIZIZ(null, (CreationData) this.a.LJII(null, CreationData.class));
        RecordScene recordScene = new RecordScene();
        recordScene.musicPath = interfaceC744940T3xLIZIZ.Cl();
        recordScene.musicStart = interfaceC744940T3xLIZIZ.Bi();
        recordScene.faceBeauty = interfaceC744940T3xLIZIZ.getBeautyModel().getFaceBeauty();
        recordScene.videoSegments = ShortVideoContext.LJLLL(interfaceC744940T3xLIZIZ.ko());
        recordScene.hardEncode = interfaceC744940T3xLIZIZ.No();
        recordScene.mp4Path = interfaceC744940T3xLIZIZ.LJJIII();
        recordScene.maxDuration = (long) interfaceC744940T3xLIZIZ.getEditContextModel().getMaxDuration();
        recordScene.ktvParams = interfaceC744940T3xLIZIZ.LJI();
        recordScene.audioTrack = interfaceC744940T3xLIZIZ.getAudioTrack();
        Intrinsics.checkNotNull(recordScene);
        C701690RXo.LJ().LJIILL = recordScene;
    }

    @Override // X.InterfaceC720530S8a
    public final void LIZLLL() {
        InterfaceC744940T3x interfaceC744940T3xLIZIZ = C2268221DjV.LIZ().LJIIJJI().LIZIZ(null, (CreationData) this.a.LJII(null, CreationData.class));
        C0TKL c0tkl = new C0TKL(interfaceC744940T3xLIZIZ.LJIIJJI(), interfaceC744940T3xLIZIZ.getContributionHotSpot(), null, null);
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        if (!interfaceC744940T3xLIZIZ.Om().isUploadType() && !interfaceC744940T3xLIZIZ.isMvThemeVideoType() && !interfaceC744940T3xLIZIZ.kf() && ((!interfaceC744940T3xLIZIZ.Xj() || !interfaceC744940T3xLIZIZ.LJFF()) && !C0TM2.LIZLLL(interfaceC744940T3xLIZIZ) && !C0TM2.LIZIZ(interfaceC744940T3xLIZIZ) && !C0TM2.LIZJ(interfaceC744940T3xLIZIZ))) {
            interfaceC744940T3xLIZIZ.oo(AnchorStage.START_RECORD, c0tkl);
        } else {
            interfaceC744940T3xLIZIZ.oo(AnchorStage.ENTER_ALBUM, c0tkl);
        }
        ShareContext shareContext = LJI().getThirdPartyShare().getShareContext();
        if (shareContext != null && ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) && shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_EDIT) {
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(LJFF(), shareContext);
        }
    }

    @Override // X.InterfaceC720530S8a
    public final void Ub(boolean z) {
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.g.getValue(this, i[4]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.Ub(z);
        }
    }

    public OnPreLogic(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC748750TIo.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0TSE.class);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC720530S8a
    public final void LIZIZ(DraftSaveFrom draftSaveFrom, Function0<Unit> onSaveSuccess, Function0<Unit> onSaveFail) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        Intrinsics.checkNotNullParameter(onSaveFail, "onSaveFail");
        ALambdaS136S0400000_17 aLambdaS136S0400000_17 = new ALambdaS136S0400000_17(this, (OnPreLogic) draftSaveFrom, (DraftSaveFrom) onSaveSuccess, onSaveFail, (Function0<Unit>) 3);
        try {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                C430840GoB c430840GoB = new C430840GoB();
                c430840GoB.LIZ.putString("shoot_way", "");
                c430840GoB.LIZ.putString("content_type", "");
                c430840GoB.LIZ.putString("content_source", "");
                CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJFF(), "video_edit_page", "save_draft", c430840GoB.LIZ)), new ALambdaS848S0100000_17(this, 578));
                return;
            }
            c420420GTt.LIZJ = null;
            aLambdaS136S0400000_17.invoke();
            c420420GTt.LIZIZ = Unit.INSTANCE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.exi1.v2.abi.onp", "chloganddonex", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIILIIL(C0SAF.LIZIZ, th.getMessage());
        }
    }
}
