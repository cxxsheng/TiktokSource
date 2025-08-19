package com.ss.android.ugc.aweme.social.camera.permission;

import X.C0T9E;
import X.C0TA2;
import X.C0TA9;
import X.C0TAH;
import X.C0TAR;
import X.C0TB8;
import X.C0TDI;
import X.C512290JwG;
import X.C763150Tpu;
import Y.ACListenerS55S0100000_18;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SocialLastPermissionPublishSetting extends BasePublishSettingItem<C0TA2> implements C0TA2 {
    public final C0TDI LJIIJJI;
    public final Lazy LJIIL;
    public DmtTextView LJIILIIL;
    public PermissionWrapper LJIILJJIL;
    public final C0TA9 LJIILL;
    public final C0T9E LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILLIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJIII() {
        C0TAH c0tah;
        MutableLiveData mutableLiveDataLJIIJJI;
        Pair pair;
        PermissionWrapper permissionWrapper;
        Integer numValueOf;
        PermissionWrapper permissionWrapper2 = this.LJIILJJIL;
        if (permissionWrapper2 == null || (c0tah = (C0TAH) this.LJIIL.getValue()) == null || (mutableLiveDataLJIIJJI = c0tah.LJIIJJI()) == null || (pair = (Pair) mutableLiveDataLJIIJJI.getValue()) == null || (permissionWrapper = (PermissionWrapper) pair.getFirst()) == null) {
            return false;
        }
        if (permissionWrapper.getPermission() == permissionWrapper2.getPermission()) {
            List<String> dontShareUidList = permissionWrapper.getDontShareUidList();
            Integer numValueOf2 = null;
            if (dontShareUidList != null) {
                numValueOf = Integer.valueOf(dontShareUidList.size());
            } else {
                numValueOf = null;
            }
            List<String> dontShareUidList2 = permissionWrapper2.getDontShareUidList();
            if (dontShareUidList2 != null) {
                numValueOf2 = Integer.valueOf(dontShareUidList2.size());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                List<String> dontShareUidList3 = permissionWrapper.getDontShareUidList();
                if (dontShareUidList3 != null) {
                    for (Object obj : dontShareUidList3) {
                        List<String> dontShareUidList4 = permissionWrapper2.getDontShareUidList();
                        if (dontShareUidList4 == null || dontShareUidList4.contains(obj)) {
                        }
                    }
                }
                return false;
            }
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(5, 161, 162);
        if (PrivacyPermissionService.LIZIZ.LJJ()) {
            listMutableListOf.add(163);
            listMutableListOf.add(146);
        } else {
            listMutableListOf.add(164);
        }
        return listMutableListOf.contains(Integer.valueOf(permissionWrapper2.getPermission()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0T9E] */
    public SocialLastPermissionPublishSetting(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = params;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 311));
        this.LJIILL = new C0TA9(PublishSettingName.SOCIAL_LAST_SELECT_PERMISSION, new C0TB8() { // from class: X.0TBP
            {
                SettingGroup settingGroup = SettingGroup.DEFAULT;
            }
        });
        this.LJIILLIIL = new SettingUseDataMonitor() { // from class: X.0T9E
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
        PermissionWrapper permissionWrapperLIZLLL;
        MutableLiveData mutableLiveDataLJIIJJI;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        C0TAR c0tarPublishService = C763150Tpu.LIZIZ.publishService();
        if (c0tarPublishService != null && (permissionWrapperLIZLLL = c0tarPublishService.LIZLLL()) != null) {
            int permission = permissionWrapperLIZLLL.getPermission();
            if ((permission == 5 || permission == 161) && CloseFriendsRelationService.LIZIZ.LIZLLL()) {
                permissionWrapperLIZLLL = new PermissionWrapper(162, permissionWrapperLIZLLL.getExcludeUserList(), permissionWrapperLIZLLL.getAllowRecommend(), permissionWrapperLIZLLL.getPartSeeUserList(), permissionWrapperLIZLLL.getNeedResetAdvancedSettings(), permissionWrapperLIZLLL.getXgPermission(), permissionWrapperLIZLLL.getDontShareUidList());
            }
        } else {
            permissionWrapperLIZLLL = null;
        }
        this.LJIILJJIL = permissionWrapperLIZLLL;
        C0TAH c0tah = (C0TAH) this.LJIIL.getValue();
        if (c0tah != null && (mutableLiveDataLJIIJJI = c0tah.LJIIJJI()) != null) {
            mutableLiveDataLJIIJJI.observe(pageLifecycleOwner, new C512290JwG(new ALambdaS902S0100000_18(this, 410)));
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ.getActivity()), R.layout.__res_0x7f0d3551, null, false);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d_l);
        this.LJIILIIL = dmtTextView;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS55S0100000_18(this, 27));
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
