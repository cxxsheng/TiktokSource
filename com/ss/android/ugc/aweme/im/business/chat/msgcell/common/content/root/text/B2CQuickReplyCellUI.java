package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05ED;
import X.C05I3;
import X.C05I4;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class B2CQuickReplyCellUI extends AbsCellUI<B2cQuickReplyState> {
    public C05ED B2cQuickReplyTypeStub;
    public ViewStub viewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.bjg;
    }

    public final C05ED getB2cQuickReplyTypeStub() {
        return this.B2cQuickReplyTypeStub;
    }

    public final void setB2cQuickReplyTypeStub(C05ED c05ed) {
        this.B2cQuickReplyTypeStub = c05ed;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1ba1);
        ViewStub viewStub2 = this.viewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((B2cQuickReplyState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(B2cQuickReplyState state, int i, List<? extends Object> payloads) {
        List<String> list;
        Context context;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!state.getCanShow()) {
            C05ED c05ed = this.B2cQuickReplyTypeStub;
            if (c05ed != null) {
                c05ed.setVisibility(8);
                return;
            }
            return;
        }
        C05I3 data = state.getData();
        if (data != null && (list = data.LIZ) != null && (!list.isEmpty())) {
            if (this.B2cQuickReplyTypeStub == null) {
                ViewStub viewStub = this.viewStub;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                    viewStub = null;
                }
                this.B2cQuickReplyTypeStub = new C05ED(viewStub);
            }
            C05ED c05ed2 = this.B2cQuickReplyTypeStub;
            if (c05ed2 != null) {
                c05ed2.c = state.getCallback();
            }
            C05ED c05ed3 = this.B2cQuickReplyTypeStub;
            if (c05ed3 != null) {
                c05ed3.setVisibility(0);
            }
            C05ED c05ed4 = this.B2cQuickReplyTypeStub;
            if (c05ed4 != null) {
                C05I3 data2 = state.getData();
                Intrinsics.checkNotNullParameter(data2, "data2");
                c05ed4.d = data2;
                LinearLayout linearLayout2 = c05ed4.a;
                if (linearLayout2 != null && (context = linearLayout2.getContext()) != null) {
                    for (DuxTextView duxTextView : c05ed4.b) {
                        if (duxTextView != null) {
                            duxTextView.setVisibility(8);
                        }
                    }
                    List<String> list2 = data2.LIZ;
                    if (list2 != null) {
                        int i2 = 0;
                        for (Object obj : list2) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            String str = (String) obj;
                            DuxTextView[] duxTextViewArr = c05ed4.b;
                            if (i2 < duxTextViewArr.length) {
                                DuxTextView duxTextView2 = duxTextViewArr[i2];
                                if (duxTextView2 == null) {
                                    duxTextView2 = new DuxTextView(context, null, 0);
                                }
                                duxTextView2.setVisibility(0);
                                duxTextView2.setText(str);
                                duxTextView2.setText(str);
                                duxTextView2.setTextSize(2, 15.0f);
                                duxTextView2.setGravity(17);
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setShape(0);
                                gradientDrawable.setCornerRadius(UExKt.LIZ(12.0f));
                                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), data2.LIZIZ));
                                gradientDrawable.setStroke(data2.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), data2.LJ));
                                duxTextView2.setBackground(gradientDrawable);
                                duxTextView2.setPadding(UExKt.LIZIZ(16), UExKt.LIZIZ(8), UExKt.LIZIZ(16), UExKt.LIZIZ(8));
                                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), data2.LIZJ));
                                duxTextView2.setTypeface(duxTextView2.getTypeface(), 1);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, c05ed4, 633));
                                LinearLayout linearLayout3 = c05ed4.a;
                                if (linearLayout3 != null && linearLayout3.indexOfChild(duxTextView2) == -1 && (linearLayout = c05ed4.a) != null) {
                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, UExKt.LIZIZ(36));
                                    if (i2 != 0) {
                                        layoutParams.topMargin = UExKt.LIZIZ(4);
                                    }
                                    layoutParams.gravity = 8388611;
                                    linearLayout.addView(duxTextView2, layoutParams);
                                }
                                c05ed4.b[i2] = duxTextView2;
                            }
                            i2 = i3;
                        }
                    }
                }
            }
        }
    }
}
