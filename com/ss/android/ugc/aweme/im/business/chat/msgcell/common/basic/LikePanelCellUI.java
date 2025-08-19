package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.AbstractC1707130uPs;
import X.C05I4;
import X.C1706980uPd;
import X.C1707170uPw;
import X.C1707230uQ2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.business.readedpage.lazy.DmLikeExprViewWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LikePanelCellUI extends AbsCellUI<LikePanelState> {
    public C1707170uPw likeExprView;
    public ViewStub mViewStub;
    public final C1706980uPd elementFactory = new C1706980uPd();
    public final Lazy listLogicApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 429));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.i08;
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) UExKt.dp(4);
        layoutParams.bottomMargin = (int) UExKt.dp(4);
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewStub viewStub = this.mViewStub;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
            viewStub = null;
        }
        this.likeExprView = new C1707170uPw(viewStub);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.mViewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1aa9);
        ViewStub viewStub2 = this.mViewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
            return null;
        }
        return viewStub2;
    }

    private final void initView(Context context, LikePanelState likePanelState) {
        if (likePanelState.getLikeClickInteractor() != null && likePanelState.getLikeAndReadJumpInteractor() != null && likePanelState.getLikePanelShowExpandInteractor() != null && likePanelState.getHadesRoom() != null) {
            LikeClickInteractor likeClickInteractor = likePanelState.getLikeClickInteractor();
            C1707170uPw c1707170uPw = this.likeExprView;
            C1707170uPw c1707170uPw2 = null;
            if (c1707170uPw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
                c1707170uPw = null;
            }
            likeClickInteractor.LIZIZ = c1707170uPw;
            AbstractC1707130uPs hadesRoom = likePanelState.getHadesRoom();
            C1707170uPw c1707170uPw3 = this.likeExprView;
            if (c1707170uPw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
                c1707170uPw3 = null;
            }
            hadesRoom.LJ = c1707170uPw3;
            C1707230uQ2 c1707230uQ2LIZIZ = this.elementFactory.LIZIZ(context, likePanelState.getLikeClickInteractor(), likePanelState.getLikeAndReadJumpInteractor(), likePanelState.getLikePanelShowExpandInteractor());
            C1707170uPw c1707170uPw4 = this.likeExprView;
            if (c1707170uPw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
            } else {
                c1707170uPw2 = c1707170uPw4;
            }
            this.elementFactory.getClass();
            c1707170uPw2.LIZJ(R.layout.__res_0x7f0d1ae8, c1707230uQ2LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LikePanelState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LikePanelState state, int i, List<? extends Object> payloads) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        C1707170uPw c1707170uPw = null;
        if (state.getData() != null) {
            Boolean boolIsSender = state.isSender();
            if (boolIsSender != null) {
                boolean zBooleanValue = boolIsSender.booleanValue();
                C1707170uPw c1707170uPw2 = this.likeExprView;
                if (c1707170uPw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
                    c1707170uPw2 = null;
                }
                c1707170uPw2.a = zBooleanValue;
                C1707170uPw c1707170uPw3 = this.likeExprView;
                if (c1707170uPw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
                    c1707170uPw3 = null;
                }
                int i3 = 8388613;
                if (zBooleanValue) {
                    i2 = 8388613;
                } else {
                    i2 = 8388611;
                }
                LinearLayout linearLayout = (LinearLayout) c1707170uPw3.getParentView();
                if (linearLayout != null) {
                    linearLayout.setGravity(i2);
                }
                initView(getMHolderContext().getContext(), state);
                C1707170uPw c1707170uPw4 = this.likeExprView;
                if (c1707170uPw4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
                    c1707170uPw4 = null;
                }
                c1707170uPw4.LJFF(state.getData());
                ListLogicApi listLogicApi = getListLogicApi();
                if (listLogicApi != null && listLogicApi.supportThread()) {
                    C1707170uPw c1707170uPw5 = this.likeExprView;
                    if (c1707170uPw5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
                    } else {
                        c1707170uPw = c1707170uPw5;
                    }
                    if (!zBooleanValue) {
                        i3 = 8388611;
                    }
                    c1707170uPw.LJ(i3);
                    return;
                }
                return;
            }
            return;
        }
        if (state.getShowGuide()) {
            initView(getMHolderContext().getContext(), state);
            C1707170uPw c1707170uPw6 = this.likeExprView;
            if (c1707170uPw6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
            } else {
                c1707170uPw = c1707170uPw6;
            }
            c1707170uPw.LJI();
            return;
        }
        C1707170uPw c1707170uPw7 = this.likeExprView;
        if (c1707170uPw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeExprView");
        } else {
            c1707170uPw = c1707170uPw7;
        }
        DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) c1707170uPw.getParentView();
        if (dmLikeExprViewWrapper == null) {
            return;
        }
        dmLikeExprViewWrapper.setVisibility(8);
        dmLikeExprViewWrapper.d = 0;
    }
}
