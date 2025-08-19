package com.ss.android.ugc.aweme.shortvideo.permission;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0TB2;
import X.C425670Gfq;
import X.C746740TAv;
import X.C746760TAx;
import X.C747190TCo;
import android.app.Dialog;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.DuetAndSharePermissionModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishAdvancedSettingsPanelManager {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final FragmentActivity LIZ;
    public BaseShortVideoContext LIZIZ;
    public List<C746740TAv> LIZJ;
    public C746760TAx LIZLLL;
    public DuetAndSharePermissionModel LJ;
    public boolean LJFF;
    public PublishDeclareModel LJI;
    public final C0TB2 LJII;

    public final Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> LIZJ() {
        return new PublishAdvancedSettingsPanelManager$getInitAdvancedSettingsAction$1(this);
    }

    public final void LJ(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZIZ = editModel;
        List<C746740TAv> list = this.LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C746740TAv) it.next()).LJII = editModel;
            }
        }
    }

    public final void LIZIZ(boolean z) {
        C746760TAx c746760TAx;
        PublishSettingPanel publishSettingPanel;
        if (z && (c746760TAx = this.LIZLLL) != null && (publishSettingPanel = c746760TAx.LIZ) != null && publishSettingPanel.getDialog() != null) {
            Dialog dialog = publishSettingPanel.getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.isShowing()) {
                publishSettingPanel.dismiss();
            }
        }
    }

    public final void LIZ(EventMapBuilder eventMapBuilder) {
        String str;
        String strLIZIZ = C425670Gfq.LIZIZ(this.LIZIZ);
        String strLIZ = C425670Gfq.LIZ(this.LIZIZ);
        if (this.LJFF) {
            str = "video_edit_page";
        } else {
            str = "video_post_page";
        }
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("creation_id", this.LIZIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", this.LIZIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", strLIZIZ);
        eventMapBuilder.appendParam("content_source", strLIZ);
    }

    public final void LIZLLL(final CommonItemView advancedSettingsItem) {
        C747190TCo publishAdvanceSettingManagerProxy;
        Intrinsics.checkNotNullParameter(advancedSettingsItem, "advancedSettingsItem");
        final C746760TAx c746760TAx = this.LIZLLL;
        if (c746760TAx != null) {
            final FragmentActivity activity = this.LIZ;
            final List<C746740TAv> publishSettingList = this.LIZJ;
            Intrinsics.checkNotNull(publishSettingList);
            final BaseShortVideoContext shortVideoContext = this.LIZIZ;
            final ALambdaS543S0200000_18 aLambdaS543S0200000_18 = new ALambdaS543S0200000_18(this, advancedSettingsItem, 9);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(publishSettingList, "publishSettingList");
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(advancedSettingsItem, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TAM
                /* JADX WARN: Removed duplicated region for block: B:33:0x00dc  */
                @Override // X.AbstractViewOnClickListenerC693200R0x
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r16) {
                    /*
                        Method dump skipped, instructions count: 391
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0TAM.LIZ(android.view.View):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1000L);
                }
            });
        }
        advancedSettingsItem.setContentDescription(this.LIZ.getString(R.string.__res_0x7f110382));
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.getPublishAdvanceSettingManagerProxy() != null && (publishAdvanceSettingManagerProxy = privacyPermissionService.getPublishAdvanceSettingManagerProxy()) != null) {
            publishAdvanceSettingManagerProxy.LJII(this.LIZIZ, this.LIZ, advancedSettingsItem);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02e1  */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0TB2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PublishAdvancedSettingsPanelManager(androidx.fragment.app.FragmentActivity r19, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r20, java.util.List<X.C746740TAv> r21, X.C746760TAx r22) {
        /*
            Method dump skipped, instructions count: 1284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager.<init>(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.util.List, X.0TAx):void");
    }
}
