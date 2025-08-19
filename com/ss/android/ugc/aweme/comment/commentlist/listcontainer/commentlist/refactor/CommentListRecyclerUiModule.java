package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor;

import X.AbstractC1044100dAT;
import X.AbstractC1045160dCB;
import X.C012T;
import X.C08TW;
import X.C0G0D;
import X.C1032790csE;
import X.C1037980d0b;
import X.C1040090d40;
import X.C1041110d5e;
import X.C1041130d5g;
import X.C1042140d7J;
import X.C1042830d8Q;
import X.C1043210d92;
import X.C1043270d98;
import X.C1043620d9h;
import X.C1043650d9k;
import X.C1043750d9u;
import X.C1043790d9y;
import X.C1043800d9z;
import X.C1043910dAA;
import X.C1044120dAV;
import X.C1044520dB9;
import X.C1044570dBE;
import X.C1044620dBJ;
import X.C1044720dBT;
import X.C1044780dBZ;
import X.C1044850dBg;
import X.C1044910dBm;
import X.C1044980dBt;
import X.C1045060dC1;
import X.C1045080dC3;
import X.C1045090dC4;
import X.C1045260dCL;
import X.C1045480dCh;
import X.C1045850dDI;
import X.C1045880dDL;
import X.C1046360dE7;
import X.C1046400dEB;
import X.C1047100dFJ;
import X.C1047160dFP;
import X.C1047890dGa;
import X.C1050390dKc;
import X.C1051100dLl;
import X.C1052020dNF;
import X.C1052960dOl;
import X.C1053000dOp;
import X.C1054680dRX;
import X.C1056400dUJ;
import X.C1063240dfL;
import X.C10W7;
import X.C1680806bL;
import X.C2304211F1c;
import X.C244600qH;
import X.C508440Jq3;
import X.C819590Vyk;
import X.C895003Uz;
import X.InterfaceC1039160d2V;
import X.InterfaceC1040120d43;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044450dB2;
import X.InterfaceC1044810dBc;
import X.InterfaceC1044830dBe;
import X.InterfaceC1050950dLW;
import X.InterfaceC374110Ees;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListRecyclerUiModule;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAllReplyItem;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct;
import com.ss.android.ugc.aweme.comment.model.NormalCommentItem;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.popview.OnCommentListShowTrigger;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.util.CommentUserCallbackType;
import com.ss.android.ugc.aweme.comment.util.CommentUserServiceDelegate;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentRecyclerView;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForDiggBuryChain;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS200S1100000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentListRecyclerUiModule extends UIModule<CommentListModuleState, CommentListRecyclerViewModel> implements InterfaceC1044810dBc {
    public final CommentListRecyclerViewModel e;
    public final FragmentActivity f;
    public final Fragment g;
    public RecyclerView h;
    public final C1043750d9u i;
    public final DmtStatusView j;
    public CommentOrientationViewModel k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8973m;
    public final C1044980dBt n;
    public final WeakHandler o;

    @Override // X.InterfaceC1044810dBc
    public final RecyclerView getRecyclerView() {
        return this.h;
    }

    @Override // X.InterfaceC1044810dBc
    public final CommentRoot<?> LJIIJJI() {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            return baseCommentAdapterLJJIIJ.LLLZ();
        }
        return null;
    }

    public final InterfaceC1044450dB2 LJJIIJZLJL() {
        C1041110d5e c1041110d5e = InterfaceC1044450dB2.D2;
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.f;
        }
        c1041110d5e.getClass();
        return C1041110d5e.LIZ(lifecycleOwner);
    }

    public final VideoCommentPageParam LJJIJ() {
        return this.i.b.getValue();
    }

    public final InterfaceC1043310d9C LJJIJIIJI() {
        C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.f;
        }
        c1043210d92.getClass();
        return C1043210d92.LIZ(lifecycleOwner);
    }

    public final InterfaceC1044830dBe LJJIJIIJIL() {
        C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.f;
        }
        c1041130d5g.getClass();
        return C1041130d5g.LIZ(lifecycleOwner);
    }

    public final void LJJIL() {
        this.i.d.setValue(new C1043270d98(CommentListStatus.IDLE));
    }

    @Override // X.InterfaceC1044810dBc
    public final void LLZIL() {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.LLLLJI();
        }
    }

    public final List<ICommentItem> im() {
        return ((CommentListModuleState) this.a.bl1()).LIZ;
    }

    @Override // X.InterfaceC1044810dBc
    public final void notifyDataSetChanged() {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.notifyDataSetChanged();
        }
    }

    public final BaseCommentAdapter<ICommentItem> LJJIIJ() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (!(adapter instanceof BaseCommentAdapter)) {
            return null;
        }
        return (BaseCommentAdapter) adapter;
    }

    public final boolean LJJIJL() {
        C1045850dDI c1045850dDILIZIZ;
        Fragment fragment = this.g;
        if (fragment != null && fragment.getActivity() != null && (c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.g.getActivity())) != null) {
            return c1045850dDILIZIZ.f;
        }
        return false;
    }

    @Override // X.InterfaceC1044810dBc
    public final void Vi0() {
        if (LJJIIJ() != null && !C1044780dBZ.LJFF(im())) {
            LJJJIL(im());
        }
    }

    public final Aweme getAweme() {
        CommentRoot<?> commentRootLLLZ;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null && (commentRootLLLZ = baseCommentAdapterLJJIIJ.LLLZ()) != null) {
            return C1052020dNF.LIZIZ(commentRootLLLZ);
        }
        return null;
    }

    @Override // X.InterfaceC1044810dBc
    public final void showLoadMoreLoading() {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        FragmentActivity fragmentActivity = this.f;
        if (!(fragmentActivity instanceof FragmentActivity)) {
            fragmentActivity = null;
        }
        if (!C1040090d40.LIZ(fragmentActivity) && (baseCommentAdapterLJJIIJ = LJJIIJ()) != null) {
            baseCommentAdapterLJJIIJ.showLoadMoreLoading();
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void showLoading() {
        C1043750d9u c1043750d9u;
        MutableLiveData<C1043270d98> mutableLiveData;
        FragmentActivity fragmentActivity = this.f;
        if (!(fragmentActivity instanceof FragmentActivity)) {
            fragmentActivity = null;
        }
        if (!C1040090d40.LIZ(fragmentActivity) && (c1043750d9u = this.i) != null && (mutableLiveData = c1043750d9u.d) != null) {
            mutableLiveData.setValue(new C1043270d98(CommentListStatus.LOADING));
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final boolean Ek() {
        List<ICommentItem> data;
        if (C1044780dBZ.LJ(im()) == 0) {
            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
            List<ICommentItem> data2 = null;
            if (baseCommentAdapterLJJIIJ != null) {
                data = baseCommentAdapterLJJIIJ.getData();
            } else {
                data = null;
            }
            if (!C1044780dBZ.LJII(data)) {
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = LJJIIJ();
                if (baseCommentAdapterLJJIIJ2 != null) {
                    data2 = baseCommentAdapterLJJIIJ2.getData();
                }
                if (C1044780dBZ.LJIIIIZZ(data2)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LJJJJIZL() {
        CommentListVMData commentListVMDataFx;
        C1043750d9u c1043750d9u;
        Integer num;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI = LJJIJIIJI();
        if ((interfaceC1043310d9CLJJIJIIJI != null && (commentListVMDataFx = interfaceC1043310d9CLJJIJIIJI.Fx()) != null && (c1043750d9u = commentListVMDataFx.LJIILL) != null && (num = c1043750d9u.Z) != null && num.intValue() == 0) || C1043790d9y.LIZLLL(this.i)) {
            return;
        }
        baseCommentAdapterLJJIIJ.setShowFooter(true);
        baseCommentAdapterLJJIIJ.LLLLLLLLLL();
    }

    @Override // X.InterfaceC1044810dBc
    public final void e51() {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        List<ICommentItem> listIm = im();
        int size = listIm.size();
        for (int i = 0; i < size; i++) {
            if (listIm.get(i).getViewType() == 226 && (baseCommentAdapterLJJIIJ = LJJIIJ()) != null) {
                baseCommentAdapterLJJIIJ.notifyItemChanged(i);
            }
        }
    }

    public final void LJJJJJ() {
        boolean z;
        boolean zIsCommentClose;
        C1043270d98 c1043270d98;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        CommentRoot<?> commentRootLLLZ = baseCommentAdapterLJJIIJ.LLLZ();
        VideoCommentPageParam videoCommentPageParamLLLZIL = baseCommentAdapterLJJIIJ.LLLZIL();
        if (commentRootLLLZ != null && videoCommentPageParamLLLZIL != null && videoCommentPageParamLLLZIL.isEnableComment() && !C1047100dFJ.LIZIZ(commentRootLLLZ)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        VideoCommentPageParam videoCommentPageParamLLLZIL2 = baseCommentAdapterLJJIIJ.LLLZIL();
        if (videoCommentPageParamLLLZIL2 != null) {
            zIsCommentClose = videoCommentPageParamLLLZIL2.isCommentClose();
        } else {
            zIsCommentClose = false;
        }
        if (z2) {
            c1043270d98 = new C1043270d98(CommentListStatus.FORBID_COMMENT);
        } else if (zIsCommentClose) {
            c1043270d98 = new C1043270d98(CommentListStatus.CLOSE_COMMENT);
        } else {
            c1043270d98 = new C1043270d98(CommentListStatus.EMPTY);
            c1043270d98.LIZIZ = C244600qH.LIZ;
            c1043270d98.LIZJ = false;
            c1043270d98.LIZLLL = baseCommentAdapterLJJIIJ.LLLZ();
        }
        this.i.d.setValue(c1043270d98);
    }

    @Override // X.InterfaceC1044810dBc
    public final void Xt0(List<? extends ICommentItem> list) {
        LJJJIL(list);
        this.f8973m = true;
    }

    @Override // X.InterfaceC1044810dBc
    public final void Ec0(C1043270d98 c1043270d98) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.LLZZZZ(c1043270d98);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void G20(boolean z) {
        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC1044830dBeLJJIJIIJIL != null) {
            interfaceC1044830dBeLJJIJIIJIL.mi(0, false);
        }
        if (z) {
            LJJIL();
        }
    }

    public final void LJJIJLIJ(int i) {
        VM vm = this.a;
        C08TW c1045060dC1 = new C1045060dC1(i);
        vm.getClass();
        vm.cl1(c1045060dC1);
    }

    @Override // X.InterfaceC1044810dBc
    public final void LJJJJJL(boolean z) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.setShowFooter(z);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void mU(User user) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.e(user);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void showLoadMoreError(Exception exc) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.showLoadMoreError();
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void A1(CommentRoot<?> commentRoot) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.LLZZJLIL(commentRoot);
        }
        ((CommentListRecyclerViewModel) this.a).A1(commentRoot);
    }

    @Override // X.InterfaceC1044810dBc
    public final void Nk0(boolean z) throws NumberFormatException {
        CommentAdapterMobs commentAdapterMobsLLLLZLLLI;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.LLZLL(z);
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = LJJIIJ();
        if (baseCommentAdapterLJJIIJ2 != null && (commentAdapterMobsLLLLZLLLI = baseCommentAdapterLJJIIJ2.LLLLZLLLI()) != null) {
            commentAdapterMobsLLLLZLLLI.LJI(z);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void Av0(String str) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        new C1045090dC4(null, str, ((CommentListRecyclerViewModel) this.a).h.getSessionId(), null, 9).LIZ();
        if (baseCommentAdapterLJJIIJ.getBasicItemCount() == 0) {
            baseCommentAdapterLJJIIJ.setShowFooter(false);
            baseCommentAdapterLJJIIJ.notifyItemRemoved(0);
            LJJJJJ();
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void Dt(List<String> list) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        if (list != null && (baseCommentAdapterLJJIIJ = LJJIIJ()) != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                baseCommentAdapterLJJIIJ.notifyItemChanged(((CommentListRecyclerViewModel) this.a).Cr0(it.next()));
            }
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void JI(int i) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        LJJIJLIJ(i);
        for (ICommentItem iCommentItem : baseCommentAdapterLJJIIJ.getData()) {
            Intrinsics.checkNotNullExpressionValue(iCommentItem, "next(...)");
            int viewType = iCommentItem.getViewType();
            if (viewType == 1 || viewType == 2 || viewType == 0 || viewType == 10 || viewType == 12) {
                return;
            }
        }
        baseCommentAdapterLJJIIJ.setShowFooter(false);
        LJJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        RecyclerView recyclerView;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (rootView instanceof RecyclerView) {
            this.h = (RecyclerView) rootView;
        } else {
            InterfaceC1039160d2V interfaceC1039160d2V = (InterfaceC1039160d2V) this.a.al1(InterfaceC1039160d2V.class);
            if (interfaceC1039160d2V != null && (recyclerView = interfaceC1039160d2V.getRecyclerView()) != null) {
                this.h = recyclerView;
            }
        }
        VideoCommentPageParam value = this.i.b.getValue();
        if (value != null && (baseCommentAdapterLJJIIJ = LJJIIJ()) != null) {
            baseCommentAdapterLJJIIJ.a(value);
        }
    }

    public final void LJJIZ(C1044910dBm c1044910dBm) {
        CommentRoot<?> commentRootLLLZ;
        String str = this.i.f2843X;
        if (str != null) {
            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
            if (baseCommentAdapterLJJIIJ != null) {
                commentRootLLLZ = baseCommentAdapterLJJIIJ.LLLZ();
            } else {
                commentRootLLLZ = null;
            }
            if (C1043790d9y.LIZIZ(LJJIJ(), commentRootLLLZ)) {
                CommentService.LIZ.getClass();
                CommentColorMode commentColorModeLLIL = CommentServiceImpl.LLLL().LLIL(this.f);
                if (commentColorModeLLIL == null) {
                    commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
                }
                C1043790d9y.LIZ(c1044910dBm, str, commentColorModeLLIL, new ALambdaS200S1100000_24(this, str, 1));
                return;
            }
        }
        c1044910dBm.LIZIZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f11226e);
    }

    public final void LJJJIL(List<? extends ICommentItem> list) {
        CharSequence text;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        if (list != null && C1044780dBZ.LJIIIIZZ(list)) {
            this.i.g.setValue(Boolean.TRUE);
            LJJIL();
            C1044910dBm c1044910dBm = new C1044910dBm();
            if (C1045080dC3.LIZ(this.f)) {
                text = this.f.getText(R.string.__res_0x7f11166e);
            } else {
                text = C244600qH.LIZ;
            }
            c1044910dBm.LIZIZ = text;
            this.i.e.setValue(c1044910dBm);
            baseCommentAdapterLJJIIJ.setShowFooter(true);
            baseCommentAdapterLJJIIJ.LLLLLLLLLL();
            if (baseCommentAdapterLJJIIJ.getItemCount() > 0) {
                baseCommentAdapterLJJIIJ.notifyItemChanged(baseCommentAdapterLJJIIJ.getItemCount() - 1);
                return;
            }
            return;
        }
        this.i.g.setValue(Boolean.FALSE);
        baseCommentAdapterLJJIIJ.setShowFooter(false);
        LJJJJJ();
    }

    @Override // X.InterfaceC1044810dBc
    public final void R6(String str) {
        String cid;
        Comment first;
        InterfaceC1044450dB2 interfaceC1044450dB2LJJIIJZLJL = LJJIIJZLJL();
        if (interfaceC1044450dB2LJJIIJZLJL != null) {
            interfaceC1044450dB2LJJIIJZLJL.x01(str);
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.LLZLLIL(str);
        }
        Vi0();
        FragmentActivity fragmentActivity = this.f;
        String groupId = null;
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
            C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity);
            Pair<? extends Comment, Integer> pair = c1050390dKcLIZ.j;
            if (pair != null && (first = pair.getFirst()) != null) {
                cid = first.getCid();
            } else {
                cid = null;
            }
            if (Intrinsics.areEqual(cid, str)) {
                c1050390dKcLIZ.j = null;
            }
        }
        VideoCommentPageParam videoCommentPageParamLJJIJ = LJJIJ();
        if (videoCommentPageParamLJJIJ != null) {
            groupId = videoCommentPageParamLJJIJ.getGroupId();
        }
        EventBusWrapper.post(new C1051100dLl(4, groupId));
    }

    @Override // X.InterfaceC1044810dBc
    public final void bx0(Comment comment) {
        List<ICommentItem> data;
        Comment comment2;
        Intrinsics.checkNotNullParameter(comment, "comment");
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null && (data = baseCommentAdapterLJJIIJ.getData()) != null) {
            for (ICommentItem iCommentItem : data) {
                if ((iCommentItem instanceof CommentItemViewState) && Intrinsics.areEqual(C1043910dAA.LIZ(iCommentItem), comment.getCid())) {
                    CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItem;
                    if (commentItemViewState != null && (comment2 = commentItemViewState.getComment()) != null) {
                        comment2.setDiggCount(comment.getDiggCount());
                        comment2.setUserDigged(comment.getUserDigged());
                        comment2.setUserBuried(comment.getUserBuried());
                    }
                    ((CommentItemViewState) iCommentItem).LJJIJIL(comment.getUserBuried());
                }
            }
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void showLoadError(Exception exc) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        if (baseCommentAdapterLJJIIJ.isShowFooter()) {
            baseCommentAdapterLJJIIJ.setShowFooter(false);
        }
        if (exc instanceof ApiServerException) {
            LJJJJJ();
            if (((ApiException) exc).getErrorCode() == 14) {
                C819590Vyk.LJ(this.f, exc);
            }
        } else {
            this.i.d.setValue(new C1043270d98(CommentListStatus.ERROR));
        }
        this.i.Q = exc;
        this.n.LIZIZ();
    }

    public final void LJJIJIL(boolean z) {
        LinkDiggData linkDiggData;
        LinkDiggData linkDiggData2;
        int i;
        Long lValueOf = null;
        if (z) {
            Aweme aweme = getAweme();
            if (aweme != null && (linkDiggData2 = aweme.linkDiggData) != null) {
                Long diggCount = linkDiggData2.getDiggCount();
                if (diggCount != null) {
                    long jLongValue = diggCount.longValue();
                    if (Intrinsics.areEqual(linkDiggData2.getUserDigged(), Boolean.TRUE)) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                    lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(jLongValue + i, 0L));
                }
                linkDiggData2.setDiggCount(lValueOf);
                Boolean userDigged = linkDiggData2.getUserDigged();
                Boolean bool = Boolean.FALSE;
                linkDiggData2.setUserDigged(Boolean.valueOf(Intrinsics.areEqual(userDigged, bool)));
                linkDiggData2.setUserBuried(bool);
                return;
            }
            return;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 == null || (linkDiggData = aweme2.linkDiggData) == null) {
            return;
        }
        if (Intrinsics.areEqual(linkDiggData.getUserDigged(), Boolean.TRUE)) {
            Long diggCount2 = linkDiggData.getDiggCount();
            if (diggCount2 != null) {
                lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(diggCount2.longValue() - 1, 0L));
            }
            linkDiggData.setDiggCount(lValueOf);
        }
        Boolean userBuried = linkDiggData.getUserBuried();
        Boolean bool2 = Boolean.FALSE;
        linkDiggData.setUserBuried(Boolean.valueOf(Intrinsics.areEqual(userBuried, bool2)));
        linkDiggData.setUserDigged(bool2);
    }

    @Override // X.InterfaceC1044810dBc
    public final void ir0(VideoCommentPageParam videoCommentPageParam) {
        View cmtHeaderView;
        IHeaderViewDependency headerDependency;
        String str = null;
        if (videoCommentPageParam != null && (headerDependency = videoCommentPageParam.getHeaderDependency()) != null) {
            cmtHeaderView = headerDependency.getCmtHeaderView(null);
        } else {
            cmtHeaderView = null;
        }
        int i = -1;
        if (cmtHeaderView != null) {
            if (C1044780dBZ.LJIIIZ(im())) {
                Iterator<ICommentItem> it = im().iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().getViewType() == 308) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
                if (baseCommentAdapterLJJIIJ != null) {
                    baseCommentAdapterLJJIIJ.notifyItemChanged(i, CmtVhUiUpdateEvent.UPDATE_HEADER);
                    return;
                }
                return;
            }
            fP0(0, false);
            NormalCommentItem normalCommentItem = new NormalCommentItem();
            normalCommentItem.LIZ(308);
            C1043910dAA.LIZLLL(normalCommentItem, "308");
            VM vm = this.a;
            C08TW c1044720dBT = new C1044720dBT(0, normalCommentItem);
            vm.getClass();
            vm.cl1(c1044720dBT);
            if (!videoCommentPageParam.getHideAllReplyHeader()) {
                CommentAllReplyItem commentAllReplyItem = new CommentAllReplyItem();
                commentAllReplyItem.LIZJ(302);
                C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.f);
                if (c1045850dDILIZIZ == null || !c1045850dDILIZIZ.f) {
                    str = "全部评论";
                }
                commentAllReplyItem.LIZIZ(str);
                C1043910dAA.LIZLLL(commentAllReplyItem, "302");
                VM vm2 = this.a;
                C08TW c1044720dBT2 = new C1044720dBT(1, commentAllReplyItem);
                vm2.getClass();
                vm2.cl1(c1044720dBT2);
            }
            RecyclerView recyclerView = this.h;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
            fP0(120, true);
            return;
        }
        Iterator<ICommentItem> it2 = im().iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            if (it2.next().getViewType() == 308) {
                if (i3 != -1) {
                    Iterator<ICommentItem> it3 = im().iterator();
                    int i4 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (it3.next().getViewType() == 302) {
                            i = i4;
                            break;
                        }
                        i4++;
                    }
                    RecyclerView recyclerView2 = this.h;
                    if (recyclerView2 != null) {
                        recyclerView2.scrollToPosition(i + 1);
                    }
                    fP0(0, false);
                    LJJIJLIJ(308);
                    LJJIJLIJ(302);
                    fP0(120, true);
                    return;
                }
                return;
            }
            i3++;
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void tw(Comment comment) {
        Integer numValueOf;
        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL;
        Integer numValueOf2;
        Rect rectUe0;
        if (LJJIIJ() != null && comment != null) {
            InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI = LJJIJIIJI();
            Integer numValueOf3 = null;
            if (interfaceC1043310d9CLJJIJIIJI != null) {
                numValueOf = Integer.valueOf(interfaceC1043310d9CLJJIJIIJI.Cr0(comment.getCid()));
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) < 0) {
                if (!im().isEmpty() && !C1044780dBZ.LJIIJJI(im()) && !C1044780dBZ.LJIIL(im())) {
                    if (C1044620dBJ.LJJJIL(comment)) {
                        return;
                    }
                    InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL2 = LJJIJIIJIL();
                    if (interfaceC1044830dBeLJJIJIIJIL2 != null) {
                        numValueOf2 = Integer.valueOf(interfaceC1044830dBeLJJIJIIJIL2.bQ0());
                    } else {
                        numValueOf2 = null;
                    }
                    int iLJI = C0G0D.LJI(numValueOf2);
                    InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL3 = LJJIJIIJIL();
                    if (interfaceC1044830dBeLJJIJIIJIL3 != null) {
                        rectUe0 = interfaceC1044830dBeLJJIJIIJIL3.Ue0(iLJI);
                    } else {
                        rectUe0 = null;
                    }
                    InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL4 = LJJIJIIJIL();
                    if (interfaceC1044830dBeLJJIJIIJIL4 != null) {
                        interfaceC1044830dBeLJJIJIIJIL4.FT(iLJI, rectUe0);
                    }
                    InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI2 = LJJIJIIJI();
                    if (interfaceC1043310d9CLJJIJIIJI2 != null) {
                        numValueOf3 = Integer.valueOf(interfaceC1043310d9CLJJIJIIJI2.Cr0(comment.getCid()));
                    }
                    int iLJI2 = C0G0D.LJI(numValueOf3);
                    InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL5 = LJJIJIIJIL();
                    if (interfaceC1044830dBeLJJIJIIJIL5 != null) {
                        interfaceC1044830dBeLJJIJIIJIL5.Mu0(iLJI2);
                    }
                    LJJJJI(iLJI, iLJI2, rectUe0);
                } else {
                    LJJIL();
                    if (im().isEmpty() && (interfaceC1044830dBeLJJIJIIJIL = LJJIJIIJIL()) != null) {
                        interfaceC1044830dBeLJJIJIIJIL.Mu0(0);
                    }
                }
                LJJJJIZL();
            }
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void xf(CommentResponse commentResponse) {
        Comment comment;
        String cid;
        String cid2;
        Comment comment2;
        List<Comment> replyComments;
        Comment comment3;
        Comment comment4 = this.i.K;
        if (comment4 != null && (cid = comment4.getCid()) != null) {
            if (commentResponse != null && (comment2 = commentResponse.comment) != null && (replyComments = comment2.getReplyComments()) != null && (comment3 = (Comment) CollectionsKt___CollectionsKt.getOrNull(replyComments, 0)) != null) {
                cid2 = comment3.getCid();
            } else {
                cid2 = null;
            }
            if (cid.equals(cid2)) {
                this.i.K = null;
            }
        }
        if (commentResponse != null && (comment = commentResponse.comment) != null) {
            C1042140d7J.LJIJI(comment);
            C1047160dFP c1047160dFP = C1047160dFP.LIZ;
            if (!c1047160dFP.isDuringPosting(comment)) {
                eB(comment);
            }
            c1047160dFP.setComment(comment);
            c1047160dFP.setPosted(comment);
            InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI = LJJIJIIJI();
            if (interfaceC1043310d9CLJJIJIIJI != null) {
                interfaceC1043310d9CLJJIJIIJI.v6(new C1044520dB9(commentResponse, this.l, C1045880dDL.LIZ(), LJJIJL()));
            }
            InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL = LJJIJIIJIL();
            if (interfaceC1044830dBeLJJIJIIJIL != null) {
                interfaceC1044830dBeLJJIJIIJIL.o20(commentResponse);
            }
            c1047160dFP.remove(comment);
            if (!C1043790d9y.LIZLLL(this.i)) {
                LJJIL();
            }
            if (this.f8973m && this.i.b.getValue() != null) {
                if (C1047100dFJ.LJI(this.i.a.getValue())) {
                    C1044910dBm c1044910dBm = new C1044910dBm();
                    LJJIZ(c1044910dBm);
                    Boolean bool = Boolean.FALSE;
                    c1044910dBm.LIZJ = bool;
                    c1044910dBm.LIZLLL = bool;
                    this.i.e.setValue(c1044910dBm);
                    return;
                }
                C1044910dBm c1044910dBm2 = new C1044910dBm();
                LJJIZ(c1044910dBm2);
                this.i.e.setValue(c1044910dBm2);
            }
        }
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        CommentRecyclerView commentRecyclerView;
        int i;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        int i2;
        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL;
        CommentRecyclerView commentRecyclerView2;
        final CommentListModuleState s = (CommentListModuleState) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            if (s.LJIIIIZZ) {
                DmtStatusView dmtStatusView = this.j;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
                RecyclerView recyclerView3 = this.h;
                if ((recyclerView3 instanceof CommentRecyclerView) && (commentRecyclerView2 = (CommentRecyclerView) recyclerView3) != null) {
                    InterruptibleDrawingViewHelper interruptibleDrawingViewHelper = commentRecyclerView2.c;
                    interruptibleDrawingViewHelper.b = false;
                    interruptibleDrawingViewHelper.c = false;
                }
                s.LJIIIIZZ = false;
                C1053000dOp.LJI("CommentListModule2#interruptDraw");
            }
            switch (C1044850dBg.LIZIZ[s.LIZIZ.ordinal()]) {
                case 1:
                    baseCommentAdapterLJJIIJ.setData(CollectionsKt___CollectionsKt.toMutableList((Collection) s.LIZ));
                    if (C012T.LIZ != 0) {
                        RecyclerView recyclerView4 = this.h;
                        if ((recyclerView4 == null || !recyclerView4.isShown()) && (interfaceC1044830dBeLJJIJIIJIL = LJJIJIIJIL()) != null) {
                            interfaceC1044830dBeLJJIJIIJIL.mi(0, false);
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    int i3 = s.LIZJ;
                    if (i3 >= 0 && (i2 = s.LIZLLL) > 0) {
                        baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                        baseCommentAdapterLJJIIJ.notifyItemRangeInserted(i3, i2);
                    }
                    int i4 = s.LJFF;
                    if (i4 >= 0 && (recyclerView2 = this.h) != null) {
                        recyclerView2.scrollToPosition(i4);
                        return;
                    }
                    return;
                case 3:
                    int size = baseCommentAdapterLJJIIJ.getData().size();
                    int size2 = s.LIZ.size() - size;
                    baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                    if (size2 > 0) {
                        baseCommentAdapterLJJIIJ.notifyItemRangeInserted(size, size2);
                        return;
                    }
                    return;
                case 4:
                    List<ICommentItem> data = baseCommentAdapterLJJIIJ.getData();
                    baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                    Intrinsics.checkNotNull(data);
                    C1680806bL.LIZ(baseCommentAdapterLJJIIJ, data, s.LIZ);
                    if (((AccessibilityManager) LJJ().getSystemService("accessibility")).isEnabled() && s.LJI >= 0 && (recyclerView = this.h) != null) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0dBj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition;
                                View view;
                                RecyclerView recyclerView5 = this.a.h;
                                if (recyclerView5 != null && (viewHolderFindViewHolderForLayoutPosition = recyclerView5.findViewHolderForLayoutPosition(s.LJI)) != null && (view = viewHolderFindViewHolderForLayoutPosition.itemView) != null) {
                                    view.sendAccessibilityEvent(8);
                                }
                                s.LJI = -1;
                            }
                        }, 500L);
                        return;
                    }
                    return;
                case 5:
                    baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                    baseCommentAdapterLJJIIJ.notifyItemRangeChanged(s.LIZJ, s.LIZLLL, s.LJ);
                    return;
                case 6:
                    int i5 = s.LIZJ;
                    if (i5 >= 0 && (i = s.LIZLLL) > 0) {
                        baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                        baseCommentAdapterLJJIIJ.notifyItemRangeRemoved(i5, i);
                        return;
                    }
                    return;
                case 7:
                    if (C1046360dE7.LIZ()) {
                        DmtStatusView dmtStatusView2 = this.j;
                        if (dmtStatusView2 != null) {
                            dmtStatusView2.reset();
                        }
                        RecyclerView recyclerView5 = this.h;
                        if ((recyclerView5 instanceof CommentRecyclerView) && (commentRecyclerView = (CommentRecyclerView) recyclerView5) != null) {
                            commentRecyclerView.c.LIZJ();
                        }
                        this.i.f.setValue(Boolean.TRUE);
                        C1053000dOp.LJI("CommentListModule2#resumeDraw：CHUNK_UPDATE");
                    }
                    C1046400dEB.LIZLLL = true;
                    List<Integer> list = s.LJII;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            baseCommentAdapterLJJIIJ.notifyItemChanged(((Number) it.next()).intValue());
                        }
                        return;
                    }
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void eB(Comment comment) {
        Integer numValueOf;
        CommentRoot<?> value;
        String uid;
        User user;
        String awemeId;
        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL;
        AbstractC1045160dCB abstractC1045160dCBS50;
        int iBQ0;
        Rect rectUe0;
        AbstractC1045160dCB abstractC1045160dCBS502;
        AbstractC1045160dCB abstractC1045160dCBS503;
        String uid2;
        String authorUid;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null && comment != null) {
            InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI = LJJIJIIJI();
            Integer numValueOf2 = null;
            if (interfaceC1043310d9CLJJIJIIJI != null) {
                numValueOf = Integer.valueOf(interfaceC1043310d9CLJJIJIIJI.Cr0(comment.getCid()));
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) < 0) {
                MutableLiveData<CommentRoot<?>> mutableLiveData = this.i.a;
                if (mutableLiveData != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                List<ICommentItem> listIm = im();
                if (listIm.isEmpty()) {
                    User user2 = comment.getUser();
                    if (user2 != null) {
                        uid2 = user2.getUid();
                    } else {
                        uid2 = null;
                    }
                    Aweme awemeLIZIZ = C1052020dNF.LIZIZ(value);
                    if (awemeLIZIZ != null) {
                        authorUid = awemeLIZIZ.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    if (Intrinsics.areEqual(uid2, authorUid)) {
                        this.l = false;
                    }
                } else {
                    for (ICommentItem iCommentItem : listIm) {
                        if (iCommentItem instanceof InterfaceC1040120d43) {
                            Comment comment2 = ((InterfaceC1040120d43) iCommentItem).getComment();
                            if (comment2 != null && (user = comment2.getUser()) != null) {
                                uid = user.getUid();
                            } else {
                                uid = null;
                            }
                            if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId()) && iCommentItem.getViewType() == 1) {
                                this.l = false;
                            }
                        }
                        this.l = true;
                    }
                }
                baseCommentAdapterLJJIIJ.LLZLI(comment);
                Long groupId = comment.getGroupId();
                if (groupId == null || (awemeId = groupId.toString()) == null) {
                    awemeId = comment.getAwemeId();
                }
                C2304211F1c.LIZLLL("PUBLISH_COMMENT", awemeId);
                if (!im().isEmpty() && !C1044780dBZ.LJIIJJI(im()) && !C1044780dBZ.LJIIL(im())) {
                    if (C1044620dBJ.LJJJIL(comment)) {
                        InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI2 = LJJIJIIJI();
                        if (interfaceC1043310d9CLJJIJIIJI2 != null && (abstractC1045160dCBS503 = interfaceC1043310d9CLJJIJIIJI2.s50()) != null) {
                            abstractC1045160dCBS503.LIZJ(new C1045480dCh(comment, null, 6));
                        }
                    } else {
                        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL2 = LJJIJIIJIL();
                        if (interfaceC1044830dBeLJJIJIIJIL2 != null) {
                            iBQ0 = interfaceC1044830dBeLJJIJIIJIL2.bQ0();
                        } else {
                            iBQ0 = 0;
                        }
                        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL3 = LJJIJIIJIL();
                        if (interfaceC1044830dBeLJJIJIIJIL3 != null) {
                            rectUe0 = interfaceC1044830dBeLJJIJIIJIL3.Ue0(iBQ0);
                        } else {
                            rectUe0 = null;
                        }
                        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL4 = LJJIJIIJIL();
                        if (interfaceC1044830dBeLJJIJIIJIL4 != null) {
                            interfaceC1044830dBeLJJIJIIJIL4.FT(iBQ0, rectUe0);
                        }
                        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL5 = LJJIJIIJIL();
                        if (interfaceC1044830dBeLJJIJIIJIL5 != null) {
                            interfaceC1044830dBeLJJIJIIJIL5.mi(0, false);
                        }
                        InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI3 = LJJIJIIJI();
                        if (interfaceC1043310d9CLJJIJIIJI3 != null && (abstractC1045160dCBS502 = interfaceC1043310d9CLJJIJIIJI3.s50()) != null) {
                            abstractC1045160dCBS502.LIZJ(new C1045480dCh(comment, null, 6));
                        }
                        InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI4 = LJJIJIIJI();
                        if (interfaceC1043310d9CLJJIJIIJI4 != null) {
                            numValueOf2 = Integer.valueOf(interfaceC1043310d9CLJJIJIIJI4.Cr0(comment.getCid()));
                        }
                        int iLJI = C0G0D.LJI(numValueOf2);
                        InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL6 = LJJIJIIJIL();
                        if (interfaceC1044830dBeLJJIJIIJIL6 != null) {
                            interfaceC1044830dBeLJJIJIIJIL6.Mu0(iLJI);
                        }
                        LJJJJI(iBQ0, iLJI, rectUe0);
                    }
                } else {
                    InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI5 = LJJIJIIJI();
                    if (interfaceC1043310d9CLJJIJIIJI5 != null && (abstractC1045160dCBS50 = interfaceC1043310d9CLJJIJIIJI5.s50()) != null) {
                        abstractC1045160dCBS50.LIZJ(new C1045480dCh(comment, null, 6));
                    }
                    LJJIL();
                    if (im().isEmpty() && (interfaceC1044830dBeLJJIJIIJIL = LJJIJIIJIL()) != null) {
                        interfaceC1044830dBeLJJIJIIJIL.Mu0(0);
                    }
                }
                LJJJJIZL();
            }
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void v9(final Comment comment) {
        Activity currentActivity;
        Activity currentActivity2;
        int commentType;
        MutableLiveData<CommentRoot<?>> mutableLiveData;
        final BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        String fakeId;
        Comment comment2;
        CommentRoot<?> commentRootLJIIJJI;
        Intrinsics.checkNotNullParameter(comment, "comment");
        int iHashCode = 0;
        if (C1044620dBJ.LJJJJJL(comment) && (commentRootLJIIJJI = LJIIJJI()) != null && commentRootLJIIJJI.LJ()) {
            Context currentActivity3 = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity3 == null) {
                currentActivity3 = AppContextManager.INSTANCE.getApplicationContext();
            }
            comment.setLabelText(currentActivity3.getString(R.string.__res_0x7f11070e));
            comment.setLabelType(1);
        }
        C1043750d9u c1043750d9u = this.i;
        if (c1043750d9u != null && (comment2 = c1043750d9u.M) != null && C1044620dBJ.LJJJIL(comment2) && !TextUtils.isEmpty(comment.getReplyToReplyId())) {
            comment.setReplyId(comment2.getReplyId());
            User user = comment2.getUser();
            if (user != null) {
                comment.setReplyToUserName(UserNameUtils.LIZIZ(user, ""));
            }
        }
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if (!c1047160dFP.isDuringPosting(comment)) {
            eB(comment);
            LJJIL();
            if (this.f8973m && this.i.b.getValue() != null) {
                if (C1047100dFJ.LJI(this.i.a.getValue())) {
                    C1044910dBm c1044910dBm = new C1044910dBm();
                    LJJIZ(c1044910dBm);
                    Boolean bool = Boolean.FALSE;
                    c1044910dBm.LIZJ = bool;
                    c1044910dBm.LIZLLL = bool;
                    this.i.e.setValue(c1044910dBm);
                } else {
                    C1044910dBm c1044910dBm2 = new C1044910dBm();
                    LJJIZ(new C1044910dBm());
                    this.i.e.setValue(c1044910dBm2);
                }
            }
        }
        c1047160dFP.setComment(comment);
        Fragment fragment = this.g;
        CommentRoot<?> value = null;
        if (((fragment != null && (currentActivity = fragment.getActivity()) != null) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) && (baseCommentAdapterLJJIIJ = LJJIIJ()) != null) {
            Iterator<ICommentItem> it = im().iterator();
            final int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ICommentItem next = it.next();
                if (next instanceof InterfaceC1040120d43) {
                    Comment comment3 = ((InterfaceC1040120d43) next).getComment();
                    if (comment3 != null) {
                        fakeId = comment3.getFakeId();
                    } else {
                        fakeId = null;
                    }
                    if (TextUtils.equals(fakeId, comment.getFakeId())) {
                        if (i >= 0) {
                            TimonTransmit.android_app_Activity_runOnUiThread(currentActivity, new Runnable() { // from class: X.0dAz
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (C1044620dBJ.LJJJJJL(comment)) {
                                        baseCommentAdapterLJJIIJ.notifyItemChanged(i);
                                    } else {
                                        baseCommentAdapterLJJIIJ.notifyItemChanged(i, CmtVhUiUpdateEvent.VIDEO);
                                    }
                                }
                            });
                        }
                    }
                }
                i++;
            }
        }
        if (C1044620dBJ.LJJJJJL(comment)) {
            InterfaceC1043310d9C interfaceC1043310d9CLJJIJIIJI = LJJIJIIJI();
            if (interfaceC1043310d9CLJJIJIIJI != null) {
                interfaceC1043310d9CLJJIJIIJI.v6(new C1044570dBE(comment, C1045880dDL.LIZ(), LJJIJL()));
            }
            C1047160dFP.LIZ.remove(comment);
            Fragment fragment2 = this.g;
            if (((fragment2 != null && (currentActivity2 = fragment2.getActivity()) != null) || (currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity()) != null) && (currentActivity2 instanceof FragmentActivity)) {
                Comment commentM814clone = comment.m814clone();
                if (comment.getCommentType() != 305 && comment.getCommentType() != 306) {
                    commentType = comment.getCommentType();
                } else {
                    commentType = 2;
                }
                commentM814clone.setCommentType(commentType);
                C1043750d9u c1043750d9u2 = this.i;
                if (c1043750d9u2 != null && (mutableLiveData = c1043750d9u2.a) != null) {
                    value = mutableLiveData.getValue();
                }
                C1045260dCL.LIZ(new C1045480dCh(commentM814clone, value, 4));
                C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ((FragmentActivity) currentActivity2);
                Fragment fragment3 = this.g;
                if (fragment3 != null) {
                    iHashCode = fragment3.hashCode();
                }
                c1050390dKcLIZ.Zk1(commentM814clone, Integer.valueOf(iHashCode));
            }
        }
    }

    public final LifecycleOwner LJJIIZI(Context context, Fragment fragment) {
        if (fragment == null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (ComponentActivity) context;
        }
        return fragment;
    }

    public final void fP0(int i, final boolean z) {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0dBk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1364110lUc c1364110lUc;
                    RecyclerView recyclerView2 = this.a.h;
                    if (recyclerView2 != null) {
                        if (z) {
                            c1364110lUc = new C1364110lUc();
                        } else {
                            c1364110lUc = null;
                        }
                        recyclerView2.setItemAnimator(c1364110lUc);
                    }
                }
            }, i);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void tf(Comment comment, String enterMethod) {
        CommentAdapterMobs commentAdapterMobsLLLLZLLLI;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null && (commentAdapterMobsLLLLZLLLI = baseCommentAdapterLJJIIJ.LLLLZLLLI()) != null) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            commentAdapterMobsLLLLZLLLI.LJIIIIZZ(comment, enterMethod, true);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void Cq(final int i, final C1032790csE payLoadParam) {
        Intrinsics.checkNotNullParameter(payLoadParam, "payLoadParam");
        final BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        RecyclerView recyclerView = this.h;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            RecyclerView recyclerView2 = this.h;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0d9w
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseCommentAdapter<ICommentItem> baseCommentAdapter = baseCommentAdapterLJJIIJ;
                        if (baseCommentAdapter != null) {
                            baseCommentAdapter.notifyItemChanged(i, payLoadParam);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        baseCommentAdapterLJJIIJ.notifyItemChanged(i, payLoadParam);
    }

    public final void LJJJJL(C1047890dGa c1047890dGa, Comment comment) {
        CommentUserCallbackType commentUserCallbackType;
        String str;
        User user;
        if (comment != null && (commentUserCallbackType = c1047890dGa.LJI) != null) {
            int i = C1044850dBg.LIZ[commentUserCallbackType.ordinal()];
            if (i != 1) {
                if (i == 2 && c1047890dGa.LJFF != null && (user = comment.getUser()) != null) {
                    user.setAvatarThumb(c1047890dGa.LJFF);
                    return;
                }
                return;
            }
            C10W7 c10w7 = c1047890dGa.LJ;
            if (c10w7 == null || TextUtils.isEmpty(c10w7.LIZJ)) {
                return;
            }
            User user2 = comment.getUser();
            String str2 = null;
            if (user2 != null) {
                C10W7 c10w72 = c1047890dGa.LJ;
                if (c10w72 != null) {
                    str = c10w72.LIZJ;
                } else {
                    str = null;
                }
                user2.setUserDisplayName(str);
            }
            User user3 = comment.getUser();
            if (user3 == null) {
                return;
            }
            C10W7 c10w73 = c1047890dGa.LJ;
            if (c10w73 != null) {
                str2 = c10w73.LIZJ;
            }
            user3.setRemarkName(str2);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void onLoadMoreResult(List<? extends Comment> list, boolean z) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        if (list == null || (baseCommentAdapterLJJIIJ = LJJIIJ()) == null) {
            return;
        }
        if (list.isEmpty()) {
            z = false;
        }
        C1043750d9u c1043750d9u = this.i;
        if ((c1043750d9u.Z != null && c1043750d9u.H0 > 0) || z) {
            baseCommentAdapterLJJIIJ.resetLoadMoreState();
        } else {
            baseCommentAdapterLJJIIJ.LLLLLLLLLL();
        }
        if (!list.isEmpty()) {
            String awemeId = list.get(0).getAwemeId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentViewDelegate: onLoadMoreResult() => aid = ");
            sb.append(awemeId);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            this.n.LIZ(list, false);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void p6(Exception exc, String str) {
        int i;
        String cid;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        List<ICommentItem> list = ((CommentListModuleState) this.a.bl1()).LIZ;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = R.string.__res_0x7f112497;
            if (i2 >= size) {
                break;
            }
            ICommentItem iCommentItem = list.get(i2);
            if (iCommentItem instanceof InterfaceC1040120d43) {
                InterfaceC1040120d43 interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem;
                Comment comment = interfaceC1040120d43.getComment();
                if (comment != null) {
                    cid = comment.getCid();
                } else {
                    cid = null;
                }
                if (TextUtils.equals(str, cid)) {
                    Comment comment2 = interfaceC1040120d43.getComment();
                    if (comment2 != null && comment2.isUserDigged()) {
                        i = R.string.__res_0x7f11b4dc;
                    }
                    baseCommentAdapterLJJIIJ.notifyItemChanged(i2, CmtVhUiUpdateEvent.DIGG_FAILED);
                }
            }
            i2++;
        }
        C819590Vyk.LJFF(this.f, exc, i);
    }

    @Override // X.InterfaceC1044810dBc
    public final void qy(Exception exc, String str) {
        int i;
        String cid;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        List<ICommentItem> list = ((CommentListModuleState) this.a.bl1()).LIZ;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = R.string.__res_0x7f110ea9;
            if (i2 >= size) {
                break;
            }
            ICommentItem iCommentItem = list.get(i2);
            if (iCommentItem instanceof InterfaceC1040120d43) {
                InterfaceC1040120d43 interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem;
                Comment comment = interfaceC1040120d43.getComment();
                if (comment != null) {
                    cid = comment.getCid();
                } else {
                    cid = null;
                }
                if (TextUtils.equals(str, cid)) {
                    Comment comment2 = interfaceC1040120d43.getComment();
                    if (comment2 != null && comment2.getUserBuried()) {
                        i = R.string.__res_0x7f11b4d1;
                    }
                    baseCommentAdapterLJJIIJ.notifyItemChanged(i2);
                }
            }
            i2++;
        }
        C819590Vyk.LJFF(this.f, exc, i);
    }

    @Override // X.InterfaceC1044810dBc
    public final void Ra(String str, String str2) throws JSONException {
        boolean z;
        String authorUid;
        String enterFrom;
        CommentRoot<?> commentRootLLLZ;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null && (commentRootLLLZ = baseCommentAdapterLJJIIJ.LLLZ()) != null && C1052020dNF.LJIILJJIL(commentRootLLLZ)) {
            z = true;
        } else {
            z = false;
        }
        String groupId = null;
        if (z && Intrinsics.areEqual(str, "10")) {
            Aweme aweme = getAweme();
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (!TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId())) {
                JI(10);
                DuxToast.showToast(this.f, R.string.__res_0x7f110946, 0);
                VideoCommentPageParam videoCommentPageParamLJJIJ = LJJIJ();
                if (videoCommentPageParamLJJIJ != null) {
                    enterFrom = videoCommentPageParamLJJIJ.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                C1054680dRX.LIZIZ(enterFrom);
                Vi0();
            }
            LJJIJIL(false);
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = LJJIIJ();
        if (baseCommentAdapterLJJIIJ2 != null) {
            baseCommentAdapterLJJIIJ2.c(str);
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ3 = LJJIIJ();
        if (baseCommentAdapterLJJIIJ3 != null) {
            baseCommentAdapterLJJIIJ3.LLZIL(str);
        }
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        VideoCommentPageParam videoCommentPageParamLJJIJ2 = LJJIJ();
        if (videoCommentPageParamLJJIJ2 != null) {
            groupId = videoCommentPageParamLJJIJ2.getGroupId();
        }
        objArr[2] = groupId;
        objArr[3] = this.f;
        EventBusWrapper.post(new C1051100dLl(9, objArr));
        C1043800d9z.LIZIZ(str2, str);
        InterfaceC1044450dB2 interfaceC1044450dB2LJJIIJZLJL = LJJIIJZLJL();
        if (interfaceC1044450dB2LJJIIJZLJL != null) {
            interfaceC1044450dB2LJJIIJZLJL.KH(str);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void T40(CommentDiggResponse commentDiggResponse, Integer num) {
        Object next;
        ICommentItem iCommentItemLIZ;
        Comment comment;
        CommentRoot<?> commentRootLLLZ;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        boolean zBooleanValue = false;
        if (baseCommentAdapterLJJIIJ != null && (commentRootLLLZ = baseCommentAdapterLJJIIJ.LLLZ()) != null && C1052020dNF.LJIILJJIL(commentRootLLLZ) && Intrinsics.areEqual(commentDiggResponse.getCid(), "10")) {
            LJJIJIL(true);
        }
        Iterator<T> it = im().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) next), commentDiggResponse.getCid())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ICommentItem iCommentItem = (ICommentItem) next;
        if (iCommentItem instanceof CommentItemViewState) {
            CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItem;
            Boolean boolLJJLIIJ = commentDiggResponse.LJJLIIJ();
            if (boolLJJLIIJ != null) {
                zBooleanValue = boolLJJLIIJ.booleanValue();
            }
            commentItemViewState.LJJIIZI(zBooleanValue);
        }
        String cid = commentDiggResponse.getCid();
        if (!im().isEmpty() && (iCommentItemLIZ = C1044780dBZ.LIZ(cid, im())) != null && (iCommentItemLIZ instanceof CommentItemViewState) && (comment = ((CommentItemViewState) iCommentItemLIZ).getComment()) != null) {
            if (num != null) {
                new C1043650d9k(num, comment, CmtVhUiUpdateEvent.DIGG, ((CommentListRecyclerViewModel) this.a).h.getSessionId()).LIZ();
            } else {
                new C1043620d9h(comment, CmtVhUiUpdateEvent.DIGG, ((CommentListRecyclerViewModel) this.a).h.getSessionId()).LIZ();
            }
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = LJJIIJ();
        if (baseCommentAdapterLJJIIJ2 != null) {
            baseCommentAdapterLJJIIJ2.LLZILL(cid);
        }
        InterfaceC1044450dB2 interfaceC1044450dB2LJJIIJZLJL = LJJIIJZLJL();
        if (interfaceC1044450dB2LJJIIJZLJL != null) {
            interfaceC1044450dB2LJJIIJZLJL.wJ0(commentDiggResponse);
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void dX(Comment comment, String str) {
        String cid;
        AbstractC1044100dAT abstractC1044100dAT;
        String str2;
        CommentListRecyclerViewModel commentListRecyclerViewModel = (CommentListRecyclerViewModel) this.a;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        int iCr0 = commentListRecyclerViewModel.Cr0(cid);
        int iCr02 = ((CommentListRecyclerViewModel) this.a).Cr0(str);
        if (iCr0 != -1 && iCr02 != -1 && this.g != null) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(iCr02, iCr0), im().size());
            int i = 0;
            for (int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(iCr0, iCr02); iCoerceAtMost2 < iCoerceAtMost; iCoerceAtMost2++) {
                ICommentItem iCommentItem = im().get(iCoerceAtMost2);
                if (iCommentItem instanceof CommentItemViewState) {
                    CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItem;
                    if (!(commentItemViewState.getComment() instanceof CommentStruct) && !(commentItemViewState.getComment() instanceof CommentVideoDescStruct)) {
                        i++;
                    }
                }
            }
            if (i > 5 && (abstractC1044100dAT = (AbstractC1044100dAT) C1056400dUJ.LIZIZ(C1044120dAV.class, this.g)) != null) {
                Integer numValueOf = Integer.valueOf(iCr02);
                if (iCr02 - iCr0 > 0) {
                    str2 = "down";
                } else {
                    str2 = "up";
                }
                abstractC1044100dAT.LIZ(new Triple(numValueOf, 0, str2));
            }
        }
    }

    @Override // X.InterfaceC1044810dBc
    public final void onRefreshResult(final List<Comment> list, boolean z) {
        if (list == null) {
            return;
        }
        this.n.LIZJ(list);
        if (LJJIIJ() == null) {
            return;
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            if (!C1043790d9y.LIZLLL(this.i)) {
                LJJIL();
            }
            C1043750d9u c1043750d9u = this.i;
            if (c1043750d9u.Z != null && c1043750d9u.H0 > 0) {
                baseCommentAdapterLJJIIJ.LLLLJI();
            } else if (!z) {
                baseCommentAdapterLJJIIJ.setShowFooter(true);
                baseCommentAdapterLJJIIJ.LLLLLLLLLL();
            } else {
                baseCommentAdapterLJJIIJ.resetLoadMoreState();
            }
            if (C1052960dOl.LIZJ(LJJIJ(), this.g) && z) {
                baseCommentAdapterLJJIIJ.setShowFooter(false);
            }
        }
        InterfaceC1044450dB2 interfaceC1044450dB2LJJIIJZLJL = LJJIIJZLJL();
        if (interfaceC1044450dB2LJJIIJZLJL != null) {
            interfaceC1044450dB2LJJIIJZLJL.yu0();
        }
        if (C1044780dBZ.LJIIZILJ(im()) || C1044780dBZ.LJIIIZ(im())) {
            C1053000dOp.LJI("CommentViewDelegate#onRefreshResult: setDataAfterRefreshLoad");
            InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL = LJJIJIIJIL();
            if (interfaceC1044830dBeLJJIJIIJIL != null) {
                interfaceC1044830dBeLJJIJIIJIL.fP0(0, false);
            }
            InterfaceC1044830dBe interfaceC1044830dBeLJJIJIIJIL2 = LJJIJIIJIL();
            if (interfaceC1044830dBeLJJIJIIJIL2 != null) {
                interfaceC1044830dBeLJJIJIIJIL2.fP0(120, true);
            }
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = LJJIIJ();
        if (baseCommentAdapterLJJIIJ2 != null) {
            baseCommentAdapterLJJIIJ2.LLZLLLL();
        }
        this.o.post(new Runnable() { // from class: X.0dUm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                FragmentActivity activity;
                CommentListRecyclerUiModule commentListRecyclerUiModule = this.a;
                List<Comment> list2 = list;
                commentListRecyclerUiModule.getClass();
                C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(commentListRecyclerUiModule.f);
                boolean zIsPortrait = true;
                if (list2 == null) {
                    z2 = true;
                } else {
                    Iterator<Comment> it = list2.iterator();
                    z2 = false;
                    boolean z3 = false;
                    while (true) {
                        if (it.hasNext()) {
                            int commentType = it.next().getCommentType();
                            if (commentType == 0 || commentType == 1 || commentType == 2 || (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f && (commentType == 304 || commentType == 305 || commentType == 306))) {
                                break;
                            } else {
                                z3 = true;
                            }
                        } else {
                            z2 = z3;
                            break;
                        }
                    }
                }
                Bundle bundle = new Bundle();
                if (commentListRecyclerUiModule.k == null) {
                    commentListRecyclerUiModule.k = C1041300d5x.LIZ(commentListRecyclerUiModule.f);
                }
                CommentOrientationViewModel commentOrientationViewModel = commentListRecyclerUiModule.k;
                if (commentOrientationViewModel != null) {
                    zIsPortrait = commentOrientationViewModel.isPortrait();
                }
                bundle.putBoolean("is_portrait", zIsPortrait);
                VideoCommentPageParam value = commentListRecyclerUiModule.i.b.getValue();
                if (value != null) {
                    bundle.putBoolean("force_open_reply", value.isForceOpenReply());
                }
                Lazy lazy = CommentListPageRouter.LIZIZ;
                bundle.putBoolean("is_comment_tab", CommentListPageRouter.LJFF(commentListRecyclerUiModule.f));
                bundle.putBoolean("is_comment_empty", z2);
                Fragment fragment = commentListRecyclerUiModule.g;
                if (fragment != null && (activity = fragment.getActivity()) != null) {
                    PopViewManager.LJIIIIZZ(activity, new String[]{"LongPressGuideRegistry"}, new ALambdaS855S0100000_24(bundle, 297));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, commentListRecyclerUiModule.f, activity), OnCommentListShowTrigger.LIZ);
                }
            }
        });
        this.i.B.setValue(Boolean.TRUE);
    }

    public final void LJJJJI(int i, int i2, Rect rect) {
        Fragment fragment;
        if (i != -1 && rect != null && (fragment = this.g) != null) {
            if (i2 <= i) {
                i++;
            }
            AbstractC1044100dAT abstractC1044100dAT = (AbstractC1044100dAT) C1056400dUJ.LIZIZ(C1044120dAV.class, fragment);
            if (abstractC1044100dAT != null) {
                abstractC1044100dAT.LIZ(new Triple(Integer.valueOf(i), Integer.valueOf(rect.top), "post"));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentListRecyclerUiModule(CommentListRecyclerViewModel commentListViewModel, FragmentActivity mContext, Fragment fragment, String commentRegion) {
        C1043750d9u c1043750d9uLIZIZ;
        FragmentActivity fragmentActivity;
        View viewInflate;
        DmtStatusView dmtStatusView;
        View view;
        ViewStub viewStub;
        super(commentListViewModel);
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(commentRegion, "commentRegion");
        this.e = commentListViewModel;
        this.f = mContext;
        this.g = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(mContext);
        }
        this.i = c1043750d9uLIZIZ;
        this.l = true;
        this.n = new C1044980dBt(new ALambdaS855S0100000_24(this, 294), mContext, fragment);
        WeakHandler weakHandler = new WeakHandler(null);
        QmiHandler.setName2(weakHandler, "CommentListRecyclerUiModule_<init>_weakHandler");
        this.o = weakHandler;
        MutableLiveData<VideoCommentPageParam> mutableLiveData = c1043750d9uLIZIZ.b;
        if (fragment == 0) {
            fragmentActivity = mContext;
        } else {
            fragmentActivity = fragment;
        }
        mutableLiveData.observe(fragmentActivity, new C508440Jq3(new ALambdaS908S0100000_24(this, 196)));
        c1043750d9uLIZIZ.r.observe(LJJIIZI(mContext, fragment), new C508440Jq3(new ALambdaS908S0100000_24(this, 198)));
        new CommentUserServiceDelegate(LJJIIZI(mContext, fragment), new CommentUserCallbackType[]{CommentUserCallbackType.REMARK_NAME, CommentUserCallbackType.AVATAR_SELF, CommentUserCallbackType.NICK_NAME_SELF}, new InterfaceC1050950dLW() { // from class: X.0dBb
            @Override // X.InterfaceC1050950dLW
            public final User LIZ(String str) {
                Comment commentLIZIZ;
                if (str == null || (commentLIZIZ = C1044780dBZ.LIZIZ(str, this.LIZ.im())) == null) {
                    return null;
                }
                return commentLIZIZ.getUser();
            }

            @Override // X.InterfaceC1050950dLW
            public final void LIZIZ(C1047890dGa c1047890dGa) {
                Comment comment;
                CmtVhUiUpdateEvent cmtVhUiUpdateEvent;
                User user;
                if (this.LIZ.LJJIIJ() != null) {
                    String str = c1047890dGa.LIZ;
                    int i = 0;
                    if (str != null && str.length() != 0 && c1047890dGa.LJI != null) {
                        try {
                            List<ICommentItem> listIm = this.LIZ.im();
                            CommentListRecyclerUiModule commentListRecyclerUiModule = this.LIZ;
                            for (Object obj : listIm) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                ICommentItem iCommentItem = (ICommentItem) obj;
                                if ((iCommentItem instanceof InterfaceC1040120d43) && (comment = ((InterfaceC1040120d43) iCommentItem).getComment()) != null && comment.getUser() != null) {
                                    Comment comment2 = ((InterfaceC1040120d43) iCommentItem).getComment();
                                    String str2 = c1047890dGa.LIZ;
                                    String uid = null;
                                    if (comment2 != null && (user = comment2.getUser()) != null) {
                                        uid = user.getUid();
                                    }
                                    if (TextUtils.equals(str2, uid)) {
                                        commentListRecyclerUiModule.LJJJJL(c1047890dGa, comment2);
                                        CommentUserCallbackType commentUserCallbackType = c1047890dGa.LJI;
                                        if (commentUserCallbackType != null && C1044850dBg.LIZ[commentUserCallbackType.ordinal()] == 2 && (cmtVhUiUpdateEvent = CmtVhUiUpdateEvent.UPDATE_AVATAR) != null) {
                                            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = commentListRecyclerUiModule.LJJIIJ();
                                            if (baseCommentAdapterLJJIIJ != null) {
                                                baseCommentAdapterLJJIIJ.notifyItemChanged(i, cmtVhUiUpdateEvent);
                                            }
                                        } else {
                                            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = commentListRecyclerUiModule.LJJIIJ();
                                            if (baseCommentAdapterLJJIIJ2 != null) {
                                                baseCommentAdapterLJJIIJ2.notifyItemChanged(i);
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.com33.re.CommentListRecyclerUiModule$initUserInfoChanger$1", "onUserChange", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        });
        c1043750d9uLIZIZ.w.observe(LJJIIZI(mContext, fragment), new C508440Jq3(new ALambdaS908S0100000_24(this, 197)));
        c1043750d9uLIZIZ.e.observe(LJJIIZI(mContext, fragment), new C508440Jq3(new ALambdaS908S0100000_24(this, 199)));
        c1043750d9uLIZIZ.d.observe(LJJIIZI(mContext, fragment), new C508440Jq3(new ALambdaS908S0100000_24(this, 201)));
        c1043750d9uLIZIZ.f.observe(LJJIIZI(mContext, fragment), new C508440Jq3(new ALambdaS908S0100000_24(this, CameraPositionSearchWaitTime.DEFAULT)));
        if (CommentFeatureSettingsForDiggBuryChain.LIZ() && !Intrinsics.areEqual(commentRegion, "COMMENT_REPLY_TREE")) {
            if (fragment != 0) {
                C895003Uz.LIZIZ(fragment, new ALambdaS855S0100000_24(this, 295));
            } else if (mContext instanceof FragmentActivity) {
                C895003Uz.LIZIZ(mContext, new ALambdaS855S0100000_24(this, 296));
            }
        }
        if (C1046360dE7.LIZ()) {
            if (fragment != 0 && (view = fragment.getView()) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y1q)) != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            if (viewInflate instanceof DmtStatusView) {
                dmtStatusView = (DmtStatusView) viewInflate;
            } else {
                dmtStatusView = null;
            }
            this.j = dmtStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(null);
            }
        }
        VM vm = this.a;
        mContext = fragment != 0 ? fragment : mContext;
        vm.getClass();
        StateViewModel.jl1(InterfaceC1044810dBc.class, this, mContext);
    }
}
