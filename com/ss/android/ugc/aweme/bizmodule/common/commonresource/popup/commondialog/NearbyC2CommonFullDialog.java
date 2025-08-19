package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.commondialog;

import X.C1B2O;
import X.C543870LEo;
import X.C547560LSt;
import X.C781300Ue5;
import X.C979750bUg;
import X.C982360bYt;
import X.InterfaceC973680bKt;
import X.InterfaceC979990bV4;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2CommonFullDialog implements InterfaceC979990bV4 {
    public final ICommonResourceAbility LIZ;
    public InterfaceC973680bKt LIZIZ;

    @Override // X.InterfaceC979990bV4
    public final void LIZ() {
    }

    @Override // X.InterfaceC979990bV4
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC979990bV4
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC979990bV4
    public final void handlePageResume() {
    }

    @Override // X.InterfaceC979990bV4
    public final void onDestroy() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoadType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadType[] $VALUES;
        public static final LoadType FE;
        public static final LoadType NATIVE;
        public final int value;

        public static EnumEntries<LoadType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LoadType[] values() {
            return (LoadType[]) $VALUES.clone();
        }

        static {
            LoadType loadType = new LoadType("NATIVE", 0, 1);
            NATIVE = loadType;
            LoadType loadType2 = new LoadType("FE", 1, 2);
            FE = loadType2;
            LoadType[] loadTypeArr = {loadType, loadType2};
            $VALUES = loadTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadTypeArr);
        }

        public static LoadType valueOf(String str) {
            return (LoadType) Enum.valueOf(LoadType.class, str);
        }

        public LoadType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.InterfaceC979990bV4
    public final List<Integer> LJIIJJI() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(LoadType.FE.getValue()));
        return arrayList;
    }

    public NearbyC2CommonFullDialog(ICommonResourceAbility iCommonResourceAbility) {
        this.LIZ = iCommonResourceAbility;
    }

    @Override // X.InterfaceC979990bV4
    public final void LJIIL(InterfaceC973680bKt context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
    }

    @Override // X.InterfaceC979990bV4
    public final void LJIILIIL(final PopupDataStruct data) {
        C1B2O fragment;
        Integer popAvoidType;
        CommonDataStruct commonData;
        String sceneSchema;
        Integer numValueOf;
        Context contextRequireContext;
        C1B2O fragment2;
        NearbyPageType pageType;
        C781300Ue5 c781300Ue5LIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC973680bKt interfaceC973680bKt = this.LIZIZ;
        if (interfaceC973680bKt != null && (fragment = interfaceC973680bKt.getFragment()) != null && fragment.requireContext() != null) {
            C982360bYt c982360bYt = ICommonResourceAbility.DialogVoidType.Companion;
            CommonDataStruct commonData2 = data.getCommonData();
            LynxInitDataWrapper lynxInitDataWrapperFromString = null;
            if (commonData2 != null) {
                popAvoidType = commonData2.getPopAvoidType();
            } else {
                popAvoidType = null;
            }
            int iLIZIZ = C547560LSt.LIZIZ(ICommonResourceAbility.DialogVoidType.COLD_START.getCode(), popAvoidType);
            c982360bYt.getClass();
            ICommonResourceAbility.DialogVoidType dialogVoidTypeLIZ = C982360bYt.LIZ(iLIZIZ);
            ICommonResourceAbility iCommonResourceAbility = this.LIZ;
            if ((iCommonResourceAbility != null && (c781300Ue5LIZIZ = iCommonResourceAbility.LIZIZ(dialogVoidTypeLIZ, "dialog", "common_dialog")) != null && !c781300Ue5LIZIZ.LIZ) || (commonData = data.getCommonData()) == null || (sceneSchema = commonData.getSceneSchema()) == null) {
                return;
            }
            Uri.Builder builderBuildUpon = Uri.parse(sceneSchema).buildUpon();
            InterfaceC973680bKt interfaceC973680bKt2 = this.LIZIZ;
            if (interfaceC973680bKt2 != null && (pageType = interfaceC973680bKt2.getPageType()) != null) {
                Map<String, NearbyPageType> map = C979750bUg.LIZ;
                numValueOf = Integer.valueOf(pageType.getServerCode());
            } else {
                numValueOf = null;
            }
            builderBuildUpon.appendQueryParameter("life_mall_page_type", String.valueOf(C547560LSt.LIZIZ(NearbyPageType.TAB_GROUP_BUY.getServerCode(), numValueOf)));
            builderBuildUpon.appendQueryParameter("life_mall_pop_avoid_type", String.valueOf(dialogVoidTypeLIZ.getCode()));
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            InterfaceC973680bKt interfaceC973680bKt3 = this.LIZIZ;
            if (interfaceC973680bKt3 != null && (fragment2 = interfaceC973680bKt3.getFragment()) != null) {
                contextRequireContext = fragment2.requireContext();
            } else {
                contextRequireContext = null;
            }
            Intrinsics.checkNotNull(contextRequireContext);
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            String rawExposeData = data.getCommonData().getRawExposeData();
            if (rawExposeData != null) {
                lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(rawExposeData);
            }
            routerOpenConfig.setLynxInitData(lynxInitDataWrapperFromString);
            routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0bbk
                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    NearbyC2BaseFragment nearbyC2BaseFragment;
                    InterfaceC981300bXB interfaceC981300bXB;
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC973680bKt interfaceC973680bKt4 = this.LIZIZ;
                    C1B2O fragment3 = null;
                    if (interfaceC973680bKt4 != null) {
                        fragment3 = interfaceC973680bKt4.getFragment();
                    }
                    if ((fragment3 instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment3) != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
                        interfaceC981300bXB.ND0(false);
                    }
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    Boolean boolValueOf;
                    NearbyC2BaseFragment nearbyC2BaseFragment;
                    InterfaceC981300bXB interfaceC981300bXB;
                    String objectType;
                    String objectIndex;
                    C1B2O fragment3;
                    Context contextRequireContext2;
                    String objectSvrData;
                    List<String> actions;
                    Intrinsics.checkNotNullParameter(component, "component");
                    FrequencyInfo frequencyInfo = data.getCommonData().getFrequencyInfo();
                    C1B2O fragment4 = null;
                    if (frequencyInfo != null && (actions = frequencyInfo.getActions()) != null) {
                        String lowerCase = "EXPOSE".toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        boolValueOf = Boolean.valueOf(actions.contains(lowerCase));
                    } else {
                        boolValueOf = null;
                    }
                    if (C547560LSt.LIZLLL(boolValueOf, false)) {
                        ImpressionData.Type type = ImpressionData.Type.EXPOSE;
                        FrequencyInfo frequencyInfo2 = data.getCommonData().getFrequencyInfo();
                        if (frequencyInfo2 != null) {
                            objectType = frequencyInfo2.getObjectType();
                        } else {
                            objectType = null;
                        }
                        String strLJFF = C547560LSt.LJFF(objectType);
                        FrequencyInfo frequencyInfo3 = data.getCommonData().getFrequencyInfo();
                        if (frequencyInfo3 != null) {
                            objectIndex = frequencyInfo3.getObjectIndex();
                        } else {
                            objectIndex = null;
                        }
                        String str = "";
                        if (objectIndex == null) {
                            objectIndex = "";
                        }
                        FrequencyInfo frequencyInfo4 = data.getCommonData().getFrequencyInfo();
                        if (frequencyInfo4 != null && (objectSvrData = frequencyInfo4.getObjectSvrData()) != null) {
                            str = objectSvrData;
                        }
                        C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLJFF, objectIndex, str), 8);
                        InterfaceC973680bKt interfaceC973680bKt4 = this.LIZIZ;
                        if (interfaceC973680bKt4 != null && (fragment3 = interfaceC973680bKt4.getFragment()) != null && (contextRequireContext2 = fragment3.requireContext()) != null) {
                            MsgUploadManager.LIZ.LIZIZ(contextRequireContext2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
                        }
                    }
                    InterfaceC973680bKt interfaceC973680bKt5 = this.LIZIZ;
                    if (interfaceC973680bKt5 != null) {
                        fragment4 = interfaceC973680bKt5.getFragment();
                    }
                    if ((fragment4 instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment4) != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
                        interfaceC981300bXB.ND0(true);
                    }
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }
            });
            bulletSdk.open(contextRequireContext, uriBuild, routerOpenConfig, "default_bid");
        }
    }
}
