package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C10724041f;
import X.C1386805Od;
import X.C1689120twp;
import X.C2384121IEl;
import X.C817760Vvn;
import X.C850300XHd;
import X.C850490XHw;
import X.InterfaceC1341470ku6;
import Y.AObserverS250S0100000_20;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.ugc.aweme.InteractControl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class AlbumCollectPresenter extends QFragmentPresenter implements InterfaceC1341470ku6 {
    public DuxButton a;
    public DuxPopover b;
    public boolean c;
    public final CollectActionPresenter d;
    public final Lazy e;
    public AlbumQModel f;
    public int g;
    public Aweme h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.d.unBindView();
        DuxPopover duxPopover = this.b;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    public final void LLJJL() {
        C2384121IEl albumInfo;
        int i;
        MetaInfo2 value = ((C850300XHd) this.e.getValue()).d.getValue();
        if (value != null && (albumInfo = value.getAlbumInfo()) != null) {
            if (albumInfo.LJIJJLI == 1) {
                i = 1;
            } else {
                i = 0;
            }
            InteractControl interactControl = albumInfo.LJJIIZI;
            if (interactControl != null && !interactControl.canCollect && i == 0) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, getQContext().context(), "暂不支持收藏", null, null, 0, true, null, false, 220, null);
                return;
            }
            this.g = i ^ 1;
            this.c = true;
            this.d.sendRequest(7, albumInfo.LIZ, Integer.valueOf(this.g));
            if (i == 0) {
                FragmentActivity activity = getQContext().activity();
                String str = C850490XHw.LJII(this).get("previous_page");
                String str2 = C850490XHw.LJII(this).get("enter_from");
                Intrinsics.checkNotNullParameter(activity, "activity");
                ILVTService iLVTServiceLJJI = LVTServiceImpl.LJJI();
                if (iLVTServiceLJJI.LJIJJ()) {
                    iLVTServiceLJJI.LJIJJLI(activity, str, str2);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumCollectPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = new CollectActionPresenter();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 516));
        this.g = 1;
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        this.c = false;
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, getQContext().context(), C817760Vvn.LJFF(R.string.__res_0x7f111588), null, null, 0, true, null, false, 220, null);
    }

    public void LLJL(boolean z) {
        if (z) {
            DuxButton duxButton = this.a;
            if (duxButton != null) {
                duxButton.setText(C817760Vvn.LJFF(R.string.__res_0x7f111a19));
            }
            DuxButton duxButton2 = this.a;
            if (duxButton2 != null) {
                duxButton2.setIcon(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f082f0e));
            }
            DuxButton duxButton3 = this.a;
            if (duxButton3 != null) {
                duxButton3.setIconTintResource(R.color.Secondary);
                return;
            }
            return;
        }
        DuxButton duxButton4 = this.a;
        if (duxButton4 != null) {
            duxButton4.setText(C817760Vvn.LJFF(R.string.__res_0x7f1154fc));
        }
        DuxButton duxButton5 = this.a;
        if (duxButton5 != null) {
            duxButton5.setIcon(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f082f15));
        }
        DuxButton duxButton6 = this.a;
        if (duxButton6 == null) {
            return;
        }
        duxButton6.setIconTintResource(R.color.TextPrimary);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!hasBind() && (qModel instanceof AlbumQModel)) {
            this.f = (AlbumQModel) qModel;
            this.a = (DuxButton) getQuery().find(R.id.cgh).viewNullable();
            View viewViewNullable = getQuery().find(R.id._5g0_res_0x7f0acf0a).viewNullable();
            this.d.LJJ(this);
            ((C850300XHd) this.e.getValue()).d.observe(getQContext().lifecycleOwner(), new C1386805Od(new ALambdaS493S0200000_20(this, viewViewNullable, 67)));
            C850490XHw.LJIIIZ(this).f.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 27));
        }
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        C2384121IEl albumInfo;
        this.c = false;
        MetaInfo2 value = ((C850300XHd) this.e.getValue()).d.getValue();
        if (value != null && (albumInfo = value.getAlbumInfo()) != null) {
            int i = this.g;
            String requestId = null;
            if (i == 0) {
                albumInfo.LJIJJLI = 0;
                LLJL(false);
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, getQContext().context(), "已取消收藏", null, null, 0, true, null, false, 220, null);
                Aweme aweme = this.h;
                if (aweme != null) {
                    requestId = aweme.getRequestId();
                }
                C1689120twp.LIZLLL(this.h, requestId, C850490XHw.LJII(this), false);
                return;
            }
            if (i != 1) {
                return;
            }
            albumInfo.LJIJJLI = 1;
            LLJL(true);
            AlbumQModel albumQModel = this.f;
            if (albumQModel != null && albumQModel.d) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, getQContext().context(), C817760Vvn.LJFF(R.string.__res_0x7f1154fd), null, null, 0, true, null, false, 220, null);
            } else {
                DuxPopover duxPopover = this.b;
                if (duxPopover != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                }
                DuxButton duxButton = this.a;
                if (duxButton != null) {
                    DuxPopover.Builder builder = new DuxPopover.Builder(getQContext().activity());
                    builder.setUseDefaultView(false);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f0601d2));
                    builder.LJJIIJZLJL = true;
                    C10724041f c10724041f = new C10724041f(getQContext().context());
                    c10724041f.setClickListener(new ALambdaS851S0100000_20(this, 517));
                    builder.setView(c10724041f);
                    builder.setOutSideTouchable(true);
                    builder.LIZ(48);
                    DuxPopover duxPopoverBuild = builder.build();
                    duxPopoverBuild.setElevation(100.0f);
                    PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, duxButton, 48, true, 0.0f, 0, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
                    this.b = duxPopoverBuild;
                }
            }
            Aweme aweme2 = this.h;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            }
            C1689120twp.LIZLLL(this.h, requestId, C850490XHw.LJII(this), true);
        }
    }
}
