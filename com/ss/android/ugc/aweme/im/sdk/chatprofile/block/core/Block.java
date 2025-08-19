package com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core;

import X.AbstractC1832210xfc;
import X.AbstractC1832310xfm;
import X.C1832220xfd;
import X.C394640FSp;
import X.InterfaceC1832330xfo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.data.BlockViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes31.dex */
public abstract class Block<T> implements CoroutineScope, ByteXGenericLifecycleObserver {
    public C1832220xfd b;
    public InterfaceC1832330xfo c;
    public C394640FSp d;
    public View e;
    public int g;
    public AbstractC1832310xfm<?, ?> h;
    public Integer i;
    public Integer j;
    public TransmitHandler o;
    public volatile boolean p;
    public final CoroutineContext a = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public int f = -1;
    public final int k = Integer.MIN_VALUE;
    public final int l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public final int f10669m = Integer.MIN_VALUE;
    public final int n = Integer.MIN_VALUE;
    public final Lazy<Map<Object, List<AbstractC1832210xfc<? extends Object>>>> q = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(330));

    public void LJIIJJI() {
    }

    public ViewGroup.MarginLayoutParams LJIILIIL() {
        return null;
    }

    public abstract View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams marginLayoutParams);

    public boolean LJJ() {
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.p = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    public final View LJIILJJIL() {
        View view = this.e;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final FragmentManager LJIILL() {
        C394640FSp c394640FSp = this.d;
        if (c394640FSp != null) {
            return c394640FSp.LIZIZ();
        }
        return null;
    }

    public final C1832220xfd LJIILLIIL() {
        C1832220xfd c1832220xfd = this.b;
        if (c1832220xfd != null) {
            return c1832220xfd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedData");
        return null;
    }

    public final void LJJII() {
        this.i = Integer.valueOf(R.drawable.im_bg_chat_profile_block_item_selector);
        if (this.e != null) {
            LJIILJJIL().setBackgroundResource(R.drawable.im_bg_chat_profile_block_item_selector);
        }
    }

    public final Context LJJI() {
        Context context;
        C394640FSp c394640FSp = this.d;
        if (c394640FSp != null && (context = c394640FSp.LIZ) != null) {
            return context;
        }
        IllegalStateException illegalStateException = new IllegalStateException("this method can only be called between onCreate() and onDestroy()");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requireContext() called invalid:");
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(illegalStateException));
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        throw illegalStateException;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        TransmitHandler transmitHandler = this.o;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        if (this.q.isInitialized()) {
            for (Map.Entry<Object, List<AbstractC1832210xfc<? extends Object>>> entry : this.q.getValue().entrySet()) {
                Object key = entry.getKey();
                Iterator<AbstractC1832210xfc<? extends Object>> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    LJIILLIIL().LJII(key, it.next());
                }
            }
        }
        this.q.getValue().clear();
        this.p = false;
        this.d = null;
    }

    public void LJJIII(C394640FSp BlockContext) {
        Intrinsics.checkNotNullParameter(BlockContext, "BlockContext");
        this.d = BlockContext;
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Landroid/view/View;>(I)TT; */
    public final View LJIIL(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final <T extends View> Lazy<T> LJIJJ(int i) {
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS180S0101000_36(this, i, 7));
    }

    public final void LJJIFFI(int i) {
        this.j = Integer.valueOf(i);
        if (this.e != null) {
            LJIILJJIL().setBackgroundColor(i);
        }
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Landroidx/lifecycle/ViewModel;>(Ljava/lang/Class<TT;>;)TT; */
    public final ViewModel LJIJ(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C394640FSp c394640FSp = this.d;
        Intrinsics.checkNotNull(c394640FSp);
        ViewModelStoreOwner viewModelStoreOwner = c394640FSp.LIZIZ;
        if (viewModelStoreOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelStoreOwner");
            viewModelStoreOwner = null;
        }
        ViewModel viewModel = new ViewModelProvider(viewModelStoreOwner).get((Class<ViewModel>) modelClass);
        if (viewModel instanceof BlockViewModel) {
            BlockViewModel blockViewModel = (BlockViewModel) viewModel;
            C1832220xfd c1832220xfdLJIILLIIL = LJIILLIIL();
            blockViewModel.getClass();
            Intrinsics.checkNotNullParameter(c1832220xfdLJIILLIIL, "<set-?>");
            blockViewModel.a = c1832220xfdLJIILLIIL;
        }
        return viewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T LJJIIJ(int i) {
        this.g = i;
        if (this.e != null) {
            LJIILJJIL().setVisibility(i);
            InterfaceC1832330xfo interfaceC1832330xfo = this.c;
            if (interfaceC1832330xfo != null) {
                interfaceC1832330xfo.LJIIJ(i);
            }
            AbstractC1832310xfm<?, ?> abstractC1832310xfm = this.h;
            if (abstractC1832310xfm != null && abstractC1832310xfm.LJJIJLIJ() == RelationType.CONSTRAINT_CHILD) {
                abstractC1832310xfm.LJJIZ();
            }
        }
        return this;
    }

    public final void LJIJJLI(Object key, AbstractC1832210xfc<? extends Object> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        boolean z = this.p;
        List<AbstractC1832210xfc<? extends Object>> arrayList = this.q.getValue().get(key);
        if (arrayList != null) {
            if (arrayList.contains(observer)) {
                return;
            }
        } else {
            arrayList = new ArrayList<>();
            this.q.getValue().put(key, arrayList);
        }
        arrayList.add(observer);
        LJIILLIIL().LJFF(key, observer);
    }

    public View LJIJI(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        if (this.e == null) {
            View viewLJIIZILJ = LJIIZILJ(context, layoutConfig);
            Intrinsics.checkNotNullParameter(viewLJIIZILJ, "<set-?>");
            this.e = viewLJIIZILJ;
        }
        LJIIJJI();
        View viewLJIILJJIL = LJIILJJIL();
        int i = this.k;
        if (i != Integer.MIN_VALUE) {
            layoutConfig.topMargin = i;
        }
        int i2 = this.l;
        if (i2 != Integer.MIN_VALUE) {
            layoutConfig.bottomMargin = i2;
        }
        int i3 = this.f10669m;
        if (i3 != Integer.MIN_VALUE) {
            layoutConfig.setMarginStart(i3);
        }
        int i4 = this.n;
        if (i4 != Integer.MIN_VALUE) {
            layoutConfig.setMarginEnd(i4);
        }
        Integer num = this.i;
        if (num != null) {
            viewLJIILJJIL.setBackgroundResource(num.intValue());
        }
        Integer num2 = this.j;
        if (num2 != null) {
            viewLJIILJJIL.setBackgroundColor(num2.intValue());
        }
        viewLJIILJJIL.setVisibility(this.g);
        if (this.f != -1) {
            View viewLJIILJJIL2 = LJIILJJIL();
            viewLJIILJJIL2.setId(this.f);
            SceneContextHookUtil.setViewInvokePoint(viewLJIILJJIL2, "com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block.initView$im_biz_common_impl_release()");
        }
        return LJIILJJIL();
    }
}
