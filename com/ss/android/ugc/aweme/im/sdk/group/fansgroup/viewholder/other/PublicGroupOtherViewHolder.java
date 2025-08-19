package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other;

import X.C1435605ct;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1848800y6N;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PublicGroupOtherViewHolder extends C1435605ct {
    public static final /* synthetic */ int f = 0;
    public final DuxTextView d;
    public final Lazy e;

    @Override // X.C1435605ct
    public final void onAttachedToWindow() {
        int iIntValue;
        String strValueOf;
        SelfFansGroupViewModel selfFansGroupViewModel = (SelfFansGroupViewModel) this.e.getValue();
        if (selfFansGroupViewModel != null && !selfFansGroupViewModel.P) {
            selfFansGroupViewModel.P = true;
            String str = C1848800y6N.LIZ;
            Integer value = selfFansGroupViewModel.E.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            if (iIntValue > 99) {
                strValueOf = "99+";
            } else {
                strValueOf = String.valueOf(iIntValue);
            }
            C1848800y6N.LJJLJLI("personal_homepage", "my_group_list", "show", strValueOf);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupOtherViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.count);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(view, 306));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    @Override // X.C1435605ct
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup r5, int r6) {
        /*
            r4 = this;
            android.view.View r2 = r4.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2774(0xad6, float:3.887E-42)
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.bytedance.dux.text.DuxTextView r3 = r4.d
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 40
            r2.append(r0)
            kotlin.Lazy r0 = r4.e
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel r0 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel) r0
            if (r0 == 0) goto L54
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.E
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L4c
            int r1 = r0.intValue()
        L34:
            X.0xko r0 = X.C1838770xqC.LIZ
            r0 = 99
            if (r1 <= r0) goto L4e
            java.lang.String r0 = "99+"
        L3c:
            r2.append(r0)
            r0 = 41
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.setText(r0)
            return
        L4c:
            r1 = 0
            goto L34
        L4e:
            java.lang.String r0 = java.lang.String.valueOf(r1)
            if (r0 != 0) goto L3c
        L54:
            java.lang.String r0 = "0"
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.PublicGroupOtherViewHolder.i2(com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup, int):void");
    }
}
