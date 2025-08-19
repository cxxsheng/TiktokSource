package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.AbstractC722690SGi;
import X.C0MDO;
import X.C0S1P;
import X.C0SH7;
import X.C0U93;
import X.C1373420ljd;
import X.C1AOH;
import X.C2268221DjV;
import X.C501370Jee;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C713830RsY;
import X.C715170Rui;
import X.C718260Rzh;
import X.C768780Tyz;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC737360SpP;
import X.InterfaceC737660Spt;
import X.InterfaceC738250Sqq;
import X.InterfaceC767530Twy;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS155S0100000_17;
import Y.AObjectS74S0200000_17;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes10.dex */
public final class InfiniLyricStickerDependenciesDelegate implements InterfaceC680210QfQ, InterfaceC738250Sqq {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final CompletableJob l;

    /* renamed from: m, reason: collision with root package name */
    public final CoroutineScope f13473m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LJII() {
        return (CreationData) this.k.getValue(this, n[7]);
    }

    public final IEditDataDelegate LJIIIIZZ() {
        return (IEditDataDelegate) this.i.getValue();
    }

    public final EditStickerAdaptApi LJIIIZ() {
        return (EditStickerAdaptApi) this.f.getValue(this, n[5]);
    }

    public final C0SH7 LJIIJ() {
        return (C0SH7) this.e.getValue(this, n[3]);
    }

    public final InfiniMusicPanelComponentApi LJIIJJI() {
        return (InfiniMusicPanelComponentApi) this.d.getValue(this, n[2]);
    }

