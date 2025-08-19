package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic;

import X.AbstractC431950Gpy;
import X.C0T61;
import X.C0TSE;
import X.C1374550llS;
import X.C1379050lsi;
import X.C1379300lt7;
import X.C1379310lt8;
import X.C1379790ltu;
import X.C1379810ltw;
import X.C1379820ltx;
import X.C1380040luJ;
import X.C1380090luO;
import X.C1380100luP;
import X.C1380200luZ;
import X.C1380230luc;
import X.C1380810lvY;
import X.C1898770zOy;
import X.C1GAI;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C23659098s;
import X.C418520GMl;
import X.C420420GTt;
import X.C430240GnD;
import X.C432300GqX;
import X.C567970M9g;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C738790Sri;
import X.C739390Ssg;
import X.C739500Ssr;
import X.C759160TjT;
import X.InterfaceC1379040lsh;
import X.InterfaceC1379290lt6;
import X.InterfaceC1379400ltH;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379840ltz;
import X.InterfaceC1379850lu0;
import X.InterfaceC1379980luD;
import X.InterfaceC1379990luE;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429180GlV;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC738070SqY;
import X.InterfaceC739180SsL;
import X.InterfaceC741680SwN;
import X.InterfaceC765020Tsv;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS132S0300000_29;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.infoSticker.CustomStickerUtils;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerRepository;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.property.EditorStickerPannelAccessIMSticker;
import com.ss.android.ugc.aweme.property.EnableEditorRecentlyUsedStickersFilter;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniInfoStickerTypeHelperKt;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$chooseFunctionSticker$1;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS44S0310000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class StickerPanelLogicComponent extends LogicComponent<InterfaceC1379980luD> implements InterfaceC1379980luD, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final C680160QfL f;
    public final Lazy g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final MutableLiveData<ArrayList<InfoStickerItem>> j;
    public InterfaceC741680SwN k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f13481m;
    public final StickerPanelLogicComponent n;
    public final String o;

    @Override // X.InterfaceC1379980luD
    public final void cE() {
        this.l = null;
    }

    @Override // X.InterfaceC1379980luD
    public final MutableLiveData KR0() {
        return this.j;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.n;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, p[4]);
    }

    @Override // X.InterfaceC1379980luD
    public final void ov0() {
        if (!this.f13481m.isDisposed()) {
            this.f13481m.dispose();
        }
    }

    public final InterfaceC1379290lt6 t0() {
        return (InterfaceC1379290lt6) this.b.getValue(this, p[0]);
    }

    public final InterfaceC1379990luE u0() {
        return (InterfaceC1379990luE) this.c.getValue(this, p[1]);
    }

    public final EditStickerAdaptApi z0() {
        return (EditStickerAdaptApi) this.d.getValue(this, p[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerPanelLogicComponent.class, "dataApi", "getDataApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/logic/StickerPanelDataApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerPanelLogicComponent.class, "mobApi", "getMobApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/logic/StickerPanelMobApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StickerPanelLogicComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StickerPanelLogicComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StickerPanelLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StickerPanelLogicComponent.class, "configApi", "getConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final StickerMobParams s0() {
        StickerMobParams.Companion.getClass();
        StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(false);
        String creationId = getCreationData().getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        stickerMobParamsLIZ.setCreationId(creationId);
        String shootWay = getCreationData().getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        stickerMobParamsLIZ.setShootWay(str);
        stickerMobParamsLIZ.setContentType(CreationReviewerExtKt.LJJIL(getCreationData()));
        stickerMobParamsLIZ.setContentSource(CreationReviewerExtKt.LJJIJLIJ(getCreationData()));
        stickerMobParamsLIZ.setMultiContent(CreationReviewerExtKt.LJJLIIIJJIZ(getCreationData()));
        return stickerMobParamsLIZ;
    }

    @Override // X.InterfaceC1379980luD
    public final void Sx(InterfaceC741680SwN interfaceC741680SwN) {
        this.k = interfaceC741680SwN;
    }

    @Override // X.InterfaceC1379980luD
    public final boolean l4(InfoStickerEffect effect) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Effect effectLIZ = C1379790ltu.LIZ(effect);
        CreationData creationData = getCreationData();
        InterfaceC729650Scy interfaceC729650Scy = (InterfaceC729650Scy) this.i.getValue(this, p[5]);
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = z0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        return InfiniInfoStickerTypeHelperKt.LIZ(effectLIZ, creationData, interfaceC729650Scy, C759160TjT.LIZLLL(boolValueOf));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r3
      0x002e: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:10:0x0024, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1379980luD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1379260lt3 pe0(X.C1379050lsi r6) {
        /*
            r5 = this;
            X.0lt6 r0 = r5.t0()
            X.0ltW r0 = r0.getDataProvider()
            boolean r0 = r0.LIZJ()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "dy_edit_sticker"
            java.lang.Object r4 = X.C23659098s.LIZ(r1, r0)
            if (r4 != 0) goto L1a
            java.lang.String r4 = "dy_edit_video_sticker"
        L1a:
            java.lang.String r4 = (java.lang.String) r4
            if (r6 == 0) goto L22
            java.lang.String r3 = r6.LIZJ
            if (r3 != 0) goto L2e
        L22:
            java.lang.String r3 = ""
            if (r6 != 0) goto L2e
            r1 = 0
        L28:
            X.0lt3 r0 = new X.0lt3
            r0.<init>(r4, r3, r1)
            return r0
        L2e:
            long r1 = r6.LIZ
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent.pe0(X.0lsi):X.0lt3");
    }

    public StickerPanelLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC1379290lt6.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1379990luE.class);
        this.d = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(715));
        this.f = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1068));
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.j = new MutableLiveData<>();
        this.f13481m = new CompositeDisposable();
        this.n = this;
        this.o = "StickerPanelLogicComponent";
    }

    public static String x0(CustomSticker customSticker) {
        String str;
        String url;
        List listSplit$default;
        String str2;
        List listSplit$default2;
        CustomStickerImageModel sticker = customSticker.getSticker();
        if (sticker == null || (url = sticker.getUrl()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt___CollectionsKt.first(listSplit$default)) == null || (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default2)) == null) {
            str = "png";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('.');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void B0(InfoStickerItem infoStickerItem) {
        String uuid;
        InfiniPackData data;
        InterfaceC732660Shp editStickerServiceApi = z0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null) {
            InterfaceC741680SwN interfaceC741680SwN = this.k;
            if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null || (uuid = data.getUuid()) == null) {
                uuid = "";
            }
            InterfaceC733950Sju interfaceC733950SjuM6 = editStickerServiceApi.M6(uuid);
            if (interfaceC733950SjuM6 != null && interfaceC733950SjuM6.LJIILL()) {
                C1374550llS.LIZIZ(infoStickerItem);
                ArrayList<InfoStickerItem> arrayListLIZ = C1374550llS.LIZ();
                if (EditorStickerPannelAccessIMSticker.LIZ() && EnableEditorRecentlyUsedStickersFilter.LIZ()) {
                    Di1(arrayListLIZ, new ALambdaS913S0100000_29(this, 1015));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<InfoStickerItem> it = arrayListLIZ.iterator();
                while (it.hasNext()) {
                    InfoStickerItem next = it.next();
                    if (!next.isIMSticker()) {
                        arrayList.add(next);
                    }
                }
                ArrayList<InfoStickerItem> arrayListLIZ2 = C567970M9g.LIZ(arrayList);
                if (arrayListLIZ2 == null) {
                    arrayListLIZ2 = new ArrayList<>();
                }
                this.j.setValue(arrayListLIZ2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ltK] */
    @Override // X.InterfaceC1379980luD
    public final void Di1(ArrayList<InfoStickerItem> list, final Function1<? super ArrayList<InfoStickerItem>, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        t0().G41(new InterfaceC1379400ltH() { // from class: X.0ltK
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1379400ltH
            public final void onSuccess(List<CustomStickerWrapper> list2) {
                Integer numValueOf;
                String id;
                C731830SgU c731830SgU = C731830SgU.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IM sticker size ");
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                c731830SgU.LIZ(StringBuilderCache.release(sb));
                Ref.ObjectRef<ArrayList<InfoStickerItem>> objectRef2 = objectRef;
                ArrayList<InfoStickerItem> arrayList = objectRef2.element;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    InfoStickerItem infoStickerItem = (InfoStickerItem) obj;
                    boolean z = true;
                    if (infoStickerItem.isIMSticker()) {
                        if (list2 != null && !list2.isEmpty()) {
                            Iterator<T> it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                CustomSticker sticker = ((CustomStickerWrapper) next).getSticker();
                                if (sticker != null) {
                                    id = sticker.getId();
                                } else {
                                    id = null;
                                }
                                if (Intrinsics.areEqual(id, infoStickerItem.getEffectId())) {
                                    if (next == null) {
                                        break;
                                    }
                                }
                            }
                            z = false;
                            C731830SgU c731830SgU2 = C731830SgU.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("IM sticker hasData ");
                            sb2.append(z);
                            c731830SgU2.LIZ(StringBuilderCache.release(sb2));
                            if (z) {
                            }
                        }
                    }
                    arrayList2.add(obj);
                }
                ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList2);
                T arrayList3 = arrayListLIZ;
                if (arrayListLIZ == null) {
                    arrayList3 = new ArrayList();
                }
                objectRef2.element = arrayList3;
                onSuccess.invoke(objectRef.element);
            }
        });
    }

    public final void D0(InfoStickerEffect infoStickerEffect, StickerMobParams stickerMobParams) {
        String extra;
        Effect effectLIZ;
        String uuid;
        InfiniPackData data;
        Integer source = infoStickerEffect.getSource();
        if (source != null && source.intValue() == 1) {
            extra = infoStickerEffect.getLoki_effect().getExtra();
        } else {
            extra = infoStickerEffect.getSticker().getExtra();
        }
        Integer source2 = infoStickerEffect.getSource();
        if (source2 != null && source2.intValue() == 1) {
            effectLIZ = new Effect(infoStickerEffect.getLoki_effect());
        } else {
            effectLIZ = new C432300GqX().apply(new ProviderEffect(infoStickerEffect.getSticker()));
        }
        EditStickerAdaptApi editStickerAdaptApiZ0 = z0();
        InterfaceC741680SwN interfaceC741680SwN = this.k;
        if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        editStickerAdaptApiZ0.At(effectLIZ, extra, stickerMobParams, uuid);
    }

    public final void UY(Effect effect, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        String shootWay = getCreationData().getEditReportModel().getShootWay();
        String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(getCreationData());
        String strLJJIL = CreationReviewerExtKt.LJJIL(getCreationData());
        String creationId = getCreationData().getEditContextModel().getCreationId();
        String enterMethod = getCreationData().getEditReportModel().getEnterMethod();
        String strLJJIJ = VideoPublishEditModelExtKt.LJJIJ(getCreationData());
        String str2 = "";
        if (shootWay == null) {
            str = "";
        } else {
            str = shootWay;
        }
        if (creationId != null) {
            str2 = creationId;
        }
        CustomStickerMobHelper.LIZLLL(str, strLJJIJLIJ, strLJJIL, str2, "sticker_panel_hot", C0T61.LIZJ(getCreationData()));
        CustomStickerUtils.LIZ(C2274291DtI.LJ(this), effect, z, new ShortVideoCommonParams(shootWay, strLJJIJLIJ, strLJJIL, creationId, strLJJIJ, enterMethod, null, null, null, null, null, null, null, Boolean.valueOf(C0T61.LIZJ(getCreationData()).isSocialCamera()), 8128), new ALambdaS860S0100000_29(this, 1069));
    }

    @Override // X.InterfaceC1379980luD
    public final void e4(Effect effect, String str, StickerMobParams stickerMobParams) {
        String uuid;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(effect, "effect");
        AVServiceImpl.LIZ().setLastStickerId(effect.getEffectId(), effect.getResourceId(), 33);
        EditStickerAdaptApi editStickerAdaptApiZ0 = z0();
        InterfaceC741680SwN interfaceC741680SwN = this.k;
        if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        editStickerAdaptApiZ0.At(effect, str, stickerMobParams, uuid);
    }

    @Override // X.InterfaceC1379980luD
    public final void yD(final C1380200luZ contentModel, final int i, final C1380100luP callBack) {
        Intrinsics.checkNotNullParameter(contentModel, "contentModel");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        c1379310lt8.LIZ = "search";
        c1379310lt8.LIZ(contentModel.LIZ.getId());
        u0().cN0(c1379310lt8);
        callBack.LIZ();
        t0().xc(new InterfaceC1379040lsh() { // from class: X.0lto
            @Override // X.InterfaceC1379040lsh
            public final void onProgress(int i2) {
                callBack.onProgress(i2);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(InfoStickerEffect infoStickerEffect) {
                InfoStickerEffect response = infoStickerEffect;
                Intrinsics.checkNotNullParameter(response, "response");
                StickerPanelLogicComponent stickerPanelLogicComponent = this.LIZ;
                InfoStickerItem infoStickerItem = new InfoStickerItem();
                infoStickerItem.setInfoStickerEffect(response);
                stickerPanelLogicComponent.B0(infoStickerItem);
                StickerPanelLogicComponent stickerPanelLogicComponent2 = this.LIZ;
                StickerMobParams.Companion.getClass();
                StickerMobParams stickerMobParamsLIZIZ = C1379810ltw.LIZIZ();
                StickerPanelLogicComponent stickerPanelLogicComponent3 = this.LIZ;
                int i2 = i;
                String creationId = stickerPanelLogicComponent3.getCreationData().getEditContextModel().getCreationId();
                String str = "";
                if (creationId == null) {
                    creationId = "";
                }
                stickerMobParamsLIZIZ.setCreationId(creationId);
                stickerMobParamsLIZIZ.setStickerType(LiveAudienceAvatarConfig.DEFAULT);
                stickerMobParamsLIZIZ.setPropId(response.getSticker().getId());
                stickerMobParamsLIZIZ.setPanelPosition(i2);
                String shootWay = stickerPanelLogicComponent3.getCreationData().getEditReportModel().getShootWay();
                if (shootWay != null) {
                    str = shootWay;
                }
                stickerMobParamsLIZIZ.setShootWay(str);
                stickerMobParamsLIZIZ.setTabName("search");
                stickerPanelLogicComponent2.D0(response, stickerMobParamsLIZIZ);
                C1379300lt7.LJFF(contentModel.LIZ.getId());
                callBack.onSuccess();
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerEffect infoStickerEffect, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this.LIZ), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
                InterfaceC1379990luE interfaceC1379990luEU0 = this.LIZ.u0();
                String id = contentModel.LIZ.getId();
                int i2 = exception.LIZ;
                String str = exception.LIZIZ;
                if (str == null) {
                    str = "";
                }
                interfaceC1379990luEU0.Ff1(i2, id, str);
            }
        }, contentModel.LIZ);
    }

    public final void E0(final Effect effect, StickerMobParams stickerMobParams, boolean z) {
        String strValueOf;
        if (C739500Ssr.LJIIZILJ(effect)) {
            final String strLIZ = C1GAI.LIZ(7);
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0lPR
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Pair<Effect, String>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    MutableLiveData mutableLiveDataLIZ = ((InfoStickerRepository) this.LIZ.e.getValue()).LIZ(strLIZ);
                    mutableLiveDataLIZ.observeForever(new AObjectS132S0300000_29(emitter, effect, mutableLiveDataLIZ, 2));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            Disposable disposableSubscribe = singleCreate.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(this, stickerMobParams, 170), 140), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1016), 140));
            this.f13481m.add(disposableSubscribe);
            Intrinsics.checkNotNull(disposableSubscribe);
            return;
        }
        if (C739500Ssr.LIZLLL(effect)) {
            UY(effect, z);
            return;
        }
        if (C739500Ssr.LJIILLIIL(effect)) {
            return;
        }
        int iLIZIZ = C739500Ssr.LIZIZ(effect);
        if (iLIZIZ == 2 || (iLIZIZ != 3 && iLIZIZ != 4)) {
            strValueOf = null;
        } else {
            strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        }
        e4(effect, strValueOf, stickerMobParams);
    }

    @Override // X.InterfaceC1379980luD
    public final void wr(boolean z, final C1380230luc item, final int i, final boolean z2, final C1380090luO callBack) throws NumberFormatException {
        String effectId;
        int i2;
        ProviderEffect sticker;
        ProviderEffect.StickerBean sticker_info;
        String height;
        ProviderEffect sticker2;
        ProviderEffect.StickerBean sticker_info2;
        String width;
        ProviderEffect sticker3;
        ProviderEffect.StickerBean sticker_info3;
        String url;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        InfoStickerItem infoStickerItem = item.LIZ;
        callBack.onStart();
        C1380810lvY.LIZ(new ALambdaS913S0100000_29((InterfaceC1379840ltz) callBack, 1013), AFLambdaS327S0000000_29.get$arr$(714));
        String str = "";
        if (z) {
            effectId = infoStickerItem.getEffectId();
        } else {
            InfoStickerEffect infoStickerEffect = infoStickerItem.getInfoStickerEffect();
            if (infoStickerEffect == null || (effectId = infoStickerEffect.getEffectId()) == null) {
                effectId = "";
            }
        }
        u0().G00("我的", LiveAudienceAvatarConfig.DEFAULT, "other", i + 1, false, effectId, "我的", "recent_use", infoStickerItem.isIMSticker());
        if (infoStickerItem.isIMSticker()) {
            CustomSticker customSticker = new CustomSticker();
            customSticker.setId(infoStickerItem.getEffectId());
            customSticker.setAuthorName(infoStickerItem.getName());
            CustomStickerImageModel customStickerImageModel = new CustomStickerImageModel();
            InfoStickerEffect infoStickerEffect2 = infoStickerItem.getInfoStickerEffect();
            if (infoStickerEffect2 != null && (sticker3 = infoStickerEffect2.getSticker()) != null && (sticker_info3 = sticker3.getSticker_info()) != null && (url = sticker_info3.getUrl()) != null) {
                str = url;
            }
            customStickerImageModel.setUrl(str);
            InfoStickerEffect infoStickerEffect3 = infoStickerItem.getInfoStickerEffect();
            int i3 = 0;
            if (infoStickerEffect3 != null && (sticker2 = infoStickerEffect3.getSticker()) != null && (sticker_info2 = sticker2.getSticker_info()) != null && (width = sticker_info2.getWidth()) != null) {
                i2 = Integer.parseInt(width);
            } else {
                i2 = 0;
            }
            customStickerImageModel.setWidth(i2);
            InfoStickerEffect infoStickerEffect4 = infoStickerItem.getInfoStickerEffect();
            if (infoStickerEffect4 != null && (sticker = infoStickerEffect4.getSticker()) != null && (sticker_info = sticker.getSticker_info()) != null && (height = sticker_info.getHeight()) != null) {
                i3 = Integer.parseInt(height);
            }
            customStickerImageModel.setHeight(i3);
            customSticker.setSticker(customStickerImageModel);
            A0(customSticker, true, i, x0(customSticker), new ALambdaS44S0310000_29(z, this, infoStickerItem, callBack, 1), new ALambdaS860S0100000_29((InterfaceC1379840ltz) callBack, 1067), new ALambdaS913S0100000_29((InterfaceC1379840ltz) callBack, 1014));
            return;
        }
        if (z) {
            final InfoStickerItem infoStickerItem2 = item.LIZ;
            t0().li(infoStickerItem2.getEffectId(), new IFetchEffectListener() { // from class: X.0ltt
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    String designer_nickname;
                    Effect loki_effect;
                    Effect effect2 = effect;
                    if (effect2 != null) {
                        InfoStickerItem infoStickerItem3 = infoStickerItem2;
                        StickerPanelLogicComponent stickerPanelLogicComponent = this;
                        boolean z3 = z2;
                        int i4 = i;
                        String designer_nickname2 = effect2.getDesigner_nickname();
                        if (designer_nickname2 == null || designer_nickname2.length() == 0) {
                            InfoStickerEffect infoStickerEffect5 = infoStickerItem3.getInfoStickerEffect();
                            if (infoStickerEffect5 != null && (loki_effect = infoStickerEffect5.getLoki_effect()) != null) {
                                designer_nickname = loki_effect.getDesigner_nickname();
                            } else {
                                designer_nickname = null;
                            }
                            effect2.setDesigner_nickname(designer_nickname);
                        }
                        StickerMobParams stickerMobParamsS0 = stickerPanelLogicComponent.s0();
                        stickerMobParamsS0.setStickerType("recent_use");
                        stickerMobParamsS0.setTabId("我的");
                        stickerMobParamsS0.setPropId(infoStickerItem3.getEffectId());
                        stickerMobParamsS0.setPanelPosition(i4);
                        stickerPanelLogicComponent.E0(effect2, stickerMobParamsS0, z3);
                    }
                    C1379300lt7.LJFF(infoStickerItem2.getEffectId());
                    this.B0(infoStickerItem2);
                    callBack.onSuccess();
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, com.ss.android.ugc.effectmanager.common.task.ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    callBack.onFail();
                    CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
                    String effectId2 = infoStickerItem2.getEffectId();
                    int errorCode = e.getErrorCode();
                    String msg = e.getMsg();
                    if (msg == null) {
                        msg = "";
                    }
                    C1379300lt7.LIZ(errorCode, effectId2, msg);
                }
            });
            return;
        }
        final InfoStickerEffect infoStickerEffect5 = item.LIZ.getInfoStickerEffect();
        if (infoStickerEffect5 == null) {
            ToolsLogUtil.e(C418520GMl.LIZIZ, "apply third sticker fail, effect is null");
            callBack.onFail();
            return;
        }
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        c1379310lt8.LIZ = "我的";
        c1379310lt8.LIZ(infoStickerEffect5.getId());
        u0().cN0(c1379310lt8);
        t0().xc(new InterfaceC1379040lsh() { // from class: X.0ltp
            @Override // X.InterfaceC1379040lsh
            public final void onProgress(int i4) {
                callBack.onProgress(i4);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(InfoStickerEffect infoStickerEffect6) {
                InfoStickerEffect response = infoStickerEffect6;
                Intrinsics.checkNotNullParameter(response, "response");
                InfoStickerItem infoStickerItem3 = item.LIZ;
                StickerPanelLogicComponent stickerPanelLogicComponent = this;
                InfoStickerItem infoStickerItem4 = new InfoStickerItem();
                infoStickerItem4.setInfoStickerEffect(response);
                infoStickerItem4.setIconUrl(infoStickerItem3.getIconUrl());
                infoStickerItem4.setEmoji(infoStickerItem3.isEmoji());
                infoStickerItem4.setName(infoStickerItem3.getName());
                stickerPanelLogicComponent.B0(infoStickerItem4);
                StickerPanelLogicComponent stickerPanelLogicComponent2 = this;
                StickerMobParams stickerMobParamsS0 = stickerPanelLogicComponent2.s0();
                int i4 = i;
                stickerMobParamsS0.setStickerType("recent_use");
                stickerMobParamsS0.setPropId(response.getSticker().getId());
                stickerMobParamsS0.setTabId("我的");
                stickerMobParamsS0.setPanelPosition(i4);
                stickerPanelLogicComponent2.D0(response, stickerMobParamsS0);
                callBack.onSuccess();
                C1379300lt7.LJFF(infoStickerEffect5.getId());
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerEffect infoStickerEffect6, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                callBack.onFail();
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
                String id = infoStickerEffect5.getId();
                int i4 = exception.LIZ;
                String str2 = exception.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                C1379300lt7.LIZ(i4, id, str2);
            }
        }, infoStickerEffect5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent$innerDownloadSticker$1] */
    public final void A0(final CustomSticker customSticker, final boolean z, final int i, String str, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super Integer, Unit> function1) {
        String url;
        String url2;
        final CustomStickerImageModel sticker = customSticker.getSticker();
        String str2 = "";
        if (sticker == null || (url = sticker.getUrl()) == null) {
            url = "";
        }
        final File fileLIZLLL = ((InterfaceC429180GlV) this.g.getValue()).LIZLLL(DraftResourceType.STICKER);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Md5Utils.hexDigest(url));
        sb.append(str);
        final String strRelease = StringBuilderCache.release(sb);
        InterfaceC1379290lt6 interfaceC1379290lt6T0 = t0();
        if (sticker != null && (url2 = sticker.getUrl()) != null) {
            str2 = url2;
        }
        interfaceC1379290lt6T0.C11(fileLIZLLL, strRelease, str2, new AbstractC431950Gpy() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent$innerDownloadSticker$1
            @Override // X.AbstractC431950Gpy, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS537S0200000_12((Function1) function1, (Function1<? super Integer, Unit>) downloadInfo, (DownloadInfo) 93));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                C1379300lt7.LJFF(customSticker.getId());
                final File fileLIZJ = C1898770zOy.LIZJ(fileLIZLLL, strRelease);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(fileLIZJ.getAbsolutePath(), options);
                CustomStickerImageModel customStickerImageModel = sticker;
                if (customStickerImageModel != null) {
                    customStickerImageModel.setWidth(options.outWidth);
                }
                CustomStickerImageModel customStickerImageModel2 = sticker;
                if (customStickerImageModel2 != null) {
                    customStickerImageModel2.setHeight(options.outHeight);
                }
                final StickerPanelLogicComponent stickerPanelLogicComponent = this;
                final CustomSticker customSticker2 = customSticker;
                final Function0<Unit> function03 = function0;
                final int i2 = i;
                final boolean z2 = z;
                ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent$innerDownloadSticker$1$onSuccessed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String uuid;
                        InfiniPackData data;
                        StickerPanelLogicComponent stickerPanelLogicComponent2 = stickerPanelLogicComponent;
                        Context contextLJFF = C2274291DtI.LJFF(stickerPanelLogicComponent2);
                        CustomSticker customSticker3 = customSticker2;
                        String absolutePath = fileLIZJ.getAbsolutePath();
                        StickerMobParams stickerMobParamsS0 = stickerPanelLogicComponent.s0();
                        CustomSticker customSticker4 = customSticker2;
                        int i3 = i2;
                        boolean z3 = z2;
                        stickerMobParamsS0.setTabId("我的");
                        stickerMobParamsS0.setStickerType("custom");
                        stickerMobParamsS0.setPropId(customSticker4.getId());
                        stickerMobParamsS0.setPanelPosition(i3);
                        if (z3) {
                            stickerMobParamsS0.setTabName("IM");
                        }
                        stickerPanelLogicComponent2.getClass();
                        if (customSticker3 != null && absolutePath != null) {
                            EditStickerAdaptApi editStickerAdaptApiZ0 = stickerPanelLogicComponent2.z0();
                            InterfaceC741680SwN interfaceC741680SwN = stickerPanelLogicComponent2.k;
                            if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null || (uuid = data.getUuid()) == null) {
                                uuid = "";
                            }
                            editStickerAdaptApiZ0.i90(contextLJFF, customSticker3, absolutePath, stickerMobParamsS0, uuid);
                        }
                        function03.invoke();
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                int errorCode;
                String errorMessage;
                InterfaceC1379990luE interfaceC1379990luEU0 = this.u0();
                String id = customSticker.getId();
                if (baseException != null) {
                    errorCode = baseException.getErrorCode();
                    errorMessage = baseException.getErrorMessage();
                    if (errorMessage == null) {
                    }
                    interfaceC1379990luEU0.Ff1(errorCode, id, errorMessage);
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29((Function0) function02, (Function0<Unit>) this, (StickerPanelLogicComponent) 108));
                }
                errorCode = -1;
                errorMessage = "";
                interfaceC1379990luEU0.Ff1(errorCode, id, errorMessage);
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29((Function0) function02, (Function0<Unit>) this, (StickerPanelLogicComponent) 108));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1379980luD
    public final void MY0(final C1379050lsi c1379050lsi, final boolean z, String type, final Effect effect, C1380200luZ contentModel, final int i, final StickerPanelUIComponent$chooseFunctionSticker$1 callBack) {
        String string;
        InterfaceC497690JWy accountService;
        T t2;
        InterfaceC497690JWy accountService2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(contentModel, "contentModel");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        String str = "";
        if (!C739500Ssr.LJIIJ(effect) && !C739500Ssr.LJIIIZ(effect)) {
            if (C739500Ssr.LJIILLIIL(effect)) {
                callBack.LIZIZ();
                return;
            }
            T t3 = 0;
            T t4 = 0;
            boolean zIsLogin = false;
            if (C739500Ssr.LJFF(effect)) {
                callBack.LIZ();
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService2 = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService2.isLogin();
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                if (!zIsLogin) {
                    CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C2274291DtI.LJ(this), "video_edit_page", (String) null, 12)), new ALambdaS860S0100000_29(this, 1066));
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                c420420GTt.LIZJ = t2;
                if (zIsLogin) {
                    EditStickerAdaptApi editStickerAdaptApiZ0 = z0();
                    if (editStickerAdaptApiZ0 != null) {
                        InterfaceC739180SsL flashMobStickerEditApi = editStickerAdaptApiZ0.hf0().getFlashMobStickerEditApi();
                        if (flashMobStickerEditApi != null) {
                            flashMobStickerEditApi.yr0(null, new C738790Sri("add_sticker", SystemClock.elapsedRealtime()));
                        }
                        FlashMobMobHelper.LJFF(editStickerAdaptApiZ0.jy().LIZLLL(), "add_sticker");
                    }
                    t4 = Unit.INSTANCE;
                }
                c420420GTt.LIZIZ = t4;
                c420420GTt.LIZ();
                return;
            }
            InterfaceC765020Tsv interfaceC765020TsvLIZ2 = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ2 != null && (accountService = interfaceC765020TsvLIZ2.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            }
            C420420GTt c420420GTt2 = new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                if (C739500Ssr.LJIIJJI(effect)) {
                    CreativeLoginDSLKt.LJ(c420420GTt2, new C430240GnD(ContextExtKt.LIZ(C2274291DtI.LJFF(this)), "video_edit_page", (String) null, 12));
                    return;
                }
                t3 = Unit.INSTANCE;
            }
            c420420GTt2.LIZJ = t3;
            InterfaceC1379550ltW dataProvider = t0().getDataProvider();
            StickerMobParams stickerMobParamsLIZ = C1379820ltx.LIZ(c1379050lsi);
            String creationId = dataProvider.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            stickerMobParamsLIZ.setCreationId(creationId);
            stickerMobParamsLIZ.setStickerType(type);
            stickerMobParamsLIZ.setPropId(effect.getId());
            if (c1379050lsi == null || (string = Long.valueOf(c1379050lsi.LIZ).toString()) == null) {
                string = "";
            }
            stickerMobParamsLIZ.setTabId(string);
            stickerMobParamsLIZ.setPanelPosition(i);
            String shootWay = dataProvider.getEditReportModel().getShootWay();
            if (shootWay != null) {
                str = shootWay;
            }
            stickerMobParamsLIZ.setShootWay(str);
            stickerMobParamsLIZ.setMultiContent(dataProvider.LIZ());
            stickerMobParamsLIZ.setContentType(dataProvider.getContentType());
            stickerMobParamsLIZ.setContentSource(dataProvider.getContentSource());
            E0(effect, stickerMobParamsLIZ, z);
            if (!C739500Ssr.LIZLLL(effect)) {
                callBack.LIZ();
            }
            c420420GTt2.LIZ();
            return;
        }
        callBack.LIZJ();
        C1380810lvY.LIZ(new ALambdaS913S0100000_29((InterfaceC1379850lu0) callBack, 1012), AFLambdaS327S0000000_29.get$arr$(713));
        ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRecyclerViewContainer.kt, FunctionalInfoStickerViewHolder, sticker load, 信息化面板");
        this.l = effect.getEffectId();
        InterfaceC1379290lt6 interfaceC1379290lt6T0 = t0();
        String effectId = effect.getEffectId();
        if (effectId != null) {
            str = effectId;
        }
        interfaceC1379290lt6T0.li(str, new IFetchEffectListener() { // from class: X.0ltn
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                String effectId2;
                String string2;
                Effect effect3 = effect2;
                StickerPanelLogicComponent stickerPanelLogicComponent = this.LIZ;
                if (effect3 != null) {
                    effectId2 = effect3.getEffectId();
                } else {
                    effectId2 = null;
                }
                String str2 = stickerPanelLogicComponent.l;
                if (str2 == null || str2.length() == 0 || Intrinsics.areEqual(stickerPanelLogicComponent.l, effectId2)) {
                    if (effect3 != null) {
                        StickerPanelLogicComponent stickerPanelLogicComponent2 = this.LIZ;
                        C1379050lsi c1379050lsi2 = c1379050lsi;
                        boolean z2 = z;
                        Effect effect4 = effect;
                        int i2 = i;
                        InterfaceC1379550ltW dataProvider2 = stickerPanelLogicComponent2.t0().getDataProvider();
                        StickerMobParams stickerMobParamsLIZ2 = C1379820ltx.LIZ(c1379050lsi2);
                        String creationId2 = dataProvider2.getEditContextModel().getCreationId();
                        String str3 = "";
                        if (creationId2 == null) {
                            creationId2 = "";
                        }
                        stickerMobParamsLIZ2.setCreationId(creationId2);
                        stickerMobParamsLIZ2.setStickerType("zoom_in");
                        String effectId3 = effect4.getEffectId();
                        if (effectId3 == null) {
                            effectId3 = "";
                        }
                        stickerMobParamsLIZ2.setPropId(effectId3);
                        if (c1379050lsi2 == null || (string2 = Long.valueOf(c1379050lsi2.LIZ).toString()) == null) {
                            string2 = "";
                        }
                        stickerMobParamsLIZ2.setTabId(string2);
                        stickerMobParamsLIZ2.setPanelPosition(i2);
                        String shootWay2 = dataProvider2.getEditReportModel().getShootWay();
                        if (shootWay2 != null) {
                            str3 = shootWay2;
                        }
                        stickerMobParamsLIZ2.setShootWay(str3);
                        stickerMobParamsLIZ2.setMultiContent(dataProvider2.LIZ());
                        stickerMobParamsLIZ2.setContentType(dataProvider2.getContentType());
                        stickerMobParamsLIZ2.setContentSource(dataProvider2.getContentSource());
                        stickerPanelLogicComponent2.E0(effect3, stickerMobParamsLIZ2, z2);
                    }
                    callBack.LIZ();
                    C1379300lt7.LJFF(effect.getId());
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, com.ss.android.ugc.effectmanager.common.task.ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                callBack.onFail();
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112620, C2274291DtI.LJFF(this.LIZ));
                String id = effect.getId();
                int errorCode = e.getErrorCode();
                String msg = e.getMsg();
                if (msg == null) {
                    msg = "";
                }
                C1379300lt7.LIZ(errorCode, id, msg);
            }
        });
    }

    @Override // X.InterfaceC1379980luD
    public final void vw0(final boolean z, final C1379050lsi c1379050lsi, final boolean z2, C1380200luZ contentModel, final int i, final String iconUrl, final C1380040luJ callBack) {
        String str;
        String str2;
        String string;
        String string2;
        String str3;
        Intrinsics.checkNotNullParameter(contentModel, "contentModel");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!NetworkUtils.isNetworkAvailable(C2274291DtI.LJFF(this))) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
            return;
        }
        final InfoStickerEffect infoStickerEffect = contentModel.LIZ;
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        String str4 = "表情";
        String str5 = "";
        if (z) {
            str = "表情";
        } else if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
            str = "";
        }
        c1379310lt8.LIZ = str;
        c1379310lt8.LIZ(infoStickerEffect.getId());
        String resourceId = infoStickerEffect.getResourceId();
        if (resourceId == null) {
            resourceId = "";
        }
        c1379310lt8.LIZJ = resourceId;
        C1379300lt7.LJ(c1379310lt8);
        if (FileUtils.LIZ(infoStickerEffect.getUnzipPath())) {
            Effect effectLIZ = C1379790ltu.LIZ(infoStickerEffect);
            String strLIZJ = C739500Ssr.LIZJ(effectLIZ);
            InterfaceC1379990luE interfaceC1379990luEU0 = u0();
            if (c1379050lsi != null && (str3 = c1379050lsi.LIZIZ) != null) {
                str4 = str3;
            }
            int i2 = i + 1;
            String id = infoStickerEffect.getId();
            if (c1379050lsi == null || (string = Long.valueOf(c1379050lsi.LIZ).toString()) == null) {
                string = "";
            }
            interfaceC1379990luEU0.G00(str4, strLIZJ, "other", i2, false, id, string, null, false);
            InterfaceC1379550ltW dataProvider = t0().getDataProvider();
            StickerMobParams stickerMobParamsLIZ = C1379820ltx.LIZ(c1379050lsi);
            String creationId = dataProvider.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            stickerMobParamsLIZ.setCreationId(creationId);
            stickerMobParamsLIZ.setStickerType(strLIZJ);
            stickerMobParamsLIZ.setPropId(infoStickerEffect.getId());
            if (c1379050lsi == null || (string2 = Long.valueOf(c1379050lsi.LIZ).toString()) == null) {
                string2 = "";
            }
            stickerMobParamsLIZ.setTabId(string2);
            stickerMobParamsLIZ.setPanelPosition(i);
            String shootWay = dataProvider.getEditReportModel().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            stickerMobParamsLIZ.setShootWay(shootWay);
            stickerMobParamsLIZ.setMultiContent(dataProvider.LIZ());
            stickerMobParamsLIZ.setContentType(dataProvider.getContentType());
            stickerMobParamsLIZ.setContentSource(dataProvider.getContentSource());
            E0(effectLIZ, stickerMobParamsLIZ, z2);
            if (!C739500Ssr.LJIILIIL(C1379790ltu.LIZ(infoStickerEffect))) {
                InfoStickerItem infoStickerItem = new InfoStickerItem();
                String effectId = infoStickerEffect.getEffectId();
                if (effectId == null) {
                    effectId = "";
                }
                infoStickerItem.setEffectId(effectId);
                infoStickerItem.setIconUrl(iconUrl);
                infoStickerItem.setEmoji(z);
                String name = infoStickerEffect.getName();
                if (name != null) {
                    str5 = name;
                }
                infoStickerItem.setName(str5);
                infoStickerItem.setInfoStickerEffect(infoStickerEffect);
                B0(infoStickerItem);
            }
            callBack.onSuccess();
            return;
        }
        callBack.onStart();
        if (c1379050lsi != null) {
            str2 = c1379050lsi.LIZJ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "zaizai")) {
            t0().xc(new InterfaceC1379040lsh() { // from class: X.0ltj
                @Override // X.InterfaceC1379040lsh
                public final void onProgress(int i3) {
                    callBack.onProgress(i3);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(InfoStickerEffect infoStickerEffect2) {
                    String str6;
                    String string3;
                    InfoStickerEffect response = infoStickerEffect2;
                    Intrinsics.checkNotNullParameter(response, "response");
                    String strLIZJ2 = C739500Ssr.LIZJ(C1379790ltu.LIZ(response));
                    InterfaceC1379990luE interfaceC1379990luEU02 = this.u0();
                    C1379050lsi c1379050lsi2 = c1379050lsi;
                    if (c1379050lsi2 == null || (str6 = c1379050lsi2.LIZIZ) == null) {
                        str6 = "表情";
                    }
                    int i3 = i + 1;
                    String id2 = infoStickerEffect.getId();
                    C1379050lsi c1379050lsi3 = c1379050lsi;
                    String str7 = "";
                    if (c1379050lsi3 == null || (string3 = Long.valueOf(c1379050lsi3.LIZ).toString()) == null) {
                        string3 = "";
                    }
                    interfaceC1379990luEU02.G00(str6, strLIZJ2, "other", i3, false, id2, string3, null, false);
                    C1379300lt7.LJFF(infoStickerEffect.getId());
                    StickerPanelLogicComponent stickerPanelLogicComponent = this;
                    C1379050lsi c1379050lsi4 = c1379050lsi;
                    boolean z3 = z2;
                    InfoStickerEffect infoStickerEffect3 = infoStickerEffect;
                    int i4 = i;
                    InterfaceC1379550ltW dataProvider2 = stickerPanelLogicComponent.t0().getDataProvider();
                    Effect effectLIZ2 = C1379790ltu.LIZ(response);
                    StickerMobParams stickerMobParamsLIZ2 = C1379820ltx.LIZ(c1379050lsi4);
                    String creationId2 = dataProvider2.getEditContextModel().getCreationId();
                    if (creationId2 == null) {
                        creationId2 = "";
                    }
                    stickerMobParamsLIZ2.setCreationId(creationId2);
                    stickerMobParamsLIZ2.setStickerType(strLIZJ2);
                    stickerMobParamsLIZ2.setPropId(infoStickerEffect3.getId());
                    stickerMobParamsLIZ2.setPanelPosition(i4);
                    String shootWay2 = dataProvider2.getEditReportModel().getShootWay();
                    if (shootWay2 == null) {
                        shootWay2 = "";
                    }
                    stickerMobParamsLIZ2.setShootWay(shootWay2);
                    stickerMobParamsLIZ2.setMultiContent(dataProvider2.LIZ());
                    stickerMobParamsLIZ2.setContentType(dataProvider2.getContentType());
                    stickerMobParamsLIZ2.setContentSource(dataProvider2.getContentSource());
                    stickerPanelLogicComponent.E0(effectLIZ2, stickerMobParamsLIZ2, z3);
                    callBack.onSuccess();
                    if (!C739500Ssr.LJIILIIL(C1379790ltu.LIZ(response))) {
                        InfoStickerItem infoStickerItem2 = new InfoStickerItem();
                        String str8 = iconUrl;
                        boolean z4 = z;
                        InfoStickerEffect infoStickerEffect4 = infoStickerEffect;
                        infoStickerItem2.setIconUrl(str8);
                        infoStickerItem2.setEmoji(z4);
                        String name2 = infoStickerEffect4.getName();
                        if (name2 != null) {
                            str7 = name2;
                        }
                        infoStickerItem2.setName(str7);
                        infoStickerItem2.setInfoStickerEffect(infoStickerEffect4);
                        this.B0(infoStickerItem2);
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(InfoStickerEffect infoStickerEffect2, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    callBack.onFail();
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112620, C2274291DtI.LJFF(this));
                    String id2 = infoStickerEffect.getId();
                    int i3 = exception.LIZ;
                    String str6 = exception.LIZIZ;
                    if (str6 == null) {
                        str6 = "";
                    }
                    C1379300lt7.LIZ(i3, id2, str6);
                }
            }, infoStickerEffect);
            return;
        }
        final String effectId2 = infoStickerEffect.getEffectId();
        if (effectId2 == null) {
            return;
        }
        C1380810lvY.LIZ(new ALambdaS913S0100000_29((InterfaceC1379840ltz) callBack, 1011), AFLambdaS327S0000000_29.get$arr$(712));
        ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRecyclerViewContainer.kt, DefaultInfoStickerViewHolder, sticker load, 信息化面板");
        this.l = effectId2;
        t0().li(effectId2, new IFetchEffectListener() { // from class: X.0lti
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                String effectId3;
                String strLIZJ2;
                String str6;
                String string3;
                String string4;
                Effect effect2 = effect;
                StickerPanelLogicComponent stickerPanelLogicComponent = this.LIZ;
                if (effect2 != null) {
                    effectId3 = effect2.getEffectId();
                } else {
                    effectId3 = null;
                }
                String str7 = stickerPanelLogicComponent.l;
                if (str7 == null || str7.length() == 0 || Intrinsics.areEqual(stickerPanelLogicComponent.l, effectId3)) {
                    if (effect2 != null) {
                        strLIZJ2 = C739500Ssr.LIZJ(effect2);
                    } else {
                        strLIZJ2 = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    InterfaceC1379550ltW dataProvider2 = this.LIZ.t0().getDataProvider();
                    InterfaceC1379990luE interfaceC1379990luEU02 = this.LIZ.u0();
                    C1379050lsi c1379050lsi2 = c1379050lsi;
                    if (c1379050lsi2 == null || (str6 = c1379050lsi2.LIZIZ) == null) {
                        str6 = "表情";
                    }
                    int i3 = i + 1;
                    String id2 = infoStickerEffect.getId();
                    C1379050lsi c1379050lsi3 = c1379050lsi;
                    String str8 = "";
                    if (c1379050lsi3 == null || (string3 = Long.valueOf(c1379050lsi3.LIZ).toString()) == null) {
                        string3 = "";
                    }
                    interfaceC1379990luEU02.G00(str6, strLIZJ2, "other", i3, false, id2, string3, null, false);
                    C1379300lt7.LJFF(infoStickerEffect.getId());
                    if (effect2 != null) {
                        InfoStickerEffect infoStickerEffect2 = infoStickerEffect;
                        StickerPanelLogicComponent stickerPanelLogicComponent2 = this.LIZ;
                        C1379050lsi c1379050lsi4 = c1379050lsi;
                        boolean z3 = z2;
                        String str9 = effectId2;
                        int i4 = i;
                        String designer_nickname = effect2.getDesigner_nickname();
                        if (designer_nickname == null || designer_nickname.length() == 0) {
                            effect2.setDesigner_nickname(infoStickerEffect2.getLoki_effect().getDesigner_nickname());
                        }
                        StickerMobParams stickerMobParamsLIZ2 = C1379820ltx.LIZ(c1379050lsi4);
                        String creationId2 = dataProvider2.getEditContextModel().getCreationId();
                        if (creationId2 == null) {
                            creationId2 = "";
                        }
                        stickerMobParamsLIZ2.setCreationId(creationId2);
                        stickerMobParamsLIZ2.setStickerType(strLIZJ2);
                        stickerMobParamsLIZ2.setPropId(str9);
                        if (c1379050lsi4 == null || (string4 = Long.valueOf(c1379050lsi4.LIZ).toString()) == null) {
                            string4 = "";
                        }
                        stickerMobParamsLIZ2.setTabId(string4);
                        stickerMobParamsLIZ2.setPanelPosition(i4);
                        String shootWay2 = dataProvider2.getEditReportModel().getShootWay();
                        if (shootWay2 == null) {
                            shootWay2 = "";
                        }
                        stickerMobParamsLIZ2.setShootWay(shootWay2);
                        stickerMobParamsLIZ2.setMultiContent(dataProvider2.LIZ());
                        stickerMobParamsLIZ2.setContentType(dataProvider2.getContentType());
                        stickerMobParamsLIZ2.setContentSource(dataProvider2.getContentSource());
                        stickerPanelLogicComponent2.E0(effect2, stickerMobParamsLIZ2, z3);
                    }
                    callBack.onSuccess();
                    if (!C739500Ssr.LJIILIIL(effect2)) {
                        InfoStickerItem infoStickerItem2 = new InfoStickerItem();
                        InfoStickerEffect infoStickerEffect3 = infoStickerEffect;
                        String str10 = iconUrl;
                        boolean z4 = z;
                        String effectId4 = infoStickerEffect3.getEffectId();
                        if (effectId4 == null) {
                            effectId4 = "";
                        }
                        infoStickerItem2.setEffectId(effectId4);
                        infoStickerItem2.setIconUrl(str10);
                        infoStickerItem2.setEmoji(z4);
                        String name2 = infoStickerEffect3.getName();
                        if (name2 != null) {
                            str8 = name2;
                        }
                        infoStickerItem2.setName(str8);
                        this.LIZ.B0(infoStickerItem2);
                    }
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, com.ss.android.ugc.effectmanager.common.task.ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                callBack.onFail();
                InterfaceC1379990luE interfaceC1379990luEU02 = this.LIZ.u0();
                String id2 = infoStickerEffect.getId();
                int errorCode = e.getErrorCode();
                String msg = e.getMsg();
                if (msg == null) {
                    msg = "";
                }
                interfaceC1379990luEU02.Ff1(errorCode, id2, msg);
            }
        });
    }

    @Override // X.InterfaceC1379980luD
    public final void lI0(CustomSticker sticker, StickerListType listType, boolean z, String tabName, String tabId, int i, int i2, InterfaceC1379840ltz callBack) {
        boolean z2;
        Object objLast;
        String url;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(listType, "listType");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C1379310lt8 c1379310lt8 = new C1379310lt8();
        c1379310lt8.LIZ = tabName;
        c1379310lt8.LIZ(sticker.getId());
        u0().cN0(c1379310lt8);
        u0().G00(tabName, "custom", "custom", i2 - 1, false, sticker.getId(), tabId, "custom_add", sticker.isIM());
        if (!NetworkUtils.isNetworkAvailable(C2274291DtI.LJFF(this))) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
            return;
        }
        callBack.onStart();
        if (listType == StickerListType.MY_STICKER) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        CustomStickerImageModel sticker2 = sticker.getSticker();
        if (sticker2 == null || (url = sticker2.getUrl()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"="}, false, 0, 6, (Object) null)) == null || (objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) listSplit$default)) == null) {
            objLast = ".png";
        }
        Object objLIZ = C23659098s.LIZ(boolValueOf, objLast);
        String strX0 = x0(sticker);
        if (objLIZ == null) {
            objLIZ = strX0;
        }
        A0(sticker, z, i, (String) objLIZ, new ALambdaS44S0310000_29(z, this, sticker, callBack, 0), new ALambdaS860S0100000_29(callBack, 1065), new ALambdaS913S0100000_29(callBack, 1010));
    }
}
