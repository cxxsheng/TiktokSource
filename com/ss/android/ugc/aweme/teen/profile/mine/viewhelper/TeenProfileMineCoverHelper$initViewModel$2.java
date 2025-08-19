package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.C10K4;
import X.C1307790k1m;
import X.C1346420l25;
import X.C2227308hI;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class TeenProfileMineCoverHelper$initViewModel$2 extends FunctionReferenceImpl implements Function1<TeenUserSelf, Unit> {
    public TeenProfileMineCoverHelper$initViewModel$2(Object obj) {
        super(1, obj, TeenProfileMineCoverHelper.class, "updateUser", "updateUser(Lcom/ss/android/ugc/aweme/teen/profile/api/model/TeenUserSelf;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TeenUserSelf teenUserSelf) {
        invoke2(teenUserSelf);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TeenUserSelf p0) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        UrlModel urlModelLIZ;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        TeenProfileMineCoverHelper teenProfileMineCoverHelper = (TeenProfileMineCoverHelper) this.receiver;
        TeenAmeBaseFragment teenAmeBaseFragment = teenProfileMineCoverHelper.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (teenAmeBaseFragment != null && (view2 = teenAmeBaseFragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z37);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (smartImageView != null) {
            UrlModel urlModelLIZIZ = C1307790k1m.LIZIZ(p0);
            if (urlModelLIZIZ == null) {
                urlModelLIZ = C1346420l25.LIZ();
                if (urlModelLIZ == null) {
                    return;
                }
            } else {
                urlModelLIZ = urlModelLIZIZ;
            }
            if (Intrinsics.areEqual(teenProfileMineCoverHelper.e, urlModelLIZ.getUri())) {
                return;
            }
            teenProfileMineCoverHelper.e = urlModelLIZ.getUri();
            TeenAmeBaseFragment teenAmeBaseFragment2 = teenProfileMineCoverHelper.a;
            if (teenAmeBaseFragment2 != null && (view = teenAmeBaseFragment2.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z37);
            }
            DraweeView draweeView = (DraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (draweeView != null) {
                GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
                if (genericDraweeHierarchy != null) {
                    genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
                UiExtKt.LIZLLL(draweeView, new ALambdaS912S0100000_28(teenProfileMineCoverHelper, 532));
            }
            UiExtKt.LJJIFFI(smartImageView, true);
            smartImageView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060056);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZ));
            if (urlModelLIZIZ == null) {
                lightenImageRequestBuilderLoad.resize(UiExtKt.LJIILIIL() / 2, UnitUtils.dp2px(100.0f));
            } else {
                lightenImageRequestBuilderLoad.resize(UiExtKt.LJIILIIL(), teenProfileMineCoverHelper.LIZLLL());
            }
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(700));
            lightenImageRequestBuilderLoad.callerId("TeenProfileMineFragment");
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }
}