    public final InfiniWindowsPreviewApi LJIIL() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, n[0]);
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJJIJL() {
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiLJIIJJI = LJIIJJI();
        if (infiniMusicPanelComponentApiLJIIJJI != null) {
            infiniMusicPanelComponentApiLJIIJJI.Um0();
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final AVMusic getCurMusic() {
        return LJII().getEditorData().getAudioData().getMusic();
    }

    @Override // X.InterfaceC738250Sqq
    public final void LIZ() {
        LJII().getEditorData().getAudioData().setMusic(null, new AbstractC722690SGi() { // from class: X.0SGc
        }, null);
        C0SH7 c0sh7LJIIJ = LJIIJ();
        if (c0sh7LJIIJ != null) {
            c0sh7LJIIJ.Rq0(LJII().getEditorData().getAudioData().getMusicInfo(), true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniLyricStickerDependenciesDelegate.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl8);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJ(String str) {
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJIIL = LJIIL();
        c718260Rzh.getClass();
        C718260Rzh.LIZ(infiniWindowsPreviewApiLJIIL, str).getEditor().LJIJJ.invoke().LJIIJ().play();
    }

    @Override // X.InterfaceC738250Sqq
    public final void h4(boolean z) {
        C0U93 c0u93LIZLLL;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.c.getValue(this, n[1]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.StickerPreviewDelegate);
        }
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiLJIIJJI = LJIIJJI();
        if (infiniMusicPanelComponentApiLJIIJJI != null) {
            infiniMusicPanelComponentApiLJIIJJI.h4(z);
        }
    }

    public InfiniLyricStickerDependenciesDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.f = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 711));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 710));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 709));
        this.j = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.k = C680170QfM.LIZ(diContainer, CreationData.class);
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.l = completableJobJob$default;
        this.f13473m = CoroutineScopeKt.CoroutineScope(C0MDO.LIZ.plus(completableJobJob$default).plus(new C501370Jee(CoroutineExceptionHandler.Key)));
    }

    public final void LJIILIIL(AVChooseMusicResult aVChooseMusicResult) {
        ChallengeCenter challengeCenterLJJIIZ;
        String musicId;
        String str;
        InterfaceC737660Spt interfaceC737660SptLJLJL = LJIIIIZZ().LJLJL();
        if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null) {
            Iterator<AVChallenge> it = challengeCenterLJJIIZ.getChallenges(IChallengeCenter.Type.MUSIC).iterator();
            while (it.hasNext()) {
                AVChallenge next = it.next();
                if (challengeCenterLJJIIZ.removeChallenge(next)) {
                    CreationReviewerExtKt.a0(LJII(), next);
                }
            }
            if (!aVChooseMusicResult.isCancelCurrentMusic()) {
                AVMusic music = aVChooseMusicResult.getMusic();
                String str2 = null;
                if (music != null) {
                    musicId = music.getMusicId();
                } else {
                    musicId = null;
                }
                if (!TextUtils.isEmpty(musicId)) {
                    AVMusic music2 = aVChooseMusicResult.getMusic();
                    if (music2 != null) {
                        str = music2.bindChallengeId;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        AVMusic music3 = aVChooseMusicResult.getMusic();
                        if (music3 != null) {
                            str2 = music3.bindChallengeId;
                        }
                        if (!Intrinsics.areEqual("0", str2)) {
                            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                            AVMusic music4 = aVChooseMusicResult.getMusic();
                            Intrinsics.checkNotNull(music4);
                            String musicId2 = music4.getMusicId();
                            Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                            c1aohLJLJLLL.queryMusicById(musicId2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS240S0300000_17(aVChooseMusicResult, challengeCenterLJJIIZ, this, 161), 22), new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(ReportExperiment.MASK_REPORT), 22));
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final void LIZLLL(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        MutableLiveData mutableLiveDataDg0;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0SH7 c0sh7LJIIJ = LJIIJ();
        if (c0sh7LJIIJ != null && (mutableLiveDataDg0 = c0sh7LJIIJ.dg0()) != null) {
            mutableLiveDataDg0.observe(owner, new AObjectS74S0200000_17(observer, this, 6));
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final void LIZIZ(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        MutableLiveData mutableLiveDataXg;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0SH7 c0sh7LJIIJ = LJIIJ();
        if (c0sh7LJIIJ != null && (mutableLiveDataXg = c0sh7LJIIJ.Xg()) != null) {
            mutableLiveDataXg.observe(owner, new AObjectS155S0100000_17(observer, 51));
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJFF(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        MutableLiveData mutableLiveDataXg;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0SH7 c0sh7LJIIJ = LJIIJ();
        if (c0sh7LJIIJ != null && (mutableLiveDataXg = c0sh7LJIIJ.Xg()) != null) {
            mutableLiveDataXg.observe(owner, new AObjectS155S0100000_17(observer, 52));
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJI(C715170Rui param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJIIL = LJIIL();
        c718260Rzh.getClass();
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = C718260Rzh.LIZ(infiniWindowsPreviewApiLJIIL, str).getEditor().LJIILJJIL();
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(param.LIZ);
        if (baseStickerParamsLJIJI instanceof C713830RsY) {
            MusicParams music = C718260Rzh.LIZ(LJIIL(), str).getEditor().LJIIJJI().getMusic();
            if (music != null) {
                ((C713830RsY) baseStickerParamsLJIJI).h = music.LJ;
            }
            C713830RsY c713830RsY = (C713830RsY) baseStickerParamsLJIJI;
            c713830RsY.setStartTime(param.LIZIZ);
            c713830RsY.j = param.LIZJ;
            c713830RsY.k = param.LIZLLL;
            c713830RsY.i = param.LJ;
            iNLEStickerEditorRuntimeLJIILJJIL.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final void kf(int i, String str) {
        InfoStickerModel infoStickerModel;
        List<StickerItemModel> list;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{16, 15, 3});
        C718260Rzh c718260Rzh = InfiniASVEEditorDelegate.f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJIIL = LJIIL();
        c718260Rzh.getClass();
        PackEditorRuntime editor = C718260Rzh.LIZ(infiniWindowsPreviewApiLJIIL, str).getEditor();
        InterfaceC737360SpP interfaceC737360SpPLJZ = LJIIIZ().jy().LIZLLL().LJZ();
        if (str == null) {
            str = "";
        }
        InfiniPackStickerData infiniPackStickerDataLIZLLL = interfaceC737360SpPLJZ.LIZLLL(str);
        if (infiniPackStickerDataLIZLLL != null && (infoStickerModel = infiniPackStickerDataLIZLLL.getInfoStickerModel()) != null && (list = infoStickerModel.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (listListOf.contains(Integer.valueOf(((StickerItemModel) obj).type))) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                stickerItemModel.mLyricColor = i;
                INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = editor.LJIILJJIL();
                String uuid = stickerItemModel.uuid;
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(uuid);
                if (baseStickerParamsLJIJI instanceof C713830RsY) {
                    ((C713830RsY) baseStickerParamsLJIJI).g = Integer.valueOf(i);
                    editor.LJIILJJIL().j5(baseStickerParamsLJIJI);
                } else if (baseStickerParamsLJIJI instanceof C0S1P) {
                    ((C0S1P) baseStickerParamsLJIJI).LIZ(i);
                    editor.LJIILJJIL().j5(baseStickerParamsLJIJI);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ef  */
    @Override // X.InterfaceC738250Sqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniLyricStickerDependenciesDelegate.LIZJ(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult, java.lang.String):void");
    }
}
