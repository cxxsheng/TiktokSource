package com.ss.android.ugc.aweme.lvideo.theater.player;

import X.C09DR;
import X.C1683170tnE;
import X.C459680Htb;
import X.InterfaceC1684230tow;
import X.InterfaceC880270YYk;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public abstract class LVTBasePlayerPresenter<VH extends RecyclerView.ViewHolder> extends OBasePlayerPresenter {
    public final Fragment b;
    public C1683170tnE<VH, ? extends LVTBasePlayerPresenter<VH>> c;
    public CoroutineScope d;
    public final Queue<Runnable> e;
    public final Lazy f;
    public boolean g;

    public abstract TrackUtils.Module U();

    public abstract void Z(QModel qModel);

    public final C1683170tnE<VH, ? extends LVTBasePlayerPresenter<VH>> V() {
        C1683170tnE<VH, ? extends LVTBasePlayerPresenter<VH>> c1683170tnE = this.c;
        if (c1683170tnE != null) {
            return c1683170tnE;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playerContext");
        return null;
    }

    public final InterfaceC880270YYk W() {
        return (InterfaceC880270YYk) this.f.getValue();
    }

    public final void X() {
        if (!this.g) {
            return;
        }
        f0(new ALambdaS864S0100000_33(this, 526));
    }

    public final void Y() {
        if (!this.g) {
            return;
        }
        f0(new ALambdaS864S0100000_33(this, 527));
    }

    public final void a0() {
        this.g = true;
        f0(new ALambdaS864S0100000_33(this, 528));
    }

    public final void b0() {
        this.g = false;
        f0(new ALambdaS864S0100000_33(this, 529));
    }

    public final void c0() {
        this.g = true;
        f0(new ALambdaS864S0100000_33(this, 530));
    }

    public final void d0() {
        this.g = false;
        f0(new ALambdaS864S0100000_33(this, 531));
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        this.a = null;
        CoroutineScopeKt.cancel$default(this.d, null, 1, null);
        EventBusWrapper.unregister(this);
    }

    public final void T() {
        C09DR player;
        Fragment fragment = this.b;
        ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(fragment, 525);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class);
        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(aLambdaS864S0100000_33, 422);
        DPlayerState playerState = null;
        Lazy lazyCreateViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(fragment, orCreateKotlinClass, aLambdaS857S0100000_26, null);
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player.getPlayerState();
        }
        if (playerState == DPlayerState.STATE_PLAYING) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                DuxToast.showText(getQContext().context(), R.string.__res_0x7f11559f);
            } else {
                if (NetworkStateManager.getInstance().LIZJ() || ((LVTPlayerViewModel) lazyCreateViewModelLazy.getValue()).g) {
                    return;
                }
                DuxToast.showText(getQContext().context(), R.string.__res_0x7f115564);
                ((LVTPlayerViewModel) lazyCreateViewModelLazy.getValue()).g = true;
            }
        }
    }

    @Subscribe
    public final void onNetStateChangeEvent(C459680Htb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        T();
    }

    public final void f0(Function0<Unit> function0) {
        FragmentActivity activity = this.b.getActivity();
        if (activity != null && activity.getApplication() != null && !this.b.isDetached()) {
            function0.invoke();
        }
    }

    public LVTBasePlayerPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.d = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.e = new LinkedList();
        this.f = LVTServiceImpl.LJJI().LJIIZILJ(fragment);
    }

    public final void e0(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ((LinkedList) this.e).offer(new Runnable(block) { // from class: X.0twx
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(block, "function");
                this.a = block;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
        if (!hasBind()) {
            return;
        }
        while (!this.e.isEmpty()) {
            Runnable runnable = (Runnable) ((LinkedList) this.e).poll();
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        EventBusWrapper.register(this);
        this.d = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        Z(qModel);
        ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.0tnF
            public CallbackRunnable _d_p;
            public final /* synthetic */ LVTBasePlayerPresenter<VH> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                while (!this.a.e.isEmpty()) {
                    Runnable runnable = (Runnable) ((LinkedList) this.a.e).poll();
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            }
        });
    }
}
