package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.AnonymousClass0961;
import X.C09CC;
import X.C1389190m94;
import X.C1399080mP1;
import X.C1399990mQU;
import X.C1400110mQg;
import X.C2337208z1;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uni.UniOSeekBar;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS37S0500000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes24.dex */
public final class PreviewSeekBarPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public final OSeekbarPaymentPreviewDrawer c;

    public final C1399990mQU LLJJL() {
        return (C1399990mQU) this.b.getValue();
    }

    public final C1389190m94 LLJL() {
        return (C1389190m94) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewSeekBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 691));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 690));
        this.c = new OSeekbarPaymentPreviewDrawer();
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0mQg] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) throws JSONException {
        int i;
        int i2;
        if (hasBind()) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4i__res_0x7f0ac620);
        if (PreviewTimeConfigStyle.LIZ()) {
            Intrinsics.checkNotNull(viewGroup);
            UtilityKotlinExtentionsKt.setVisibilityGone(viewGroup);
            return;
        }
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        if (zIsNightMode) {
            i = R.color.__res_0x7f06165d;
        } else {
            i = R.color.__res_0x7f06165e;
        }
        int iLIZ = ExtKt.LIZ(i);
        if (zIsNightMode) {
            i2 = R.color.__res_0x7f06165b;
        } else {
            i2 = R.color.__res_0x7f06165c;
        }
        int iLIZ2 = ExtKt.LIZ(i2);
        OSeekbarConfig oSeekbarConfig = new OSeekbarConfig();
        SeekbarConfig defaultSeekbarStyle = oSeekbarConfig.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null) {
            defaultSeekbarStyle.getThumbConfig().setColor(iLIZ);
            defaultSeekbarStyle.getProgressConfig().setColor(iLIZ2);
            defaultSeekbarStyle.getBackgroundConfig().setColor(ExtKt.LIZ(R.color.BGInput));
        }
        SeekbarConfig dragSeekbarStyle = oSeekbarConfig.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null) {
            dragSeekbarStyle.getThumbConfig().setColor(iLIZ);
            dragSeekbarStyle.getProgressConfig().setColor(iLIZ2);
            dragSeekbarStyle.getProgressConfig().setAlpha(-1);
            dragSeekbarStyle.getBackgroundConfig().setColor(ExtKt.LIZ(R.color.BGInput));
            dragSeekbarStyle.getBackgroundConfig().setAlpha(-1);
        }
        SeekbarConfig activeSeekbarStyle = oSeekbarConfig.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null) {
            activeSeekbarStyle.getThumbConfig().setColor(iLIZ);
            activeSeekbarStyle.getThumbConfig().setAlpha(-1);
            activeSeekbarStyle.getProgressConfig().setColor(iLIZ2);
            activeSeekbarStyle.getProgressConfig().setAlpha(-1);
            activeSeekbarStyle.getBackgroundConfig().setColor(ExtKt.LIZ(R.color.BGInput));
            activeSeekbarStyle.getBackgroundConfig().setAlpha(-1);
        }
        List<AbsSeekBarDrawer> drawers = oSeekbarConfig.getSeekbarConfig().getDrawers();
        if (drawers != null) {
            drawers.add(this.c);
        }
        oSeekbarConfig.getSeekbarConfig().setResumePlayAfterDrag(true);
        oSeekbarConfig.getSeekbarConfig().setEnableTimeOut(true);
        oSeekbarConfig.setUseTimeDesc(false);
        oSeekbarConfig.setUseChapter(false);
        oSeekbarConfig.setUseFramePreview(false);
        Intrinsics.checkNotNull(viewGroup);
        UniOSeekBar uniOSeekBar = new UniOSeekBar(viewGroup, oSeekbarConfig);
        C2337208z1 vm = uniOSeekBar.getVM();
        if (vm == null) {
            return;
        }
        ?? r12 = new C09CC() { // from class: X.0mQg
            @Override // X.C09CC
            public final InterfaceC1399020mOv getSeekbarPlayerModel() {
                return null;
            }

            @Override // X.C09CC
            public final OISeekbarModel getSeekbarModel() {
                return new C1399080mP1();
            }
        };
        uniOSeekBar.bind(new C1399080mP1(), null);
        vm.d.observe(getQContext().lifecycleOwner(), new AnonymousClass0961(new ALambdaS913S0100000_29(this, 525)));
        vm.a.observe(getQContext().lifecycleOwner(), new AnonymousClass0961(new ALambdaS502S0200000_29(this, vm, 75)));
        LLJJL().f.observe(getQContext().lifecycleOwner(), new AnonymousClass0961(new ALambdaS502S0200000_29(this, vm, 76)));
        LLJL().p.observe(getQContext().lifecycleOwner(), new AnonymousClass0961(new ALambdaS37S0500000_29(oSeekbarConfig, this, vm, uniOSeekBar, (C1400110mQg) r12, 1)));
    }
}
