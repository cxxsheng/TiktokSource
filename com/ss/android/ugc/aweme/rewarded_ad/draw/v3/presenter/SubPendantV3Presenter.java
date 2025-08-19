package com.ss.android.ugc.aweme.rewarded_ad.draw.v3.presenter;

import X.C19OK;
import X.C19OR;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.net.URLEncoder;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SubPendantV3Presenter extends QPresenter {
    public C19OR a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 525));
    public final SubPendantV3Presenter$onSubPendantReady$1 d = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.rewarded_ad.draw.v3.presenter.SubPendantV3Presenter$onSubPendantReady$1
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            SubPendantV3Presenter subPendantV3Presenter = this.a;
            C19OR c19or = subPendantV3Presenter.a;
            if (c19or != null) {
                c19or.LIZ(new ALambdaS928S0100000_44(subPendantV3Presenter, 180));
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventCenter.unregisterJsEventSubscriber("on_sub_pendant_ready", this.d);
        BulletCardView bulletCardView = (BulletCardView) this.c.getValue();
        if (bulletCardView != null) {
            bulletCardView.release();
        }
        C19OR c19or = this.a;
        if (c19or != null) {
            synchronized (c19or) {
                c19or.LIZ = null;
            }
        }
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C19OR c19or;
        BulletCardView bulletCardView;
        C19OK c19ok;
        boolean z = qModel instanceof C19OK;
        if (z && (c19ok = (C19OK) qModel) != null) {
            c19or = c19ok.b;
        } else {
            c19or = null;
        }
        this.a = c19or;
        EventCenter.registerJsEventSubscriber("on_sub_pendant_ready", this.d);
        if (z) {
            C19OK c19ok2 = (C19OK) qModel;
            if (!c19ok2.g && !this.b.get()) {
                this.b.set(true);
                String str = c19ok2.d;
                if (str != null) {
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    builderBuildUpon.appendQueryParameter("grand_award_schema", T(this, c19ok2.f));
                    builderBuildUpon.appendQueryParameter("retain_modal_schema", T(this, c19ok2.e));
                    Uri uriBuild = builderBuildUpon.build();
                    if (uriBuild != null && (bulletCardView = (BulletCardView) this.c.getValue()) != null) {
                        bulletCardView.loadUri(uriBuild, null, new IBulletLifeCycle.Base() { // from class: X.19OS
                            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                            public final void onClose() {
                                super.onClose();
                                C19OR c19or2 = this.a.a;
                                if (c19or2 != null) {
                                    synchronized (c19or2) {
                                        c19or2.LIZ = null;
                                    }
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public static String T(SubPendantV3Presenter subPendantV3Presenter, String str) {
        subPendantV3Presenter.getClass();
        if (str != null) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.dra3.v3.pre.sub16", "urencsaf1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
