package com.ss.android.ugc.aweme.feed.plato.common.bottomspace;

import X.C788130Up6;
import X.InterfaceC1015103rG;
import X.InterfaceC1659530tB6;
import X.InterfaceC923303cS;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BottomSpaceControllerComponent extends AbsFeedComponent implements InterfaceC1015103rG {
    public Drawable j;
    public BottomSpace k;
    public InterfaceC923303cS l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f9997m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "BottomSpaceControllerComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSpaceControllerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC1015103rG
    public final void Fk(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideBottomSpaceBg ");
        sb.append(str);
        ALog.i("BottomSpaceControllerComponent", StringBuilderCache.release(sb));
        LJJZ(true);
    }

    @Override // X.InterfaceC1015103rG
    public final void LR0(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBottomSpaceBg ");
        sb.append(str);
        ALog.i("BottomSpaceControllerComponent", StringBuilderCache.release(sb));
        LJJZ(false);
    }

    public final void LJJZ(boolean z) {
        Drawable background;
        if (z) {
            BottomSpace bottomSpace = this.k;
            if (bottomSpace != null) {
                background = bottomSpace.getBackground();
            } else {
                background = null;
            }
            this.j = background;
            BottomSpace bottomSpace2 = this.k;
            if (bottomSpace2 != null) {
                bottomSpace2.setBackground(null);
            }
            InterfaceC923303cS interfaceC923303cS = this.l;
            if (interfaceC923303cS != null) {
                interfaceC923303cS.setClipChildren(false);
            }
            ViewGroup viewGroup = this.f9997m;
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                return;
            }
            return;
        }
        BottomSpace bottomSpace3 = this.k;
        if (bottomSpace3 != null) {
            bottomSpace3.setBackground(this.j);
        }
        InterfaceC923303cS interfaceC923303cS2 = this.l;
        if (interfaceC923303cS2 != null) {
            interfaceC923303cS2.setClipChildren(true);
        }
        ViewGroup viewGroup2 = this.f9997m;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setClipChildren(true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        BottomSpace bottomSpace;
        Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = null;
        if (view != null) {
            bottomSpace = (BottomSpace) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
        } else {
            bottomSpace = null;
        }
        this.k = bottomSpace;
        if (view != null) {
            objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4tz_res_0x7f0ac7ce);
        } else {
            objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.DisallowInterceptTouchEventViewGroup");
        this.l = (InterfaceC923303cS) objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4tz_res_0x7f0ac7ce)) != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.viewpager);
        }
        this.f9997m = viewGroup;
        Fragment fragment = getFragment();
        if (fragment != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.bottomspace.IBottomSpaceAbility");
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1015103rG.class, this, fragment);
        }
    }
}
