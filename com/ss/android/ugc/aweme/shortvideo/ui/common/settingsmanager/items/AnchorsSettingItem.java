package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0TA2;
import X.C0TA9;
import X.C0TAI;
import X.C0TAQ;
import X.C0TB8;
import X.C0TCT;
import X.C0TCU;
import X.C0TDI;
import X.C0TMB;
import X.C20846716b8;
import X.C746860TBh;
import X.C759820TkX;
import X.C761510TnG;
import X.InterfaceC746880TBj;
import Y.ACListenerS19S0300000_18;
import Y.ACListenerS46S0100000_9;
import android.R;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.property.AnchorListSupportRealTimeUpdateSwitch;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.experiment.AnchorsPermissionCheckExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AnchorsSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LazyExtensionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishExtensionComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeLinearLayout;
import com.ss.android.ugc.aweme.tc21.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.PoiInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes11.dex */
public final class AnchorsSettingItem extends BasePublishSettingItem<InterfaceC746880TBj> implements InterfaceC746880TBj {
    public final ObjectContainer LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public Bundle LJIJJ;
    public final LazyExtensionManager LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final C0TA9 LJJI;
    public final AnchorsSettingItem LJJIFFI;
    public final C746860TBh LJJII;
    public final C0TAI LJJIII;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJJIFFI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJJI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TAI LJIJI() {
        return this.LJJIII;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJJII;
    }

