package com.ss.android.ugc.gamora.editor.v2.sticker.info;

import X.C0S1A;
import X.C0S4N;
import X.C0S4R;
import X.C0SFO;
import X.C0SH6;
import X.C0SOF;
import X.C0SXE;
import X.C0SZ4;
import X.C0SZB;
import X.C0SZD;
import X.C0SZE;
import X.C0SZF;
import X.C1379300lt7;
import X.C1395270mIs;
import X.C1AR2;
import X.C23659098s;
import X.C3072010x;
import X.C680150QfK;
import X.C680170QfM;
import X.C706770RhA;
import X.C715310Ruw;
import X.C716340Rwb;
import X.C718750S1e;
import X.C732820Si5;
import X.C732860Si9;
import X.C733080SiV;
import X.C733090SiW;
import X.C733290Siq;
import X.C733480Sj9;
import X.C734920SlT;
import X.C736350Snm;
import X.C737430SpW;
import X.C739490Ssq;
import X.C739500Ssr;
import X.C743850Szs;
import X.C759160TjT;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC699930RQu;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC732920SiF;
import X.InterfaceC733950Sju;
import X.InterfaceC738070SqY;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModelExtensionKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniImageSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniInfoSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniVESticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.StickerBizModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.info.VEStickerRender;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS1S0200002_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfoStickerEditComponent extends LogicComponent<InterfaceC732920SiF> implements InterfaceC732920SiF, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final String b;
    public final InfoStickerEditComponent c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final CreationData l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13925m;
    public final Lazy n;
    public final Lazy o;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final EditStickerAdaptApi A0() {
        return (EditStickerAdaptApi) this.k.getValue(this, p[1]);
    }

    public final InterfaceC732660Shp B0() {
        return (InterfaceC732660Shp) this.g.getValue();
    }

    public final C0SZ4 D0() {
        return (C0SZ4) this.d.getValue();
    }

    public final InterfaceC733950Sju F0() {
        return B0().Xw0();
    }

    public final boolean N0() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.j.getValue(this, p[0]);
    }

    public final FragmentActivity z0() {
        return (FragmentActivity) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfoStickerEditComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfoStickerEditComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final Pair<Integer, Integer> PN() {
        int duration = A0().jy().LJIIJJI().getDuration();
        int playProgress = A0().jy().LJIIJJI().getPlayProgress();
        int i = duration - playProgress;
        if (i > 3000) {
            return TuplesKt.to(Integer.valueOf(playProgress), Integer.valueOf(playProgress + 3000));
        }
        if (i >= 100) {
            return TuplesKt.to(Integer.valueOf(playProgress), Integer.valueOf(duration));
        }
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void Fj1() {
        StickerItemModel stickerItemModel;
        StickerItemModel stickerItemModel2;
        List<StickerItemModel> list;
        Object next;
        List<StickerItemModel> list2;
        Object next2;
        InfoStickerModel infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(null);
        if (infoStickerModelLJIIIIZZ != null && (list2 = infoStickerModelLJIIIIZZ.stickers) != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    StickerItemModel stickerItemModel3 = (StickerItemModel) next2;
                    Intrinsics.checkNotNull(stickerItemModel3);
                    Intrinsics.checkNotNullParameter(stickerItemModel3, "<this>");
                    if (stickerItemModel3.type == 16) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            stickerItemModel = (StickerItemModel) next2;
        } else {
            stickerItemModel = null;
        }
        InfoStickerModel infoStickerModelLJIIIIZZ2 = jy().LIZLLL().LJZ().LJIIIIZZ(null);
        if (infoStickerModelLJIIIIZZ2 != null && (list = infoStickerModelLJIIIIZZ2.stickers) != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    StickerItemModel stickerItemModel4 = (StickerItemModel) next;
                    Intrinsics.checkNotNull(stickerItemModel4);
                    Intrinsics.checkNotNullParameter(stickerItemModel4, "<this>");
                    if (stickerItemModel4.type == 15) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            stickerItemModel2 = (StickerItemModel) next;
        } else {
            stickerItemModel2 = null;
        }
        if (stickerItemModel != null && stickerItemModel2 != null && !TextUtils.isEmpty(stickerItemModel.uuid) && !TextUtils.isEmpty(stickerItemModel2.uuid)) {
            float fDip2Px = UIUtils.dip2Px((Context) this.h.getValue(), 158.0f);
            C736350Snm.LIZ.getClass();
            float fLJII = fDip2Px / C736350Snm.LJII(null);
            float[] fArrE0 = E0(stickerItemModel.getId(), stickerItemModel.uuid, null);
            float f = fArrE0[1] - fArrE0[3];
            float f2 = (f / 2.0f) + fLJII;
            stickerItemModel.currentOffsetY = f2;
            C715310Ruw.LJ("updateInfoStickerPosition", new ALambdaS1S0200002_17(this, stickerItemModel, stickerItemModel.currentOffsetX, f2, 1));
            float[] fArrE02 = E0(stickerItemModel2.getId(), stickerItemModel2.uuid, null);
            float f3 = fLJII + f + 0.01f + ((fArrE02[1] - fArrE02[3]) / 2.0f);
            stickerItemModel2.currentOffsetY = f3;
            C715310Ruw.LJ("updateInfoStickerPosition", new ALambdaS1S0200002_17(this, stickerItemModel2, stickerItemModel2.currentOffsetX, f3, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC732920SiF
    public final void bl() {
        StickerItemModel stickerItemModel;
        List<StickerItemModel> list;
        List<StickerItemModel> list2;
        Object next;
        StickerItemModel stickerItemModel2 = null;
        InfoStickerModel infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(null);
        if (infoStickerModelLJIIIIZZ != null && (list2 = infoStickerModelLJIIIIZZ.stickers) != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    StickerItemModel stickerItemModel3 = (StickerItemModel) next;
                    Intrinsics.checkNotNull(stickerItemModel3);
                    Intrinsics.checkNotNullParameter(stickerItemModel3, "<this>");
                    if (stickerItemModel3.type == 16) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            stickerItemModel = (StickerItemModel) next;
        } else {
            stickerItemModel = null;
        }
        InfoStickerModel infoStickerModelLJIIIIZZ2 = jy().LIZLLL().LJZ().LJIIIIZZ(null);
        if (infoStickerModelLJIIIIZZ2 != null && (list = infoStickerModelLJIIIIZZ2.stickers) != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                StickerItemModel stickerItemModel4 = (StickerItemModel) next2;
                Intrinsics.checkNotNull(stickerItemModel4);
                Intrinsics.checkNotNullParameter(stickerItemModel4, "<this>");
                if (stickerItemModel4.type == 15) {
                    stickerItemModel2 = next2;
                    break;
                }
            }
            stickerItemModel2 = stickerItemModel2;
        }
        if (stickerItemModel != null) {
            jy().getEditor().LJIILL().LJIIJJI(stickerItemModel);
        }
        if (stickerItemModel2 != null) {
            jy().getEditor().LJIILL().LJIIJJI(stickerItemModel2);
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void Ht0(StickerItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Cz(model, "");
    }

    public static int P0(Pair pair) {
        if (pair == null || ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue() != 3000) {
            return 3;
        }
        return 2;
    }

    @Override // X.InterfaceC732920SiF
    public final void iw(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        String stickerUuid = sticker.L.LIZIZ.getStickerUuid();
        jy().getEditor().LJLJL(stickerUuid, sticker.j);
        D0().Zp(stickerUuid, sticker.j);
    }

    @Override // X.InterfaceC732920SiF
    public final float[] jK0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C0SZB c0szbLLIILII = sticker.LLIILII(jy().getEditor().LJLLL(sticker.j));
        if (c0szbLLIILII == null) {
            return new float[]{0.0f, 1.0f, 1.0f, 0.0f};
        }
        return E0(c0szbLLIILII.LIZ, c0szbLLIILII.LIZIZ, sticker.j);
    }

    @Override // X.InterfaceC732920SiF
    public final boolean Ko(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        List<BaseSticker> listLJLLI = B0().M6(packUuid).LJLLI();
        if (!(listLJLLI instanceof Collection) || !listLJLLI.isEmpty()) {
            for (BaseSticker baseSticker : listLJLLI) {
                if (baseSticker.LJJLI() == 3 || baseSticker.LJJLI() == 17) {
                    return true;
                }
            }
        }
        return false;
    }

    public InfoStickerEditComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfoStickerEditComponent";
        this.c = this;
        this.d = GamoraAlsExtKt.LIZ(this, C0SZ4.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, C0SH6.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1164));
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1161));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1163));
        this.j = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.k = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.l = (CreationData) diContainer.LJIILIIL(null, CreationData.class);
        this.f13925m = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(392));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1162));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1165));
    }

    @Override // X.InterfaceC732920SiF
    public final void oW0(StickerItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String strLJIIIIZZ = jy().getEditor().LJIILL().LJIIIIZZ(model);
        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
            C0SZ4 c0sz4D0 = D0();
            FragmentActivity fragmentActivityZ0 = z0();
            C733290Siq c733290SiqLIZ = C733290Siq.LIZ(C733080SiV.LIZIZ(model, false), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, !A0().F41().LIZ(), false, -16777217, 2031);
            InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
            infoStickerBizModel.setIndex(-1);
            if (strLJIIIIZZ != null) {
                infoStickerBizModel.setStickerUuid(strLJIIIIZZ);
                infoStickerBizModel.setDynamicSticker(true);
            }
            String path = model.path;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            infoStickerBizModel.setPath(path);
            String stickerId = model.stickerId;
            Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
            infoStickerBizModel.setStickerId(stickerId);
            infoStickerBizModel.setInfoStickerType(model.type);
            String extra = model.extra;
            Intrinsics.checkNotNullExpressionValue(extra, "extra");
            infoStickerBizModel.setExtra(extra);
            infoStickerBizModel.setMLyricColor(model.mLyricColor);
            infoStickerBizModel.setMLyricFontPath(model.mLyricFontPath);
            c0sz4D0.AV(model.type, fragmentActivityZ0, c733290SiqLIZ, infoStickerBizModel, "", CollectionsKt__CollectionsKt.emptyList());
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void rH(String str) {
        String str2;
        List<StickerItemModel> list;
        Iterator<StickerItemModel> it;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C737430SpW.LIZ("[InfoStickerEditComponent:removeSubtitle]");
        InfoStickerModel infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(str);
        if (infoStickerModelLJIIIIZZ != null && (list = infoStickerModelLJIIIIZZ.stickers) != null && (it = list.iterator()) != null) {
            while (it.hasNext()) {
                StickerItemModel next = it.next();
                if (next.isSubtitle() || next.isSubtitleRule()) {
                    if (!TextUtils.isEmpty(next.uuid)) {
                        D0().Zp(next.uuid, str);
                        C716340Rwb.LIZIZ.remove(next.uuid);
                    }
                    it.remove();
                }
            }
        }
        InterfaceC732660Shp interfaceC732660ShpB0 = B0();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        interfaceC732660ShpB0.M6(str2).LJJIJL(5);
        jy().getEditor().LJJJLL(str);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost:");
        sb.append(jCurrentTimeMillis2);
        c743850Szs.LJIILIIL("measureTimeMillis", "subtitle_delete", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 wG0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addInfoSticker");
            return null;
        }
        C0SZE c0sze = new C0SZE();
        String path = sticker.L.LIZIZ.getPath();
        String stickerId = sticker.L.LIZIZ.getStickerId();
        String[] strArr = {sticker.L.LIZIZ.getExtra()};
        Pair pairX0 = x0(this, path, stickerId, strArr, c0sze, sticker.j, null, sticker.L.LIZIZ.getIconUrl(), sticker, 32);
        int iIntValue = ((Number) pairX0.getFirst()).intValue();
        String str = (String) pairX0.getSecond();
        if (iIntValue < 0 && TextUtils.isEmpty(str)) {
            return null;
        }
        C1379300lt7.LIZIZ(stickerId);
        FragmentActivity fragmentActivityZ0 = z0();
        String jSONString = FormatExtensionKtKt.toJSONString(strArr);
        List<BubbleItemType> listO0 = O0(str, true, true);
        String iconUrl = sticker.L.LIZIZ.getIconUrl();
        C0SZ4 c0sz4D0 = D0();
        C733290Siq c733290Siq = sticker.a;
        float f = c733290Siq.LIZ;
        float f2 = c733290Siq.LIZIZ;
        float fLJJJJLI = sticker.LJJJJLI();
        C733290Siq c733290Siq2 = sticker.a;
        C733290Siq c733290Siq3 = new C733290Siq(f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fLJJJJLI, 0.0f, 0.0f, 0.0f, c733290Siq2.LJIIJJI, 0, c733290Siq2.LJIILIIL, c733290Siq2.LJIILJJIL, c733290Siq2.LJIILL, c733290Siq2.LJIILLIIL, c733290Siq2.LJIIZILJ, 0, false, false, false, false, false, false, false, c733290Siq2.LJJII, c733290Siq2.LJJIII, false, false, false, null, null, false, 0L, false, false, c733290Siq2.LJJIJLIJ, false, 0, -201582724, 2015);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(iIntValue);
        infoStickerBizModel.setIconUrl(iconUrl);
        if (str != null) {
            infoStickerBizModel.setStickerUuid(str);
            infoStickerBizModel.setDynamicSticker(jy().getEditor().LJJIFFI(str, sticker.j));
        }
        infoStickerBizModel.setPath(sticker.L.LIZIZ.getPath());
        infoStickerBizModel.setStickerId(sticker.L.LIZIZ.getStickerId());
        infoStickerBizModel.setInfoStickerType(0);
        if (jSONString == null) {
            jSONString = "";
        }
        infoStickerBizModel.setExtra(jSONString);
        C733480Sj9 c733480Sj9AV = c0sz4D0.AV(0, fragmentActivityZ0, c733290Siq3, infoStickerBizModel, sticker.j, listO0);
        c733480Sj9AV.i = c733480Sj9AV.i;
        c733480Sj9AV.LLII(sticker.LJJJJLI());
        c733480Sj9AV.LLFFF(sticker.LJIL());
        c733480Sj9AV.LLFII(sticker.LJJ());
        c733480Sj9AV.LLIIIILZ(sticker.LJJJLZIJ());
        c733480Sj9AV.LLI(sticker.LJJIIZI());
        c733480Sj9AV.i = sticker.i;
        c733480Sj9AV.f2231O.LJIL(sticker.LJJJJZI());
        c733480Sj9AV.LLF(c0sze.LIZIZ);
        return c733480Sj9AV;
    }

    @Override // X.InterfaceC732920SiF
    public final void Qg0(String str, C0S4N c0s4n) {
        jy().getEditor().LLFII(str, c0s4n);
    }

    @Override // X.InterfaceC732920SiF
    public final void U01(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Yo0(model, packUuid);
    }

    @Override // X.InterfaceC732920SiF
    public final void SQ(C733480Sj9 sticker, boolean z) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        jy().getEditor().LJJLIL(sticker.L.LIZIZ.getStickerUuid(), sticker.j, z);
    }

    @Override // X.InterfaceC732920SiF
    public final void Sd0(StickerItemModel sticker, String str) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C715310Ruw.LJ("removeSticker", new ALambdaS146S1200000_17(this, sticker, str, 14));
    }

    @Override // X.InterfaceC732920SiF
    public final boolean kQ(C733480Sj9 sticker, int i) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C0SZB c0szbLLIILII = sticker.LLIILII(i);
        if (c0szbLLIILII == null) {
            return false;
        }
        return jy().getEditor().LIZJ(c0szbLLIILII.LIZIZ, sticker.j);
    }

    @Override // X.InterfaceC732920SiF
    public final void Ee(StickerItemModel model, String str) {
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        Intrinsics.checkNotNullParameter(model, "model");
        String strEe = jy().getEditor().LJIILL().Ee(model, str);
        if (strEe != null) {
            C733480Sj9 c733480Sj9G31 = D0().g31(model.uuid);
            model.uuid = strEe;
            if (c733480Sj9G31 != null && (c0sfo = c733480Sj9G31.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null) {
                infoStickerBizModel.setStickerUuid(strEe);
            }
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void Jy0(C733480Sj9 sticker, int i) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        sticker.L.LIZIZ.setMLyricColor(i);
        jy().getEditor().LJJJZ(i, sticker.L.LIZIZ.getStickerUuid(), sticker.j);
    }

    @Override // X.InterfaceC732920SiF
    public final void kf(int i, String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        List<BaseSticker> listLJLLI = B0().M6(packUuid).LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C733480Sj9 c733480Sj9 = (C733480Sj9) next;
            if (C732820Si5.LIZJ(c733480Sj9) || C732820Si5.LIZLLL(c733480Sj9)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((C733480Sj9) it2.next()).L.LIZIZ.setMLyricColor(i);
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void Fh0(InfiniVESticker sticker, String packUuid) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        String stickerUuid = sticker.getStickerUuid();
        List<BubbleItemType> listO0 = O0(packUuid, true, true);
        if (stickerUuid != null && stickerUuid.length() != 0) {
            StickerMobParams stickerMobParams = null;
            if (sticker instanceof InfiniInfoSticker) {
                InfiniInfoSticker infiniInfoSticker = (InfiniInfoSticker) sticker;
                Pair<C733290Siq, InfoStickerBizModel> pairLJFF = jy().getEditor().LJIILL().LJFF(infiniInfoSticker, packUuid);
                C733480Sj9 c733480Sj9AV = D0().AV(0, z0(), pairLJFF.getFirst(), pairLJFF.getSecond(), packUuid, listO0);
                StickerBizModel stickerBizModel = infiniInfoSticker.getStickerBizModel();
                if (stickerBizModel != null) {
                    stickerMobParams = stickerBizModel.getStickerMobParams();
                }
                c733480Sj9AV.i = stickerMobParams;
                return;
            }
            if (!(sticker instanceof InfiniImageSticker)) {
                return;
            }
            InfiniImageSticker infiniImageSticker = (InfiniImageSticker) sticker;
            Pair<C733290Siq, InfoStickerBizModel> pairLJIIJ = jy().getEditor().LJIILL().LJIIJ(infiniImageSticker, packUuid);
            C733480Sj9 c733480Sj9Lc0 = D0().lc0(z0(), pairLJIIJ.getFirst(), pairLJIIJ.getSecond(), listO0, packUuid);
            StickerBizModel stickerBizModel2 = infiniImageSticker.getStickerBizModel();
            if (stickerBizModel2 != null) {
                stickerMobParams = stickerBizModel2.getStickerMobParams();
            }
            c733480Sj9Lc0.i = stickerMobParams;
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void HI(String str, float f) {
        List<StickerItemModel> list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfoStickerModel infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(str);
        if (infoStickerModelLJIIIIZZ != null && (list = infoStickerModelLJIIIIZZ.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((StickerItemModel) obj).isSubtitle()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            float f2 = f;
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                f2 = stickerItemModel.scale * f;
                stickerItemModel.scale = f2;
                arrayList2.add(stickerItemModel.uuid);
            }
            jy().getEditor().LJJLJ(arrayList2, f2, str);
        }
        jy().getEditor().LJJJJZ(str);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost:");
        sb.append(jCurrentTimeMillis2);
        c743850Szs.LJIILIIL("measureTimeMillis", "subtitle_scale", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC732920SiF
    public final void b80(String str, float f) {
        List<StickerItemModel> list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfoStickerModel infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(str);
        if (infoStickerModelLJIIIIZZ != null && (list = infoStickerModelLJIIIIZZ.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((StickerItemModel) obj).isSubtitle()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                stickerItemModel.rotateAngle = -f;
                arrayList2.add(stickerItemModel.uuid);
            }
            jy().getEditor().LJLLLL(arrayList2, f, str);
        }
        jy().getEditor().LJJJJZ(str);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost:");
        sb.append(jCurrentTimeMillis2);
        c743850Szs.LJIILIIL("measureTimeMillis", "subtitle_scale", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC732920SiF
    public final void kW(String stickerId, String str) {
        String str2;
        Object next;
        List<StickerItemModel> list;
        InfoStickerModel infoStickerModelLJIIIIZZ;
        List<StickerItemModel> list2;
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfoStickerModel infoStickerModelLJIIIIZZ2 = jy().LIZLLL().LJZ().LJIIIIZZ(str);
        if (infoStickerModelLJIIIIZZ2 != null && (list = infoStickerModelLJIIIIZZ2.stickers) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (Intrinsics.areEqual(((StickerItemModel) next2).uuid, stickerId)) {
                    if (next2 != null && (infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(str)) != null && (list2 = infoStickerModelLJIIIIZZ.stickers) != null) {
                        list2.remove(next2);
                    }
                }
            }
        }
        InterfaceC732660Shp interfaceC732660ShpB0 = B0();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        List<BaseSticker> listLJJIIJZLJL = interfaceC732660ShpB0.M6(str2).LJJIIJZLJL(5);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733090SiW) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C733090SiW c733090SiW = (C733090SiW) it2.next();
            Iterator<T> it3 = c733090SiW.W.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (Intrinsics.areEqual(((C0SFO) next).LIZIZ.getStickerUuid(), stickerId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0SFO c0sfo = (C0SFO) next;
            if (c0sfo != null) {
                c733090SiW.W.remove(c0sfo);
                C716340Rwb.LIZIZ.remove(c0sfo.LIZIZ.getStickerUuid());
            }
        }
        jy().getEditor().LJJZ(str, stickerId);
        jy().getEditor().LJJLIIIJLLLLLLLZ(stickerId, str);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C743850Szs.LIZJ.LJIILIIL("measureTimeMillis", "subtitle_move", "cost:" + jCurrentTimeMillis2);
    }

    @Override // X.InterfaceC732920SiF
    public final void yp(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        jy().getEditor().LJIILL().LIZIZ(model, packUuid);
        Pair pair = new Pair(Integer.valueOf(model.getId()), model.uuid);
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str = (String) pair.getSecond();
        List<BubbleItemType> listO0 = O0(packUuid, true, true);
        if (iIntValue >= 0 || !TextUtils.isEmpty(str)) {
            C733480Sj9 c733480Sj9Lc0 = D0().lc0(z0(), C733290Siq.LIZ(C733080SiV.LIZIZ(model, N0()), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, !A0().F41().LIZ(), false, -1, 2031), Q0(iIntValue, str, model), listO0, packUuid);
            c733480Sj9Lc0.LLIIIILZ(model.startTime);
            c733480Sj9Lc0.LLI(model.endTime);
            c733480Sj9Lc0.x = model.uiStartTime;
            c733480Sj9Lc0.y = model.uiEndTime;
            c733480Sj9Lc0.p = model.createTimeStamp;
            c733480Sj9Lc0.D = model.timeRangeType;
            c733480Sj9Lc0.E = model.hasEditTime;
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void Cz(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        String strLJIILIIL = jy().getEditor().LJIILL().LJIILIIL(model, packUuid, ((EditInfoStickerConfigure) this.i.getValue()).LJIJJ);
        if (!TextUtils.isEmpty(strLJIILIIL)) {
            C0SZ4 c0sz4D0 = D0();
            FragmentActivity fragmentActivityZ0 = z0();
            C733290Siq c733290SiqLIZ = C733290Siq.LIZ(C733080SiV.LIZIZ(model, false), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 2, 0, !CreationReviewerExtKt.Z(this.l), false, false, false, false, false, null, false, !A0().F41().LIZ(), false, -17432577, 2031);
            InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
            if (strLJIILIIL != null) {
                infoStickerBizModel.setStickerUuid(strLJIILIIL);
                infoStickerBizModel.setDynamicSticker(true);
            }
            String str = model.extra;
            if (str == null) {
                str = "";
            }
            infoStickerBizModel.setExtra(str);
            String path = model.path;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            infoStickerBizModel.setPath(path);
            String stickerId = model.stickerId;
            Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
            infoStickerBizModel.setStickerId(stickerId);
            infoStickerBizModel.setInfoStickerType(3);
            infoStickerBizModel.setMLyricColor(model.mLyricColor);
            infoStickerBizModel.setMLyricFontPath(model.mLyricFontPath);
            infoStickerBizModel.setMLyricInfo(model.mLyricInfo);
            infoStickerBizModel.setMLyricFontId(model.mLyricFontId);
            infoStickerBizModel.setMLyricInPoint(model.mLyricInPoint);
            infoStickerBizModel.setMLyricStartTime(model.mLyricStartTime);
            infoStickerBizModel.setMLyricOutPoint(model.mLyricOutPoint);
            infoStickerBizModel.setMLyricMusicLoop(model.mLyricMusicLoop);
            C733480Sj9 c733480Sj9AV = c0sz4D0.AV(3, fragmentActivityZ0, c733290SiqLIZ, infoStickerBizModel, packUuid, CollectionsKt__CollectionsKt.emptyList());
            c733480Sj9AV.LLIIIILZ(model.startTime);
            c733480Sj9AV.LLI(model.endTime);
            c733480Sj9AV.x = model.uiStartTime;
            c733480Sj9AV.y = model.uiEndTime;
            C0SH6 c0sh6 = (C0SH6) this.e.getValue();
            if (c0sh6 != null) {
                c0sh6.MH0(Integer.valueOf(model.mLyricColor));
            }
            C0SH6 c0sh62 = (C0SH6) this.e.getValue();
            if (c0sh62 != null) {
                c0sh62.O51(c733480Sj9AV);
            }
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void Je1(StickerItemModel model, String packUuid) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        jy().getEditor().LJIILL().LJIILJJIL(model, packUuid);
        Pair pair = new Pair(Integer.valueOf(model.getId()), model.uuid);
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str = (String) pair.getSecond();
        if (ExtensionKt.LJIIJ() && model.inPixelTemplate) {
            z = false;
        } else {
            z = true;
        }
        List<BubbleItemType> listO0 = O0(packUuid, z, z);
        if (iIntValue >= 0 || !TextUtils.isEmpty(str)) {
            int iLIZ = jy().getEditor().LJIILL().LIZ(str, packUuid);
            C0SZ4 c0sz4D0 = D0();
            FragmentActivity fragmentActivityZ0 = z0();
            C733290Siq c733290SiqLIZ = C733290Siq.LIZ(C733080SiV.LIZIZ(model, N0()), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, !A0().F41().LIZ(), false, -1, 2031);
            InfoStickerBizModel infoStickerBizModelQ0 = Q0(iIntValue, str, model);
            if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ()) {
                if (jy().LJIIJJI().Nd()) {
                    infoStickerBizModelQ0.setRestoreFromPublishPreview(true);
                } else {
                    infoStickerBizModelQ0.setRestoreFromDraft(true);
                    infoStickerBizModelQ0.setRestoreFromPublishPreview(false);
                }
            }
            C733480Sj9 c733480Sj9AV = c0sz4D0.AV(model.type, fragmentActivityZ0, c733290SiqLIZ, infoStickerBizModelQ0, packUuid, listO0);
            c733480Sj9AV.LLIIIILZ(model.startTime);
            c733480Sj9AV.LLI(model.endTime);
            c733480Sj9AV.x = model.uiStartTime;
            c733480Sj9AV.y = model.uiEndTime;
            c733480Sj9AV.p = model.createTimeStamp;
            c733480Sj9AV.D = model.timeRangeType;
            c733480Sj9AV.E = model.hasEditTime;
            c733480Sj9AV.r = iLIZ;
            if (C759160TjT.LIZLLL(Boolean.valueOf(model.inPixelTemplate))) {
                c733480Sj9AV.i = model.stickerMobParams;
            }
            C1395270mIs.LIZLLL(1000L, new ALambdaS848S0100000_17(c733480Sj9AV, 1166));
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void X5(StickerItemModel sticker, String packUuid) {
        BubbleItemType bubbleItemType;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (!FileUtils.LIZJ(sticker.path)) {
            return;
        }
        String strX5 = jy().getEditor().LJIILL().X5(sticker, packUuid);
        if (!TextUtils.isEmpty(strX5)) {
            C0SZ4 c0sz4D0 = D0();
            FragmentActivity fragmentActivityZ0 = z0();
            C733290Siq c733290SiqLIZ = C733290Siq.LIZ(C733080SiV.LIZIZ(sticker, false), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, !A0().F41().LIZ(), false, -1, 2031);
            InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
            infoStickerBizModel.setIndex(-1);
            if (strX5 != null) {
                infoStickerBizModel.setStickerUuid(strX5);
                infoStickerBizModel.setDynamicSticker(true);
            }
            String path = sticker.path;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            infoStickerBizModel.setPath(path);
            String stickerId = sticker.stickerId;
            Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
            infoStickerBizModel.setStickerId(stickerId);
            infoStickerBizModel.setInfoStickerType(sticker.type);
            String str = sticker.extra;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            infoStickerBizModel.setExtra(str);
            String str3 = sticker.extra2;
            if (str3 == null) {
                str3 = "";
            }
            infoStickerBizModel.setExtra2(str3);
            String str4 = sticker.extra3;
            if (str4 != null) {
                str2 = str4;
            }
            infoStickerBizModel.setExtra3(str2);
            infoStickerBizModel.setPin(sticker.isPin);
            infoStickerBizModel.setPinAlgorithmFile(sticker.pinAlgorithmFile);
            infoStickerBizModel.setInPath(sticker.inPath);
            infoStickerBizModel.setInDuration(sticker.inDuration);
            infoStickerBizModel.setOutPath(sticker.outPath);
            infoStickerBizModel.setOutDuration(sticker.outDuration);
            int i = sticker.type;
            if (!((C732860Si9) this.n.getValue()).LJIIL) {
                bubbleItemType = BubbleItemType.DELETE;
            } else {
                bubbleItemType = BubbleItemType.SET_TIME_RANGE;
            }
            C733480Sj9 c733480Sj9AV = c0sz4D0.AV(i, fragmentActivityZ0, c733290SiqLIZ, infoStickerBizModel, packUuid, CollectionsKt__CollectionsJVMKt.listOf(bubbleItemType));
            c733480Sj9AV.LLIIIILZ(sticker.startTime);
            c733480Sj9AV.LLI(sticker.endTime);
            c733480Sj9AV.x = sticker.uiStartTime;
            c733480Sj9AV.y = sticker.uiEndTime;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // X.InterfaceC732920SiF
    public final void Yo0(StickerItemModel model, String packUuid) {
        Pair pair;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zLIZIZ;
        ?? r4;
        boolean zLLIILII;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (C0S4R.LIZ()) {
            pair = TuplesKt.to(Integer.valueOf(F0().LJJIIZI().LIZJ()), Integer.valueOf(F0().LJJIIZI().LIZ()));
        } else {
            C736350Snm.LIZ.getClass();
            pair = TuplesKt.to(Integer.valueOf(C736350Snm.LJIIJJI(null)), Integer.valueOf(C736350Snm.LJII(null)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        C0SZ4 c0sz4D0 = D0();
        FragmentActivity fragmentActivityZ0 = z0();
        int i = model.startTime;
        int i2 = model.endTime;
        int i3 = model.uiStartTime;
        int i4 = model.uiEndTime;
        if (!C3072010x.LIZ() && !model.enableRotate) {
            z = false;
        } else {
            z = true;
        }
        if (!C3072010x.LIZ() && !model.enableMoveHorizontal) {
            z2 = false;
        } else {
            z2 = true;
        }
        float f = model.currentOffsetX;
        float f2 = model.currentOffsetY;
        float fLIZ = (iIntValue - C0SOF.LIZ(40)) / iIntValue;
        float f3 = model.initHeight / iIntValue2;
        if (model.isEnableInteraction && !CreationReviewerExtKt.Z(this.l)) {
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            zLIZIZ = interfaceC738070SqYLJIIIIZZ.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        C733290Siq c733290Siq = new C733290Siq(f, f2, 0.0f, 0.0f, fLIZ, f3, 0.0f, model.rotateAngle, model.scale, 0.0f, 0.8f, 0.0f, 0, i, i2, i3, i4, 0, 0, z3, false, false, false, false, false, false, false, false, z, z2, false, null, null, false, 0L, false, false, zLIZIZ, false, 0, -822732212, 2015);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(model.getId());
        String str = model.uuid;
        if (str != null) {
            infoStickerBizModel.setStickerUuid(str);
            r4 = 1;
            infoStickerBizModel.setDynamicSticker(true);
        } else {
            r4 = 1;
        }
        infoStickerBizModel.setInfoStickerType(5);
        infoStickerBizModel.setBufferSticker(r4);
        CreationData creationData = this.l;
        if (ToolsVideoTemplateMainRatio.LIZ() && creationData != null) {
            zLLIILII = CreationReviewerExtKt.LLIILII(creationData);
        } else {
            zLLIILII = false;
        }
        infoStickerBizModel.setSupportCanvas(zLLIILII);
        BubbleItemType[] bubbleItemTypeArr = new BubbleItemType[2];
        bubbleItemTypeArr[0] = BubbleItemType.EDIT_SUBTITLE;
        bubbleItemTypeArr[r4] = BubbleItemType.DELETE;
        c0sz4D0.AV(5, fragmentActivityZ0, c733290Siq, infoStickerBizModel, packUuid, CollectionsKt__CollectionsKt.listOf((Object[]) bubbleItemTypeArr));
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 ze0(Context context, C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Boolean boolValueOf = null;
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addImageSticker");
            return null;
        }
        TuplesKt.to(Integer.valueOf((int) sticker.LJJLIIIJJI()), Integer.valueOf((int) sticker.LJJIL()));
        float fLJJIL = (sticker.LJJIL() * 1.0f) / sticker.LJJLIIIJJI();
        Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(sticker.LJJJLZIJ()), Integer.valueOf(sticker.LJJIIZI()));
        String path = sticker.L.LIZIZ.getPath();
        float fLJIL = sticker.LJIL();
        float fLJJ = sticker.LJJ();
        C733290Siq c733290Siq = sticker.a;
        Pair<Integer, String> pairS0 = s0(path, fLJIL, fLJJ, c733290Siq.LJ, c733290Siq.LJFF, sticker.j, pair, sticker);
        int iIntValue = pairS0.getFirst().intValue();
        String second = pairS0.getSecond();
        if (second != null) {
            C1379300lt7.LIZIZ(second);
        }
        if (iIntValue < 0 && TextUtils.isEmpty(second)) {
            return null;
        }
        List<BubbleItemType> listO0 = O0(sticker.j, true, true);
        float f = 2;
        float fLJIL2 = sticker.LJIL() - (sticker.LJJLIIIJJI() / f);
        float fLJJ2 = sticker.LJJ() - (sticker.LJJIL() / f);
        C0SZ4 c0sz4D0 = D0();
        float fLJJLIIIJJI = sticker.LJJLIIIJJI();
        float fLJJIL2 = sticker.LJJIL();
        float fLJIL3 = sticker.LJIL();
        float fLJJ3 = sticker.LJJ();
        float fLJJJJLI = sticker.LJJJJLI();
        float f2 = sticker.a.LJIIIIZZ;
        boolean zN0 = N0();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        }
        C733290Siq c733290Siq2 = new C733290Siq(fLJIL3, fLJJ3, fLJIL2, fLJJ2, fLJJLIIIJJI, fLJJIL2, fLJJIL, fLJJJJLI, f2, 0.0f, 0.0f, 0.0f, 0, pair.getFirst().intValue(), pair.getSecond().intValue(), 0, 0, 2, 0, false, false, false, false, false, false, false, zN0, sticker.a.LJJIII, false, false, false, sticker.a.LJJIIZI, null, false, 0L, false, false, C759160TjT.LIZLLL(boolValueOf), false, 0, 1946000896, 2015);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(iIntValue);
        if (second != null) {
            infoStickerBizModel.setStickerUuid(second);
            infoStickerBizModel.setDynamicSticker(jy().getEditor().LJJIFFI(second, sticker.j));
        }
        infoStickerBizModel.setPath(sticker.L.LIZIZ.getPath());
        infoStickerBizModel.setStickerId(sticker.L.LIZIZ.getStickerId());
        infoStickerBizModel.setInfoStickerType(11);
        infoStickerBizModel.setExtra(sticker.L.LIZIZ.getExtra());
        C733480Sj9 c733480Sj9Lc0 = c0sz4D0.lc0(context, c733290Siq2, infoStickerBizModel, listO0, sticker.j);
        c733480Sj9Lc0.i = sticker.i;
        return c733480Sj9Lc0;
    }

    @Override // X.InterfaceC732920SiF
    public final void TZ0(C733480Sj9 infoSticker, int i, int i2) {
        Intrinsics.checkNotNullParameter(infoSticker, "infoSticker");
        infoSticker.LLIIJLIL(i, i2);
    }

    public static InfoStickerBizModel Q0(int i, String str, StickerItemModel stickerItemModel) {
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(i);
        if (str != null) {
            infoStickerBizModel.setStickerUuid(str);
            infoStickerBizModel.setDynamicSticker(stickerItemModel.isDynamicSticker);
        }
        String str2 = stickerItemModel.path;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        infoStickerBizModel.setPath(str2);
        String stickerId = stickerItemModel.stickerId;
        Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
        infoStickerBizModel.setStickerId(stickerId);
        infoStickerBizModel.setInfoStickerType(stickerItemModel.type);
        String str4 = stickerItemModel.extra;
        if (str4 == null) {
            str4 = "";
        }
        infoStickerBizModel.setExtra(str4);
        String str5 = stickerItemModel.extra2;
        if (str5 == null) {
            str5 = "";
        }
        infoStickerBizModel.setExtra2(str5);
        String str6 = stickerItemModel.extra3;
        if (str6 != null) {
            str3 = str6;
        }
        infoStickerBizModel.setExtra3(str3);
        infoStickerBizModel.setPin(stickerItemModel.isPin);
        infoStickerBizModel.setPinAlgorithmFile(stickerItemModel.pinAlgorithmFile);
        infoStickerBizModel.setSubLayer(stickerItemModel.layerWeight);
        infoStickerBizModel.setIconUrl(stickerItemModel.iconUrl);
        infoStickerBizModel.setInPixelTemplate(stickerItemModel.inPixelTemplate);
        return infoStickerBizModel;
    }

    public final float[] E0(int i, String str, String str2) {
        float[] element = {0.0f, 1.0f, 1.0f, 0.0f};
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerEditComponent:getInfoStickerBoundingBox] index: ");
        sb.append(i);
        sb.append(", uuid: ");
        sb.append(str);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (str != null) {
            element = jy().getEditor().LJFF(str, str2);
        }
        Intrinsics.checkNotNullExpressionValue(element, "element");
        return element;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 Fp(C0S1A lyricInfo, StickerMobParams stickerMobParams, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(lyricInfo, "lyricInfo");
        Pair pair = new Pair(-1, jy().getEditor().LJIILL().LJI(lyricInfo, str2));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str3 = (String) pair.getSecond();
        float[] fArrE0 = E0(iIntValue, str3, str2);
        float f = fArrE0[3];
        float f2 = 2;
        float f3 = (fArrE0[0] + fArrE0[2]) / f2;
        float f4 = (fArrE0[1] + f) / f2;
        if (iIntValue < 0 && TextUtils.isEmpty(str3)) {
            return null;
        }
        C0SZ4 c0sz4D0 = D0();
        FragmentActivity fragmentActivityZ0 = z0();
        C733290Siq c733290Siq = new C733290Siq(f3, f4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 2, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -16908292, 2047);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(iIntValue);
        if (str3 != null) {
            infoStickerBizModel.setStickerUuid(str3);
            infoStickerBizModel.setDynamicSticker(true);
        }
        String str4 = lyricInfo.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        infoStickerBizModel.setPath(str4);
        String str5 = lyricInfo.LIZ;
        if (str5 == null) {
            str5 = "";
        }
        infoStickerBizModel.setStickerId(str5);
        infoStickerBizModel.setInfoStickerType(3);
        infoStickerBizModel.setMLyricColor(lyricInfo.LJII);
        infoStickerBizModel.setMLyricInfo(lyricInfo.LJFF);
        infoStickerBizModel.setMLyricFontPath(lyricInfo.LIZLLL);
        infoStickerBizModel.setMLyricFontId(lyricInfo.LJ);
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (str2 == null) {
            str2 = "";
        }
        C733480Sj9 c733480Sj9AV = c0sz4D0.AV(3, fragmentActivityZ0, c733290Siq, infoStickerBizModel, str2, listEmptyList);
        c733480Sj9AV.i = stickerMobParams;
        return c733480Sj9AV;
    }

    public final List<BubbleItemType> O0(String str, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (((C732860Si9) this.n.getValue()).LJIILJJIL && z) {
            arrayList.add(BubbleItemType.PIN);
        }
        if (((C732860Si9) this.n.getValue()).LJIIL && (((!jy().LIZLLL().LJLLILLLL().LIZJ() && !jy().LIZLLL().LJLLILLLL().LIZLLL()) || !jy().LJIIJJI().Ad(str)) && !jy().LJIIJJI().yd(str) && z2)) {
            arrayList.add(BubbleItemType.SET_TIME_RANGE);
        }
        if (!N0() && (arrayList.isEmpty() || ((C732860Si9) this.n.getValue()).LJIILIIL)) {
            arrayList.add(BubbleItemType.DELETE);
        }
        return arrayList;
    }

    @Override // X.InterfaceC732920SiF
    public final List Jt(float f, String str, List utterance) {
        Float fValueOf;
        int endTime;
        String str2;
        Intrinsics.checkNotNullParameter(utterance, "utterance");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Float fValueOf2 = Float.valueOf(1.0f);
        if (f < 0.0f) {
            fValueOf = Float.valueOf(((EditInfoStickerConfigure) this.i.getValue()).LJIJI);
        } else {
            fValueOf = Float.valueOf(f);
        }
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<String, StickerItemModel> concurrentHashMap = C716340Rwb.LIZIZ;
        ArrayList arrayList2 = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, StickerItemModel>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getValue());
        }
        CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        List listLIZJ = jy().getEditor().LJIILL().LIZJ(str, utterance);
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        int duration = jy().LJIIJJI().getDuration();
        int i = 0;
        for (Object obj : utterance) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            UtteranceWithWords utteranceWithWords = (UtteranceWithWords) obj;
            String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZJ, i);
            if (str3 != null && str3.length() != 0) {
                utteranceWithWords.setStickerUUID(str3);
                int startTime = utteranceWithWords.getStartTime();
                if (utteranceWithWords.getEndTime() > duration) {
                    endTime = duration;
                } else {
                    endTime = utteranceWithWords.getEndTime();
                }
                StickerItemModel stickerItemModelI0 = I0(str3, startTime, endTime, utteranceWithWords.getInitWidth(), utteranceWithWords.getInitHeight(), utteranceWithWords.getText(), fValueOf2.floatValue(), fValueOf.floatValue(), str);
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                Yo0(stickerItemModelI0, str2);
                C716340Rwb.LIZIZ.put(str3, stickerItemModelI0);
                arrayList.add(stickerItemModelI0);
            }
            i = i2;
        }
        jy().getEditor().LJIILL().LJII(str, arrayList);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost:");
        sb.append(jCurrentTimeMillis2);
        c743850Szs.LJIILIIL("measureTimeMillis", "subtitle_add", StringBuilderCache.release(sb));
        return arrayList;
    }

    @Override // X.InterfaceC732920SiF
    public final void Kd0(C733480Sj9 sticker, float f, float f2, String str) {
        InfoStickerModel infoStickerModelLJIIIIZZ;
        List<StickerItemModel> list;
        Object next;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C732820Si5.LIZJ(sticker) && (infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(str)) != null && (list = infoStickerModelLJIIIIZZ.stickers) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    StickerItemModel stickerItemModel = (StickerItemModel) next;
                    if (stickerItemModel.getId() == sticker.L.LIZIZ.getIndex() || Intrinsics.areEqual(stickerItemModel.uuid, sticker.L.LIZIZ.getStickerUuid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            StickerItemModel stickerItemModel2 = (StickerItemModel) next;
            if (stickerItemModel2 != null) {
                stickerItemModel2.currentOffsetX = f;
                stickerItemModel2.currentOffsetY = f2;
            }
        }
    }

    @Override // X.InterfaceC732920SiF
    public final void Ai(int i, int i2, String stickerId, String str) {
        String str2;
        Object next;
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC732660Shp interfaceC732660ShpB0 = B0();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        List<BaseSticker> listLJJIIJZLJL = interfaceC732660ShpB0.M6(str2).LJJIIJZLJL(5);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733090SiW) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        loop1: while (true) {
            if (it.hasNext()) {
                next = it.next();
                List<C0SFO> list = ((C733090SiW) next).W;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((C0SFO) it2.next()).LIZIZ.getStickerUuid(), stickerId)) {
                            break loop1;
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        C733090SiW c733090SiW = (C733090SiW) next;
        if (c733090SiW != null) {
            jy().getEditor().LJJZ(str, stickerId);
            c733090SiW.LLIIZ(i, stickerId);
            c733090SiW.LLIILZL(i2, stickerId);
            jy().getEditor().LJJIJIIJI(i, i2, stickerId, str);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C743850Szs.LIZJ.LJIILIIL("measureTimeMillis", "subtitle_clip", "cost:" + jCurrentTimeMillis2);
    }

    @Override // X.InterfaceC732920SiF
    public final void Vc0(boolean z, String str, float f, float f2) {
        String str2;
        List<StickerItemModel> list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfoStickerModel infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(str);
        if (infoStickerModelLJIIIIZZ != null && (list = infoStickerModelLJIIIIZZ.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((StickerItemModel) obj).isSubtitle()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                stickerItemModel.currentOffsetX = f;
                stickerItemModel.currentOffsetY = f2;
                arrayList2.add(stickerItemModel.uuid);
            }
            jy().getEditor().LLFFF(arrayList2, Float.valueOf(f), Float.valueOf(f2), str, z);
        }
        InterfaceC732660Shp interfaceC732660ShpB0 = B0();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        List<BaseSticker> listLJJIIJZLJL = interfaceC732660ShpB0.M6(str2).LJJIIJZLJL(5);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listLJJIIJZLJL) {
            if (obj2 instanceof C733090SiW) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            VEStickerRender<C733480Sj9> vEStickerRender = ((C733480Sj9) it2.next()).f2231O;
            if (vEStickerRender instanceof C734920SlT) {
                Intrinsics.checkNotNull(vEStickerRender, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.info.BufferInfoStickerRender");
                C734920SlT c734920SlT = (C734920SlT) vEStickerRender;
                c734920SlT.LJIIIZ = f;
                c734920SlT.LJIIJ = f2;
                c734920SlT.LJII.LJIIJJI(f, f2);
            }
        }
        jy().getEditor().LJJJJZ(str);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C743850Szs.LIZJ.LJIILIIL("measureTimeMillis", "subtitle_move", "cost:" + jCurrentTimeMillis2);
    }

    @Override // X.InterfaceC732920SiF
    public final void TK(int i, int i2, String str, String uuid, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        jy().getEditor().LJJJJIZL(i, i2, str, uuid, str2);
    }

    @Override // X.InterfaceC732920SiF
    public final StickerItemModel RV0(String str, UtteranceWithWords word, float f, float f2, C0S4N style) {
        Float fValueOf;
        String str2 = str;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(style, "style");
        if (f2 >= 0.0f && f2 != 0.5f) {
            fValueOf = Float.valueOf(f2);
        } else {
            fValueOf = Float.valueOf(((EditInfoStickerConfigure) this.i.getValue()).LJIJI);
        }
        String strLJJLIIJ = jy().getEditor().LJJLIIJ(str2, word, style, fValueOf.floatValue());
        if (strLJJLIIJ == null) {
            return null;
        }
        StickerItemModel stickerItemModelI0 = I0(strLJJLIIJ, word.getStartTime(), word.getEndTime(), word.getInitWidth(), word.getInitHeight(), word.getText(), f, fValueOf.floatValue(), str2);
        if (str2 == null) {
            str2 = "";
        }
        Yo0(stickerItemModelI0, str2);
        C716340Rwb.LIZIZ.put(strLJJLIIJ, stickerItemModelI0);
        return stickerItemModelI0;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 D30(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        String[] strArr;
        int iLJIIJJI;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addMagnifierSticker");
            return null;
        }
        String unzipPath = effect.getUnzipPath();
        String effectId = effect.getEffectId();
        if (TextUtils.isEmpty(str)) {
            strArr = null;
        } else {
            Intrinsics.checkNotNull(str);
            strArr = new String[]{str};
        }
        Pair pairX0 = x0(this, unzipPath, effectId, strArr, null, curPackUuid, null, null, null, 232);
        int iIntValue = ((Number) pairX0.getFirst()).intValue();
        String str2 = (String) pairX0.getSecond();
        float[] fArrE0 = E0(iIntValue, str2, curPackUuid);
        float f = fArrE0[2] - fArrE0[0];
        if (f < 0.1f) {
            f = 0.4388889f;
        }
        if (C0S4R.LIZ()) {
            iLJIIJJI = F0().LJJIIZI().LIZJ();
        } else {
            C736350Snm.LIZ.getClass();
            iLJIIJJI = C736350Snm.LJIIJJI(null);
        }
        float fLJIIIZ = (C706770RhA.LJIIIZ(context) / iLJIIJJI) / f;
        if (iIntValue < 0 && TextUtils.isEmpty(str2)) {
            return null;
        }
        C1379300lt7.LIZIZ(effect.getEffectId());
        return t0(context, str, iIntValue, str2, effect, new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fLJIIIZ, 0.0f, 0.0f, 0, 0, 0, 0, 0, 2, 0, false, false, false, false, false, false, false, N0(), false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -67240449, 2047), stickerMobParams, "");
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 W00(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        String str2;
        String[] strArr;
        boolean z;
        int iIntValue;
        int iIntValue2;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Boolean boolValueOf = null;
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addInfoSticker");
            return null;
        }
        Pair<Integer, Integer> pairPN = PN();
        int iP0 = P0(pairPN);
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!C739490Ssq.LIZIZ(effect)), new C0SZE());
        C0SZD c0szd = C0SZD.LIZ;
        if (objLIZ == null) {
            objLIZ = c0szd;
        }
        C0SZF c0szf = (C0SZF) objLIZ;
        UrlModel iconUrl = effect.getIconUrl();
        if (iconUrl != null && (url_list = iconUrl.getUrl_list()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0);
        } else {
            str2 = null;
        }
        String unzipPath = effect.getUnzipPath();
        String effectId = effect.getEffectId();
        if (TextUtils.isEmpty(str)) {
            strArr = null;
        } else {
            Intrinsics.checkNotNull(str);
            strArr = new String[]{str};
        }
        Pair pairX0 = x0(this, unzipPath, effectId, strArr, c0szf, curPackUuid, pairPN, str2, null, 128);
        int iIntValue3 = ((Number) pairX0.getFirst()).intValue();
        String str3 = (String) pairX0.getSecond();
        if (iIntValue3 < 0 && TextUtils.isEmpty(str3)) {
            return null;
        }
        C1379300lt7.LIZIZ(effect.getEffectId());
        String strLIZ = C739500Ssr.LIZ(str, effect.getDesigner_nickname());
        if (strLIZ == null) {
            strLIZ = C739500Ssr.LIZ(str, null);
        }
        boolean zLJFF = jy().LIZLLL().LJZ().LJFF();
        if (!StickerItemModelExtensionKt.LIZ(stickerMobParams)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = A0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        }
        boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
        if (pairPN != null) {
            iIntValue = pairPN.getFirst().intValue();
            iIntValue2 = pairPN.getSecond().intValue();
        } else {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        C733480Sj9 c733480Sj9T0 = t0(context, str, iIntValue3, str3, effect, new C733290Siq(0.5f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0, iIntValue, iIntValue2, 0, 0, 2, 0, false, false, false, false, false, false, false, zLJFF, z2, false, false, false, strLIZ, null, false, 0L, false, false, zLIZLLL, false, 0, 1945998972, 2015), stickerMobParams, curPackUuid);
        c0szf.LIZ(c733480Sj9T0);
        c733480Sj9T0.D = iP0;
        return c733480Sj9T0;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 pG0(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        String[] strArr;
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addInfoSticker");
            return null;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!C739490Ssq.LIZIZ(effect)), new C0SZE());
        C0SZD c0szd = C0SZD.LIZ;
        if (objLIZ == null) {
            objLIZ = c0szd;
        }
        C0SZF c0szf = (C0SZF) objLIZ;
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(effect.getIconUrl().getUrl_list(), 0);
        String unzipPath = effect.getUnzipPath();
        String effectId = effect.getEffectId();
        if (TextUtils.isEmpty(str)) {
            strArr = null;
        } else {
            Intrinsics.checkNotNull(str);
            strArr = new String[]{str};
        }
        Pair pairX0 = x0(this, unzipPath, effectId, strArr, c0szf, curPackUuid, null, str2, null, BalanceExecutionNormalLow.ID);
        int iIntValue = ((Number) pairX0.getFirst()).intValue();
        String str3 = (String) pairX0.getSecond();
        if (iIntValue < 0 && TextUtils.isEmpty(str3)) {
            return null;
        }
        C1379300lt7.LIZIZ(effect.getEffectId());
        String strLIZ = C739500Ssr.LIZ(str, effect.getDesigner_nickname());
        boolean zN0 = N0();
        if (!StickerItemModelExtensionKt.LIZ(stickerMobParams)) {
            z = true;
        } else {
            z = false;
        }
        C733480Sj9 c733480Sj9T0 = t0(context, str, iIntValue, str3, effect, new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 2, 0, false, false, false, false, false, false, false, zN0, !z, false, false, false, strLIZ, null, false, 0L, false, false, false, false, 0, 1946025983, 2047), stickerMobParams, curPackUuid);
        c0szf.LIZ(c733480Sj9T0);
        return c733480Sj9T0;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 po(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        String str2;
        String[] strArr;
        int iLJIIJJI;
        int iIntValue;
        int iIntValue2;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Boolean boolValueOf = null;
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addMagnifierSticker");
            return null;
        }
        Pair<Integer, Integer> pairPN = PN();
        int iP0 = P0(pairPN);
        UrlModel iconUrl = effect.getIconUrl();
        if (iconUrl != null && (url_list = iconUrl.getUrl_list()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0);
        } else {
            str2 = null;
        }
        String unzipPath = effect.getUnzipPath();
        String effectId = effect.getEffectId();
        if (TextUtils.isEmpty(str)) {
            strArr = null;
        } else {
            Intrinsics.checkNotNull(str);
            strArr = new String[]{str};
        }
        Pair pairX0 = x0(this, unzipPath, effectId, strArr, null, curPackUuid, pairPN, str2, null, 136);
        int iIntValue3 = ((Number) pairX0.getFirst()).intValue();
        String str3 = (String) pairX0.getSecond();
        float[] fArrE0 = E0(iIntValue3, str3, curPackUuid);
        float f = fArrE0[2] - fArrE0[0];
        if (C0S4R.LIZ()) {
            iLJIIJJI = F0().LJJIIZI().LIZJ();
        } else {
            C736350Snm.LIZ.getClass();
            iLJIIJJI = C736350Snm.LJIIJJI(null);
        }
        float fLJIIIZ = (C706770RhA.LJIIIZ(context) / iLJIIJJI) / f;
        if (iIntValue3 < 0 && TextUtils.isEmpty(str3)) {
            return null;
        }
        C1379300lt7.LIZIZ(effect.getEffectId());
        boolean zN0 = N0();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = A0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        }
        boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
        if (pairPN != null) {
            iIntValue = pairPN.getFirst().intValue();
            iIntValue2 = pairPN.getSecond().intValue();
        } else {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        C733480Sj9 c733480Sj9T0 = t0(context, str, iIntValue3, str3, effect, new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fLJIIIZ, 0.0f, 0.0f, 0, iIntValue, iIntValue2, 0, 0, 2, 0, false, false, false, false, false, false, false, zN0, false, false, false, false, null, null, false, 0L, false, false, zLIZLLL, false, 0, -67265025, 2015), stickerMobParams, "");
        c733480Sj9T0.D = iP0;
        return c733480Sj9T0;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 HZ0(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid, C733480Sj9 sticker) {
        String str2;
        boolean z;
        Boolean boolValueOf;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        String[] strArr = null;
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addInfoSticker");
            return null;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!C739490Ssq.LIZIZ(effect)), new C0SZE());
        C0SZD c0szd = C0SZD.LIZ;
        if (objLIZ == null) {
            objLIZ = c0szd;
        }
        C0SZF c0szf = (C0SZF) objLIZ;
        UrlModel iconUrl = effect.getIconUrl();
        if (iconUrl != null && (url_list = iconUrl.getUrl_list()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0);
        } else {
            str2 = null;
        }
        String unzipPath = effect.getUnzipPath();
        String effectId = effect.getEffectId();
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            strArr = new String[]{str};
        }
        Pair pairX0 = x0(this, unzipPath, effectId, strArr, c0szf, curPackUuid, null, str2, sticker, 32);
        int iIntValue = ((Number) pairX0.getFirst()).intValue();
        String str3 = (String) pairX0.getSecond();
        if (iIntValue < 0 && TextUtils.isEmpty(str3)) {
            return null;
        }
        C1379300lt7.LIZIZ(effect.getEffectId());
        String strLIZ = C739500Ssr.LIZ(str, effect.getDesigner_nickname());
        if (strLIZ == null) {
            strLIZ = C739500Ssr.LIZ(str, null);
        }
        boolean zLJFF = jy().LIZLLL().LJZ().LJFF();
        if (!StickerItemModelExtensionKt.LIZ(stickerMobParams)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        float fLJIL = sticker.LJIL();
        float fLJJ = sticker.LJJ();
        float fLJJJJLI = sticker.LJJJJLI();
        float alpha = ((VEStickerRender) sticker.LJJJJJL()).getAlpha();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = A0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        C733480Sj9 c733480Sj9T0 = t0(context, str, iIntValue, str3, effect, new C733290Siq(fLJIL, fLJJ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fLJJJJLI, 0.0f, 0.0f, 0.0f, alpha, 0, 0, 0, 0, 0, 2, 0, false, false, false, false, false, false, false, zLJFF, z2, false, false, false, strLIZ, null, false, 0L, false, false, C759160TjT.LIZLLL(boolValueOf), false, 0, 1946023804, 2015), stickerMobParams, curPackUuid);
        c733480Sj9T0.LLIIIILZ(sticker.LJJJLZIJ());
        c733480Sj9T0.LLI(sticker.LJJIIZI());
        c0szf.LIZ(c733480Sj9T0);
        return c733480Sj9T0;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 aD0(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid, C733480Sj9 sticker) {
        String str2;
        String[] strArr;
        int iLJIIJJI;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Boolean boolValueOf = null;
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addMagnifierSticker");
            return null;
        }
        UrlModel iconUrl = effect.getIconUrl();
        if (iconUrl != null && (url_list = iconUrl.getUrl_list()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0);
        } else {
            str2 = null;
        }
        String unzipPath = effect.getUnzipPath();
        String effectId = effect.getEffectId();
        if (TextUtils.isEmpty(str)) {
            strArr = null;
        } else {
            Intrinsics.checkNotNull(str);
            strArr = new String[]{str};
        }
        Pair pairX0 = x0(this, unzipPath, effectId, strArr, null, curPackUuid, null, str2, sticker, 40);
        int iIntValue = ((Number) pairX0.getFirst()).intValue();
        String str3 = (String) pairX0.getSecond();
        float[] fArrE0 = E0(iIntValue, str3, curPackUuid);
        float f = fArrE0[2] - fArrE0[0];
        if (C0S4R.LIZ()) {
            iLJIIJJI = F0().LJJIIZI().LIZJ();
        } else {
            C736350Snm.LIZ.getClass();
            iLJIIJJI = C736350Snm.LJIIJJI(null);
        }
        float fLJIIIZ = (C706770RhA.LJIIIZ(context) / iLJIIJJI) / f;
        if (iIntValue < 0 && TextUtils.isEmpty(str3)) {
            return null;
        }
        C1379300lt7.LIZIZ(effect.getEffectId());
        boolean zN0 = N0();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = A0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        }
        return t0(context, str, iIntValue, str3, effect, new C733290Siq(sticker.LJIL(), sticker.LJJ(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, sticker.LJJJJLI(), sticker.LJJJJZI(), fLJIIIZ, 0.0f, ((VEStickerRender) sticker.LJJJJJL()).getAlpha(), 0, 0, 0, 0, 0, 2, 0, false, false, false, false, false, false, false, zN0, false, false, false, false, null, null, false, 0L, false, false, C759160TjT.LIZLLL(boolValueOf), false, 0, -67242884, 2015), stickerMobParams, "");
    }

    public final Pair<Integer, String> s0(String str, float f, float f2, float f3, float f4, String str2, Pair<Integer, Integer> pair, C733480Sj9 c733480Sj9) {
        float f5;
        float fLJJJJZI;
        Pair<Integer, Integer> pair2 = pair;
        if (c733480Sj9 != null) {
            pair2 = TuplesKt.to(Integer.valueOf(c733480Sj9.LJJJLZIJ()), Integer.valueOf(c733480Sj9.LJJIIZI()));
        } else if (pair2 == null) {
            pair2 = null;
        }
        InterfaceC732900SiD editor = jy().getEditor();
        if (c733480Sj9 != null) {
            f5 = -c733480Sj9.LJJJJLI();
        } else {
            f5 = 0.0f;
        }
        if (c733480Sj9 != null) {
            fLJJJJZI = c733480Sj9.LJJJJZI();
        } else {
            fLJJJJZI = 1.0f;
        }
        return new Pair<>(-1, editor.LJLJLJ(str, f, f2, f3, f4, f5, fLJJJJZI, str2, pair2));
    }

    public final C733480Sj9 t0(FragmentActivity fragmentActivity, String str, int i, String str2, Effect effect, C733290Siq c733290Siq, StickerMobParams stickerMobParams, String str3) {
        List<BubbleItemType> listO0 = O0(str2, true, true);
        String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(effect.getIconUrl().getUrl_list(), 0);
        C0SZ4 c0sz4D0 = D0();
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(i);
        infoStickerBizModel.setIconUrl(str4);
        if (str2 != null) {
            infoStickerBizModel.setStickerUuid(str2);
            infoStickerBizModel.setDynamicSticker(jy().getEditor().LJJIFFI(str2, str3));
        }
        infoStickerBizModel.setPath(effect.getUnzipPath());
        infoStickerBizModel.setStickerId(effect.getEffectId());
        infoStickerBizModel.setInfoStickerType(0);
        if (str == null) {
            str = "";
        }
        infoStickerBizModel.setExtra(str);
        C733480Sj9 c733480Sj9AV = c0sz4D0.AV(0, fragmentActivity, c733290Siq, infoStickerBizModel, str3, listO0);
        c733480Sj9AV.i = stickerMobParams;
        return c733480Sj9AV;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 eX(Context context, String stickerId, String path, int i, int i2, StickerMobParams stickerMobParams, String curPackUuid, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Boolean boolValueOf = null;
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addImageSticker");
            return null;
        }
        float[] fArrLIZ = C1AR2.LIZ(i, i2);
        VESize vESizeLJJIIJ = jy().getEditor().LJJIIJ(curPackUuid);
        float f = fArrLIZ[0] / vESizeLJJIIJ.width;
        float f2 = fArrLIZ[1] / vESizeLJJIIJ.height;
        float f3 = 2;
        float f4 = (1.0f - f) / f3;
        float f5 = (1.0f - f2) / f3;
        float f6 = (i2 * 1.0f) / i;
        Pair<Integer, String> pairS0 = s0(path, 0.5f, 0.5f, f, f2, curPackUuid, null, null);
        int iIntValue = pairS0.getFirst().intValue();
        String second = pairS0.getSecond();
        C1379300lt7.LIZIZ(stickerId);
        if (iIntValue < 0 && TextUtils.isEmpty(second)) {
            return null;
        }
        List<BubbleItemType> listO0 = O0(curPackUuid, true, true);
        C0SZ4 c0sz4D0 = D0();
        boolean zN0 = N0();
        if (stickerMobParams != null) {
            boolValueOf = Boolean.valueOf(stickerMobParams.isIMSticker());
        }
        boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
        String str3 = "";
        if (!zLIZLLL) {
            str2 = "";
        } else {
            str2 = str;
        }
        C733290Siq c733290Siq = new C733290Siq(0.0f, 0.0f, f4, f5, f, f2, f6, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 2, 0, false, false, false, false, false, false, false, zN0, false, false, false, false, str2, null, false, 0L, false, false, false, false, 0, 2080243587, 2047);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(iIntValue);
        if (second != null) {
            infoStickerBizModel.setStickerUuid(second);
            infoStickerBizModel.setDynamicSticker(jy().getEditor().LJJIFFI(second, curPackUuid));
        }
        infoStickerBizModel.setPath(path);
        infoStickerBizModel.setStickerId(stickerId);
        infoStickerBizModel.setInfoStickerType(11);
        if (str != null) {
            str3 = str;
        }
        infoStickerBizModel.setExtra(str3);
        C733480Sj9 c733480Sj9Lc0 = c0sz4D0.lc0(context, c733290Siq, infoStickerBizModel, listO0, curPackUuid);
        c733480Sj9Lc0.i = stickerMobParams;
        return c733480Sj9Lc0;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 GT(Context context, String stickerId, String path, int i, int i2, StickerMobParams stickerMobParams, String curPackUuid, String str) {
        Boolean boolValueOf;
        BaseSticker baseStickerF9;
        Boolean boolValueOf2;
        Pair<Integer, Integer> pairPN;
        float fLJIL;
        float fLJJ;
        float fLJIL2;
        float fLJJ2;
        float fLJJJJLI;
        float fLJJJJZI;
        Boolean boolValueOf3;
        String str2;
        int iIntValue;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Boolean boolValueOf4 = null;
        if (!F0().LJIILL()) {
            C0SXE.LIZ(null, "InfoStickerEditComponent#addImageSticker");
            return null;
        }
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ3 = A0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ3 != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ3.LIZIZ());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf) && (interfaceC738070SqYLJIIIIZZ2 = A0().jy().LJIIIIZZ()) != null && (baseStickerF9 = interfaceC738070SqYLJIIIIZZ2.F9()) != null && (baseStickerF9 instanceof C733480Sj9)) {
            iw((C733480Sj9) baseStickerF9);
        } else {
            baseStickerF9 = null;
        }
        float[] fArrLIZ = C1AR2.LIZ(i, i2);
        VESize vESizeLJJIIJ = jy().getEditor().LJJIIJ(curPackUuid);
        int iIntValue2 = 0;
        float f = fArrLIZ[0] / vESizeLJJIIJ.width;
        float f2 = fArrLIZ[1] / vESizeLJJIIJ.height;
        float f3 = 2;
        float fLJIL3 = (1.0f - f) / f3;
        float fLJJ3 = (1.0f - f2) / f3;
        float f4 = (i2 * 1.0f) / i;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ4 = jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ4 != null) {
            boolValueOf2 = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ4.LIZIZ());
        } else {
            boolValueOf2 = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf2) && ((interfaceC738070SqYLJIIIIZZ = jy().LJIIIIZZ()) == null || interfaceC738070SqYLJIIIIZZ.F9() == null)) {
            pairPN = PN();
        } else {
            pairPN = null;
        }
        int iP0 = P0(pairPN);
        C733480Sj9 c733480Sj9 = (C733480Sj9) baseStickerF9;
        if (c733480Sj9 != null) {
            fLJIL = c733480Sj9.LJIL();
            fLJJ = c733480Sj9.LJJ();
        } else {
            fLJIL = 0.5f;
            fLJJ = 0.5f;
        }
        Pair<Integer, String> pairS0 = s0(path, fLJIL, fLJJ, f, f2, curPackUuid, pairPN, c733480Sj9);
        int iIntValue3 = pairS0.getFirst().intValue();
        String second = pairS0.getSecond();
        C1379300lt7.LIZIZ(stickerId);
        if (iIntValue3 < 0 && TextUtils.isEmpty(second)) {
            return null;
        }
        List<BubbleItemType> listO0 = O0(curPackUuid, true, true);
        if (baseStickerF9 != null) {
            Intrinsics.checkNotNull(baseStickerF9);
            fLJIL3 = c733480Sj9.LJIL() - (f / f3);
        }
        if (baseStickerF9 != null) {
            Intrinsics.checkNotNull(baseStickerF9);
            fLJJ3 = c733480Sj9.LJJ() - (f2 / f3);
        }
        C0SZ4 c0sz4D0 = D0();
        if (c733480Sj9 != null) {
            fLJIL2 = c733480Sj9.LJIL();
            fLJJ2 = c733480Sj9.LJJ();
            fLJJJJLI = c733480Sj9.LJJJJLI();
        } else {
            fLJIL2 = 0.5f;
            fLJJ2 = 0.5f;
            fLJJJJLI = 0.0f;
        }
        if (c733480Sj9 != null) {
            fLJJJJZI = c733480Sj9.LJJJJZI();
        } else {
            fLJJJJZI = 1.0f;
        }
        boolean zN0 = N0();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ5 = jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ5 != null) {
            boolValueOf3 = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ5.LIZIZ());
        } else {
            boolValueOf3 = null;
        }
        boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf3);
        if (stickerMobParams != null) {
            boolValueOf4 = Boolean.valueOf(stickerMobParams.isIMSticker());
        }
        String str3 = "";
        if (!C759160TjT.LIZLLL(boolValueOf4)) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (pairPN != null) {
            iIntValue = pairPN.getFirst().intValue();
            iIntValue2 = pairPN.getSecond().intValue();
        } else {
            iIntValue = 0;
        }
        C733290Siq c733290Siq = new C733290Siq(fLJIL2, fLJJ2, fLJIL3, fLJJ3, f, f2, f4, fLJJJJLI, fLJJJJZI, 0.0f, 0.0f, 0.0f, 0, iIntValue, iIntValue2, 0, 0, 2, 0, false, false, false, false, false, false, false, zN0, false, false, false, false, str2, null, false, 0L, false, false, zLIZLLL, false, 0, 2080218624, 2015);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(iIntValue3);
        if (second != null) {
            infoStickerBizModel.setStickerUuid(second);
            infoStickerBizModel.setDynamicSticker(jy().getEditor().LJJIFFI(second, curPackUuid));
        }
        infoStickerBizModel.setPath(path);
        infoStickerBizModel.setStickerId(stickerId);
        infoStickerBizModel.setInfoStickerType(11);
        if (str != null) {
            str3 = str;
        }
        infoStickerBizModel.setExtra(str3);
        C733480Sj9 c733480Sj9Lc0 = c0sz4D0.lc0(context, c733290Siq, infoStickerBizModel, listO0, curPackUuid);
        c733480Sj9Lc0.i = stickerMobParams;
        c733480Sj9Lc0.D = iP0;
        return c733480Sj9Lc0;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x026c  */
    @Override // X.InterfaceC732920SiF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C733480Sj9 iu0(android.content.Context r64, java.lang.String r65, java.lang.String r66, int r67, int r68, com.ss.android.ugc.aweme.editSticker.model.StickerMobParams r69, java.lang.String r70, java.lang.String r71) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditComponent.iu0(android.content.Context, java.lang.String, java.lang.String, int, int, com.ss.android.ugc.aweme.editSticker.model.StickerMobParams, java.lang.String, java.lang.String):X.0Sj9");
    }

    public final StickerItemModel I0(String str, int i, int i2, int i3, int i4, String str2, float f, float f2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerEditComponent:initSubtitleData] index: ");
        sb.append(-1);
        sb.append(" uuid: ");
        sb.append(str);
        sb.append(" scale: ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        try {
            StickerItemModel stickerItemModel = new StickerItemModel("", str2, "subtitle", C718750S1e.LIZ(), false, jy().getEditor().LJJLI(i, str3), jy().getEditor().LJJLI(i2, str3), 5);
            stickerItemModel.uiStartTime = i;
            stickerItemModel.uiEndTime = i2;
            stickerItemModel.currentOffsetX = 0.5f;
            stickerItemModel.currentOffsetY = f2;
            stickerItemModel.scale = f;
            stickerItemModel.setId(-1);
            stickerItemModel.uuid = str;
            stickerItemModel.initWidth = i3;
            stickerItemModel.initHeight = i4;
            return stickerItemModel;
        } catch (VEException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.inf7.inf139", "insub2d", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add subtitle info sticker failed: ");
            sb2.append(-1);
            interfaceC699930RQuLJFF.LIZ(new RuntimeException(StringBuilderCache.release(sb2), e));
            return new StickerItemModel();
        }
    }

    public static Pair x0(InfoStickerEditComponent infoStickerEditComponent, String str, String str2, String[] strArr, C0SZF c0szf, String str3, Pair pair, String str4, C733480Sj9 c733480Sj9, int i) {
        float f;
        C0SZE c0sze;
        String str5 = str4;
        Pair pair2 = pair;
        if ((i & 8) != 0) {
            c0szf = C0SZD.LIZ;
        }
        C733480Sj9 c733480Sj92 = null;
        if ((i & 32) != 0) {
            pair2 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) == 0) {
            c733480Sj92 = c733480Sj9;
        }
        infoStickerEditComponent.getClass();
        if ((c0szf instanceof C0SZE) && (c0sze = (C0SZE) c0szf) != null) {
            f = c0sze.LIZ;
        } else {
            f = 1.0f;
        }
        return new Pair(-1, infoStickerEditComponent.jy().getEditor().LJJJJLL(str, str2, strArr, f, str3, pair2, str5, c733480Sj92));
    }
}
