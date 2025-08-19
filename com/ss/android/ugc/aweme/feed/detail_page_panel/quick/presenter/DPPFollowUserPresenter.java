package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter;

import X.C08CP;
import X.C1225190hsY;
import X.C1328290kYq;
import X.C1328330kYu;
import X.C19315810an;
import X.C19471010zp;
import X.C2369521HiV;
import X.C556160Lkp;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class DPPFollowUserPresenter extends C1225190hsY implements InterfaceC19359610hr {
    public DuxButton s;

    /* renamed from: t, reason: collision with root package name */
    public View f9857t;
    public InterfaceC19319110bK u;
    public final AObjectS144S0100000_4 v = new AObjectS144S0100000_4(this, 36);

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(FollowStatus followStatus) {
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        getQuery().LJJ(new ALambdaS835S0100000_4(this, 213));
        EventBusWrapper.unregister(this);
    }

    public final void LJJJLL() {
        User author;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (author = awemeLJJIJLIJ.getAuthor()) == null) {
            return;
        }
        if (!awemeLJJIJLIJ.isAwemeFromXiGua() && !AccountProxyService.userService().isMe(author.getUid())) {
            DuxButton duxButton = this.s;
            if (duxButton != null) {
                duxButton.endLoading();
            }
            if (C19315810an.LIZIZ(author)) {
                DuxButton duxButton2 = this.s;
                if (duxButton2 != null) {
                    duxButton2.setText("已关注");
                }
                DuxButton duxButton3 = this.s;
                if (duxButton3 != null) {
                    duxButton3.LIZ(C2369521HiV.LIZJ.LIZIZ());
                    return;
                }
                return;
            }
            if (C19315810an.LJFF(author)) {
                DuxButton duxButton4 = this.s;
                if (duxButton4 != null) {
                    duxButton4.setText("关注");
                }
                DuxButton duxButton5 = this.s;
                if (duxButton5 == null) {
                    return;
                }
                duxButton5.LIZ(C2369521HiV.LIZJ.LJ());
                return;
            }
            if (!C19315810an.LJIIIIZZ(author)) {
                return;
            }
            DuxButton duxButton6 = this.s;
            if (duxButton6 != null) {
                duxButton6.setText("关注中");
            }
            DuxButton duxButton7 = this.s;
            if (duxButton7 == null) {
                return;
            }
            duxButton7.LIZ(C2369521HiV.LIZJ.LIZIZ());
            return;
        }
        DuxButton duxButton8 = this.s;
        if (duxButton8 != null) {
            duxButton8.setVisibility(8);
        }
        View view = this.f9857t;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVisitorEvent(C1328290kYq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1328330kYu.LIZIZ.LJII(event, LJJIJLIJ(), new ALambdaS835S0100000_4(this, 214));
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception exc) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowFail: ");
        if (exc != null) {
            string = exc.toString();
        } else {
            string = null;
        }
        sb.append(string);
        String str = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(str, "str");
        DuxButton duxButton = this.s;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        DuxButton duxButton2 = this.s;
        if (duxButton2 != null) {
            DuxToast.showText(duxButton2.getContext(), R.string.__res_0x7f116154);
        }
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        super.LJJJJJL(qModel);
        this.s = (DuxButton) LJJJJLI(R.id.gg6);
        this.f9857t = LJJJJLI(R.id.gga);
        DuxButton duxButton = this.s;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS18S0200000_4(duxButton, this, 140));
        }
        if (this.u == null) {
            this.u = C19471010zp.LIZIZ.LIZJ();
        }
        InterfaceC19319110bK interfaceC19319110bK = this.u;
        if (interfaceC19319110bK != null) {
            interfaceC19319110bK.LJIIIZ(this);
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS888S0100000_4(this, 202)), this.v);
        EventBusWrapper.register(this);
        LJJJLL();
    }
}
