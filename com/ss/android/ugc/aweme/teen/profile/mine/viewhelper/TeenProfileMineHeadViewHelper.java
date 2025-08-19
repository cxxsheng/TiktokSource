package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import X.AbstractC1307960k23;
import X.C09ET;
import X.C1305620jyH;
import X.C1307990k26;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumService;
import com.ss.android.ugc.aweme.teen.base.extensions.ObservableExtKt;
import com.ss.android.ugc.aweme.teen.base.model.TeenCollectAlbumsResponse;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenProfileMineHeadViewHelper extends AbstractC1307870k1u {
    public C1307990k26 d;
    public final Lazy e;
    public final TeenProfileMineHeadViewHelper$accountListener$1 f;
    public String g;

    @Override // X.AbstractC1307870k1u, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1307870k1u
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.f);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper$accountListener$1] */
    public TeenProfileMineHeadViewHelper() {
        EventBusWrapper.register(this);
        this.e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 854));
        this.f = new AbstractC1307960k23() { // from class: com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper$accountListener$1
            @Override // X.AbstractC1307960k23
            public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
                Observable<TeenCollectAlbumsResponse> collectedAlbums;
                Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
                Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
                if (!Intrinsics.areEqual(oldUserSelf.getUid(), newUserSelf.getUid()) && oldUserSelf.getHasLogin() && (collectedAlbums = TeenAlbumService.INSTANCE.getCollectedAlbums(0L, 1, null)) != null) {
                    ObservableExtKt.LIZ(collectedAlbums, new TeenProfileMineHeadViewHelper$accountListener$1$onUserInfoUpdate$1(this.LIZ));
                }
            }
        };
    }

    public final void LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View view2;
        TeenAmeBaseFragment teenAmeBaseFragment = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (teenAmeBaseFragment != null && (view2 = teenAmeBaseFragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z4_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtTabLayout != null) {
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d36c2);
            boolean z = false;
            dmtTabLayout.LJIJJ(0, 0);
            dmtTabLayout.setTabMode(0);
            dmtTabLayout.setAutoFillWhenScrollable(true);
            dmtTabLayout.LJIIIIZZ();
            TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
            if (teenAmeBaseFragment2 != null && (view = teenAmeBaseFragment2.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5c);
            }
            dmtTabLayout.setupWithViewPager((ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            Keva repo = Keva.getRepo("repo_has_used_album_collect");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_collect_album");
            sb.append(C1305620jyH.LIZIZ.getCurUserId());
            if (repo.getInt(StringBuilderCache.release(sb), 0) > 0) {
                z = true;
            }
            LJFF(z);
        }
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZIZ(TeenProfileMineViewModel teenProfileMineViewModel) {
        Intrinsics.checkNotNullParameter(teenProfileMineViewModel, "<this>");
        LIZJ(teenProfileMineViewModel.a, new TeenProfileMineHeadViewHelper$initViewModel$1(this));
        LIZJ(teenProfileMineViewModel.e, new TeenProfileMineHeadViewHelper$initViewModel$2(this));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Keva repo = Keva.getRepo("repo_has_used_album_collect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_collect_album");
        sb.append(C1305620jyH.LIZIZ.getCurUserId());
        String strRelease = StringBuilderCache.release(sb);
        boolean z = false;
        if (repo.getInt(strRelease, 0) > 0) {
            z = true;
        }
        LJFF(z);
    }

    public final void LJFF(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int tabCount;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewLJIIL;
        ImageView imageView;
        View view;
        View view2;
        View view3;
        TeenAmeBaseFragment teenAmeBaseFragment = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (teenAmeBaseFragment != null && (view3 = teenAmeBaseFragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z4_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtTabLayout != null) {
            tabCount = dmtTabLayout.getTabCount();
        } else {
            tabCount = 0;
        }
        int i = tabCount - 1;
        TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
        if (teenAmeBaseFragment2 != null && (view2 = teenAmeBaseFragment2.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z5c);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewPager != null && viewPager.getCurrentItem() == i) {
            return;
        }
        TeenAmeBaseFragment teenAmeBaseFragment3 = this.a;
        if (teenAmeBaseFragment3 != null && (view = teenAmeBaseFragment3.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4_);
        }
        DmtTabLayout dmtTabLayout2 = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (dmtTabLayout2 != null && (viewLJIIL = dmtTabLayout2.LJIIL(i)) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, R.id.red_dot)) != null) {
            boolean z2 = Keva.getRepo("collect_tab_red_dot").getBoolean("has_clicked_dot", false);
            if (z && !z2) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public final void LIZLLL(TeenUserSelf teenUserSelf) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        TeenAmeBaseFragment teenAmeBaseFragment;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3;
        String nickname = teenUserSelf.getNickname();
        if (nickname != null && nickname.length() != 0) {
            i = 50;
        } else {
            i = 25;
        }
        if (teenUserSelf.getAge() > 0) {
            i += 25;
        }
        if (teenUserSelf.getGender() != 0) {
            i += 25;
        }
        TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (teenAmeBaseFragment2 != null && (view3 = teenAmeBaseFragment2.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3pf_res_0x7f0ac0ca);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        if (i == 100 && (teenAmeBaseFragment = this.a) != null && (view2 = teenAmeBaseFragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3pf_res_0x7f0ac0ca)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        TeenAmeBaseFragment teenAmeBaseFragment3 = this.a;
        if (teenAmeBaseFragment3 != null && (view = teenAmeBaseFragment3.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z39);
        }
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0123  */
    @Override // X.AbstractC1307870k1u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment r46) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper.LIZ(com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf r14) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper.LJ(com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf):void");
    }
}
