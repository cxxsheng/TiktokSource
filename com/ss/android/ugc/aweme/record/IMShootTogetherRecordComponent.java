package com.ss.android.ugc.aweme.record;

import X.AbstractC2274651Dts;
import X.C0QP9;
import X.C0R1H;
import X.C680160QfL;
import X.C680170QfM;
import X.C694950R7q;
import X.C703930Rca;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC681950QiE;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class IMShootTogetherRecordComponent extends LogicComponent<C0QP9> implements C0QP9, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final IMShootTogetherRecordComponent c;
    public final C680160QfL d;
    public final ShortVideoContext e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IMShootTogetherRecordComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        BizData bizData;
        InfiniIMShareModel infiniIMShareModel;
        ShootTogetherEntryData shootTogetherEntryData;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        C703930Rca c703930RcaOf1;
        super.onCreate();
        ComposerPassData composerPassData2 = null;
        View viewInflate = LayoutInflater.from(this.a.getActivity()).inflate(R.layout.__res_0x7f0d20ed, (ViewGroup) null);
        C0R1H c0r1h = (C0R1H) this.d.getValue(this, f[0]);
        if (c0r1h != null && (c703930RcaOf1 = c0r1h.Of1()) != null) {
            Intrinsics.checkNotNull(viewInflate);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = UnitUtils.dp2px(220.0d);
            C694950R7q.LIZ(c703930RcaOf1, viewInflate, layoutParams);
        }
        ThreadExtensionKt.LIZIZ(AFLambdaS309S0000000_12.get$arr$(385));
        Creation creation = this.e.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
        }
        if ((composerPassData2 instanceof InfiniIMShareModel) && (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) != null && (shootTogetherEntryData = infiniIMShareModel.getShootTogetherEntryData()) != null) {
            whenReady(this, InterfaceC692890Qzs.class, new ALambdaS489S0200000_16(this, shootTogetherEntryData, 146));
            whenReady(this, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(shootTogetherEntryData, 351));
        }
    }

    public IMShootTogetherRecordComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
        this.e = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
    }
}
