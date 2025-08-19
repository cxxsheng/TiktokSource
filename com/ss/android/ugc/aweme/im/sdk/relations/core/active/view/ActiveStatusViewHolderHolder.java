package com.ss.android.ugc.aweme.im.sdk.relations.core.active.view;

import X.C09B3;
import X.C1849320y7D;
import X.C1854450yFU;
import X.C1866710yZG;
import X.C396430FZm;
import X.InterfaceC781030Ude;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public final class ActiveStatusViewHolderHolder extends C1854450yFU {
    public final ImageView LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;

    public final void LJFF() {
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            IUserActiveViewModel iUserActiveViewModel = this.LIZIZ;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.QE(1);
            }
        } else {
            IUserActiveViewModel iUserActiveViewModel2 = this.LIZIZ;
            if (iUserActiveViewModel2 != null) {
                iUserActiveViewModel2.QE(0);
            }
        }
        LJII(false, this.LJIIIIZZ);
    }

    @Override // X.C1854450yFU
    public final void LJ() {
        int i;
        String value;
        String str = this.LIZJ;
        if (str == null) {
            return;
        }
        Pair<Boolean, String> pairLIZJ = C1854450yFU.LIZJ(str, this.LIZLLL, this.LJFF);
        ImageView imageView = this.LJIIIIZZ;
        if (pairLIZJ.getFirst().booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id = ");
        sb.append(this.LIZJ);
        sb.append(", fetchScene = ");
        UserActiveFetchScene userActiveFetchScene = this.LJFF;
        if (userActiveFetchScene != null) {
            value = userActiveFetchScene.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(", activeStatus: ");
        sb.append(pairLIZJ.getFirst().booleanValue());
        sb.append(", ");
        sb.append(pairLIZJ.getSecond());
        IMLog.i("ActiveStatusViewHolderHolder", StringBuilderCache.release(sb));
        int visibility = this.LJIIIIZZ.getVisibility();
        InterfaceC781030Ude interfaceC781030Ude = this.LJI;
        if (interfaceC781030Ude != null) {
            interfaceC781030Ude.LIZ(pairLIZJ);
        }
        String str2 = this.LIZJ;
        Intrinsics.checkNotNull(str2);
        boolean zBooleanValue = pairLIZJ.getFirst().booleanValue();
        if (ActiveStatusAccurateHelper.LIZIZ("share_panel") && this.LIZLLL == 0 && this.LJFF == UserActiveFetchScene.SHARE_PANEL_PULL && !((Set) this.LJIIJ.getValue()).contains(str2) && ActiveStatusAccurateHelper.LIZLLL("share_panel")) {
            ((Set) this.LJIIJ.getValue()).add(str2);
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            Long lLJIIL = UserActiveStatusManager.LJIIL(str2, "reportShowForMetric");
            if (lLJIIL != null) {
                long jLongValue = lLJIIL.longValue();
                if (jLongValue >= 1) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ActiveStatusViewHolderHolder$reportShowForMetric$1(str2, zBooleanValue, jLongValue, null), 2, null);
                }
            }
        }
        if (this.LJIIIIZZ.getVisibility() != visibility) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("visibility changed by callback, last visibility = ");
            sb2.append(this.LJIIIIZZ.getVisibility());
            IMLog.i("ActiveStatusViewHolderHolder", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveStatusViewHolderHolder(ImageView activeView) {
        super(activeView);
        Intrinsics.checkNotNullParameter(activeView, "activeView");
        this.LJIIIIZZ = activeView;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(281));
    }

    public final void LJII(boolean z, ImageView imageView) {
        int colorMode;
        Integer numOc0;
        Integer numRJ;
        Integer numRJ2;
        Integer numOc02;
        IUserActiveViewModel iUserActiveViewModel = this.LIZIZ;
        if (iUserActiveViewModel != null) {
            colorMode = iUserActiveViewModel.getColorMode();
        } else {
            colorMode = 2;
        }
        int i = R.drawable.im_ic_user_active_light;
        int iIntValue = R.drawable.im_bg_session_list_user_active_light;
        if (colorMode != 0) {
            int iIntValue2 = R.drawable.im_bg_session_list_user_active;
            if (colorMode != 1) {
                if (z) {
                    IUserActiveViewModel iUserActiveViewModel2 = this.LIZIZ;
                    if (iUserActiveViewModel2 != null && (numOc02 = iUserActiveViewModel2.oc0()) != null) {
                        iIntValue = numOc02.intValue();
                    }
                } else {
                    IUserActiveViewModel iUserActiveViewModel3 = this.LIZIZ;
                    if (iUserActiveViewModel3 != null && (numRJ2 = iUserActiveViewModel3.rJ()) != null) {
                        iIntValue2 = numRJ2.intValue();
                    }
                }
            } else {
                IUserActiveViewModel iUserActiveViewModel4 = this.LIZIZ;
                if (iUserActiveViewModel4 != null && (numRJ = iUserActiveViewModel4.rJ()) != null) {
                    iIntValue2 = numRJ.intValue();
                }
            }
            i = R.drawable.im_ic_user_active_dark;
            iIntValue = iIntValue2;
        } else {
            IUserActiveViewModel iUserActiveViewModel5 = this.LIZIZ;
            if (iUserActiveViewModel5 != null && (numOc0 = iUserActiveViewModel5.oc0()) != null) {
                iIntValue = numOc0.intValue();
            }
        }
        if (this.LJFF == UserActiveFetchScene.FEED_FAMILIAR_PULL) {
            iIntValue = R.drawable.im_bg_greet_card_user_active;
        }
        if (imageView != null) {
            imageView.setBackgroundResource(iIntValue);
            imageView.setImageResource(i);
        }
    }

    public final void LJI(LifecycleOwner lo, UserActiveFetchScene fs) {
        boolean z;
        IUserActiveViewModel iUserActiveViewModel;
        C09B3<Integer> c09b3Xu;
        String value;
        Intrinsics.checkNotNullParameter(lo, "lo");
        Intrinsics.checkNotNullParameter(fs, "fs");
        this.LJ = lo;
        this.LJFF = fs;
        if (fs != UserActiveFetchScene.LONG_PRESS_PULL && fs != UserActiveFetchScene.COMMENT_MENTION_LIST && fs != UserActiveFetchScene.RECOMMEND_USER_DIALOG) {
            z = false;
        } else {
            z = true;
        }
        this.LJIIIZ = z;
        if (lo instanceof Fragment) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            LifecycleOwner lifecycleOwner = this.LJ;
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            UserActiveFetchScene userActiveFetchScene = this.LJFF;
            imUserActiveServiceImplLIZ.getClass();
            this.LIZIZ = ImUserActiveServiceImpl.LJIILJJIL((Fragment) lifecycleOwner, userActiveFetchScene, false, false);
        } else if (lo instanceof FragmentActivity) {
            Lazy<ImUserActiveServiceImpl> lazy2 = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ2 = C396430FZm.LIZ();
            Object obj = this.LJ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            UserActiveFetchScene userActiveFetchScene2 = this.LJFF;
            imUserActiveServiceImplLIZ2.getClass();
            this.LIZIZ = ImUserActiveServiceImpl.LJIILIIL((Context) obj, userActiveFetchScene2, false, false);
        }
        if (this.LIZIZ == null) {
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewModel not created! ");
            UserActiveFetchScene userActiveFetchScene3 = this.LJFF;
            if (userActiveFetchScene3 != null) {
                value = userActiveFetchScene3.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(PushMessageHelper.ERROR_TYPE, "viewModel_dismiss");
            c1849320y7D.LJJIFFI("error_msg", fs.getValue());
            C1866710yZG.LJFF("active_status_component_error", c1849320y7D.builder());
        }
        LifecycleOwner lifecycleOwner2 = this.LJ;
        if (lifecycleOwner2 != null && (iUserActiveViewModel = this.LIZIZ) != null && (c09b3Xu = iUserActiveViewModel.xu()) != null) {
            c09b3Xu.observe(lifecycleOwner2, this.LJII);
        }
        LJII(this.LJIIIZ, this.LJIIIIZZ);
        LJ();
        this.LJIIIIZZ.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0yFV
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.a;
                activeStatusViewHolderHolder.getClass();
                EventBusWrapper.register(activeStatusViewHolderHolder);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.onDetachedFromWindow();
            }
        });
    }
}
