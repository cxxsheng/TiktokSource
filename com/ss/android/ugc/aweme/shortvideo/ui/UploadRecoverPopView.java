package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0TYF;
import X.C1261570ipE;
import X.C2201671AzS;
import X.C2268221DjV;
import X.C433390GsI;
import X.C545560LLb;
import X.C765500Tth;
import X.C851540XLx;
import X.InterfaceC839100Wp7;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadRecoverPopView extends PopupWindow implements InterfaceC839100Wp7 {
    public final FragmentActivity a;
    public final AwemeDraft b;
    public final boolean c;
    public final String d;
    public final PublishFailBannerView e;
    public final View f;
    public final PullUpLayout g;
    public C433390GsI h;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.UploadRecoverPopView$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, UploadRecoverPopView.class, "dismiss", "dismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((PopupWindow) this.receiver);
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        PullUpLayout pullUpLayout;
        PullUpLayout pullUpLayout2;
        if (isShowing() && !this.a.isFinishing() && (pullUpLayout = this.g) != null && pullUpLayout.hasWindowFocus() && (pullUpLayout2 = this.g) != null) {
            pullUpLayout2.LIZ(0.0f, true);
        }
        if (isShowing()) {
            C2201671AzS.LIZ();
            C545560LLb.LIZJ.LJIIJ("Publish | remove recover path by dismiss panel");
        }
        C433390GsI c433390GsI = this.h;
        if (c433390GsI != null) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.getDataWatcher().unregisterListener(c433390GsI);
        }
        this.h = null;
        try {
            if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
                C851540XLx.LIZ(this);
            }
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upl14", "dis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String creationId = this.d;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Iterator it = ((ArrayList) C0TYF.LIZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((UploadRecoverPopView) next).d, creationId)) {
                if (next != null) {
                    ((ArrayList) C0TYF.LIZ).remove(next);
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0173  */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0GsI, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher$DraftDataCallback] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.UploadRecoverPopView.LIZJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadRecoverPopView(AwemeDraft mDraft, FragmentActivity mFragmentActivity, boolean z) {
        super(mFragmentActivity);
        Intrinsics.checkNotNullParameter(mFragmentActivity, "mFragmentActivity");
        Intrinsics.checkNotNullParameter(mDraft, "mDraft");
        this.a = mFragmentActivity;
        this.b = mDraft;
        this.c = z;
        String strLJJIII = mDraft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        this.d = strLJJIII;
        PublishFailBannerView publishFailBannerView = new PublishFailBannerView(mFragmentActivity, new AnonymousClass1(this));
        View view = publishFailBannerView.LIZ;
        this.f = view;
        PullUpLayout pullUpLayout = (PullUpLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u72);
        if (pullUpLayout != null) {
            pullUpLayout.setPullUpListener(this);
        } else {
            pullUpLayout = null;
        }
        this.g = pullUpLayout;
        this.e = publishFailBannerView;
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(view);
        setWidth(UIUtils.getScreenWidth(C765500Tth.LIZIZ()));
        setHeight(-2);
        setAnimationStyle(R.style.__res_0x7f120ae3);
    }
}
