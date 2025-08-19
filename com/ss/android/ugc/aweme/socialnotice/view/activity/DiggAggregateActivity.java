package com.ss.android.ugc.aweme.socialnotice.view.activity;

import X.C0XE4;
import X.C114T;
import X.C114X;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19343610fH;
import X.C194826114b;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.api.QueryLikeUserListApi;
import com.ss.android.ugc.aweme.socialnotice.bean.LikeUserList;
import com.ss.android.ugc.aweme.views.CollapsibleTextView;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DiggAggregateActivity extends C0XE4 {
    public RecyclerView b;
    public DmtStatusView c;
    public CollapsibleTextView d;
    public ImageView e;
    public C194826114b f;
    public String g;
    public Long h;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 796));

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d04da;
    }

    public final C114X X3() {
        return (C114X) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.v.act.DiggAggregateActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_DiggAggregateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.soc.v.act.DiggAggregateActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_DiggAggregateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        long j;
        if (this.g != null) {
            final C114X c114xX3 = X3();
            String str = this.g;
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            c114xX3.getClass();
            QueryLikeUserListApi.LIZ.getClass();
            Single.fromObservable(C114T.LIZ().obtainLikeUserList(j, 0L, 0L, 30, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<LikeUserList>() { // from class: X.114Y
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    c114xX3.b.setValue(new C194827114c());
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    c114xX3.e.add(d);
                    c114xX3.b.setValue(C194829114e.LIZ);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(LikeUserList likeUserList) {
                    LikeUserList t2 = likeUserList;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C114X c114x = c114xX3;
                    c114x.d = t2;
                    ((ArrayList) c114x.a).clear();
                    if (t2.status_code == 0) {
                        if (C410370FwG.LIZ(t2.LJJLIIIJLJLI())) {
                            c114xX3.b.setValue(C194828114d.LIZ);
                            return;
                        }
                        List<C399600Fet> listLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                        if (listLJJLIIIJLJLI != null) {
                            ((ArrayList) c114xX3.a).addAll(listLJJLIIIJLJLI);
                        }
                        C114X c114x2 = c114xX3;
                        c114x2.b.setValue(new C194825114a(c114x2.a));
                        return;
                    }
                    c114xX3.b.setValue(new C194827114c());
                }
            });
            return;
        }
        CrashlyticsWrapper.log(6, "DiggAggregateActivity", "noticeId must not be null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Type inference failed for: r2v14, types: [X.114b, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.activity.DiggAggregateActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DiggAggregateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