    @Override // X.InterfaceC746880TBj
    public final void Ib() {
        LJJIII().getRemoveExtraAnchor().setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC746880TBj
    public final MutableLiveData<Integer> LIZ() {
        return LJJIII().getPermissionChanged();
    }

    @Override // X.InterfaceC746880TBj
    public final MutableLiveData LIZLLL() {
        return LJJIII().getWithPoiOrGoodsAnchor();
    }

    @Override // X.InterfaceC746880TBj
    public final Function1<Integer, Boolean> LJ() {
        return LJJIII().getShowPermissionAction();
    }

    @Override // X.InterfaceC746880TBj
    public final AnchorUpdater LJFF() {
        return LJJIII().getUpdateAnchor();
    }

    @Override // X.InterfaceC746880TBj
    public final void LJIIIZ() {
        LJJIII().getClearAnchor().setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC746880TBj
    public final MutableLiveData LJIILJJIL() {
        return LJJIII().getWithStarAtlasMission();
    }

    public final ExtensionDataRepo LJJIII() {
        return (ExtensionDataRepo) this.LJIL.getValue();
    }

    public final C0TMB LJJIIJ() {
        return (C0TMB) this.LJIILJJIL.getValue();
    }

    @Override // X.InterfaceC746880TBj
    public final MutableLiveData<Boolean> Sa() {
        return LJJIII().isClickSugView();
    }

    @Override // X.InterfaceC746880TBj
    public final MutableLiveData<Boolean> isPoiAdd() {
        return LJJIII().isPoiAdd();
    }

    @Override // X.InterfaceC746880TBj
    public final void LJIIL(C0TAQ action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LJJIII().setIPermissionAction(action);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAnchorListUpdateEvent(C20846716b8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJIII().getAnchorListChange().setValue(new Object());
    }

    @Override // X.InterfaceC746880TBj
    public final void onSaveDraft(PublishOutput output) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(output, "output");
        LazyExtensionManager lazyExtensionManager = this.LJIJJLI;
        lazyExtensionManager.getClass();
        try {
            if (lazyExtensionManager.LIZ().LIZJ) {
                lazyExtensionManager.LIZ().LJI(output);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.laz", "osadr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(final LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        pageLifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0TE9
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                Bundle bundleLIZ;
                AnchorsSettingItem anchorsSettingItem = this.a;
                C761510TnG c761510TnG = (C761510TnG) anchorsSettingItem.LJIJI.getValue();
                if (c761510TnG != null) {
                    bundleLIZ = c761510TnG.LIZ();
                } else {
                    bundleLIZ = null;
                }
                anchorsSettingItem.LJIJJ = bundleLIZ;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LJIJJLI.LIZJ();
                C761510TnG c761510TnG = (C761510TnG) this.a.LJIJI.getValue();
                if (c761510TnG != null) {
                    c761510TnG.LIZJ();
                }
                EventBusWrapper.removeAllStickyEvent(PublishGeneralAnchorSettingItem.FollowingEvent.AnchorPermissionCheck.class);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                if (((Boolean) AnchorListSupportRealTimeUpdateSwitch.LIZ.getValue()).booleanValue()) {
                    EventBusWrapper.unregister(this.a);
                }
            }

            /* JADX WARN: Type inference failed for: r6v0, types: [X.0TMA] */
            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                Object objCreateFailure;
                InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) this.a.LJIIZILJ.getValue();
                if (interfaceC748370THc != null) {
                    interfaceC748370THc.Vs();
                }
                final AnchorsSettingItem anchorsSettingItem = this.a;
                LifecycleOwner lifecycleOwner = pageLifecycleOwner;
                EditAwemeLinearLayout editAwemeLinearLayout = (EditAwemeLinearLayout) anchorsSettingItem.LJJ.getValue();
                if (anchorsSettingItem.LJIIL.getValue() != null && CreativeLoginDSLKt.LJFF() && !anchorsSettingItem.LJIJJLI.LIZ().LIZJ) {
                    if (AnchorsPermissionCheckExperiment.LIZ()) {
                        AnchorUpdater updateAnchor = anchorsSettingItem.LJJIII().getUpdateAnchor();
                        FragmentActivity activity = anchorsSettingItem.LIZIZ.getActivity();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                        updateAnchor.setAnchorChecker(new AnchorPermissionChecker((AppCompatActivity) activity, anchorsSettingItem.LJIIJJI, anchorsSettingItem.LIZ, (C0TFN) anchorsSettingItem.LJIJ.getValue()));
                        AnchorChecker anchorChecker = anchorsSettingItem.LJJIII().getUpdateAnchor().getAnchorChecker();
                        if (anchorChecker != null) {
                            anchorChecker.LIZIZ(lifecycleOwner, new Observer() { // from class: X.16Y8
                                @Override // androidx.lifecycle.Observer
                                public final void onChanged(Object obj) {
                                    AnchorTransData anchorData;
                                    AnchorTransData anchorData2;
                                    AnchorChecker.CheckState checkState = (AnchorChecker.CheckState) obj;
                                    boolean z = false;
                                    if (checkState instanceof AnchorChecker.CheckState.Checking) {
                                        AnchorTransData anchorData3 = checkState.getAnchorData();
                                        if ((anchorData3 == null || anchorData3.getBusinessType() != AnchorBusinessType.POI.getTYPE()) && ((anchorData = checkState.getAnchorData()) == null || anchorData.getBusinessType() != AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE() || (anchorData2 = checkState.getAnchorData()) == null || !anchorData2.getAddFromPoiExtension())) {
                                            z = true;
                                        }
                                        EventBusWrapper.postSticky(new PublishGeneralAnchorSettingItem.FollowingEvent.AnchorPermissionCheck(true, z));
                                        return;
                                    }
                                    if (!(checkState instanceof AnchorChecker.CheckState.Cancel) && !(checkState instanceof AnchorChecker.CheckState.Success) && !(checkState instanceof AnchorChecker.CheckState.Fail)) {
                                        return;
                                    }
                                    EventBusWrapper.postSticky(new PublishGeneralAnchorSettingItem.FollowingEvent.AnchorPermissionCheck(false, false));
                                }
                            });
                        }
                    }
                    PublishExtensionComponent publishExtensionComponent = new PublishExtensionComponent(anchorsSettingItem.LIZIZ.getActivity(), lifecycleOwner.getLifecycle(), anchorsSettingItem.LIZ, anchorsSettingItem.LJJIIJ(), (InterfaceC746230T8w) anchorsSettingItem.LJIILL.getValue(), anchorsSettingItem.LJJIII(), (InterfaceC748370THc) anchorsSettingItem.LJIIZILJ.getValue());
                    anchorsSettingItem.LJIJJLI.LIZIZ(publishExtensionComponent, editAwemeLinearLayout, anchorsSettingItem.LJIJJ, C0TEN.LJIJJLI(anchorsSettingItem.LIZ), C0TEN.LJIJJ(anchorsSettingItem.LIZ, publishExtensionComponent, anchorsSettingItem.LJJIII(), new IPublishService.IPublishDataContainer() { // from class: X.0TMA
                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final List<TextExtraStruct> getTitleTags() {
                            C0TMB c0tmbLJJIIJ = anchorsSettingItem.LJJIIJ();
                            if (c0tmbLJJIIJ != null) {
                                return c0tmbLJJIIJ.St0();
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final String getEmbeddingUri() {
                            String str = (String) ((LinkedHashMap) C738390Sr4.LIZ).get("embedding_uri");
                            if (str == null) {
                                return "";
                            }
                            return str;
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final int getItemType() {
                            if (C0T54.LJ(anchorsSettingItem.LIZ)) {
                                return ICommonFeedService.ItemTypeForAnchor.VIDEO.getRpcValue();
                            }
                            return ICommonFeedService.ItemTypeForAnchor.IMAGE.getRpcValue();
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final String getPublishTitleString() {
                            String strAO0;
                            C0TMB c0tmbLJJIIJ = anchorsSettingItem.LJJIIJ();
                            if (c0tmbLJJIIJ == null || (strAO0 = c0tmbLJJIIJ.aO0()) == null) {
                                return "";
                            }
                            return strAO0;
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final String getRecommendTagString() {
                            String strU50;
                            InterfaceC747680TEl interfaceC747680TEl = (InterfaceC747680TEl) anchorsSettingItem.LJIILLIIL.getValue();
                            if (interfaceC747680TEl == null || (strU50 = interfaceC747680TEl.U50()) == null) {
                                return "";
                            }
                            return strU50;
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final String getTitleTagString() {
                            String strWQ0;
                            C0TMB c0tmbLJJIIJ = anchorsSettingItem.LJJIIJ();
                            if (c0tmbLJJIIJ == null || (strWQ0 = c0tmbLJJIIJ.wQ0()) == null) {
                                return "";
                            }
                            return strWQ0;
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final String getZipUri() {
                            String uploadPath = C0TEN.LJIIIZ(anchorsSettingItem.LIZ).getUploadPath();
                            if (uploadPath == null) {
                                String str = (String) ((LinkedHashMap) C738390Sr4.LIZ).get("server_zip_uri");
                                if (str == null) {
                                    return "";
                                }
                                return str;
                            }
                            return uploadPath;
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final void xT() {
                            BizData bizData;
                            PoiInfo poi;
                            PublishData publishData = anchorsSettingItem.LIZ;
                            Intrinsics.checkNotNull(publishData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData");
                            Creation creation = ((CreationDataPublishData) publishData).getCreationData().getCreation();
                            if (creation != null && (bizData = creation.getBizData()) != null && (poi = bizData.getPoi()) != null) {
                                poi.setComboPoiList(null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final int ZF() throws UnsupportedBranchException {
                            PublishData publishData = anchorsSettingItem.LIZ;
                            if (!(publishData instanceof EditModelPublishData)) {
                                if (publishData instanceof CreationDataPublishData) {
                                    Iterator<T> it = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().iterator();
                                    int i = 0;
                                    while (it.hasNext()) {
                                        Iterator<T> it2 = ((InfiniPackData) it.next()).getOriginDataList().iterator();
                                        while (it2.hasNext()) {
                                            if (((InfiniClipOriginalData) it2.next()).getFrom() == InfiniResourceFrom.UPLOAD) {
                                                i++;
                                            }
                                        }
                                    }
                                    return i;
                                }
                                throw new IllegalStateException();
                            }
                            ((EditModelPublishData) publishData).getEditModel();
                            throw new UnsupportedBranchException();
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final String getCoverImagePath() {
                            try {
                                PublishData publishData = anchorsSettingItem.LIZ;
                                Intrinsics.checkNotNull(publishData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData");
                                String coverUrl = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().get(0).getCoverUrl();
                                if (coverUrl == null) {
                                    return "";
                                }
                                return coverUrl;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.set6.ite.anc18", "gcovimpat", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                                if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                    return "";
                                }
                                throw new KotlinNothingValueException();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final List<String> getFilePaths() throws UnsupportedBranchException {
                            String originAbsolutePath;
                            PublishData publishData = anchorsSettingItem.LIZ;
                            if (!(publishData instanceof EditModelPublishData)) {
                                if (publishData instanceof CreationDataPublishData) {
                                    CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator<T> it = creationData.getEditorData().getPackData().iterator();
                                    while (it.hasNext()) {
                                        for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                                            if (!TextUtils.isEmpty(infiniClipOriginalData.getOriginResourcePath())) {
                                                originAbsolutePath = infiniClipOriginalData.getOriginResourcePath();
                                            } else {
                                                originAbsolutePath = infiniClipOriginalData.getOriginAbsolutePath();
                                            }
                                            arrayList.add(originAbsolutePath);
                                        }
                                    }
                                    return arrayList;
                                }
                                throw new IllegalStateException();
                            }
                            ((EditModelPublishData) publishData).getEditModel();
                            throw new UnsupportedBranchException();
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final String getVideoPath() {
                            try {
                                PublishData publishData = anchorsSettingItem.LIZ;
                                Intrinsics.checkNotNull(publishData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData");
                                return ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.set6.ite.anc18", "gvipat", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                                if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                    return "";
                                }
                                throw new KotlinNothingValueException();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final boolean hJ() throws UnsupportedBranchException {
                            PublishData publishData = anchorsSettingItem.LIZ;
                            if (!(publishData instanceof EditModelPublishData)) {
                                if (publishData instanceof CreationDataPublishData) {
                                    for (Object obj : ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData()) {
                                        Iterator<T> it = ((InfiniPackData) obj).getOriginDataList().iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                Object next = it.next();
                                                if (((InfiniClipOriginalData) next).getFrom() == InfiniResourceFrom.UPLOAD) {
                                                    if (next != null) {
                                                        if (obj != null) {
                                                            return true;
                                                        }
                                                        return false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return false;
                                }
                                throw new IllegalStateException();
                            }
                            ((EditModelPublishData) publishData).getEditModel();
                            throw new UnsupportedBranchException();
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final List<Triple<String, String, String>> getImageInfo() {
                            CreationDataPublishData creationDataPublishData;
                            CreationData creationData;
                            InfiniProjectData editorData;
                            List<InfiniPackData> packData;
                            Object objValueOf;
                            ArrayList arrayList = new ArrayList();
                            PublishData publishData = anchorsSettingItem.LIZ;
                            if ((publishData instanceof CreationDataPublishData) && (creationDataPublishData = (CreationDataPublishData) publishData) != null && (creationData = creationDataPublishData.getCreationData()) != null && (editorData = creationData.getEditorData()) != null && (packData = editorData.getPackData()) != null) {
                                Iterator<T> it = packData.iterator();
                                while (it.hasNext()) {
                                    List<InfiniClipOriginalData> originDataList = ((InfiniPackData) it.next()).getOriginDataList();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj : originDataList) {
                                        if (((InfiniClipOriginalData) obj).getType() == InfiniResourceMode.IMAGE) {
                                            arrayList2.add(obj);
                                        }
                                    }
                                    Iterator it2 = arrayList2.iterator();
                                    while (it2.hasNext()) {
                                        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) it2.next();
                                        Pair<Double, Double> latlngPlain = infiniClipOriginalData.getLatlngPlain();
                                        Object objValueOf2 = "";
                                        if (latlngPlain == null) {
                                            objValueOf = "";
                                        } else {
                                            objValueOf = Double.valueOf(latlngPlain.getFirst().doubleValue());
                                        }
                                        String string = objValueOf.toString();
                                        if (latlngPlain != null) {
                                            objValueOf2 = Double.valueOf(latlngPlain.getSecond().doubleValue());
                                        }
                                        arrayList.add(new Triple(infiniClipOriginalData.getOriginAbsolutePath(), objValueOf2.toString(), string));
                                    }
                                }
                            }
                            return arrayList;
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final int getPublishType() {
                            try {
                                PublishData publishData = anchorsSettingItem.LIZ;
                                Intrinsics.checkNotNull(publishData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData");
                                List<InfiniPackData> packData = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData();
                                boolean z = true;
                                if (packData.get(0).getOriginDataList().size() == 1) {
                                    InfiniResourceMode type = packData.get(0).getOriginDataList().get(0).getType();
                                    if (type == InfiniResourceMode.VIDEO) {
                                        return 1;
                                    }
                                    if (type == InfiniResourceMode.IMAGE) {
                                        return 3;
                                    }
                                } else if (packData.get(0).getOriginDataList().size() > 1) {
                                    InfiniResourceMode type2 = packData.get(0).getOriginDataList().get(0).getType();
                                    Iterator<T> it = packData.get(0).getOriginDataList().iterator();
                                    while (it.hasNext()) {
                                        if (((InfiniClipOriginalData) it.next()).getType() != type2) {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        if (type2 == InfiniResourceMode.VIDEO) {
                                            return 2;
                                        }
                                        if (type2 == InfiniResourceMode.IMAGE) {
                                            return 4;
                                        }
                                    }
                                }
                                return 0;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.set6.ite.anc18", "gpubty", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                                if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                    return 0;
                                }
                                throw new KotlinNothingValueException();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final void updateTitle(String str) {
                            C759580Tk9 c759580Tk9C21;
                            EditText editText;
                            C0TMB c0tmbLJJIIJ = anchorsSettingItem.LJJIIJ();
                            if (c0tmbLJJIIJ != null && (c759580Tk9C21 = c0tmbLJJIIJ.C21()) != null && (editText = c759580Tk9C21.LIZ) != null) {
                                editText.setText(str);
                            }
                            C0TMB c0tmbLJJIIJ2 = anchorsSettingItem.LJJIIJ();
                            if (c0tmbLJJIIJ2 != null) {
                                c0tmbLJJIIJ2.tM();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final void addTopicToPublish(List<TopicData> list) {
                            String contentText;
                            Set<String> setWM0;
                            C0TMB c0tmbLJJIIJ;
                            if (list == null) {
                                return;
                            }
                            for (TopicData topicData : list) {
                                if (HashTagCountLimitLevelExperiment.LIZJ()) {
                                    return;
                                }
                                String name = topicData.getName();
                                C0TMB c0tmbLJJIIJ2 = anchorsSettingItem.LJJIIJ();
                                if (c0tmbLJJIIJ2 == null || (contentText = c0tmbLJJIIJ2.getContentText()) == null) {
                                    contentText = "";
                                }
                                C0TMB c0tmbLJJIIJ3 = anchorsSettingItem.LJJIIJ();
                                if (c0tmbLJJIIJ3 != null) {
                                    setWM0 = c0tmbLJJIIJ3.WM0();
                                } else {
                                    setWM0 = null;
                                }
                                if (!C0TYL.LIZIZ(name, contentText, setWM0) && (c0tmbLJJIIJ = anchorsSettingItem.LJJIIJ()) != null) {
                                    AVChallenge aVChallenge = new AVChallenge();
                                    aVChallenge.challengeName = topicData.getName();
                                    c0tmbLJJIIJ.Lf0(aVChallenge, false, true);
                                }
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
                        public final double[] mg(String filePath) {
                            MediaModel mediaModel;
                            boolean z;
                            String lngLatStr;
                            boolean z2;
                            Intrinsics.checkNotNullParameter(filePath, "filePath");
                            String relativePath = null;
                            if (FileUtils.LIZJ(filePath)) {
                                int fileType = VEUtils.getFileType(filePath);
                                if (fileType != VEUtils.AVFileType.type_AudioVideo.getValue() && fileType != VEUtils.AVFileType.type_Video.getValue()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(filePath);
                                    if (videoFileInfo != null) {
                                        mediaModel = new MediaModel(0L);
                                        mediaModel.setWidth(videoFileInfo.width);
                                        mediaModel.setHeight(videoFileInfo.height);
                                        mediaModel.setRelativePath(filePath);
                                        mediaModel.setStartTime(0);
                                        mediaModel.setEndTime(videoFileInfo.duration);
                                        mediaModel.setSpeed(1.0f);
                                        mediaModel.setType(4);
                                    }
                                    mediaModel = null;
                                    z = false;
                                } else {
                                    mediaModel = new MediaModel(0L);
                                    mediaModel.setRelativePath(filePath);
                                    mediaModel.setStartTime(0);
                                    mediaModel.setEndTime(3000);
                                    mediaModel.setSpeed(1.0f);
                                    mediaModel.setType(1);
                                }
                                if (mediaModel.isVideoType()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                mediaModel = null;
                                z = false;
                            }
                            if (z) {
                                double[] dArrLJIILIIL = FileMetaInfoQueryManager.LJIILIIL(3, mediaModel.getRelativePath());
                                mediaModel.setLatitude(dArrLJIILIIL[0]);
                                mediaModel.setLongitude(dArrLJIILIIL[1]);
                                return dArrLJIILIIL;
                            }
                            if (mediaModel != null) {
                                lngLatStr = mediaModel.getLngLatStr();
                            } else {
                                lngLatStr = null;
                            }
                            if (TextUtils.isEmpty(lngLatStr)) {
                                if (mediaModel != null) {
                                    relativePath = mediaModel.getRelativePath();
                                }
                                C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(3, relativePath, true);
                                return new double[]{c0qw5LIZLLL.LIZIZ, c0qw5LIZLLL.LIZ};
                            }
                            return new double[2];
                        }
                    }, anchorsSettingItem.LJJIII().getUpdateAnchor().getAnchorChecker()), new IAVPublishExtension.Callback() { // from class: X.0TEg
                        @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                        public final void onContentModified() {
                        }

                        @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                        public final void hideLayer() {
                            IAVPublishExtension.Callback.DefaultImpls.hideLayer(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                        public final void onPrepared() {
                            IAVPublishExtension.Callback.DefaultImpls.onPrepared(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                        public final void onLiveRecordChannelChange(int i) {
                            Object next;
                            C0TA2 c0ta2;
                            AnchorsSettingItem anchorsSettingItem2 = anchorsSettingItem;
                            if (C0T54.LJ(anchorsSettingItem2.LIZ)) {
                                C747000TBv c747000TBv = anchorsSettingItem2.LIZJ;
                                synchronized (c747000TBv) {
                                    if (!c747000TBv.LIZ) {
                                        return;
                                    }
                                    Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAH.class);
                                    if (!(obj instanceof C0TAH)) {
                                        obj = null;
                                    }
                                    C0TAH c0tah = (C0TAH) obj;
                                    if (c0tah == null) {
                                        Iterator<T> it = c747000TBv.LIZIZ.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAH) {
                                                    break;
                                                }
                                            } else {
                                                next = null;
                                                break;
                                            }
                                        }
                                        if (!(next instanceof C0TAH)) {
                                            next = null;
                                        }
                                        c0tah = (C0TAH) next;
                                        Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                                        if (c0tah == null) {
                                            c0ta2 = C747000TBv.LIZLLL;
                                        } else {
                                            c0ta2 = c0tah;
                                        }
                                        ((HashMap) map).put(C0TAH.class, c0ta2);
                                        if (c0tah == null) {
                                            return;
                                        }
                                    }
                                    if (i != 0 && i != 1) {
                                        if (i == 2) {
                                            c0tah.LJIILIIL(new Pair<>(new PermissionWrapper(0, null, 0, null, false, 0, null), new C1FTD(AwemePermissionModifierTag.LIVE_RECORD_CHANNEL_CHANGE, anchorsSettingItem2.LIZ.getCreationId(), null)));
                                            c0tah.setEnable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    c0tah.setEnable(true);
                                }
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                        public final void showLayer(View targetView) {
                            Intrinsics.checkNotNullParameter(targetView, "targetView");
                            AnchorsSettingItem anchorsSettingItem2 = anchorsSettingItem;
                            List<? extends View> listListOf = CollectionsKt__CollectionsJVMKt.listOf(targetView);
                            if (C0T54.LJ(anchorsSettingItem2.LIZ)) {
                                InterfaceC747680TEl interfaceC747680TEl = (InterfaceC747680TEl) anchorsSettingItem2.LJIILLIIL.getValue();
                                if (interfaceC747680TEl != null) {
                                    interfaceC747680TEl.v80();
                                }
                                FragmentActivity activity2 = anchorsSettingItem2.LIZIZ.getActivity();
                                ViewGroup viewGroup = (ViewGroup) activity2.findViewById(R.id.content);
                                if (viewGroup != null) {
                                    final C04AA c04aa = new C04AA(activity2);
                                    c04aa.setTargetViews(listListOf);
                                    viewGroup.addView(c04aa, new FrameLayout.LayoutParams(-1, -1));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c04aa, new ACListenerS19S0300000_18(c04aa, anchorsSettingItem2, activity2, 3));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0TEi
                                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                        public final void onGlobalLayout() {
                                            if (c04aa.getVisibility() == 0) {
                                                c04aa.invalidate();
                                            }
                                        }
                                    });
                                    ImmersionBar immersionBarWith = ImmersionBar.with(activity2);
                                    immersionBarWith.statusBarColorInt(RedPacketUtils.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(anchorsSettingItem2.LIZIZ.getActivity(), com.ss.android.ugc.aweme.R.color.__res_0x7f061bd2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(anchorsSettingItem2.LIZIZ.getActivity(), com.ss.android.ugc.aweme.R.color.__res_0x7f061718)));
                                    immersionBarWith.init();
                                    PublishData publishData = anchorsSettingItem2.LIZ;
                                    if (publishData instanceof EditModelPublishData) {
                                        RedPacketUtils.LIZIZ(((EditModelPublishData) publishData).getEditModel());
                                    } else {
                                        if (publishData instanceof CreationDataPublishData) {
                                            RedPacketUtils.LIZJ(((CreationDataPublishData) publishData).getCreationData());
                                            return;
                                        }
                                        throw new IllegalStateException();
                                    }
                                }
                            }
                        }
                    });
                    if (anchorsSettingItem.LIZ.getBusinessType().LIZIZ) {
                        String microAppId = anchorsSettingItem.LIZ.getMicroAppData().getMicroAppId();
                        if (microAppId != null && microAppId.length() > 0) {
                            editAwemeLinearLayout.setInterceptEvent(true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editAwemeLinearLayout, new ACListenerS46S0100000_9(anchorsSettingItem, 28));
                            anchorsSettingItem.LJJIII().getLocationState().setValue(Boolean.FALSE);
                        } else {
                            if (anchorsSettingItem.LIZ.getPositionData().getPoiModel() != null) {
                                editAwemeLinearLayout.setInterceptEvent(true);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editAwemeLinearLayout, new ACListenerS46S0100000_9(anchorsSettingItem, 29));
                                anchorsSettingItem.LJJIII().getLocationState().setValue(Boolean.FALSE);
                            } else {
                                editAwemeLinearLayout.setInterceptEvent(false);
                                anchorsSettingItem.LJJIII().getLocationState().setValue(Boolean.TRUE);
                            }
                            Anchor anchor = anchorsSettingItem.LIZ.getCommerceModel().getAnchor();
                            if (anchor != null) {
                                String from = anchor.getFrom();
                                if (from == null) {
                                    from = "unknown";
                                }
                                int type = anchor.getType();
                                String content = anchor.getContent();
                                if (content == null) {
                                    content = "";
                                }
                                AnchorTransData anchorTransData = new AnchorTransData(from, type, content, anchor.getTitle(), anchor.getTag(), Integer.valueOf(anchor.getSource()), anchor.getId(), anchor.getIcon(), null);
                                anchorTransData.setDontCheckPermission(true);
                                anchorTransData.setSilentAdd(anchor.isSilentAdd());
                                anchorsSettingItem.LJJIII().getUpdateAnchor().setValue(anchorTransData);
                            }
                        }
                    }
                }
                if (((Boolean) AnchorListSupportRealTimeUpdateSwitch.LIZ.getValue()).booleanValue()) {
                    EventBusWrapper.register(this.a);
                }
                InterfaceC748370THc interfaceC748370THc2 = (InterfaceC748370THc) this.a.LJIIZILJ.getValue();
                if (interfaceC748370THc2 != null) {
                    interfaceC748370THc2.sZ();
                }
                LazyExtensionManager lazyExtensionManager = this.a.LJIJJLI;
                lazyExtensionManager.getClass();
                try {
                    if (lazyExtensionManager.LIZ().LIZJ) {
                        lazyExtensionManager.LIZ().LJFF();
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.laz", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        });
        C761510TnG c761510TnG = (C761510TnG) this.LJIJI.getValue();
        if (c761510TnG != null) {
            c761510TnG.LIZIZ(new ALambdaS849S0100000_18(this, 255));
        }
        C0TCT c0tct = this.LJJIII.LIZ;
        Intrinsics.checkNotNull(c0tct);
        C759820TkX c759820TkX = (C759820TkX) c0tct.LIZ(C759820TkX.class);
        if (c759820TkX != null) {
            c759820TkX.LJ.add(new C0TCU() { // from class: X.0TCS
                @Override // X.C0TCU
                public final boolean onBackPressed() {
                    Object objCreateFailure;
                    AnchorsSettingItem anchorsSettingItem = this.LIZ;
                    LazyExtensionManager lazyExtensionManager = anchorsSettingItem.LJIJJLI;
                    PublishOutput publishOutput = C0TEN.LJIJJLI(anchorsSettingItem.LIZ);
                    lazyExtensionManager.getClass();
                    Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
                    try {
                        if (lazyExtensionManager.LIZ().LIZJ) {
                            lazyExtensionManager.LIZ().LIZLLL(publishOutput);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.laz", "obacpre6", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    return false;
                }
            });
        }
    }

    @Override // X.InterfaceC746880TBj
    public final <T> void LJII(Class<T> clazz, Function1<? super T, Unit> block) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(block, "block");
        LazyExtensionManager lazyExtensionManager = this.LJIJJLI;
        lazyExtensionManager.getClass();
        try {
            if (lazyExtensionManager.LIZ().LIZJ) {
                lazyExtensionManager.LIZ().LJIIIIZZ(clazz, block);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.laz", "ruwmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0TBh] */
    public AnchorsSettingItem(ObjectContainer diContainer, C0TDI params) {
        AVPublishContentType aVPublishContentType;
        PublishExtensionConfig extensionConfig;
        super(params);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = diContainer;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 254));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 259));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 260));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 256));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 253));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 257));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 251));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 258));
        if (this.LIZ.getBusinessType().LIZIZ) {
            aVPublishContentType = AVPublishContentType.EditAweme;
        } else {
            PublishData publishData = this.LIZ;
            C0T4E businessType = publishData.getBusinessType();
            if (businessType instanceof C0T52) {
                publishData.getBusinessType().getClass();
                aVPublishContentType = AVPublishContentType.Image;
            } else if (businessType instanceof C0T4G) {
                publishData.getBusinessType().getClass();
                aVPublishContentType = AVPublishContentType.Video;
            } else if (businessType instanceof C0T53) {
                publishData.getBusinessType().getClass();
                aVPublishContentType = AVPublishContentType.SLIDES;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        FeaturePublishSettings featurePublishSettings = params.LJ;
        if (featurePublishSettings != null) {
            extensionConfig = featurePublishSettings.getExtensionConfig();
        } else {
            extensionConfig = null;
        }
        this.LJIJJLI = new LazyExtensionManager(aVPublishContentType, extensionConfig);
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 252));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 250));
        this.LJJI = new C0TA9(PublishSettingName.ANCHORS, new C0TB8() { // from class: X.0TBN
            {
                SettingGroup settingGroup = SettingGroup.DEFAULT;
            }
        });
        this.LJJIFFI = this;
        this.LJJII = new SettingUseDataMonitor() { // from class: X.0TBh
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(this.LIZLLL.LJII.LIZ), null);
            }
        };
        this.LJJIII = new C0TAI();
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        return (View) this.LJJ.getValue();
    }
}
