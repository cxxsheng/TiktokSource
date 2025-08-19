package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C20293114Lu;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MobFlushPresenter extends BaseFragmentPresenter implements ActivityStack.OnAppBackGroundListener {
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        Boolean value = ((C20293114Lu) this.c.getValue()).c.getValue();
        if (value != null && value.booleanValue()) {
            MobClickHelper.flush();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        ActivityStack.addAppBackGroundListener(this);
        C20293114Lu c20293114Lu = (C20293114Lu) this.c.getValue();
        Fragment owner = getFragment();
        Observer<? super Boolean> observer = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0t15
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    MobClickHelper.flush();
                }
            }
        };
        c20293114Lu.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        c20293114Lu.c.observe(owner, observer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobFlushPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 31));
    }
}
