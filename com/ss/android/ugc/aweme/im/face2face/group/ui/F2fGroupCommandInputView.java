package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.AbstractC1376060lnt;
import X.AnonymousClass0423;
import X.C085A;
import X.C0XNL;
import X.C13443057u;
import android.content.Context;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class F2fGroupCommandInputView extends AbstractC1376060lnt {
    public F2fGroupCommandInputCellAdapter l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10580m;

    public final F2fGroupCommandInputCellAdapter getAdapter() {
        return this.l;
    }

    public final F2fGroupCommandDisplayView getPwdDisplayView() {
        Object value = this.f10580m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (F2fGroupCommandDisplayView) value;
    }

    @Override // X.AbstractC1376060lnt
    public final void LIZIZ() {
        getPwdDisplayView().LIZ(4);
        TimonTransmit.android_view_View_post(getInputContainerView(), new Runnable() { // from class: com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupCommandInputView$init2$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fMin;
                float f;
                float width = this.a.getInputContainerView().getWidth();
                float height = this.a.getInputContainerView().getHeight();
                float fLIZ = C085A.LIZ(336.0f);
                float fLIZ2 = C085A.LIZ(380.0f);
                if (height / width > 1.357f) {
                    fMin = Math.min(fLIZ, width);
                    f = 1.357f * fMin;
                } else {
                    float fMin2 = Math.min(fLIZ2, height);
                    fMin = fMin2 / 1.357f;
                    f = fMin2;
                }
                Size size = new Size((int) fMin, (int) f);
                ViewGroup.LayoutParams layoutParams = this.a.getRcvPwdInput().getLayoutParams();
                layoutParams.width = size.getWidth();
                layoutParams.height = size.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getRcvPwdInput(), layoutParams);
                this.a.getRcvPwdInput().setLayoutManager(new GridLayoutManager(this.a.getContext(), 3));
                float width2 = size.getWidth();
                float f2 = 0.071428575f * width2;
                F2fGroupCommandInputView f2fGroupCommandInputView = this.a;
                F2fGroupCommandInputCellAdapter f2fGroupCommandInputCellAdapter = new F2fGroupCommandInputCellAdapter(f2fGroupCommandInputView.getInputCommandData());
                F2fGroupCommandInputView f2fGroupCommandInputView2 = this.a;
                f2fGroupCommandInputCellAdapter.f = (int) (0.2857143f * width2);
                f2fGroupCommandInputCellAdapter.c = (int) (width2 * 0.14285715f);
                if (f2fGroupCommandInputView2.getParams().isNumberUiForHLG()) {
                    f2fGroupCommandInputCellAdapter.d = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    f2fGroupCommandInputCellAdapter.e = Integer.valueOf(R.drawable.__res_0x7f0820c8);
                }
                f2fGroupCommandInputCellAdapter.g = new ALambdaS860S0100000_29(f2fGroupCommandInputView2, 391);
                f2fGroupCommandInputCellAdapter.h = new ALambdaS913S0100000_29(f2fGroupCommandInputView2, 365);
                f2fGroupCommandInputView.setAdapter(f2fGroupCommandInputCellAdapter);
                this.a.getRcvPwdInput().addItemDecoration(new GridSpacingItemDecoration(3, (int) f2, false));
                F2fGroupCommandInputCellAdapter adapter = this.a.getAdapter();
                if (adapter != null) {
                    this.a.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (int i = 1; i < 10; i++) {
                        C13443057u c13443057u = new C13443057u(2);
                        String strValueOf = String.valueOf(i);
                        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                        c13443057u.LIZIZ = strValueOf;
                        arrayList.add(c13443057u);
                    }
                    arrayList.add(new C13443057u(0));
                    C13443057u c13443057u2 = new C13443057u(2);
                    String strValueOf2 = String.valueOf(0);
                    Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
                    c13443057u2.LIZIZ = strValueOf2;
                    arrayList.add(c13443057u2);
                    arrayList.add(new C13443057u(1));
                    ((ArrayList) adapter.b).clear();
                    ((ArrayList) adapter.b).addAll(arrayList);
                }
                this.a.getRcvPwdInput().setAdapter(this.a.getAdapter());
            }
        });
    }

    public final void LIZJ() {
        C13443057u c13443057u;
        F2fGroupCommandInputCellAdapter f2fGroupCommandInputCellAdapter = this.l;
        if (f2fGroupCommandInputCellAdapter != null && (c13443057u = (C13443057u) CollectionsKt___CollectionsKt.lastOrNull((List) f2fGroupCommandInputCellAdapter.b)) != null && c13443057u.LIZ == 1) {
            f2fGroupCommandInputCellAdapter.notifyItemChanged(CollectionsKt__CollectionsKt.getLastIndex(f2fGroupCommandInputCellAdapter.b));
        }
    }

    @Override // X.AbstractC1376060lnt
    public int getLayout() {
        if (getParams().isNumberUiForHLG()) {
            return R.layout.__res_0x7f0d1314;
        }
        return R.layout.__res_0x7f0d1313;
    }

    @Override // X.AbstractC1376060lnt
    public final void LIZ() {
        AnonymousClass0423 anonymousClass0423;
        super.LIZ();
        F2fGroupCommandDisplayView pwdDisplayView = getPwdDisplayView();
        int childCount = pwdDisplayView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(pwdDisplayView, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AnonymousClass0423) && (anonymousClass0423 = (AnonymousClass0423) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                anonymousClass0423.LIZIZ(false);
            }
        }
        LIZJ();
    }

    public final void setAdapter(F2fGroupCommandInputCellAdapter f2fGroupCommandInputCellAdapter) {
        this.l = f2fGroupCommandInputCellAdapter;
    }

    @Override // X.AbstractC1376060lnt, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupCommandInputView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupCommandInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fGroupCommandInputView(Context context, EnterF2fParams params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f10580m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 392));
    }
}
