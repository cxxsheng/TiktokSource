package com.ss.android.ugc.aweme.profile.tab.adapter.mixlist;

import X.AbstractC20800816Lb;
import X.C10Z0;
import X.C16KZ;
import X.C19308210Yz;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.mix.experiment.CompilationCreationTipExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixManageViewHolder;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class MediaMixManageViewHolder extends JediSimpleViewHolder<C16KZ> {
    public boolean a;
    public int b;
    public boolean c;
    public final C10Z0 d;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        super.attachToWindow();
        this.c = true;
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void detachFromWindow() {
        super.detachFromWindow();
        this.c = false;
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        AccountProxyService.userService().removeUserChangeListener(this.d);
    }

    public final void h2() {
        View view = this.itemView;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vmy);
        if (textView != null) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                int recMixCount = curUser.getRecMixCount();
                if (recMixCount > 0) {
                    textView.setVisibility(0);
                    textView.setText(view.getContext().getString(R.string.__res_0x7f11703a, Integer.valueOf(recMixCount)));
                    Keva kevaLIZ = MixTipManger.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("manage_mix_tip_show_frequency_of");
                    String strLIZIZ = MixTipManger.LIZIZ();
                    String str = "";
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    sb.append(strLIZIZ);
                    int i = kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
                    Keva kevaLIZ2 = MixTipManger.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("manage_mix_tip_show_frequency_of");
                    String strLIZIZ2 = MixTipManger.LIZIZ();
                    if (strLIZIZ2 != null) {
                        str = strLIZIZ2;
                    }
                    sb2.append(str);
                    kevaLIZ2.storeInt(StringBuilderCache.release(sb2), i + 1);
                    MixTipManger.LIZIZ = true;
                    this.a = true;
                } else {
                    textView.setVisibility(8);
                    this.a = false;
                }
                this.b = recMixCount;
                return;
            }
            this.a = false;
            this.b = 0;
            return;
        }
        this.a = false;
        this.b = 0;
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C16KZ item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Subscribe
    public final void onAppMixOperation(AbstractC20800816Lb abstractC20800816Lb) {
        if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.10Z1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h2();
                }
            });
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.10Z0, com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener] */
    public MediaMixManageViewHolder(ViewGroup parent, MediaMixListViewModel mediaMixListViewModel) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mediaMixListViewModel, "mediaMixListViewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b20, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ?? r1 = new IAccountUserService.IAccountUserChangeListener() { // from class: X.10Z0
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MediaMixManageViewHolder";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                MediaMixManageViewHolder mediaMixManageViewHolder = this.a;
                if (mediaMixManageViewHolder.c && mediaMixManageViewHolder.a && C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
                    int i = this.a.b;
                    User curUser = AccountProxyService.userService().getCurUser();
                    int iIntValue = 0;
                    if (curUser != null) {
                        Integer numValueOf = Integer.valueOf(curUser.getRecMixCount());
                        if (numValueOf.intValue() > 0) {
                            iIntValue = numValueOf.intValue();
                        }
                    }
                    if (i != iIntValue) {
                        this.a.h2();
                    }
                }
            }
        };
        this.d = r1;
        AccountProxyService.userService().addUserChangeListener(r1);
        EventBusWrapper.register(this);
        withState(mediaMixListViewModel, new ALambdaS511S0200000_38(this, parent, 116));
    }
}
