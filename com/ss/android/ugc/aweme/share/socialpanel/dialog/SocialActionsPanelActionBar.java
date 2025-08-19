package com.ss.android.ugc.aweme.share.socialpanel.dialog;

import X.C0XNL;
import X.C1083960eCl;
import X.C1084130eD2;
import X.InterfaceC1083850eCa;
import X.InterfaceC1083860eCb;
import X.InterfaceC1428605bl;
import X.InterfaceC549240LZf;
import X.InterfaceC549260LZh;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SocialActionsPanelActionBar extends FrameLayout implements InterfaceC1083850eCa {
    public final Context a;
    public final RecyclerView b;
    public C1083960eCl c;
    public LinearLayoutManager d;
    public final C1084130eD2 e;
    public InterfaceC1083860eCb f;
    public final int[] g;

    @Override // X.InterfaceC1083850eCa
    public InterfaceC1428605bl getChannelListener() {
        return getVM().f12335m;
    }

    @Override // X.InterfaceC1083850eCa
    public InterfaceC549260LZh getNormalActionListener() {
        return getVM().l;
    }

    public final SocialActionsPanelVM getVM() {
        InterfaceC1083860eCb interfaceC1083860eCb = this.f;
        if (interfaceC1083860eCb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlsCallbackCallback");
            interfaceC1083860eCb = null;
        }
        return interfaceC1083860eCb.getViewModel();
    }

    @Override // X.InterfaceC1083850eCa
    public SocialActionsPanelVM getViewModel() {
        InterfaceC1083860eCb interfaceC1083860eCb = this.f;
        if (interfaceC1083860eCb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlsCallbackCallback");
            interfaceC1083860eCb = null;
        }
        return interfaceC1083860eCb.getViewModel();
    }

    @Override // X.InterfaceC1083850eCa
    public final void cancelDownload() {
        C1083960eCl c1083960eCl = this.c;
        if (c1083960eCl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionAdapter");
            c1083960eCl = null;
        }
        Function0<Unit> function0 = c1083960eCl.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZIZ() {
        LinearLayoutManager linearLayoutManager = this.d;
        LinearLayoutManager linearLayoutManager2 = null;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionLayoutManager");
            linearLayoutManager = null;
        }
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        LinearLayoutManager linearLayoutManager3 = this.d;
        if (linearLayoutManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionLayoutManager");
            linearLayoutManager3 = null;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
        LinearLayoutManager linearLayoutManager4 = this.d;
        if (linearLayoutManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionLayoutManager");
        } else {
            linearLayoutManager2 = linearLayoutManager4;
        }
        int iFindLastCompletelyVisibleItemPosition = linearLayoutManager2.findLastCompletelyVisibleItemPosition();
        if (iFindLastVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition < ((ArrayList) getVM().i).size()) {
            SocialActionsPanelVM vm = getVM();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            vm.getClass();
            if (((ArrayList) vm.i).isEmpty() || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                InterfaceC549240LZf interfaceC549240LZf = (InterfaceC549240LZf) ((ArrayList) vm.i).get(iFindFirstVisibleItemPosition);
                if (interfaceC549240LZf instanceof SheetAction) {
                    SheetAction sheetAction = (SheetAction) interfaceC549240LZf;
                    if (!vm.j.contains(sheetAction.key())) {
                        vm.j.add(sheetAction.key());
                        sheetAction.onFirstVisibleToUser(context);
                        if (iFindFirstVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                            vm.k.add(sheetAction.key());
                        }
                    }
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC1083850eCa
    public void setAnimationExpandPosition(Integer num) {
        if (num != null) {
            num.intValue();
            C1084130eD2 c1084130eD2 = this.e;
            c1084130eD2.getClass();
            c1084130eD2.LJIILL = num.intValue();
            this.b.setItemAnimator(this.e);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.di.SocialActionsPanelActionBar", "com_ss_android_ugc_aweme_share_socialpanel_dialog_SocialActionsPanelActionBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if ((r2 + 1) <= r6.size()) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        return;
     */
    @Override // X.InterfaceC1083850eCa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void insertDanSettingActions(java.util.List<? extends X.InterfaceC549240LZf> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "actions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0eCb r0 = r5.f
            r3 = 0
            if (r0 != 0) goto L10
            java.lang.String r0 = "mControlsCallbackCallback"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r3
        L10:
            com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM r4 = r0.getViewModel()
            java.util.List<X.0LZf> r0 = r4.i
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
            r2 = 0
        L1d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.share.socialpanel.actions.DanmakuSwitchAction
            if (r0 == 0) goto L36
            if (r2 >= 0) goto L3b
        L2d:
            int r1 = r2 + 1
            int r0 = r6.size()
            if (r1 <= r0) goto L3b
            return
        L36:
            int r2 = r2 + 1
            goto L1d
        L39:
            r2 = -1
            goto L2d
        L3b:
            int r1 = r2 + 1
            java.util.List<X.0LZf> r0 = r4.i
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1, r6)
            X.0eCl r0 = r5.c
            if (r0 != 0) goto L55
            java.lang.String r0 = "mActionAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L4d:
            int r0 = r6.size()
            r3.notifyItemRangeInserted(r1, r0)
            return
        L55:
            r3 = r0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanelActionBar.insertDanSettingActions(java.util.List):void");
    }

    @Override // X.InterfaceC1083850eCa
    public final void removeActions(List<? extends InterfaceC549240LZf> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        InterfaceC1083860eCb interfaceC1083860eCb = this.f;
        if (interfaceC1083860eCb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlsCallbackCallback");
            interfaceC1083860eCb = null;
        }
        SocialActionsPanelVM viewModel = interfaceC1083860eCb.getViewModel();
        for (InterfaceC549240LZf interfaceC549240LZf : actions) {
            Iterator it = ((ArrayList) viewModel.i).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next() == interfaceC549240LZf) {
                    if (i >= 0) {
                        if (i < ((ArrayList) viewModel.i).size()) {
                            ((ArrayList) viewModel.i).remove(i);
                        }
                        C1083960eCl c1083960eCl = this.c;
                        if (c1083960eCl == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mActionAdapter");
                            c1083960eCl = null;
                        }
                        c1083960eCl.notifyItemRemoved(i);
                    } else {
                        return;
                    }
                } else {
                    i++;
                }
            }
            return;
        }
    }

    @Override // X.InterfaceC1083850eCa
    public final void insertActions(List<? extends InterfaceC549240LZf> actions) {
        Integer numValueOf;
        View view;
        Intrinsics.checkNotNullParameter(actions, "actions");
        InterfaceC1083860eCb interfaceC1083860eCb = this.f;
        C1083960eCl c1083960eCl = null;
        if (interfaceC1083860eCb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlsCallbackCallback");
            interfaceC1083860eCb = null;
        }
        SocialActionsPanelVM viewModel = interfaceC1083860eCb.getViewModel();
        Iterator it = ((ArrayList) viewModel.i).iterator();
        int i = 0;
        while (it.hasNext()) {
            InterfaceC549240LZf interfaceC549240LZf = (InterfaceC549240LZf) it.next();
            if ((interfaceC549240LZf instanceof MultiStateDownloadAction) && ((MultiStateDownloadAction) interfaceC549240LZf).LIZJ()) {
                if (i >= 0) {
                    if (i < ((ArrayList) viewModel.i).size()) {
                        ((ArrayList) viewModel.i).remove(i);
                    }
                    C1083960eCl c1083960eCl2 = this.c;
                    if (c1083960eCl2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActionAdapter");
                        c1083960eCl2 = null;
                    }
                    InterfaceC1083850eCa interfaceC1083850eCa = c1083960eCl2.a;
                    RecyclerView.ViewHolder viewHolder = c1083960eCl2.d;
                    if (viewHolder != null && (view = viewHolder.itemView) != null) {
                        numValueOf = Integer.valueOf((int) view.getX());
                    } else {
                        numValueOf = null;
                    }
                    interfaceC1083850eCa.setAnimationExpandPosition(numValueOf);
                    c1083960eCl2.notifyItemRemoved(i);
                    ((ArrayList) viewModel.i).addAll(i, actions);
                    C1083960eCl c1083960eCl3 = this.c;
                    if (c1083960eCl3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActionAdapter");
                    } else {
                        c1083960eCl = c1083960eCl3;
                    }
                    c1083960eCl.notifyItemRangeInserted(i, actions.size());
                    return;
                }
                return;
            }
            i++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialActionsPanelActionBar(Context ctx, AttributeSet attributeSet) throws Throwable {
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = ctx;
        C1084130eD2 c1084130eD2 = new C1084130eD2();
        c1084130eD2.LJIILJJIL = 400L;
        this.e = c1084130eD2;
        this.g = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d33a9, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t__res_0x7f0a0389);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1083850eCa
    public final boolean LIZ(float f, float f2) {
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.g);
        int[] iArr = this.g;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int measuredWidth = getMeasuredWidth() + i2;
        int measuredHeight = getMeasuredHeight() + i3;
        int i4 = (int) f2;
        if (i3 > i4 || i4 > measuredHeight || i2 > (i = (int) f) || i > measuredWidth) {
            return false;
        }
        return true;
    }
}
