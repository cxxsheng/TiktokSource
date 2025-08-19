package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom;

import X.C09FV;
import X.C2383509Fm;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class BottomEntertainmentCollectPresenter extends C09FV {
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1 A[PHI: r1 r14 r15 r16
      0x00a1: PHI (r1v13 java.lang.String) = (r1v7 java.lang.String), (r1v14 java.lang.String) binds: [B:77:0x00e5, B:51:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r14v9 java.lang.String) = (r14v3 java.lang.String), (r14v10 java.lang.String) binds: [B:77:0x00e5, B:51:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r15v8 java.lang.Integer) = (r15v2 java.lang.Integer), (r15v9 java.lang.Integer) binds: [B:77:0x00e5, B:51:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r16v7 java.lang.Long) = (r16v1 java.lang.Long), (r16v8 java.lang.Long) binds: [B:77:0x00e5, B:51:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9 A[PHI: r0 r1 r14 r15 r16 r19
      0x00b9: PHI (r0v17 java.lang.String) = (r0v15 java.lang.String), (r0v18 java.lang.String) binds: [B:83:0x00ee, B:61:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r1v11 java.lang.String) = (r1v9 java.lang.String), (r1v12 java.lang.String) binds: [B:83:0x00ee, B:61:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r14v7 java.lang.String) = (r14v5 java.lang.String), (r14v8 java.lang.String) binds: [B:83:0x00ee, B:61:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r15v6 java.lang.Integer) = (r15v4 java.lang.Integer), (r15v7 java.lang.Integer) binds: [B:83:0x00ee, B:61:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r16v5 java.lang.Long) = (r16v3 java.lang.Long), (r16v6 java.lang.Long) binds: [B:83:0x00ee, B:61:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r19v2 java.lang.Integer) = (r19v0 java.lang.Integer), (r19v3 java.lang.Integer) binds: [B:83:0x00ee, B:61:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00df A[PHI: r14 r15
      0x00df: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v11 java.lang.String), (r14v11 java.lang.String) binds: [B:71:0x00dc, B:43:0x008b, B:45:0x008f] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r15v1 java.lang.Integer) = (r15v0 java.lang.Integer), (r15v10 java.lang.Integer), (r15v10 java.lang.Integer) binds: [B:71:0x00dc, B:43:0x008b, B:45:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4 A[PHI: r14 r15 r16
      0x00e4: PHI (r14v3 java.lang.String) = (r14v2 java.lang.String), (r14v10 java.lang.String), (r14v10 java.lang.String) binds: [B:74:0x00e1, B:48:0x0099, B:50:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r15v2 java.lang.Integer) = (r15v1 java.lang.Integer), (r15v9 java.lang.Integer), (r15v9 java.lang.Integer) binds: [B:74:0x00e1, B:48:0x0099, B:50:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r16v1 java.lang.Long) = (r16v0 java.lang.Long), (r16v8 java.lang.Long), (r16v8 java.lang.Long) binds: [B:74:0x00e1, B:48:0x0099, B:50:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8 A[PHI: r1 r14 r15 r16
      0x00e8: PHI (r1v8 java.lang.String) = (r1v7 java.lang.String), (r1v13 java.lang.String), (r1v13 java.lang.String) binds: [B:77:0x00e5, B:53:0x00a3, B:55:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r14v4 java.lang.String) = (r14v3 java.lang.String), (r14v9 java.lang.String), (r14v9 java.lang.String) binds: [B:77:0x00e5, B:53:0x00a3, B:55:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r15v3 java.lang.Integer) = (r15v2 java.lang.Integer), (r15v8 java.lang.Integer), (r15v8 java.lang.Integer) binds: [B:77:0x00e5, B:53:0x00a3, B:55:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r16v2 java.lang.Long) = (r16v1 java.lang.Long), (r16v7 java.lang.Long), (r16v7 java.lang.Long) binds: [B:77:0x00e5, B:53:0x00a3, B:55:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec A[PHI: r0 r1 r14 r15 r16
      0x00ec: PHI (r0v15 java.lang.String) = (r0v14 java.lang.String), (r0v18 java.lang.String), (r0v18 java.lang.String) binds: [B:80:0x00e9, B:58:0x00ad, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r1v9 java.lang.String) = (r1v8 java.lang.String), (r1v12 java.lang.String), (r1v12 java.lang.String) binds: [B:80:0x00e9, B:58:0x00ad, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r14v5 java.lang.String) = (r14v4 java.lang.String), (r14v8 java.lang.String), (r14v8 java.lang.String) binds: [B:80:0x00e9, B:58:0x00ad, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r15v4 java.lang.Integer) = (r15v3 java.lang.Integer), (r15v7 java.lang.Integer), (r15v7 java.lang.Integer) binds: [B:80:0x00e9, B:58:0x00ad, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r16v3 java.lang.Long) = (r16v2 java.lang.Long), (r16v6 java.lang.Long), (r16v6 java.lang.Long) binds: [B:80:0x00e9, B:58:0x00ad, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0() {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom.BottomEntertainmentCollectPresenter.c0():void");
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        MutableLiveData mutableLiveData;
        StateFlow<Boolean> stateFlow;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null) {
            mutableLiveData = holderRootVMU.b;
        } else {
            mutableLiveData = null;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 216));
        HolderRootVM holderRootVMU2 = U();
        if (holderRootVMU2 != null) {
            stateFlow = holderRootVMU2.f;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new BottomEntertainmentCollectPresenter$onBindInner$2(this, null));
        DuxButton duxButton = (DuxButton) T(R.id.d5k);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS18S0200000_4(this, duxButton, 251));
        }
    }

    public final void b0(boolean z) {
        Drawable drawable;
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        DuxButton duxButton = (DuxButton) T(R.id.d5k);
        if (duxButton != null) {
            duxButton.endLoading();
            if (z) {
                drawable = ContextCompat.getDrawable(duxButton.getContext(), R.drawable.__res_0x7f082f0d);
            } else {
                drawable = ContextCompat.getDrawable(duxButton.getContext(), R.drawable.__res_0x7f082f14);
            }
            duxButton.setIcon(drawable);
            if (z) {
                str = "已收藏";
            } else {
                str = "收藏";
            }
            duxButton.setText(str);
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.__res_0x7f060111);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.ConstTextInverse);
            }
            duxButton.setIconTint(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        }
    }
}
