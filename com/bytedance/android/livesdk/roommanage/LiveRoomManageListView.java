package com.bytedance.android.livesdk.roommanage;

import X.C07I2;
import X.C07I7;
import X.C07I8;
import X.C07IR;
import X.C0XNL;
import X.C1478810oTc;
import X.C1804806vL;
import X.C1804906vM;
import X.C1881607Il;
import X.C2283401EJb;
import X.InterfaceC1804306vG;
import X.InterfaceC2283411EJc;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.admin.presenter.AdminPresenter;
import com.bytedance.android.livesdk.roommanage.LiveRoomManageListView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveRoomManageListView extends FrameLayout {
    public final Long a;
    public final String b;
    public Map<Integer, View> c;
    public int d;
    public int e;
    public String f;
    public boolean g;
    public InterfaceC1804306vG h;
    public final CompositeDisposable i;
    public AdminPresenter j;
    public C1804806vL k;
    public final C07I2 l;

    /* renamed from: m, reason: collision with root package name */
    public C2283401EJb f6906m;

    public final void onEvent(C07I7 c07i7) {
    }

    public final void onEvent(C07I8 c07i8) {
    }

    public final InterfaceC1804306vG getClickCallback() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = false;
        this.i.dispose();
    }

    public final void LIZIZ() {
        AdminPresenter adminPresenter;
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11947c);
            return;
        }
        ((LoadingStatusView) LIZ(R.id.wge)).LIZLLL();
        String str = this.b;
        if (str != null && (adminPresenter = this.j) != null) {
            adminPresenter.LIZIZ(str);
        }
    }

    public final void setClickCallback(InterfaceC1804306vG interfaceC1804306vG) {
        this.h = interfaceC1804306vG;
    }

    public final <T> void LIZJ(Class<T> cls) {
        this.i.add(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 845), 548)));
    }

    public final View LIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.roommanage.LiveRoomManageListView", "com_bytedance_android_livesdk_roommanage_LiveRoomManageListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void onEvent(C1804906vM c1804906vM) {
        C1804806vL c1804806vL;
        User user;
        if (this.g && c1804906vM != null && !c1804906vM.LIZ && (c1804806vL = this.k) != null) {
            Intrinsics.checkNotNull(c1804806vL);
            String str = c1804906vM.LIZIZ;
            int size = ((ArrayList) c1804806vL.b).size();
            while (true) {
                size--;
                if (size >= 0) {
                    C1881607Il c1881607Il = (C1881607Il) ((ArrayList) c1804806vL.b).get(size);
                    if (c1881607Il != null && (user = c1881607Il.LIZ) != null && UserIdCompat.CC.compareEqual(user.getIdStr(), str)) {
                        ((ArrayList) c1804806vL.b).remove(size);
                        c1804806vL.notifyDataSetChanged();
                        break;
                    }
                } else {
                    break;
                }
            }
            C1804806vL c1804806vL2 = this.k;
            if (c1804806vL2 != null && c1804806vL2.getItemCount() == 0) {
                View viewLIZ = LIZ(R.id.wge);
                Intrinsics.checkNotNull(viewLIZ);
                ((LoadingStatusView) viewLIZ).LIZIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.07I2] */
    public LiveRoomManageListView(Context context, String str, Long l) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = l;
        this.b = str;
        this.c = new LinkedHashMap();
        this.i = new CompositeDisposable();
        this.l = new C07IR() { // from class: X.07I2
            @Override // X.C07IR
            public final void LLFF(User user, boolean z) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // X.C07IR
            public final void a1(boolean z, Exception exc) {
            }

            @Override // X.C07IR
            public final void LLIIIL(C07IS c07is, Exception exc) {
                C1804806vL c1804806vL;
                LiveRoomManageListView liveRoomManageListView = this.a;
                if (!liveRoomManageListView.g || (c1804806vL = liveRoomManageListView.k) == null) {
                    return;
                }
                if (exc == null && c07is != null) {
                    if (!CollectionUtils.isEmpty(c07is.LIZ)) {
                        ((LoadingStatusView) this.a.LIZ(R.id.wge)).LIZ();
                        this.a.getClass();
                        C1804806vL c1804806vL2 = this.a.k;
                        Intrinsics.checkNotNull(c1804806vL2);
                        c1804806vL2.getClass();
                        List<C1881607Il> list = c07is.LIZ;
                        if (list != null && list.size() > 0) {
                            ((ArrayList) c1804806vL2.b).clear();
                            ((ArrayList) c1804806vL2.b).addAll(list);
                            c1804806vL2.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    View viewLIZ = this.a.LIZ(R.id.wge);
                    Intrinsics.checkNotNull(viewLIZ);
                    ((LoadingStatusView) viewLIZ).LIZIZ();
                    return;
                }
                Intrinsics.checkNotNull(c1804806vL);
                if (c1804806vL.getItemCount() == 0) {
                    ((LoadingStatusView) this.a.LIZ(R.id.wge)).LIZJ();
                }
                ExceptionUtils.handleException(this.a.getContext(), exc);
            }
        };
        new InterfaceC2283411EJc() { // from class: X.07I3
            @Override // X.InterfaceC2283411EJc
            public final void onBannedFailed(boolean z, Exception exc) {
            }

            @Override // X.InterfaceC2283411EJc
            public final void onBannedSuccess(boolean z) {
            }

            @Override // X.InterfaceC2283411EJc
            public final void hideLoading() {
            }

            @Override // X.InterfaceC2283411EJc
            public final void showLoading() {
            }

            @Override // X.InterfaceC2283411EJc
            public final void onBannedListResponse(C1EOK c1eok, Exception exc) {
            }
        };
        new Object(this) { // from class: X.07I4
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3aa4, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.wgh), new ACListenerS41S0100000_3(this, 215));
        LIZJ(C1804906vM.class);
        LIZJ(C07I7.class);
        LIZJ(C07I8.class);
    }
}
