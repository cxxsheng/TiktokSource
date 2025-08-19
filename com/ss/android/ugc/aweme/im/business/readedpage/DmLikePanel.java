package com.ss.android.ugc.aweme.im.business.readedpage;

import X.AbstractC1707130uPs;
import X.AbstractC1707180uPx;
import X.C0ITK;
import X.C0LLM;
import X.C0UVH;
import X.C1702090uHk;
import X.C1706980uPd;
import X.C1707000uPf;
import X.C1707030uPi;
import X.C1707110uPq;
import X.C1707170uPw;
import X.C1707200uPz;
import X.C1728220uxt;
import X.C20456814uR;
import X.C778050UXg;
import X.InterfaceC1449805fB;
import X.InterfaceC1702130uHo;
import X.InterfaceC1702280uI3;
import X.InterfaceC1706970uPc;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.business.readedpage.lazy.DmLikeExprViewWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DmLikePanel implements InterfaceC1702130uHo {
    public static final /* synthetic */ int k = 0;
    public final C1707170uPw a;
    public final C1702090uHk b;
    public final InterfaceC1702280uI3 c;
    public final Context d;
    public AbstractC1707130uPs e;
    public LikeClickInteractor f;
    public InterfaceC1449805fB g;
    public final Lazy h;
    public final C1706980uPd i;
    public boolean j;

    @Override // X.InterfaceC1702220uHx
    public final void LIZ() {
        LikeClickInteractor likeClickInteractor = this.f;
        if (likeClickInteractor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeClickInteractor");
            likeClickInteractor = null;
        }
        likeClickInteractor.LJFF();
    }

    @Override // X.InterfaceC1702130uHo
    public final AbstractC1707130uPs getHadesRoom() {
        AbstractC1707130uPs abstractC1707130uPs = this.e;
        if (abstractC1707130uPs != null) {
            return abstractC1707130uPs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hadesRoom");
        return null;
    }

    @Override // X.InterfaceC1702430uII
    public final void forceHide() {
        this.b.getClass();
        DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) this.a.getParentView();
        if (dmLikeExprViewWrapper != null) {
            dmLikeExprViewWrapper.setVisibility(8);
            dmLikeExprViewWrapper.d = 0;
        }
    }

    @Override // X.InterfaceC1702220uHx
    public final void LIZLLL() {
        View realView;
        InterfaceC1449805fB interfaceC1449805fB = this.g;
        FragmentManager fragmentManagerLIZIZ = null;
        if (interfaceC1449805fB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeAndReadJumpInteractor");
            interfaceC1449805fB = null;
        }
        C1707170uPw c1707170uPw = this.a;
        if (c1707170uPw != null && (realView = c1707170uPw.getRealView()) != null) {
            fragmentManagerLIZIZ = C1728220uxt.LIZIZ(7, realView);
        }
        interfaceC1449805fB.LIZ(fragmentManagerLIZIZ, "", "from_has_read");
    }

    @Override // X.InterfaceC1702130uHo
    public final void unBind() {
        Message message;
        Long lValueOf;
        Message message2;
        String uuid;
        C778050UXg c778050UXgLIZ = C1707030uPi.LIZ(this.d);
        AbstractC1707180uPx abstractC1707180uPx = null;
        if (c778050UXgLIZ != null && (message2 = getHadesRoom().LIZIZ) != null && (uuid = message2.getUuid()) != null) {
            c778050UXgLIZ.a.remove(uuid);
        }
        getHadesRoom().LJII();
        LikeClickInteractor likeClickInteractor = this.f;
        if (likeClickInteractor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeClickInteractor");
            likeClickInteractor = null;
        }
        C0ITK c0itk = likeClickInteractor.LJ;
        if (c0itk != null && (message = likeClickInteractor.LIZ.LIZIZ) != null && (lValueOf = Long.valueOf(message.getMsgId())) != null) {
            lValueOf.longValue();
            c0itk.a.remove(lValueOf);
        }
        DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) this.a.getParentView();
        if (dmLikeExprViewWrapper != null && dmLikeExprViewWrapper.c) {
            AbstractC1707180uPx abstractC1707180uPx2 = dmLikeExprViewWrapper.a;
            if (abstractC1707180uPx2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                abstractC1707180uPx = abstractC1707180uPx2;
            }
            abstractC1707180uPx.LIZLLL();
        }
    }

    public final void LJ(C1706980uPd c1706980uPd) {
        if (this.j) {
            return;
        }
        this.j = true;
        Context context = this.d;
        LikeClickInteractor likeClickInteractor = this.f;
        InterfaceC1449805fB interfaceC1449805fB = null;
        if (likeClickInteractor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeClickInteractor");
            likeClickInteractor = null;
        }
        InterfaceC1449805fB interfaceC1449805fB2 = this.g;
        if (interfaceC1449805fB2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeAndReadJumpInteractor");
        } else {
            interfaceC1449805fB = interfaceC1449805fB2;
        }
        this.a.LIZJ(R.layout.__res_0x7f0d1ae8, c1706980uPd.LIZIZ(context, likeClickInteractor, interfaceC1449805fB, this.c));
        C1707170uPw c1707170uPw = this.a;
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 697);
        c1707170uPw.getClass();
        DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) c1707170uPw.getParentView();
        if (dmLikeExprViewWrapper != null) {
            dmLikeExprViewWrapper.e = aLambdaS918S0100000_34;
        }
    }

    @Override // X.InterfaceC1702220uHx
    public final void LIZJ(Float f, Float f2) {
        LikeClickInteractor likeClickInteractor = this.f;
        if (likeClickInteractor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeClickInteractor");
            likeClickInteractor = null;
        }
        likeClickInteractor.LJ();
    }

    public DmLikePanel(C1707170uPw likeExprView, C1702090uHk sendStatusManager, InterfaceC1702280uI3 likePanelShowExpandInteractor, Context itemContext) {
        Intrinsics.checkNotNullParameter(likeExprView, "likeExprView");
        Intrinsics.checkNotNullParameter(sendStatusManager, "sendStatusManager");
        Intrinsics.checkNotNullParameter(likePanelShowExpandInteractor, "likePanelShowExpandInteractor");
        Intrinsics.checkNotNullParameter(itemContext, "itemContext");
        this.a = likeExprView;
        this.b = sendStatusManager;
        this.c = likePanelShowExpandInteractor;
        this.d = itemContext;
        UIUtils.getScreenHeight(itemContext);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemContext, 703));
        C1706980uPd c1706980uPd = new C1706980uPd();
        this.i = c1706980uPd;
        this.e = new C1707200uPz(itemContext, this);
        getHadesRoom().LJ = likeExprView;
        this.f = c1706980uPd.LIZ(getHadesRoom(), likeExprView, itemContext);
        AbstractC1707130uPs hadesRoom = getHadesRoom();
        InterfaceC1706970uPc interfaceC1706970uPc = new InterfaceC1706970uPc() { // from class: X.0uPe
        };
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        this.g = new C1707110uPq(itemContext, hadesRoom, interfaceC1706970uPc);
    }

    @Override // X.InterfaceC1702430uII
    public final void refreshUI(C0UVH data, boolean z, boolean z2, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(data, "data");
        Set<Long> set = C1707000uPf.LIZ;
        if (!C1707000uPf.LIZIZ(getHadesRoom().LIZIZ, baseContent, z2)) {
            this.b.getClass();
            DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) this.a.getParentView();
            if (dmLikeExprViewWrapper != null) {
                dmLikeExprViewWrapper.setVisibility(8);
                dmLikeExprViewWrapper.d = 0;
                return;
            }
            return;
        }
        if (!data.LIZIZ()) {
            Message message = getHadesRoom().LIZIZ;
            C1707000uPf.LIZJ(message);
            C0LLM.LIZ(message, this.d);
            this.b.getClass();
            LJ(this.i);
            this.a.LJFF(data);
            return;
        }
        Message message2 = getHadesRoom().LIZIZ;
        if (message2 != null && z && C1707000uPf.LIZ(message2)) {
            LJ(this.i);
            this.a.LJI();
            return;
        }
        this.b.getClass();
        DmLikeExprViewWrapper dmLikeExprViewWrapper2 = (DmLikeExprViewWrapper) this.a.getParentView();
        if (dmLikeExprViewWrapper2 == null) {
            return;
        }
        dmLikeExprViewWrapper2.setVisibility(8);
        dmLikeExprViewWrapper2.d = 0;
    }

    @Override // X.InterfaceC1702130uHo
    public final void LIZIZ(Message msg, BaseContent baseContent, boolean z, boolean z2, boolean z3) {
        int i;
        ListLogicApi listLogicApi;
        ListLogicApi listLogicApi2;
        String uuid;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1707170uPw c1707170uPw = this.a;
        c1707170uPw.a = z2;
        int i2 = 8388613;
        if (z2) {
            i = 8388613;
        } else {
            i = 8388611;
        }
        LinearLayout linearLayout = (LinearLayout) c1707170uPw.getParentView();
        if (linearLayout != null) {
            linearLayout.setGravity(i);
        }
        AbstractC1707130uPs hadesRoom = getHadesRoom();
        hadesRoom.getClass();
        C20456814uR.LIZIZ(msg);
        hadesRoom.LJFF = z;
        int iLJI = hadesRoom.LJI(msg, baseContent, z3);
        C778050UXg c778050UXgLIZ = C1707030uPi.LIZ(this.d);
        if (c778050UXgLIZ != null) {
            Message message = getHadesRoom().LIZIZ;
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (uuid != null) {
                c778050UXgLIZ.a.put(uuid, this);
            }
        }
        ListLogicApi listLogicApi3 = (ListLogicApi) this.h.getValue();
        if (listLogicApi3 != null && listLogicApi3.supportThread()) {
            C1707170uPw c1707170uPw2 = this.a;
            if (!z2) {
                i2 = 8388611;
            }
            c1707170uPw2.LJ(i2);
        }
        if (iLJI > 0 && (listLogicApi = (ListLogicApi) this.h.getValue()) != null && listLogicApi.realGetLastInBottomOrderIndex() == msg.getOrderIndex() && (listLogicApi2 = (ListLogicApi) this.h.getValue()) != null && listLogicApi2.getInBottom()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0uPW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ListLogicApi listLogicApi4 = (ListLogicApi) this.a.h.getValue();
                    if (listLogicApi4 != null) {
                        listLogicApi4.scrollToBottom("read_state", true, null, -1);
                    }
                }
            });
        }
    }
}
