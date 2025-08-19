package com.ss.android.ugc.aweme.social.camera.permission;

import X.C0TA2;
import X.C0TA9;
import X.C0TAG;
import X.C0TAH;
import X.C0TB8;
import X.C0TDI;
import X.C512300JwH;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SocialPermissionRemindSetting extends BasePublishSettingItem<C0TA2> implements C0TA2 {
    public final C0TDI LJIIJJI;
    public final Lazy LJIIL;
    public final C0TA9 LJIILIIL;
    public final C0TAG LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILJJIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJIII() {
        MutableLiveData mutableLiveDataLJIIJJI;
        Pair pair;
        C0TAH c0tah = (C0TAH) this.LJIIL.getValue();
        if (c0tah != null && (mutableLiveDataLJIIJJI = c0tah.LJIIJJI()) != null && (pair = (Pair) mutableLiveDataLJIIJJI.getValue()) != null) {
            return PrivacyPermissionService.LIZIZ.LJJLIIIJJI(Integer.valueOf(((PermissionWrapper) pair.getFirst()).getPermission()));
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0TAG] */
    public SocialPermissionRemindSetting(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = params;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 312));
        this.LJIILIIL = new C0TA9(PublishSettingName.SOCIAL_SELECT_PERMISSION_REMIND, new C0TB8() { // from class: X.0TBQ
            {
                SettingGroup settingGroup = SettingGroup.DEFAULT;
            }
        });
        this.LJIILJJIL = new SettingUseDataMonitor() { // from class: X.0TAG
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return this.LIZLLL.LJJIII();
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(this.LIZLLL.LJJIII()), "");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        MutableLiveData mutableLiveDataLJIIJJI;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        C0TAH c0tah = (C0TAH) this.LJIIL.getValue();
        if (c0tah != null && (mutableLiveDataLJIIJJI = c0tah.LJIIJJI()) != null) {
            mutableLiveDataLJIIJJI.observe(pageLifecycleOwner, new C512300JwH(new ALambdaS902S0100000_18(this, 411)));
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ.getActivity()), R.layout.__res_0x7f0d354e, null, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d_l)).setText(BrandService.INSTANCE.getString(R.string.__res_0x7f1114b9));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
