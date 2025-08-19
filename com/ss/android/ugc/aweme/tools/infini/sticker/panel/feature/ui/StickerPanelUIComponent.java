package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.AbstractC2274651Dts;
import X.C0SHF;
import X.C0U93;
import X.C0UD4;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1374550llS;
import X.C1379000lsd;
import X.C1379050lsi;
import X.C1379070lsk;
import X.C1379970luC;
import X.C1380020luH;
import X.C1380030luI;
import X.C1380190luY;
import X.C1380230luc;
import X.C1380300luj;
import X.C1380390lus;
import X.C418520GMl;
import X.C470550IQo;
import X.C567970M9g;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C759160TjT;
import X.C768780Tyz;
import X.InterfaceC1379410ltI;
import X.InterfaceC1379420ltJ;
import X.InterfaceC1379980luD;
import X.InterfaceC1379990luE;
import X.InterfaceC1380640lvH;
import X.InterfaceC1882870yzK;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC738070SqY;
import X.InterfaceC767530Twy;
import Y.AObjectS166S0100000_29;
import android.content.Intent;
import android.content.res.Resources;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo;
import com.ss.android.ugc.aweme.property.EditorStickerPannelAccessIMSticker;
import com.ss.android.ugc.aweme.property.EnableEditorRecentlyUsedStickersFilter;
import com.ss.android.ugc.aweme.property.ForceUseImageStickerPanel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.sticker.IMStickerList;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import com.ss.android.ugc.aweme.sticker.UploadStickerResponse;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelDataComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListLoadState;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$innerRefreshCustomStickerList$1;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.IMStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS111S1200000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes24.dex */
public final class StickerPanelUIComponent extends UIStateComponent<C0UD4, C1380390lus, C1380030luI> implements C0UD4, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final boolean d;
    public final Function0<C1380390lus> e;
    public final Function0<C1380030luI> f;
    public final C692300Qyv<Boolean> g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13484m;
    public final C680150QfK n;
    public final C680150QfK o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13485t;
    public final Lazy u;
    public final C680150QfK v;
    public final C680150QfK w;
    public final C680160QfL x;
    public final String y;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1380390lus> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.y;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1380030luI> getSceneActions() {
        return this.f;
    }

    @Override // X.C0UD4
    public final C689040Qtf o0() {
        return this.g;
    }

    public final StickerPanelDataComponent A0() {
        return (StickerPanelDataComponent) this.l.getValue(this, z[4]);
    }

    public final InterfaceC1379980luD B0() {
        return (InterfaceC1379980luD) this.o.getValue(this, z[7]);
    }

    @Override // X.C0UD4
    public final boolean LJIIIIZZ() {
        return z0().getView().isShown();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.n.getValue(this, z[6]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        B0().Sx(null);
    }

    public final InterfaceC1379990luE s0() {
        return (InterfaceC1379990luE) this.k.getValue(this, z[3]);
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.v.getValue(this, z[9]);
    }

    public final StickerPanelScene z0() {
        return (StickerPanelScene) this.u.getValue();
    }

    public final void X0() {
        this.p = 1;
        P0(z0().LLJJJIL());
        setState(AFLambdaS387S0000000_29.get$arr$(363));
    }

    public final List<C1379050lsi> u0() {
        List<C1379050lsi> list = A0().t0().LIZIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final void N0() {
        a1(StickerListLoadState.LOADING, StickerListType.MY_STICKER, null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StickerPanelDataComponent stickerPanelDataComponentA0 = A0();
        InterfaceC1379410ltI interfaceC1379410ltI = new InterfaceC1379410ltI() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$loadMyStickerList$1
            @Override // X.InterfaceC1379410ltI
            public final void onFail() {
                this.LIZ.a1(StickerListLoadState.LOAD_ERROR, StickerListType.MY_STICKER, null);
                this.LIZ.s0().s51(jCurrentTimeMillis, "我的", false, null);
            }

            @Override // X.InterfaceC1379410ltI
            public final void LIZ(CustomStickerList customStickerList) {
                MyStickerListView myStickerListViewLJJI;
                MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter;
                ArrayList<CustomStickerWrapper> arrayList;
                PagerAdapter adapter = null;
                this.LIZ.a1(StickerListLoadState.LOAD_END, StickerListType.MY_STICKER, null);
                ArrayList<InfoStickerItem> arrayListLIZ = C1374550llS.LIZ();
                StickerPanelUIComponent stickerPanelUIComponent = this.LIZ;
                if (!((InterfaceC729650Scy) stickerPanelUIComponent.j.getValue(stickerPanelUIComponent, StickerPanelUIComponent.z[2])).DC0() && customStickerList != null) {
                    ArrayList<CustomStickerWrapper> stickerList = customStickerList.getStickerList();
                    if (stickerList != null) {
                        stickerList.clear();
                    }
                    customStickerList.setHasMore(false);
                }
                if (EditorStickerPannelAccessIMSticker.LIZ()) {
                    StickerPanelScene stickerPanelSceneZ0 = this.LIZ.z0();
                    ArrayList<C1380230luc> lruStickers = C1380020luH.LIZ(arrayListLIZ);
                    stickerPanelSceneZ0.getClass();
                    Intrinsics.checkNotNullParameter(lruStickers, "lruStickers");
                    ViewPager viewPager = stickerPanelSceneZ0.getViewPager();
                    if (viewPager != null) {
                        adapter = viewPager.getAdapter();
                    }
                    C1379070lsk c1379070lsk = (C1379070lsk) adapter;
                    if (c1379070lsk != null && (myStickerListViewLJJI = c1379070lsk.LJJI()) != null && (myStickerRecyclerViewAdapter = myStickerListViewLJJI.k) != null) {
                        if (customStickerList == null || (arrayList = customStickerList.getStickerList()) == null) {
                            arrayList = new ArrayList<>();
                        }
                        myStickerRecyclerViewAdapter.a = arrayList;
                        myStickerRecyclerViewAdapter.b = lruStickers;
                        myStickerRecyclerViewAdapter.notifyDataSetChanged();
                    }
                    if (EnableEditorRecentlyUsedStickersFilter.LIZ()) {
                        this.LIZ.B0().Di1(arrayListLIZ, new ALambdaS913S0100000_29(this.LIZ, 1031));
                    }
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<InfoStickerItem> it = arrayListLIZ.iterator();
                    while (it.hasNext()) {
                        InfoStickerItem next = it.next();
                        if (!next.isIMSticker()) {
                            arrayList2.add(next);
                        }
                    }
                    ArrayList<InfoStickerItem> arrayListLIZ2 = C567970M9g.LIZ(arrayList2);
                    if (arrayListLIZ2 == null) {
                        arrayListLIZ2 = new ArrayList<>();
                    }
                    if (customStickerList == null) {
                        this.LIZ.z0().LLJZIJLIL(null, arrayListLIZ2);
                    } else {
                        this.LIZ.z0().LLJZIJLIL(customStickerList, arrayListLIZ2);
                    }
                }
                this.LIZ.s0().s51(jCurrentTimeMillis, "我的", true, null);
            }
        };
        stickerPanelDataComponentA0.getClass();
        stickerPanelDataComponentA0.t0().LJIJJLI(interfaceC1379410ltI, false);
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (EditorStickerPannelAccessIMSticker.LIZ()) {
            StickerPanelDataComponent stickerPanelDataComponentA02 = A0();
            InterfaceC1379410ltI interfaceC1379410ltI2 = new InterfaceC1379410ltI() { // from class: X.0luG
                @Override // X.InterfaceC1379410ltI
                public final void onFail() {
                }

                @Override // X.InterfaceC1379410ltI
                public final void LIZ(CustomStickerList customStickerList) {
                    ArrayList<CustomStickerWrapper> stickerList;
                    ArrayList<CustomStickerWrapper> stickerList2;
                    MyStickerListView myStickerListViewLJJI;
                    PagerAdapter adapter = null;
                    if (customStickerList != null) {
                        stickerList = customStickerList.getStickerList();
                    } else {
                        stickerList = null;
                    }
                    boolean z2 = false;
                    if (stickerList != null && !stickerList.isEmpty()) {
                        StickerPanelScene stickerPanelSceneZ0 = this.LIZ.z0();
                        if (customStickerList != null) {
                            stickerList2 = customStickerList.getStickerList();
                        } else {
                            stickerList2 = null;
                        }
                        ViewPager viewPager = stickerPanelSceneZ0.getViewPager();
                        if (viewPager != null) {
                            adapter = viewPager.getAdapter();
                        }
                        C1379070lsk c1379070lsk = (C1379070lsk) adapter;
                        if (c1379070lsk != null && (myStickerListViewLJJI = c1379070lsk.LJJI()) != null) {
                            myStickerListViewLJJI.setIMFavoriteStickers(stickerList2);
                        }
                    }
                    InterfaceC1379990luE interfaceC1379990luES0 = this.LIZ.s0();
                    if (customStickerList != null) {
                        z2 = true;
                    }
                    interfaceC1379990luES0.Po(customStickerList, z2, System.currentTimeMillis() - jCurrentTimeMillis2);
                }
            };
            stickerPanelDataComponentA02.getClass();
            stickerPanelDataComponentA02.t0().LJIIZILJ(interfaceC1379410ltI2);
        }
    }

    public final void Z0() {
        x0().r5().getEditor().LJIJJ.invoke().LJIIJ().M0(0 * 1000, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
    }

    public final void E0() {
        C0U93 c0u93LIZLLL;
        this.g.LJFF(Boolean.FALSE);
        try {
            if (this.a.isAdded(z0()) & this.a.isShowing(z0())) {
                this.a.hide(z0());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.StickerPanelUIComponent", "histipan", "java/lang/Exception", ProfileManager.VERSION);
        }
        x0().rV("sticker_panel", false);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.x.getValue(this, z[11]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.StickerPanel);
        }
    }

    public final void O0() {
        String str;
        setState(new ALambdaS37S0010000_29(true, 26));
        StickerPanelDataComponent stickerPanelDataComponentA0 = A0();
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 1032);
        final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 1093);
        stickerPanelDataComponentA0.getClass();
        if (((InterfaceC729650Scy) stickerPanelDataComponentA0.f.getValue(stickerPanelDataComponentA0, StickerPanelDataComponent.k[0])).Dh0() && !ForceUseImageStickerPanel.LIZ() && !CreationReviewerExtKt.LLLLZ(stickerPanelDataComponentA0.getCreationData())) {
            str = "dy_edit_video_sticker";
        } else {
            str = "dy_edit_sticker";
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerPanelDataComponent.kt, loadPanelInfo, sticker load, panel=");
        sb.append(str);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        stickerPanelDataComponentA0.t0().LJIILLIIL(str, new InterfaceC1380640lvH() { // from class: X.0lsQ
            @Override // X.InterfaceC1380640lvH
            public final void onFail() {
                aLambdaS860S0100000_29.invoke();
            }

            @Override // X.InterfaceC1380640lvH
            public final void onSuccess(List<C1379050lsi> categorys) {
                Intrinsics.checkNotNullParameter(categorys, "categorys");
                aLambdaS913S0100000_29.invoke(categorys);
            }
        });
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        ((InterfaceC429780GmT) this.w.getValue(this, z[10])).ii1().LIZIZ(new InterfaceC429680GmJ() { // from class: X.0SBf
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429680GmJ
            public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
                Boolean boolValueOf;
                if (i == 10004) {
                    if (i2 == -1 && intent != null && intent.hasExtra("custom_sticker") && intent.hasExtra("custom_sticker_image_info")) {
                        Effect effect = (Effect) intent.getParcelableExtra("custom_sticker");
                        CustomStickerInfo customStickerInfo = (CustomStickerInfo) intent.getParcelableExtra("custom_sticker_image_info");
                        if (effect != null && customStickerInfo != null) {
                            this.a.E0();
                            final StickerPanelUIComponent stickerPanelUIComponent = this.a;
                            stickerPanelUIComponent.getClass();
                            InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = ((EditStickerAdaptApi) stickerPanelUIComponent.i.getValue(stickerPanelUIComponent, StickerPanelUIComponent.z[1])).jy().LJIIIIZZ();
                            if (interfaceC738070SqYLJIIIIZZ != null) {
                                boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
                            } else {
                                boolValueOf = null;
                            }
                            if (!C759160TjT.LIZLLL(boolValueOf)) {
                                stickerPanelUIComponent.Z0();
                            }
                            InterfaceC1379980luD interfaceC1379980luDB0 = stickerPanelUIComponent.B0();
                            String strLIZJ = C01ZR.LIZJ(customStickerInfo.LIZ());
                            StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
                            stickerMobParams.setTabName("热门");
                            stickerMobParams.setSelectFrom("custom");
                            stickerMobParams.setStickerType("custom");
                            stickerMobParams.setPanelPosition(1);
                            String creationId = stickerPanelUIComponent.getCreationData().getEditContextModel().getCreationId();
                            String str = "";
                            if (creationId == null) {
                                creationId = "";
                            }
                            stickerMobParams.setCreationId(creationId);
                            String shootWay = stickerPanelUIComponent.getCreationData().getEditReportModel().getShootWay();
                            if (shootWay == null) {
                                shootWay = "";
                            }
                            stickerMobParams.setShootWay(shootWay);
                            String str2 = customStickerInfo.a;
                            if (str2 != null) {
                                str = str2;
                            }
                            stickerMobParams.setPropId(str);
                            stickerMobParams.setCutout(customStickerInfo.e);
                            stickerMobParams.setMultiContent(MobUtilsKt.LJJJJZ(stickerPanelUIComponent.getCreationData()));
                            stickerMobParams.setContentType(CreationReviewerExtKt.LJJIL(stickerPanelUIComponent.getCreationData()));
                            stickerMobParams.setContentSource(CreationReviewerExtKt.LJJIJLIJ(stickerPanelUIComponent.getCreationData()));
                            interfaceC1379980luDB0.e4(effect, strLIZJ, stickerMobParams);
                            stickerPanelUIComponent.E0();
                            StickerPanelDataComponent stickerPanelDataComponentA0 = stickerPanelUIComponent.A0();
                            String imagePath = customStickerInfo.b;
                            int i3 = customStickerInfo.c;
                            int i4 = customStickerInfo.d;
                            InterfaceC1382770lyi interfaceC1382770lyi = new InterfaceC1382770lyi() { // from class: X.0SBg
                                @Override // X.InterfaceC1382770lyi
                                public final void onFail() {
                                }

                                @Override // X.InterfaceC1382770lyi
                                public final void LIZ(UploadStickerResponse sticker) {
                                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                                    StickerPanelUIComponent stickerPanelUIComponent2 = stickerPanelUIComponent;
                                    StickerPanelDataComponent stickerPanelDataComponentA02 = stickerPanelUIComponent2.A0();
                                    StickerPanelUIComponent$innerRefreshCustomStickerList$1 stickerPanelUIComponent$innerRefreshCustomStickerList$1 = new StickerPanelUIComponent$innerRefreshCustomStickerList$1(stickerPanelUIComponent2);
                                    stickerPanelDataComponentA02.getClass();
                                    stickerPanelDataComponentA02.t0().LJIJJLI(stickerPanelUIComponent$innerRefreshCustomStickerList$1, true);
                                }
                            };
                            stickerPanelDataComponentA0.getClass();
                            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                            stickerPanelDataComponentA0.t0().LJI(imagePath, i3, i4, interfaceC1382770lyi);
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                if (i == 10009 && i2 == -1) {
                    this.a.Z0();
                    this.a.E0();
                    StickerPanelUIComponent stickerPanelUIComponent2 = this.a;
                    StickerPanelDataComponent stickerPanelDataComponentA02 = stickerPanelUIComponent2.A0();
                    StickerPanelUIComponent$innerRefreshCustomStickerList$1 stickerPanelUIComponent$innerRefreshCustomStickerList$1 = new StickerPanelUIComponent$innerRefreshCustomStickerList$1(stickerPanelUIComponent2);
                    stickerPanelDataComponentA02.getClass();
                    stickerPanelDataComponentA02.t0().LJIJJLI(stickerPanelUIComponent$innerRefreshCustomStickerList$1, true);
                    return true;
                }
                return false;
            }
        });
        B0().KR0().observe(this, new AObjectS166S0100000_29(this, 227));
        x0().Yh().observe(this, new AObjectS166S0100000_29(this, 228));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerPanelUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerPanelUIComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StickerPanelUIComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StickerPanelUIComponent.class, "mobApi", "getMobApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/logic/StickerPanelMobApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StickerPanelUIComponent.class, "stickerPanelDataApi", "getStickerPanelDataApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/logic/StickerPanelDataComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StickerPanelUIComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StickerPanelUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(StickerPanelUIComponent.class, "stickerPanelLogicApi", "getStickerPanelLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/logic/StickerPanelLogicApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(StickerPanelUIComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(StickerPanelUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(StickerPanelUIComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(StickerPanelUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void whenAddCustomSticker(C1380300luj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        E0();
    }

    public final void F0(final String str) {
        a1(StickerListLoadState.LOADING, StickerListType.IM_STICKER, str);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StickerPanelDataComponent stickerPanelDataComponentA0 = A0();
        InterfaceC1379420ltJ interfaceC1379420ltJ = new InterfaceC1379420ltJ() { // from class: X.0luB
            @Override // X.InterfaceC1379420ltJ
            public final void onFail() {
                this.LIZ.s0().s51(jCurrentTimeMillis, "我的", false, null);
                this.LIZ.a1(StickerListLoadState.LOAD_ERROR, StickerListType.IM_STICKER, str);
            }

            @Override // X.InterfaceC1379420ltJ
            public final void LIZ(IMStickerListResponse iMStickerListResponse) {
                List<IMStickerList> data;
                PagerAdapter adapter;
                IMStickerListView iMStickerListViewLJJ;
                IMStickerListView.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter;
                this.LIZ.a1(StickerListLoadState.LOAD_END, StickerListType.IM_STICKER, str);
                if (iMStickerListResponse != null) {
                    data = iMStickerListResponse.getData();
                } else {
                    data = null;
                }
                StickerPanelScene stickerPanelSceneZ0 = this.LIZ.z0();
                String listViewId = str;
                stickerPanelSceneZ0.getClass();
                Intrinsics.checkNotNullParameter(listViewId, "listViewId");
                ViewPager viewPager = stickerPanelSceneZ0.getViewPager();
                if (viewPager != null) {
                    adapter = viewPager.getAdapter();
                } else {
                    adapter = null;
                }
                C1379070lsk c1379070lsk = (C1379070lsk) adapter;
                if (c1379070lsk != null && (iMStickerListViewLJJ = c1379070lsk.LJJ(listViewId)) != null && (iMStickerRecyclerViewAdapter = iMStickerListViewLJJ.l) != null) {
                    iMStickerRecyclerViewAdapter.LLLLIL(data, null);
                }
                boolean z2 = true;
                this.LIZ.s0().s51(jCurrentTimeMillis, "我的", true, null);
                if (data != null) {
                    StickerPanelUIComponent stickerPanelUIComponent = this.LIZ;
                    long j = jCurrentTimeMillis;
                    InterfaceC1379990luE interfaceC1379990luES0 = stickerPanelUIComponent.s0();
                    if (iMStickerListResponse.getStatus_code() != 0) {
                        z2 = false;
                    }
                    interfaceC1379990luES0.HV(iMStickerListResponse, z2, System.currentTimeMillis() - j);
                }
            }
        };
        stickerPanelDataComponentA0.getClass();
        stickerPanelDataComponentA0.t0().LJIJJ(interfaceC1379420ltJ);
    }

    public final void D0(boolean z2) {
        B0().cE();
        if (!Intrinsics.areEqual(this.g.getValue(), Boolean.FALSE)) {
            setState(new ALambdaS37S0010000_29(z2, 24));
        }
        E0();
    }

    public final void P0(int i) {
        if (CreationReviewerExtKt.z(getCreationData()) || !this.q) {
            return;
        }
        setState(new ALambdaS43S0001000_29(i, 40));
        s0().V21(i, t0(i, u0()));
    }

    public static String V0(int i, List list) {
        String str;
        C1379050lsi c1379050lsi = (C1379050lsi) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    public final void U0(int i, boolean z2) {
        String str;
        this.r = true;
        if (!z2) {
            setState(AFLambdaS387S0000000_29.get$arr$(361));
            str = "recommend";
        } else {
            str = "recommend_load_more";
        }
        String strWI0 = s0().WI0("search", str, "");
        StickerPanelDataComponent stickerPanelDataComponentA0 = A0();
        C1379970luC c1379970luC = new C1379970luC(this, strWI0, z2, true);
        stickerPanelDataComponentA0.getClass();
        stickerPanelDataComponentA0.d = true;
        stickerPanelDataComponentA0.t0().LJIILJJIL(i, c1379970luC);
    }

    public final void W0(String str, boolean z2) {
        String str2;
        if (str.length() == 0) {
            return;
        }
        setState(AFLambdaS387S0000000_29.get$arr$(362));
        if (z2) {
            str2 = "search_load_more";
        } else {
            str2 = "search";
        }
        String strWI0 = s0().WI0("", str2, str);
        StickerPanelDataComponent stickerPanelDataComponentA0 = A0();
        C1379970luC c1379970luC = new C1379970luC(this, strWI0, z2, false);
        stickerPanelDataComponentA0.getClass();
        stickerPanelDataComponentA0.d = false;
        stickerPanelDataComponentA0.t0().LJIJ(str, 0, c1379970luC);
    }

    public final String t0(int i, List<C1379050lsi> list) {
        boolean z2;
        if (list.isEmpty()) {
            return "";
        }
        if (i == 0) {
            return "我的";
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            z2 = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (C1379000lsd.LIZ((C1379050lsi) it.next())) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        if (EditorStickerPannelAccessIMSticker.LIZ() && z2) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i < 3) {
                        return "";
                    }
                    return V0(i - 1, list);
                }
                return "表情";
            }
            return V0(i - 1, list);
        }
        if (i == 1) {
            return V0(0, list);
        }
        if (i != 2) {
            if (i < 2) {
                return "";
            }
            return V0(i - 1, list);
        }
        return "表情";
    }

    @Override // X.C0UD4
    public final void LJJLIIJ(String str, boolean z2) throws Resources.NotFoundException {
        Boolean boolValueOf;
        C0U93 c0u93LIZLLL;
        if (!z2) {
            T0(str, z2);
            return;
        }
        if (!this.a.isAdded(z0())) {
            this.a.add(this.c, z0(), "InfiniStickerPanelScene");
        }
        if (!this.a.isShowing(z0())) {
            this.a.show(z0());
        }
        this.g.LJFF(Boolean.TRUE);
        x0().rV("sticker_panel", true);
        B0().Sx(x0().r5());
        C680160QfL c680160QfL = this.x;
        KProperty<?>[] kPropertyArr = z;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[11]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.StickerPanel);
        }
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = ((EditStickerAdaptApi) this.i.getValue(this, kPropertyArr[1])).jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            ((InterfaceC730710Seg) this.i.getValue(this, kPropertyArr[1])).LJJIJLIJ();
        }
        T0(str, z2);
    }

    public final void T0(String str, boolean z2) {
        if (z2) {
            if (str != null && str.length() != 0) {
                s0().Yd0(str);
            }
            if (!((C1380190luY) this.f13485t.getValue()).a) {
                ((InterfaceC429780GmT) this.h.getValue(this, z[0])).zo0().LIZIZ((C1380190luY) this.f13485t.getValue());
                ((C1380190luY) this.f13485t.getValue()).a = true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iLLJJJIL = z0().LLJJJIL();
            s0().yg(iLLJJJIL, new C470550IQo(jCurrentTimeMillis, iLLJJJIL));
            this.p = 1;
            if (NetworkStateManager.getInstance().LIZ()) {
                List<C1379050lsi> list = A0().t0().LIZIZ;
                if (list != null && !((ArrayList) list).isEmpty()) {
                    X0();
                } else {
                    O0();
                }
            } else {
                setState(AFLambdaS387S0000000_29.get$arr$(364));
            }
            setState(AFLambdaS387S0000000_29.get$arr$(359));
            return;
        }
        this.p = 0;
        if (!Intrinsics.areEqual(this.g.getValue(), Boolean.FALSE)) {
            setState(AFLambdaS387S0000000_29.get$arr$(360));
        }
        E0();
    }

    public final void a1(StickerListLoadState stickerListLoadState, StickerListType stickerListType, String str) {
        setState(new ALambdaS111S1200000_29(stickerListLoadState, stickerListType, str, 7));
    }

    public StickerPanelUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z2) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e1_;
        this.d = z2;
        this.e = AFLambdaS327S0000000_29.get$arr$(716);
        this.f = new ALambdaS860S0100000_29(this, 1101);
        this.g = new C692300Qyv<>(Boolean.FALSE);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.i = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC1379990luE.class);
        this.l = C680170QfM.LIZ(diContainer, StickerPanelDataComponent.class);
        this.f13484m = C680170QfM.LIZIZ(diContainer, C0SHF.class);
        this.n = C680170QfM.LIZ(diContainer, CreationData.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC1379980luD.class);
        this.f13485t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1092));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1097));
        C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.v = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.w = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.x = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.y = "StickerPanelComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(final java.lang.String r19, final X.C1379050lsi r20, int r21, int r22, final boolean r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25) {
        /*
            r18 = this;
            r12 = r23
            r14 = r19
            r13 = r18
            if (r12 != 0) goto L14
            com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListLoadState r1 = com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListLoadState.LOADING
            com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType r0 = com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType.INFO_STICKER
            r13.a1(r1, r0, r14)
            if (r24 == 0) goto L14
            r24.invoke()
        L14:
            com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelDataComponent r0 = r13.A0()
            X.0ltW r2 = r0.u0()
            X.0luD r0 = r13.B0()
            r15 = r20
            X.0lt3 r0 = r0.pe0(r15)
            java.lang.String r4 = r0.LIZ
            java.lang.String r5 = r0.LIZIZ
            long r16 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$loadInfoStickerList$loadTabListener$1 r10 = new com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$loadInfoStickerList$loadTabListener$1
            r11 = r25
            r10.<init>()
            if (r15 == 0) goto L95
            boolean r1 = r15.LJ
            r0 = 1
            if (r1 != r0) goto L95
        L3c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = r2.getImageUri()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r2.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            java.lang.String r2 = ""
            if (r0 != 0) goto L51
            r0 = r2
        L51:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r1 = X.C23659098s.LIZ(r3, r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r2)
            if (r1 != 0) goto L60
            r1 = r0
        L60:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r8 = r1.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r1.getSecond()
            java.lang.String r9 = (java.lang.String) r9
            com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelDataComponent r1 = r13.A0()
            r1.getClass()
            java.lang.String r0 = "panel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "category"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "imageUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "creationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl r3 = r1.t0()
            r7 = r22
            r6 = r21
            r3.LJIJI(r4, r5, r6, r7, r8, r9, r10)
            return
        L95:
            r0 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent.I0(java.lang.String, X.0lsi, int, int, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    public final void Q0(String str, String str2, String str3, int i, boolean z2, String str4, String str5, String str6, Boolean bool) {
        s0().bu0(str, str2, str3, i, z2, str4, str5, str6, bool);
    }
}
