package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.restore;

import X.C0S4R;
import X.C0TMS;
import X.C1G59;
import X.C2274291DtI;
import X.C418520GMl;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C706770RhA;
import X.C734710Sl8;
import X.C736350Snm;
import X.C737430SpW;
import X.C739390Ssg;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC737140Sp3;
import X.InterfaceC737230SpC;
import X.InterfaceC737360SpP;
import X.InterfaceC737840SqB;
import Y.AConsumerS104S0100000_17;
import android.app.Activity;
import android.content.Context;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.sticker.hashtag.config.HashtagStyleConfigModel;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.restore.HashtagMeasureUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.AVCheckHashTagResponse;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.ChallengeRecommendApiRx;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.ChallengeRequestUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS18S1500000_17;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS7S1200100_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class HashtagStickerRestoreComponentV2 extends LogicComponent<InterfaceC737230SpC> implements InterfaceC737230SpC, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final HashtagStickerRestoreComponentV2 b;
    public final String c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final Lazy f;
    public final C680160QfL g;
    public final C680160QfL h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.e.getValue(this, i[1]);
    }

    public final IEditDataDelegate x0() {
        return (IEditDataDelegate) this.f.getValue();
    }

    public final InterfaceC737840SqB z0() {
        return (InterfaceC737840SqB) this.g.getValue(this, i[2]);
    }

    public final void D0() {
        Activity activityLJ = C2274291DtI.LJ(this);
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f118c1f);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HashtagStickerRestoreComponentV2.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HashtagStickerRestoreComponentV2.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(HashtagStickerRestoreComponentV2.class, "hashtagStickerApi", "getHashtagStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/hashtagv2/HashtagStickerV2Api;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(HashtagStickerRestoreComponentV2.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(HashtagStickerRestoreComponentV2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public HashtagStickerRestoreComponentV2(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "HashtagStickerRestoreComponentV2";
        this.d = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.e = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1219));
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC737840SqB.class);
        this.h = C680170QfM.LIZIZ(diContainer, IPreviewApiDelegate.class);
        C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
    }

    public final void t0(String str) {
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        IEditDataDelegate iEditDataDelegateLIZLLL;
        InterfaceC737360SpP interfaceC737360SpPLJZ;
        InfiniPackStickerData infiniPackStickerDataLIZLLL;
        InteractStickerData interactStickerData;
        List<InteractStickerStruct> pluginStickerStructs;
        IEditDataDelegate iEditDataDelegateLIZLLL2;
        InterfaceC737360SpP interfaceC737360SpPLJZ2;
        IEditDataDelegate iEditDataDelegateLIZLLL3;
        InterfaceC737360SpP interfaceC737360SpPLJZ3;
        InfiniProjectStickerData infiniProjectStickerDataLJIIL;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2 = jy();
        if (iEditPageEventsDelegateJy2 != null && (iEditDataDelegateLIZLLL3 = iEditPageEventsDelegateJy2.LIZLLL()) != null && (interfaceC737360SpPLJZ3 = iEditDataDelegateLIZLLL3.LJZ()) != null && (infiniProjectStickerDataLJIIL = interfaceC737360SpPLJZ3.LJIIL()) != null) {
            infiniProjectStickerDataLJIIL.setHashtagStickerStruct(null);
        }
        IEditPageEventsDelegate iEditPageEventsDelegateJy3 = jy();
        if (iEditPageEventsDelegateJy3 != null && (iEditDataDelegateLIZLLL2 = iEditPageEventsDelegateJy3.LIZLLL()) != null && (interfaceC737360SpPLJZ2 = iEditDataDelegateLIZLLL2.LJZ()) != null) {
            interfaceC737360SpPLJZ2.LIZ();
        }
        if (str != null && (iEditPageEventsDelegateJy = jy()) != null && (iEditDataDelegateLIZLLL = iEditPageEventsDelegateJy.LIZLLL()) != null && (interfaceC737360SpPLJZ = iEditDataDelegateLIZLLL.LJZ()) != null && (infiniPackStickerDataLIZLLL = interfaceC737360SpPLJZ.LIZLLL(str)) != null && (interactStickerData = infiniPackStickerDataLIZLLL.getInteractStickerData()) != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) pluginStickerStructs, (Function1) AFLambdaS373S0000000_17.get$arr$(335));
        }
        GlobalStickersConfig globalStickersConfigLLD = x0().LLD();
        if (globalStickersConfigLLD != null) {
            globalStickersConfigLLD.setNewHashtagSticker(new ArrayList());
        }
    }

    public final void A0(Context context, InteractStickerStruct interactStickerStruct, String str) {
        Boolean boolValueOf;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41;
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStruct);
        if (normalTrackTimeStampLJ == null) {
            normalTrackTimeStampLJ = new NormalTrackTimeStamp();
        }
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.d.getValue(this, i[0]);
        if (editStickerAdaptApi != null && (stickerEnvironmentConfigF41 = editStickerAdaptApi.F41()) != null) {
            boolValueOf = Boolean.valueOf(stickerEnvironmentConfigF41.LIZIZ());
        } else {
            boolValueOf = null;
        }
        HashtagStruct hashtagInfo = interactStickerStruct.getHashtagInfo();
        if (hashtagInfo != null) {
            s0(hashtagInfo.getHashtagName(), str, new ALambdaS848S0100000_17(new ALambdaS18S1500000_17(this, context, boolValueOf, hashtagInfo, str, normalTrackTimeStampLJ, 2), (Function0<Unit>) 1220));
        }
    }

    public final void s0(String str, String str2, Function0<Unit> function0) {
        Observable<AVCheckHashTagResponse> observableCheckHashtag;
        Observable<AVCheckHashTagResponse> observableSubscribeOn;
        Observable<AVCheckHashTagResponse> observableObserveOn;
        if (!HashTagStickerNewStyle.getEnable()) {
            t0(str2);
            D0();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ChallengeRecommendApiRx challengeRecommendApiRx = (ChallengeRecommendApiRx) ChallengeRequestUtils.LIZ.getValue();
        if (challengeRecommendApiRx != null && (observableCheckHashtag = challengeRecommendApiRx.checkHashtag(str)) != null && (observableSubscribeOn = observableCheckHashtag.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS104S0100000_17(new ALambdaS7S1200100_17(this, (HashtagStickerRestoreComponentV2) str2, (String) function0, (Function0<Unit>) jCurrentTimeMillis, 2L), 43), new AConsumerS104S0100000_17(new ALambdaS40S0100100_12(function0, (Function0<Unit>) jCurrentTimeMillis, 24), 43));
        }
    }

    public final void B0(Context context, InteractStickerStruct interactStickerStruct, String str) {
        Triple<Integer, Integer, int[]> triple;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41;
        HashtagStruct hashtagInfo;
        boolean z = true;
        if (x0().getShortVideoContext().getEditContextModel().getEnableOptimizedRatioMask() != 1) {
            z = false;
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = i;
        IPreviewApiDelegate iPreviewApiDelegate = (IPreviewApiDelegate) c680160QfL.getValue(this, kPropertyArr[3]);
        if (iPreviewApiDelegate == null || (triple = iPreviewApiDelegate.getPreviewInfo()) == null) {
            triple = new Triple<>(0, 0, new int[0]);
        }
        triple.getFirst().intValue();
        triple.getSecond().intValue();
        NormalTrackTimeStamp normalTrackTimeStampLJFF = C0TMS.LJFF(interactStickerStruct, z);
        Boolean boolValueOf = null;
        if (normalTrackTimeStampLJFF == null) {
            normalTrackTimeStampLJFF = new NormalTrackTimeStamp();
            if (interactStickerStruct != null) {
                HashtagStruct hashtagInfo2 = interactStickerStruct.getHashtagInfo();
                if (hashtagInfo2 != null) {
                    hashtagInfo2.getHashtagName();
                }
                hashtagInfo = interactStickerStruct.getHashtagInfo();
            } else {
                hashtagInfo = null;
            }
            u0(context, hashtagInfo, normalTrackTimeStampLJFF);
        }
        HashtagStruct hashtagInfo3 = interactStickerStruct.getHashtagInfo();
        if (hashtagInfo3 != null) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HashtagStickerRestoreComponent.kt, addSticker, hashtag position, x=");
            sb.append(normalTrackTimeStampLJFF.getX());
            sb.append(", y=");
            sb.append(normalTrackTimeStampLJFF.getY());
            C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
            EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.d.getValue(this, kPropertyArr[0]);
            if (editStickerAdaptApi != null && (stickerEnvironmentConfigF41 = editStickerAdaptApi.F41()) != null) {
                boolValueOf = Boolean.valueOf(stickerEnvironmentConfigF41.LIZIZ());
            }
            s0(hashtagInfo3.getHashtagName(), "project", new ALambdaS848S0100000_17(new ALambdaS18S1500000_17(this, context, boolValueOf, hashtagInfo3, "project", normalTrackTimeStampLJFF, 1), (Function0<Unit>) 1218));
        }
    }

    public final void u0(Context context, HashtagStruct hashtagStruct, NormalTrackTimeStamp normalTrackTimeStamp) {
        C734710Sl8 c734710Sl8;
        float f;
        float f2;
        int iPx2dp;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        StickerContainerServiceImpl stickerContainerServiceImplPE0;
        int iLIZIZ = 0;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue(this, i[0]);
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (stickerContainerServiceImplPE0 = editStickerServiceApi.pE0()) != null) {
            c734710Sl8 = stickerContainerServiceImplPE0.LJFF;
        } else {
            c734710Sl8 = null;
        }
        if (hashtagStruct != null) {
            if (C0S4R.LIZ()) {
                if (c734710Sl8 != null) {
                    Lazy lazy = HashtagMeasureUtils.LIZ;
                    iPx2dp = UnitUtils.px2dp(((Number) HashtagMeasureUtils.LIZ(hashtagStruct, c734710Sl8.LIZJ(), c734710Sl8.LIZ()).getFirst()).intValue());
                }
                f = 220.0f;
            } else {
                Lazy lazy2 = HashtagMeasureUtils.LIZ;
                C736350Snm.LIZ.getClass();
                iPx2dp = UnitUtils.px2dp(((Number) HashtagMeasureUtils.LIZ(hashtagStruct, C736350Snm.LJ(null), C736350Snm.LIZJ(null)).getFirst()).intValue());
            }
            f = iPx2dp;
        } else {
            f = 220.0f;
        }
        if (new HashtagStyleConfigModel().getHashtagTitleStyleConfig().getStickerTitleMaxLine() == 1) {
            f2 = 45.0f;
        } else {
            f2 = 165.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HashtagStickerRestoreComponent.kt:fillDefaultPosition], defaultWidth=");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        float fLIZ = C739390Ssg.LIZ(f) * 0.8f;
        float fLIZ2 = C739390Ssg.LIZ(f2) * 0.8f;
        if (C0S4R.LIZ()) {
            float f3 = fLIZ * 0.5f;
            if (c734710Sl8 != null) {
                iLIZIZ = c734710Sl8.LIZIZ();
            }
            normalTrackTimeStamp.setX(((f3 - iLIZIZ) + C739390Ssg.LIZ(8.0f)) / C706770RhA.LJIIIZ(context));
        } else {
            normalTrackTimeStamp.setX((((fLIZ * 0.5f) - C736350Snm.LJIIIZ(C736350Snm.LIZ)) + C739390Ssg.LIZ(24.0f)) / C706770RhA.LJIIIZ(context));
        }
        normalTrackTimeStamp.setY((((fLIZ2 * 0.5f) + C739390Ssg.LIZ(86.0f)) + 30.0f) / C706770RhA.LJI(context));
        normalTrackTimeStamp.setScale(Float.valueOf(0.8f));
    }
}
