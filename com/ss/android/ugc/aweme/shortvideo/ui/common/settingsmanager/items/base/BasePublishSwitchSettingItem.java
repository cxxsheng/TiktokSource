package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base;

import X.AbstractC746970TBs;
import X.AbstractC747590TEc;
import X.C0TA2;
import X.C0TDI;
import X.C0TEX;
import X.C0TEZ;
import X.C746980TBt;
import X.C746990TBu;
import X.C747580TEb;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.NonNullMutableLiveData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS0S0701000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BasePublishSwitchSettingItem<API extends C0TA2> extends BasePublishSettingItem<API> {
    public final NonNullMutableLiveData<C0TEX> LJIIJJI;

    public abstract C0TEX LJJIIJ();

    public abstract boolean LJJIIZ(DisplayPosition displayPosition, boolean z);

    public void LJJIIZI(DisplayPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
    }

    public final C0TEX LJJIIJZLJL() {
        return this.LJIIJJI.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePublishSwitchSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = new NonNullMutableLiveData<>(new ALambdaS849S0100000_18(this, 284));
    }

    public final void LJJIJ(RemoteImageView remoteImageView, AbstractC746970TBs abstractC746970TBs) {
        if (abstractC746970TBs instanceof C746990TBu) {
            remoteImageView.setImageResource(((C746990TBu) abstractC746970TBs).LIZ);
        } else {
            if (abstractC746970TBs instanceof C746980TBt) {
                remoteImageView.setImageURI(((C746980TBt) abstractC746970TBs).LIZ);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ.getActivity()), R.layout.__res_0x7f0d2c08, null, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wz4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wz9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ywo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        dmtSettingSwitch.setTrackTintList(CommonItemView.LJ(this.LIZIZ.getActivity()));
        C0TEX style = LJJIIJ();
        Intrinsics.checkNotNullParameter(style, "style");
        this.LJIIJJI.LIZJ(style);
        this.LJIIJJI.LIZIZ(containerLifecycleOwner, new ALambdaS0S0701000_18((BasePublishSwitchSettingItem) this, (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (View) dmtSettingSwitch, (DmtSettingSwitch) position, (DisplayPosition) i, 1));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void LJJIII(BasePublishSwitchSettingItem basePublishSwitchSettingItem, C0TEZ c0tez, boolean z, C747580TEb c747580TEb, int i) {
        AbstractC746970TBs icon;
        AbstractC746970TBs abstractC746970TBs;
        boolean z2;
        AbstractC747590TEc contentDescription = c747580TEb;
        boolean z3 = z;
        C0TEZ title = c0tez;
        AbstractC747590TEc abstractC747590TEc = null;
        if ((i & 1) != 0) {
            icon = basePublishSwitchSettingItem.LJJIIJZLJL().LIZ;
        } else {
            icon = null;
        }
        if ((i & 2) != 0) {
            title = basePublishSwitchSettingItem.LJJIIJZLJL().LIZIZ;
        }
        if ((i & 4) != 0) {
            abstractC746970TBs = basePublishSwitchSettingItem.LJJIIJZLJL().LIZJ;
        } else {
            abstractC746970TBs = null;
        }
        if ((i & 8) != 0) {
            abstractC747590TEc = basePublishSwitchSettingItem.LJJIIJZLJL().LIZLLL;
        }
        if ((i & 16) != 0) {
            z3 = basePublishSwitchSettingItem.LJJIIJZLJL().LJ;
        }
        if ((i & 32) != 0) {
            contentDescription = basePublishSwitchSettingItem.LJJIIJZLJL().LJFF;
        }
        if ((i & 64) != 0) {
            z2 = basePublishSwitchSettingItem.LJJIIJZLJL().LJI;
        } else {
            z2 = false;
        }
        basePublishSwitchSettingItem.getClass();
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        basePublishSwitchSettingItem.LJIIJJI.LIZJ(new C0TEX(icon, title, abstractC746970TBs, abstractC747590TEc, z3, contentDescription, z2));
    }
}
