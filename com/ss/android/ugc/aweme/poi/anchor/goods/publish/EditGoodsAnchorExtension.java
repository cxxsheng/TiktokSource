package com.ss.android.ugc.aweme.poi.anchor.goods.publish;

import X.C1030040cnn;
import X.C1499200p0V;
import X.C16YH;
import X.C16YZ;
import X.C16Z9;
import X.C16ZQ;
import X.C207688168t;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.EditGoodsAnchorModel;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class EditGoodsAnchorExtension extends AbsAVPublishAnchorMobCommonExtension<EditGoodsAnchorModel> {
    public C16Z9 a;
    public AnchorPublishStruct b;
    public CommerceModel c;
    public boolean d;
    public boolean e;
    public C16ZQ g;
    public AVPublishContentType h;
    public boolean j;
    public boolean k;
    public String f = "";
    public final Lazy i = LazyKt__LazyJVMKt.lazy((EditGoodsAnchorExtension$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.poi.anchor.goods.publish.EditGoodsAnchorExtension$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "EditGoodsAnchorExtension$handler$2_invoke");
            return transmitHandler;
        }
    });

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "EditGoodsAnchorExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new EditGoodsAnchorModel();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        return LIZIZ();
    }

    public final CommerceModel LIZ() {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            return new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        return commerceModel;
    }

    public final boolean LIZIZ() {
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLJ;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(this.h) && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (listLJ = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) != null && listLJ.size() > 0 && listLJ.get(0).getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        boolean z;
        int i;
        boolean z2;
        if (this.e && LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        getExtensionMisc().getExtensionDataRepo().getGeneralExtension().setValue(Boolean.valueOf(z));
        C16Z9 c16z9 = this.a;
        Integer numValueOf = null;
        if (c16z9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z9 = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        c16z9.setVisibility(i);
        if (z && !this.k) {
            this.k = true;
            AnchorPublishStruct anchorPublishStruct = this.b;
            if (anchorPublishStruct != null && anchorPublishStruct.getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                C207688168t c207688168t = new C207688168t("add_label_btn_show");
                c207688168t.LJFF(C1499200p0V.LIZ(anchorPublishStruct, "video_edit_page"));
                c207688168t.LIZJ();
            }
            if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            AnchorPublishStruct anchorPublishStruct2 = this.b;
            if (anchorPublishStruct2 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z2, numValueOf, false, null, 12, null);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onStickyAnchor(final C1030040cnn c1030040cnn) {
        if (c1030040cnn == null) {
            return;
        }
        EventBus.getDefault().removeStickyEvent(c1030040cnn);
        ((Handler) this.i.getValue()).post(new Runnable() { // from class: X.16ZX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onAsyncAnchor(new C16YH(c1030040cnn.LIZ));
            }
        });
    }

    public final void LIZLLL(boolean z) {
        C16Z9 c16z9 = null;
        if (z) {
            C16Z9 c16z92 = this.a;
            if (c16z92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z92 = null;
            }
            c16z92.setAlpha(1.0f);
            C16Z9 c16z93 = this.a;
            if (c16z93 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z93 = null;
            }
            c16z93.setEnable(true);
            C16Z9 c16z94 = this.a;
            if (c16z94 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z9 = c16z94;
            }
            c16z9.getLeftDrawableView().setEnabled(true);
            return;
        }
        C16Z9 c16z95 = this.a;
        if (c16z95 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z95 = null;
        }
        c16z95.setAlpha(0.5f);
        C16Z9 c16z96 = this.a;
        if (c16z96 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z96 = null;
        }
        c16z96.setEnable(false);
        C16Z9 c16z97 = this.a;
        if (c16z97 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z9 = c16z97;
        }
        c16z9.getLeftDrawableView().setEnabled(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAsyncAnchor(C16YH c16yh) {
        AnchorTransData anchorTransData;
        int i;
        if (c16yh != null && (anchorTransData = c16yh.LIZ) != null && anchorTransData.getBusinessType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            C16ZQ c16zq = this.g;
            int i2 = 1;
            if (c16zq != null && (i = c16zq.LIZ) != 0) {
                i2 = i;
            }
            getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().setValue(new AnchorTransData(anchorTransData.getFrom(), anchorTransData.getBusinessType(), anchorTransData.getAnchorContent(), anchorTransData.getTitle(), anchorTransData.getAnchorTag(), Integer.valueOf(i2), anchorTransData.getId(), anchorTransData.getAnchorIcon(), null));
            getExtensionMisc().getExtensionDataRepo().getLocationState().postValue(Boolean.FALSE);
            return;
        }
        LIZJ(getExtensionMisc());
    }

    public final void LIZJ(ExtensionMisc extensionMisc) {
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            CommerceModel commerceModel = publishExtensionDataContainer.getCommerceModel();
            if (commerceModel == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            Anchor anchor = commerceModel.getAnchor();
            if (anchor == null) {
                anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModel.setAnchor(anchor);
            Anchor anchor2 = commerceModel.getAnchor();
            if (anchor2 != null) {
                anchor2.setType(AnchorBusinessType.NO_TYPE.getTYPE());
                anchor2.setContent("");
                anchor2.setTitle("");
                anchor2.setTag("");
                anchor2.setSilentAdd(null);
                anchor2.setFrom(null);
            }
            commerceModel.setSeedId("");
            commerceModel.setSeedName("");
            publishExtensionDataContainer.setCommerceModel(commerceModel);
            publishExtensionDataContainer.Eq();
        }
        C16Z9 c16z9 = this.a;
        if (c16z9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z9 = null;
        }
        c16z9.LJI();
        LIZLLL(true);
        MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
        Boolean bool = Boolean.TRUE;
        locationState.setValue(bool);
        extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v82, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent r22, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer r23, android.os.Bundle r24, com.ss.android.ugc.aweme.services.publish.AVPublishContentType r25, com.ss.android.ugc.aweme.services.publish.PublishOutput r26, com.ss.android.ugc.aweme.services.publish.ExtensionMisc r27, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback r28) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.goods.publish.EditGoodsAnchorExtension.onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer, android.os.Bundle, com.ss.android.ugc.aweme.services.publish.AVPublishContentType, com.ss.android.ugc.aweme.services.publish.PublishOutput, com.ss.android.ugc.aweme.services.publish.ExtensionMisc, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension$Callback):void");
    }
}
