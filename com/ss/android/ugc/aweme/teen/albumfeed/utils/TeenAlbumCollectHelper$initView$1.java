package com.ss.android.ugc.aweme.teen.albumfeed.utils;

import X.C0VSS;
import X.C0XNL;
import X.C1305620jyH;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes23.dex */
public final class TeenAlbumCollectHelper$initView$1 implements View.OnClickListener {
    public final /* synthetic */ TeenAlbumCollectHelper a;

    public TeenAlbumCollectHelper$initView$1(TeenAlbumCollectHelper teenAlbumCollectHelper) {
        this.a = teenAlbumCollectHelper;
    }

    /* renamed from: com.ss.android.ugc.aweme.teen.albumfeed.utils.TeenAlbumCollectHelper$initView$1$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, TeenAlbumCollectHelper.class, "updateCollectStatus", "updateCollectStatus()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((TeenAlbumCollectHelper) this.receiver).LIZJ();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, TeenAlbumCollectHelper$initView$1.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(TeenAlbumCollectHelper$initView$1 teenAlbumCollectHelper$initView$1, View view) {
        String simpleName;
        teenAlbumCollectHelper$initView$1.getClass();
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNeutralToast(teenAlbumCollectHelper$initView$1.a.LJIIIZ, R.string.__res_0x7f11891f).show();
        } else {
            C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
            if (!c1305620jyH.hasLogin()) {
                FragmentActivity fragmentActivity = teenAlbumCollectHelper$initView$1.a.LJIIIZ;
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", "");
                c1305620jyH.showLogin(fragmentActivity, "homepage_hot", "click_message", c0vss.LIZ, new AnonymousClass1(teenAlbumCollectHelper$initView$1.a));
            } else {
                teenAlbumCollectHelper$initView$1.a.LIZJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(teenAlbumCollectHelper$initView$1.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ut.TeenAlbumCollectHelper$initView$1", "com_ss_android_ugc_aweme_teen_albumfeed_utils_TeenAlbumCollectHelper$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
