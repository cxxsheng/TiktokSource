package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.restore;

import X.C0L8U;
import X.C0S4R;
import X.C0TMS;
import X.C1G59;
import X.C2274291DtI;
import X.C418520GMl;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680170QfM;
import X.C706770RhA;
import X.C734710Sl8;
import X.C736350Snm;
import X.C737390SpS;
import X.C737430SpW;
import X.C738770Srg;
import X.C739390Ssg;
import X.C743300Syz;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC737560Spj;
import X.InterfaceC739180SsL;
import X.InterfaceC739320SsZ;
import X.InterfaceC739530Ssu;
import Y.AComparatorS800S0100000_17;
import android.app.Activity;
import android.content.Context;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.EnableTakeDownFlashMobSticker;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.utils.flashmob.FlashMobStickerUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerBindHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.model.TextReadModel;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class FlashMobStickerRestoreComponent extends LogicComponent<InterfaceC737560Spj> implements InterfaceC737560Spj, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C680150QfK h;
    public final FlashMobStickerRestoreComponent i;
    public final String j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.b.getValue(this, k[0]);
    }

    public final IEditDataDelegate t0() {
        return (IEditDataDelegate) this.c.getValue();
    }

    public final InterfaceC739320SsZ u0() {
        return (InterfaceC739320SsZ) this.d.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashMobStickerRestoreComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FlashMobStickerRestoreComponent.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void A0() {
        Activity activityLJ = C2274291DtI.LJ(this);
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f118c1f);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x014a  */
    @Override // X.InterfaceC737560Spj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJJLIIL() {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.restore.FlashMobStickerRestoreComponent.LLJJJJLIIL():void");
    }

    public FlashMobStickerRestoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1189));
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC739320SsZ.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC739180SsL.class);
        this.f = GamoraAlsExtKt.LIZ(this, EditStickerAdaptApi.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC739530Ssu.class);
        this.h = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.i = this;
        this.j = "FlashMobStickerRestoreComponent";
    }

    @Override // X.InterfaceC737560Spj
    public final void LJIIZILJ(Context context) {
        boolean z;
        List<QuickFlashStickerConfig> quickFlashSticker;
        QuickFlashStickerConfig quickFlashStickerConfig;
        InteractStickerStruct interactStickerStructCreateFlashMobStructByQuickConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((!C0L8U.LIZ() && !EnableTakeDownFlashMobSticker.getEnable()) || ((EditStickerAdaptApi) this.f.getValue()).F41().LIZIZ()) {
            return;
        }
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(t0().mo829if(), C737390SpS.LIZIZ(u0().getType()), InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ArrayList arrayList = new ArrayList(listLJIIJJI);
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS800S0100000_17(AFLambdaS430S0000000_17.get$arr$(16), 1));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it.next();
                Intrinsics.checkNotNull(interactStickerStruct);
                z0(context, interactStickerStruct, null);
            }
        }
        if (!u0().Ar0()) {
            InteractStickerStruct interactStickerStructLJ = t0().LJZ().LJ();
            if (interactStickerStructLJ != null) {
                x0(context, interactStickerStructLJ, null);
            } else {
                GlobalStickersConfig globalStickersConfigLLD = jy().LIZLLL().LLD();
                if (globalStickersConfigLLD != null && (quickFlashSticker = globalStickersConfigLLD.getQuickFlashSticker()) != null && (quickFlashStickerConfig = (QuickFlashStickerConfig) CollectionsKt___CollectionsKt.firstOrNull((List) quickFlashSticker)) != null && (interactStickerStructCreateFlashMobStructByQuickConfig = FlashMobStickerUtils.INSTANCE.createFlashMobStructByQuickConfig(quickFlashStickerConfig)) != null) {
                    x0(context, interactStickerStructCreateFlashMobStructByQuickConfig, null);
                }
            }
        }
        if (u0().Ar0()) {
            FlashMobStickerBindHelper.LIZ("initFlashBindData already has flashSticker return");
        } else {
            Lazy lazy = FlashMobStickerBindHelper.LIZ;
        }
    }

    public final void x0(Context context, InteractStickerStruct interactStickerStruct, String str) {
        boolean zBooleanValue;
        Boolean boolIsFollowShoot;
        if (EnableTakeDownFlashMobSticker.getEnable()) {
            A0();
            return;
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStruct);
        if (normalTrackTimeStampLJ == null) {
            normalTrackTimeStampLJ = new NormalTrackTimeStamp();
        }
        FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
        if (flashMobInfoStruct != null) {
            ((InterfaceC739180SsL) this.e.getValue()).xQ0(u0().Hg0(context, flashMobInfoStruct, new ALambdaS95S0400000_17(normalTrackTimeStampLJ, this, context, flashMobInfoStruct, 20)));
            ((InterfaceC739180SsL) this.e.getValue()).pn();
            FlashMobExtraData flashMobExtraData = t0().getShortVideoContext().getEditReportModel().getFlashMobExtraData();
            if (flashMobExtraData != null && (boolIsFollowShoot = flashMobExtraData.isFollowShoot()) != null) {
                zBooleanValue = boolIsFollowShoot.booleanValue();
            } else {
                zBooleanValue = false;
            }
            flashMobInfoStruct.setIsFollowShoot(zBooleanValue);
        }
    }

    public final void s0(Context context, NormalTrackTimeStamp normalTrackTimeStamp, FlashMobInfoStruct flashMobInfoStruct) {
        C734710Sl8 c734710Sl8;
        float f;
        float f2;
        int iLIZIZ;
        int iPx2dp;
        StickerContainerServiceImpl stickerContainerServiceImplPE0;
        InterfaceC732660Shp editStickerServiceApi = ((InterfaceC730710Seg) this.f.getValue()).hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (stickerContainerServiceImplPE0 = editStickerServiceApi.pE0()) != null) {
            c734710Sl8 = stickerContainerServiceImplPE0.LJFF;
        } else {
            c734710Sl8 = null;
        }
        if (flashMobInfoStruct != null) {
            if (C0S4R.LIZ()) {
                if (c734710Sl8 != null) {
                    FlashStickerMeasureUtils flashStickerMeasureUtils = FlashStickerMeasureUtils.LIZ;
                    int iLIZJ = c734710Sl8.LIZJ();
                    int iLIZ = c734710Sl8.LIZ();
                    flashStickerMeasureUtils.getClass();
                    iPx2dp = UnitUtils.px2dp(((Number) FlashStickerMeasureUtils.LIZIZ(flashMobInfoStruct, iLIZJ, iLIZ).getFirst()).intValue());
                }
                f = 220.0f;
            } else {
                FlashStickerMeasureUtils flashStickerMeasureUtils2 = FlashStickerMeasureUtils.LIZ;
                C736350Snm.LIZ.getClass();
                int iLJ = C736350Snm.LJ(null);
                int iLIZJ2 = C736350Snm.LIZJ(null);
                flashStickerMeasureUtils2.getClass();
                iPx2dp = UnitUtils.px2dp(((Number) FlashStickerMeasureUtils.LIZIZ(flashMobInfoStruct, iLJ, iLIZJ2).getFirst()).intValue());
            }
            f = iPx2dp;
        } else {
            f = 220.0f;
        }
        if (C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMaxLine() == 1) {
            f2 = 45.0f;
        } else {
            f2 = 165.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlashMobStickerRestoreComponent.kt:fillDefaultPosition], defaultWidth=");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        float fLIZ = C739390Ssg.LIZ(f);
        FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
        float actualDefaultScale = fLIZ * companion.getActualDefaultScale();
        float fLIZ2 = C739390Ssg.LIZ(f2) * companion.getActualDefaultScale();
        if (C0S4R.LIZ()) {
            float f3 = actualDefaultScale * 0.5f;
            if (c734710Sl8 != null) {
                iLIZIZ = c734710Sl8.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            normalTrackTimeStamp.setX(((f3 - iLIZIZ) + C739390Ssg.LIZ(24.0f)) / C706770RhA.LJIIIZ(context));
        } else {
            normalTrackTimeStamp.setX((((actualDefaultScale * 0.5f) - C736350Snm.LJIIIZ(C736350Snm.LIZ)) + C739390Ssg.LIZ(24.0f)) / C706770RhA.LJIIIZ(context));
        }
        normalTrackTimeStamp.setY((((fLIZ2 * 0.5f) + C739390Ssg.LIZ(86.0f)) + 30.0f) / C706770RhA.LJI(context));
        normalTrackTimeStamp.setScale(Float.valueOf(companion.getActualDefaultScale()));
    }

    public final void z0(Context context, InteractStickerStruct interactStickerStruct, String str) {
        boolean z;
        FlashMobInfoStruct flashMobInfoStruct;
        if (EnableTakeDownFlashMobSticker.getEnable()) {
            A0();
            return;
        }
        if (t0().getShortVideoContext().getEditContextModel().getEnableOptimizedRatioMask() == 1) {
            z = true;
        } else {
            z = false;
        }
        Triple<Integer, Integer, int[]> previewInfo = ((IPreviewApiDelegate) this.h.getValue(this, k[1])).getPreviewInfo();
        previewInfo.getFirst().intValue();
        previewInfo.getSecond().intValue();
        NormalTrackTimeStamp normalTrackTimeStampLJFF = C0TMS.LJFF(interactStickerStruct, z);
        if (normalTrackTimeStampLJFF == null) {
            normalTrackTimeStampLJFF = new NormalTrackTimeStamp();
            if (interactStickerStruct != null) {
                flashMobInfoStruct = interactStickerStruct.flashMobInfo;
            } else {
                flashMobInfoStruct = null;
            }
            s0(context, normalTrackTimeStampLJFF, flashMobInfoStruct);
        }
        FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
        if (flashMobInfoStruct2 != null) {
            String str2 = flashMobInfoStruct2.speakId;
            boolean z2 = flashMobInfoStruct2.hasReadTextAudio;
            int i = flashMobInfoStruct2.audioTrackIndex;
            String nleAudioTrackUuid = flashMobInfoStruct2.nleAudioTrackUuid;
            Intrinsics.checkNotNullExpressionValue(nleAudioTrackUuid, "nleAudioTrackUuid");
            int i2 = flashMobInfoStruct2.audioTrackDuration;
            String str3 = flashMobInfoStruct2.audioTrackFilePath;
            String str4 = flashMobInfoStruct2.audioText;
            List<String> audioPathList = flashMobInfoStruct2.audioPathList;
            Intrinsics.checkNotNullExpressionValue(audioPathList, "audioPathList");
            List<String> readTextList = flashMobInfoStruct2.readTextList;
            Intrinsics.checkNotNullExpressionValue(readTextList, "readTextList");
            List<String> list = flashMobInfoStruct2.ttsChallenges;
            String str5 = flashMobInfoStruct2.voiceEffectId;
            String selectTabName = flashMobInfoStruct2.selectTabName;
            Intrinsics.checkNotNullExpressionValue(selectTabName, "selectTabName");
            TextReadModel textReadModel = C738770Srg.LIZ().a;
            if ((textReadModel instanceof TextReadModel) && textReadModel != null) {
                textReadModel.setSpeakerID(str2);
                textReadModel.setHasReadTextAudio(z2);
                textReadModel.setAudioTrackIndex(i);
                textReadModel.setNleAudioTrackUuid(nleAudioTrackUuid);
                textReadModel.setAudioTrackDuration(i2);
                textReadModel.setAudioTrackFilePath(str3);
                textReadModel.setAudioText(str4);
                textReadModel.setAudioPathList(audioPathList);
                textReadModel.setReadTextList(readTextList);
                textReadModel.setTtsChallenges(list);
                textReadModel.setVoiceEffectId(str5);
                textReadModel.setSelectTabName(selectTabName);
            }
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FlashMobStickerRestoreComponent.kt, addSticker, flash position, x=");
            sb.append(normalTrackTimeStampLJFF.getX());
            sb.append(", y=");
            sb.append(normalTrackTimeStampLJFF.getY());
            C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
            ((InterfaceC739180SsL) this.e.getValue()).xQ0(u0().Hg0(context, flashMobInfoStruct2, new ALambdaS490S0200000_17(normalTrackTimeStampLJFF, this, 459)));
        }
    }
}
