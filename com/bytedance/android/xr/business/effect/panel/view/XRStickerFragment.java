package com.bytedance.android.xr.business.effect.panel.view;

import X.C1812130x9E;
import X.C1814920xDj;
import X.C1817510xHu;
import X.C1818730xJs;
import X.C1818740xJt;
import X.C1818960xKF;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1823080xQt;
import X.C1823090xQu;
import X.C1823140xQz;
import X.C1824920xTr;
import X.C709000Rkl;
import X.InterfaceC1818750xJu;
import X.InterfaceC1822700xQH;
import X.InterfaceC1823150xR0;
import X.InterfaceC1825220xUL;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xr.business.effect.panel.view.XRStickerFragment;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.interaction.chain.StickerDispatcher;
import com.bytedance.android.xr.interaction.model.XRStickerState;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XRStickerFragment extends StickerCategoryFragment implements InterfaceC1823150xR0, InterfaceC1818750xJu {
    public static final C1818960xKF G = new Object() { // from class: X.0xKF
    };
    public XRStickerListViewModel A;
    public C1824920xTr B;
    public C1818740xJt C;
    public C1818730xJs D;
    public boolean E;
    public boolean F;
    public Function0<String> z;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/xr/business/effect/panel/view/XRStickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "XRStickerFragment";
    }

    public XRStickerFragment() {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1818730xJs c1818730xJs = this.D;
        if (c1818730xJs != null) {
            ((ArrayList) c1818730xJs.LIZ).remove(this);
        }
        OperationManager operationManager = OperationManager.LIZ;
        String str = this.r;
        if (str == null) {
            str = "";
        }
        InterfaceC1822700xQH interfaceC1822700xQH = (InterfaceC1822700xQH) ((LinkedHashMap) OperationManager.LIZLLL).get(1);
        if (interfaceC1822700xQH != null && (interfaceC1822700xQH instanceof StickerDispatcher)) {
            StickerDispatcher stickerDispatcher = (StickerDispatcher) interfaceC1822700xQH;
            if (stickerDispatcher.LIZLLL.containsKey(str)) {
                stickerDispatcher.LIZLLL.remove(str);
            }
        }
        this.E = false;
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final InterfaceC1825220xUL HV() {
        XRStickerListViewModel xRStickerListViewModel;
        XRStickerListViewModel xRStickerListViewModel2;
        Pair<CommonDataState, Integer> pairEl1;
        CommonDataState first;
        XRStickerListViewModel xRStickerListViewModel3 = this.A;
        if (xRStickerListViewModel3 == null) {
            xRStickerListViewModel3 = new XRStickerListViewModel(this, getStickerDataManager(), getClickController(), getTagHandler());
            this.A = xRStickerListViewModel3;
            C1818740xJt c1818740xJt = this.C;
            if (c1818740xJt != null) {
                String mCategoryName = getMCategoryName();
                xRStickerListViewModel3.p = c1818740xJt.LIZJ;
                xRStickerListViewModel3.q = c1818740xJt.LIZ;
                xRStickerListViewModel3.r = c1818740xJt.LIZLLL;
                xRStickerListViewModel3.s = c1818740xJt;
                xRStickerListViewModel3.f7363t = mCategoryName;
                xRStickerListViewModel3.j.observe(this, C1823140xQz.a);
            }
            Effect effect = C1812130x9E.LIZIZ;
            if (effect != null && (((xRStickerListViewModel = this.A) == null || (pairEl1 = xRStickerListViewModel.el1(effect)) == null || (first = pairEl1.getFirst()) == null || first == CommonDataState.UNKNOWN || first == CommonDataState.NOT_DOWNLOAD) && (xRStickerListViewModel2 = this.A) != null)) {
                xRStickerListViewModel2.fl1(effect, XRStickerState.LOADING);
            }
        }
        return xRStickerListViewModel3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0xAt] */
    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter IV() {
        /*
            r8 = this;
            X.0xTr r2 = r8.B
            if (r2 != 0) goto L3d
            X.0xTr r2 = new X.0xTr
            X.0RRo r3 = r8.getStickerDataManager()
            X.0Rke r4 = r8.getTagHandler()
            X.0xUL r5 = r8.getListViewModel()
            X.0RSW r0 = r8.getRequiredDependency()
            X.0xUS r6 = r0.LJFF
            X.0xHu r0 = X.C1817510xHu.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = X.C1817510xHu.LIZJ()
            if (r0 == 0) goto L3e
            boolean r1 = r0.LJJIIJZLJL()
            r0 = 1
            if (r1 != r0) goto L3e
        L27:
            X.0xAt r7 = new X.0xAt
            r7.<init>()
        L2c:
            r2.<init>(r3, r4, r5, r6, r7)
            r8.B = r2
            X.0xJt r1 = r8.C
            if (r1 == 0) goto L3d
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.LIZ
            r2.o = r0
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.LIZ
            com.bytedance.android.xr.business.effect.panel.view.XRSearchStickerAdapter.w = r0
        L3d:
            return r2
        L3e:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = X.C1817510xHu.LIZJ()
            r7 = 0
            if (r0 == 0) goto L2c
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r0.LJI
            if (r0 == 0) goto L2c
            com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam$ApplyEffectParams r0 = r0.getAutoApplyEffectParams()
            if (r0 == 0) goto L2c
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.effect.panel.view.XRStickerFragment.IV():com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter");
    }

    @Override // X.InterfaceC1818750xJu
    public final void Th() {
        if (this.F) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onButtonSwitch mCategoryKey: ");
            sb.append(this.r);
            sb.append(" is visible and start fresh");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker_fragment] XRStickerFragment", StringBuilderCache.release(sb), 1);
            ADAPTER adapter = this.f;
            if (adapter != 0) {
                adapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onButtonSwitch mCategoryKey: ");
        sb2.append(this.r);
        sb2.append(" is invisible and wait fresh");
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker_fragment] XRStickerFragment", StringBuilderCache.release(sb2), 1);
        this.E = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        ServerRoom serverRoom;
        Long otherImUid;
        Effect effect;
        super.onResume();
        XRStickerListViewModel xRStickerListViewModel = this.A;
        if (xRStickerListViewModel != null) {
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (otherImUid = serverRoom.getOtherImUid(XrUserManager.LIZJ())) != null) {
                if (otherImUid.longValue() != xRStickerListViewModel.r) {
                    C1823090xQu.LIZ.getClass();
                    C1823080xQt c1823080xQtLIZJ = C1823090xQu.LIZJ((String) ((LinkedHashMap) C1823090xQu.LIZLLL).get(Long.valueOf(xRStickerListViewModel.r)));
                    if (c1823080xQtLIZJ != null && (effect = c1823080xQtLIZJ.LIZJ) != null) {
                        xRStickerListViewModel.fl1(effect, XRStickerState.UN_CHECKED);
                    }
                    xRStickerListViewModel.r = otherImUid.longValue();
                }
            }
        }
    }

    @Override // X.InterfaceC1823150xR0
    public final void requestSelectSticker(final C709000Rkl<Effect> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C1822620xQ9.LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerFragment.requestSelectSticker.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestSelectSticker: ");
                sb.append(request);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker_fragment] XRStickerFragment", StringBuilderCache.release(sb), 1);
                XRStickerListViewModel xRStickerListViewModel = this.A;
                if (xRStickerListViewModel != null) {
                    xRStickerListViewModel.requestSelectSticker(request);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1818750xJu
    public final void gh(Effect effect) {
        Function1<? super Function0<Unit>, Unit> function1;
        Intrinsics.checkNotNullParameter(effect, "effect");
        XRStickerListViewModel xRStickerListViewModel = this.A;
        if (xRStickerListViewModel != null) {
            ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(effect, xRStickerListViewModel, 13);
            C1814920xDj.LIZ.getClass();
            if (C1814920xDj.LIZ()) {
                C1818740xJt c1818740xJt = xRStickerListViewModel.s;
                if (c1818740xJt != null && (function1 = c1818740xJt.LJ) != null) {
                    function1.invoke(new ALambdaS867S0100000_36(aLambdaS561S0200000_36, (Function0<Unit>) 47));
                }
            } else {
                aLambdaS561S0200000_36.invoke();
            }
            xRStickerListViewModel.fl1(effect, XRStickerState.LOADING);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.F = z;
        if (z && this.E) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentTab: {");
            sb.append(this.r);
            sb.append("} is visible and waitToTransRemote so start  refresh");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker_fragment] XRStickerFragment", StringBuilderCache.release(sb), 1);
            ADAPTER adapter = this.f;
            if (adapter != 0) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() == null || !vV()) {
            return;
        }
        this.E = false;
        C1818730xJs c1818730xJs = this.D;
        if (c1818730xJs != null) {
            ((ArrayList) c1818730xJs.LIZ).add(this);
        }
        OperationManager operationManager = OperationManager.LIZ;
        String str = this.r;
        if (str == null) {
            str = "";
        }
        InterfaceC1822700xQH interfaceC1822700xQH = (InterfaceC1822700xQH) ((LinkedHashMap) OperationManager.LIZLLL).get(1);
        if (interfaceC1822700xQH != null && (interfaceC1822700xQH instanceof StickerDispatcher)) {
            ((StickerDispatcher) interfaceC1822700xQH).LIZLLL.put(str, this);
        }
        InterfaceC1825220xUL<Effect> listViewModel = getListViewModel();
        Intrinsics.checkNotNull(listViewModel, "null cannot be cast to non-null type com.bytedance.android.xr.business.effect.panel.view.XRStickerListViewModel");
        ((XRStickerListViewModel) listViewModel).v.observe(this, new Observer() { // from class: X.0xQx
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                int iLLLLJI;
                Pair pair = (Pair) obj;
                if (pair != null) {
                    XRStickerFragment xRStickerFragment = this.a;
                    Object first = pair.getFirst();
                    pair.getSecond();
                    ADAPTER adapter = xRStickerFragment.f;
                    if (adapter != 0 && (iLLLLJI = adapter.LLLLJI(first)) >= 0) {
                        adapter.notifyItemChanged(iLLLLJI + 1, first);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1823150xR0
    public final void Ee(String categoryKey, Effect effect, XRStickerState state) {
        XRStickerListViewModel xRStickerListViewModel;
        MutableLiveData<Map<String, XRStickerState>> mutableLiveData;
        Map<String, XRStickerState> value;
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(state, "state");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStickerState currentCategory: ");
        sb.append(this.r);
        sb.append(" categoryKey: ");
        sb.append(categoryKey);
        sb.append(", effect: ");
        sb.append(effect.getEffectId());
        sb.append(", ");
        sb.append(effect.getName());
        sb.append(" state: ");
        sb.append(state);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker_fragment] XRStickerFragment", StringBuilderCache.release(sb), 1);
        XRStickerListViewModel xRStickerListViewModel2 = this.A;
        if ((xRStickerListViewModel2 == null || (mutableLiveData = xRStickerListViewModel2.u) == null || (value = mutableLiveData.getValue()) == null || value.get(effect.getEffectId()) != state) && (xRStickerListViewModel = this.A) != null) {
            xRStickerListViewModel.fl1(effect, state);
        }
    }
}
