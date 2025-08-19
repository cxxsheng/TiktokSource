package com.ss.android.ugc.aweme.comment.audiocomment.keyboard;

import X.C1037840d0N;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1063260dfN;
import X.C1063270dfO;
import X.InterfaceC1053190dP8;
import Y.ACListenerS57S0100000_20;
import Y.ATListenerS626S0100000_20;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezpermission.EzPermission;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class AudioCommentRecordBtnModule2 extends BaseCmtInputModule<C1063270dfO, C1063260dfN> implements InterfaceC1053190dP8 {

    /* renamed from: m, reason: collision with root package name */
    public ViewStubDelegate<View> f8961m;
    public boolean n;
    public boolean o;

    @Override // X.InterfaceC1053190dP8
    public final boolean Y90() {
        View viewLIZJ;
        ViewStubDelegate<View> viewStubDelegate = this.f8961m;
        if (viewStubDelegate == null || (viewLIZJ = viewStubDelegate.LIZJ()) == null || viewLIZJ.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1053190dP8
    public final void re(boolean z) {
        View viewLIZJ;
        int i;
        ViewStubDelegate<View> viewStubDelegate = this.f8961m;
        if (viewStubDelegate != null && (viewLIZJ = viewStubDelegate.LIZJ()) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewLIZJ.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        View viewLIZLLL;
        View viewLIZJ;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        ViewStubDelegate<View> viewStubDelegateLIZ = C1037840d0N.LIZ(R.id.a9l, rootView, false);
        this.f8961m = viewStubDelegateLIZ;
        if (viewStubDelegateLIZ != null) {
            viewStubDelegateLIZ.LJII(8);
        }
        ViewStubDelegate<View> viewStubDelegate = this.f8961m;
        if (viewStubDelegate != null && (viewLIZJ = viewStubDelegate.LIZJ()) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZJ, new ATListenerS626S0100000_20(this, 3));
        }
        ViewStubDelegate<View> viewStubDelegate2 = this.f8961m;
        if (viewStubDelegate2 != null && (viewLIZLLL = viewStubDelegate2.LIZLLL(R.id.k1x)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZLLL, new ACListenerS57S0100000_20(this, 71));
        }
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentRecordBtnModule2$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1063270dfO) obj).LIZ;
            }
        }, new AudioCommentRecordBtnModule2$initView$2(this, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioCommentRecordBtnModule2(C1055690dTA inputContext, C1063260dfN viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1053190dP8.class, this, fragment);
        }
        this.n = EzPermission.isGranted(inputContext.b, "android.permission.RECORD_AUDIO");
    }
}
